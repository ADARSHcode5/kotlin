fun main() {
    val a = 10
    val b = 3

    // 1. Arithmetic Operators
    println("Arithmetic Operators:")
    println("a + b = ${a + b}")
    println("a - b = ${a - b}")
    println("a * b = ${a * b}")
    println("a / b = ${a / b}")
    println("a % b = ${a % b}")

    // 2. Relational Operators
    println("\nRelational Operators:")
    println("a > b = ${a > b}")
    println("a < b = ${a < b}")
    println("a >= b = ${a >= b}")
    println("a <= b = ${a <= b}")
    println("a == b = ${a == b}")
    println("a != b = ${a != b}")

    // 3. Logical Operators
    val x = true
    val y = false
    println("\nLogical Operators:")
    println("x && y = ${x && y}")
    println("x || y = ${x || y}")
    println("!x = ${!x}")

    // 4. Assignment Operators
    var num = 5
    println("\nAssignment Operators:")
    num += 3
    println("num += 3 → $num")
    num -= 2
    println("num -= 2 → $num")
    num *= 4
    println("num *= 4 → $num")
    num /= 2
    println("num /= 2 → $num")
    num %= 3
    println("num %= 3 → $num")

    // 5. Unary Operators
    var p = 7
    println("\nUnary Operators:")
    println("++p = ${++p}") // pre-increment
    println("--p = ${--p}") // pre-decrement
    println("+p = ${+p}")   // unary plus
    println("-p = ${-p}")   // unary minus

    // 6. Bitwise Operators
    val m = 5  // 0101
    val n = 3  // 0011
    println("\nBitwise Operators:")
    println("m and n = ${m and n}")   // AND
    println("m or n = ${m or n}")     // OR
    println("m xor n = ${m xor n}")   // XOR
    println("m shl 1 = ${m shl 1}")   // shift left
    println("m shr 1 = ${m shr 1}")   // shift right

    // 7. Conditional (Ternary-like) Operator
    val max = if (a > b) a else b
    println("\nConditional Operator:")
    println("Max of a and b = $max")
}
