package com.example.ui.screens

import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Icecream
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.SentimentVerySatisfied
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.FloatingSprinklesBackdrop
import com.example.ui.components.SplashMeltingFrostingCanopy
import com.example.ui.theme.PrimaryFixed
import com.example.ui.theme.SecondaryContainer
import com.example.ui.theme.SecondaryFixed
import com.example.ui.theme.SplashPinkBottom
import com.example.ui.theme.SplashPinkMid
import com.example.ui.theme.SplashPinkTop
import com.example.ui.theme.TertiaryFixed

@Composable
fun SplashScreen(
  onGetScooping: () -> Unit,
  onSignInClick: () -> Unit,
  onParlorClick: () -> Unit,
) {
  val transition = rememberInfiniteTransition(label = "splash_anim")

  val logoFloatY by
    transition.animateFloat(
      initialValue = 0f,
      targetValue = -8f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(2000, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "logoFloatY",
    )

  val ctaScale by
    transition.animateFloat(
      initialValue = 1.0f,
      targetValue = 1.025f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(1400, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "ctaScale",
    )

  val pingAlpha by
    transition.animateFloat(
      initialValue = 0.9f,
      targetValue = 0.25f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(1100, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "pingAlpha",
    )

  Box(
    modifier =
      Modifier.fillMaxSize()
        .background(
          Brush.verticalGradient(
            colors = listOf(SplashPinkTop, SplashPinkMid, SplashPinkBottom)
          )
        )
  ) {
    // Floating background sprinkles & ambient glow
    FloatingSprinklesBackdrop(modifier = Modifier.fillMaxSize())

    // Animated melting vanilla cream frosting header
    SplashMeltingFrostingCanopy(modifier = Modifier.align(Alignment.TopCenter))

    Column(
      modifier =
        Modifier.fillMaxSize()
          .windowInsetsPadding(WindowInsets.statusBars)
          .windowInsetsPadding(WindowInsets.navigationBars)
          .padding(horizontal = 20.dp, vertical = 20.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.SpaceBetween,
    ) {
      // Top floating status & store locator shortcut
      Row(
        modifier = Modifier.fillMaxWidth().padding(top = 18.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Surface(
          shape = CircleShape,
          color = Color.White.copy(alpha = 0.22f),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Box(
              modifier =
                Modifier.size(8.dp)
                  .alpha(pingAlpha)
                  .clip(CircleShape)
                  .background(TertiaryFixed)
            )
            Text(
              text = "PARLOR FRESH",
              style = MaterialTheme.typography.labelSmall,
              color = Color.White,
              fontWeight = FontWeight.Bold,
              letterSpacing = 0.8.sp,
            )
          }
        }

        Box(
          modifier =
            Modifier.size(48.dp)
              .clip(CircleShape)
              .background(Color.White.copy(alpha = 0.22f))
              .clickable(onClick = onParlorClick)
              .testTag("splash_parlor_button"),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Filled.Storefront,
            contentDescription = "Find a Parlor",
            tint = Color.White,
            modifier = Modifier.size(20.dp),
          )
        }
      }

      // Center Hero Artwork + Tagline + Flavor Teasers
      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(horizontal = 8.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          // Soft white glow aura behind logo
          Box(
            modifier =
              Modifier.size(210.dp)
                .clip(CircleShape)
                .background(
                  Brush.radialGradient(
                    colors = listOf(Color.White.copy(alpha = 0.35f), Color.Transparent)
                  )
                )
          )

          Image(
            painter = painterResource(id = R.drawable.img_ice_scream_logo),
            contentDescription = "Ice Scream artisanal branding logo",
            contentScale = ContentScale.Fit,
            modifier =
              Modifier.width(265.dp)
                .height(180.dp)
                .offset(y = logoFloatY.dp),
          )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Tagline pill
        Surface(
          shape = CircleShape,
          color = Color.White.copy(alpha = 0.22f),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Box(
              modifier = Modifier.size(24.dp).clip(CircleShape).background(Color.White),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.SentimentVerySatisfied,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp),
              )
            }
            Text(
              text = "HAPPINESS IN EVERY SCOOP",
              style = MaterialTheme.typography.labelLarge,
              color = Color.White,
              fontWeight = FontWeight.ExtraBold,
              letterSpacing = 0.6.sp,
            )
          }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // Flavor Preview Teaser Pill Carousel
        Row(
          modifier = Modifier.horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          FlavorTeaserChip(label = "Bubblegum Pink", dotColor = SecondaryFixed)
          FlavorTeaserChip(label = "Mango Sunshine", dotColor = SecondaryContainer)
          FlavorTeaserChip(label = "Mint Choc", dotColor = TertiaryFixed)
        }
      }

      // Bottom Actions
      Column(
        modifier = Modifier.widthIn(max = 400.dp).fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Button(
          onClick = onGetScooping,
          shape = CircleShape,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = Color.White,
              contentColor = MaterialTheme.colorScheme.primary,
            ),
          elevation = ButtonDefaults.buttonElevation(defaultElevation = 10.dp),
          modifier =
            Modifier.fillMaxWidth()
              .height(56.dp)
              .scale(ctaScale)
              .shadow(16.dp, CircleShape, ambientColor = PrimaryFixed, spotColor = Color(0xFFBA0659))
              .testTag("btn_get_scooping"),
        ) {
          Text(
            text = "Get Scooping",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold,
          )
          Spacer(modifier = Modifier.width(8.dp))
          Icon(
            imageVector = Icons.Filled.Icecream,
            contentDescription = null,
            modifier = Modifier.size(22.dp),
          )
        }

        Row(
          modifier =
            Modifier.fillMaxWidth()
              .height(48.dp)
              .clip(CircleShape)
              .clickable(onClick = onSignInClick)
              .testTag("btn_splash_signin"),
          horizontalArrangement = Arrangement.Center,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "Sign in with Phone or Email",
            style = MaterialTheme.typography.labelLarge,
            color = Color.White,
            fontWeight = FontWeight.Bold,
          )
          Spacer(modifier = Modifier.width(6.dp))
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(16.dp),
          )
        }

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.LocalShipping,
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.78f),
            modifier = Modifier.size(14.dp),
          )
          Text(
            text = "Chilled delivery in under 25 minutes",
            style = MaterialTheme.typography.labelSmall,
            color = Color.White.copy(alpha = 0.80f),
          )
        }
      }
    }
  }
}

@Composable
private fun FlavorTeaserChip(label: String, dotColor: Color) {
  Surface(
    shape = CircleShape,
    color = Color.White.copy(alpha = 0.28f),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      Box(modifier = Modifier.size(7.dp).clip(CircleShape).background(dotColor))
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = Color.White,
        fontWeight = FontWeight.SemiBold,
      )
    }
  }
}
