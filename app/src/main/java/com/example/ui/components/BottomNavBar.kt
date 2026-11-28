package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Loyalty
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Loyalty
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.iceScreamColors

enum class MainTab(
  val route: String,
  val label: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
) {
  HOME("home", "Home", Icons.Filled.Home, Icons.Outlined.Home),
  PARLORS("parlors", "Parlors", Icons.Filled.Storefront, Icons.Outlined.Storefront),
  BAG("cart", "Bag", Icons.Filled.ShoppingBag, Icons.Outlined.ShoppingBag),
  REWARDS("rewards", "Rewards", Icons.Filled.Loyalty, Icons.Outlined.Loyalty),
  TRACK("tracker", "Track", Icons.Filled.LocalShipping, Icons.Outlined.LocalShipping),
}

@Composable
fun IceScreamBottomNavBar(
  currentRoute: String?,
  cartItemCount: Int,
  onSelectTab: (MainTab) -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors

  Surface(
    modifier =
      modifier
        .fillMaxWidth()
        .shadow(elevation = 16.dp, ambientColor = PrimaryContainer.copy(alpha = 0.2f), spotColor = PrimaryContainer.copy(alpha = 0.2f)),
    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
    tonalElevation = 3.dp,
  ) {
    Row(
      modifier =
        Modifier.fillMaxWidth()
          .windowInsetsPadding(WindowInsets.navigationBars)
          .height(74.dp)
          .padding(horizontal = 8.dp),
      horizontalArrangement = Arrangement.SpaceAround,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      MainTab.entries.forEach { tab ->
        val selected = currentRoute == tab.route
        val tint =
          if (selected) MaterialTheme.colorScheme.primary
          else MaterialTheme.colorScheme.onSurfaceVariant

        Column(
          modifier =
            Modifier.clip(RoundedCornerShape(24.dp))
              .clickable { onSelectTab(tab) }
              .padding(horizontal = 12.dp, vertical = 6.dp)
              .testTag("nav_${tab.route}"),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.Center,
        ) {
          Box(
            modifier =
              Modifier.clip(RoundedCornerShape(16.dp))
                .background(if (selected) extended.primaryFixed.copy(alpha = 0.65f) else Color.Transparent)
                .padding(horizontal = 12.dp, vertical = 4.dp),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
              contentDescription = tab.label,
              tint = tint,
              modifier = Modifier.size(23.dp),
            )
            if (tab == MainTab.BAG && cartItemCount > 0) {
              Box(
                modifier =
                  Modifier.align(Alignment.TopEnd)
                    .offset(x = 6.dp, y = (-3).dp)
                    .size(16.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
              ) {
                Text(
                  text = cartItemCount.toString(),
                  color = Color.White,
                  fontSize = 9.sp,
                  fontWeight = FontWeight.ExtraBold,
                )
              }
            }
          }
          Text(
            text = tab.label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
            color = tint,
          )
        }
      }
    }
  }
}
