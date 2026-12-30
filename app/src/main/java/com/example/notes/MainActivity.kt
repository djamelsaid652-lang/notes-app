package com.example.notes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.notes.data.repository.NotesRepository
import com.example.notes.ui.screens.notes.NotesRoute
import com.example.notes.ui.screens.notes.NotesViewModel
import com.example.notes.ui.theme.NotesTheme

class MainActivity : ComponentActivity() {
    private val viewModel: NotesViewModel by viewModels {
        val repository = NotesRepository(applicationContext)
        viewModelFactory { initializer { NotesViewModel(repository) } }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // The app theme is light only, so keep dark system bar icons.
        val barStyle = SystemBarStyle.light(
            android.graphics.Color.TRANSPARENT,
            android.graphics.Color.TRANSPARENT
        )
        enableEdgeToEdge(statusBarStyle = barStyle, navigationBarStyle = barStyle)
        setContent {
            // The UI is Arabic only, so force RTL whatever the phone language is.
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                NotesTheme { NotesRoute(viewModel) }
            }
        }
    }
}
