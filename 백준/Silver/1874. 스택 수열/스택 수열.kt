import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))
    val n = br.readLine().toInt()
    val stack = ArrayDeque<Int>()
    val sb = StringBuilder()
    var next = 1

    repeat(n) {
        val target = br.readLine().toInt()

        while (next <= target) {
            stack.addLast(next++)
            sb.append("+\n")
        }

        if (stack.lastOrNull() != target) {
            println("NO")
            return
        }
        stack.removeLast()
        sb.append("-\n")
    }
    print(sb)
}