// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: PersonalLoan.java  (used by Practice.java, Example 2)
// =============================================================

public class PersonalLoan extends Loan {

    public PersonalLoan(String borrowerName, double principal, int years) {
        super(borrowerName, principal, years);
    }

    @Override
    public double getInterestRate() {
        return 12.0;               // example rate
    }

    @Override
    public String getLoanType() {
        return "Personal loan";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PersonalLoan.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PersonalLoan
 *
 *  That is NOT a bug. PersonalLoan is a blueprint (a CHILD of Loan) with
 *  no main() method. Practice.java uses it (Example 2), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PersonalLoan একটা ব্লুপ্রিন্ট (Loan-এর
 *  child), এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints NOTHING itself. personal.printSummary() (written
 *  in Loan) uses this class's two answers, "Personal loan" and 12.0:
 *     Personal loan for Sumaiya Akter
 *       Amount     : 200000.00 Tk for 2 years at 12.0%
 *       Interest   : 48000.00 Tk
 *       Per month  : 10333.33 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The maths: 200000 x 12 / 100 x 2 = 48000 interest; then
 *     (200000 + 48000) / 24 months = 10333.333..., shown as 10333.33.
 *     বাংলায়: সুদ 48000; মাসিক কিস্তি 248000 / 24 = 10333.333..., ছাপা
 *     হয় 10333.33।
 *
 *  2. PersonalLoan and HomeLoan differ ONLY in the two values they
 *     return. Same printSummary(), different numbers: that is the point
 *     of putting the shared code in the abstract parent.
 *     বাংলায়: দুই লোনের পার্থক্য শুধু দুটো return মানে; printSummary()
 *     একই। সাধারণ কোড abstract parent-এ রাখার সুবিধা এটাই।
 *
 *  3. A personal loan costs more per year (12.0% instead of 9.0%), but
 *     the total interest is smaller because it is only 2 years on a
 *     smaller amount.
 *     বাংলায়: সুদের হার বেশি (12.0%), কিন্তু টাকা কম আর মাত্র ২ বছর,
 *     তাই মোট সুদ কম।
 */
