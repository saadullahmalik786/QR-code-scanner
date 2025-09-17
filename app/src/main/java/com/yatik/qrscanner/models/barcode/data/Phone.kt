

package com.yatik.qrscanner.models.barcode.data

import android.os.Parcelable
import com.google.errorprone.annotations.Keep
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Keep
enum class ContactType {
    @SerializedName("MOBILE") MOBILE,
    @SerializedName("WORK") WORK,
    @SerializedName("HOME") HOME,
    @SerializedName("OTHER") OTHER
}

@Keep
@Parcelize
data class Phone(
    val name: String?,
    val number: String?,
    val type: ContactType?
) : Parcelable
