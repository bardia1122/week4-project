package com.mse.expensesplit

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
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
class GroupScreenIncompleteExpenseTest {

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
    fun expenseForm_showsAllRequiredFieldErrorsAndKeepsReceiptEmpty_onEmptySubmit() {
        val group = GroupStore.createGroup("Trip")
        GroupStore.addMember(group.id, "Sara")
        GroupStore.addMember(group.id, "Ali")
        GroupStore.addMember(group.id, "Nima")
        rule.setContent { ExpenseSplitTheme { GroupScreen(group.id) } }

        rule.onNodeWithTag("saveExpense").performClick()

        rule.onNodeWithTag("titleError").assertTextEquals("Enter a title.")
        rule.onNodeWithTag("amountError")
            .assertTextEquals("Amount must be a positive whole number of tomans")
        rule.onNodeWithTag("payerError").assertTextEquals("Choose who paid.")
        rule.onNodeWithTag("participantsError")
            .assertTextEquals("Select at least one participant from the group")

        rule.onNodeWithTag("receiptEmpty").assertExists()
        rule.onAllNodesWithTag("receiptRow").assertCountEquals(0)
        rule.onNodeWithTag("receiptTotal").assertDoesNotExist()
        assertEquals(0, GroupStore.groupById(group.id)!!.expenses.size)
    }
}
