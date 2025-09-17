

package com.yatik.qrscanner.repository.history

import androidx.paging.PagingData
import com.yatik.qrscanner.models.barcode.BarcodeDetails
import com.yatik.qrscanner.paging.sources.HistoryPagingSource
import com.yatik.qrscanner.paging.sources.HistorySearchPagingSource
import kotlinx.coroutines.flow.Flow

interface BarcodeDataRepository {

    fun getPagingDataStream(itemsPerPage: Int): Flow<PagingData<BarcodeDetails>>

    fun getSearchedDataStream(searchQuery: String, pageSize: Int): Flow<PagingData<BarcodeDetails>>

    /**
     * Use [BarcodeDataRepository.undoDeletion] if you are inserting to undo deletion as this
     * method does not invalidates the [HistoryPagingSource].
     */
    suspend fun insert(barcodeDetails: BarcodeDetails)

    /**
     * Inserts the given [BarcodeDetails] object into database and invalidates the current
     * [HistoryPagingSource] object returned by
     * [BarcodeDataRepository.getHistoryPagingSource] method.
     */
    suspend fun undoDeletion(barcodeDetails: BarcodeDetails)

    suspend fun delete(barcodeDetails: BarcodeDetails)
    fun getAllBarcodes(): List<BarcodeDetails>

    /**
     * @param itemsPerPage Number of items to be returned per page.
     *
     * @return New instance of [HistoryPagingSource] class.
     */
    fun getHistoryPagingSource(itemsPerPage: Int): HistoryPagingSource

    /**
     * @return New instance of [HistorySearchPagingSource] class
     * if previous instance is null or invalid.
     */
    fun getSearchHistoryPagingSource(pageSize: Int, searchQuery: String): HistorySearchPagingSource
    suspend fun deleteAll()

}