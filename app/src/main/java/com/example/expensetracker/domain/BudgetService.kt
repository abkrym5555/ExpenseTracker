package com.example.expensetracker.domain

/**
 * منطق حفظ الميزانية، منفصل عن أي حاجة في أندرويد عشان يتختبر بـ JUnit عادي.
 * الـ [SessionStore] بتتدخل من الـ constructor (Dependency Injection).
 */
class BudgetService(private val store: SessionStore) {

    /** بيحفظ الميزانية، وبيرجّع رسالة خطأ للواجهة أو null لو نجح. */
    fun setBudget(rawValue: String): String? {
        val value = rawValue.trim().replace(',', '.').toDoubleOrNull()
        if (value == null || value <= 0.0) return "Enter a budget greater than 0"

        store.saveBudget(value)
        return null
    }

    /** بترجّع الميزانية الحالية، أو 0.0 لو مفيش ميزانية محددة. */
    fun currentBudget(username: String): Double = store.budgetFor(username)
}
