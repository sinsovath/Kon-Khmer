package com.example.model

enum class FlavorCategory(val label: String) {
  ALL("All Flavors"),
  SUNDAES("Sundaes"),
  SHAKES("Shakes"),
  PINTS("Pints"),
  VEGAN("Vegan"),
}

enum class MenuFilterCategory(val label: String) {
  ALL("All"),
  DAIRY_FREE("Dairy-Free"),
  CLASSIC("Classic"),
  SEASONAL("Seasonal"),
  SIGNATURES("Signatures"),
}

enum class ScoopSize(val label: String, val subtitle: String, val priceDelta: Double) {
  SMALL("Small", "1 Scoop", -2.00),
  REGULAR("Regular", "2 Scoops", 0.0),
  LARGE("Large", "3 Scoops / Pint", 2.00),
}

data class ToppingOption(
  val id: String,
  val name: String,
  val price: Double,
)

data class IngredientItem(
  val name: String,
  val iconKey: String,
)

data class FlavorProduct(
  val id: String,
  val name: String,
  val subtitle: String,
  val description: String,
  val basePrice: Double,
  val imageUrl: String,
  val category: FlavorCategory,
  val menuCollections: Set<MenuFilterCategory> = setOf(MenuFilterCategory.CLASSIC),
  val badge: String? = null,
  val calories: Int = 420,
  val aromaNote: String = "Crispy Pop & Velvety Swirl",
  val isGlutenFree: Boolean = true,
  val isVegan: Boolean = false,
  val pairingNote: String = "Tastes incredible paired with our toasted waffle cone dip!",
  val ingredients: List<IngredientItem> = defaultIngredients,
)

val defaultIngredients = listOf(
  IngredientItem("Fresh Milk", "milk"),
  IngredientItem("Pure Cream", "cream"),
  IngredientItem("Bubblegum", "flavor"),
  IngredientItem("Cane Sugar", "sugar"),
  IngredientItem("Candy Pops", "pops"),
)

data class CartItem(
  val id: String,
  val product: FlavorProduct,
  val size: ScoopSize,
  val toppings: List<ToppingOption>,
  val quantity: Int,
) {
  val unitPrice: Double
    get() = (product.basePrice + size.priceDelta).coerceAtLeast(3.50) + toppings.sumOf { it.price }

  val totalPrice: Double
    get() = unitPrice * quantity
}

data class UpsellItem(
  val id: String,
  val name: String,
  val badge: String,
  val price: Double,
  val imageUrl: String,
)

enum class FulfillmentMode {
  DELIVERY,
  PICKUP,
}

enum class ParlorFilter(val label: String) {
  ALL("All Parlors"),
  OPEN_NOW("Open Now"),
  DRIVE_THRU("Drive-Thru"),
  DINE_IN("Dine-in Parlor"),
  PINT_PICKUP("Pint Pick-Up"),
}

data class ParlorLocation(
  val id: String,
  val name: String,
  val shortPinLabel: String,
  val address: String,
  val distanceLabel: String,
  val rating: String,
  val reviewsLabel: String,
  val openUntil: String,
  val isChurningFresh: Boolean,
  val featuredTag: String,
  val featuredTitle: String,
  val featuredSubtitle: String,
  val imageUrl: String?,
  val amenities: List<String>,
  val filterTags: Set<ParlorFilter>,
  val pinXFraction: Float,
  val pinYFraction: Float,
)

data class RewardItem(
  val id: String,
  val title: String,
  val subtitle: String,
  val pointsCost: Int,
  val imageUrl: String,
  val isVipExclusive: Boolean = false,
)

data class ClubBadge(
  val id: String,
  val title: String,
  val subtitle: String,
  val statusText: String,
  val progressFraction: Float? = null,
  val iconKey: String,
)

data class OrderStep(
  val title: String,
  val subtitle: String,
  val timeLabel: String,
  val isCompleted: Boolean,
  val isActive: Boolean,
)

data class ActiveOrder(
  val orderNumber: String,
  val etaRange: String,
  val statusBadge: String,
  val courierName: String,
  val courierVehicle: String,
  val courierRating: String,
  val courierDropsLabel: String,
  val courierDistanceLabel: String,
  val courierAvatarUrl: String,
  val mapImageUrl: String,
  val parlorPinLabel: String,
  val destinationShortLabel: String,
  val steps: List<OrderStep>,
  val items: List<CartItem>,
  val totalPaid: Double,
  val paymentMethod: String,
  val pointsEarned: Int,
)

data class UserProfile(
  val name: String = "Emma Watson",
  val email: String = "emma.cone@gmail.com",
  val phone: String = "(555) 839-4402",
  val tierName: String = "Tier 2 Gold Scoop",
  val sweetPoints: Int = 385,
  val pendingPoints: Int = 25,
  val referralCode: String = "SWEETEMMA",
  val avatarUrl: String,
  val isSignedIn: Boolean = false,
)

data class OrderHistoryItem(
  val productId: String,
  val name: String,
  val sizeLabel: String,
  val toppingsSummary: String,
  val quantity: Int,
  val totalPrice: Double,
  val imageUrl: String,
)

data class OrderHistoryEntry(
  val id: String,
  val orderNumber: String,
  val orderDate: String,
  val parlorName: String,
  val fulfillmentLabel: String,
  val status: String,
  val items: List<OrderHistoryItem>,
  val totalCost: Double,
  val pointsEarned: Int,
)

