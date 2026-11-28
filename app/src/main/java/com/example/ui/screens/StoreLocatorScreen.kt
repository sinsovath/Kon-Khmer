package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.FormatListBulleted
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Cookie
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Icecream
import androidx.compose.material.icons.filled.LocalBar
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.RotateRight
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.TableRestaurant
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ParlorFilter
import com.example.model.ParlorLocation
import com.example.ui.components.IceScreamImage
import com.example.ui.theme.Primary
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.PrimaryFixed
import com.example.ui.theme.SecondaryContainer
import com.example.ui.theme.SoftCreamMapBg
import com.example.ui.theme.TertiaryContainer
import com.example.ui.theme.TertiaryFixed
import com.example.ui.theme.iceScreamColors
import com.example.viewmodel.IceScreamUiState
import kotlinx.coroutines.launch

@Composable
fun StoreLocatorScreen(
  uiState: IceScreamUiState,
  onSearchQueryChange: (String) -> Unit,
  onSelectFilter: (ParlorFilter) -> Unit,
  onToggleViewMode: (Boolean) -> Unit,
  onHighlightParlor: (Int) -> Unit,
  onSelectMyParlor: (ParlorLocation) -> Unit,
  onOrderFromParlor: (ParlorLocation) -> Unit,
  onShowToast: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors
  val listState = rememberLazyListState()
  val coroutineScope = rememberCoroutineScope()
  var directionsParlor by remember { mutableStateOf<ParlorLocation?>(null) }

  val transition = rememberInfiniteTransition(label = "locator_anims")
  val churnRotation by
    transition.animateFloat(
      initialValue = 0f,
      targetValue = 360f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(9000, easing = LinearEasing),
          repeatMode = RepeatMode.Restart,
        ),
      label = "churnRotation",
    )
  val radarScale by
    transition.animateFloat(
      initialValue = 1.0f,
      targetValue = 1.6f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(1200, easing = EaseInOutSine),
          repeatMode = RepeatMode.Restart,
        ),
      label = "radarScale",
    )
  val radarAlpha by
    transition.animateFloat(
      initialValue = 0.65f,
      targetValue = 0.0f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(1200, easing = EaseInOutSine),
          repeatMode = RepeatMode.Restart,
        ),
      label = "radarAlpha",
    )

  val parlors = uiState.filteredParlors

  LazyColumn(
    state = listState,
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface),
    contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    // Header & Alert Badge
    item {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Surface(
          shape = CircleShape,
          color = extended.surfaceContainerHigh,
          shadowElevation = 2.dp,
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Box(
              modifier =
                Modifier.size(8.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.primaryContainer)
            )
            Text(
              text = "${parlors.size} PARLORS CHURNING NEARBY",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.primary,
              fontWeight = FontWeight.ExtraBold,
            )
          }
        }
        Text(
          text = "Find a Parlor",
          style = MaterialTheme.typography.displayMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = "Find fresh-churned happiness and warm waffle cones near you ✨",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    // Search & Geolocation Pill
    item {
      Surface(
        shape = CircleShape,
        color = extended.surfaceContainerLow,
        shadowElevation = 3.dp,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).height(52.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxSize().padding(start = 14.dp, end = 6.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.Filled.Search,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(22.dp),
          )
          Spacer(modifier = Modifier.width(8.dp))
          Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
            if (uiState.parlorSearchQuery.isEmpty()) {
              Text(
                text = "Search city, zip code, or parlor...",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outline,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
            BasicTextField(
              value = uiState.parlorSearchQuery,
              onValueChange = onSearchQueryChange,
              singleLine = true,
              textStyle =
                MaterialTheme.typography.bodyMedium.copy(
                  color = MaterialTheme.colorScheme.onSurface
                ),
              modifier = Modifier.fillMaxWidth().testTag("parlor_search_input"),
            )
          }
          Button(
            onClick = {
              onHighlightParlor(0)
              onShowToast("Located nearest churning parlor: Central Parlor!")
            },
            shape = CircleShape,
            colors =
              ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
              ),
            contentPadding = PaddingValues(horizontal = 12.dp),
            modifier = Modifier.height(40.dp).testTag("btn_locate_near_me"),
          ) {
            Icon(
              imageVector = Icons.Filled.MyLocation,
              contentDescription = "Near Me",
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "Near Me",
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
            )
          }
        }
      }
    }

    // Scrollable Filter Chips
    item {
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        ParlorFilter.entries.forEach { filter ->
          val active = uiState.selectedParlorFilter == filter
          val icon =
            when (filter) {
              ParlorFilter.ALL -> Icons.Filled.Icecream
              ParlorFilter.OPEN_NOW -> Icons.Filled.Schedule
              ParlorFilter.DRIVE_THRU -> Icons.Filled.DirectionsCar
              ParlorFilter.DINE_IN -> Icons.Filled.TableRestaurant
              ParlorFilter.PINT_PICKUP -> Icons.Filled.ShoppingBag
            }

          Surface(
            shape = CircleShape,
            color =
              if (active) MaterialTheme.colorScheme.primaryContainer
              else extended.surfaceContainer,
            shadowElevation = if (active) 4.dp else 0.dp,
            modifier =
              Modifier.height(40.dp)
                .clip(CircleShape)
                .clickable { onSelectFilter(filter) }
                .testTag("parlor_filter_${filter.name.lowercase()}"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 14.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (active) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(17.dp),
              )
              Text(
                text = filter.label,
                style = MaterialTheme.typography.labelLarge,
                color = if (active) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      }
    }

    // Interactive Pastel Vector Map Canvas + Floating Map/List Switcher
    item {
      Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
        AnimatedVisibility(visible = uiState.isParlorMapView) {
          Surface(
            shape = RoundedCornerShape(30.dp),
            color = SoftCreamMapBg,
            shadowElevation = 6.dp,
            modifier = Modifier.fillMaxWidth().height(280.dp),
          ) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
              val mapW = maxWidth
              val mapH = maxHeight

              // Stylized Pastel Vector Map Roads & Parks
              Canvas(modifier = Modifier.fillMaxSize()) {
                val sx = size.width / 400f
                val sy = size.height / 300f

                // Parks
                drawRoundRect(
                  color = TertiaryFixed.copy(alpha = 0.25f),
                  topLeft = Offset(90f * sx, 90f * sy),
                  size = Size(75f * sx, 60f * sy),
                  cornerRadius = CornerRadius(20f * sx, 20f * sx),
                )
                drawRoundRect(
                  color = SecondaryContainer.copy(alpha = 0.18f),
                  topLeft = Offset(270f * sx, 110f * sy),
                  size = Size(80f * sx, 70f * sy),
                  cornerRadius = CornerRadius(24f * sx, 24f * sx),
                )

                // Soft cream & strawberry roads
                drawPath(
                  path =
                    Path().apply {
                      moveTo(-20f * sx, 60f * sy)
                      cubicTo(80f * sx, 80f * sy, 160f * sx, 30f * sy, 240f * sx, 70f * sy)
                      cubicTo(320f * sx, 110f * sy, 360f * sx, 40f * sy, 440f * sx, 50f * sy)
                    },
                  color = PrimaryFixed,
                  style = Stroke(width = 24f * sx, cap = StrokeCap.Round),
                )
                drawPath(
                  path =
                    Path().apply {
                      moveTo(60f * sx, -20f * sy)
                      cubicTo(80f * sx, 90f * sy, 70f * sx, 180f * sy, 50f * sx, 320f * sy)
                    },
                  color = Color(0xFFFFE0EA),
                  style = Stroke(width = 20f * sx, cap = StrokeCap.Round),
                )
                drawPath(
                  path =
                    Path().apply {
                      moveTo(180f * sx, -10f * sy)
                      cubicTo(210f * sx, 100f * sy, 240f * sx, 180f * sy, 220f * sx, 320f * sy)
                    },
                  color = Color(0xFFFFE8EF),
                  style = Stroke(width = 28f * sx, cap = StrokeCap.Round),
                )
                drawPath(
                  path =
                    Path().apply {
                      moveTo(-10f * sx, 190f * sy)
                      cubicTo(120f * sx, 170f * sy, 260f * sx, 230f * sy, 420f * sx, 190f * sy)
                    },
                  color = PrimaryFixed,
                  style = Stroke(width = 18f * sx, cap = StrokeCap.Round),
                )
              }

              // User Radar Marker
              Box(
                modifier = Modifier.offset(x = mapW * 0.32f, y = mapH * 0.54f),
                contentAlignment = Alignment.Center,
              ) {
                Box(
                  modifier =
                    Modifier.size(28.dp)
                      .scale(radarScale)
                      .alpha(radarAlpha)
                      .clip(CircleShape)
                      .background(Primary)
                )
                Box(
                  modifier =
                    Modifier.size(14.dp)
                      .clip(CircleShape)
                      .background(Primary)
                      .border(2.dp, Color.White, CircleShape)
                )
              }

              // Tappable Parlor Pins
              parlors.forEachIndexed { idx, parlor ->
                val isHighlighted = uiState.highlightedParlorIndex == idx
                Column(
                  horizontalAlignment = Alignment.CenterHorizontally,
                  modifier =
                    Modifier.offset(
                        x = mapW * parlor.pinXFraction - 40.dp,
                        y = mapH * parlor.pinYFraction - 36.dp,
                      )
                      .clickable {
                        onHighlightParlor(idx)
                        coroutineScope.launch { listState.animateScrollToItem(idx + 5) }
                      }
                      .testTag("map_pin_${parlor.id}"),
                ) {
                  if (isHighlighted || idx == 0) {
                    Surface(
                      shape = CircleShape,
                      color = if (isHighlighted) Primary else extended.surfaceContainerLowest,
                      shadowElevation = 4.dp,
                    ) {
                      Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                      ) {
                        if (parlor.isChurningFresh) {
                          Box(
                            modifier =
                              Modifier.size(7.dp)
                                .clip(CircleShape)
                                .background(TertiaryFixed)
                          )
                        }
                        Text(
                          text = parlor.shortPinLabel,
                          style = MaterialTheme.typography.labelSmall,
                          fontSize = 10.sp,
                          fontWeight = FontWeight.Bold,
                          color =
                            if (isHighlighted) Color.White
                            else MaterialTheme.colorScheme.onSurface,
                        )
                      }
                    }
                  }
                  Box(
                    modifier =
                      Modifier.size(if (isHighlighted) 36.dp else 32.dp)
                        .clip(CircleShape)
                        .background(
                          when {
                            isHighlighted -> PrimaryContainer
                            idx == 1 -> SecondaryContainer
                            else -> extended.surfaceContainerHighest
                          }
                        )
                        .border(2.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Icecream,
                      contentDescription = parlor.name,
                      tint =
                        when {
                          isHighlighted -> Color.White
                          idx == 1 -> MaterialTheme.colorScheme.onSecondaryContainer
                          else -> Primary
                        },
                      modifier = Modifier.size(18.dp),
                    )
                  }
                }
              }

              // Recenter Map Button
              Surface(
                shape = CircleShape,
                color = extended.surfaceContainerLowest,
                shadowElevation = 4.dp,
                modifier =
                  Modifier.align(Alignment.BottomEnd)
                    .padding(12.dp)
                    .size(40.dp)
                    .clip(CircleShape)
                    .clickable {
                      onHighlightParlor(0)
                      onShowToast("Map recentered around you")
                    },
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector = Icons.Filled.Explore,
                    contentDescription = "Recenter map",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp),
                  )
                }
              }
            }
          }
        }

        // Floating Map / List Switcher Pill
        Surface(
          shape = CircleShape,
          color = extended.surfaceContainerLowest.copy(alpha = 0.94f),
          shadowElevation = 5.dp,
          modifier =
            Modifier.align(
                if (uiState.isParlorMapView) Alignment.TopCenter else Alignment.Center
              )
              .padding(top = if (uiState.isParlorMapView) 12.dp else 0.dp),
        ) {
          Row(
            modifier = Modifier.padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            ViewModeChip(
              label = "Map",
              icon = Icons.Filled.Map,
              selected = uiState.isParlorMapView,
              onClick = { onToggleViewMode(true) },
              modifier = Modifier.testTag("btn_view_map"),
            )
            ViewModeChip(
              label = "List",
              icon = Icons.AutoMirrored.Filled.FormatListBulleted,
              selected = !uiState.isParlorMapView,
              onClick = { onToggleViewMode(false) },
              modifier = Modifier.testTag("btn_view_list"),
            )
          }
        }
      }
    }

    // Fresh Churn Celebration Floating Alert
    item {
      Surface(
        shape = RoundedCornerShape(24.dp),
        shadowElevation = 3.dp,
        modifier =
          Modifier.fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable { onOrderFromParlor(uiState.parlors.first()) },
      ) {
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .background(
                Brush.horizontalGradient(
                  colors =
                    listOf(
                      extended.surfaceContainerHigh,
                      extended.surfaceContainer,
                      extended.surfaceContainerLow,
                    )
                )
              )
              .padding(14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Box(
            modifier =
              Modifier.size(48.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.RotateRight,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(26.dp).rotate(churnRotation),
            )
          }
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "FRESH CHURN ALERT • 12m ago",
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.ExtraBold,
              color = MaterialTheme.colorScheme.primary,
            )
            Text(
              text = "Bubblegum Pink & Waffle Crunch",
              style = MaterialTheme.typography.titleMedium,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Text(
              text = "Hot batch just poured at Central Parlor!",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Box(
            modifier =
              Modifier.size(32.dp)
                .clip(CircleShape)
                .background(extended.surfaceContainerLowest),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.ChevronRight,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }
    }

    // Nearest Parlors Header
    item {
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = "Nearest Parlors",
          style = MaterialTheme.typography.headlineMedium,
        )
        Text(
          text = "Sorted by Distance",
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.primary,
        )
      }
    }

    // Parlor Cards List
    itemsIndexed(parlors, key = { _, p -> p.id }) { idx, parlor ->
      val isSelectedParlor = uiState.selectedParlorId == parlor.id
      val isHighlighted = uiState.highlightedParlorIndex == idx

      ParlorLocationCard(
        parlor = parlor,
        index = idx,
        isSelectedParlor = isSelectedParlor,
        isHighlighted = isHighlighted,
        onSelectMyParlor = { onSelectMyParlor(parlor) },
        onOrderFromHere = { onOrderFromParlor(parlor) },
        onDirectionsClick = { directionsParlor = parlor },
        modifier = Modifier.padding(horizontal = 20.dp),
      )
    }

    // Sweet Guarantee Footer Note
    item {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Box(
          modifier =
            Modifier.size(40.dp).clip(CircleShape).background(extended.surfaceContainer),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Filled.Verified,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(22.dp),
          )
        }
        Text(
          text = "Always 100% Churned In-House",
          style = MaterialTheme.typography.titleMedium,
          textAlign = TextAlign.Center,
        )
        Text(
          text = "Never pre-frozen. Every parlor churns small batches daily with local organic dairy.",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
        )
      }
    }
  }

  if (directionsParlor != null) {
    val target = directionsParlor!!
    AlertDialog(
      onDismissRequest = { directionsParlor = null },
      title = { Text(target.name) },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text(target.address, fontWeight = FontWeight.Bold)
          Text("${target.distanceLabel} • ${target.openUntil}")
          Text("Featured: ${target.featuredTitle}")
        }
      },
      confirmButton = {
        Button(
          onClick = {
            onSelectMyParlor(target)
            directionsParlor = null
          }
        ) {
          Text("Set Active & Navigate")
        }
      },
      dismissButton = {
        Button(
          onClick = { directionsParlor = null },
          colors =
            ButtonDefaults.buttonColors(
              containerColor = extended.surfaceContainer,
              contentColor = MaterialTheme.colorScheme.onSurface,
            ),
        ) {
          Text("Close")
        }
      },
    )
  }
}

@Composable
private fun ViewModeChip(
  label: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    shape = CircleShape,
    color = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
    modifier = modifier.clip(CircleShape).clickable(onClick = onClick),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.size(15.dp),
      )
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.Bold,
        color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}

@Composable
private fun ParlorLocationCard(
  parlor: ParlorLocation,
  index: Int,
  isSelectedParlor: Boolean,
  isHighlighted: Boolean,
  onSelectMyParlor: () -> Unit,
  onOrderFromHere: () -> Unit,
  onDirectionsClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors
  Surface(
    shape = RoundedCornerShape(28.dp),
    color = extended.surfaceContainerLowest,
    shadowElevation = if (isHighlighted) 8.dp else 4.dp,
    modifier =
      modifier
        .fillMaxWidth()
        .then(
          if (isHighlighted) {
            Modifier.border(
              1.5.dp,
              MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
              RoundedCornerShape(28.dp),
            )
          } else Modifier
        ),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(18.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      // Top info & distance pill
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
      ) {
        Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Box(
              modifier =
                Modifier.size(9.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.tertiary)
            )
            Text(
              text = parlor.openUntil.uppercase(),
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.tertiary,
            )
          }
          Text(
            text = parlor.name,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text = parlor.address,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }

        Column(horizontalAlignment = Alignment.End) {
          Surface(
            shape = CircleShape,
            color = if (index == 0) extended.primaryFixed else extended.surfaceContainerHigh,
          ) {
            Text(
              text = parlor.distanceLabel,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.ExtraBold,
              color =
                if (index == 0) extended.onPrimaryFixed else MaterialTheme.colorScheme.primary,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }
          Spacer(modifier = Modifier.height(4.dp))
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Star,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.secondaryContainer,
              modifier = Modifier.size(14.dp),
            )
            Text(
              text = "${parlor.rating} ${parlor.reviewsLabel}",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }

      // Amenity tags
      Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        parlor.amenities.forEach { tag ->
          val isSpecial = tag.contains("Special") || tag.contains("Cone")
          val isVegan = tag.contains("Vegan")
          val icon =
            when {
              tag.contains("Dine") -> Icons.Filled.TableRestaurant
              tag.contains("Drive") -> Icons.Filled.DirectionsCar
              tag.contains("Special") -> Icons.Filled.AutoAwesome
              tag.contains("Cone") -> Icons.Filled.Cookie
              tag.contains("Shakes") -> Icons.Filled.LocalBar
              tag.contains("Vegan") -> Icons.Filled.Eco
              else -> Icons.Filled.Storefront
            }
          Surface(
            shape = CircleShape,
            color =
              when {
                isSpecial -> extended.secondaryFixed
                isVegan -> extended.tertiaryFixed
                else -> extended.surfaceContainer
              },
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Icon(
                imageVector = icon,
                contentDescription = null,
                tint =
                  when {
                    isSpecial -> extended.onSecondaryFixed
                    isVegan -> extended.onTertiaryFixed
                    else -> MaterialTheme.colorScheme.primary
                  },
                modifier = Modifier.size(14.dp),
              )
              Text(
                text = tag,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (isSpecial || isVegan) FontWeight.Bold else FontWeight.SemiBold,
              )
            }
          }
        }
      }

      // Visual Flavor Thumbnail Strip (if image present)
      if (parlor.imageUrl != null) {
        Surface(
          shape = RoundedCornerShape(16.dp),
          color = extended.surfaceContainerLow,
          modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).clickable(onClick = onOrderFromHere),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            IceScreamImage(
              url = parlor.imageUrl,
              contentDescription = parlor.featuredTitle,
              modifier = Modifier.size(56.dp).clip(RoundedCornerShape(14.dp)),
            )
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = parlor.featuredTag,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
              )
              Text(
                text = parlor.featuredTitle,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
              Text(
                text = parlor.featuredSubtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            Icon(
              imageVector = Icons.Filled.ChevronRight,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.outline,
            )
          }
        }
      }

      // Action Buttons
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Button(
          onClick = if (index == 0) onSelectMyParlor else onOrderFromHere,
          shape = CircleShape,
          colors =
            ButtonDefaults.buttonColors(
              containerColor =
                if (isSelectedParlor && index == 0) TertiaryContainer
                else if (index <= 1) MaterialTheme.colorScheme.primaryContainer
                else extended.surfaceContainerLow,
              contentColor =
                if (index <= 1) Color.White else MaterialTheme.colorScheme.primary,
            ),
          modifier = Modifier.weight(1f).height(48.dp).testTag("parlor_action_${parlor.id}"),
        ) {
          Icon(
            imageVector =
              when {
                isSelectedParlor && index == 0 -> Icons.Filled.Check
                index == 0 -> Icons.Filled.Favorite
                index == 1 -> Icons.Filled.ShoppingBag
                else -> Icons.Filled.Storefront
              },
            contentDescription = null,
            modifier = Modifier.size(18.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text =
              when {
                isSelectedParlor && index == 0 -> "My Home Parlor"
                index == 0 -> "Set as My Parlor"
                index == 1 -> "Order from Here"
                else -> "View Parlor Menu"
              },
            style = MaterialTheme.typography.labelLarge,
          )
        }

        Surface(
          shape = CircleShape,
          color = extended.surfaceContainerLow,
          modifier =
            Modifier.height(48.dp)
              .clip(CircleShape)
              .clickable(onClick = onDirectionsClick)
              .testTag("parlor_directions_${parlor.id}"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Directions,
              contentDescription = "Directions",
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(20.dp),
            )
            if (index == 0) {
              Text(
                text = "Directions",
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
