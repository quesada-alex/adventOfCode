package twentySix.day01

import utils.getInput

fun main() {
    println("Part 1: " + countAndMultiplyMostCommonContainerIds(getInput(1).map { it.toInt() }))
    println("Part 2: " + countAndMultiplyLeastCommonContainerIds(getInput(1).map { it.toInt() }))
//    println("Example 1: " + countAndMultiplyMostCommonContainerIds(getExample1FileFromDayNumber(DAY_NUMBER, "2026").readLines()))
}

fun countAndMultiplyMostCommonContainerIds(list: List<Int>) =
    sortContainerIds(list, true).multiplyFirst3Ids()

fun countAndMultiplyLeastCommonContainerIds(list: List<Int>) =
    sortContainerIds(list, false).multiplyFirst3Ids()

private fun sortContainerIds(ids: List<Int>, ascending: Boolean): List<Int> {
    val containerMap = mutableMapOf<Int, Int>()
    ids.forEach {
        if (containerMap.contains(it)) {
            val newAmount = containerMap[it]!!.plus(1)
            containerMap[it] = newAmount
        } else {
            containerMap[it] = 1
        }
    }
    return sortMap(ascending, containerMap)
}

private fun sortMap(ascending: Boolean, idMap: MutableMap<Int, Int>) = if (ascending) {
    idMap.toList()
        .sortedByDescending { (_, value) -> value }
        .toMap()
        .keys
        .toList()
} else {
    idMap.toList()
        .sortedBy { (_, value) -> value }
        .toMap()
        .keys
        .toList()
}

private fun List<Int>.multiplyFirst3Ids() = this[0] * this[1] * this[2]