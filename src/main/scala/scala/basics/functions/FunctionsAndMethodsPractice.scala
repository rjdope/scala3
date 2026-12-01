package scala.basics.functions

object FunctionsAndMethodsPractice extends App {
//  Exercise 1 — Reusable arithmetic calculator
  def add(a: Int, b: Int): Int = a + b
  def subtract(a: Int, b: Int): Int = a - b
  def multiply(a: Int, b: Int): Int = a * b
  def divide(a: Int, b: Int): Double =
    require(b != 0, "Divisor cannot be zero")
    a.toDouble / b

  def remainder(a: Int, b: Int): Int =
    require(b != 0, "Divisor cannot be zero")
    a % b


  val num1 = 25
  val num2 = 4

  println(s"Addition: ${add(num1, num2)}")
  println(s"Subtraction: ${subtract(num1, num2)}")
  println(s"Multiplication: ${multiply(num1, num2)}")
  println(s"Division: ${divide(num1, num2)}")
  println(s"Remainder: ${remainder(num1, num2)}")
  println("-" * 50)

//  Exercise 2 — Employee salary calculator
  def calculateAnnualSalary(monthlySalary: BigDecimal): BigDecimal =
    require(monthlySalary > 0, "Monthly salary must be positive")
    monthlySalary * 12

  def calculateBonus(annualSalary: BigDecimal): BigDecimal =
    annualSalary * BigDecimal("0.10")

  def calculateTax(grossSalary: BigDecimal): BigDecimal =
    grossSalary * BigDecimal("0.15")

  def calculateNetSalary(monthlySalary: BigDecimal): BigDecimal =
    val annualSalary = calculateAnnualSalary(monthlySalary)
    val bouns = calculateBonus(annualSalary)
    val grossSalary = annualSalary + bouns
    val tax = calculateTax(grossSalary)
    grossSalary - tax

  val monthlySalary = BigDecimal(50000)

  val annualSalary = calculateAnnualSalary(monthlySalary)
  val bonus = calculateBonus(annualSalary)
  val grossSalary = annualSalary + bonus
  val tax = calculateTax(grossSalary)
  val netSalary = calculateNetSalary(monthlySalary)

  println(s"Annual Salary: ${annualSalary.toBigInt}")
  println(s"Bonus: ${bonus.toBigInt}")
  println(s"Gross Salary: ${grossSalary.toBigInt}")
  println(s"Tax: ${tax.toBigInt}")
  println(s"Net Annual Salary: ${netSalary.toBigInt}")
  println("*" * 50)

}
