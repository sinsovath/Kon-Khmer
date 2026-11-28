package com.example.ui.screens

import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.BakeryDining
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocalBar
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TakeoutDining
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.data.IceScreamImages
import com.example.model.FlavorCategory
import com.example.model.FlavorProduct
import com.example.ui.components.IceScreamImage
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.SecondaryContainer
import com.example.ui.theme.TertiaryContainer
import com.example.ui.theme.iceScreamColors
import com.example.viewmodel.IceScreamUiState
import com.example.viewmodel.formatPrice

@Composable
fun HomeScreen(
  uiState: IceScreamUiState,
  onSearchQueryChange: (String) -> Unit,
  onSelectCategory: (FlavorCategory) -> Unit,
  onProductClick: (FlavorProduct) -> Unit,
  onToggleFavorite: (String) -> Unit,
  onQuickAddToCart: (FlavorProduct) -> Unit,
  onOrderSpotlightClick: () -> Unit,
  onPromoBannerClick: () -> Unit,
  onTrackActiveOrderClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors
  var showAllMenu by remember { mutableStateOf(false) }

  LazyColumn(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface),
    contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    // Search & Filter Bar
    item {
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Surface(
          shape = CircleShape,
          color = extended.surfaceContainerLow,
          shadowElevation = 2.dp,
          modifier = Modifier.weight(1f).height(48.dp),
        ) {
          Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Filled.Search,
              contentDescription = "Search",
              tint = MaterialTheme.colorScheme.outline,
              modifier = Modifier.size(21.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
              if (uiState.searchQuery.isEmpty()) {
                Text(
                  text = "Search cravings, sundaes, pints...",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.outline.copy(alpha = 0.75f),
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
              }
              BasicTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchQueryChange,
                singleLine = true,
                textStyle =
                  MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onSurface
                  ),
                modifier = Modifier.fillMaxWidth().testTag("home_search_input"),
              )
            }
          }
        }

        Box(
          modifier =
            Modifier.size(48.dp)
              .clip(CircleShape)
              .background(extended.surfaceContainer)
              .clickable { showAllMenu = !showAllMenu }
              .testTag("home_filter_button"),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Filled.Tune,
            contentDescription = "Toggle full flavor list",
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(20.dp),
          )
        }
      }
    }

    // Active Order Live Tracking Strip
    item {
      Surface(
        shape = CircleShape,
        color = extended.surfaceContainerLow,
        modifier =
          Modifier.fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(CircleShape)
            .clickable(onClick = onTrackActiveOrderClick)
            .testTag("home_active_order_pill"),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Box(
              modifier =
                Modifier.size(28.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.primaryContainer),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.LocalShipping,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(16.dp),
              )
            }
            Text(
              text = "${uiState.activeOrder.orderNumber} • ${uiState.activeOrder.etaRange} mins",
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
          Text(
            text = "Track →",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary,
          )
        }
      }
    }

    // Hero Featured Spotlight Banner
    item {
      Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
        Surface(
          shape = RoundedCornerShape(32.dp),
          shadowElevation = 6.dp,
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(32.dp))
              .clickable(onClick = onOrderSpotlightClick),
        ) {
          Box(
            modifier =
              Modifier.fillMaxWidth()
                .background(
                  Brush.linearGradient(
                    colors =
                      listOf(
                        extended.surfaceContainerHigh,
                        extended.surfaceContainer,
                        extended.secondaryFixed.copy(alpha = 0.45f),
                      )
                  )
                )
                .padding(20.dp)
          ) {
            // Subtle confetti dots in banner background
            val primaryDotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
            Canvas(modifier = Modifier.matchParentSize()) {
              drawCircle(
                color = primaryDotColor,
                radius = 4.dp.toPx(),
                center = Offset(size.width * 0.15f, size.height * 0.20f),
              )
              drawCircle(
                color = SecondaryContainer.copy(alpha = 0.20f),
                radius = 6.dp.toPx(),
                center = Offset(size.width * 0.85f, size.height * 0.28f),
              )
              drawCircle(
                color = TertiaryContainer.copy(alpha = 0.18f),
                radius = 4.dp.toPx(),
                center = Offset(size.width * 0.50f, size.height * 0.14f),
              )
            }

            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                Text(
                  text = "FLAVOR OF THE WEEK",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.primary,
                  fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = "BUBBLEGUM\nPINK",
                  style = MaterialTheme.typography.headlineLarge,
                  fontWeight = FontWeight.ExtraBold,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = "Sweet, playful & bursting with joy!",
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                  onClick = onOrderSpotlightClick,
                  shape = CircleShape,
                  colors =
                    ButtonDefaults.buttonColors(
                      containerColor = MaterialTheme.colorScheme.primaryContainer,
                      contentColor = Color.White,
                    ),
                  contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                  modifier = Modifier.height(48.dp).testTag("btn_hero_order_now"),
                ) {
                  Text(
                    text = "Order Now",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                  )
                  Spacer(modifier = Modifier.width(4.dp))
                  Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                  )
                }
              }

              Box(modifier = Modifier.size(134.dp), contentAlignment = Alignment.Center) {
                Box(
                  modifier =
                    Modifier.size(116.dp)
                      .clip(CircleShape)
                      .background(extended.primaryFixed.copy(alpha = 0.65f))
                )
                IceScreamImage(
                  url = IceScreamImages.HERO_BUBBLEGUM_PINK,
                  contentDescription = "Bubblegum Pink Flavor of the Week",
                  contentScale = ContentScale.Fit,
                  modifier = Modifier.fillMaxSize(),
                )
              }
            }
          }
        }
      }
    }

    // Interactive Category Pills Row
    item {
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        FlavorCategory.entries.forEach { category ->
          val selected = uiState.selectedCategory == category
          val icon =
            when (category) {
              FlavorCategory.ALL -> Icons.Filled.Apps
              FlavorCategory.SUNDAES -> Icons.Filled.BakeryDining
              FlavorCategory.SHAKES -> Icons.Filled.LocalBar
              FlavorCategory.PINTS -> Icons.Filled.TakeoutDining
              FlavorCategory.VEGAN -> Icons.Filled.Eco
            }
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier =
              Modifier.clip(RoundedCornerShape(16.dp))
                .clickable { onSelectCategory(category) }
                .padding(horizontal = 4.dp, vertical = 2.dp)
                .testTag("category_${category.name.lowercase()}"),
          ) {
            Box(
              modifier =
                Modifier.size(56.dp)
                  .clip(CircleShape)
                  .background(
                    if (selected) MaterialTheme.colorScheme.primaryContainer
                    else extended.surfaceContainerLow
                  ),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = icon,
                contentDescription = category.label,
                tint =
                  when {
                    selected -> Color.White
                    category == FlavorCategory.VEGAN -> MaterialTheme.colorScheme.tertiary
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                  },
                modifier = Modifier.size(24.dp),
              )
            }
            Text(
              text = category.label,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
              color =
                if (selected) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }

    // Featured Flavors Section Header
    item {
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Text(
            text =
              if (uiState.selectedCategory == FlavorCategory.ALL) "Featured Flavors"
              else uiState.selectedCategory.label,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Box(
            modifier =
              Modifier.size(8.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer)
          )
        }

        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier =
            Modifier.clip(CircleShape)
              .clickable { showAllMenu = !showAllMenu }
              .padding(horizontal = 8.dp, vertical = 6.dp)
              .testTag("btn_see_all"),
        ) {
          Text(
            text = if (showAllMenu) "Carousel" else "See All",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
          )
          Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(16.dp),
          )
        }
      }
    }

    // Flavors Display (Horizontal Carousel or Expanded Grid)
    val displayedFlavors = uiState.filteredFlavors
    if (displayedFlavors.isEmpty()) {
      item {
        Surface(
          shape = RoundedCornerShape(24.dp),
          color = extended.surfaceContainerLow,
          modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Text(
              text = "No scoops matched \"${uiState.searchQuery}\"",
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = "Try searching Bubblegum, Mango, Mint, or Berry!",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    } else if (!showAllMenu && uiState.searchQuery.isBlank() && uiState.selectedCategory == FlavorCategory.ALL) {
      item {
        LazyRow(
          contentPadding = PaddingValues(horizontal = 20.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          items(displayedFlavors, key = { it.id }) { flavor ->
            FlavorProductCard(
              flavor = flavor,
              isFavorite = flavor.id in uiState.favoriteIds,
              onCardClick = { onProductClick(flavor) },
              onFavoriteClick = { onToggleFavorite(flavor.id) },
              onAddClick = { onQuickAddToCart(flavor) },
              modifier = Modifier.width(176.dp),
            )
          }
        }
      }
    } else {
      items(displayedFlavors.chunked(2)) { rowItems ->
        Row(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          rowItems.forEach { flavor ->
            FlavorProductCard(
              flavor = flavor,
              isFavorite = flavor.id in uiState.favoriteIds,
              onCardClick = { onProductClick(flavor) },
              onFavoriteClick = { onToggleFavorite(flavor.id) },
              onAddClick = { onQuickAddToCart(flavor) },
              modifier = Modifier.weight(1f),
            )
          }
          if (rowItems.size == 1) {
            Spacer(modifier = Modifier.weight(1f))
          }
        }
      }
    }

    // Promotional Loyalty Card Banner ("First Scoop Gift 20% OFF")
    item {
      Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 4.dp)) {
        Surface(
          shape = RoundedCornerShape(32.dp),
          shadowElevation = 6.dp,
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(32.dp))
              .clickable(onClick = onPromoBannerClick)
              .testTag("home_promo_banner"),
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
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
              Surface(
                shape = CircleShape,
                color = Color.White.copy(alpha = 0.22f),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.Celebration,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(14.dp),
                  )
                  Text(
                    text = "First Scoop Gift",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                  )
                }
              }
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = "Scoop up happiness!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
              )
              Text(
                text = "20% OFF",
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.ExtraBold,
                color = extended.secondaryFixed,
              )
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text =
                  buildAnnotatedString {
                    append("Use code ")
                    withStyle(
                      SpanStyle(
                        fontWeight = FontWeight.ExtraBold,
                        textDecoration = TextDecoration.Underline,
                      )
                    ) {
                      append("FIRSTSCOOP")
                    }
                  },
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.92f),
              )
            }

            Box(
              modifier =
                Modifier.size(94.dp)
                  .clip(CircleShape)
                  .background(Color.White.copy(alpha = 0.22f))
                  .padding(6.dp),
              contentAlignment = Alignment.Center,
            ) {
              IceScreamImage(
                url = IceScreamImages.PROMO_STRAWBERRY_SCOOP,
                contentDescription = "Strawberry Waffle Crunch Scoop",
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize().clip(CircleShape),
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun FlavorProductCard(
  flavor: FlavorProduct,
  isFavorite: Boolean,
  onCardClick: () -> Unit,
  onFavoriteClick: () -> Unit,
  onAddClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors

  Surface(
    shape = RoundedCornerShape(24.dp),
    color = extended.surfaceContainerLowest,
    shadowElevation = 4.dp,
    modifier =
      modifier
        .clip(RoundedCornerShape(24.dp))
        .clickable(onClick = onCardClick)
        .testTag("flavor_card_${flavor.id}"),
  ) {
    Column(modifier = Modifier.padding(10.dp)) {
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .height(136.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(extended.surfaceContainerLow)
      ) {
        IceScreamImage(
          url = flavor.imageUrl,
          contentDescription = flavor.name,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )

        if (flavor.badge != null) {
          Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.align(Alignment.TopStart).padding(8.dp),
          ) {
            Text(
              text = flavor.badge,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = Color.White,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
            )
          }
        }

        Box(
          modifier =
            Modifier.align(Alignment.TopEnd)
              .padding(6.dp)
              .size(34.dp)
              .clip(CircleShape)
              .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f))
              .clickable(onClick = onFavoriteClick)
              .testTag("fav_btn_${flavor.id}"),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
            contentDescription = "Toggle favorite",
            tint =
              if (isFavorite) MaterialTheme.colorScheme.primary
              else MaterialTheme.colorScheme.outline,
            modifier = Modifier.size(18.dp),
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      Text(
        text = flavor.name,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
      Text(
        text = flavor.subtitle,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )

      Spacer(modifier = Modifier.height(10.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = formatPrice(flavor.basePrice),
          style = MaterialTheme.typography.headlineMedium,
          fontWeight = FontWeight.ExtraBold,
          color = MaterialTheme.colorScheme.primary,
        )
        Box(
          modifier =
            Modifier.size(36.dp)
              .shadow(6.dp, CircleShape, ambientColor = PrimaryContainer, spotColor = PrimaryContainer)
              .clip(CircleShape)
              .background(MaterialTheme.colorScheme.primaryContainer)
              .clickable(onClick = onAddClick)
              .testTag("add_btn_${flavor.id}"),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Add ${flavor.name} to cart",
            tint = Color.White,
            modifier = Modifier.size(18.dp),
          )
        }
      }
    }
  }
}
