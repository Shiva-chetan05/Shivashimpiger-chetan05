package com.example.northstarlogin

import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.text.method.HideReturnsTransformationMethod
import android.util.Patterns
import android.app.Activity
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var statusMessage: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        emailInput = findViewById(R.id.email_input)
        passwordInput = findViewById(R.id.password_input)
        statusMessage = findViewById(R.id.status_message)

        findViewById<CheckBox>(R.id.show_password).setOnCheckedChangeListener { _, isChecked ->
            val cursorPosition = passwordInput.selectionStart
            passwordInput.transformationMethod = if (isChecked) {
                HideReturnsTransformationMethod.getInstance()
            } else {
                PasswordTransformationMethod.getInstance()
            }
            passwordInput.setSelection(cursorPosition.coerceAtLeast(0))
        }

        findViewById<Button>(R.id.login_button).setOnClickListener {
            validateForm()
        }

        findViewById<TextView>(R.id.forgot_password).setOnClickListener {
            Toast.makeText(this, R.string.forgot_password_message, Toast.LENGTH_SHORT).show()
        }

        findViewById<TextView>(R.id.create_account).setOnClickListener {
            Toast.makeText(this, R.string.create_account_message, Toast.LENGTH_SHORT).show()
        }
    }

    private fun validateForm() {
        val email = emailInput.text.toString().trim()
        val password = passwordInput.text.toString()

        emailInput.error = null
        passwordInput.error = null

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInput.error = getString(R.string.invalid_email)
            emailInput.requestFocus()
            statusMessage.text = getString(R.string.fix_form_message)
            return
        }

        if (password.length < MIN_PASSWORD_LENGTH) {
            passwordInput.error = getString(R.string.invalid_password)
            passwordInput.requestFocus()
            statusMessage.text = getString(R.string.fix_form_message)
            return
        }

        statusMessage.text = getString(R.string.backend_required_message)
    }

    private companion object {
        const val MIN_PASSWORD_LENGTH = 8
    }
}
