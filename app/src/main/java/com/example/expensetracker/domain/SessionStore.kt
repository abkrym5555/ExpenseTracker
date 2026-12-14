package com.example.expensetracker.domain

/**
 * واجهة صغيرة للتخزين البسيط (الميزانية والجلسة).
 *
 * ليه موجودة؟ عشان نقدر نعمل Mock لـ SessionPrefs في الاختبارات
 * بدل ما نلمس SharedPreferences الحقيقية — نفس فكرة الـ Dependency Injection
 * اللي في Lab 06 (UserRepository اللي بيتعمل عليه mock).
 */
interface SessionStore {
    fun budgetFor(username: String): Double
    fun saveBudget(value: Double)
}
