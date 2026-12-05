// =============================================================
// Topic 01: Encapsulation (03 · Four Pillars)
// File: BankAccount.java  (the model class used by Main.java)
//
// Every field is PRIVATE: code outside this class cannot touch
// the data directly. It must go through the public methods,
// and those methods check every request before obeying it.
// =============================================================

public class BankAccount {

    // ---------- Fields (all private) ----------
    private String accountNumber;   // read-only : getter, no setter
    private String holderName;      // read-write: getter AND setter
    private double balance;         // read-only from outside: changes only via deposit()/withdraw()
    private String pin;             // write-only: can be changed, can never be read

    // ---------- Constructor ----------
    public BankAccount(String accountNumber, String holderName, String pin) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = 0.0;          // every new account starts with 0 Tk
    }

    // ---------- Getters (read access) ----------
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // Notice: there is NO getPin(). The PIN is write-only.
    // Notice: there is NO setBalance(). Nobody can just "set" a balance.

    // ---------- Setter with validation (write access) ----------
    public void setHolderName(String holderName) {
        if (holderName == null || holderName.isBlank()) {
            System.out.println("Name change rejected: name cannot be empty.");
            return;                  // stop here: the old name stays
        }
        this.holderName = holderName;
        System.out.println("Name changed to: " + holderName);
    }

    // ---------- The ONLY ways to change the balance ----------
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit rejected: amount must be positive (got " + amount + ").");
            return;
        }
        balance = balance + amount;
        System.out.println("Deposited " + amount + " Tk. New balance: " + balance);
    }

    public void withdraw(double amount, String enteredPin) {
        if (!isPinCorrect(enteredPin)) {
            System.out.println("Withdrawal rejected: wrong PIN.");
            return;
        }
        if (amount <= 0) {
            System.out.println("Withdrawal rejected: amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Withdrawal rejected: not enough balance (balance " + balance + ", asked " + amount + ").");
            return;
        }
        balance = balance - amount;
        System.out.println("Withdrew " + amount + " Tk. New balance: " + balance);
    }

    // ---------- Write-only field: change the PIN, never read it ----------
    public void changePin(String oldPin, String newPin) {
        if (!isPinCorrect(oldPin)) {
            System.out.println("PIN change rejected: old PIN is wrong.");
            return;
        }
        if (newPin == null || newPin.length() != 4) {
            System.out.println("PIN change rejected: new PIN must have exactly 4 digits.");
            return;
        }
        pin = newPin;
        System.out.println("PIN changed successfully.");
    }

    // ---------- Private helper: only this class can call it ----------
    private boolean isPinCorrect(String enteredPin) {
        return pin.equals(enteredPin);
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
 *  Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। BankAccount একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  deposit(5000)                prints:
 *     Deposited 5000.0 Tk. New balance: 5000.0
 *  deposit(-5000)               prints:
 *     Deposit rejected: amount must be positive (got -5000.0).
 *  withdraw(1000, "1111")       prints:
 *     Withdrawal rejected: wrong PIN.
 *  withdraw(9000, "4321")       prints:
 *     Withdrawal rejected: not enough balance (balance 5000.0, asked 9000.0).
 *  withdraw(1500, "4321")       prints:
 *     Withdrew 1500.0 Tk. New balance: 3500.0
 *  setHolderName("")            prints:
 *     Name change rejected: name cannot be empty.
 *  setHolderName("Rahim Uddin Ahmed")  prints:
 *     Name changed to: Rahim Uddin Ahmed
 *  changePin("0000", "9999")    prints:
 *     PIN change rejected: old PIN is wrong.
 *  changePin("4321", "12")      prints:
 *     PIN change rejected: new PIN must have exactly 4 digits.
 *  changePin("4321", "2468")    prints:
 *     PIN changed successfully.
 *  withdraw(500, "4321")        prints:
 *     Withdrawal rejected: wrong PIN.
 *  withdraw(500, "2468")        prints:
 *     Withdrew 500.0 Tk. New balance: 3000.0
 *
 *  The getters print NOTHING. They return "AC-1001", the holder's name
 *  and the balance, and Main prints lines like "Balance      : 0.0".
 *  The headings and blank lines also come from Main.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Every method CHECKS first. A bad request prints a "rejected"
 *     line and stops with "return;", so only good requests reach the
 *     line that changes balance. That is how the balance can never
 *     become negative.
 *     বাংলায়: প্রতিটি মেথড আগে যাচাই করে। ভুল অনুরোধে "rejected" ছাপে
 *     আর return; দিয়ে থেমে যায়, তাই শুধু সঠিক অনুরোধই balance বদলাতে
 *     পারে। এভাবেই ব্যালান্স কখনো negative হয় না।
 *
 *  2. A getter RETURNS a value; it does not print. The line
 *     "Account No.  : AC-1001" is printed by Main, using the value that
 *     getAccountNumber() gave back.
 *     বাংলায়: getter মান ফেরত দেয় (return), নিজে কিছু ছাপে না।
 *     "Account No.  : AC-1001" লাইনটা Main ছাপে, getter-এর দেওয়া মান দিয়ে।
 *
 *  3. isPinCorrect() is private, so only methods of this class can call
 *     it. Calling  account.isPinCorrect("4321")  from Main gives:
 *         error: isPinCorrect(String) has private access in BankAccount
 *     বাংলায়: isPinCorrect() private, তাই শুধু এই ক্লাসের মেথডগুলোই
 *     এটা ডাকতে পারে। Main থেকে ডাকলে ওপরের error আসে।
 *
 *  4. There is no getPin() and no setBalance(), on purpose. Trying
 *     account.getPin()  in Main gives:
 *         error: cannot find symbol
 *           symbol:   method getPin()
 *     বাংলায়: getPin() আর setBalance() ইচ্ছা করেই রাখা হয়নি। Main-এ
 *     account.getPin() লিখলে ওপরের "cannot find symbol" error আসে।
 */
