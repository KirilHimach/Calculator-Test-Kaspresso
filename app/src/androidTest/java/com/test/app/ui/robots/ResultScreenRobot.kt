package com.test.app.ui.robots

import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import com.test.app.ui.screens.tags.ResultScreenTags
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode

internal class ResultScreenRobot(
    semanticsProvider: SemanticsNodeInteractionsProvider
) : ComposeScreen<ResultScreenRobot>(
    semanticsProvider = semanticsProvider
) {
    private val idleTitle: KNode = child { hasTestTag(ResultScreenTags.IDLE_TITLE) }
    private val idleTip: KNode = child { hasTestTag(ResultScreenTags.IDLE_TEXT) }
    private val newCalculationFab: KNode = child { hasTestTag(ResultScreenTags.NEW_CALCULATION_FAB) }
    private val progressIndicator: KNode = child { hasTestTag(ResultScreenTags.PROGRESS_INDICATOR) }
    private val successTitle: KNode = child { hasTestTag(ResultScreenTags.SUCCESS_TITLE) }
    private val successResult: KNode = child { hasTestTag(ResultScreenTags.SUCCESS_RESULT) }
    private val successBottomLabel: KNode = child { hasTestTag(ResultScreenTags.SUCCESS_BOTTOM_LABEL) }
    private val errorMessage: KNode = child { hasTestTag(ResultScreenTags.ERROR_MESSAGE) }

    internal fun clickNewCalculation() = newCalculationFab.performClick()

    internal fun assertIdleState() {
        idleTitle.assertIsDisplayed()
        idleTip.assertIsDisplayed()
        newCalculationFab.assertIsDisplayed()
    }

    internal fun assertLoadingState() {
        progressIndicator.assertIsDisplayed()
        newCalculationFab.assertDoesNotExist()
    }

    internal fun assertSuccessState(expected: String) {
        successTitle.assertIsDisplayed()
        successBottomLabel.assertIsDisplayed()
        successResult.apply {
            assertIsDisplayed()
            assertTextEquals(expected)
        }
    }

    internal fun assertErrorState() {
        errorMessage.assertIsDisplayed()
        newCalculationFab.assertIsDisplayed()
    }
}