package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.IceScreamData
import com.example.data.UserPreferencesStore
import com.example.model.ActiveOrder
import com.example.model.CartItem
import com.example.model.ClubBadge
import com.example.model.FlavorCategory
import com.example.model.FlavorProduct
import com.example.model.FulfillmentMode
import com.example.model.ParlorFilter
import com.example.model.ParlorLocation
import com.example.model.RewardItem
import com.example.model.ScoopSize
import com.example.model.ToppingOption
import com.example.model.UpsellItem
import com.example.model.UserProfile
import java.util.Locale
import kotlin.math.roundToInt
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class IceScreamUiState(
  val profile: UserProfile = IceScreamData.defaultUserProfile,
  val flavors: List<FlavorProduct> = IceScreamData.flavors,
  val selectedCategory: FlavorCategory = FlavorCategory.ALL,
  val searchQuery: String = "",
  val favoriteIds: Set<String> = setOf("bubblegum_pink"),
  val cartItems: List<CartItem> = IceScreamData.initialCartItems,
  val fulfillmentMode: FulfillmentMode = FulfillmentMode.DELIVERY,
  val deliveryAddress: String = "124 Blossom Hill Rd, Apt 4B",
  val deliveryNotes: String = "Gate code: #4492 • Leave at door",
  val promoCodeInput: String = "FIRSTSCOOP",
  val promoApplied: Boolean = true,
  val selectedTipAmount: Double = 2.25,
  val isCustomTipSelected: Boolean = false,
  val paymentMethodLabel: String = "Apple Pay / Mastercard",
  val paymentLastFour: String = "•••• 4242",
  val activeOrder: ActiveOrder = IceScreamData.defaultActiveOrder,
  val parlors: List<ParlorLocation> = IceScreamData.parlors,
  val parlorSearchQuery: String = "",
  val selectedParlorFilter: ParlorFilter = ParlorFilter.ALL,
  val selectedParlorId: String = "central_parlor",
  val highlightedParlorIndex: Int = 0,
  val isParlorMapView: Boolean = true,
  val rewards: List<RewardItem> = IceScreamData.rewards,
  val redeemedRewardIds: Set<String> = emptySet(),
  val badges: List<ClubBadge> = IceScreamData.badges,
  val wheelClaimed: Boolean = false,
  val toastMessage: String? = null,
) {
  val filteredFlavors: List<FlavorProduct>
    get() {
      val byCategory =
        when (selectedCategory) {
          FlavorCategory.ALL -> flavors
          FlavorCategory.VEGAN -> flavors.filter { it.isVegan || it.category == FlavorCategory.VEGAN }
          else -> flavors.filter { it.category == selectedCategory }
        }
      val query = searchQuery.trim().lowercase(Locale.US)
      return if (query.isEmpty()) {
        byCategory
      } else {
        byCategory.filter {
          it.name.lowercase(Locale.US).contains(query) ||
            it.subtitle.lowercase(Locale.US).contains(query) ||
            it.description.lowercase(Locale.US).contains(query)
        }
      }
    }

  val filteredParlors: List<ParlorLocation>
    get() {
      val byFilter = parlors.filter { selectedParlorFilter in it.filterTags }
      val query = parlorSearchQuery.trim().lowercase(Locale.US)
      return if (query.isEmpty()) {
        byFilter
      } else {
        byFilter.filter {
          it.name.lowercase(Locale.US).contains(query) ||
            it.address.lowercase(Locale.US).contains(query)
        }
      }
    }

  val cartItemCount: Int
    get() = cartItems.sumOf { it.quantity }

  val subtotal: Double
    get() = cartItems.sumOf { it.totalPrice }

  val discountAmount: Double
    get() {
      if (!promoApplied) return 0.0
      return when (promoCodeInput.trim().uppercase(Locale.US)) {
        "FIRSTSCOOP" -> ((subtotal * 0.20) * 100.0).roundToInt() / 100.0
        "SWEETEMMA" -> minOf(subtotal, 5.00)
        else -> 0.0
      }
    }

  val deliveryFee: Double
    get() = if (fulfillmentMode == FulfillmentMode.DELIVERY && cartItems.isNotEmpty()) 2.49 else 0.0

  val courierTip: Double
    get() = if (fulfillmentMode == FulfillmentMode.DELIVERY && cartItems.isNotEmpty()) selectedTipAmount else 0.0

  val grandTotal: Double
    get() = (subtotal - discountAmount + deliveryFee + courierTip).coerceAtLeast(0.0)

  val earnedPointsEstimate: Int
    get() = maxOf(15, (grandTotal * 2).roundToInt())
}

class IceScreamViewModel(application: Application) : AndroidViewModel(application) {
  private val prefsStore = UserPreferencesStore(application.applicationContext)

  private val _uiState = MutableStateFlow(IceScreamUiState())
  val uiState: StateFlow<IceScreamUiState> = _uiState.asStateFlow()

  init {
    viewModelScope.launch {
      prefsStore.prefsFlow.collect { stored ->
        _uiState.update { state ->
          state.copy(
            profile =
              state.profile.copy(
                name = stored.userName,
                email = stored.userEmail,
                phone = stored.userPhone,
                sweetPoints = stored.sweetPoints,
                isSignedIn = stored.isSignedIn,
              ),
            favoriteIds = stored.favoriteIds,
            selectedParlorId = stored.selectedParlorId,
            wheelClaimed = stored.wheelClaimed,
          )
        }
      }
    }
  }

  fun findProduct(productId: String): FlavorProduct {
    return _uiState.value.flavors.firstOrNull { it.id == productId }
      ?: _uiState.value.flavors.first()
  }

  fun selectCategory(category: FlavorCategory) {
    _uiState.update { it.copy(selectedCategory = category) }
  }

  fun updateSearchQuery(query: String) {
    _uiState.update { it.copy(searchQuery = query) }
  }

  fun toggleFavorite(productId: String) {
    val updated =
      _uiState.value.favoriteIds.toMutableSet().apply {
        if (contains(productId)) remove(productId) else add(productId)
      }
    _uiState.update { it.copy(favoriteIds = updated) }
    viewModelScope.launch { prefsStore.setFavorites(updated) }
  }

  fun addToCart(
    product: FlavorProduct,
    size: ScoopSize = ScoopSize.REGULAR,
    toppings: List<ToppingOption> = emptyList(),
    quantity: Int = 1,
  ) {
    _uiState.update { state ->
      val matchingIndex =
        state.cartItems.indexOfFirst {
          it.product.id == product.id &&
            it.size == size &&
            it.toppings.map { t -> t.id }.toSet() == toppings.map { t -> t.id }.toSet()
        }
      val updatedCart =
        if (matchingIndex >= 0) {
          state.cartItems.mapIndexed { idx, item ->
            if (idx == matchingIndex) item.copy(quantity = (item.quantity + quantity).coerceAtMost(20))
            else item
          }
        } else {
          val newItem =
            CartItem(
              id = "cart_${System.currentTimeMillis()}_${product.id}",
              product = product,
              size = size,
              toppings = toppings,
              quantity = quantity,
            )
          state.cartItems + newItem
        }
      val unitPriceFormatted = formatPrice((product.basePrice + size.priceDelta).coerceAtLeast(3.50) + toppings.sumOf { it.price })
      state.copy(
        cartItems = updatedCart,
        toastMessage = "${product.name} ($unitPriceFormatted) added to bag!",
      )
    }
  }

  fun addUpsellToCart(upsell: UpsellItem) {
    val upsellProduct =
      FlavorProduct(
        id = upsell.id,
        name = upsell.name,
        subtitle = upsell.badge,
        description = "Freshly paired treat from the Ice Scream parlor.",
        basePrice = upsell.price,
        imageUrl = upsell.imageUrl,
        category = FlavorCategory.SUNDAES,
      )
    _uiState.update { state ->
      val existingIndex = state.cartItems.indexOfFirst { it.product.id == upsell.id }
      val updated =
        if (existingIndex >= 0) {
          state.cartItems.mapIndexed { index, item ->
            if (index == existingIndex) item.copy(quantity = item.quantity + 1) else item
          }
        } else {
          state.cartItems +
            CartItem(
              id = "upsell_${upsell.id}_${System.currentTimeMillis()}",
              product = upsellProduct,
              size = ScoopSize.REGULAR,
              toppings = emptyList(),
              quantity = 1,
            )
        }
      state.copy(
        cartItems = updated,
        toastMessage = "${upsell.name} (+${formatPrice(upsell.price)}) added!",
      )
    }
  }

  fun incrementCartItem(itemId: String) {
    _uiState.update { state ->
      state.copy(
        cartItems =
          state.cartItems.map { item ->
            if (item.id == itemId && item.quantity < 20) item.copy(quantity = item.quantity + 1)
            else item
          }
      )
    }
  }

  fun decrementCartItem(itemId: String) {
    _uiState.update { state ->
      state.copy(
        cartItems =
          state.cartItems.mapNotNull { item ->
            if (item.id != itemId) item
            else if (item.quantity > 1) item.copy(quantity = item.quantity - 1)
            else null
          }
      )
    }
  }

  fun removeCartItem(itemId: String) {
    _uiState.update { state ->
      state.copy(cartItems = state.cartItems.filterNot { it.id == itemId })
    }
  }

  fun clearCart() {
    _uiState.update {
      it.copy(cartItems = emptyList(), toastMessage = "Your Sweet Bag was cleared")
    }
  }

  fun setFulfillmentMode(mode: FulfillmentMode) {
    _uiState.update { it.copy(fulfillmentMode = mode) }
  }

  fun updateDeliveryAddress(address: String, notes: String) {
    _uiState.update {
      it.copy(
        deliveryAddress = address.ifBlank { it.deliveryAddress },
        deliveryNotes = notes.ifBlank { it.deliveryNotes },
        toastMessage = "Delivery location updated!",
      )
    }
  }

  fun updatePromoCode(code: String) {
    _uiState.update { it.copy(promoCodeInput = code, promoApplied = false) }
  }

  fun applyPromoCode() {
    val clean = _uiState.value.promoCodeInput.trim().uppercase(Locale.US)
    if (clean == "FIRSTSCOOP" || clean == "SWEETEMMA") {
      _uiState.update {
        it.copy(
          promoCodeInput = clean,
          promoApplied = true,
          toastMessage = "Promo $clean applied!",
        )
      }
    } else {
      _uiState.update {
        it.copy(
          promoApplied = false,
          toastMessage = "Try FIRSTSCOOP (20% off) or SWEETEMMA ($5 off)",
        )
      }
    }
  }

  fun selectTip(amount: Double, isCustom: Boolean = false) {
    _uiState.update {
      it.copy(selectedTipAmount = amount.coerceAtLeast(0.0), isCustomTipSelected = isCustom)
    }
  }

  fun placeOrder(): ActiveOrder {
    val state = _uiState.value
    val earned = state.earnedPointsEstimate
    val selectedParlor =
      state.parlors.firstOrNull { it.id == state.selectedParlorId } ?: state.parlors.first()
    val newOrderNumber = "Order #IS-${(8925..9980).random()} • In Transit"
    val orderItems =
      if (state.cartItems.isNotEmpty()) state.cartItems else IceScreamData.initialCartItems

    val newOrder =
      state.activeOrder.copy(
        orderNumber = newOrderNumber,
        etaRange = if (state.fulfillmentMode == FulfillmentMode.DELIVERY) "14–18" else "10–15",
        parlorPinLabel = selectedParlor.name.take(12),
        destinationShortLabel = state.deliveryAddress.substringBefore(","),
        items = orderItems,
        totalPaid = if (state.cartItems.isNotEmpty()) state.grandTotal else 16.94,
        paymentMethod = "Apple Pay",
        pointsEarned = earned,
      )

    val updatedPoints = state.profile.sweetPoints + earned
    _uiState.update {
      it.copy(
        activeOrder = newOrder,
        cartItems = emptyList(),
        profile = it.profile.copy(sweetPoints = updatedPoints),
        toastMessage = "Order confirmed! +$earned Sweet Points earned!",
      )
    }
    viewModelScope.launch { prefsStore.setSweetPoints(updatedPoints) }
    return newOrder
  }

  fun completeSignUp(name: String, email: String, phone: String) {
    val bonus = if (_uiState.value.profile.isSignedIn) 0 else 100
    val resolvedName = name.ifBlank {
      email.substringBefore("@").replaceFirstChar { it.uppercase() }.ifBlank { "Emma Watson" }
    }
    _uiState.update { state ->
      state.copy(
        profile =
          state.profile.copy(
            name = resolvedName,
            email = email.ifBlank { state.profile.email },
            phone = phone.ifBlank { state.profile.phone },
            sweetPoints = state.profile.sweetPoints + bonus,
            isSignedIn = true,
          ),
        toastMessage =
          if (bonus > 0) "Welcome to Scoop Club! +100 Bonus Pts added!"
          else "Welcome back, $resolvedName!",
      )
    }
    viewModelScope.launch { prefsStore.saveSignIn(resolvedName, email, phone, bonus) }
  }

  fun spinDailyWheel() {
    if (_uiState.value.wheelClaimed) return
    val newPoints = _uiState.value.profile.sweetPoints + 25
    _uiState.update {
      it.copy(
        wheelClaimed = true,
        profile = it.profile.copy(sweetPoints = newPoints),
        toastMessage = "Woohoo! Won FREE Crushed Cone Topping + 25 Pts!",
      )
    }
    viewModelScope.launch {
      prefsStore.setWheelClaimed(true)
      prefsStore.setSweetPoints(newPoints)
    }
  }

  fun redeemReward(reward: RewardItem) {
    val currentPoints = _uiState.value.profile.sweetPoints
    if (currentPoints < reward.pointsCost) {
      _uiState.update {
        it.copy(toastMessage = "Need ${reward.pointsCost - currentPoints} more Sweet Pts!")
      }
      return
    }
    val updatedPoints = currentPoints - reward.pointsCost
    _uiState.update {
      it.copy(
        profile = it.profile.copy(sweetPoints = updatedPoints),
        redeemedRewardIds = it.redeemedRewardIds + reward.id,
        toastMessage = "Redeemed ${reward.title}! Ready in your Scoop Pass.",
      )
    }
    viewModelScope.launch { prefsStore.setSweetPoints(updatedPoints) }
  }

  fun updateParlorSearch(query: String) {
    _uiState.update { it.copy(parlorSearchQuery = query) }
  }

  fun selectParlorFilter(filter: ParlorFilter) {
    _uiState.update { it.copy(selectedParlorFilter = filter) }
  }

  fun setParlorViewMode(isMapView: Boolean) {
    _uiState.update { it.copy(isParlorMapView = isMapView) }
  }

  fun highlightParlor(index: Int) {
    _uiState.update { it.copy(highlightedParlorIndex = index) }
  }

  fun selectMyParlor(parlor: ParlorLocation) {
    _uiState.update {
      it.copy(
        selectedParlorId = parlor.id,
        toastMessage = "${parlor.name} set as your home parlor!",
      )
    }
    viewModelScope.launch { prefsStore.setSelectedParlor(parlor.id) }
  }

  fun showToast(message: String) {
    _uiState.update { it.copy(toastMessage = message) }
  }

  fun clearToast() {
    _uiState.update { it.copy(toastMessage = null) }
  }
}

fun formatPrice(amount: Double): String {
  return String.format(Locale.US, "$%.2f", amount)
}
