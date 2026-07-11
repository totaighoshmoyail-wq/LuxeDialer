package com.luxe.dialer.ui.calllog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.luxe.dialer.domain.model.CallLogEntry
import com.luxe.dialer.domain.repository.CallLogRepository
import com.luxe.dialer.telecom.CallManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class CallLogViewModel @Inject constructor(
    callLogRepository: CallLogRepository,
    private val callManager: CallManager,
) : ViewModel() {

    val entries: StateFlow<List<CallLogEntry>> = callLogRepository.observeCallLog()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun callBack(entry: CallLogEntry) = callManager.placeCall(entry.number)
}
