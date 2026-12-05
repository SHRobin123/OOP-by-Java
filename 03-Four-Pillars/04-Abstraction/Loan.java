// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: Loan.java  (used by Practice.java, Example 2)
//
// An abstract class with a constructor that VALIDATES, concrete
// methods that do the maths, and one abstract method: the
// interest rate, which depends on the kind of loan.
// =============================================================

public abstract class Loan {

    private String borrowerName;
    private double principal;     // the amount borrowed
    private int years;

    public Loan(String borrowerName, double principal, int years) {
        this.borrowerName = borrowerName;
        if (principal > 0) {
            this.principal = principal;
        } else {
            this.principal = 0;
        }
        if (years > 0) {
            this.years = years;
        } else {
            this.years = 1;
        }
    }

    // Each kind of loan has its own yearly rate (in percent)
    public abstract double getInterestRate();

    public abstract String getLoanType();

    // Concrete: simple interest = principal x rate x years
    public double calculateTotalInterest() {
        return principal * getInterestRate() / 100 * years;
    }

    public double calculateMonthlyInstallment() {
        return (principal + calculateTotalInterest()) / (years * 12);
    }

    public void printSummary() {
        System.out.println(getLoanType() + " for " + borrowerName);
        System.out.println("  Amount     : " + String.format("%.2f", principal) + " Tk for " + years + " years at "
                + getInterestRate() + "%");
        System.out.println("  Interest   : " + String.format("%.2f", calculateTotalInterest()) + " Tk");
        System.out.println("  Per month  : " + String.format("%.2f", calculateMonthlyInstallment()) + " Tk");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Loan.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Loan
 *
 *  That is NOT a bug. Loan is an ABSTRACT class with no main() method
 *  (the message is the same as for a normal class). Practice.java uses
 *  it (Example 2), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Loan একটা abstract ক্লাস, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে (Example 2), তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  ALL the loan lines are printed by printSummary(), written here:
 *     Home loan for Kamal Hossain
 *       Amount     : 2000000.00 Tk for 10 years at 9.0%
 *       Interest   : 1800000.00 Tk
 *       Per month  : 31666.67 Tk
 *     Personal loan for Sumaiya Akter
 *       Amount     : 200000.00 Tk for 2 years at 12.0%
 *       Interest   : 48000.00 Tk
 *       Per month  : 10333.33 Tk
 *  Only the words "Home loan" / "Personal loan" and the rates 9.0 and
 *  12.0 come from the CHILD's getLoanType() and getInterestRate().
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Simple interest = principal x rate / 100 x years.
 *     Home: 2000000 x 9 / 100 x 10 = 1800000. Per month:
 *     (2000000 + 1800000) / (10 x 12) = 31666.666..., shown as 31666.67.
 *     Personal: 200000 x 12 / 100 x 2 = 48000, and 248000 / 24 =
 *     10333.333..., shown as 10333.33.
 *     বাংলায়: সরল সুদ = মূলধন x হার / 100 x বছর। মাসিক কিস্তি = (মূলধন +
 *     সুদ) / মোট মাস। "%.2f" দুই দশমিকে round করে: 31666.67, 10333.33।
 *
 *  2. Amounts use String.format("%.2f"), so 2000000.0 prints as
 *     "2000000.00" (no commas). The rate is NOT formatted, so it prints
 *     as a plain double: "9.0%", "12.0%".
 *     বাংলায়: টাকার অঙ্ক "%.2f" দিয়ে ছাপা, তাই 2000000.00 (কমা ছাড়া)।
 *     সুদের হার format করা হয়নি, তাই সাধারণ double: 9.0%, 12.0%।
 *
 *  3. The constructor validates: a principal of 0 or less becomes 0,
 *     and years of 0 or less becomes 1 (so years x 12 is never 0 in
 *     the division). Both loans here are valid, so nothing changes.
 *     বাংলায়: constructor যাচাই করে: ভুল principal হলে 0, ভুল years হলে
 *     1 (যাতে 0 দিয়ে ভাগ না হয়)। এখানে দুটো লোনই ঠিক আছে।
 *
 *  4. Loan has abstract methods, so the class must be abstract. Remove
 *     "abstract" from the class line and you get:
 *         error: Loan is not abstract and does not override abstract method getLoanType() in Loan
 *     বাংলায়: abstract মেথড থাকলে ক্লাসটাকেও abstract হতে হবে; না লিখলে
 *     ওপরের error আসে।
 */
