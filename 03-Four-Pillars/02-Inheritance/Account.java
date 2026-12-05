// =============================================================
// Topic 02: Inheritance (03 · Four Pillars)
// File: Account.java  (the PARENT class, used by Main.java)
//
// Everything every bank account has in common lives here.
// SavingsAccount and CurrentAccount EXTEND this class, so they
// get all of this without writing it again.
// =============================================================

public class Account {

    // ---------- Fields ----------
    private String accountNumber;   // private  : even child classes can't touch it directly
    private String holderName;      // private  : child classes use getHolderName()
    protected double balance;       // protected: child classes can use it directly

    // ---------- Constructor ----------
    public Account(String accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        if (openingBalance < 0) {
            this.balance = 0;
        } else {
            this.balance = openingBalance;
        }
        System.out.println("  [Account constructor] " + accountNumber + " created for " + holderName);
    }

    // ---------- Getters ----------
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // ---------- Behaviour shared by ALL accounts ----------
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit rejected: amount must be positive.");
            return;
        }
        balance = balance + amount;
        System.out.println(accountNumber + ": deposited " + amount + ", balance " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println(accountNumber + ": withdrawal of " + amount + " rejected (balance " + balance + ")");
            return;
        }
        balance = balance - amount;
        System.out.println(accountNumber + ": withdrew " + amount + ", balance " + balance);
    }

    public void displayInfo() {
        System.out.println("Account No.  : " + accountNumber);
        System.out.println("Holder       : " + holderName);
        System.out.println("Balance      : " + balance);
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
 *  That is NOT a bug. Account is a blueprint (the PARENT class) with no
 *  main() method. Main.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Account একটা ব্লুপ্রিন্ট (parent ক্লাস),
 *  এতে main() নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান
 *  করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  The constructor prints once for EVERY account, child accounts too:
 *       [Account constructor] AC-1001 created for Rahim Uddin
 *       [Account constructor] SA-2001 created for Sabbir Hossain Robin
 *       [Account constructor] CA-3001 created for Karim Traders
 *
 *  deposit() (inherited by savings and current) prints:
 *     SA-2001: deposited 2000.0, balance 12000.0
 *     CA-3001: deposited 15000.0, balance 65000.0
 *
 *  withdraw() prints:
 *     AC-1001: withdrew 2800.0, balance 200.0
 *  and, called through super.withdraw(2000) in SavingsAccount:
 *     SA-2001: withdrew 2000.0, balance 10480.0
 *
 *  displayInfo() prints the first 3 lines of EVERY "Account details"
 *  block (for SA-2001 and CA-3001 too, through super.displayInfo()):
 *     Account No.  : AC-1001
 *     Holder       : Rahim Uddin
 *     Balance      : 200.0
 *
 *  getHolderName() prints nothing; it returns "Sabbir Hossain Robin", and Main
 *  prints "Savings holder: Sabbir Hossain Robin".
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "[Account constructor]" appears 3 times, but Main creates only ONE
 *     plain Account. The other two lines come from creating a
 *     SavingsAccount and a CurrentAccount: each child constructor calls
 *     super(...), which runs THIS constructor first.
 *     বাংলায়: Main মাত্র একটা সাধারণ Account বানায়, তবু লাইনটা ৩ বার
 *     আসে। কারণ প্রতিটি child-এর constructor super(...) দিয়ে আগে এই
 *     constructor চালায়।
 *
 *  2. deposit() is written ONCE, here, and used by both children. The
 *     line starts with the account number, so you can see which object
 *     ran it.
 *     বাংলায়: deposit() একবারই লেখা, এখানে; দুই child-ই এটা ব্যবহার
 *     করে। লাইনের শুরুতে account number থাকে, তাই কোন অবজেক্ট সেটা বোঝা যায়।
 *
 *  3. private vs protected: accountNumber and holderName are private, so
 *     the children must use getAccountNumber(). balance is protected,
 *     so the children use it directly. From Main,
 *     savings.accountNumber = "X";  gives:
 *         error: accountNumber has private access in Account
 *     বাংলায়: private field child-ও সরাসরি পায় না, getter লাগে;
 *     protected field (balance) child সরাসরি ব্যবহার করতে পারে।
 *
 *  4. The 2-space indent in "  [Account constructor] ..." is part of the
 *     String. It makes constructor lines easy to spot in the output.
 *     বাংলায়: লাইনের শুরুর ২টা স্পেস String-এর ভেতরেই আছে, যাতে
 *     constructor-এর লাইনগুলো সহজে চোখে পড়ে।
 */
