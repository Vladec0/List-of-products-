package com.spikart.productlist.data

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import com.spikart.productlist.R
import com.spikart.productlist.domain.Product
import com.spikart.productlist.domain.UnitType


class ProductRepository {

    @Composable
    fun getAll(): List<Product> = listOf(
        Product(1, "Молоко", UnitType.Liter,  painterResource(R.drawable.milk)),
        Product(2, "Хліб", UnitType.Pack, painterResource(R.drawable.bread)),
        Product(3, "Яблука", UnitType.Kilogram, painterResource( R.drawable.apple )),
        Product(4, "Сир", UnitType.Pack, painterResource(R.drawable.cheese_picture_transparent_background_1)),
        Product(5, "Сік", UnitType.Bottle, painterResource( R.drawable.juice)),
        Product(6, "Цукор", UnitType.Kilogram, painterResource( R.drawable.sugar))
    )
}