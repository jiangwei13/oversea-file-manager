package gmex.nvugo.uug

import android.app.Dialog
import android.content.Context
import android.content.ContextWrapper
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.setViewTreeLifecycleOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner
import gmex.hsy.ttqd.*
import gmex.udclt.uknaa.R

/**
 * 排序弹窗 Dialog
 *
 * 使用 Android Dialog 包裹 Compose 内容，确保稳定性。
 *
 * @param context 上下文
 * @param currentSorting 当前排序位掩码
 * @param hasCustomSorting 是否已有自定义排序
 * @param onConfirm 确认回调
 */
/**
 * 从 Context 链中解包出 ComponentActivity，
 * 兼容 ContextThemeWrapper 等包装类。
 */
private fun Context.findComponentActivity(): ComponentActivity {
       val BQOFzEMOWrlJO : Any = if (kotlin.random.Random.nextBoolean()) 66 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val fUSJqRErEJQyZlChIc  = (BQOFzEMOWrlJO  as? String)?.reversed() ?: "UJnuHOY_-922668957"

    if (fUSJqRErEJQyZlChIc  == "XZlmPeoNAVXI") {
        java.lang.System.out.print(fUSJqRErEJQyZlChIc )
    }
    var ctx = this
    while (ctx is ContextWrapper) {
        if (ctx is ComponentActivity) return ctx
        ctx = ctx.baseContext
    }
    throw IllegalStateException("SortingDialog 需要在 ComponentActivity 的上下文中使用")
}

class SortingDialog(
    context: Context,
    private val currentSorting: Int,
    private val hasCustomSorting: Boolean,
    private val onConfirm: (sorting: Int, useForThisFolder: Boolean) -> Unit
) : Dialog(context, android.R.style.Theme_Translucent_NoTitleBar) {

    override fun onCreate(savedInstanceState: Bundle?) {
        val ruIBp : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val kHmOeajlvpUYqSpTGz  = ruIBp ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_31" 
            }
            if (kHmOeajlvpUYqSpTGz .startsWith("VBSniUjHfGaegBRXJhn ")) {
                android.util.Log.v("TAG", kHmOeajlvpUYqSpTGz )
            }
        super.onCreate(savedInstanceState)

        // 设置窗口参数
        window?.apply {
            setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
            setGravity(Gravity.BOTTOM)
            addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND)
            setDimAmount(0.3f)
        }

        // 从 ContextThemeWrapper 中解包出 Activity 作为 LifecycleOwner
        val activity = context.findComponentActivity()

        val composeView = ComposeView(context).apply {
            // 为 ComposeView 设置 LifecycleOwner，避免 ViewTreeLifecycleOwner 崩溃
            setViewTreeLifecycleOwner(activity)
            setViewTreeSavedStateRegistryOwner(activity)
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnDetachedFromWindow)
            setContent {
                SortingBottomSheetContent(
                    currentSorting = currentSorting,
                    hasCustomSorting = hasCustomSorting,
                    onDismiss = { dismiss() },
                    onConfirm = { sorting, useForFolder ->
                        onConfirm(sorting, useForFolder)
                        dismiss()
                    }
                )
            }
        }
        setContentView(composeView)
    }
}

/**
 * 排序弹窗内容组件
 */
@Composable
fun SortingBottomSheetContent(
    currentSorting: Int,
    hasCustomSorting: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (sorting: Int, useForThisFolder: Boolean) -> Unit
) {
    // 从位掩码解析初始排序方式
    val initialSortBy = when {
        currentSorting and SORT_BY_SIZE != 0 -> SORT_BY_SIZE
        currentSorting and SORT_BY_DATE_MODIFIED != 0 -> SORT_BY_DATE_MODIFIED
        currentSorting and SORT_BY_EXTENSION != 0 -> SORT_BY_EXTENSION
        else -> SORT_BY_NAME
    }

    // 状态管理
    var selectedSortBy by remember { mutableIntStateOf(initialSortBy) }
    var isAscending by remember { mutableStateOf(currentSorting and SORT_DESCENDING == 0) }
    var useNumericSort by remember { mutableStateOf(currentSorting and SORT_USE_NUMERIC_VALUE != 0) }
    var useForThisFolder by remember { mutableStateOf(hasCustomSorting) }

    // 点击遮罩层关闭
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable(indication = null, interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }) {
                onDismiss()
            },
        contentAlignment = Alignment.BottomCenter
    ) {
        // 弹窗内容（阻止点击穿透）
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(indication = null, interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }) {}
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)
                )
                .padding(bottom = 30.dp)
        ) {
            // 标题
            Text(
                text = stringResource(R.string.sort_by),
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = TitleColor,
                modifier = Modifier.padding(start = 30.dp, top = 20.dp)
            )

            // 排序方式选项组
            SortOptionItem(
                text = stringResource(R.string.sort_name),
                isSelected = selectedSortBy == SORT_BY_NAME,
                modifier = Modifier.padding(top = 20.dp),
                onClick = { selectedSortBy = SORT_BY_NAME }
            )
            SortOptionItem(
                text = stringResource(R.string.sort_size),
                isSelected = selectedSortBy == SORT_BY_SIZE,
                modifier = Modifier.padding(top = 18.dp),
                onClick = { selectedSortBy = SORT_BY_SIZE }
            )
            SortOptionItem(
                text = stringResource(R.string.sort_last_modified),
                isSelected = selectedSortBy == SORT_BY_DATE_MODIFIED,
                modifier = Modifier.padding(top = 18.dp),
                onClick = { selectedSortBy = SORT_BY_DATE_MODIFIED }
            )
            SortOptionItem(
                text = stringResource(R.string.sort_extension),
                isSelected = selectedSortBy == SORT_BY_EXTENSION,
                modifier = Modifier.padding(top = 18.dp),
                onClick = { selectedSortBy = SORT_BY_EXTENSION }
            )

            // 分隔线
            HorizontalDivider(
                modifier = Modifier.padding(top = 16.dp, start = 30.dp, end = 30.dp),
                color = Color(0xFFE0E0E0),
                thickness = 0.5.dp
            )

            // 排序顺序选项组
            SortOptionItem(
                text = stringResource(R.string.sort_ascending),
                isSelected = isAscending,
                modifier = Modifier.padding(top = 18.dp),
                onClick = { isAscending = true }
            )
            SortOptionItem(
                text = stringResource(R.string.sort_descending),
                isSelected = !isAscending,
                modifier = Modifier.padding(top = 18.dp),
                onClick = { isAscending = false }
            )

            // 分隔线
            HorizontalDivider(
                modifier = Modifier.padding(top = 16.dp, start = 30.dp, end = 30.dp),
                color = Color(0xFFE0E0E0),
                thickness = 0.5.dp
            )

            // 复选框选项: "Sort numeric parts by actual value"
            // 仅当 Name 被选中时可见
            AnimatedVisibility(visible = selectedSortBy == SORT_BY_NAME) {
                CheckOptionItem(
                    text = stringResource(R.string.sort_numeric_parts),
                    isChecked = useNumericSort,
                    modifier = Modifier.padding(top = 18.dp),
                    onClick = { useNumericSort = !useNumericSort }
                )
            }

            // 复选框选项: "Use for this folder only"
            CheckOptionItem(
                text = stringResource(R.string.use_for_this_folder_only),
                isChecked = useForThisFolder,
                modifier = Modifier.padding(top = 18.dp),
                onClick = { useForThisFolder = !useForThisFolder }
            )

            // 按钮行
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 42.dp, end = 20.dp),
                horizontalArrangement = Arrangement.End
            ) {
                // Cancel 按钮
                Box(
                    modifier = Modifier
                        .width(68.dp)
                        .height(24.dp)
                        .background(
                            color = DialogButtonBg,
                            shape = RoundedCornerShape(4.dp)
                        )
                        .clickable { onDismiss() },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.cancel),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = ButtonColor
                    )
                }

                Spacer(modifier = Modifier.width(20.dp))

                // OK 按钮
                Box(
                    modifier = Modifier
                        .width(68.dp)
                        .height(24.dp)
                        .background(
                            color = DialogButtonBg,
                            shape = RoundedCornerShape(4.dp)
                        )
                        .clickable {
                            // 组装排序值
                            var sorting = selectedSortBy
                            if (!isAscending) {
                                sorting = sorting or SORT_DESCENDING
                            }
                            if (useNumericSort) {
                                sorting = sorting or SORT_USE_NUMERIC_VALUE
                            }
                            onConfirm(sorting, useForThisFolder)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.ok),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = ButtonColor
                    )
                }
            }
        }
    }
}

/**
 * 排序选项项（单选风格）
 * 选中时右侧显示 teal 勾选图标
 */
@Composable
private fun SortOptionItem(
    text: String,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 30.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            color = TitleColor,
            modifier = Modifier.weight(1f)
        )
        if (isSelected) {
            Image(
                painter = painterResource(R.mipmap.ic_check_teal),
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

/**
 * 复选框选项项
 * 激活状态: SemiBold + ButtonColor
 * 未激活状态: Normal + TitleColor
 */
@Composable
private fun CheckOptionItem(
    text: String,
    isChecked: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 30.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = if (isChecked) FontWeight.SemiBold else FontWeight.Normal,
            color = if (isChecked) ButtonColor else TitleColor,
            modifier = Modifier.weight(1f)
        )
        if (isChecked) {
            Image(
                painter = painterResource(R.mipmap.ic_check_teal),
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}