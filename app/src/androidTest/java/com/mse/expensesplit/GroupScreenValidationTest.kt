package com.mse.expensesplit

import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mse.expensesplit.data.ExpenseValidator
import com.mse.expensesplit.data.GroupStore
import com.mse.expensesplit.ui.screens.GroupScreen
import com.mse.expensesplit.ui.theme.ExpenseSplitTheme
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GroupScreenValidationTest {

    @get:Rule
    val rule = createComposeRule()

    @Before
    fun setUp() {
        GroupStore.clear()
    }

    @After
    fun tearDown() {
        GroupStore.clear()
    }

    @Test
    fun expenseForm_displaysValidatorErrorsAndSavesNothing_onIncompleteSubmit() {
        val group = GroupStore.createGroup("Trip")
        GroupStore.addMember(group.id, "Sara")
        rule.setContent { ExpenseSplitTheme { GroupScreen(group.id) } }

        rule.onNodeWithTag("expenseTitle").performTextInput("Taxi")
        rule.onNodeWithTag("saveExpense").performClick()

        val members = GroupStore.groupById(group.id)!!.members
        val expected = ExpenseValidator.validate(
            title = "Taxi",
            amountText = "",
            payerId = null,
            participantIds = emptyList(),
            members = members
        )

        rule.onNodeWithTag("amountError").assertTextEquals(expected.amount!!)
        rule.onNodeWithTag("participantsError").assertTextEquals(expected.participants!!)
        rule.onNodeWithTag("receiptEmpty").assertExists()
        assertEquals(0, GroupStore.groupById(group.id)!!.expenses.size)
    }
}
