# Password Generator (Java Console App)

## Description
A simple **Password Generator** built in Java that creates secure random passwords based on user preferences.  
The user can customize the password length and choose whether to include uppercase letters, lowercase letters, numbers, and symbols.  
The program also evaluates the **strength** of each generated password and prevents invalid input configurations.

---

## Features
- Generate passwords of any desired length  
- Include/exclude:
  - Uppercase letters (A–Z)
  - Lowercase letters (a–z)
  - Numbers (0–9)
  - Symbols (!@#$%^&* etc.)
- Prevents generating a password when no category is selected  
- Evaluates password strength: `Weak`, `Medium`, `Strong`, `Very strong`  
- Detects repeated or simple sequences (e.g. `aaa`, `123`, `abc`) and lowers the strength score accordingly  
- Console-based interactive interface  

---

## Technologies
- **Language:** Java  
- **Version tested:** Java 17  
- **Libraries:** Only standard Java (`java.util`, `java.lang`, `java.math`)  

---

## Example Output
===== PASSWORD GENERATOR =====
Password length: 12
Include uppercase letters? (Y/N): Y
Include lowercase letters? (Y/N): Y
Include numbers? (Y/N): Y
Include symbols? (Y/N): N

Generating password...

Password generated: R8fQwD1uKpLx
Strength: Strong
