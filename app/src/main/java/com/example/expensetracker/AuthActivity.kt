package com.example.expensetracker

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import com.example.expensetracker.data.SessionPrefs
import com.example.expensetracker.ui.auth.AuthRoute
import com.example.expensetracker.ui.auth.AuthViewModel
import com.example.expensetracker.ui.theme.ExpenseTrackerTheme

/**
 * شاشة تسجيل الدخول / إنشاء حساب — بقت Compose برضه.
 */
class AuthActivity : AppCompatActivity() {

    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // خلفية الشاشة غامقة، فأيقونات شريط الحالة لازم تكون فاتحة عشان تبان
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = false
            isAppearanceLightNavigationBars = false
        }

        if (SessionPrefs(this).isLoggedIn) {
            navigateToMain()
            return
        }

        setContent {
            ExpenseTrackerTheme {
                AuthRoute(
                    viewModel = viewModel,
                    onLoggedIn = ::navigateToMain
                )
            }
        }
    }

    private fun navigateToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
