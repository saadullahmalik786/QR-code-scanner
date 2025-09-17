
package com.yatik.qrscanner.database

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.test.filters.SmallTest
import com.google.common.truth.Truth.assertThat
import com.yatik.qrscanner.models.barcode.BarcodeDetails
import com.yatik.qrscanner.models.barcode.data.Url
import com.yatik.qrscanner.models.barcode.metadata.Format
import com.yatik.qrscanner.models.barcode.metadata.Type
import com.yatik.qrscanner.utils.mappers.Mapper
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import javax.inject.Inject
import javax.inject.Named

@SmallTest
@HiltAndroidTest
class BarcodeDaoTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @get:Rule
    var instantTaskExecutorRule = InstantTaskExecutorRule()

    @Inject
    @Named("test_db")
    lateinit var dataBase: BarcodeRoomDataBase
    private lateinit var dao: BarcodeDao

    @Before
    fun setup() {
        hiltRule.inject()
        dao = dataBase.barcodeDao()
    }

    @After
    fun tearDown() {
        dataBase.close()
    }

    private val barcodeDetails = BarcodeDetails(
        Format.QR_CODE,
        Type.TYPE_TEXT,
        "27.01.2023 23:41:47", "Sample",
        text = "Sample"
    )
    private val barcodeDetails2 = BarcodeDetails(
        Format.QR_CODE, Type.TYPE_URL, "27.01.2023 23:41:47",
        "https://example.com", url = Url("SampleUrl", "https://example.com")
    )
    private val json = Mapper.fromBarcodeDetailsToJson(barcodeDetails)
    private val json2 = Mapper.fromBarcodeDetailsToJson(barcodeDetails2)

    @Test
    fun checkTypeConverter() = runTest {
        dao.insert(json)
        dao.insert(json2)

        val barcodesList = dao.getAllBarcodes()
        assertThat(barcodesList[0]).isInstanceOf(BarcodeDetails::class.java)
    }

    @Test
    fun getBarcodePagesTest() = runTest {
        dao.insert(json)
        dao.insert(json2)
        dao.insert(json)

        dao.insert(json2)
        dao.insert(json)
        dao.insert(json2)
        dao.insert(json)

        var barcodesList = dao.getBarcodePages(5, 0)
        assertThat(barcodesList.size).isEqualTo(5)
        assertThat(barcodesList[4].type).isEqualTo(barcodeDetails.type)

        barcodesList = dao.getBarcodePages(5, 5)
        assertThat(barcodesList.size).isEqualTo(2)
        assertThat(barcodesList[1].timeStamp).isEqualTo(barcodeDetails2.timeStamp)
    }

}