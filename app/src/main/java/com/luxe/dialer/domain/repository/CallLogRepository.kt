package com.luxe.dialer.domain.repository

import com.luxe.dialer.domain.model.CallLogEntry
import kotlinx.coroutines.flow.Flow

interface CallLogRepository {
    fun observeCallLog(limit: Int = 200): Flow<List<CallLogEntry>>
}
