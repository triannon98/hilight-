package com.florian.hilightled

import android.os.Handler
import android.os.Looper
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class NotifService : NotificationListenerService() {

    private val handler = Handler(Looper.getMainLooper())

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        if (sbn.isOngoing) return
        val color = Prefs.getColor(this, sbn.packageName) ?: return
        LedBridge.setColor(color)
        handler.removeCallbacksAndMessages(null)
        handler.postDelayed({ LedBridge.off() }, 5000)
    }
}