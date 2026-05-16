package com.virasatnamma.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.virasatnamma.ui.components.AudioPlayButton
import com.virasatnamma.ui.components.CheckInBadge
import com.virasatnamma.ui.components.LanguageToggleChip
import com.virasatnamma.ui.theme.VirasatColors
import com.virasatnamma.viewmodel.SiteDetailsViewModel
import java.util.Locale

/**
 * Site Details Screen
 * Displays full site information with audio guide (Text-to-Speech), check-in, and language toggle
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SiteDetailsScreen(
    siteId: String,
    viewModel: SiteDetailsViewModel,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    var isTtsReady by remember { mutableStateOf(false) }

    // Initialize TTS
    DisposableEffect(context) {
        var ttsInstance: TextToSpeech? = null
        ttsInstance = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                ttsInstance?.setLanguage(Locale("en", "IN"))
                isTtsReady = true
            }
        }
        tts = ttsInstance
        onDispose {
            ttsInstance?.stop()
            ttsInstance?.shutdown()
        }
    }

    LaunchedEffect(siteId) {
        viewModel.loadSiteDetails(siteId)
    }
    
    val siteDetails = viewModel.siteDetails.collectAsState().value
    val isVisited = viewModel.isVisited.collectAsState().value
    val isAudioPlaying = viewModel.isAudioPlaying.collectAsState().value
    val language = viewModel.language.collectAsState().value

    // Control TTS based on UI state
    LaunchedEffect(isAudioPlaying, siteDetails, language, isTtsReady) {
        val currentTts = tts
        val site = siteDetails
        if (currentTts != null && site != null && isTtsReady) {
            if (isAudioPlaying) {
                val textToSpeak = if (language == "EN") site.descriptionEn else site.descriptionKn
                val locale = if (language == "KN") Locale("kn", "IN") else Locale("en", "IN")
                
                val languageResult = currentTts.setLanguage(locale)
                if (languageResult == TextToSpeech.LANG_MISSING_DATA || languageResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                    currentTts.setLanguage(Locale("en", "IN"))
                }
                currentTts.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, "site_audio_${site.id}")
            } else {
                currentTts.stop()
            }
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = VirasatColors.VeryLightGray)
    ) {
        if (siteDetails != null) {
            // Top Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = VirasatColors.White)
                    .padding(horizontal = 8.dp, vertical = 8.dp)
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = VirasatColors.DarkBrown
                    )
                }
            }
            
            // Scrollable Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Hero Image
                AsyncImage(
                    model = siteDetails.imageUrl,
                    contentDescription = siteDetails.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )
                
                // Title and Category
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = siteDetails.name,
                        style = MaterialTheme.typography.headlineMedium,
                        color = VirasatColors.DarkBrown,
                        fontWeight = FontWeight.Bold
                    )
                    
                    androidx.compose.material3.Badge(
                        modifier = Modifier.padding(bottom = 8.dp),
                        containerColor = VirasatColors.Gold
                    ) {
                        Text(
                            text = "${siteDetails.category} • Est. ${siteDetails.yearEstablished}",
                            style = MaterialTheme.typography.labelSmall,
                            color = VirasatColors.DarkBrown,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
                
                // Language Toggle
                LanguageToggleChip(
                    currentLanguage = language,
                    onLanguageChange = { 
                        // Stop audio if it's playing during language change
                        if (isAudioPlaying) viewModel.toggleAudioPlayback()
                        viewModel.toggleLanguage() 
                    }
                )
                
                // Description
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "About",
                        style = MaterialTheme.typography.titleMedium,
                        color = VirasatColors.DarkBrown,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Text(
                        text = if (language == "EN") 
                            siteDetails.descriptionEn else siteDetails.descriptionKn,
                        style = MaterialTheme.typography.bodyMedium,
                        color = VirasatColors.DarkGray
                    )
                }
                
                // Hidden Facts
                if (siteDetails.hiddenFacts.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "🔍 Hidden Facts",
                            style = MaterialTheme.typography.titleMedium,
                            color = VirasatColors.DarkBrown,
                            fontWeight = FontWeight.Bold
                        )
                        
                        siteDetails.hiddenFacts.forEach { fact ->
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        color = VirasatColors.Cream.copy(alpha = 0.5f),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = "• $fact",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = VirasatColors.DarkBrown
                                )
                            }
                        }
                    }
                }
                
                // Audio Guide
                AudioPlayButton(
                    isPlaying = isAudioPlaying,
                    onToggle = { viewModel.toggleAudioPlayback() }
                )
                
                // Check-in Button
                CheckInBadge(
                    isVisited = isVisited,
                    onCheckIn = { viewModel.performCheckIn() }
                )
                
                // Padding for scroll
                Box(modifier = Modifier.height(16.dp))
            }
        }
    }
}
