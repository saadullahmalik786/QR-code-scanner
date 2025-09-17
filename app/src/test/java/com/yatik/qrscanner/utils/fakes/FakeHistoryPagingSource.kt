
package com.yatik.qrscanner.utils.fakes

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.yatik.qrscanner.models.BarcodeData

class FakeHistoryPagingSource(
    private val barcodeDataList: List<BarcodeData>
) : PagingSource<Int, BarcodeData>() {

    override fun getRefreshKey(state: PagingState<Int, BarcodeData>): Int? {
        return null
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, BarcodeData> {
        return LoadResult.Page(
            data = barcodeDataList,
            prevKey = null,
            nextKey = null
        )
    }
}