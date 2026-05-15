package com.example.nallanudi

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import java.util.*

data class TechnicalWord(
    val english: String,
    val kannada: String,
    val category: String,
    val example: String
)

class MainActivity : ComponentActivity() {

    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this) { status ->
            if (status != TextToSpeech.ERROR) {
                tts.language = Locale.US
            }
        }

        setContent {
            NallaNudiApp(tts)
        }
    }

    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        super.onDestroy()
    }
}

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun NallaNudiApp(tts: TextToSpeech) {

    var searchText by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Science") }
    val savedWords = remember { mutableStateListOf<String>() }
    var showMyListPopup by remember { mutableStateOf(false) }

    val words = listOf(
        // Science Words
        TechnicalWord("Atom", "ಪರಮಾಣು", "Science", "Atoms are the basic building blocks of matter."),
        TechnicalWord("Gravity", "ಗುರುತ್ವಾಕರ್ಷಣೆ", "Science", "Gravity is the force that pulls objects toward each other."),
        TechnicalWord("Photosynthesis", "ಪ್ರಕಾಶ ಸಂಶ್ಲೇಷಣೆ", "Science", "Plants use photosynthesis to make food from sunlight."),
        TechnicalWord("Energy", "ಶಕ್ತಿ", "Science", "Energy is the ability to do work."),
        TechnicalWord("Molecule", "ಅಣು", "Science", "A molecule is a group of atoms bonded together."),
        TechnicalWord("Evolution", "ವಿಕಾಸ", "Science", "Evolution is the process of change over time."),
        TechnicalWord("Friction", "ಘರ್ಷಣೆ", "Science", "Friction is the resistance to motion."),
        TechnicalWord("Magnetism", "ಕಾಂತೀಯತೆ", "Science", "Magnetism is a force that attracts or repels."),
        TechnicalWord("Refraction", "ವಕ್ರೀಭವನ", "Science", "Refraction is the bending of light."),
        TechnicalWord("Velocity", "ವೇಗ", "Science", "Velocity is speed in a specific direction."),
        TechnicalWord("Fusion", "ಸಂಲಯನ", "Science", "Fusion is combining light atoms to release energy."),
        TechnicalWord("Corrosion", "ಕ್ಷಾರಣ", "Science", "Corrosion is the gradual destruction of materials."),
        TechnicalWord("Astronaut", "ಗಗನಯಾತ್ರಿ", "Science", "An astronaut travels in space."),
        TechnicalWord("Meteoroid", "ಉಲ್ಕಾಕಲ್ಪ", "Science", "A meteoroid is a small rocky body in space."),

        // Math Words
        TechnicalWord("Mathematics", "ಗಣಿತಶಾಸ್ತ್ರ", "Math", "Mathematics is the study of numbers and shapes."),
        TechnicalWord("Equation", "ಸಮೀಕರಣ", "Math", "An equation shows that two things are equal."),
        TechnicalWord("Geometry", "ಜ್ಯಾಮಿತಿ", "Math", "Geometry is the study of points, lines, and shapes."),
        TechnicalWord("Algebra", "ಬೀಜಗಣಿತ", "Math", "Algebra uses symbols to solve problems."),
        TechnicalWord("Triangle", "ತ್ರಿಕೋನ", "Math", "A triangle has three sides and three angles."),
        TechnicalWord("Square Root", "ವರ್ಗಮೂಲ", "Math", "The square root of 9 is 3."),
        TechnicalWord("Calculus", "ಕಲನಶಾಸ್ತ್ರ", "Math", "Calculus is the study of continuous change."),
        TechnicalWord("Probability", "ಸಂಭವನೀಯತೆ", "Math", "Probability is the chance of something happening."),
        TechnicalWord("Symmetry", "ಸಮ್ಮಿತಿ", "Math", "Symmetry is when two halves match perfectly."),
        TechnicalWord("Fraction", "ಭಿನ್ನರಾಶಿ", "Math", "A fraction represents part of a whole."),
        TechnicalWord("Theorem", "ಪ್ರಮೇಯ", "Math", "A theorem is a statement proven to be true."),
        TechnicalWord("Sin", "ಜೈ (ಸೈನ್)", "Math", "Sin is a ratio in a right-angled triangle."),
        TechnicalWord("Cos", "ಕೊಜೈ (ಕೊಸೈನ್)", "Math", "Cos is another trigonometric ratio."),
        TechnicalWord("Tan", "ಸ್ಪರ್ಶಕ (ಟ್ಯಾಂಜೆಂಟ್)", "Math", "Tan is the ratio of opposite to adjacent sides."),

        // Commerce Words
        TechnicalWord("Asset", "ಆಸ್ತಿ", "Commerce", "An asset is something valuable that you own."),
        TechnicalWord("Liability", "ಹೊಣೆಗಾರಿಕೆ", "Commerce", "A liability is something that you owe."),
        TechnicalWord("Profit", "ಲಾಭ", "Commerce", "Profit is money gained in a business."),
        TechnicalWord("Loss", "ನಷ್ಟ", "Commerce", "Loss is money lost in a business."),
        TechnicalWord("Audit", "ಲೆಕ್ಕಪರಿಶೋಧನೆ", "Commerce", "An audit is an official check of accounts."),
        TechnicalWord("Budget", "ಆಯವ್ಯಯ", "Commerce", "A budget is a plan for spending money."),
        TechnicalWord("Revenue", "ಆದಾಯ", "Commerce", "Revenue is the total income of a business."),
        TechnicalWord("Investment", "ಹೂಡಿಕೆ", "Commerce", "Investment is putting money into something for profit.")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "NallaNudi",
                style = MaterialTheme.typography.headlineMedium
            )

            Box {
                IconButton(
                    onClick = { showMyListPopup = !showMyListPopup }
                ) {
                    Text("📋", style = MaterialTheme.typography.headlineSmall)
                }

                if (showMyListPopup) {
                    Popup(
                        alignment = Alignment.TopEnd,
                        onDismissRequest = { showMyListPopup = false }
                    ) {
                        Card(
                            modifier = Modifier
                                .padding(top = 40.dp)
                                .width(200.dp),
                            elevation = CardDefaults.cardElevation(8.dp)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text(
                                    "My List",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                HorizontalDivider()
                                if (savedWords.isEmpty()) {
                                    Text("No saved words", style = MaterialTheme.typography.bodySmall)
                                } else {
                                    savedWords.forEach { word ->
                                        Text(word, style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            label = { Text("Search Technical Word") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
            val categories = listOf("Science", "Math", "Commerce")
            categories.forEach { category ->
                Button(
                    onClick = { selectedCategory = category },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedCategory == category) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                    ),
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Text(category)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            val filteredWords = words.filter {
                it.category == selectedCategory &&
                        (it.english.contains(searchText, ignoreCase = true) || it.kannada.contains(searchText, ignoreCase = true))
            }

            items(filteredWords) { word ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${word.english} - ${word.kannada}",
                                style = MaterialTheme.typography.bodyLarge
                            )

                            IconButton(onClick = {
                                if (savedWords.contains(word.english)) {
                                    savedWords.remove(word.english)
                                } else {
                                    savedWords.add(word.english)
                                }
                            }) {
                                Text(if (savedWords.contains(word.english)) "📋✅" else "📋")
                            }
                        }

                        Text(
                            text = "Ex: ${word.example}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.outline
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row {
                            Button(onClick = {
                                tts.language = Locale.US
                                tts.speak(
                                    word.english,
                                    TextToSpeech.QUEUE_FLUSH,
                                    null,
                                    null
                                )
                            }) {
                                Text("English")
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            Button(onClick = {
                                tts.language = Locale.forLanguageTag("kn-IN")
                                tts.speak(
                                    word.kannada,
                                    TextToSpeech.QUEUE_FLUSH,
                                    null,
                                    null
                                )
                            }) {
                                Text("Kannada")
                            }
                        }
                    }
                }
            }
        }
    }
}