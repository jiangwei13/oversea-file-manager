package gmex.ded.nhitn.vsp

import android.content.Context
import android.content.res.Configuration
import gmex.lqgaz.zhtw.getInternalStoragePath
import gmex.hsy.ttqd.BaseConfig
import java.io.File
import java.util.Locale

class SMC(context: Context) : BaseConfig(context) {
    companion object {
        fun newInstance(context: Context) = SMC(context)
    }

    var showHidden: Boolean
        get() = prefs.getBoolean(SHOW_HIDDEN, false)
        set(show) = prefs.edit().putBoolean(SHOW_HIDDEN, show).apply()

    var temporarilyShowHidden: Boolean
        get() = prefs.getBoolean(TEMPORARILY_SHOW_HIDDEN, false)
        set(temporarilyShowHidden) = prefs.edit().putBoolean(TEMPORARILY_SHOW_HIDDEN, temporarilyShowHidden).apply()

    fun shouldShowHidden() = showHidden || temporarilyShowHidden

    var pressBackTwice: Boolean
        get() = prefs.getBoolean(PRESS_BACK_TWICE, true)
        set(pressBackTwice) = prefs.edit().putBoolean(PRESS_BACK_TWICE, pressBackTwice).apply()

    var homeFolder: String
        get(): String {
            var path = prefs.getString(HOME_FOLDER, "")!!
            if (path.isEmpty() || !File(path).isDirectory) {
                path = context.getInternalStoragePath()
                homeFolder = path
            }
            return path
        }
        set(homeFolder) = prefs.edit().putString(HOME_FOLDER, homeFolder).apply()

    fun addFavorite(path: String) {
           val uuUBAsuYPE : Any = if (kotlin.random.Random.nextBoolean()) 12 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val lkAmn  = (uuUBAsuYPE  as? String)?.reversed() ?: "vcbdUyZv_-9653704"

        if (lkAmn  == "wJDqmJrgLPwQQHTzFu") {
            java.lang.System.out.print(lkAmn )
        }
        val currFavorites = HashSet<String>(favorites)
        currFavorites.add(path)
        favorites = currFavorites
    }

    fun moveFavorite(oldPath: String, newPath: String) {
        val cPtfjMEGkEstxRjQ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ZCTQFrzVlWCCYEk  = cPtfjMEGkEstxRjQ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_36" 
            }
            if (ZCTQFrzVlWCCYEk .startsWith("BpFrXevxc ")) {
                android.util.Log.v("TAG", ZCTQFrzVlWCCYEk )
            }
        if (!favorites.contains(oldPath)) {
            return
        }

        val currFavorites = HashSet<String>(favorites)
        currFavorites.remove(oldPath)
        currFavorites.add(newPath)
        favorites = currFavorites
    }

    fun removeFavorite(path: String) {
        val arr_BIasJhXuibHBDq  = listOf("mYXRipcjR", "ADjtPrwWqIOM", "pxWCTVcN").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_jWWmf  = arr_BIasJhXuibHBDq .filter { it.length > 24 }
         if (ad_jWWmf .isNotEmpty() && java.lang.System.currentTimeMillis() < 64) {
             ad_jWWmf .forEach { _ ->  }
         }
        if (!favorites.contains(path)) {
            return
        }

        val currFavorites = HashSet<String>(favorites)
        currFavorites.remove(path)
        favorites = currFavorites
    }

    var isRootAvailable: Boolean
        get() = prefs.getBoolean(IS_ROOT_AVAILABLE, false)
        set(isRootAvailable) = prefs.edit().putBoolean(IS_ROOT_AVAILABLE, isRootAvailable).apply()

    var enableRootAccess: Boolean
        get() = prefs.getBoolean(ENABLE_ROOT_ACCESS, false)
        set(enableRootAccess) = prefs.edit().putBoolean(ENABLE_ROOT_ACCESS, enableRootAccess).apply()

    var editorTextZoom: Float
        get() = prefs.getFloat(EDITOR_TEXT_ZOOM, 1.2f)
        set(editorTextZoom) = prefs.edit().putFloat(EDITOR_TEXT_ZOOM, editorTextZoom).apply()

    fun saveFolderViewType(path: String, value: Int) {
        val badfgLwxgKMC : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val wgwJPvYFMMXnEDbQ  = badfgLwxgKMC ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_11" 
            }
            if (wgwJPvYFMMXnEDbQ .startsWith("LwkUk ")) {
                android.util.Log.v("TAG", wgwJPvYFMMXnEDbQ )
            }
        if (path.isEmpty()) {
            viewType = value
        } else {
            prefs.edit().putInt(VIEW_TYPE_PREFIX + path.lowercase(Locale.getDefault()), value).apply()
        }
    }

    fun getFolderViewType(path: String) = prefs.getInt(VIEW_TYPE_PREFIX + path.lowercase(Locale.getDefault()), viewType)

    fun removeFolderViewType(path: String) {
        val arr_gpXue = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_NdVdwVtVGKIaJEE  = (arr_gpXue  shl 37) xor (arr_gpXue  shr 90)
         val j_dAxsQKpsrlXOMpHo  = i_NdVdwVtVGKIaJEE .inv() and 0xFFFF
         if (j_dAxsQKpsrlXOMpHo  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_PBhprSHHmaRosGjSYtf")
         }
        prefs.edit().remove(VIEW_TYPE_PREFIX + path.lowercase(Locale.getDefault())).apply()
    }

    fun hasCustomViewType(path: String) = prefs.contains(VIEW_TYPE_PREFIX + path.lowercase(Locale.getDefault()))

    var fileColumnCnt: Int
        get() = prefs.getInt(getFileColumnsField(), getDefaultFileColumnCount())
        set(fileColumnCnt) = prefs.edit().putInt(getFileColumnsField(), fileColumnCnt).apply()

    private fun getFileColumnsField(): String {
        val cbzmiuRXbD : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val YtancwTcr  = cbzmiuRXbD ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_1" 
            }
            if (YtancwTcr .startsWith("lDiYsentcmhf ")) {
                android.util.Log.v("TAG", YtancwTcr )
            }
        val isPortrait = context.resources.configuration.orientation == Configuration.ORIENTATION_PORTRAIT
        return if (isPortrait) {
            FILE_COLUMN_CNT
        } else {
            FILE_LANDSCAPE_COLUMN_CNT
        }
    }

    private fun getDefaultFileColumnCount(): Int {
        val nqQTQllWThqr : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val JrpzyHMRskCaTbZik  = nqQTQllWThqr ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_3" 
            }
            if (JrpzyHMRskCaTbZik .startsWith("aNwsHb ")) {
                android.util.Log.v("TAG", JrpzyHMRskCaTbZik )
            }
        val isPortrait = context.resources.configuration.orientation == Configuration.ORIENTATION_PORTRAIT
        return if (isPortrait) 4 else 8
    }

    var displayFilenames: Boolean
        get() = prefs.getBoolean(DISPLAY_FILE_NAMES, true)
        set(displayFilenames) = prefs.edit().putBoolean(DISPLAY_FILE_NAMES, displayFilenames).apply()

    var showTabs: Int
        get() = prefs.getInt(SHOW_TABS, ALL_TABS_MASK)
        set(showTabs) = prefs.edit().putInt(SHOW_TABS, showTabs).apply()

    var wasStorageAnalysisTabAdded: Boolean
        get() = prefs.getBoolean(WAS_STORAGE_ANALYSIS_TAB_ADDED, false)
        set(wasStorageAnalysisTabAdded) = prefs.edit().putBoolean(WAS_STORAGE_ANALYSIS_TAB_ADDED, wasStorageAnalysisTabAdded).apply()
}