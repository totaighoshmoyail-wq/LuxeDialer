package com.luxe.dialer.ui.contacts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.luxe.dialer.domain.model.Contact
import com.luxe.dialer.domain.repository.ContactsRepository
import com.luxe.dialer.domain.repository.FavoritesRepository
import com.luxe.dialer.telecom.CallManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class ContactsViewModel @Inject constructor(
    contactsRepository: ContactsRepository,
    private val favoritesRepository: FavoritesRepository,
    private val callManager: CallManager,
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    val contacts: StateFlow<List<Contact>> = _query
        .flatMapLatest { q -> contactsRepository.observeContacts(q) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun onQueryChange(q: String) { _query.value = q }

    fun call(contact: Contact) = callManager.placeCall(contact.phoneNumber)

    fun toggleFavorite(contact: Contact) = viewModelScope.launch {
        favoritesRepository.toggleFavorite(contact.phoneNumber, contact.displayName)
    }
}
