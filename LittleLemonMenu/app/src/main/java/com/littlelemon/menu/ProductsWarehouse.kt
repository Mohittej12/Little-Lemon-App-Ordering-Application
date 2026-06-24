package com.littlelemon.menu

/**
 * Singleton object used as a data warehouse to store, filter, and sort menu items.
 */
object ProductsWarehouse {
    
    // Initial static list of menu items matching the design specifications
    val rawMenu = listOf(
        MenuItem("Latte", 8.0, MenuConstants.CATEGORY_DRINKS, 101),
        MenuItem("Mocha", 9.0, MenuConstants.CATEGORY_DRINKS, 102),
        MenuItem("Boeuf bourguignon", 24.0, MenuConstants.CATEGORY_FOOD, 103),
        MenuItem("Bouillabaisse", 28.0, MenuConstants.CATEGORY_FOOD, 104),
        MenuItem("Lasagna", 16.0, MenuConstants.CATEGORY_FOOD, 105),
        MenuItem("Onion soup", 12.0, MenuConstants.CATEGORY_FOOD, 106),
        MenuItem("Salmon en papillote", 26.0, MenuConstants.CATEGORY_FOOD, 107),
        MenuItem("Quiche Lorraine", 15.0, MenuConstants.CATEGORY_FOOD, 108)
    )

    /**
     * Highly optimized higher-order process to sort and filter elements.
     */
    fun processMenu(
        filterCategory: String?,
        sortOption: String?,
        searchQuery: String?
    ): List<MenuItem> {
        var processedList = rawMenu

        // 1. Apply Filtering
        if (!filterCategory.isNullOrEmpty() && filterCategory != "All") {
            processedList = processedList.filter { it.category.equals(filterCategory, ignoreCase = true) }
        }

        // 2. Apply Searching
        if (!searchQuery.isNullOrEmpty()) {
            processedList = processedList.filter { it.title.contains(searchQuery, ignoreCase = true) }
        }

        // 3. Apply Sorting
        processedList = when (sortOption) {
            MenuConstants.SORT_ALPHA -> processedList.sortedBy { it.title }
            MenuConstants.SORT_PRICE_ASC -> processedList.sortedBy { it.price }
            MenuConstants.SORT_PRICE_DESC -> processedList.sortedByDescending { it.price }
            else -> processedList
        }

        return processedList
    }
}
