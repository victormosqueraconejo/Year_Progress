package com.example.yearprogress.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import com.example.yearprogress.utils.Utils.dataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class WidgetSelectionRepository(
    private val context: Context
) {
    val selectedVariantFlow: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[VARIANT_KEY] ?: DEFAULT_VARIANT
    }

    suspend fun getSelectedVariant(): Int = selectedVariantFlow.first()

    suspend fun setSelectedVariant(variantId: Int) {
        context.dataStore.edit { preferences ->
            preferences[VARIANT_KEY] = variantId
        }
    }

    companion object {
        val VARIANT_KEY = intPreferencesKey("widget_variant")
        const val VARIANT_BAR = 1
        const val VARIANT_CIRCULAR = 2
        const val DEFAULT_VARIANT = VARIANT_BAR
    }
}
