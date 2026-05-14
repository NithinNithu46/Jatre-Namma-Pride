package com.jatrenamma.app.domain.repository

import com.jatrenamma.app.domain.model.EmergencyContact
import com.jatrenamma.app.domain.model.ParkingZone
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.model.SafetyInfo
import kotlinx.coroutines.flow.Flow

interface SafetyRepository {
    fun getSafetyInfo(): Flow<Resource<List<SafetyInfo>>>
    fun getEmergencyContacts(): Flow<Resource<List<EmergencyContact>>>
    fun getParkingZones(): Flow<Resource<List<ParkingZone>>>
}
