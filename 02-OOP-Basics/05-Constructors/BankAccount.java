// =============================================================
// Topic 05: Constructors
// Model class: BankAccount (used by Practice.java, Example 3)
//
// The BankAccount idea from 04-Methods, now with a constructor.
// The constructor also VALIDATES its input and sets a field
// (isActive) that is not one of its parameters.
// =============================================================

public class BankAccount {

    // ---------- Attributes ----------
    String ownerName;
    int accountNumber;
    double balance;
    boolean isActive;    // bank rule: an account needs at least 500 Tk to be active

    // ---------- Constructor ----------
    BankAccount(String ownerName, int accountNumber, double openingDeposit) {
        this.ownerName = ownerName;
        this.accountNumber = accountNumber;

        // Validation: a new account must never start with a negative balance
        if (openingDeposit < 0) {
            System.out.println("  " + ownerName + ": opening deposit can't be negative, starting at 0 Tk.");
            this.balance = 0;
        } else {
            this.balance = openingDeposit;
        }

        // A field that does NOT come from a parameter: worked out from the balance
        this.isActive = this.balance >= 500;
    }

    // ---------- Methods ----------
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println(ownerName + " deposited " + amount + " Tk. Balance: " + balance + " Tk");
            if (!isActive && balance >= 500) {
                isActive = true;
                System.out.println(ownerName + "'s account is now ACTIVE.");
            }
        } else {
            System.out.println("Deposit refused: amount must be more than 0.");
        }
    }

    void showDetails() {
        System.out.print(accountNumber + " | " + ownerName + " | " + balance + " Tk | ");
        if (isActive) {
            System.out.println("Active");
        } else {
            System.out.println("Inactive (needs 500 Tk)");
        }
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
 *  That is NOT a bug. BankAccount is a blueprint with no main()
 *  method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। BankAccount একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  new BankAccount("Mitu Das", 1003, -300.0)  prints (from the
 *  constructor, while the object is being made):
 *       Mitu Das: opening deposit can't be negative, starting at 0 Tk.
 *  The constructors for Rahim and Karim print nothing: their opening
 *  deposits are valid.
 *
 *  rahim.showDetails()  prints:
 *     1001 | Rahim Uddin | 5000.0 Tk | Active
 *  karim.showDetails()  prints:
 *     1002 | Karim Ali | 200.0 Tk | Inactive (needs 500 Tk)
 *  mitu.showDetails()  prints:
 *     1003 | Mitu Das | 0.0 Tk | Inactive (needs 500 Tk)
 *  karim.deposit(300.0)  prints TWO lines:
 *     Karim Ali deposited 300.0 Tk. Balance: 500.0 Tk
 *     Karim Ali's account is now ACTIVE.
 *  karim.showDetails()  prints:
 *     1002 | Karim Ali | 500.0 Tk | Active
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. A constructor can VALIDATE its input. -300.0 is refused, the
 *     message is printed at "new" time (so it is the first line of
 *     Example 3, with 2 spaces in front), and the balance becomes 0.
 *     The message says "0 Tk" because that is just text; the double
 *     field prints as 0.0.
 *     বাংলায়: কনস্ট্রাক্টর ইনপুট যাচাই করতে পারে। -300.0 গ্রহণ করা হয়
 *     না; মেসেজটা new-এর সময়ই ছাপা হয়, তাই Example 3-এর প্রথম লাইন।
 *     মেসেজে "0 Tk" শুধু লেখা; ফিল্ডটা double, তাই ছাপা হয় 0.0।
 *
 *  2. isActive is NOT a parameter. The constructor works it out:
 *     this.isActive = this.balance >= 500;  A comparison gives true or
 *     false, and that is stored. Rahim true, Karim and Mitu false.
 *     বাংলায়: isActive কোনো parameter নয়; কনস্ট্রাক্টর balance দেখে
 *     নিজেই true/false বের করে রাখে।
 *
 *  3. this.ownerName = ownerName;  means FIELD = PARAMETER. Without
 *     "this.", both names would mean the parameter (see BuggyPost).
 *     বাংলায়: this.ownerName মানে ফিল্ড, শুধু ownerName মানে parameter।
 *     this. না দিলে দুটোই parameter বোঝাত (BuggyPost দেখো)।
 *
 *  4. EXAM POINT: once a class has ANY constructor, Java no longer
 *     adds the default one. So  new BankAccount()  does not compile:
 *         Practice.java:50: error: constructor BankAccount in class BankAccount cannot be applied to given types;
 *           required: String,int,double
 *           found:    no arguments
 *     বাংলায়: পরীক্ষার জন্য জরুরি: ক্লাসে একটা কনস্ট্রাক্টরও লেখা থাকলে
 *     Java আর default কনস্ট্রাক্টর দেয় না। তাই new BankAccount() লিখলে
 *     ওপরের error আসে; কনস্ট্রাক্টর যা চায় (String, int, double) ঠিক
 *     সেই ক্রমে দিতে হবে।
 */
