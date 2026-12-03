package advent2026

import com.twelfthnightdj.advent2021.AocDays
import kotlin.collections.groupingBy

class Y26D02 : AocDays() {
    override var dayId = 2
    val all = mutableMapOf<Char, MutableMap<Char, Int>>()

    override fun setup() {
        val fromR: MutableMap<Char, Int> = mutableMapOf()
        fromR['r'] = 6
        fromR['o'] = 1
        fromR['y'] = 2
        fromR['g'] = 3
        fromR['b'] = 4
        fromR['v'] = 5
        val fromO: MutableMap<Char, Int> = mutableMapOf()
        fromO['r'] = 5
        fromO['o'] = 6
        fromO['y'] = 1
        fromO['g'] = 2
        fromO['b'] = 3
        fromO['v'] = 4
        val fromY: MutableMap<Char, Int> = mutableMapOf()
        fromY['r'] = 4
        fromY['o'] = 5
        fromY['y'] = 6
        fromY['g'] = 1
        fromY['b'] = 2
        fromY['v'] = 3
        val fromG: MutableMap<Char, Int> = mutableMapOf()
        fromG['r'] = 3
        fromG['o'] = 4
        fromG['y'] = 5
        fromG['g'] = 6
        fromG['b'] = 1
        fromG['v'] = 2
        val fromB: MutableMap<Char, Int> = mutableMapOf()
        fromB['r'] = 2
        fromB['o'] = 3
        fromB['y'] = 4
        fromB['g'] = 5
        fromB['b'] = 6
        fromB['v'] = 1
        val fromV: MutableMap<Char, Int> = mutableMapOf()
        fromV['r'] = 1
        fromV['o'] = 2
        fromV['y'] = 3
        fromV['g'] = 4
        fromV['b'] = 5
        fromV['v'] = 6

        all['r'] = fromR
        all['o'] = fromO
        all['y'] = fromY
        all['g'] = fromG
        all['b'] = fromB
        all['v'] = fromV

    }

    override fun partA(): String {
        // roygbv

        var total = 0
        inputAsString.forEachIndexed { index, ch -> 
            if (index == 0) {
                total += all['r']?.get(ch)!!
            } else {
                total += all[inputAsString[index - 1]]?.get(ch)!!
            }
        }
        return total.toString()
    }

    override fun partB(): String {
        // roygbv
        var total = 0
        val counts = inputAsString.toCharArray().map { it.toString() }
            .groupingBy { it }
            .eachCount()
        var current = 'r'
        val rs = counts.getOrDefault("r", 0)
        total += rs * 6
        val vs = counts.getOrDefault("v", 0)
        if (vs > 0) {
            total += all[current]?.get('v')!!
            total += (vs - 1) * 6
            current = 'v'
        }
        val bs = counts.getOrDefault("b", 0)
        if (bs > 0) {
            total += all[current]?.get('b')!!
            total += (bs - 1) * 6
            current = 'b'
        }
        val gs = counts.getOrDefault("g", 0)
        if (gs > 0) {
            total += all[current]?.get('g')!!
            total += (gs - 1) * 6
            current = 'g'
        }
        val ys = counts.getOrDefault("y", 0)
        if (ys > 0) {
            total += all[current]?.get('y')!!
            total += (ys - 1) * 6
            current = 'y'
        }
        val os = counts.getOrDefault("o", 0)
        if (os > 0) {
            total += all[current]?.get('o')!!
            total += (os - 1) * 6
            current = 'o'
        }


        return total.toString()
    }

    override fun reset() {
        super.reset()
    }
}