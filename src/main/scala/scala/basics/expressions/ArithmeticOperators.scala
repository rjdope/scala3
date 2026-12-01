package scala.basics.expressions

object ArithmeticOperators extends App {

  /* Types of arithmetic operators
  * Operator        Meaning
  *    +               Addition
  *    -               Subtraction
  *    *               Multiplication
  *    /               Division
  *    %               Remainder
  *    - (unary)       Negation     -10
  *    + (unary)       Unary plus   +10
  * */

  val a = 10
  val b = 5

  val add = a + b
  val sub = a - b
  val mul = a * b
  val div = a / b
  val rem = a % b

  println("Addition: " + add)
  println("Subtraction: " + sub)
  println("Multiplication: " + mul)
  println("Division: " + div)
  println("Remainder: " + rem)

//  Integer division vs decimal division
  val result1 = 10 / 3
  val result2 = 10.0 / 3
  val result3 = 10 / 3.0
  val result4 = 10.toDouble / 3

  println(result1)
  println(result2)
  println(result3)
  println(result4)

//  Common mistake
  val result: Double = 10 / 3
  //Not 3.3333333333333335.
  //The integer division happens first. The result is converted to Double afterward.

  //  Correct: val result: Double = 10.0 / 3

//  Remainder operator
  val results = 17 % 5
  println(results)

//  Pagination:
  val totalRecords = 105
  val pageSize = 10
  val fullPages = totalRecords / pageSize
  val remainingRecords = totalRecords % pageSize
  val totalPages = fullPages + (if remainingRecords > 0 then 1 else 0)
  println(totalPages)

//  Division by zero
  val divisor = 0
  val divisorResult = 10 / divisor  // Throws an ArithmeticException at runtime.

//  However
  println(10.0 / 0.0)   // Infinity
  println(0.0 / 0.0)    // NaN

//  Financial calculations
  val price = BigDecimal("499.99")
  val quantity = 3

  val total = price * quantity
  println(s"Total: $total")
}
