package com.example.widgettestapp.widget.worker

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.example.widgettestapp.data.WidgetConfigDataModel
import com.example.widgettestapp.data.WidgetConfigRepository
import com.example.widgettestapp.widget.EmojiWidget
import com.example.widgettestapp.widget.EmojiWidgetState
import com.example.widgettestapp.widget.EmojiWidgetStateDefinition
import com.example.widgettestapp.widget.toAppWidgetId
import kotlinx.coroutines.flow.first

class EmojiWorker(
    private val context: Context,
    private val workerParams: WorkerParameters,
    private val widgetConfigRepository: WidgetConfigRepository,
) : CoroutineWorker(context, params = workerParams) {
    override suspend fun doWork(): Result {
        val glanceIdInt = inputData.getInt("glance_id", -1)

        if (glanceIdInt == -1) {
            Result.success()
        }
        // Only update this specific widget
        val manager = GlanceAppWidgetManager(context)
        val ids = manager.getGlanceIds(EmojiWidget::class.java)
        val widgetToUpdate =
            ids.find { it.toAppWidgetId(context) == glanceIdInt } ?: return Result.success()

        return try {
            setWidgetState(widgetToUpdate, EmojiWidgetState.Loading)
            // Update state with new data

            val currentConfigs = widgetConfigRepository.subscribe().first()
            val currentState = currentConfigs.firstOrNull { config ->
                config.widgetId == glanceIdInt
            }
            val newState =
                if (currentState != null) {
                    EmojiWidgetState.HasConfig(currentState)
                } else {
                    widgetConfigRepository.addConfig(
                        WidgetConfigDataModel(
                            glanceIdInt,
                            "NEW emoji config"
                        )
                    )
                    val newConfig = widgetConfigRepository.subscribe().first()
                    val newState = newConfig.firstOrNull { config ->
                        config.widgetId == glanceIdInt
                    }
                    if (newState != null) {
                        EmojiWidgetState.HasConfig(newState)
                    } else {
                        EmojiWidgetState.Default("default")
                    }
                }

            setWidgetState(widgetToUpdate, newState)
            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
    }

    private suspend fun setWidgetState(glanceId: GlanceId, newState: EmojiWidgetState) {
        updateAppWidgetState(
            context = context,
            definition = EmojiWidgetStateDefinition,
            glanceId = glanceId,
            updateState = { newState }
        )
        EmojiWidget().update(context, glanceId)
    }

    companion object {

        fun enqueue(glanceId: Int, context: Context, force: Boolean = false) {
            val manager = WorkManager.getInstance(context)

            // Create input data
            val inputData = workDataOf(
                "glance_id" to glanceId
            )

            val request = OneTimeWorkRequestBuilder<EmojiWorker>()
                .setInputData(inputData)
                .build()

            val workPolicy = if (force) ExistingWorkPolicy.REPLACE
            else ExistingWorkPolicy.KEEP

            manager.enqueueUniqueWork(
                "EmojiWorker-$glanceId",
                workPolicy,
                request
            )
        }

        fun cancel(glanceId: Int, context: Context) {
            WorkManager.getInstance(context)
                .cancelUniqueWork("${EmojiWorker::class.java.simpleName}_$glanceId")
        }
    }
}