package daytwo

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import org.example.daytwo.partTwoSolution


class PartTwoSampleTest : StringSpec({
    """Should return 33 for `vrvbvg` input"""{
        val result = partTwoSolution("vrvbvg")
        result shouldBe 33
    }

    """Should return 55 for `groovyyoyo` input"""{
        val result = partTwoSolution("groovyyoyo")
        result shouldBe 55
    }

    """Should return 103 for `roygbvroygbvroygbv` input"""{
        val result = partTwoSolution("roygbvroygbvroygbv")
        result shouldBe 103
    }
})