package com.example.checkedexample

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.CheckedTextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val checkedTextView: CheckedTextView = findViewById(R.id.checkedTextView)

        checkedTextView.isChecked = false

        checkedTextView.setCheckMarkDrawable(android.R.drawable.checkbox_off_background)

        checkedTextView.setOnClickListener{
            checkedTextView.isChecked = !checkedTextView.isChecked

            checkedTextView.setCheckMarkDrawable(
                if(checkedTextView.isChecked)
                    android.R.drawable.checkbox_on_background
                else
                    android.R.drawable.checkbox_off_background
            )

            val msg = if (checkedTextView.isChecked)
                "View is: checked"
            else
                "View is: unchecked"

            Toast.makeText(this@MainActivity, msg, Toast.LENGTH_SHORT).show()
        }
    }
}