package scala.basics.functions

object Recursion extends App {
  /*
  *   Recursion occurs when a method calls itself, directly or indirectly, to solve a problem.
      -> A recursive method normally needs a stopping condition, known as the base case.
  * */

  def factorial(n: Int): BigInt =
    require(n >= 0, "Number must be non-negative")
    if n == 0 then
      BigInt(1)
    else
      BigInt(n) * factorial(n - 1)

  // calling a method
  println(factorial(5))

}
