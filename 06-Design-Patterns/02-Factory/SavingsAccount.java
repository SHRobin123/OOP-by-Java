// =============================================================
// SavingsAccount: concrete product (Practice.java, Example 2).
// =============================================================

public class SavingsAccount extends BankAccount {

    public SavingsAccount(String holder, double balance) {
        super(holder, balance);
    }

    @Override
    public String getType() {
        return "Savings";
    }

    @Override
    public double getYearlyInterestRate() {
        return 0.06;   // 6% per year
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
 *  That is NOT a bug. SavingsAccount has no main() method. Practice.java
 *  gets it from AccountFactory (Example 2), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। SavingsAccount-এ main() নেই। Practice.java
 *  (Example 2) AccountFactory থেকে এটা পায়, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints nothing itself. It returns "Savings" and 0.06, and
 *  rahim.printSummary() (written in BankAccount) uses them to print:
 *     Savings account of Rahim Uddin | balance 20000.00 | interest per year 1200.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. 0.06 means 6%, so the interest is 20000.0 x 0.06 = 1200.0,
 *     printed with %.2f as "1200.00".
 *     বাংলায়: 0.06 মানে 6%, তাই সুদ = 20000 x 0.06 = 1200.00।
 *
 *  2. The factory only allows this account when the first deposit is at
 *     least 500 Tk. That is why Sabbir's 200 Tk request in Practice
 *     never reaches this class.
 *     বাংলায়: প্রথম জমা কমপক্ষে 500 টাকা হলে তবেই factory এই অ্যাকাউন্ট
 *     বানায়; তাই Sabbir-এর 200 টাকার অনুরোধ এই ক্লাস পর্যন্ত পৌঁছায়ই না।
 */
