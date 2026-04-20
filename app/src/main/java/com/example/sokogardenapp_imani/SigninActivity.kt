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

class SigninActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val signinButton = findViewById<Button>(R.id.login)

//        Making signin request to verify user
        signinButton.setOnClickListener {
//            getting user details
            val data = RequestParams()
            data.put("email",email.text.toString())
            data.put("password",password.text.toString())

//            making actual request
            val api_url = "https://imanihyrax.alwaysdata.net/api/signin"
            val helper = ApiHelper(applicationContext)
            helper.post_login(api_url,data)
        }
        val signupActivity=findViewById<Button>(R.id.signup)
        signupActivity.setOnClickListener {
            val intent= Intent(applicationContext, SignupActivity::class.java)
            startActivity(intent)
        }
    }
}