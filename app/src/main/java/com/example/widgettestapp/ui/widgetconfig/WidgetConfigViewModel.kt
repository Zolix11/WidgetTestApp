package com.example.widgettestapp.ui.widgetconfig

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.widgettestapp.data.WidgetConfigDataModel
import com.example.widgettestapp.data.WidgetConfigRepository
import com.example.widgettestapp.widget.worker.EmojiWorker
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class WidgetConfigViewModel(
    private val context: Application,
    private val widgetId: Int,
    private val widgetConfigRepository: WidgetConfigRepository,
) : ViewModel() {

    val state: Flow<UiState> = widgetConfigRepository
        .subscribe()
        .map { configs ->
            val configsWithSelection = configs.map { config ->
                config to (config.widgetId == widgetId)
            }
            UiState(
                widgetId,
                configsWithSelection,
            )
        }

    fun changeValue(value: String) {
        viewModelScope.launch {
            widgetConfigRepository.updateConfig(
                WidgetConfigDataModel(
                    widgetId,
                    value
                )
            )
            EmojiWorker.enqueue(widgetId,context,  force = true)
        }
    }
}

data class UiState(
    val widgetId : Int,
    val configs : List<Pair<WidgetConfigDataModel, Boolean>>,
)