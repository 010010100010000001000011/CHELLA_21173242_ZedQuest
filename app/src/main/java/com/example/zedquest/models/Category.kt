package com.example.zedquest.models

import com.example.zedquest.R

enum class Category(val displayName: String, val imageResId: Int) {
    GEOGRAPHY("Geography & Landmarks", R.drawable.cat_geography),
    HISTORY("History", R.drawable.cat_history),
    CULTURE("Culture & Traditions", R.drawable.cat_culture),
    POLITICS("Politics & Government", R.drawable.cat_politics),
    ECONOMY("Economy & Industry", R.drawable.cat_economy),
    WILDLIFE("Wildlife & Environment", R.drawable.cat_wildlife),
    SPORTS("Sports & Recreation", R.drawable.cat_sports),
    AGRICULTURE("Agriculture", R.drawable.cat_agriculture),
    FOOD("Food & Cuisine", R.drawable.cat_food),
    EDUCATION("Education & Society", R.drawable.cat_education)
}
