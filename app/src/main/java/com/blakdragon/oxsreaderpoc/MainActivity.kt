package com.blakdragon.oxsreaderpoc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.blakdragon.oxsreaderpoc.reader.OXSReader
import com.blakdragon.oxsreaderpoc.reader.models.Pattern
import com.blakdragon.oxsreaderpoc.ui.IconLibrary
import com.blakdragon.oxsreaderpoc.ui.PatternUi
import com.blakdragon.oxsreaderpoc.ui.patternPreview
import com.blakdragon.oxsreaderpoc.ui.theme.OXSReaderPOCTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        IconLibrary.initIcons(resources) // todo move into Application class
        enableEdgeToEdge()

        val pattern = OXSReader.read(this, "oxs_sample.oxs")

        setContent {
            OXSReaderPOCTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        pattern,
                        Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(pattern: Pattern, modifier: Modifier) {
    Box(modifier) {
        PatternUi(pattern)
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    OXSReaderPOCTheme {
        Scaffold(Modifier.fillMaxSize()) { innerPadding ->
            MainScreen(
                patternPreview,
                Modifier.padding(innerPadding),
            )
        }
    }
}