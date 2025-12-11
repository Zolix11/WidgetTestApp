package com.example.widgettestapp.widget

import com.example.widgettestapp.data.WidgetConfigDataModel
import kotlinx.serialization.Serializable

@Serializable
sealed class EmojiWidgetState {
    @Serializable
    data object Loading : EmojiWidgetState()

    @Serializable
    data class HasConfig(val widgetConfigDataModel: WidgetConfigDataModel) : EmojiWidgetState()

    @Serializable
    data class Default(val emoji : String) : EmojiWidgetState()
}