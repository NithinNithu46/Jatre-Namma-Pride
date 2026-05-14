package com.jatrenamma.app.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.jatrenamma.app.data.mapper.toDomain
import com.jatrenamma.app.data.remote.dto.EmergencyContactDto
import com.jatrenamma.app.data.remote.dto.ParkingZoneDto
import com.jatrenamma.app.data.remote.dto.SafetyInfoDto
import com.jatrenamma.app.domain.model.EmergencyContact
import com.jatrenamma.app.domain.model.ParkingZone
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.model.SafetyInfo
import com.jatrenamma.app.domain.repository.SafetyRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SafetyRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : SafetyRepository {

    override fun getSafetyInfo(): Flow<Resource<List<SafetyInfo>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = firestore.collection("safety_info")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(Resource.Error(error.message ?: "Unknown error", error))
                    return@addSnapshotListener
                }
                val items = snapshot?.documents?.mapNotNull { doc ->
                    runCatching { doc.toObject(SafetyInfoDto::class.java)?.toDomain() }
                        .onFailure { Timber.e(it) }.getOrNull()
                } ?: emptyList()
                trySend(Resource.Success(items))
            }
        awaitClose { listener.remove() }
    }

    override fun getEmergencyContacts(): Flow<Resource<List<EmergencyContact>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = firestore.collection("emergency_contacts")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(Resource.Error(error.message ?: "Unknown error", error))
                    return@addSnapshotListener
                }
                val contacts = snapshot?.documents?.mapNotNull { doc ->
                    runCatching { doc.toObject(EmergencyContactDto::class.java)?.toDomain() }
                        .onFailure { Timber.e(it) }.getOrNull()
                } ?: emptyList()
                trySend(Resource.Success(contacts))
            }
        awaitClose { listener.remove() }
    }

    override fun getParkingZones(): Flow<Resource<List<ParkingZone>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = firestore.collection("parking_zones")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(Resource.Error(error.message ?: "Unknown error", error))
                    return@addSnapshotListener
                }
                val zones = snapshot?.documents?.mapNotNull { doc ->
                    runCatching { doc.toObject(ParkingZoneDto::class.java)?.toDomain() }
                        .onFailure { Timber.e(it) }.getOrNull()
                } ?: emptyList()
                trySend(Resource.Success(zones))
            }
        awaitClose { listener.remove() }
    }
}
