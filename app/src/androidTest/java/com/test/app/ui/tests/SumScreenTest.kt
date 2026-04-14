package com.test.app.ui.tests

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.kaspersky.components.composesupport.config.withComposeSupport
import com.kaspersky.kaspresso.kaspresso.Kaspresso
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import com.test.app.MainActivity
import com.test.app.ui.robots.ResultScreenRobot
import com.test.app.ui.robots.SumScreenRobot
import com.test.app.ui.tests.utils.SumScreenErrorScenario
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
internal class SumScreenTest : TestCase(
    kaspressoBuilder = Kaspresso.Builder.withComposeSupport()
) {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun sumScreen_displayed_afterNavigation() = run {
        step("Navigate to SumScreen") { navigateToSumScreen() }

        step("Check visibility of all the elements. Calculate button is disabled") {
            SumScreenRobot(composeTestRule).assertSumScreenVisible()
        }
    }

    @Test
    fun sumScreen_showsError_buttonDisabled_whenSecondFilledEmpty() = run {
        step("Fill in first field") {
            scenario(
                SumScreenErrorScenario(
                    composeTestRule = composeTestRule,
                    first = "12",
                    second = ""
                )
            )
        }
    }

    @Test
    fun sumScreen_showsError_buttonDisabled_whenFirstFilledEmpty() = run {
        step("Fill in second field") {
            scenario(
                SumScreenErrorScenario(
                    composeTestRule,
                    first = "",
                    second = "46"
                )
            )
        }
    }

    @Test
    fun sumScreen_backButton_returnsToResultScreen() = run {
        step("Navigate to SumScreen") { navigateToSumScreen() }

        step("Click on Back Button") {
            SumScreenRobot(composeTestRule).navigateBack()
        }
        step("Check visibility of all elements in the ResultScreen") {
            ResultScreenRobot(composeTestRule).assertIdleState()
        }
    }

    @Test
    fun sumScreen_decimalNumbers_passValidation() = run {
        step("Navigate to SumScreen") { navigateToSumScreen() }

        step("Fill in decimal numbers 1.0 + 60.0") {
            SumScreenRobot(composeTestRule).apply {
                fillFirstField(text = "0.0008")
                fillSecondField(text = "60.1580")
            }
        }
        step("The button is Enabled and numbers are valid") {
            SumScreenRobot(composeTestRule).apply {
                assertCalculateSumButtonEnabled()
                assertErrorTextIsNotVisible()
            }
        }
    }

    private fun navigateToSumScreen() {
        ResultScreenRobot(composeTestRule).clickNewCalculation()
    }
}