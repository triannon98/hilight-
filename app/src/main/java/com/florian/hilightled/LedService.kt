package com.florian.hilightled

import android.content.Context
import android.hardware.lights.Light
import android.hardware.lights.LightState
import android.hardware.lights.LightsManager
import android.hardware.lights.LightsRequest
import android.os.Looper

class LedService() : ILedService.Stub() {

    private var session: LightsManager.LightsSession? = null
    private var manager: LightsManager? = null

    constructor(context: Context) : this() {
        if (Looper.myLooper() == null) Looper.prepare()
        manager = context.getSystemService(LightsManager::class.java)
    }

    override fun setColor(argb: Int) {
        val m = manager ?: return
        val s = session ?: m.openSession().also { session = it }
        val builder = LightsRequest.Builder()
        for (light in m.lights) {
            if (light.type == Light.LIGHT_TYPE_APPLICATION) {
                builder.addLight(light, LightState.Builder().setColor(argb).build())
            }
        }
        s.requestLights(builder.build())
    }

    override fun off() {
        session?.close()
        session = null
    }

    override fun destroy() {
        off()
        System.exit(0)
    }
}