package com.mahful.classesandcollections

fun main() {
    // Daftar event
    val events = listOf(
        Event(
            title = "Wake up",
            description = "Time to get up",
            daypart = Daypart.MORNING,
            durationInMinutes = 0
        ),
        Event(
            title = "Eat breakfast",
            daypart = Daypart.MORNING,
            durationInMinutes = 15
        ),
        Event(
            title = "Learn about Kotlin",
            daypart = Daypart.AFTERNOON,
            durationInMinutes = 30
        ),
        Event(
            title = "Practice Compose",
            daypart = Daypart.AFTERNOON,
            durationInMinutes = 60
        ),
        Event(
            title = "Watch latest DevBytes video",
            daypart = Daypart.AFTERNOON,
            durationInMinutes = 10
        ),
        Event(
            title = "Check out latest Android Jetpack library",
            daypart = Daypart.EVENING,
            durationInMinutes = 45
        )
    )

    // Mengelompokkan event berdasarkan Daypart
    val groupedEvents = events.groupBy { it.daypart }

    println("=== Events by Daypart ===")
    groupedEvents.forEach { (daypart, eventsInGroup) ->
        println("$daypart: ${eventsInGroup.size} event(s)")
    }

    // Menentukan durasi event pertama (short/long)
    val firstEvent = events.first()
    val durationType = if (firstEvent.durationInMinutes < 60) "short" else "long"

    // Menentukan event terakhir
    val lastEvent = events.last()

    println("\nDuration of first event of the day: $durationType")
    println("Last event of the day: ${lastEvent.title}")
}
