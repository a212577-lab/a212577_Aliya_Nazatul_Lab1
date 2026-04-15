package com.example.dietdiaryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BMIApp()
        }
    }
}

@Composable
fun BMIApp() {

    // Fake/static data
    val height = "170 cm"
    val weight = "65 kg"
    val bmiResult = "BMI: 22.49"
    val category = "Normal"
    val diet = "Maintain balanced diet (rice, protein, veggies)"

    // For showing/hiding result when button is pressed
    val showResult = remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(20.dp)) {

        Text("Diet Diary", fontSize = 24.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary)

        Spacer(modifier = Modifier.height(16.dp))

        // Fake input fields
        OutlinedTextField(
            value = height,
            onValueChange = {},
            label = { Text("Height") },
            modifier = Modifier.fillMaxWidth(),
            enabled = false
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = weight,
            onValueChange = {},
            label = { Text("Weight") },
            modifier = Modifier.fillMaxWidth(),
            enabled = false
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Calculate BMI Button
        Button(
            onClick = { showResult.value = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate BMI")
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Show result only after button is pressed
        if (showResult.value) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text(bmiResult, fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Category: $category")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Diet Suggestion:")
                    Text(diet)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("Monthly Weight Progress", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Bottom
            ) {
                FakeBar(0.6f, "Jan")
                FakeBar(0.7f, "Feb")
                FakeBar(0.5f, "Mar")
                FakeBar(0.8f, "Apr")
                FakeBar(0.65f, "May")
            }
        }
    }
}

@Composable
fun FakeBar(value: Float, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom,
        modifier = Modifier.height(120.dp)
    ) {
        Box(
            modifier = Modifier
                .width(20.dp)
                .fillMaxHeight(value)
        ) {
            LinearProgressIndicator(
            progress = { 1f },
            modifier = Modifier.fillMaxSize(),
            color = ProgressIndicatorDefaults.linearColor,
            trackColor = ProgressIndicatorDefaults.linearTrackColor,
            strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, fontSize = 12.sp)
    }
}