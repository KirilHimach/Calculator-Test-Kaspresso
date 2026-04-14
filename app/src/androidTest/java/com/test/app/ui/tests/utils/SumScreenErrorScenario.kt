package com.test.app.ui.tests.utils

import androidx.compose.ui.test.junit4.ComposeTestRule
import com.kaspersky.kaspresso.testcases.api.scenario.Scenario
import com.kaspersky.kaspresso.testcases.core.testcontext.TestContext
import com.test.app.ui.robots.ResultScreenRobot
import com.test.app.ui.robots.SumScreenRobot

internal class SumScreenErrorScenario(
    private val composeTestRule: ComposeTestRule,
    private val first: String,
    private val second: String
) : Scenario() {

    override val steps: TestContext<Unit>.() -> Unit = {
        step("Navigate to SumScreen") {
            ResultScreenRobot(composeTestRule).clickNewCalculation()
        }
        step("Fill in gaps") {
            SumScreenRobot(composeTestRule).apply {
                fillFirstField(text = first)
                fillSecondField(text = second)
            }
        }
        step("Check Button is disabled and Error text is visible") {
            SumScreenRobot(composeTestRule).apply {
                assertCalculateButtonDisabled()
                assertErrorTextVisible()
            }
        }
    }
}