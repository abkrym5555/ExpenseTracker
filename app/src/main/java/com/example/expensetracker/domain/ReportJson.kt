package com.example.expensetracker.domain

import org.json.JSONArray
import org.json.JSONObject

/**
 * بناء تقرير JSON للمصروفات.
 *
 * التقرير بيتنسخ على الحافظة، وتطبيق Flutter (Lab 08/09) بيقرأه ويعرضه.
 * الدالة نقية (مش بتعتمد على Android) عشان تتغطى باختبار JUnit عادي.
 *
 * الشكل:
 * ```json
 * {"username":"nour","budget":2000.0,"totalSpent":305.0,
 *  "remaining":1695.0,"expenses":[{"title":"Coffee","amount":15.0}]}
 * ```
 */
object ReportJson {

    fun build(
        username: String,
        budget: Double,
        totalSpent: Double,
        remaining: Double,
        expenses: List<Pair<String, Double>>
    ): String {
        val items = JSONArray()
        expenses.forEach { (title, amount) ->
            items.put(JSONObject().put("title", title).put("amount", amount))
        }

        return JSONObject()
            .put("username", username)
            .put("budget", budget)
            .put("totalSpent", totalSpent)
            .put("remaining", remaining)
            .put("expenses", items)
            .toString()
    }
}
