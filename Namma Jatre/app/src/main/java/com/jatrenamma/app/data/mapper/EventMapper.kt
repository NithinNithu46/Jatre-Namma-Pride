package com.jatrenamma.app.data.mapper

import com.jatrenamma.app.data.remote.dto.EventDto
import com.jatrenamma.app.domain.model.Event
import com.jatrenamma.app.domain.model.EventCategory

fun EventDto.toDomain(): Event = Event(
    id = id,
    title = title,
    description = description,
    location = location,
    startTime = startTime.toDate(),
    endTime = endTime.toDate(),
    category = runCatching { EventCategory.valueOf(category) }.getOrDefault(EventCategory.OTHER),
    imageUrl = imageUrl,
    isHighlighted = isHighlighted
)

fun Event.toDto(): EventDto = EventDto(
    id = id,
    title = title,
    description = description,
    location = location,
    startTime = com.google.firebase.Timestamp(startTime),
    endTime = com.google.firebase.Timestamp(endTime),
    category = category.name,
    imageUrl = imageUrl,
    isHighlighted = isHighlighted
)
