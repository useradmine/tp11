package tp11

class NegativeNumberException(message : String): Exception(message)
fun convertToInt(str : String): Int{
    return try {
        val nombre = str.toInt()
        if(nombre < 0){
            throw NegativeNumberException("Erreur : nombre negatif")
        }
        nombre
    }catch (e: NumberFormatException){
        println("Erreur : la chaine n'est pas un entier")
        return 0
    }catch (e: NegativeNumberException){
        println(e.message)
        return 0
    }
}

fun main(){
    println(convertToInt("24"))
    println(convertToInt("-54"))
    println(convertToInt("abc"))
}