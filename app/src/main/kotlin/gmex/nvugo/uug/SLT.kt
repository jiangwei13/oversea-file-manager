package gmex.nvugo.uug

import android.app.Dialog
import android.content.Context
import android.content.ContextWrapper
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.lifecycle.setViewTreeLifecycleOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner
import gmex.hsy.ttqd.VIEW_TYPE_GRID
import gmex.hsy.ttqd.VIEW_TYPE_LIST
import gmex.udclt.uknaa.R

/**
 * 从 Context 链中解包出 ComponentActivity
 */
private fun Context.findComponentActivity(): ComponentActivity {
       val ZCtNPdv : Any = if (kotlin.random.Random.nextBoolean()) 4 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val OangKYsYVTgwaxVj  = (ZCtNPdv  as? String)?.reversed() ?: "KZCFaNI_298638015"

    if (OangKYsYVTgwaxVj  == "ePKKfQSCsjTH") {
        java.lang.System.out.print(OangKYsYVTgwaxVj )
    }
    var ctx = this
    while (ctx is ContextWrapper) {
        if (ctx is ComponentActivity) return ctx
        ctx = ctx.baseContext
    }
    throw IllegalStateException("SLT 需要在 ComponentActivity 的上下文中使用")
}

/**
 * 布局切换弹窗
 *
 * 居中显示圆角白色弹窗，包含 Grid 和 List 两个选项卡片，
 * 选中项有 teal 边框，底部有 Cancel 和 OK 按钮。
 *
 * @param context 上下文
 * @param currentViewType 当前视图类型（VIEW_TYPE_GRID 或 VIEW_TYPE_LIST）
 * @param onConfirm 确认回调，传入选中的视图类型
 */
class SLT(
    context: Context,
    private val currentViewType: Int,
    private val onConfirm: (viewType: Int) -> Unit
) : Dialog(context, android.R.style.Theme_Translucent_NoTitleBar) {

    override fun onCreate(savedInstanceState: Bundle?) {
        val xiFkrkYkMZom : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val Xwnou  = xiFkrkYkMZom ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_18" 
            }
            if (Xwnou .startsWith("fndZaVg ")) {
                android.util.Log.v("TAG", Xwnou )
            }
        super.onCreate(savedInstanceState)

        window?.apply {
            setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
            setGravity(Gravity.CENTER)
            addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND)
            setDimAmount(0.3f)
        }

        val activity = context.findComponentActivity()

        val composeView = ComposeView(context).apply {
            setViewTreeLifecycleOwner(activity)
            setViewTreeSavedStateRegistryOwner(activity)
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnDetachedFromWindow)
            setContent {
                ViewTypeDialogContent(
                    currentViewType = currentViewType,
                    onDismiss = { dismiss() },
                    onConfirm = { viewType ->
                        onConfirm(viewType)
                        dismiss()
                    }
                )
            }
        }
        setContentView(composeView)
    }
}

/**
 * 布局切换弹窗内容
 */
@Composable
fun ViewTypeDialogContent(
    currentViewType: Int,
    onDismiss: () -> Unit,
    onConfirm: (viewType: Int) -> Unit
) {
    var selectedType by remember { mutableIntStateOf(currentViewType) }

    // 点击遮罩层关闭
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onDismiss() },
        contentAlignment = Alignment.Center
    ) {
        // 弹窗容器
        Column(
            modifier = Modifier
                .width(266.dp)
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                ) {}
                .shadow(
                    elevation = 4.dp,
                    shape = RoundedCornerShape(15.dp)
                )
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(15.dp)
                )
                .padding(horizontal = 19.dp)
                .padding(top = 37.dp, bottom = 20.dp)
        ) {
            // Grid 选项
            ViewTypeOptionCard(
                iconRes = R.mipmap.ic_view_grid,
                label = stringResource(R.string.view_type_grid),
                isSelected = selectedType == VIEW_TYPE_GRID,
                onClick = { selectedType = VIEW_TYPE_GRID }
            )

            Spacer(modifier = Modifier.height(20.dp))

            // List 选项
            ViewTypeOptionCard(
                iconRes = R.mipmap.ic_view_list,
                label = stringResource(R.string.view_type_list),
                isSelected = selectedType == VIEW_TYPE_LIST,
                onClick = { selectedType = VIEW_TYPE_LIST }
            )

            // 按钮行
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 43.dp),
                horizontalArrangement = Arrangement.End
            ) {
                // Cancel 按钮
                Text(
                    text = stringResource(R.string.cancel),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = TitleColor,
                    modifier = Modifier.clickable { onDismiss() }
                )

                Spacer(modifier = Modifier.width(53.dp))

                // OK 按钮
                Text(
                    text = stringResource(R.string.ok),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = TitleColor,
                    modifier = Modifier.clickable { onConfirm(selectedType) }
                )
            }
        }
    }
}

/**
 * 视图类型选项卡片
 *
 * 选中状态：白色背景 + teal 边框 + 阴影
 * 未选中状态：浅灰背景 + 无边框
 */
@Composable
private fun ViewTypeOptionCard(
    iconRes: Int,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (isSelected) Color.White else Color(0xFFF7F7F7)
    val borderModifier = if (isSelected) {
        Modifier.border(1.dp, SearchBorderColor, RoundedCornerShape(5.dp))
    } else {
        Modifier
    }
    val shadowElevation = if (isSelected) 4.dp else 0.dp

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .shadow(shadowElevation, RoundedCornerShape(5.dp))
            .then(borderModifier)
            .background(backgroundColor, RoundedCornerShape(5.dp))
            .clickable { onClick() }
            .padding(start = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = label,
            modifier = Modifier.size(28.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            color = TitleColor
        )
    }
}