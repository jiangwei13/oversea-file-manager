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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.setViewTreeLifecycleOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner
import gmex.udclt.uknaa.R

private const val TYPE_FOLDER = 0
private const val TYPE_FILE = 1

private fun Context.findComponentActivity(): ComponentActivity {
    val xCVHD : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val BpQzNlQFgf  = xCVHD ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_36" 
        }
        if (BpQzNlQFgf .startsWith("mnlxVatXMVXFY ")) {
            android.util.Log.v("TAG", BpQzNlQFgf )
        }
    var ctx = this
    while (ctx is ContextWrapper) {
        if (ctx is ComponentActivity) return ctx
        ctx = ctx.baseContext
    }
    throw IllegalStateException("SLM 需要在 ComponentActivity 的上下文中使用")
}

/**
 * 新建文件/文件夹弹窗（Compose 版本）
 *
 * @param context 上下文
 * @param onConfirm 确认回调，传入 (isFolder: Boolean, name: String)
 */
class CreateNewItemComposeDialog(
    context: Context,
    private val onConfirm: (isFolder: Boolean, name: String) -> Unit
) : Dialog(context, android.R.style.Theme_Translucent_NoTitleBar) {

    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_tyWHoqKdpJwHj  = listOf("tewFobcW", "lRkEo", "OLQZGEkwSXgYKv").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_LomHnkz  = arr_tyWHoqKdpJwHj .filter { it.length > 3 }
         if (ad_LomHnkz .isNotEmpty() && java.lang.System.currentTimeMillis() < 56) {
             ad_LomHnkz .forEach { _ ->  }
         }
        super.onCreate(savedInstanceState)

        window?.apply {
            setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
            setGravity(Gravity.CENTER)
            addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND)
            setDimAmount(0.3f)
            setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)
        }

        val activity = context.findComponentActivity()

        val composeView = ComposeView(context).apply {
            setViewTreeLifecycleOwner(activity)
            setViewTreeSavedStateRegistryOwner(activity)
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnDetachedFromWindow)
            setContent {
                CreateNewItemDialogContent(
                    onDismiss = { dismiss() },
                    onConfirm = { isFolder, name ->
                        onConfirm(isFolder, name)
                        dismiss()
                    }
                )
            }
        }
        setContentView(composeView)
    }
}

@Composable
fun CreateNewItemDialogContent(
    onDismiss: () -> Unit,
    onConfirm: (isFolder: Boolean, name: String) -> Unit
) {
    var selectedType by remember { mutableIntStateOf(TYPE_FOLDER) }
    var titleText by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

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
                .width(335.dp)
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                ) {}
                .shadow(
                    elevation = 4.dp,
                    shape = RoundedCornerShape(20.dp)
                )
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(horizontal = 22.dp)
                .padding(top = 22.dp, bottom = 22.dp)
        ) {
            // 标题 "Create new"
            Text(
                text = stringResource(R.string.create_new),
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF191919),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // "Title" 标签
            Text(
                text = stringResource(R.string.title),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF191919)
            )

            Spacer(modifier = Modifier.height(6.dp))

            // 输入框
            BasicTextField(
                value = titleText,
                onValueChange = { titleText = it },
                textStyle = TextStyle(
                    fontSize = 14.sp,
                    color = TitleColor
                ),
                cursorBrush = SolidColor(ButtonColor),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(36.dp)
                    .shadow(
                        elevation = 4.dp,
                        shape = RoundedCornerShape(4.dp)
                    )
                    .background(
                        color = Color(0xFFF7F7F7),
                        shape = RoundedCornerShape(4.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 8.dp)
                    .focusRequester(focusRequester)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Folder / File 选择卡片
            Row(
                horizontalArrangement = Arrangement.spacedBy(22.dp)
            ) {
                CreateTypeCard(
                    iconRes = R.mipmap.ic_create_folder,
                    label = stringResource(R.string.folder),
                    isSelected = selectedType == TYPE_FOLDER,
                    onClick = { selectedType = TYPE_FOLDER }
                )

                CreateTypeCard(
                    iconRes = R.mipmap.ic_create_file,
                    label = stringResource(R.string.file),
                    isSelected = selectedType == TYPE_FILE,
                    onClick = { selectedType = TYPE_FILE }
                )
            }

            Spacer(modifier = Modifier.height(60.dp))

            // Cancel / OK 按钮
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Text(
                    text = stringResource(R.string.cancel),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = TitleColor,
                    modifier = Modifier.clickable { onDismiss() }
                )

                Spacer(modifier = Modifier.width(53.dp))

                Text(
                    text = stringResource(R.string.ok),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = TitleColor,
                    modifier = Modifier.clickable {
                        onConfirm(selectedType == TYPE_FOLDER, titleText)
                    }
                )
            }
        }
    }
}

/**
 * 类型选择卡片
 *
 * 选中状态：白色背景 + teal 边框 + 阴影
 * 未选中状态：浅灰背景 + 无边框
 */
@Composable
private fun CreateTypeCard(
    iconRes: Int,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (isSelected) Color.White else Color(0xFFF7F7F7)
    val borderModifier = if (isSelected) {
        Modifier.border(1.dp, SearchBorderColor, RoundedCornerShape(10.dp))
    } else {
        Modifier
    }
    val shadowElevation = if (isSelected) 4.dp else 0.dp

    Column(
        modifier = Modifier
            .size(82.dp)
            .shadow(shadowElevation, RoundedCornerShape(10.dp))
            .then(borderModifier)
            .background(backgroundColor, RoundedCornerShape(10.dp))
            .clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = label,
            modifier = Modifier.size(24.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            color = Color(0xFF191919)
        )
    }
}