package scala.basics.expressions

object NestedConditionsAndElseIf extends App {
//  Example
  val finalMarks = 85
  val grade =
    if finalMarks >= 90 then "A"
    else if finalMarks >= 80 then "B"
    else if finalMarks >= 70 then "C"
    else if finalMarks >= 60 then "D"
    else "Fail"

  println(s"Grade: $grade")

}
