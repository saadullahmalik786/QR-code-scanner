

package com.yatik.qrscanner.models.barcode.data

import android.os.Parcelable
import com.google.errorprone.annotations.Keep
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class Email(
    val email: String?,
    val subject: String?,
    val message: String?,
    val type: ContactType?
) : Parcelable
