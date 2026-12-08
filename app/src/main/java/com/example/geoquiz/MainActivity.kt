package com.example.geoquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    data class Question(
        val text: String,
        val answer: Boolean
    )

    private val questions = listOf(
        Question("The Pacific Ocean is the largest ocean on Earth.", true),
        Question("Australia is the smallest continent.", true),
        Question("The capital of France is London.", false),
        Question("Mount Everest is the highest mountain in the world.", true),
        Question("The Nile River is located in South America.", false),
        Question("Japan is an island country in Asia.", true)
    )

    private var currentIndex = 0

    private val userAnswers = BooleanArray(questions.size)
    private val answered = BooleanArray(questions.size)

    private lateinit var questionText: TextView
    private lateinit var questionNumber: TextView
    private lateinit var scoreText: TextView

    private lateinit var trueButton: Button
    private lateinit var falseButton: Button
    private lateinit var nextButton: Button
    private lateinit var previousButton: Button
    private lateinit var cheatButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Connect XML components
        questionText = findViewById(R.id.questionText)
        questionNumber = findViewById(R.id.questionNumber)
        scoreText = findViewById(R.id.scoreText)

        trueButton = findViewById(R.id.trueButton)
        falseButton = findViewById(R.id.falseButton)
        nextButton = findViewById(R.id.nextButton)
        previousButton = findViewById(R.id.previousButton)
        cheatButton = findViewById(R.id.cheatButton)

        // Restore saved quiz progress
        if (savedInstanceState != null) {

            currentIndex = savedInstanceState.getInt("currentIndex", 0)

            savedInstanceState.getBooleanArray("userAnswers")
                ?.copyInto(userAnswers)

            savedInstanceState.getBooleanArray("answered")
                ?.copyInto(answered)
        }

        // TRUE button
        trueButton.setOnClickListener {
            checkAnswer(true)
        }

        // FALSE button
        falseButton.setOnClickListener {
            checkAnswer(false)
        }

        // NEXT button
        nextButton.setOnClickListener {
            if (currentIndex < questions.size - 1) {
                currentIndex++
                updateQuestion()
            }
        }

        // PREVIOUS button
        previousButton.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                updateQuestion()
            }
        }

        // CHEAT button using explicit Intent
        cheatButton.setOnClickListener {

            val intent = Intent(this, CheatActivity::class.java)

            intent.putExtra(
                "correctAnswer",
                questions[currentIndex].answer
            )

            startActivity(intent)
        }

        updateQuestion()
    }

    // Check the user's answer
    private fun checkAnswer(userAnswer: Boolean) {

        val correctAnswer = questions[currentIndex].answer
        val wasAlreadyAnswered = answered[currentIndex]

        userAnswers[currentIndex] = userAnswer
        answered[currentIndex] = true

        if (userAnswer == correctAnswer) {

            Toast.makeText(
                this,
                "Correct!",
                Toast.LENGTH_SHORT
            ).show()

        } else {

            Toast.makeText(
                this,
                "Incorrect!",
                Toast.LENGTH_SHORT
            ).show()
        }

        updateScore()

        // Show final score only when all questions are answered
        if (!wasAlreadyAnswered && answered.all { it }) {

            val score = calculateScore()

            Toast.makeText(
                this,
                "Quiz Completed! Final Score: $score / ${questions.size}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    // Display current question
    private fun updateQuestion() {

        questionText.text = questions[currentIndex].text

        questionNumber.text =
            "Question ${currentIndex + 1} of ${questions.size}"

        previousButton.isEnabled = currentIndex > 0

        nextButton.isEnabled =
            currentIndex < questions.size - 1

        updateScore()
    }

    // Calculate the score
    private fun calculateScore(): Int {

        var score = 0

        for (i in questions.indices) {

            if (answered[i] &&
                userAnswers[i] == questions[i].answer
            ) {
                score++
            }
        }

        return score
    }

    // Update score display
    private fun updateScore() {

        val score = calculateScore()

        scoreText.text =
            "Score: $score / ${questions.size}"
    }

    // Preserve quiz progress during screen rotation
    override fun onSaveInstanceState(outState: Bundle) {

        super.onSaveInstanceState(outState)

        outState.putInt("currentIndex", currentIndex)

        outState.putBooleanArray(
            "userAnswers",
            userAnswers
        )

        outState.putBooleanArray(
            "answered",
            answered
        )
    }
}