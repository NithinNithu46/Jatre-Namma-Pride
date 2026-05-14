package com.jatrenamma.app.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.jatrenamma.app.data.mapper.toDomain
import com.jatrenamma.app.data.remote.dto.StoryDto
import com.jatrenamma.app.domain.model.CulturalStory
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.repository.StoryRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StoryRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : StoryRepository {

    companion object {
        private const val COLLECTION = "cultural_stories"
    }

    override fun getStories(): Flow<Resource<List<CulturalStory>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = firestore.collection(COLLECTION)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    Timber.e(error, "Error fetching stories")
                    trySend(Resource.Error(error.message ?: "Unknown error", error))
                    return@addSnapshotListener
                }
                val stories = snapshot?.documents?.mapNotNull { doc ->
                    runCatching { doc.toObject(StoryDto::class.java)?.toDomain() }
                        .onFailure { Timber.e(it) }.getOrNull()
                } ?: emptyList()
                trySend(Resource.Success(stories))
            }
        awaitClose { listener.remove() }
    }

    override suspend fun getStoryById(id: String): Resource<CulturalStory> {
        return try {
            val doc = firestore.collection(COLLECTION).document(id).get().await()
            val story = doc.toObject(StoryDto::class.java)?.toDomain()
            if (story != null) Resource.Success(story)
            else Resource.Error("Story not found")
        } catch (e: Exception) {
            Timber.e(e, "Error fetching story $id")
            Resource.Error(e.message ?: "Unknown error", e)
        }
    }
}
