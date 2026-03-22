package com.example.todo

import android.os.Bundle
import android.widget.Button
import android.util.Log
import android.widget.EditText
import androidx.activity.ComponentActivity
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.todo.ui.theme.TodoTheme

class MainActivity : ComponentActivity() {
    private lateinit var buttonId: Button // add button
    private lateinit var textBoxId: EditText // id of text box
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        buttonId = findViewById(R.id.buttonId)
        textBoxId = findViewById(R.id.textBoxId)

        buttonId.setOnClickListener {
            val task = textBoxId.text.toString()
            Log.d("MainActivity", task)
            Log.d("MainActivity", "button is hit")        }
    }
}
