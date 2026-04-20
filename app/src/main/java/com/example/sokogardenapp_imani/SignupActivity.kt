package com.example.sokogardenapp_imani

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val username=findViewById<EditText>(R.id.username)
        val email=findViewById<EditText>(R.id.email)
        val phone=findViewById<EditText>(R.id.phone)
        val password=findViewById<EditText>(R.id.password)

        val signupButton=findViewById<Button>(R.id.signup)

        signupButton.setOnClickListener {
            val api_url="https://imanihyrax.alwaysdata.net/api/signup"
//            user  details
            val data= RequestParams()
            data.put("username",username.text.toString())
            data.put("email",email.text.toString())
            data.put("phone",phone.text.toString())
            data.put("password",password.text.toString())
//            making actual request to signup a user
            val helper= ApiHelper(applicationContext)
            helper.post(api_url,data)

        }
        val signinActivity=findViewById<Button>(R.id.login)
        signinActivity.setOnClickListener {
            val intent= Intent(applicationContext, SigninActivity::class.java)
            startActivity(intent)

        }
    }
}