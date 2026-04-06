package com.ourpath.learn.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.ourpath.learn.data.model.ToDoTask
import kotlinx.coroutines.flow.Flow
import java.nio.file.Files.delete

@Dao
interface ToDoDao {

    @Query("select * from `todo-table` order by id asc")
    fun getAllTasks(): Flow<List<ToDoTask>>

    @Query("select * from `todo-table` where id =:taskId")
    fun getSelectedTask(taskId: String): Flow<ToDoTask>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addTask(toDoTask: ToDoTask)

    @Update
    suspend fun updateTask(toDoTask: ToDoTask)

    @Delete
    suspend fun deleteTask(toDoTask: ToDoTask)

    @Query("delete from `todo-table`")
    suspend fun deleteAllTask()

    @Query("select * from `todo-table`where title like :searchQuery or description like :searchQuery")
    fun search(searchQuery: String): Flow<List<ToDoTask>>

    @Query("select * from `todo-table` order by case when priority like 'L%' then 1 when priority like 'M%' then 2 when priority like 'H%' then 3 end")
    fun sortByLowPriority(): Flow<List<ToDoTask>>

    @Query("select * from `todo-table` order by case when priority like 'H%' then 1 when priority like 'M%' then 2 when priority like 'L%' then 3 end")
    fun sortByHighPriority(): Flow<List<ToDoTask>>

}