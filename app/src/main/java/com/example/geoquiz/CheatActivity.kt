package com.example.geoquiz

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CheatActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_cheat)

        val answerText =
            findViewById<TextView>(R.id.answerText)

        val showAnswerButton =
            findViewById<Button>(R.id.showAnswerButton)

        val backButton =
            findViewById<Button>(R.id.backButton)

        // Receive correct answer from MainActivity
        val correctAnswer =
            intent.getBooleanExtra("correctAnswer", false)

        answerText.text =
            "Can you find the correct answer?"

        // Reveal correct answer
        showAnswerButton.setOnClickListener {

            answerText.text = if (correctAnswer) {

                "The correct answer is TRUE"

            } else {

                "The correct answer is FALSE"
            }
        }

        // Return to main quiz
        backButton.setOnClickListener {
            finish()
        }
    }
}