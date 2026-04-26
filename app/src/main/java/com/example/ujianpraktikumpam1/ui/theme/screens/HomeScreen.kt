package com.example.ujianpraktikumpam1.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ujianpraktikumpam1.model.TodoItem
import com.example.ujianpraktikumpam1.viewmodel.TodoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: TodoViewModel,
    onNavigateToDetail: (TodoItem) -> Unit,
    onNavigateToDashboard: () -> Unit
) {

    var taskTitle by remember { mutableStateOf("") }
    var taskDesc by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("My To-Do List", fontWeight = FontWeight.Bold) },

                navigationIcon = {
                    TextButton(onClick = onNavigateToDashboard) {
                        Text("Halaman")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {

            OutlinedTextField(
                value = taskTitle,
                onValueChange = { taskTitle = it },
                label = { Text("Judul Tugas") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = taskDesc,
                onValueChange = { taskDesc = it },
                label = { Text("Deskripsi") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    if (taskTitle.isNotBlank()) {
                        viewModel.addTodo(taskTitle, taskDesc)
                        taskTitle = ""
                        taskDesc = ""
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
            ) { Text("Tambah Tugas") }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(viewModel.todoList) { task ->
                    TodoRow(
                        task = task,
                        onItemClick = { onNavigateToDetail(task) },
                        onDeleteClick = { viewModel.deleteTodo(task.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun TodoRow(task: TodoItem, onItemClick: () -> Unit, onDeleteClick: () -> Unit) {
    Card(
        onClick = onItemClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (task.isCompleted) Color(0xFFE0E0E0) else MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = task.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    text = if (task.isCompleted) "Selesai" else "Belum Selesai",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (task.isCompleted) Color.Gray else MaterialTheme.colorScheme.primary
                )
            }

            TextButton(onClick = onDeleteClick) {
                Text(text = "Hapus", color = Color.Red, fontWeight = FontWeight.Bold)
            }
        }
    }
}