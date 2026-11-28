package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "ice_scream_prefs")

data class StoredPrefs(
  val isSignedIn: Boolean = false,
  val userName: String = "Emma Watson",
  val userEmail: String = "emma.cone@gmail.com",
  val userPhone: String = "(555) 839-4402",
  val sweetPoints: Int = 385,
  val favoriteIds: Set<String> = setOf("bubblegum_pink"),
  val selectedParlorId: String = "central_parlor",
  val wheelClaimed: Boolean = false,
)

class UserPreferencesStore(private val context: Context) {
  private object Keys {
    val IS_SIGNED_IN = booleanPreferencesKey("is_signed_in")
    val USER_NAME = stringPreferencesKey("user_name")
    val USER_EMAIL = stringPreferencesKey("user_email")
    val USER_PHONE = stringPreferencesKey("user_phone")
    val SWEET_POINTS = intPreferencesKey("sweet_points")
    val FAVORITE_IDS = stringSetPreferencesKey("favorite_ids")
    val SELECTED_PARLOR_ID = stringPreferencesKey("selected_parlor_id")
    val WHEEL_CLAIMED = booleanPreferencesKey("wheel_claimed")
  }

  val prefsFlow: Flow<StoredPrefs> =
    context.dataStore.data.map { prefs ->
      StoredPrefs(
        isSignedIn = prefs[Keys.IS_SIGNED_IN] ?: false,
        userName = prefs[Keys.USER_NAME] ?: "Emma Watson",
        userEmail = prefs[Keys.USER_EMAIL] ?: "emma.cone@gmail.com",
        userPhone = prefs[Keys.USER_PHONE] ?: "(555) 839-4402",
        sweetPoints = prefs[Keys.SWEET_POINTS] ?: 385,
        favoriteIds = prefs[Keys.FAVORITE_IDS] ?: setOf("bubblegum_pink"),
        selectedParlorId = prefs[Keys.SELECTED_PARLOR_ID] ?: "central_parlor",
        wheelClaimed = prefs[Keys.WHEEL_CLAIMED] ?: false,
      )
    }

  suspend fun saveSignIn(name: String, email: String, phone: String, bonusPoints: Int) {
    context.dataStore.edit { prefs ->
      prefs[Keys.IS_SIGNED_IN] = true
      if (name.isNotBlank()) prefs[Keys.USER_NAME] = name
      if (email.isNotBlank()) prefs[Keys.USER_EMAIL] = email
      if (phone.isNotBlank()) prefs[Keys.USER_PHONE] = phone
      val current = prefs[Keys.SWEET_POINTS] ?: 385
      prefs[Keys.SWEET_POINTS] = current + bonusPoints
    }
  }

  suspend fun setFavorites(favorites: Set<String>) {
    context.dataStore.edit { prefs -> prefs[Keys.FAVORITE_IDS] = favorites }
  }

  suspend fun setSweetPoints(points: Int) {
    context.dataStore.edit { prefs -> prefs[Keys.SWEET_POINTS] = points }
  }

  suspend fun setSelectedParlor(parlorId: String) {
    context.dataStore.edit { prefs -> prefs[Keys.SELECTED_PARLOR_ID] = parlorId }
  }

  suspend fun setWheelClaimed(claimed: Boolean) {
    context.dataStore.edit { prefs -> prefs[Keys.WHEEL_CLAIMED] = claimed }
  }
}
