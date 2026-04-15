package com.example.todolist.data.repository

import com.example.todolist.data.local.TaskDao
import com.example.todolist.model.Task
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class TaskRepository(private val taskDao: TaskDao) {

    val allTasks: Flow<List<Task>> = taskDao.getAllTasks()

    fun getTaskById(taskId: Int): Flow<Task?> {
        return taskDao.getTaskById(taskId)
    }

    suspend fun insert(task: Task) {
        taskDao.insertTask(task)
    }

    suspend fun update(task: Task) {
        taskDao.updateTask(task)
    }

    suspend fun delete(task: Task) {
        taskDao.deleteTask(task)
    }

    suspend fun toggleTaskDone(task: Task) {
        val updatedTask = task.copy(isDone = !task.isDone)
        taskDao.updateTask(updatedTask)
    }
}
