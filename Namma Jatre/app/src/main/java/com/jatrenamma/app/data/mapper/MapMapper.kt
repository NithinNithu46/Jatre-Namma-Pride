package com.jatrenamma.app.data.mapper

import com.jatrenamma.app.data.remote.dto.MapMarkerDto
import com.jatrenamma.app.domain.model.MapMarkerItem
import com.jatrenamma.app.domain.model.MarkerType

fun MapMarkerDto.toDomain(): MapMarkerItem = MapMarkerItem(
    id = id,
    title = title,
    description = description,
    latitude = latitude,
    longitude = longitude,
    type = runCatching { MarkerType.valueOf(type) }.getOrDefault(MarkerType.OTHER)
)
