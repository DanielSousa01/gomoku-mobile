package isel.leic.pdm.gomoku

import ToLoginButtonTag
import android.service.autofill.UserData
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import isel.leic.pdm.gomoku.auth.ui.AuthView
import isel.leic.pdm.gomoku.auth.ui.AuthViewTestTag
import isel.leic.pdm.gomoku.home.HomeActivity
import isel.leic.pdm.gomoku.home.HomeTestTag
import isel.leic.pdm.gomoku.home.ui.options.SettingsTag
import isel.leic.pdm.gomoku.home.ui.about.AboutView
import isel.leic.pdm.gomoku.home.ui.about.AboutViewTag
import isel.leic.pdm.gomoku.home.ui.landing.LandingView
import isel.leic.pdm.gomoku.home.ui.landing.LandingViewTag
import isel.leic.pdm.gomoku.home.ui.landing.SettingsButtonTag
import isel.leic.pdm.gomoku.home.ui.leaderboard.LeaderBoardView
import isel.leic.pdm.gomoku.home.ui.leaderboard.LeaderBoardViewTag
import org.junit.Rule
import org.junit.Test

class HomeScreenTests {

    @get:Rule
    val composeTestRule = createComposeRule()


    @Test
    fun landing_Screen_Working(){
        composeTestRule.setContent { LandingView() }
        composeTestRule.onNodeWithTag(LandingViewTag).assertExists()
        composeTestRule.onNodeWithTag(HomeTestTag).assertDoesNotExist()
    }

//    @Test
//    fun about_Screen_Working(){
//        composeTestRule.setContent { AboutView() }
//        composeTestRule.onNodeWithTag(AboutViewTag).assertExists()
//        composeTestRule.onNodeWithTag(HomeTestTag).assertDoesNotExist()
//    }
//
//    @Test
//    fun leaderBoard_Screen_Working(){
//        val users = listOf<isel.leic.pdm.gomoku.core.model.UserData>()
//        composeTestRule.setContent { LeaderBoardView(users) }
//        composeTestRule.onNodeWithTag(LeaderBoardViewTag).assertExists()
//        composeTestRule.onNodeWithTag(HomeTestTag).assertDoesNotExist()
//    }


    @Test
    fun toLogin_Button_Working(){

        composeTestRule.setContent { LandingView() }
        composeTestRule.onNodeWithTag(LandingViewTag).assertExists()
        composeTestRule.onNodeWithTag(ToLoginButtonTag).assertExists()
        composeTestRule.onNodeWithTag(AuthViewTestTag).assertDoesNotExist()
        composeTestRule.onNodeWithTag(ToLoginButtonTag).performClick()

        composeTestRule.onNodeWithTag(AuthViewTestTag).assertExists()
        composeTestRule.onNodeWithTag(LandingViewTag).assertDoesNotExist()
    }

    @Test
    fun toSettings_Button(){
        composeTestRule.setContent { LandingView() }
        composeTestRule.onNodeWithTag(LandingViewTag).assertExists()
        composeTestRule.onNodeWithTag(SettingsButtonTag).assertExists()
        composeTestRule.onNodeWithTag(SettingsTag).assertDoesNotExist()

        composeTestRule.onNodeWithTag(ToLoginButtonTag).performClick()
        composeTestRule.onNodeWithTag(SettingsTag).assertExists()


    }




}