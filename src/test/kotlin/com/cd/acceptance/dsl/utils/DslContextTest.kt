package com.cd.acceptance.dsl.utils

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class DslContextTest {
    private lateinit var context: DslContext

    @Before
    fun setUp() {
        context = DslContext()
    }

    @Test
    fun `should return start value of sequence`() {
        assertEquals("3", context.sequenceNumberForName("Three", 3))
    }

    @Test
    fun `should return next value of sequence`() {
        context.sequenceNumberForName("Three", 5)
        assertEquals("6", context.sequenceNumberForName("Three", 5))
    }

    @Test
    fun `should supply incremented alias across contexts`() {
        val context2 = DslContext()

        assertNotEquals(context.alias("nameTest"), context2.alias("nameTest"))
    }

    @Test
    fun `should supply consistent alias within context`() {
        assertEquals(context.alias("nameTest"), context.alias("nameTest"))
    }
}
