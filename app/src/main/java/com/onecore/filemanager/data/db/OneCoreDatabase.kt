package com.onecore.filemanager.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.onecore.filemanager.data.model.BookmarkEntity
import com.onecore.filemanager.data.model.FileHistoryEntity
import com.onecore.filemanager.data.model.FolderPairEntity
import com.onecore.filemanager.data.model.WorkspaceEntity

@Database(
    entities = [WorkspaceEntity::class, BookmarkEntity::class, FolderPairEntity::class, FileHistoryEntity::class],
    version = 1,
    exportSchema = false
)
abstract class OneCoreDatabase : RoomDatabase() {
    abstract fun oneCoreDao(): OneCoreDao
}
