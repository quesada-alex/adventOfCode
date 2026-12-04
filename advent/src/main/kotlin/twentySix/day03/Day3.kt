package twentySix.day03

import utils.getExample1FileFromDayNumber
import utils.getInput
import utils.getStringMatrix

val input = getInput(3, 2026).getStringMatrix()

fun main() {
//    println("Example 1: " + timesFourTreesAlign(
//        getExample1FileFromDayNumber("03", "2026").readLines().getStringMatrix()))
//        println("Example 2: " + timesFourTreesAlign(
//        getExample1FileFromDayNumber("03", "2026").readLines().getStringMatrix(), true))
//        println("Part 1: " + timesFourTreesAlign())
        println("Part 2: " + timesFourTreesAlign(anyRotation = true))
}

fun timesFourTreesAlign(inputForest: List<List<String>> = input, anyRotation: Boolean = false) =
    Forest(inputForest).calculateArtificialTreeSquares(anyRotation)


class Forest(val forest: List<List<String>>) {

    fun calculateArtificialTreeSquares(anyRotation: Boolean): Int {
        var totalSquares = 0
        for ((row, valueRow) in forest.withIndex()) {
            for ((column, valueColumn) in valueRow.withIndex()) {
                if (valueColumn == "#") {
                    totalSquares += if (anyRotation) {
                        countAfforestationAnyRotation(row, column)
                    } else {
                        countAfforestation(row, column)
                    }
                }
            }
        }
        return totalSquares
    }

    private fun countAfforestation(row: Int, column: Int): Int {
        var totalSquares = 0
        val maximumSquare = this.getMaximumTreeSquareSize(row, column)
        for (size in 1..<maximumSquare) {
            if (isTreeSquare(row, column, size)) totalSquares++
        }
        return totalSquares
    }

    fun getMaximumTreeSquareSize(row: Int, column: Int) =
        (this.horizontalSize() - row).coerceAtMost((this.verticalSize() - column))

    private fun countAfforestationAnyRotation(row: Int, column: Int): Int {
        var totalSquares = 0
        val maximumSquareSize = forest.size - row
        for (size in 1..<maximumSquareSize) {
            totalSquares += totalTreeSquaresAnyRotation(row, column, size)
        }
        return totalSquares
    }

    private fun isTreeSquare(row: Int, column: Int, size: Int): Boolean {
        val topRight = treeAt(row, column + size)
        val bottomLeft = treeAt(row + size, column)
        val bottomRight = treeAt(row + size, column + size)
        return topRight.isTree() && bottomLeft.isTree() && bottomRight.isTree()
    }

    private fun totalTreeSquaresAnyRotation(row: Int, column: Int, size: Int): Int {
        var totalSquares = 0
        var x = size
        var y = 0
        while (x > 0) {
            try {
                val topRight = treeAt(row + y, column + x)
                val bottomLeft = treeAt(row + x, column - y)
                val bottomRight = treeAt(row + size, column + x - y)
                if (topRight.isTree() && bottomLeft.isTree() && bottomRight.isTree()) {
                    totalSquares++
                    println("tree found at ($row,$column) with size $size and rotation ($x,$y)")
                }
            } catch (_: IndexOutOfBoundsException) { }
            finally {
                y++
                x--
            }
        }
        return totalSquares
    }

    private fun String.isTree() = this == "#"

    private fun horizontalSize() = forest[0].size

    private fun verticalSize() = forest.size

    private fun treeAt(row: Int, column: Int) = forest[row][column]
}