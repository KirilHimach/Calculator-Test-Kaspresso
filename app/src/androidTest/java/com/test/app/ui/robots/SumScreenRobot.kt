package com.test.app.ui.robots

import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import com.test.app.ui.screens.tags.SumScreenTags
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode

internal class SumScreenRobot(
    semanticsProvider: SemanticsNodeInteractionsProvider
) : ComposeScreen<SumScreenRobot>(
    semanticsProvider = semanticsProvider
) {
    private val appBarTitle: KNode = child { hasTestTag(SumScreenTags.APP_BAR_TITLE) }
    private val navigationIcon: KNode = child { hasTestTag(SumScreenTags.NAVIGATION_ICON) }
    private val firstField: KNode = child { hasTestTag(SumScreenTags.FIRST_VALUE_FIELD) }
    private val secondField: KNode = child { hasTestTag(SumScreenTags.SECOND_VALUE_FIELD) }
    private val calculateSumButton: KNode = child { hasTestTag(SumScreenTags.CALCULATE_SUM_BUTTON) }
    private val errorText: KNode = child { hasTestTag(SumScreenTags.ERROR_TEXT_VISIBLE) }

    internal fun fillFirstField(text: String) = firstField.performTextReplacement(text)

    internal fun fillSecondField(text: String) = secondField.performTextReplacement(text)

    internal fun clickCalculate() = calculateSumButton.performClick()

    internal fun navigateBack() = navigationIcon.performClick()

    internal fun fillInAndCalculate(first: String, second: String) {
        fillFirstField(first)
        fillSecondField(second)
        clickCalculate()
    }

    internal fun assertSumScreenVisible() {
        navigationIcon.assertIsDisplayed()
        appBarTitle.assertIsDisplayed()
        firstField.assertIsDisplayed()
        secondField.assertIsDisplayed()
        assertCalculateButtonDisabled()
    }

    internal fun assertCalculateSumButtonEnabled() = calculateSumButton.assertIsEnabled()

    internal fun assertCalculateButtonDisabled() = calculateSumButton.assertIsNotEnabled()

    internal fun assertErrorTextVisible() = errorText.assertIsDisplayed()

    internal fun assertErrorTextIsNotVisible() = errorText.assertDoesNotExist()
}