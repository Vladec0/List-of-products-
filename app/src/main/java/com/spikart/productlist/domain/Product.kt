package com.spikart.productlist.domain

import android.media.Image
import androidx.compose.ui.graphics.painter.Painter

data class Product(
    val id: Int,
    val name: String,
    val unit: UnitType,
    val image: Painter
)
