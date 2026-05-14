package com.jatrenamma.app.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.jatrenamma.app.data.mapper.toDomain
import com.jatrenamma.app.data.remote.dto.EventDto
import com.jatrenamma.app.domain.model.Event
import com.jatrenamma.app.domain.model.EventStatus
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.repository.EventRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EventRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : EventRepository {

    companion object {
        private const val COLLECTION = "events"
    }

    override fun getEvents(): Flow<Resource<List<Event>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = firestore.collection(COLLECTION)
            .orderBy("start_time", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    Timber.e(error, "Error fetching events")
                    trySend(Resource.Error(error.message ?: "Unknown error", error))
                    return@addSnapshotListener
                }
                val events = snapshot?.documents?.mapNotNull { doc ->
                    runCatching { doc.toObject(EventDto::class.java)?.toDomain() }
                        .onFailure { Timber.e(it, "Error mapping event ${doc.id}") }
                        .getOrNull()
                } ?: emptyList()
                trySend(Resource.Success(events))
            }
        awaitClose { listener.remove() }
    }

    override fun getOngoingEvents(): Flow<Resource<List<Event>>> =
        getEvents().map { resource ->
            when (resource) {
                is Resource.Success -> Resource.Success(
                    resource.data.filter { it.status == EventStatus.ONGOING }
                )
                else -> resource
            }
        }

    override suspend fun getEventById(id: String): Resource<Event> {
        return try {
            val doc = firestore.collection(COLLECTION).document(id).get().await()
            val event = doc.toObject(EventDto::class.java)?.toDomain()
            if (event != null) Resource.Success(event)
            else Resource.Error("Event not found")
        } catch (e: Exception) {
            Timber.e(e, "Error fetching event $id")
            Resource.Error(e.message ?: "Unknown error", e)
        }
    }
}
