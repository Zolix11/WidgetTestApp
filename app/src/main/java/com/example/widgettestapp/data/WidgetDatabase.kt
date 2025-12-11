package com.example.widgettestapp.data

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor

@Database(
    entities = [
        WidgetConfigDataModel::class
    ],
    version = 1
)
abstract class WidgetDatabase : RoomDatabase() {

    abstract fun widgetDao() : WidgetDao
}