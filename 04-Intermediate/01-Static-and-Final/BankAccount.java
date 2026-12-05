// =============================================================
// BankAccount.java (used by Main.java)
// One bank account. Shows: static variables, a static block,
// static methods, final fields, a final method and constants.
// =============================================================

public class BankAccount {

    // ---------- static final: constants shared by ALL accounts ----------
    // UPPER_SNAKE_CASE names tell every reader "this never changes".
    public static final String BANK_NAME = "Shapla Bank";
    public static final double MIN_BALANCE = 500.0;   // must always stay in the account

    // ---------- static variables: ONE copy, shared by ALL accounts ----------
    private static int totalAccounts;        // how many accounts have been opened
    private static int nextAccountNumber;    // the number the NEXT account will get
    private static double interestRate;      // yearly interest rate, same for everyone

    // ---------- static block: runs ONCE, when the class is first used ----------
    static {
        totalAccounts = 0;
        nextAccountNumber = 1001;
        interestRate = 0.04;                 // 4% per year
        System.out.println("[static block] BankAccount class loaded. Interest rate: "
                + (interestRate * 100) + "%");
    }

    // ---------- instance variables: EACH account has its own ----------
    private final int accountNumber;         // final: set once in the constructor, never changes
    private final String holderName;         // final: an account never changes its owner
    private double balance;                  // NOT final: changes with every transaction

    public BankAccount(String holderName, double openingDeposit) {
        this.accountNumber = nextAccountNumber;   // give this account the next free number
        nextAccountNumber++;                      // shared: the next account gets a new number
        this.holderName = holderName;
        this.balance = openingDeposit;
        totalAccounts++;                          // shared counter goes up by one
    }

    // ---------- instance methods: work on ONE particular account ----------

    public void deposit(double amount) {
        // An instance method may call a static method: no problem.
        if (!isValidAmount(amount)) {
            System.out.println("Deposit refused: " + amount + " is not a valid amount.");
            return;
        }
        balance = balance + amount;
        System.out.println(holderName + " deposited " + amount + ". New balance: " + balance);
    }

    public void withdraw(double amount) {
        if (!isValidAmount(amount)) {
            System.out.println("Withdrawal refused: " + amount + " is not a valid amount.");
            return;
        }
        // The constant MIN_BALANCE protects the bank's rule.
        if (balance - amount < MIN_BALANCE) {
            System.out.println("Withdrawal of " + amount + " refused for " + holderName
                    + ": balance cannot go below " + MIN_BALANCE + ".");
            return;
        }
        balance = balance - amount;
        System.out.println(holderName + " withdrew " + amount + ". New balance: " + balance);
    }

    public double calculateYearlyInterest() {
        // An instance method can read a static field (interestRate)
        // AND its own instance field (balance).
        return balance * interestRate;
    }

    // final method: a subclass (for example a future SavingsAccount)
    // may NOT override this, so every statement looks the same.
    public final void printStatement() {
        System.out.println("[" + BANK_NAME + "] Account " + accountNumber
                + " | " + holderName + " | Balance: " + balance);
    }

    // Getters (no setters for accountNumber and holderName: they are final)
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // ---------- static methods: belong to the CLASS, no object needed ----------

    public static int getTotalAccounts() {
        return totalAccounts;
    }

    public static double getInterestRate() {
        return interestRate;
    }

    public static void setInterestRate(double newRate) {
        // A static method CAN use static fields...
        interestRate = newRate;
        // ...but it can NOT use instance fields. Writing "balance" here
        // is a compile error: there is no particular account ("this")
        // whose balance Java could read.
    }

    // A small utility method: it only needs its parameter, not an account.
    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java BankAccount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: BankAccount
 *
 *  That is NOT a bug. BankAccount is a blueprint with no main() method.
 *  Notice that even its static block does not print anything here: the
 *  static block runs only when a program actually USES the class.
 *  Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। BankAccount একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। খেয়াল করো, এখানে static block-এর লাইনও ছাপা হয় না; কোনো
 *  প্রোগ্রাম ক্লাসটা ব্যবহার করলে তবেই static block চলে। Main.java এটা
 *  ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  The static block (once, at the first use of the class) prints:
 *     [static block] BankAccount class loaded. Interest rate: 4.0%
 *
 *  rahim.printStatement(), robin.printStatement(),
 *  tanvir.printStatement() print:
 *     [Shapla Bank] Account 1001 | Rahim Uddin | Balance: 5000.0
 *     [Shapla Bank] Account 1002 | Sabbir Hossain Robin | Balance: 12000.0
 *     [Shapla Bank] Account 1003 | Tanvir Ahmed | Balance: 800.0
 *
 *  rahim.deposit(1500.0)    prints:
 *     Rahim Uddin deposited 1500.0. New balance: 6500.0
 *  robin.withdraw(2000.0)  prints:
 *     Sabbir Hossain Robin withdrew 2000.0. New balance: 10000.0
 *  tanvir.withdraw(500.0)   prints:
 *     Withdrawal of 500.0 refused for Tanvir Ahmed: balance cannot go below 500.0.
 *  rahim.deposit(-200.0)    prints:
 *     Deposit refused: -200.0 is not a valid amount.
 *
 *  Everything else prints NOTHING. The constructor sets up the account;
 *  getTotalAccounts() returns 3, calculateYearlyInterest() returns
 *  260.0 / 400.0 / 32.0 (later 325.0 / 500.0 / 40.0), isValidAmount()
 *  returns true or false, and setInterestRate() only changes a field.
 *  Main prints those values itself (for example "Total accounts: 3").
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. static = ONE copy for the whole class (totalAccounts,
 *     nextAccountNumber, interestRate). Instance field = one copy per
 *     object (accountNumber, holderName, balance). That is why all
 *     accounts share one counter but each has its own balance.
 *     বাংলায়: static মানে পুরো ক্লাসের জন্য একটাই কপি। instance field
 *     মানে প্রতিটি অবজেক্টের নিজের কপি। তাই কাউন্টার সবার এক, কিন্তু
 *     ব্যালান্স প্রত্যেকের আলাদা।
 *
 *  2. A static method can NOT use an instance field. If you write
 *     balance = 0;  inside setInterestRate(), you get:
 *         error: non-static variable balance cannot be referenced from a static context
 *     A static method has no "this" object, so Java does not know WHOSE
 *     balance you mean. (The opposite is fine: deposit() calls the
 *     static isValidAmount().)
 *     বাংলায়: static মেথড instance field ব্যবহার করতে পারে না, কারণ
 *     সেখানে কোনো নির্দিষ্ট অবজেক্ট (this) নেই; Java জানে না কার
 *     balance। উল্টোটা চলে: instance মেথড static মেথড ডাকতে পারে।
 *
 *  3. accountNumber and holderName are final: the constructor gives them
 *     a value once, and there are no setters. printStatement() is a
 *     final METHOD: a child class may not override it.
 *     বাংলায়: accountNumber আর holderName final, কনস্ট্রাক্টরে একবারই
 *     মান পায়, তাই এদের setter নেই। printStatement() final মেথড, কোনো
 *     child class এটা override করতে পারবে না।
 *
 *  4. The withdraw() message shows "500.0", not "500", because
 *     MIN_BALANCE is a double. A double always prints with a decimal
 *     point.
 *     বাংলায়: MIN_BALANCE একটা double, তাই "500" না দেখিয়ে "500.0"
 *     দেখায়।
 */
