package tp11

fun main() {
    val num: (Int) -> Boolean = { it % 2 == 0 }

    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8)

    numbers.forEach {
        if (num(it)) {
            println("$it est pair")
        } else {
            println("$it est impair")
        }
    }
}
