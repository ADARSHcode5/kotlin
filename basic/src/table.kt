import java.util.Scanner
fun main(args: Array<String>) {
    val reader = Scanner(System.`in`)
    print("Enter any number: ")
    var num = reader.nextInt()
    var i = 1
    do {
        println("$num * $i = "+ num * i)
        i++
    }while(i <= 10)
}