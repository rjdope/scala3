package scala.basics.expressions

object BitwiseOperators extends App {
  /*  Types
     * Operator                 Meaning
     *   &	                  Bitwise AND
     *   |	                  Bitwise OR
     *   ^	                  Bitwise XOR
     *   ~	                  Bitwise complement
     *   <<	                  Left shift
     *   >>	                  Signed right shift
     *   >>>	                Unsigned right shift
     * */

//  Example
  val readPermission = 1
  val writePermission = 2
  val deletePermission = 4
  val userPermissions = readPermission | writePermission
  val canRead = (userPermissions & readPermission) != 0
  val canDelete = (userPermissions & deletePermission) != 0

  println(canRead)
  println(canDelete)

}
