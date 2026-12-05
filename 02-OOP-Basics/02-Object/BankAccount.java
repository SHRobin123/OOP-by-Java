// =============================================================
// Topic 02: Object
// File: BankAccount.java  (the MODEL class: it has NO main method)
//
// Main.java (the Main class) creates BankAccount objects and
// uses them. Run Main.java, not this file:
//   java Main.java
// =============================================================

public class BankAccount {

    // Fields: every BankAccount object gets its OWN copy of these
    String ownerName;
    int accountNumber;
    double balance;     // the constructor doesn't set this, so it starts at 0.0

    // Constructor: runs once for every "new BankAccount(...)"
    BankAccount(String owner, int number) {
        ownerName = owner;
        accountNumber = number;
    }

    // Methods: what every account can do
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println(ownerName + " deposited " + amount + " Tk. Balance: " + balance + " Tk");
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println(ownerName + " withdrew " + amount + " Tk. Balance: " + balance + " Tk");
        } else {
            System.out.println(ownerName + " tried to withdraw " + amount + " Tk: insufficient balance!");
        }
    }

    void showDetails() {
        System.out.println("Account " + accountNumber + " | " + ownerName + " | Balance: " + balance + " Tk");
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
 *  That is NOT a bug. BankAccount is a model class (a blueprint) with
 *  no main() method. Main.java is the Main class that uses it, so run
 *  that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। BankAccount একটা model class (নকশা), এতে
 *  main() নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  rahimAccount.showDetails()  (a brand-new account) prints:
 *     Account 1001 | Rahim Uddin | Balance: 0.0 Tk
 *  rahimAccount.deposit(5000)  prints:
 *     Rahim Uddin deposited 5000.0 Tk. Balance: 5000.0 Tk
 *  rahimAccount.withdraw(1500)  prints:
 *     Rahim Uddin withdrew 1500.0 Tk. Balance: 3500.0 Tk
 *  karimAccount.withdraw(20000)  prints (the else part):
 *     Karim Hossain tried to withdraw 20000.0 Tk: insufficient balance!
 *  jointAccount.deposit(2000)  prints (it is Rahim's object):
 *     Rahim Uddin deposited 2000.0 Tk. Balance: 5500.0 Tk
 *
 *  Lines like "Rahim's balance : 3500.0" do NOT come from this class:
 *  Main prints them by reading the balance field directly.
 *  The full output is at the bottom of Main.java.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The constructor does not set balance, so every new account starts
 *     at 0.0, the default value of a double field.
 *     বাংলায়: কনস্ট্রাক্টর balance সেট করে না, তাই প্রতিটি নতুন
 *     অ্যাকাউন্ট 0.0 দিয়ে শুরু হয় (double-এর default মান)।
 *
 *  2. Every object has its OWN ownerName, accountNumber and balance.
 *     deposit() and withdraw() change only the object written before
 *     the dot.
 *     বাংলায়: প্রতিটি অবজেক্টের নিজের আলাদা ফিল্ড আছে। ডটের আগে যে
 *     অবজেক্ট লেখা, deposit()/withdraw() শুধু সেটারই balance বদলায়।
 *
 *  3. The test is  amount <= balance, so withdrawing EXACTLY the whole
 *     balance is allowed. If the else part runs, the balance does not
 *     change at all.
 *     বাংলায়: শর্তটা <=, তাই পুরো ব্যালান্সের সমান টাকাও তোলা যায়।
 *     else অংশ চললে balance একটুও বদলায় না।
 *
 *  4. Forgetting "new":  BankAccount karimAccount = BankAccount(...);
 *     does not compile:
 *         Main.java:20: error: cannot find symbol
 *           symbol:   method BankAccount(String,int)
 *     Without "new", Java looks for a METHOD called BankAccount.
 *     বাংলায়: new লিখতে ভুলে গেলে Java ভাবে তুমি BankAccount নামের
 *     একটা মেথড কল করছ, তাই ওপরের error দেয়। অবজেক্ট বানাতে new লাগবেই।
 */
