package io.github.easylog.easylogsample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import io.github.easylog.client.EasyLog
import io.github.easylog.easylogsample.ui.theme.EasyLogSampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EasyLogSampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                    Button(onClick = {
                        EasyLog.i("EasyLogExample", "Info from Button1")
                    }) { Text("Button1") }
                    Button(onClick = {
                        EasyLog.d("EasyLogExample", "Debug from Button2")
                    }) { Text("Button2") }
                    Button(onClick = {
                        EasyLog.w("EasyLogExample", "Warning from Button3")
                    }) { Text("Button3") }
                    Button(onClick = {
                        EasyLog.e("EasyLogExample", "Error from Button3", RuntimeException("Oops!"))
                    }) { Text("Button4") }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EasyLogSampleTheme {
        Greeting("Android")
    }
}