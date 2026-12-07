package advent2026

import com.twelfthnightdj.advent2021.AocDays

class Y26D03 : AocDays() {
    override var dayId = 3

    private val grid = mutableMapOf<String ,Char>()
    private var xMax = 0
    private var yMax = 0

    override fun setup() {
        xMax = input[0].length
        yMax = input.size
        input.forEachIndexed { y, line ->
            line.forEachIndexed { x, c ->
                grid.putIfAbsent("$x#$y", c)
            }
        }
        super.setup()
    }

    override fun partA(): String {
        var total = 0
        for (y in 0 until yMax - 1) {
            for (xLeft in 0 until xMax - 1) {
                if (grid["$xLeft#$y"] == '#') {
                    for (xRight in xLeft + 1 until xMax) {
                        if (grid["$xRight#$y"] == '#') {
                            val length = xRight - xLeft
                            if (y + length < yMax) {
                                if ((grid["$xLeft#${(y + length)}"] == '#') && (grid["$xRight#${(y + length)}"] == '#')) {
                                    total++
                                }
                            }
                        }
                    }
                }
            }
        }
        return total.toString()
    }
}