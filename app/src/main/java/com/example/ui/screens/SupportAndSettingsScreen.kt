package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.HeadsetMic
import androidx.compose.material.icons.filled.LockReset
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.content.CanvaAndHtmlExporter
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudentEntity
import com.example.data.local.SupportTicketEntity
import com.example.data.local.UserPreferences
import com.example.model.AppDestination
import com.example.model.EducationLevel
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenContainer

@Composable
fun SupportAndSettingsScreen(
    activeStudent: StudentEntity?,
    preferences: UserPreferences,
    quizHistory: List<QuizAttemptEntity>,
    tickets: List<SupportTicketEntity>,
    onSetDarkTheme: (Boolean) -> Unit,
    onSetFontScale: (Float) -> Unit,
    onSetDefaultPage: (AppDestination) -> Unit,
    onSetPreferredLevel: (EducationLevel) -> Unit,
    onSetInstantFeedback: (Boolean) -> Unit,
    onUpdatePassword: (String, String) -> Unit,
    onLogout: () -> Unit,
    onOpenPremiumDialog: () -> Unit,
    onDeactivatePremium: () -> Unit,
    onSubmitTicket: (String, String) -> Unit,
    onCopiedMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current

    var currentPwd by remember { mutableStateOf("") }
    var newPwd by remember { mutableStateOf("") }

    var csCategory by remember { mutableStateOf("Bug / Error Kuis") }
    var csDescription by remember { mutableStateOf("") }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. SETTING HALAMAN & TAMPILAN
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Pengaturan 1: Halaman & Tampilan", style = MaterialTheme.typography.headlineSmall)

                    Text("Halaman Awal Setelah Masuk:", style = MaterialTheme.typography.labelLarge)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AppDestination.entries.forEach { dest ->
                            FilterChip(
                                selected = preferences.defaultPage == dest,
                                onClick = { onSetDefaultPage(dest) },
                                label = { Text(dest.label) }
                            )
                        }
                    }

                    Text("Jenjang / Kelas Default:", style = MaterialTheme.typography.labelLarge)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        EducationLevel.entries.forEach { level ->
                            FilterChip(
                                selected = preferences.preferredLevel == level,
                                onClick = { onSetPreferredLevel(level) },
                                label = { Text(level.shortLabel) }
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Mode Gelap Nyaman Mata", style = MaterialTheme.typography.bodyLarge)
                        Switch(
                            checked = preferences.darkTheme,
                            onCheckedChange = onSetDarkTheme,
                            modifier = Modifier.testTag("dark_theme_switch")
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Feedback Langsung Saat Menjawab Kuis", style = MaterialTheme.typography.bodyLarge)
                        Switch(
                            checked = preferences.instantFeedback,
                            onCheckedChange = onSetInstantFeedback
                        )
                    }

                    Text("Ukuran Huruf: ${(preferences.fontScale * 100).toInt()}%", style = MaterialTheme.typography.labelLarge)
                    Slider(
                        value = preferences.fontScale,
                        onValueChange = onSetFontScale,
                        valueRange = 0.85f..1.25f
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = {
                                val html = CanvaAndHtmlExporter.generateSingleFileHtml(
                                    studentName = activeStudent?.displayName ?: "Siswa",
                                    levelLabel = preferences.preferredLevel.label
                                )
                                clipboard.setText(AnnotatedString(html))
                                onCopiedMessage("Kode HTML/CSS/JS satu file berhasil disalin!")
                            }
                        ) {
                            Icon(Icons.Default.Code, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Salin Web HTML")
                        }
                        Button(
                            onClick = {
                                val html = CanvaAndHtmlExporter.generateSingleFileHtml(
                                    studentName = activeStudent?.displayName ?: "Siswa",
                                    levelLabel = preferences.preferredLevel.label
                                )
                                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_SUBJECT, "Media Damar - Halaman Web Belajar")
                                    putExtra(Intent.EXTRA_TEXT, html)
                                }
                                context.startActivity(Intent.createChooser(shareIntent, "Bagikan File Web Media Damar"))
                            }
                        ) {
                            Icon(Icons.Default.Share, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Ekspor HTML")
                        }
                    }
                }
            }
        }

        // 2. SETTING MASUK / DAFTAR PENGGUNA & PREMIUM
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Pengaturan 2: Akun Siswa & Prabayar", style = MaterialTheme.typography.headlineSmall)
                    if (activeStudent != null) {
                        Text("Nama Siswa: ${activeStudent.displayName}", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "Status Paket: ${activeStudent.premiumPlan} • Skor Kuis Terakhir: ${activeStudent.lastScore}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (!activeStudent.isPremium) {
                                Button(onClick = onOpenPremiumDialog) {
                                    Icon(Icons.Default.WorkspacePremium, contentDescription = null)
                                    Spacer(Modifier.width(6.dp))
                                    Text("Aktifkan Premium")
                                }
                            } else {
                                OutlinedButton(onClick = onDeactivatePremium) {
                                    Text("Kembali ke Gratis")
                                }
                            }
                            OutlinedButton(
                                onClick = onLogout,
                                modifier = Modifier.testTag("logout_switch_user_button")
                            ) {
                                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text("Ganti / Daftar Pengguna")
                            }
                        }
                    } else {
                        Button(onClick = onLogout) {
                            Icon(Icons.Default.PersonAdd, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Masuk / Daftar Akun")
                        }
                    }

                    if (quizHistory.isNotEmpty()) {
                        Text("Riwayat Skor Kuis Terbaru:", style = MaterialTheme.typography.labelLarge)
                        quizHistory.take(3).forEach { attempt ->
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "Skor ${attempt.finalScorePercent}% (PG ${attempt.mcqCorrect}/${attempt.mcqTotal}, Essay ${attempt.essayScore}/${attempt.essayMax})" +
                                        if (attempt.usedAutoSolve) " • Auto-Jawab" else "",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // 3. SETTING PASSWORD
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.LockReset, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text("Pengaturan 3: Ubah Password", style = MaterialTheme.typography.headlineSmall)
                    }
                    OutlinedTextField(
                        value = currentPwd,
                        onValueChange = { currentPwd = it },
                        label = { Text("Password Saat Ini") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = newPwd,
                        onValueChange = { newPwd = it },
                        label = { Text("Password Baru (min. 4 karakter)") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            onUpdatePassword(currentPwd, newPwd)
                            currentPwd = ""
                            newPwd = ""
                        },
                        modifier = Modifier.testTag("save_new_password_button")
                    ) {
                        Text("Simpan Password Baru")
                    }
                }
            }
        }

        // 4. BANTUAN / CUSTOMER SERVICE (CS)
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.HeadsetMic, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                        Text("Bantuan & Customer Service (CS)", style = MaterialTheme.typography.headlineSmall)
                    }
                    Text(
                        text = "Mengalami kendala materi, kuis, atau paket prabayar? Laporkan di sini untuk respon bantuan instan.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            "Bug / Error Kuis",
                            "Akses Premium / Prabayar",
                            "Koneksi Canva & Respon Cepat",
                            "Akun & Lupa Password"
                        ).forEach { cat ->
                            FilterChip(
                                selected = csCategory == cat,
                                onClick = { csCategory = cat },
                                label = { Text(cat) }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = csDescription,
                        onValueChange = { csDescription = it },
                        label = { Text("Jelaskan kendala atau kesalahan yang terjadi") },
                        minLines = 3,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("cs_description_input")
                    )
                    Button(
                        onClick = {
                            onSubmitTicket(csCategory, csDescription)
                            csDescription = ""
                        },
                        modifier = Modifier.testTag("submit_cs_ticket_button")
                    ) {
                        Icon(Icons.Default.Send, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Kirim ke Customer Service")
                    }
                }
            }
        }

        if (tickets.isNotEmpty()) {
            item {
                Text("Riwayat Respon Customer Service", style = MaterialTheme.typography.titleMedium)
            }
            items(tickets, key = { it.id }) { ticket ->
                Surface(
                    color = CorrectGreenContainer,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("${ticket.category} • ${ticket.status}", style = MaterialTheme.typography.labelLarge, color = CorrectGreen)
                        Text("Laporan: ${ticket.description}", style = MaterialTheme.typography.bodyMedium)
                        Text("CS Media Damar: ${ticket.autoResponse}", style = MaterialTheme.typography.bodyMedium, color = CorrectGreen)
                    }
                }
            }
        }

        item {
            Text(
                text = "Aplikasi ini dikembangkan oleh Media Damar tahun 2026",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}
