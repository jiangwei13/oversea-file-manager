package com.tessera.filemanager.dialogs

import com.tessera.commons.extensions.*
import com.tessera.commons.helpers.isRPlus
import com.tessera.filemanager.R
import com.tessera.filemanager.activities.SimpleActivity
import com.tessera.filemanager.compose.CreateNewItemComposeDialog
import com.tessera.filemanager.helpers.RootHelpers
import java.io.File
import java.io.IOException

class CreateNewItemDialog(val activity: SimpleActivity, val path: String, val callback: (success: Boolean) -> Unit) {

    init {
        val dialog = CreateNewItemComposeDialog(activity) { isFolder, name ->
            if (name.isEmpty()) {
                activity.toast(R.string.empty_name)
            } else if (name.isAValidFilename()) {
                val newPath = "$path/$name"
                if (activity.getDoesFilePathExist(newPath)) {
                    activity.toast(R.string.name_taken)
                    return@CreateNewItemComposeDialog
                }

                if (isFolder) {
                    createDirectory(newPath) {
                        callback(it)
                    }
                } else {
                    createFile(newPath) {
                        callback(it)
                    }
                }
            } else {
                activity.toast(R.string.invalid_name)
            }
        }
        dialog.show()
    }

    private fun createDirectory(path: String, callback: (Boolean) -> Unit) {
        when {
            activity.needsStupidWritePermissions(path) -> activity.handleSAFDialog(path) {
                if (!it) {
                    return@handleSAFDialog
                }

                val documentFile = activity.getDocumentFile(path.getParentPath())
                if (documentFile == null) {
                    val error = String.format(activity.getString(R.string.could_not_create_folder), path)
                    activity.showErrorToast(error)
                    callback(false)
                    return@handleSAFDialog
                }
                documentFile.createDirectory(path.getFilenameFromPath())
                callback(true)
            }

            isRPlus() || path.startsWith(activity.internalStoragePath, true) -> {
                if (activity.isRestrictedSAFOnlyRoot(path)) {
                    activity.handleAndroidSAFDialog(path) {
                        if (!it) {
                            callback(false)
                            return@handleAndroidSAFDialog
                        }
                        if (activity.createAndroidSAFDirectory(path)) {
                            callback(true)
                        } else {
                            val error = String.format(activity.getString(R.string.could_not_create_folder), path)
                            activity.showErrorToast(error)
                            callback(false)
                        }
                    }
                } else {
                    if (File(path).mkdirs()) {
                        callback(true)
                    }
                }
            }

            else -> {
                RootHelpers(activity).createFileFolder(path, false) {
                    if (it) {
                        callback(true)
                    } else {
                        callback(false)
                    }
                }
            }
        }
    }

    private fun createFile(path: String, callback: (Boolean) -> Unit) {
        try {
            when {
                activity.isRestrictedSAFOnlyRoot(path) -> {
                    activity.handleAndroidSAFDialog(path) {
                        if (!it) {
                            callback(false)
                            return@handleAndroidSAFDialog
                        }
                        if (activity.createAndroidSAFFile(path)) {
                            callback(true)
                        } else {
                            val error = String.format(activity.getString(R.string.could_not_create_file), path)
                            activity.showErrorToast(error)
                            callback(false)
                        }
                    }
                }

                activity.needsStupidWritePermissions(path) -> {
                    activity.handleSAFDialog(path) {
                        if (!it) {
                            return@handleSAFDialog
                        }

                        val documentFile = activity.getDocumentFile(path.getParentPath())
                        if (documentFile == null) {
                            val error = String.format(activity.getString(R.string.could_not_create_file), path)
                            activity.showErrorToast(error)
                            callback(false)
                            return@handleSAFDialog
                        }
                        documentFile.createFile(path.getMimeType(), path.getFilenameFromPath())
                        callback(true)
                    }
                }

                isRPlus() || path.startsWith(activity.internalStoragePath, true) -> {
                    if (File(path).createNewFile()) {
                        callback(true)
                    }
                }

                else -> {
                    RootHelpers(activity).createFileFolder(path, true) {
                        if (it) {
                            callback(true)
                        } else {
                            callback(false)
                        }
                    }
                }
            }
        } catch (exception: IOException) {
            activity.showErrorToast(exception)
            callback(false)
        }
    }
}
