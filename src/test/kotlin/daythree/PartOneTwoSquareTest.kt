package daythree

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import org.example.daythree.partOneSolution
import org.example.readFileAsLinesUsingGetResourceAsStream


class PartOneTwoSquareTest : StringSpec({

    """Should return 2 with `daythree/twosquare/One.txt` input"""{
        val input = readFileAsLinesUsingGetResourceAsStream("/daythree/twosquare/One.txt")
        val result = partOneSolution(input)
        result shouldBe 2
    }

    """Should return 2 with `daythree/twosquare/Two.txt` input"""{
        val input = readFileAsLinesUsingGetResourceAsStream("/daythree/twosquare/Two.txt")
        val result = partOneSolution(input)
        result shouldBe 2
    }

    """Should return 2 with `daythree/twosquare/Three.txt` input"""{
        val input = readFileAsLinesUsingGetResourceAsStream("/daythree/twosquare/Three.txt")
        val result = partOneSolution(input)
        result shouldBe 2
    }

    """Should return 2 with `daythree/twosquare/Four.txt` input"""{
        val input = readFileAsLinesUsingGetResourceAsStream("/daythree/twosquare/Four.txt")
        val result = partOneSolution(input)
        result shouldBe 2
    }

})