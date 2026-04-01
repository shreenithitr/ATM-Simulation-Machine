# 🏧 ATM Simulation Machine

> *A Java-based simulation of real-world ATM operations — built to demonstrate clean OOP design, secure authentication, and core banking workflows.*

---

## 💡 What is this?

Ever wondered how an ATM works under the hood?  
This project simulates a fully functional ATM system from the terminal — no GUI, no fluff. Just clean Java logic that mirrors real banking operations.

---

## ⚙️ Features

| Feature | Description |
|---|---|
| 🔐 PIN Authentication | Secure login using Account Number + PIN via `AuthService` |
| 💰 Cash Withdrawal | Validates balance before dispensing with updated balance shown |
| 🏦 Deposit | Updates account balance in real-time |
| 📊 Balance Inquiry | Instant account summary |
| 📋 Mini Statement | Recent transaction history at a glance |
| 🚪 Logout | Clean session exit with 'exit' support |
| ❌ Error Handling | Input validation and edge cases via `InputValidator` |

---

## 🗂️ Project Structure

```
ATM-SIMULATION-MACHINE/
│
├── src/com/atm/
│   ├── model/
│   │   ├── Account.java          # Account data — balance, PIN, account info
│   │   ├── Transaction.java      # Transaction record model
│   │   └── TransactionType.java  # Enum for DEPOSIT, WITHDRAW, INQUIRY
│   │
│   ├── service/
│   │   ├── ATMService.java       # Core ATM operations logic
│   │   └── AuthService.java      # PIN authentication and session handling
│   │
│   ├── util/
│   │   ├── ConsoleHelper.java    # Console UI formatting and display
│   │   └── InputValidator.java   # Input validation and error handling
│   │
│   └── Main.java                 # Entry point — launches ATM session
│
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites
- Java JDK 8 or above
- Any terminal / command prompt

### Run Locally

```bash
# Clone the repository
git clone https://github.com/shreenithitr/atm-simulation.git

# Navigate to project folder
cd atm-simulation

# Compile
javac src/com/atm/Main.java

# Run
java -cp src com.atm.Main
```

---

## 🖥️ Sample Output

```
==========================================
   Welcome to Java ATM Simulation
==========================================

Enter Account Number (or 'exit'): 100001
Enter PIN: 1001
? Welcome, Alice Johnson!

  1. Check Balance
  2. Deposit
  3. Withdraw
  4. Mini Statement
  5. Logout

Choose an option: 3
Enter withdrawal amount: $200
? Dispensed $200.00. New Balance: $4800.00
```

---

## 🧠 Concepts Used

- **Encapsulation** — Account details hidden behind service methods
- **Inheritance** — Shared logic across transaction types
- **Polymorphism** — Different transaction behaviors via method overriding
- **Separation of Concerns** — Model / Service / Util layers clearly separated
- **Exception Handling** — Graceful recovery via `InputValidator`

---

## 🔮 Future Enhancements

- [ ] Add MySQL database for persistent storage
- [ ] Multi-user account support
- [ ] Transaction history with timestamps
- [ ] JavaFX GUI interface

---

## 👩‍💻 Author

**Shreenithi T R**  
B.E. Computer Science — KPR Institute of Engineering and Technology  
GitHub: [shreenithitr](https://github.com/shreenithitr)

---

> *"Any sufficiently advanced technology is indistinguishable from magic."*  
> *This project makes ATM logic — not magic, but understandable.* 🎯
