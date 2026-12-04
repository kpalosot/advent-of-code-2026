package org.example

fun readFileAsLinesUsingGetResourceAsStream(fileName: String) =
    object {}.javaClass.getResourceAsStream(fileName)?.bufferedReader()?.readLines()
        ?: error("Resource not found: $fileName")
