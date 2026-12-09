
import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.StringTokenizer
import kotlin.collections.ArrayDeque

fun main() {

    val br = BufferedReader(InputStreamReader(System.`in`))

    val n = br.readLine().toInt()
    val deque = ArrayDeque<Int>()
    val sb = StringBuilder()
    repeat(n) {
        val st = StringTokenizer(br.readLine())
        val out: Int? = when (st.nextToken()) {
            "push_front" -> { deque.addFirst(st.nextToken().toInt()); null }
            "push_back"  -> { deque.addLast(st.nextToken().toInt()); null }
            "pop_front"  -> deque.removeFirstOrNull() ?: -1
            "pop_back"   -> deque.removeLastOrNull() ?: -1
            "size"       -> deque.size
            "empty"      -> if (deque.isEmpty()) 1 else 0
            "front"      -> deque.firstOrNull() ?: -1
            "back"       -> deque.lastOrNull() ?: -1
            else         -> null
        }
        if (out != null) sb.append(out).append('\n')
    }
    println(sb)

}
