package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.LearningCatalog
import com.example.ui.theme.CanvaCyan
import com.example.ui.theme.CanvaViolet
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenContainer
import com.example.ui.theme.WrongRed
import com.example.ui.theme.WrongRedContainer
import com.example.ui.viewmodel.QuickResponseUiState

@Composable
fun CanvaQuickResponseScreen(
    qrState: QuickResponseUiState,
    bestTimeMs: Long,
    onStartDrill: () -> Unit,
    onAnswerDrill: (Int) -> Unit,
    onCopiedMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val drills = LearningCatalog.quickResponseDrills

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.img_canva_connect_1796368377199),
                        contentDescription = "Ilustrasi integrasi Canva dan sistem respon cepat",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(165.dp)
                            .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    )
                    Column(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Canva & Teori Sistem Respon Cepat",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = "Teori Sistem Respon Cepat menggabungkan stimulus visual singkat (flashcard/poster Canva) dengan umpan balik langsung dalam hitungan detik agar memori jangka panjang terbentuk lebih cepat.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(bottom = 12.dp)
                        ) {
                            Button(
                                onClick = {
                                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.canva.com/education/"))
                                    context.startActivity(intent)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = CanvaViolet),
                                modifier = Modifier.testTag("open_canva_main_button")
                            ) {
                                Icon(Icons.Default.OpenInNew, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text("Buka Canva Edu")
                            }
                            if (bestTimeMs > 0L) {
                                Surface(
                                    color = MaterialTheme.colorScheme.tertiaryContainer,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(Icons.Default.Timer, contentDescription = null)
                                        Text(
                                            text = "Rekor: ${"%.1f".format(bestTimeMs / 1000f)} dtk",
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Interactive Quick Response Drill Section
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Default.Bolt, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                        Text("Latihan Respon Cepat (${drills.size} Kartu Kilat)", style = MaterialTheme.typography.titleLarge)
                    }

                    if (!qrState.isRunning && !qrState.isCompleted) {
                        Text(
                            text = "Jawab 8 stimulus lintas mata pelajaran secepat mungkin untuk menguji refleks konsep Anda.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Button(
                            onClick = onStartDrill,
                            modifier = Modifier.testTag("start_quick_response_button")
                        ) {
                            Text("Mulai Sesi Respon Cepat")
                        }
                    } else if (qrState.isRunning && qrState.currentIndex < drills.size) {
                        val card = drills[qrState.currentIndex]
                        LinearProgressIndicator(
                            progress = { (qrState.currentIndex + 1).toFloat() / drills.size },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Text(
                            text = "Kartu ${qrState.currentIndex + 1}/${drills.size} • ${card.subject.label}",
                            style = MaterialTheme.typography.labelMedium
                        )
                        Text(
                            text = card.stimulus,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            card.choices.forEachIndexed { idx, choice ->
                                OutlinedButton(
                                    onClick = { onAnswerDrill(idx) },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(choice)
                                }
                            }
                        }
                    } else if (qrState.isCompleted) {
                        Surface(
                            color = CorrectGreenContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "Selesai! Skor ${qrState.correctCount}/${drills.size} dalam ${"%.1f".format(qrState.lastElapsedMs / 1000f)} detik",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = CorrectGreen
                                )
                                Text(
                                    text = "Umpan balik instan memperkuat retensi visual sesuai Teori Sistem Respon Cepat.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = CorrectGreen
                                )
                            }
                        }
                        Button(onClick = onStartDrill) {
                            Text("Ulangi Respon Cepat")
                        }
                    }

                    AnimatedVisibility(visible = qrState.lastFeedback != null) {
                        val wasOk = qrState.lastWasCorrect == true
                        Surface(
                            color = if (wasOk) CorrectGreenContainer else WrongRedContainer,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = (if (wasOk) "Respon Tepat! " else "Koreksi Cepat: ") + (qrState.lastFeedback ?: ""),
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (wasOk) CorrectGreen else WrongRed,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "Template Desain Canva Per Mata Pelajaran",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        items(LearningCatalog.canvaTemplates, key = { it.id }) { template ->
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        color = CanvaCyan.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = template.subject.label,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFF0E7490),
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Text(template.title, style = MaterialTheme.typography.titleMedium)
                    Text(
                        template.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(template.canvaUrl))
                                context.startActivity(intent)
                            }
                        ) {
                            Icon(Icons.Default.OpenInNew, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Buka Template")
                        }
                        OutlinedButton(
                            onClick = {
                                clipboard.setText(AnnotatedString(template.quickPrompt))
                                onCopiedMessage("Prompt Canva disalin ke clipboard!")
                            }
                        ) {
                            Icon(Icons.Default.ContentCopy, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Salin Prompt")
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "Aplikasi ini dikembangkan oleh Media Damar tahun 2026",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 6.dp)
            )
        }
    }
}
