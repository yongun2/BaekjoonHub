
import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.StringTokenizer

fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))
    val sb = StringBuilder()

    val n = br.readLine().toInt()
    val st = StringTokenizer(br.readLine())

    val towers = IntArray(n) { st.nextToken().toInt() }
    val stack = ArrayDeque<Int>()

    for (idx in towers.indices) {

        // 나보다 작은 애들은 신호 못받음
        while (stack.isNotEmpty() && towers[stack.last()] < towers[idx]) {
            stack.removeLast()
        }

        // 남은 top이 내 신호를 받는 애들
        val receiver = stack.lastOrNull()?.let { it + 1 } ?: 0
        sb.append(receiver).append(' ')

        // 남은 애들이 우측 애들 대상으로 수신하는 애들
        stack.addLast(idx)
    }

    print(sb)
}
