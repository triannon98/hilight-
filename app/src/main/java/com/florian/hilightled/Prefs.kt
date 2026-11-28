package com.florian.hilightled

import android.content.Context

object Prefs {
    private fun sp(c: Context) =
        c.getSharedPreferences("colors", Context.MODE_PRIVATE)

    fun getColor(c: Context, pkg: String): Int? {
        val s = sp(c)
        return if (s.contains(pkg)) s.getInt(pkg, 0) else null
    }

    fun setColor(c: Context, pkg: String, argb: Int) {
        sp(c).edit().putInt(pkg, argb).apply()
    }

    fun all(c: Context): Map<String, Int> =
        sp(c).all.mapValues { it.value as Int }
}