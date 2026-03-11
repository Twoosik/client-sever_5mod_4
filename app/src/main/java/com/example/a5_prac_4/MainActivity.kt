package com.example.a5_prac_4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a5_prac_4.navigation.AppNavigation
import com.example.a5_prac_4.presentation.viewmodel.TodoViewModel
import com.example.a5_prac_4.ui.theme.A5_Prac_4Theme

class MainActivity : ComponentActivity() {

    private fun readJsonFromAssets(fileName: String): String {
        return assets.open(fileName).bufferedReader().use { it.readText() }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as TodoApplication

        setContent {
            A5_Prac_4Theme {
                val viewModel: TodoViewModel = viewModel(
                    factory = TodoViewModel.Factory(
                        app.getTodosUseCase,
                        app.updateTodoUseCase,
                        app.userPreferencesRepository
                    )
                )

                val json = readJsonFromAssets("tasks.json")
                androidx.compose.runtime.LaunchedEffect(Unit) {
                    viewModel.importFromJson(json)
                }

                AppNavigation(viewModel = viewModel)
            }
        }
    }
}