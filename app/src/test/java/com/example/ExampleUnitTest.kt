package com.example

import com.example.data.content.CanvaAndHtmlExporter
import com.example.data.content.LearningCatalog
import com.example.data.content.QuizCatalog
import com.example.data.local.PasswordHasher
import com.example.model.SubjectArea
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun quizCatalogHasExact30McqAnd5Essays() {
        assertEquals(30, QuizCatalog.mcqQuestions.size)
        assertEquals(5, QuizCatalog.essayQuestions.size)
        assertEquals((1..30).toList(), QuizCatalog.mcqQuestions.map { it.number })
        assertEquals((1..5).toList(), QuizCatalog.essayQuestions.map { it.number })
        assertTrue(QuizCatalog.mcqQuestions.any { it.isPremium })
        assertTrue(QuizCatalog.essayQuestions.any { it.isPremium })
    }

    @Test
    fun learningCatalogCoversAllSubjects() {
        val coveredSubjects = LearningCatalog.lessons.map { it.subject }.toSet()
        assertEquals(SubjectArea.entries.toSet(), coveredSubjects)
        assertTrue(LearningCatalog.quickResponseDrills.size >= 8)
    }

    @Test
    fun passwordHasherVerifiesCorrectAndRejectsWrongPassword() {
        val salt = PasswordHasher.generateSalt()
        val hash = PasswordHasher.hashPassword("belajar123", salt)
        assertTrue(PasswordHasher.verify("belajar123", salt, hash))
        assertFalse(PasswordHasher.verify("salah", salt, hash))
    }

    @Test
    fun singleFileHtmlExporterGeneratesValidWebBundle() {
        val html = CanvaAndHtmlExporter.generateSingleFileHtml("Budi", "SMP Kelas 8")
        assertTrue(html.contains("<!DOCTYPE html>"))
        assertTrue(html.contains("<style>"))
        assertTrue(html.contains("<script>"))
        assertTrue(html.contains("Budi"))
        assertTrue(html.contains("Media Damar"))
    }

    @Test
    fun learningVideosAndBadgesAreConfiguredCorrectly() {
        assertTrue(LearningCatalog.learningVideos.any { it.isFeaturedToday })
        assertTrue(LearningCatalog.learningVideos.count { !it.isFeaturedToday } >= 5)
        val badges = LearningCatalog.buildBadges(
            totalXp = 260,
            watchedCount = 2,
            quizAttemptsCount = 1,
            bestQuickResponseMs = 15000L,
            isPremium = false
        )
        assertEquals(5, badges.size)
        assertTrue(badges.all { it.unlocked })
    }
}
