package com.luxe.dialer.domain.repository

import com.luxe.dialer.domain.model.Contact
import kotlinx.coroutines.flow.Flow

interface ContactsRepository {
    /** Streams device contacts, merged with favorite flags from Room. */
    fun observeContacts(query: String = ""): Flow<List<Contact>>
    suspend fun getContactByNumber(number: String): Contact?
}
