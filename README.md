# 💳 Java Payment Validation System

A simple Java console application that simulates a payment validation system. The program accepts payment information from the user, validates the input, generates a unique transaction ID, and displays the payment status.

---

## 📖 Project Description

This project was developed to practice Java Object-Oriented Programming (OOP) concepts, especially **Local Inner Classes**, along with input validation and exception handling.

The application allows users to:

- Enter a payment amount
- Enter a 16-digit card number
- Enter a 3-digit CVV
- Validate all payment information
- Generate a unique transaction ID
- Display the transaction date and time
- Show whether the payment is valid or rejected

---

## 🎯 Learning Objectives

This project demonstrates the use of:

- Classes and Objects
- Methods
- Local Inner Classes
- Constructors
- Exception Handling (`try-catch`)
- Input Validation
- Regular Expressions (Regex)
- Scanner for user input
- LocalDate and LocalTime APIs
- DateTimeFormatter
- String manipulation

---

## 📂 Project Structure

```
PaymentSystem/
│
├── Program.java          # Main program
├── PaymentSystem.java    # Payment processing and validation
└── README.md
```

---

## 🚀 Features

### ✅ Amount Validation

- Amount must be a valid number.
- Amount must be greater than **0**.

Example:

```
100
```

Invalid:

```
abc
-50
0
```

---

### 💳 Card Number Validation

The card number must:

- Not be null
- Contain exactly **16 digits**
- Contain only numeric characters

Example:

```
1234567812345678
```

Invalid:

```
12345
1234abcd56789012
```

---

### 🔐 CVV Validation

The CVV must:

- Not be null
- Contain exactly **3 digits**

Example:

```
123
```

Invalid:

```
12
12A
1234
```

---

### 🆔 Transaction ID

Each transaction automatically generates a unique ID.

Example:

```
TXN-1752751023812
```

The transaction ID is created using:

```java
System.currentTimeMillis();
```

---

### 📅 Date & Time

The application displays the current:

- Date
- Time (HH:mm:ss.SSS)

Example:

```
DATE 2026-07-17
TIME 20:15:42.538
```

---

## 🧠 Local Inner Class

This project uses a **Local Inner Class** named:

```java
ValidationHelper
```

The class is declared **inside the `processPayment()` method**.

It is responsible for:

- Validating amount
- Validating card number
- Validating CVV
- Generating transaction IDs
- Displaying validation logs

Using a Local Inner Class keeps helper logic private to the method and improves encapsulation.

---

## ▶️ Sample Output

```
Enter amount: 100

Enter Card Number (16 digits):
1234567812345678

Enter cvv (3 digits):
123

----------------------------------------
           TRANSACTION
----------------------------------------
DATE 2026-07-17
TIME 20:15:42.538

Starting payment processing for amount: $100

Transaction ID: [TXN-1752751023812]

----------Validation started--------------

✅ Payment validated successfully!

Processing payment of $100 with card ending in ****456781234567

----------------------------------------
               VISA
----------------------------------------
```

---

## ❌ Invalid Input Example

```
Enter amount: abc

Invalid amount format.

Transaction ID: [TXN-1752751023812]

----------Validation false--------------

❌ Payment validation failed. Transaction aborted.
```

---

## 🛠 Technologies Used

- Java
- Java OOP
- Scanner
- LocalDate
- LocalTime
- DateTimeFormatter
- Regular Expressions (Regex)

---

## 📚 Concepts Practiced

- Object-Oriented Programming (OOP)
- Local Inner Classes
- Encapsulation
- Constructors
- Exception Handling
- Input Validation
- Regex
- Java Time API

---

## 🔮 Future Improvements

Possible enhancements include:

- Luhn Algorithm for card number validation
- Support for multiple card types (Visa, MasterCard, etc.)
- Expiration date validation
- PIN verification
- Payment history
- File or database storage
- Mask card numbers securely
- Receipt generation

---

## 👨‍💻 Author

**Mi Ly Heng**

Information Technology Engineering  
Royal University of Phnom Penh (RUPP)

GitHub: https://github.com/Heng-zio
