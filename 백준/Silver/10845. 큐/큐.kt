
import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.StringTokenizer

fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))
    val sb = StringBuilder()

    val n = br.readLine().toInt()
    val queue = ArrayDeque<Int>()

    repeat(n) {
        val st = StringTokenizer(br.readLine())
        val output = when (st.nextToken()) {
            "push" -> {
                queue.addLast(st.nextToken().toInt())
                return@repeat
            }
            "pop" -> queue.removeFirstOrNull() ?: -1
            "size" -> queue.size
            "empty" -> if (queue.isEmpty()) 1 else 0
            "front" -> queue.firstOrNull() ?: -1
            "back" -> queue.lastOrNull() ?: -1
            else -> error("알 수 없는 명령")
        }
        sb.append(output).append('\n')
    }

    print(sb)
}
