package com.luxe.dialer.data.calllog

import android.content.Context
import android.provider.CallLog
import com.luxe.dialer.domain.model.CallLogEntry
import com.luxe.dialer.domain.model.CallType
import com.luxe.dialer.domain.repository.CallLogRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CallLogRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
) : CallLogRepository {

    override fun observeCallLog(limit: Int): Flow<List<CallLogEntry>> = flow {
        emit(load(limit))
    }.flowOn(Dispatchers.IO)

    private fun load(limit: Int): List<CallLogEntry> {
        val projection = arrayOf(
            CallLog.Calls._ID,
            CallLog.Calls.NUMBER,
            CallLog.Calls.CACHED_NAME,
            CallLog.Calls.TYPE,
            CallLog.Calls.DATE,
            CallLog.Calls.DURATION,
            CallLog.Calls.CACHED_PHOTO_URI,
        )
        val result = ArrayList<CallLogEntry>()
        context.contentResolver.query(
            CallLog.Calls.CONTENT_URI,
            projection, null, null,
            "${CallLog.Calls.DATE} DESC LIMIT $limit",
        )?.use { c ->
            val idIdx = c.getColumnIndexOrThrow(CallLog.Calls._ID)
            val numIdx = c.getColumnIndexOrThrow(CallLog.Calls.NUMBER)
            val nameIdx = c.getColumnIndexOrThrow(CallLog.Calls.CACHED_NAME)
            val typeIdx = c.getColumnIndexOrThrow(CallLog.Calls.TYPE)
            val dateIdx = c.getColumnIndexOrThrow(CallLog.Calls.DATE)
            val durIdx = c.getColumnIndexOrThrow(CallLog.Calls.DURATION)
            val photoIdx = c.getColumnIndexOrThrow(CallLog.Calls.CACHED_PHOTO_URI)
            while (c.moveToNext()) {
                result += CallLogEntry(
                    id = c.getLong(idIdx),
                    number = c.getString(numIdx) ?: "Unknown",
                    cachedName = c.getString(nameIdx),
                    type = mapType(c.getInt(typeIdx)),
                    timestampMillis = c.getLong(dateIdx),
                    durationSeconds = c.getLong(durIdx),
                    photoUri = c.getString(photoIdx),
                )
            }
        }
        return result
    }

    private fun mapType(raw: Int): CallType = when (raw) {
        CallLog.Calls.INCOMING_TYPE -> CallType.INCOMING
        CallLog.Calls.OUTGOING_TYPE -> CallType.OUTGOING
        CallLog.Calls.MISSED_TYPE -> CallType.MISSED
        CallLog.Calls.REJECTED_TYPE -> CallType.REJECTED
        CallLog.Calls.BLOCKED_TYPE -> CallType.BLOCKED
        CallLog.Calls.VOICEMAIL_TYPE -> CallType.VOICEMAIL
        else -> CallType.UNKNOWN
    }
}
