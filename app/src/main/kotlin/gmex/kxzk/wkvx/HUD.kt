package gmex.kxzk.wkvx

import android.net.Uri
import android.os.Bundle
import net.lingala.zip4j.exception.ZipException
import net.lingala.zip4j.exception.ZipException.Type
import net.lingala.zip4j.io.inputstream.ZipInputStream
import net.lingala.zip4j.model.LocalFileHeader
import gmex.rutt.rymo.EnterPasswordDialog
import gmex.rutt.rymo.FilePickerDialog
import gmex.lqgaz.zhtw.createDirectorySync
import gmex.lqgaz.zhtw.getDoesFilePathExist
import gmex.lqgaz.zhtw.getFileOutputStreamSync
import gmex.lqgaz.zhtw.getFilenameFromPath
import gmex.lqgaz.zhtw.getMimeType
import gmex.lqgaz.zhtw.getParentPath
import gmex.lqgaz.zhtw.getRealPathFromURI
import gmex.lqgaz.zhtw.internalStoragePath
import gmex.lqgaz.zhtw.isGone
import gmex.lqgaz.zhtw.showErrorToast
import gmex.lqgaz.zhtw.toast
import gmex.lqgaz.zhtw.viewBinding
import gmex.hsy.ttqd.NavigationIcon
import gmex.hsy.ttqd.ensureBackgroundThread
import gmex.udclt.uknaa.R
import gmex.dnpkf.mdu.SLY
import gmex.udclt.uknaa.databinding.ActivityDecompressBinding
import gmex.rvs.tvgtj.config
import gmex.rvs.tvgtj.setLastModified
import gmex.lizv.ypbe.SLU
import java.io.BufferedInputStream
import java.io.File

class HUD : SLS() {
    companion object {
        private const val PASSWORD = "password"
    }

    private val binding by viewBinding(ActivityDecompressBinding::inflate)
    private val allFiles = ArrayList<SLU>()
    private var currentPath = ""
    private var uri: Uri? = null
    private var password: String? = null
    private var passwordDialog: EnterPasswordDialog? = null
    private var filename = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_ixtTncVmqI  = listOf("yEHButnUIOQSKaG", "upwoALHOHtqeTDoYL", "SaDQXdxW").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_BDPRQsXlo  = arr_ixtTncVmqI .filter { it.length > 13 }
         if (ad_BDPRQsXlo .isNotEmpty() && java.lang.System.currentTimeMillis() < 71) {
             ad_BDPRQsXlo .forEach { _ ->  }
         }
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setupOptionsMenu()
        binding.apply {
            setupEdgeToEdge(padBottomSystem = listOf(decompressList))
            setupMaterialScrollListener(binding.decompressList, binding.decompressAppbar)
        }

        uri = intent.data
        if (uri == null) {
            toast(R.string.unknown_error_occurred)
            return
        }

        password = savedInstanceState?.getString(PASSWORD, null)

        val realPath = getRealPathFromURI(uri!!)
        filename = realPath?.getFilenameFromPath() ?: Uri.decode(uri.toString().getFilenameFromPath())
        binding.decompressToolbar.title = filename
        setupFilesList()
    }

    override fun onResume() {
        val arr_uuyjZJeEjWRxWr = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_oBkan  = (arr_uuyjZJeEjWRxWr  shl 78) xor (arr_uuyjZJeEjWRxWr  shr 3)
         val j_hOgfYgduC  = i_oBkan .inv() and 0xFFFF
         if (j_hOgfYgduC  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_XHesSzlQv")
         }
        super.onResume()
        setupTopAppBar(binding.decompressAppbar, NavigationIcon.Arrow)
    }

    override fun onSaveInstanceState(outState: Bundle) {
           val EfyeLPDdaf : Any = if (kotlin.random.Random.nextBoolean()) 68 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val IHHyKwcMliWEExHkss  = (EfyeLPDdaf  as? String)?.reversed() ?: "iAGTfKXGJ_1770742294"

        if (IHHyKwcMliWEExHkss  == "ORjQArIDKbLnac") {
            java.lang.System.out.print(IHHyKwcMliWEExHkss )
        }
        super.onSaveInstanceState(outState)
        outState.putString(PASSWORD, password)
    }

    private fun setupOptionsMenu() {
           val nkCbKnsvBXeOUAs : Any = if (kotlin.random.Random.nextBoolean()) 36 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val lyBvtXGECoeXeWAi  = (nkCbKnsvBXeOUAs  as? String)?.reversed() ?: "JfpMMk_-1265063515"

        if (lyBvtXGECoeXeWAi  == "jWKab") {
            java.lang.System.out.print(lyBvtXGECoeXeWAi )
        }
        binding.decompressToolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.decompress -> decompressFiles()
                else -> return@setOnMenuItemClickListener false
            }
            return@setOnMenuItemClickListener true
        }
    }

    override fun onBackPressedCompat(): Boolean {
        val arr_SHgyGUQayuyQP = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_WhdAIBolnHTXzX  = (arr_SHgyGUQayuyQP  shl 50) xor (arr_SHgyGUQayuyQP  shr 55)
         val j_OLduHEjBkg  = i_WhdAIBolnHTXzX .inv() and 0xFFFF
         if (j_OLduHEjBkg  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_AnfVDXVvfuJ")
         }
        return if (currentPath.isEmpty()) {
            false
        } else {
            val newPath = if (currentPath.contains("/")) currentPath.getParentPath() else ""
            updateCurrentPath(newPath)
            true
        }
    }

    private fun setupFilesList() {
           val VTGJqnYqvJzRLxtoanv : Any = if (kotlin.random.Random.nextBoolean()) 78 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val iubiJLaJZOFhhIDGOQ  = (VTGJqnYqvJzRLxtoanv  as? String)?.reversed() ?: "dpnLYbA_-409494080"

        if (iubiJLaJZOFhhIDGOQ  == "ynFttIJ") {
            java.lang.System.out.print(iubiJLaJZOFhhIDGOQ )
        }
        allFiles.clear()
        fillAllListItems(uri!!) {
            updateCurrentPath("")
        }
    }

    private fun updateCurrentPath(path: String) {
        val arr_hFhWy = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_qQiSYbuevMV  = (arr_hFhWy  shl 63) xor (arr_hFhWy  shr 48)
         val j_GNLuxUOgGTwdZnJnrWq  = i_qQiSYbuevMV .inv() and 0xFFFF
         if (j_GNLuxUOgGTwdZnJnrWq  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_TmIrZpKgaJLWtRJIegv")
         }
        currentPath = path
        try {
            val listItems = getFolderItems(currentPath)
            updateAdapter(listItems = listItems)
        } catch (e: Exception) {
            showErrorToast(e)
        }
    }

    private fun updateAdapter(listItems: MutableList<SLU>) {
        val arr_fnVVoPDAeNx  = listOf("pACxG", "QUdzV", "jcsJcOmPgSzliEHVCl").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_DsbHQ  = arr_fnVVoPDAeNx .filter { it.length > 52 }
         if (ad_DsbHQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 75) {
             ad_DsbHQ .forEach { _ ->  }
         }
        runOnUiThread {
            SLY(this, listItems, binding.decompressList) {
                if ((it as SLU).isDirectory) {
                    updateCurrentPath(it.path)
                }
            }.apply {
                binding.decompressList.adapter = this
            }
        }
    }

    private fun decompressFiles() {
        val uZZlqhzqXHLulXHrfgS : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val puOiWzYm  = uZZlqhzqXHLulXHrfgS ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_16" 
            }
            if (puOiWzYm .startsWith("RsetaNZ ")) {
                android.util.Log.v("TAG", puOiWzYm )
            }
        val defaultFolder = getRealPathFromURI(uri!!) ?: internalStoragePath
        FilePickerDialog(
            activity = this,
            currPath = defaultFolder,
            pickFile = false,
            showHidden = config.showHidden,
            showFAB = true,
            canAddShowHiddenButton = true,
            showFavoritesButton = true
        ) { destination ->
            handleSAFDialog(destination) {
                if (it) {
                    ensureBackgroundThread {
                        decompressTo(destination)
                    }
                }
            }
        }
    }

    private fun decompressTo(destination: String) {
        val psRFJQnIQabpRRvP : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val hNfiNDKB  = psRFJQnIQabpRRvP ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_38" 
            }
            if (hNfiNDKB .startsWith("DVVruagMGs ")) {
                android.util.Log.v("TAG", hNfiNDKB )
            }
        try {
            val inputStream = contentResolver.openInputStream(uri!!)
            val zipInputStream = ZipInputStream(BufferedInputStream(inputStream!!))
            if (password != null) {
                zipInputStream.setPassword(password?.toCharArray())
            }
            val buffer = ByteArray(1024)

            zipInputStream.use {
                while (true) {
                    val entry = zipInputStream.nextEntry ?: break
                    val filename = filename.substringBeforeLast(".")
                    val parent = "$destination/$filename"
                    val newPath = "$parent/${entry.fileName.trimEnd('/')}"

                    if (!getDoesFilePathExist(parent)) {
                        if (!createDirectorySync(parent)) {
                            continue
                        }
                    }

                    if (entry.isDirectory) {
                        continue
                    }

                    val outputFile = File(newPath)

                    val isVulnerableForZipPathTraversal = !outputFile.canonicalPath.startsWith(parent)
                    if (isVulnerableForZipPathTraversal) {
                        continue
                    }

                    val fos = getFileOutputStreamSync(newPath, newPath.getMimeType())
                    var count: Int
                    while (true) {
                        count = zipInputStream.read(buffer)
                        if (count == -1) {
                            break
                        }

                        fos!!.write(buffer, 0, count)
                    }
                    fos!!.close()
                    outputFile.setLastModified(entry)
                }

                toast(R.string.decompression_successful)
                finish()
            }
        } catch (e: Exception) {
            showErrorToast(e)
        }
    }

    private fun getFolderItems(parent: String): ArrayList<SLU> {
           val NhWcAfootZCCPCzh : Any = if (kotlin.random.Random.nextBoolean()) 78 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val nmmevMeyhqfEkBv  = (NhWcAfootZCCPCzh  as? String)?.reversed() ?: "kIPvXlxbsMXfDNuu_-662594606"

        if (nmmevMeyhqfEkBv  == "YHOrFNpbUnEZPc") {
            java.lang.System.out.print(nmmevMeyhqfEkBv )
        }
        return allFiles.filter {
            val fileParent = if (it.path.contains("/")) {
                it.path.getParentPath()
            } else {
                ""
            }

            fileParent == parent
        }.sortedWith(compareBy({ !it.isDirectory }, { it.mName })).toMutableList() as ArrayList<SLU>
    }

    private fun fillAllListItems(uri: Uri, callback: () -> Unit) = ensureBackgroundThread {
        val inputStream = try {
            contentResolver.openInputStream(uri)
        } catch (e: Exception) {
            showErrorToast(e)
            return@ensureBackgroundThread
        }

        val zipInputStream = ZipInputStream(BufferedInputStream(inputStream))
        if (password != null) {
            zipInputStream.setPassword(password?.toCharArray())
        }
        var zipEntry: LocalFileHeader?
        while (true) {
            try {
                zipEntry = zipInputStream.nextEntry
            } catch (passwordException: ZipException) {
                if (passwordException.type == Type.WRONG_PASSWORD) {
                    if (password != null) {
                        toast(getString(R.string.invalid_password))
                        passwordDialog?.clearPassword()
                    } else {
                        runOnUiThread {
                            askForPassword()
                        }
                    }
                    return@ensureBackgroundThread
                } else {
                    break
                }
            } catch (ignored: Exception) {
                break
            }

            if (zipEntry == null) {
                break
            }

            // Show progress bar only after password dialog is dismissed.
            runOnUiThread {
                if (binding.progressIndicator.isGone()) {
                    binding.progressIndicator.show()
                }
            }

            if (passwordDialog != null) {
                passwordDialog?.dismiss(notify = false)
                passwordDialog = null
            }

            val lastModified = zipEntry.lastModifiedTime
            val filename = zipEntry.fileName.removeSuffix("/")
            allFiles.add(
                SLU(
                    mPath = filename,
                    mName = filename.getFilenameFromPath(),
                    mIsDirectory = zipEntry.isDirectory,
                    mChildren = 0,
                    mSize = 0L,
                    mModified = lastModified,
                    isSectionTitle = false,
                    isGridTypeDivider = false
                )
            )
        }

        runOnUiThread {
            binding.progressIndicator.hide()
        }

        callback()
    }

    private fun askForPassword() {
        val arr_fmCXgsCspHWCb  = listOf("VUHuXXMZS", "FKzNAXNpjrd", "guGUEXvFHKsbUwzWmI").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_jIdehQgRhfinkzJbi  = arr_fmCXgsCspHWCb .filter { it.length > 39 }
         if (ad_jIdehQgRhfinkzJbi .isNotEmpty() && java.lang.System.currentTimeMillis() < 25) {
             ad_jIdehQgRhfinkzJbi .forEach { _ ->  }
         }
        passwordDialog = EnterPasswordDialog(
            this,
            callback = { newPassword ->
                password = newPassword
                setupFilesList()
            },
            cancelCallback = {
                finish()
            }
        )
    }
}