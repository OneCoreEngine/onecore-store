package com.onecore.filemanager.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.onecore.filemanager.data.model.BookmarkEntity
import com.onecore.filemanager.data.model.FileHistoryEntity
import com.onecore.filemanager.data.model.FolderPairEntity
import com.onecore.filemanager.data.model.WorkspaceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OneCoreDao {
    @Query("SELECT * FROM workspaces ORDER BY id ASC")
    fun getWorkspaces(): Flow<List<WorkspaceEntity>>

    @Insert
    suspend fun insertWorkspace(item: WorkspaceEntity)

    @Query("SELECT * FROM bookmarks ORDER BY id DESC LIMIT 10")
    fun getBookmarks(): Flow<List<BookmarkEntity>>

    @Insert
    suspend fun insertBookmark(item: BookmarkEntity)

    @Query("SELECT * FROM folder_pairs ORDER BY id DESC")
    fun getFolderPairs(): Flow<List<FolderPairEntity>>

    @Insert
    suspend fun insertFolderPair(item: FolderPairEntity)

    @Query("SELECT * FROM file_history ORDER BY timestamp DESC LIMIT 100")
    fun getHistory(): Flow<List<FileHistoryEntity>>

    @Insert
    suspend fun insertHistory(item: FileHistoryEntity)
}
