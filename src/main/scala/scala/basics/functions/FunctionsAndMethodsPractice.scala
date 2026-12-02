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

  def calculateTax1(grossSalary: BigDecimal): BigDecimal =
    grossSalary * BigDecimal("0.15")

  def calculateNetSalary(monthlySalary: BigDecimal): BigDecimal =
    val annualSalary = calculateAnnualSalary(monthlySalary)
    val bouns = calculateBonus(annualSalary)
    val grossSalary = annualSalary + bouns
    val tax = calculateTax1(grossSalary)
    grossSalary - tax

  val monthlySalary = BigDecimal(50000)

  val annualSalary = calculateAnnualSalary(monthlySalary)
  val bonus = calculateBonus(annualSalary)
  val grossSalary = annualSalary + bonus
  val tax = calculateTax1(grossSalary)
  val netSalary = calculateNetSalary(monthlySalary)

  println(s"Annual Salary: ${annualSalary.toBigInt}")
  println(s"Bonus: ${bonus.toBigInt}")
  println(s"Gross Salary: ${grossSalary.toBigInt}")
  println(s"Tax: ${tax.toBigInt}")
  println(s"Net Annual Salary: ${netSalary.toBigInt}")
  println("*" * 50)

//  Exercise 3 — Student grading service
  def isValidMarks(marks: Int): Boolean = marks >= 0 && marks <= 100
  def calculateGrade(marks: Int): String =
    if !isValidMarks(marks) then "Invalid marks"
    else if marks >= 90 then "A"
    else if marks >= 80 then "B"
    else if marks >= 70 then "C"
    else if marks >= 60 then "D"
    else "Fail"

  def isPassed(marks: Int): Boolean = isValidMarks(marks) && marks >= 60

  def printStudentResult(studentName: String, marks: Int): Unit =
     val grade = calculateGrade(marks)
     val status = if isPassed(marks) then "Passed" else "Not Passed"
     println(s"Student: $studentName | Marks: $marks | Grade: $grade | Status: $status")

  val result = List(
    ("Raja", 80),
    ("john", 85),
    ("RJ", 58),
    ("Sam", 101),
    ("Mike", -5)
  )
  result.foreach((name, marks) => printStudentResult(name, marks))
  println("*" * 50)

// Exercise 4 — Method Overloading
  def calculateArea(side: Int): Int = {
    require(side > 0, "Side must be positive")
    side * side
  }

  def calculateArea(length: Int, width: Int): Int = {
    require(length > 0 && width > 0, "Length and Width must be positive")
    length * width
  }

  def calculateArea(radius: Double): Double = {
    require(radius > 0, "Radius must be positive")
    math.Pi * radius * radius
  }

  println(s"Square: ${calculateArea(5)}")
  println(s"Rectangle: ${calculateArea(10, 5)}")
  println(f"Circle: ${calculateArea(5.0)}%.2f")
  println("-" * 50)

// Exercise 5 — Pure and Impure Bank Methods
  // Pure Method
  def calculateDeposit(balance: BigDecimal, amount: BigDecimal): BigDecimal =
    require(amount > 0, "Deposit amount must be positive")
    balance + amount

  def calculateWithdrawal(balance: BigDecimal, amount: BigDecimal): BigDecimal =
    require(amount > 0, "Withdrawal amount must be positive")
    require(amount <= balance, "Insufficient funds")
    balance - amount

  // Impure state and Method
  private var accountBalance: BigDecimal = BigDecimal("10000")

  def depositImpure(impureAmount: BigDecimal): BigDecimal =
    require(impureAmount > 0, "Deposit amount must be positive")
    accountBalance += impureAmount
    accountBalance

  val firstBalance = BigDecimal("10000")

  // Pure Method calling
  val afterDeposit = calculateDeposit(firstBalance, BigDecimal("5000"))
  val afterWithdrawal = calculateWithdrawal(afterDeposit, BigDecimal("3000"))

  println(s"Original Balance: ${firstBalance.toBigInt}")
  println(s"After Deposit: ${afterDeposit.toBigInt}")
  println(s"After Withdrawal: ${afterWithdrawal.toBigInt}")
  println(s"Original Balance: ${firstBalance.toBigInt}")

  println("---")

  // Impure Method calling
  println(s"First Deposit: ${depositImpure(BigDecimal("500")).toBigInt}")
  println(s"Second Deposit: ${depositImpure(BigDecimal("500")).toBigInt}")
  println("-" * 50)

// Exercise 6 — Nested Methods and Multiple Parameter Lists
  def calculateInvoice(price: BigDecimal, quantity: Int): BigDecimal =
    require(price > 0 && quantity > 0, "Price and quantity must be positive")

    def calculateSubtotal(): BigDecimal = price * quantity
    def calculateDiscount(sub: BigDecimal): BigDecimal = sub * BigDecimal("0.10")
    def calculateTax2(discount: BigDecimal): BigDecimal = discount * BigDecimal("0.18")

    val subtotal = calculateSubtotal()
    val discount = calculateDiscount(subtotal)
    val afterDiscount = subtotal - discount
    val tax = calculateTax2(afterDiscount)
    val finalAmount = afterDiscount + tax

    println(s"Subtotal: ${subtotal.toBigInt}")
    println(s"Discount: ${discount.toBigInt}")
    println(s"After Discount: ${afterDiscount.toBigInt}")
    println(s"Tax: ${tax.toBigInt}")
    println(s"Final Amount: ${finalAmount.toBigInt}")
    finalAmount
  end calculateInvoice

  def applyDiscount(rate: BigDecimal)(price: BigDecimal): BigDecimal =
    require(rate >= 0 && rate <= 1, "Rate must be between 0 and 1")
    price - (price * rate)

  println("--- Part B ---")
  calculateInvoice(BigDecimal("1000"), 3)

  println("--- Part B ---")
  val tenPercentDiscount: BigDecimal => BigDecimal = applyDiscount(BigDecimal("0.10"))

  val prices = List(BigDecimal("1000"), BigDecimal("2000"), BigDecimal("3000"))
    val discountedPrices = prices.map(tenPercentDiscount)
  println(s"Discounted Prices: ${discountedPrices.map(_.toBigInt).mkString(", ")}")

  println("-" * 50)

// Exercise 7 — OTT Subscription Authorization Service
  def isAccountAllowed(isLoggedIn: Boolean, isBlocked: Boolean): Boolean =
    isLoggedIn && !isBlocked
  def hasContentAccess(isFreeContent: Boolean, hasSubscription: Boolean): Boolean =
    isFreeContent || hasSubscription
  def isDeviceAllowed(activeDevices: Int, maximumDevices: Int): Boolean =
    require(activeDevices >= 0, "Active devices cannot be negative")
    require(maximumDevices > 0, "Maximum devices must be positive")
    activeDevices < maximumDevices
  def authorizePlayback(isLoggedIn: Boolean, isBlocked: Boolean, isContentAvailable: Boolean, isFreeContent: Boolean, hasSubscription: Boolean, activeDevices: Int, maximumDevices: Int): String =
    val deviceOk = isDeviceAllowed(activeDevices, maximumDevices)

    if !isLoggedIn then "Please login"
    else if !isAccountAllowed(isLoggedIn, isBlocked) then "Account blocked"
    else if !isContentAvailable then "Content unavailable"
    else if !hasContentAccess(isFreeContent, hasSubscription) then "Subscription required"
    else if !deviceOk then "Device limit exceeded"
    else "Access granted"

// Exercise 8 — Modular E-Commerce Checkout System
def validateOrder(price: BigDecimal, quantity: Int, stock: Int): String =
  if price <= 0 then "Rejected: Product price must be positive"
  else if quantity <= 0 then "Rejected: Quantity must be positive"
  else if stock < 0 then "Rejected: Stock cannot be negative"
  else if quantity > stock then "Rejected: Order quantity exceeds available stock"
  else "Valid"

  def calculateSubtotal(price: BigDecimal, quantity: Int): BigDecimal =
    price * quantity
  def getDiscountRate(subtotal: BigDecimal, isPremiumCustomer: Boolean): BigDecimal =
    if isPremiumCustomer then BigDecimal("0.15")
    else if subtotal >= BigDecimal("50000") then BigDecimal("0.10")
    else BigDecimal("0.05")

  def calculateDiscount(subtotal: BigDecimal, rate: BigDecimal): BigDecimal =
    subtotal * rate
  def calculateTax3(discountedAmount: BigDecimal): BigDecimal =
    discountedAmount * BigDecimal("0.18")
  def calculateRemainingStock(stock: Int, quantity: Int): Int =
    stock - quantity
  def processCheckout(productName: String, price: BigDecimal, quantity: Int, stock: Int, isPremiumCustomer: Boolean): Unit =
    val validationStatus = validateOrder(price, quantity, stock)
    if validationStatus != "Valid" then println(s"Product: $productName | Order Status: $validationStatus")
    else
      val subtotal = calculateSubtotal(price, quantity)
      val discountRate = getDiscountRate(subtotal, isPremiumCustomer)
      val discountAmount = calculateDiscount(subtotal, discountRate)
      val amountAfterDiscount = subtotal - discountAmount
      val tax = calculateTax3(amountAfterDiscount)
      val finalAmount = amountAfterDiscount + tax
      val remainingStock = calculateRemainingStock(stock, quantity)

      println(s"Product: $productName")
      println(s"Quantity: $quantity")
      println(f"Subtotal: $subtotal%.2f")
      println(s"Discount Rate: ${(discountRate * 100).toBigInt}%")
      println(f"Discount Amount: $discountAmount%.2f")
      println(f"Amount After Discount: $amountAfterDiscount%.2f")
      println(f"Tax: $tax%.2f")
      println(f"Final Amount: $finalAmount%.2f")
      println(s"Remaining Stock: $remainingStock")
      println("Order Status: Success")

      println("-" * 40)
  end processCheckout

  assert(calculateSubtotal(BigDecimal("50000"), 2) == BigDecimal("100000"))
  assert(getDiscountRate(BigDecimal("100000"), isPremiumCustomer = true) == BigDecimal("0.15"))
  assert(getDiscountRate(BigDecimal("50000"), isPremiumCustomer = false) == BigDecimal("0.10"))
  assert(calculateTax3(BigDecimal("85000")) == BigDecimal("15300.00"))
  assert(calculateRemainingStock(5, 2) == 3)

  processCheckout("Laptop", BigDecimal("50000"), 2, 5, isPremiumCustomer = true)
  processCheckout("Laptop", BigDecimal("50000"), 1, 5, isPremiumCustomer = false)
  processCheckout("Mouse", BigDecimal("1500"), 2, 10, isPremiumCustomer = false)
  processCheckout("Laptop", BigDecimal("50000"), 0, 5, isPremiumCustomer = true)
  processCheckout("Laptop", BigDecimal("50000"), 6, 5, isPremiumCustomer = true)
  processCheckout("Laptop", BigDecimal("-100"), 1, 5, isPremiumCustomer = true)
  processCheckout("Laptop", BigDecimal("50000"), 1, -1, isPremiumCustomer = true)



}
