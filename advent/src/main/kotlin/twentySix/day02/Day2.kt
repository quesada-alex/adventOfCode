package twentySix.day02

import utils.getInput

val input = getInput(2, 2026)[0]
val waypointsOrder = mutableListOf("r", "v", "b", "g", "y", "o")

fun main() {
    println("Example1: " + getTotalDistance("obbvb"))
    println("Part1: " + getTotalDistance())
    println("Example2: ${getTotalDistanceRearranged("roygbvroygbvroygbv")}")
    println("Part2: ${getTotalDistanceRearranged()}")
}

fun getTotalDistance(inputProgram: String = input): Int {
    val program = inputProgram.toMutableList()
    var totalDistance = 0
    var currentColor = 'r'
    program.forEach {
        totalDistance += distanceToNextWaypoint(currentColor.toString(), it.toString())
        currentColor = it
    }
    return totalDistance
}

fun distanceToNextWaypoint(currentColor: String, goalColor: String): Int {
    if(currentColor == goalColor)
        return 6
    val waypoints = mutableListOf("r", "o", "y", "g", "b", "v", "r", "o", "y", "g", "b")
    val startingIndex = waypoints.indexOf(currentColor) + 1
    val trimmedWaypoints = waypoints.subList(startingIndex, waypoints.size)
    val goalIndex = trimmedWaypoints.indexOf(goalColor) + 1
    return goalIndex
}

fun getTotalDistanceRearranged(inputProgram: String = input): Int {
    val program = inputProgram.toMutableList().map { it.toString() }
    var totalDistance = 0
    val waypointsOrder = mutableListOf("r", "v", "b", "g", "y", "o")
    var currentColor = waypointsOrder[0]
    while (waypointsOrder.isNotEmpty()){
        val nextColor = waypointsOrder.removeFirst()
        val nextColorAmount = program.count {it == nextColor}
        if (nextColorAmount > 0) {
            totalDistance += distanceToNextWaypoint(currentColor, nextColor)
            totalDistance += (nextColorAmount - 1) * 6
            currentColor = nextColor
        }
    }
    return totalDistance
}
