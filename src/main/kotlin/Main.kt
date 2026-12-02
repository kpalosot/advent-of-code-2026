package org.example

fun main() {
    val fileContent = readFileUsingGetResource("/DayOneInput.txt")
    val ints = fileContent.split("\n").mapNotNull(String::toIntOrNull)
    val groupedInts = ints.groupingBy { it }.eachCount()
    val maxProduct = productByExtractor(
        groupedInts.toMutableMap(),
        selector = { it.value },
        aggregator = { selector -> maxByOrNull(selector) }
    )

    val minProduct = productByExtractor(
        groupedInts.toMutableMap(),
        selector = { it.value },
        aggregator = { selector -> minByOrNull(selector) }
    )
    println("maxProduct: $maxProduct")
    println("minProduct: $minProduct")
}

fun readFileUsingGetResource(filename: String): String {
    return object {}.javaClass.getResource(filename).readText(Charsets.UTF_8)
}

fun productByExtractor(
    groupedInts: MutableMap<Int, Int>,
    selector: (Map.Entry<Int, Int>) -> Int,
    aggregator: Iterable<Map.Entry<Int, Int>>.(
            (Map.Entry<Int, Int>) -> Int
    ) -> Map.Entry<Int, Int>?
): Int? {
    val firstEntry = groupedInts.entries.aggregator(selector)
    firstEntry?.let { groupedInts.remove(it.key) }
    val secondEntry = groupedInts.entries.aggregator(selector)
    secondEntry?.let { groupedInts.remove(it.key) }
    val thirdEntry = groupedInts.entries.aggregator(selector)
    thirdEntry?.let { groupedInts.remove(it.key) }
    val firstKey = firstEntry?.key
    val secondKey = secondEntry?.key
    val thirdKey = thirdEntry?.key
    return if (firstKey != null && secondKey != null && thirdKey != null) { firstKey * secondKey * thirdKey } else { null }
}