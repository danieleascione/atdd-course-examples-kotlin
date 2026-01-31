package com.cd.acceptance.dsl.utils

import com.cd.acceptance.dsl.utils.Channels.Amazon
import com.cd.acceptance.dsl.utils.Channels.BookDepository
import org.junit.Assert.assertEquals
import org.junit.Test

class ChannelFinderTest {
    @Channel(Amazon, BookDepository)
    @Test
    fun `should report channel list`() {
        assertEquals(listOf("Amazon", "BookDepository"), ChannelFinder.listChannels())
    }
}
