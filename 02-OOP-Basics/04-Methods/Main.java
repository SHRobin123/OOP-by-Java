// =============================================================
// Topic 04: Methods
// Example: bank accounts that deposit, withdraw and report
//
// Files used: Main.java (this file) + BankAccount.java
//
// How to run (from this folder):
//   java Main.java
//   (Java 22+ finds and compiles BankAccount.java automatically)
// Or in two steps:
//   javac Main.java BankAccount.java   -> creates the .class files
//   java Main                          -> runs the program
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Create two objects and fill in their fields
        // (the dot operator, exactly as in 03-Attributes)
        BankAccount rahimAccount = new BankAccount();
        rahimAccount.ownerName = "Rahim Uddin";
        rahimAccount.accountNumber = 1001;
        rahimAccount.balance = 5000.0;

        BankAccount robinAccount = new BankAccount();
        robinAccount.ownerName = "Sabbir Hossain Robin";
        robinAccount.accountNumber = 1002;
        robinAccount.balance = 2000.0;

        System.out.println("=== STEP 1: Accounts opened ===");
        rahimAccount.showDetails();          // a void method: it just does its job
        System.out.println();
        robinAccount.showDetails();          // same method, different object, different output

        // STEP 2: Same method, different objects
        // Each call changes ONLY the object written before the dot.
        System.out.println();
        System.out.println("=== STEP 2: Deposits ===");
        rahimAccount.deposit(1500.0);        // only Rahim's balance changes
        robinAccount.deposit(3000.0);        // only Robin's balance changes
        rahimAccount.deposit(-100.0);        // validation: the method refuses it

        // STEP 3: Method overloading
        // Two arguments (double, String), so Java calls the 2-parameter deposit.
        System.out.println();
        System.out.println("=== STEP 3: Deposit with a note (overloading) ===");
        rahimAccount.deposit(2500.0, "Freelance payment");

        // STEP 4: A returning method: store the result, or use it directly
        System.out.println();
        System.out.println("=== STEP 4: Withdrawals ===");
        boolean success = robinAccount.withdraw(8000.0);    // too much: refused, returns false
        System.out.println("Did it work? " + success);

        if (robinAccount.withdraw(1200.0)) {                // call it and check the answer in one line
            System.out.println("Cash out complete. Take your money!");
        }

        // STEP 5: Use returned values in a calculation
        System.out.println();
        System.out.println("=== STEP 5: Total money in both accounts ===");
        double total = rahimAccount.getBalance() + robinAccount.getBalance();
        System.out.println("Total: " + total + " Tk");

        // STEP 6: A method that calls another method of the same object
        // addInterest() works out the interest, then calls deposit() itself.
        System.out.println();
        System.out.println("=== STEP 6: Interest ===");
        rahimAccount.addInterest(2.0);

        // STEP 7: Final report
        System.out.println();
        System.out.println("=== STEP 7: Final details ===");
        rahimAccount.showDetails();
        System.out.println();
        robinAccount.showDetails();
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === STEP 1: Accounts opened ===
 *     Account No.  : 1001
 *     Owner        : Rahim Uddin
 *     Balance      : 5000.0 Tk
 *     Transactions : 0
 *
 *     Account No.  : 1002
 *     Owner        : Sabbir Hossain Robin
 *     Balance      : 2000.0 Tk
 *     Transactions : 0
 *
 *     === STEP 2: Deposits ===
 *     Rahim Uddin deposited 1500.0 Tk. New balance: 6500.0 Tk
 *     Sabbir Hossain Robin deposited 3000.0 Tk. New balance: 5000.0 Tk
 *     Deposit refused: amount must be more than 0.
 *
 *     === STEP 3: Deposit with a note (overloading) ===
 *     Note: Freelance payment
 *     Rahim Uddin deposited 2500.0 Tk. New balance: 9000.0 Tk
 *
 *     === STEP 4: Withdrawals ===
 *     Withdrawal of 8000.0 Tk refused: Sabbir Hossain Robin has only 5000.0 Tk.
 *     Did it work? false
 *     Sabbir Hossain Robin withdrew 1200.0 Tk. New balance: 3800.0 Tk
 *     Cash out complete. Take your money!
 *
 *     === STEP 5: Total money in both accounts ===
 *     Total: 12800.0 Tk
 *
 *     === STEP 6: Interest ===
 *     Adding 2.0% interest to Rahim Uddin's account...
 *     Rahim Uddin deposited 180.0 Tk. New balance: 9180.0 Tk
 *
 *     === STEP 7: Final details ===
 *     Account No.  : 1001
 *     Owner        : Rahim Uddin
 *     Balance      : 9180.0 Tk
 *     Transactions : 3
 *
 *     Account No.  : 1002
 *     Owner        : Sabbir Hossain Robin
 *     Balance      : 3800.0 Tk
 *     Transactions : 2
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Main.java is the Main class (it has main()); BankAccount.java is
 *     the model class (no main(), so "java BankAccount.java" fails).
 *     BankAccount has no constructor yet, so Main makes each object
 *     with  new BankAccount()  and fills the fields with the dot
 *     operator. transactionCount was never set, so it starts at 0.
 *     বাংলায়: Main.java-তে main() আছে, তাই এটাই রান করতে হয়।
 *     BankAccount-এ এখনো কনস্ট্রাক্টর নেই, তাই Main ডট দিয়ে ফিল্ড ভরে।
 *     transactionCount কেউ সেট করেনি, তাই শুরুতে 0।
 *
 *  2. STEP 2: the same method changes only the object before the dot:
 *     Rahim 5000 + 1500 = 6500.0, Robin 2000 + 3000 = 5000.0.
 *     deposit(-100.0) is refused by the validation, and nothing
 *     changes. That refusal line has no name in it, because its
 *     message does not use ownerName.
 *     বাংলায়: একই মেথড, কিন্তু শুধু ডটের আগের অবজেক্ট বদলায়।
 *     -100.0 জমা দেওয়া যায় না, তাই কিছুই বদলায় না। ওই লাইনে কারও নাম
 *     নেই, কারণ মেসেজে ownerName ব্যবহার করা হয়নি।
 *
 *  3. STEP 3 (overloading): deposit(2500.0, "Freelance payment") has
 *     TWO arguments, so Java runs the 2-parameter deposit. It prints
 *     the "Note:" line FIRST, then calls deposit(amount), which prints
 *     the deposit line: 6500 + 2500 = 9000.0.
 *     বাংলায়: দুটো argument দেওয়ায় Java 2-parameter-এর deposit চালায়।
 *     সেটা আগে "Note:" লাইন ছাপে, তারপর 1-parameter-এর deposit কল করে,
 *     যেটা জমার লাইন ছাপে। তাই লাইনগুলো এই ক্রমে আসে।
 *
 *  4. STEP 4: withdraw() prints its own message AND returns true/false.
 *     8000 is more than Robin's 5000, so it returns false and Main
 *     prints "Did it work? false". 1200 works, it returns true, so the
 *     if runs and "Cash out complete..." comes right after it.
 *     বাংলায়: withdraw() নিজে মেসেজ ছাপে, আবার true/false ফেরতও দেয়।
 *     8000 তোলা যায়নি, তাই false; 1200 তোলা গেছে, তাই true, আর if-এর
 *     ভেতরের "Cash out complete..." লাইন ছাপা হয়।
 *
 *  5. STEP 5 and 6: getBalance() prints nothing; it RETURNS a number,
 *     and Main adds them: 9000.0 + 3800.0 = 12800.0. addInterest(2.0)
 *     works out 9000.0 * 2.0 / 100 = 180.0 and then calls deposit(),
 *     so the "deposited 180.0" line comes from deposit(): 9180.0.
 *     বাংলায়: getBalance() কিছু ছাপে না, শুধু মান ফেরত দেয়; Main সেগুলো
 *     যোগ করে 12800.0 পায়। addInterest() সুদ 180.0 হিসাব করে নিজেই
 *     deposit() কল করে, তাই জমার লাইনটা deposit() থেকে আসে।
 *
 *  6. Final Transactions: Rahim 3 (1500, 2500, 180 interest), Robin 2
 *     (3000 in, 1200 out). Refused calls are NOT counted. Common
 *     mistake: printing a void method,
 *     System.out.println(rahimAccount.showDetails()); gives:
 *         Main.java:32: error: 'void' type not allowed here
 *     বাংলায়: শেষে Rahim-এর লেনদেন 3টা, Robin-এর 2টা; বাতিল হওয়া
 *     কলগুলো গোনা হয় না। সাধারণ ভুল: void মেথডকে println()-এর ভেতরে
 *     দেওয়া। void মেথড কিছু ফেরত দেয় না, তাই ছাপানোর মতো কিছু নেই।
 */
