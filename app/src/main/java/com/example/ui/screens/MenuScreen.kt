package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Icecream
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.IceScreamData
import com.example.model.FlavorProduct
import com.example.model.MenuFilterCategory
import com.example.ui.components.IceScreamImage
import com.example.ui.theme.IceScreamTheme
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.iceScreamColors
import com.example.viewmodel.formatPrice

@Composable
fun MenuScreen(
  flavors: List<FlavorProduct>,
  favoriteIds: Set<String> = emptySet(),
  selectedCategory: MenuFilterCategory = MenuFilterCategory.ALL,
  searchQuery: String = "",
  onSearchQueryChange: (String) -> Unit = {},
  onSelectCategory: (MenuFilterCategory) -> Unit = {},
  onProductClick: (FlavorProduct) -> Unit = {},
  onToggleFavorite: (String) -> Unit = {},
  onAddToCart: (FlavorProduct) -> Unit,
  onBackClick: (() -> Unit)? = null,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors
  val focusManager = LocalFocusManager.current
  val flavorCountLabel = if (flavors.size == 1) "1 Flavor" else "${flavors.size} Flavors"

  LazyColumn(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface).testTag("menu_lazy_column"),
    contentPadding = PaddingValues(top = 12.dp, bottom = 96.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    // Editorial Header
    item {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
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
                modifier = Modifier.size(48.dp).testTag("menu_back_button"),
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
                text = "Artisanal Menu",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = "Small-batch scoops churned fresh daily",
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
              text = flavorCountLabel,
              style = MaterialTheme.typography.labelMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            )
          }
        }
      }
    }

    // Real-time Flavor Name Search Bar
    item {
      Surface(
        shape = CircleShape,
        color = extended.surfaceContainerLow,
        border =
          if (searchQuery.isNotEmpty()) {
            BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.55f))
          } else {
            null
          },
        shadowElevation = if (searchQuery.isNotEmpty()) 4.dp else 2.dp,
        modifier =
          Modifier.fillMaxWidth()
            .padding(horizontal = 20.dp)
            .height(52.dp)
            .testTag("menu_search_bar"),
      ) {
        Row(
          modifier = Modifier.fillMaxSize().padding(start = 16.dp, end = 4.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.Filled.Search,
            contentDescription = "Search flavors by name",
            tint =
              if (searchQuery.isNotEmpty()) MaterialTheme.colorScheme.primary
              else MaterialTheme.colorScheme.outline,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.width(10.dp))
          Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
            if (searchQuery.isEmpty()) {
              Text(
                text = "Search flavors by name...",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.75f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
            BasicTextField(
              value = searchQuery,
              onValueChange = onSearchQueryChange,
              singleLine = true,
              cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
              keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
              keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
              textStyle =
                MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
              modifier = Modifier.fillMaxWidth().testTag("menu_search_input"),
            )
          }
          if (searchQuery.isNotEmpty()) {
            IconButton(
              onClick = { onSearchQueryChange("") },
              modifier =
                Modifier.size(48.dp)
                  .minimumInteractiveComponentSize()
                  .testTag("menu_search_clear_button"),
            ) {
              Icon(
                imageVector = Icons.Filled.Close,
                contentDescription = "Clear flavor search",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp),
              )
            }
          }
        }
      }
    }

    // Horizontal Flavor Category Filter Row
    item {
      LazyRow(
        contentPadding = PaddingValues(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth().testTag("menu_category_filter_row"),
      ) {
        items(MenuFilterCategory.entries, key = { it.name }) { category ->
          val selected = selectedCategory == category
          val categoryIcon =
            when (category) {
              MenuFilterCategory.ALL -> Icons.Filled.Icecream
              MenuFilterCategory.DAIRY_FREE -> Icons.Filled.Eco
              MenuFilterCategory.CLASSIC -> Icons.Filled.Stars
              MenuFilterCategory.SEASONAL -> Icons.Filled.AutoAwesome
              MenuFilterCategory.SIGNATURES -> Icons.Filled.Favorite
            }

          Surface(
            onClick = { onSelectCategory(category) },
            shape = CircleShape,
            color =
              if (selected) MaterialTheme.colorScheme.primaryContainer
              else extended.surfaceContainerLow,
            shadowElevation = if (selected) 5.dp else 1.dp,
            modifier =
              Modifier.height(48.dp)
                .minimumInteractiveComponentSize()
                .testTag("menu_category_${category.name.lowercase()}"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 16.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(7.dp),
            ) {
              Icon(
                imageVector = categoryIcon,
                contentDescription = null,
                tint =
                  when {
                    selected -> Color.White
                    category == MenuFilterCategory.DAIRY_FREE -> MaterialTheme.colorScheme.tertiary
                    else -> MaterialTheme.colorScheme.primary
                  },
                modifier = Modifier.size(17.dp),
              )
              Text(
                text = category.label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold,
                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
              )
            }
          }
        }
      }
    }

    // Flavors List or Friendly Empty State
    if (flavors.isEmpty()) {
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
                imageVector = Icons.Filled.Icecream,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp),
              )
            }
            val trimmedQuery = searchQuery.trim()
            Text(
              text =
                if (trimmedQuery.isNotEmpty()) "No flavors matching \"$trimmedQuery\""
                else "No artisanal scoops found",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = "Try clearing your search or switching back to all flavors.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Button(
              onClick = {
                onSearchQueryChange("")
                onSelectCategory(MenuFilterCategory.ALL)
              },
              shape = CircleShape,
              colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer, contentColor = Color.White),
              modifier = Modifier.minimumInteractiveComponentSize(),
            ) {
              Text("Show All Flavors", fontWeight = FontWeight.Bold)
            }
          }
        }
      }
    } else {
      items(flavors, key = { it.id }) { flavor ->
        ArtisanalFlavorMenuCard(
          flavor = flavor,
          isFavorite = flavor.id in favoriteIds,
          onCardClick = { onProductClick(flavor) },
          onFavoriteClick = { onToggleFavorite(flavor.id) },
          onAddToCartClick = { onAddToCart(flavor) },
          modifier = Modifier.animateItem().padding(horizontal = 20.dp),
        )
      }
    }
  }
}

@Composable
private fun ArtisanalFlavorMenuCard(
  flavor: FlavorProduct,
  isFavorite: Boolean,
  onCardClick: () -> Unit,
  onFavoriteClick: () -> Unit,
  onAddToCartClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors

  Surface(
    shape = RoundedCornerShape(28.dp),
    color = extended.surfaceContainerLow,
    shadowElevation = 4.dp,
    modifier =
      modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(28.dp))
        .clickable(onClick = onCardClick)
        .testTag("menu_flavor_card_${flavor.id}"),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(14.dp),
      horizontalArrangement = Arrangement.spacedBy(14.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      // Flavor Image + Badge
      Box(
        modifier =
          Modifier.size(112.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(
              Brush.linearGradient(
                colors =
                  listOf(
                    extended.surfaceContainer,
                    extended.primaryFixed.copy(alpha = 0.45f),
                  )
              )
            ),
        contentAlignment = Alignment.Center,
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
            color =
              if (flavor.isVegan) MaterialTheme.colorScheme.tertiary
              else MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.align(Alignment.TopStart).padding(6.dp),
          ) {
            Text(
              text = flavor.badge,
              color = Color.White,
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
            )
          }
        }
      }

      // Flavor Info + Price + Add to Cart Button
      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.Top,
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = flavor.name,
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.ExtraBold,
              color = MaterialTheme.colorScheme.onSurface,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Text(
              text = flavor.subtitle,
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.primary,
              fontWeight = FontWeight.SemiBold,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }

          Box(
            modifier =
              Modifier.minimumInteractiveComponentSize()
                .clip(CircleShape)
                .clickable(onClick = onFavoriteClick)
                .testTag("menu_fav_${flavor.id}"),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
              contentDescription = if (isFavorite) "Remove ${flavor.name} from favorites" else "Favorite ${flavor.name}",
              tint =
                if (isFavorite) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(20.dp),
            )
          }
        }

        Text(
          text = flavor.description,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )

        Row(
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          if (flavor.isVegan) {
            Surface(
              shape = CircleShape,
              color = extended.tertiaryFixed.copy(alpha = 0.65f),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.Eco,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.tertiary,
                  modifier = Modifier.size(11.dp),
                )
                Text(
                  text = "Vegan",
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.tertiary,
                )
              }
            }
          }
          Text(
            text = "${flavor.calories} kcal",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.outline,
          )
        }

        Spacer(modifier = Modifier.height(2.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = formatPrice(flavor.basePrice),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary,
          )

          Button(
            onClick = onAddToCartClick,
            shape = CircleShape,
            colors =
              ButtonDefaults.buttonColors(
                containerColor = PrimaryContainer,
                contentColor = Color.White,
              ),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),
            modifier =
              Modifier.height(48.dp)
                .minimumInteractiveComponentSize()
                .testTag("menu_add_to_cart_${flavor.id}"),
          ) {
            Icon(
              imageVector = Icons.Filled.AddShoppingCart,
              contentDescription = null,
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "Add to Cart",
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.Bold,
              maxLines = 1,
            )
          }
        }
      }
    }
  }
}

@Preview(showBackground = true)
@Composable
private fun MenuScreenPreview() {
  IceScreamTheme {
    MenuScreen(
      flavors = IceScreamData.flavors,
      favoriteIds = setOf("bubblegum_pink"),
      onAddToCart = {},
    )
  }
}
