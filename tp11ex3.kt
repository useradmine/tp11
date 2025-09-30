package tp11

fun main() {
    val list  = listOf<Int>(10, 20, 30, 40, 50, 60)

    val sum = fun(list : List<Int>): Int{
        var total=0
        for (i in list){
            total+=i
        }
        return total
    }
   val result = sum(list)
    println(result)


}
