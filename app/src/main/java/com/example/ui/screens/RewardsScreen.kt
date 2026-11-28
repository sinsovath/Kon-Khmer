package com.example.ui.screens

import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BakeryDining
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Icecream
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material.icons.filled.TakeoutDining
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WorkspacePremium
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.IceScreamImages
import com.example.model.ClubBadge
import com.example.model.RewardItem
import com.example.ui.components.IceScreamImage
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.RewardsHeroMid
import com.example.ui.theme.SecondaryContainer
import com.example.ui.theme.iceScreamColors
import com.example.viewmodel.IceScreamUiState
import java.util.Locale
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun RewardsScreen(
  uiState: IceScreamUiState,
  onSpinWheel: () -> Unit,
  onRedeemReward: (RewardItem) -> Unit,
  onShowToast: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors
  val clipboardManager = LocalClipboardManager.current
  val coroutineScope = rememberCoroutineScope()

  var showQrModal by remember { mutableStateOf(false) }
  var isSpinning by remember { mutableStateOf(false) }
  var copiedCode by remember { mutableStateOf(false) }

  val pointsGoal = 500
  val points = uiState.profile.sweetPoints
  val pointsLeft = (pointsGoal - points).coerceAtLeast(0)
  val progressFraction = (points.toFloat() / pointsGoal.toFloat()).coerceIn(0.05f, 1f)
  val dollarValue = String.format(Locale.US, "$%.2f", points * 0.05)

  val pulseTransition = rememberInfiniteTransition(label = "rewards_pulse")
  val pulseDotAlpha by
    pulseTransition.animateFloat(
      initialValue = 1.0f,
      targetValue = 0.25f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(900, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "pulseDotAlpha",
    )

  LazyColumn(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface),
    contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
    verticalArrangement = Arrangement.spacedBy(20.dp),
  ) {
    // Gamified Member Loyalty Hero Card
    item {
      Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
        Surface(
          shape = RoundedCornerShape(32.dp),
          shadowElevation = 10.dp,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Box(
            modifier =
              Modifier.fillMaxWidth()
                .background(
                  Brush.linearGradient(
                    colors =
                      listOf(
                        PrimaryContainer,
                        RewardsHeroMid,
                        SecondaryContainer,
                      )
                  )
                )
                .padding(20.dp)
          ) {
            // Watermark icecream icon
            Icon(
              imageVector = Icons.Filled.Icecream,
              contentDescription = null,
              tint = Color.White.copy(alpha = 0.16f),
              modifier = Modifier.align(Alignment.BottomEnd).size(120.dp),
            )

            Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
              // Top Profile & In-Parlor QR button
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                  Box(modifier = Modifier.size(48.dp)) {
                    IceScreamImage(
                      url = uiState.profile.avatarUrl,
                      contentDescription = uiState.profile.name,
                      modifier =
                        Modifier.fillMaxSize()
                          .clip(CircleShape)
                          .border(2.dp, Color.White.copy(alpha = 0.8f), CircleShape),
                    )
                    Box(
                      modifier =
                        Modifier.align(Alignment.BottomEnd)
                          .size(18.dp)
                          .clip(CircleShape)
                          .background(MaterialTheme.colorScheme.secondaryContainer),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.size(11.dp),
                      )
                    }
                  }

                  Column {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                      Text(
                        text = uiState.profile.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                      )
                      Icon(
                        imageVector = Icons.Filled.Verified,
                        contentDescription = null,
                        tint = Color(0xFFFEF08A),
                        modifier = Modifier.size(16.dp),
                      )
                    }
                    Surface(
                      shape = CircleShape,
                      color = Color.White.copy(alpha = 0.22f),
                    ) {
                      Text(
                        text = uiState.profile.tierName.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                      )
                    }
                  }
                }

                Surface(
                  shape = CircleShape,
                  color = Color.White,
                  shadowElevation = 4.dp,
                  modifier =
                    Modifier.clip(CircleShape)
                      .clickable { showQrModal = true }
                      .testTag("btn_in_parlor_qr"),
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.QrCode2,
                      contentDescription = "Open In-Store QR",
                      tint = MaterialTheme.colorScheme.primary,
                      modifier = Modifier.size(18.dp),
                    )
                    Text(
                      text = "In-Parlor QR",
                      style = MaterialTheme.typography.labelSmall,
                      fontWeight = FontWeight.Bold,
                      color = MaterialTheme.colorScheme.primary,
                    )
                  }
                }
              }

              // Points Metric Centerpiece
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom,
              ) {
                Column {
                  Text(
                    text = "TOTAL BALANCE",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.85f),
                  )
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                  ) {
                    Text(
                      text = points.toString(),
                      style = MaterialTheme.typography.displayMedium,
                      fontWeight = FontWeight.ExtraBold,
                      color = Color.White,
                    )
                    Column {
                      Text(
                        text = "Sweet Pts",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color(0xFFFEF9C3),
                      )
                      Text(
                        text = "~$dollarValue value",
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 10.sp,
                        color = Color.White.copy(alpha = 0.85f),
                      )
                    }
                  }
                }

                Surface(
                  shape = CircleShape,
                  color = Color.Black.copy(alpha = 0.18f),
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.AutoAwesome,
                      contentDescription = null,
                      tint = extended.secondaryFixedDim,
                      modifier = Modifier.size(16.dp),
                    )
                    Text(
                      text = "+${uiState.profile.pendingPoints} pts pending",
                      style = MaterialTheme.typography.labelSmall,
                      fontWeight = FontWeight.Bold,
                      color = Color.White,
                    )
                  }
                }
              }

              // Candy Fill Progress Gauge
              Column(
                modifier =
                  Modifier.fillMaxWidth()
                    .background(Color.White.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.TakeoutDining,
                      contentDescription = null,
                      tint = Color.White,
                      modifier = Modifier.size(14.dp),
                    )
                    Text(
                      text = "Free Artisan Pint Reward",
                      style = MaterialTheme.typography.labelSmall,
                      color = Color.White,
                    )
                  }
                  Text(
                    text = if (pointsLeft > 0) "$pointsLeft pts left" else "Unlocked!",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFEF9C3),
                  )
                }

                Box(
                  modifier =
                    Modifier.fillMaxWidth()
                      .height(14.dp)
                      .clip(CircleShape)
                      .background(Color.Black.copy(alpha = 0.22f))
                      .padding(2.dp)
                ) {
                  Box(
                    modifier =
                      Modifier.fillMaxWidth(progressFraction)
                        .fillMaxHeight()
                        .clip(CircleShape)
                        .background(
                          Brush.horizontalGradient(
                            colors = listOf(extended.secondaryFixed, SecondaryContainer, Color.White)
                          )
                        )
                  )
                }

                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Text(
                    text = "Current: $points pts",
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.sp,
                    color = Color.White.copy(alpha = 0.8f),
                  )
                  Text(
                    text = "Goal: $pointsGoal pts",
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.sp,
                    color = Color.White.copy(alpha = 0.8f),
                  )
                }
              }
            }
          }
        }
      }
    }

    // Daily Churn Wheel
    item {
      Surface(
        shape = RoundedCornerShape(26.dp),
        color = extended.surfaceContainerLow,
        shadowElevation = 3.dp,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(14.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f),
          ) {
            Box(
              modifier =
                Modifier.size(48.dp)
                  .clip(CircleShape)
                  .background(extended.secondaryFixed),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.Casino,
                contentDescription = null,
                tint = extended.onSecondaryFixed,
                modifier = Modifier.size(26.dp),
              )
            }
            Column {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Text(
                  text = "Daily Churn Wheel",
                  style = MaterialTheme.typography.titleMedium,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                if (!uiState.wheelClaimed) {
                  Box(
                    modifier =
                      Modifier.size(8.dp)
                        .alpha(pulseDotAlpha)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                  )
                }
              }
              Text(
                text = "Spin to unlock free toppings or 2x points!",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }

          Spacer(modifier = Modifier.width(8.dp))

          Button(
            onClick = {
              if (!uiState.wheelClaimed && !isSpinning) {
                coroutineScope.launch {
                  isSpinning = true
                  delay(900)
                  isSpinning = false
                  onSpinWheel()
                }
              }
            },
            enabled = !uiState.wheelClaimed && !isSpinning,
            shape = CircleShape,
            colors =
              ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = Color.White,
                disabledContainerColor = extended.surfaceContainerHighest,
                disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
              ),
            modifier = Modifier.height(44.dp).testTag("btn_spin_wheel"),
          ) {
            Text(
              text =
                when {
                  isSpinning -> "Spinning..."
                  uiState.wheelClaimed -> "Claimed!"
                  else -> "Spin!"
                },
              style = MaterialTheme.typography.labelLarge,
            )
          }
        }
      }
    }

    // Redeem Sweet Points Gallery
    item {
      Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Column {
            Text(
              text = "Redeem Sweet Points",
              style = MaterialTheme.typography.headlineMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = "Tap to exchange your scoops instantly",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Text(
            text = "History",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier =
              Modifier.clip(CircleShape)
                .clickable { onShowToast("Earned +385 pts from 4 parlor orders") }
                .padding(horizontal = 8.dp, vertical = 4.dp),
          )
        }

        LazyRow(
          contentPadding = PaddingValues(horizontal = 20.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          items(uiState.rewards, key = { it.id }) { reward ->
            val unlocked = points >= reward.pointsCost
            val redeemed = reward.id in uiState.redeemedRewardIds

            Surface(
              shape = RoundedCornerShape(26.dp),
              color =
                if (unlocked) extended.surfaceContainerLowest else extended.surfaceContainerLow,
              shadowElevation = if (unlocked) 4.dp else 1.dp,
              modifier = Modifier.width(178.dp),
            ) {
              Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.SpaceBetween,
              ) {
                Box(
                  modifier =
                    Modifier.fillMaxWidth()
                      .height(112.dp)
                      .clip(RoundedCornerShape(16.dp))
                      .background(extended.surfaceContainer)
                ) {
                  IceScreamImage(
                    url = reward.imageUrl,
                    contentDescription = reward.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                  )

                  if (!unlocked) {
                    Box(
                      modifier =
                        Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.25f)),
                      contentAlignment = Alignment.Center,
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Lock,
                        contentDescription = "Locked",
                        tint = Color.White,
                        modifier = Modifier.size(28.dp),
                      )
                    }
                  }

                  Surface(
                    shape = CircleShape,
                    color =
                      if (unlocked) MaterialTheme.colorScheme.secondaryContainer
                      else MaterialTheme.colorScheme.inverseSurface,
                    modifier = Modifier.align(Alignment.TopEnd).padding(8.dp),
                  ) {
                    Text(
                      text = "${reward.pointsCost} Pts",
                      style = MaterialTheme.typography.labelSmall,
                      fontSize = 10.sp,
                      fontWeight = FontWeight.Bold,
                      color =
                        if (unlocked) MaterialTheme.colorScheme.onSecondaryContainer
                        else MaterialTheme.colorScheme.inverseOnSurface,
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                  }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                  text =
                    when {
                      redeemed -> "REDEEMED"
                      unlocked -> "AVAILABLE NOW"
                      reward.isVipExclusive -> "VIP CLUB EXCLUSIVE"
                      else -> "NEED ${reward.pointsCost - points} PTS"
                    },
                  style = MaterialTheme.typography.labelSmall,
                  fontSize = 10.sp,
                  fontWeight = FontWeight.Bold,
                  color =
                    if (unlocked) MaterialTheme.colorScheme.tertiary
                    else MaterialTheme.colorScheme.primary,
                )

                Text(
                  text = reward.title,
                  style = MaterialTheme.typography.titleMedium,
                  maxLines = 2,
                  overflow = TextOverflow.Ellipsis,
                )
                Text(
                  text = reward.subtitle,
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                  onClick = { onRedeemReward(reward) },
                  enabled = unlocked && !redeemed,
                  shape = CircleShape,
                  colors =
                    ButtonDefaults.buttonColors(
                      containerColor = MaterialTheme.colorScheme.primaryContainer,
                      contentColor = Color.White,
                      disabledContainerColor = extended.surfaceContainerHighest,
                      disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    ),
                  contentPadding = PaddingValues(vertical = 8.dp),
                  modifier = Modifier.fillMaxWidth().height(38.dp).testTag("redeem_${reward.id}"),
                ) {
                  Text(
                    text =
                      when {
                        redeemed -> "Claimed ✓"
                        unlocked -> "Redeem ${reward.pointsCost} Pts"
                        else -> "Locked ($points/${reward.pointsCost})"
                      },
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                  )
                }
              }
            }
          }
        }
      }
    }

    // Club Perks & Specials
    item {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Text(
          text = "Club Perks & Specials",
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )

        PerkRowCard(
          title = "Double Points Tuesday",
          badge = "TODAY",
          description = "Earn 2x Sweet Points on all waffle cones & sundaes.",
          icon = Icons.Filled.Bolt,
          iconBg = extended.primaryFixed,
          iconTint = MaterialTheme.colorScheme.primary,
          badgeBg = extended.secondaryFixed,
          badgeTint = extended.onSecondaryFixed,
          onClick = { onShowToast("Double Points Tuesday is active on your next order!") },
        )

        PerkRowCard(
          title = "Secret VIP Flavor Access",
          badge = "EARLY",
          description = "Honey Lavender Swirl available only to Gold Scoopers.",
          icon = Icons.Filled.LocalCafe,
          iconBg = extended.tertiaryFixed,
          iconTint = MaterialTheme.colorScheme.tertiary,
          badgeBg = extended.primaryFixed,
          badgeTint = MaterialTheme.colorScheme.primary,
          onClick = { onShowToast("Secret Flavor unlocked in Parlor Menu!") },
        )
      }
    }

    // Flavor Journey Badges 2x2 Grid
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
          Column {
            Text(
              text = "Flavor Journey Badges",
              style = MaterialTheme.typography.headlineMedium,
            )
            Text(
              text = "Collect moments & unlock secret toppings",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Surface(shape = CircleShape, color = extended.primaryFixed) {
            Text(
              text = "4 / 12 Unlocked",
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }
        }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          uiState.badges.chunked(2).forEach { rowBadges ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              rowBadges.forEach { badge ->
                BadgeTileCard(badge = badge, modifier = Modifier.weight(1f))
              }
            }
          }
        }
      }
    }

    // Refer a Sweet Tooth Feature Card
    item {
      Surface(
        shape = RoundedCornerShape(30.dp),
        shadowElevation = 4.dp,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
      ) {
        Column(
          modifier =
            Modifier.fillMaxWidth()
              .background(
                Brush.horizontalGradient(
                  colors = listOf(extended.surfaceContainer, extended.surfaceContainerHigh)
                )
              )
              .padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Celebration,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(22.dp),
            )
            Text(
              text = "Give $5, Get $5",
              style = MaterialTheme.typography.headlineMedium,
              color = MaterialTheme.colorScheme.primary,
              fontWeight = FontWeight.Bold,
            )
          }

          Text(
            text =
              buildAnnotatedString {
                append("Share your love of gelato! Friends get ")
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append("$5 off") }
                append(" their first scoop box, and you receive ")
                withStyle(
                  SpanStyle(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                  )
                ) {
                  append("+100 Sweet Points")
                }
                append(" when they order.")
              },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )

          Surface(
            shape = CircleShape,
            color = extended.surfaceContainerLowest,
            shadowElevation = 2.dp,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.Tag,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.size(18.dp),
                )
                Text(
                  text = uiState.profile.referralCode,
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.ExtraBold,
                  letterSpacing = 1.sp,
                )
              }

              Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primary,
                modifier =
                  Modifier.clip(CircleShape)
                    .clickable {
                      clipboardManager.setText(AnnotatedString(uiState.profile.referralCode))
                      copiedCode = true
                      onShowToast("Referral code ${uiState.profile.referralCode} copied! 🎉")
                    }
                    .testTag("btn_copy_referral"),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.ContentCopy,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(14.dp),
                  )
                  Text(
                    text = if (copiedCode) "Copied!" else "Copy",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                  )
                }
              }
            }
          }

          Button(
            onClick = {
              clipboardManager.setText(AnnotatedString("https://icescream.app/invite/${uiState.profile.referralCode}"))
              onShowToast("Invite link copied! Share with friends 🍦")
            },
            shape = CircleShape,
            colors =
              ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
              ),
            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("btn_share_invite"),
          ) {
            Icon(
              imageVector = Icons.Filled.Share,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Share Invite Link",
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.Bold,
            )
          }
        }
      }
    }
  }

  // In-Parlor QR Code Modal Dialog
  if (showQrModal) {
    Dialog(onDismissRequest = { showQrModal = false }) {
      Surface(
        shape = RoundedCornerShape(32.dp),
        color = extended.surfaceContainerLowest,
        shadowElevation = 12.dp,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(22.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
        ) {
          Box(modifier = Modifier.fillMaxWidth()) {
            Box(
              modifier =
                Modifier.align(Alignment.TopEnd)
                  .size(34.dp)
                  .clip(CircleShape)
                  .background(extended.surfaceContainer)
                  .clickable { showQrModal = false },
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.Close,
                contentDescription = "Close QR Pass",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp),
              )
            }
          }

          Box(
            modifier =
              Modifier.size(64.dp).clip(CircleShape).background(extended.primaryFixed),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.QrCodeScanner,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(32.dp),
            )
          }

          Spacer(modifier = Modifier.height(12.dp))

          Text(
            text = "${uiState.profile.name.substringBefore(" ")}'s Member Pass",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
          )
          Text(
            text = "Scan at the parlor terminal before paying to earn 2x points today!",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 4.dp),
          )

          Surface(
            shape = RoundedCornerShape(22.dp),
            color = extended.surfaceContainerLow,
            modifier = Modifier.padding(vertical = 18.dp),
          ) {
            Box(
              modifier =
                Modifier.padding(14.dp)
                  .size(190.dp)
                  .clip(RoundedCornerShape(16.dp))
                  .background(Color.Black)
                  .padding(4.dp)
            ) {
              IceScreamImage(
                url = IceScreamImages.QR_PASS,
                contentDescription = "In-Parlor QR Code",
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize(),
              )
            }
          }

          Text(
            text = "Refreshes in 1:45 min",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }
  }
}

@Composable
private fun PerkRowCard(
  title: String,
  badge: String,
  description: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  iconBg: Color,
  iconTint: Color,
  badgeBg: Color,
  badgeTint: Color,
  onClick: () -> Unit,
) {
  val extended = MaterialTheme.iceScreamColors
  Surface(
    shape = RoundedCornerShape(24.dp),
    color = extended.surfaceContainerLow,
    shadowElevation = 2.dp,
    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).clickable(onClick = onClick),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(14.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Box(
        modifier = Modifier.size(48.dp).clip(CircleShape).background(iconBg),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = iconTint,
          modifier = Modifier.size(24.dp),
        )
      }
      Column(modifier = Modifier.weight(1f)) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
          )
          Surface(shape = CircleShape, color = badgeBg) {
            Text(
              text = badge,
              style = MaterialTheme.typography.labelSmall,
              fontSize = 9.sp,
              fontWeight = FontWeight.Bold,
              color = badgeTint,
              modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
            )
          }
        }
        Text(
          text = description,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
        )
      }
      Box(
        modifier =
          Modifier.size(32.dp).clip(CircleShape).background(extended.surfaceContainer),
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

@Composable
private fun BadgeTileCard(badge: ClubBadge, modifier: Modifier = Modifier) {
  val extended = MaterialTheme.iceScreamColors
  val (icon, bgColor, iconTint) =
    when (badge.iconKey) {
      "military_tech" ->
        Triple(Icons.Filled.MilitaryTech, extended.secondaryFixed, extended.onSecondaryFixed)
      "bedtime" ->
        Triple(Icons.Filled.Bedtime, extended.primaryFixed, MaterialTheme.colorScheme.primary)
      "bakery_dining" ->
        Triple(Icons.Filled.BakeryDining, extended.tertiaryFixed, MaterialTheme.colorScheme.tertiary)
      else ->
        Triple(Icons.Filled.WorkspacePremium, extended.surfaceContainerHigh, MaterialTheme.colorScheme.primary)
    }

  Surface(
    shape = RoundedCornerShape(24.dp),
    color = extended.surfaceContainerLowest,
    shadowElevation = 3.dp,
    modifier = modifier,
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(14.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Box(
        modifier = Modifier.size(56.dp).clip(CircleShape).background(bgColor),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = badge.title,
          tint = iconTint,
          modifier = Modifier.size(28.dp),
        )
      }
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = badge.title,
        style = MaterialTheme.typography.titleMedium,
        textAlign = TextAlign.Center,
      )
      Text(
        text = badge.subtitle,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
      )
      Spacer(modifier = Modifier.height(10.dp))

      if (badge.progressFraction != null) {
        Box(
          modifier =
            Modifier.fillMaxWidth()
              .height(6.dp)
              .clip(CircleShape)
              .background(extended.surfaceContainer)
        ) {
          Box(
            modifier =
              Modifier.fillMaxWidth(badge.progressFraction)
                .fillMaxHeight()
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondaryContainer)
          )
        }
      } else {
        Surface(
          shape = CircleShape,
          color = extended.tertiaryFixed.copy(alpha = 0.4f),
        ) {
          Text(
            text = badge.statusText,
            style = MaterialTheme.typography.labelSmall,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.tertiary,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
          )
        }
      }
    }
  }
}
