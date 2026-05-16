package com.virasatnamma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.virasatnamma.ui.components.HeritagePreviewCard
import com.virasatnamma.ui.theme.VirasatColors
import com.virasatnamma.viewmodel.PassportViewModel
import com.virasatnamma.viewmodel.PassportUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Digital Passport Screen
 * Shows user's visited sites and progress
 */
@Composable
fun PassportScreen(
    viewModel: PassportViewModel,
    onSiteClick: (String, String) -> Unit
) {
    val passportData = viewModel.passportData.collectAsState().value
    val visits = viewModel.visits.collectAsState().value
    val uiState = viewModel.uiState.collectAsState().value
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = VirasatColors.VeryLightGray)
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        ) {
            AsyncImage(
                model = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3b/Vijayanagara_ruins_Hampi.jpg/1200px-Vijayanagara_ruins_Hampi.jpg",
                contentDescription = "Passport banner",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(Color.Black.copy(alpha = 0.35f))
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.EmojiEvents,
                        contentDescription = "Passport",
                        tint = VirasatColors.Gold,
                        modifier = Modifier.height(32.dp)
                    )
                    Text(
                        text = "Digital Passport",
                        style = MaterialTheme.typography.headlineMedium,
                        color = VirasatColors.White,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                Text(
                    text = "Your heritage discovery journey",
                    style = MaterialTheme.typography.bodySmall,
                    color = VirasatColors.Cream
                )
            }
        }
        
        // Content
        when (uiState) {
            is PassportUiState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    color = VirasatColors.Saffron
                )
            }
            
            is PassportUiState.Success -> {
                if (passportData != null) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Progress Card
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        color = VirasatColors.White,
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                    .padding(16.dp)
                            ) {
                                Column(
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Text(
                                        text = "Your Progress",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = VirasatColors.DarkBrown,
                                        fontWeight = FontWeight.Bold
                                    )
                                    
                                    // Progress Stats
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                                    ) {
                                        Column(
                                            modifier = Modifier.weight(1f),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                text = "${passportData.visitedSites}",
                                                style = MaterialTheme.typography.displaySmall,
                                                color = VirasatColors.Saffron,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = "Visited",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = VirasatColors.MediumGray
                                            )
                                        }
                                        
                                        Column(
                                            modifier = Modifier.weight(1f),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                text = "${passportData.totalSites}",
                                                style = MaterialTheme.typography.displaySmall,
                                                color = VirasatColors.Gold,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = "Total",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = VirasatColors.MediumGray
                                            )
                                        }
                                    }
                                    
                                    // Progress Bar
                                    Column(
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "Completion",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = VirasatColors.DarkBrown
                                            )
                                            Text(
                                                text = "%.0f%%".format(passportData.visitPercentage),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = VirasatColors.Saffron,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        
                                        LinearProgressIndicator(
                                            progress = passportData.visitPercentage / 100f,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(8.dp)
                                                .clip(RoundedCornerShape(4.dp)),
                                            color = VirasatColors.Saffron,
                                            trackColor = VirasatColors.LightGray
                                        )
                                    }
                                }
                            }
                        }
                        
                        // Visits Section Header
                        if (visits.isNotEmpty()) {
                            item {
                                Text(
                                    text = "✓ Your Visits",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = VirasatColors.DarkBrown,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            
                            items(visits) { visit ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(
                                            color = VirasatColors.White,
                                            shape = RoundedCornerShape(12.dp)
                                        )
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { onSiteClick(visit.siteId, visit.siteName) }
                                ) {
                                    Column {
                                        // Image at the top of the name
                                        if (visit.siteImageUrl.isNotEmpty()) {
                                            AsyncImage(
                                                model = visit.siteImageUrl,
                                                contentDescription = visit.siteName,
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(140.dp),
                                                contentScale = ContentScale.Crop
                                            )
                                        }
                                        
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(12.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                Text(
                                                    text = visit.siteName,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    color = VirasatColors.DarkBrown,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(
                                                    text = "Visited on ${formatDate(visit.timestamp)}",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = VirasatColors.MediumGray
                                                )
                                            }
                                            
                                            Box(
                                                modifier = Modifier
                                                    .background(
                                                        color = VirasatColors.Gold,
                                                        shape = RoundedCornerShape(50)
                                                    )
                                                    .padding(8.dp)
                                            ) {
                                                Text(
                                                    text = "✓",
                                                    style = MaterialTheme.typography.labelLarge,
                                                    color = VirasatColors.DarkBrown,
                                                    fontSize = 14.sp
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            item {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(32.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Info,
                                        contentDescription = "No visits",
                                        tint = VirasatColors.Saffron,
                                        modifier = Modifier.size(48.dp)
                                    )
                                    Text(
                                        text = "No visits yet. Start exploring!",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = VirasatColors.MediumGray,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                        
                        item {
                            Box(modifier = Modifier.height(16.dp))
                        }
                    }
                }
            }
            
            is PassportUiState.Error -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Error: ${uiState.message}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = VirasatColors.Error,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}

private fun formatDate(timestamp: Long): String {
    val date = Date(timestamp)
    val format = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    return format.format(date)
}
