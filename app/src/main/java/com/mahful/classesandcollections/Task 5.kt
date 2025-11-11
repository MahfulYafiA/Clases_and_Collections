package com.mahful.classesandcollections

fun main() {
    // Membuat daftar event
    val event1 = Event(
        title = "Wake up",
        description = "Time to get up",
        daypart = Daypart.MORNING,
        durationInMinutes = 0
    )
    val event2 = Event(
        title = "Eat breakfast",
        daypart = Daypart.MORNING,
        durationInMinutes = 15
    )
    val event3 = Event(
        title = "Learn about Kotlin",
        daypart = Daypart.AFTERNOON,
        durationInMinutes = 30
    )
    val event4 = Event(
        title = "Practice Compose",
        daypart = Daypart.AFTERNOON,
        durationInMinutes = 60
    )
    val event5 = Event(
        title = "Watch latest DevBytes video",
        daypart = Daypart.AFTERNOON,
        durationInMinutes = 10
    )
    val event6 = Event(
        title = "Check out latest Android Jetpack library",
        daypart = Daypart.EVENING,
        durationInMinutes = 45
    )

    val events = listOf(event1, event2, event3, event4, event5, event6)

    // Mengelompokkan event berdasarkan waktu (Daypart)
    val groupedEvents = events.groupBy { it.daypart }

    println("=== Event Summary by Daypart ===")
    groupedEvents.forEach { (daypart, eventsInGroup) ->
        println("\n$daypart: ${eventsInGroup.size} event(s)")
        eventsInGroup.forEach { event ->
            println("  • ${event.title} (${event.durationInMinutes} min)")
            if (event.description != null) {
                println("    ${event.description}")
            }
        }
    }
}
