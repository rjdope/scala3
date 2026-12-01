package scala.basics.expressions

object SimpleTest extends App {
  val sumResult: Int = 10 + 20 // result of 30.
  val printResult: Unit = println("Hello Scala 3") // Prints the message and returns the single value of type Unit, represented by ().
  // Prints () because that is the value stored in printResult.
  println(sumResult)
  println(printResult)

  val age = 20
  val result =
    if age >= 18 then "Adult"
    else "Minor"

  println(result)


//  Example

// User information
  val isLoggedIn: Boolean = true
  val isAccountBlocked: Boolean = false
  val userAge: Int = 25

  // Subscription information
  val hasSubscription: Boolean = true

  // Content information
  val isContentAvailable: Boolean = true
  val isFreeContent: Boolean = false
  val minimumAge: Int = 18

  // Eligibility expressions
  val isAgeEligible = userAge >= minimumAge
  val hasContentAccess = isFreeContent || hasSubscription

  // Business validation
  val response =
    if !isLoggedIn then "Please login"
    else if isAccountBlocked then "Account blocked"
    else if !isContentAvailable then "Content unavailable"
    else if !isAgeEligible then "Age restricted content"
    else if !hasContentAccess then "Subscription required"
    else "Access granted"

  // Determine response status
  val statusCode =
    if response == "Access granted" then 200
    else if !isLoggedIn then 401
    else if !isContentAvailable then 404
    else 403

  // Output
  println(s"Status Code: $statusCode")
  println(s"Message: $response")

}
