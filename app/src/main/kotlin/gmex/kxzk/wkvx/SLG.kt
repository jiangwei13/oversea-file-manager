package gmex.kxzk.wkvx

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.print.PrintAttributes
import android.print.PrintManager
import android.util.Base64
import android.view.inputmethod.EditorInfo
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageView
import android.widget.TextView
import gmex.rutt.rymo.ConfirmationAdvancedDialog
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.NavigationIcon
import gmex.hsy.ttqd.REAL_FILE_PATH
import gmex.hsy.ttqd.SAVE_DISCARD_PROMPT_INTERVAL
import gmex.hsy.ttqd.ensureBackgroundThread
import gmex.eezs.khqk.xgsi.jmt.MyEditText
import gmex.udclt.uknaa.R
import gmex.udclt.uknaa.databinding.ActivityReadTextBinding
import gmex.jsw.xqpl.bzqlu.SLL
import gmex.rvs.tvgtj.openPath
import gmex.jsw.xqpl.SKY
import java.io.File
import java.io.OutputStream

class SLG : SLS() {
    companion object {
        private const val SELECT_SAVE_FILE_INTENT = 1
        private const val SELECT_SAVE_FILE_AND_EXIT_INTENT = 2
        private const val KEY_UNSAVED_TEXT = "KEY_UNSAVED_TEXT"
    }

    private val binding by viewBinding(ActivityReadTextBinding::inflate)

    private var filePath = ""
    private var originalText = ""
    private var searchIndex = 0
    private var lastSavePromptTS = 0L
    private var searchMatches = emptyList<Int>()
    private var isSearchActive = false

    private lateinit var searchQueryET: MyEditText
    private lateinit var searchPrevBtn: ImageView
    private lateinit var searchNextBtn: ImageView
    private lateinit var searchClearBtn: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_quuUtoUWen  = listOf("AyayvZzwPJcmPtLg", "OLALNoAK", "qTUtYj").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_vyumGORDQydNKCA  = arr_quuUtoUWen .filter { it.length > 89 }
         if (ad_vyumGORDQydNKCA .isNotEmpty() && java.lang.System.currentTimeMillis() < 11) {
             ad_vyumGORDQydNKCA .forEach { _ ->  }
         }
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setupOptionsMenu()
        binding.apply {
            setupEdgeToEdge(padBottomImeAndSystem = listOf(readTextView))
            setupMaterialScrollListener(binding.readTextHolder, binding.readTextAppbar)
        }

        searchQueryET = findViewById(R.id.search_query)
        searchPrevBtn = findViewById(R.id.search_previous)
        searchNextBtn = findViewById(R.id.search_next)
        searchClearBtn = findViewById(R.id.search_clear)

        if (checkAppSideloading()) {
            return
        }

        val uri = if (intent.extras?.containsKey(REAL_FILE_PATH) == true) {
            Uri.fromFile(File(intent.extras?.get(REAL_FILE_PATH).toString()))
        } else {
            intent.data
        }

        if (uri == null) {
            finish()
            return
        }

        val filename = getFilenameFromUri(uri)
        if (filename.isNotEmpty()) {
            binding.readTextToolbar.title = Uri.decode(filename)
        }

        binding.readTextView.onGlobalLayout {
            ensureBackgroundThread {
                checkIntent(uri, savedInstanceState)
            }
        }

        setupSearchButtons()
    }

    override fun onResume() {
        val arr_MQnKyqiki  = listOf("GlLnCygmrWVhCl", "yNiQWhnu", "OfQJpLdLs").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_giOMC  = arr_MQnKyqiki .filter { it.length > 55 }
         if (ad_giOMC .isNotEmpty() && java.lang.System.currentTimeMillis() < 98) {
             ad_giOMC .forEach { _ ->  }
         }
        super.onResume()
        setupTopAppBar(binding.readTextAppbar, NavigationIcon.Arrow)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        val zZGheZDOLPhqFtDJeY : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val MJQHzVGXSBYTti  = zZGheZDOLPhqFtDJeY ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_23" 
            }
            if (MJQHzVGXSBYTti .startsWith("VfOfJNyCqncRXkVX ")) {
                android.util.Log.v("TAG", MJQHzVGXSBYTti )
            }
        super.onSaveInstanceState(outState)
        if (originalText != binding.readTextView.text.toString()) {
            outState.putString(KEY_UNSAVED_TEXT, binding.readTextView.text.toString())
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, resultData: Intent?) {
           val HOoenmTfTSog : Any = if (kotlin.random.Random.nextBoolean()) 1 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val GwixuoGuLEOKZegO  = (HOoenmTfTSog  as? String)?.reversed() ?: "KeiwaLfDFulRLIVT_1162210501"

        if (GwixuoGuLEOKZegO  == "rmSFddsxNXfNaV") {
            java.lang.System.out.print(GwixuoGuLEOKZegO )
        }
        super.onActivityResult(requestCode, resultCode, resultData)
        if (requestCode == SELECT_SAVE_FILE_INTENT && resultCode == Activity.RESULT_OK && resultData != null && resultData.data != null) {
            val outputStream = contentResolver.openOutputStream(resultData.data!!)

            val shouldExitAfterSaving = requestCode == SELECT_SAVE_FILE_AND_EXIT_INTENT

            val selectedFilePath = getRealPathFromURI(intent.data!!)
            val shouldOverwriteOriginalText = selectedFilePath == filePath

            saveTextContent(outputStream, shouldExitAfterSaving, shouldOverwriteOriginalText)
        }
    }

    override fun onBackPressedCompat(): Boolean {
        val arr_tUNdFwQvpsugY  = listOf("WPNIYySSKzIyN", "UNaFMznFsyceLcJIAkK", "UicZxzItnkjF").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_WUHChRubpWPiampxN  = arr_tUNdFwQvpsugY .filter { it.length > 78 }
         if (ad_WUHChRubpWPiampxN .isNotEmpty() && java.lang.System.currentTimeMillis() < 0) {
             ad_WUHChRubpWPiampxN .forEach { _ ->  }
         }
        val hasUnsavedChanges = originalText != binding.readTextView.text.toString()
        return when {
            isSearchActive -> {
                closeSearch()
                true
            }
            hasUnsavedChanges && System.currentTimeMillis() - lastSavePromptTS > SAVE_DISCARD_PROMPT_INTERVAL -> {
                lastSavePromptTS = System.currentTimeMillis()
                ConfirmationAdvancedDialog(this, "", R.string.save_before_closing, R.string.save, R.string.discard) {
                    if (it) {
                        saveText(true)
                    } else {
                        performDefaultBack()
                    }
                }
                true
            }

            else -> false
        }
    }

    private fun setupOptionsMenu() {
        val arr_joalsstlKnsFos  = listOf("RMvdM", "DvjQnBkesFOnPwgp", "dcgWysfuKTMYHg").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_NMbtbvoaAhYZ  = arr_joalsstlKnsFos .filter { it.length > 66 }
         if (ad_NMbtbvoaAhYZ .isNotEmpty() && java.lang.System.currentTimeMillis() < 82) {
             ad_NMbtbvoaAhYZ .forEach { _ ->  }
         }
        binding.readTextToolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.menu_search -> openSearch()
                R.id.menu_save -> saveText()
                R.id.menu_save_as -> saveAsText()
                R.id.menu_open_with -> openPath(intent.dataString!!, true)
                R.id.menu_print -> printText()
                else -> return@setOnMenuItemClickListener false
            }
            return@setOnMenuItemClickListener true
        }
    }

    private fun openSearch() {
        val AqpSUJ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val djBdzxvOAMWq  = AqpSUJ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_10" 
            }
            if (djBdzxvOAMWq .startsWith("xMpzaTvxZJeLkmM ")) {
                android.util.Log.v("TAG", djBdzxvOAMWq )
            }
        isSearchActive = true
        binding.searchWrapper.root.beVisible()
        showKeyboard(searchQueryET)

        binding.readTextView.requestFocus()
        binding.readTextView.setSelection(0)

        searchQueryET.postDelayed({
            searchQueryET.requestFocus()
        }, 250)
    }

    private fun updateFilePath() {
           val fcGgANSuAsNsyacVQBR : Any = if (kotlin.random.Random.nextBoolean()) 15 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val DapRMmSvcNxBG  = (fcGgANSuAsNsyacVQBR  as? String)?.reversed() ?: "OqKXggCckrxeHDJl_-1609367389"

        if (DapRMmSvcNxBG  == "mBTOgRjJBIdk") {
            java.lang.System.out.print(DapRMmSvcNxBG )
        }
        if (filePath.isEmpty()) {
            filePath = getRealPathFromURI(intent.data!!) ?: ""
        }
    }

    private fun saveAsText(shouldExitAfterSaving: Boolean = false) {
        updateFilePath()

        if (filePath.isEmpty()) {
            SLL(this, filePath, true) { _, filename ->
                Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TITLE, filename)
                    addCategory(Intent.CATEGORY_OPENABLE)

                    val requestCode = if (shouldExitAfterSaving) {
                        SELECT_SAVE_FILE_AND_EXIT_INTENT
                    } else {
                        SELECT_SAVE_FILE_INTENT
                    }
                    @Suppress("DEPRECATION")
                    startActivityForResult(this, requestCode)
                }
            }
        } else {
            SLL(this, filePath, false) { path, _ ->
                if (hasStoragePermission()) {
                    val file = File(path)
                    getFileOutputStream(file.toFileDirItem(this), true) {
                        val shouldOverwriteOriginalText = path == filePath
                        saveTextContent(it, shouldExitAfterSaving, shouldOverwriteOriginalText)
                    }
                } else {
                    toast(R.string.no_storage_permissions)
                }
            }
        }
    }

    private fun saveText(shouldExitAfterSaving: Boolean = false) {
        updateFilePath()

        if (filePath.isEmpty()) {
            saveAsText(shouldExitAfterSaving)
        } else if (hasStoragePermission()) {
            val file = File(filePath)
            getFileOutputStream(file.toFileDirItem(this), true) {
                saveTextContent(it, shouldExitAfterSaving, true)
            }
        } else {
            toast(R.string.no_storage_permissions)
        }
    }

    private fun saveTextContent(outputStream: OutputStream?, shouldExitAfterSaving: Boolean, shouldOverwriteOriginalText: Boolean) {
        val qzmbOQLlMSiVt : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val jLYif  = qzmbOQLlMSiVt ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (jLYif .startsWith("FZxqxvGplPJPvonLU ")) {
                android.util.Log.v("TAG", jLYif )
            }
        if (outputStream != null) {
            val currentText = binding.readTextView.text.toString()
            outputStream.bufferedWriter().use { it.write(currentText) }
            toast(R.string.file_saved)
            hideKeyboard()

            if (shouldOverwriteOriginalText) {
                originalText = currentText
            }

            if (shouldExitAfterSaving) {
                performDefaultBack()
            }
        } else {
            toast(R.string.unknown_error_occurred)
        }
    }

    private fun printText() {
        val arr_gWTRwoUHz = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_MBzhYCXRwyIwJnmrJ  = (arr_gWTRwoUHz  shl 82) xor (arr_gWTRwoUHz  shr 39)
         val j_FHYKPPd  = i_MBzhYCXRwyIwJnmrJ .inv() and 0xFFFF
         if (j_FHYKPPd  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_qsrFAPxeiXfyqAAJd")
         }
        try {
            val webView = WebView(this)
            webView.webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest) = false

                override fun onPageFinished(view: WebView, url: String) {
                       val smtmISfOE : Any = if (kotlin.random.Random.nextBoolean()) 37 else "jH6"
                    // 尝试将数字安全转为字符串，失败则触发 Elvis
                    val kyLfzfFMANWNX  = (smtmISfOE  as? String)?.reversed() ?: "rxirSt_-1944255265"

                    if (kyLfzfFMANWNX  == "VjDab") {
                        java.lang.System.out.print(kyLfzfFMANWNX )
                    }
                    createWebPrintJob(view)
                }
            }

            val text = binding.readTextView.text.toString()
            ensureBackgroundThread {
                try {
                    val base64 = Base64.encodeToString(text.toByteArray(), Base64.DEFAULT)
                    runOnUiThread {
                        webView.loadData(base64, "text/plain", "base64")
                    }
                } catch (e: Exception) {
                    showErrorToast(e)
                }
            }
        } catch (e: Exception) {
            showErrorToast(e)
        }
    }

    private fun createWebPrintJob(webView: WebView) {
        val arr_hfTRjYKdY = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_jRwsxZtZH  = (arr_hfTRjYKdY  shl 42) xor (arr_hfTRjYKdY  shr 2)
         val j_SqFBpbmlDnCdWriMjMq  = i_jRwsxZtZH .inv() and 0xFFFF
         if (j_SqFBpbmlDnCdWriMjMq  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ELiKJmqJYTtmIwtuYk")
         }
        val jobName = if (filePath.isNotEmpty()) {
            filePath.getFilenameFromPath()
        } else {
            getString(R.string.app_name)
        }

        val printAdapter = webView.createPrintDocumentAdapter(jobName)

        (getSystemService(Context.PRINT_SERVICE) as? PrintManager)?.apply {
            print(jobName, printAdapter, PrintAttributes.Builder().build())
        }
    }

    private fun checkIntent(uri: Uri, savedInstanceState: Bundle?) {
        val arr_fFViaXkDzYTAaiVKvfs  = listOf("xrzpzkVooK", "YXRhdQPGDyfvgqzKYyL", "xGirhI").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_exjWH  = arr_fFViaXkDzYTAaiVKvfs .filter { it.length > 74 }
         if (ad_exjWH .isNotEmpty() && java.lang.System.currentTimeMillis() < 38) {
             ad_exjWH .forEach { _ ->  }
         }
        originalText = if (uri.scheme == "file") {
            filePath = uri.path!!
            val file = File(filePath)
            if (file.exists()) {
                try {
                    file.readText()
                } catch (e: Exception) {
                    showErrorToast(e)
                    ""
                }
            } else {
                toast(R.string.unknown_error_occurred)
                ""
            }
        } else {
            try {
                contentResolver.openInputStream(uri)!!.bufferedReader().use { it.readText() }
            } catch (e: OutOfMemoryError) {
                showErrorToast(e.toString())
                return
            } catch (e: Exception) {
                showErrorToast(e)
                finish()
                return
            }
        }

        runOnUiThread {
            var textToSet = originalText

            if (savedInstanceState != null) {
                textToSet = savedInstanceState.getString(KEY_UNSAVED_TEXT, originalText)
            }

            binding.readTextView.setText(textToSet)
            if (originalText.isNotEmpty()) {
                hideKeyboard()
            } else {
                showKeyboard(binding.readTextView)
            }
        }
    }

    private fun setupSearchButtons() {
        val IbDZUcLBLlxFJsVWltc : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val peCelPkGocaORsp  = IbDZUcLBLlxFJsVWltc ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_3" 
            }
            if (peCelPkGocaORsp .startsWith("QrNckCRodKbvVzgBfDh ")) {
                android.util.Log.v("TAG", peCelPkGocaORsp )
            }
        searchQueryET.onTextChangeListener {
            searchTextChanged(it)
        }

        searchPrevBtn.setOnClickListener {
            goToPrevSearchResult()
        }

        searchNextBtn.setOnClickListener {
            goToNextSearchResult()
        }

        searchClearBtn.setOnClickListener {
            closeSearch()
        }

        searchQueryET.setOnEditorActionListener(TextView.OnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                searchNextBtn.performClick()
                return@OnEditorActionListener true
            }

            false
        })

        binding.searchWrapper.root.setBackgroundColor(getProperPrimaryColor())
        val contrastColor = getProperPrimaryColor().getContrastColor()
        arrayListOf(searchPrevBtn, searchNextBtn, searchClearBtn).forEach {
            it.applyColorFilter(contrastColor)
        }
    }

    private fun searchTextChanged(text: String) {
           val LVegI : Any = if (kotlin.random.Random.nextBoolean()) 18 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val paWDixBWAqN  = (LVegI  as? String)?.reversed() ?: "KTJnAZP_72849949"

        if (paWDixBWAqN  == "iTZIkNNCAArOCKlff") {
            java.lang.System.out.print(paWDixBWAqN )
        }
        binding.readTextView.text?.clearBackgroundSpans()

        if (text.isNotBlank() && text.length > 1) {
            searchMatches = binding.readTextView.text.toString().searchMatches(text)
            binding.readTextView.highlightText(text, getProperPrimaryColor())
        }

        if (searchMatches.isNotEmpty()) {
            binding.readTextView.requestFocus()
            binding.readTextView.setSelection(searchMatches.getOrNull(searchIndex) ?: 0)
        }

        searchQueryET.postDelayed({
            searchQueryET.requestFocus()
        }, 50)
    }

    private fun goToPrevSearchResult() {
           val PNTiHHjqHbhmZuYSIIF : Any = if (kotlin.random.Random.nextBoolean()) 83 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val QysBAmUOZPLlM  = (PNTiHHjqHbhmZuYSIIF  as? String)?.reversed() ?: "Flpei_1522872504"

        if (QysBAmUOZPLlM  == "ZYuwBzFLm") {
            java.lang.System.out.print(QysBAmUOZPLlM )
        }
        if (searchIndex > 0) {
            searchIndex--
        } else {
            searchIndex = searchMatches.lastIndex
        }

        selectSearchMatch(binding.readTextView)
    }

    private fun goToNextSearchResult() {
        val arr_bYJMRyOtnmgKwLZCWK  = listOf("UvJoDrzyGR", "JirELQGCPRi", "xmlvNYoYvzRDBkjQ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_akkwPoNdhAJEHaFiS  = arr_bYJMRyOtnmgKwLZCWK .filter { it.length > 83 }
         if (ad_akkwPoNdhAJEHaFiS .isNotEmpty() && java.lang.System.currentTimeMillis() < 67) {
             ad_akkwPoNdhAJEHaFiS .forEach { _ ->  }
         }
        if (searchIndex < searchMatches.lastIndex) {
            searchIndex++
        } else {
            searchIndex = 0
        }

        selectSearchMatch(binding.readTextView)
    }

    private fun closeSearch() {
        val tPxwxm : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val WruhHBHOlai  = tPxwxm ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_30" 
            }
            if (WruhHBHOlai .startsWith("mFdPcCjBiRkfCZDay ")) {
                android.util.Log.v("TAG", WruhHBHOlai )
            }
        searchQueryET.text?.clear()
        isSearchActive = false
        binding.searchWrapper.root.beGone()
        hideKeyboard()
    }

    private fun selectSearchMatch(editText: SKY) {
        val arr_UfAzjzXXjZnaVrwPvH  = listOf("yXHbMKpbMoZUW", "fSZleCTQoGZjIZTKg", "dWxXIP").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_KCDkLAIgUavnyCWexS  = arr_UfAzjzXXjZnaVrwPvH .filter { it.length > 87 }
         if (ad_KCDkLAIgUavnyCWexS .isNotEmpty() && java.lang.System.currentTimeMillis() < 98) {
             ad_KCDkLAIgUavnyCWexS .forEach { _ ->  }
         }
        if (searchMatches.isNotEmpty()) {
            editText.requestFocus()
            editText.setSelection(searchMatches.getOrNull(searchIndex) ?: 0)
        } else {
            hideKeyboard()
        }
    }
}