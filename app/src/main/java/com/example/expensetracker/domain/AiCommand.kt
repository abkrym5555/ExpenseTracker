package com.example.expensetracker.domain

/**
 * الأوامر اللي الموديل مسموح له ينفّذها في التطبيق (Lab 07 — App Actions).
 * الموديل بيرد نص عادي + سطر أمر بعد `||`، والتطبيق هو اللي بينفّذ.
 */
sealed interface AiCommand {

    data class AddExpense(val title: String, val amount: Double) : AiCommand

    data class SetBudget(val amount: Double) : AiCommand

    data object DeleteLast : AiCommand
}
