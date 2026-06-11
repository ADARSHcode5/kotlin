fun Fact(num: Int): Long {
    return if (num == 0 || num == 1) 1   // base case
    else num * Fact(num - 1)             // recursive call
}

// main method
fun main() {
    println("Factorial of 5 is: " + Fact(5))
}
