package scala.basics.expressions

object IfElseExpressions extends App {
//  Scala 3 syntax
  /*
      if condition then
        expression1
      else
        expression2
  */

//  Example
  val age = 27
  val result = if age >= 18 then "Eligible" else "Not Eligible"
  println("Result: " + result)

//  If without else
  val age1 = 20
  if age1 >= 18 then println("Adult")

  //  Type inference in conditional expressions
  val result1: String = if true then "Success" else "Failure"
  println(s"Result 1: $result1")

}
