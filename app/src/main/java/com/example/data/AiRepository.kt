package com.example.data

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.delay

data class ChatMessage(
  val id: String,
  val isUser: Boolean,
  val text: String,
  val timestamp: String = SimpleDateFormat("h:mm a", Locale.US).format(Date()),
  val isPlaceholderSample: Boolean = false,
)

interface AiRepository {
  val systemInstruction: String

  suspend fun sendMessage(history: List<ChatMessage>, userPrompt: String): Result<String>
}

class PlaceholderAiRepository : AiRepository {
  override val systemInstruction: String =
    "You are Scoop Concierge, the friendly Ice Scream parlor assistant helping guests choose artisanal flavors, dairy-free treats, pairings, and nearby parlor directions."

  override suspend fun sendMessage(
    history: List<ChatMessage>,
    userPrompt: String,
  ): Result<String> {
    delay(350L)
    val q = userPrompt.lowercase(Locale.US)
    val reply =
      when {
        q.contains("dairy") || q.contains("vegan") ->
          "[Sample Response] Try Mango Sunshine (310 kcal, Alphonso mango & coconut milk) or the Sparkling Berry Shake—both are 100% dairy-free and churned fresh today."
        q.contains("parlor") || q.contains("map") || q.contains("near") || q.contains("open") ->
          "[Sample Response] Central Parlor & Creamery (742 Evergreen Terrace, 0.4 mi away) is open until 10:30 PM with live Strawberry Shortcake Crunch churning now."
        q.contains("pair") || q.contains("bubblegum") || q.contains("topping") ->
          "[Sample Response] Bubblegum Pink pairs wonderfully with Candy Pops and a Freshly Baked Waffle Cone Trio for extra crunch!"
        else ->
          "[Sample Response] I recommend Bubblegum Pink or Berry Swirl for a classic favorite, or check Central Parlor (0.4 mi away) for fresh seasonal churns."
      }
    return Result.success(reply)
  }
}
