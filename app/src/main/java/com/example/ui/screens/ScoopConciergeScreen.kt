package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ChatMessage
import com.example.ui.theme.PrimaryContainer
import com.example.ui.theme.iceScreamColors

@Composable
fun ScoopConciergeScreen(
  messages: List<ChatMessage>,
  isLoading: Boolean,
  onSendMessage: (String) -> Unit,
  onClearChat: () -> Unit,
  onBackClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extended = MaterialTheme.iceScreamColors
  var draft by remember { mutableStateOf("") }
  val listState = rememberLazyListState()

  LaunchedEffect(messages.size) {
    if (messages.isNotEmpty()) {
      listState.animateScrollToItem(messages.lastIndex)
    }
  }

  val quickPrompts = remember {
    listOf(
      "Best dairy-free scoop?",
      "Closest parlor open now?",
      "Pairings for Bubblegum Pink?",
    )
  }

  Column(
    modifier =
      modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.surface)
        .statusBarsPadding()
        .navigationBarsPadding()
        .imePadding(),
  ) {
    // Header
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Surface(
          onClick = onBackClick,
          shape = CircleShape,
          color = extended.surfaceContainerLow,
          shadowElevation = 2.dp,
          modifier = Modifier.size(48.dp).testTag("concierge_back_button"),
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
        Column {
          Text(
            text = "Scoop Concierge",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
          )
          Text(
            text = "Flavor & parlor assistant",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      IconButton(
        onClick = onClearChat,
        modifier = Modifier.minimumInteractiveComponentSize().testTag("concierge_clear_button"),
      ) {
        Icon(
          imageVector = Icons.Filled.DeleteSweep,
          contentDescription = "Clear conversation",
          tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }

    // Required Notice Banner when Firebase is not enabled
    Surface(
      shape = RoundedCornerShape(18.dp),
      color = extended.secondaryFixed.copy(alpha = 0.65f),
      modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        Icon(
          imageVector = Icons.Filled.Info,
          contentDescription = null,
          tint = extended.onSecondaryFixed,
          modifier = Modifier.size(18.dp),
        )
        Text(
          text = "Sample mode: Live Gemini AI and Maps grounding features require Firebase.",
          style = MaterialTheme.typography.bodySmall,
          fontWeight = FontWeight.SemiBold,
          color = extended.onSecondaryFixed,
        )
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    // Scrollable Multi-Turn Thread
    LazyColumn(
      state = listState,
      modifier = Modifier.weight(1f).fillMaxWidth().testTag("concierge_chat_thread"),
      contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      items(messages, key = { it.id }) { msg ->
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start,
        ) {
          Surface(
            shape =
              RoundedCornerShape(
                topStart = 20.dp,
                topEnd = 20.dp,
                bottomStart = if (msg.isUser) 20.dp else 6.dp,
                bottomEnd = if (msg.isUser) 6.dp else 20.dp,
              ),
            color =
              if (msg.isUser) PrimaryContainer
              else extended.surfaceContainerLow,
            shadowElevation = 2.dp,
            modifier = Modifier.widthIn(max = 300.dp),
          ) {
            Column(
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
              verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              if (!msg.isUser && msg.isPlaceholderSample) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.AutoAwesome,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(13.dp),
                  )
                  Text(
                    text = "Scoop Concierge • Sample",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                  )
                }
              }
              Text(
                text = msg.text,
                style = MaterialTheme.typography.bodyMedium,
                color = if (msg.isUser) Color.White else MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = msg.timestamp,
                fontSize = 10.sp,
                color =
                  if (msg.isUser) Color.White.copy(alpha = 0.78f)
                  else MaterialTheme.colorScheme.outline,
                modifier = Modifier.align(Alignment.End),
              )
            }
          }
        }
      }

      if (isLoading) {
        item {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            CircularProgressIndicator(
              modifier = Modifier.size(18.dp),
              strokeWidth = 2.dp,
              color = MaterialTheme.colorScheme.primary,
            )
            Text(
              text = "Scoop Concierge is typing...",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }

    // Quick Prompts
    Row(
      modifier =
        Modifier.fillMaxWidth()
          .horizontalScroll(rememberScrollState())
          .padding(horizontal = 20.dp, vertical = 6.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      quickPrompts.forEach { prompt ->
        Surface(
          onClick = { onSendMessage(prompt) },
          shape = CircleShape,
          color = extended.primaryFixed.copy(alpha = 0.55f),
        ) {
          Text(
            text = prompt,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
          )
        }
      }
    }

    // Composer Bar
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Surface(
        shape = CircleShape,
        color = extended.surfaceContainerLow,
        shadowElevation = 2.dp,
        modifier = Modifier.weight(1f).height(48.dp),
      ) {
        Box(
          modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
          contentAlignment = Alignment.CenterStart,
        ) {
          if (draft.isEmpty()) {
            Text(
              text = "Ask about flavors or parlors...",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.outline.copy(alpha = 0.75f),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
          BasicTextField(
            value = draft,
            onValueChange = { draft = it },
            singleLine = true,
            textStyle =
              MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
            modifier = Modifier.fillMaxWidth().testTag("concierge_input"),
          )
        }
      }

      Surface(
        onClick = {
          val trimmed = draft.trim()
          if (trimmed.isNotEmpty() && !isLoading) {
            draft = ""
            onSendMessage(trimmed)
          }
        },
        shape = CircleShape,
        color = PrimaryContainer,
        shadowElevation = 4.dp,
        modifier = Modifier.size(48.dp).clip(CircleShape).testTag("concierge_send_button"),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.Send,
            contentDescription = "Send message",
            tint = Color.White,
            modifier = Modifier.size(20.dp),
          )
        }
      }
    }
  }
}
