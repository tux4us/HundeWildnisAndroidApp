package com.hundewildnis.app

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat

/**
 * BootReceiver – erinnert nach einem Geräteneustart per Benachrichtigung daran,
 * die Standortfreigabe wieder einzuschalten, wenn sie vorher aktiv war.
 *
 * Kein automatischer Dienststart: Ein Vordergrunddienst vom Typ "location" darf
 * ab Android 14 ohne Hintergrund-Standortberechtigung nicht aus dem
 * Hintergrund gestartet werden.
 *
 * Der Aktivierungszustand liegt in SharedPreferences, da
 * LocationShareService.isServiceRunning nur im Arbeitsspeicher existiert
 * und nach einem Neustart immer false ist.
 */
class BootReceiver : BroadcastReceiver() {

    companion object {
        private const val PREFS_NAME = "location_share_prefs"
        private const val REMINDER_CHANNEL_ID = "location_share_reminder_channel"
        private const val REMINDER_NOTIFICATION_ID = 1004
        const val KEY_SERVICE_WAS_ACTIVE = "service_was_active"

        /** Speichert den Aktivierungszustand persistent. Wird vom Service aufgerufen. */
        fun setServiceActive(context: Context, active: Boolean) {
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putBoolean(KEY_SERVICE_WAS_ACTIVE, active)
                .apply()
        }

        fun wasServiceActive(context: Context): Boolean =
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getBoolean(KEY_SERVICE_WAS_ACTIVE, false)

        /** Benachrichtigung, die beim Antippen die Standortfreigabe öffnet. */
        fun showResumeReminder(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) return

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val channel = NotificationChannel(
                    REMINDER_CHANNEL_ID,
                    context.getString(R.string.location_share_resume_channel_name),
                    NotificationManager.IMPORTANCE_DEFAULT
                )
                context.getSystemService(NotificationManager::class.java)
                    .createNotificationChannel(channel)
            }

            val openIntent = PendingIntent.getActivity(
                context, 0,
                Intent(context, LocationShareActivity::class.java),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val text = context.getString(R.string.location_share_resume_text)
            val notification = NotificationCompat.Builder(context, REMINDER_CHANNEL_ID)
                .setContentTitle(context.getString(R.string.location_share_resume_title))
                .setContentText(text)
                .setStyle(NotificationCompat.BigTextStyle().bigText(text))
                .setSmallIcon(R.drawable.ic_my_location)
                .setContentIntent(openIntent)
                .setAutoCancel(true)
                .build()

            NotificationManagerCompat.from(context).notify(REMINDER_NOTIFICATION_ID, notification)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED &&
            intent.action != "android.intent.action.QUICKBOOT_POWERON"
        ) return

        if (!wasServiceActive(context)) return

        // Nur einmal erinnern; der Dienst setzt den Wert beim nächsten Start selbst wieder.
        setServiceActive(context, false)
        showResumeReminder(context)
    }
}
