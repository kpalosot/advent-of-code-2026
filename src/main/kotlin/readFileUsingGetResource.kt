package org.example

fun readFileUsingGetResource(filename: String): String {
    return object {}.javaClass.getResource(filename)?.readText(Charsets.UTF_8) ?: error("Resource not found: $filename")
}