package com.example.yearprogress

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.glance.appwidget.updateAll
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.yearprogress.components.NativeCircularProgress
import com.example.yearprogress.components.NativeProgressBar
import com.example.yearprogress.repository.WidgetSelectionRepository
import com.example.yearprogress.ui.theme.YearProgressTheme
import com.example.yearprogress.utils.YearProgressCalculator
import com.example.yearprogress.viewmodel.WidgetSelectionViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            YearProgressTheme {
                val appContext = applicationContext
                val viewModel: WidgetSelectionViewModel = viewModel(
                    factory = WidgetSelectionViewModel.Factory(
                        repository = WidgetSelectionRepository(appContext),
                        onVariantUpdated = {
                            YearProgressWidget().updateAll(appContext)
                        }
                    )
                )

                val snackbarHostState = remember { SnackbarHostState() }
                val coroutineScope = rememberCoroutineScope()
                val context = LocalContext.current
                val selectedVariant by viewModel.selectionVariant.collectAsState(
                    initial = WidgetSelectionRepository.DEFAULT_VARIANT
                )
                val progressInfo = remember { YearProgressCalculator.calculate() }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
                ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.screen_title),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = stringResource(R.string.screen_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CardSelectVariant(
                                previewBlock = { NativeProgressBar(progressInfo) },
                                text = stringResource(R.string.variant_bar_title),
                                isSelected = selectedVariant == WidgetSelectionRepository.VARIANT_BAR,
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    viewModel.selectVariant(WidgetSelectionRepository.VARIANT_BAR)
                                }
                            )

                            CardSelectVariant(
                                previewBlock = { NativeCircularProgress(progressInfo) },
                                text = stringResource(R.string.variant_circular_title),
                                isSelected = selectedVariant == WidgetSelectionRepository.VARIANT_CIRCULAR,
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    viewModel.selectVariant(WidgetSelectionRepository.VARIANT_CIRCULAR)
                                }
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        val unsupportedMessage = stringResource(R.string.pin_widget_unsupported)
                        val requestedMessage = stringResource(R.string.pin_widget_requested)

                        Button(
                            onClick = {
                                val pinned = requestPinWidget(context)
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar(
                                        if (pinned) requestedMessage else unsupportedMessage
                                    )
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(text = stringResource(R.string.pin_widget_button))
                        }
                    }
                }
            }
        }
    }

    private fun requestPinWidget(context: android.content.Context): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return false
        val appWidgetManager = AppWidgetManager.getInstance(context)
        if (!appWidgetManager.isRequestPinAppWidgetSupported) return false
        val provider = ComponentName(context, GlanceYearProgressWidgetReceiver::class.java)
        return appWidgetManager.requestPinAppWidget(provider, null, null)
    }
}

@Composable
fun CardSelectVariant(
    previewBlock: @Composable () -> Unit,
    text: String,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    ElevatedCard(
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isSelected) 8.dp else 2.dp
        ),
        colors = CardDefaults.elevatedCardColors(
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surfaceVariant
            }
        ),
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        onClick = {
            if (!isSelected) {
                onClick()
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                previewBlock()
            }

            Text(
                text = text,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 4.dp),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleSmall
            )
        }
    }
}
