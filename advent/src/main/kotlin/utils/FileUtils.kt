package utils

import java.io.File

const val INPUT_URL_BEGINNING = "src/main/resources/"
const val INPUT_URL_END = "/input.txt"
const val EXAMPLE1_URL_END = "/example1.txt"
const val EXAMPLE2_URL_END = "/example2.txt"

private val workingDir = File(System.getProperty("user.dir"))

/**
 * The `advent` module folder (the one with `pom.xml`). Relative paths resolve against the working directory,
 * which is `advent/` when run from IntelliJ or Maven and the repo root otherwise, so look in both.
 */
val MODULE_DIR: File =
    listOf(workingDir, File(workingDir, "advent")).firstOrNull { File(it, "pom.xml").isFile } ?: workingDir

/** Resolves [path], relative to the `advent` module folder, wherever the program is run from. */
fun moduleFile(path: String) = File(MODULE_DIR, path)

fun printFileLineByLine(fileName: String) = moduleFile(fileName).forEachLine { println(it) }

fun getFileFromFileName(fileName: String) = moduleFile(fileName)

fun getInputFileFromDayNumber(day: String, year: String) =
    getFileFromFileName("$INPUT_URL_BEGINNING$year/$day$INPUT_URL_END")

fun getExample1FileFromDayNumber(day: String, year: String) =
    getFileFromFileName("$INPUT_URL_BEGINNING$year/$day$EXAMPLE1_URL_END")

fun getExample2FileFromDayNumber(day: String, year: String) =
    getFileFromFileName("$INPUT_URL_BEGINNING$year/$day$EXAMPLE2_URL_END")
