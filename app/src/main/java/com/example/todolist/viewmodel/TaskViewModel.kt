package com.example.todolist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.data.repository.TaskRepository
import com.example.todolist.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.time.LocalDate

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    // On récupère le Flow de tâches depuis le repository
    val tasks: Flow<List<Task>> = repository.allTasks

    fun addTask(title: String, description: String = "", dateDebut: LocalDate = LocalDate.now(), dateFin: LocalDate = LocalDate.now().plusDays(1)) {
        viewModelScope.launch {
            val newTask = Task(
                title = title,
                description = description,
                dateDebut = dateDebut,
                dateFin = dateFin,
                isDone = false
            )
            repository.insert(newTask)
        }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch {
            repository.update(task)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            repository.delete(task)
        }
    }

    fun toggleTaskDone(task: Task) {
        viewModelScope.launch {
            repository.toggleTaskDone(task)
        }
    }
}
