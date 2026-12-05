// =============================================================
// SimpleInterest: concrete strategy (Practice.java, Example 3).
// Interest = principal x rate x years
// =============================================================

public class SimpleInterest implements InterestStrategy {

    @Override
    public double calculateInterest(double principal, double yearlyRate, int years) {
        return principal * yearlyRate * years;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java SimpleInterest.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: SimpleInterest
 *
 *  That is NOT a bug. SimpleInterest is a strategy class with no main()
 *  method. Practice.java uses it (as FixedDeposit's default), so run
 *  that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। SimpleInterest একটা strategy ক্লাস, এতে
 *  main() নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  Nothing! calculateInterest() RETURNS 100000 x 0.08 x 3 = 24000.0,
 *  and FixedDeposit prints the line:
 *     Simple interest   | interest  24000.00 | you get 124000.00 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Simple interest is paid on the ORIGINAL 100000 only: 8000 every
 *     year, 24000 in 3 years. That is why it is less than compound
 *     interest (25971.20).
 *     বাংলায়: simple interest শুধু আসল 100000-এর ওপর: প্রতি বছর 8000,
 *     ৩ বছরে 24000। তাই এটা compound (25971.20)-এর চেয়ে কম।
 *
 *  2. Practice never writes "new SimpleInterest()". FixedDeposit uses it
 *     as the default strategy, so the first line needs no setter call.
 *     বাংলায়: Practice কোথাও new SimpleInterest() লেখে না; FixedDeposit
 *     এটাকে default strategy হিসেবে নিজেই রাখে।
 */
