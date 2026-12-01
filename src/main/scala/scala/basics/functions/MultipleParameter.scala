package scala.basics.functions

object MultipleParameter extends App {
//  Normal method
  def add(a: Int, b: Int): Int =
    a + b
  println(s"Add(): ${add(10, 20)}")

//  Method with multiple parameter lists
  def sub(a: Int)(b: Int): Int =
    a - b
  println(s"Sub(): ${sub(20)(10)}")

//  Example
  def calculateDiscount(discountRate: BigDecimal)(price: BigDecimal): BigDecimal =
    price - (price * discountRate)

  val finalDiscountRate = calculateDiscount(BigDecimal("0.20"))(BigDecimal("1000"))
  println(s"Final Discount Rate: $finalDiscountRate")

//  Partial application
  val applyTenPercentageDiscount: BigDecimal => BigDecimal =
    calculateDiscount(BigDecimal("0.10"))
  println(s"For First 1000: ${applyTenPercentageDiscount(BigDecimal("1000"))}")
  println(s"For Second 2000: ${applyTenPercentageDiscount(BigDecimal("2000"))}")
  println(s"For Third 3000: ${applyTenPercentageDiscount(BigDecimal("3000"))}")



}
