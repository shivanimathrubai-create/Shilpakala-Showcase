package com.example.shilpakala1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    lateinit var emailEditText: EditText
    lateinit var passwordEditText: EditText
    lateinit var loginButton: Button

    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        emailEditText = findViewById(R.id.emailEditText)
        passwordEditText = findViewById(R.id.passwordEditText)
        loginButton = findViewById(R.id.loginButton)

        loginButton.setOnClickListener {

            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

            if (email.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please enter all fields",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(this) { task ->

                        if (task.isSuccessful) {

                            Toast.makeText(
                                this,
                                "Login Successful",
                                Toast.LENGTH_SHORT
                            ).show()

                            val intent =
                                Intent(this, MainActivity::class.java)

                            startActivity(intent)
                            finish()

                        } else {

                            auth.createUserWithEmailAndPassword(email, password)
                                .addOnCompleteListener(this) { registerTask ->

                                    if (registerTask.isSuccessful) {

                                        Toast.makeText(
                                            this,
                                            "Account Created Successfully",
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        val intent = Intent(
                                            this,
                                            MainActivity::class.java
                                        )

                                        startActivity(intent)
                                        finish()

                                    } else {

                                        Toast.makeText(
                                            this,
                                            registerTask.exception?.message.toString(),
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                }
                        }
                    }
            }
        }
    }
}