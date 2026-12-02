fun main() {
    fun part1(input: List<String>): Int {
        return Day02.part1(input)
    }

    fun part2(input: List<String>): Int {
        return Day02.part2(input)
    }

    val testInput = readInput("Day02_test")
    part2(testInput).println()

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}

object Day02 {
    val waypoints: Map<Char, Int> = mapOf(
        'r' to 0,
        'o' to 1,
        'y' to 2,
        'g' to 3,
        'b' to 4,
        'v' to 5
    )

    fun part1(input: List<String>): Int {
        val robotProgram: CharArray = input[0].map { it }.toCharArray()
        var steps = 0
        var previousPoint = 'r'
        robotProgram.forEach { char ->
            steps += if (waypoints[char]!! - waypoints[previousPoint]!! > 0) {
                waypoints[char]!! - waypoints[previousPoint]!!
            } else {
                6 - waypoints[previousPoint]!! + waypoints[char]!!
            }
            previousPoint = char
        }
        return steps
    }

    fun part2(input: List<String>): Int {
        val instructions: MutableMap<Char, Int> =
            input[0].groupingBy { it }.eachCount().toMutableMap()
        var steps = 0
        var actualPoint: Pair<Char, Int> = 'r' to 6
        while (instructions.isNotEmpty()) {
            if (instructions[actualPoint.first] != null && instructions[actualPoint.first]!! > 0) {
                steps += actualPoint.second + 6 * (instructions[actualPoint.first]!! - 1)
                instructions.remove(actualPoint.first)
            } else {
                var newSteps = 6
                while (instructions[actualPoint.first] == null) {
                    newSteps--
                    var furthestInt = waypoints[actualPoint.first]!! - 1
                    if (furthestInt < 0) furthestInt = 5
                    actualPoint = Pair(waypoints.keys.elementAt(furthestInt), newSteps)

                }
            }
        }
        return steps
    }
}
