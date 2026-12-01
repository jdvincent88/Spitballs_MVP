package com.spitballs.app

/** The app's screens. Free of Android types so navigation can be unit tested on the JVM. */
enum class Screen(val title: String) {
    Home(AppInfo.TITLE),
    Play("Play"),
    HighScores("High Scores"),
    Settings("Settings"),
}

/** Entries on the home screen's main menu, in display order. */
enum class MenuItem(val label: String) {
    Play("Play"),
    HighScores("High Scores"),
    Settings("Settings"),
    Quit("Quit"),
}

/** Result of picking a menu item: go to a screen, or leave the app. */
sealed interface MenuResult {
    data class GoTo(val screen: Screen) : MenuResult
    data object Quit : MenuResult
}

object Navigation {
    fun select(item: MenuItem): MenuResult = when (item) {
        MenuItem.Play -> MenuResult.GoTo(Screen.Play)
        MenuItem.HighScores -> MenuResult.GoTo(Screen.HighScores)
        MenuItem.Settings -> MenuResult.GoTo(Screen.Settings)
        MenuItem.Quit -> MenuResult.Quit
    }

    /** Where Back goes from [screen], or null when Back should leave the app (from Home). */
    fun back(screen: Screen): Screen? = if (screen == Screen.Home) null else Screen.Home
}
