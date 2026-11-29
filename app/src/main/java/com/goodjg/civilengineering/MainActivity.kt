package com.goodjg.civilengineering

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                CivilEngineeringApp()
            }
        }
    }
}

private enum class Subject(val title: String) {
    SURVEYING("Surveying"),
    RCC("RCC")
}

private enum class AppSection(val title: String) {
    LEARN("Learn"),
    QUIZ("MCQs"),
    NUMERICALS("Numericals")
}

private data class Question(
    val id: String,
    val prompt: String,
    val options: List<String>,
    val answerIndex: Int,
    val explanation: String
)

private data class WorkedExample(
    val title: String,
    val problem: String,
    val steps: List<String>,
    val answer: String
)

private val questions = mapOf(
    Subject.SURVEYING to listOf(
        Question(
            id = "survey-datum",
            prompt = "What is a benchmark in levelling?",
            options = listOf(
                "A fixed reference point with a known elevation",
                "A temporary measuring tape",
                "The highest point on a contour"
            ),
            answerIndex = 0,
            explanation = "A benchmark is a stable point whose reduced level is known or assumed, and it provides a reference for levelling."
        ),
        Question(
            id = "survey-bearing",
            prompt = "A whole-circle bearing is measured clockwise from which direction?",
            options = listOf("South", "North", "East"),
            answerIndex = 1,
            explanation = "Whole-circle bearings are measured clockwise from north, from 0° through 360°."
        )
    ),
    Subject.RCC to listOf(
        Question(
            id = "rcc-full-form",
            prompt = "What does RCC stand for in civil engineering?",
            options = listOf(
                "Reinforced Cement Concrete",
                "Rapid Construction Compound",
                "Recycled Concrete Course"
            ),
            answerIndex = 0,
            explanation = "RCC combines concrete with reinforcing steel so the materials work together to resist structural forces."
        ),
        Question(
            id = "rcc-steel",
            prompt = "In a typical reinforced concrete beam, steel reinforcement mainly helps resist…",
            options = listOf("Tension", "Colour change", "Water absorption"),
            answerIndex = 0,
            explanation = "Concrete is strong in compression; reinforcing steel is provided where tensile forces need to be resisted."
        )
    )
)

private val examples = mapOf(
    Subject.SURVEYING to WorkedExample(
        title = "Find a point's reduced level",
        problem = "A benchmark has RL = 100.000 m. The backsight is 1.425 m and the foresight is 2.130 m. Find the new point's RL using the height-of-instrument method.",
        steps = listOf(
            "Height of instrument (HI) = benchmark RL + backsight.",
            "HI = 100.000 + 1.425 = 101.425 m.",
            "New point RL = HI − foresight.",
            "RL = 101.425 − 2.130 = 99.295 m."
        ),
        answer = "The new point's reduced level is 99.295 m."
    ),
    Subject.RCC to WorkedExample(
        title = "Calculate a slab's concrete volume",
        problem = "A rectangular slab is 4.0 m long, 3.0 m wide and 0.125 m thick. Find its concrete volume (ignoring openings and waste).",
        steps = listOf(
            "Use volume = length × width × thickness.",
            "Volume = 4.0 × 3.0 × 0.125.",
            "Multiply: 4.0 × 3.0 = 12.0 m².",
            "12.0 × 0.125 = 1.50 m³."
        ),
        answer = "The concrete volume is 1.50 m³."
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CivilEngineeringApp() {
    var selectedSubject by remember { mutableStateOf(Subject.SURVEYING) }
    var selectedSection by remember { mutableStateOf(AppSection.LEARN) }
    var showLoginInfo by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Civil Engineering Tutor") },
                actions = {
                    TextButton(onClick = { showLoginInfo = true }) {
                        Text("Optional login")
                    }
                }
            )
        }
    ) { contentPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                "Learn civil engineering one small step at a time.",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Subject.values().forEach { subject ->
                    FilterChip(
                        selected = selectedSubject == subject,
                        onClick = { selectedSubject = subject },
                        label = { Text(subject.title) }
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AppSection.values().forEach { section ->
                    if (selectedSection == section) {
                        Button(
                            onClick = { selectedSection = section },
                            modifier = Modifier.weight(1f)
                        ) { Text(section.title) }
                    } else {
                        OutlinedButton(
                            onClick = { selectedSection = section },
                            modifier = Modifier.weight(1f)
                        ) { Text(section.title) }
                    }
                }
            }

            when (selectedSection) {
                AppSection.LEARN -> LessonContent(subject = selectedSubject)
                AppSection.QUIZ -> QuizContent(subject = selectedSubject)
                AppSection.NUMERICALS -> NumericalContent(subject = selectedSubject)
            }

            Spacer(Modifier.height(8.dp))
        }
    }

    if (showLoginInfo) {
        AlertDialog(
            onDismissRequest = { showLoginInfo = false },
            title = { Text("Optional account") },
            text = {
                Text(
                    "You can use the learning content as a guest. This starter includes the sign-in entry point, but account creation and secure authentication are not connected yet."
                )
            },
            confirmButton = {
                TextButton(onClick = { showLoginInfo = false }) {
                    Text("Continue as guest")
                }
            }
        )
    }
}

@Composable
private fun LessonContent(subject: Subject) {
    val description = when (subject) {
        Subject.SURVEYING -> "Surveying measures distances, angles and elevations to determine the positions of points on or near the ground."
        Subject.RCC -> "Reinforced Cement Concrete (RCC) uses concrete and steel reinforcement together in structural members."
    }
    val topics = when (subject) {
        Subject.SURVEYING -> listOf("Levelling and reduced levels", "Bearings and directions", "Field measurements")
        Subject.RCC -> listOf("Concrete and reinforcement", "Basic member quantities", "Structural materials")
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(subject.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(description, style = MaterialTheme.typography.bodyLarge)
            Text("Start with these topics:", fontWeight = FontWeight.SemiBold)
            topics.forEach { topic -> Text("•  $topic") }
            Text(
                "Choose MCQs to check your understanding, or Numericals to follow a worked example.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun QuizContent(subject: Subject) {
    Text("${subject.title} practice", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    questions.getValue(subject).forEachIndexed { index, question ->
        QuestionCard(question = question, number = index + 1)
    }
}

@Composable
private fun QuestionCard(question: Question, number: Int) {
    var selectedAnswer by remember(question.id) { mutableIntStateOf(-1) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Question $number", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            Text(question.prompt, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            question.options.forEachIndexed { optionIndex, option ->
                OutlinedButton(
                    onClick = { selectedAnswer = optionIndex },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (selectedAnswer == optionIndex) "✓  $option" else option)
                }
            }
            if (selectedAnswer >= 0) {
                val isCorrect = selectedAnswer == question.answerIndex
                Text(
                    text = if (isCorrect) "Correct! ${question.explanation}" else "Not quite. ${question.explanation}",
                    color = if (isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
private fun NumericalContent(subject: Subject) {
    val example = examples.getValue(subject)
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(subject.title, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            Text(example.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Problem", fontWeight = FontWeight.SemiBold)
            Text(example.problem)
            Text("Step-by-step solution", fontWeight = FontWeight.SemiBold)
            example.steps.forEachIndexed { index, step ->
                Text("${index + 1}.  $step")
            }
            Text(example.answer, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(
                "For study practice only. Check project requirements, units and applicable design codes for real work.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
