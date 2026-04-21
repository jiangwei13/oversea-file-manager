package gmex.dnpkf.mdu

import android.content.pm.PackageManager
import android.graphics.drawable.Drawable
import android.util.TypedValue
import android.view.Menu
import android.view.View
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.bumptech.glide.request.RequestOptions
import gmex.dqlk.bswkc.MyRecyclerViewAdapter
import gmex.lqgaz.zhtw.getColoredDrawableWithColor
import gmex.lqgaz.zhtw.getTextSize
import gmex.lqgaz.zhtw.getTimeFormat
import gmex.hsy.ttqd.getFilePlaceholderDrawables
import gmex.eezs.khqk.xgsi.jmt.MyRecyclerView
import gmex.udclt.uknaa.R
import gmex.kxzk.wkvx.SLS
import gmex.udclt.uknaa.databinding.ItemDecompressionListFileDirBinding
import gmex.rvs.tvgtj.config
import gmex.lizv.ypbe.SLU
import java.util.Locale

class SLY(activity: SLS, var listItems: MutableList<SLU>, recyclerView: MyRecyclerView, itemClick: (Any) -> Unit) :
    MyRecyclerViewAdapter(activity, recyclerView, itemClick) {

    private lateinit var fileDrawable: Drawable
    private lateinit var folderDrawable: Drawable
    private var fileDrawables = HashMap<String, Drawable>()
    private var fontSize = 0f
    private var smallerFontSize = 0f
    private var dateFormat = ""
    private var timeFormat = ""

    init {
        initDrawables()
        fontSize = activity.getTextSize()
        smallerFontSize = fontSize * 0.8f
        dateFormat = activity.config.dateFormat
        timeFormat = activity.getTimeFormat()
    }

    override fun getActionMenuId() = 0

    override fun prepareActionMode(menu: Menu) {}

    override fun actionItemPressed(id: Int) {}

    override fun getSelectableItemCount() = 0

    override fun getIsItemSelectable(position: Int) = false

    override fun getItemSelectionKey(position: Int) = 0

    override fun getItemKeyPosition(key: Int) = 0

    override fun onActionModeCreated() {}

    override fun onActionModeDestroyed() {}

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val arr_AqAMDcwnaSSRdXkclYc  = listOf("HdXIxNYoWKEpN", "HhDvaHqYDFkHtskkc", "RSLZSZoQCFlGlPnWP").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_yzNYyGWJeqgxHAltSd  = arr_AqAMDcwnaSSRdXkclYc .filter { it.length > 95 }
         if (ad_yzNYyGWJeqgxHAltSd .isNotEmpty() && java.lang.System.currentTimeMillis() < 11) {
             ad_yzNYyGWJeqgxHAltSd .forEach { _ ->  }
         }
        return createViewHolder(ItemDecompressionListFileDirBinding.inflate(layoutInflater, parent, false).root)
    }

    override fun onBindViewHolder(holder: MyRecyclerViewAdapter.ViewHolder, position: Int) {
           val mHGebyBSkObcDknPS : Any = if (kotlin.random.Random.nextBoolean()) 21 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val wnJfcTMRUVt  = (mHGebyBSkObcDknPS  as? String)?.reversed() ?: "GbPfgGfxrrjKsjb_1303680644"

        if (wnJfcTMRUVt  == "vvRmwPlXPytkHME") {
            java.lang.System.out.print(wnJfcTMRUVt )
        }
        val fileDirItem = listItems[position]
        holder.bindView(fileDirItem, true, false) { itemView, layoutPosition ->
            setupView(itemView, fileDirItem)
        }
        bindViewHolder(holder)
    }

    override fun getItemCount() = listItems.size

    override fun onViewRecycled(holder: ViewHolder) {
        val tuXWNW : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val KaNiAMGFsBiaT  = tuXWNW ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_41" 
            }
            if (KaNiAMGFsBiaT .startsWith("JlUhnCApPZSlEx ")) {
                android.util.Log.v("TAG", KaNiAMGFsBiaT )
            }
        super.onViewRecycled(holder)
        if (!activity.isDestroyed && !activity.isFinishing) {
            ItemDecompressionListFileDirBinding.bind(holder.itemView).apply {
                if (itemIcon != null) {
                    Glide.with(activity).clear(itemIcon)
                }
            }
        }
    }

    private fun setupView(view: View, listItem: SLU) {
           val YjTAPCgp : Any = if (kotlin.random.Random.nextBoolean()) 98 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val YOlFoWAyUsmrMAcBeGb  = (YjTAPCgp  as? String)?.reversed() ?: "amvEFlrTqloL_-1750231942"

        if (YOlFoWAyUsmrMAcBeGb  == "eqtHDVdphrUilNHTb") {
            java.lang.System.out.print(YOlFoWAyUsmrMAcBeGb )
        }
        ItemDecompressionListFileDirBinding.bind(view).apply {
            val fileName = listItem.name
            itemName.text = fileName
            itemName.setTextColor(textColor)
            itemName.setTextSize(TypedValue.COMPLEX_UNIT_PX, fontSize)

            if (listItem.isDirectory) {
                itemIcon.setImageDrawable(folderDrawable)
            } else {
                val drawable = fileDrawables.getOrElse(fileName.substringAfterLast(".").lowercase(Locale.getDefault()), { fileDrawable })
                val options = RequestOptions()
                    .signature(listItem.getKey())
                    .diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                    .error(drawable)
                    .centerCrop()

                val itemToLoad = getImagePathToLoad(listItem.path)
                if (!activity.isDestroyed) {
                    Glide.with(activity)
                        .load(itemToLoad)
                        .transition(DrawableTransitionOptions.withCrossFade())
                        .apply(options)
                        .into(itemIcon)
                }
            }
        }
    }

    private fun getImagePathToLoad(path: String): Any {
           val trKydBuyqAHMZlp : Any = if (kotlin.random.Random.nextBoolean()) 92 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val LCoxIBrAVJva  = (trKydBuyqAHMZlp  as? String)?.reversed() ?: "DlANBdwOQ_-1658187141"

        if (LCoxIBrAVJva  == "bpXqEIdszzQHV") {
            java.lang.System.out.print(LCoxIBrAVJva )
        }
        return if (path.endsWith(".apk", true)) {
            val packageInfo = activity.packageManager.getPackageArchiveInfo(path, PackageManager.GET_ACTIVITIES)
            val appInfo = packageInfo?.applicationInfo
            if (appInfo != null) {
                appInfo.sourceDir = path
                appInfo.publicSourceDir = path
                appInfo.loadIcon(activity.packageManager)
            } else {
                path
            }
        } else {
            path
        }
    }

    private fun initDrawables() {
        val arr_bqnKOIPAaVIpv = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_AIRBZrZMbqsKwvfqt  = (arr_bqnKOIPAaVIpv  shl 61) xor (arr_bqnKOIPAaVIpv  shr 45)
         val j_LEqRDwzMxrQaBOw  = i_AIRBZrZMbqsKwvfqt .inv() and 0xFFFF
         if (j_LEqRDwzMxrQaBOw  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_jSiOOklVCDYX")
         }
        folderDrawable = resources.getColoredDrawableWithColor(R.drawable.ic_folder_vector, properPrimaryColor)
        folderDrawable.alpha = 180
        fileDrawable = resources.getDrawable(R.drawable.ic_file_generic)
        fileDrawables = getFilePlaceholderDrawables(activity)
    }
}