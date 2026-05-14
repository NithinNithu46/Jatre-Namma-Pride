package com.jatrenamma.app.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.jatrenamma.app.data.mapper.toDomain
import com.jatrenamma.app.data.remote.dto.MapMarkerDto
import com.jatrenamma.app.domain.model.MapMarkerItem
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.repository.MapRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MapRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : MapRepository {

    companion object {
        private const val COLLECTION = "map_markers"
    }

    override fun getMapMarkers(): Flow<Resource<List<MapMarkerItem>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = firestore.collection(COLLECTION)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    Timber.e(error, "Error fetching map markers")
                    trySend(Resource.Error(error.message ?: "Unknown error", error))
                    return@addSnapshotListener
                }
                val markers = snapshot?.documents?.mapNotNull { doc ->
                    runCatching { doc.toObject(MapMarkerDto::class.java)?.toDomain() }
                        .onFailure { Timber.e(it, "Error mapping marker ${doc.id}") }
                        .getOrNull()
                } ?: emptyList()
                trySend(Resource.Success(markers))
            }
        awaitClose { listener.remove() }
    }
}
