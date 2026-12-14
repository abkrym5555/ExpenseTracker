package com.example.expensetracker.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

// جدول المستخدمين الجديد
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val username: String,
    val password: String // في المشاريع الحقيقية تشفر، وهنا نكتفي بالتحقق المباشر
)

// جدول التصنيفات
@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String
)

// جدول المصروفات — كل مصروف تابع لمستخدم، فكل حساب بيشوف بياناته بس
@Entity(
    tableName = "expenses",
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("categoryId"),
        Index("userId")
    ]
)
data class Expense(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    // صاحب المصروف (id من جدول users)
    @ColumnInfo(defaultValue = "0") val userId: Int = 0,
    val categoryId: Int,
    val title: String,
    val amount: Double
)
