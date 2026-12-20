package com.example.viewModel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class TaskViewModelFactory(private val application: Application): ViewModelProvider.Factory {
    override fun <T: ViewModel>create(modelClass: Class<T>):T{
        if(modelClass.isAssignableFrom(TasksViewModel::class.java)){
            @Suppress("UNCHECKED_CAST")
            return TasksViewModel(application) as T
        }
        throw IllegalArgumentException("Unkown ViewModel Class")

    }
}