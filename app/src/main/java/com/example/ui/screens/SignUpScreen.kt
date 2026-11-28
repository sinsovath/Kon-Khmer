package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AlternateEmail
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.SignUpMeltingCanopy
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.SecondaryContainer
import com.example.ui.theme.TertiaryContainer
import com.example.ui.theme.iceScreamColors
import kotlinx.coroutines.delay

@Composable
fun SignUpScreen(
  onCompleteAuth: (name: String, email: String, phone: String) -> Unit,
  onSkipToMenu: () -> Unit,
  onBackClick: () -> Unit,
) {
  val extended = MaterialTheme.iceScreamColors
  var isGmailMode by remember { mutableStateOf(true) }
  var isLoginMode by remember { mutableStateOf(false) }

  var email by remember { mutableStateOf("emma.cone@gmail.com") }
  var password by remember { mutableStateOf("ChocoBerry2024!") }
  var showPassword by remember { mutableStateOf(false) }

  var selectedDialCode by remember { mutableStateOf("🇺🇸 +1") }
  var showDialDropdown by remember { mutableStateOf(false) }
  var phone by remember { mutableStateOf("(555) 839-4402") }
  val otpDigits = remember { mutableStateListOf("7", "2", "9", "", "", "") }
  val otpFocusRequesters = remember { List(6) { FocusRequester() } }
  var countdownSeconds by remember { mutableIntStateOf(45) }
  var smsSentFeedback by remember { mutableStateOf(false) }

  var agreedToTerms by remember { mutableStateOf(true) }
  var validationError by remember { mutableStateOf<String?>(null) }

  LaunchedEffect(isGmailMode, countdownSeconds) {
    if (!isGmailMode && countdownSeconds > 0) {
      delay(1000L)
      countdownSeconds--
    }
  }

  val logoFloatTransition = rememberInfiniteTransition(label = "signup_logo_float")
  val logoOffset by
    logoFloatTransition.animateFloat(
      initialValue = 0f,
      targetValue = -5f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(2000, easing = EaseInOutSine),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "logoOffset",
    )

  Column(
    modifier =
      Modifier.fillMaxSize()
        .background(MaterialTheme.colorScheme.surface)
        .windowInsetsPadding(WindowInsets.navigationBars)
        .imePadding()
        .verticalScroll(rememberScrollState()),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    // Top Melting Cream Canopy + Brand Header
    Box(
      modifier =
        Modifier.fillMaxWidth()
          .background(extended.surfaceContainerHigh)
          .windowInsetsPadding(WindowInsets.statusBars)
          .padding(bottom = 26.dp)
    ) {
      SignUpMeltingCanopy(modifier = Modifier.align(Alignment.TopCenter))

      // Back button
      Box(
        modifier =
          Modifier.padding(start = 16.dp, top = 10.dp)
            .size(44.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.8f))
            .clickable(onClick = onBackClick)
            .align(Alignment.TopStart)
            .testTag("signup_back_button"),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Filled.ArrowBack,
          contentDescription = "Back",
          tint = MaterialTheme.colorScheme.onSurface,
          modifier = Modifier.size(20.dp),
        )
      }

      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(top = 42.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Box(
          modifier = Modifier.width(190.dp).height(96.dp).offset(y = logoOffset.dp),
          contentAlignment = Alignment.Center,
        ) {
          Image(
            painter = painterResource(id = R.drawable.img_ice_scream_logo),
            contentDescription = "Ice Scream Artisan Brand Logo",
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize(),
          )
          Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = null,
            tint = PrimaryContainer,
            modifier = Modifier.align(Alignment.BottomStart).size(16.dp),
          )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
          text = if (isLoginMode) "Welcome Back!" else "Sweet Beginnings!",
          style = MaterialTheme.typography.displayMedium,
          color = MaterialTheme.colorScheme.onSurface,
          textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
          text =
            buildAnnotatedString {
              append("Join the ")
              withStyle(
                SpanStyle(
                  color = MaterialTheme.colorScheme.primary,
                  fontWeight = FontWeight.ExtraBold,
                )
              ) {
                append("Scoop Club")
              }
              append(" to unlock secret flavors, VIP tastings & free waffle cones.")
            },
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
          modifier = Modifier.widthIn(max = 310.dp),
        )
      }
    }

    // Main content column constrained for tablets
    Column(
      modifier = Modifier.widthIn(max = 520.dp).fillMaxWidth().padding(horizontal = 20.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      // Overlapping Bonus Perk Card
      Surface(
        shape = RoundedCornerShape(28.dp),
        shadowElevation = 4.dp,
        modifier = Modifier.fillMaxWidth().offset(y = (-14).dp),
      ) {
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .background(
                Brush.horizontalGradient(
                  colors =
                    listOf(
                      extended.secondaryFixed,
                      extended.surfaceContainerLow,
                      extended.primaryFixed,
                    )
                )
              )
              .padding(horizontal = 14.dp, vertical = 12.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f),
          ) {
            Box(
              modifier =
                Modifier.size(40.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.secondaryContainer),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.CardGiftcard,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.size(22.dp),
              )
            }
            Column {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Text(
                  text = "Bonus Perk!",
                  style = MaterialTheme.typography.labelLarge,
                  fontWeight = FontWeight.ExtraBold,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Surface(
                  shape = CircleShape,
                  color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                ) {
                  Text(
                    text = "+100 Pts",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                  )
                }
              }
              Text(
                text = "Free waffle cone on your 1st order 🍦",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
          Icon(
            imageVector = Icons.Filled.AutoAwesome,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(20.dp),
          )
        }
      }

      // Segmented Pill Switcher (Gmail / Email vs Phone Number)
      Surface(
        shape = CircleShape,
        color = extended.surfaceContainer,
        modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
      ) {
        Row(modifier = Modifier.fillMaxWidth().padding(4.dp)) {
          AuthModeTab(
            label = "Gmail / Email",
            icon = Icons.Filled.AlternateEmail,
            selected = isGmailMode,
            onClick = {
              isGmailMode = true
              validationError = null
            },
            modifier = Modifier.weight(1f).testTag("tab_gmail"),
          )
          AuthModeTab(
            label = "Phone Number",
            icon = Icons.Filled.Smartphone,
            selected = !isGmailMode,
            onClick = {
              isGmailMode = false
              validationError = null
            },
            modifier = Modifier.weight(1f).testTag("tab_phone"),
          )
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Marshmallow Form Card
      Surface(
        shape = RoundedCornerShape(32.dp),
        color = extended.surfaceContainerLowest,
        shadowElevation = 6.dp,
        modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(20.dp),
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          if (isGmailMode) {
            // Quick One-Tap Google Button
            Surface(
              shape = CircleShape,
              color = extended.surfaceContainerLow,
              shadowElevation = 2.dp,
              modifier =
                Modifier.fillMaxWidth()
                  .height(50.dp)
                  .clip(CircleShape)
                  .clickable {
                    onCompleteAuth("Emma Watson", email, phone)
                  }
                  .testTag("btn_continue_google"),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
              ) {
                Box(
                  modifier =
                    Modifier.size(22.dp)
                      .clip(CircleShape)
                      .background(Color.White),
                  contentAlignment = Alignment.Center,
                ) {
                  Text(
                    text = "G",
                    color = Color(0xFF4285F4),
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp,
                  )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                  text = "Continue with Google",
                  style = MaterialTheme.typography.labelLarge,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.onSurface,
                )
              }
            }

            // Divider
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Box(modifier = Modifier.weight(1f).height(2.dp).background(extended.surfaceContainer, CircleShape))
              Text(
                text = "OR SIGN WITH EMAIL",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold,
              )
              Box(modifier = Modifier.weight(1f).height(2.dp).background(extended.surfaceContainer, CircleShape))
            }

            // Email Field
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Text(
                text = "Email Address",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp),
              )
              Surface(
                shape = CircleShape,
                color = extended.surfaceContainerLow,
                modifier = Modifier.fillMaxWidth().height(50.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Icon(
                    imageVector = Icons.Filled.Mail,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.outline,
                    modifier = Modifier.size(20.dp),
                  )
                  Spacer(modifier = Modifier.width(10.dp))
                  BasicTextField(
                    value = email,
                    onValueChange = {
                      email = it
                      validationError = null
                    },
                    singleLine = true,
                    textStyle =
                      MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onSurface
                      ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    modifier = Modifier.fillMaxWidth().testTag("input_email"),
                  )
                }
              }
            }

            // Password Field + Sweetness Meter
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text(
                  text = if (isLoginMode) "Password" else "Create Password",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  fontWeight = FontWeight.Bold,
                )
                val strengthText =
                  when {
                    password.length >= 10 -> "Sweet & Strong! 🍦"
                    password.length >= 6 -> "Getting Creamy!"
                    else -> "Add more sprinkles"
                  }
                Text(
                  text = strengthText,
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.tertiary,
                  fontWeight = FontWeight.Bold,
                )
              }

              Surface(
                shape = CircleShape,
                color = extended.surfaceContainerLow,
                modifier = Modifier.fillMaxWidth().height(50.dp),
              ) {
                Row(
                  modifier = Modifier.fillMaxSize().padding(start = 16.dp, end = 6.dp),
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Icon(
                    imageVector = Icons.Filled.Lock,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.outline,
                    modifier = Modifier.size(20.dp),
                  )
                  Spacer(modifier = Modifier.width(10.dp))
                  BasicTextField(
                    value = password,
                    onValueChange = {
                      password = it
                      validationError = null
                    },
                    singleLine = true,
                    visualTransformation =
                      if (showPassword) VisualTransformation.None
                      else PasswordVisualTransformation(),
                    textStyle =
                      MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onSurface
                      ),
                    modifier = Modifier.weight(1f).testTag("input_password"),
                  )
                  IconButton(onClick = { showPassword = !showPassword }) {
                    Icon(
                      imageVector =
                        if (showPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                      contentDescription = "Toggle password visibility",
                      tint = MaterialTheme.colorScheme.outline,
                      modifier = Modifier.size(20.dp),
                    )
                  }
                }
              }

              // 4-segment Sweetness Meter
              val filledBars =
                when {
                  password.length >= 10 -> 4
                  password.length >= 7 -> 3
                  password.length >= 4 -> 2
                  password.isNotEmpty() -> 1
                  else -> 0
                }
              Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                repeat(4) { idx ->
                  Box(
                    modifier =
                      Modifier.weight(1f)
                        .height(6.dp)
                        .clip(CircleShape)
                        .background(
                          if (idx < filledBars) {
                            if (idx == 3) extended.tertiaryFixedDim else TertiaryContainer
                          } else {
                            extended.surfaceContainer
                          }
                        )
                  )
                }
              }
            }

            // Detected Google profile autofill pill
            Surface(
              shape = RoundedCornerShape(20.dp),
              color = extended.surfaceContainerLow.copy(alpha = 0.75f),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  Box(
                    modifier =
                      Modifier.size(24.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center,
                  ) {
                    Text("E", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                  }
                  Text(
                    text = "Detected Google device profile",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
                Text(
                  text = "Autofill",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.primary,
                  fontWeight = FontWeight.Bold,
                  modifier =
                    Modifier.clip(CircleShape)
                      .clickable {
                        email = "emma.cone@gmail.com"
                        password = "ChocoBerry2024!"
                      }
                      .padding(horizontal = 8.dp, vertical = 4.dp),
                )
              }
            }
          } else {
            // PHONE NUMBER & OTP MODE
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
              Text(
                text = "Mobile Phone Number",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp),
              )
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Box {
                  Surface(
                    shape = CircleShape,
                    color = extended.surfaceContainerLow,
                    modifier =
                      Modifier.height(48.dp)
                        .clip(CircleShape)
                        .clickable { showDialDropdown = true },
                  ) {
                    Row(
                      modifier = Modifier.padding(horizontal = 12.dp),
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                      Text(
                        text = selectedDialCode,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                      )
                      Icon(
                        imageVector = Icons.Filled.ExpandMore,
                        contentDescription = "Select dial code",
                        tint = MaterialTheme.colorScheme.outline,
                        modifier = Modifier.size(16.dp),
                      )
                    }
                  }
                  DropdownMenu(
                    expanded = showDialDropdown,
                    onDismissRequest = { showDialDropdown = false },
                  ) {
                    listOf("🇺🇸 +1", "🇬🇧 +44", "🇨🇦 +1", "🇦🇺 +61", "🇰🇭 +855").forEach { code ->
                      DropdownMenuItem(
                        text = { Text(code) },
                        onClick = {
                          selectedDialCode = code
                          showDialDropdown = false
                        },
                      )
                    }
                  }
                }

                Surface(
                  shape = CircleShape,
                  color = extended.surfaceContainerLow,
                  modifier = Modifier.weight(1f).height(48.dp),
                ) {
                  Box(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                    contentAlignment = Alignment.CenterStart,
                  ) {
                    BasicTextField(
                      value = phone,
                      onValueChange = { phone = it },
                      singleLine = true,
                      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                      textStyle =
                        MaterialTheme.typography.bodyLarge.copy(
                          color = MaterialTheme.colorScheme.onSurface
                        ),
                      modifier = Modifier.fillMaxWidth().testTag("input_phone"),
                    )
                  }
                }
              }
              Text(
                text = "We'll text a sweet 6-digit magic code.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 8.dp),
              )
            }

            Surface(
              shape = CircleShape,
              color = extended.surfaceContainer,
              modifier =
                Modifier.fillMaxWidth()
                  .height(48.dp)
                  .clip(CircleShape)
                  .clickable {
                    countdownSeconds = 45
                    smsSentFeedback = true
                    otpDigits[3] = "4"
                    otpDigits[4] = "8"
                    otpDigits[5] = "1"
                  }
                  .testTag("btn_send_sms"),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
              ) {
                Icon(
                  imageVector = Icons.Filled.Sms,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = if (smsSentFeedback) "Code Sent! Tap to Resend" else "Send Verification Code",
                  style = MaterialTheme.typography.labelLarge,
                  color = MaterialTheme.colorScheme.primary,
                  fontWeight = FontWeight.Bold,
                )
              }
            }

            // 6-digit OTP Capsule Cells
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Text(
                  text = "Verification Code",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  fontWeight = FontWeight.Bold,
                )
                Text(
                  text =
                    if (countdownSeconds > 0) "Resend code in ${countdownSeconds}s"
                    else "Ready to resend",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.primary,
                  fontWeight = FontWeight.Bold,
                )
              }

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                otpDigits.forEachIndexed { idx, digit ->
                  Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = extended.surfaceContainerLow,
                    modifier = Modifier.weight(1f).height(50.dp),
                  ) {
                    Box(contentAlignment = Alignment.Center) {
                      BasicTextField(
                        value = digit,
                        onValueChange = { next ->
                          val filtered = next.filter { it.isDigit() }.take(1)
                          otpDigits[idx] = filtered
                          if (filtered.isNotEmpty() && idx < 5) {
                            otpFocusRequesters[idx + 1].requestFocus()
                          }
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        textStyle =
                          TextStyle(
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center,
                          ),
                        modifier =
                          Modifier.fillMaxWidth()
                            .focusRequester(otpFocusRequesters[idx]),
                      )
                      if (digit.isEmpty()) {
                        Text(
                          text = "•",
                          color = MaterialTheme.colorScheme.outlineVariant,
                          fontSize = 20.sp,
                        )
                      }
                    }
                  }
                }
              }
            }
          }

          // Consent Checkbox & Terms
          Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier =
              Modifier.fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .clickable { agreedToTerms = !agreedToTerms }
                .padding(vertical = 4.dp),
          ) {
            Box(
              modifier =
                Modifier.padding(top = 2.dp)
                  .size(22.dp)
                  .clip(RoundedCornerShape(6.dp))
                  .background(
                    if (agreedToTerms) MaterialTheme.colorScheme.primary
                    else extended.surfaceContainerLow
                  ),
              contentAlignment = Alignment.Center,
            ) {
              if (agreedToTerms) {
                Icon(
                  imageVector = Icons.Filled.Check,
                  contentDescription = "Terms accepted",
                  tint = Color.White,
                  modifier = Modifier.size(15.dp),
                )
              }
            }
            Text(
              text =
                buildAnnotatedString {
                  append("I agree to the ")
                  withStyle(
                    SpanStyle(
                      color = MaterialTheme.colorScheme.primary,
                      fontWeight = FontWeight.Bold,
                      textDecoration = TextDecoration.Underline,
                    )
                  ) {
                    append("Scoop Terms")
                  }
                  append(" and promise to enjoy all ice cream responsibly 🍨")
                },
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }

          AnimatedVisibility(visible = validationError != null) {
            Text(
              text = validationError.orEmpty(),
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.error,
              modifier = Modifier.padding(horizontal = 4.dp),
            )
          }

          // Primary Action CTA
          Button(
            onClick = {
              if (!agreedToTerms) {
                validationError = "Please agree to the Scoop Terms first!"
                return@Button
              }
              if (isGmailMode && email.isBlank()) {
                validationError = "Please enter your email address."
                return@Button
              }
              onCompleteAuth("Emma Watson", email, phone)
            },
            shape = CircleShape,
            colors =
              ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = Color.White,
              ),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp),
            modifier = Modifier.fillMaxWidth().height(56.dp).testTag("btn_create_account"),
          ) {
            Text(
              text =
                if (!isGmailMode) "Verify Code & Claim +100 Pts"
                else if (isLoginMode) "Log In & Start Scooping"
                else "Create Account & Start Scooping",
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.ExtraBold,
            )
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowForward,
              contentDescription = null,
              modifier = Modifier.size(20.dp),
            )
          }

          // Footer links
          Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text(
                text =
                  if (isLoginMode) "New to Ice Scream?" else "Already part of the Scoop Club?",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Text(
                text = if (isLoginMode) "Sign Up" else "Log In",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier =
                  Modifier.clip(CircleShape)
                    .clickable { isLoginMode = !isLoginMode }
                    .padding(horizontal = 8.dp, vertical = 6.dp),
              )
            }

            Text(
              text = "Skip for now & explore flavor menu →",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.outline,
              fontWeight = FontWeight.SemiBold,
              modifier =
                Modifier.clip(CircleShape)
                  .clickable(onClick = onSkipToMenu)
                  .padding(horizontal = 12.dp, vertical = 8.dp)
                  .testTag("btn_skip_to_menu"),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun AuthModeTab(
  label: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors
  Surface(
    shape = CircleShape,
    color = if (selected) extended.surfaceContainerLowest else Color.Transparent,
    shadowElevation = if (selected) 2.dp else 0.dp,
    modifier = modifier.height(44.dp).clip(CircleShape).clickable(onClick = onClick),
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center,
      modifier = Modifier.padding(horizontal = 8.dp),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint =
          if (selected) MaterialTheme.colorScheme.primary
          else MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.size(18.dp),
      )
      Spacer(modifier = Modifier.width(6.dp))
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        color =
          if (selected) MaterialTheme.colorScheme.primary
          else MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
