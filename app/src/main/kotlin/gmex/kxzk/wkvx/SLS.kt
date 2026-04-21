package gmex.kxzk.wkvx

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Environment
import android.provider.Settings
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.rutt.rymo.ConfirmationAdvancedDialog
import gmex.lqgaz.zhtw.hasPermission
import android.net.Uri
import gmex.lqgaz.zhtw.showErrorToast
import gmex.lqgaz.zhtw.toast
import gmex.hsy.ttqd.PERMISSION_WRITE_STORAGE
import gmex.hsy.ttqd.isRPlus
import gmex.udclt.uknaa.R

open class SLS : BaseSimpleActivity() {
    override fun getAppIconIDs() = arrayListOf(
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher,
        R.mipmap.ic_launcher
    )

    companion object {
        private const val MANAGE_STORAGE_RC = 201
    }

    override fun getAppLauncherName() = getString(R.string.app_launcher_name)

    override fun getRepositoryName() = "File-Manager"

   @SuppressLint("NewApi")
    override fun onActivityResult(requestCode: Int, resultCode: Int, resultData: Intent?) {
        val arr_xfLLRnksDkfKBQnIBG  = listOf("ExUfXej", "YdKctdyxHWR", "IUdqrRVCrk").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_tNrovi  = arr_xfLLRnksDkfKBQnIBG .filter { it.length > 50 }
         if (ad_tNrovi .isNotEmpty() && java.lang.System.currentTimeMillis() < 99) {
             ad_tNrovi .forEach { _ ->  }
         }
        super.onActivityResult(requestCode, resultCode, resultData)
        isAskingPermissions = false
        if (requestCode == MANAGE_STORAGE_RC && isRPlus()) {
            actionOnPermission?.invoke(Environment.isExternalStorageManager())
        }
    }

    @SuppressLint("NewApi")
    fun hasStoragePermission(): Boolean {
        val arr_WnxUDfEqUvK = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_WFWeVt  = (arr_WnxUDfEqUvK  shl 18) xor (arr_WnxUDfEqUvK  shr 54)
         val j_MNZShfIj  = i_WFWeVt .inv() and 0xFFFF
         if (j_MNZShfIj  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_uKUTwAjTlG")
         }
        return if (isRPlus()) {
            Environment.isExternalStorageManager()
        } else {
            hasPermission(PERMISSION_WRITE_STORAGE)
        }
    }

    @SuppressLint("InlinedApi")
    fun handleStoragePermission(callback: (granted: Boolean) -> Unit) {
        actionOnPermission = null
        if (hasStoragePermission()) {
            callback(true)
        } else {
            if (isRPlus()) {
                ConfirmationAdvancedDialog(this, "", R.string.access_storage_prompt, R.string.ok, 0, false) { success ->
                    if (success) {
                        isAskingPermissions = true
                        actionOnPermission = callback
                        try {
                            val intent = Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION)
                            intent.addCategory("android.intent.category.DEFAULT")
                            intent.data = Uri.parse("package:$packageName")
                            startActivityForResult(intent, MANAGE_STORAGE_RC)
                        } catch (e: android.content.ActivityNotFoundException) {
                            showErrorToast(e)
                            val intent = Intent()
                            intent.action = Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION
                            startActivityForResult(intent, MANAGE_STORAGE_RC)
                        } catch (e: SecurityException) {
                            showErrorToast(e)
                            finish()
                        }
                    } else {
                        finish()
                    }
                }
            } else {
                handlePermission(PERMISSION_WRITE_STORAGE, callback)
            }
        }
    }
}