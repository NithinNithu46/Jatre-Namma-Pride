package com.jatrenamma.app.domain.repository

import com.jatrenamma.app.domain.model.MapMarkerItem
import com.jatrenamma.app.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface MapRepository {
    fun getMapMarkers(): Flow<Resource<List<MapMarkerItem>>>
}
