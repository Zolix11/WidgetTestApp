package com.example.widgettestapp.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy

interface BaseDao<T> {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(item: T)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveAll(items: List<T>)

    @Delete
    suspend fun delete(item: T)
}

@Dao
interface WidgetDao : BaseDao<WidgetConfigDataModel> {

    @Transaction
    @Query("SELECT * FROM $TABLE_NAME")
    fun findAll(): Flow<List<WidgetConfigDataModel>>

    @Query("DELETE FROM $TABLE_NAME WHERE widgetId = :id")
    suspend fun deleteById(id: Int)

    companion object {
        private const val TABLE_NAME = "WidgetConfigDataModel"
    }
}