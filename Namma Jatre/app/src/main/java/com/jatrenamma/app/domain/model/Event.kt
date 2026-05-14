package com.jatrenamma.app.domain.model

import java.util.Date

data class Event(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val location: String = "",
    val startTime: Date = Date(),
    val endTime: Date = Date(),
    val category: EventCategory = EventCategory.OTHER,
    val imageUrl: String = "",
    val isHighlighted: Boolean = false
) {
    val status: EventStatus
        get() {
            val now = Date()
            return when {
                now.before(startTime) -> EventStatus.UPCOMING
                now.after(endTime) -> EventStatus.COMPLETED
                else -> EventStatus.ONGOING
            }
        }
}

enum class EventCategory(val displayName: String) {
    RATHOTSAVA("Rathotsava"),
    WRESTLING("Wrestling"),
    DRAMA("Drama"),
    MUSIC("Music"),
    DANCE("Dance"),
    RELIGIOUS("Religious"),
    FOOD("Food"),
    OTHER("Other")
}

enum class EventStatus(val displayName: String) {
    ONGOING("Ongoing"),
    UPCOMING("Upcoming"),
    COMPLETED("Completed")
}
