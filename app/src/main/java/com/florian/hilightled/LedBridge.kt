package com.florian.hilightled

import android.content.ComponentName
import android.content.Context
import android.content.ServiceConnection
import android.os.IBinder
import rikka.shizuku.Shizuku

object LedBridge {
    private var service: ILedService? = null

    private val connection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName, binder: IBinder) {
            service = ILedService.Stub.asInterface(binder)
        }
        override fun onServiceDisconnected(name: ComponentName) {
            service = null
        }
    }

    fun bind(context: Context) {
        if (!Shizuku.pingBinder()) return
        if (Shizuku.checkSelfPermission() != android.content.pm.PackageManager.PERMISSION_GRANTED) return
        val args = Shizuku.UserServiceArgs(
            ComponentName(context.packageName, LedService::class.java.name)
        ).daemon(false).processNameSuffix("led").version(1)
        Shizuku.bindUserService(args, connection)
    }

    fun setColor(argb: Int) { service?.setColor(argb) }
    fun off() { service?.off() }
}