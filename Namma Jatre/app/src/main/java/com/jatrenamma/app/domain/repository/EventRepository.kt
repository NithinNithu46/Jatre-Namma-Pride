package com.jatrenamma.app.domain.repository

import com.jatrenamma.app.domain.model.Event
import com.jatrenamma.app.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface EventRepository {
    fun getEvents(): Flow<Resource<List<Event>>>
    fun getOngoingEvents(): Flow<Resource<List<Event>>>
    suspend fun getEventById(id: String): Resource<Event>
}
