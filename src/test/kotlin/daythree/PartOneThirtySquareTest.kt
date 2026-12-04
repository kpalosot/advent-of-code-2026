package daythree

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import org.example.daythree.partOneSolution
import org.example.readFileAsLinesUsingGetResourceAsStream


class PartOneThirtySquareTest : StringSpec( {

    """Should return 30 with `daythree/thirtysquare/One.txt` input"""{
        val input = readFileAsLinesUsingGetResourceAsStream("/daythree/thirtysquare/One.txt")
        val result = partOneSolution(input)
        result shouldBe 30
    }

})