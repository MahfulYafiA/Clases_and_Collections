package com.mahful.classesandcollections

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mahful.classesandcollections.ui.theme.ClassesAndCollectionsTheme

val events = listOf(
    Event("Wake up", "Time to get up", Daypart.MORNING, 0),
    Event("Eat breakfast", "Have some healthy food", Daypart.MORNING, 15),
    Event("Learn about Kotlin", "Study data classes", Daypart.AFTERNOON, 30),
    Event("Practice Compose", "Build UI with Compose", Daypart.AFTERNOON, 60),
    Event("Watch DevBytes video", "Learn Android tips", Daypart.AFTERNOON, 10),
    Event("Check Jetpack library", "Explore new Android features", Daypart.EVENING, 45)
)

@Composable
fun EventListScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp)) {
        LazyColumn {
            items(events) { event ->
                Text(
                    text = "${event.title} - ${event.description ?: "No description"}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
