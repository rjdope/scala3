package scala.basics.expressions

import scala.math.BigDecimal.RoundingMode

object ExpressionsPractice extends App {
  // Exercise 1: Arithmetic calculator
  val a = 25
  val b = 4

  val addition = a + b
  val subtraction = a - b
  val multiplication = a * b
  val integerDivision = a / b
  val decimalDivision = a.toDouble / b
  val remainder = a % b

  println(s"Addition: $addition")
  println(s"Subtraction: $subtraction")
  println(s"Multiplication: $multiplication")
  println(s"Integer Division: $integerDivision")
  println(s"Decimal Division: $decimalDivision")
  println(s"Remainder: $remainder")
  println("-" * 40)

  // Exercise 2: Employee eligibility checker
  def checkEligibility(age: Int, experience: Int, hasDegree: Boolean): Unit = {
    val isAgeEligible = age >= 21
    val isExperienceEligible = experience >= 3
    val isDegreeAvailable = hasDegree
    val isFinalEligible = isAgeEligible && isExperienceEligible && isDegreeAvailable

    println(s"Age Eligible: $isAgeEligible")
    println(s"Experience Eligible: $isExperienceEligible")
    println(s"Degree Available: $isDegreeAvailable")
    println(s"Final Eligibility: $isFinalEligible\n")
  }

  val age = 26
  val experience = 4
  val hasDegree = true
  checkEligibility(age, experience, hasDegree)
  checkEligibility( 19, 4, true)
  checkEligibility(25, 2, true)
  checkEligibility(30, 6, false)
  println("-" * 40)

  // Exercise 3: Bank transaction system
  var balance = BigDecimal("15000.00")
  val depositAmount = BigDecimal("5000.00")
  val withdrawalAmount = BigDecimal("3000.00")

  println(s"Initial Balance: $balance")

  if depositAmount > 0 then balance += depositAmount
    println(s"After Deposit: $balance")

  val status1 =
    if withdrawalAmount > 0 && withdrawalAmount <= balance then
      balance -= withdrawalAmount
      "Withdrawal Status: Success"
    else "Withdrawal Status: Failed (Invalid amount or insufficient funds)"

  println(s"Final Balance: $balance")

  val largeWithdrawal = BigDecimal("25000.00")
  if largeWithdrawal > 0 && largeWithdrawal <= balance then
    balance -= largeWithdrawal
    "Withdrawal Status: Success"
  else "Withdrawal Status: Failed (Insufficient funds)"

  println(s"Balance After Failed Attempt: $balance")
  println("-" * 40)


  // Exercise 4: Student grading system
  val studentMarks = 90
  val grade =
    if studentMarks >= 90 then "A"
    else if studentMarks >= 80 then "B"
    else if studentMarks >= 70 then "C"
    else if studentMarks >= 60 then "D"
    else "Fail"

  println(s"Student Marks: $studentMarks")
  println(s"Grade: $grade")
  println("-" * 40)


  // Exercise 5: Code block and scope
  val price = 5000
  val finalPrice = {
    val discount = 500
    println("Calculating final price...")
    price - discount
  }

  println(s"Original Price: $price")
  println(s"Final Price: $finalPrice")

  val shadowedResult = {
    val price = 3000
    val discount = 200
    price - discount
  }
  println("-" * 40)

  // Exercise 6: Loop and number processing
  var i = 1
  var sum = 0

  print("Numbers: ")
  while i <= 10 do
    print(s"$i ")
    sum += i
    i += 1
  println()
  println(s"Sum: $sum\n")

  print("Even Numbers: ")
  for n <- 1 to 20 if n % 2 == 0 do
    print(s"$n ")
  println("\n")

  val squares =
    for n <- 1 to 5 yield n * n
  println(s"Squares: $squares")
  println("-" * 40)


  // Exercise 7: OTT subscription authorization
  def checkAccess(isLoggedIn: Boolean, isBlocked: Boolean, hasSubscription: Boolean, isFreeContent: Boolean, isContentAvailable: Boolean): String =
    if !isLoggedIn then "Please login"
    else if isBlocked then "Account blocked"
    else if !isContentAvailable then "Content unavailable"
    else if !isFreeContent && !hasSubscription then "Subscription required"
    else "Access granted"

  val isLoggedIn = true
  val isBlocked = false
  val hasSubscription = false
  val isFreeContent = false
  val isContentAvailable = true

  val status = checkAccess(isLoggedIn, isBlocked, hasSubscription, isFreeContent, isContentAvailable)
  println(s"Access Status: $status\n")

  println(s"2. Not logged in: ${checkAccess(false, true, false, false, true)}")
  println(s"3. Blocked account: ${checkAccess(true, true, true, true, true)}")
  println(s"4. Content unavailable: ${checkAccess(true, false, true, true, false)}")
  println(s"5. Free content, no sub: ${checkAccess(true, false, false, true, true)}")
  println(s"6. Subscribed user: ${checkAccess(true, false, true, false, true)}")
  println("-" * 40)


  // Exercise 8: E-commerce checkout system
  def formatMoney(amount: BigDecimal): String =
    val rounded = amount.setScale(2, RoundingMode.HALF_UP)
    f"$rounded%.2f"

  def processCheckout(productName: String, productPrice: BigDecimal, quantity: Int, availableStock: Int, isPremiumCustomer: Boolean): Unit =
    if quantity <= 0 then
      println(s"Product: $productName")
      println(s"Quantity: $quantity")
      println(s"Remaining Stock: $availableStock")
      println("Order Status: Rejected (Invalid quantity)\n")
    else if quantity > availableStock then
      println(s"Product: $productName")
      println(s"Quantity: $quantity")
      println(s"Remaining Stock: $availableStock")
      println("Order Status: Rejected (Insufficient stock)\n")
    else
      val subtotal = productPrice * quantity

      val discountRatePercent =
        if isPremiumCustomer then 15
        else if subtotal >= BigDecimal("50000.00") then 10
        else 5

      val discountAmount = subtotal * BigDecimal(discountRatePercent) / BigDecimal(100)
      val amountAfterDiscount = subtotal - discountAmount
      val tax = amountAfterDiscount * BigDecimal("0.18")
      val finalAmount = amountAfterDiscount + tax
      val remainingStock = availableStock - quantity

      println(s"Product: $productName")
      println(s"Quantity: $quantity")
      println(s"Subtotal: ${formatMoney(subtotal)}")
      println(s"Discount Rate: $discountRatePercent%")
      println(s"Discount Amount: ${formatMoney(discountAmount)}")
      println(s"Amount After Discount: ${formatMoney(amountAfterDiscount)}")
      println(s"Tax: ${formatMoney(tax)}")
      println(s"Final Amount: ${formatMoney(finalAmount)}")
      println(s"Remaining Stock: $remainingStock")
      println("Order Status: Success\n")

  val productName = "Laptop"
  val productPrice = BigDecimal("50000.00")
  val quantity = 2
  val availableStock = 5
  val isPremiumCustomer = true

  processCheckout(productName, productPrice, quantity, availableStock, isPremiumCustomer)

  processCheckout("Laptop", BigDecimal("50000.00"), 1, 5, false) // 10% discount
  processCheckout("Mouse", BigDecimal("1500.00"), 2, 10, false) // 5% discount
  processCheckout("Laptop", BigDecimal("50000.00"), 0, 5, true) // Rejected: Invalid quantity
  processCheckout("Laptop", BigDecimal("50000.00"), 6, 5, true) // Rejected: Insufficient stock
  println("-" * 40)


}
