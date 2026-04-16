package com.tessera.filemanager.compose

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tessera.filemanager.R

/**
 * 存储分类数据模型
 */
data class StorageCategoryItem(
    val name: String,
    val sizeText: String,
    val sizeUnit: String,
    val iconRes: Int,
    val color: Color,
    val progress: Float,
    val mimeType: String
)

/**
 * 存储空间页面主内容（不含 Header）
 *
 * @param totalStorageText 总存储空间文本（如 "256 GB"）
 * @param freeStorageText 可用空间数值文本（如 "129.2GB"）
 * @param usageProgress 已用空间占比 0f..1f
 * @param categories 各分类数据列表
 * @param onCategoryClick 分类点击回调
 */
@Composable
fun StorageScreen(
    totalStorageText: String,
    freeStorageText: String,
    usageProgress: Float,
    categories: List<StorageCategoryItem>,
    onCategoryClick: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PageBackground)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 16.dp)
    ) {
        // 存储概览区域
        StorageSummarySection(
            totalStorageText = totalStorageText,
            freeStorageText = freeStorageText,
            usageProgress = usageProgress
        )

        Spacer(modifier = Modifier.height(20.dp))

        // 分类列表
        categories.forEach { category ->
            StorageCategoryCard(
                item = category,
                onClick = { onCategoryClick(category.mimeType) }
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

/**
 * 存储概览区域：总空间、可用空间、进度条
 */
@Composable
private fun StorageSummarySection(
    totalStorageText: String,
    freeStorageText: String,
    usageProgress: Float
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 30.dp)
            .padding(top = 16.dp, bottom = 18.dp)
    ) {
        // "Total storage: 256 GB"
        Text(
            text = stringResource(R.string.total_storage, totalStorageText),
            fontSize = 12.sp,
            color = TitleColor
        )

        Spacer(modifier = Modifier.height(4.dp))

        // "129.2GB free"
        Row(
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = freeStorageText,
                fontSize = 28.sp,
                fontWeight = FontWeight.Medium,
                color = TitleColor
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = stringResource(R.string.storage_free),
                fontSize = 14.sp,
                color = TitleColor,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 存储进度条
        StorageProgressBar(
            progress = usageProgress
        )
    }
}

/**
 * 线性存储进度条
 */
@Composable
private fun StorageProgressBar(
    progress: Float
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(6.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(StorageTrackColor)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(fraction = progress.coerceIn(0f, 1f))
                .height(6.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(ButtonColor)
        )
    }
}

/**
 * 存储分类卡片
 */
@Composable
private fun StorageCategoryCard(
    item: StorageCategoryItem,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .shadow(
                elevation = 2.dp,
                shape = RoundedCornerShape(10.dp),
                ambientColor = Color.Black.copy(alpha = 0.15f),
                spotColor = Color.Black.copy(alpha = 0.15f)
            )
            .clip(RoundedCornerShape(10.dp))
            .background(StorageCardBackground)
            .clickable(onClick = onClick)
            .padding(horizontal = 22.dp, vertical = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // 分类图标
        Image(
            painter = painterResource(id = item.iconRes),
            contentDescription = item.name,
            modifier = Modifier.size(32.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.width(16.dp))

        // 分类名称
        Text(
            text = item.name,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = TitleColor
        )

        Spacer(modifier = Modifier.weight(1f))

        // 环形进度指示器
        CircularStorageIndicator(
            progress = item.progress,
            color = item.color,
            sizeText = item.sizeText,
            sizeUnit = item.sizeUnit
        )
    }
}

/**
 * 环形存储进度指示器（带中心文字）
 */
@Composable
private fun CircularStorageIndicator(
    progress: Float,
    color: Color,
    sizeText: String,
    sizeUnit: String
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(52.dp)
    ) {
        // 环形进度绘制
        Canvas(modifier = Modifier.size(52.dp)) {
            val strokeWidth = 8.dp.toPx()
            val arcSize = size.width - strokeWidth
            val topLeft = androidx.compose.ui.geometry.Offset(strokeWidth / 2, strokeWidth / 2)

            // 背景轨道
            drawArc(
                color = StorageTrackColor,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = androidx.compose.ui.geometry.Size(arcSize, arcSize),
                style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
            )

            // 进度弧
            drawArc(
                color = color,
                startAngle = -90f,
                sweepAngle = 360f * progress.coerceIn(0f, 1f),
                useCenter = false,
                topLeft = topLeft,
                size = androidx.compose.ui.geometry.Size(arcSize, arcSize),
                style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
            )
        }

        // 中心文字
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = sizeText,
                fontSize = 10.sp,
                color = TitleColor,
                lineHeight = 10.sp
            )
            Text(
                text = sizeUnit,
                fontSize = 6.sp,
                color = TitleColor,
                lineHeight = 6.sp
            )
        }
    }
}
