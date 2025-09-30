package tp11

fun calcule (x : Int,y:Int, operation:(Int, Int)-> Int): Int {
    return operation(x,y)
}
fun main(){
    val addition = { x: Int, y: Int -> x + y }
    val soustraction ={ x: Int, y: Int -> x - y }
    val multiplication =  { x: Int, y: Int -> x * y }
    println(calcule(10,12,addition))
    println(calcule(10,12,soustraction))
    println(calcule(10,12,multiplication))

}


