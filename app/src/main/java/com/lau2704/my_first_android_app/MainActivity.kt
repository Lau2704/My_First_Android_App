package com.lau2704.my_first_android_app

import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var frameAnimation: AnimationDrawable
    private var isRunning = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        isRunning = savedInstanceState?.getBoolean(RUNNING_KEY, true) ?: true

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val imageView = findViewById<ImageView>(R.id.imageAnimation)
        imageView.setBackgroundResource(R.drawable.animation_list)
        frameAnimation = imageView.background as AnimationDrawable

        findViewById<Button>(R.id.runButton).setOnClickListener {
            isRunning = true
            frameAnimation.start()
        }
        findViewById<Button>(R.id.stopButton).setOnClickListener {
            isRunning = false
            frameAnimation.stop()
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (!::frameAnimation.isInitialized) return
        if (hasFocus && isRunning) frameAnimation.start() else frameAnimation.stop()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putBoolean(RUNNING_KEY, isRunning)
        super.onSaveInstanceState(outState)
    }

    override fun onDestroy() {
        if (::frameAnimation.isInitialized) frameAnimation.stop()
        super.onDestroy()
    }

    companion object {
        private const val RUNNING_KEY = "isRunning"
    }
}
