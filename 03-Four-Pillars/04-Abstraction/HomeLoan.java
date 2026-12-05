// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: HomeLoan.java  (used by Practice.java, Example 2)
// =============================================================

public class HomeLoan extends Loan {

    public HomeLoan(String borrowerName, double principal, int years) {
        super(borrowerName, principal, years);
    }

    @Override
    public double getInterestRate() {
        return 9.0;                // example rate
    }

    @Override
    public String getLoanType() {
        return "Home loan";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java HomeLoan.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: HomeLoan
 *
 *  That is NOT a bug. HomeLoan is a blueprint (a CHILD of Loan) with no
 *  main() method. Practice.java uses it (Example 2), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। HomeLoan একটা ব্লুপ্রিন্ট (Loan-এর child),
 *  এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints NOTHING itself. home.printSummary() (written in
 *  Loan) uses this class's two answers, "Home loan" and 9.0:
 *     Home loan for Kamal Hossain
 *       Amount     : 2000000.00 Tk for 10 years at 9.0%
 *       Interest   : 1800000.00 Tk
 *       Per month  : 31666.67 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. HomeLoan only answers two questions: "what kind of loan?" and
 *     "what rate?". All the maths and printing is shared code in Loan.
 *     বাংলায়: HomeLoan শুধু দুটো প্রশ্নের উত্তর দেয়: কোন ধরনের লোন, আর
 *     সুদের হার কত। হিসাব আর ছাপার কাজ Loan-এর কোড করে।
 *
 *  2. The rate prints as "9.0%" because getInterestRate() returns a
 *     double. Even  return 9;  would still print "9.0%" (tested).
 *     বাংলায়: return type double, তাই 9.0% ছাপা হয়; return 9 লিখলেও
 *     ছাপা হতো 9.0%।
 *
 *  3. In Practice the variable is  Loan home = new HomeLoan(...); : the
 *     type is the abstract parent, but the object is a HomeLoan, so
 *     THIS class's getInterestRate() runs.
 *     বাংলায়: variable-এর type abstract Loan, কিন্তু অবজেক্ট HomeLoan,
 *     তাই এই ক্লাসের মেথডই চলে।
 */
