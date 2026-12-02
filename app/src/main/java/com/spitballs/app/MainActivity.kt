package com.spitballs.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SpitballsApp(onQuit = ::finish, modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun SpitballsApp(onQuit: () -> Unit, modifier: Modifier = Modifier) {
    var screen by rememberSaveable { mutableStateOf(Screen.Home) }

    BackHandler(enabled = Navigation.back(screen) != null) {
        Navigation.back(screen)?.let { screen = it }
    }

    when (screen) {
        Screen.Home -> HomeScreen(
            onSelect = { item ->
                when (val result = Navigation.select(item)) {
                    is MenuResult.GoTo -> screen = result.screen
                    MenuResult.Quit -> onQuit()
                }
            },
            modifier = modifier,
        )
        else -> ComingSoonScreen(
            title = screen.title,
            onBack = { screen = Screen.Home },
            modifier = modifier,
        )
    }
}


@Composable
fun HomeScreen(onSelect: (MenuItem) -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(text = AppInfo.TITLE, style = MaterialTheme.typography.displayMedium)
        Spacer(Modifier.height(48.dp))
        MenuItem.entries.forEach { item ->
            val buttonModifier = Modifier.width(240.dp).testTag("menu_${item.name}")
            if (item == MenuItem.Play) {
                Button(onClick = { onSelect(item) }, modifier = buttonModifier) { Text(item.label) }
            } else {
                OutlinedButton(onClick = { onSelect(item) }, modifier = buttonModifier) { Text(item.label) }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

/** Stand-in for screens built by later items (Play: #840, High Scores: #849, Settings). */
@Composable
fun ComingSoonScreen(title: String, onBack: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(text = title, style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(16.dp))
        Text(text = "Coming soon", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(32.dp))
        OutlinedButton(onClick = onBack, modifier = Modifier.testTag("back")) { Text("Back") }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    MaterialTheme { HomeScreen(onSelect = {}) }
}
