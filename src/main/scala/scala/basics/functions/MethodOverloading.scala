package scala.basics.functions

object MethodOverloading extends App {
//  Allows multiple methods to have the same name but different parameter
//  Example
  def add(a: Int, b: Int): Int =
    a + b
  def add(a: Int, b: Int, c: Int): Int =
    a + b + c
  def add(a: Double, b: Double): Double =
    a + b

  // calling methods
  println(add(10, 20))
  println(add(10, 20, 30))
  println(add(10.34, 29.44))
  println("-" * 40)

  /*
  *
  * The compiler considers available overloads, argument types,
  * expected types and applicability rules to select the appropriate method.
  * -> This is commonly called compile-time polymorphism.
  *
  * */
}
