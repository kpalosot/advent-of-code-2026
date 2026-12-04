package daythree

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import org.example.daythree.partOneSolution
import org.example.readFileAsLinesUsingGetResourceAsStream


class PartOneFiveSquareTest : StringSpec( {

    """Should return 5 with `daythree/fivesquare/One.txt` input"""{
        val input = readFileAsLinesUsingGetResourceAsStream("/daythree/fivesquare/One.txt")
        val result = partOneSolution(input)
        result shouldBe 5
    }

})