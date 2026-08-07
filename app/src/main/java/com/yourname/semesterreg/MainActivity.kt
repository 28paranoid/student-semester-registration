package com.yourname.semesterreg

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.yourname.semesterreg.navigation.AppNavGraph
import com.yourname.semesterreg.ui.theme.DarkBackground
import com.yourname.semesterreg.ui.theme.SemesterRegTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SemesterRegTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = DarkBackground
                ) {
                    AppNavGraph()
                }
            }
        }
    }
}
