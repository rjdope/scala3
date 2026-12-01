package scala.basics.functions

import jdk.jfr.DataAmount

object PureAndImpureMethods extends App {
//  Pure Methods
/*  A pure computation has two key characteristics:
      1. The same inputs produce the same result.
      2. It does not produce observable side effects.
*/
//  Example
  def add(a: Int, b: Int): Int =
    a + b
    // calling add(10, 20) it produces 30
    // It does not modify external state, print messages
  println("-" * 50)

// Impure Method
/*  An impure method depends on changing external state or produces
    observable side effects.
*/
// Example
  var balance = 1000
  def deposit(amount: Int): Int =
    balance += amount     // balance = balance + amount
    balance

  println(deposit(500)) // 1500
  println(deposit(500)) // 2000
  println(deposit(500)) // 2500
//  The same input produces different results because the method modifies external state.
  println("*" * 50)

//  Converting impure logic into pure logic
  // Impure Methods
  var firstBalance = BigDecimal("1000")
  def firstDeposit(amount: BigDecimal): BigDecimal =
    firstBalance += amount
    firstBalance
  println(s"First: ${firstDeposit(BigDecimal("500"))}")
  println(s"Second: ${firstDeposit(BigDecimal("500"))}")
  println(s"Third: ${firstDeposit(BigDecimal("500"))}")
  println(s"Fourth: ${firstDeposit(BigDecimal("500"))}")

  println("-" * 50)

  // Pure Methods
  def calculateBalance(currentBalance: BigDecimal, amount: BigDecimal): BigDecimal =
    currentBalance + amount

  val initialBalance = BigDecimal("1000")
  val updatedBalance = calculateBalance(initialBalance, BigDecimal("500"))
  println(s"Initial Balance: $initialBalance")
  println(s"Updated Balance: $updatedBalance")
  println("*" * 50)





}
