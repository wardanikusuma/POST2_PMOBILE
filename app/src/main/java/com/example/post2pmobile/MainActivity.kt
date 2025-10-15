package com.example.post2pmobile // HARUS COCOK DENGAN NAMA FOLDER DI ATAS!

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.post2pmobile.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Memanggil layout XML Anda: activity_main.xml
        setContentView(R.layout.activity_main)
    }
}
