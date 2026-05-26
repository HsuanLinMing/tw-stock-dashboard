package com.example.twstock.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class NumberParserTest {

    @Test
    fun `parses comma-separated numbers`() {
        assertEquals(1234.0, NumberParser.toDouble("1,234"))
        assertEquals(1_234_567L, NumberParser.toLong("1,234,567"))
    }

    @Test
    fun `dash placeholder returns null`() {
        assertNull(NumberParser.toDouble("--"))
        assertNull(NumberParser.toLong("--"))
    }

    @Test
    fun `empty string returns null`() {
        assertNull(NumberParser.toDouble(""))
        assertNull(NumberParser.toLong(""))
    }

    @Test
    fun `null input returns null`() {
        assertNull(NumberParser.toDouble(null))
        assertNull(NumberParser.toLong(null))
    }

    @Test
    fun `handles positive and negative signs`() {
        assertEquals(-12.5, NumberParser.toDouble("-12.5"))
        assertEquals(7.0, NumberParser.toDouble("+7"))
    }

    @Test
    fun `handles decimal numbers`() {
        assertEquals(3.14, NumberParser.toDouble("3.14"))
    }

    @Test
    fun `toLong falls back through decimal`() {
        // 後端偶爾把成交股數寫成 "12345.0"
        assertEquals(12345L, NumberParser.toLong("12345.0"))
    }

    @Test
    fun `whitespace gets trimmed`() {
        assertEquals(99.0, NumberParser.toDouble("  99 "))
    }

    @Test
    fun `garbage strings return null`() {
        assertNull(NumberParser.toDouble("abc"))
        assertNull(NumberParser.toLong("???"))
    }
}
