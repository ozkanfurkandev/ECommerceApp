package com.example.trade.ui.login

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.trade.R

class LoginFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_login, container, false)
        val editEmail = view.findViewById<EditText>(R.id.edit_email)
        val editPassword = view.findViewById<EditText>(R.id.edit_password)
        val buttonLogin = view.findViewById<Button>(R.id.button_login)

        buttonLogin.setOnClickListener {
            val email = editEmail.text.toString().trim()
            val password = editPassword.text.toString().trim()
            if (email.isNotEmpty() && password.isNotEmpty()) {
                // Basit doğrulama, gerçek projede API ile yapılmalı
                val userId = email.hashCode().toString() // Dummy userId
                val prefs = requireContext().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
                prefs.edit().putString("user_id", userId).apply()
                Toast.makeText(requireContext(), "Giriş başarılı", Toast.LENGTH_SHORT).show()
                findNavController().navigate(R.id.action_loginFragment_to_homeFragment)
            } else {
                Toast.makeText(requireContext(), "Email ve şifre girin", Toast.LENGTH_SHORT).show()
            }
        }
        return view
    }
} 