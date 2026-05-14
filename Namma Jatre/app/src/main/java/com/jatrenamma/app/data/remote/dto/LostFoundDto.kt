package com.jatrenamma.app.data.remote.dto

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.PropertyName

data class LostFoundDto(
    @DocumentId val id: String = "",
    val title: String = "",
    val description: String = "",
    @get:PropertyName("contact_number") @set:PropertyName("contact_number")
    var contactNumber: String = "",
    @get:PropertyName("image_url") @set:PropertyName("image_url")
    var imageUrl: String = "",
    @get:PropertyName("reported_at") @set:PropertyName("reported_at")
    var reportedAt: Timestamp = Timestamp.now(),
    val status: String = "ACTIVE",
    val type: String = "ITEM",
    @get:PropertyName("reported_by") @set:PropertyName("reported_by")
    var reportedBy: String = "",
    @get:PropertyName("last_seen_location") @set:PropertyName("last_seen_location")
    var lastSeenLocation: String = ""
)
