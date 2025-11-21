package com.example.saveinstancestatetest

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var tv: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tv = findViewById<TextView>(R.id.tv)

        val btn = findViewById<Button>(R.id.btn)

        btn.setOnClickListener {
            if (tv.text == "Hello World!") {
                tv.text = "Goodbye World!"
                Log.d("TEST", "Goodbye World!")
            } else {
                tv.text = "Hello World!"
                Log.d("TEST", "Hello World!")
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString(TEXT, tv.text.toString())
        super.onSaveInstanceState(outState)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        tv.text = savedInstanceState.getString(TEXT)
        super.onRestoreInstanceState(savedInstanceState)
    }

    companion object {
        private const val TEXT = "TEXT"
    }
}