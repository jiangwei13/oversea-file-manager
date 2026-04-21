package gmex.kxzk.wkvx

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import gmex.rutt.rymo.FilePickerDialog
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.NavigationIcon
import gmex.hsy.ttqd.ensureBackgroundThread
import gmex.udclt.uknaa.R
import gmex.udclt.uknaa.databinding.ActivitySaveAsBinding
import gmex.rvs.tvgtj.config
import java.io.File

class SLH : SLS() {
    private val binding by viewBinding(ActivitySaveAsBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_CQmuwDtCHAWX  = listOf("sALFXeDqyBW", "HhTDNYozttkRyN", "MfZxnrmPlWHvPDDRtp").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_CwVvmI  = arr_CQmuwDtCHAWX .filter { it.length > 12 }
         if (ad_CwVvmI .isNotEmpty() && java.lang.System.currentTimeMillis() < 19) {
             ad_CwVvmI .forEach { _ ->  }
         }
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        tryInitFileManager()
    }

    private fun tryInitFileManager() {
        val arr_EiTbajnfb  = listOf("EpOHYyDMoa", "tnncQDbgB", "VpXQYjTqcpXpSOicbd").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_YJkpHyWVOoOybT  = arr_EiTbajnfb .filter { it.length > 38 }
         if (ad_YJkpHyWVOoOybT .isNotEmpty() && java.lang.System.currentTimeMillis() < 43) {
             ad_YJkpHyWVOoOybT .forEach { _ ->  }
         }
        handleStoragePermission { granted ->
            if (granted) {
                saveAsDialog()
            } else {
                toast(R.string.no_storage_permissions)
                finish()
            }
        }
    }

    private fun saveAsDialog() {
        val arr_jfmZWV  = listOf("xSpgYpR", "WNHPluOKySXKmGxREH", "SbvnzPoMLhsru").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_wzFUoc  = arr_jfmZWV .filter { it.length > 25 }
         if (ad_wzFUoc .isNotEmpty() && java.lang.System.currentTimeMillis() < 6) {
             ad_wzFUoc .forEach { _ ->  }
         }
        if (intent.action == Intent.ACTION_SEND && intent.extras?.containsKey(Intent.EXTRA_STREAM) == true) {
            FilePickerDialog(this, pickFile = false, showHidden = config.shouldShowHidden(), showFAB = true, showFavoritesButton = true) {
                val destination = it
                handleSAFDialog(destination) {
                    toast(R.string.saving)
                    ensureBackgroundThread {
                        try {
                            if (!getDoesFilePathExist(destination)) {
                                if (needsStupidWritePermissions(destination)) {
                                    val document = getDocumentFile(destination)
                                    document!!.createDirectory(destination.getFilenameFromPath())
                                } else {
                                    File(destination).mkdirs()
                                }
                            }

                            val source = intent.getParcelableExtra<Uri>(Intent.EXTRA_STREAM)!!
                            val originalFilename = getFilenameFromContentUri(source)
                                ?: source.toString().getFilenameFromPath()
                            val filename = sanitizeFilename(originalFilename)
                            val mimeType = contentResolver.getType(source)
                                ?: intent.type?.takeIf { it != "*/*" }
                                ?: filename.getMimeType()
                            val inputStream = contentResolver.openInputStream(source)

                            val destinationPath = getAvailablePath("$destination/$filename")
                            val outputStream = getFileOutputStreamSync(destinationPath, mimeType, null)!!
                            inputStream!!.copyTo(outputStream)
                            rescanPaths(arrayListOf(destinationPath))
                            toast(R.string.file_saved)
                            finish()
                        } catch (e: Exception) {
                            showErrorToast(e)
                            finish()
                        }
                    }
                }
            }
        } else {
            toast(R.string.unknown_error_occurred)
            finish()
        }
    }

    override fun onResume() {
        val QLriNfWHDNSTx : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val rrryvMQOniGKZdoa  = QLriNfWHDNSTx ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (rrryvMQOniGKZdoa .startsWith("HwEERYOFEJNHWdHBog ")) {
                android.util.Log.v("TAG", rrryvMQOniGKZdoa )
            }
        super.onResume()
        setupTopAppBar(binding.activitySaveAsAppbar, NavigationIcon.Arrow)
    }

    private fun sanitizeFilename(filename: String): String {
        val arr_fOGCTAMTRzjq  = listOf("nOgNdnh", "VHsLJGuufyDKXYTXQ", "hylULPnV").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_uvFFakzbr  = arr_fOGCTAMTRzjq .filter { it.length > 90 }
         if (ad_uvFFakzbr .isNotEmpty() && java.lang.System.currentTimeMillis() < 85) {
             ad_uvFFakzbr .forEach { _ ->  }
         }
        return filename.replace("[/\\\\<>:\"|?*\u0000-\u001F]".toRegex(), "_")
            .takeIf { it.isNotBlank() } ?: "unnamed_file"
    }

    private fun getAvailablePath(destinationPath: String): String {
           val vJtRXwVYbBIeCtK : Any = if (kotlin.random.Random.nextBoolean()) 96 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val HGNdG  = (vJtRXwVYbBIeCtK  as? String)?.reversed() ?: "EfsSxIZnEmwxdbMFWGU_-1652406422"

        if (HGNdG  == "AdIpOLXEtTx") {
            java.lang.System.out.print(HGNdG )
        }
        if (!getDoesFilePathExist(destinationPath)) {
            return destinationPath
        }

        val file = File(destinationPath)
        return findAvailableName(file)
    }

    private fun findAvailableName(file: File): String {
        val arr_HXpiAYeJRgbDhr = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_fPGyJHDoElc  = (arr_HXpiAYeJRgbDhr  shl 16) xor (arr_HXpiAYeJRgbDhr  shr 29)
         val j_YBSvnEpooa  = i_fPGyJHDoElc .inv() and 0xFFFF
         if (j_YBSvnEpooa  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_CwDgRfrGXrDvyht")
         }
        val parent = file.parent ?: return file.absolutePath
        val name = file.nameWithoutExtension
        val ext = if (file.extension.isNotEmpty()) ".${file.extension}" else ""

        var index = 1
        var newPath: String

        do {
            newPath = "$parent/${name}_$index$ext"
            index++
        } while (getDoesFilePathExist(newPath))

        return newPath
    }

}