package com.sante.priceindex.ui.screens

import android.app.Activity
import android.speech.tts.TextToSpeech
import android.view.WindowManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.TextDecrease
import androidx.compose.material.icons.filled.TextIncrease
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sante.priceindex.ui.theme.SanteBlack
import com.sante.priceindex.ui.theme.SanteYellow
import com.sante.priceindex.utils.formatMoney
import com.sante.priceindex.viewmodel.MandiPricesViewModel
import kotlinx.coroutines.delay
import java.util.Locale

@Composable
fun DigitalPriceBoardScreen(
    onBack: () -> Unit,
    viewModel: MandiPricesViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    val context = LocalContext.current
    val activity = context as? Activity
    val view = LocalView.current
    var textSize by remember { mutableFloatStateOf(42f) }
    val tts = remember {
        TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) Unit
        }
    }

    DisposableEffect(Unit) {
        val window = activity?.window
        val oldBrightness = window?.attributes?.screenBrightness ?: WindowManager.LayoutParams.BRIGHTNESS_OVERRIDE_NONE
        if (window == null) {
            onDispose {
                tts.stop()
                tts.shutdown()
            }
        } else {
            WindowCompat.getInsetsController(window, view).hide(
                androidx.core.view.WindowInsetsCompat.Type.systemBars()
            )
            onDispose {
                tts.stop()
                tts.shutdown()
                window.attributes = window.attributes.apply { screenBrightness = oldBrightness }
                WindowCompat.getInsetsController(window, view).show(androidx.core.view.WindowInsetsCompat.Type.systemBars())
            }
        }
    }

    LaunchedEffect(state.prices) {
        while (state.prices.isNotEmpty()) {
            state.prices.indices.forEach { index ->
                delay(1_700)
                listState.animateScrollToItem(index)
            }
        }
    }

    Box(Modifier.fillMaxSize().background(SanteBlack)) {
        Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = SanteYellow)
                }
                Row {
                    IconButton(onClick = {
                        activity?.window?.attributes = activity?.window?.attributes?.apply { screenBrightness = 1f }
                    }) {
                        Icon(Icons.Filled.WbSunny, contentDescription = "Max brightness", tint = SanteYellow)
                    }
                    IconButton(onClick = { textSize = (textSize - 4f).coerceAtLeast(30f) }) {
                        Icon(Icons.Filled.TextDecrease, contentDescription = "Decrease text", tint = SanteYellow)
                    }
                    IconButton(onClick = { textSize = (textSize + 4f).coerceAtMost(70f) }) {
                        Icon(Icons.Filled.TextIncrease, contentDescription = "Increase text", tint = SanteYellow)
                    }
                    IconButton(onClick = {
                        val speech = state.prices.joinToString(". ") { "${it.productName}, rupees ${it.price.formatMoney()} per kg" }
                        tts.language = Locale("en", "IN")
                        tts.speak(speech, TextToSpeech.QUEUE_FLUSH, null, "prices")
                    }) {
                        Icon(Icons.Filled.RecordVoiceOver, contentDescription = "Announce prices", tint = SanteYellow)
                    }
                }
            }
            LazyColumn(
                state = listState,
                verticalArrangement = Arrangement.spacedBy(18.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(state.prices, key = { it.id }) { price ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            price.productName.uppercase(),
                            color = SanteYellow,
                            fontSize = textSize.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.sp
                        )
                        Text(
                            "₹${price.price.formatMoney()}/kg",
                            color = Color.White,
                            fontSize = textSize.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.sp
                        )
                    }
                }
            }
        }
    }
}
