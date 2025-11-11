package com.mahful.classesandcollections

// Enum class untuk menentukan bagian waktu (morning, afternoon, evening)
enum class Daypart {
    MORNING,
    AFTERNOON,
    EVENING
}

// Data class untuk menyimpan informasi sebuah event
data class Event(
    val title: String,
    val description: String? = null,
    val daypart: Daypart,
    val durationInMinutes: Int
)

// Fungsi main() untuk menjalankan contoh event
fun main() {
    val event = Event(
        title = "Kotlin Study",
        description = "Commit to studying Kotlin at least 15 minutes per day",
        daypart = Daypart.MORNING,
        durationInMinutes = 15
    )

    println("Event Details:")
    println("Title: ${event.title}")
    println("Description: ${event.description}")
    println("Daypart: ${event.daypart}")
    println("Duration: ${event.durationInMinutes} minutes")
}
