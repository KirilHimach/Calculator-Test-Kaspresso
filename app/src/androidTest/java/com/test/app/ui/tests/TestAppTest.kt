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
internal class TestAppTest : TestCase(
    kaspressoBuilder = Kaspresso.Builder.withComposeSupport(
        customize = {
            flakySafetyParams = FlakySafetyParams.custom(timeoutMs = TestUtils.CALCULATION_TIMEOUT_MS)
        }
    )
) {

    @get:Rule
    internal val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun fullFlow_validSum_showsSuccess() = run {
        step("The App has opened and ResultScreen in Idle-state") {
            ResultScreenRobot(composeTestRule).assertIdleState()
        }
        step("Click on New Calculation and navigate to SumScreen") {
            ResultScreenRobot(composeTestRule).clickNewCalculation()
        }
        step("SumScreen views are visible") {
            SumScreenRobot(composeTestRule).assertSumScreenVisible()
        }
        step("Input positive case (24 + 67 = 91.0)") {
            SumScreenRobot(composeTestRule).apply {
                fillFirstField(text = "24")
                fillSecondField(text = "67")
                assertCalculateSumButtonEnabled()
            }
        }
        step("Press Calculate") {
            SumScreenRobot(composeTestRule).clickCalculate()
        }
        step("ResultScreen shows Loading-state") {
            ResultScreenRobot(composeTestRule).assertLoadingState()
        }
        step("Await result and check Success-sate. Expected: 91.0") {
            ResultScreenRobot(composeTestRule).assertSuccessState(expected = "91.0")
        }
    }

    @Test
    fun fullFlow_invalidSum_showsError() = run {
        step("Click on New Calculation and navigate to SumScreen") {
            ResultScreenRobot(composeTestRule).clickNewCalculation()
        }
        step("Input negative case (50 + -51 = -1.0)") {
            SumScreenRobot(composeTestRule).apply {
                fillFirstField(text = "50")
                fillSecondField(text = "-51")
                assertCalculateSumButtonEnabled()
            }
        }
        step("Press Calculate") {
            SumScreenRobot(composeTestRule).clickCalculate()
        }
        step("ResultScreen shows Loading-state") {
            ResultScreenRobot(composeTestRule).assertLoadingState()
        }
        step("Await result and check Error-state. Expected: -1.0") {
            ResultScreenRobot(composeTestRule).assertErrorState()
        }
    }

    @Test
    fun fullFlow_multipleNavigation_workCorrectly() = run {
        step("First navigation to SumScreen") {
            ResultScreenRobot(composeTestRule).clickNewCalculation()
            SumScreenRobot(composeTestRule).assertSumScreenVisible()
        }
        step("Navigate back to ResultScreen via NavigateIcon") {
            SumScreenRobot(composeTestRule).navigateBack()
            ResultScreenRobot(composeTestRule).assertIdleState()
        }
        step("Second navigation to SumScreen") {
            ResultScreenRobot(composeTestRule).clickNewCalculation()
            SumScreenRobot(composeTestRule).assertSumScreenVisible()
        }
        step("Fill in positive case (10 + 90 = 100.0) and click Calculate") {
            SumScreenRobot(composeTestRule).fillInAndCalculate(first = "10", second = "90")
        }
        step("ResultScreen shows Loading-state") {
            ResultScreenRobot(composeTestRule).assertLoadingState()
        }
        step("ResultScreen await and shows Success-state") {
            ResultScreenRobot(composeTestRule).assertSuccessState(expected = "100.0")
        }
    }
}