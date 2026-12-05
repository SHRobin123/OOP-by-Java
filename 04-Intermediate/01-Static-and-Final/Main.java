// =============================================================
// Topic 04-01: Static and Final
// Example: a bank that counts its accounts and shares one
//          interest rate (BankAccount.java)
//
// How to run (from this folder):
//   java Main.java
// Java finds BankAccount.java in the same folder and compiles it
// automatically.
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Use the class BEFORE any object exists
        // getTotalAccounts() is static, so we call it on the CLASS name.
        // The first use of BankAccount also runs its static block.
        System.out.println("=== Program started ===");
        System.out.println("Accounts opened so far: " + BankAccount.getTotalAccounts());

        // STEP 2: Open three accounts
        // Each object gets its OWN holder, balance and (final) account number,
        // but they all share ONE totalAccounts counter.
        BankAccount rahim = new BankAccount("Rahim Uddin", 5000.0);
        BankAccount robin = new BankAccount("Sabbir Hossain Robin", 12000.0);
        BankAccount tanvir = new BankAccount("Tanvir Ahmed", 800.0);

        System.out.println();
        System.out.println("=== Accounts opened ===");
        rahim.printStatement();      // printStatement() is a final method
        robin.printStatement();
        tanvir.printStatement();
        System.out.println("Total accounts: " + BankAccount.getTotalAccounts());

        // STEP 3: Transactions guarded by a constant
        // MIN_BALANCE is "static final": one shared value that can never change.
        System.out.println();
        System.out.println("=== Transactions (minimum balance: " + BankAccount.MIN_BALANCE + ") ===");
        rahim.deposit(1500.0);
        robin.withdraw(2000.0);
        tanvir.withdraw(500.0);      // 800 - 500 = 300, below 500: refused
        rahim.deposit(-200.0);       // not a valid amount: refused

        // STEP 4: A static utility method needs no object
        System.out.println();
        System.out.println("=== Static utility method ===");
        System.out.println("Is 250.0 a valid amount? " + BankAccount.isValidAmount(250.0));
        System.out.println("Is 0.0 a valid amount?   " + BankAccount.isValidAmount(0.0));

        // STEP 5: Change the shared interest rate ONCE
        // Because interestRate is static, the new value affects EVERY account.
        System.out.println();
        System.out.println("=== Yearly interest at " + (BankAccount.getInterestRate() * 100) + "% ===");
        System.out.println(rahim.getHolderName() + "  : " + rahim.calculateYearlyInterest());
        System.out.println(robin.getHolderName() + " : " + robin.calculateYearlyInterest());
        System.out.println(tanvir.getHolderName() + " : " + tanvir.calculateYearlyInterest());

        BankAccount.setInterestRate(0.05);   // one line changes the rate for all accounts

        System.out.println();
        System.out.println("=== Yearly interest at " + (BankAccount.getInterestRate() * 100) + "% ===");
        System.out.println(rahim.getHolderName() + "  : " + rahim.calculateYearlyInterest());
        System.out.println(robin.getHolderName() + " : " + robin.calculateYearlyInterest());
        System.out.println(tanvir.getHolderName() + " : " + tanvir.calculateYearlyInterest());

        // STEP 6: final values stay fixed
        // The lines below would NOT compile, so they are commented out:
        // BankAccount.MIN_BALANCE = 100.0;   // error: cannot assign a value to static final variable MIN_BALANCE
        // rahim.accountNumber = 9999;        // error: accountNumber has private access (and it is final too)
        System.out.println();
        System.out.println("=== Summary ===");
        System.out.println("Bank            : " + BankAccount.BANK_NAME);
        System.out.println("Accounts opened : " + BankAccount.getTotalAccounts());
        System.out.println("Rahim's account number is still " + rahim.getAccountNumber());
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === Program started ===
 *     [static block] BankAccount class loaded. Interest rate: 4.0%
 *     Accounts opened so far: 0
 *
 *     === Accounts opened ===
 *     [Shapla Bank] Account 1001 | Rahim Uddin | Balance: 5000.0
 *     [Shapla Bank] Account 1002 | Sabbir Hossain Robin | Balance: 12000.0
 *     [Shapla Bank] Account 1003 | Tanvir Ahmed | Balance: 800.0
 *     Total accounts: 3
 *
 *     === Transactions (minimum balance: 500.0) ===
 *     Rahim Uddin deposited 1500.0. New balance: 6500.0
 *     Sabbir Hossain Robin withdrew 2000.0. New balance: 10000.0
 *     Withdrawal of 500.0 refused for Tanvir Ahmed: balance cannot go below 500.0.
 *     Deposit refused: -200.0 is not a valid amount.
 *
 *     === Static utility method ===
 *     Is 250.0 a valid amount? true
 *     Is 0.0 a valid amount?   false
 *
 *     === Yearly interest at 4.0% ===
 *     Rahim Uddin  : 260.0
 *     Sabbir Hossain Robin : 400.0
 *     Tanvir Ahmed : 32.0
 *
 *     === Yearly interest at 5.0% ===
 *     Rahim Uddin  : 325.0
 *     Sabbir Hossain Robin : 500.0
 *     Tanvir Ahmed : 40.0
 *
 *     === Summary ===
 *     Bank            : Shapla Bank
 *     Accounts opened : 3
 *     Rahim's account number is still 1001
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Look at the ORDER of the first three lines. The "[static block]"
 *     line comes BETWEEN "=== Program started ===" and "Accounts opened
 *     so far: 0". The first println does not touch BankAccount. The
 *     second one calls BankAccount.getTotalAccounts(), the first use of
 *     the class, so Java loads the class and runs its static block
 *     BEFORE that line is printed. The static block runs only ONCE: it
 *     does not run again when the three accounts are created.
 *     বাংলায়: প্রথম তিন লাইনের ক্রম খেয়াল করো। "[static block]" লাইনটা
 *     মাঝখানে এসেছে, কারণ দ্বিতীয় println-এ প্রথমবার BankAccount ক্লাস
 *     ব্যবহার হয়েছে। তখন Java ক্লাসটা লোড করে static block চালায়, তারপর
 *     "Accounts opened so far: 0" ছাপে। static block পুরো প্রোগ্রামে
 *     মাত্র একবারই চলে; তিনটা অবজেক্ট বানানোর সময় আর চলেনি।
 *
 *  2. Account numbers 1001, 1002, 1003 and "Total accounts: 3" come
 *     from STATIC variables. nextAccountNumber and totalAccounts have
 *     only ONE copy, shared by all accounts, so every new account sees
 *     the number the previous one left behind.
 *     বাংলায়: 1001, 1002, 1003 আর "Total accounts: 3" এসেছে static
 *     ভেরিয়েবল থেকে। nextAccountNumber আর totalAccounts-এর একটাই কপি,
 *     সব অ্যাকাউন্ট মিলে সেটা ব্যবহার করে। তাই প্রতিটি নতুন অ্যাকাউন্ট
 *     আগেরটার রেখে যাওয়া মান থেকে পরের নম্বর পায়।
 *
 *  3. Two transactions are refused:
 *       - Tanvir: 800 - 500 = 300, which is below MIN_BALANCE (500.0).
 *       - deposit(-200.0): isValidAmount() checks amount > 0.
 *     Because the test is > (not >=), "Is 0.0 a valid amount?" also
 *     prints false.
 *     বাংলায়: দুটো লেনদেন বাতিল হয়েছে। Tanvir তুললে থাকত 300, যা
 *     MIN_BALANCE 500-এর কম। আর -200 বৈধ অঙ্ক নয়, কারণ শর্ত amount > 0।
 *     শর্তটা > (>= নয়), তাই 0.0-ও false দেখায়।
 *
 *  4. ONE line, BankAccount.setInterestRate(0.05), changed the interest
 *     of ALL three accounts, because interestRate is static (one shared
 *     value). The numbers: 6500 * 0.04 = 260.0, 10000 * 0.04 = 400.0,
 *     800 * 0.04 = 32.0 (Tanvir still has 800: his withdrawal failed).
 *     The rate shows as "4.0%" because interestRate * 100 is a double.
 *     The extra space after "Rahim Uddin" is typed in the code ("  : ")
 *     so that the colons line up.
 *     বাংলায়: interestRate static, তাই এক লাইনেই তিনজনের সুদ বদলে গেছে।
 *     Tanvir-এর টাকা তোলা বাতিল হয়েছিল, তাই তার ব্যালান্স এখনো 800 আর
 *     সুদ 32.0। interestRate * 100 একটা double, তাই "4.0%" দেখায়।
 *     "Rahim Uddin"-এর পরের বাড়তি স্পেস কোডেই লেখা, কোলনগুলো এক লাইনে
 *     রাখার জন্য।
 *
 *  5. final means "set once, never change". If you remove the // in
 *     STEP 6 and write  BankAccount.MIN_BALANCE = 100.0;  the program
 *     does not compile:
 *         error: cannot assign a value to static final variable MIN_BALANCE
 *     The last line proves the final accountNumber never changed:
 *     "Rahim's account number is still 1001".
 *     বাংলায়: final মানে একবার মান বসালে আর বদলানো যায় না। MIN_BALANCE-এ
 *     নতুন মান দিতে গেলে ওপরের compile error আসে। শেষ লাইনটা দেখায় যে
 *     final accountNumber একটুও বদলায়নি।
 *
 *  6. Static members are used with the CLASS name, with no object:
 *     BankAccount.getTotalAccounts(), BankAccount.MIN_BALANCE. That is
 *     why Main can ask for the total even before any account exists.
 *     বাংলায়: static জিনিস ক্লাসের নাম দিয়ে ব্যবহার করা হয়, অবজেক্ট
 *     লাগে না। তাই কোনো অ্যাকাউন্ট তৈরির আগেই Main মোট সংখ্যা (0) জানতে
 *     পেরেছে।
 */
