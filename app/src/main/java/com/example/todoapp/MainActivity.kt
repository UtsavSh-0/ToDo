package com.example.todoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.todoapp.ui.screens.ToDoListScreen
import com.example.todoapp.ui.theme.ToDoAppTheme
import com.example.viewModel.TaskViewModelFactory
import com.example.viewModel.TasksViewModel

class MainActivity : ComponentActivity() {
    private val videoModel: TasksViewModel by viewModels(){
        TaskViewModelFactory(application)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ToDoAppTheme {
                ToDoListScreen(videoModel)
            }
        }
    }
}
