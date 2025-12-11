package com.example.widgettestapp.widget

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.Serializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import java.io.InputStream
import java.io.OutputStream

object EmojiWidgetStateSerializer : Serializer<EmojiWidgetState> {
    override val defaultValue: EmojiWidgetState
        get() = EmojiWidgetState.Default("🙈")

    override suspend fun readFrom(input: InputStream): EmojiWidgetState = try {
        Json.decodeFromString(
            EmojiWidgetState.serializer(),
            input.readBytes().decodeToString()
        )
    } catch (exception: SerializationException) {
        throw CorruptionException("Could not read weather data: ${exception.message}")
    }

    override suspend fun writeTo(
        t: EmojiWidgetState,
        output: OutputStream
    ) {
        output.use {
            it.write(
                Json.encodeToString(EmojiWidgetState.serializer(), t).encodeToByteArray()
            )
        }
    }

}