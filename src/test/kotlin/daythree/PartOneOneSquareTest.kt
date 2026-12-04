package daythree

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import org.example.daythree.partOneSolution
import org.example.readFileAsLinesUsingGetResourceAsStream


class PartOneOneSquareTest : StringSpec({
    """Should return 1 with `daythree/onesquare/One.txt` input"""{
        val input = readFileAsLinesUsingGetResourceAsStream("/daythree/onesquare/One.txt")
        val result = partOneSolution(input)
        result shouldBe 1
    }

    """Should return 1 with `daythree/onesquare/Two.txt` input"""{
        val input = readFileAsLinesUsingGetResourceAsStream("/daythree/onesquare/Two.txt")
        val result = partOneSolution(input)
        result shouldBe 1
    }

    """Should return 1 with `daythree/onesquare/Three.txt` input"""{
        val input = readFileAsLinesUsingGetResourceAsStream("/daythree/onesquare/Three.txt")
        val result = partOneSolution(input)
        result shouldBe 1
    }

    """Should return 1 with `daythree/onesquare/Four.txt` input"""{
        val input = readFileAsLinesUsingGetResourceAsStream("/daythree/onesquare/Four.txt")
        val result = partOneSolution(input)
        result shouldBe 1
    }
})