package com.example.e_commerceapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.e_commerceapp.databinding.ActivityRegisterBinding
import com.google.firebase.auth.FirebaseAuth

class RegisterActivity : AppCompatActivity() {

    private  lateinit var bindingRegister: ActivityRegisterBinding

    private lateinit var auth: FirebaseAuth

    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        bindingRegister = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(bindingRegister.root)

        auth = FirebaseAuth.getInstance()
        sessionManager = SessionManager(this)

        bindingRegister.btnRegister.setOnClickListener {
            val email = bindingRegister.etEmail.text.toString()
            val password = bindingRegister.etPassword.text.toString()

            register(email,password)
        }
    }


    private fun register(email: String, password: String){
        auth.createUserWithEmailAndPassword(email,password)
            .addOnSuccessListener {
                Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener {
                Toast.makeText(this, it.message, Toast.LENGTH_SHORT).show()
            }
    }
}