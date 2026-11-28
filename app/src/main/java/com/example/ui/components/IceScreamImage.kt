package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Icecream
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import com.example.ui.theme.iceScreamColors

@Composable
fun IceScreamImage(
  url: String,
  contentDescription: String?,
  modifier: Modifier = Modifier,
  contentScale: ContentScale = ContentScale.Crop,
) {
  val extended = MaterialTheme.iceScreamColors
  val primaryTint = MaterialTheme.colorScheme.primary

  SubcomposeAsyncImage(
    model =
      ImageRequest.Builder(LocalContext.current)
        .data(url)
        .crossfade(true)
        .build(),
    contentDescription = contentDescription,
    modifier = modifier,
    contentScale = contentScale,
    loading = {
      Box(
        modifier = Modifier.fillMaxSize().background(extended.surfaceContainer),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Filled.Icecream,
          contentDescription = null,
          tint = primaryTint.copy(alpha = 0.35f),
          modifier = Modifier.size(28.dp),
        )
      }
    },
    error = {
      Box(
        modifier = Modifier.fillMaxSize().background(extended.surfaceContainerHigh),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Filled.Icecream,
          contentDescription = null,
          tint = primaryTint.copy(alpha = 0.55f),
          modifier = Modifier.size(30.dp),
        )
      }
    },
  )
}
