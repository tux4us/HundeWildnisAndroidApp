package com.hundewildnis.app

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.SystemClock
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat

/**
 * Hinweise während der Navigation, auch bei ausgeschaltetem Bildschirm.
 * Die Vibration läuft über Benachrichtigungskanäle und folgt damit den
 * System- und "Nicht stören"-Einstellungen.
 */
object NavigationAlerts {

    private const val CHANNEL_OFF_ROUTE = "nav_alert_offroute"
    private const val CHANNEL_WAYPOINT = "nav_alert_waypoint"
    private const val ID_OFF_ROUTE = 2002
    private const val ID_WAYPOINT = 2003
    private const val OFF_ROUTE_MIN_INTERVAL_MS = 60_000L

    // Muster: Pause, Vibration, Pause, Vibration ... (ms)
    private val PATTERN_OFF_ROUTE = longArrayOf(0, 600, 250, 600, 250, 600)
    private val PATTERN_WAYPOINT = longArrayOf(0, 200, 200, 200)

    private var lastOffRouteAlertMs = 0L

    fun offRoute(context: Context) {
        val now = SystemClock.elapsedRealtime()
        if (lastOffRouteAlertMs != 0L && now - lastOffRouteAlertMs < OFF_ROUTE_MIN_INTERVAL_MS) return
        lastOffRouteAlertMs = now
        show(
            context, ID_OFF_ROUTE, CHANNEL_OFF_ROUTE,
            context.getString(R.string.nav_alert_channel_offroute), PATTERN_OFF_ROUTE,
            context.getString(R.string.nav_alert_offroute_title),
            context.getString(R.string.nav_alert_offroute_text)
        )
    }

    fun waypointReached(context: Context, name: String) {
        show(
            context, ID_WAYPOINT, CHANNEL_WAYPOINT,
            context.getString(R.string.nav_alert_channel_waypoint), PATTERN_WAYPOINT,
            context.getString(R.string.nav_alert_waypoint_title),
            context.getString(R.string.nav_alert_waypoint_text, name)
        )
    }

    fun cancel(context: Context) {
        lastOffRouteAlertMs = 0L
        NotificationManagerCompat.from(context).apply {
            cancel(ID_OFF_ROUTE)
            cancel(ID_WAYPOINT)
        }
    }

    private fun show(
        context: Context, id: Int, channelId: String, channelName: String,
        pattern: LongArray, title: String, text: String
    ) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, channelName, NotificationManager.IMPORTANCE_HIGH).apply {
                enableVibration(true)
                vibrationPattern = pattern
            }
            context.getSystemService(NotificationManager::class.java)
                .createNotificationChannel(channel)
        }

        val openIntent = PendingIntent.getActivity(
            context, 0,
            Intent(context, LocationActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, channelId)
            .setContentTitle(title)
            .setContentText(text)
            .setSmallIcon(R.drawable.ic_my_location)
            .setContentIntent(openIntent)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setVibrate(pattern)
            .setAutoCancel(true)
            .setTimeoutAfter(30_000L)
            .build()

        // Vorherigen Hinweis entfernen, damit erneut vibriert wird
        NotificationManagerCompat.from(context).apply {
            cancel(id)
            notify(id, notification)
        }
    }
}
