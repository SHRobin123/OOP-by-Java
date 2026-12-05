// =============================================================
// Topic 01: Encapsulation (03 · Four Pillars)
// Example: a bank account that protects its own balance
//
// Files used: Main.java (this file) + BankAccount.java
//
// How to run (from this folder):
//   java Main.java
// Java 22+ finds BankAccount.java in the same folder and
// compiles it automatically, because Main uses it.
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Open an account
        // The constructor fills the private fields for us.
        BankAccount account = new BankAccount("AC-1001", "Rahim Uddin", "4321");

        System.out.println("=== Account Opened ===");
        System.out.println("Account No.  : " + account.getAccountNumber());   // getter
        System.out.println("Holder       : " + account.getHolderName());      // getter
        System.out.println("Balance      : " + account.getBalance());         // getter

        // STEP 2: Deposits
        // The class checks every amount before accepting it.
        System.out.println();
        System.out.println("=== Deposits ===");
        account.deposit(5000);       // valid
        account.deposit(-5000);      // invalid: rejected, balance unchanged

        // STEP 3: Withdrawals
        // Wrong PIN, too much money, and finally a valid one.
        System.out.println();
        System.out.println("=== Withdrawals ===");
        account.withdraw(1000, "1111");   // wrong PIN
        account.withdraw(9000, "4321");   // more than the balance
        account.withdraw(1500, "4321");   // valid

        // STEP 4: Change the holder's name (read-write field)
        System.out.println();
        System.out.println("=== Name Change ===");
        account.setHolderName("");                      // invalid: rejected
        account.setHolderName("Rahim Uddin Ahmed");     // valid

        // STEP 5: Change the PIN (write-only field)
        System.out.println();
        System.out.println("=== PIN Change ===");
        account.changePin("0000", "9999");   // old PIN wrong
        account.changePin("4321", "12");     // new PIN too short
        account.changePin("4321", "2468");   // valid
        account.withdraw(500, "4321");       // the old PIN no longer works
        account.withdraw(500, "2468");       // the new PIN works

        // STEP 6: Things the compiler will NOT allow (try un-commenting one!)
        // account.balance = -5000;     // error: balance has private access in BankAccount
        // account.setBalance(-5000);   // error: cannot find symbol (there is no setBalance)
        // account.getPin();            // error: cannot find symbol (the PIN is write-only)

        // STEP 7: Summary
        // Every change went through a method that checked it first,
        // so the balance can never become negative.
        System.out.println();
        System.out.println("=== Summary ===");
        System.out.println("Account No.  : " + account.getAccountNumber());
        System.out.println("Holder       : " + account.getHolderName());
        System.out.println("Final balance: " + account.getBalance());
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === Account Opened ===
 *     Account No.  : AC-1001
 *     Holder       : Rahim Uddin
 *     Balance      : 0.0
 *
 *     === Deposits ===
 *     Deposited 5000.0 Tk. New balance: 5000.0
 *     Deposit rejected: amount must be positive (got -5000.0).
 *
 *     === Withdrawals ===
 *     Withdrawal rejected: wrong PIN.
 *     Withdrawal rejected: not enough balance (balance 5000.0, asked 9000.0).
 *     Withdrew 1500.0 Tk. New balance: 3500.0
 *
 *     === Name Change ===
 *     Name change rejected: name cannot be empty.
 *     Name changed to: Rahim Uddin Ahmed
 *
 *     === PIN Change ===
 *     PIN change rejected: old PIN is wrong.
 *     PIN change rejected: new PIN must have exactly 4 digits.
 *     PIN changed successfully.
 *     Withdrawal rejected: wrong PIN.
 *     Withdrew 500.0 Tk. New balance: 3000.0
 *
 *     === Summary ===
 *     Account No.  : AC-1001
 *     Holder       : Rahim Uddin Ahmed
 *     Final balance: 3000.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Only Main.java has a main() method, so only Main.java can be run.
 *     BankAccount.java is the blueprint. "java Main.java" compiles it
 *     for you, because Main uses the BankAccount class.
 *     বাংলায়: শুধু Main.java-তে main() আছে, তাই শুধু এটাই রান হয়।
 *     BankAccount.java হলো ব্লুপ্রিন্ট; Main এটা ব্যবহার করে বলে
 *     "java Main.java" চালালে Java নিজেই এটাও কম্পাইল করে নেয়।
 *
 *  2. deposit(5000) prints "5000.0", not "5000". The parameter is a
 *     double, so Java turns the int 5000 into 5000.0. That is why every
 *     amount (5000.0, 1500.0, 500.0, even -5000.0) ends with ".0".
 *     বাংলায়: deposit()-এর parameter হলো double, তাই int 5000 নিজে
 *     থেকেই 5000.0 হয়ে যায়। এজন্যই সব টাকার অঙ্কের শেষে ".0" থাকে।
 *
 *  3. Follow the balance: 0.0 -> 5000.0 -> 3500.0 -> 3000.0. Every
 *     "rejected" line comes from a check inside BankAccount that prints
 *     a message and then runs "return;". return stops the method early,
 *     so the balance does NOT change on those lines.
 *     বাংলায়: ব্যালান্স: 0.0 -> 5000.0 -> 3500.0 -> 3000.0। প্রতিটি
 *     "rejected" লাইনের পরে "return;" চলে, তাই মেথড সেখানেই থেমে যায়
 *     আর ব্যালান্স একটুও বদলায় না।
 *
 *  4. withdraw() checks the PIN FIRST, then the amount, then the
 *     balance. So withdraw(1000, "1111") only says "wrong PIN"; it never
 *     even looks at the amount.
 *     বাংলায়: withdraw() আগে PIN দেখে, তারপর amount, তারপর ব্যালান্স।
 *     তাই ভুল PIN দিলে শুধু "wrong PIN" আসে; টাকার অঙ্ক পর্যন্ত যায়ই না।
 *
 *  5. After changePin("4321", "2468"), the old PIN fails and the new one
 *     works. The PIN itself is never printed: there is no getPin(), so
 *     the PIN is write-only. Main can only test a guess.
 *     বাংলায়: PIN বদলানোর পর পুরোনো PIN আর কাজ করে না, নতুনটা করে।
 *     PIN কোথাও ছাপা হয় না, কারণ getPin() নেই (PIN write-only)।
 *
 *  6. The STEP 6 lines are commented out because they do not compile.
 *     Remove the // in front of  account.balance = -5000;  and you get:
 *         error: balance has private access in BankAccount
 *     and then "error: compilation failed". NOTHING is printed at all:
 *     a compile error stops the whole program, not just that one line.
 *     বাংলায়: STEP 6-এর লাইনগুলো কম্পাইল হয় না বলে comment করা আছে।
 *     // সরালে ওপরের error আসে, আর কোনো আউটপুটই আসে না: compile error
 *     হলে পুরো প্রোগ্রামের একটা লাইনও রান হয় না।
 */
