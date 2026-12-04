package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlayCircleFilled
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.LearningCatalog
import com.example.model.ContentViewMode
import com.example.model.EducationLevel
import com.example.model.LearningVideoItem
import com.example.model.LessonSummary
import com.example.model.StudentBadge
import com.example.model.SubjectArea
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenContainer
import kotlinx.coroutines.delay

@Composable
fun MaterialsScreen(
    studentName: String,
    preferredLevel: EducationLevel,
    contentViewMode: ContentViewMode,
    totalXp: Int,
    watchedVideoIds: Set<String>,
    quizAttemptsCount: Int,
    bestQuickResponseMs: Long,
    isPremiumUser: Boolean,
    onSelectLevel: (EducationLevel) -> Unit,
    onSelectViewMode: (ContentViewMode) -> Unit,
    onWatchVideoCompleted: (String, Int) -> Unit,
    onOpenPremiumDialog: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedSubject by remember { mutableStateOf<SubjectArea?>(null) }
    var activeVideo by remember { mutableStateOf<LearningVideoItem?>(null) }

    val effectiveMode = remember(contentViewMode, preferredLevel) {
        when (contentViewMode) {
            ContentViewMode.AUTO -> if (preferredLevel == EducationLevel.SD) ContentViewMode.SD_GAMIFIED else ContentViewMode.SAAS_MINIMAL
            else -> contentViewMode
        }
    }

    val isSdGamified = effectiveMode == ContentViewMode.SD_GAMIFIED
    val isSaasMinimal = effectiveMode == ContentViewMode.SAAS_MINIMAL

    val badges = remember(totalXp, watchedVideoIds.size, quizAttemptsCount, bestQuickResponseMs, isPremiumUser) {
        LearningCatalog.buildBadges(
            totalXp = totalXp,
            watchedCount = watchedVideoIds.size,
            quizAttemptsCount = quizAttemptsCount,
            bestQuickResponseMs = bestQuickResponseMs,
            isPremium = isPremiumUser
        )
    }

    val featuredVideo = remember {
        LearningCatalog.learningVideos.first { it.isFeaturedToday }
    }
    val carouselVideos = remember(selectedSubject) {
        LearningCatalog.learningVideos
            .filter { !it.isFeaturedToday }
            .filter { selectedSubject == null || it.subject == selectedSubject }
            .ifEmpty { LearningCatalog.learningVideos.filter { !it.isFeaturedToday } }
    }

    val filteredLessons = remember(preferredLevel, selectedSubject) {
        LearningCatalog.lessons.filter { lesson ->
            val subjectOk = selectedSubject == null || lesson.subject == selectedSubject
            val levelOk = preferredLevel == EducationLevel.ALL || lesson.level == preferredLevel
            subjectOk && levelOk
        }.ifEmpty {
            LearningCatalog.lessons.filter { selectedSubject == null || it.subject == selectedSubject }
        }
    }

    activeVideo?.let { video ->
        EducationalVideoPlayerDialog(
            video = video,
            alreadyWatched = video.id in watchedVideoIds,
            onDismiss = { activeVideo = null },
            onClaimXp = {
                onWatchVideoCompleted(video.id, video.xpReward)
                activeVideo = null
            }
        )
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(if (isSaasMinimal) 18.dp else 14.dp)
    ) {
        // 1. STREAMING VIDEO HERO BANNER ("Netflix/YouTube Edukasi")
        item {
            StreamingFeaturedBanner(
                video = featuredVideo,
                isWatched = featuredVideo.id in watchedVideoIds,
                isGamified = isSdGamified,
                onPlayClick = { activeVideo = featuredVideo }
            )
        }

        // 2. FILTER JENJANG & MODE DESAIN (SD Gamified / SaaS Minimalis / Streaming)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Pilih Jenjang / Kelas", style = MaterialTheme.typography.labelLarge)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    EducationLevel.entries.forEach { level ->
                        FilterChip(
                            selected = preferredLevel == level,
                            onClick = { onSelectLevel(level) },
                            label = { Text(level.shortLabel) },
                            modifier = Modifier.testTag("level_chip_${level.name}")
                        )
                    }
                }

                Text("Gaya Tampilan Halaman", style = MaterialTheme.typography.labelLarge)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ContentViewMode.entries.forEach { mode ->
                        FilterChip(
                            selected = contentViewMode == mode,
                            onClick = { onSelectViewMode(mode) },
                            label = { Text(mode.label) },
                            modifier = Modifier.testTag("view_mode_${mode.name}")
                        )
                    }
                }
            }
        }

        // 3. DASHBOARD ADAPTIF: SD PLAYFUL GAMIFIED (XP & LENCANA) ATAU SMP/SMA/KULIAH SAAS MINIMALIS
        item {
            if (isSdGamified) {
                SdGamifiedDashboardCard(
                    studentName = studentName,
                    totalXp = totalXp,
                    badges = badges
                )
            } else {
                SaasMinimalistFocusHeader(
                    studentName = studentName,
                    preferredLevel = preferredLevel,
                    totalXp = totalXp,
                    unlockedBadgesCount = badges.count { it.unlocked },
                    totalBadgesCount = badges.size
                )
            }
        }

        // 4. BARIS HORIZONTAL (CAROUSEL) VIDEO PENDEK PEMBELAJARAN
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Video Pendek Pembelajaran",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = "${carouselVideos.size} episode",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.testTag("video_carousel_row")
                ) {
                    items(carouselVideos, key = { it.id }) { video ->
                        ShortVideoCarouselCard(
                            video = video,
                            isWatched = video.id in watchedVideoIds,
                            isRoundedPlayful = isSdGamified,
                            onClick = { activeVideo = video }
                        )
                    }
                }
            }
        }

        // 5. FILTER MATA PELAJARAN & RINGKASAN MATERI
        if (effectiveMode != ContentViewMode.STREAMING) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (isSaasMinimal) {
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outlineVariant
                        )
                    }
                    Text("Ringkasan Materi Semua Mata Pelajaran", style = MaterialTheme.typography.titleLarge)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedSubject == null,
                            onClick = { selectedSubject = null },
                            label = { Text("Semua Mapel") }
                        )
                        SubjectArea.entries.forEach { subject ->
                            FilterChip(
                                selected = selectedSubject == subject,
                                onClick = { selectedSubject = subject },
                                label = { Text(subject.shortName) }
                            )
                        }
                    }
                }
            }

            items(filteredLessons, key = { it.id }) { lesson ->
                LessonCard(
                    lesson = lesson,
                    isSdGamified = isSdGamified,
                    isSaasMinimal = isSaasMinimal,
                    isLocked = lesson.isPremium && !isPremiumUser,
                    onUnlockClick = onOpenPremiumDialog
                )
            }
        }

        // 6. FOOTER ATTRIBUTION
        item {
            Text(
                text = "Aplikasi ini dikembangkan oleh Media Damar tahun 2026",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .testTag("footer_media_damar_2026")
            )
        }
    }
}

@Composable
private fun StreamingFeaturedBanner(
    video: LearningVideoItem,
    isWatched: Boolean,
    isGamified: Boolean,
    onPlayClick: () -> Unit
) {
    val cornerRadius = if (isGamified) 28.dp else 18.dp
    Card(
        onClick = onPlayClick,
        shape = RoundedCornerShape(cornerRadius),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("featured_video_banner")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(205.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_video_featured_edu_1796369692498),
                contentDescription = video.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.15f),
                                Color.Black.copy(alpha = 0.82f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.tertiary,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "MATERI UTAMA HARI INI",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Surface(
                        color = Color.White.copy(alpha = 0.22f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "${video.duration} • +${video.xpReward} XP",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                Text(
                    text = video.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onPlayClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color(0xFF0F172A)
                        )
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(4.dp))
                        Text(if (isWatched) "Tonton Ulang" else "Putar Sekarang")
                    }
                    Text(
                        text = video.instructor,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.88f)
                    )
                }
            }
        }
    }
}

@Composable
private fun ShortVideoCarouselCard(
    video: LearningVideoItem,
    isWatched: Boolean,
    isRoundedPlayful: Boolean,
    onClick: () -> Unit
) {
    val accent = Color(video.subject.accentHex)
    val radius = if (isRoundedPlayful) 26.dp else 14.dp
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(radius),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = if (!isRoundedPlayful) BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant) else null,
        modifier = Modifier
            .width(220.dp)
            .testTag("video_card_${video.id}")
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(104.dp)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(accent, accent.copy(alpha = 0.65f))
                        )
                    )
                    .padding(12.dp)
            ) {
                Surface(
                    color = Color.Black.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.align(Alignment.TopStart)
                ) {
                    Text(
                        text = video.subject.shortName,
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Icon(
                    imageVector = Icons.Default.PlayCircleFilled,
                    contentDescription = "Putar ${video.title}",
                    tint = Color.White,
                    modifier = Modifier
                        .size(44.dp)
                        .align(Alignment.Center)
                )
                Surface(
                    color = Color.Black.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(6.dp),
                    modifier = Modifier.align(Alignment.BottomEnd)
                ) {
                    Text(
                        text = video.duration,
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = video.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${video.instructor} • +${video.xpReward} XP",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (isWatched) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Sudah ditonton",
                            tint = CorrectGreen,
                            modifier = Modifier.size(16.dp)
                        )
                        Text("Selesai (+XP)", style = MaterialTheme.typography.labelMedium, color = CorrectGreen)
                    }
                }
            }
        }
    }
}

@Composable
private fun SdGamifiedDashboardCard(
    studentName: String,
    totalXp: Int,
    badges: List<StudentBadge>
) {
    val currentLevel = (totalXp / 100) + 1
    val levelProgress = (totalXp % 100) / 100f

    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.92f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("sd_gamified_dashboard")
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primary,
                        shape = CircleShape,
                        modifier = Modifier.size(46.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.RocketLaunch, contentDescription = null, tint = Color.White)
                        }
                    }
                    Column {
                        Text(
                            text = "Petualangan Belajar $studentName!",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = "Level $currentLevel • Mode Bermain SD",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }

                Surface(
                    color = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Default.Stars, contentDescription = "Total XP", tint = Color(0xFFFDE047))
                        Text(
                            text = "$totalXp XP",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            LinearProgressIndicator(
                progress = { levelProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(10.dp))
            )

            Text(
                text = "Lencana (Badges) Milikmu (${badges.count { it.unlocked }}/${badges.size})",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onTertiaryContainer
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                badges.forEach { badge ->
                    val badgeColor = Color(badge.accentHex)
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (badge.unlocked) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        border = BorderStroke(
                            width = 1.5.dp,
                            color = if (badge.unlocked) badgeColor else MaterialTheme.colorScheme.outlineVariant
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                color = if (badge.unlocked) badgeColor else Color.Gray,
                                shape = CircleShape,
                                modifier = Modifier.size(30.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = if (badge.unlocked) Icons.Default.EmojiEvents else Icons.Default.Lock,
                                        contentDescription = badge.title,
                                        tint = Color.White,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                            Column {
                                Text(badge.title, style = MaterialTheme.typography.labelLarge)
                                Text(
                                    text = badge.description,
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
}

@Composable
private fun SaasMinimalistFocusHeader(
    studentName: String,
    preferredLevel: EducationLevel,
    totalXp: Int,
    unlockedBadgesCount: Int,
    totalBadgesCount: Int
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("saas_minimalist_dashboard")
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Workspace Fokus • $studentName",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Jenjang: ${preferredLevel.label} • Desain Minimalis SaaS",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = "$totalXp XP • $unlockedBadgesCount/$totalBadgesCount Lencana",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outlineVariant)
            Text(
                text = "Tata letak bersih dengan ruang bernapas lega agar konsentrasi 100% tertuju pada pemahaman konsep inti.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun LessonCard(
    lesson: LessonSummary,
    isSdGamified: Boolean,
    isSaasMinimal: Boolean,
    isLocked: Boolean,
    onUnlockClick: () -> Unit
) {
    var expanded by remember { mutableStateOf(true) }
    val cardShape = if (isSdGamified) RoundedCornerShape(28.dp) else RoundedCornerShape(12.dp)
    val accentColor = Color(lesson.subject.accentHex)

    Card(
        onClick = { if (!isLocked) expanded = !expanded else onUnlockClick() },
        shape = cardShape,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f)),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSaasMinimal) 0.dp else 3.dp),
        border = if (isSaasMinimal) BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant) else null,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("lesson_card_${lesson.id}")
    ) {
        Column(
            modifier = Modifier.padding(if (isSaasMinimal) 20.dp else 18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = accentColor.copy(alpha = if (isSdGamified) 0.22f else 0.12f),
                        shape = RoundedCornerShape(if (isSdGamified) 14.dp else 6.dp)
                    ) {
                        Text(
                            text = lesson.subject.label,
                            style = MaterialTheme.typography.labelMedium,
                            color = accentColor,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(if (isSdGamified) 14.dp else 6.dp)
                    ) {
                        Text(
                            text = lesson.level.shortLabel,
                            style = MaterialTheme.typography.labelMedium,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    if (lesson.isPremium) {
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Default.WorkspacePremium, contentDescription = "Premium", tint = MaterialTheme.colorScheme.tertiary)
                                Text("PRO", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onTertiaryContainer)
                            }
                        }
                    }
                }
                Icon(
                    imageVector = if (isLocked) Icons.Default.Lock else if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Tutup ringkasan" else "Buka ringkasan"
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                if (isSdGamified) {
                    Surface(
                        color = accentColor,
                        shape = CircleShape,
                        modifier = Modifier.size(38.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color.White)
                        }
                    }
                } else {
                    Icon(Icons.Default.MenuBook, contentDescription = null, tint = accentColor)
                }
                Text(lesson.title, style = MaterialTheme.typography.titleLarge)
            }
            Text(
                text = lesson.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (isSaasMinimal) {
                HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outlineVariant)
            }

            if (isLocked) {
                Button(onClick = onUnlockClick) {
                    Icon(Icons.Default.Lock, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Buka Materi Premium Prabayar")
                }
            } else {
                AnimatedVisibility(visible = expanded) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        lesson.keyPoints.forEachIndexed { idx, point ->
                            Text(
                                text = "${idx + 1}. $point",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(if (isSdGamified) 16.dp else 8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Rumus / Aturan Inti: ${lesson.formulaOrRule}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.50f),
                            shape = RoundedCornerShape(if (isSdGamified) 16.dp else 8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Default.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                Text(
                                    text = "Contoh Nyata: ${lesson.realWorldTip}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EducationalVideoPlayerDialog(
    video: LearningVideoItem,
    alreadyWatched: Boolean,
    onDismiss: () -> Unit,
    onClaimXp: () -> Unit
) {
    var isPlaying by remember { mutableStateOf(true) }
    var progress by remember { mutableFloatStateOf(0.15f) }

    LaunchedEffect(isPlaying) {
        while (isPlaying && progress < 1f) {
            delay(150L)
            progress = (progress + 0.03f).coerceAtMost(1f)
        }
    }

    val pulse by rememberInfiniteTransition(label = "video_pulse").animateFloat(
        initialValue = 0.7f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(tween(900, easing = LinearEasing)),
        label = "pulse"
    )

    val activeSceneIndex = when {
        progress < 0.35f -> 0
        progress < 0.70f -> 1
        else -> 2
    }.coerceAtMost(video.scenes.lastIndex)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(video.title, style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    Color(video.subject.accentHex),
                                    Color(0xFF0F172A)
                                )
                            )
                        )
                        .padding(14.dp)
                ) {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = "Kontrol putar",
                            tint = Color.White.copy(alpha = pulse),
                            modifier = Modifier.size(36.dp)
                        )
                        Text(
                            text = video.scenes.getOrElse(activeSceneIndex) { video.title },
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(onClick = { isPlaying = !isPlaying }) {
                        Icon(if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(4.dp))
                        Text(if (isPlaying) "Jeda" else "Putar")
                    }
                    Text("${(progress * 100).toInt()}% • ${video.duration}", style = MaterialTheme.typography.labelMedium)
                }

                Text(video.summary, style = MaterialTheme.typography.bodyMedium)
                video.scenes.forEachIndexed { idx, scene ->
                    Surface(
                        color = if (idx == activeSceneIndex) CorrectGreenContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = scene,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (idx == activeSceneIndex) CorrectGreen else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onClaimXp,
                modifier = Modifier.testTag("claim_video_xp_button")
            ) {
                Text(if (alreadyWatched) "Tutup (Sudah Ditonton)" else "Selesai & Klaim +${video.xpReward} XP")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Tutup")
            }
        }
    )
}
