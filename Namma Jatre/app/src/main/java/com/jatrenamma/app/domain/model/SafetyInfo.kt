package com.jatrenamma.app.domain.model

data class SafetyInfo(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val type: SafetyInfoType = SafetyInfoType.GENERAL
)

data class EmergencyContact(
    val id: String = "",
    val name: String = "",
    val phone: String = "",
    val role: String = ""
)

data class ParkingZone(
    val id: String = "",
    val name: String = "",
    val capacity: Int = 0,
    val currentOccupancy: Int = 0,
    val directions: String = "",
    val vehicleType: String = ""
) {
    val availableSpots: Int get() = capacity - currentOccupancy
    val occupancyPercent: Float get() = if (capacity > 0) currentOccupancy.toFloat() / capacity else 0f
}

enum class SafetyInfoType(val displayName: String) {
    GENERAL("General"),
    MEDICAL("Medical"),
    FIRE("Fire Safety"),
    CROWD("Crowd Management"),
    PARKING("Parking")
}
