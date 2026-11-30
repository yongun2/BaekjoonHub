import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))

    val left = ArrayDeque<Char>()
    val right = ArrayDeque<Char>()

    val initial = br.readLine()
    initial.forEach(left::addLast)


    val n = br.readLine().toInt()
    repeat(n) {
        val line = br.readLine()
        when (line[0]) {
            'P' -> left.addLast(line[2])
            'L' -> if (left.isNotEmpty()) right.addFirst(left.removeLast())
            'D' -> if (right.isNotEmpty()) left.addLast(right.removeFirst())
            'B' -> if (left.isNotEmpty()) left.removeLast()
        }
    }
    print(left.joinToString("") + right.joinToString(""))
}
