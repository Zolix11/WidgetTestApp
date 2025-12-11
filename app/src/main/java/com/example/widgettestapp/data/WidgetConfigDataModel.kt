package com.example.widgettestapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Entity
@Serializable
data class WidgetConfigDataModel(
    @PrimaryKey(autoGenerate = false)
    val widgetId: Int,
    val emoji: String
)
