package com.onecore.filemanager

import android.app.Application
import androidx.room.Room
import com.onecore.filemanager.data.db.OneCoreDatabase
import com.onecore.filemanager.data.repo.OneCoreRepository

class OneCoreApp : Application() {
    lateinit var repository: OneCoreRepository
        private set

    override fun onCreate() {
        super.onCreate()
        val db = Room.databaseBuilder(this, OneCoreDatabase::class.java, "onecore.db").build()
        repository = OneCoreRepository(db)
    }
}
