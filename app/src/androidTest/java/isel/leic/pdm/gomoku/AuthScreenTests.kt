package isel.leic.pdm.gomoku

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import isel.leic.pdm.gomoku.ui.auth.AuthTestTag
import isel.leic.pdm.gomoku.ui.auth.components.AuthView
import isel.leic.pdm.gomoku.ui.auth.components.AuthViewTestTag
import org.junit.Rule
import org.junit.Test

class AuthScreenTests {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun screen_view_working() {
        composeTestRule.setContent { AuthView() }
        composeTestRule.onNodeWithTag(AuthViewTestTag).assertExists()
        composeTestRule.onNodeWithTag(AuthTestTag).assertDoesNotExist()
    }


}