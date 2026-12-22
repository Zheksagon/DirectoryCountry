package com.example.directorycountry

import android.content.Context

object FavoriteManager {
    private const val PREF_NAME = "favorites_prefs"
    private const val KEY_FAVORITE_IDS = "favorite_country_ids"

    fun getFavoriteIds(context: Context): MutableSet<String> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        // getStringSet возвращает неизменяемую коллекцию — обязательно копируем
        return prefs.getStringSet(KEY_FAVORITE_IDS, emptySet())?.toMutableSet() ?: mutableSetOf()
    }

    fun toggleFavorite(context: Context, countryId: String): Boolean {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val ids = getFavoriteIds(context)
        val isNowFavorite = if (ids.contains(countryId)) {
            ids.remove(countryId)
            false
        } else {
            ids.add(countryId)
            true
        }
        prefs.edit().putStringSet(KEY_FAVORITE_IDS, ids).apply()
        return isNowFavorite
    }
}