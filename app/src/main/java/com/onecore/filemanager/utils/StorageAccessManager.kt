package com.onecore.filemanager.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.Settings

class StorageAccessManager(private val context: Context) {

    enum class AccessMethod {
        DIRECT,
        MANAGE_EXTERNAL_STORAGE,
        SAF
    }

    fun detectMethod(): AccessMethod {
        return when {
            Build.VERSION.SDK_INT <= 29 -> AccessMethod.DIRECT
            Build.VERSION.SDK_INT <= 34 -> AccessMethod.MANAGE_EXTERNAL_STORAGE
            else -> AccessMethod.SAF
        }
    }

    fun hasManageExternalStorage(): Boolean =
        Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager()

    fun buildManageStorageIntent(): Intent =
        Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION)

    fun buildSafTreeIntent(): Intent = Intent(Intent.ACTION_OPEN_DOCUMENT_TREE).apply {
        addFlags(
            Intent.FLAG_GRANT_READ_URI_PERMISSION or
                Intent.FLAG_GRANT_WRITE_URI_PERMISSION or
                Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION
        )
    }

    fun persistUri(uri: Uri, flags: Int) {
        context.contentResolver.takePersistableUriPermission(
            uri,
            flags and (Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
        )
    }

    fun hasPersistedUri(uri: Uri): Boolean = context.contentResolver.persistedUriPermissions.any {
        it.uri == uri && it.isReadPermission
    }

    fun shouldRevalidateOnStart(): Boolean = Build.VERSION.SDK_INT >= 35
}
