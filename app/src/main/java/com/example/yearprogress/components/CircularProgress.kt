package com.example.yearprogress.components

import android.graphics.Bitmap
import androidx.compose.runtime.Composable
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
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextAlign
import androidx.glance.text.TextStyle
import com.example.yearprogress.R
import com.example.yearprogress.WidgetUpdateAction
import com.example.yearprogress.utils.YearProgressInfo

@Composable
fun CircularProgressVariant(
    trackImage: Bitmap,
    progressImage: Bitmap,
    progressInfo: YearProgressInfo
) {
    val context = LocalContext.current
    val size = LocalSize.current
    val isCompact = size.height < 120.dp

    Column(
        modifier = GlanceModifier
            .fillMaxSize()
            .cornerRadius(16.dp)
            .background(GlanceTheme.colors.primary)
            .padding(8.dp)
    ) {
        Row(
            modifier = GlanceModifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${progressInfo.year}",
                modifier = GlanceModifier
                    .defaultWeight()
                    .padding(horizontal = 4.dp),
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = GlanceTheme.colors.onPrimary
                )
            )

            Image(
                provider = ImageProvider(R.drawable.ic_refresh),
                contentDescription = context.getString(R.string.widget_refresh),
                modifier = GlanceModifier
                    .padding(end = 4.dp)
                    .size(24.dp)
                    .clickable(onClick = actionRunCallback<WidgetUpdateAction>()),
                colorFilter = ColorFilter.tint(GlanceTheme.colors.onPrimary)
            )
        }

        Spacer(modifier = GlanceModifier.defaultWeight())

        if (!isCompact) {
            Column(
                modifier = GlanceModifier.fillMaxWidth(),
                horizontalAlignment = Alignment.Horizontal.CenterHorizontally,
                verticalAlignment = Alignment.Vertical.CenterVertically
            ) {
                Box(
                    modifier = GlanceModifier.size(100.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        provider = ImageProvider(trackImage),
                        contentDescription = null,
                        modifier = GlanceModifier.fillMaxSize(),
                        colorFilter = ColorFilter.tint(GlanceTheme.colors.onBackground)
                    )
                    Image(
                        provider = ImageProvider(progressImage),
                        contentDescription = null,
                        modifier = GlanceModifier.fillMaxSize(),
                        colorFilter = ColorFilter.tint(GlanceTheme.colors.onPrimary)
                    )
                    Text(
                        text = "${progressInfo.formattedPercentage}%",
                        style = TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = GlanceTheme.colors.onPrimary
                        )
                    )
                }
            }
        } else {
            Text(
                text = "${progressInfo.formattedPercentage}%",
                modifier = GlanceModifier.fillMaxWidth(),
                style = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = GlanceTheme.colors.onPrimary
                )
            )
        }

        Spacer(modifier = GlanceModifier.defaultWeight())

        Text(
            text = "${progressInfo.currentDay}/${progressInfo.maxDays}",
            modifier = GlanceModifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            style = TextStyle(
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = GlanceTheme.colors.onPrimary
            )
        )

        Text(
            text = progressInfo.dateLabel,
            modifier = GlanceModifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            style = TextStyle(
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                fontSize = 16.sp,
                color = GlanceTheme.colors.onPrimary
            )
        )
    }
}
