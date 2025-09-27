fun main(){
    println("Введите число N:")
    val N = readLine()?.toIntOrNull() ?: return
    val amicablePairs = findAmicablePairs(N)
    if (amicablePairs.isEmpty()) {
        println("Пары дружественных чисел не найдены для N = $N")
    } else {
        println("Пары дружественных чисел не больше $N:")
        for ((a, b) in amicablePairs) {
            println("($a, $b)")
        }
    }
}
fun findAmicablePairs(N: Int): List<Pair<Int, Int>> {
    val pairs = mutableListOf<Pair<Int, Int>>()
    for (a in 2..N) {
        val b = sumDivisors(a)
        if (b > a && b <= N && sumDivisors(b) == a) {
            pairs.add(Pair(a, b))
        }
    }
    return pairs
}
fun sumDivisors(n: Int): Int {
    if (n == 1) return 0
    var sum = 1
    var i = 2
    while (i * i <= n) {
        if (n % i == 0) {
            sum += i
            if (i != n / i) {
                sum += n / i
            }
        }
        i++
    }
    return sum
}
