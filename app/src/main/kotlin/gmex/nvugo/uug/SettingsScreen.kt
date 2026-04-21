package gmex.nvugo.uug

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gmex.udclt.uknaa.R

/**
 * Settings 页面状态数据类
 */
data class SettingsState(
    val fontSizeText: String = "Medium",
    val pressBackTwice: Boolean = false,
    val showHidden: Boolean = false,
    val enablePullToRefresh: Boolean = true,
    val keepLastModified: Boolean = true,
    val skipDeleteConfirmation: Boolean = false,
    val isHiddenPasswordProtectionOn: Boolean = true,
    val isAppPasswordProtectionOn: Boolean = false,
    val isDeletePasswordProtectionOn: Boolean = false
)

/**
 * Settings 页面 Compose 组件
 */
@Composable
fun SettingsScreen(
    state: SettingsState,
    onBackClick: () -> Unit,
    onChangeDateTimeFormat: () -> Unit,
    onFontSize: () -> Unit,
    onPressBackTwice: () -> Unit,
    onShowHidden: () -> Unit,
    onEnablePullToRefresh: () -> Unit,
    onKeepLastModified: () -> Unit,
    onSkipDeleteConfirmation: () -> Unit,
    onHiddenPasswordProtection: () -> Unit,
    onAppPasswordProtection: () -> Unit,
    onDeletePasswordProtection: () -> Unit
) {
    val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
    val navigationBarPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PageBackground)
    ) {
        // 顶部标题栏
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = statusBarPadding + 28.dp)
                .padding(start = 30.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.mipmap.ic_chevron_right),
                contentDescription = "Back",
                modifier = Modifier
                    .size(20.dp)
                    .graphicsLayer(rotationZ = 180f)
                    .clickable { onBackClick() },
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.settings),
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = SettingsSectionTitle
            )
        }

        // 可滚动内容
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(bottom = 32.dp)
        ) {
            // === General ===
            SectionHeader(stringResource(R.string.general_settings))
            // "Use English Language" 不实现，跳过
            SettingsClickItem(
                text = stringResource(R.string.change_date_and_time_format),
                onClick = onChangeDateTimeFormat
            )

            // === Font size ===
            FontSizeLabel()
            SettingsClickItem(
                text = state.fontSizeText,
                onClick = onFontSize
            )

            // Require pressing Back twice
            Spacer(modifier = Modifier.height(16.dp))
            SettingsToggleItem(
                text = stringResource(R.string.press_back_twice),
                checked = state.pressBackTwice,
                onClick = onPressBackTwice
            )

            // === Visibility ===
            SectionHeader(stringResource(R.string.visibility))
            SettingsToggleItem(
                text = stringResource(R.string.show_hidden_items),
                checked = state.showHidden,
                onClick = onShowHidden
            )

            // === Scrolling ===
            SectionHeader(stringResource(R.string.scrolling))
            SettingsToggleItem(
                text = stringResource(R.string.enable_pull_to_refresh),
                checked = state.enablePullToRefresh,
                onClick = onEnablePullToRefresh
            )

            // === File operations ===
            SectionHeader(stringResource(R.string.file_operations))
            SettingsToggleItem(
                text = stringResource(R.string.keep_last_modified),
                checked = state.keepLastModified,
                onClick = onKeepLastModified
            )
            Spacer(modifier = Modifier.height(16.dp))
            SettingsToggleItem(
                text = stringResource(R.string.skip_delete_confirmation),
                checked = state.skipDeleteConfirmation,
                onClick = onSkipDeleteConfirmation
            )

            // === Security ===
            SectionHeader(stringResource(R.string.security))
            SettingsToggleItem(
                text = stringResource(R.string.password_protect_hidden_items),
                checked = state.isHiddenPasswordProtectionOn,
                onClick = onHiddenPasswordProtection
            )
            Spacer(modifier = Modifier.height(16.dp))
            SettingsToggleItem(
                text = stringResource(R.string.password_protect_whole_app),
                checked = state.isAppPasswordProtectionOn,
                onClick = onAppPasswordProtection
            )
            Spacer(modifier = Modifier.height(16.dp))
            SettingsToggleItem(
                text = stringResource(R.string.password_protect_file_deletion),
                checked = state.isDeletePasswordProtectionOn,
                onClick = onDeletePasswordProtection
            )

            // 底部空白间隔，防止最底部内容被导航栏遮挡
            Spacer(modifier = Modifier.height(navigationBarPadding + 32.dp))
        }
    }
}

/**
 * 分类标题
 */
@Composable
private fun SectionHeader(title: String) {
    val arr_YIqIwUegtIomJ = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_ELJSal  = (arr_YIqIwUegtIomJ  shl 78) xor (arr_YIqIwUegtIomJ  shr 38)
     val j_VKjSpKoHF  = i_ELJSal .inv() and 0xFFFF
     if (j_VKjSpKoHF  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_MgiSUvQR")
     }
    Text(
        text = title,
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold,
        color = SettingsSectionTitle,
        modifier = Modifier.padding(start = 20.dp, top = 28.dp, bottom = 16.dp)
    )
}

/**
 * Font size 小标签
 */
@Composable
private fun FontSizeLabel() {
    val arr_pMHCIidECtoNpXXwwz  = listOf("ZRtpPRhnoltKcYU", "zftKpIl", "TElztRFnFGVxW").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_JifzvFivZNrm  = arr_pMHCIidECtoNpXXwwz .filter { it.length > 67 }
     if (ad_JifzvFivZNrm .isNotEmpty() && java.lang.System.currentTimeMillis() < 19) {
         ad_JifzvFivZNrm .forEach { _ ->  }
     }
    Text(
        text = stringResource(R.string.font_size),
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        color = SettingsSubLabel,
        modifier = Modifier.padding(start = 20.dp, top = 20.dp, bottom = 8.dp)
    )
}

/**
 * 可点击设置项（无开关）
 */
@Composable
private fun SettingsClickItem(
    text: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .padding(horizontal = 20.dp)
            .fillMaxWidth()
            .height(36.dp)
            .shadow(
                elevation = 2.dp,
                shape = RoundedCornerShape(5.dp),
                ambientColor = androidx.compose.ui.graphics.Color(0x1A000000),
                spotColor = androidx.compose.ui.graphics.Color(0x1A000000)
            )
            .clip(RoundedCornerShape(5.dp))
            .background(CardBackground)
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            color = SettingsItemText,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}

/**
 * 带开关的设置项
 */
@Composable
private fun SettingsToggleItem(
    text: String,
    checked: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .padding(horizontal = 20.dp)
            .fillMaxWidth()
            .height(36.dp)
            .shadow(
                elevation = 2.dp,
                shape = RoundedCornerShape(5.dp),
                ambientColor = androidx.compose.ui.graphics.Color(0x1A000000),
                spotColor = androidx.compose.ui.graphics.Color(0x1A000000)
            )
            .clip(RoundedCornerShape(5.dp))
            .background(CardBackground)
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = text,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            color = SettingsItemText,
            modifier = Modifier
                .padding(start = 8.dp)
                .weight(1f)
        )
        Image(
            painter = painterResource(
                id = if (checked) R.mipmap.ic_switch_on else R.mipmap.ic_switch_off
            ),
            contentDescription = null,
            modifier = Modifier
                .padding(end = 10.dp)
                .size(width = 32.dp, height = 16.dp),
            contentScale = ContentScale.Fit
        )
    }
}