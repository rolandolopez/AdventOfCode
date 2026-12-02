package com.twelfthnightdj.advent2021

import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun inputHelpers_linesStrippedOfCarriageReturns() {
        val list = com.twelfthnightdj.advent2021.util.InputHelpers.getListOfStringsFromFile("/26/day1trial.txt")
        assertTrue(list.isNotEmpty())
        val firstInt = list[0].toInt()
        assertEquals(57, firstInt)
    }
}
