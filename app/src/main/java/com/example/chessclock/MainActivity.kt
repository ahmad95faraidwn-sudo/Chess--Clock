package com.example.chessclock

import android.app.Activity
import android.os.Bundle
import android.os.CountDownTimer
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private var whiteTime = 600000L
    private var blackTime = 600000L
    private var whiteTurn = true
    private var timer: CountDownTimer? = null
    private lateinit var whiteButton: Button
    private lateinit var blackButton: Button

    private fun format(ms: Long): String {
        return "%02d:%02d".format(ms / 60000, (ms % 60000) / 1000)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.rgb(20, 25, 35))
            setPadding(24, 24, 24, 24)
        }

        val title = TextView(this).apply {
            text = "CHESS CLOCK"
            textSize = 28f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        layout.addView(title)

        whiteButton = Button(this).apply {
            textSize = 32f
            text = format(whiteTime)
            setOnClickListener { switchTurn() }
        }
        blackButton = Button(this).apply {
            textSize = 32f
            text = format(blackTime)
            setOnClickListener { switchTurn() }
        }

        layout.addView(whiteButton, LinearLayout.LayoutParams(-1, 0, 1f))
        layout.addView(blackButton, LinearLayout.LayoutParams(-1, 0, 1f))

        val reset = Button(this).apply {
            text = "RESET"
            setOnClickListener {
                timer?.cancel()
                whiteTime = 600000L
                blackTime = 600000L
                whiteTurn = true
                update()
            }
        }
        layout.addView(reset)

        setContentView(layout)
        update()
    }

    private fun switchTurn() {
        if (timer == null) {
            timer = object : CountDownTimer(Long.MAX_VALUE, 100) {
                override fun onTick(millisUntilFinished: Long) {
                    if (whiteTurn) whiteTime -= 100 else blackTime -= 100
                    update()
                }
                override fun onFinish() {}
            }.start()
        }
        whiteTurn = !whiteTurn
        update()
    }

    private fun update() {
        if (!::whiteButton.isInitialized) return
        whiteButton.text = "WHITE\n${format(whiteTime)}"
        blackButton.text = "BLACK\n${format(blackTime)}"
        whiteButton.setBackgroundColor(if (whiteTurn) Color.RED else Color.LTGRAY)
        blackButton.setBackgroundColor(if (!whiteTurn) Color.RED else Color.LTGRAY)
    }
}