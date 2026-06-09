fun main(args: Array<String>) {

    var num: Any = 75

    when(num){

        is Int -> println("It is an Integer")
        is String -> println("It is a String")
        is Double -> println("It is a Double")
    }
}