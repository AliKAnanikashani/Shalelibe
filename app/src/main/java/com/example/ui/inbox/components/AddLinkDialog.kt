package com.example.ui.inbox.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun AddLinkDialog(
    onDismiss: () -> Unit,
    onSubmit: (String) -> Unit
) {
    var urlText by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "افزودن لینک جدید",
                style = MaterialTheme.typography.titleMedium
            )
        },
        text = {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "نشانی اینترنتی (یوتیوب، ایکس، تلگرام یا وب) را وارد نمایید:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = urlText,
                    onValueChange = {
                        urlText = it
                        if (isError) isError = false
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("url_input_field"),
                    placeholder = { Text("https://...") },
                    singleLine = true,
                    isError = isError,
                    supportingText = if (isError) {
                        { Text("لطفاً یک لینک معتبر وارد کنید", color = MaterialTheme.colorScheme.error) }
                    } else null,
                    shape = RoundedCornerShape(8.dp)
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (urlText.isNotBlank() && (urlText.startsWith("http://") || urlText.startsWith("https://"))) {
                        onSubmit(urlText.trim())
                    } else {
                        isError = true
                    }
                },
                modifier = Modifier.testTag("submit_url_button"),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("ثبت در صندوق")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("cancel_dialog_button")
            ) {
                Text("انصراف")
            }
        },
        shape = RoundedCornerShape(16.dp)
    )
}
