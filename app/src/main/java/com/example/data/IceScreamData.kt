package com.example.data

import com.example.model.ActiveOrder
import com.example.model.CartItem
import com.example.model.ClubBadge
import com.example.model.FlavorCategory
import com.example.model.FlavorProduct
import com.example.model.IngredientItem
import com.example.model.MenuFilterCategory
import com.example.model.OrderHistoryEntry
import com.example.model.OrderHistoryItem
import com.example.model.OrderStep
import com.example.model.ParlorFilter
import com.example.model.ParlorLocation
import com.example.model.RewardItem
import com.example.model.ScoopSize
import com.example.model.ToppingOption
import com.example.model.UpsellItem
import com.example.model.UserProfile

object IceScreamImages {
  const val PROFILE_AVATAR =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuCZAI9Ncd4OV5EL0QyVTJ8J18NyYG3ypTa2dhlHV7N1K58byVP7xwd5uFWty7UuRjO8lCEw5B1FpcJOh8v9TqyY7RbnhLk5zmwKIRU6_u_2K8Uk1xZhQz1J9rj314n2pDMF8Vk3GmDdBM7GRoff4k_q_7SkY-5RZYV128TpMQ7KOUu5tGZ1x3nv_jAw-5YXivDx6Uae39T1dCHo1uVvo-C76vAwHhZicucicfphDTjW-RWdH8JYgdk11g"

  const val HERO_BUBBLEGUM_PINK =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuDOyw_wb4uozDzSac5IWKElo601UEvpOgFPYKGA6gmQDePCCXEJvs-9QV1N45x43m48zHF4M9dE0acwwX-WgWGf9xmwWLYdYkrh3FfK-9f6PEB3g1wAvD7PNSxl-oelPMvnv4dT3xxC7NjlfrIrBtbFB00ijlSXcFUdMeLOD8tlShINHD92IO53QrmUpbhNPCgLWLmO16eWabnCYe_GZG_AwjTTEYsEWylzizhq18HS"

  const val CARD_BUBBLEGUM_PINK =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuCM5tYW77RJ0SABacZwtBNZip5Zn8anbUZYL_xU6Yj45Bx83l7yjUY28gdQaJYB78c0HF6xp08uk85E1tCCUMlgtXYpWyuZ6fw95An8mBbiDbzGh7UI4a1JZ2laCnqZgqJ7Pzvev3W-Hxay30qFrUVMRS5h5qlVuJXzZSpWm7pizoAyLXPYoX8YsQhcS4l_NlgEDgxFszYTyVFAYQC9-fEEoWUTAhXcUy4O91WHSeBI"

  const val DETAIL_BUBBLEGUM_PINK =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuC5MCbm5J4vsA0ImGAYc3TknltI4Y3bdVTHtkmC8PdIb00wwlzX4WYARkXhiFTx9VA0C6L9avbEC-slsf_CyoG-zKeVShxGmjMDyMqGRCZVHWukoG_r1Q9ecicQdnhP18WFQOmiiyYXnO3ahYb1tS-L34dr-L2wl3OfJNvc6MH8S0KSwv9eynoPPnaX3esb0BMrMglImRHUEmY6_Ozl7zdfCLR41ERocn7rG2pRh1rD"

  const val CARD_MANGO_SUNSHINE =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuCKzY8IrHjDN9ydw3S9j9rjCoa-OH6BtZX9gH7F-fiB6oi__uCIn3-EbKGDyM2N2K5UnEDgD-oXyc8zg_oXb0E_SS-A3huHg6oolZ693YsejlyDe9tluKjr6IPZkyb0WGsYFxWjEZwUPRHJLWsxFU5cZA_5X7SV9cgyPwDod56J0viWaSAFbCZOEiSBWDHUB1tWqr4O9dHaa4WcgN74d_GQGxpqX9N-Z9eRNQSl2oqz"

  const val CARD_MINT_CHOCOLATE =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuC8OOS7UcyqmRPFZ7WXZfDaU7Q0oUAbepeUOXdep39WeIoK-c_-W09rAIDa8z16j0P4cSILgnQ2t4lzwXyObKMWOUy5IWPpGtaBZ1Dg0eXpiYWUfQTJ_f0DxzipgECCfCXxcPZsOQf4JB2OZJiVkrnkUFoYoWuXKtVYv6BMsQvcYvsUljPvbkhH-Yueo5ILmzWGl_K9qJqQFXeJyidgJLkaFVHFCxHNOk1Z3C1VqM6J"

  const val CARD_BERRY_SWIRL =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuDRpncFCWYCL3UFwRFv7kHYK1btbJj69bRH2eawkzljirsY4TFpKPvq7A6MPaZqTKT1DnOztmqnL5bXN394Lj-H0aySGjBsFzPgJN8iYC6_fXVNBqDgMPINBvgB6oOB2u_KKBzYI4HAxUdCNjMcxe5_-L_x37qa7Q04xfZxRKoLQX5Zq-Zz7872ky0ZEFrHkXQmv48Sle8_CCROF3I0lQmMc-3NaJXz46JO1IFg6BTw"

  const val PROMO_STRAWBERRY_SCOOP =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuDZ3vJLyEsILxydopO1cJGendpZPL0gOyN_5i6sLwtPT83wm6Dxmx7lqzRknmtf768zchdq-UkL2-miY93VKJJmW71klvz6l-w_wPMXwpCXYkad6xgOAUXsyfJXKAq-cp4Y3TT8oZ-r4yeWtVmQC7DB1Wv4OPaQnnwu3gKo0108a0gx1B4hmJdjZdKZov5ky1WaOvYpqrK2QYEr5mWnTr797eviupBLMtkf3vo1N7cs"

  const val UPSELL_WAFFLE_CONES =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuA6Au2oXbR60jKpOZU13oWRcVDGejwJkVjzPT42MVRI4TTw9xH-yE69K7Dv33lIN9ZKYsHR0BVp8oK-o7NvUi8FmDQ82Oe039GUtVYDIS99Z8fvOcNuFgnQ6oA0r7ylB3F2-KzneDkDfvs4iH49StjVLPO1HWCScflk2kTcOkNuqXRElH6GyLaaJ3OCgguCKcSTYjMYTbJZrwrvftY9l-q1Nq1stWDCRU5igYan3Rdi"

  const val UPSELL_HOT_FUDGE =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuAqn8gGkD40HPHSW77KeWB03fsSgIb68g9mVse-RlZAU2gx0sQLYfX3dOw37vGSBfTbOfksUdKHsOiGRWnSG3GeBsmxwzsq67dtpC501dwO-2j6cB_QAS5NW1EuwTdOq29piWSCGdBOsQSaILLBCC0W57TBESGoCQist76gn1GDxAdDRKC08-lvrZ2OIlKNY5HTtv0V_UTXCIzavffP_brce3lujgHBgm7RZUW9wPXZ"

  const val UPSELL_BERRY_FIZZ =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuB7OF2O0CnfD1CGj2Y5hVuWaX3Mm53ZQqzLgTvlsuvLJFS5KMV64j-yxuIoHMZeotZ4z1qfH52W6PxzaaUmi3YdmzejCNuNV0oLJbtPbcrc9xnOHYuAihxQeZ-EtGV0J0g6GRgBf5Np7XKySmaONoTw3YnTddklMobC658lDJjjoMTF-Ad79in16xzlHdNssCRSBacYqO6E2esOstn4Cxr_fofLjgr_CuppNb6v7jYY"

  const val TRACKER_MAP =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuBDZJZldhSQSmHm2jZdkfNm9QqPLLmpA0mM1Bj9X_AICQaH0wCzg4z6D4YpNUTB6mC1N1j87GNTCYdyv2aqLrmPEHiAFJmQ2xwSZ5CmwVCldNtWpI9LSaCnfGn9GdE0w0UqaGrzK_JxDLjefyFwEsfz25OdoSFZp5UDSa58oKrgzWAaTKllRjOu6MTV2sHuKE3k8ru7BSV4va8hnXl-S09ikk5P2ZU-QJMnGGeyEfAW"

  const val COURIER_LEO =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuDbbTkCjxXFnnWX62Ot4TNsk1EXonjayRnXaXQW7RWovDCDKMfeD3Z-zoJ474tIBZ4_SqOPLjbILRl8YMqgRlxiCcgnAo08x8ERL-3iC6Be8dTOQEnpU9z4HrBXvv9JYeyxAMcxrFJcHdW6SsiSilLTC-Z8bZSFB_6WDeYbygIGc8cd1n796Af3wM3s8RW-hbwGPIbtT19W52WZdI8WJ97wOgLwqrm2M5BFwglkaDIp"

  const val REWARD_WAFFLE =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuDl2gTNFe_RmL_cYEqTAsg3S1vaGEQ2jm6ezEgrmUhbBCi3HCvrGIV49rf5IjuaeEMV0Cs0d91SjCFBgAaQH1BNTa4NbdOohjKi0VNhf2ASIEqiOQ2KQMcvieA5ADWR4kSwyB2AV6iZ8rGcsTzu6HUsmsKtbd3Dil638yGGQyf6ochyPPdPSXZKUJmr3rmS6VKfurPS2tyZu16sYImrC-Gn5fMA5IT6bu2kKMoyB4u5"

  const val REWARD_TOPPING_TRIO =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuB2CnWHhIsBuI0sZgw_rHHc5ZbdKy-ATe2WjyIN2HLkAwUY20nUSD4vmcORkP9oNlSY9pC-fRDoePXGwqls4nuJMHoNlRxT8FO4CiOk1zkaE2wknW_4lglYZIG0DMdUPS5bExrG4_tA878vU7tO3ag01YVDOR_VNof4JK6OIKQJMCbf_KU8WlvKlLSU8xJMDBONZPElFsxXNhIair9hx4T0E1AHwTGBoRws6jVEFV_n"

  const val REWARD_PINT =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuCxfEhWt4pLs9BJV3X4NpRyBtZejF0H2DkOh61dHpji0zayivXRqFkSGyEcwbsnH4yjrd1AtGt5nMC3uGf_LIplJTCh10PtolRYiQPF3zMxbRkBYPV5jjzGoUqvtz-AUColfu_5UxFcyR07VI-KbNhKeDzpCETaMMotVPYhp27Yw9KBiIJpCj6xfhiyv3uZGTzwf4NPhIhb5N2zRxqJrIU8-XMIzjuhGN0C_ievSzoR"

  const val REWARD_TOTE =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuBsuQLNCe3jjRGhGVkTv-FpPdxrpbEqw77SOXj68Wwqljo66ndrb-eT2VPUkwa4lM1BWARUoqrkHcZ0ZAnPLdVCzpNgnwfiRu__rWniFvSL_mwTLzam5AfkB_Fh9xzDrExGazsH33G5M5PrItoalucQ90-856C3CbwY5F5_Ufdblngv5tUalszgs0dcJO9ONtvcVYDo1WE8GOnxshyKVXgd-r-UBI6gDI3xi3wRSW_u"

  const val QR_PASS =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuBs2gNyGG5ndFC8IJxu_7qH2TZKEz1ybYpR2qlCddGVbXqIfSXzNqHSmNDkVeAS3C2iUQzseJPfj7dUSfxhrKRoJelNX7i13xOcs2uvidGiimpuMWSqSDKtwmQiyoiibfev0EKunnNBHvrf6FrlhTV7v6PO_DL608R3Jynj5Tt-GSQ2nlPGY2SHktn-MV7HmOLHKbMcsozwFwKDEPjs2kLntjCM5LD9N6znRrgqqb4KHfSk64TtZZtqWg"

  const val PARLOR_FEATURED_CHURN =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuAadowPgxZE1EQd6KlJ0UoSBlduwWQOlTTsj0OzQCB-PawlSxFcZODIUOS2WmZcjUwuFghs_u-kyxeDiO8caxniYgdVWWU2ClSYn1VA36xo_ibI9zAD53awc_O5HRy1mq-I7oqm2ZUkmhicIDYLwNju_3NcRAN1ROCLKkqo-SyP2I8QDHZ9hctRXnSmzsnBE5atN1y0FI6RwSJGfGZvNPgDtkB0P6tvbLv4WLNNUKfZ"

  const val PARLOR_SUNSET_PATIO =
    "https://lh3.googleusercontent.com/aida-public/AB6AXuAm2YebY-TqbI5KHY5MckhppzRDkn9I85BI933UH3drbhe0md1jgWMLVxHdShy1KQ0UYOwjG9OU4JlAYb751Urcp_rIPzY7TYyLzxV9lBwVif84vzggms04gJuJ8ytR7GKE1SAj8zoY6tokL9DjdCH2Z541a8TWo5-u_l2CDWjgwcwGi-1kBgXQybc4m9iMov1xS_dUo4yrUY28CGLvVeD2GTsXOhYoVz0xYrama7W-"
}

object IceScreamData {
  val toppings = listOf(
    ToppingOption("candy_pops", "Candy Pops", 1.00),
    ToppingOption("sprinkles", "Sprinkles", 0.50),
    ToppingOption("waffle_bits", "Waffle Bits", 0.75),
    ToppingOption("fudge_drizzle", "Fudge Drizzle", 1.25),
  )

  val flavors = listOf(
    FlavorProduct(
      id = "bubblegum_pink",
      name = "Bubblegum Pink",
      subtitle = "Berry Candy Swirl",
      description =
        "A playful burst of nostalgic bubblegum flavor packed with crunchy candy pops, fresh strawberry glaze, and a velvety smooth double-churned cream swirl.",
      basePrice = 6.50,
      imageUrl = IceScreamImages.DETAIL_BUBBLEGUM_PINK,
      category = FlavorCategory.SUNDAES,
      menuCollections = setOf(MenuFilterCategory.CLASSIC, MenuFilterCategory.SIGNATURES),
      badge = "Popular",
      calories = 420,
      aromaNote = "Crispy Pop & Velvety Swirl",
      isGlutenFree = true,
      isVegan = false,
      pairingNote = "Tastes incredible paired with our toasted waffle cone dip!",
    ),
    FlavorProduct(
      id = "mango_sunshine",
      name = "Mango Sunshine",
      subtitle = "Alphonso Gelato",
      description =
        "Sun-ripened Alphonso mango sorbetto blended with silky Madagascar vanilla bean cream, golden chia seeds, and tropical passionfruit nectar.",
      basePrice = 6.50,
      imageUrl = IceScreamImages.CARD_MANGO_SUNSHINE,
      category = FlavorCategory.VEGAN,
      menuCollections = setOf(MenuFilterCategory.DAIRY_FREE, MenuFilterCategory.SEASONAL),
      badge = "Dairy-Free",
      calories = 310,
      aromaNote = "Bright Tropical & Zesty Smooth",
      isGlutenFree = true,
      isVegan = true,
      pairingNote = "Try it with crisp Waffle Bits for an extra sunny crunch!",
      ingredients =
        listOf(
          IngredientItem("Mango Puree", "fruit"),
          IngredientItem("Coconut Milk", "milk"),
          IngredientItem("Passionfruit", "flavor"),
          IngredientItem("Chia Crunch", "pops"),
          IngredientItem("Cane Sugar", "sugar"),
        ),
    ),
    FlavorProduct(
      id = "mint_chocolate",
      name = "Mint Chocolate",
      subtitle = "Dark Crisp Shavings",
      description =
        "Garden-fresh peppermint leaf infusion churned into sweet organic cream and layered with snappy 72% Belgian dark chocolate curls.",
      basePrice = 6.50,
      imageUrl = IceScreamImages.CARD_MINT_CHOCOLATE,
      category = FlavorCategory.PINTS,
      menuCollections = setOf(MenuFilterCategory.CLASSIC),
      badge = "Crisp",
      calories = 390,
      aromaNote = "Cool Mint & Snappy Cocoa",
      isGlutenFree = true,
      isVegan = false,
      pairingNote = "Elevate every scoop with Warm Fudge Drizzle!",
      ingredients =
        listOf(
          IngredientItem("Fresh Milk", "milk"),
          IngredientItem("Mint Leaf", "eco"),
          IngredientItem("Dark Cacao", "chocolate"),
          IngredientItem("Pure Cream", "cream"),
          IngredientItem("Cane Sugar", "sugar"),
        ),
    ),
    FlavorProduct(
      id = "berry_swirl",
      name = "Berry Swirl",
      subtitle = "Wild Blueberry Crisp",
      description =
        "Velvety mascarpone cheesecake gelato marbled with tangy wild blueberry compote and crowned with buttery golden graham crumble.",
      basePrice = 7.00,
      imageUrl = IceScreamImages.CARD_BERRY_SWIRL,
      category = FlavorCategory.SUNDAES,
      menuCollections = setOf(MenuFilterCategory.SEASONAL, MenuFilterCategory.SIGNATURES),
      badge = "Chef's Pick",
      calories = 450,
      aromaNote = "Tangy Compote & Buttery Crumble",
      isGlutenFree = false,
      isVegan = false,
      pairingNote = "Pairs like a dream with Sparkling Berry Fizz!",
    ),
    FlavorProduct(
      id = "strawberry_shortcake",
      name = "Strawberry Crunch",
      subtitle = "Waffle Cone Sundae",
      description =
        "Freshly churned strawberry cream layered over warm waffle cone shards, ruby glaze, and rainbow confetti sprinkles.",
      basePrice = 7.50,
      imageUrl = IceScreamImages.PROMO_STRAWBERRY_SCOOP,
      category = FlavorCategory.SUNDAES,
      menuCollections = setOf(MenuFilterCategory.SEASONAL, MenuFilterCategory.CLASSIC),
      badge = "New",
      calories = 460,
      aromaNote = "Warm Waffle & Sweet Berry",
      isGlutenFree = false,
      isVegan = false,
    ),
    FlavorProduct(
      id = "berry_fizz_shake",
      name = "Sparkling Berry Shake",
      subtitle = "Frosty Parlor Blend",
      description =
        "Double-scooped wild berry sorbet spun thick with crushed ice, raspberry fizz, and whipped marshmallow cream on top.",
      basePrice = 6.75,
      imageUrl = IceScreamImages.UPSELL_BERRY_FIZZ,
      category = FlavorCategory.SHAKES,
      menuCollections = setOf(MenuFilterCategory.DAIRY_FREE, MenuFilterCategory.SEASONAL),
      badge = "Chilled",
      calories = 340,
      aromaNote = "Fizzy Berry & Silky Frost",
      isGlutenFree = true,
      isVegan = true,
    ),
    FlavorProduct(
      id = "signature_pint_pack",
      name = "Signature Scoopa Pint",
      subtitle = "Hand-Packed 16oz",
      description =
        "Our signature artisanal parlor pint hand-packed fresh to order in a dry-ice thermal sleeve for ultra-creamy scoops at home.",
      basePrice = 9.50,
      imageUrl = IceScreamImages.REWARD_PINT,
      category = FlavorCategory.PINTS,
      menuCollections = setOf(MenuFilterCategory.CLASSIC, MenuFilterCategory.SIGNATURES),
      badge = "Takeaway",
      calories = 780,
      aromaNote = "Double-Churned Velvet Pint",
      isGlutenFree = true,
      isVegan = false,
    ),
  )

  val upsells = listOf(
    UpsellItem(
      id = "upsell_waffle",
      name = "Waffle Cone Trio",
      badge = "Freshly Baked",
      price = 2.50,
      imageUrl = IceScreamImages.UPSELL_WAFFLE_CONES,
    ),
    UpsellItem(
      id = "upsell_fudge",
      name = "Hot Fudge Dip Cup",
      badge = "Warm Dip",
      price = 1.50,
      imageUrl = IceScreamImages.UPSELL_HOT_FUDGE,
    ),
    UpsellItem(
      id = "upsell_fizz",
      name = "Sparkling Berry Fizz",
      badge = "Ice Cold",
      price = 3.50,
      imageUrl = IceScreamImages.UPSELL_BERRY_FIZZ,
    ),
  )

  val initialCartItems = listOf(
    CartItem(
      id = "cart_1",
      product = flavors[0], // Bubblegum Pink
      size = ScoopSize.REGULAR,
      toppings = listOf(toppings[0], toppings[1]), // Candy Pops + Sprinkles = $8.00
      quantity = 1,
    ),
    CartItem(
      id = "cart_2",
      product = flavors[1], // Mango Sunshine
      size = ScoopSize.REGULAR,
      toppings = listOf(toppings[2]), // Waffle Bits = $7.25
      quantity = 1,
    ),
  )

  val parlors = listOf(
    ParlorLocation(
      id = "central_parlor",
      name = "Central Parlor & Creamery",
      shortPinLabel = "Central Parlor • Churning!",
      address = "742 Evergreen Terrace, Suite 101",
      distanceLabel = "0.4 mi away",
      rating = "4.9",
      reviewsLabel = "(420+)",
      openUntil = "Open until 10:30 PM • Churning Fresh",
      isChurningFresh = true,
      featuredTag = "Current Featured Churn",
      featuredTitle = "Strawberry Shortcake Crunch",
      featuredSubtitle = "Warm waffle cones baked every 15 mins",
      imageUrl = IceScreamImages.PARLOR_FEATURED_CHURN,
      amenities = listOf("Dine-in", "Drive-thru", "Seasonal Specials"),
      filterTags =
        setOf(
          ParlorFilter.ALL,
          ParlorFilter.OPEN_NOW,
          ParlorFilter.DRIVE_THRU,
          ParlorFilter.DINE_IN,
          ParlorFilter.PINT_PICKUP,
        ),
      pinXFraction = 0.38f,
      pinYFraction = 0.30f,
    ),
    ParlorLocation(
      id = "sunset_blvd",
      name = "Sunset Boulevard Scoop Shop",
      shortPinLabel = "Sunset Blvd • 1.2 mi",
      address = "1080 Sunset Blvd, Westside",
      distanceLabel = "1.2 mi away",
      rating = "4.8",
      reviewsLabel = "(310+)",
      openUntil = "Open until 11:00 PM",
      isChurningFresh = false,
      featuredTag = "Evening Special",
      featuredTitle = "Custom Waffle Cone Flight",
      featuredSubtitle = "Live music on patio from 7 PM",
      imageUrl = IceScreamImages.PARLOR_SUNSET_PATIO,
      amenities = listOf("Outdoor Patio", "Waffle Cone Bar", "Pint Pickup"),
      filterTags =
        setOf(
          ParlorFilter.ALL,
          ParlorFilter.OPEN_NOW,
          ParlorFilter.DINE_IN,
          ParlorFilter.PINT_PICKUP,
        ),
      pinXFraction = 0.78f,
      pinYFraction = 0.36f,
    ),
    ParlorLocation(
      id = "downtown_bar",
      name = "Downtown Artisanal Bar",
      shortPinLabel = "Downtown • 2.8 mi",
      address = "415 Grand Ave, Downtown Plaza",
      distanceLabel = "2.8 mi away",
      rating = "4.7",
      reviewsLabel = "(198)",
      openUntil = "Open until 10:00 PM",
      isChurningFresh = false,
      featuredTag = "Late Night Exclusive",
      featuredTitle = "Vegan Gelato & Thick Shakes",
      featuredSubtitle = "Curbside chilled pickup in 5 mins",
      imageUrl = null,
      amenities = listOf("Late Night Shakes", "Curbside Pickup", "Vegan Gelato Available"),
      filterTags = setOf(ParlorFilter.ALL, ParlorFilter.OPEN_NOW, ParlorFilter.PINT_PICKUP),
      pinXFraction = 0.65f,
      pinYFraction = 0.72f,
    ),
  )

  val rewards = listOf(
    RewardItem(
      id = "reward_waffle",
      title = "Waffle Cone Upgrade",
      subtitle = "Fresh cinnamon crunch",
      pointsCost = 100,
      imageUrl = IceScreamImages.REWARD_WAFFLE,
    ),
    RewardItem(
      id = "reward_trio",
      title = "Topping Trio Extravaganza",
      subtitle = "Any 3 deluxe toppings",
      pointsCost = 250,
      imageUrl = IceScreamImages.REWARD_TOPPING_TRIO,
    ),
    RewardItem(
      id = "reward_pint",
      title = "Signature Pint (Any Flavor)",
      subtitle = "Hand-packed pint",
      pointsCost = 500,
      imageUrl = IceScreamImages.REWARD_PINT,
    ),
    RewardItem(
      id = "reward_tote",
      title = "Tote & Enamel Pin Set",
      subtitle = "Limited merchandise drop",
      pointsCost = 1000,
      imageUrl = IceScreamImages.REWARD_TOTE,
      isVipExclusive = true,
    ),
  )

  val badges = listOf(
    ClubBadge(
      id = "badge_explorer",
      title = "Flavor Explorer",
      subtitle = "Tasted 12 / 30 Flavors",
      statusText = "40% Complete",
      progressFraction = 0.40f,
      iconKey = "military_tech",
    ),
    ClubBadge(
      id = "badge_night_owl",
      title = "Night Owl",
      subtitle = "Craving hit after 9 PM",
      statusText = "Unlocked 🌙",
      iconKey = "bedtime",
    ),
    ClubBadge(
      id = "badge_sundae",
      title = "Sundae Master",
      subtitle = "Crafted 5 DIY Sundaes",
      statusText = "Unlocked 🍨",
      iconKey = "bakery_dining",
    ),
    ClubBadge(
      id = "badge_pioneer",
      title = "First Pioneer",
      subtitle = "Joined Day 1 of Launch",
      statusText = "Unlocked ⭐",
      iconKey = "workspace_premium",
    ),
  )

  val defaultOrderSteps = listOf(
    OrderStep(
      title = "Order Placed",
      subtitle = "Confirmed by central parlor",
      timeLabel = "3:15 PM",
      isCompleted = true,
      isActive = false,
    ),
    OrderStep(
      title = "Freshly Scooped & Churned",
      subtitle = "Handcrafted by Master Chef Mia",
      timeLabel = "3:22 PM",
      isCompleted = true,
      isActive = false,
    ),
    OrderStep(
      title = "Chilled Pod Packed",
      subtitle = "Dry-ice hermetic seal activated",
      timeLabel = "3:28 PM",
      isCompleted = true,
      isActive = false,
    ),
    OrderStep(
      title = "Courier On The Way",
      subtitle = "Cruising down Willow Avenue",
      timeLabel = "~3:42 PM",
      isCompleted = false,
      isActive = true,
    ),
  )

  val defaultActiveOrder = ActiveOrder(
    orderNumber = "Order #IS-8924 • In Transit",
    etaRange = "14–18",
    statusBadge = "-4°F Cold Pod",
    courierName = "Leo Martinez",
    courierVehicle = "Pink E-Scooter • Plate #SC-882",
    courierRating = "4.95",
    courierDropsLabel = "• 820+ sweet drops",
    courierDistanceLabel = "Leo is 0.8 mi away",
    courierAvatarUrl = IceScreamImages.COURIER_LEO,
    mapImageUrl = IceScreamImages.TRACKER_MAP,
    parlorPinLabel = "Parlor #04",
    destinationShortLabel = "124 Blossom Hill",
    steps = defaultOrderSteps,
    items = initialCartItems,
    totalPaid = 16.94,
    paymentMethod = "Apple Pay",
    pointsEarned = 35,
  )

  val initialOrderHistory = listOf(
    OrderHistoryEntry(
      id = "hist_8924",
      orderNumber = "Order #IS-8924",
      orderDate = "Nov 28, 2026 • 3:15 PM",
      parlorName = "Central Parlor & Creamery",
      fulfillmentLabel = "Cold-Pod Delivery",
      status = "In Transit",
      items =
        listOf(
          OrderHistoryItem(
            productId = "bubblegum_pink",
            name = "Bubblegum Pink",
            sizeLabel = "Regular (2 Scoops)",
            toppingsSummary = "Candy Pops, Sprinkles",
            quantity = 1,
            totalPrice = 8.00,
            imageUrl = IceScreamImages.DETAIL_BUBBLEGUM_PINK,
          ),
          OrderHistoryItem(
            productId = "mango_sunshine",
            name = "Mango Sunshine",
            sizeLabel = "Regular (2 Scoops)",
            toppingsSummary = "Waffle Bits",
            quantity = 1,
            totalPrice = 7.25,
            imageUrl = IceScreamImages.CARD_MANGO_SUNSHINE,
          ),
        ),
      totalCost = 16.94,
      pointsEarned = 34,
    ),
    OrderHistoryEntry(
      id = "hist_8871",
      orderNumber = "Order #IS-8871",
      orderDate = "Nov 24, 2026 • 7:40 PM",
      parlorName = "Sunset Boulevard Scoop Shop",
      fulfillmentLabel = "Parlor Pick-Up",
      status = "Picked Up",
      items =
        listOf(
          OrderHistoryItem(
            productId = "berry_swirl",
            name = "Berry Swirl",
            sizeLabel = "Large (3 Scoops)",
            toppingsSummary = "Waffle Bits, Fudge Drizzle",
            quantity = 1,
            totalPrice = 11.00,
            imageUrl = IceScreamImages.CARD_BERRY_SWIRL,
          ),
          OrderHistoryItem(
            productId = "berry_fizz_shake",
            name = "Sparkling Berry Shake",
            sizeLabel = "Regular",
            toppingsSummary = "No extra toppings",
            quantity = 2,
            totalPrice = 13.50,
            imageUrl = IceScreamImages.UPSELL_BERRY_FIZZ,
          ),
        ),
      totalCost = 24.50,
      pointsEarned = 49,
    ),
    OrderHistoryEntry(
      id = "hist_8790",
      orderNumber = "Order #IS-8790",
      orderDate = "Nov 15, 2026 • 2:20 PM",
      parlorName = "Central Parlor & Creamery",
      fulfillmentLabel = "Cold-Pod Delivery",
      status = "Delivered",
      items =
        listOf(
          OrderHistoryItem(
            productId = "mint_chocolate",
            name = "Mint Chocolate",
            sizeLabel = "Regular (2 Scoops)",
            toppingsSummary = "Fudge Drizzle",
            quantity = 1,
            totalPrice = 7.75,
            imageUrl = IceScreamImages.CARD_MINT_CHOCOLATE,
          ),
          OrderHistoryItem(
            productId = "signature_pint_pack",
            name = "Signature Scoopa Pint",
            sizeLabel = "16oz Hand-Packed",
            toppingsSummary = "Dry-Ice Sleeve",
            quantity = 1,
            totalPrice = 9.50,
            imageUrl = IceScreamImages.REWARD_PINT,
          ),
        ),
      totalCost = 19.74,
      pointsEarned = 39,
    ),
  )

  val defaultUserProfile = UserProfile(avatarUrl = IceScreamImages.PROFILE_AVATAR)
}
