package utils

fun List<String>.getSingleString() = this[0]

fun List<String>.getStringMatrix() = this.map { it.toMutableList().map { it.toString() } }

fun List<String>.getIntegerList() = this.map { it.toInt() }