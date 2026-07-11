package com.example.navigation3sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.navigation3sample.model.User
import com.example.navigation3sample.screens.ScreenA
import com.example.navigation3sample.ui.theme.Navigation3SampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



        val user = User(2121,"med","g@gmail.com")

            enableEdgeToEdge()
                    setContent {
                Navigation3SampleTheme {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        ScreenA(
                            user = user,
                            onNavigateToB = {},
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
    }
}
