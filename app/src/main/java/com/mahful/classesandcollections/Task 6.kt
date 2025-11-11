package com.mahful.classesandcollections

fun main() {
    // Daftar event harian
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
    val groupedByDaypart = events.groupBy { it.daypart }

    println("=== Events Grouped by Daypart ===")
    groupedByDaypart.forEach { (daypart, eventsInGroup) ->
        println("$daypart: ${eventsInGroup.size} event(s)")
        eventsInGroup.forEach { event ->
            println("  • ${event.title} (${event.durationInMinutes} min)")
        }
    }

    // Menampilkan event terakhir
    val lastEvent = events.last()
    println("\nLast event of the day: ${lastEvent.title}")
}
