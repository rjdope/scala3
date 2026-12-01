package scala.basics.expressions

object NestedConditionsAndElseIf extends App {
//  Example
  val marks = 85
  val grade =
    if marks >= 90 then "A"
    else if marks >= 80 then "B"
    else if marks >= 70 then "C"
    else if marks >= 60 then "D"
    else "Fail"

  println(s"Grade: $grade")

}
