package tp11

fun main() {
    val numbers = listOf<Int>(1,2,3,4,20)

    println("Liste initiale: $numbers")

    val pairs =   numbers .filter { it % 2 == 0   }
    println("Nombres pairs: $pairs")
    val impairs =   numbers .filter { it % 2 != 0   }
    println("Nombres impairs: $impairs")
    val comp =   numbers .filter { it >10 }
    println("Nombres comp: $comp")

}