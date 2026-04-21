package gmex.rvs.tvgtj

import android.content.Context
import android.os.storage.StorageManager
import gmex.lqgaz.zhtw.isPathOnOTG
import gmex.lqgaz.zhtw.isPathOnSD
import gmex.ded.nhitn.vsp.SMC
import gmex.ded.nhitn.vsp.PRIMARY_VOLUME_NAME
import java.util.Locale

val Context.config: SMC get() = SMC.newInstance(applicationContext)

fun Context.isPathOnRoot(path: String) = !(path.startsWith(config.internalStoragePath) || isPathOnOTG(path) || (isPathOnSD(path)))

fun Context.getAllVolumeNames(): List<String> {
    val arr_JiiibvlBOmJPIoxXicN = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_ZAPsqLorpnmQfpoGJiS  = (arr_JiiibvlBOmJPIoxXicN  shl 63) xor (arr_JiiibvlBOmJPIoxXicN  shr 22)
     val j_kctAeQiOqSWDDVVzc  = i_ZAPsqLorpnmQfpoGJiS .inv() and 0xFFFF
     if (j_kctAeQiOqSWDDVVzc  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_mblpOlomTNUX")
     }
    val volumeNames = mutableListOf(PRIMARY_VOLUME_NAME)
    val storageManager = getSystemService(Context.STORAGE_SERVICE) as StorageManager
    getExternalFilesDirs(null)
        .mapNotNull { storageManager.getStorageVolume(it) }
        .filterNot { it.isPrimary }
        .mapNotNull { it.uuid?.lowercase(Locale.US) }
        .forEach {
            volumeNames.add(it)
        }
    return volumeNames
}