package com.littlelemon.menu

/**
 * Data class representing a Menu Item with its properties.
 */
data class MenuItem(
    val title: String,
    val price: Double,
    val category: String,
    val imageResourceId: Int
)

/**
 * Companion object to hold global constants used for sorting and filtering.
 */
class MenuConstants {
    companion object {
        const val CATEGORY_DRINKS = "Drinks"
        const val CATEGORY_FOOD = "Food"
        const val CATEGORY_DESSERT = "Dessert"
        
        const val SORT_ALPHA = "A-Z"
        const val SORT_PRICE_ASC = "Price Ascending"
        const val SORT_PRICE_DESC = "Price Descending"
    }
}
