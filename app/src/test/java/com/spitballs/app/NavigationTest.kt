package com.spitballs.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class NavigationTest {
    @Test
    fun menu_listsPlayHighScoresSettingsQuit_inOrder() {
        assertEquals(
            listOf("Play", "High Scores", "Settings", "Quit"),
            MenuItem.entries.map { it.label },
        )
    }

    @Test
    fun select_routesEachItem() {
        assertEquals(MenuResult.GoTo(Screen.Play), Navigation.select(MenuItem.Play))
        assertEquals(MenuResult.GoTo(Screen.HighScores), Navigation.select(MenuItem.HighScores))
        assertEquals(MenuResult.GoTo(Screen.Settings), Navigation.select(MenuItem.Settings))
        assertEquals(MenuResult.Quit, Navigation.select(MenuItem.Quit))
    }

    @Test
    fun back_returnsHomeFromSubScreens_andLeavesFromHome() {
        assertNull(Navigation.back(Screen.Home))
        listOf(Screen.Play, Screen.HighScores, Screen.Settings).forEach {
            assertEquals(Screen.Home, Navigation.back(it))
        }
    }
}
