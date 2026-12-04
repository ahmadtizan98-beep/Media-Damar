package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.QuizCatalog
import com.example.model.EssayQuestion
import com.example.model.McqQuestion
import com.example.model.SubjectArea
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenContainer
import com.example.ui.theme.WrongRed
import com.example.ui.theme.WrongRedContainer
import com.example.ui.viewmodel.QuizUiState

@Composable
fun QuizScreen(
    quizState: QuizUiState,
    isPremiumUser: Boolean,
    instantFeedback: Boolean,
    onSelectSubjectFilter: (SubjectArea?) -> Unit,
    onSelectMcq: (Int, Int) -> Unit,
    onUpdateEssay: (Int, String) -> Unit,
    onAutoSolveAll: () -> Unit,
    onSubmitQuiz: () -> Unit,
    onResetQuiz: () -> Unit,
    onShowPremiumDialog: (Boolean) -> Unit,
    onActivatePremium: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredMcqs = remember(quizState.selectedSubjectFilter) {
        QuizCatalog.mcqQuestions.filter {
            quizState.selectedSubjectFilter == null || it.subject == quizState.selectedSubjectFilter
        }
    }
    val filteredEssays = remember(quizState.selectedSubjectFilter) {
        QuizCatalog.essayQuestions.filter {
            quizState.selectedSubjectFilter == null || it.subject == quizState.selectedSubjectFilter
        }
    }

    if (quizState.showPremiumDialog) {
        PremiumPrepaidDialog(
            onDismiss = { onShowPremiumDialog(false) },
            onActivate = onActivatePremium
        )
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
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
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Kuis Media Damar: 30 PG & 5 Essay", style = MaterialTheme.typography.headlineSmall)
                            Text(
                                text = if (isPremiumUser) "Status: Paket Premium Prabayar Aktif (35/35 Soal)"
                                else "Gratis: 20 PG & 3 Essay • Soal 21-30 & Essay 4-5 Premium",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onAutoSolveAll,
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                            modifier = Modifier.testTag("auto_solve_all_button")
                        ) {
                            Icon(Icons.Default.AutoFixHigh, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Jawab Semua Otomatis")
                        }
                        Button(
                            onClick = onSubmitQuiz,
                            modifier = Modifier.testTag("submit_quiz_button")
                        ) {
                            Icon(Icons.Default.TaskAlt, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Hitung Skor Akhir")
                        }
                        OutlinedButton(
                            onClick = onResetQuiz,
                            modifier = Modifier.testTag("reset_quiz_button")
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Ulangi")
                        }
                        if (!isPremiumUser) {
                            Button(
                                onClick = { onShowPremiumDialog(true) },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                                modifier = Modifier.testTag("open_premium_button")
                            ) {
                                Icon(Icons.Default.WorkspacePremium, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text("Buka Premium")
                            }
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = quizState.selectedSubjectFilter == null,
                            onClick = { onSelectSubjectFilter(null) },
                            label = { Text("Semua (30 PG + 5 Essay)") }
                        )
                        SubjectArea.entries.forEach { subject ->
                            FilterChip(
                                selected = quizState.selectedSubjectFilter == subject,
                                onClick = { onSelectSubjectFilter(subject) },
                                label = { Text(subject.shortName) }
                            )
                        }
                    }
                }
            }
        }

        if (quizState.isSubmitted) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = CorrectGreenContainer),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_score_summary_card")
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Skor Akhir Anda: ${quizState.finalScorePercent} / 100",
                            style = MaterialTheme.typography.headlineSmall,
                            color = CorrectGreen
                        )
                        Text(
                            text = "Pilihan Ganda Benar: ${quizState.mcqCorrectCount} • Total Skor Essay: ${quizState.essayTotalScore}",
                            style = MaterialTheme.typography.titleMedium,
                            color = CorrectGreen
                        )
                        if (quizState.usedAutoSolve) {
                            Text(
                                text = "Mode Jawab Otomatis aktif: seluruh soal telah diisi kunci jawaban dan pembahasan lengkap.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = CorrectGreen
                            )
                        }
                        OutlinedButton(onClick = onResetQuiz) {
                            Icon(Icons.Default.Refresh, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Ulangi Kuis Dari Awal")
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "Bagian A: Pilihan Ganda (${filteredMcqs.size} Soal)",
                style = MaterialTheme.typography.titleLarge
            )
        }

        items(filteredMcqs, key = { "mcq_${it.number}" }) { question ->
            McqQuestionCard(
                question = question,
                selectedOption = quizState.mcqAnswers[question.number],
                isLocked = question.isPremium && !isPremiumUser,
                showResult = quizState.isSubmitted || (instantFeedback && quizState.mcqAnswers.containsKey(question.number)),
                onSelectOption = { optIdx -> onSelectMcq(question.number, optIdx) },
                onUnlockPremium = { onShowPremiumDialog(true) }
            )
        }

        item {
            Text(
                text = "Bagian B: Soal Essay (${filteredEssays.size} Soal)",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        items(filteredEssays, key = { "essay_${it.number}" }) { essay ->
            EssayQuestionCard(
                essay = essay,
                currentAnswer = quizState.essayAnswers[essay.number] ?: "",
                autoScore = quizState.essayAutoScores[essay.number],
                isSubmitted = quizState.isSubmitted,
                isLocked = essay.isPremium && !isPremiumUser,
                onValueChange = { onUpdateEssay(essay.number, it) },
                onUnlockPremium = { onShowPremiumDialog(true) }
            )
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

@Composable
private fun McqQuestionCard(
    question: McqQuestion,
    selectedOption: Int?,
    isLocked: Boolean,
    showResult: Boolean,
    onSelectOption: (Int) -> Unit,
    onUnlockPremium: () -> Unit
) {
    val letters = listOf("A", "B", "C", "D")
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Soal #${question.number} • ${question.subject.shortName} (${question.level.shortLabel})",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                if (question.isPremium) {
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = if (isLocked) "PREMIUM TERKUNCI" else "PREMIUM AKTIF",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            if (isLocked) {
                Text(
                    text = "Soal Premium #${question.number} (${question.subject.label}) khusus pengguna paket Prabayar.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Button(onClick = onUnlockPremium) {
                    Icon(Icons.Default.Lock, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Aktifkan Paket Prabayar")
                }
            } else {
                Text(question.question, style = MaterialTheme.typography.titleMedium)

                question.options.forEachIndexed { idx, optText ->
                    val isSelected = selectedOption == idx
                    val isCorrect = idx == question.correctIndex
                    val bgColor = when {
                        showResult && isCorrect -> CorrectGreenContainer
                        showResult && isSelected && !isCorrect -> WrongRedContainer
                        isSelected -> MaterialTheme.colorScheme.primaryContainer
                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                    }
                    val borderColor = when {
                        showResult && isCorrect -> CorrectGreen
                        showResult && isSelected && !isCorrect -> WrongRed
                        isSelected -> MaterialTheme.colorScheme.primary
                        else -> Color.Transparent
                    }

                    Surface(
                        onClick = { onSelectOption(idx) },
                        color = bgColor,
                        shape = RoundedCornerShape(12.dp),
                        border = if (borderColor != Color.Transparent) BorderStroke(1.5.dp, borderColor) else null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("mcq_${question.number}_opt_$idx")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "${letters[idx]}.",
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(optText, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                            if (showResult && isCorrect) {
                                Icon(Icons.Default.CheckCircle, contentDescription = "Benar", tint = CorrectGreen)
                            }
                        }
                    }
                }

                AnimatedVisibility(visible = showResult) {
                    val answeredCorrectly = selectedOption == question.correctIndex
                    Surface(
                        color = if (answeredCorrectly) CorrectGreenContainer else WrongRedContainer,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = (if (answeredCorrectly) "Benar! " else "Pembahasan: ") + question.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (answeredCorrectly) CorrectGreen else WrongRed,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EssayQuestionCard(
    essay: EssayQuestion,
    currentAnswer: String,
    autoScore: Int?,
    isSubmitted: Boolean,
    isLocked: Boolean,
    onValueChange: (String) -> Unit,
    onUnlockPremium: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Essay #${essay.number} • ${essay.subject.label}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
                if (essay.isPremium) {
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = if (isLocked) "PREMIUM TERKUNCI" else "PREMIUM AKTIF",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            if (isLocked) {
                Text(
                    text = "Soal Essay Premium #${essay.number} tersedia pada paket Prabayar Media Damar.",
                    style = MaterialTheme.typography.bodyMedium
                )
                Button(onClick = onUnlockPremium) {
                    Icon(Icons.Default.Lock, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Aktifkan Paket Prabayar")
                }
            } else {
                Text(essay.question, style = MaterialTheme.typography.titleMedium)

                OutlinedTextField(
                    value = currentAnswer,
                    onValueChange = onValueChange,
                    label = { Text("Jawaban Essay Anda") },
                    minLines = 3,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("essay_input_${essay.number}")
                )

                AnimatedVisibility(visible = isSubmitted) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Skor Essay: ${autoScore ?: 0} / 20",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = "Kunci Jawaban: ${essay.modelAnswer}",
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                text = "Rubrik: ${essay.rubricNote}",
                                style = MaterialTheme.typography.bodyMedium,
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
fun PremiumPrepaidDialog(
    onDismiss: () -> Unit,
    onActivate: (String, String) -> Unit
) {
    var selectedPlan by remember { mutableStateOf("Prabayar Bulanan (Rp25.000)") }
    var voucherCode by remember { mutableStateOf("ALLSTUDYPRO") }

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Default.WorkspacePremium, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary) },
        title = { Text("Paket Premium / Prabayar Media Damar") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Buka seluruh soal Pilihan Ganda #21–30, Essay #4–5, dan ringkasan materi PRO lintas jenjang.",
                    style = MaterialTheme.typography.bodyMedium
                )
                listOf(
                    "Prabayar Harian (Rp5.000)",
                    "Prabayar Bulanan (Rp25.000)",
                    "Prabayar Semester (Rp99.000)"
                ).forEach { plan ->
                    FilterChip(
                        selected = selectedPlan == plan,
                        onClick = { selectedPlan = plan },
                        label = { Text(plan) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                OutlinedTextField(
                    value = voucherCode,
                    onValueChange = { voucherCode = it },
                    label = { Text("Kode Voucher Prabayar") },
                    supportingText = { Text("Gunakan kode demo: ALLSTUDYPRO atau BELAJAR2026") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("premium_voucher_input")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onActivate(selectedPlan, voucherCode) },
                modifier = Modifier.testTag("confirm_activate_premium_button")
            ) {
                Text("Aktifkan Sekarang")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Tutup")
            }
        }
    )
}
