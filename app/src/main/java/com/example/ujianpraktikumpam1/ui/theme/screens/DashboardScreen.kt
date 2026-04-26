package com.example.ujianpraktikumpam1.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ujianpraktikumpam1.viewmodel.TodoViewModel

@Composable
fun DashboardScreen(viewModel: TodoViewModel, onNavigateToHome: () -> Unit) {
    val totalTugas = viewModel.todoList.size
    val tugasSelesai = viewModel.todoList.count { it.isCompleted }
    val tugasBelum = totalTugas - tugasSelesai

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "To-Do List Vizie",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))


        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Total Todo : $totalTugas",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Todo yg Selesai: $tugasSelesai",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Todo yg Belum : $tugasBelum",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = onNavigateToHome,
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Masuk ke Daftar Todo")
        }
    }
}