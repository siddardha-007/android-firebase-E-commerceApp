package com.example.e_commerceapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.e_commerceapp.databinding.ActivityLoginBinding
import com.example.e_commerceapp.databinding.ActivityMainBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private  lateinit var bindingLogin: ActivityLoginBinding

    private lateinit var sessionManager: SessionManager

    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindingLogin = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(bindingLogin.root)

        auth = FirebaseAuth.getInstance()
        sessionManager = SessionManager(this)

        bindingLogin.btnLogin.setOnClickListener {
            val email = bindingLogin.etEmail.text.toString()
            val password = bindingLogin.etPassword.text.toString()
            login(email,password)
        }

        bindingLogin.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun login(email: String, password: String){
        auth.signInWithEmailAndPassword(email,password)
            .addOnSuccessListener {
                sessionManager.saveLoginState(true)

                Toast.makeText(this,"Login successful", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, DashboardActivity::class.java))

                finish()
            }
            .addOnFailureListener {
                Toast.makeText(this,"Login failed", Toast.LENGTH_SHORT).show()
            }
    }
}