package com.monoapps.monocontacts

import android.provider.ContactsContract.CommonDataKinds.Phone
import com.monoapps.monocontacts.data.PhoneEntry
import com.monoapps.monocontacts.ui.phoneRows
import com.monoapps.monocontacts.ui.withPhoneRow
import org.junit.Assert.assertEquals
import org.junit.Test

class PhoneRowsTest {

    private val mobile = PhoneEntry("0612345678")

    @Test
    fun rowsEndInOneBlankRow() {
        assertEquals(listOf(PhoneEntry()), phoneRows(emptyList()))
        assertEquals(listOf(mobile, PhoneEntry()), phoneRows(listOf(mobile)))
    }

    @Test
    fun typePickedOnBlankRowSticks() {
        val picked = withPhoneRow(listOf(mobile), 1, PhoneEntry(type = Phone.TYPE_WORK))
        assertEquals(listOf(mobile, PhoneEntry(type = Phone.TYPE_WORK)), picked)
        // The typed-but-empty row is the add row; no second blank row appears.
        assertEquals(picked, phoneRows(picked))

        val typed = withPhoneRow(picked, 1, picked[1].copy(number = "0201234567"))
        assertEquals(listOf(mobile, PhoneEntry("0201234567", Phone.TYPE_WORK)), typed)
    }

    @Test
    fun typeChangesOnExistingNumber() {
        assertEquals(
            listOf(mobile.copy(type = Phone.TYPE_HOME)),
            withPhoneRow(listOf(mobile), 0, mobile.copy(type = Phone.TYPE_HOME)),
        )
    }

    @Test
    fun untouchedBlankRowsAreDropped() {
        assertEquals(emptyList<PhoneEntry>(), withPhoneRow(listOf(mobile), 0, PhoneEntry()))
        assertEquals(listOf(mobile), withPhoneRow(listOf(mobile), 1, PhoneEntry()))
    }
}
