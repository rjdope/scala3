package scala.basics.functions

object FunctionsAndMethods extends App {
  def add(a: Int, b: Int): Int =
    a + b
  val result = add(10, 20)
  println(s"Result: $result")
  println("-" * 50)

  def employeeDetails(employeeId: Long, employeeName: String, salary: BigDecimal): String =
    s"Employee ID: $employeeId | Employee Name: $employeeName | Salary: $salary"

  val employeeDetailsResult = employeeDetails(1001L, "Diyya", BigDecimal("40000.30"))
  println(s"Employee Details Result: $employeeDetailsResult")
  println("-" * 50)

  //  Method scope and local variables
  def calculatePrice(price: Int): Int =
    val discount = 100
    val finalPrice = price - discount
    finalPrice

//  The parameter price and the local values discount and
//  finalPrice are accessible inside the method.
  val finalPriceResult = calculatePrice(1000)
  println(s"Final price after discount: $finalPriceResult") // Valid
//  println(discount)         //  compilation Error
  println("-" * 50)

//  Nested methods
//  -> A nested method is a method defined inside another method.
  def calculateFinalAmount(price: BigDecimal, quantity: Int): BigDecimal =
    def calculateSubtotal(): BigDecimal = price * quantity
    def calculateTax(amount: BigDecimal): BigDecimal = amount * BigDecimal("0.18")
    val subtotal = calculateSubtotal()
    println(s"subtotal: $subtotal")
    val tax = calculateTax(subtotal)
    println(s"Tax: $tax")
    subtotal + tax

  val totalResult = calculateFinalAmount(BigDecimal("1000"), 2)
  println(s"Total Result: $totalResult")
  println("-" * 50)

}
