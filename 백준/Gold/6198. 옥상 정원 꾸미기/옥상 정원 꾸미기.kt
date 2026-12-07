import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))
    val sb = StringBuilder()

    val n = br.readLine().toInt()
    val buildings = IntArray(n) { br.readLine().toInt()}

    val stack = ArrayDeque<Int>()
    var result:Long = 0
    for (idx in buildings.indices) {

        while (stack.isNotEmpty() && buildings[stack.last()] <= buildings[idx]) {
            stack.removeLast()
        }

        result += stack.size

        stack.addLast(idx)
    }

    print(result)
}