package com.example.yearprogress.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.ColorFilter
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.LocalContext
import androidx.glance.LocalSize
import androidx.glance.action.clickable
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.cornerRadius
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextAlign
import androidx.glance.text.TextStyle
import com.example.yearprogress.R
import com.example.yearprogress.WidgetUpdateAction
import com.example.yearprogress.utils.YearProgressInfo

@Composable
fun ProgressBarVariant(
    progressInfo: YearProgressInfo
) {
    val context = LocalContext.current
    val horizontalPadding = 12.dp
    val availableWidth = (LocalSize.current.width - (horizontalPadding * 2)).coerceAtLeast(0.dp)

    Column(
        modifier = GlanceModifier
            .fillMaxSize()
            .cornerRadius(16.dp)
            .background(GlanceTheme.colors.primary)
            .padding(horizontal = horizontalPadding, vertical = 10.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalAlignment = Alignment.End,
            modifier = GlanceModifier.fillMaxWidth()
        ) {
            Image(
                provider = ImageProvider(R.drawable.ic_refresh),
                contentDescription = context.getString(R.string.widget_refresh),
                colorFilter = ColorFilter.tint(GlanceTheme.colors.onPrimary),
                modifier = GlanceModifier
                    .size(20.dp)
                    .padding(bottom = 4.dp, end = 4.dp)
                    .clickable(onClick = actionRunCallback<WidgetUpdateAction>())
            )
        }

        Row(
            modifier = GlanceModifier.fillMaxWidth(),
            verticalAlignment = Alignment.Vertical.CenterVertically
        ) {
            Text(
                text = context.getString(R.string.widget_perspective),
                style = TextStyle(
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = GlanceTheme.colors.onPrimary
                ),
                modifier = GlanceModifier.defaultWeight()
            )

            Box(
                modifier = GlanceModifier
                    .cornerRadius(8.dp)
                    .background(GlanceTheme.colors.onPrimary)
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "${progressInfo.year}",
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = GlanceTheme.colors.primary
                    )
                )
            }
        }

        Spacer(modifier = GlanceModifier.defaultWeight())

        Row(
            modifier = GlanceModifier
                .fillMaxWidth()
                .padding(top = 6.dp),
            verticalAlignment = Alignment.Vertical.CenterVertically,
            horizontalAlignment = Alignment.Horizontal.Start
        ) {
            Text(
                text = progressInfo.dateLabel,
                style = TextStyle(
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = GlanceTheme.colors.onPrimary
                )
            )
        }

        Spacer(modifier = GlanceModifier.defaultWeight())

        Row(
            modifier = GlanceModifier
                .fillMaxWidth()
                .padding(top = 6.dp, bottom = 6.dp),
            verticalAlignment = Alignment.Vertical.CenterVertically
        ) {
            Text(
                text = context.getString(R.string.widget_year_journey),
                style = TextStyle(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = GlanceTheme.colors.onPrimary
                ),
                modifier = GlanceModifier.defaultWeight()
            )

            Text(
                text = "${progressInfo.currentDay} / ${progressInfo.maxDays}",
                style = TextStyle(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = GlanceTheme.colors.onPrimary
                )
            )
        }

        ProgressBar(
            progress = progressInfo.progress,
            availableWidth = availableWidth,
            modifier = GlanceModifier
        )

        Spacer(modifier = GlanceModifier.defaultWeight())

        Row(
            modifier = GlanceModifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            verticalAlignment = Alignment.Vertical.CenterVertically
        ) {
            Text(
                text = "${progressInfo.formattedPercentage} %",
                style = TextStyle(
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = GlanceTheme.colors.onPrimary
                ),
                modifier = GlanceModifier.defaultWeight()
            )

            Text(
                text = context.getString(R.string.widget_days_remaining, progressInfo.remainingDays),
                style = TextStyle(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = GlanceTheme.colors.onPrimary,
                    textAlign = TextAlign.End
                ),
                modifier = GlanceModifier.defaultWeight()
            )
        }
    }
}

@Composable
fun ProgressBar(
    progress: Float,
    availableWidth: Dp,
    modifier: GlanceModifier = GlanceModifier
) {
    val safeProgress = progress.coerceIn(0f, 1f)
    val filledWidth = availableWidth * safeProgress
    val barHeight = 16.dp
    val roundedCorner = barHeight / 2

    Box(
        contentAlignment = Alignment.CenterStart,
        modifier = modifier
            .fillMaxWidth()
            .height(barHeight)
            .cornerRadius(roundedCorner)
            .background(GlanceTheme.colors.onPrimary)
    ) {
        if (safeProgress > 0f && filledWidth > 0.dp) {
            Box(
                modifier = GlanceModifier
                    .width(filledWidth)
                    .fillMaxHeight()
                    .cornerRadius(roundedCorner)
                    .background(GlanceTheme.colors.onBackground),
                content = {}
            )
        }
    }
}
