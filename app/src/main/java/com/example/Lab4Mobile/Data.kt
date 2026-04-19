package com.example.Lab4Mobile

import com.example.Lab4Mobile.ui.screens.Category
import com.example.Lab4Mobile.ui.screens.PlaceItem

object Data {

    val categories = listOf(
        Category(1, R.string.category_onsen),
        Category(2, R.string.category_restaurants),
        Category(3, R.string.category_temples),
        Category(4, R.string.category_parks)
    )

    val places = listOf(
        PlaceItem(1, 1, R.string.place1_name, R.string.place1_description, R.drawable.icon1),
        PlaceItem(2, 1, R.string.place2_name, R.string.place2_description, R.drawable.icon2),
        PlaceItem(3, 1, R.string.place3_name, R.string.place3_description, R.drawable.icon3),
        PlaceItem(4, 2, R.string.place4_name, R.string.place4_description, R.drawable.icon4),
        PlaceItem(5, 2, R.string.place5_name, R.string.place5_description, R.drawable.icon5),
        PlaceItem(6, 2, R.string.place6_name, R.string.place6_description, R.drawable.icon6),
        PlaceItem(7, 3, R.string.place7_name, R.string.place7_description, R.drawable.icon7),
        PlaceItem(8, 3, R.string.place8_name, R.string.place8_description, R.drawable.icon8),
        PlaceItem(9, 3, R.string.place9_name, R.string.place9_description, R.drawable.icon9),
        PlaceItem(10, 4, R.string.place10_name, R.string.place10_description, R.drawable.icon10),
        PlaceItem(11, 4, R.string.place11_name, R.string.place11_description, R.drawable.icon11),
        PlaceItem(12, 4, R.string.place12_name, R.string.place12_description, R.drawable.icon12)
    )

    fun getPlacesByCategory(categoryId: Int): List<PlaceItem> {
        return places.filter { it.categoryId == categoryId }
    }

    fun getPlaceById(placeId: Int): PlaceItem? {
        return places.find { it.id == placeId }
    }

    fun getCategoryById(categoryId: Int): Category? {
        return categories.find { it.id == categoryId }
    }
}