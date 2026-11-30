package scala.basics.values_variables_and_types

object TypeConversionAndCasting extends App {

  // Widening numeric conversion
  // Converting a smaller numeric type to a wider numeric type.
  val number = 100
  val largeNumber: Long = number
  val doubleNumber: Double = number

  println(number)
  println(largeNumber)
  println(doubleNumber)

  // Narrowing numeric conversion
  // Converting a wider numeric type to a smaller one.
  val price: Double = 99.99
  val roundedDown = price.toInt
  println(roundedDown)

  // String to number conversion
  val input: String = "100"
  val num: Int = input.toInt
  println(num + 20)

//  val name: String = "scala"
//  val finalName: Int = name.toInt // It Throws the NumberFormatException
//  println(finalName + 10)

//  Memory and internal working
  


}
