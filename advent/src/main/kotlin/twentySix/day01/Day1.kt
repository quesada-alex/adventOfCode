package twentySix.day01

import utils.getInput

fun main() {
    println("Part 1: " + countAndMultiplyMostCommonContainerIds(getInput(1).map { it.toInt() }))
    println("Part 2: " + countAndMultiplyLeastCommonContainerIds(getInput(1).map { it.toInt() }))
//    println("Example 1: " + countAndMultiplyMostCommonContainerIds(getExample1FileFromDayNumber(DAY_NUMBER, "2026").readLines()))
}

fun countAndMultiplyMostCommonContainerIds(list: List<Int>) =
    sortContainerIds(list).take(3).multiplyFirst3Ids()

fun countAndMultiplyLeastCommonContainerIds(list: List<Int>) =
    sortContainerIds(list).takeLast(3).multiplyFirst3Ids()

private fun sortContainerIds(ids: List<Int>): List<Int> {
    val containerMap = mutableMapOf<Int, Int>()
    ids.forEach {
        if (containerMap.contains(it)) {
            val newAmount = containerMap[it]!!.plus(1)
            containerMap[it] = newAmount
        } else {
            containerMap[it] = 1
        }
    }
    return sortMap(containerMap)
}

private fun sortMap(idMap: MutableMap<Int, Int>) =
    idMap.toList()
        .sortedByDescending { (_, value) -> value }
        .toMap()
        .keys
        .toList()


private fun List<Int>.multiplyFirst3Ids() = this[0] * this[1] * this[2]