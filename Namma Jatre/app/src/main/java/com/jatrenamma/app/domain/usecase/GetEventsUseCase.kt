package com.jatrenamma.app.domain.usecase

import com.jatrenamma.app.domain.model.Event
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.repository.EventRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetEventsUseCase @Inject constructor(
    private val repository: EventRepository
) {
    operator fun invoke(): Flow<Resource<List<Event>>> = repository.getEvents()
}
