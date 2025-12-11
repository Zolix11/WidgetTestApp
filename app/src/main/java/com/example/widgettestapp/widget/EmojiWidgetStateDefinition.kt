package com.example.widgettestapp.widget

import android.content.Context
import androidx.datastore.core.CorruptionException
import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.Serializer
import androidx.datastore.dataStore
import androidx.datastore.dataStoreFile
import androidx.glance.state.GlanceStateDefinition
import kotlinx.serialization.SerializationException
import java.io.File
import java.io.InputStream
import java.io.OutputStream

object EmojiWidgetStateDefinition : GlanceStateDefinition<EmojiWidgetState> {

    private const val DATA_STORE_FILENAME_PREFIX = "emojiwidget_"

    override suspend fun getDataStore(
        context: Context,
        fileKey: String
    ): DataStore<EmojiWidgetState> {
        // Create a separate DataStore instance for each widget (fileKey is unique per glanceId)
        return DataStoreFactory.create(
            serializer = EmojiWidgetStateSerializer
        ) {
            context.dataStoreFile("$DATA_STORE_FILENAME_PREFIX$fileKey")
        }
    }

    override fun getLocation(context: Context, fileKey: String): File {
        return context.dataStoreFile("$DATA_STORE_FILENAME_PREFIX$fileKey")
    }
}
