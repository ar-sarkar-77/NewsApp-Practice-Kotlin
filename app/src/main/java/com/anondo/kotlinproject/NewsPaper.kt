package com.anondo.kotlinproject

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide

class NewsPaper : AppCompatActivity() {

    lateinit var coverImage : ImageView
    lateinit var tvTitle : TextView
    lateinit var tvDes : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_news_paper)
        coverImage = findViewById(R.id.coverImage)
        tvTitle = findViewById(R.id.tvTitle)
        tvDes = findViewById(R.id.tvDes)


        val title = intent.getStringExtra("title")
        val des = intent.getStringExtra("des")
        val cat = intent.getStringExtra("cat")
        val image_link = intent.getStringExtra("image_link")

        Glide.with(this)
            .load(""+image_link)
            .placeholder(R.drawable.loading_icon)
            .into(coverImage)

        tvTitle.text = title
        tvDes.text = des


    }
}