package com.jatrenamma.app.domain.model

data class MapMarkerItem(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val type: MarkerType = MarkerType.OTHER
)

enum class MarkerType(val displayName: String) {
    PARKING("Parking"),
    FIRST_AID("First Aid"),
    FOOD_STALL("Food Stall"),
    EVENT_LOCATION("Event Location"),
    TOILET("Toilet"),
    ENTRY_GATE("Entry Gate"),
    OTHER("Other")
}
