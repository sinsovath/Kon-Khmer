package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Icecream
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Moped
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.IceScreamData
import com.example.model.CartItem
import com.example.model.FulfillmentMode
import com.example.model.UpsellItem
import com.example.ui.components.IceScreamImage
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.TertiaryContainer
import com.example.ui.theme.iceScreamColors
import com.example.viewmodel.IceScreamUiState
import com.example.viewmodel.formatPrice
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartCheckoutScreen(
  uiState: IceScreamUiState,
  onSetFulfillmentMode: (FulfillmentMode) -> Unit,
  onUpdateAddress: (String, String) -> Unit,
  onIncrementItem: (String) -> Unit,
  onDecrementItem: (String) -> Unit,
  onRemoveItem: (String) -> Unit,
  onClearBag: () -> Unit,
  onAddUpsell: (UpsellItem) -> Unit,
  onPromoChange: (String) -> Unit,
  onApplyPromo: () -> Unit,
  onSelectTip: (Double, Boolean) -> Unit,
  onPlaceOrder: () -> Unit,
  onOpenRewards: () -> Unit,
  onExploreFlavors: () -> Unit,
  onOpenOrderHistory: () -> Unit = {},
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors
  val coroutineScope = rememberCoroutineScope()

  var showAddressDialog by remember { mutableStateOf(false) }
  var showCustomTipDialog by remember { mutableStateOf(false) }
  var showCheckoutModal by remember { mutableStateOf(false) }
  var orderSubmittingStage by remember { mutableStateOf(0) } // 0 idle, 1 churning, 2 confirmed

  LazyColumn(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface),
    contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // Header + Fulfillment Toggle + Address Banner
    item {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Text(
              text = "My Sweet Bag",
              style = MaterialTheme.typography.headlineLarge,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Surface(
              shape = CircleShape,
              color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f),
            ) {
              Text(
                text = "${uiState.cartItemCount} Items",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
              )
            }
          }

          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Surface(
              onClick = onOpenOrderHistory,
              shape = CircleShape,
              color = extended.surfaceContainerLow,
              modifier = Modifier.testTag("cart_order_history_btn"),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.History,
                  contentDescription = "Order history",
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(16.dp),
                )
                Text(
                  text = "History",
                  style = MaterialTheme.typography.labelLarge,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.primary,
                )
              }
            }

            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
              modifier =
                Modifier.clip(CircleShape)
                  .clickable(onClick = onClearBag)
                  .padding(horizontal = 8.dp, vertical = 6.dp)
                  .testTag("cart_clear_btn"),
            ) {
              Icon(
                imageVector = Icons.Filled.DeleteSweep,
                contentDescription = "Clear bag",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp),
              )
              Text(
                text = "Clear",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }

        // Fulfillment Segmented Toggle
        Surface(
          shape = CircleShape,
          color = extended.surfaceContainerHigh,
          shadowElevation = 2.dp,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(modifier = Modifier.fillMaxWidth().padding(4.dp)) {
            FulfillmentTab(
              label = "Delivery",
              eta = "25-35m",
              icon = Icons.Filled.Moped,
              selected = uiState.fulfillmentMode == FulfillmentMode.DELIVERY,
              onClick = { onSetFulfillmentMode(FulfillmentMode.DELIVERY) },
              modifier = Modifier.weight(1f).testTag("tab_delivery"),
            )
            FulfillmentTab(
              label = "Parlor Pickup",
              eta = "15m",
              icon = Icons.Filled.Storefront,
              selected = uiState.fulfillmentMode == FulfillmentMode.PICKUP,
              onClick = { onSetFulfillmentMode(FulfillmentMode.PICKUP) },
              modifier = Modifier.weight(1f).testTag("tab_pickup"),
            )
          }
        }

        // Address & Freshness Card
        Surface(
          shape = RoundedCornerShape(26.dp),
          color = extended.surfaceContainerLowest,
          shadowElevation = 4.dp,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.Top,
            ) {
              Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f),
              ) {
                Box(
                  modifier =
                    Modifier.size(34.dp)
                      .clip(CircleShape)
                      .background(extended.surfaceContainer),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp),
                  )
                }
                Column {
                  Text(
                    text =
                      if (uiState.fulfillmentMode == FulfillmentMode.DELIVERY) "Delivering to"
                      else "Pickup Parlor",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                  Text(
                    text =
                      if (uiState.fulfillmentMode == FulfillmentMode.DELIVERY) uiState.deliveryAddress
                      else "Central Parlor & Creamery",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text =
                      if (uiState.fulfillmentMode == FulfillmentMode.DELIVERY) uiState.deliveryNotes
                      else "742 Evergreen Terrace • Ready in 15 mins",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }

              Surface(
                shape = CircleShape,
                color = extended.surfaceContainerLow,
                modifier =
                  Modifier.clip(CircleShape)
                    .clickable { showAddressDialog = true }
                    .testTag("cart_edit_address_btn"),
              ) {
                Text(
                  text = "Edit",
                  style = MaterialTheme.typography.labelLarge,
                  color = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                )
              }
            }

            Surface(
              shape = RoundedCornerShape(14.dp),
              color = extended.tertiaryFixed.copy(alpha = 0.35f),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.AcUnit,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.tertiary,
                  modifier = Modifier.size(18.dp),
                )
                Text(
                  text = "Chilled & Insulated Packaging Guaranteed",
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.SemiBold,
                  color = MaterialTheme.colorScheme.onTertiaryContainer,
                )
              }
            }
          }
        }
      }
    }

    // Cart Items Header
    item {
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = "Your Confections",
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = "Explore More",
          style = MaterialTheme.typography.labelSmall,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.primary,
          modifier =
            Modifier.clip(CircleShape)
              .clickable(onClick = onExploreFlavors)
              .padding(horizontal = 8.dp, vertical = 4.dp),
        )
      }
    }

    if (uiState.cartItems.isEmpty()) {
      item {
        Surface(
          shape = RoundedCornerShape(28.dp),
          color = extended.surfaceContainerLow,
          modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Icecream,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primaryContainer,
              modifier = Modifier.size(44.dp),
            )
            Text(
              text = "Your Sweet Bag is empty!",
              style = MaterialTheme.typography.headlineMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = "Pick a freshly churned scoop or sundae to get started.",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Button(
              onClick = onExploreFlavors,
              shape = CircleShape,
              colors =
                ButtonDefaults.buttonColors(
                  containerColor = MaterialTheme.colorScheme.primaryContainer,
                  contentColor = Color.White,
                ),
            ) {
              Text("Browse Flavors")
            }
          }
        }
      }
    } else {
      items(uiState.cartItems, key = { it.id }) { item ->
        CartItemCard(
          item = item,
          onIncrement = { onIncrementItem(item.id) },
          onDecrement = { onDecrementItem(item.id) },
          onRemove = { onRemoveItem(item.id) },
          modifier = Modifier.padding(horizontal = 20.dp),
        )
      }
    }

    // Sweet Add-ons Carousel
    item {
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.AutoAwesome,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.secondary,
              modifier = Modifier.size(20.dp),
            )
            Text(
              text = "Pair with your order",
              style = MaterialTheme.typography.headlineMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
          Text(
            text = "Recommended",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }

        Row(
          modifier =
            Modifier.fillMaxWidth()
              .horizontalScroll(rememberScrollState())
              .padding(horizontal = 20.dp),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          IceScreamData.upsells.forEach { upsell ->
            Surface(
              shape = RoundedCornerShape(24.dp),
              color = extended.surfaceContainerLowest,
              shadowElevation = 4.dp,
              modifier = Modifier.width(170.dp),
            ) {
              Column(modifier = Modifier.padding(12.dp)) {
                Box(
                  modifier =
                    Modifier.fillMaxWidth()
                      .height(94.dp)
                      .clip(RoundedCornerShape(16.dp))
                      .background(extended.surfaceContainer)
                ) {
                  IceScreamImage(
                    url = upsell.imageUrl,
                    contentDescription = upsell.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                  )
                  Surface(
                    shape = CircleShape,
                    color = extended.surfaceContainerLowest.copy(alpha = 0.92f),
                    modifier = Modifier.align(Alignment.TopStart).padding(6.dp),
                  ) {
                    Text(
                      text = upsell.badge,
                      style = MaterialTheme.typography.labelSmall,
                      fontSize = 10.sp,
                      fontWeight = FontWeight.Bold,
                      color = MaterialTheme.colorScheme.primary,
                      modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                    )
                  }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                  text = upsell.name,
                  style = MaterialTheme.typography.titleMedium,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                Text(
                  text = "+${formatPrice(upsell.price)}",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                  shape = CircleShape,
                  color = extended.surfaceContainer,
                  modifier =
                    Modifier.fillMaxWidth()
                      .height(38.dp)
                      .clip(CircleShape)
                      .clickable { onAddUpsell(upsell) }
                      .testTag("upsell_add_${upsell.id}"),
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Add,
                      contentDescription = null,
                      tint = MaterialTheme.colorScheme.primary,
                      modifier = Modifier.size(16.dp),
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                      text = "Add",
                      style = MaterialTheme.typography.labelLarge,
                      color = MaterialTheme.colorScheme.primary,
                    )
                  }
                }
              }
            }
          }
        }
      }
    }

    // Promo Code & Loyalty Points Notification
    item {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Surface(
          shape = CircleShape,
          color = extended.surfaceContainerLowest,
          shadowElevation = 4.dp,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Filled.ConfirmationNumber,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            BasicTextField(
              value = uiState.promoCodeInput,
              onValueChange = onPromoChange,
              singleLine = true,
              textStyle =
                MaterialTheme.typography.titleMedium.copy(
                  color = MaterialTheme.colorScheme.onSurface,
                  fontWeight = FontWeight.Bold,
                ),
              modifier = Modifier.weight(1f).testTag("cart_promo_input"),
            )
            Button(
              onClick = onApplyPromo,
              shape = CircleShape,
              colors =
                ButtonDefaults.buttonColors(
                  containerColor =
                    if (uiState.promoApplied) TertiaryContainer
                    else MaterialTheme.colorScheme.primaryContainer,
                  contentColor = Color.White,
                ),
              contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
              modifier = Modifier.height(40.dp).testTag("cart_promo_btn"),
            ) {
              if (uiState.promoApplied) {
                Icon(
                  imageVector = Icons.Filled.Check,
                  contentDescription = null,
                  modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
              }
              Text(
                text = if (uiState.promoApplied) "Applied" else "Apply",
                style = MaterialTheme.typography.labelLarge,
              )
            }
          }
        }

        // Ice Scream Club earn points banner
        Surface(
          shape = RoundedCornerShape(24.dp),
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(24.dp))
              .clickable(onClick = onOpenRewards),
        ) {
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .background(
                  Brush.horizontalGradient(
                    colors =
                      listOf(
                        extended.surfaceContainer,
                        extended.secondaryFixed.copy(alpha = 0.45f),
                      )
                  )
                )
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              Box(
                modifier =
                  Modifier.size(34.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.secondaryContainer),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Filled.Stars,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.onSecondaryContainer,
                  modifier = Modifier.size(18.dp),
                )
              }
              Column {
                Text(
                  text = "Ice Scream Club",
                  style = MaterialTheme.typography.labelLarge,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = "Earn +${uiState.earnedPointsEstimate} Sweet Points with this order!",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSecondaryContainer,
                )
              }
            }
            Icon(
              imageVector = Icons.Filled.ChevronRight,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(20.dp),
            )
          }
        }
      }
    }

    // Payment Breakdown & Courier Tip
    item {
      Surface(
        shape = RoundedCornerShape(28.dp),
        color = extended.surfaceContainerLowest,
        shadowElevation = 4.dp,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(18.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Text(
            text = "Payment Breakdown",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )

          BreakdownRow(
            label = "Subtotal (${uiState.cartItemCount} Confections)",
            value = formatPrice(uiState.subtotal),
          )
          if (uiState.discountAmount > 0.0) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.Sell,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.tertiary,
                  modifier = Modifier.size(16.dp),
                )
                Text(
                  text = "Promo (${uiState.promoCodeInput})",
                  style = MaterialTheme.typography.bodyMedium,
                  fontWeight = FontWeight.SemiBold,
                  color = MaterialTheme.colorScheme.tertiary,
                )
              }
              Text(
                text = "-${formatPrice(uiState.discountAmount)}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.tertiary,
              )
            }
          }
          if (uiState.fulfillmentMode == FulfillmentMode.DELIVERY) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                Text(
                  text = "Cold-Chain Delivery",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Icon(
                  imageVector = Icons.Filled.Info,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.outline,
                  modifier = Modifier.size(14.dp),
                )
              }
              Text(
                text = formatPrice(uiState.deliveryFee),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
              )
            }
          }
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Insulated Chiller Thermal Bag",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Surface(
              shape = CircleShape,
              color = extended.tertiaryFixed.copy(alpha = 0.35f),
            ) {
              Text(
                text = "FREE",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
              )
            }
          }

          // Courier Tip Selector
          if (uiState.fulfillmentMode == FulfillmentMode.DELIVERY) {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = extended.surfaceContainerLow.copy(alpha = 0.5f),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text(
                    text = "Delight your courier ❤",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = "100% goes to driver",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }

                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  listOf(1.50, 2.25, 3.00).forEach { tip ->
                    val selected = !uiState.isCustomTipSelected && uiState.selectedTipAmount == tip
                    TipChip(
                      label = formatPrice(tip),
                      selected = selected,
                      onClick = { onSelectTip(tip, false) },
                      modifier = Modifier.weight(1f),
                    )
                  }
                  TipChip(
                    label = if (uiState.isCustomTipSelected) formatPrice(uiState.selectedTipAmount) else "Custom",
                    selected = uiState.isCustomTipSelected,
                    onClick = { showCustomTipDialog = true },
                    modifier = Modifier.weight(1f),
                  )
                }
              }
            }
          }

          // Final Total
          Row(
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom,
          ) {
            Column {
              Text(
                text = "Total Amount",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = "Taxes included",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            Text(
              text = formatPrice(uiState.grandTotal),
              style = MaterialTheme.typography.displayMedium,
              fontWeight = FontWeight.ExtraBold,
              color = MaterialTheme.colorScheme.primary,
            )
          }
        }
      }
    }

    // Proceed to Checkout Trigger + Reassurance
    item {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Button(
          onClick = {
            if (uiState.cartItems.isNotEmpty()) {
              orderSubmittingStage = 0
              showCheckoutModal = true
            }
          },
          enabled = uiState.cartItems.isNotEmpty(),
          shape = CircleShape,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = MaterialTheme.colorScheme.primaryContainer,
              contentColor = Color.White,
            ),
          elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp),
          contentPadding = PaddingValues(horizontal = 22.dp),
          modifier = Modifier.fillMaxWidth().height(56.dp).testTag("btn_proceed_checkout"),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.ShoppingBag,
                contentDescription = null,
                modifier = Modifier.size(22.dp),
              )
              Text(
                text = "Proceed to Checkout",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
              )
            }
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Text(
                text = formatPrice(uiState.grandTotal),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
              )
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
              )
            }
          }
        }

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.Verified,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.tertiary,
            modifier = Modifier.size(16.dp),
          )
          Text(
            text = "Chilled delivery guarantee: 100% frozen on arrival or free scoop.",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    }
  }

  // Edit Delivery Address Dialog
  if (showAddressDialog) {
    var addrDraft by remember { mutableStateOf(uiState.deliveryAddress) }
    var notesDraft by remember { mutableStateOf(uiState.deliveryNotes) }
    AlertDialog(
      onDismissRequest = { showAddressDialog = false },
      title = { Text("Delivery Details") },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = addrDraft,
            onValueChange = { addrDraft = it },
            label = { Text("Street Address") },
            singleLine = true,
          )
          OutlinedTextField(
            value = notesDraft,
            onValueChange = { notesDraft = it },
            label = { Text("Delivery Instructions") },
            singleLine = true,
          )
        }
      },
      confirmButton = {
        Button(
          onClick = {
            onUpdateAddress(addrDraft, notesDraft)
            showAddressDialog = false
          }
        ) {
          Text("Save")
        }
      },
      dismissButton = {
        TextButton(onClick = { showAddressDialog = false }) { Text("Cancel") }
      },
    )
  }

  // Custom Tip Dialog
  if (showCustomTipDialog) {
    var tipText by remember { mutableStateOf(String.format("%.2f", uiState.selectedTipAmount)) }
    AlertDialog(
      onDismissRequest = { showCustomTipDialog = false },
      title = { Text("Custom Courier Tip") },
      text = {
        OutlinedTextField(
          value = tipText,
          onValueChange = { tipText = it },
          label = { Text("Tip Amount ($)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
          singleLine = true,
        )
      },
      confirmButton = {
        Button(
          onClick = {
            val parsed = tipText.toDoubleOrNull() ?: uiState.selectedTipAmount
            onSelectTip(parsed, true)
            showCustomTipDialog = false
          }
        ) {
          Text("Apply Tip")
        }
      },
      dismissButton = {
        TextButton(onClick = { showCustomTipDialog = false }) { Text("Cancel") }
      },
    )
  }

  // Checkout Confirmation Modal Bottom Sheet
  if (showCheckoutModal) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
      onDismissRequest = {
        if (orderSubmittingStage == 0) showCheckoutModal = false
      },
      sheetState = sheetState,
      containerColor = extended.surfaceContainerLowest,
      shape = RoundedCornerShape(topStart = 36.dp, topEnd = 36.dp),
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp).padding(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column {
            Text(
              text = "Confirm Your Order",
              style = MaterialTheme.typography.headlineMedium,
              fontWeight = FontWeight.ExtraBold,
            )
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.AcUnit,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(15.dp),
              )
              Text(
                text = "Chilled & Insulated Packaging Active",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onTertiaryContainer,
                fontWeight = FontWeight.Bold,
              )
            }
          }
          Box(
            modifier =
              Modifier.size(36.dp)
                .clip(CircleShape)
                .background(extended.surfaceContainer)
                .clickable {
                  if (orderSubmittingStage == 0) showCheckoutModal = false
                },
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.Close,
              contentDescription = "Close",
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(18.dp),
            )
          }
        }

        // Delivery & ETA Box
        Surface(
          shape = RoundedCornerShape(20.dp),
          color = extended.surfaceContainerLow,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
          ) {
            Row(
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              modifier = Modifier.weight(1f),
            ) {
              Box(
                modifier =
                  Modifier.size(36.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Filled.Moped,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(20.dp),
                )
              }
              Column {
                Text(
                  text =
                    if (uiState.fulfillmentMode == FulfillmentMode.DELIVERY) uiState.deliveryAddress
                    else "Central Parlor & Creamery",
                  style = MaterialTheme.typography.titleMedium,
                )
                Text(
                  text = uiState.deliveryNotes,
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
            Surface(
              shape = CircleShape,
              color = extended.surfaceContainerHighest,
            ) {
              Text(
                text = if (uiState.fulfillmentMode == FulfillmentMode.DELIVERY) "25-35 min" else "15 min",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
              )
            }
          }
        }

        // Payment Method Row
        Surface(
          shape = RoundedCornerShape(20.dp),
          color = extended.surfaceContainerLow,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Row(
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Box(
                modifier =
                  Modifier.size(36.dp)
                    .clip(CircleShape)
                    .background(extended.surfaceContainer),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Filled.CreditCard,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(20.dp),
                )
              }
              Column {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  Text(
                    text = uiState.paymentMethodLabel,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                  )
                  Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = extended.tertiaryFixed.copy(alpha = 0.4f),
                  ) {
                    Text(
                      text = "DEFAULT",
                      style = MaterialTheme.typography.labelSmall,
                      fontSize = 9.sp,
                      fontWeight = FontWeight.ExtraBold,
                      color = MaterialTheme.colorScheme.onTertiaryContainer,
                      modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                    )
                  }
                }
                Text(
                  text = "Ending in ${uiState.paymentLastFour}",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }

        // Recap Box
        Surface(
          shape = RoundedCornerShape(20.dp),
          color = extended.surfaceContainerLow.copy(alpha = 0.55f),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Text(
                text = "BAG ITEMS (${uiState.cartItemCount})",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold,
              )
              Text(
                text = "SUBTOTAL",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold,
              )
            }
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f))

            uiState.cartItems.forEach { item ->
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text(
                  text = "${item.quantity}× ${item.product.name} (${item.size.subtitle})",
                  style = MaterialTheme.typography.bodyMedium,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                  modifier = Modifier.weight(1f).padding(end = 8.dp),
                )
                Text(
                  text = formatPrice(item.totalPrice),
                  style = MaterialTheme.typography.bodyMedium,
                  fontWeight = FontWeight.SemiBold,
                )
              }
            }

            if (uiState.discountAmount > 0.0) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text(
                  text = "Discount (${uiState.promoCodeInput})",
                  style = MaterialTheme.typography.bodyMedium,
                  fontWeight = FontWeight.SemiBold,
                  color = MaterialTheme.colorScheme.tertiary,
                )
                Text(
                  text = "-${formatPrice(uiState.discountAmount)}",
                  style = MaterialTheme.typography.bodyMedium,
                  fontWeight = FontWeight.SemiBold,
                  color = MaterialTheme.colorScheme.tertiary,
                )
              }
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Text(
                text = "Delivery & Courier Tip",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Text(
                text = formatPrice(uiState.deliveryFee + uiState.courierTip),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
              )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "Total Due",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
              )
              Text(
                text = formatPrice(uiState.grandTotal),
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary,
              )
            }
          }
        }

        // Place Order Button
        Button(
          onClick = {
            if (orderSubmittingStage != 0) return@Button
            coroutineScope.launch {
              orderSubmittingStage = 1
              delay(900)
              orderSubmittingStage = 2
              delay(900)
              showCheckoutModal = false
              orderSubmittingStage = 0
              onPlaceOrder()
            }
          },
          shape = CircleShape,
          colors =
            ButtonDefaults.buttonColors(
              containerColor =
                if (orderSubmittingStage == 2) TertiaryContainer
                else MaterialTheme.colorScheme.primary,
              contentColor = Color.White,
            ),
          modifier = Modifier.fillMaxWidth().height(56.dp).testTag("btn_confirm_place_order"),
        ) {
          Icon(
            imageVector = Icons.Filled.Icecream,
            contentDescription = null,
            modifier = Modifier.size(22.dp),
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text =
              when (orderSubmittingStage) {
                1 -> "Churning your order... 🍦"
                2 -> "Order Confirmed! 🎉"
                else -> "Place Order • ${formatPrice(uiState.grandTotal)}"
              },
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
          )
        }

        TextButton(
          onClick = { if (orderSubmittingStage == 0) showCheckoutModal = false },
          modifier = Modifier.fillMaxWidth(),
        ) {
          Text(
            text = "Back to Bag",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    }
  }
}

@Composable
private fun FulfillmentTab(
  label: String,
  eta: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    shape = CircleShape,
    color = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
    shadowElevation = if (selected) 4.dp else 0.dp,
    modifier = modifier.height(44.dp).clip(CircleShape).clickable(onClick = onClick),
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center,
      modifier = Modifier.padding(horizontal = 8.dp),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.size(18.dp),
      )
      Spacer(modifier = Modifier.width(5.dp))
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
      )
      Spacer(modifier = Modifier.width(5.dp))
      Surface(
        shape = CircleShape,
        color = if (selected) Color.White.copy(alpha = 0.22f) else Color.Transparent,
      ) {
        Text(
          text = eta,
          style = MaterialTheme.typography.labelSmall,
          color =
            if (selected) Color.White
            else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
          modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
        )
      }
    }
  }
}

@Composable
private fun CartItemCard(
  item: CartItem,
  onIncrement: () -> Unit,
  onDecrement: () -> Unit,
  onRemove: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors
  Surface(
    shape = RoundedCornerShape(24.dp),
    color = extended.surfaceContainerLowest,
    shadowElevation = 4.dp,
    modifier = modifier.fillMaxWidth(),
  ) {
    Column {
      Row(
        modifier = Modifier.fillMaxWidth().padding(14.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Box(
          modifier =
            Modifier.size(80.dp)
              .clip(RoundedCornerShape(18.dp))
              .background(extended.surfaceContainer)
        ) {
          IceScreamImage(
            url = item.product.imageUrl,
            contentDescription = item.product.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
          )
          Box(
            modifier =
              Modifier.align(Alignment.TopStart)
                .padding(4.dp)
                .clip(CircleShape)
                .background(extended.surfaceContainerHighest.copy(alpha = 0.9f))
                .padding(4.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.Favorite,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(11.dp),
            )
          }
        }

        Column(modifier = Modifier.weight(1f)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
          ) {
            Text(
              text = item.product.name,
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier.weight(1f),
            )
            Icon(
              imageVector = Icons.Filled.Close,
              contentDescription = "Remove ${item.product.name}",
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier =
                Modifier.size(20.dp)
                  .clip(CircleShape)
                  .clickable(onClick = onRemove),
            )
          }

          Text(
            text = "${item.size.label} (${item.size.subtitle})",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )

          if (item.toppings.isNotEmpty()) {
            Spacer(modifier = Modifier.height(6.dp))
            Row(
              modifier = Modifier.horizontalScroll(rememberScrollState()),
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              item.toppings.forEach { topping ->
                Surface(
                  shape = CircleShape,
                  color = extended.surfaceContainer,
                ) {
                  Text(
                    text = "+ ${topping.name} (${formatPrice(topping.price)})",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                  )
                }
              }
            }
          }
        }
      }

      // Bottom price & quantity stepper bar
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .background(extended.surfaceContainerLow.copy(alpha = 0.6f))
            .padding(horizontal = 14.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = formatPrice(item.totalPrice),
          style = MaterialTheme.typography.headlineMedium,
          fontWeight = FontWeight.ExtraBold,
          color = MaterialTheme.colorScheme.primary,
        )

        Surface(
          shape = CircleShape,
          color = extended.surfaceContainerLowest,
          shadowElevation = 2.dp,
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Box(
              modifier =
                Modifier.size(28.dp)
                  .clip(CircleShape)
                  .background(extended.surfaceContainer)
                  .clickable(onClick = onDecrement),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.Remove,
                contentDescription = "Decrease quantity",
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.size(15.dp),
              )
            }
            Text(
              text = item.quantity.toString(),
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.Bold,
            )
            Box(
              modifier =
                Modifier.size(28.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.primary)
                  .clickable(onClick = onIncrement),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Increase quantity",
                tint = Color.White,
                modifier = Modifier.size(15.dp),
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun BreakdownRow(label: String, value: String) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(
      text = label,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Text(
      text = value,
      style = MaterialTheme.typography.bodyMedium,
      fontWeight = FontWeight.SemiBold,
      color = MaterialTheme.colorScheme.onSurface,
    )
  }
}

@Composable
private fun TipChip(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors
  Surface(
    shape = CircleShape,
    color = if (selected) MaterialTheme.colorScheme.primary else extended.surfaceContainerLowest,
    shadowElevation = if (selected) 4.dp else 0.dp,
    modifier = modifier.height(40.dp).clip(CircleShape).clickable(onClick = onClick),
  ) {
    Box(contentAlignment = Alignment.Center) {
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
        color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
      )
    }
  }
}
