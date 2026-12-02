package org.example.daytwo

import org.example.readFileUsingGetResource


val GLOBAL_WAYPOINTS_STR = "roygbv"

/**
 * Returns the distance a robot takes on repetitive [GLOBAL_WAYPOINTS_STR] given a programmed [path].
 */
fun partOneSolution(path: String): Int {
    if (path.isEmpty()) { return 0 }

    var result = 0
    var currentSubstring = GLOBAL_WAYPOINTS_STR.substring(1)

    path.forEach { nextWaypoint ->

        // sanity check: error if nextWaypoint is not a proper value of waypoint
        if (!GLOBAL_WAYPOINTS_STR.contains(nextWaypoint)) {
            error("Given waypoint $nextWaypoint is not in $GLOBAL_WAYPOINTS_STR")
        }

        if (nextWaypoint !in currentSubstring) {
            result += currentSubstring.length
            currentSubstring = GLOBAL_WAYPOINTS_STR
        }

        val substringBefore = currentSubstring.substringBefore(nextWaypoint)
        result += substringBefore.length + 1
        currentSubstring = currentSubstring.substringAfter(nextWaypoint)
    }
    return result
}

fun main(){
    val fileContent = readFileUsingGetResource("/DayTwoInput.txt")
    println(partOneSolution(fileContent))
}