package com.example.revision

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }//viewcompat
        //code vvv
        var userMin: Int
        var userMax: Int
        var randomNum: Int
        var userName: String
        var isValid: Boolean
        var numbers: MutableList<Int>

        val edtUserName = findViewById<EditText>(R.id.edtuserName)
        val edtUserMin = findViewById<EditText>(R.id.edtUserMin)
        val edtUserMax = findViewById<EditText>(R.id.edtUserMax)
        val edtRandomNum = findViewById<EditText>(R.id.edtRandomNum)
        val btnContinue = findViewById<Button>(R.id.btnContinue)
        numbers = mutableListOf()

        btnContinue.setOnClickListener {
            isValid = true
            Log.d("btnContinue", "Button pressed")
            if(edtUserName.text.isEmpty())
            {
                edtUserName.setError("Empty field")
                edtUserName.error
                isValid = false
            }
            if(edtUserMin.text.isEmpty() || edtUserMax.text.isEmpty())
            {
                edtUserMin.setError("Numeric field cannot be empty")
                edtUserMin.error
                edtUserMax.setError("Numeric field cannot be empty")
                edtUserMax.error
                isValid = false
            }
            else if(edtUserMin.text.toString().toIntOrNull() == null ||
                edtUserMax.text.toString().toIntOrNull() == null)
            {
                edtUserMin.setError("Numeric field must be a number")
                edtUserMin.error
                edtUserMax.setError("Numeric field must be a number")
                edtUserMax.error
                isValid = false
            }
            if(isValid)
            {
                userName = edtUserName.text.toString()
                userMin = edtUserMin.text.toString().toInt()
                userMax = edtUserMax.text.toString().toInt()

                randomNum = (userMin..userMax).random()

                numbers.add(randomNum)
                numbers.sort()
                edtRandomNum.setText(numbers.toString())
            }
        }

        //code ^^^
    }//oncreate
}//mainactivity