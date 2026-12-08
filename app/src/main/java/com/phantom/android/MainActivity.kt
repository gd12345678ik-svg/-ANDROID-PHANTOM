
package com.phantom.android

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.VideoView

class MainActivity : Activity() {

    private val handler = Handler(Looper.getMainLooper())
    private val pinCode = "githobtube45646"
    private var exitPressed = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.addFlags(
            WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
        )

        enableFullscreen()
        showWarning()
    }

    private fun enableFullscreen() {
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            window.insetsController?.let {
                it.hide(
                    WindowInsets.Type.statusBars() or
                    WindowInsets.Type.navigationBars()
                )
                it.systemBarsBehavior =
                    WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            }
        } else {
            @Suppress("DEPRECATION")
            window.decorView.systemUiVisibility =
                View.SYSTEM_UI_FLAG_FULLSCREEN or
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        }
    }

    private fun makeScreen(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(25, 25, 25, 25)
            setBackgroundColor(Color.BLACK)
        }
    }

    private fun addText(
        layout: LinearLayout,
        message: String,
        size: Float,
        color: Int
    ) {
        val text = TextView(this).apply {
            text = message
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
            setPadding(10, 15, 10, 15)
        }
        layout.addView(text)
    }

    private fun addButton(
        layout: LinearLayout,
        message: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            text = message
            setOnClickListener { action() }
        }
        layout.addView(button)
    }

    private fun showWarning() {
        val layout = makeScreen()

        addText(layout, "WARNING", 30f, Color.RED)

        addText(
            layout,
            "Flashing lights and loud sounds.\n" +
            "Horror scenes and jump scares.\n" +
            "Camera use requires permission.\n" +
            "Do not continue if you feel unwell.",
            18f,
            Color.WHITE
        )

        addButton(layout, "I AGREE") {
            playVideo()
        }

        addButton(layout, "EXIT") {
            finish()
        }

        setContentView(layout)
    }

    private fun playVideo() {
        val video = VideoView(this)

        setContentView(video)

        val videoId = resources.getIdentifier(
            "prank",
            "raw",
            packageName
        )

        if (videoId == 0) {
            showVideoError()
            return
        }

        video.setVideoPath(
            "android.resource://$packageName/$videoId"
        )

        video.setOnCompletionListener {
            showMainScreen()
        }

        video.setOnErrorListener { _, _, _ ->
            showVideoError()
            true
        }

        video.start()
    }

    private fun showVideoError() {
        val layout = makeScreen()

        addText(
            layout,
            "VIDEO ERROR\n\nПроверь файл prank.mp4",
            22f,
            Color.RED
        )

        addButton(layout, "ПРОДОЛЖИТЬ") {
            showMainScreen()
        }

        setContentView(layout)
    }

    private fun showMainScreen() {
        val layout = makeScreen()

        addText(
            layout,
            "ANDROID PHANTOM",
            30f,
            Color.RED
        )

        addText(
            layout,
            "HORROR EXPERIENCE",
            18f,
            Color.WHITE
        )

        val pin = EditText(this).apply {
            hint = "Введите PIN"
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(pin)

        addButton(layout, "ПРОВЕРИТЬ PIN") {
            if (pin.text.toString() == pinCode) {
                addText(layout, "PIN ПРИНЯТ", 22f, Color.GREEN)
            } else {
                addText(layout, "НЕВЕРНЫЙ PIN", 22f, Color.RED)
            }
        }

        addButton(layout, "ВЫЙТИ") {
            if (!exitPressed) {
                exitPressed = true
                showExitSimulation()
            } else {
                finish()
            }
        }

        setContentView(layout)
    }

    private fun showExitSimulation() {
        val layout = makeScreen()
        setContentView(layout)

        addText(
            layout,
            "ИМИТАЦИЯ УДАЛЕНИЯ ДАННЫХ",
            25f,
            Color.RED
        )

        var seconds = 5

        val timer = TextView(this).apply {
            textSize = 35f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        layout.addView(timer)

        val update = object : Runnable {
            override fun run() {
                timer.text = seconds.toString()

                if (seconds > 0) {
                    seconds--
                    handler.postDelayed(this, 1000)
                } else {
                    showBlackScreen()
                }
            }
        }

        handler.post(update)
    }

    private fun showBlackScreen() {
        val black = View(this).apply {
            setBackgroundColor(Color.BLACK)
        }

        setContentView(black)

        handler.postDelayed({
            showMainScreen()
        }, 15000)
    }

    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }
}
