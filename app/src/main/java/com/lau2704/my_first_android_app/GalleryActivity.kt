package com.lau2704.my_first_android_app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class GalleryActivity : AppCompatActivity() {
    private data class Photo(val image: Int, val title: Int)

    private val photos = listOf(
        Photo(R.drawable.park_grand_canyon, R.string.park_grand_canyon),
        Photo(R.drawable.park_yellowstone, R.string.park_yellowstone),
        Photo(R.drawable.park_acadia, R.string.park_acadia),
        Photo(R.drawable.park_yosemite, R.string.park_yosemite)
    )
    private var imageIndex = 0
    private lateinit var imageView: ImageView
    private lateinit var caption: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_gallery)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.galleryRoot)) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        val storedIndex = prefs.getInt(INDEX_KEY, 0)
        imageIndex = (savedInstanceState?.getInt(INDEX_KEY, storedIndex) ?: storedIndex)
            .coerceIn(photos.indices)
        imageView = findViewById(R.id.galleryImage)
        caption = findViewById(R.id.galleryCaption)
        showPhoto()

        findViewById<Button>(R.id.previousButton).setOnClickListener { movePhoto(-1) }
        findViewById<Button>(R.id.nextButton).setOnClickListener { movePhoto(1) }
        findViewById<Button>(R.id.runnerButton).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
    }

    private fun movePhoto(direction: Int) {
        imageIndex = (imageIndex + direction + photos.size) % photos.size
        showPhoto()
        getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
            .edit().putInt(INDEX_KEY, imageIndex).apply()
    }

    private fun showPhoto() {
        val photo = photos[imageIndex]
        val title = getString(photo.title)
        imageView.setImageResource(photo.image)
        imageView.contentDescription = title
        caption.text = getString(R.string.gallery_position, imageIndex + 1, photos.size, title)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(INDEX_KEY, imageIndex)
        super.onSaveInstanceState(outState)
    }

    companion object {
        private const val PREFS_NAME = "imagePrefs"
        private const val INDEX_KEY = "imageIndex"
    }
}
