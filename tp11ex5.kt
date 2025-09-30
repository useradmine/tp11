package tp11

fun divide(dividende : Int, diviseur : Int) : Int?{
    return try {
        dividende / diviseur
    }catch (e: ArithmeticException){
        println("Erreur : Division sur zéro impossible")
        null
    }
}

fun main(){
    val resultat1 = divide(10,2)
    println("Le resultat de 10 / 2 = $resultat1")

    val resultat2 = divide(20, 0)
    println("Le resultat de 20 / 0 = $resultat2")
}