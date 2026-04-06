package com.example.stan060

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.stan060.fileHandler.FilePickerScreen
import com.example.stan060.ui.theme.Stan060AppTheme
import io.github.vinceglb.filekit.dialogs.compose.rememberFileSaverLauncher


@Composable
@Preview
fun App() {
    Stan060AppTheme {

        
        Scaffold(
            floatingActionButton = {
                FilePickerScreen()

            }
        ) {
            innerPadding ->

            Box(modifier = Modifier.padding(innerPadding)){
                Text("This is the main screen ")
            }

        }
    }
}


