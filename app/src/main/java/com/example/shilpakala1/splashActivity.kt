package com.example.shilpakala1

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        Handler(Looper.getMainLooper()).postDelayed({

            // GO DIRECTLY TO MAIN SCREEN
            startActivity(Intent(this, LoginActivity::class.java))
            finish()

        }, 2000)
    }
}