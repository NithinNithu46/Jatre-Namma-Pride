package com.jatrenamma.app.data.remote.dto

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.PropertyName

data class StoryDto(
    @DocumentId val id: String = "",
    val title: String = "",
    val content: String = "",
    @get:PropertyName("image_url") @set:PropertyName("image_url")
    var imageUrl: String = "",
    val category: String = "",
    @get:PropertyName("read_time_minutes") @set:PropertyName("read_time_minutes")
    var readTimeMinutes: Int = 3
)
