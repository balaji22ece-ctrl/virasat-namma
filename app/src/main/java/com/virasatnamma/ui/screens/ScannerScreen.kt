package com.virasatnamma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cameraswitch
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.virasatnamma.ui.components.PrimaryButton
import com.virasatnamma.ui.theme.VirasatColors
import com.virasatnamma.viewmodel.ScannerViewModel
import com.virasatnamma.viewmodel.ScannerUiState

/**
 * QR Scanner Screen
 * Allows users to scan QR codes to check-in at heritage sites
 */
@Composable
fun ScannerScreen(
    viewModel: ScannerViewModel,
    onSiteFound: (String) -> Unit,
    onScanReset: () -> Unit
) {
    val scanState = viewModel.scanState.collectAsState().value
    val scannedSiteId = viewModel.scannedSiteId.collectAsState().value
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = VirasatColors.VeryLightGray)
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        ) {
            AsyncImage(
                model = "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e4/Stone_Chariot_of_Hampi.jpg/1200px-Stone_Chariot_of_Hampi.jpg",
                contentDescription = "Scanner banner",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(Color.Black.copy(alpha = 0.35f))
            )
            Text(
                text = "QR Code Scanner",
                style = MaterialTheme.typography.headlineMedium,
                color = VirasatColors.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(16.dp)
            )
        }
        
        // Content
        when (scanState) {
            is ScannerUiState.Idle -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.QrCode,
                        contentDescription = "QR Scanner",
                        tint = VirasatColors.Saffron,
                        modifier = Modifier.weight(1f)
                    )
                    
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Ready to Scan",
                            style = MaterialTheme.typography.headlineSmall,
                            color = VirasatColors.DarkBrown,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        
                        Text(
                            text = "Point your camera at QR codes placed at heritage sites to check-in and unlock special badges",
                            style = MaterialTheme.typography.bodyMedium,
                            color = VirasatColors.MediumGray,
                            textAlign = TextAlign.Center
                        )
                    }
                    
                    PrimaryButton(
                        text = "Open Camera",
                        onClick = {
                            // In real implementation, launch camera here
                            // For demo, simulate a scan
                            viewModel.processScanResult("SITE:site_001")
                        }
                    )
                }
            }
            
            is ScannerUiState.ScanSuccessful -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.Cameraswitch,
                        contentDescription = "Success",
                        tint = VirasatColors.Success,
                        modifier = Modifier.weight(1f)
                    )
                    
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "✓ Scan Successful!",
                            style = MaterialTheme.typography.headlineSmall,
                            color = VirasatColors.Success,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        
                        Text(
                            text = "Found: ${scanState.siteName}",
                            style = MaterialTheme.typography.titleMedium,
                            color = VirasatColors.DarkBrown,
                            textAlign = TextAlign.Center
                        )
                    }
                    
                    PrimaryButton(
                        text = "View Site Details",
                        onClick = {
                            scannedSiteId?.let { onSiteFound(it) }
                        }
                    )
                    
                    androidx.compose.material3.Button(
                        onClick = {
                            viewModel.resetScan()
                            onScanReset()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                    ) {
                        Text("Scan Another Code")
                    }
                }
            }
            
            is ScannerUiState.Error -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "⚠️ Scan Error",
                        style = MaterialTheme.typography.headlineSmall,
                        color = VirasatColors.Error,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    
                    Text(
                        text = scanState.message,
                        style = MaterialTheme.typography.bodyMedium,
                        color = VirasatColors.MediumGray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                    
                    PrimaryButton(
                        text = "Try Again",
                        onClick = { viewModel.resetScan() }
                    )
                }
            }
        }
    }
}
