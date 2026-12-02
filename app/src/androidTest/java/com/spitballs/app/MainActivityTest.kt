package com.spitballs.app

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** Instrumented test. Needs a running emulator or connected phone. Run with `gradlew connectedAndroidTest`. */
@RunWith(AndroidJUnit4::class)
class MainActivityTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun launch_showsTitleAndMenu() {
        composeRule.onNodeWithText("Spitballs").assertIsDisplayed()
        MenuItem.entries.forEach {
            composeRule.onNodeWithTag("menu_${it.name}").assertIsDisplayed()
        }
    }

    @Test
    fun subScreens_openAndReturnHome() {
        listOf(MenuItem.Play, MenuItem.HighScores, MenuItem.Settings).forEach { item ->
            composeRule.onNodeWithTag("menu_${item.name}").performClick()
            composeRule.onNodeWithText("Coming soon").assertIsDisplayed()
            composeRule.onNodeWithTag("back").performClick()
            composeRule.onNodeWithTag("menu_Play").assertIsDisplayed()
        }
    }

    @Test
    fun quit_finishesActivity() {
        composeRule.onNodeWithTag("menu_Quit").performClick()
        composeRule.waitForIdle()
        assertTrue(composeRule.activity.isFinishing)
    }
}
