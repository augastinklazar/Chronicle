package com.example.ui.screens

import android.app.Activity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import com.example.data.cloud.signInWithGoogleInteractive
import com.example.data.cloud.signOutGoogle
import com.example.model.ThemePolarity
import com.example.ui.components.InkHairlineCard
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudAccountUiState
import com.example.viewmodel.CloudSyncStatus

@Composable
fun ArchiveScreen(
    uiState: ChronicleUiState,
    cloudState: CloudAccountUiState,
    onSetThemePolarity: (ThemePolarity) -> Unit,
    onRemoveBookmark: (String) -> Unit,
    onManualSync: () -> Unit,
    onAuthError: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    var isAuthLoading by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .testTag("archive_screen_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item(key = "archive_header") {
                Column {
                    Text(
                        text = "SCHOLAR PORTFOLIO & SYNC",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Archival Folio",
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            // Stats Strip
            item(key = "stats_row") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatTile(
                        icon = Icons.Default.Stars,
                        value = "${uiState.stats.totalXp}",
                        label = "Scholar XP",
                        modifier = Modifier.weight(1f)
                    )
                    StatTile(
                        icon = Icons.Default.LocalFireDepartment,
                        value = "${uiState.stats.currentStreakDays}d",
                        label = "Streak (Best ${uiState.stats.longestStreakDays}d)",
                        modifier = Modifier.weight(1f)
                    )
                    StatTile(
                        icon = Icons.Default.School,
                        value = "${uiState.totalCompletedLessons}/${uiState.totalLessonsCount}",
                        label = "Stories Read",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Optional Google Sign-In & Cloud Sync Card
            item(key = "cloud_sync_card") {
                InkHairlineCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("cloud_sync_card"),
                    borderColor = if (cloudState.signedInUid != null) {
                        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.55f)
                    } else {
                        MaterialTheme.colorScheme.outline
                    }
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val icon = when (cloudState.syncStatus) {
                                CloudSyncStatus.SYNCED -> Icons.Default.CloudDone
                                CloudSyncStatus.SYNCING -> Icons.Default.CloudSync
                                else -> Icons.Default.CloudOff
                            }
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = if (cloudState.signedInUid != null) {
                                    MaterialTheme.colorScheme.tertiary
                                } else {
                                    MaterialTheme.colorScheme.secondary
                                },
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = if (cloudState.signedInUid != null) {
                                    "Cloud Backup Connected"
                                } else {
                                    "Offline-First · Optional Cloud Sync"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        if (cloudState.signedInUid == null) {
                            Text(
                                text = "All 5 eras and your progress work 100% offline with zero login. Sign in with Google anytime to safely merge and back up your progress across devices.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            if (cloudState.syncMessage != null) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = cloudState.syncMessage,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Button(
                                onClick = {
                                    val activity = context as? Activity
                                    if (activity == null) {
                                        onAuthError("Unable to open sign-in from current context.")
                                        return@Button
                                    }
                                    isAuthLoading = true
                                    signInWithGoogleInteractive(
                                        activity = activity,
                                        credentialManager = credentialManager,
                                        scope = scope,
                                        onAuthSuccess = { isAuthLoading = false },
                                        onAuthCancelled = { isAuthLoading = false },
                                        onAuthError = { msg ->
                                            isAuthLoading = false
                                            onAuthError(msg)
                                        }
                                    )
                                },
                                enabled = !isAuthLoading,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("google_sign_in_button")
                            ) {
                                if (isAuthLoading) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(20.dp),
                                        color = MaterialTheme.colorScheme.onPrimary,
                                        strokeWidth = 2.dp
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.AccountCircle,
                                        contentDescription = null,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Sign in with Google", style = MaterialTheme.typography.labelLarge)
                                }
                            }
                        } else {
                            Text(
                                text = cloudState.displayName ?: cloudState.email ?: "Signed-in Scholar",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (cloudState.email != null) {
                                Text(
                                    text = cloudState.email,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (cloudState.syncMessage != null) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = cloudState.syncMessage,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (cloudState.syncStatus == CloudSyncStatus.ERROR) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.tertiary
                                    }
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Button(
                                    onClick = onManualSync,
                                    enabled = cloudState.syncStatus != CloudSyncStatus.SYNCING,
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("sync_now_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Sync,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Sync Now")
                                }

                                OutlinedButton(
                                    onClick = {
                                        signOutGoogle(credentialManager, scope)
                                    },
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("google_sign_out_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.Logout,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Sign Out")
                                }
                            }
                        }
                    }
                }
            }

            // Era Artifacts Collection
            item(key = "artifacts_section_header") {
                Text(
                    text = "COLLECTED ERA ARTIFACTS (${uiState.unlockedArtifacts.size}/${uiState.eras.size})",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            items(uiState.eras, key = { "art_${it.era.id}" }) { eraState ->
                InkHairlineCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = if (eraState.isMastered) {
                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.35f)
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (eraState.isMastered) Icons.Default.WorkspacePremium else Icons.Default.Lock,
                            contentDescription = if (eraState.isMastered) "Unlocked artifact" else "Locked artifact",
                            tint = if (eraState.isMastered) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = eraState.era.artifactName,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = eraState.era.artifactOrigin,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = if (eraState.isMastered) {
                                    eraState.era.artifactDescription
                                } else {
                                    "Master all ${eraState.totalLessons} stories in Era ${eraState.era.romanNumeral} to place this artifact in your folio."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Saved Primary Sources
            item(key = "bookmarks_header") {
                Text(
                    text = "SAVED PRIMARY SOURCES (${uiState.bookmarks.size})",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            if (uiState.bookmarks.isEmpty()) {
                item(key = "bookmarks_empty") {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Bookmark,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "Tap the bookmark icon on any historical primary source quote while reading a story to keep it here for offline reference.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(uiState.bookmarks, key = { it.sourceCardId }) { bookmark ->
                    InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${bookmark.lessonTitle} · ${bookmark.dateStamp}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                IconButton(
                                    onClick = { onRemoveBookmark(bookmark.sourceCardId) },
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.DeleteOutline,
                                        contentDescription = "Remove saved source",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Text(
                                text = "\"${bookmark.quote}\"",
                                style = MaterialTheme.typography.titleMedium,
                                fontStyle = FontStyle.Italic,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "— ${bookmark.attribution}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Reading Polarity Switcher
            item(key = "polarity_card") {
                InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "PAPER POLARITY",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(
                                ThemePolarity.LIGHT to "Parchment",
                                ThemePolarity.DARK to "Nocturne",
                                ThemePolarity.SYSTEM to "System"
                            ).forEach { (polarity, label) ->
                                FilterChip(
                                    selected = uiState.themePolarity == polarity,
                                    onClick = { onSetThemePolarity(polarity) },
                                    label = { Text(label) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier.testTag("theme_${polarity.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            }

            // Open Education & Verification Mission
            item(key = "open_mission_card") {
                InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Default.Public,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Free, Open-Source & Verified History",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Chronicle is built for inclusive global education—zero paywalls, zero punitive heart timers, and 100% offline curriculum grounded in peer-reviewed historiography, UNESCO archives, and public-domain primary sources.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    InkHairlineCard(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
