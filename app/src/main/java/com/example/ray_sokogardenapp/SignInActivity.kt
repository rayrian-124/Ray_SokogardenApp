package com.example.ray_sokogardenapp

import android.app.Application
import android.content.Intent
import android.os.Bundle
import android.service.autofill.UserData
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams
import kotlin.math.sign

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // code comes here
        //variables

        val emailEditText: EditText=findViewById(R.id.email)
        val passwordEditText=findViewById<EditText>(R.id.password)
        val  loginBtn=findViewById(R.id.login_btn)as Button
        val signUpText: TextView=findViewById(R.id.signup_text)
        //intent
        signUpText.setOnClickListener{
            val intent= Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)

            }

        //handle login
        loginBtn.setOnClickListener {
            //create user data
            val userData = RequestParams()
            //retrieve data from views
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()
            // ads email and password to user data
            if (email != "" && password != "") {
                userData.put("email", email)
                userData.put("password", password)

                //api signin endpoint
                val api = "https://kmuturi.alwaysdata.net/api/signin"
                //send data to API
                val helper = ApiHelper(applicationContext)
                helper.post_login(api, userData)
            }else{
                Toast.makeText(applicationContext,"please fill out the form completely", Toast.LENGTH_SHORT)
            }

        }
    }
}