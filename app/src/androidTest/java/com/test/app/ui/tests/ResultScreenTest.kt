package com.test.app.ui.tests

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.kaspersky.components.composesupport.config.withComposeSupport
import com.kaspersky.kaspresso.kaspresso.Kaspresso
import com.kaspersky.kaspresso.params.FlakySafetyParams
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import com.test.app.MainActivity
import com.test.app.ui.robots.ResultScreenRobot
import com.test.app.ui.robots.SumScreenRobot
import com.test.app.ui.tests.utils.TestUtils
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
internal class ResultScreenTest : TestCase(
    kaspressoBuilder = Kaspresso.Builder.withComposeSupport(
        customize = {
            flakySafetyParams = FlakySafetyParams.custom(timeoutMs = TestUtils.CALCULATION_TIMEOUT_MS)
        }
    )
) {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun resultScreen_showIdleState_onFirstLaunch() = run {
        step("Open the app and check Idle-state") {
            ResultScreenRobot(composeTestRule).assertIdleState()
        }
    }

    @Test
    fun resultScreen_clickNewCalculation_navigateToSumScreen() = run {
        step("Click on FAB and Navigate to SumScreen") {
            ResultScreenRobot(composeTestRule).clickNewCalculation()
        }
        step("SumScreen has opened") {
            SumScreenRobot(composeTestRule).assertSumScreenVisible()
        }
    }

    @Test
    fun resultScreen_showsLoadingState_awaitCalculation() = run {
        step("Navigate to SumScreen") { navigateToSumScreen() }

        step("Input positive case to calculate") {
            SumScreenRobot(composeTestRule).fillInAndCalculate(first = "10", second = "20")
        }
        step("Check Loading-state in ResultScreen") {
            ResultScreenRobot(composeTestRule).assertLoadingState()
        }
    }

    @Test
    fun resultScreen_showsSuccessState_whenSumIsInRange() = run {
        step("Navigate to SumScreen") { navigateToSumScreen() }

        step("Input positive case to check Success-state (12 + 59 = 71.0)") {
            SumScreenRobot(composeTestRule).fillInAndCalculate(first = "12", second = "59")
        }
        step("Await result and check Success-state. Expected: 71.0") {
            ResultScreenRobot(composeTestRule).assertSuccessState(expected = "71.0")
        }
    }

    @Test
    fun resultScreen_showsErrorState_whenSumIsOutOfRange() = run {
        step("Navigate to SumScreen") { navigateToSumScreen() }

        step("Input error case to check Error-state (50 + 51 = 101.0)") {
            SumScreenRobot(composeTestRule).fillInAndCalculate(first = "50", second = "51")
        }
        step("Await result and check Error-state. Expected: 101.0") {
            ResultScreenRobot(composeTestRule).assertErrorState()
        }
    }

    private fun navigateToSumScreen() {
        ResultScreenRobot(composeTestRule).clickNewCalculation()
    }
}