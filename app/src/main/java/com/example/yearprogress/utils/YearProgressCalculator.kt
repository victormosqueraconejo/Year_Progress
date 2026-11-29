package com.example.yearprogress.utils

import java.time.LocalDate
import java.time.Year
import java.time.format.TextStyle
import java.util.Locale

data class YearProgressInfo(
    val year: Int,
    val currentDay: Int,
    val maxDays: Int,
    val remainingDays: Int,
    val progress: Float,
    val percentage: Float,
    val formattedPercentage: String,
    val dateLabel: String
)

object YearProgressCalculator {

    fun calculate(
        date: LocalDate = LocalDate.now(),
        locale: Locale = Locale.getDefault()
    ): YearProgressInfo {
        val currentDay = date.dayOfYear
        val maxDays = Year.of(date.year).length()
        val remainingDays = (maxDays - currentDay).coerceAtLeast(0)
        val progress = (currentDay / maxDays.toFloat()).coerceIn(0f, 1f)
        val percentage = progress * 100f
        val formattedPercentage = formatPercentage(percentage, locale)
        val monthName = date.month.getDisplayName(TextStyle.FULL, locale)
            .replaceFirstChar { if (it.isLowerCase()) it.titlecase(locale) else it.toString() }
        val dateLabel = "${date.dayOfMonth} $monthName"

        return YearProgressInfo(
            year = date.year,
            currentDay = currentDay,
            maxDays = maxDays,
            remainingDays = remainingDays,
            progress = progress,
            percentage = percentage,
            formattedPercentage = formattedPercentage,
            dateLabel = dateLabel
        )
    }

    fun formatPercentage(
        percentage: Float,
        locale: Locale = Locale.getDefault()
    ): String = String.format(locale, "%.2f", percentage)
}
