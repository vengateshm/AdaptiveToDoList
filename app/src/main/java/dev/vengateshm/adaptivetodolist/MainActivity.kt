package dev.vengateshm.adaptivetodolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import dev.vengateshm.adaptivetodolist.data.local.AppDatabase
import dev.vengateshm.adaptivetodolist.data.repository.TaskRepositoryImpl
import dev.vengateshm.adaptivetodolist.ui.MainScreen
import dev.vengateshm.adaptivetodolist.ui.TaskViewModel
import dev.vengateshm.adaptivetodolist.ui.theme.AdaptiveToDoListTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Simple DI for the purpose of this task
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        ).build()
        val repository = TaskRepositoryImpl(db.taskDao())
        val viewModelFactory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return TaskViewModel(repository) as T
            }
        }
        val viewModel = ViewModelProvider(this, viewModelFactory)[TaskViewModel::class.java]

        setContent {
            AdaptiveToDoListTheme {
                val windowSizeClass = calculateWindowSizeClass(this)
                MainScreen(
                    viewModel = viewModel,
                    windowWidthSizeClass = windowSizeClass.widthSizeClass
                )
            }
        }
    }
}
