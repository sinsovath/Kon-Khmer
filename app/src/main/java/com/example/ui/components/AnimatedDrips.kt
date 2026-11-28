package com.example.ui.components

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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Icecream
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.Primary
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.PrimaryFixed
import com.example.ui.theme.PrimaryFixedDim
import com.example.ui.theme.SecondaryContainer
import com.example.ui.theme.SecondaryFixed
import com.example.ui.theme.SecondaryFixedDim
import com.example.ui.theme.Tertiary
import com.example.ui.theme.TertiaryContainer
import com.example.ui.theme.TertiaryFixed
import com.example.ui.theme.iceScreamColors

/**
 * Animated organic melting vanilla cream frosting header used on the Splash Screen.
 */
@Composable
fun SplashMeltingFrostingCanopy(modifier: Modifier = Modifier) {
  val transition = rememberInfiniteTransition(label = "splash_drips")

  val waveScaleY by
    transition.animateFloat(
      initialValue = 1.0f,
      targetValue = 1.06f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(3000, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "waveScaleY",
    )

  val dripStretch1 by
    transition.animateFloat(
      initialValue = 1.0f,
      targetValue = 1.20f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(2300, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "dripStretch1",
    )

  val dripStretch2 by
    transition.animateFloat(
      initialValue = 1.0f,
      targetValue = 1.26f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(2700, delayMillis = 400, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "dripStretch2",
    )

  val dropFall1 by
    transition.animateFloat(
      initialValue = 0f,
      targetValue = 1f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(4200, easing = LinearEasing),
          repeatMode = RepeatMode.Restart,
        ),
      label = "dropFall1",
    )

  val dropFall2 by
    transition.animateFloat(
      initialValue = 0f,
      targetValue = 1f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(5000, delayMillis = 1600, easing = LinearEasing),
          repeatMode = RepeatMode.Restart,
        ),
      label = "dropFall2",
    )

  val sprinkleWobble by
    transition.animateFloat(
      initialValue = -4f,
      targetValue = 4f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(2000, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "sprinkleWobble",
    )

  Canvas(modifier = modifier.fillMaxWidth().height(160.dp)) {
    val w = size.width
    val baseH = 92.dp.toPx() * waveScaleY

    // Soft drop shadow layer
    val shadowPath = buildSplashIcingPath(w, baseH + 4.dp.toPx(), dripStretch1, dripStretch2)
    drawPath(path = shadowPath, color = Primary.copy(alpha = 0.16f))

    // Main creamy white frosting wave
    val icingPath = buildSplashIcingPath(w, baseH, dripStretch1, dripStretch2)
    drawPath(path = icingPath, color = Color.White)

    // Falling droplet 1 (~40% x)
    val drop1Alpha =
      when {
        dropFall1 < 0.15f -> dropFall1 / 0.15f
        dropFall1 > 0.80f -> (1f - dropFall1) / 0.20f
        else -> 0.95f
      }.coerceIn(0f, 1f)
    val drop1Y = (baseH * 0.88f) + dropFall1 * 68.dp.toPx()
    drawOval(
      color = Color.White.copy(alpha = drop1Alpha),
      topLeft = Offset(w * 0.40f - 5.dp.toPx(), drop1Y),
      size = Size(10.dp.toPx(), 13.dp.toPx()),
    )

    // Falling droplet 2 (~62.5% x)
    val drop2Alpha =
      when {
        dropFall2 < 0.20f -> dropFall2 / 0.20f
        dropFall2 > 0.82f -> (1f - dropFall2) / 0.18f
        else -> 0.92f
      }.coerceIn(0f, 1f)
    val drop2Y = (baseH * 0.86f) + dropFall2 * 76.dp.toPx()
    drawOval(
      color = Color.White.copy(alpha = drop2Alpha),
      topLeft = Offset(w * 0.625f - 4.dp.toPx(), drop2Y),
      size = Size(8.dp.toPx(), 11.dp.toPx()),
    )

    // Confetti sprinkles nestled in the frosting
    drawSprinklePill(
      center = Offset(w * 0.10f, 24.dp.toPx() + sprinkleWobble),
      angle = 14f,
      color = PrimaryContainer,
    )
    drawSprinklePill(
      center = Offset(w * 0.23f, 36.dp.toPx() - sprinkleWobble),
      angle = -42f,
      color = SecondaryContainer,
    )
    drawSprinklePill(
      center = Offset(w * 0.37f, 22.dp.toPx()),
      angle = -15f,
      color = Tertiary,
    )
    drawCircle(color = PrimaryFixedDim, radius = 4.dp.toPx(), center = Offset(w * 0.50f, 30.dp.toPx()))
    drawSprinklePill(
      center = Offset(w * 0.63f, 26.dp.toPx() + sprinkleWobble),
      angle = 40f,
      color = SecondaryFixedDim,
    )
    drawSprinklePill(
      center = Offset(w * 0.77f, 38.dp.toPx()),
      angle = -18f,
      color = PrimaryContainer,
    )
    drawSprinklePill(
      center = Offset(w * 0.90f, 24.dp.toPx() - sprinkleWobble),
      angle = 28f,
      color = TertiaryFixed,
    )
  }
}

private fun buildSplashIcingPath(
  width: Float,
  baseHeight: Float,
  drip1: Float,
  drip2: Float,
): Path {
  val sx = width / 400f
  val sy = baseHeight / 100f
  return Path().apply {
    moveTo(0f, 0f)
    lineTo(width, 0f)
    lineTo(width, 50f * sy)
    quadraticTo(380f * sx, 48f * sy, 370f * sx, 62f * sy)
    quadraticTo(360f * sx, 78f * sy, 350f * sx, 78f * sy)
    quadraticTo(340f * sx, 78f * sy, 330f * sx, 55f * sy)
    quadraticTo(320f * sx, 38f * sy, 300f * sx, 42f * sy)
    quadraticTo(285f * sx, 46f * sy, 275f * sx, 68f * sy)
    quadraticTo(262f * sx, 94f * sy * drip2, 250f * sx, 94f * sy * drip2)
    quadraticTo(238f * sx, 94f * sy * drip2, 230f * sx, 64f * sy)
    quadraticTo(224f * sx, 42f * sy, 205f * sx, 44f * sy)
    quadraticTo(190f * sx, 46f * sy, 182f * sx, 72f * sy)
    quadraticTo(174f * sx, 96f * sy * drip1, 160f * sx, 96f * sy * drip1)
    quadraticTo(148f * sx, 96f * sy * drip1, 140f * sx, 66f * sy)
    quadraticTo(134f * sx, 44f * sy, 115f * sx, 42f * sy)
    quadraticTo(95f * sx, 40f * sy, 85f * sx, 62f * sy)
    quadraticTo(75f * sx, 84f * sy, 62f * sx, 84f * sy)
    quadraticTo(50f * sx, 84f * sy, 42f * sx, 56f * sy)
    quadraticTo(35f * sx, 36f * sy, 18f * sx, 44f * sy)
    quadraticTo(6f * sx, 50f * sy, 0f, 55f * sy)
    close()
  }
}

/**
 * Animated two-layer melting cream canopy used on the Sign Up screen.
 */
@Composable
fun SignUpMeltingCanopy(modifier: Modifier = Modifier) {
  val transition = rememberInfiniteTransition(label = "signup_drip")
  val waveScale by
    transition.animateFloat(
      initialValue = 1.0f,
      targetValue = 1.07f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(2800, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "waveScale",
    )
  val dropOffset by
    transition.animateFloat(
      initialValue = 0f,
      targetValue = 1f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(4200, easing = LinearEasing),
          repeatMode = RepeatMode.Restart,
        ),
      label = "dropOffset",
    )

  Canvas(modifier = modifier.fillMaxWidth().height(76.dp)) {
    val w = size.width
    val sx = w / 390f
    val sy = (64.dp.toPx() * waveScale) / 64f

    val path =
      Path().apply {
        moveTo(0f, 0f)
        lineTo(w, 0f)
        lineTo(w, 18f * sy)
        cubicTo(365f * sx, 18f * sy, 358f * sx, 34f * sy, 340f * sx, 34f * sy)
        cubicTo(324f * sx, 34f * sy, 318f * sx, 16f * sy, 295f * sx, 16f * sy)
        cubicTo(275f * sx, 16f * sy, 268f * sx, 46f * sy, 245f * sx, 46f * sy)
        cubicTo(225f * sx, 46f * sy, 220f * sx, 20f * sy, 198f * sx, 20f * sy)
        cubicTo(175f * sx, 20f * sy, 168f * sx, 52f * sy, 144f * sx, 52f * sy)
        cubicTo(120f * sx, 52f * sy, 112f * sx, 22f * sy, 88f * sx, 22f * sy)
        cubicTo(68f * sx, 22f * sy, 62f * sx, 38f * sy, 42f * sx, 38f * sy)
        cubicTo(26f * sx, 38f * sy, 20f * sx, 18f * sy, 0f, 18f * sy)
        close()
      }

    drawPath(path = path, color = Color.White)

    // Falling droplet
    val alpha = (1f - dropOffset).coerceIn(0f, 0.9f)
    drawCircle(
      color = Color.White.copy(alpha = alpha),
      radius = 5.dp.toPx(),
      center = Offset(w * 0.37f, 44.dp.toPx() + dropOffset * 28.dp.toPx()),
    )

    // Sprinkles
    drawSprinklePill(Offset(36.dp.toPx(), 14.dp.toPx()), -15f, SecondaryContainer)
    drawSprinklePill(Offset(132.dp.toPx(), 10.dp.toPx()), 25f, TertiaryContainer)
    drawSprinklePill(Offset(w - 110.dp.toPx(), 14.dp.toPx()), -20f, PrimaryContainer)
    drawSprinklePill(Offset(w - 36.dp.toPx(), 10.dp.toPx()), 18f, SecondaryFixedDim)
  }
}

/**
 * Top App Bar + Animated Double-Layer Melting Vanilla-Strawberry Drips (matches Home & tab screens).
 */
@Composable
fun IceScreamTopHeader(
  subtitle: String,
  avatarUrl: String,
  cartCount: Int,
  showAnimatedDrips: Boolean,
  onLogoClick: () -> Unit,
  onCartClick: () -> Unit,
  onNotificationsClick: () -> Unit,
  onProfileClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors

  Box(modifier = modifier.fillMaxWidth()) {
    if (showAnimatedDrips) {
      HomeAnimatedDripBackdrop(
        modifier = Modifier.fillMaxWidth().height(116.dp).align(Alignment.TopCenter)
      )
    } else {
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .height(68.dp)
            .windowInsetsPadding(WindowInsets.statusBars)
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.92f))
      )
    }

    Row(
      modifier =
        Modifier.fillMaxWidth()
          .windowInsetsPadding(WindowInsets.statusBars)
          .height(64.dp)
          .padding(horizontal = 20.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      // Brand Emblem & Title
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable(onClick = onLogoClick),
      ) {
        Box(
          modifier =
            Modifier.size(44.dp)
              .clip(CircleShape)
              .background(extended.surfaceContainer.copy(alpha = 0.92f))
              .border(1.dp, Color.White.copy(alpha = 0.7f), CircleShape),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Filled.Icecream,
            contentDescription = "Ice Scream Logo",
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp),
          )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column {
          Text(
            text = "Ice Scream",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.ExtraBold,
          )
          Text(
            text = subtitle,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      // Right Actions: Bag badge, Notifications, Profile Avatar
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Box(
          modifier =
            Modifier.size(44.dp)
              .clip(CircleShape)
              .background(extended.surfaceContainerLow.copy(alpha = 0.92f))
              .border(1.dp, Color.White.copy(alpha = 0.65f), CircleShape)
              .clickable(onClick = onCartClick)
              .testTag("header_cart_button"),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Outlined.ShoppingBag,
            contentDescription = "My Sweet Bag",
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(21.dp),
          )
          if (cartCount > 0) {
            Box(
              modifier =
                Modifier.align(Alignment.TopEnd)
                  .offset(x = (-3).dp, y = 4.dp)
                  .size(18.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.primaryContainer),
              contentAlignment = Alignment.Center,
            ) {
              Text(
                text = cartCount.toString(),
                color = Color.White,
                fontSize = 10.sp,
                fontWeight = FontWeight.ExtraBold,
              )
            }
          }
        }

        Box(
          modifier =
            Modifier.size(44.dp)
              .clip(CircleShape)
              .background(extended.surfaceContainerLow.copy(alpha = 0.92f))
              .border(1.dp, Color.White.copy(alpha = 0.65f), CircleShape)
              .clickable(onClick = onNotificationsClick)
              .testTag("header_notifications_button"),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Outlined.Notifications,
            contentDescription = "Notifications",
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(22.dp),
          )
        }

        Box(
          modifier =
            Modifier.size(44.dp)
              .clip(CircleShape)
              .background(extended.surfaceContainerLow.copy(alpha = 0.92f))
              .border(1.dp, Color.White.copy(alpha = 0.65f), CircleShape)
              .clickable(onClick = onProfileClick)
              .testTag("header_profile_button"),
          contentAlignment = Alignment.Center,
        ) {
          IceScreamImage(
            url = avatarUrl,
            contentDescription = "Profile",
            modifier =
              Modifier.size(34.dp)
                .clip(CircleShape)
                .border(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f), CircleShape),
          )
        }
      }
    }
  }
}

@Composable
private fun HomeAnimatedDripBackdrop(modifier: Modifier = Modifier) {
  val transition = rememberInfiniteTransition(label = "home_drips")

  val frontStretch by
    transition.animateFloat(
      initialValue = 1.0f,
      targetValue = 1.13f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(2600, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "frontStretch",
    )

  val backStretch by
    transition.animateFloat(
      initialValue = 1.0f,
      targetValue = 1.18f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(3200, delayMillis = 500, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "backStretch",
    )

  val drop1 by
    transition.animateFloat(
      initialValue = 0f,
      targetValue = 1f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(3600, easing = LinearEasing),
          repeatMode = RepeatMode.Restart,
        ),
      label = "drop1",
    )

  val drop2 by
    transition.animateFloat(
      initialValue = 0f,
      targetValue = 1f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(4400, delayMillis = 1200, easing = LinearEasing),
          repeatMode = RepeatMode.Restart,
        ),
      label = "drop2",
    )

  val sprinkleFloat by
    transition.animateFloat(
      initialValue = -2.5f,
      targetValue = 2.5f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(2200, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "sprinkleFloat",
    )

  Canvas(modifier = modifier) {
    val w = size.width
    val sx = w / 420f

    // Back strawberry icing layer
    val backSy = (size.height / 110f) * backStretch
    val backPath =
      Path().apply {
        moveTo(0f, 0f)
        lineTo(w, 0f)
        lineTo(w, 52f * backSy)
        cubicTo(395f * sx, 52f * backSy, 388f * sx, 78f * backSy, 372f * sx, 78f * backSy)
        cubicTo(358f * sx, 78f * backSy, 350f * sx, 56f * backSy, 332f * sx, 56f * backSy)
        cubicTo(314f * sx, 56f * backSy, 308f * sx, 86f * backSy, 288f * sx, 86f * backSy)
        cubicTo(270f * sx, 86f * backSy, 264f * sx, 60f * backSy, 248f * sx, 60f * backSy)
        cubicTo(232f * sx, 60f * backSy, 224f * sx, 94f * backSy, 204f * sx, 94f * backSy)
        cubicTo(184f * sx, 94f * backSy, 178f * sx, 64f * backSy, 160f * sx, 64f * backSy)
        cubicTo(142f * sx, 64f * backSy, 136f * sx, 88f * backSy, 116f * sx, 88f * backSy)
        cubicTo(98f * sx, 88f * backSy, 92f * sx, 58f * backSy, 72f * sx, 58f * backSy)
        cubicTo(52f * sx, 58f * backSy, 46f * sx, 80f * backSy, 28f * sx, 80f * backSy)
        cubicTo(14f * sx, 80f * backSy, 8f * sx, 56f * backSy, 0f, 56f * backSy)
        close()
      }
    drawPath(
      path = backPath,
      brush =
        Brush.linearGradient(
          colors = listOf(PrimaryFixed, PrimaryFixedDim, Color(0xFFFFE0EA)),
          start = Offset.Zero,
          end = Offset(w, size.height),
        ),
      alpha = 0.88f,
    )

    // Front rich vanilla-strawberry melting cream drip
    val frontSy = (size.height / 110f) * frontStretch
    val frontPath =
      Path().apply {
        moveTo(0f, 0f)
        lineTo(w, 0f)
        lineTo(w, 44f * frontSy)
        cubicTo(402f * sx, 44f * frontSy, 394f * sx, 66f * frontSy, 380f * sx, 66f * frontSy)
        cubicTo(366f * sx, 66f * frontSy, 360f * sx, 48f * frontSy, 344f * sx, 48f * frontSy)
        cubicTo(328f * sx, 48f * frontSy, 322f * sx, 76f * frontSy, 304f * sx, 76f * frontSy)
        cubicTo(288f * sx, 76f * frontSy, 282f * sx, 50f * frontSy, 264f * sx, 50f * frontSy)
        cubicTo(246f * sx, 50f * frontSy, 238f * sx, 88f * frontSy, 218f * sx, 88f * frontSy)
        cubicTo(198f * sx, 88f * frontSy, 192f * sx, 52f * frontSy, 174f * sx, 52f * frontSy)
        cubicTo(156f * sx, 52f * frontSy, 148f * sx, 82f * frontSy, 130f * sx, 82f * frontSy)
        cubicTo(112f * sx, 82f * frontSy, 106f * sx, 54f * frontSy, 88f * sx, 54f * frontSy)
        cubicTo(72f * sx, 54f * frontSy, 64f * sx, 74f * frontSy, 46f * sx, 74f * frontSy)
        cubicTo(30f * sx, 74f * frontSy, 22f * sx, 46f * frontSy, 0f, 46f * frontSy)
        close()
      }
    drawPath(
      path = frontPath,
      brush =
        Brush.linearGradient(
          colors = listOf(Color.White, Color(0xFFFFF0F3), Color(0xFFFFE8EF), PrimaryFixed),
          start = Offset.Zero,
          end = Offset(w, size.height * 0.9f),
        ),
    )

    // Falling sweet droplets
    val d1Alpha = (1f - drop1).coerceIn(0f, 0.9f)
    drawOval(
      color = PrimaryFixedDim.copy(alpha = d1Alpha),
      topLeft = Offset(130f * sx, 76f * frontSy + drop1 * 32.dp.toPx()),
      size = Size(9.dp.toPx(), 12.dp.toPx()),
    )

    val d2Alpha = (1f - drop2).coerceIn(0f, 0.9f)
    drawOval(
      color = PrimaryContainer.copy(alpha = d2Alpha),
      topLeft = Offset(218f * sx, 82f * frontSy + drop2 * 36.dp.toPx()),
      size = Size(10.dp.toPx(), 14.dp.toPx()),
    )

    // Sprinkles scattered in dripping glaze
    drawSprinklePill(Offset(28.dp.toPx(), 12.dp.toPx() + sprinkleFloat), -25f, SecondaryContainer)
    drawSprinklePill(Offset(96.dp.toPx(), 20.dp.toPx() - sprinkleFloat), 35f, PrimaryContainer)
    drawSprinklePill(Offset(192.dp.toPx(), 14.dp.toPx() + sprinkleFloat), -12f, TertiaryContainer)
    drawSprinklePill(Offset(w * 0.68f, 22.dp.toPx() - sprinkleFloat), 40f, SecondaryFixedDim)
    drawSprinklePill(Offset(w - 46.dp.toPx(), 12.dp.toPx() + sprinkleFloat), -30f, Primary)
  }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawSprinklePill(
  center: Offset,
  angle: Float,
  color: Color,
  widthDp: Dp = 14.dp,
  heightDp: Dp = 5.5.dp,
) {
  val pw = widthDp.toPx()
  val ph = heightDp.toPx()
  rotate(degrees = angle, pivot = center) {
    drawRoundRect(
      color = color,
      topLeft = Offset(center.x - pw / 2f, center.y - ph / 2f),
      size = Size(pw, ph),
      cornerRadius = CornerRadius(ph / 2f, ph / 2f),
    )
  }
}

@Composable
fun FloatingSprinklesBackdrop(modifier: Modifier = Modifier) {
  val transition = rememberInfiniteTransition(label = "bg_sprinkles")
  val drift by
    transition.animateFloat(
      initialValue = -5f,
      targetValue = 5f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(3400, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "drift",
    )

  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height
    drawSprinklePill(Offset(w * 0.12f, h * 0.16f + drift), 25f, SecondaryFixed, 20.dp, 7.dp)
    drawSprinklePill(Offset(w * 0.88f, h * 0.24f - drift), -30f, TertiaryFixed, 18.dp, 6.dp)
    drawCircle(color = PrimaryFixed, radius = 6.dp.toPx(), center = Offset(w * 0.14f, h * 0.38f))
    drawSprinklePill(Offset(w * 0.84f, h * 0.68f + drift), 40f, SecondaryContainer, 20.dp, 7.dp)
    drawSprinklePill(Offset(w * 0.18f, h * 0.78f - drift), -20f, Color(0xFF54DDB4), 16.dp, 6.dp)
    drawCircle(
      color = Color.White.copy(alpha = 0.75f),
      radius = 4.5.dp.toPx(),
      center = Offset(w * 0.80f, h * 0.34f),
    )
  }
}
