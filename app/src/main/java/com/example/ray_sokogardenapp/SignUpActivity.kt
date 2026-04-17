package com.example.ray_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //code comes here

        val phoneEditText: EditText=findViewById(R.id.phone)
        val emailEditText: EditText=findViewById(R.id.email)
        val usernameEditText: EditText=findViewById(R.id.username)
        val passwordEditText: EditText=findViewById(R.id.password)
        //sign in and up
       val signUp: Button=findViewById(R.id.Signup_btn)
        val signIn: TextView=findViewById(R.id.signin_txt)


        //intent go to signin activity
        signIn.setOnClickListener {
            val intent= Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }
        //END OD SIGNIN INTENT

        //HANDLE SIGHUP
        signUp.setOnClickListener {
            val userData= RequestParams()

            //retrieve data from views
            val username=usernameEditText.text.toString()
            val email=emailEditText.text.toString()
            val password=passwordEditText.text.toString()
            val phone=phoneEditText.text.toString()

            // add data to variable(CONTAINER) APPEND---PUT
           if(username !="" && email !=""&& phone !=""&& password !=""){
               userData.put("username",username)
               userData.put("password",password)
               userData.put("email",email)
               userData.put("phone",phone)
               //API SIGN UP END POINT WHERE BEING SENT
               val api="https://kmuturi.alwaysdata.net/api/signup"
               //call API HELPER WHICH SENDS THE DATA
               val helper= ApiHelper(applicationContext)
               helper.post(api,userData)

           }else{
               Toast.makeText(applicationContext,"please fill out the form", Toast.LENGTH_SHORT)
           }
        }

    }
}