package daytwo

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import org.example.daytwo.partOneSolution


class PartOneSampleTest : StringSpec( {

    """Should return 16 on `obbvb`""" {
        val result = partOneSolution("obbvb")
        result shouldBe 16
    }

    """Should return 11 on `roygbv` input""" {
        val result = partOneSolution("roygbv")
        result shouldBe 11
    }

    """Should return 30 on `vbgyor` input""" {
        val result = partOneSolution("vbgyor")
        result shouldBe 30
    }

    """Should return 35 on `vvvvvv` input""" {
        val result = partOneSolution("vvvvvv")
        result shouldBe 35
    }
})