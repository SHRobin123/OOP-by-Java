// =============================================================
// Project 01 · Bank Management System
// Account.java: the abstract parent class of every bank account
// =============================================================

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// "abstract": nobody can create a plain Account, only a SavingsAccount or a
// CurrentAccount. Account holds everything the account types have in common
// and leaves the differences (the withdrawal rule, the type label) to them.
public abstract class Account {

    // ---------- static: shared by ALL accounts (belongs to the class) ----------
    private static final int FIRST_ACCOUNT_NUMBER = 1001;
    private static int nextAccountNumber = FIRST_ACCOUNT_NUMBER;

    // ---------- instance fields: every account has its own copy ----------
    private final String accountNumber;   // final: never changes once given
    private final String holderName;
    private double balance;               // private: changes ONLY through the methods below
    private final List<Transaction> transactions = new ArrayList<>();

    // protected: only subclasses (SavingsAccount, CurrentAccount) call this.
    // Each subclass passes its own minimum opening deposit.
    protected Account(String holderName, double openingDeposit, double minimumOpeningDeposit) {
        // 1) Validate everything FIRST ...
        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Holder name cannot be empty.");
        }
        if (!Double.isFinite(openingDeposit) || openingDeposit < minimumOpeningDeposit) {
            throw new IllegalArgumentException(String.format(
                    "Opening deposit must be at least Tk %,.2f.", minimumOpeningDeposit));
        }
        // 2) ... and only then take a number, so a rejected account
        //    never "uses up" an account number.
        this.holderName = holderName.trim();
        this.accountNumber = generateAccountNumber();

        // 3) The opening deposit is recorded like any other deposit.
        //    (deposit() is final, so it is safe to call from a constructor.)
        if (openingDeposit > 0) {
            deposit(openingDeposit, "Opening deposit");
        }
    }

    // ---------- the static account-number generator ----------

    // Gives "ACC-1001", then "ACC-1002", ... The counter is static because
    // it belongs to the CLASS: one counter for all accounts, so no two
    // accounts can ever get the same number.
    private static String generateAccountNumber() {
        String number = "ACC-" + nextAccountNumber;
        nextAccountNumber++;
        return number;
    }

    // How many accounts have been opened so far (in this run of the program).
    // static method: call it on the class, Account.getTotalAccountsOpened()
    public static int getTotalAccountsOpened() {
        return nextAccountNumber - FIRST_ACCOUNT_NUMBER;
    }

    // ---------- deposit: two overloaded versions ----------

    // Overloading: same method name, different parameter lists.
    // This short version uses a default note.
    public final void deposit(double amount) {
        deposit(amount, "Cash deposit");
    }

    public final void deposit(double amount, String note) {
        checkPositive(amount, "Deposit");
        balance += amount;
        transactions.add(new Transaction(TransactionType.DEPOSIT, amount, balance, note));
    }

    // ---------- withdraw: two overloaded versions ----------

    public final void withdraw(double amount) throws InsufficientBalanceException {
        withdraw(amount, "Cash withdrawal");
    }

    // final: subclasses can NOT change these steps. They only decide the
    // limit, by overriding getAvailableToWithdraw(). (The parent fixes the
    // steps, the children fill in one rule: the "template method" idea.)
    public final void withdraw(double amount, String note) throws InsufficientBalanceException {
        checkPositive(amount, "Withdrawal");
        double available = getAvailableToWithdraw();   // polymorphism: each type answers differently
        if (amount > available) {
            throw new InsufficientBalanceException(accountNumber, amount, available);
        }
        balance -= amount;
        transactions.add(new Transaction(TransactionType.WITHDRAWAL, amount, balance, note));
    }

    // ---------- for subclasses only ----------

    // Lets an interest-earning subclass add interest to the balance.
    // protected: the outside world cannot "add interest" whenever it likes.
    protected final void addInterest(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Interest cannot be negative.");
        }
        if (amount == 0) {
            return;   // nothing to add, so no transaction is recorded
        }
        balance += amount;
        transactions.add(new Transaction(TransactionType.INTEREST, amount, balance, "Monthly interest"));
    }

    // ---------- abstract methods: every subclass MUST write these ----------

    // The most money that can be taken out right now
    public abstract double getAvailableToWithdraw();

    // A short label such as "Savings" or "Current"
    public abstract String getAccountType();

    // ---------- getters (no setters for balance: use deposit/withdraw) ----------

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // Returns a READ-ONLY view of the history: callers can read it,
    // but add(), remove() or clear() on it throw an exception.
    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    // ---------- helpers ----------

    // Rejects 0, negative numbers, NaN and Infinity
    private static void checkPositive(double amount, String action) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(action + " amount must be greater than zero.");
        }
    }

    // One table row, for example:
    // ACC-1001  Savings  Rahim Uddin            Tk    5,000.00
    @Override
    public String toString() {
        return String.format("%-9s %-8s %-22s Tk %,11.2f",
                accountNumber, getAccountType(), holderName, balance);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Account.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Account
 *
 *  That is NOT a bug. Account is an abstract class with no main()
 *  method; you cannot even create a plain Account object. Run one of the
 *  files that USE it instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Account একটা abstract ক্লাস, এতে main()
 *  নেই; এমনকি সরাসরি Account অবজেক্টও বানানো যায় না। তাই যে ফাইলগুলো
 *  এটা ব্যবহার করে সেগুলো রান করো: java Main.java অথবা java Practice.java।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Account prints NOTHING itself (it has no System.out line). It gives
 *  back data, and Main prints it.
 *
 *  toString() gives one table row; printAccounts() in Main prints it:
 *     ACC-1001  Savings  Rahim Uddin            Tk    5,000.00
 *  getAccountNumber(), getAccountType(), getHolderName() fill this line:
 *     [OK] Opened ACC-1001 (Savings) for Rahim Uddin
 *  deposit(-500) and the constructor throw; Main's catch blocks print:
 *     [ERROR] Deposit amount must be greater than zero.
 *     [ERROR] Opening deposit must be at least Tk 1,000.00.
 *     [ERROR] Holder name cannot be empty.
 *  getTransactions() gives Rahim's history (section 8), for example:
 *     T0001  DEPOSIT     Tk   5,000.00  balance Tk   5,000.00  Opening deposit
 *  Account.getTotalAccountsOpened() returns 4:
 *     Accounts opened so far: 4
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. nextAccountNumber is static: ONE counter for the whole class, so
 *     accounts get ACC-1001, ACC-1002, ... and never the same number.
 *     The constructor validates first and takes a number last, so the
 *     failed openings in section 5 do not use up a number.
 *     বাংলায়: nextAccountNumber static, মানে পুরো ক্লাসের জন্য একটাই
 *     কাউন্টার; তাই দুটো অ্যাকাউন্ট কখনো একই নম্বর পায় না। আগে যাচাই, পরে
 *     নম্বর, তাই বাতিল হওয়া অ্যাকাউন্ট কোনো নম্বর নষ্ট করে না।
 *
 *  2. toString() uses "%,11.2f": commas, 2 decimals, and a width of 11,
 *     so short and long amounts end in the same column:
 *     "Tk    5,000.00" and "Tk   20,000.00".
 *     বাংলায়: "%,11.2f" মানে কমা, ২ দশমিক আর ১১ ঘরের জায়গা; তাই ছোট-বড়
 *     সব অঙ্ক একই কলামে ডানদিকে মিলে যায়।
 *
 *  3. Account is abstract. Writing  new Account("Rahim", 5000, 0)  gives:
 *         error: Account is abstract; cannot be instantiated
 *     Create a SavingsAccount or a CurrentAccount instead.
 *     বাংলায়: abstract ক্লাসের অবজেক্ট বানানো যায় না; SavingsAccount বা
 *     CurrentAccount বানাও।
 *
 *  4. Exam trap: protected means "subclasses AND the same package". All
 *     files here are in one folder (the same package), so even Main
 *     could call addInterest(); javac allows it.
 *     বাংলায়: পরীক্ষার ফাঁদ: protected মানে subclass এবং একই package।
 *     এখানে সব ফাইল একই ফোল্ডারে (একই package), তাই Main-ও addInterest()
 *     কল করতে পারত; javac আটকাত না।
 */
