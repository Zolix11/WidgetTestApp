package com.example.widgettestapp.data

import kotlinx.coroutines.flow.Flow

interface WidgetConfigRepository {

    fun subscribe() : Flow<List<WidgetConfigDataModel>>

    suspend fun addConfig(configDataModel: WidgetConfigDataModel)

    suspend fun deleteConfig(configDataModel: WidgetConfigDataModel)

    suspend fun updateConfig(configDataModel: WidgetConfigDataModel)
}

class WidgetConfigRepositoryImpl(
    val widgetDao: WidgetDao
) : WidgetConfigRepository{
    override fun subscribe(): Flow<List<WidgetConfigDataModel>> = widgetDao.findAll()

    override suspend fun addConfig(configDataModel: WidgetConfigDataModel) {
        widgetDao.save(configDataModel)
    }

    override suspend fun deleteConfig(configDataModel: WidgetConfigDataModel) {
        widgetDao.deleteById(configDataModel.widgetId)
    }

    override suspend fun updateConfig(configDataModel: WidgetConfigDataModel) {
        widgetDao.deleteById(configDataModel.widgetId)
        widgetDao.save(configDataModel)
    }
}
