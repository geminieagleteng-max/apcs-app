package com.apcs.study

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.apcs.study.ui.ApcsScreen
import com.apcs.study.ui.ApcsViewModel
import com.apcs.study.ui.theme.ApcsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ApcsTheme {
                val vm: ApcsViewModel = viewModel()
                ApcsScreen(viewModel = vm)
            }
        }
    }
}
