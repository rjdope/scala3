package scala.basics.typeinference

object TypeInferencePractice extends App {

// Exercise 1 — Literal type inference explorer
  // 1. without explicit
  val employeeId = 1001
  val employeeName = "Alex"
  val monthlySalary = BigDecimal("50000.75")
  val experience = 4.5
  val rating = 4.5f
  val totalOrders = 100000L
  val grade = 'A'
  val isPermanent = true
  val emptyResult = ()
  val largeNumber = BigInt("9999999999")

  // 2. with explicit
  val verifiedId: Int = employeeId
  val verifiedName: String = employeeName
  val verifiedSalary: BigDecimal = monthlySalary
  val verifiedExperience: Double = experience
  val verifiedRating: Float = rating
  val verifiedOrders: Long = totalOrders
  val verifiedGrade: Char = grade
  val verifiedPermanent: Boolean = isPermanent
  val verifiedEmpty: Unit = emptyResult
  val verifiedLargeNumber: BigInt = largeNumber

  println(s"Employee ID: $employeeId")
  println(s"Employee Name: $employeeName")
  println(s"Monthly Salary: $monthlySalary")
  println(s"Experience: $experience")
  println(s"Rating: $rating")
  println(s"Total Orders: $totalOrders")
  println(s"Grade: $grade")
  println(s"Is Permanent: $isPermanent")
  println(s"Empty Result: $emptyResult")
  println(s"Large Number: $largeNumber")
  println("-" * 50)

// Exercise 2 — Numeric type promotion calculator
  val a: Byte  = 10
  val b: Short = 20
  val c        = 30
  val d        = 40L
  val e        = 5.5f
  val f        = 10.5

//  Expressions with predicted inferred types
  val res1 = a + a
  val res2 = a + b
  val res3 = b + c
  val res4 = c + d
  val res5 = d + e
  val res6 = e + f
  val res7 = c / 4
  val res8 = c / 4.0

//  Verify predictions using explicitly typed bindings
  val v1: Int    = res1
  val v2: Int    = res2
  val v3: Int    = res3
  val v4: Long   = res4
  val v5: Float  = res5
  val v6: Double = res6
  val v7: Int    = res7
  val v8: Double = res8

  println(s"a + a   = $res1")
  println(s"a + b   = $res2")
  println(s"b + c   = $res3")
  println(s"c + d   = $res4")
  println(s"d + e   = $res5")
  println(s"e + f   = $res6")
  println(s"c / 4   = $res7")
  println(s"c / 4.0 = $res8")
  println("-" * 50)


// Exercise 3 — Method return type inference
  def getEmployeeName(employeeId: Int) =
    if employeeId == 1234 then "Diyya" else "Unknown"

  def calculateSalary(monthlySalary: BigDecimal) =
    monthlySalary * 12

  def isEligible(age: Int, experience: Int) =
    age >= 21 && experience >= 3

  def calculateDiscount(price: BigDecimal) =
    price * BigDecimal("0.10")

  def printWelcomeMessage(name: String) =
    println(s"Welcome $name")

  def calculateSalaryExplicit(monthlySalary: BigDecimal): BigDecimal =
    monthlySalary * 12

  val name     = getEmployeeName(1234)
  val salary   = calculateSalaryExplicit(BigDecimal("40000.00"))
  val eligible = isEligible(25, 4)
  val discount = calculateDiscount(BigDecimal("5000.00"))

  println(s"Employee: $name")
  println(f"Annual Salary: $salary%.2f")
  println(s"Eligible: $eligible")
  println(f"Discount: $discount%.2f")
  printWelcomeMessage(name)
  println("-" * 50)

// Exercise 4 — Expressions and block inference
  val price             = BigDecimal("2500")
  val quantity          = 4
  val isPremiumCustomer = true

  val subtotal = {
    val base = price * quantity
    base
  }
  
  val discountRate =
    if isPremiumCustomer then BigDecimal("0.15") else BigDecimal("0.05")

  val discountAmount = subtotal * discountRate

  val finalAmount = subtotal - discountAmount

  val isPremiumEligible = isPremiumCustomer && subtotal >= BigDecimal("5000")

  val brokenBlock = {
    val temp = subtotal - discountAmount
    println("Calculating final amount...")
  }

  val correctedBlock: BigDecimal = {
    val temp = subtotal - discountAmount
    println("Calculating final amount...")
    temp
  }

  println(f"Subtotal: $subtotal%.2f")
  println(s"Discount Rate: ${(discountRate * 100).toInt}%")
  println(f"Discount Amount: $discountAmount%.2f")
  println(f"Final Amount: $correctedBlock%.2f")
  println(s"Premium Eligible: $isPremiumEligible")
  println("-" * 50)
}
