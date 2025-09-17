

package com.yatik.qrscanner.database.converters

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.yatik.qrscanner.models.barcode.BarcodeDetails

class BarcodeTypeConverter {

    private val gson = Gson()

    @TypeConverter
    fun fromBarcodeDetails(barcodeDetails: BarcodeDetails?): String? {
        return gson.toJson(barcodeDetails)
    }

    @TypeConverter
    fun toBarcodeDetails(json: String?): BarcodeDetails? {
        if (json == null) return null
        return gson.fromJson(json, BarcodeDetails::class.java)
    }

}