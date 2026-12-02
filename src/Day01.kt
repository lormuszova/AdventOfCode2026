fun main() {
    fun part1(input: List<String>): Int {
        return Day01.part01(input)
    }

    fun part2(input: List<String>): Int {
        return Day01.part02(input)
    }

    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}

object Day01 {
    fun part01(input: List<String>): Int {
        val groupId = input.groupingBy { it }.eachCount().toList().sortedBy { (_, value) -> value }
        val size = groupId.size
        return groupId[size - 1].first.toInt() * groupId[size - 2].first.toInt() * groupId[size - 3].first.toInt()
    }

    fun part02(input: List<String>): Int {
        val groupId = input.groupingBy { it }.eachCount().toList().sortedBy { (_, value) -> value }
        return groupId[0].first.toInt() * groupId[1].first.toInt() * groupId[2].first.toInt()
    }
}
