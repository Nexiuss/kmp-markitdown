package com.nexius.markitdown
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.awt.FileDialog
import java.awt.Frame
import java.nio.file.Path
import java.nio.file.Paths

@Composable
fun FileSelectionArea(
    selectedFiles: List<Path>,
    onFilesSelected: (List<Path>) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "文件选择",
            style = MaterialTheme.typography.h6.copy(fontSize = 18.sp),
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Button(
            onClick = {
                val fileDialog = FileDialog(Frame(), "选择文件", FileDialog.LOAD).apply {
                    isMultipleMode = true
                    isVisible = true
                }
                val files = fileDialog.files?.map { Paths.get(it.absolutePath) } ?: emptyList()
                onFilesSelected(files)
            },
            modifier = Modifier
                .height(44.dp)
                .clip(RoundedCornerShape(12.dp)),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = MaterialTheme.colors.primary
            )
        ) {
            Text("选择文件", fontSize = 14.sp)
        }

        Text("已选择：${selectedFiles.size} 个文件", style = MaterialTheme.typography.body2)

        if (selectedFiles.isNotEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFF5F7FF))
                    .padding(12.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                val displayFiles = selectedFiles.take(5)
                displayFiles.forEach { path ->
                    Text(
                        text = path.fileName.toString(),
                        style = MaterialTheme.typography.body2,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
                if (selectedFiles.size > 5) {
                    Text(
                        "... 共 ${selectedFiles.size} 个文件",
                        style = MaterialTheme.typography.body2.copy(color = Color.Gray)
                    )
                }
            }
        }
    }
}