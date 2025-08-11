# Bank Management System (Java)

A simple console-based Bank Management System built in Java.  
It allows users to create accounts, credit money, withdraw money, and view account details securely using PIN verification.

## Features
- **Create Account**: Register a new bank account with personal details and set a secure PIN.
- **Credit Money**: Add funds to an account after verifying account number and PIN.
- **Withdraw Money**: Deduct funds from an account after verifying account number and PIN (with insufficient balance check).
- **View Account Details**: Display complete account information after account number and PIN verification.
- **PIN Verification**: Every sensitive operation requires correct PIN entry.

## Tech Stack
- Java 21
- Java Collections (`HashMap` for storing accounts)
- Console I/O using `Scanner`

## How to Run
1. Clone or download this project.
2. Compile the files:
   ```bash
   javac Accounts.java Bank.java
Run the program:

java Bank
Class Overview
Accounts Class
Represents a bank account and stores:

Account Number

Name

Age

Balance

Gender

Address

Email

Mobile

PIN

Key Methods:

Getters & Setters for all fields

toString() for displaying account details

Bank Class
Main driver class that handles:

User menu

Account creation

Credit & Withdraw operations

Viewing account details with PIN verification

Important Methods:

createAccount() – Creates a new account and stores it in HashMap

credit() – Credits money to account after verifying PIN

withdraw() – Withdraws money after verifying PIN

showAccountDetails() – Displays account details after verifying PIN

verifyPin(Accounts acc) – Confirms the PIN before performing operations

Sample Menu
markdown
Copy
Edit
--- BANK MENU ---
1. Create Account
2. Credit
3. Withdraw
4. View Account Details
5. Exit
Example Flow

Enter option: 1

Enter Account No: 1001

Enter Name: John Doe

Enter Age: 30

Enter Initial Balance: 5000

Enter Gender: Male

Enter Address: 123 Main St

Enter Email: john@example.com

Enter Mobile: 9876543210

Set PIN: 1234

Account Created Successfully!

Enter option: 2

Enter Account No: 1001

Enter PIN: 1234

Enter amount to credit: 2000

Amount credited! New balance: 7000