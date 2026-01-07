package com.example.aarconsumer  // make sure this matches your namespace

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import com.xcframework.test.Greeting

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Find the TextView from activity_main.xml
        val helloText: TextView = findViewById(R.id.helloText)

        // Set the text to display
        helloText.text = Greeting().greet();
    }
}
