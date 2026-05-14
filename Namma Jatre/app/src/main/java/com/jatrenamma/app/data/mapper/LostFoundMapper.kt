package com.jatrenamma.app.data.mapper

import com.jatrenamma.app.data.remote.dto.LostFoundDto
import com.jatrenamma.app.domain.model.LostFoundItem
import com.jatrenamma.app.domain.model.LostFoundStatus
import com.jatrenamma.app.domain.model.LostFoundType

fun LostFoundDto.toDomain(): LostFoundItem = LostFoundItem(
    id = id,
    title = title,
    description = description,
    contactNumber = contactNumber,
    imageUrl = imageUrl,
    reportedAt = reportedAt.toDate(),
    status = runCatching { LostFoundStatus.valueOf(status) }.getOrDefault(LostFoundStatus.ACTIVE),
    type = runCatching { LostFoundType.valueOf(type) }.getOrDefault(LostFoundType.ITEM),
    reportedBy = reportedBy,
    lastSeenLocation = lastSeenLocation
)
