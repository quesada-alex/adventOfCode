package utils

import java.io.File
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

const val AOC_BASE_URL = "https://adventofcode.com"
const val AOC_SESSION_ENV_VAR = "AOC_SESSION"
const val AOC_SESSION_FILE = "aoc-session.txt"
const val DEFAULT_YEAR = 2026

private val httpClient: HttpClient = HttpClient.newHttpClient()

/**
 * Downloads the puzzle input for [day] of [year] from adventofcode.com and returns it line by line.
 *
 * Inputs are personal, so the request needs your session cookie (the value of the `session` cookie
 * in your browser while logged in). It is read from the `AOC_SESSION` environment variable if set,
 * otherwise from the git-ignored file `advent/aoc-session.txt`.
 */
fun getInput(day: Int, year: Int = DEFAULT_YEAR): List<String> {
    val session = getSessionCookie()

    val request = HttpRequest.newBuilder(URI.create("$AOC_BASE_URL/$year/day/$day/input"))
        .header("Cookie", "session=$session")
        .header("User-Agent", "advent-of-code-kotlin-input-fetcher")
        .GET()
        .build()

    val response = httpClient.send(request, HttpResponse.BodyHandlers.ofString())
    check(response.statusCode() == 200) {
        "Could not fetch input for $year day $day (HTTP ${response.statusCode()}): ${response.body().trim()}"
    }

    // Same result as File.readLines(): the trailing newline does not produce an extra empty line.
    return response.body().removeSuffix("\n").lines()
}

private fun getSessionCookie(): String =
    System.getenv(AOC_SESSION_ENV_VAR)?.trim()?.takeIf { it.isNotEmpty() }
        ?: moduleFile(AOC_SESSION_FILE).takeIf { it.isFile }?.readText()?.trim()?.takeIf { it.isNotEmpty() }
        ?: error(
            "No Advent of Code session cookie found: set $AOC_SESSION_ENV_VAR or put it in " +
                moduleFile(AOC_SESSION_FILE).absolutePath
        )
