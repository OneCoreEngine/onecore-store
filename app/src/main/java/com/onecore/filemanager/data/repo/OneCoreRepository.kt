package com.onecore.filemanager.data.repo

import com.onecore.filemanager.data.db.OneCoreDatabase
import com.onecore.filemanager.data.model.BookmarkEntity
import com.onecore.filemanager.data.model.FileHistoryEntity
import com.onecore.filemanager.data.model.FolderPairEntity
import com.onecore.filemanager.data.model.WorkspaceEntity

class OneCoreRepository(private val db: OneCoreDatabase) {
    val workspaces = db.oneCoreDao().getWorkspaces()
    val bookmarks = db.oneCoreDao().getBookmarks()
    val folderPairs = db.oneCoreDao().getFolderPairs()
    val history = db.oneCoreDao().getHistory()

    suspend fun createDefaultWorkspace() {
        db.oneCoreDao().insertWorkspace(WorkspaceEntity(name = "All Apps"))
    }

    suspend fun addBookmark(path: String, label: String) {
        db.oneCoreDao().insertBookmark(BookmarkEntity(path = path, label = label))
    }

    suspend fun pairFolders(source: String, target: String) {
        db.oneCoreDao().insertFolderPair(FolderPairEntity(sourcePath = source, targetPath = target))
    }

    suspend fun recordAction(action: String, source: String, destination: String? = null) {
        db.oneCoreDao().insertHistory(FileHistoryEntity(action = action, source = source, destination = destination))
    }
}
