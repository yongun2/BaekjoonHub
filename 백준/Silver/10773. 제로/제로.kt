import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))
    val k = br.readLine().toInt()

    val stack = ArrayDeque<Int>()
    repeat(k) {
        val num = br.readLine().toInt()
        if (num == 0) stack.removeFirst()
        else stack.addFirst(num)
    }
    print(stack.sum())
}
