package scala.basics.values_variables_and_types

object SimpleTest extends App {
  val maxInt = Int.MaxValue
  println(maxInt)
  println(maxInt + 1)

//  How to prevent overflow
  val maxInt1 = Int.MaxValue.toLong
  println(maxInt1 + 1L)

}
