package com.jatrenamma.app.data.remote.dto

import com.google.firebase.firestore.DocumentId

data class MapMarkerDto(
    @DocumentId val id: String = "",
    val title: String = "",
    val description: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val type: String = "OTHER"
)
