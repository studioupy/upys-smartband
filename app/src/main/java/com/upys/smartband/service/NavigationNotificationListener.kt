package com.upys.smartband.service

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log

/** Reads navigation notifications locally. No notification content is uploaded. */
class NavigationNotificationListener : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val packageName = sbn.packageName
        if (packageName != "com.google.android.apps.maps") return
        val extras = sbn.notification.extras
        val title = extras.getCharSequence("android.title")?.toString().orEmpty()
        val text = extras.getCharSequence("android.text")?.toString().orEmpty()
        val bigText = extras.getCharSequence("android.bigText")?.toString().orEmpty()
        val instruction = listOf(title, text, bigText).filter { it.isNotBlank() }.distinct().joinToString(" • ")
        Log.i("UpysNavigation", "Maps instruction received: $instruction")
        // TODO: expose latest instruction to the app UI and validate notification mirroring via Mi Fitness.
    }
}
