package com.blakdragon.oxsreaderpoc

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.blakdragon.oxsreaderpoc.reader.OXSReader

import org.junit.Test
import org.junit.runner.RunWith

import org.junit.Assert.*

@RunWith(AndroidJUnit4::class)
class OXSReaderTest {

    val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun readChart() {
        OXSReader.read(context, "oxs_sample.oxs")
    }
}