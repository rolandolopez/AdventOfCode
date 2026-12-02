package advent2026

import com.twelfthnightdj.advent2021.AocDays
import kotlin.reflect.typeOf

class Y26D01 : AocDays() {
    override var dayId = 1

    override fun partA(): String {
        val uniqueByFreq = input
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .map { it.key }
            .map { it }
            .take(3)
            .map { it.toInt() }


        println("hello")
        val top = uniqueByFreq[0]
        println("top: $top")
        val product = uniqueByFreq[0] * uniqueByFreq[1] * uniqueByFreq[2]
        return product.toString()


    }

    override fun partB(): String {
        val uniqueByFreq = input
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedBy { it.value }
            .map { it.key }
            .map { it }
            .take(3)
            .map { it.toInt() }

        val product = uniqueByFreq[0] * uniqueByFreq[1] * uniqueByFreq[2]
        return product.toString()

    }
}