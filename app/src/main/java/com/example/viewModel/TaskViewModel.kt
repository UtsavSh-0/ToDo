

package com.example.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.room_database.TaskItem
import com.example.todoapp.data.room_database.TasksDatabase
import com.example.todoapp.repository.TasksRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TasksViewModel(application: Application): AndroidViewModel(application) {
    private val dao= TasksDatabase.getDatabase(application).taskDao()
    private val repository= TasksRepository(dao)
    val allTasks: StateFlow<List<TaskItem>> = repository.getAllTasks()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )
    fun addTask(task:TaskItem){
        viewModelScope.launch {
            repository.insert(task)
        }
    }
    fun updateTask(task: TaskItem){
        viewModelScope.launch{
            repository.update(task )
        }
    }
    fun deleteTask(task: TaskItem){
        viewModelScope.launch{
            repository.delete(task)
        }
    }
}