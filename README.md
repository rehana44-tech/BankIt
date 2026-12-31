# BankIt – Console-Based Banking Application

BankIt is a Java console-based banking application developed as part of my Java Engineering Internship at SkillMe.

The application demonstrates object-oriented programming concepts and basic banking operations through an interactive command-line interface.

## Features

- **Open Account:** Create a new bank account with an automatically generated account number.
- **Deposit:** Add money to an existing account.
- **Withdraw:** Withdraw money while checking the available balance.
- **Find Account:** Search for an account using its account number.
- **List Accounts:** Display all accounts currently stored in memory.
- **Input Validation:** Reject invalid deposit and withdrawal amounts and prevent withdrawals exceeding the available balance.
- **Interactive Console Menu:** Navigate banking operations through a menu-driven interface.

## Technologies Used

- **Java:** Core programming language.
- **Java Collections Framework:** Used `List` and `ArrayList` to manage multiple account objects.
- **Object-Oriented Programming (OOP):** Used classes, objects, constructors, encapsulation, and methods.
- **Scanner:** Used to accept user input through the console.
- **Git and GitHub:** Used for version control and project hosting.

## How to Run the Project

### Prerequisites

- Java Development Kit (JDK) installed.
- A terminal or command prompt.

### Steps

1. **Clone the repository:**

   ```bash
   git clone https://github.com/rehana44-tech/BankIt.git
   ```

2. **Navigate to the project directory:**

   ```bash
   cd BankIt
   ```

3. **Compile the Java files:**

   ```bash
   javac *.java
   ```

4. **Run the application:**

   ```bash
   java Main
   ```
## Data Storage

BankIt uses Java's `ArrayList` to store account information in memory while the application is running.

The account data is temporary and is not saved permanently. When the application closes, the stored account information is lost.

Persistent storage using files or a database is currently outside the scope of this project.
## Internship

This project was built during the remote [Spring Boot internship](https://www.skill-me-intern.in/internships/java-spring-boot?utm_source=github&utm_medium=readme&utm_campaign=project_readme) at [SkillMe](https://www.skill-me-intern.in/?utm_source=github&utm_medium=readme). Each weekly milestone was reviewed and approved by the SkillMe team.

[![SkillMe Spring Boot internship](https://img.shields.io/static/v1?label=SkillMe&message=Spring%20Boot%20internship&color=4f46e5)](https://www.skill-me-intern.in/portfolio.html?student_id=4806)

Verified Proof of Work: https://www.skill-me-intern.in/portfolio.html?student_id=4806