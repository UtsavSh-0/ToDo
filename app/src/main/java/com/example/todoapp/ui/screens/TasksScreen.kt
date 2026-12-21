
package com.example.todoapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoapp.data.room_database.TaskItem
import com.example.viewModel.TasksViewModel

@Composable
fun ToDoListScreen(viewModel: TasksViewModel) {

    val tasks by viewModel.allTasks.collectAsState()
    var taskToEdit by remember { mutableStateOf<TaskItem?>(null) }
    var showEditorDialog by remember { mutableStateOf(false) }

    if (showEditorDialog) {
        var taskNameText by remember(taskToEdit) { mutableStateOf(taskToEdit?.taskName ?: "") }

        AlertDialog(
            onDismissRequest = { showEditorDialog = false },
            title = { Text(text = if (taskToEdit == null) "Add New Task" else "Edit Task") },
            text = {
                OutlinedTextField(
                    value = taskNameText,
                    onValueChange = { taskNameText = it },
                    label = { Text("Task Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (taskNameText.isNotBlank()) {
                            if (taskToEdit == null) {
                                viewModel.addTask(TaskItem(taskName = taskNameText.trim()))
                            } else {
                                viewModel.updateTask(taskToEdit!!.copy(taskName = taskNameText.trim()))
                            }
                            showEditorDialog = false
                        }
                    }
                ) {
                    Text(text = if (taskToEdit == null) "Add" else "Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditorDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    taskToEdit = null
                    showEditorDialog = true
                },
                shape = RoundedCornerShape(20.dp),
                containerColor = Color(0xFF323529),
                contentColor = Color.White,
                elevation = FloatingActionButtonDefaults.elevation(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Tasks"
                )

                Text(
                    text = "New Tasks",
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
        ) {

            Text(
                text = "My Tasks",
                modifier = Modifier.padding(top = 32.dp),
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray
            )

            Text(
                text = "${tasks.filter { !it.isDone }.size} remaining today",
                color = Color.Gray
            )

            if (tasks.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No Tasks, Click + Button to add Tasks"
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(
                        items = tasks,
                        key = { it.id }
                    ) { task ->
                        ToDoItem(
                            item = task,
                            onEditClick = {
                                taskToEdit = task
                                showEditorDialog = true
                            },
                            onDeleteClick = { viewModel.deleteTask(task) },
                            onCheckChange = { checked ->
                                viewModel.updateTask(task.copy(isDone = checked))
                            }
                        )
                    }
                }
            }

        }
    }
}
