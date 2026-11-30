package scala.basics.values_variables_and_types

object ValuesVariablesTypesPractice extends App {
//  Exercise 1
  // Employee information
  val employeeId = 1001
  val employeeName = "Alex"
  val age = 27
  val department = "Engineering"
  val salary: BigDecimal = BigDecimal("75000.50")
  val grade = 'A'
  val permanentEmployee = true

  println("Employee ID: " + employeeId)
  println("Employee Name: " + employeeName)
  println("Age: " + age)
  println("Department: " + department)
  println("Salary: " +  salary)
  println("Grade: " + grade)
  println("Permanent Employee: " + permanentEmployee)

  println("*" * 40)


  //  Exercise 2
  // Bank balance management
  val initialBalance = 10000
  val deposit = initialBalance + 5000
  var withdrawal = deposit - 3000

  println("Initial Balance: " + initialBalance)
  println("After Deposit: " + deposit)
  println("After Withdrawal: " + withdrawal)

  println("*" * 40)


  //  Exercise 3
  // Immutable product information
  val originalPrice = 5000
  val discount = 500
  val finalPrice = originalPrice - discount
  println("Original Price: " + originalPrice)
  println("Discount: " + discount)
  println("Final Price: " + finalPrice)

  println("*" * 40)


  //  Exercise 4
  // Type conversion
  val price = 499.99
  val quantitys = "5"
  val productId = 1001
  println("Integer Price: " + price.toInt)
  println("Quantity: " + quantity.toInt)
  println("Product ID: " + productId.toString)
  println(s"Total Price: ${price * quantity.toInt}")

  println("*" * 40)


  //  Exercise 5
  // Data type range and overflow
  println(s"Byte:  ${Byte.MinValue} to ${Byte.MaxValue}")
  println(s"Short: ${Short.MinValue} to ${Short.MaxValue}")
  println(s"Int:   ${Int.MinValue} to ${Int.MaxValue}")
  println(s"Long:  ${Long.MinValue} to ${Long.MaxValue}")

  println("-" * 40)

  val overflowResult = Int.MaxValue + 1
  println(s"Int.MaxValue + 1 = $overflowResult") // Prints -2147483648

  // 3. Obtain the correct positive result using Long
  val correctResult: Long = Int.MaxValue + 1L // Using '1L' promotes the math to 64-bit Long
  println(s"Correct positive result = $correctResult")
  println("*" * 40)


//  Exercise 6
  // OTT subscription validation
  val isLoggedIn = true
  val hasSubscription = true
  val isAccountBlocked = false
  val canWatch = isLoggedIn && hasSubscription && !isAccountBlocked
  println("Logged In: " + isLoggedIn)
  println("Subscription Active: " + hasSubscription)
  println("Account Blocked: " + isAccountBlocked)
  println("Can Watch: " + canWatch)

  println("*" * 40)

//  Exercise 7
  // val, def and lazy val evaluation
  val eagerVal: Int = {
    println("Val ...")
    100
  }

  def methodDef: Int = {
    println("Def ....")
    100
  }

  lazy val lazyValue: Int = {
    println("Lazy Value ....")
    100
  }

  println("\n--- Accessing val 3 times ---")
  println(eagerVal)
  println(eagerVal)
  println(eagerVal)

  println("\n--- Accessing def 3 times ---")
  println(methodDef)
  println(methodDef)
  println(methodDef)

  println("\n--- Accessing lazy val 3 times ---")
  println(lazyValue)
  println(lazyValue)
  println(lazyValue)

  println("*" * 40)


//  Exercise 8
  // E-commerce order calculator
  val productName: String = "Mobile"
  val productPrice: BigDecimal = BigDecimal(25000)
  val quantity: Int = 3
  val discountRate: BigDecimal = BigDecimal("0.10") // 10%
  val taxRate: BigDecimal = BigDecimal("0.18")      // 18%
  var availableStock: Int = 10

  // Calculate the subtotal, discount amount, amount after discount,
  // tax amount, final amount and remaining stock.
  val subtotal: BigDecimal = productPrice * quantity
  val discountAmount: BigDecimal = subtotal * discountRate
  val amountAfterDiscount: BigDecimal = subtotal - discountAmount
  val taxAmount: BigDecimal = amountAfterDiscount * taxRate
  val finalAmount: BigDecimal = amountAfterDiscount + taxAmount
  availableStock -= quantity

  println(s"Product:              $productName")
  println(s"Unit Price:           ₹$productPrice")
  println(s"Quantity:             $quantity")
  println("-" * 35)
  println(s"Subtotal:             ₹$subtotal")
  println(s"Discount (10%):      -₹$discountAmount")
  println(s"Amount After Disc.:   ₹$amountAfterDiscount")
  println(s"Tax (18% GST):       +₹$taxAmount")
  println("-" * 35)
  println(s"Final Amount:         ₹$finalAmount")
  println(s"Remaining Stock:      $availableStock")


}
