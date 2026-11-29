package com.spitballs.app

import org.junit.Assert.assertEquals
import org.junit.Test

/** Local JVM unit test. Run with `gradlew test`. */
class AppInfoTest {
    @Test
    fun title_isSpitballs() {
        assertEquals("Spitballs", AppInfo.TITLE)
    }
}
