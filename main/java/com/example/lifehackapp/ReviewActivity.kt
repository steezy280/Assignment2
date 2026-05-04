package com.example.lifehackapp

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.LinearLayout
import android.widget.TextView


class ReviewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_review)
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
            val layout = findViewById<LinearLayout>(R.id.reviewLayout)

            val questions = arrayOf(
                "Using airplane mode saves battery life.",
                "Closing background apps always improves phone performance.",
                "Dark mode can reduce eye strain.",
                "More megapixels always mean better camera quality.",
                "Restarting your phone can fix minor issues."
            )



            val answers = arrayOf(true, false, true, false, true)

            for (i in questions.indices) {
                val tv = TextView(this)
                val answerText = if (answers[i]) "Hack" else "Myth"
                tv.text = "${questions[i]}\nAnswer: $answerText\n"
                tv.setPadding(0, 0, 0, 20)
                layout.addView(tv)
            }
        }
    }
