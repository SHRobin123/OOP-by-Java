// =============================================================
// Topic 04: Methods
// Model class: BankAccount (used by Main.java)
//
// This file has no main method, so you don't run it directly.
// Run Main.java instead: Java compiles this file automatically.
// =============================================================

public class BankAccount {

    // ---------- Attributes (fields): what every account KNOWS ----------
    // There is no constructor yet, so Main.java fills these in with the
    // dot operator, just like in 03-Attributes. (Constructors: 05-Constructors.)
    String ownerName;
    int accountNumber;
    double balance;
    int transactionCount;

    // ---------- Methods: what every account can DO ----------

    // METHOD 1: void, no parameters.
    // It only READS the fields and prints them. It returns nothing.
    void showDetails() {
        System.out.println("Account No.  : " + accountNumber);
        System.out.println("Owner        : " + ownerName);
        System.out.println("Balance      : " + balance + " Tk");
        System.out.println("Transactions : " + transactionCount);
    }

    // METHOD 2: void, one parameter, with validation.
    // It CHANGES the fields of the object it is called on.
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;      // update THIS account's balance
            transactionCount++;              // same as transactionCount = transactionCount + 1
            System.out.println(ownerName + " deposited " + amount + " Tk. New balance: " + balance + " Tk");
        } else {
            System.out.println("Deposit refused: amount must be more than 0.");
        }
    }

    // METHOD 3: an OVERLOADED deposit: same name, different parameter list.
    // Java picks this version when you pass a number AND a text note.
    void deposit(double amount, String note) {
        System.out.println("Note: " + note);
        deposit(amount);                     // reuse METHOD 2 instead of copying its code
    }

    // METHOD 4: returns a boolean, with validation.
    // It refuses an overdraft and tells the caller whether it worked.
    boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal refused: amount must be more than 0.");
            return false;                    // nothing changed
        } else if (amount > balance) {
            System.out.println("Withdrawal of " + amount + " Tk refused: " + ownerName
                    + " has only " + balance + " Tk.");
            return false;                    // nothing changed
        } else {
            balance = balance - amount;
            transactionCount++;
            System.out.println(ownerName + " withdrew " + amount + " Tk. New balance: " + balance + " Tk");
            return true;                     // money was taken out
        }
    }

    // METHOD 5: returns a double.
    // It changes nothing: it just answers the question "how much money is there?"
    double getBalance() {
        return balance;
    }

    // METHOD 6: a method that calls ANOTHER method of the same object.
    void addInterest(double ratePercent) {
        double interest = balance * ratePercent / 100;   // a local variable: lives only inside this method
        System.out.println("Adding " + ratePercent + "% interest to " + ownerName + "'s account...");
        deposit(interest);                   // no object and no dot: it means "deposit into THIS account"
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
 *  That is NOT a bug. BankAccount is the model class (a blueprint)
 *  with no main() method. Main.java uses it, so run that instead
 *  (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। BankAccount একটা model class, এতে main()
 *  নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  rahimAccount.showDetails()  (STEP 1) prints:
 *     Account No.  : 1001
 *     Owner        : Rahim Uddin
 *     Balance      : 5000.0 Tk
 *     Transactions : 0
 *  rahimAccount.deposit(1500.0)  prints:
 *     Rahim Uddin deposited 1500.0 Tk. New balance: 6500.0 Tk
 *  rahimAccount.deposit(-100.0)  prints:
 *     Deposit refused: amount must be more than 0.
 *  rahimAccount.deposit(2500.0, "Freelance payment")  prints TWO lines:
 *     Note: Freelance payment
 *     Rahim Uddin deposited 2500.0 Tk. New balance: 9000.0 Tk
 *  robinAccount.withdraw(8000.0)  prints this, then returns false:
 *     Withdrawal of 8000.0 Tk refused: Sabbir Hossain Robin has only 5000.0 Tk.
 *  robinAccount.withdraw(1200.0)  prints this, then returns true:
 *     Sabbir Hossain Robin withdrew 1200.0 Tk. New balance: 3800.0 Tk
 *  rahimAccount.addInterest(2.0)  prints TWO lines (the 2nd one comes
 *  from the deposit() it calls):
 *     Adding 2.0% interest to Rahim Uddin's account...
 *     Rahim Uddin deposited 180.0 Tk. New balance: 9180.0 Tk
 *
 *  getBalance() prints NOTHING. It returns 9000.0 and 3800.0, and Main
 *  adds them. The full output is at the bottom of Main.java.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. PRINT vs RETURN: showDetails() and deposit() are void: they do a
 *     job and give nothing back. withdraw() returns a boolean (did it
 *     work?), and getBalance() returns a double. A returned value is
 *     not shown unless the caller prints it.
 *     বাংলায়: void মেথড কাজ করে কিন্তু কিছু ফেরত দেয় না। withdraw()
 *     boolean আর getBalance() double ফেরত দেয়। ফেরত দেওয়া মান
 *     নিজে থেকে ছাপা হয় না; যে কল করেছে সে ছাপালে তবেই দেখা যায়।
 *
 *  2. OVERLOADING: two methods called deposit, with different parameter
 *     lists: (double) and (double, String). Java picks one by looking
 *     at the arguments. A different return type alone is NOT enough.
 *     বাংলায়: একই নামে দুটো deposit, কিন্তু parameter list আলাদা। Java
 *     argument দেখে ঠিক করে কোনটা চলবে। শুধু return type আলাদা হলে
 *     overloading হয় না।
 *
 *  3. deposit(amount) inside another method has no object and no dot:
 *     it means "this same account". That is why the interest deposit
 *     also adds 1 to transactionCount (Rahim ends with 3).
 *     বাংলায়: মেথডের ভেতরে ডট ছাড়া deposit(amount) মানে "এই একই
 *     অ্যাকাউন্টে জমা"। তাই সুদ জমা দিলেও লেনদেনের সংখ্যা 1 বাড়ে।
 *
 *  4. A method that promises a value must RETURN it on every path. If
 *     getBalance() printed balance instead of  return balance;  the
 *     launcher stops with (it shows the full path of BankAccount.java):
 *         .../04-Methods/BankAccount.java:71: error: missing return statement
 *     বাংলায়: যে মেথড double ফেরত দেবে বলে লেখা, তাকে অবশ্যই return
 *     করতে হবে। return-এর বদলে শুধু println করলে ওপরের error আসে।
 */
