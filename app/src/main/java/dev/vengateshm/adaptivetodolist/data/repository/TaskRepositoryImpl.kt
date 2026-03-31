package dev.vengateshm.adaptivetodolist.data.repository

import dev.vengateshm.adaptivetodolist.data.local.TaskDao
import dev.vengateshm.adaptivetodolist.data.local.TaskEntity
import kotlinx.coroutines.flow.Flow

class TaskRepositoryImpl(private val taskDao: TaskDao) : TaskRepository {
    override fun getAllTasks(): Flow<List<TaskEntity>> = taskDao.getAllTasks()
    override suspend fun insertTask(task: TaskEntity) = taskDao.insertTask(task)
    override suspend fun updateTask(task: TaskEntity) = taskDao.updateTask(task)
    override suspend fun deleteTask(task: TaskEntity) = taskDao.deleteTask(task)
    override suspend fun getTaskById(id: Int): TaskEntity? = taskDao.getTaskById(id)
}
