package com.example.ui.screens

import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Cottage
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.HeadsetMic
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Icecream
import androidx.compose.material.icons.filled.Moped
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ActiveOrder
import com.example.ui.components.IceScreamImage
import com.example.ui.theme.Primary
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.TertiaryContainer
import com.example.ui.theme.iceScreamColors
import com.example.viewmodel.formatPrice

@Composable
fun LiveOrderTrackerScreen(
  order: ActiveOrder,
  onShareLink: () -> Unit,
  onOpenRewards: () -> Unit,
  onShowToast: (String) -> Unit,
  onViewOrderHistory: () -> Unit = {},
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors
  var showChatDialog by remember { mutableStateOf(false) }
  var showReceiptDialog by remember { mutableStateOf(false) }
  var shareCopied by remember { mutableStateOf(false) }

  val transition = rememberInfiniteTransition(label = "tracker_pulse")
  val pulseScale by
    transition.animateFloat(
      initialValue = 1.0f,
      targetValue = 1.45f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(1100, easing = EaseInOutSine),
          repeatMode = RepeatMode.Restart,
        ),
      label = "pulseScale",
    )
  val pulseAlpha by
    transition.animateFloat(
      initialValue = 0.7f,
      targetValue = 0.0f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(1100, easing = EaseInOutSine),
          repeatMode = RepeatMode.Restart,
        ),
      label = "pulseAlpha",
    )
  val bounceY by
    transition.animateFloat(
      initialValue = 0f,
      targetValue = -4f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(800, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "bounceY",
    )

  LazyColumn(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface),
    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
    verticalArrangement = Arrangement.spacedBy(18.dp),
  ) {
    // Top Status & Hero Countdown Card
    item {
      Surface(
        shape = RoundedCornerShape(30.dp),
        color = extended.surfaceContainer,
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Box(modifier = Modifier.fillMaxWidth().padding(20.dp)) {
          Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Surface(
                shape = CircleShape,
                color = extended.surfaceContainerLowest,
                shadowElevation = 2.dp,
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                  Box(
                    modifier =
                      Modifier.size(8.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                  )
                  Text(
                    text = order.orderNumber,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                  )
                }
              }

              Surface(
                shape = CircleShape,
                color = extended.tertiaryFixed.copy(alpha = 0.45f),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.AcUnit,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(14.dp),
                  )
                  Text(
                    text = order.statusBadge,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.tertiary,
                  )
                }
              }
            }

            Column {
              Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Text(
                  text = order.etaRange,
                  style = MaterialTheme.typography.displayMedium,
                  fontWeight = FontWeight.ExtraBold,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = "mins",
                  style = MaterialTheme.typography.headlineMedium,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.padding(bottom = 2.dp),
                )
              }
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.Verified,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(18.dp),
                )
                Text(
                  text = "Chilled & insulated in our thermal pod ❄️",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }

            // Melt-Proof Shield Meter
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = extended.surfaceContainerLowest,
              shadowElevation = 2.dp,
              modifier = Modifier.fillMaxWidth(),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.Icecream,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp),
                  )
                  Column {
                    Text(
                      text = "Melt-Proof Shield",
                      style = MaterialTheme.typography.labelSmall,
                      fontWeight = FontWeight.Bold,
                      color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                      text = "Guaranteed frosty solid on arrival",
                      style = MaterialTheme.typography.labelSmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                }
                Surface(
                  shape = CircleShape,
                  color = extended.tertiaryFixed.copy(alpha = 0.35f),
                ) {
                  Text(
                    text = "100% Solid",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                  )
                }
              }
            }
          }
        }
      }
    }

    // Live Delivery Map Simulation
    item {
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .height(224.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(extended.surfaceContainerHigh)
      ) {
        IceScreamImage(
          url = order.mapImageUrl,
          contentDescription = "Live Delivery Map",
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )

        // Route Curve Overlay
        Canvas(modifier = Modifier.fillMaxSize()) {
          val w = size.width
          val h = size.height
          val route =
            Path().apply {
              moveTo(w * 0.14f, h * 0.76f)
              cubicTo(w * 0.25f, h * 0.62f, w * 0.39f, h * 0.80f, w * 0.55f, h * 0.49f)
              cubicTo(w * 0.68f, h * 0.34f, w * 0.80f, h * 0.36f, w * 0.86f, h * 0.22f)
            }
          drawPath(
            path = route,
            color = PrimaryContainer.copy(alpha = 0.28f),
            style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round),
          )
          drawPath(
            path = route,
            color = Primary,
            style =
              Stroke(
                width = 4.dp.toPx(),
                cap = StrokeCap.Round,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(18f, 14f), 0f),
              ),
          )
        }

        // Parlor Pin (Start)
        Column(
          modifier = Modifier.align(Alignment.BottomStart).padding(start = 24.dp, bottom = 22.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Surface(
            shape = CircleShape,
            color = extended.surfaceContainerLowest,
            shadowElevation = 4.dp,
            modifier = Modifier.size(32.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Filled.Storefront,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp),
              )
            }
          }
          Spacer(modifier = Modifier.height(4.dp))
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.82f),
          ) {
            Text(
              text = order.parlorPinLabel,
              style = MaterialTheme.typography.labelSmall,
              fontSize = 9.sp,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.surface,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            )
          }
        }

        // Courier Dynamic Marker
        Column(
          modifier = Modifier.align(Alignment.Center).offset(y = (-8).dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Box(contentAlignment = Alignment.Center) {
            Box(
              modifier =
                Modifier.size(44.dp)
                  .scale(pulseScale)
                  .alpha(pulseAlpha)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.primary)
            )
            Box(
              modifier =
                Modifier.size(40.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.primary)
                  .border(2.dp, Color.White, CircleShape),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.Moped,
                contentDescription = "Courier location",
                tint = Color.White,
                modifier = Modifier.size(20.dp),
              )
            }
          }
          Spacer(modifier = Modifier.height(4.dp))
          Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary,
            shadowElevation = 4.dp,
          ) {
            Text(
              text = order.courierDistanceLabel,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = Color.White,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
            )
          }
        }

        // Destination Pin
        Column(
          modifier = Modifier.align(Alignment.TopEnd).padding(top = 18.dp, end = 20.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Box(
            modifier =
              Modifier.size(36.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .border(2.dp, Color.White, CircleShape),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.Cottage,
              contentDescription = "Destination",
              tint = MaterialTheme.colorScheme.onSecondaryContainer,
              modifier = Modifier.size(19.dp),
            )
          }
          Spacer(modifier = Modifier.height(4.dp))
          Surface(
            shape = CircleShape,
            color = extended.surfaceContainerLowest,
            shadowElevation = 3.dp,
          ) {
            Text(
              text = order.destinationShortLabel,
              style = MaterialTheme.typography.labelSmall,
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
            )
          }
        }

        // Recenter Map Button
        Surface(
          shape = CircleShape,
          color = extended.surfaceContainerLowest.copy(alpha = 0.92f),
          shadowElevation = 4.dp,
          modifier =
            Modifier.align(Alignment.BottomEnd)
              .padding(12.dp)
              .size(38.dp)
              .clip(CircleShape)
              .clickable { onShowToast("Centered on ${order.courierName}'s chilled pod") },
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = Icons.Filled.MyLocation,
              contentDescription = "Recenter map",
              tint = MaterialTheme.colorScheme.onSurface,
              modifier = Modifier.size(20.dp),
            )
          }
        }
      }
    }

    // Multi-Step Order Journey
    item {
      Surface(
        shape = RoundedCornerShape(28.dp),
        color = extended.surfaceContainerLowest,
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(18.dp),
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Live Preparation Steps",
              style = MaterialTheme.typography.titleMedium,
            )
            Text(
              text = "Step 4 of 4",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.primary,
              fontWeight = FontWeight.Bold,
            )
          }

          Box(modifier = Modifier.fillMaxWidth()) {
            // Vertical progress bar behind icons
            Box(
              modifier =
                Modifier.padding(start = 12.dp, top = 12.dp, bottom = 12.dp)
                  .width(4.dp)
                  .height(176.dp)
                  .clip(CircleShape)
                  .background(extended.surfaceContainerHighest)
            ) {
              Box(
                modifier =
                  Modifier.fillMaxWidth()
                    .height(155.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary)
              )
            }

            Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
              order.steps.forEach { step ->
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                  Box(
                    modifier =
                      Modifier.size(28.dp)
                        .offset(y = if (step.isActive) bounceY.dp else 0.dp)
                        .clip(CircleShape)
                        .background(
                          if (step.isActive) MaterialTheme.colorScheme.primaryContainer
                          else MaterialTheme.colorScheme.primary
                        ),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector =
                        if (step.isActive) Icons.Filled.DeliveryDining else Icons.Filled.Check,
                      contentDescription = null,
                      tint = Color.White,
                      modifier = Modifier.size(16.dp),
                    )
                  }

                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = step.title,
                      style = MaterialTheme.typography.labelLarge,
                      fontWeight = if (step.isActive) FontWeight.Bold else FontWeight.SemiBold,
                      color =
                        if (step.isActive) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                      text = step.subtitle,
                      style = MaterialTheme.typography.labelSmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }

                  if (step.isActive) {
                    Surface(
                      shape = CircleShape,
                      color = extended.primaryFixed,
                    ) {
                      Text(
                        text = step.timeLabel,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                      )
                    }
                  } else {
                    Text(
                      text = step.timeLabel,
                      style = MaterialTheme.typography.labelSmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                }
              }
            }
          }
        }
      }
    }

    // Courier Details Card
    item {
      Surface(
        shape = RoundedCornerShape(28.dp),
        color = extended.surfaceContainerLowest,
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(18.dp),
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Box(modifier = Modifier.size(52.dp)) {
              IceScreamImage(
                url = order.courierAvatarUrl,
                contentDescription = order.courierName,
                modifier = Modifier.fillMaxSize().clip(CircleShape),
              )
              Box(
                modifier =
                  Modifier.align(Alignment.BottomEnd)
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(TertiaryContainer),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Filled.Bolt,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(12.dp),
                )
              }
            }

            Column {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                Text(
                  text = order.courierName,
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Bold,
                )
                Icon(
                  imageVector = Icons.Filled.Verified,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.secondary,
                  modifier = Modifier.size(16.dp),
                )
              }
              Text(
                text = order.courierVehicle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.Star,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.secondary,
                  modifier = Modifier.size(14.dp),
                )
                Text(
                  text = order.courierRating,
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.secondary,
                )
                Text(
                  text = order.courierDropsLabel,
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Surface(
              shape = CircleShape,
              color = extended.surfaceContainer,
              modifier =
                Modifier.weight(1f)
                  .height(48.dp)
                  .clip(CircleShape)
                  .clickable { onShowToast("Calling ${order.courierName} via secure parlor line...") }
                  .testTag("btn_call_courier"),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
              ) {
                Icon(
                  imageVector = Icons.Filled.Call,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = "Call Courier",
                  style = MaterialTheme.typography.labelLarge,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.primary,
                )
              }
            }

            Button(
              onClick = { showChatDialog = true },
              shape = CircleShape,
              colors =
                ButtonDefaults.buttonColors(
                  containerColor = MaterialTheme.colorScheme.primaryContainer,
                  contentColor = Color.White,
                ),
              modifier = Modifier.weight(1f).height(48.dp).testTag("btn_live_chat"),
            ) {
              Icon(
                imageVector = Icons.Filled.ChatBubble,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Live Chat",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
              )
            }
          }
        }
      }
    }

    // Items in Chilled Pod & Receipt
    item {
      Surface(
        shape = RoundedCornerShape(28.dp),
        color = extended.surfaceContainerLowest,
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(18.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text(
              text = "Items in Chilled Pod",
              style = MaterialTheme.typography.titleMedium,
            )
            Text(
              text = "${order.items.sumOf { it.quantity }} Sweets",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }

          order.items.forEach { item ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              IceScreamImage(
                url = item.product.imageUrl,
                contentDescription = item.product.name,
                modifier =
                  Modifier.size(56.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(extended.surfaceContainer),
              )
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = item.product.name,
                  style = MaterialTheme.typography.labelLarge,
                  fontWeight = FontWeight.Bold,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                Text(
                  text =
                    buildString {
                      append(item.size.label)
                      if (item.toppings.isNotEmpty()) {
                        append(" • ")
                        append(item.toppings.joinToString(", ") { it.name })
                      }
                    },
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                Text(
                  text = formatPrice(item.totalPrice),
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.primary,
                )
              }
              Text(
                text = "${item.quantity}x",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }

          HorizontalDivider(color = extended.surfaceContainer, thickness = 2.dp)

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text(
              text = "Delivery & Pod Packaging",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
              text = "FREE",
              style = MaterialTheme.typography.bodyMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.tertiary,
            )
          }

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Total Paid",
              style = MaterialTheme.typography.titleMedium,
            )
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Text(
                text = formatPrice(order.totalPaid),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary,
              )
              Surface(shape = CircleShape, color = extended.surfaceContainer) {
                Text(
                  text = order.paymentMethod,
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                )
              }
            }
          }

          Text(
            text = "View Full Receipt & Tax Invoice",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier =
              Modifier.align(Alignment.CenterHorizontally)
                .clip(CircleShape)
                .clickable { showReceiptDialog = true }
                .padding(horizontal = 12.dp, vertical = 6.dp),
          )
        }
      }
    }

    // Sweet Points Earned Banner
    item {
      Surface(
        shape = RoundedCornerShape(24.dp),
        shadowElevation = 2.dp,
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
                  colors = listOf(extended.secondaryFixed, extended.surfaceContainerHigh)
                )
              )
              .padding(14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Box(
              modifier =
                Modifier.size(40.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.secondaryContainer),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.Stars,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.size(20.dp),
              )
            }
            Column {
              Text(
                text = "+${order.pointsEarned} Sweet Points Earned!",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
              )
              Text(
                text = "Tap to redeem in Scoop Club Rewards",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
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

    // Share & Support Strip
    item {
      Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Surface(
          shape = CircleShape,
          color = extended.surfaceContainerLow,
          shadowElevation = 2.dp,
          modifier =
            Modifier.fillMaxWidth()
              .height(48.dp)
              .clip(CircleShape)
              .clickable(onClick = onViewOrderHistory)
              .testTag("btn_order_history"),
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.History,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "View Order History",
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
            )
          }
        }

        Surface(
          shape = CircleShape,
          color = extended.surfaceContainerLow,
          shadowElevation = 2.dp,
          modifier =
            Modifier.fillMaxWidth()
              .height(48.dp)
              .clip(CircleShape)
              .clickable {
                shareCopied = true
                onShareLink()
              }
              .testTag("btn_share_tracking"),
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
          ) {
            Icon(
              imageVector = if (shareCopied) Icons.Filled.CheckCircle else Icons.Filled.Share,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = if (shareCopied) "Link Copied!" else "Share Live Tracking Link",
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
            )
          }
        }

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          modifier =
            Modifier.clip(CircleShape)
              .clickable { onShowToast("Parlor 24/7 Hotline connected — average wait < 1 min") }
              .padding(horizontal = 12.dp, vertical = 6.dp),
        ) {
          Text(
            text = "Having trouble?",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Text(
            text = "Parlor Hotline (24/7)",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
          )
          Icon(
            imageVector = Icons.Filled.HeadsetMic,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(16.dp),
          )
        }
      }
    }
  }

  // Courier Live Chat Dialog
  if (showChatDialog) {
    val chatMessages = remember {
      mutableStateListOf(
        "Leo: Hi! Your scoops are sealed in the -4°F cold pod ❄️",
        "Leo: Turning onto Willow Ave now, be there in ~14 mins!",
      )
    }
    var draftMsg by remember { mutableStateOf("") }
    AlertDialog(
      onDismissRequest = { showChatDialog = false },
      title = { Text("Chat with ${order.courierName}") },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          chatMessages.forEach { msg ->
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = extended.surfaceContainerLow,
              modifier = Modifier.fillMaxWidth(),
            ) {
              Text(
                text = msg,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(10.dp),
              )
            }
          }
          OutlinedTextField(
            value = draftMsg,
            onValueChange = { draftMsg = it },
            label = { Text("Message courier") },
            singleLine = true,
          )
        }
      },
      confirmButton = {
        Button(
          onClick = {
            if (draftMsg.isNotBlank()) {
              chatMessages.add("You: ${draftMsg.trim()}")
              draftMsg = ""
            }
          }
        ) {
          Text("Send")
        }
      },
      dismissButton = {
        TextButton(onClick = { showChatDialog = false }) { Text("Close") }
      },
    )
  }

  // Receipt Dialog
  if (showReceiptDialog) {
    AlertDialog(
      onDismissRequest = { showReceiptDialog = false },
      title = { Text("Receipt • ${order.orderNumber}") },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          order.items.forEach { item ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Text("${item.quantity}× ${item.product.name}", style = MaterialTheme.typography.bodyMedium)
              Text(formatPrice(item.totalPrice), style = MaterialTheme.typography.bodyMedium)
            }
          }
          HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text("Total Paid (${order.paymentMethod})", fontWeight = FontWeight.Bold)
            Text(
              formatPrice(order.totalPaid),
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
            )
          }
        }
      },
      confirmButton = {
        Button(onClick = { showReceiptDialog = false }) { Text("Done") }
      },
    )
  }
}
