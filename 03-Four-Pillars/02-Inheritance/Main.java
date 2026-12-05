// =============================================================
// Topic 02: Inheritance (03 · Four Pillars)
// Example: bank accounts
//          Account (parent) -> SavingsAccount, CurrentAccount (children)
//
// Files used: Main.java (this file) + Account.java,
//             SavingsAccount.java, CurrentAccount.java
//
// How to run (from this folder):
//   java Main.java
// Java 22+ compiles the other .java files automatically.
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: A plain Account (only the Account constructor runs)
        System.out.println("=== Creating accounts ===");
        Account basic = new Account("AC-1001", "Rahim Uddin", 3000);

        // STEP 2: A SavingsAccount
        // Watch the order: the PARENT constructor runs first (because of super(...)),
        // then the child constructor finishes.
        SavingsAccount savings = new SavingsAccount("SA-2001", "Sabbir Hossain Robin", 10000, 4.0);

        // STEP 3: A CurrentAccount: a second child of the same parent
        CurrentAccount current = new CurrentAccount("CA-3001", "Karim Traders", 50000, "Karim Traders Ltd.");

        // STEP 4: Inherited methods
        // SavingsAccount has no deposit() of its own: it uses Account's.
        System.out.println();
        System.out.println("=== Inherited methods ===");
        savings.deposit(2000);                 // from Account
        current.deposit(15000);                // from Account
        System.out.println("Savings holder: " + savings.getHolderName());   // inherited getter

        // STEP 5: Methods only the child has
        System.out.println();
        System.out.println("=== Child-only methods ===");
        savings.addInterest();                 // only SavingsAccount has this
        current.issueChequeBook();             // only CurrentAccount has this
        // basic.addInterest();                // error: cannot find symbol (a plain Account can't do this)

        // STEP 6: The same method name, different rules (overriding)
        System.out.println();
        System.out.println("=== withdraw(): parent vs child ===");
        basic.withdraw(2800);                  // Account's rule: just enough balance
        savings.withdraw(12200);               // SavingsAccount's rule: keep 500 -> rejected
        savings.withdraw(2000);                // allowed: the child calls super.withdraw()

        // STEP 7: displayInfo(): each child adds its own lines after super.displayInfo()
        System.out.println();
        System.out.println("=== Account details ===");
        basic.displayInfo();
        System.out.println("---");
        savings.displayInfo();
        System.out.println("---");
        current.displayInfo();

        // Something the compiler will NOT allow (try un-commenting it!)
        // savings.accountNumber = "X";        // error: accountNumber has private access in Account
        // Being a child class does not unlock the parent's private fields.
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === Creating accounts ===
 *       [Account constructor] AC-1001 created for Rahim Uddin
 *       [Account constructor] SA-2001 created for Sabbir Hossain Robin
 *       [SavingsAccount constructor] interest rate 4.0%
 *       [Account constructor] CA-3001 created for Karim Traders
 *       [CurrentAccount constructor] business: Karim Traders Ltd.
 *
 *     === Inherited methods ===
 *     SA-2001: deposited 2000.0, balance 12000.0
 *     CA-3001: deposited 15000.0, balance 65000.0
 *     Savings holder: Sabbir Hossain Robin
 *
 *     === Child-only methods ===
 *     SA-2001: interest 480.0 added, balance 12480.0
 *     CA-3001: cheque book issued, 25 leaves
 *
 *     === withdraw(): parent vs child ===
 *     AC-1001: withdrew 2800.0, balance 200.0
 *     SA-2001: withdrawal of 12200.0 rejected (savings must keep at least 500.0)
 *     SA-2001: withdrew 2000.0, balance 10480.0
 *
 *     === Account details ===
 *     Account No.  : AC-1001
 *     Holder       : Rahim Uddin
 *     Balance      : 200.0
 *     ---
 *     Account No.  : SA-2001
 *     Holder       : Sabbir Hossain Robin
 *     Balance      : 10480.0
 *     Interest rate: 4.0%
 *     ---
 *     Account No.  : CA-3001
 *     Holder       : Karim Traders
 *     Balance      : 65000.0
 *     Business     : Karim Traders Ltd.
 *     Cheques left : 25
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Only Main.java has main(). Account, SavingsAccount and
 *     CurrentAccount are blueprints; "java Main.java" compiles them too.
 *     বাংলায়: শুধু Main.java-তে main() আছে। বাকি তিনটা ক্লাস ব্লুপ্রিন্ট;
 *     "java Main.java" চালালে সেগুলোও কম্পাইল হয়ে যায়।
 *
 *  2. Constructor chaining: "new SavingsAccount(...)" prints TWO lines.
 *     The [Account constructor] line (PARENT) comes first, because
 *     super(...) runs Account's constructor before the rest of the child
 *     constructor. Then the [SavingsAccount constructor] line (CHILD).
 *     The plain Account "basic" prints only one line.
 *     বাংলায়: child অবজেক্ট বানালে দুটো লাইন আসে: আগে parent
 *     (Account)-এর, তারপর child-এর। কারণ super(...) আগে parent-এর
 *     constructor চালায়। সাধারণ Account বানালে শুধু একটা লাইন আসে।
 *
 *  3. savings.deposit(2000) prints "SA-2001: deposited ..." although
 *     SavingsAccount has NO deposit() method: it is inherited from
 *     Account. Inheritance only goes DOWN: a plain Account cannot use
 *     child methods.  basic.addInterest();  gives:
 *         error: cannot find symbol
 *           symbol:   method addInterest()
 *           location: variable basic of type Account
 *     বাংলায়: SavingsAccount-এ deposit() নেই, তবু চলে, কারণ এটা
 *     Account থেকে inherit করা। কিন্তু উল্টোটা হয় না: সাধারণ Account
 *     child-এর addInterest() ডাকতে পারে না (ওপরের error)।
 *
 *  4. Interest: 12000.0 x 4.0 / 100 = 480.0, so the balance becomes
 *     12480.0. Then 12480.0 - 12200.0 = 280.0, which is less than the
 *     500.0 minimum, so that withdrawal is rejected.
 *     বাংলায়: সুদ = 12000.0 x 4.0 / 100 = 480.0, ব্যালান্স 12480.0।
 *     12200 তুললে থাকত 280.0, যা 500.0-এর কম, তাই বাতিল।
 *
 *  5. Same call, different rules (overriding). basic.withdraw(2800)
 *     runs Account's withdraw(). savings.withdraw(...) runs the CHILD's
 *     withdraw(): the "savings must keep at least 500.0" line comes from
 *     SavingsAccount. When the child's check passes, it calls
 *     super.withdraw(2000), so "SA-2001: withdrew 2000.0, ..." is
 *     printed by the PARENT's code.
 *     বাংলায়: একই নামের মেথড, আলাদা নিয়ম। "must keep at least 500.0"
 *     লাইনটা child (SavingsAccount) ছাপে। যাচাই পাস করলে child
 *     super.withdraw() ডাকে, তাই "withdrew 2000.0" লাইনটা parent ছাপে।
 *
 *  6. In "Account details", the first 3 lines of EVERY block come from
 *     Account.displayInfo(). SavingsAccount adds 1 line (Interest rate)
 *     and CurrentAccount adds 2 (Business, Cheques left), after calling
 *     super.displayInfo(). So the blocks have 3, 4 and 5 lines.
 *     বাংলায়: প্রতিটি ব্লকের প্রথম ৩টা লাইন Account-এর displayInfo()
 *     থেকে আসে; child ক্লাস super.displayInfo()-এর পরে নিজের লাইন যোগ
 *     করে। তাই ব্লকগুলোতে ৩, ৪ আর ৫টা লাইন।
 */
