package com.onecore.filemanager.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workspaces")
data class WorkspaceEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val panelMode: String = "single",
    val leftPath: String = "/storage/emulated/0",
    val rightPath: String = "/storage/emulated/0/Download",
    val sortMode: String = "name",
    val viewMode: String = "list"
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val path: String,
    val label: String,
    val color: String = "green",
    val note: String = ""
)

@Entity(tableName = "folder_pairs")
data class FolderPairEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sourcePath: String,
    val targetPath: String,
    val syncType: String = "one_way",
    val schedule: String = "manual"
)

@Entity(tableName = "file_history")
data class FileHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val action: String,
    val source: String,
    val destination: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)
