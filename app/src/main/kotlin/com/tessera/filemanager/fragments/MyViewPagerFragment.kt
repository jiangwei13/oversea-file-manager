package com.tessera.filemanager.fragments

import android.content.Context
import android.util.AttributeSet
import android.widget.RelativeLayout
import com.tessera.commons.extensions.*
import com.tessera.commons.helpers.VIEW_TYPE_LIST
import com.tessera.commons.models.FileDirItem
import com.tessera.commons.views.MyFloatingActionButton
import com.tessera.filemanager.R
import com.tessera.filemanager.activities.MainActivity
import com.tessera.filemanager.activities.SimpleActivity
import com.tessera.filemanager.databinding.ItemsFragmentBinding
import com.tessera.filemanager.databinding.RecentsFragmentBinding
import com.tessera.filemanager.databinding.StorageFragmentBinding
import com.tessera.filemanager.extensions.isPathOnRoot
import com.tessera.filemanager.extensions.tryOpenPathIntent
import com.tessera.filemanager.helpers.RootHelpers

abstract class MyViewPagerFragment<BINDING : MyViewPagerFragment.InnerBinding>(context: Context, attributeSet: AttributeSet) :
    RelativeLayout(context, attributeSet) {
    protected var activity: SimpleActivity? = null
    protected var currentViewType = VIEW_TYPE_LIST

    var currentPath = ""
    var isGetContentIntent = false
    var isGetRingtonePicker = false
    var isPickMultipleIntent = false
    var wantedMimeTypes = listOf("")
    protected var isCreateDocumentIntent = false
    protected lateinit var innerBinding: BINDING

    protected fun clickedPath(path: String) {
        if (isGetContentIntent || isCreateDocumentIntent) {
            (activity as MainActivity).pickedPath(path)
        } else if (isGetRingtonePicker) {
            if (path.isAudioFast()) {
                (activity as MainActivity).pickedRingtone(path)
            } else {
                activity?.toast(R.string.select_audio_file)
            }
        } else {
            activity?.tryOpenPathIntent(path, false)
        }
    }

    fun updateIsCreateDocumentIntent(isCreateDocumentIntent: Boolean) {
        this.isCreateDocumentIntent = isCreateDocumentIntent
        if (isCreateDocumentIntent) {
            // 创建文档模式：恢复普通 FAB 样式，显示勾选图标
            innerBinding.itemsFab?.clearFabImage()
            val fabIcon = context.resources.getColoredDrawableWithColor(R.drawable.ic_check_vector, context.getProperPrimaryColor().getContrastColor())
            innerBinding.itemsFab?.setImageDrawable(fabIcon)
        } else {
            // 正常模式：使用设计稿中的自定义 FAB 图标
            innerBinding.itemsFab?.setFabImage(R.mipmap.ic_fab_plus)
        }
    }

    fun handleFileDeleting(files: ArrayList<FileDirItem>, hasFolder: Boolean) {
        val firstPath = files.firstOrNull()?.path
        if (firstPath == null || firstPath.isEmpty() || context == null) {
            return
        }

        if (context!!.isPathOnRoot(firstPath)) {
            RootHelpers(activity!!).deleteFiles(files)
        } else {
            (activity as SimpleActivity).deleteFiles(files, hasFolder) {
                if (!it) {
                    activity!!.runOnUiThread {
                        activity!!.toast(R.string.unknown_error_occurred)
                    }
                }
            }
        }
    }

    protected fun isProperMimeType(wantedMimeType: String, path: String, isDirectory: Boolean): Boolean {
        return if (wantedMimeType.isEmpty() || wantedMimeType == "*/*" || isDirectory) {
            true
        } else {
            val fileMimeType = path.getMimeType()
            if (wantedMimeType.endsWith("/*")) {
                fileMimeType.substringBefore("/").equals(wantedMimeType.substringBefore("/"), true)
            } else {
                fileMimeType.equals(wantedMimeType, true)
            }
        }
    }

    abstract fun setupFragment(activity: SimpleActivity)

    abstract fun onResume(textColor: Int)

    abstract fun refreshFragment()

    abstract fun searchQueryChanged(text: String)

    interface InnerBinding {
        val itemsFab: MyFloatingActionButton?
    }

    class ItemsInnerBinding(val binding: ItemsFragmentBinding) : InnerBinding {
        override val itemsFab: MyFloatingActionButton = binding.itemsFab
    }

    class RecentsInnerBinding(val binding: RecentsFragmentBinding) : InnerBinding {
        override val itemsFab: MyFloatingActionButton? = null
    }

    class StorageInnerBinding(val binding: StorageFragmentBinding) : InnerBinding {
        override val itemsFab: MyFloatingActionButton? = null
    }
}
