package com.mse.expensesplit.data

data class ExpenseErrors(
    val title: String? = null,
    val amount: String? = null,
    val payer: String? = null,
    val participants: String? = null
)

object ExpenseValidator {
    fun validate(
        title: String,
        amountText: String,
        payerId: String?,
        participantIds: List<String>,
        members: List<Member>
    ): ExpenseErrors {
        val titleError = if (title.isBlank()) {
            "Enter a title."
        } else {
            null
        }
        val payerError = if (payerId == null || members.none { it.id == payerId }) {
            "Choose who paid."
        } else {
            null
        }
        val amount = amountText.trim().toLongOrNull()
        val amountError = if (amount == null || amount <= 0L) {
            "Amount must be a positive whole number of tomans"
        } else {
            null
        }
        val participantsError = if (
            participantIds.isEmpty() ||
            participantIds.none { id -> members.any { it.id == id } }
        ) {
            "Select at least one participant from the group"
        } else {
            null
        }
        return ExpenseErrors(
            title = titleError,
            amount = amountError,
            payer = payerError,
            participants = participantsError
        )
    }
}