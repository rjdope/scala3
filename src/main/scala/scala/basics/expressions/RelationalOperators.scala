package scala.basics.expressions

object RelationalOperators extends App {
//  Relational operators compare two values and produce a Boolean result.

  /*  Types
  * Operator              Meaning
  *   ==                    Equal to
  *   !=                    Not Equal to
  *   >                     Greater than
  *   <                     Less than
  *   >=                    Greater than or equal to
  *   <=                    Less than or equal to
  * */

//  Example
  val age = 27
  val isAdult = age >= 18
  val isChild = age < 14
  val isTwenty = age == 20

  println("Age: " + age)
  println("isAdult: " + isAdult)
  println("isChild: " + isChild)
  println("isTwenty: " + isTwenty)

//  Difference between = and ==
  var myAge = 20      // = assigns a value
  myAge = 25

  val result = age == 25    // == compares values

//  Example 2
  val availableStock = 10
  val requestedQuantity = 3
  val isStockAvailable = availableStock >= requestedQuantity
  println(isStockAvailable)       // Output: True

}
