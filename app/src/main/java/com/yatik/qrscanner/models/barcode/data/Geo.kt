

package com.yatik.qrscanner.models.barcode.data

import android.os.Parcelable
import com.google.errorprone.annotations.Keep
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class Geo(
    val latitude: Double?,
    val longitude: Double?
) : Parcelable
