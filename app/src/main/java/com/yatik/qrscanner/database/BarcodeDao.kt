

package com.yatik.qrscanner.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.yatik.qrscanner.models.barcode.BarcodeDetails
import com.yatik.qrscanner.models.barcode.BarcodeEntity

@Dao
interface BarcodeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(barcodeEntity: BarcodeEntity)

    @Query("INSERT INTO scanned_data_table (details) VALUES (:barcodeDetails)")
    suspend fun insert(barcodeDetails: String)

    @Query("DELETE FROM scanned_data_table WHERE details = :barcodeEntity")
    suspend fun delete(barcodeEntity: String)

    @Query("SELECT details FROM scanned_data_table ORDER BY id DESC")
    fun getAllBarcodes(): List<BarcodeDetails>

    @Query("SELECT id FROM scanned_data_table WHERE details = :barcodeDetails")
    fun getBarcodeId(barcodeDetails: String): Int

    @Query("SELECT details FROM scanned_data_table ORDER BY id DESC LIMIT :limit OFFSET :offset")
    suspend fun getBarcodePages(limit: Int, offset: Int): List<BarcodeDetails>

    @Query("DELETE FROM scanned_data_table")
    suspend fun deleteAll()
    fun getBarcodePages(
        limit: Int, offset: Int,
        `$completion`: Continuation<in List<BarcodeDetails>>
    ): Any

}