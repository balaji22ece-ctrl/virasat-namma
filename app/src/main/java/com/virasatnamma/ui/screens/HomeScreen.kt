package com.virasatnamma.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.virasatnamma.data.local.LocationCardState
import com.virasatnamma.ui.components.HeritageLocationCard
import com.virasatnamma.ui.theme.VirasatColors
import com.virasatnamma.viewmodel.HomeUiState
import com.virasatnamma.viewmodel.HomeViewModel

/**
 * Home Screen - Heritage Site Discovery
 * Displays nearby heritage sites in card layout
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onSiteClick: (String) -> Unit,
    onScannerClick: () -> Unit,
    onPassportClick: () -> Unit
) {
    val uiState = viewModel.uiState.collectAsState().value
    val nearestSites = viewModel.nearestSites.collectAsState().value
    val selectedCategory = viewModel.selectedCategory.collectAsState().value
    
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
                model = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/46/Hampi_peaceful_landscape.jpg/1200px-Hampi_peaceful_landscape.jpg",
                contentDescription = "Heritage banner",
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
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Virasat-Namma",
                            style = MaterialTheme.typography.headlineMedium,
                            color = VirasatColors.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Discover Karnataka's Heritage",
                            style = MaterialTheme.typography.bodySmall,
                            color = VirasatColors.Cream
                        )
                    }

                    IconButton(onClick = { viewModel.refresh() }) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = "Refresh",
                            tint = VirasatColors.White
                        )
                    }
                }

                // Category Filter
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("All", "Temple", "Monument", "Palace", "Historical Market").forEach { category ->
                        androidx.compose.material3.FilterChip(
                            selected = selectedCategory == category,
                            onClick = { viewModel.filterByCategory(category) },
                            label = { Text(category) },
                            colors = androidx.compose.material3.FilterChipDefaults.filterChipColors(
                                selectedContainerColor = VirasatColors.Gold,
                                selectedLabelColor = VirasatColors.DarkBrown,
                                containerColor = VirasatColors.Cream,
                                labelColor = VirasatColors.DarkBrown
                            )
                        )
                    }
                }
            }
        }

        // Content
        Box(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
        ) {
            when (uiState) {
                is HomeUiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = VirasatColors.Saffron
                    )
                }
                
                is HomeUiState.Success -> {
                    if (nearestSites.isEmpty()) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = "No sites",
                                tint = VirasatColors.Saffron,
                                modifier = Modifier.padding(16.dp)
                            )
                            Text(
                                text = "No heritage sites found",
                                style = MaterialTheme.typography.bodyLarge,
                                color = VirasatColors.MediumGray,
                                textAlign = TextAlign.Center
                            )
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(nearestSites) { site ->
                                HeritageLocationCard(
                                    locationState = site,
                                    onCardClick = { onSiteClick(site.location.id) }
                                )
                            }
                        }
                    }
                }
                
                is HomeUiState.Error -> {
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
}
