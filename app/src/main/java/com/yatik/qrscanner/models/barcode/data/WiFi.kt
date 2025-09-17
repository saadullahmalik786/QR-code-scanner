

package com.yatik.qrscanner.models.barcode.data

import android.os.Parcelable
import com.google.errorprone.annotations.Keep
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Keep
enum class Security {
    @SerializedName("OPEN") OPEN,
    @SerializedName("WEP") WEP,
    @SerializedName("WPA") WPA,
    @SerializedName("WPA2") WPA2
}

@Keep
@Parcelize
data class WiFi(
    val ssid: String?,
    val password: String?,
    val security: Security?
) : Parcelable
