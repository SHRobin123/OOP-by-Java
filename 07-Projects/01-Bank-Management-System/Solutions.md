# 01 · Bank Management System: Solutions

⚠️ **Spoiler warning:** these are complete, working solutions for all five exercises. Try every exercise yourself first, even if your version is messy or only half works. Struggling with a problem is where most of the learning happens; reading a finished answer too early teaches much less. Use this file to **check** your work or to get unstuck on one small step. When you compare, don't worry if your code looks different: there are many correct designs.

> **বাংলায়:** ⚠️ এখানে পাঁচটি অনুশীলনীরই সম্পূর্ণ, চালু সমাধান আছে। প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো, তোমার কোড অগোছালো হোক বা অর্ধেক কাজ করুক, তাতে সমস্যা নেই। নিজে সমস্যার সাথে লড়াই করার সময়ই সবচেয়ে বেশি শেখা হয়; খুব তাড়াতাড়ি তৈরি উত্তর পড়ে ফেললে অনেক কম শেখা হয়। এই ফাইলটা ব্যবহার করো নিজের কাজ **মিলিয়ে দেখতে**, অথবা ছোট কোনো ধাপে আটকে গেলে। তোমার কোড অন্যরকম দেখালে চিন্তা কোরো না: সঠিক ডিজাইন অনেক রকম হতে পারে।

**How these solutions are organised**

- Every solution uses **Option B**: new classes with new names, plus a runner `ExerciseN.java`, all in the project folder. The original classes are **not changed**, so `Main.java` and `Practice.java` keep working.
- Each solution is **independent**: you can do them in any order, and each runner creates its own `Bank`.
- All new class names are unique (`StudentAccount`, `StatementTools`, `TransferService`, `DailyLimitExceededException`, `AtmMachine`, `FixedDepositAccount`), so all of them can live in the folder together.
- Each output below is the exact output of `java ExerciseN.java`, run from the project folder.

> **বাংলায়:** প্রতিটি সমাধানে **Option B** ব্যবহার করা হয়েছে: নতুন নামে নতুন ক্লাস, সাথে একটি runner `ExerciseN.java`, সব প্রজেক্ট ফোল্ডারেই। মূল ক্লাসগুলো **একটুও বদলানো হয়নি**, তাই `Main.java` আর `Practice.java` আগের মতোই চলে। প্রতিটি সমাধান স্বাধীন, তাই যেকোনো ক্রমে করতে পারো; প্রতিটি runner নিজের `Bank` নিজেই বানায়। সব নতুন ক্লাসের নাম আলাদা, তাই সবগুলো একসাথে একই ফোল্ডারে রাখা যায়। নিচের প্রতিটি আউটপুট প্রজেক্ট ফোল্ডার থেকে `java ExerciseN.java` চালানোর হুবহু ফল।

---

## Exercise 1: Student Account

### New classes

**`StudentAccount.java`**

```java
// =============================================================
// Project 01 · Bank Management System (Exercise 1 solution)
// StudentAccount.java: a low-cost account for university students
// =============================================================

// StudentAccount IS-A Account. It only writes what is DIFFERENT:
// its opening rule, its withdrawal rule and its label.
// Deposits, withdrawals, the history and the account number all come
// from Account, unchanged.
public class StudentAccount extends Account {

    // static final = rules shared by every student account (made up for this exercise)
    public static final double MINIMUM_OPENING_DEPOSIT = 100.0;
    public static final double MAX_PER_WITHDRAWAL = 5000.0;

    public StudentAccount(String holderName, double openingDeposit) {
        // Account's constructor validates the name and the opening deposit
        // for us; we only pass our own minimum.
        super(holderName, openingDeposit, MINIMUM_OPENING_DEPOSIT);
    }

    // Student rule: no overdraft, no minimum balance, but at most
    // Tk 5,000 in one withdrawal. Math.min picks whichever is smaller.
    @Override
    public double getAvailableToWithdraw() {
        return Math.min(getBalance(), MAX_PER_WITHDRAWAL);
    }

    @Override
    public String getAccountType() {
        return "Student";
    }
}
```

**`Exercise1.java`**

```java
// =============================================================
// Project 01 · Bank Management System (Exercise 1 solution)
// Exercise1.java: tests the new StudentAccount type
//
// How to run (from the project folder):
//   java Exercise1.java
// =============================================================

public class Exercise1 {

    public static void main(String[] args) {
        Bank bank = new Bank("Java Bank Ltd.");
        bank.openSavingsAccount("Rahim Uddin", 5000);       // ACC-1001
        bank.openCurrentAccount("Karim Traders", 15000);    // ACC-1002

        // 1) A new account type, added with the EXISTING addAccount(Account)
        StudentAccount tanvir = new StudentAccount("Tanvir Ahmed", 500);
        bank.addAccount(tanvir);
        System.out.println("[OK] Opened " + tanvir.getAccountNumber() + " (" + tanvir.getAccountType()
                + ") for " + tanvir.getHolderName() + ". Balance: " + money(tanvir.getBalance()));

        // 2) Deposits work without writing a single line of deposit code
        tanvir.deposit(8000, "Tuition money from home");
        System.out.println("[OK] Deposited Tk 8,000.00. Balance: " + money(tanvir.getBalance()));

        // 3) The withdrawal rule comes from getAvailableToWithdraw()
        try {
            tanvir.withdraw(6000, "Laptop");               // above the Tk 5,000 limit
        } catch (InsufficientBalanceException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        try {
            tanvir.withdraw(4500, "Semester fee");
            System.out.println("[OK] Withdrew Tk 4,500.00. Balance: " + money(tanvir.getBalance()));
        } catch (InsufficientBalanceException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // 4) Validation is inherited from Account's constructor
        try {
            new StudentAccount("Mitu Akter", 50);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // 5) Polymorphism: Bank's code has never heard of StudentAccount,
        //    but every loop and report includes it automatically.
        System.out.println();
        for (Account account : bank.getAllAccounts()) {
            System.out.println(account.getAccountNumber() + "  " + account.getAccountType()
                    + "  can withdraw up to " + money(account.getAvailableToWithdraw()));
        }
        System.out.println("Student accounts: " + bank.countByType("Student"));

        // 6) StudentAccount does not implement InterestBearing, so it earns nothing
        double paid = bank.addMonthlyInterestToAll();
        System.out.println("Interest paid: " + money(paid) + " (only Rahim's savings account earned it)");
        System.out.println("Tanvir's balance is still " + money(tanvir.getBalance()));

        // Answer to "where does the deposit/withdraw code come from?":
        // from Account. StudentAccount EXTENDS Account, so it inherits deposit(),
        // withdraw(), the balance and the history. withdraw() is final and calls
        // getAvailableToWithdraw(), so it automatically uses OUR rule (max Tk 5,000).
    }

    private static String money(double amount) {
        return String.format("Tk %,.2f", amount);
    }
}
```

### Output

```
[OK] Opened ACC-1003 (Student) for Tanvir Ahmed. Balance: Tk 500.00
[OK] Deposited Tk 8,000.00. Balance: Tk 8,500.00
[ERROR] Cannot withdraw Tk 6,000.00 from ACC-1003. Available to withdraw: Tk 5,000.00
[OK] Withdrew Tk 4,500.00. Balance: Tk 4,000.00
[ERROR] Opening deposit must be at least Tk 100.00.

ACC-1001  Savings  can withdraw up to Tk 4,000.00
ACC-1002  Current  can withdraw up to Tk 25,000.00
ACC-1003  Student  can withdraw up to Tk 4,000.00
Student accounts: 1
Interest paid: Tk 25.00 (only Rahim's savings account earned it)
Tanvir's balance is still Tk 4,000.00
```

### Explanation

`StudentAccount` is tiny because it only writes what is **different** about a student account: its opening minimum (passed to `super(...)`), its withdrawal rule and its label. The name check and the opening-deposit check run inside `Account`'s constructor, which is why `new StudentAccount("Mitu Akter", 50)` is refused with `Opening deposit must be at least Tk 100.00.` without a single `if` in the new class.

The withdrawal rule is `Math.min(getBalance(), MAX_PER_WITHDRAWAL)`. With Tk 8,500 in the account, the answer is 5,000, so the Tk 6,000 request fails and the exception message says "Available to withdraw: Tk 5,000.00". After the Tk 4,500 withdrawal the balance is 4,000, so now the balance is the smaller number and the loop prints "can withdraw up to Tk 4,000.00". `Account.withdraw()` is `final` and simply asks `getAvailableToWithdraw()`: our override is what makes it obey the student rule.

The most important result is what you did **not** change. `Bank.addAccount(Account)` accepted the new type, `getAllAccounts()` and `countByType("Student")` included it, and `addMonthlyInterestToAll()` skipped it because `StudentAccount` does not implement `InterestBearing` (only Rahim's 5,000 × 6% ÷ 12 = Tk 25 was paid). That is inheritance and polymorphism doing their job.

> **বাংলায়:** `StudentAccount` খুব ছোট, কারণ এটা শুধু স্টুডেন্ট অ্যাকাউন্টের **আলাদা** অংশগুলো লেখে: খোলার ন্যূনতম অঙ্ক (`super(...)`-কে পাঠানো হয়), উত্তোলনের নিয়ম আর নাম। নাম আর প্রথম জমার যাচাই হয় `Account`-এর কনস্ট্রাক্টরে, তাই নতুন ক্লাসে একটিও `if` না লিখেই Tk 50 দিয়ে অ্যাকাউন্ট খোলা বাতিল হয়।
>
> উত্তোলনের নিয়ম `Math.min(getBalance(), MAX_PER_WITHDRAWAL)`। অ্যাকাউন্টে Tk 8,500 থাকলে উত্তর 5,000, তাই Tk 6,000 তোলা যায়নি। Tk 4,500 তোলার পর ব্যালেন্স 4,000, তখন ব্যালেন্সই ছোট সংখ্যা, তাই loop-এ দেখায় "can withdraw up to Tk 4,000.00"। `Account.withdraw()` `final`, আর সেটা শুধু `getAvailableToWithdraw()` জিজ্ঞেস করে; আমাদের override-এর কারণেই সেটা স্টুডেন্টের নিয়ম মানে। সবচেয়ে গুরুত্বপূর্ণ হলো যা **বদলাতে হয়নি**: `Bank` নতুন ধরনটা নিয়েছে, রিপোর্টে দেখিয়েছে, আর `InterestBearing` না থাকায় সুদ দেয়নি। Inheritance আর polymorphism ঠিক এই কাজটাই করে।

---

## Exercise 2: Mini Statement and Transaction Filters

### New classes

**`StatementTools.java`**

```java
// =============================================================
// Project 01 · Bank Management System (Exercise 2 solution)
// StatementTools.java: filters and totals for an account's history
// =============================================================

import java.util.List;

// A utility class: only static methods, no fields, no objects.
// (Like Math: you write Math.max(...), never new Math().)
public class StatementTools {

    // private constructor: nobody can write new StatementTools()
    private StatementTools() {
    }

    // Only the transactions of one type, e.g. every WITHDRAWAL
    public static List<Transaction> filterByType(Account account, TransactionType type) {
        return account.getTransactions().stream()
                .filter(t -> t.getType() == type)   // enums: == is safe
                .toList();
    }

    // The newest n transactions, oldest of them first
    public static List<Transaction> lastN(Account account, int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be at least 1.");
        }
        List<Transaction> all = account.getTransactions();
        int from = Math.max(0, all.size() - n);   // if n is bigger than the list, start at 0
        return all.subList(from, all.size());
    }

    // The sum of all amounts of one type
    public static double total(Account account, TransactionType type) {
        return account.getTransactions().stream()
                .filter(t -> t.getType() == type)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    // Transactions whose note contains the keyword, ignoring upper/lower case
    public static List<Transaction> search(Account account, String keyword) {
        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException("Keyword cannot be empty.");
        }
        String wanted = keyword.trim().toLowerCase();
        return account.getTransactions().stream()
                .filter(t -> t.getNote().toLowerCase().contains(wanted))
                .toList();
    }

    // A short statement: the last n lines plus the totals
    public static void printMiniStatement(Account account, int n) {
        System.out.println("--- Mini statement: " + account.getAccountNumber() + ", "
                + account.getHolderName() + " (last " + n + ") ---");
        for (Transaction t : lastN(account, n)) {
            System.out.println(t);
        }
        // Money in = deposits + interest; money out = withdrawals
        double moneyIn = total(account, TransactionType.DEPOSIT) + total(account, TransactionType.INTEREST);
        double moneyOut = total(account, TransactionType.WITHDRAWAL);
        System.out.printf("Money in: Tk %,.2f | Money out: Tk %,.2f | Balance: Tk %,.2f%n",
                moneyIn, moneyOut, account.getBalance());
    }
}
```

**`Exercise2.java`**

```java
// =============================================================
// Project 01 · Bank Management System (Exercise 2 solution)
// Exercise2.java: tests the StatementTools filters
//
// How to run (from the project folder):
//   java Exercise2.java
// =============================================================

public class Exercise2 {

    public static void main(String[] args) {
        Bank bank = new Bank("Java Bank Ltd.");
        SavingsAccount robin = bank.openSavingsAccount("Sabbir Hossain Robin", 20000);

        // Two months of activity
        try {
            robin.deposit(30000, "Salary for November");
            robin.withdraw(2500, "ATM withdrawal");
            robin.withdraw(1200, "Electricity bill");
            bank.addMonthlyInterestToAll();
            robin.deposit(30000, "Salary for December");
            robin.withdraw(5000, "ATM withdrawal");
            robin.withdraw(850, "Internet bill");
        } catch (InsufficientBalanceException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        System.out.println("All withdrawals:");
        for (Transaction t : StatementTools.filterByType(robin, TransactionType.WITHDRAWAL)) {
            System.out.println("  " + t);
        }

        System.out.printf("Total deposits    : Tk %,.2f%n", StatementTools.total(robin, TransactionType.DEPOSIT));
        System.out.printf("Total withdrawals : Tk %,.2f%n", StatementTools.total(robin, TransactionType.WITHDRAWAL));
        System.out.printf("Total interest    : Tk %,.2f%n", StatementTools.total(robin, TransactionType.INTEREST));

        System.out.println("Search \"SALARY\":");
        for (Transaction t : StatementTools.search(robin, "SALARY")) {
            System.out.println("  " + t);
        }
        System.out.println("Search \"bill\": " + StatementTools.search(robin, "bill").size() + " transactions");

        System.out.println();
        StatementTools.printMiniStatement(robin, 3);

        System.out.println();
        System.out.println("Last 20 (only " + robin.getTransactions().size() + " exist): "
                + StatementTools.lastN(robin, 20).size() + " transactions");
        try {
            StatementTools.lastN(robin, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
}
```

### Output

```
All withdrawals:
  T0003  WITHDRAWAL  Tk   2,500.00  balance Tk  47,500.00  ATM withdrawal
  T0004  WITHDRAWAL  Tk   1,200.00  balance Tk  46,300.00  Electricity bill
  T0007  WITHDRAWAL  Tk   5,000.00  balance Tk  71,531.50  ATM withdrawal
  T0008  WITHDRAWAL  Tk     850.00  balance Tk  70,681.50  Internet bill
Total deposits    : Tk 80,000.00
Total withdrawals : Tk 9,550.00
Total interest    : Tk 231.50
Search "SALARY":
  T0002  DEPOSIT     Tk  30,000.00  balance Tk  50,000.00  Salary for November
  T0006  DEPOSIT     Tk  30,000.00  balance Tk  76,531.50  Salary for December
Search "bill": 2 transactions

--- Mini statement: ACC-1001, Sabbir Hossain Robin (last 3) ---
T0006  DEPOSIT     Tk  30,000.00  balance Tk  76,531.50  Salary for December
T0007  WITHDRAWAL  Tk   5,000.00  balance Tk  71,531.50  ATM withdrawal
T0008  WITHDRAWAL  Tk     850.00  balance Tk  70,681.50  Internet bill
Money in: Tk 80,231.50 | Money out: Tk 9,550.00 | Balance: Tk 70,681.50

Last 20 (only 8 exist): 8 transactions
[ERROR] n must be at least 1.
```

### Explanation

`StatementTools` is a **utility class**, like `Math`: it has no fields, only `static` methods, and a `private` constructor so that nobody writes `new StatementTools()`. Every method starts from `account.getTransactions()`, the read-only history, so the tools can read everything but can't change anything.

`filterByType`, `total` and `search` are streams: keep the matching transactions (`filter`), then either collect them (`toList()`) or add up their amounts (`mapToDouble(...).sum()`). Comparing enum values with `==` is safe because each constant exists only once. `search` lowercases **both** the note and the keyword, so `"SALARY"` finds "Salary for November". `lastN` uses `subList(from, size)`; `Math.max(0, size - n)` makes sure `from` never goes below 0, which is why asking for the last 20 of 8 transactions simply returns all 8.

Check the numbers: after November, the balance is 20,000 + 30,000 − 2,500 − 1,200 = 46,300, so one month of interest is 46,300 × 6% ÷ 12 = **231.50**. "Money in" is the deposits plus the interest: 80,000 + 231.50 = 80,231.50, and 80,231.50 − 9,550 = 70,681.50, exactly the balance. A statement that adds up to the balance is a good sign that no transaction was lost.

> **বাংলায়:** `StatementTools` হলো `Math`-এর মতো একটি **utility ক্লাস**: কোনো field নেই, শুধু `static` মেথড, আর `private` কনস্ট্রাক্টর, যাতে কেউ এর অবজেক্ট বানাতে না পারে। প্রতিটি মেথড `account.getTransactions()` থেকে শুরু করে, যা read-only; তাই এই টুলগুলো সব পড়তে পারে, কিন্তু কিছুই বদলাতে পারে না।
>
> `filterByType`, `total` আর `search` হলো stream: মিলে যাওয়া লেনদেনগুলো রাখো (`filter`), তারপর হয় তালিকা বানাও (`toList()`), নয়তো অঙ্কগুলো যোগ করো (`mapToDouble(...).sum()`)। `search` নোট আর খোঁজার শব্দ **দুটোকেই** ছোট হাতের অক্ষরে রূপান্তর করে, তাই `"SALARY"` দিয়ে "Salary for November" পাওয়া যায়। `lastN`-এ `Math.max(0, size - n)` থাকায় `from` কখনো 0-এর নিচে যায় না, তাই ৮টি লেনদেন থেকে শেষ ২০টি চাইলে সবগুলোই আসে। হিসাব মিলিয়ে দেখো: "Money in" (80,231.50) থেকে "Money out" (9,550) বাদ দিলে ঠিক ব্যালেন্স 70,681.50 পাওয়া যায়; স্টেটমেন্ট ব্যালেন্সের সাথে মিলে গেলে বোঝা যায় কোনো লেনদেন হারায়নি।

---

## Exercise 3: Fund Transfer

### New classes

**`TransferService.java`**

```java
// =============================================================
// Project 01 · Bank Management System (Exercise 3 solution)
// TransferService.java: moves money from one account to another
// =============================================================

public class TransferService {

    private final Bank bank;
    private int completedTransfers = 0;

    public TransferService(Bank bank) {
        if (bank == null) {
            throw new IllegalArgumentException("Bank cannot be null.");
        }
        this.bank = bank;
    }

    // The ORDER of the steps is the whole lesson:
    // check everything first, take the money out, and only then put it in.
    public void transfer(String fromNumber, String toNumber, double amount)
            throws InsufficientBalanceException {

        // 1) Check the amount (with our own, clearer message)
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero.");
        }

        // 2) Find BOTH accounts before any money moves. If either number
        //    is wrong, findAccount() throws and nothing has changed yet.
        Account from = bank.findAccount(fromNumber);
        Account to = bank.findAccount(toNumber);

        // 3) Same object? (== compares the objects themselves, which is
        //    what we want: " acc-1001" and "ACC-1001" find the SAME object)
        if (from == to) {
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        }

        // 4) Take the money out FIRST. If the sender can't afford it,
        //    withdraw() throws InsufficientBalanceException, Java leaves this
        //    method at once, and step 5 never runs: no money is created.
        from.withdraw(amount, "Transfer to " + to.getAccountNumber());

        // 5) Only now put it in
        to.deposit(amount, "Transfer from " + from.getAccountNumber());
        completedTransfers++;
    }

    public int getCompletedTransfers() {
        return completedTransfers;
    }
}
```

**`Exercise3.java`**

```java
// =============================================================
// Project 01 · Bank Management System (Exercise 3 solution)
// Exercise3.java: tests TransferService
//
// How to run (from the project folder):
//   java Exercise3.java
// =============================================================

public class Exercise3 {

    public static void main(String[] args) {
        Bank bank = new Bank("Java Bank Ltd.");
        bank.openSavingsAccount("Rahim Uddin", 5000);             // ACC-1001
        bank.openSavingsAccount("Sabbir Hossain Robin", 20000);   // ACC-1002
        bank.openCurrentAccount("Karim Traders", 15000);          // ACC-1003
        TransferService service = new TransferService(bank);

        double totalBefore = bank.getTotalBalance();
        printBalances(bank);

        tryTransfer(service, "ACC-1001", "ACC-1002", 3000);    // OK
        tryTransfer(service, "ACC-1001", "ACC-1002", 1500);    // Rahim must keep Tk 1,000
        tryTransfer(service, "acc-1003", "ACC-1001", 20000);   // OK: Karim uses his overdraft
        tryTransfer(service, "ACC-1002", "ACC-9999", 1000);    // unknown receiver
        tryTransfer(service, "ACC-1002", " acc-1002 ", 500);   // same account
        tryTransfer(service, "ACC-1002", "ACC-1001", -100);    // bad amount

        System.out.println();
        printBalances(bank);
        System.out.printf("Total before: Tk %,.2f | Total after: Tk %,.2f%n",
                totalBefore, bank.getTotalBalance());
        System.out.println("Completed transfers: " + service.getCompletedTransfers());

        System.out.println();
        System.out.println("Statement of ACC-1001:");
        for (Transaction t : bank.findAccount("ACC-1001").getTransactions()) {
            System.out.println("  " + t);
        }
    }

    // Answers to "think about it":
    // 1) Deposit first, withdraw second: if the withdrawal then failed (not enough
    //    money), the receiver would already have money that never left the sender.
    //    The bank would have CREATED money. Withdrawing first is safe, because a
    //    failed withdrawal changes nothing.
    // 2) Finding the receiver only after the withdrawal: with a wrong receiver number,
    //    the money would already be gone from the sender and have nowhere to go.
    //    So every check comes BEFORE the first change.

    // Tries one transfer and reports the result. Two kinds of problem
    // can happen, so there are two catch blocks.
    private static void tryTransfer(TransferService service, String from, String to, double amount) {
        System.out.printf("Transfer Tk %,.2f from %s to %s: ", amount, from.trim(), to.trim());
        try {
            service.transfer(from, to, amount);
            System.out.println("[OK]");
        } catch (InsufficientBalanceException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void printBalances(Bank bank) {
        for (Account account : bank.getAllAccounts()) {
            System.out.println(account);
        }
    }
}
```

### Output

```
ACC-1001  Savings  Rahim Uddin            Tk    5,000.00
ACC-1002  Savings  Sabbir Hossain Robin   Tk   20,000.00
ACC-1003  Current  Karim Traders          Tk   15,000.00
Transfer Tk 3,000.00 from ACC-1001 to ACC-1002: [OK]
Transfer Tk 1,500.00 from ACC-1001 to ACC-1002: [ERROR] Cannot withdraw Tk 1,500.00 from ACC-1001. Available to withdraw: Tk 1,000.00
Transfer Tk 20,000.00 from acc-1003 to ACC-1001: [OK]
Transfer Tk 1,000.00 from ACC-1002 to ACC-9999: [ERROR] No account found with number ACC-9999.
Transfer Tk 500.00 from ACC-1002 to acc-1002: [ERROR] Cannot transfer to the same account.
Transfer Tk -100.00 from ACC-1002 to ACC-1001: [ERROR] Transfer amount must be greater than zero.

ACC-1001  Savings  Rahim Uddin            Tk   22,000.00
ACC-1002  Savings  Sabbir Hossain Robin   Tk   23,000.00
ACC-1003  Current  Karim Traders          Tk   -5,000.00
Total before: Tk 40,000.00 | Total after: Tk 40,000.00
Completed transfers: 2

Statement of ACC-1001:
  T0001  DEPOSIT     Tk   5,000.00  balance Tk   5,000.00  Opening deposit
  T0004  WITHDRAWAL  Tk   3,000.00  balance Tk   2,000.00  Transfer to ACC-1002
  T0007  DEPOSIT     Tk  20,000.00  balance Tk  22,000.00  Transfer from ACC-1003
```

### Explanation

The whole exercise is about the **order of steps**. All the checks (amount, both accounts exist, not the same account) come first, while nothing has changed yet. Then the only step that can still fail for a business reason, the sender's `withdraw()`, runs **before** the deposit. If it throws `InsufficientBalanceException`, Java leaves `transfer()` at once and the deposit line never runs. That is why the failed transfers left every balance untouched, and why the bank's total is Tk 40,000 both before and after: a transfer moves money, it never creates or destroys it.

`from == to` compares the two **objects**, not the typed text. `"ACC-1002"` and `" acc-1002 "` are different strings, but `findAccount()` cleans both and returns the same `Account` object, so `==` correctly says "same account". The method doesn't catch `InsufficientBalanceException` itself; it declares `throws` and lets the caller decide what to tell the customer, exactly like `Bank.withdraw()`.

The transfer from Karim's current account works even though he only has Tk 15,000, because his overdraft allows Tk 25,000. `TransferService` didn't need to know that: it just called `withdraw()`, and polymorphism applied the current-account rule. The notes `"Transfer to ACC-1002"` / `"Transfer from ACC-1003"` make Rahim's statement readable without any new code in `Account`.

> **বাংলায়:** পুরো অনুশীলনীটা **ধাপের ক্রম** নিয়ে। সব যাচাই (অঙ্ক, দুটি অ্যাকাউন্ট আছে কিনা, একই অ্যাকাউন্ট কিনা) আগে হয়, যখন এখনো কিছুই বদলায়নি। তারপর যে ধাপটা ব্যবসায়িক কারণে ব্যর্থ হতে পারে, অর্থাৎ প্রেরকের `withdraw()`, সেটা জমার **আগে** চলে। সেটা exception ছুড়লে জাভা সাথে সাথে `transfer()` থেকে বেরিয়ে যায়, জমার লাইন আর চলেই না। এজন্যই ব্যর্থ ট্রান্সফারগুলো কোনো ব্যালেন্স বদলায়নি, আর ব্যাংকের মোট টাকা আগে-পরে Tk 40,000-ই আছে: ট্রান্সফার টাকা সরায় মাত্র, তৈরিও করে না, ধ্বংসও করে না।
>
> `from == to` টাইপ করা লেখা নয়, দুটি **অবজেক্ট** তুলনা করে। `"ACC-1002"` আর `" acc-1002 "` আলাদা String, কিন্তু `findAccount()` দুটোকেই পরিষ্কার করে একই `Account` অবজেক্ট ফেরত দেয়, তাই `==` ঠিকই বলে "একই অ্যাকাউন্ট"। করিমের মাত্র Tk 15,000 থাকলেও Tk 20,000 পাঠানো গেছে, কারণ তার ওভারড্রাফট আছে; `TransferService`-কে সেটা জানতেও হয়নি, শুধু `withdraw()` ডেকেছে, আর polymorphism কারেন্ট অ্যাকাউন্টের নিয়ম প্রয়োগ করেছে।

---

## Exercise 4: ATM with a Daily Limit

### New classes

**`DailyLimitExceededException.java`**

```java
// =============================================================
// Project 01 · Bank Management System (Exercise 4 solution)
// DailyLimitExceededException.java: the ATM's daily limit is used up
// =============================================================

// Checked (extends Exception): a customer hitting the daily limit is a
// normal, everyday event, so the compiler makes every caller handle it.
public class DailyLimitExceededException extends Exception {

    private static final long serialVersionUID = 1L;   // only silences a compiler warning

    private final String accountNumber;
    private final double requestedAmount;
    private final double remainingToday;

    public DailyLimitExceededException(String accountNumber, double requestedAmount, double remainingToday) {
        super(String.format("Daily ATM limit for %s: asked for Tk %,.2f, only Tk %,.2f left today.",
                accountNumber, requestedAmount, remainingToday));
        this.accountNumber = accountNumber;
        this.requestedAmount = requestedAmount;
        this.remainingToday = remainingToday;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getRequestedAmount() {
        return requestedAmount;
    }

    public double getRemainingToday() {
        return remainingToday;
    }
}
```

**`AtmMachine.java`**

```java
// =============================================================
// Project 01 · Bank Management System (Exercise 4 solution)
// AtmMachine.java: an ATM with a note rule and a daily limit
// =============================================================

import java.util.HashMap;
import java.util.Map;

public class AtmMachine {

    public static final double DAILY_LIMIT = 20000.0;   // per account, per day (made up)
    public static final int NOTE_SIZE = 500;            // the ATM only has Tk 500 and Tk 1,000 notes

    private final String location;
    private final Bank bank;

    // account number -> how much it has taken out of THIS ATM today
    private final Map<String, Double> withdrawnToday = new HashMap<>();
    private int day = 1;

    public AtmMachine(String location, Bank bank) {
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Location cannot be empty.");
        }
        if (bank == null) {
            throw new IllegalArgumentException("Bank cannot be null.");
        }
        this.location = location.trim();
        this.bank = bank;
    }

    // Three different problems -> three different exceptions:
    //   IllegalArgumentException      bad amount or unknown account (unchecked)
    //   DailyLimitExceededException   the ATM's own rule (checked)
    //   InsufficientBalanceException  the ACCOUNT's rule (checked, thrown by withdraw())
    public void withdraw(String accountNumber, double amount)
            throws InsufficientBalanceException, DailyLimitExceededException {

        // 1) ATM rule: whole notes only. (NaN % 500 is NaN, so NaN is refused too.)
        if (amount <= 0 || amount % NOTE_SIZE != 0) {
            throw new IllegalArgumentException("This ATM gives Tk 500 and Tk 1,000 notes only. "
                    + "Enter a multiple of 500.");
        }

        // 2) Find the account. We use ITS number as the map key, so
        //    "acc-1001" and "ACC-1001" count against the same limit.
        Account account = bank.findAccount(accountNumber);
        String key = account.getAccountNumber();

        // 3) ATM rule: the daily limit
        double usedToday = withdrawnToday.getOrDefault(key, 0.0);
        double remaining = DAILY_LIMIT - usedToday;
        if (amount > remaining) {
            throw new DailyLimitExceededException(key, amount, remaining);
        }

        // 4) The account's own rule (minimum balance, overdraft limit...).
        //    If this throws, step 5 never runs, so a FAILED withdrawal
        //    does not use up any of today's limit.
        account.withdraw(amount, "ATM withdrawal (" + location + ")");

        // 5) Only after the money has really left the account, count it
        withdrawnToday.put(key, usedToday + amount);
    }

    public double getRemainingToday(String accountNumber) {
        String key = bank.findAccount(accountNumber).getAccountNumber();
        return DAILY_LIMIT - withdrawnToday.getOrDefault(key, 0.0);
    }

    // Midnight: every account gets its full limit back
    public void startNewDay() {
        withdrawnToday.clear();
        day++;
    }

    public int getDay() {
        return day;
    }

    public String getLocation() {
        return location;
    }
}
```

**`Exercise4.java`**

```java
// =============================================================
// Project 01 · Bank Management System (Exercise 4 solution)
// Exercise4.java: tests AtmMachine and DailyLimitExceededException
//
// How to run (from the project folder):
//   java Exercise4.java
// =============================================================

public class Exercise4 {

    public static void main(String[] args) {
        Bank bank = new Bank("Java Bank Ltd.");
        bank.openSavingsAccount("Sabbir Hossain Robin", 50000);   // ACC-1001
        bank.openSavingsAccount("Rahim Uddin", 5000);             // ACC-1002
        AtmMachine atm = new AtmMachine("Dhanmondi", bank);

        System.out.println("=== Day " + atm.getDay() + " at the " + atm.getLocation() + " ATM ===");
        tryWithdraw(atm, "ACC-1001", 7500);
        tryWithdraw(atm, "ACC-1001", 1250);    // not a multiple of 500
        tryWithdraw(atm, "acc-1001", 15000);   // same account, over today's limit
        tryWithdraw(atm, "ACC-1001", 12500);   // exactly what is left
        tryWithdraw(atm, "ACC-1002", 4500);    // Rahim must keep Tk 1,000
        tryWithdraw(atm, "ACC-7777", 1000);    // unknown account
        System.out.printf("Rahim can still take Tk %,.2f today (the failed try did not count).%n",
                atm.getRemainingToday("ACC-1002"));

        atm.startNewDay();
        System.out.println();
        System.out.println("=== Day " + atm.getDay() + " ===");
        tryWithdraw(atm, "ACC-1001", 5000);

        System.out.println();
        System.out.println("Statement of ACC-1001:");
        for (Transaction t : bank.findAccount("ACC-1001").getTransactions()) {
            System.out.println("  " + t);
        }
    }

    // One catch block per kind of problem. The two checked exceptions come
    // first; IllegalArgumentException (unchecked) catches the rest.
    private static void tryWithdraw(AtmMachine atm, String accountNumber, double amount) {
        System.out.printf("%s wants Tk %,.2f: ", accountNumber, amount);
        try {
            atm.withdraw(accountNumber, amount);
            System.out.printf("[OK] Left today: Tk %,.2f%n", atm.getRemainingToday(accountNumber));
        } catch (DailyLimitExceededException e) {
            System.out.println("[LIMIT] " + e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println("[BALANCE] " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
}
```

### Output

```
=== Day 1 at the Dhanmondi ATM ===
ACC-1001 wants Tk 7,500.00: [OK] Left today: Tk 12,500.00
ACC-1001 wants Tk 1,250.00: [ERROR] This ATM gives Tk 500 and Tk 1,000 notes only. Enter a multiple of 500.
acc-1001 wants Tk 15,000.00: [LIMIT] Daily ATM limit for ACC-1001: asked for Tk 15,000.00, only Tk 12,500.00 left today.
ACC-1001 wants Tk 12,500.00: [OK] Left today: Tk 0.00
ACC-1002 wants Tk 4,500.00: [BALANCE] Cannot withdraw Tk 4,500.00 from ACC-1002. Available to withdraw: Tk 4,000.00
ACC-7777 wants Tk 1,000.00: [ERROR] No account found with number ACC-7777.
Rahim can still take Tk 20,000.00 today (the failed try did not count).

=== Day 2 ===
ACC-1001 wants Tk 5,000.00: [OK] Left today: Tk 15,000.00

Statement of ACC-1001:
  T0001  DEPOSIT     Tk  50,000.00  balance Tk  50,000.00  Opening deposit
  T0003  WITHDRAWAL  Tk   7,500.00  balance Tk  42,500.00  ATM withdrawal (Dhanmondi)
  T0004  WITHDRAWAL  Tk  12,500.00  balance Tk  30,000.00  ATM withdrawal (Dhanmondi)
  T0005  WITHDRAWAL  Tk   5,000.00  balance Tk  25,000.00  ATM withdrawal (Dhanmondi)
```

### Explanation

The ATM adds **its own** rules on top of the account's rules, and each kind of problem has its own exception. A wrong amount or an unknown account is a mistake (`IllegalArgumentException`, unchecked). Hitting the daily limit is a normal event, so it gets a custom **checked** exception, `DailyLimitExceededException`, that carries `getRemainingToday()`. Not having enough money is still the account's business: `account.withdraw()` throws the existing `InsufficientBalanceException`, and the ATM just passes it on with `throws`. The runner's three `catch` blocks show the three outcomes with three labels.

Two details make the ATM correct. First, the map key is `account.getAccountNumber()`, not the text the customer typed, so `acc-1001` and `ACC-1001` count against **one** limit (that's why the Tk 15,000 request was refused: only 12,500 was left). Second, the amount is added to today's total only **after** `account.withdraw()` succeeds. Rahim's Tk 4,500 attempt failed inside `withdraw()`, so step 5 never ran, and he still has his full Tk 20,000 for today. `startNewDay()` clears the map, which is why Robin can withdraw again on day 2.

`amount % NOTE_SIZE != 0` uses the remainder operator on a `double`: 1,250 % 500 is 250, so it's refused; 12,500 % 500 is 0, so it's fine. As a bonus, `NaN % 500` is `NaN`, which is "not equal to 0", so `NaN` is refused too.

> **বাংলায়:** ATM অ্যাকাউন্টের নিয়মের ওপরে **নিজের** নিয়ম যোগ করে, আর প্রতিটি সমস্যার জন্য আলাদা exception আছে। ভুল অঙ্ক বা অজানা অ্যাকাউন্ট মানে ভুল (`IllegalArgumentException`, unchecked)। দৈনিক সীমায় পৌঁছানো একটি স্বাভাবিক ঘটনা, তাই এর জন্য নিজের বানানো **checked** exception `DailyLimitExceededException`, যা `getRemainingToday()` তথ্য বহন করে। টাকা কম থাকা এখনো অ্যাকাউন্টের ব্যাপার: `account.withdraw()` আগের `InsufficientBalanceException` ছোড়ে, আর ATM সেটা `throws` দিয়ে সামনে পাঠিয়ে দেয়। Runner-এর তিনটি `catch` ব্লক তিনটি ফলাফল তিনটি লেবেলে দেখায়।
>
> দুটি জিনিস ATM-কে সঠিক রাখে। প্রথমত, map-এর key হলো `account.getAccountNumber()`, কাস্টমারের টাইপ করা লেখা নয়; তাই `acc-1001` আর `ACC-1001` **একই** সীমা থেকে কাটে। দ্বিতীয়ত, আজকের হিসাবে অঙ্ক যোগ হয় শুধু `account.withdraw()` **সফল হওয়ার পরে**; রহিমের Tk 4,500 তোলার চেষ্টা `withdraw()`-এর ভেতরেই ব্যর্থ হয়েছে, তাই তার আজকের পুরো Tk 20,000 সীমা অক্ষত আছে। `startNewDay()` map খালি করে দেয়, তাই দ্বিতীয় দিনে রবিন আবার টাকা তুলতে পারে। `amount % NOTE_SIZE != 0`-এ ভাগশেষ দিয়ে দেখা হয় অঙ্কটা 500-এর গুণিতক কিনা; বাড়তি সুবিধা হিসেবে `NaN % 500` হলো `NaN`, যা 0-এর সমান নয়, তাই `NaN`-ও বাতিল হয়।

---

## Exercise 5: Fixed Deposit Account

### New classes

**`FixedDepositAccount.java`**

```java
// =============================================================
// Project 01 · Bank Management System (Exercise 5 solution)
// FixedDepositAccount.java: money locked for a term, at a higher rate
// =============================================================

// An FD IS-A Account (extends) and earns interest (implements InterestBearing),
// so Bank.addMonthlyInterestToAll() pays it without any change to Bank.
public class FixedDepositAccount extends Account implements InterestBearing {

    public static final double MINIMUM_DEPOSIT = 10000.0;
    public static final double ANNUAL_INTEREST_RATE = 0.09;   // 9% per year (made up)

    private final int termMonths;        // 3, 6 or 12
    private int monthsHeld = 0;          // how many monthly interest runs it has seen
    private double interestEarned = 0;   // total interest added so far
    private boolean brokenEarly = false; // true after breakEarly()

    public FixedDepositAccount(String holderName, double deposit, int termMonths) {
        // minimumDepositFor() runs BEFORE Account's constructor, because it is
        // part of the super(...) call. So a wrong term is refused before an
        // account number is taken.
        super(holderName, deposit, minimumDepositFor(termMonths));
        this.termMonths = termMonths;
    }

    // Validates the term and returns the minimum deposit.
    // static: it runs before the object exists, so it can't use any field.
    private static double minimumDepositFor(int termMonths) {
        if (termMonths != 3 && termMonths != 6 && termMonths != 12) {
            throw new IllegalArgumentException("Term must be 3, 6 or 12 months.");
        }
        return MINIMUM_DEPOSIT;
    }

    // ---------- the two abstract methods from Account ----------

    // Locked: nothing can be withdrawn until the FD matures (or is broken).
    // Account.withdraw() asks this method, so we never touch withdraw() itself.
    @Override
    public double getAvailableToWithdraw() {
        return (isMatured() || brokenEarly) ? getBalance() : 0;
    }

    @Override
    public String getAccountType() {
        return "Fixed";
    }

    // ---------- the InterestBearing contract ----------

    @Override
    public double getAnnualInterestRate() {
        return ANNUAL_INTEREST_RATE;
    }

    // Called once a month by Bank.addMonthlyInterestToAll().
    // A matured or broken FD earns nothing more.
    @Override
    public double addMonthlyInterest() {
        if (isMatured() || brokenEarly) {
            return 0;
        }
        monthsHeld++;
        double interest = Math.round(getBalance() * ANNUAL_INTEREST_RATE / 12 * 100) / 100.0;
        addInterest(interest);                                         // protected, from Account
        interestEarned = Math.round((interestEarned + interest) * 100) / 100.0;
        return interest;
    }

    // ---------- FD-only methods ----------

    public boolean isMatured() {
        return monthsHeld >= termMonths;
    }

    public int getMonthsLeft() {
        return Math.max(0, termMonths - monthsHeld);
    }

    public int getTermMonths() {
        return termMonths;
    }

    public double getInterestEarned() {
        return interestEarned;
    }

    // Closes the FD before it matures. Penalty: all interest earned is lost.
    // Returns the amount paid to the customer.
    public double breakEarly() {
        if (isMatured()) {
            throw new IllegalStateException(getAccountNumber()
                    + " has already matured. Withdraw normally: there is no penalty.");
        }
        if (brokenEarly) {
            throw new IllegalStateException(getAccountNumber() + " has already been closed.");
        }
        brokenEarly = true;   // unlock: getAvailableToWithdraw() now returns the balance
        try {
            if (interestEarned > 0) {
                withdraw(interestEarned, "Penalty: interest lost");
            }
            double payout = getBalance();
            withdraw(payout, "FD broken early");
            return payout;
        } catch (InsufficientBalanceException e) {
            // Can't happen: we unlocked the whole balance above. withdraw() still
            // declares the checked exception, so we must handle it. Turning it into
            // an unchecked exception says "this would be a bug in our code".
            throw new IllegalStateException("Unexpected: " + e.getMessage(), e);
        }
    }
}
```

**`Exercise5.java`**

```java
// =============================================================
// Project 01 · Bank Management System (Exercise 5 solution)
// Exercise5.java: tests FixedDepositAccount
//
// How to run (from the project folder):
//   java Exercise5.java
// =============================================================

public class Exercise5 {

    public static void main(String[] args) {
        Bank bank = new Bank("Java Bank Ltd.");
        bank.openSavingsAccount("Rahim Uddin", 20000);                             // ACC-1001
        FixedDepositAccount robinFd = new FixedDepositAccount("Sabbir Hossain Robin", 100000, 3);
        FixedDepositAccount karimFd = new FixedDepositAccount("Karim Traders", 50000, 6);
        bank.addAccount(robinFd);                                                  // ACC-1002
        bank.addAccount(karimFd);                                                  // ACC-1003

        // 1) Validation: wrong deposit, wrong term
        try {
            new FixedDepositAccount("Sadia Islam", 5000, 3);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        try {
            new FixedDepositAccount("Sadia Islam", 20000, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        System.out.println("Accounts opened: " + Account.getTotalAccountsOpened()
                + " (the refused FDs did not use up a number)");

        // 2) The money is locked: the existing withdraw() refuses it
        try {
            bank.withdraw("ACC-1002", 1000);
        } catch (InsufficientBalanceException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // 3) Four months pass. Bank's interest loop pays savings AND FDs.
        System.out.println();
        for (int month = 1; month <= 4; month++) {
            double paid = bank.addMonthlyInterestToAll();
            System.out.printf("Month %d: bank paid Tk %,.2f | Robin's FD: %d month(s) left, matured: %b%n",
                    month, paid, robinFd.getMonthsLeft(), robinFd.isMatured());
        }

        // 4) Robin's FD has matured: take everything out with the normal withdraw()
        System.out.println();
        try {
            double amount = robinFd.getBalance();
            robinFd.withdraw(amount, "FD matured: paid out");
            System.out.printf("[OK] Robin collected Tk %,.2f (interest earned: Tk %,.2f)%n",
                    amount, robinFd.getInterestEarned());
        } catch (InsufficientBalanceException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // 5) Karim needs his money after only 4 of his 6 months
        System.out.printf("Karim breaks his FD early. Interest he loses: Tk %,.2f%n", karimFd.getInterestEarned());
        double payout = karimFd.breakEarly();
        System.out.printf("[OK] Karim received Tk %,.2f%n", payout);

        // 6) Breaking a matured FD makes no sense
        try {
            robinFd.breakEarly();
        } catch (IllegalStateException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // 7) The statements tell the whole story
        System.out.println();
        System.out.println("Statement of ACC-1003 (Karim's FD):");
        for (Transaction t : karimFd.getTransactions()) {
            System.out.println("  " + t);
        }
        System.out.println();
        for (Account account : bank.getAllAccounts()) {
            System.out.println(account);
        }

        // Answer to "how could a subclass refuse deposits?" (Option A):
        // keep deposit() final, but let it ask a protected "hook" method first,
        // exactly like withdraw() asks getAvailableToWithdraw():
        //
        //     // in Account
        //     protected boolean acceptsDeposits() { return true; }   // default: yes
        //
        //     public final void deposit(double amount, String note) {
        //         checkPositive(amount, "Deposit");
        //         if (!acceptsDeposits()) {
        //             throw new IllegalStateException(getAccountType() + " accounts take no deposits.");
        //         }
        //         ...
        //     }
        //
        //     // in FixedDepositAccount: allow only the opening deposit
        //     @Override
        //     protected boolean acceptsDeposits() { return getTransactions().isEmpty(); }
        //
        // The steps stay locked in the parent; the child only answers one question.
    }
}
```

### Output

```
[ERROR] Opening deposit must be at least Tk 10,000.00.
[ERROR] Term must be 3, 6 or 12 months.
Accounts opened: 3 (the refused FDs did not use up a number)
[ERROR] Cannot withdraw Tk 1,000.00 from ACC-1002. Available to withdraw: Tk 0.00

Month 1: bank paid Tk 1,225.00 | Robin's FD: 2 month(s) left, matured: false
Month 2: bank paid Tk 1,233.94 | Robin's FD: 1 month(s) left, matured: false
Month 3: bank paid Tk 1,242.94 | Robin's FD: 0 month(s) left, matured: true
Month 4: bank paid Tk 485.01 | Robin's FD: 0 month(s) left, matured: true

[OK] Robin collected Tk 102,266.92 (interest earned: Tk 2,266.92)
Karim breaks his FD early. Interest he loses: Tk 1,516.96
[OK] Karim received Tk 50,000.00
[ERROR] ACC-1002 has already matured. Withdraw normally: there is no penalty.

Statement of ACC-1003 (Karim's FD):
  T0003  DEPOSIT     Tk  50,000.00  balance Tk  50,000.00  Opening deposit
  T0006  INTEREST    Tk     375.00  balance Tk  50,375.00  Monthly interest
  T0009  INTEREST    Tk     377.81  balance Tk  50,752.81  Monthly interest
  T0012  INTEREST    Tk     380.65  balance Tk  51,133.46  Monthly interest
  T0014  INTEREST    Tk     383.50  balance Tk  51,516.96  Monthly interest
  T0016  WITHDRAWAL  Tk   1,516.96  balance Tk  50,000.00  Penalty: interest lost
  T0017  WITHDRAWAL  Tk  50,000.00  balance Tk       0.00  FD broken early

ACC-1001  Savings  Rahim Uddin            Tk   20,403.01
ACC-1002  Fixed    Sabbir Hossain Robin   Tk        0.00
ACC-1003  Fixed    Karim Traders          Tk        0.00
```

### Explanation

`FixedDepositAccount` plugs into **two** existing systems at once. Because it `extends Account`, the bank can hold it and `withdraw()` works on it. Because it `implements InterestBearing`, `Bank.addMonthlyInterestToAll()` pays it: in month 1 the bank paid 100 (Rahim) + 750 (Robin) + 375 (Karim) = 1,225 without one changed line in `Bank`. The lock is just the answer to the one question `withdraw()` asks: `getAvailableToWithdraw()` returns 0 until the FD matures, so the existing withdrawal code refuses with "Available to withdraw: Tk 0.00".

**The constructor trick.** `super(...)` must be the first statement, so you can't write an `if` before it. But the arguments **inside** `super(...)` are evaluated first, so `super(holderName, deposit, minimumDepositFor(termMonths))` runs the term check before `Account`'s constructor takes a number. That's why both refused FDs left `Account.getTotalAccountsOpened()` at 3. The helper has to be `static`, because the object isn't ready yet. (Java 25 also allows plain statements before `super(...)`, as long as they don't use `this`, but the static-helper trick works in every Java version, including the one in your university lab.)

**Interest and maturity.** Each call to `addMonthlyInterest()` counts one month. After 3 months Robin's FD has matured: it earns nothing more, which is why the bank paid much less in month 4 (only Rahim 101.51 + Karim 383.50 = 485.01). Its interest is compounded monthly (750 + 755.63 + 761.29 = 2,266.92), and the **normal** `withdraw()` now pays out everything, because `getAvailableToWithdraw()` returns the whole balance.

**Breaking early.** `breakEarly()` sets `brokenEarly = true` first, which unlocks the balance, then withdraws the interest as a penalty and pays out the rest. Karim gets back exactly his Tk 50,000 and the statement shows both steps. `withdraw()` declares `InsufficientBalanceException`, which can't happen here, so the method catches it and turns it into an `IllegalStateException` ("this would be a bug"). Callers of `breakEarly()` therefore need no `try`/`catch`. `interestEarned` is rounded to paisa after every addition, so the penalty is exactly 1,516.96 and the final balance is exactly 0.00 (without the rounding, `double` arithmetic could leave something like 0.0000000001).

**About the "think about it" question:** the answer is in the comment at the end of `Exercise5.java`. In short: keep `deposit()` final, and let it ask a `protected` "hook" method such as `acceptsDeposits()` (default `true`), the same way `withdraw()` asks `getAvailableToWithdraw()`. The FD overrides it to allow only the opening deposit. One warning: the opening deposit happens **inside** `Account`'s constructor, before `FixedDepositAccount`'s own fields are set, so the hook may only use the parent's state, as `getTransactions().isEmpty()` does. (This hook version was tested in a copy of the project: the FD opens normally, and a later `deposit(500)` is refused with `Fixed accounts take no deposits.`)

> **বাংলায়:** `FixedDepositAccount` একসাথে **দুটি** বিদ্যমান ব্যবস্থায় যুক্ত হয়। `extends Account` থাকায় ব্যাংক এটা রাখতে পারে আর `withdraw()` এর ওপর কাজ করে; `implements InterestBearing` থাকায় `Bank.addMonthlyInterestToAll()` একে সুদ দেয়। প্রথম মাসে ব্যাংক 100 (রহিম) + 750 (রবিন) + 375 (করিম) = 1,225 দিয়েছে, `Bank`-এর একটি লাইনও না বদলে। টাকা আটকে রাখার পুরো ব্যবস্থাটা আসলে `withdraw()`-এর একটি প্রশ্নের উত্তর মাত্র: মেয়াদ শেষ না হওয়া পর্যন্ত `getAvailableToWithdraw()` 0 ফেরত দেয়।
>
> **কনস্ট্রাক্টরের কৌশল:** `super(...)` প্রথম statement হতে হবে, তাই এর আগে `if` লেখা যায় না। কিন্তু `super(...)`-এর বন্ধনীর **ভেতরের** argument আগে হিসাব হয়, তাই `minimumDepositFor(termMonths)` মেয়াদ যাচাই করে ফেলে `Account` নম্বর নেওয়ার আগেই; এজন্যই বাতিল হওয়া দুটি FD-র পরেও মোট অ্যাকাউন্ট 3। Helper মেথডটা `static` হতে হবে, কারণ তখনো অবজেক্ট তৈরি হয়নি। (Java 25-এ `this` ব্যবহার না করলে `super(...)`-এর আগে সাধারণ statement লেখারও সুযোগ আছে, কিন্তু static helper-এর কৌশলটা সব জাভা সংস্করণে চলে, তোমার বিশ্ববিদ্যালয়ের ল্যাবেরটাতেও।)
>
> **সুদ আর মেয়াদপূর্তি:** প্রতিবার `addMonthlyInterest()` ডাকলে এক মাস গোনা হয়। ৩ মাস পর রবিনের FD-র মেয়াদ শেষ; তখন আর সুদ যোগ হয় না, তাই চতুর্থ মাসে ব্যাংক অনেক কম দিয়েছে। মেয়াদ শেষ হলে **সাধারণ** `withdraw()` দিয়েই পুরো টাকা তোলা যায়। **আগে ভাঙা:** `breakEarly()` প্রথমে `brokenEarly = true` করে টাকা খুলে দেয়, তারপর অর্জিত সুদ জরিমানা হিসেবে কেটে বাকিটা ফেরত দেয়; করিম ঠিক তার Tk 50,000 ফেরত পেয়েছে। এখানে `InsufficientBalanceException` ঘটতেই পারে না, তাই মেথডের ভেতরেই সেটা ধরে `IllegalStateException`-এ রূপান্তর করা হয়েছে, ফলে caller-কে `try`/`catch` লিখতে হয় না। প্রতিবার যোগ করার পর `interestEarned` পয়সা পর্যন্ত রাউন্ড করা হয়, তাই শেষ ব্যালেন্স ঠিক 0.00 আসে।
>
> **"ভেবে দেখো" প্রশ্নের উত্তর** `Exercise5.java`-র শেষের কমেন্টে আছে। সংক্ষেপে: `deposit()` `final`-ই থাকবে, কিন্তু এটা আগে একটি `protected` "hook" মেথড (যেমন `acceptsDeposits()`, default `true`) জিজ্ঞেস করবে, ঠিক যেমন `withdraw()` জিজ্ঞেস করে `getAvailableToWithdraw()`। FD সেটা override করে শুধু প্রথম জমাটা অনুমোদন করবে। একটি সতর্কতা: প্রথম জমা হয় `Account`-এর কনস্ট্রাক্টরের **ভেতরে**, `FixedDepositAccount`-এর নিজের field তৈরির আগেই; তাই hook শুধু parent-এর অবস্থা ব্যবহার করতে পারবে, যেমন `getTransactions().isEmpty()`। (এই hook সংস্করণটা প্রজেক্টের একটি কপিতে পরীক্ষা করা হয়েছে: FD স্বাভাবিকভাবে খোলে, আর পরে `deposit(500)` দিলে `Fixed accounts take no deposits.` বলে বাতিল হয়।)

---

## What these five exercises taught

| Exercise | Main idea |
|---|---|
| 1 · Student Account | A new subclass plugs into `Bank` with **zero** changes (inheritance + polymorphism) |
| 2 · Mini Statement | A utility class with `static` methods; streams over a read-only list |
| 3 · Fund Transfer | Check everything first, change state last; a failed step changes nothing |
| 4 · ATM | A custom checked exception, a `HashMap` of state, one `catch` per kind of problem |
| 5 · Fixed Deposit | A class that extends **and** implements; validating before `super(...)`; wrapping an impossible checked exception |

> **বাংলায়:** পাঁচটি অনুশীলনীর মূল শিক্ষা এক নজরে: (১) নতুন subclass `Bank`-এ কোনো পরিবর্তন ছাড়াই যুক্ত হয়; (২) `static` মেথডের utility ক্লাস আর read-only লিস্টের ওপর stream; (৩) আগে সব যাচাই, পরে অবস্থা বদলানো, যাতে ব্যর্থ ধাপ কিছুই না বদলায়; (৪) নিজের checked exception, `HashMap`-এ অবস্থা রাখা, আর প্রতিটি সমস্যার জন্য আলাদা `catch`; (৫) একসাথে extend আর implement করা ক্লাস, `super(...)`-এর আগে যাচাই, আর যে checked exception ঘটতেই পারে না তাকে unchecked-এ রূপান্তর করা। এবার আমাকে বলো **"I finished the Bank Management System exercises"**, আমি তোমার কোড রিভিউ করব।
