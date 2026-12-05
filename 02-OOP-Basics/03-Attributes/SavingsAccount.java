// =============================================================
// Topic 03: Attributes
// File: SavingsAccount.java  (model class used by Practice.java)
//
// Instance variables (different for each account) next to a
// static variable (the SAME for every account).
// Run Practice.java, not this file:
//   java Practice.java
// =============================================================

public class SavingsAccount {

    // Instance variables: each account has its own
    String owner;
    double balance;

    // Static variable: ONE value shared by all accounts
    static double interestRate = 5.0;   // percent per year

    SavingsAccount(String accountOwner, double startingBalance) {
        owner = accountOwner;
        balance = startingBalance;
    }

    void showYearlyInterest() {
        double interest = balance * interestRate / 100;     // local variable
        System.out.println(owner + ": balance " + balance + " Tk, rate " + interestRate
                + "%, yearly interest " + interest + " Tk");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java SavingsAccount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: SavingsAccount
 *
 *  That is NOT a bug. SavingsAccount is a blueprint with no main()
 *  method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। SavingsAccount একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  account1.showYearlyInterest()  and  account2.showYearlyInterest()
 *  with the starting rate (5.0) print:
 *     Rahim: balance 50000.0 Tk, rate 5.0%, yearly interest 2500.0 Tk
 *     Karim: balance 120000.0 Tk, rate 5.0%, yearly interest 6000.0 Tk
 *
 *  the same two calls after  SavingsAccount.interestRate = 6.5;  print:
 *     Rahim: balance 50000.0 Tk, rate 6.5%, yearly interest 3250.0 Tk
 *     Karim: balance 120000.0 Tk, rate 6.5%, yearly interest 7800.0 Tk
 *
 *  The line "The bank raises the rate to 6.5%" between them is printed
 *  by Practice, not by this class.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. interestRate is static: ONE value shared by all accounts.
 *     Practice changes it ONCE, through the class name, and both
 *     accounts use 6.5 from then on. The balances stay different
 *     because balance is an instance variable.
 *     বাংলায়: interestRate static, তাই সব অ্যাকাউন্টের একটাই মান।
 *     ক্লাসের নাম দিয়ে একবার বদলালেই দুটো অ্যাকাউন্ট 6.5 ব্যবহার করে।
 *     কিন্তু balance instance variable, তাই প্রত্যেকের আলাদা।
 *
 *  2. interest is a LOCAL variable: made fresh in every call:
 *     50000.0 * 5.0 / 100 = 2500.0, 120000.0 * 6.5 / 100 = 7800.0.
 *     বাংলায়: interest হলো local variable; প্রতিটি কলে নতুন করে হিসাব
 *     হয়, যেমন 120000.0 * 6.5 / 100 = 7800.0।
 *
 *  3. The println() is split over two lines of code, with + at the
 *     start of the second line, but it still prints ONE line.
 *     বাংলায়: println() কোডে দুই লাইনে লেখা, কিন্তু আউটপুটে এক লাইনই
 *     ছাপা হয়।
 */
