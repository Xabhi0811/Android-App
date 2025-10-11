package com.example.andr_lab3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    private lateinit var tvTimer: TextView
    private lateinit var btnStart: Button
    private lateinit var btnStop: Button
    private lateinit var btnReset: Button

    private var seconds = 0
    private var running =false
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvTimer = findViewById(R.id.tvTimer)
        btnStart = findViewById(R.id.btnStart)
        btnStop = findViewById(R.id.btnStop)
        btnReset = findViewById(R.id.btnReset)

        btnStart.setOnClickListener {
            if(!running){
                running=true
                runTimer()
            }
        }

        btnStop.setOnClickListener {
            running = false
        }

        btnReset.setOnClickListener {
            running = false
            seconds = 0
            tvTimer.text="00:00:00"
        }
    }
    private fun runTimer() {
        handler.post(object : Runnable {
            override fun run() {
                val hours = seconds/3600
                val minutes = (seconds%3600) / 60
                val secs = seconds%60

                val time = String.format("%02d:%02d:%02d",hours,minutes,secs)
                tvTimer.text = time

                if(running){
                    seconds++
                }
                handler.postDelayed(this, 1000)
            }
        })
    }
}