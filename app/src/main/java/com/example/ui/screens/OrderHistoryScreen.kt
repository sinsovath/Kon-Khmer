package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Icecream
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.data.IceScreamData
import com.example.model.OrderHistoryEntry
import com.example.model.OrderHistoryItem
import com.example.ui.components.IceScreamImage
import com.example.ui.theme.IceScreamTheme
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.iceScreamColors
import com.example.viewmodel.formatPrice

@Composable
fun OrderHistoryScreen(
  orders: List<OrderHistoryEntry>,
  onReorderClick: (OrderHistoryEntry) -> Unit,
  onBrowseMenuClick: () -> Unit = {},
  onBackClick: (() -> Unit)? = null,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors
  val totalSpent = orders.sumOf { it.totalCost }

  LazyColumn(
    modifier =
      modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.surface)
        .testTag("order_history_lazy_column"),
    contentPadding = PaddingValues(top = 12.dp, bottom = 96.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    // Top Title & Back Action
    item {
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          if (onBackClick != null) {
            Surface(
              onClick = onBackClick,
              shape = CircleShape,
              color = extended.surfaceContainerLow,
              shadowElevation = 2.dp,
              modifier = Modifier.size(48.dp).testTag("order_history_back_button"),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                  contentDescription = "Back",
                  tint = MaterialTheme.colorScheme.onSurface,
                  modifier = Modifier.size(20.dp),
                )
              }
            }
          }
          Column {
            Text(
              text = "Order History",
              style = MaterialTheme.typography.headlineMedium,
              fontWeight = FontWeight.ExtraBold,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = "Your past scoops, sundaes & chilled drops",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        Surface(
          shape = CircleShape,
          color = extended.primaryFixed.copy(alpha = 0.7f),
        ) {
          Text(
            text = "${orders.size} Orders",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
          )
        }
      }
    }

    // Summary Card
    if (orders.isNotEmpty()) {
      item {
        Surface(
          shape = RoundedCornerShape(28.dp),
          shadowElevation = 4.dp,
          modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        ) {
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .background(
                  Brush.horizontalGradient(
                    colors =
                      listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.secondaryContainer,
                      )
                  )
                )
                .padding(18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.History,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(16.dp),
                )
                Text(
                  text = "Sweet Cravings Log",
                  style = MaterialTheme.typography.labelMedium,
                  color = Color.White.copy(alpha = 0.9f),
                  fontWeight = FontWeight.Bold,
                )
              }
              Text(
                text = formatPrice(totalSpent),
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
              )
              Text(
                text = "Total across ${orders.size} artisanal orders",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.9f),
              )
            }

            Box(
              modifier =
                Modifier.size(52.dp)
                  .clip(CircleShape)
                  .background(Color.White.copy(alpha = 0.22f)),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.Icecream,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(28.dp),
              )
            }
          }
        }
      }
    }

    if (orders.isEmpty()) {
      item {
        Surface(
          shape = RoundedCornerShape(28.dp),
          color = extended.surfaceContainerLow,
          modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Box(
              modifier =
                Modifier.size(56.dp)
                  .clip(CircleShape)
                  .background(extended.primaryFixed.copy(alpha = 0.6f)),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.History,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp),
              )
            }
            Text(
              text = "No past purchases yet",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
            )
            Text(
              text = "Order your first artisanal scoop and it will appear right here.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Button(
              onClick = onBrowseMenuClick,
              shape = CircleShape,
              colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer, contentColor = Color.White),
              modifier = Modifier.minimumInteractiveComponentSize(),
            ) {
              Text("Explore Menu", fontWeight = FontWeight.Bold)
            }
          }
        }
      }
    } else {
      items(orders, key = { it.id }) { entry ->
        PastPurchaseCard(
          entry = entry,
          onReorderClick = { onReorderClick(entry) },
          modifier = Modifier.padding(horizontal = 20.dp),
        )
      }
    }
  }
}

@Composable
private fun PastPurchaseCard(
  entry: OrderHistoryEntry,
  onReorderClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors
  val isDelivered = entry.status.equals("Delivered", ignoreCase = true) ||
    entry.status.equals("Picked Up", ignoreCase = true)

  Surface(
    shape = RoundedCornerShape(28.dp),
    color = extended.surfaceContainerLow,
    shadowElevation = 4.dp,
    modifier = modifier.fillMaxWidth().testTag("order_history_card_${entry.id}"),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(18.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      // Order Header: Order Number, Date, and Status Pill
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(1f)) {
          Text(
            text = entry.orderNumber,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.CalendarToday,
              contentDescription = "Order date",
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(13.dp),
            )
            Text(
              text = entry.orderDate,
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.SemiBold,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Storefront,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.outline,
              modifier = Modifier.size(13.dp),
            )
            Text(
              text = "${entry.parlorName} • ${entry.fulfillmentLabel}",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }

        Surface(
          shape = CircleShape,
          color =
            if (isDelivered) extended.tertiaryFixed.copy(alpha = 0.65f)
            else extended.primaryFixed.copy(alpha = 0.7f),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Icon(
              imageVector = if (isDelivered) Icons.Filled.CheckCircle else Icons.Filled.LocalShipping,
              contentDescription = null,
              tint =
                if (isDelivered) MaterialTheme.colorScheme.tertiary
                else MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(13.dp),
            )
            Text(
              text = entry.status,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color =
                if (isDelivered) MaterialTheme.colorScheme.tertiary
                else MaterialTheme.colorScheme.primary,
            )
          }
        }
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f))

      // Items List
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        entry.items.forEach { item ->
          OrderHistoryItemRow(item = item)
        }
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f))

      // Footer: Total Cost, Earned Points & Reorder Button
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
          Text(
            text = "Total Cost",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Text(
              text = formatPrice(entry.totalCost),
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.ExtraBold,
              color = MaterialTheme.colorScheme.primary,
            )
            Surface(
              shape = CircleShape,
              color = extended.secondaryFixed.copy(alpha = 0.6f),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.Stars,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.secondary,
                  modifier = Modifier.size(12.dp),
                )
                Text(
                  text = "+${entry.pointsEarned} pts",
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.Bold,
                  color = extended.onSecondaryFixed,
                )
              }
            }
          }
        }

        Button(
          onClick = onReorderClick,
          shape = CircleShape,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = PrimaryContainer,
              contentColor = Color.White,
            ),
          contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
          modifier =
            Modifier.height(48.dp)
              .minimumInteractiveComponentSize()
              .testTag("reorder_button_${entry.id}"),
        ) {
          Icon(
            imageVector = Icons.Filled.Replay,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "Reorder",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }
  }
}

@Composable
private fun OrderHistoryItemRow(item: OrderHistoryItem) {
  val extended = MaterialTheme.iceScreamColors
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    IceScreamImage(
      url = item.imageUrl,
      contentDescription = item.name,
      contentScale = ContentScale.Crop,
      modifier = Modifier.size(48.dp).clip(RoundedCornerShape(14.dp)),
    )

    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Surface(
          shape = CircleShape,
          color = extended.primaryFixed.copy(alpha = 0.6f),
        ) {
          Text(
            text = "${item.quantity}x",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
          )
        }
        Text(
          text = item.name,
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
      val details =
        listOf(item.sizeLabel, item.toppingsSummary).filter { it.isNotBlank() }.joinToString(" • ")
      if (details.isNotBlank()) {
        Text(
          text = details,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
    }

    Text(
      text = formatPrice(item.totalPrice),
      style = MaterialTheme.typography.titleSmall,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.onSurface,
    )
  }
}

@Preview(showBackground = true)
@Composable
private fun OrderHistoryScreenPreview() {
  IceScreamTheme {
    OrderHistoryScreen(
      orders = IceScreamData.initialOrderHistory,
      onReorderClick = {},
    )
  }
}
