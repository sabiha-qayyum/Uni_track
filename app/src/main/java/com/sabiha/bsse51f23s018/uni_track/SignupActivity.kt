package com.sabiha.bsse51f23s018.uni_track

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class SignupActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var databaseReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        auth = FirebaseAuth.getInstance()
        databaseReference = FirebaseDatabase.getInstance().reference
        sharedPreferences = getSharedPreferences("login", MODE_PRIVATE)

        val username = findViewById<EditText>(R.id.username)
        val email = findViewById<EditText>(R.id.emailadress)
        val password = findViewById<EditText>(R.id.password)
        val confirmpassword = findViewById<EditText>(R.id.confirm_password)
        val button = findViewById<Button>(R.id.signup)
        val alreadyact = findViewById<TextView>(R.id.already_act)

        button.setOnClickListener {
            val name = username.text.toString()
            val emailField = email.text.toString()
            val passwordField = password.text.toString()
            val confirm = confirmpassword.text.toString()

            if (name.isEmpty() || emailField.isEmpty() || passwordField.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (passwordField != confirm) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(emailField, passwordField)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val userId = auth.currentUser?.uid
                        val userModel = UserModel(name, "", emailField, passwordField, confirm)

                        databaseReference.child("user").child(userId!!).setValue(userModel)
                            .addOnCompleteListener { dbtask ->
                                if (dbtask.isSuccessful) {
                                    sharedPreferences.edit().apply {
                                        putString("email", emailField)
                                        putString("password", passwordField)
                                        putBoolean("remember", true)
                                        putBoolean("flag",true)
                                        apply()
                                    }
                                    Toast.makeText(this, "Signup successful", Toast.LENGTH_SHORT).show()
                                    startActivity(Intent(this, HomepageActivity::class.java))
                                    finish()
                                } else {
                                    Toast.makeText(this, "Database error: ${dbtask.exception?.message}", Toast.LENGTH_LONG).show()
                                }
                            }
                    } else {
                        Toast.makeText(this, "Signup failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                    }
                }
        }

        alreadyact.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
