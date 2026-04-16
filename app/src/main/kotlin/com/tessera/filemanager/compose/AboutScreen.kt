package com.tessera.filemanager.compose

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
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tessera.filemanager.R

/**
 * About 页面 Compose 组件
 */
@Composable
fun AboutScreen(
    packageName: String,
    versionName: String,
    onBackClick: () -> Unit,
    onPrivacyClick: () -> Unit
) {
    val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PageBackground)
    ) {
        // 顶部标题栏: 返回箭头 + "About"
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = statusBarPadding + 28.dp)
                .padding(start = 30.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 返回箭头: 将 > 旋转180度变为 <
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
                text = stringResource(R.string.about),
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = SettingsSectionTitle
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 白色圆角卡片
        Column(
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(CardBackground)
                .padding(horizontal = 16.dp, vertical = 22.dp)
        ) {
            // 隐私协议行
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onPrivacyClick() },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.mipmap.ic_about_privacy),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        contentScale = ContentScale.Fit
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = stringResource(R.string.privacy_agreement),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = AboutItemText
                    )
                }
                Image(
                    painter = painterResource(id = R.mipmap.ic_chevron_right),
                    contentDescription = null,
                    modifier = Modifier.size(width = 6.dp, height = 12.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 版本号行
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.mipmap.ic_about_version),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        contentScale = ContentScale.Fit
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = stringResource(R.string.version_label),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = AboutItemText
                        )
                        Text(
                            text = packageName,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = AboutSubText
                        )
                    }
                }
                Text(
                    text = versionName,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = AboutSubText
                )
            }
        }
    }
}
