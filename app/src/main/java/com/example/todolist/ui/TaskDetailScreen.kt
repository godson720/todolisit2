package com.example.todolist.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.todolist.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetailScreen(
    navController: NavController,
    taskId: Int,
    viewModel: TaskViewModel
) {
    // On récupère la tâche spécifique depuis le repository via le ViewModel
    // Note: On utilise un Flow pour que l'UI se mette à jour si la tâche change
    val taskState by viewModel.getTaskById(taskId).collectAsState(initial = null)

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(text = "Détail de la tâche") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            taskState?.let { task ->
                Text(
                    text = "Titre : ${task.title}",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Description :",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = task.description.ifBlank { "Aucune description" },
                    style = MaterialTheme.typography.bodyLarge
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Statut : ${if (task.isDone) "Terminée ✅" else "En cours ⏳"}")
                        Text(text = "Date de début : ${task.dateDebut}")
                        Text(text = "Date de fin : ${task.dateFin}")
                    }
                }
            } ?: run {
                // Si la tâche n'est pas encore chargée ou introuvable
                Text(text = "Chargement de la tâche $taskId...")
            }

            Spacer(modifier = Modifier.height(24.dp))
            
            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Retour à la liste")
            }
        }
    }
}
