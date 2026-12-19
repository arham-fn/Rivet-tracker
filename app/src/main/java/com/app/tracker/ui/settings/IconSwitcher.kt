package com.app.tracker.ui.settings

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager

object IconSwitcher {
    private val aliases = mapOf(
        "default" to "com.app.tracker.LauncherDefault",
        "hazard" to "com.app.tracker.LauncherHazard",
    )

    fun switchTo(context: Context, aliasKey: String) {
        val pm = context.packageManager
        aliases.forEach { (key, className) ->
            val state = if (key == aliasKey) {
                PackageManager.COMPONENT_ENABLED_STATE_ENABLED
            } else {
                PackageManager.COMPONENT_ENABLED_STATE_DISABLED
            }
            pm.setComponentEnabledSetting(
                ComponentName(context, className),
                state,
                PackageManager.DONT_KILL_APP
            )
        }
    }
}
