package com.virasatnamma.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.virasatnamma.ui.theme.VirasatColors

/**
 * Primary Action Button
 * Saffron colored button for main actions
 */
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = VirasatColors.Saffron,
            contentColor = VirasatColors.White,
            disabledContainerColor = VirasatColors.LightGray,
            disabledContentColor = VirasatColors.MediumGray
        ),
        shape = RoundedCornerShape(12.dp),
        enabled = enabled
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

/**
 * Secondary Action Button
 */
@Composable
fun SecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = VirasatColors.Beige,
            contentColor = VirasatColors.DarkBrown
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = VirasatColors.DarkBrown
        )
    }
}

/**
 * Audio Playback Button
 */
@Composable
fun AudioPlayButton(
    isPlaying: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onToggle,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = VirasatColors.Gold,
            contentColor = VirasatColors.DarkBrown
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Icon(
            imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
            contentDescription = if (isPlaying) "Pause narration" else "Play narration",
            modifier = Modifier.padding(end = 8.dp)
        )
        Text(
            text = if (isPlaying) "Pause Description" else "Play Description",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

/**
 * Language Toggle Chip
 */
@Composable
fun LanguageToggleChip(
    currentLanguage: String,
    onLanguageChange: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(
                color = VirasatColors.Beige.copy(alpha = 0.3f),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(4.dp)
    ) {
        Button(
            onClick = onLanguageChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(40.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (currentLanguage == "EN") 
                    VirasatColors.Saffron else VirasatColors.Beige,
                contentColor = VirasatColors.White
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "Language: $currentLanguage",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

/**
 * Check-in Badge Button
 */
@Composable
fun CheckInBadge(
    isVisited: Boolean,
    onCheckIn: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = { onCheckIn?.invoke() },
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isVisited) VirasatColors.Success else VirasatColors.Saffron,
            contentColor = VirasatColors.White
        ),
        shape = RoundedCornerShape(12.dp),
        enabled = !isVisited
    ) {
        Text(
            text = if (isVisited) "✓ Visited" else "Check-In",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
    }
}
