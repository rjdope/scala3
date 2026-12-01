package scala.basics.expressions

object LogicalOperators extends App {

  /*  Types
  *   Operator                     Name
  *      &&                     Logical AND  => Both conditions must be true
  *      ||                     Logical OR   => At least one condition must be true
  *      !                      Logical NOT  => Reverses a Boolean
  *      ^                      Boolean XOR  => Exactly one condition must be true
  * */

//  Logical AND
  val studentIDCard = true
  val studentPermission = true
  val canEntry = studentIDCard && studentPermission
  println(s"canEntry: " + canEntry)
  println("_" * 20)

//  Logical OR
  val validPassword = false
  val validOtp = true
  val canLogin = validPassword || validOtp
  println(s"canLogin: " + canLogin)
  println("_" * 20)

//  Logical NOT
  val isBlocked = false
  val isAllowed = !isBlocked
  println(s"isAllowed: " + isAllowed)
  println("_" * 20)

}
