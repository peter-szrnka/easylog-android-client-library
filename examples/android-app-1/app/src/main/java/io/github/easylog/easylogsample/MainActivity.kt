package io.github.easylog.easylogsample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import io.github.easylog.client.EasyLog
import io.github.easylog.client.EasyLogClient
import io.github.easylog.client.EasyLogClientConfig
import io.github.easylog.client.LogCallback
import io.github.easylog.easylogsample.ui.theme.EasyLogSampleTheme

class MainActivity : ComponentActivity() {
    private lateinit var easyLogClient: EasyLogClient
    private var enableEasyLog: Boolean = true
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        easyLogClient = EasyLogClient(this, config = EasyLogClientConfig(
            serviceName = "EasyLogService",
            serviceType = "_easylog._tcp",
            enabled = enableEasyLog,
            queueCapacity = 100
        ))
        easyLogClient.start()
        enableEdgeToEdge()
        setContent {
            EasyLogSampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        Button(onClick = {
                            enableEasyLog = !enableEasyLog
                        }) { Text("Toggle") }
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
                            EasyLog.e(
                                "EasyLogExample",
                                "Error from Button3",
                                RuntimeException("Oops!")
                            )
                        }) { Text("Button4") }
                    }
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()

        easyLogClient.pause()
    }

    override fun onResume() {
        super.onResume()
        easyLogClient.resume()
    }

    override fun onDestroy() {
        super.onDestroy()
        //easyLogClient.shutdown()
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