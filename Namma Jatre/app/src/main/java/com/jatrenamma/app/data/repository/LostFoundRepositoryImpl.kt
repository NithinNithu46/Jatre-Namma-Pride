package com.jatrenamma.app.data.repository

import android.net.Uri
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.storage.FirebaseStorage
import com.jatrenamma.app.data.mapper.toDomain
import com.jatrenamma.app.data.remote.dto.LostFoundDto
import com.jatrenamma.app.domain.model.LostFoundItem
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.repository.LostFoundRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import timber.log.Timber
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LostFoundRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val storage: FirebaseStorage
) : LostFoundRepository {

    companion object {
        private const val COLLECTION = "lost_found"
        private const val STORAGE_PATH = "lost_found_images"
    }

    override fun getLostFoundItems(): Flow<Resource<List<LostFoundItem>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = firestore.collection(COLLECTION)
            .orderBy("reported_at", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    Timber.e(error, "Error fetching lost/found items")
                    trySend(Resource.Error(error.message ?: "Unknown error", error))
                    return@addSnapshotListener
                }
                val items = snapshot?.documents?.mapNotNull { doc ->
                    runCatching { doc.toObject(LostFoundDto::class.java)?.toDomain() }
                        .onFailure { Timber.e(it, "Error mapping item ${doc.id}") }
                        .getOrNull()
                } ?: emptyList()
                trySend(Resource.Success(items))
            }
        awaitClose { listener.remove() }
    }

    override suspend fun reportLostItem(item: LostFoundItem, imageUri: Uri?): Resource<Unit> {
        return try {
            var imageUrl = ""
            if (imageUri != null) {
                val imageRef = storage.reference
                    .child("$STORAGE_PATH/${UUID.randomUUID()}.jpg")
                imageRef.putFile(imageUri).await()
                imageUrl = imageRef.downloadUrl.await().toString()
            }
            val dto = LostFoundDto(
                id = UUID.randomUUID().toString(),
                title = item.title,
                description = item.description,
                contactNumber = item.contactNumber,
                imageUrl = imageUrl,
                reportedAt = Timestamp.now(),
                status = item.status.name,
                type = item.type.name,
                reportedBy = item.reportedBy,
                lastSeenLocation = item.lastSeenLocation
            )
            firestore.collection(COLLECTION).document(dto.id).set(dto).await()
            Resource.Success(Unit)
        } catch (e: Exception) {
            Timber.e(e, "Error reporting lost item")
            Resource.Error(e.message ?: "Unknown error", e)
        }
    }

    override suspend fun markAsResolved(itemId: String): Resource<Unit> {
        return try {
            firestore.collection(COLLECTION).document(itemId)
                .update("status", "RESOLVED").await()
            Resource.Success(Unit)
        } catch (e: Exception) {
            Timber.e(e, "Error marking item as resolved")
            Resource.Error(e.message ?: "Unknown error", e)
        }
    }
}
