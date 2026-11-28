package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AiRepository
import com.example.data.ChatMessage
import com.example.data.IceScreamData
import com.example.data.PlaceholderAiRepository
import com.example.data.UserPreferencesStore
import com.example.model.ActiveOrder
import com.example.model.CartItem
import com.example.model.ClubBadge
import com.example.model.FlavorCategory
import com.example.model.FlavorProduct
import com.example.model.FulfillmentMode
import com.example.model.MenuFilterCategory
import com.example.model.OrderHistoryEntry
import com.example.model.OrderHistoryItem
import com.example.model.ParlorFilter
import com.example.model.ParlorLocation
import com.example.model.RewardItem
import com.example.model.ScoopSize
import com.example.model.ToppingOption
import com.example.model.UpsellItem
import com.example.model.UserProfile
import java.text.SimpleDateFormat
import java.util.Date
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
  val selectedMenuFilter: MenuFilterCategory = MenuFilterCategory.ALL,
  val searchQuery: String = "",
  val menuSearchQuery: String = "",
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
  val orderHistory: List<OrderHistoryEntry> = IceScreamData.initialOrderHistory,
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
  val chatMessages: List<ChatMessage> = initialConciergeMessages,
  val isChatLoading: Boolean = false,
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

  val menuFilteredFlavors: List<FlavorProduct>
    get() {
      val byFilter =
        when (selectedMenuFilter) {
          MenuFilterCategory.ALL -> flavors
          MenuFilterCategory.DAIRY_FREE ->
            flavors.filter { it.isVegan || MenuFilterCategory.DAIRY_FREE in it.menuCollections }
          else -> flavors.filter { selectedMenuFilter in it.menuCollections }
        }
      val query = menuSearchQuery.trim().lowercase(Locale.US)
      return if (query.isEmpty()) {
        byFilter
      } else {
        byFilter.filter { it.name.lowercase(Locale.US).contains(query) }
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
  private val aiRepository: AiRepository = PlaceholderAiRepository()

  private val _uiState = MutableStateFlow(IceScreamUiState())
  val uiState: StateFlow<IceScreamUiState> = _uiState.asStateFlow()

  private var hasHydratedCart = false
  private var hasCartMutation = false
  private var hasHydratedHistory = false
  private var hasHistoryMutation = false

  init {
    viewModelScope.launch {
      prefsStore.prefsFlow.collect { stored ->
        _uiState.update { state ->
          val resolvedCart =
            if (!hasHydratedCart && !hasCartMutation) {
              hasHydratedCart = true
              stored.persistedCartItems ?: state.cartItems
            } else {
              state.cartItems
            }
          val resolvedHistory =
            if (!hasHydratedHistory && !hasHistoryMutation) {
              hasHydratedHistory = true
              stored.persistedOrderHistory ?: state.orderHistory
            } else {
              state.orderHistory
            }
          val resolvedMode =
            if (!hasCartMutation) stored.fulfillmentMode else state.fulfillmentMode
          val resolvedPromo =
            if (!hasCartMutation) stored.promoCode else state.promoCodeInput
          val resolvedPromoApplied =
            if (!hasCartMutation) stored.promoApplied else state.promoApplied
          val resolvedTip =
            if (!hasCartMutation) stored.tipAmount else state.selectedTipAmount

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
            cartItems = resolvedCart,
            orderHistory = resolvedHistory,
            fulfillmentMode = resolvedMode,
            promoCodeInput = resolvedPromo,
            promoApplied = resolvedPromoApplied,
            selectedTipAmount = resolvedTip,
          )
        }
      }
    }
  }

  private fun persistCart(items: List<CartItem>) {
    hasCartMutation = true
    viewModelScope.launch { prefsStore.saveCartItems(items) }
  }

  private fun persistCheckoutPrefs() {
    hasCartMutation = true
    val state = _uiState.value
    viewModelScope.launch {
      prefsStore.saveCheckoutPrefs(
        fulfillmentMode = state.fulfillmentMode,
        promoCode = state.promoCodeInput,
        promoApplied = state.promoApplied,
        tipAmount = state.selectedTipAmount,
      )
    }
  }

  fun findProduct(productId: String): FlavorProduct {
    return _uiState.value.flavors.firstOrNull { it.id == productId }
      ?: _uiState.value.flavors.first()
  }

  fun selectCategory(category: FlavorCategory) {
    _uiState.update { it.copy(selectedCategory = category) }
  }

  fun selectMenuFilter(filter: MenuFilterCategory) {
    _uiState.update { it.copy(selectedMenuFilter = filter) }
  }

  fun updateSearchQuery(query: String) {
    _uiState.update { it.copy(searchQuery = query) }
  }

  fun updateMenuSearchQuery(query: String) {
    _uiState.update { it.copy(menuSearchQuery = query) }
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
    persistCart(_uiState.value.cartItems)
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
    persistCart(_uiState.value.cartItems)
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
    persistCart(_uiState.value.cartItems)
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
    persistCart(_uiState.value.cartItems)
  }

  fun removeCartItem(itemId: String) {
    _uiState.update { state ->
      state.copy(cartItems = state.cartItems.filterNot { it.id == itemId })
    }
    persistCart(_uiState.value.cartItems)
  }

  fun clearCart() {
    _uiState.update {
      it.copy(cartItems = emptyList(), toastMessage = "Your Sweet Bag was cleared")
    }
    persistCart(emptyList())
  }

  fun setFulfillmentMode(mode: FulfillmentMode) {
    _uiState.update { it.copy(fulfillmentMode = mode) }
    persistCheckoutPrefs()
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
    persistCheckoutPrefs()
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
      persistCheckoutPrefs()
    } else {
      _uiState.update {
        it.copy(
          promoApplied = false,
          toastMessage = "Try FIRSTSCOOP (20% off) or SWEETEMMA ($5 off)",
        )
      }
      persistCheckoutPrefs()
    }
  }

  fun selectTip(amount: Double, isCustom: Boolean = false) {
    _uiState.update {
      it.copy(selectedTipAmount = amount.coerceAtLeast(0.0), isCustomTipSelected = isCustom)
    }
    persistCheckoutPrefs()
  }

  fun placeOrder(): ActiveOrder {
    val state = _uiState.value
    val earned = state.earnedPointsEstimate
    val selectedParlor =
      state.parlors.firstOrNull { it.id == state.selectedParlorId } ?: state.parlors.first()
    val orderTotalPaid = if (state.cartItems.isNotEmpty()) state.grandTotal else 16.94
    val orderNumberShort = "Order #IS-${(8925..9980).random()}"
    val newOrderNumber = "$orderNumberShort • In Transit"
    val orderItems =
      if (state.cartItems.isNotEmpty()) state.cartItems else IceScreamData.initialCartItems

    val newOrder =
      state.activeOrder.copy(
        orderNumber = newOrderNumber,
        etaRange = if (state.fulfillmentMode == FulfillmentMode.DELIVERY) "14–18" else "10–15",
        parlorPinLabel = selectedParlor.name.take(12),
        destinationShortLabel = state.deliveryAddress.substringBefore(","),
        items = orderItems,
        totalPaid = orderTotalPaid,
        paymentMethod = "Apple Pay",
        pointsEarned = earned,
      )

    val formattedDate = SimpleDateFormat("MMM dd, yyyy • h:mm a", Locale.US).format(Date())
    val historyEntry =
      OrderHistoryEntry(
        id = "hist_${System.currentTimeMillis()}",
        orderNumber = orderNumberShort,
        orderDate = formattedDate,
        parlorName = selectedParlor.name,
        fulfillmentLabel =
          if (state.fulfillmentMode == FulfillmentMode.DELIVERY) "Cold-Pod Delivery"
          else "Parlor Pick-Up",
        status =
          if (state.fulfillmentMode == FulfillmentMode.DELIVERY) "In Transit"
          else "Preparing Pick-Up",
        items =
          orderItems.map { item ->
            OrderHistoryItem(
              productId = item.product.id,
              name = item.product.name,
              sizeLabel = "${item.size.label} (${item.size.subtitle})",
              toppingsSummary =
                if (item.toppings.isEmpty()) "No extra toppings"
                else item.toppings.joinToString(", ") { it.name },
              quantity = item.quantity,
              totalPrice = item.totalPrice,
              imageUrl = item.product.imageUrl,
            )
          },
        totalCost = orderTotalPaid,
        pointsEarned = earned,
      )

    val updatedHistory = listOf(historyEntry) + state.orderHistory
    val updatedPoints = state.profile.sweetPoints + earned
    hasHistoryMutation = true
    _uiState.update {
      it.copy(
        activeOrder = newOrder,
        orderHistory = updatedHistory,
        cartItems = emptyList(),
        profile = it.profile.copy(sweetPoints = updatedPoints),
        toastMessage = "Order confirmed! +$earned Sweet Points earned!",
      )
    }
    persistCart(emptyList())
    viewModelScope.launch {
      prefsStore.setSweetPoints(updatedPoints)
      prefsStore.saveOrderHistory(updatedHistory)
    }
    return newOrder
  }

  fun reorderFromHistory(entry: OrderHistoryEntry) {
    val restoredItems =
      entry.items.mapIndexed { idx, historyItem ->
        val product =
          _uiState.value.flavors.firstOrNull { it.id == historyItem.productId }
            ?: FlavorProduct(
              id = historyItem.productId,
              name = historyItem.name,
              subtitle = historyItem.sizeLabel,
              description = "Reordered favorite from Ice Scream.",
              basePrice = (historyItem.totalPrice / historyItem.quantity.coerceAtLeast(1)),
              imageUrl = historyItem.imageUrl,
              category = FlavorCategory.SUNDAES,
            )
        CartItem(
          id = "reorder_${System.currentTimeMillis()}_${idx}_${product.id}",
          product = product,
          size = ScoopSize.REGULAR,
          toppings = emptyList(),
          quantity = historyItem.quantity,
        )
      }
    _uiState.update { state ->
      val updated = state.cartItems + restoredItems
      state.copy(
        cartItems = updated,
        toastMessage = "${entry.orderNumber} added back to your Sweet Bag!",
      )
    }
    persistCart(_uiState.value.cartItems)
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

  fun sendChatMessage(text: String) {
    val clean = text.trim()
    if (clean.isEmpty() || _uiState.value.isChatLoading) return

    val userMsg =
      ChatMessage(
        id = "msg_u_${System.currentTimeMillis()}",
        isUser = true,
        text = clean,
      )
    val historyBeforeReply = _uiState.value.chatMessages + userMsg
    _uiState.update { it.copy(chatMessages = historyBeforeReply, isChatLoading = true) }

    viewModelScope.launch {
      val result = aiRepository.sendMessage(historyBeforeReply, clean)
      val replyText =
        result.getOrElse {
          "[Sample Response] Unable to generate a sample reply right now."
        }
      val botMsg =
        ChatMessage(
          id = "msg_b_${System.currentTimeMillis()}",
          isUser = false,
          text = replyText,
          isPlaceholderSample = true,
        )
      _uiState.update {
        it.copy(chatMessages = it.chatMessages + botMsg, isChatLoading = false)
      }
    }
  }

  fun clearChat() {
    _uiState.update { it.copy(chatMessages = initialConciergeMessages, isChatLoading = false) }
  }

  fun showToast(message: String) {
    _uiState.update { it.copy(toastMessage = message) }
  }

  fun clearToast() {
    _uiState.update { it.copy(toastMessage = null) }
  }
}

private val initialConciergeMessages =
  listOf(
    ChatMessage(
      id = "msg_welcome",
      isUser = false,
      text =
        "[Sample Response] Hi! I'm your Ice Scream Scoop Concierge. Ask me about dairy-free flavors, pairings, or open parlors nearby!",
      isPlaceholderSample = true,
    )
  )

fun formatPrice(amount: Double): String {
  return String.format(Locale.US, "$%.2f", amount)
}
