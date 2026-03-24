package com.example.mvpapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(), LoginView {

    private lateinit var userTxt: EditText
    private lateinit var pwordTxt: EditText
    private lateinit var loginBtn: Button
    private lateinit var presenter: LoginPresenterInterface

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        userTxt = findViewById(R.id.userTxt)
        pwordTxt = findViewById(R.id.pwordTxt)
        loginBtn = findViewById(R.id.loginBtn)

        presenter = LoginPresenter(this)

        loginBtn.setOnClickListener {
            presenter.onLoginBtnClicked(
                userTxt.text.toString(),
                pwordTxt.text.toString()
            )
        }
    }

    override fun showSuccessMessage() {
        Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()
    }

    override fun showErrorMessage() {
        Toast.makeText(this, "Invalid Credentials", Toast.LENGTH_SHORT).show()
    }
}
