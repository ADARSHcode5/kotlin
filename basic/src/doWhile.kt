import java.util.Scanner

fun main(args: Array<String>) {
    val reader = Scanner(System.`in`)
    print("Enter any number: ")
    var number = reader.nextInt()
    var factorial = 1
    do {
        factorial *= number
        number--
    }while(number > 0)
    println("Factorial  is $factorial")
}