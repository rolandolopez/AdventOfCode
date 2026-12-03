package advent2026

import com.twelfthnightdj.advent2021.AocDays

class Y26D02 : AocDays() {
    override var dayId = 2
    override fun partA(): String {
        // roygbv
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

        val all = mutableMapOf<Char, MutableMap<Char, Int>>()

        all['r'] = fromR
        all['o'] = fromO
        all['y'] = fromY
        all['g'] = fromG
        all['b'] = fromB
        all['v'] = fromV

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
}