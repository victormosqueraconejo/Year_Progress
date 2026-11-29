package com.example.yearprogress

import android.appwidget.AppWidgetManager
import android.content.Context
import android.os.Build
import android.widget.RemoteViews
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.glance.GlanceId
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.provideContent
import androidx.glance.material3.ColorProviders
import com.example.yearprogress.components.CircularProgressVariant
import com.example.yearprogress.components.ProgressBarVariant
import com.example.yearprogress.repository.WidgetSelectionRepository
import com.example.yearprogress.ui.theme.DarkColorScheme
import com.example.yearprogress.ui.theme.LightColorScheme
import com.example.yearprogress.utils.Utils.getCircularProgressMaskBitmap
import com.example.yearprogress.utils.Utils.getCircularTrackMaskBitmap
import com.example.yearprogress.utils.YearProgressCalculator

class YearProgressWidget : GlanceAppWidget() {

    override val sizeMode: SizeMode = SizeMode.Exact

    override suspend fun provideGlance(
        context: Context,
        id: GlanceId
    ) {
        val progressInfo = YearProgressCalculator.calculate()
        val selectedVariant = WidgetSelectionRepository(context).getSelectedVariant()

        // Decode bitmaps once before provideContent and only when circular variant is selected.
        val trackBitmap = if (selectedVariant == WidgetSelectionRepository.VARIANT_CIRCULAR) {
            getCircularTrackMaskBitmap()
        } else {
            null
        }
        val progressBitmap = if (selectedVariant == WidgetSelectionRepository.VARIANT_CIRCULAR) {
            getCircularProgressMaskBitmap(progressInfo.progress)
        } else {
            null
        }

        val lightScheme = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            dynamicLightColorScheme(context)
        } else {
            LightColorScheme
        }
        val darkScheme = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            dynamicDarkColorScheme(context)
        } else {
            DarkColorScheme
        }

        val glanceColorProviders = ColorProviders(
            light = lightScheme,
            dark = darkScheme
        )

        provideContent {
            GlanceTheme(colors = glanceColorProviders) {
                if (selectedVariant == WidgetSelectionRepository.VARIANT_CIRCULAR &&
                    trackBitmap != null &&
                    progressBitmap != null
                ) {
                    CircularProgressVariant(
                        trackImage = trackBitmap,
                        progressImage = progressBitmap,
                        progressInfo = progressInfo
                    )
                } else {
                    ProgressBarVariant(
                        progressInfo = progressInfo
                    )
                }
            }
        }
    }

    override fun onCompositionError(
        context: Context,
        glanceId: GlanceId,
        appWidgetId: Int,
        throwable: Throwable
    ) {
        val fallback = RemoteViews(context.packageName, R.layout.widget_error_fallback)
        AppWidgetManager.getInstance(context).updateAppWidget(appWidgetId, fallback)
    }
}
