package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BubbleChart
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Cookie
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.EggAlt
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.SentimentVerySatisfied
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.IceScreamData
import com.example.model.FlavorProduct
import com.example.model.ScoopSize
import com.example.model.ToppingOption
import com.example.ui.components.IceScreamImage
import com.example.ui.theme.TertiaryContainer
import com.example.ui.theme.iceScreamColors
import com.example.viewmodel.formatPrice
import kotlinx.coroutines.delay

@Composable
fun ProductDetailScreen(
  product: FlavorProduct,
  isFavorite: Boolean,
  onBackClick: () -> Unit,
  onToggleFavorite: () -> Unit,
  onAddToCart: (ScoopSize, List<ToppingOption>, Int) -> Unit,
  onGoToCart: () -> Unit,
) {
  val extended = MaterialTheme.iceScreamColors
  var selectedSize by remember { mutableStateOf(ScoopSize.REGULAR) }
  var selectedToppingIds by remember { mutableStateOf(setOf("candy_pops")) }
  var quantity by remember { mutableIntStateOf(1) }
  var justAdded by remember { mutableStateOf(false) }

  LaunchedEffect(justAdded) {
    if (justAdded) {
      delay(1500)
      justAdded = false
    }
  }

  val baseSizePrice = (product.basePrice + selectedSize.priceDelta).coerceAtLeast(3.50)
  val selectedToppings = IceScreamData.toppings.filter { it.id in selectedToppingIds }
  val toppingsTotal = selectedToppings.sumOf { it.price }
  val totalPrice = (baseSizePrice + toppingsTotal) * quantity

  Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface)) {
    Column(
      modifier =
        Modifier.fillMaxSize()
          .verticalScroll(rememberScrollState())
          .padding(bottom = 104.dp)
    ) {
      // Top Navigation Bar
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Box(
          modifier =
            Modifier.size(44.dp)
              .clip(CircleShape)
              .background(extended.surfaceContainer)
              .clickable(onClick = onBackClick)
              .testTag("detail_back_button"),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Go back",
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(20.dp),
          )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text(
            text = "Flavor Detail",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text = "ARTISANAL SCOOP",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.8.sp,
          )
        }

        Box(
          modifier =
            Modifier.size(44.dp)
              .clip(CircleShape)
              .background(extended.surfaceContainerLow)
              .clickable(onClick = onToggleFavorite)
              .testTag("detail_wishlist_button"),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
            contentDescription = "Toggle favorite",
            tint =
              if (isFavorite) MaterialTheme.colorScheme.primaryContainer
              else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(22.dp),
          )
        }
      }

      // Hero Product Display Card
      Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
        Surface(
          shape = RoundedCornerShape(32.dp),
          shadowElevation = 2.dp,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Box(
            modifier =
              Modifier.fillMaxWidth()
                .background(
                  Brush.verticalGradient(
                    colors =
                      listOf(
                        extended.surfaceContainerHigh,
                        extended.surfaceContainer,
                        extended.surfaceContainerLow,
                      )
                  )
                )
                .padding(16.dp)
          ) {
            // Decorative background bubbles
            Box(
              modifier =
                Modifier.align(Alignment.TopEnd)
                  .offset(x = 20.dp, y = (-20).dp)
                  .size(110.dp)
                  .clip(CircleShape)
                  .background(extended.primaryFixed.copy(alpha = 0.45f))
            )
            Box(
              modifier =
                Modifier.align(Alignment.BottomStart)
                  .offset(x = (-24).dp, y = 24.dp)
                  .size(120.dp)
                  .clip(CircleShape)
                  .background(extended.secondaryFixed.copy(alpha = 0.55f))
            )

            Column(
              modifier = Modifier.fillMaxWidth(),
              horizontalAlignment = Alignment.CenterHorizontally,
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Surface(
                  shape = CircleShape,
                  color = extended.surfaceContainerLowest.copy(alpha = 0.92f),
                  shadowElevation = 2.dp,
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Stars,
                      contentDescription = null,
                      tint = MaterialTheme.colorScheme.primary,
                      modifier = Modifier.size(15.dp),
                    )
                    Text(
                      text = product.badge ?: "Popular Pick",
                      style = MaterialTheme.typography.labelSmall,
                      color = MaterialTheme.colorScheme.primary,
                      fontWeight = FontWeight.Bold,
                    )
                  }
                }

                Surface(
                  shape = CircleShape,
                  color = TertiaryContainer.copy(alpha = 0.2f),
                ) {
                  Text(
                    text = "Fresh Churned",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.tertiary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                  )
                }
              }

              Box(
                modifier = Modifier.size(216.dp).padding(vertical = 8.dp),
                contentAlignment = Alignment.Center,
              ) {
                Box(
                  modifier =
                    Modifier.size(190.dp)
                      .clip(CircleShape)
                      .background(extended.surfaceContainerLowest.copy(alpha = 0.65f))
                )
                IceScreamImage(
                  url = product.imageUrl,
                  contentDescription = product.name,
                  contentScale = ContentScale.Fit,
                  modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(24.dp)),
                )
              }

              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.BubbleChart,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primaryContainer,
                  modifier = Modifier.size(16.dp),
                )
                Text(
                  text = product.aromaNote,
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }
      }

      // Title, Price, Description, Dietary Pills
      Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.Bottom,
        ) {
          Text(
            text = product.name,
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f),
          )
          Text(
            text = formatPrice(baseSizePrice),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary,
          )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
          text = product.description,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          if (product.isGlutenFree) {
            DietaryPill(
              icon = Icons.Filled.CheckCircle,
              iconTint = MaterialTheme.colorScheme.tertiary,
              label = "Gluten-Free",
            )
          }
          DietaryPill(
            icon = Icons.Filled.Eco,
            iconTint = MaterialTheme.colorScheme.secondary,
            label = if (product.isVegan) "100% Vegan" else "House Churned",
          )
          DietaryPill(
            icon = Icons.Filled.LocalFireDepartment,
            iconTint = MaterialTheme.colorScheme.primary,
            label = "${product.calories} kcal",
          )
        }
      }

      // Choose Size
      Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text(
            text = "Choose Size",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
          )
          Text(
            text = "Select 1",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold,
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          ScoopSize.entries.forEach { size ->
            val selected = selectedSize == size
            val priceForSize = (product.basePrice + size.priceDelta).coerceAtLeast(3.50)

            Box(modifier = Modifier.weight(1f)) {
              Surface(
                shape = RoundedCornerShape(18.dp),
                color =
                  if (selected) extended.surfaceContainer else extended.surfaceContainerLow,
                shadowElevation = if (selected) 4.dp else 1.dp,
                modifier =
                  Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable { selectedSize = size }
                    .testTag("size_${size.name.lowercase()}"),
              ) {
                Column(
                  modifier = Modifier.padding(vertical = 14.dp, horizontal = 6.dp),
                  horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                  Text(
                    text = size.label,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color =
                      if (selected) MaterialTheme.colorScheme.primary
                      else MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = size.subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                  )
                  Spacer(modifier = Modifier.height(6.dp))
                  Text(
                    text = formatPrice(priceForSize),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color =
                      if (selected) MaterialTheme.colorScheme.primary
                      else MaterialTheme.colorScheme.onSurface,
                  )
                }
              }

              if (selected) {
                Box(
                  modifier =
                    Modifier.align(Alignment.TopEnd)
                      .offset(x = 4.dp, y = (-4).dp)
                      .size(20.dp)
                      .clip(CircleShape)
                      .background(MaterialTheme.colorScheme.primaryContainer),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Filled.Check,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(13.dp),
                  )
                }
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      // Add Extras & Toppings
      Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text(
            text = "Add Extras & Toppings",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
          )
          Text(
            text = "Optional",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          IceScreamData.toppings.chunked(2).forEach { rowToppings ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
              rowToppings.forEach { topping ->
                val isSelected = topping.id in selectedToppingIds
                Surface(
                  shape = RoundedCornerShape(18.dp),
                  color =
                    if (isSelected) extended.surfaceContainer
                    else extended.surfaceContainerLow,
                  shadowElevation = if (isSelected) 3.dp else 0.dp,
                  modifier =
                    Modifier.weight(1f)
                      .clip(RoundedCornerShape(18.dp))
                      .clickable {
                        selectedToppingIds =
                          if (isSelected) selectedToppingIds - topping.id
                          else selectedToppingIds + topping.id
                      }
                      .testTag("topping_${topping.id}"),
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                  ) {
                    Column {
                      Text(
                        text = topping.name,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color =
                          if (isSelected) MaterialTheme.colorScheme.primary
                          else MaterialTheme.colorScheme.onSurface,
                      )
                      Text(
                        text = "+${formatPrice(topping.price)}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color =
                          if (isSelected) MaterialTheme.colorScheme.primary
                          else MaterialTheme.colorScheme.onSurfaceVariant,
                      )
                    }

                    Box(
                      modifier =
                        Modifier.size(26.dp)
                          .clip(CircleShape)
                          .background(
                            if (isSelected) MaterialTheme.colorScheme.primaryContainer
                            else extended.surfaceContainer
                          ),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector = if (isSelected) Icons.Filled.Check else Icons.Filled.Add,
                        contentDescription = null,
                        tint =
                          if (isSelected) Color.White
                          else MaterialTheme.colorScheme.outlineVariant,
                        modifier = Modifier.size(16.dp),
                      )
                    }
                  }
                }
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      // Key Ingredients 5-Column Grid
      Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text(
            text = "Key Ingredients",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
          )
          Text(
            text = "100% Organic Dairy",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.SemiBold,
          )
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          product.ingredients.forEach { ing ->
            val icon =
              when (ing.iconKey) {
                "milk" -> Icons.Filled.WaterDrop
                "cream" -> Icons.Filled.EggAlt
                "flavor" -> Icons.Filled.SentimentVerySatisfied
                "sugar" -> Icons.Filled.Grain
                "eco" -> Icons.Filled.Eco
                else -> Icons.Filled.Stars
              }
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = extended.surfaceContainerLow,
              modifier = Modifier.weight(1f),
            ) {
              Column(
                modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Box(
                  modifier =
                    Modifier.size(38.dp).clip(CircleShape).background(extended.surfaceContainer),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = icon,
                    contentDescription = ing.name,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp),
                  )
                }
                Text(
                  text = ing.name,
                  style = MaterialTheme.typography.labelSmall,
                  fontSize = 10.sp,
                  fontWeight = FontWeight.SemiBold,
                  textAlign = TextAlign.Center,
                  maxLines = 1,
                )
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(18.dp))

      // Chef's Flavor Pairing Note Banner
      Surface(
        shape = RoundedCornerShape(18.dp),
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
      ) {
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .background(
                Brush.horizontalGradient(
                  colors =
                    listOf(
                      extended.secondaryFixed.copy(alpha = 0.55f),
                      extended.primaryFixed.copy(alpha = 0.45f),
                      extended.surfaceContainerHigh,
                    )
                )
              )
              .padding(14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Box(
            modifier =
              Modifier.size(40.dp)
                .clip(CircleShape)
                .background(extended.surfaceContainerLowest),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.Cookie,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.secondary,
              modifier = Modifier.size(22.dp),
            )
          }
          Column {
            Text(
              text = "Chef's Flavor Pairing",
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = product.pairingNote,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }

    // Sticky Bottom Order Bar
    Surface(
      color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
      shadowElevation = 12.dp,
      modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
    ) {
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .widthIn(max = 520.dp)
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        // Quantity Stepper
        Surface(
          shape = CircleShape,
          color = extended.surfaceContainerLow,
          shadowElevation = 2.dp,
          modifier = Modifier.height(52.dp),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Box(
              modifier =
                Modifier.size(38.dp)
                  .clip(CircleShape)
                  .background(extended.surfaceContainerLowest)
                  .clickable { if (quantity > 1) quantity-- }
                  .testTag("detail_qty_minus"),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.Remove,
                contentDescription = "Decrease quantity",
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.size(18.dp),
              )
            }
            Text(
              text = quantity.toString(),
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.ExtraBold,
              modifier = Modifier.padding(horizontal = 4.dp),
            )
            Box(
              modifier =
                Modifier.size(38.dp)
                  .clip(CircleShape)
                  .background(extended.surfaceContainerLowest)
                  .clickable { if (quantity < 12) quantity++ }
                  .testTag("detail_qty_plus"),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Increase quantity",
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.size(18.dp),
              )
            }
          }
        }

        // Add to Cart CTA
        Button(
          onClick = {
            if (justAdded) {
              onGoToCart()
            } else {
              onAddToCart(selectedSize, selectedToppings, quantity)
              justAdded = true
            }
          },
          shape = CircleShape,
          colors =
            ButtonDefaults.buttonColors(
              containerColor =
                if (justAdded) TertiaryContainer else MaterialTheme.colorScheme.primaryContainer,
              contentColor = Color.White,
            ),
          contentPadding = PaddingValues(horizontal = 16.dp),
          modifier = Modifier.weight(1f).height(52.dp).testTag("detail_add_to_cart"),
        ) {
          Icon(
            imageVector = if (justAdded) Icons.Filled.CheckCircle else Icons.Filled.ShoppingBag,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = if (justAdded) "Added! View Bag →" else "Add to Cart — ${formatPrice(totalPrice)}",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }
  }
}

@Composable
private fun DietaryPill(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  iconTint: Color,
  label: String,
) {
  val extended = MaterialTheme.iceScreamColors
  Surface(
    shape = CircleShape,
    color = extended.surfaceContainer,
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = iconTint,
        modifier = Modifier.size(15.dp),
      )
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
