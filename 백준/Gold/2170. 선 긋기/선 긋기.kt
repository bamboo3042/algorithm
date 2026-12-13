import java.io.BufferedReader
import java.io.InputStreamReader

fun main(args: Array<String>) {
    val br = BufferedReader(InputStreamReader(System.`in`))
    val n = br.readLine().toInt()
    val array = Array(n) { br.readLine().split(" ").map { it.toInt() }.toIntArray() }
        .sortedBy { it[0] }

    var answer = 0
    val temp = intArrayOf(Int.MIN_VALUE, Int.MIN_VALUE)

    array.forEach { (x, y) ->
        if (y <= temp[1]) return@forEach

        if (x <= temp[1]) temp[1] = y
        else {
            answer += temp[1] - temp[0]
            temp[0] = x
            temp[1] = y
        }
    }

    answer += temp[1] - temp[0]

    println(answer)
}