package de.lobianco.saftssh.mosh

import android.app.Application
import de.lobianco.saftssh.mosh.data.logging.LogFileManager

/** Only job: start log capture as early as possible, before anything else in the plugin runs. */
class MoshPluginApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        LogFileManager.init(this)
    }
}
