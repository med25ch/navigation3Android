package com.example.navigation3sample.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.navigation3sample.model.User
import com.example.navigation3sample.model.sampleUser
import com.example.navigation3sample.uielements.UserDetailsCard


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenB(
    user: User,
    onNavigateToC: (User) -> Unit,
    modifier: Modifier = Modifier,
) {
    // Local UI state only: an editable copy of the incoming userName.
    var editedName by rememberSaveable(user.userId) { mutableStateOf(user.userName) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { TopAppBar(title = { Text("Screen B") }) },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = "Review and edit before continuing",
                style = MaterialTheme.typography.titleMedium,
            )
            UserDetailsCard(user = user)
            OutlinedTextField(
                value = editedName,
                onValueChange = { editedName = it },
                label = { Text("userName") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            Button(
                onClick = {
                    val updatedUser = user.copy(
                        userName = editedName.trim(),
                        email = "${editedName.trim().lowercase()}@example.com",
                    )
                    onNavigateToC(updatedUser)
                },
                enabled = editedName.isNotBlank(),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Continue to Screen C")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ScreenBPreview() {
    MaterialTheme {
        ScreenB(
            user = sampleUser,
            onNavigateToC = {},
        )
    }
}