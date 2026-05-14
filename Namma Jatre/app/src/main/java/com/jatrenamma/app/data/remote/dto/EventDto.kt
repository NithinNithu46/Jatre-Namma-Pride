package com.jatrenamma.app.data.remote.dto

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.PropertyName

data class EventDto(
    @DocumentId val id: String = "",
    val title: String = "",
    val description: String = "",
    val location: String = "",
    @get:PropertyName("start_time") @set:PropertyName("start_time")
    var startTime: Timestamp = Timestamp.now(),
    @get:PropertyName("end_time") @set:PropertyName("end_time")
    var endTime: Timestamp = Timestamp.now(),
    val category: String = "OTHER",
    @get:PropertyName("image_url") @set:PropertyName("image_url")
    var imageUrl: String = "",
    @get:PropertyName("is_highlighted") @set:PropertyName("is_highlighted")
    var isHighlighted: Boolean = false
)
