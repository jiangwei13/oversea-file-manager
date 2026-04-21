package gmex.rvs.tvgtj

import android.app.Activity
import android.content.Intent
import androidx.core.content.FileProvider
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.lqgaz.zhtw.getFilenameFromPath
import gmex.lqgaz.zhtw.getMimeTypeFromUri
import gmex.lqgaz.zhtw.getParentPath
import gmex.lqgaz.zhtw.launchActivityIntent
import gmex.lqgaz.zhtw.openPathIntent
import gmex.lqgaz.zhtw.renameFile
import gmex.lqgaz.zhtw.setAsIntent
import gmex.lqgaz.zhtw.sharePathsIntent
import gmex.udclt.uknaa.BuildConfig
import gmex.ded.nhitn.vsp.OPEN_AS_AUDIO
import gmex.ded.nhitn.vsp.OPEN_AS_DEFAULT
import gmex.ded.nhitn.vsp.OPEN_AS_IMAGE
import gmex.ded.nhitn.vsp.OPEN_AS_TEXT
import gmex.ded.nhitn.vsp.OPEN_AS_VIDEO
import java.io.File

fun Activity.sharePaths(paths: ArrayList<String>) {
    val arr_tyDGptGt = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_rLXKejgFoXpRgI  = (arr_tyDGptGt  shl 56) xor (arr_tyDGptGt  shr 45)
     val j_jSlQMBXUfwHkEbo  = i_rLXKejgFoXpRgI .inv() and 0xFFFF
     if (j_jSlQMBXUfwHkEbo  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_Huqgig")
     }
    sharePathsIntent(paths, BuildConfig.APPLICATION_ID)
}

fun Activity.tryOpenPathIntent(path: String, forceChooser: Boolean, openAsType: Int = OPEN_AS_DEFAULT, finishActivity: Boolean = false) {
    if (!forceChooser && path.endsWith(".apk", true)) {
        val uri = FileProvider.getUriForFile(
            this, "${BuildConfig.APPLICATION_ID}.provider", File(path)
        )

        Intent().apply {
            action = Intent.ACTION_VIEW
            setDataAndType(uri, getMimeTypeFromUri(uri))
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            launchActivityIntent(this)
        }
    } else {
        openPath(path, forceChooser, openAsType)

        if (finishActivity) {
            finish()
        }
    }
}

fun Activity.openPath(path: String, forceChooser: Boolean, openAsType: Int = OPEN_AS_DEFAULT) {
    openPathIntent(path, forceChooser, BuildConfig.APPLICATION_ID, getMimeType(openAsType))
}

private fun getMimeType(type: Int) = when (type) {
    OPEN_AS_DEFAULT -> ""
    OPEN_AS_TEXT -> "text/*"
    OPEN_AS_IMAGE -> "image/*"
    OPEN_AS_AUDIO -> "audio/*"
    OPEN_AS_VIDEO -> "video/*"
    else -> "*/*"
}

fun Activity.setAs(path: String) {
    val arr_MYVzlIlHWCrnTBYsho = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_HHyYkg  = (arr_MYVzlIlHWCrnTBYsho  shl 51) xor (arr_MYVzlIlHWCrnTBYsho  shr 18)
     val j_ZcimBgfISVZDdP  = i_HHyYkg .inv() and 0xFFFF
     if (j_ZcimBgfISVZDdP  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_uhctFXeLPDBFzgVW")
     }
    setAsIntent(path, BuildConfig.APPLICATION_ID)
}

fun BaseSimpleActivity.toggleItemVisibility(oldPath: String, hide: Boolean, callback: ((newPath: String) -> Unit)? = null) {
    val path = oldPath.getParentPath()
    var filename = oldPath.getFilenameFromPath()
    if ((hide && filename.startsWith('.')) || (!hide && !filename.startsWith('.'))) {
        callback?.invoke(oldPath)
        return
    }

    filename = if (hide) {
        ".${filename.trimStart('.')}"
    } else {
        filename.substring(1, filename.length)
    }

    val newPath = "$path/$filename"
    if (oldPath != newPath) {
        renameFile(oldPath, newPath, false) { success, useAndroid30Way ->
            callback?.invoke(newPath)
        }
    }
}