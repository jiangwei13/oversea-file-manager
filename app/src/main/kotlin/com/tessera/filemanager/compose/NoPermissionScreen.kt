package com.tessera.filemanager.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tessera.filemanager.R

// 页面背景色
private val PageBackground = Color(0xFFF3F6FE)
// 搜索栏文字颜色
private val SearchHintColor = Color(0xFF8B8B8B)
// 描述文字颜色
private val DescriptionColor = Color(0xFF4B4B4B)
// 按钮背景色
private val ButtonColor = Color(0xFF56ABAD)
// 搜索栏边框色
private val SearchBorderColor = Color(0xFF56ABAD)

@Composable
fun NoPermissionScreen(onAllowAccessClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PageBackground),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 顶部搜索栏（不可点击）
        NoPermissionSearchBar()

        Spacer(modifier = Modifier.weight(1f))

        // 权限请求插画
        Image(
            painter = painterResource(R.mipmap.img_permission_illustration),
            contentDescription = null,
            modifier = Modifier.size(172.dp, 126.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 标题
        Text(
            text = "Permission request",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(10.dp))

        // 描述文字
        Text(
            text = "Access and save photos and files\non the device for convenient file\nmanagement.",
            fontSize = 16.sp,
            color = DescriptionColor,
            textAlign = TextAlign.Center,
            lineHeight = 22.sp
        )

        Spacer(modifier = Modifier.height(50.dp))

        // "Allow access" 按钮
        Button(
            onClick = onAllowAccessClick,
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = ButtonColor
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 4.dp
            ),
            modifier = Modifier
                .width(196.dp)
                .height(42.dp)
        ) {
            Text(
                text = "Allow access",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun NoPermissionSearchBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 44.dp)
            .background(
                color = Color.White,
                shape = RoundedCornerShape(8.dp)
            )
            .background(
                color = Color.Transparent,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(38.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // "Search" 占位文字
            Text(
                text = "Search",
                color = SearchHintColor,
                fontSize = 16.sp,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp)
            )

            // 搜索图标按钮区域
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(
                        color = SearchBorderColor,
                        shape = RoundedCornerShape(topEnd = 8.dp, bottomEnd = 8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.mipmap.ic_search_custom),
                    contentDescription = "Search",
                    modifier = Modifier.size(26.dp)
                )
            }
        }
    }
}
