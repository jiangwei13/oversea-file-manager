package com.tessera.filemanager.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tessera.filemanager.R

/**
 * 文件管理器头部组件
 *
 * 包含标题栏（标题 + 排序/收藏/更多图标）、搜索栏、以及更多弹出菜单。
 * 支持 Files 和 Recent files 两种模式。
 *
 * @param title 标题文字
 * @param headerMode 头部模式：FILES 显示排序图标，RECENTS 显示网格切换图标
 * @param onSortClick 排序按钮点击回调（Files 模式）
 * @param onFavoriteClick 收藏按钮点击回调
 * @param isFavorited 是否已收藏（预留扩展用）
 * @param onSearchTextChanged 搜索文本变化回调
 * @param onSearchSubmit 搜索提交回调
 * @param onChangeViewType 切换视图类型回调
 * @param onToggleHidden 切换显示隐藏文件回调
 * @param showHiddenLabel 隐藏文件菜单项的动态文本
 * @param onSettings 设置回调
 * @param onAbout 关于回调
 * @param onGridToggleClick 网格切换按钮点击回调（Recents 模式）
 */
@Composable
fun FileManagerHeader(
    title: String = "file",
    headerMode: HeaderMode = HeaderMode.FILES,
    onSortClick: () -> Unit = {},
    onFavoriteClick: () -> Unit = {},
    isFavorited: Boolean = false,
    onSearchTextChanged: (String) -> Unit,
    onSearchSubmit: (String) -> Unit,
    // 更多菜单回调
    onChangeViewType: () -> Unit = {},
    onToggleHidden: () -> Unit = {},
    showHiddenLabel: String = "",
    onSettings: () -> Unit = {},
    onAbout: () -> Unit = {},
    onGridToggleClick: () -> Unit = {}
) {
    // 搜索文本状态
    var searchText by remember { mutableStateOf("") }
    // 更多菜单展开状态
    var moreMenuExpanded by remember { mutableStateOf(false) }

    val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
    ) {
        // 标题行：顶部留出状态栏空间
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = statusBarPadding + 8.dp)
                .padding(start = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 标题文字
            Text(
                text = title,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium,
                color = TitleColor
            )

            // 填充剩余空间
            Spacer(modifier = Modifier.weight(1f))

            when (headerMode) {
                HeaderMode.FILES -> {
                    // 排序图标
                    Image(
                        painter = painterResource(id = R.mipmap.ic_header_sort),
                        contentDescription = "排序",
                        modifier = Modifier
                            .size(20.dp)
                            .clickable { onSortClick() },
                        contentScale = ContentScale.Fit
                    )
                    Spacer(modifier = Modifier.width(24.dp))
                }
                HeaderMode.RECENTS -> {
                    // 网格切换图标
                    Image(
                        painter = painterResource(id = R.mipmap.ic_header_grid),
                        contentDescription = "切换布局",
                        modifier = Modifier
                            .size(20.dp)
                            .clickable { onGridToggleClick() },
                        contentScale = ContentScale.Fit
                    )
                    Spacer(modifier = Modifier.width(24.dp))
                }
                HeaderMode.STORAGE -> {
                    // 存储空间模式不显示中间图标
                }
            }

            // 更多图标（作为 DropdownMenu 的锚点）
            Box {
                Image(
                    painter = painterResource(id = R.mipmap.ic_header_more),
                    contentDescription = "更多",
                    modifier = Modifier
                        .size(20.dp)
                        .clickable { moreMenuExpanded = true },
                    contentScale = ContentScale.Fit
                )

                // 更多弹出菜单
                MoreDropdownMenu(
                    expanded = moreMenuExpanded,
                    onDismiss = { moreMenuExpanded = false },
                    onChangeViewType = {
                        moreMenuExpanded = false
                        onChangeViewType()
                    },
                    onToggleHidden = {
                        moreMenuExpanded = false
                        onToggleHidden()
                    },
                    showHiddenLabel = showHiddenLabel,
                    onSettings = {
                        moreMenuExpanded = false
                        onSettings()
                    },
                    onAbout = {
                        moreMenuExpanded = false
                        onAbout()
                    }
                )
            }

            Spacer(modifier = Modifier.width(20.dp))
        }

        // 搜索栏
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(top = 23.dp, bottom = 16.dp)
                .height(38.dp)
                .border(
                    width = 1.dp,
                    color = SearchBorderColor,
                    shape = RoundedCornerShape(6.dp)
                )
                .clip(RoundedCornerShape(6.dp)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 搜索输入区域
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                // 占位提示文字
                if (searchText.isEmpty()) {
                    Text(
                        text = "Search",
                        fontSize = 16.sp,
                        color = SearchHintColor
                    )
                }
                // 实际输入框
                BasicTextField(
                    value = searchText,
                    onValueChange = { newText ->
                        searchText = newText
                        onSearchTextChanged(newText)
                    },
                    singleLine = true,
                    textStyle = TextStyle(
                        fontSize = 16.sp,
                        color = TitleColor
                    ),
                    cursorBrush = SolidColor(ButtonColor),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // 搜索按钮区域
            Box(
                modifier = Modifier
                    .width(50.dp)
                    .height(38.dp)
                    .background(
                        color = ButtonColor,
                        shape = RoundedCornerShape(
                            topStart = 0.dp,
                            bottomStart = 0.dp,
                            topEnd = 6.dp,
                            bottomEnd = 6.dp
                        )
                    )
                    .clickable { onSearchSubmit(searchText) },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.mipmap.ic_search_custom),
                    contentDescription = "搜索",
                    modifier = Modifier.size(26.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }
    }
}

/**
 * 头部模式枚举
 */
enum class HeaderMode {
    FILES,
    RECENTS,
    STORAGE
}

/**
 * 收藏按钮组件（当前未使用，保留备用）
 */
@Composable
private fun FavoriteButton(
    onFavoriteClick: () -> Unit
) {
    Spacer(modifier = Modifier.width(24.dp))

    Image(
        painter = painterResource(id = R.mipmap.ic_header_favorite),
        contentDescription = "收藏",
        modifier = Modifier
            .size(20.dp)
            .clickable { onFavoriteClick() },
        contentScale = ContentScale.Fit
    )
}

/**
 * 更多弹出菜单组件
 *
 * @param expanded 是否展开
 * @param onDismiss 关闭回调
 * @param onChangeViewType 切换视图类型
 * @param onToggleHidden 切换隐藏文件显示
 * @param showHiddenLabel 隐藏文件菜单项文本
 * @param onSettings 设置
 * @param onAbout 关于
 */
@Composable
private fun MoreDropdownMenu(
    expanded: Boolean,
    onDismiss: () -> Unit,
    onChangeViewType: () -> Unit,
    onToggleHidden: () -> Unit,
    showHiddenLabel: String,
    onSettings: () -> Unit,
    onAbout: () -> Unit
) {
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismiss,
        modifier = Modifier
            .width(200.dp)
            .background(
                color = PopupBackground,
                shape = RoundedCornerShape(10.dp)
            )
    ) {
        // 菜单项列表
        val menuItems = listOf(
            "Change view type" to onChangeViewType,
            showHiddenLabel to onToggleHidden,
            "Settings" to onSettings,
            "About" to onAbout
        )

        menuItems.forEachIndexed { index, (label, onClick) ->
            DropdownMenuItem(
                text = {
                    Text(
                        text = label,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = TitleColor
                    )
                },
                onClick = onClick,
                modifier = Modifier.padding(
                    start = 12.dp,
                    top = if (index == 0) 16.dp else 9.dp,
                    bottom = if (index == menuItems.lastIndex) 16.dp else 9.dp
                )
            )
        }
    }
}
