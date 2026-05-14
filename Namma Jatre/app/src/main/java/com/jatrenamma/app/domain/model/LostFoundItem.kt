package com.jatrenamma.app.domain.model

import java.util.Date

data class LostFoundItem(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val contactNumber: String = "",
    val imageUrl: String = "",
    val reportedAt: Date = Date(),
    val status: LostFoundStatus = LostFoundStatus.ACTIVE,
    val type: LostFoundType = LostFoundType.ITEM,
    val reportedBy: String = "",
    val lastSeenLocation: String = ""
)

enum class LostFoundStatus(val displayName: String) {
    ACTIVE("Active"),
    RESOLVED("Resolved")
}

enum class LostFoundType(val displayName: String) {
    ITEM("Item"),
    PERSON("Person")
}
