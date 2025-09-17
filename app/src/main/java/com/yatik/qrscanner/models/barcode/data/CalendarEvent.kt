

package com.yatik.qrscanner.models.barcode.data

import android.os.Parcelable
import com.google.errorprone.annotations.Keep
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class CalendarEvent(
    val description: String?,
    val start: String?,
    val end: String?,
    val organizer: String?
) : Parcelable
