// =============================================================
// CurrentAccount: concrete product (Practice.java, Example 2).
// =============================================================

public class CurrentAccount extends BankAccount {

    public CurrentAccount(String holder, double balance) {
        super(holder, balance);
    }

    @Override
    public String getType() {
        return "Current";
    }

    @Override
    public double getYearlyInterestRate() {
        return 0.0;    // current accounts earn no interest
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CurrentAccount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CurrentAccount
 *
 *  That is NOT a bug. CurrentAccount has no main() method. Practice.java
 *  gets it from AccountFactory (Example 2), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CurrentAccount-এ main() নেই। Practice.java
 *  (Example 2) AccountFactory থেকে এটা পায়, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints nothing itself. It returns "Current" and 0.0, and
 *  karim.printSummary() (written in BankAccount) uses them to print:
 *     Current account of Karim Traders | balance 150000.00 | interest per year 0.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. super(holder, balance) passes the values up to the BankAccount
 *     constructor, because holder and balance are private fields of
 *     BankAccount.
 *     বাংলায়: holder আর balance হলো BankAccount-এর private ফিল্ড, তাই
 *     super(holder, balance) দিয়ে মানগুলো BankAccount-এর কনস্ট্রাক্টরে
 *     পাঠানো হয়।
 *
 *  2. interest = 150000.0 x 0.0 = 0.0, printed with %.2f as "0.00". If
 *     you delete getYearlyInterestRate() here, it does not compile:
 *         error: CurrentAccount is not abstract and does not override abstract method getYearlyInterestRate() in BankAccount
 *     বাংলায়: সুদ = 150000 x 0.0 = 0.00। এই ক্লাস থেকে
 *     getYearlyInterestRate() মুছে দিলে ওপরের error আসে, কারণ abstract
 *     মেথড override করা বাধ্যতামূলক।
 */
