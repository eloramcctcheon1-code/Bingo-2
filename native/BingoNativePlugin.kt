package com.bingo2.browser

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.getcapacitor.*

@CapacitorPlugin(name = "BingoNative")
class BingoNativePlugin : Plugin() {

    override fun load() {
        super.load()
        requestPermissions()
    }

    private fun requestPermissions() {
        val permissions = mutableListOf<String>()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            permissions.add(Manifest.permission.ACTIVITY_RECOGNITION)
        }
        if (Build.VERSION.SDK_INT >= 33) {
            permissions.add(Manifest.permission.POST_NOTIFICATIONS)
        }
        val needed = permissions.filter {
            ContextCompat.checkSelfPermission(context, it) != PackageManager.PERMISSION_GRANTED
        }
        if (needed.isNotEmpty()) {
            ActivityCompat.requestPermissions(activity, needed.toTypedArray(), 1001)
        }
    }

    @PluginMethod
    fun getSteps(call: PluginCall) {
        requestPermissions()
        val prefs = context.getSharedPreferences("bingo", android.content.Context.MODE_PRIVATE)
        val ret = JSObject()
        ret.put("steps", prefs.getInt("stepsToday", 0))
        call.resolve(ret)
    }
}
