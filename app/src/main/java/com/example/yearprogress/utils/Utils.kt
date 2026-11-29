package com.example.yearprogress.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import androidx.datastore.preferences.preferencesDataStore
import com.example.yearprogress.createCircularProgressBitmap

object Utils {

    val Context.dataStore by preferencesDataStore(name = "setting")

    private const val CIRCULAR_BITMAP_SIZE_PX = 220
    private const val CIRCULAR_STROKE_PX = 18f

    fun getCircularTrackMaskBitmap(): Bitmap {
        return createCircularProgressBitmap(
            sizePx = CIRCULAR_BITMAP_SIZE_PX,
            progress = 1f,
            trackColor = Color.WHITE,
            progressColor = Color.TRANSPARENT,
            strokePx = CIRCULAR_STROKE_PX
        )
    }

    fun getCircularProgressMaskBitmap(progress: Float): Bitmap {
        return createCircularProgressBitmap(
            sizePx = CIRCULAR_BITMAP_SIZE_PX,
            progress = progress,
            trackColor = Color.TRANSPARENT,
            progressColor = Color.WHITE,
            strokePx = CIRCULAR_STROKE_PX
        )
    }
}
