import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))
    val n = br.readLine().toInt()

    val left = ArrayDeque<Char>()
    val right = ArrayDeque<Char>()

    val sb = StringBuilder()
    repeat(n) {
        val string = br.readLine()
        for (ch in string) {
            when (ch) {
                '<' -> {
                   if (left.isNotEmpty()) right.addFirst(left.removeLast())
                }
                '>' -> {
                    if (right.isNotEmpty()) left.addLast(right.removeFirst())
                }
                '-' -> {
                    if (left.isNotEmpty()) left.removeLast()
                }
                else -> {
                    left.addLast(ch)
                }
            }
        }
        sb.append(left.joinToString("") + right.joinToString(""))
            .append("\n")
        left.clear()
        right.clear()
    }
    print(sb)
}