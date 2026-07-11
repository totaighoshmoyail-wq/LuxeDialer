package com.luxe.dialer.data.contacts

import android.content.Context
import android.provider.ContactsContract
import com.luxe.dialer.core.util.PhoneNumberUtil
import com.luxe.dialer.domain.model.Contact
import com.luxe.dialer.domain.repository.ContactsRepository
import com.luxe.dialer.domain.repository.FavoritesRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ContactsRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val favoritesRepository: FavoritesRepository,
) : ContactsRepository {

    override fun observeContacts(query: String): Flow<List<Contact>> =
        combine(queryContactsFlow(query), favoritesRepository.observeFavoriteNumbers()) { list, favs ->
            list.map { it.copy(isFavorite = PhoneNumberUtil.normalize(it.phoneNumber) in favs) }
        }

    private fun queryContactsFlow(query: String): Flow<List<Contact>> = flow {
        emit(loadContacts(query))
    }.flowOn(Dispatchers.IO)

    override suspend fun getContactByNumber(number: String): Contact? {
        val normalized = PhoneNumberUtil.normalize(number)
        return loadContacts("").firstOrNull {
            PhoneNumberUtil.normalize(it.phoneNumber) == normalized
        }
    }

    private fun loadContacts(query: String): List<Contact> {
        val projection = arrayOf(
            ContactsContract.CommonDataKinds.Phone.CONTACT_ID,
            ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
            ContactsContract.CommonDataKinds.Phone.NUMBER,
            ContactsContract.CommonDataKinds.Phone.PHOTO_URI,
        )
        val selection: String?
        val args: Array<String>?
        if (query.isBlank()) {
            selection = null; args = null
        } else {
            selection = "${ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME} LIKE ?"
            args = arrayOf("%$query%")
        }
        val out = LinkedHashMap<Long, Contact>()
        context.contentResolver.query(
            ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
            projection, selection, args,
            "${ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME} ASC",
        )?.use { c ->
            val idIdx = c.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.CONTACT_ID)
            val nameIdx = c.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
            val numIdx = c.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.NUMBER)
            val photoIdx = c.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.PHOTO_URI)
            while (c.moveToNext()) {
                val id = c.getLong(idIdx)
                if (out.containsKey(id)) continue // one number per contact for the list
                out[id] = Contact(
                    id = id,
                    displayName = c.getString(nameIdx) ?: "Unknown",
                    phoneNumber = c.getString(numIdx) ?: "",
                    photoUri = c.getString(photoIdx),
                )
            }
        }
        return out.values.toList()
    }
}
