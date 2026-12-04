package dev.georgerahul.cmftalk

import android.content.Context
import android.content.Intent
import android.provider.Settings

/**
 * Opens the system Bluetooth settings, where the headphones are connected. The app then links up
 * by itself. Some devices (Fire TV) may not have that screen, so it falls back to Settings.
 */
fun openBluetoothSettings(ctx: Context) {
    for (action in listOf(Settings.ACTION_BLUETOOTH_SETTINGS, Settings.ACTION_SETTINGS)) {
        val ok = runCatching {
            ctx.startActivity(Intent(action).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }.isSuccess
        if (ok) return
    }
}
