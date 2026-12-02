package org.example.daytwo

import org.example.readFileUsingGetResource

/**
 * Returns the distance a robot takes on repetitive [GLOBAL_WAYPOINTS_STR] given a programmed [path], rearranged
 * to the greediest possible combination.
 */
fun partTwoSolution(path: String): Int {
    if (path.isEmpty()) {
        return 0
    }

    val waypointsOrdered = GLOBAL_WAYPOINTS_STR.first() + GLOBAL_WAYPOINTS_STR.substring(1).reversed()
    var pathOrdered = ""
    var toBeOrdered = path
    waypointsOrdered.forEach { waypoint ->
        val (firstPart, secondPart) = toBeOrdered.partition { it == waypoint }
        pathOrdered += firstPart
        toBeOrdered = secondPart
    }
    return partOneSolution(pathOrdered)
}

fun main() {
    val fileContent = readFileUsingGetResource("/DayTwoInput.txt")
    println(partTwoSolution(fileContent))
}