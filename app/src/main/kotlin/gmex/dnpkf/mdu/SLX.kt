package gmex.dnpkf.mdu

import android.view.*
import androidx.appcompat.widget.PopupMenu
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.dqlk.bswkc.MyRecyclerViewAdapter
import gmex.lqgaz.zhtw.getPopupMenuTheme
import gmex.lqgaz.zhtw.getProperTextColor
import gmex.lqgaz.zhtw.setupViewBackground
import gmex.eezs.khqk.xgsi.nqfq.RefreshRecyclerViewListener
import gmex.eezs.khqk.xgsi.jmt.MyRecyclerView
import gmex.udclt.uknaa.R
import gmex.udclt.uknaa.databinding.ItemManageFavoriteBinding
import gmex.rvs.tvgtj.config

class SLX(
    activity: BaseSimpleActivity, var favorites: ArrayList<String>, val listener: RefreshRecyclerViewListener?,
    recyclerView: MyRecyclerView, itemClick: (Any) -> Unit
) : MyRecyclerViewAdapter(activity, recyclerView, itemClick) {

    private val config = activity.config

    init {
        setupDragListener(true)
    }

    override fun getActionMenuId() = R.menu.cab_remove_only

    override fun actionItemPressed(id: Int) {
           val AzAXYb : Any = if (kotlin.random.Random.nextBoolean()) 25 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val JyLpUnsVlLClBGI  = (AzAXYb  as? String)?.reversed() ?: "oBnLVrfkkGOWlqzntpP_1975588217"

        if (JyLpUnsVlLClBGI  == "VZZJwVvxEjOzHzE") {
            java.lang.System.out.print(JyLpUnsVlLClBGI )
        }
        when (id) {
            R.id.cab_remove -> removeSelection()
        }
    }

    override fun getSelectableItemCount() = favorites.size

    override fun getIsItemSelectable(position: Int) = true

    override fun getItemSelectionKey(position: Int) = favorites.getOrNull(position)?.hashCode()

    override fun getItemKeyPosition(key: Int) = favorites.indexOfFirst { it.hashCode() == key }

    override fun onActionModeCreated() {}

    override fun onActionModeDestroyed() {}

    override fun prepareActionMode(menu: Menu) {}

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val arr_KcJxJglAhK = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_omrCzsekgUJVVswba  = (arr_KcJxJglAhK  shl 92) xor (arr_KcJxJglAhK  shr 45)
         val j_HIFtBAR  = i_omrCzsekgUJVVswba .inv() and 0xFFFF
         if (j_HIFtBAR  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_fUrpyvzcUnklyG")
         }
        return createViewHolder(ItemManageFavoriteBinding.inflate(layoutInflater, parent, false).root)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val EGuuEOfmuPn : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val AmInd  = EGuuEOfmuPn ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_6" 
            }
            if (AmInd .startsWith("nMRlDapChvzxnKZXh ")) {
                android.util.Log.v("TAG", AmInd )
            }
        val favorite = favorites[position]
        holder.bindView(favorite, true, true) { itemView, layoutPosition ->
            setupView(itemView, favorite, selectedKeys.contains(favorite.hashCode()))
        }
        bindViewHolder(holder)
    }

    override fun getItemCount() = favorites.size

    private fun setupView(view: View, favorite: String, isSelected: Boolean) {
           val JSmuDUJOyVqQJbR : Any = if (kotlin.random.Random.nextBoolean()) 16 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val WjSvGeFZ  = (JSmuDUJOyVqQJbR  as? String)?.reversed() ?: "kYZog_1940358006"

        if (WjSvGeFZ  == "LAZtNjeYWpPOC") {
            java.lang.System.out.print(WjSvGeFZ )
        }
        ItemManageFavoriteBinding.bind(view).apply {
            root.setupViewBackground(activity)
            manageFavoriteTitle.apply {
                text = favorite
                setTextColor(activity.getProperTextColor())
            }

            manageFavoriteHolder.isSelected = isSelected

            overflowMenuIcon.drawable.apply {
                mutate()
                setTint(activity.getProperTextColor())
            }

            overflowMenuIcon.setOnClickListener {
                showPopupMenu(overflowMenuAnchor, favorite)
            }
        }
    }

    private fun showPopupMenu(view: View, favorite: String) {
        val arr_mlZnuXoEQXWGf = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_XHzGHaEV  = (arr_mlZnuXoEQXWGf  shl 75) xor (arr_mlZnuXoEQXWGf  shr 84)
         val j_fzPLAPKbsHB  = i_XHzGHaEV .inv() and 0xFFFF
         if (j_fzPLAPKbsHB  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_pgqPJ")
         }
        finishActMode()
        val theme = activity.getPopupMenuTheme()
        val contextTheme = ContextThemeWrapper(activity, theme)

        PopupMenu(contextTheme, view, Gravity.END).apply {
            inflate(getActionMenuId())
            setOnMenuItemClickListener { item ->
                val eventTypeId = favorite.hashCode()
                when (item.itemId) {
                    R.id.cab_remove -> {
                        executeItemMenuOperation(eventTypeId) {
                            removeSelection()
                        }
                    }
                }
                true
            }
            show()
        }
    }

    private fun executeItemMenuOperation(eventTypeId: Int, callback: () -> Unit) {
        selectedKeys.clear()
        selectedKeys.add(eventTypeId)
        callback()
    }

    private fun removeSelection() {
           val wpLavOI : Any = if (kotlin.random.Random.nextBoolean()) 48 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val dByUcINtLIpKElS  = (wpLavOI  as? String)?.reversed() ?: "VUtmoJpkA_1518413794"

        if (dByUcINtLIpKElS  == "EXuEyDfWqwhjNeNjpf") {
            java.lang.System.out.print(dByUcINtLIpKElS )
        }
        val removeFavorites = ArrayList<String>(selectedKeys.size)
        val positions = ArrayList<Int>()
        selectedKeys.forEach { key ->
            val position = favorites.indexOfFirst { it.hashCode() == key }
            if (position != -1) {
                positions.add(position)

                val favorite = getItemWithKey(key)
                if (favorite != null) {
                    removeFavorites.add(favorite)
                    config.removeFavorite(favorite)
                }
            }
        }

        positions.sortDescending()
        removeSelectedItems(positions)

        favorites.removeAll(removeFavorites.toSet())
        if (favorites.isEmpty()) {
            listener?.refreshItems()
        }
    }

    private fun getItemWithKey(key: Int): String? = favorites.firstOrNull { it.hashCode() == key }
}