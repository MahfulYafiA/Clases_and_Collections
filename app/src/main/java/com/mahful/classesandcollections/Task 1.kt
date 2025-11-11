package com.mahful.classesandcollections

// Data class untuk merepresentasikan sebuah event lama (OldEvent)
data class OldEvent(
    val title: String,
    val description: String? = null,
    val daypart: String,
    val durationInMinutes: Int
)

// Fungsi main() untuk menjalankan contoh penggunaan OldEvent
fun main() {
    val event = OldEvent(
        title = "Kotlin Study",
        description = "Commit to studying Kotlin at least 15 minutes per day",
        daypart = "Evening",
        durationInMinutes = 15
    )

    println("Event Details:")
    println("Title: ${event.title}")
    println("Description: ${event.description}")
    println("Daypart: ${event.daypart}")
    println("Duration: ${event.durationInMinutes} minutes")
}
