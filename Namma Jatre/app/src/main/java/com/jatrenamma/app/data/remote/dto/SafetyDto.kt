package com.jatrenamma.app.data.remote.dto

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.PropertyName

data class SafetyInfoDto(
    @DocumentId val id: String = "",
    val title: String = "",
    val description: String = "",
    val type: String = "GENERAL"
)

data class EmergencyContactDto(
    @DocumentId val id: String = "",
    val name: String = "",
    val phone: String = "",
    val role: String = ""
)

data class ParkingZoneDto(
    @DocumentId val id: String = "",
    val name: String = "",
    val capacity: Int = 0,
    @get:PropertyName("current_occupancy") @set:PropertyName("current_occupancy")
    var currentOccupancy: Int = 0,
    val directions: String = "",
    @get:PropertyName("vehicle_type") @set:PropertyName("vehicle_type")
    var vehicleType: String = ""
)
