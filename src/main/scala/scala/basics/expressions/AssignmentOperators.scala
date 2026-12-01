package scala.basics.expressions

object AssignmentOperators extends App {
  /*  Types
    * Operator              Example
    *   =                    x = 10
    *   +=                   x += 5
    *   -=                   x -= 5
    *   *=                   x *= 5
    *   /=                   x /= 5
    *   %=                   x %= 5
    * */

//  Example
  var balance = 10000
  balance += 5000
  println(s"Balance: " + balance)
  balance -= 2000
  println(s"Balance: " + balance)
  balance *= 2
  println(s"Balance: " + balance)
  balance /= 2
  println(s"Balance: " + balance)
  println("-" * 20)

//  Can we use assignment operators with val?
//  -> Compilation error because this would require reassigning a val.

  // Correct immutable
  val balance1 = 10000
  val updatedBalance = balance1 + 5000
  println(s"Updated Balance: " + updatedBalance)
  println("-" * 20)

  //  Assignment expression result
  var count = 10
  val totalCount = count += 6

  println(s"Count: $count")
  println(s"Total Count: $totalCount")
  println("-" * 20)




}
