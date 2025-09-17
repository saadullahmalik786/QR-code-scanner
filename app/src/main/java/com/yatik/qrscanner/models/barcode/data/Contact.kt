

package com.yatik.qrscanner.models.barcode.data

import android.os.Parcelable
import com.google.errorprone.annotations.Keep
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class Contact(
    val name: String?,
    val phone: String?,
    val phoneType: ContactType?,
    val email: String?,
    val emailType: ContactType?
) : Parcelable
