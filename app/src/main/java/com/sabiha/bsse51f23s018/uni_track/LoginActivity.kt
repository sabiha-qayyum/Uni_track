package com.sabiha.bsse51f23s018.uni_track

import android.app.AlertDialog
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Firebase init
        auth = FirebaseAuth.getInstance()

        // SharedPreferences init
        sharedPreferences = getSharedPreferences("login", MODE_PRIVATE)

        // UI elements
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val rememberMe = findViewById<CheckBox>(R.id.rememberMe)
        val loginBtn = findViewById<Button>(R.id.btn_login)
        val createAccount = findViewById<TextView>(R.id.create_act)
        val forgotPassword = findViewById<TextView>(R.id.forget_password)

        // "Remember me" agar pehle save kia hua tha
        val savedEmail = sharedPreferences.getString("email", "")
        val savedPass = sharedPreferences.getString("password", "")
        val isRemembered = sharedPreferences.getBoolean("remember", false)

        if (isRemembered) {
            email.setText(savedEmail)
            password.setText(savedPass)
            rememberMe.isChecked = true
        }

        // LOGIN Button Click
        loginBtn.setOnClickListener {
            val emailInput = email.text.toString()
            val passwordInput = password.text.toString()

            if (emailInput.isEmpty() || passwordInput.isEmpty()) {
                Toast.makeText(this, "Email or Password required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(emailInput, passwordInput)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        // Remember Me
                        if (rememberMe.isChecked) {
                            sharedPreferences.edit().apply {
                                putString("email", emailInput)
                                putString("password", passwordInput)
                                putBoolean("remember", true)
                                apply()
                            }
                        } else {
                            sharedPreferences.edit().clear().apply()
                        }

                        // Move to MainActivity
                        val intent = Intent(this, HomepageActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(this, "Login Failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                    }
                }
        }

        // SIGNUP link
        createAccount.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }

        // Forgot Password
        forgotPassword.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Reset Password")

            val input = EditText(this)
            input.hint = "Enter your email"
            builder.setView(input)

            builder.setPositiveButton("Reset") { _, _ ->
                val resetEmail = input.text.toString()
                if (resetEmail.isNotEmpty()) {
                    auth.sendPasswordResetEmail(resetEmail)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                Toast.makeText(this, "Reset email sent", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(this, "Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                            }
                        }
                } else {
                    Toast.makeText(this, "Email cannot be empty", Toast.LENGTH_SHORT).show()
                }
            }

            builder.setNegativeButton("Cancel", null)
            builder.show()
        }
    }
}
