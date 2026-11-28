package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.CartItem
import com.example.model.FlavorCategory
import com.example.model.FlavorProduct
import com.example.model.FulfillmentMode
import com.example.model.OrderHistoryEntry
import com.example.model.OrderHistoryItem
import com.example.model.ScoopSize
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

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
  val persistedCartItems: List<CartItem>? = null,
  val persistedOrderHistory: List<OrderHistoryEntry>? = null,
  val fulfillmentMode: FulfillmentMode = FulfillmentMode.DELIVERY,
  val promoCode: String = "FIRSTSCOOP",
  val promoApplied: Boolean = true,
  val tipAmount: Double = 2.25,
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
    val CART_ITEMS_JSON = stringPreferencesKey("cart_items_json")
    val ORDER_HISTORY_JSON = stringPreferencesKey("order_history_json")
    val FULFILLMENT_MODE = stringPreferencesKey("fulfillment_mode")
    val PROMO_CODE = stringPreferencesKey("promo_code")
    val PROMO_APPLIED = booleanPreferencesKey("promo_applied")
    val TIP_AMOUNT = doublePreferencesKey("tip_amount")
  }

  val prefsFlow: Flow<StoredPrefs> =
    context.dataStore.data.map { prefs ->
      val modeName = prefs[Keys.FULFILLMENT_MODE]
      val mode =
        FulfillmentMode.entries.firstOrNull { it.name == modeName } ?: FulfillmentMode.DELIVERY
      StoredPrefs(
        isSignedIn = prefs[Keys.IS_SIGNED_IN] ?: false,
        userName = prefs[Keys.USER_NAME] ?: "Emma Watson",
        userEmail = prefs[Keys.USER_EMAIL] ?: "emma.cone@gmail.com",
        userPhone = prefs[Keys.USER_PHONE] ?: "(555) 839-4402",
        sweetPoints = prefs[Keys.SWEET_POINTS] ?: 385,
        favoriteIds = prefs[Keys.FAVORITE_IDS] ?: setOf("bubblegum_pink"),
        selectedParlorId = prefs[Keys.SELECTED_PARLOR_ID] ?: "central_parlor",
        wheelClaimed = prefs[Keys.WHEEL_CLAIMED] ?: false,
        persistedCartItems = prefs[Keys.CART_ITEMS_JSON]?.let(::decodeCartItems),
        persistedOrderHistory = prefs[Keys.ORDER_HISTORY_JSON]?.let(::decodeOrderHistory),
        fulfillmentMode = mode,
        promoCode = prefs[Keys.PROMO_CODE] ?: "FIRSTSCOOP",
        promoApplied = prefs[Keys.PROMO_APPLIED] ?: true,
        tipAmount = prefs[Keys.TIP_AMOUNT] ?: 2.25,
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

  suspend fun saveCartItems(items: List<CartItem>) {
    val encoded = encodeCartItems(items)
    context.dataStore.edit { prefs -> prefs[Keys.CART_ITEMS_JSON] = encoded }
  }

  suspend fun saveOrderHistory(history: List<OrderHistoryEntry>) {
    val encoded = encodeOrderHistory(history)
    context.dataStore.edit { prefs -> prefs[Keys.ORDER_HISTORY_JSON] = encoded }
  }

  suspend fun saveCheckoutPrefs(
    fulfillmentMode: FulfillmentMode,
    promoCode: String,
    promoApplied: Boolean,
    tipAmount: Double,
  ) {
    context.dataStore.edit { prefs ->
      prefs[Keys.FULFILLMENT_MODE] = fulfillmentMode.name
      prefs[Keys.PROMO_CODE] = promoCode
      prefs[Keys.PROMO_APPLIED] = promoApplied
      prefs[Keys.TIP_AMOUNT] = tipAmount
    }
  }

  private fun encodeCartItems(items: List<CartItem>): String {
    val array = JSONArray()
    items.forEach { item ->
      val toppingsArray = JSONArray()
      item.toppings.forEach { topping -> toppingsArray.put(topping.id) }
      val obj =
        JSONObject()
          .put("id", item.id)
          .put("productId", item.product.id)
          .put("name", item.product.name)
          .put("subtitle", item.product.subtitle)
          .put("basePrice", item.product.basePrice)
          .put("imageUrl", item.product.imageUrl)
          .put("category", item.product.category.name)
          .put("size", item.size.name)
          .put("toppings", toppingsArray)
          .put("quantity", item.quantity)
      array.put(obj)
    }
    return array.toString()
  }

  private fun decodeCartItems(json: String): List<CartItem> {
    return try {
      val array = JSONArray(json)
      buildList {
        for (i in 0 until array.length()) {
          val obj = array.getJSONObject(i)
          val productId = obj.getString("productId")
          val product =
            IceScreamData.flavors.firstOrNull { it.id == productId }
              ?: IceScreamData.upsells.firstOrNull { it.id == productId }?.let { upsell ->
                FlavorProduct(
                  id = upsell.id,
                  name = upsell.name,
                  subtitle = upsell.badge,
                  description = "Freshly paired treat from the Ice Scream parlor.",
                  basePrice = upsell.price,
                  imageUrl = upsell.imageUrl,
                  category = FlavorCategory.SUNDAES,
                )
              }
              ?: FlavorProduct(
                id = productId,
                name = obj.optString("name", "Artisanal Scoop"),
                subtitle = obj.optString("subtitle", "Ice Scream Parlor"),
                description = "Small-batch artisanal ice cream.",
                basePrice = obj.optDouble("basePrice", 6.50),
                imageUrl = obj.optString("imageUrl", IceScreamImages.DETAIL_BUBBLEGUM_PINK),
                category =
                  FlavorCategory.entries.firstOrNull {
                    it.name == obj.optString("category")
                  } ?: FlavorCategory.SUNDAES,
              )

          val size =
            ScoopSize.entries.firstOrNull { it.name == obj.optString("size") }
              ?: ScoopSize.REGULAR

          val toppingsJson = obj.optJSONArray("toppings") ?: JSONArray()
          val toppingIds = buildSet {
            for (t in 0 until toppingsJson.length()) {
              add(toppingsJson.getString(t))
            }
          }
          val toppings = IceScreamData.toppings.filter { it.id in toppingIds }
          val quantity = obj.optInt("quantity", 1).coerceIn(1, 20)

          add(
            CartItem(
              id = obj.optString("id", "cart_${i}_$productId"),
              product = product,
              size = size,
              toppings = toppings,
              quantity = quantity,
            )
          )
        }
      }
    } catch (_: Exception) {
      IceScreamData.initialCartItems
    }
  }

  private fun encodeOrderHistory(history: List<OrderHistoryEntry>): String {
    val array = JSONArray()
    history.forEach { entry ->
      val itemsArray = JSONArray()
      entry.items.forEach { item ->
        itemsArray.put(
          JSONObject()
            .put("productId", item.productId)
            .put("name", item.name)
            .put("sizeLabel", item.sizeLabel)
            .put("toppingsSummary", item.toppingsSummary)
            .put("quantity", item.quantity)
            .put("totalPrice", item.totalPrice)
            .put("imageUrl", item.imageUrl)
        )
      }
      array.put(
        JSONObject()
          .put("id", entry.id)
          .put("orderNumber", entry.orderNumber)
          .put("orderDate", entry.orderDate)
          .put("parlorName", entry.parlorName)
          .put("fulfillmentLabel", entry.fulfillmentLabel)
          .put("status", entry.status)
          .put("items", itemsArray)
          .put("totalCost", entry.totalCost)
          .put("pointsEarned", entry.pointsEarned)
      )
    }
    return array.toString()
  }

  private fun decodeOrderHistory(json: String): List<OrderHistoryEntry> {
    return try {
      val array = JSONArray(json)
      buildList {
        for (i in 0 until array.length()) {
          val obj = array.getJSONObject(i)
          val itemsArray = obj.optJSONArray("items") ?: JSONArray()
          val parsedItems = buildList {
            for (j in 0 until itemsArray.length()) {
              val itemObj = itemsArray.getJSONObject(j)
              add(
                OrderHistoryItem(
                  productId = itemObj.optString("productId", "bubblegum_pink"),
                  name = itemObj.optString("name", "Artisanal Scoop"),
                  sizeLabel = itemObj.optString("sizeLabel", "Regular"),
                  toppingsSummary = itemObj.optString("toppingsSummary", ""),
                  quantity = itemObj.optInt("quantity", 1),
                  totalPrice = itemObj.optDouble("totalPrice", 6.50),
                  imageUrl = itemObj.optString("imageUrl", IceScreamImages.DETAIL_BUBBLEGUM_PINK),
                )
              )
            }
          }
          add(
            OrderHistoryEntry(
              id = obj.optString("id", "hist_$i"),
              orderNumber = obj.optString("orderNumber", "Order #IS-8900"),
              orderDate = obj.optString("orderDate", "Nov 28, 2026"),
              parlorName = obj.optString("parlorName", "Central Parlor & Creamery"),
              fulfillmentLabel = obj.optString("fulfillmentLabel", "Cold-Pod Delivery"),
              status = obj.optString("status", "Delivered"),
              items = parsedItems,
              totalCost = obj.optDouble("totalCost", 0.0),
              pointsEarned = obj.optInt("pointsEarned", 15),
            )
          )
        }
      }
    } catch (_: Exception) {
      IceScreamData.initialOrderHistory
    }
  }
}
