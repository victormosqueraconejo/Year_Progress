package com.example.yearprogress

import android.content.Context
import androidx.glance.appwidget.updateAll
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import java.time.Duration
import java.time.ZonedDateTime
import java.util.concurrent.TimeUnit

object WidgetUpdateScheduler {

    private const val MIDNIGHT_WORK_NAME = "year_progress_midnight_update"

    fun scheduleMidnightUpdate(context: Context) {
        val now = ZonedDateTime.now()
        val nextMidnight = now.toLocalDate().plusDays(1).atStartOfDay(now.zone).plusSeconds(1)
        val delayMillis = Duration.between(now, nextMidnight).toMillis().coerceAtLeast(1_000L)

        val request = OneTimeWorkRequestBuilder<MidnightUpdateWorker>()
            .setInitialDelay(delayMillis, TimeUnit.MILLISECONDS)
            .build()

        WorkManager.getInstance(context.applicationContext).enqueueUniqueWork(
            MIDNIGHT_WORK_NAME,
            ExistingWorkPolicy.REPLACE,
            request
        )
    }

    fun cancelScheduledUpdates(context: Context) {
        WorkManager.getInstance(context.applicationContext).cancelUniqueWork(MIDNIGHT_WORK_NAME)
    }
}

class MidnightUpdateWorker(
    appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            YearProgressWidget().updateAll(applicationContext)
            WidgetUpdateScheduler.scheduleMidnightUpdate(applicationContext)
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
