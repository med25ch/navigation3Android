package com.example.navigation3sample.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.navigation3sample.model.User
import com.example.navigation3sample.model.sampleUser
import com.example.navigation3sample.uielements.UserDetailsCard


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenA(
    user: User,
    onNavigateToB: (User) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { TopAppBar(title = { Text("Screen A") }) },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = "Start of the flow",
                style = MaterialTheme.typography.titleMedium,
            )
            UserDetailsCard(user = user)
            Button(
                onClick = { onNavigateToB(user) },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Continue to Screen B")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ScreenAPreview() {
    MaterialTheme {
        ScreenA(
            user = sampleUser,
            onNavigateToB = {},
        )
    }
}