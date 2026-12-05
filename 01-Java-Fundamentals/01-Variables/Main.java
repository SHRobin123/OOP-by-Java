// =============================================================
// Topic 01: Variables
// Example: a simple bank account
//
// How to run (from this folder):
//   javac Main.java    -> compiles Main.java into Main.class
//   java Main          -> runs the program
// Or in one step:
//   java Main.java
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Declare and initialize variables
        // (create the boxes and put a value in each one)
        String accountHolder = "Rahim Uddin";   // text            -> String
        int accountNumber = 1001;               // whole number    -> int
        double balance = 5000.0;                // decimal number  -> double
        int transactionCount = 0;               // no transactions yet

        System.out.println("======= Account Opened =======");
        System.out.println("Holder       : " + accountHolder);
        System.out.println("Account No.  : " + accountNumber);
        System.out.println("Balance      : " + balance);

        // STEP 2: Deposit money
        // Update balance using its OLD value
        double depositAmount = 1500.0;
        balance = balance + depositAmount;          // 5000.0 + 1500.0 = 6500.0
        transactionCount = transactionCount + 1;    // 0 + 1 = 1

        System.out.println();                       // empty line for spacing
        System.out.println("Deposited    : " + depositAmount);
        System.out.println("Balance      : " + balance);

        // STEP 3: Withdraw money
        // Same variables, updated again
        double withdrawAmount = 2000.0;
        balance = balance - withdrawAmount;         // 6500.0 - 2000.0 = 4500.0
        transactionCount = transactionCount + 1;    // 1 + 1 = 2

        System.out.println();
        System.out.println("Withdrew     : " + withdrawAmount);
        System.out.println("Balance      : " + balance);

        // STEP 4: Summary
        // The variables now hold their LATEST values
        System.out.println();
        System.out.println("=== Summary ===");
        System.out.println(accountHolder + " made " + transactionCount + " transactions.");
        System.out.println("Final balance: " + balance);
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === Account Opened ===
 *     Holder       : Rahim Uddin
 *     Account No.  : 1001
 *     Balance      : 5000.0
 *
 *     Deposited    : 1500.0
 *     Balance      : 6500.0
 *
 *     Withdrew     : 2000.0
 *     Balance      : 4500.0
 *
 *     === Summary ===
 *     Rahim Uddin made 2 transactions.
 *     Final balance: 4500.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Balance prints as "5000.0", not "5000", because balance is a double.
 *     A double always shows at least one digit after the point.
 *     accountNumber and transactionCount are int, so they print with no
 *     point: 1001 and 2.
 *     বাংলায়: balance হলো double, আর double ছাপার সময় দশমিকের পরে অন্তত
 *     একটা অঙ্ক দেখায়, তাই 5000 নয়, 5000.0 আসে। accountNumber আর
 *     transactionCount হলো int, তাই এদের কোনো দশমিক নেই।
 *
 *  2. The same variable shows three values: 5000.0, then 6500.0, then
 *     4500.0. Java runs the lines from top to bottom, and each println
 *     shows the value the variable has AT THAT MOMENT.
 *     balance = balance + depositAmount reads the OLD value, adds to it,
 *     and stores the NEW value back in the same box. The old value is
 *     gone.
 *     বাংলায়: Java ওপর থেকে নিচে লাইন ধরে চলে, আর println ঠিক সেই
 *     মুহূর্তে ভেরিয়েবলে যে মান আছে সেটাই দেখায়।
 *     balance = balance + depositAmount আগে পুরোনো মানটা পড়ে, যোগ করে,
 *     তারপর নতুন মানটা একই বাক্সে রেখে দেয়; পুরোনো মান আর থাকে না। তাই
 *     একই balance তিনবার তিন রকম দেখায়।
 *
 *  3. "made 2 transactions": transactionCount started at 0 and went up by
 *     1 after the deposit and again after the withdrawal (0 -> 1 -> 2).
 *     This is the counter pattern: count = count + 1.
 *     বাংলায়: transactionCount শুরু হয় 0 থেকে; জমা দেওয়ার পর 1 বাড়ে,
 *     তোলার পর আবার 1 বাড়ে (0 -> 1 -> 2)। এটাই counter-এর কৌশল:
 *     count = count + 1।
 *
 *  4. The empty lines come from System.out.println() with nothing inside.
 *     The + between text and a number joins them into one piece of text:
 *     "Account No.  : " + 1001 becomes "Account No.  : 1001".
 *     বাংলায়: ফাঁকা লাইনগুলো আসে ভেতরে কিছু ছাড়া println() থেকে। লেখা
 *     (String) আর সংখ্যার মাঝে + দিলে দুটো জোড়া লেগে একটা লেখা হয়ে যায়।
 *
 *  5. Common mistake: putting a decimal into an int. If you write
 *     int balance = 5000.0; javac stops, and the first error is:
 *         error: incompatible types: possible lossy conversion from double to int
 *     An int has no room for the ".0" part, so Java will not do it
 *     silently.
 *     বাংলায়: int-এ দশমিক সংখ্যা রাখতে গেলে ওপরের error আসে। int দশমিকের
 *     অংশ রাখতে পারে না, তাই মান হারানোর ঝুঁকি দেখে Java নিজে থেকে এটা করে
 *     না।
 *
 *  6. Two ways to run this file give the SAME output: "java Main.java"
 *     (one step, no .class file is made), or "javac Main.java" and then
 *     "java Main" (two steps; the second command has no .java at the end,
 *     because it runs the compiled Main.class).
 *     বাংলায়: দুইভাবে চালানো যায়, আউটপুট একই: এক ধাপে java Main.java
 *     (কোনো .class ফাইল তৈরি হয় না), অথবা আগে javac Main.java দিয়ে
 *     কম্পাইল করে তারপর java Main (এখানে .java লিখবে না, কারণ এটা কম্পাইল
 *     হওয়া Main.class চালায়)।
 */
