package com.nahwumastery.app

import android.app.Application
import com.nahwumastery.app.data.database.AppDatabase
import com.nahwumastery.app.data.repository.NahwuRepository
import com.nahwumastery.app.data.repository.SettingsRepository

class NahwuApp : Application() {

    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { NahwuRepository(database) }
    val settings by lazy { SettingsRepository(this) }
}
