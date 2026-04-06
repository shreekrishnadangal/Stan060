package com.example.stan060.fileHandler

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.stan060.ui.theme.secondaryContainerLight
import io.github.vinceglb.filekit.PlatformFile
import io.github.vinceglb.filekit.dialogs.FileKitDialogSettings
import io.github.vinceglb.filekit.dialogs.FileKitMode
import io.github.vinceglb.filekit.dialogs.FileKitPickerState
import io.github.vinceglb.filekit.dialogs.FileKitType
import io.github.vinceglb.filekit.dialogs.compose.rememberFilePickerLauncher
import io.github.vinceglb.filekit.dialogs.compose.rememberFileSaverLauncher
import io.github.vinceglb.filekit.extension
import io.github.vinceglb.filekit.nameWithoutExtension
import io.github.vinceglb.filekit.path
import io.github.vinceglb.filekit.readBytes
import io.github.vinceglb.filekit.write
import kotlinx.coroutines.launch


@Composable

fun FilePickerScreen( ) {
    val scope = rememberCoroutineScope()
    var selectedFile by remember { mutableStateOf<PlatformFile?>(null) }

    val saverLauncher = rememberFileSaverLauncher(dialogSettings = FileKitDialogSettings.createDefault()){ savedFile ->
        if (savedFile != null && selectedFile != null) {
         scope.launch {
             val bytes = selectedFile!!.readBytes()
             savedFile.write(bytes)
             println("File successfully saved to: ${savedFile.path}")

         }
        }

    }

   val pickerLauncher =  rememberFilePickerLauncher(
        mode = FileKitMode.MultipleWithState(maxItems = 20),
        type = FileKitType.File(listOf( "png", "mp3", "mp4", "mkv", "avi", "mov", "webm", "flv",
            "JPG", "jpeg", "webp", "heic", "gif", "dng", "cr2", "cr3", "nef", "arw", "rw2", "orf", "raf",
            "pdf", "doc", "docx", "xls", "xlsx", "ppt", "pptx", "txt", "csv", "rtf", "odt")
        )
    ) {
       state ->
       if (state is FileKitPickerState.Completed ) {
           state.result.forEach { file ->
               selectedFile = file

               saverLauncher.launch(
                   suggestedName = "Saved_${file.nameWithoutExtension}",
                   extension = file.extension
               )
           }
       }
   }


      Button(onClick = {pickerLauncher.launch()},
          modifier = Modifier.size(150.dp),
          colors = ButtonDefaults.buttonColors(secondaryContainerLight),
          shape = RoundedCornerShape(50.dp)
      ){
          Text(text = "Browser")
      }


}
