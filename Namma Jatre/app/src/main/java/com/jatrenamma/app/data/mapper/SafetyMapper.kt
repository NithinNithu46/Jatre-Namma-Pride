package com.jatrenamma.app.data.mapper

import com.jatrenamma.app.data.remote.dto.EmergencyContactDto
import com.jatrenamma.app.data.remote.dto.ParkingZoneDto
import com.jatrenamma.app.data.remote.dto.SafetyInfoDto
import com.jatrenamma.app.domain.model.EmergencyContact
import com.jatrenamma.app.domain.model.ParkingZone
import com.jatrenamma.app.domain.model.SafetyInfo
import com.jatrenamma.app.domain.model.SafetyInfoType

fun SafetyInfoDto.toDomain(): SafetyInfo = SafetyInfo(
    id = id,
    title = title,
    description = description,
    type = runCatching { SafetyInfoType.valueOf(type) }.getOrDefault(SafetyInfoType.GENERAL)
)

fun EmergencyContactDto.toDomain(): EmergencyContact = EmergencyContact(
    id = id,
    name = name,
    phone = phone,
    role = role
)

fun ParkingZoneDto.toDomain(): ParkingZone = ParkingZone(
    id = id,
    name = name,
    capacity = capacity,
    currentOccupancy = currentOccupancy,
    directions = directions,
    vehicleType = vehicleType
)
