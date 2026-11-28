package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Icecream
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.components.FloatingSweetToast
import com.example.ui.components.IceScreamBottomNavBar
import com.example.ui.components.IceScreamImage
import com.example.ui.components.IceScreamTopHeader
import com.example.ui.components.MainTab
import com.example.ui.screens.CartCheckoutScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LiveOrderTrackerScreen
import com.example.ui.screens.MenuScreen
import com.example.ui.screens.OrderHistoryScreen
import com.example.ui.screens.ProductDetailScreen
import com.example.ui.screens.RewardsScreen
import com.example.ui.screens.ScoopConciergeScreen
import com.example.ui.screens.SignUpScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.StoreLocatorScreen
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.iceScreamColors
import com.example.viewmodel.IceScreamUiState
import com.example.viewmodel.IceScreamViewModel
import com.example.viewmodel.formatPrice
import kotlinx.coroutines.delay

object IceScreamRoutes {
  const val SPLASH = "splash"
  const val SIGNUP = "signup"
  const val HOME = "home"
  const val MENU = "menu"
  const val PARLORS = "parlors"
  const val CART = "cart"
  const val REWARDS = "rewards"
  const val TRACKER = "tracker"
  const val ORDER_HISTORY = "order_history"
  const val CONCIERGE = "scoop_concierge"
  const val DETAIL_PATTERN = "detail/{productId}"

  fun detail(productId: String): String = "detail/$productId"
}

@Composable
fun IceScreamApp(viewModel: IceScreamViewModel = viewModel()) {
  val navController = rememberNavController()
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val backStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = backStackEntry?.destination?.route
  val clipboardManager = LocalClipboardManager.current

  var showNotificationsDialog by remember { mutableStateOf(false) }
  var showProfileDialog by remember { mutableStateOf(false) }

  LaunchedEffect(uiState.toastMessage) {
    if (uiState.toastMessage != null) {
      delay(2400L)
      viewModel.clearToast()
    }
  }

  val mainTabRoutes = remember {
    setOf(
      IceScreamRoutes.HOME,
      IceScreamRoutes.MENU,
      IceScreamRoutes.PARLORS,
      IceScreamRoutes.CART,
      IceScreamRoutes.REWARDS,
      IceScreamRoutes.TRACKER,
      IceScreamRoutes.ORDER_HISTORY,
    )
  }
  val isMainTab = currentRoute in mainTabRoutes

  val headerSubtitle =
    when (currentRoute) {
      IceScreamRoutes.HOME -> "Handcrafted Daily"
      IceScreamRoutes.MENU -> "Artisanal Menu"
      IceScreamRoutes.PARLORS -> "Local Parlors"
      IceScreamRoutes.CART -> "My Sweet Bag"
      IceScreamRoutes.REWARDS -> "Scoop Club"
      IceScreamRoutes.TRACKER -> "Live Tracker"
      IceScreamRoutes.ORDER_HISTORY -> "Order History"
      else -> "Handcrafted Daily"
    }

  val navigateToTab: (String) -> Unit = { route ->
    navController.navigate(route) {
      popUpTo(IceScreamRoutes.HOME) { saveState = true }
      launchSingleTop = true
      restoreState = true
    }
  }

  val showCartFab =
    isMainTab && currentRoute != IceScreamRoutes.CART && uiState.cartItemCount > 0

  var popFab by remember { mutableStateOf(false) }
  LaunchedEffect(uiState.cartItemCount) {
    if (uiState.cartItemCount > 0) {
      popFab = true
      delay(220L)
      popFab = false
    }
  }
  val fabScale by
    animateFloatAsState(
      targetValue = if (popFab) 1.08f else 1.0f,
      animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
      label = "cart_fab_scale",
    )

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    containerColor = MaterialTheme.colorScheme.surface,
    contentWindowInsets = WindowInsets(0),
    topBar = {
      if (isMainTab) {
        IceScreamTopHeader(
          subtitle = headerSubtitle,
          avatarUrl = uiState.profile.avatarUrl,
          cartCount = uiState.cartItemCount,
          showAnimatedDrips = currentRoute == IceScreamRoutes.HOME,
          onLogoClick = { navigateToTab(IceScreamRoutes.HOME) },
          onCartClick = { navigateToTab(IceScreamRoutes.CART) },
          onNotificationsClick = { showNotificationsDialog = true },
          onProfileClick = { showProfileDialog = true },
        )
      }
    },
    bottomBar = {
      if (isMainTab) {
        IceScreamBottomNavBar(
          currentRoute = currentRoute,
          cartItemCount = uiState.cartItemCount,
          onSelectTab = { tab: MainTab -> navigateToTab(tab.route) },
        )
      }
    },
    floatingActionButton = {
      AnimatedVisibility(
        visible = showCartFab,
        enter = fadeIn() + scaleIn(initialScale = 0.85f),
        exit = fadeOut() + scaleOut(targetScale = 0.85f),
      ) {
        val itemWord = if (uiState.cartItemCount == 1) "item" else "items"
        ExtendedFloatingActionButton(
          onClick = { navigateToTab(IceScreamRoutes.CART) },
          shape = CircleShape,
          containerColor = PrimaryContainer,
          contentColor = Color.White,
          elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 8.dp),
          modifier = Modifier.scale(fabScale).testTag("cart_summary_fab"),
          icon = {
            BadgedBox(
              badge = {
                Badge(
                  containerColor = Color.White,
                  contentColor = MaterialTheme.colorScheme.primary,
                ) {
                  Text(
                    text = uiState.cartItemCount.toString(),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                  )
                }
              }
            ) {
              Icon(
                imageVector = Icons.Filled.ShoppingBag,
                contentDescription = "Shopping cart total items",
              )
            }
          },
          text = {
            Text(
              text = "${uiState.cartItemCount} $itemWord • ${formatPrice(uiState.subtotal)}",
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.ExtraBold,
            )
          },
        )
      }
    },
  ) { innerPadding ->
    Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
      NavHost(
        navController = navController,
        startDestination = IceScreamRoutes.SPLASH,
        modifier = Modifier.fillMaxSize(),
      ) {
        composable(IceScreamRoutes.SPLASH) {
          SplashScreen(
            onGetScooping = {
              navController.navigate(IceScreamRoutes.HOME) {
                popUpTo(IceScreamRoutes.SPLASH) { inclusive = true }
              }
            },
            onSignInClick = { navController.navigate(IceScreamRoutes.SIGNUP) },
            onParlorClick = {
              navController.navigate(IceScreamRoutes.PARLORS) {
                popUpTo(IceScreamRoutes.SPLASH) { inclusive = true }
              }
            },
          )
        }

        composable(IceScreamRoutes.SIGNUP) {
          SignUpScreen(
            onCompleteAuth = { name, email, phone ->
              viewModel.completeSignUp(name = name, email = email, phone = phone)
              navController.navigate(IceScreamRoutes.HOME) {
                popUpTo(IceScreamRoutes.SPLASH) { inclusive = true }
              }
            },
            onSkipToMenu = {
              navController.navigate(IceScreamRoutes.HOME) {
                popUpTo(IceScreamRoutes.SPLASH) { inclusive = true }
              }
            },
            onBackClick = {
              if (!navController.popBackStack()) {
                navController.navigate(IceScreamRoutes.HOME)
              }
            },
          )
        }

        composable(IceScreamRoutes.HOME) {
          HomeScreen(
            uiState = uiState,
            onSearchQueryChange = viewModel::updateSearchQuery,
            onSelectCategory = viewModel::selectCategory,
            onProductClick = { product ->
              navController.navigate(IceScreamRoutes.detail(product.id))
            },
            onToggleFavorite = viewModel::toggleFavorite,
            onQuickAddToCart = { product -> viewModel.addToCart(product) },
            onOrderSpotlightClick = {
              val spotlight = viewModel.findProduct("bubblegum_pink")
              navController.navigate(IceScreamRoutes.detail(spotlight.id))
            },
            onPromoBannerClick = { navigateToTab(IceScreamRoutes.REWARDS) },
            onTrackActiveOrderClick = { navigateToTab(IceScreamRoutes.TRACKER) },
            onOpenFullMenu = { navController.navigate(IceScreamRoutes.MENU) },
          )
        }

        composable(IceScreamRoutes.MENU) {
          MenuScreen(
            flavors = uiState.menuFilteredFlavors,
            favoriteIds = uiState.favoriteIds,
            selectedCategory = uiState.selectedMenuFilter,
            searchQuery = uiState.menuSearchQuery,
            onSearchQueryChange = viewModel::updateMenuSearchQuery,
            onSelectCategory = viewModel::selectMenuFilter,
            onProductClick = { product ->
              navController.navigate(IceScreamRoutes.detail(product.id))
            },
            onToggleFavorite = viewModel::toggleFavorite,
            onAddToCart = { product -> viewModel.addToCart(product) },
            onBackClick = {
              if (!navController.popBackStack()) {
                navigateToTab(IceScreamRoutes.HOME)
              }
            },
          )
        }

        composable(
          route = IceScreamRoutes.DETAIL_PATTERN,
          arguments = listOf(navArgument("productId") { type = NavType.StringType }),
        ) { entry ->
          val productId = entry.arguments?.getString("productId") ?: "bubblegum_pink"
          val product = viewModel.findProduct(productId)
          ProductDetailScreen(
            product = product,
            isFavorite = product.id in uiState.favoriteIds,
            onBackClick = { navController.popBackStack() },
            onToggleFavorite = { viewModel.toggleFavorite(product.id) },
            onAddToCart = { size, toppings, quantity ->
              viewModel.addToCart(
                product = product,
                size = size,
                toppings = toppings,
                quantity = quantity,
              )
            },
            onGoToCart = { navigateToTab(IceScreamRoutes.CART) },
          )
        }

        composable(IceScreamRoutes.PARLORS) {
          StoreLocatorScreen(
            uiState = uiState,
            onSearchQueryChange = viewModel::updateParlorSearch,
            onSelectFilter = viewModel::selectParlorFilter,
            onToggleViewMode = viewModel::setParlorViewMode,
            onHighlightParlor = viewModel::highlightParlor,
            onSelectMyParlor = viewModel::selectMyParlor,
            onOrderFromParlor = { parlor ->
              viewModel.selectMyParlor(parlor)
              navController.navigate(IceScreamRoutes.MENU)
            },
            onShowToast = viewModel::showToast,
          )
        }

        composable(IceScreamRoutes.CART) {
          CartCheckoutScreen(
            uiState = uiState,
            onSetFulfillmentMode = viewModel::setFulfillmentMode,
            onUpdateAddress = viewModel::updateDeliveryAddress,
            onIncrementItem = viewModel::incrementCartItem,
            onDecrementItem = viewModel::decrementCartItem,
            onRemoveItem = viewModel::removeCartItem,
            onClearBag = viewModel::clearCart,
            onAddUpsell = viewModel::addUpsellToCart,
            onPromoChange = viewModel::updatePromoCode,
            onApplyPromo = viewModel::applyPromoCode,
            onSelectTip = viewModel::selectTip,
            onPlaceOrder = {
              viewModel.placeOrder()
              navigateToTab(IceScreamRoutes.TRACKER)
            },
            onOpenRewards = { navigateToTab(IceScreamRoutes.REWARDS) },
            onExploreFlavors = { navController.navigate(IceScreamRoutes.MENU) },
            onOpenOrderHistory = { navController.navigate(IceScreamRoutes.ORDER_HISTORY) },
          )
        }

        composable(IceScreamRoutes.REWARDS) {
          RewardsScreen(
            uiState = uiState,
            onSpinWheel = viewModel::spinDailyWheel,
            onRedeemReward = viewModel::redeemReward,
            onShowToast = viewModel::showToast,
          )
        }

        composable(IceScreamRoutes.TRACKER) {
          LiveOrderTrackerScreen(
            order = uiState.activeOrder,
            onShareLink = {
              clipboardManager.setText(
                AnnotatedString("https://icescream.app/track/${uiState.activeOrder.orderNumber}")
              )
              viewModel.showToast("Live tracking link copied!")
            },
            onOpenRewards = { navigateToTab(IceScreamRoutes.REWARDS) },
            onShowToast = viewModel::showToast,
            onViewOrderHistory = { navController.navigate(IceScreamRoutes.ORDER_HISTORY) },
          )
        }

        composable(IceScreamRoutes.ORDER_HISTORY) {
          OrderHistoryScreen(
            orders = uiState.orderHistory,
            onReorderClick = { entry ->
              viewModel.reorderFromHistory(entry)
              navigateToTab(IceScreamRoutes.CART)
            },
            onBrowseMenuClick = { navController.navigate(IceScreamRoutes.MENU) },
            onBackClick = {
              if (!navController.popBackStack()) {
                navigateToTab(IceScreamRoutes.HOME)
              }
            },
          )
        }

        composable(IceScreamRoutes.CONCIERGE) {
          ScoopConciergeScreen(
            messages = uiState.chatMessages,
            isLoading = uiState.isChatLoading,
            onSendMessage = viewModel::sendChatMessage,
            onClearChat = viewModel::clearChat,
            onBackClick = {
              if (!navController.popBackStack()) {
                navigateToTab(IceScreamRoutes.HOME)
              }
            },
          )
        }
      }

      FloatingSweetToast(
        message = uiState.toastMessage,
        onDismiss = viewModel::clearToast,
        modifier =
          Modifier.align(Alignment.BottomCenter)
            .padding(
              start = 20.dp,
              end = 20.dp,
              bottom = if (showCartFab) 84.dp else 14.dp,
            ),
      )
    }
  }

  if (showNotificationsDialog) {
    NotificationsDialog(
      uiState = uiState,
      onDismiss = { showNotificationsDialog = false },
      onTrackOrder = {
        showNotificationsDialog = false
        navigateToTab(IceScreamRoutes.TRACKER)
      },
      onOpenParlors = {
        showNotificationsDialog = false
        navigateToTab(IceScreamRoutes.PARLORS)
      },
      onOpenRewards = {
        showNotificationsDialog = false
        navigateToTab(IceScreamRoutes.REWARDS)
      },
    )
  }

  if (showProfileDialog) {
    ProfileDialog(
      uiState = uiState,
      onDismiss = { showProfileDialog = false },
      onOpenRewards = {
        showProfileDialog = false
        navigateToTab(IceScreamRoutes.REWARDS)
      },
      onOpenOrderHistory = {
        showProfileDialog = false
        navController.navigate(IceScreamRoutes.ORDER_HISTORY)
      },
      onOpenConcierge = {
        showProfileDialog = false
        navController.navigate(IceScreamRoutes.CONCIERGE)
      },
      onSwitchAccount = {
        showProfileDialog = false
        navController.navigate(IceScreamRoutes.SIGNUP)
      },
    )
  }
}

@Composable
private fun NotificationsDialog(
  uiState: IceScreamUiState,
  onDismiss: () -> Unit,
  onTrackOrder: () -> Unit,
  onOpenParlors: () -> Unit,
  onOpenRewards: () -> Unit,
) {
  val extended = MaterialTheme.iceScreamColors
  AlertDialog(
    onDismissRequest = onDismiss,
    containerColor = MaterialTheme.colorScheme.surface,
    title = {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.NotificationsActive,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
        )
        Text(
          text = "Sweet Alerts",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.ExtraBold,
        )
      }
    },
    text = {
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Surface(
          onClick = onTrackOrder,
          shape = RoundedCornerShape(16.dp),
          color = extended.primaryFixed.copy(alpha = 0.45f),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.LocalShipping,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
            )
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = uiState.activeOrder.orderNumber,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
              )
              Text(
                text = "${uiState.activeOrder.courierName} is arriving in ${uiState.activeOrder.etaRange} mins",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }

        Surface(
          onClick = onOpenParlors,
          shape = RoundedCornerShape(16.dp),
          color = extended.tertiaryFixed.copy(alpha = 0.45f),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Storefront,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.tertiary,
            )
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "Fresh Churn Alert!",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
              )
              Text(
                text = "Salted Caramel Crunch just dropped at Central Parlor.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }

        Surface(
          onClick = onOpenRewards,
          shape = RoundedCornerShape(16.dp),
          color = extended.secondaryFixed.copy(alpha = 0.45f),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.AutoAwesome,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.secondary,
            )
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = if (uiState.wheelClaimed) "Daily Spin Claimed!" else "Daily Churn Wheel Ready",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
              )
              Text(
                text = "You have ${uiState.profile.sweetPoints} Sweet Points in Scoop Club.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      }
    },
    confirmButton = {
      TextButton(onClick = onDismiss) {
        Text("Close", fontWeight = FontWeight.Bold)
      }
    },
  )
}

@Composable
private fun ProfileDialog(
  uiState: IceScreamUiState,
  onDismiss: () -> Unit,
  onOpenRewards: () -> Unit,
  onOpenOrderHistory: () -> Unit,
  onOpenConcierge: () -> Unit,
  onSwitchAccount: () -> Unit,
) {
  val extended = MaterialTheme.iceScreamColors
  val homeParlor =
    uiState.parlors.firstOrNull { it.id == uiState.selectedParlorId } ?: uiState.parlors.first()

  AlertDialog(
    onDismissRequest = onDismiss,
    containerColor = MaterialTheme.colorScheme.surface,
    title = {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        IceScreamImage(
          url = uiState.profile.avatarUrl,
          contentDescription = uiState.profile.name,
          modifier = Modifier.size(48.dp).clip(CircleShape),
        )
        Column {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Text(
              text = uiState.profile.name,
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.ExtraBold,
            )
            Icon(
              imageVector = Icons.Filled.Verified,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(18.dp),
            )
          }
          Text(
            text = "${uiState.profile.tierName} • ${uiState.profile.email}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    },
    text = {
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Surface(
          shape = RoundedCornerShape(16.dp),
          color = extended.surfaceContainerLow,
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.Stars,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(18.dp),
                )
                Text("Sweet Balance", style = MaterialTheme.typography.labelLarge)
              }
              Text(
                text = "${uiState.profile.sweetPoints} Pts",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary,
              )
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.Icecream,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.secondary,
                  modifier = Modifier.size(18.dp),
                )
                Text("Home Parlor", style = MaterialTheme.typography.labelLarge)
              }
              Text(
                text = homeParlor.name.substringBefore("Parlor").trim(),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
              )
            }
          }
        }

        Button(
          onClick = onOpenRewards,
          shape = CircleShape,
          colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer, contentColor = Color.White),
          modifier = Modifier.fillMaxWidth().height(48.dp).testTag("profile_open_rewards_button"),
        ) {
          Icon(imageVector = Icons.Filled.Stars, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text("Open Scoop Club Pass", fontWeight = FontWeight.Bold)
        }

        Button(
          onClick = onOpenOrderHistory,
          shape = CircleShape,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = extended.surfaceContainerHigh,
              contentColor = MaterialTheme.colorScheme.onSurface,
            ),
          modifier = Modifier.fillMaxWidth().height(48.dp).testTag("profile_order_history_button"),
        ) {
          Icon(imageVector = Icons.Filled.History, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text("Order History (${uiState.orderHistory.size})", fontWeight = FontWeight.Bold)
        }

        Button(
          onClick = onOpenConcierge,
          shape = CircleShape,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = extended.secondaryFixed,
              contentColor = extended.onSecondaryFixed,
            ),
          modifier = Modifier.fillMaxWidth().height(48.dp).testTag("profile_concierge_button"),
        ) {
          Icon(imageVector = Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text("Ask Scoop Concierge", fontWeight = FontWeight.Bold)
        }

        TextButton(
          onClick = onSwitchAccount,
          modifier = Modifier.fillMaxWidth().testTag("profile_switch_account_button"),
        ) {
          Text(
            text = if (uiState.profile.isSignedIn) "Switch / Verify Account" else "Sign Up & Claim +100 Bonus Pts",
            fontWeight = FontWeight.Bold,
          )
        }
      }
    },
    confirmButton = {
      TextButton(onClick = onDismiss) {
        Text("Done", fontWeight = FontWeight.Bold)
      }
    },
  )
}
