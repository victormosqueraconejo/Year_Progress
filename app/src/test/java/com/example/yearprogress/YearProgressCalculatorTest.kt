package com.example.yearprogress

import com.example.yearprogress.utils.YearProgressCalculator
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.util.Locale

class YearProgressCalculatorTest {

    @Test
    fun `first day of regular year calculates correctly`() {
        val info = YearProgressCalculator.calculate(
            date = LocalDate.of(2026, 1, 1),
            locale = Locale.US
        )

        assertEquals(2026, info.year)
        assertEquals(1, info.currentDay)
        assertEquals(365, info.maxDays)
        assertEquals(364, info.remainingDays)
        assertEquals(1f / 365f, info.progress, 0.0001f)
        assertEquals("0.27", info.formattedPercentage)
        assertEquals("1 January", info.dateLabel)
    }

    @Test
    fun `last day of regular year reaches 100 percent`() {
        val info = YearProgressCalculator.calculate(
            date = LocalDate.of(2026, 12, 31),
            locale = Locale.US
        )

        assertEquals(365, info.currentDay)
        assertEquals(365, info.maxDays)
        assertEquals(0, info.remainingDays)
        assertEquals(1f, info.progress, 0.0001f)
        assertEquals("100.00", info.formattedPercentage)
    }

    @Test
    fun `leap year uses 366 days`() {
        val info = YearProgressCalculator.calculate(
            date = LocalDate.of(2024, 2, 29),
            locale = Locale.forLanguageTag("es-ES")
        )

        assertEquals(2024, info.year)
        assertEquals(60, info.currentDay)
        assertEquals(366, info.maxDays)
        assertEquals(306, info.remainingDays)
        assertEquals(60f / 366f, info.progress, 0.0001f)
    }
}
