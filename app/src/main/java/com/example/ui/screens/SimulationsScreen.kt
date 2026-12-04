package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Science
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.SimulationType
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenContainer
import com.example.ui.theme.WrongRed
import com.example.ui.theme.WrongRedContainer
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun SimulationsScreen(
    modifier: Modifier = Modifier
) {
    var selectedSim by remember { mutableStateOf(SimulationType.MATH_LINEAR_GRAPH) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Laboratorium Simulasi & Animasi",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Pilih mata pelajaran di bawah untuk mencoba simulasi visual interaktif secara langsung.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SimulationType.entries.forEach { sim ->
                    FilterChip(
                        selected = sim == selectedSim,
                        onClick = { selectedSim = sim },
                        label = { Text(sim.subject.shortName) },
                        modifier = Modifier.testTag("sim_chip_${sim.name}")
                    )
                }
            }
        }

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
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            color = Color(selectedSim.subject.accentHex).copy(alpha = 0.14f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Science,
                                contentDescription = selectedSim.title,
                                tint = Color(selectedSim.subject.accentHex),
                                modifier = Modifier.padding(8.dp)
                            )
                        }
                        Column {
                            Text(
                                text = selectedSim.title,
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                text = selectedSim.shortDesc,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    when (selectedSim) {
                        SimulationType.MATH_LINEAR_GRAPH -> MathLinearSimulation()
                        SimulationType.PHYSICS_SOLAR_WAVE -> PhysicsSolarWaveSimulation()
                        SimulationType.BIOLOGY_CIRCULATION -> BiologyCirculationSimulation()
                        SimulationType.CHEMISTRY_ATOM_PH -> ChemistryAtomPhSimulation()
                        SimulationType.INDO_SPOK_BUILDER -> IndonesianSpokSimulation()
                        SimulationType.ENGLISH_TENSE_MACHINE -> EnglishTenseSimulation()
                        SimulationType.IPS_SUPPLY_DEMAND -> IpsSupplyDemandSimulation()
                        SimulationType.TECH_BINARY_LOGIC -> InformaticsBinarySimulation()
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

@Composable
private fun MathLinearSimulation() {
    var gradientM by remember { mutableFloatStateOf(1.5f) }
    var interceptC by remember { mutableFloatStateOf(1f) }
    val pulse by rememberInfiniteTransition(label = "math_pulse").animateFloat(
        initialValue = 6f,
        targetValue = 13f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "pulse_r"
    )

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Persamaan: y = ${"%.1f".format(gradientM)}x + (${"%.1f".format(interceptC)})",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.padding(12.dp)
            )
        }

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xFF0F172A))
        ) {
            val w = size.width
            val h = size.height
            val cx = w / 2f
            val cy = h / 2f
            val scale = minOf(w, h) / 12f

            // Grid lines
            for (i in -6..6) {
                drawLine(Color(0xFF1E293B), Offset(cx + i * scale, 0f), Offset(cx + i * scale, h), 1f)
                drawLine(Color(0xFF1E293B), Offset(0f, cy - i * scale), Offset(w, cy - i * scale), 1f)
            }
            // Axes
            drawLine(Color(0xFF94A3B8), Offset(0f, cy), Offset(w, cy), 3f)
            drawLine(Color(0xFF94A3B8), Offset(cx, 0f), Offset(cx, h), 3f)

            // Line y = mx + c
            val x1 = -6f
            val y1 = gradientM * x1 + interceptC
            val x2 = 6f
            val y2 = gradientM * x2 + interceptC
            drawLine(
                color = Color(0xFF38BDF8),
                start = Offset(cx + x1 * scale, cy - y1 * scale),
                end = Offset(cx + x2 * scale, cy - y2 * scale),
                strokeWidth = 6f,
                cap = StrokeCap.Round
            )
            // Intercept dot (0, c)
            val dotY = cy - interceptC * scale
            drawCircle(Color(0xFFFBBF24), radius = pulse, center = Offset(cx, dotY))
        }

        Text("Gradien (m): ${"%.1f".format(gradientM)}", style = MaterialTheme.typography.labelLarge)
        Slider(value = gradientM, onValueChange = { gradientM = it }, valueRange = -3f..3f)

        Text("Titik Potong Y (c): ${"%.1f".format(interceptC)}", style = MaterialTheme.typography.labelLarge)
        Slider(value = interceptC, onValueChange = { interceptC = it }, valueRange = -4f..4f)
    }
}

@Composable
private fun PhysicsSolarWaveSimulation() {
    var speedFactor by remember { mutableFloatStateOf(1f) }
    var waveFreq by remember { mutableFloatStateOf(2.5f) }
    val anim = rememberInfiniteTransition(label = "physics")
    val phase by anim.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(4000, easing = LinearEasing)),
        label = "orbit_phase"
    )

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Tata Surya & Gelombang
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xFF090D1F))
        ) {
            val sunCenter = Offset(size.width * 0.28f, size.height * 0.5f)
            val maxR = minOf(size.width * 0.24f, size.height * 0.44f)
            drawCircle(Color(0xFFF59E0B), radius = 20f, center = sunCenter)

            val planets = listOf(
                Triple(0.38f, 1.8f, Color(0xFF94A3B8)),
                Triple(0.62f, 1.3f, Color(0xFF38BDF8)),
                Triple(0.88f, 0.9f, Color(0xFFEF4444))
            )
            planets.forEach { (rRatio, speedMult, color) ->
                val r = maxR * rRatio
                drawCircle(Color(0xFF334155), radius = r, center = sunCenter, style = Stroke(2f))
                val angle = phase * speedMult * speedFactor
                val px = sunCenter.x + r * cos(angle)
                val py = sunCenter.y + r * sin(angle)
                drawCircle(color, radius = 8f, center = Offset(px, py))
            }

            // Sinusoidal Wave on Right Half
            val waveStart = size.width * 0.54f
            val waveWidth = size.width * 0.42f
            val midY = size.height * 0.5f
            drawLine(Color(0xFF475569), Offset(waveStart, midY), Offset(waveStart + waveWidth, midY), 2f)
            val path = Path()
            val steps = 60
            for (i in 0..steps) {
                val t = i.toFloat() / steps
                val x = waveStart + t * waveWidth
                val y = midY + sin(t * waveFreq * 2f * PI.toFloat() - phase * 2f) * (size.height * 0.28f)
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            drawPath(path, color = Color(0xFF2DD4BF), style = Stroke(width = 5f, cap = StrokeCap.Round))
        }

        Text("Kecepatan Orbit Tata Surya: ${"%.1f".format(speedFactor)}x", style = MaterialTheme.typography.labelLarge)
        Slider(value = speedFactor, onValueChange = { speedFactor = it }, valueRange = 0.2f..3.0f)

        Text("Frekuensi Gelombang (f): ${"%.1f".format(waveFreq)} Hz", style = MaterialTheme.typography.labelLarge)
        Slider(value = waveFreq, onValueChange = { waveFreq = it }, valueRange = 1f..5f)
    }
}

@Composable
private fun BiologyCirculationSimulation() {
    var bpm by remember { mutableFloatStateOf(72f) }
    val anim = rememberInfiniteTransition(label = "bio")
    val flowProgress by anim.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween((60000f / bpm * 2f).toInt().coerceIn(700, 3000), easing = LinearEasing)),
        label = "blood_flow"
    )
    val lungScale by anim.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(tween(1400), RepeatMode.Reverse),
        label = "lung_breath"
    )

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xFF06211F))
        ) {
            val w = size.width
            val h = size.height
            val heartPos = Offset(w * 0.25f, h * 0.5f)
            val lungPos = Offset(w * 0.75f, h * 0.5f)
            val rx = w * 0.32f
            val ry = h * 0.30f
            val center = Offset(w * 0.5f, h * 0.5f)

            // Oval loop representing blood circulation
            drawOval(
                color = Color(0xFF134E4A),
                topLeft = Offset(center.x - rx, center.y - ry),
                size = androidx.compose.ui.geometry.Size(rx * 2, ry * 2),
                style = Stroke(width = 16f)
            )
            // Heart & Lung indicators
            drawCircle(Color(0xFFEF4444), radius = 26f * lungScale, center = heartPos)
            drawCircle(Color(0xFF38BDF8), radius = 28f * lungScale, center = lungPos)

            // Moving blood cells along oval
            for (i in 0 until 6) {
                val angle = ((flowProgress + i / 6f) % 1f) * 2f * PI.toFloat()
                val bx = center.x + rx * cos(angle)
                val by = center.y + ry * sin(angle)
                val isOxygenRich = sin(angle) > 0f
                drawCircle(
                    color = if (isOxygenRich) Color(0xFFF87171) else Color(0xFF60A5FA),
                    radius = 9f,
                    center = Offset(bx, by)
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Merah: Kaya O₂ (Ke Tubuh)", style = MaterialTheme.typography.bodyMedium, color = WrongRed)
            Text("Biru: Kaya CO₂ (Ke Paru)", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
        }
        Text("Denyut Jantung: ${bpm.roundToInt()} BPM", style = MaterialTheme.typography.labelLarge)
        Slider(value = bpm, onValueChange = { bpm = it }, valueRange = 50f..140f)
    }
}

@Composable
private fun ChemistryAtomPhSimulation() {
    var atomicNumber by remember { mutableIntStateOf(6) } // Carbon default
    var phValue by remember { mutableFloatStateOf(7f) }
    val angle by rememberInfiniteTransition(label = "atom").animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(3200, easing = LinearEasing)),
        label = "electron_orbit"
    )

    val elementName = when (atomicNumber) {
        1 -> "Hidrogen (H)"
        6 -> "Karbon (C)"
        8 -> "Oksigen (O)"
        else -> "Natrium (Na)"
    }
    val phColor by animateColorAsState(
        targetValue = when {
            phValue < 5f -> Color(0xFFEF4444)
            phValue < 7f -> Color(0xFFF59E0B)
            phValue <= 7.5f -> Color(0xFF10B981)
            phValue < 11f -> Color(0xFF3B82F6)
            else -> Color(0xFF7C3AED)
        },
        label = "ph_color"
    )

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(1 to "H (1)", 6 to "C (6)", 8 to "O (8)", 11 to "Na (11)").forEach { (num, label) ->
                FilterChip(
                    selected = atomicNumber == num,
                    onClick = { atomicNumber = num },
                    label = { Text(label) }
                )
            }
        }

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xFF1E1B4B))
        ) {
            val center = Offset(size.width * 0.34f, size.height * 0.5f)
            drawCircle(Color(0xFFF59E0B), radius = 14f, center = center)

            val shellCounts = listOf(
                minOf(atomicNumber, 2),
                (atomicNumber - 2).coerceIn(0, 8),
                (atomicNumber - 10).coerceIn(0, 8)
            )
            shellCounts.forEachIndexed { idx, count ->
                if (count > 0) {
                    val r = 34f + idx * 26f
                    drawCircle(Color(0xFF6366F1), radius = r, center = center, style = Stroke(2f))
                    for (e in 0 until count) {
                        val a = angle * (1f + idx * 0.4f) + e * (2f * PI.toFloat() / count)
                        drawCircle(
                            Color(0xFF38BDF8),
                            radius = 6f,
                            center = Offset(center.x + r * cos(a), center.y + r * sin(a))
                        )
                    }
                }
            }

            // pH Indicator Flask on the right
            val flaskCenter = Offset(size.width * 0.78f, size.height * 0.55f)
            drawCircle(phColor, radius = 42f, center = flaskCenter)
            drawCircle(Color.White.copy(alpha = 0.35f), radius = 42f, center = flaskCenter, style = Stroke(4f))
        }

        Text("Atom: $elementName • Skala pH: ${"%.1f".format(phValue)} (${if (phValue < 6.8f) "Asam" else if (phValue <= 7.2f) "Netral" else "Basa"})", style = MaterialTheme.typography.labelLarge)
        Slider(value = phValue, onValueChange = { phValue = it }, valueRange = 1f..14f)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun IndonesianSpokSimulation() {
    val challenges = remember {
        listOf(
            Triple(
                listOf("Adik", "membaca", "komik sains", "di taman"),
                listOf("di taman", "komik sains", "Adik", "membaca"),
                "S (Adik) + P (membaca) + O (komik sains) + K (di taman)"
            ),
            Triple(
                listOf("Siswa kelas 8", "merancang", "poster Canva", "dengan cepat"),
                listOf("poster Canva", "dengan cepat", "Siswa kelas 8", "merancang"),
                "S (Siswa kelas 8) + P (merancang) + O (poster Canva) + K (dengan cepat)"
            )
        )
    }
    var challengeIdx by remember { mutableIntStateOf(0) }
    val selectedWords = remember { mutableStateListOf<String>() }
    val current = challenges[challengeIdx]
    val isComplete = selectedWords.size == current.first.size
    val isCorrect = selectedWords.toList() == current.first

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Susun kartu kata di bawah menjadi kalimat efektif berpola SPOK:", style = MaterialTheme.typography.bodyMedium)

        Surface(
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
        ) {
            Box(contentAlignment = Alignment.CenterStart, modifier = Modifier.padding(12.dp)) {
                Text(
                    text = if (selectedWords.isEmpty()) "Ketuk kata-kata di bawah secara berurutan..." else selectedWords.joinToString(" "),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            current.second.forEach { word ->
                val chosen = word in selectedWords
                OutlinedButton(
                    onClick = {
                        if (!chosen) selectedWords.add(word) else selectedWords.remove(word)
                    },
                    enabled = !chosen
                ) {
                    Text(word)
                }
            }
        }

        AnimatedVisibility(visible = isComplete) {
            Surface(
                color = if (isCorrect) CorrectGreenContainer else WrongRedContainer,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = if (isCorrect) CorrectGreen else WrongRed
                    )
                    Text(
                        text = if (isCorrect) "Tepat! ${current.third}" else "Urutan SPOK belum tepat. Coba atur ulang!",
                        color = if (isCorrect) CorrectGreen else WrongRed,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { selectedWords.clear() }) {
                Icon(Icons.Default.Refresh, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("Reset Kata")
            }
            Button(onClick = {
                selectedWords.clear()
                challengeIdx = (challengeIdx + 1) % challenges.size
            }) {
                Text("Tantangan Berikutnya")
            }
        }
    }
}

@Composable
private fun EnglishTenseSimulation() {
    var selectedTense by remember { mutableIntStateOf(1) } // 0=Past, 1=Present, 2=Future
    val timelineLabels = listOf("PAST (Lampau)", "PRESENT (Sekarang)", "FUTURE (Akan Datang)")
    val exampleSentences = listOf(
        "She studied Physics yesterday. (S + V2)",
        "She studies Physics every day. (S + V1+s)",
        "She will study Physics tomorrow. (S + will + V1)"
    )

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            timelineLabels.forEachIndexed { idx, label ->
                FilterChip(
                    selected = selectedTense == idx,
                    onClick = { selectedTense = idx },
                    label = { Text(label.substringBefore(" ")) },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFF1E293B))
        ) {
            val y = size.height / 2f
            drawLine(Color(0xFF64748B), Offset(32f, y), Offset(size.width - 32f, y), 6f)
            val positions = listOf(0.18f, 0.5f, 0.82f)
            positions.forEachIndexed { i, p ->
                val x = size.width * p
                val isSelected = i == selectedTense
                drawCircle(
                    color = if (isSelected) Color(0xFFF59E0B) else Color(0xFF94A3B8),
                    radius = if (isSelected) 18f else 10f,
                    center = Offset(x, y)
                )
            }
        }

        Surface(
            color = MaterialTheme.colorScheme.tertiaryContainer,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(timelineLabels[selectedTense], style = MaterialTheme.typography.labelLarge)
                Text(exampleSentences[selectedTense], style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
private fun IpsSupplyDemandSimulation() {
    var priceLevel by remember { mutableFloatStateOf(50f) } // 50 = Equilibrium
    val demandQty = (100f - priceLevel).roundToInt()
    val supplyQty = priceLevel.roundToInt()
    val marketStatus = when {
        priceLevel < 45f -> "Kelebihan Permintaan (Shortage): Harga cenderung naik!"
        priceLevel > 55f -> "Kelebihan Penawaran (Surplus): Harga cenderung turun!"
        else -> "Titik Keseimbangan (Equilibrium): Qd = Qs!"
    }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xFF0F172A))
        ) {
            val pad = 28f
            val w = size.width - pad * 2
            val h = size.height - pad * 2
            // Demand line (top-left to bottom-right)
            drawLine(Color(0xFF38BDF8), Offset(pad, pad), Offset(pad + w, pad + h), 6f)
            // Supply line (bottom-left to top-right)
            drawLine(Color(0xFF34D399), Offset(pad, pad + h), Offset(pad + w, pad), 6f)
            // Current price horizontal line
            val py = pad + h * (1f - priceLevel / 100f)
            drawLine(Color(0xFFFBBF24), Offset(pad, py), Offset(pad + w, py), 3f)
            // Equilibrium dot
            drawCircle(Color(0xFFF59E0B), radius = 10f, center = Offset(pad + w / 2f, pad + h / 2f))
        }

        Text(
            text = "Harga: Rp${priceLevel.roundToInt()}rb | Permintaan (Qd): $demandQty | Penawaran (Qs): $supplyQty",
            style = MaterialTheme.typography.labelMedium
        )
        Text(
            text = marketStatus,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = if (priceLevel in 45f..55f) CorrectGreen else MaterialTheme.colorScheme.tertiary
        )
        Slider(value = priceLevel, onValueChange = { priceLevel = it }, valueRange = 15f..85f)
    }
}

@Composable
private fun InformaticsBinarySimulation() {
    val bits = remember { mutableStateListOf(0, 1, 0, 0, 0, 0, 0, 1) } // 65 = 'A'
    val weights = listOf(128, 64, 32, 16, 8, 4, 2, 1)
    val decimalValue = bits.indices.sumOf { i -> bits[i] * weights[i] }
    val asciiChar = if (decimalValue in 33..126) decimalValue.toChar().toString() else "-"

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Ketuk sakelar 8-Bit di bawah untuk mengubah angka biner secara real-time:", style = MaterialTheme.typography.bodyMedium)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            bits.forEachIndexed { idx, bit ->
                val isOn = bit == 1
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (isOn) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant)
                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), RoundedCornerShape(10.dp))
                        .clickable { bits[idx] = if (isOn) 0 else 1 }
                        .padding(vertical = 10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(if (isOn) Color(0xFF4ADE80) else Color(0xFF64748B))
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = bit.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        color = if (isOn) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = weights[idx].toString(),
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isOn) Color.White.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Surface(
            color = MaterialTheme.colorScheme.secondaryContainer,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Biner: ${bits.joinToString("")}", style = MaterialTheme.typography.labelMedium)
                    Text("Desimal: $decimalValue  •  Hex: 0x${decimalValue.toString(16).uppercase()}", style = MaterialTheme.typography.titleMedium)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null)
                    Text("ASCII: $asciiChar", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}
