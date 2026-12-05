// =============================================================
// FixedDeposit: the context (Practice.java, Example 3).
// A bank fixed deposit whose interest rule can be swapped.
// =============================================================

public class FixedDeposit {

    private double principal;
    private double yearlyRate;
    private int years;
    private InterestStrategy interestStrategy = new SimpleInterest();   // default

    public FixedDeposit(double principal, double yearlyRate, int years) {
        this.principal = principal;
        this.yearlyRate = yearlyRate;
        this.years = years;
    }

    public void setInterestStrategy(InterestStrategy interestStrategy) {
        this.interestStrategy = interestStrategy;
    }

    public void printMaturity(String label) {
        double interest = interestStrategy.calculateInterest(principal, yearlyRate, years);
        System.out.println(String.format("%-18s| interest %9.2f | you get %.2f Tk",
                label, interest, principal + interest));
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java FixedDeposit.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: FixedDeposit
 *
 *  That is NOT a bug. FixedDeposit is a blueprint (the context) with no
 *  main() method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। FixedDeposit একটা ব্লুপ্রিন্ট (context), এতে
 *  main() নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  printMaturity("Simple interest")    (default strategy) prints:
 *     Simple interest   | interest  24000.00 | you get 124000.00 Tk
 *  printMaturity("Compound interest")  (CompoundInterest) prints:
 *     Compound interest | interest  25971.20 | you get 125971.20 Tk
 *  printMaturity("Promo (+2000 Tk)")   (a lambda)         prints:
 *     Promo (+2000 Tk)  | interest  26000.00 | you get 126000.00 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The first line needs no setInterestStrategy() call: the field
 *     starts as new SimpleInterest(), a safe default.
 *     বাংলায়: প্রথম লাইনের জন্য setInterestStrategy() লাগেনি, কারণ
 *     ফিল্ডটা শুরু থেকেই new SimpleInterest() (নিরাপদ default)।
 *
 *  2. %-18s pads the label to 18 characters, %9.2f writes the interest
 *     in 9 characters with 2 decimals (" 24000.00"), so the "|" signs
 *     line up. "you get" = principal + interest, e.g. 100000 + 24000.
 *     বাংলায়: %-18s লেবেলকে ১৮ ঘর আর %9.2f সুদকে ৯ ঘরে দুই দশমিকে
 *     লেখে, তাই "|" চিহ্নগুলো সোজা থাকে। "you get" = আসল + সুদ।
 *
 *  3. printMaturity() never asks WHICH rule it has; it just calls
 *     interestStrategy.calculateInterest(...). The same method gives
 *     three different numbers.
 *     বাংলায়: printMaturity() জানতেই চায় না কোন নিয়ম বসানো আছে; সে
 *     শুধু calculateInterest(...) কল করে। একই মেথড তিন রকম ফল দেয়।
 */
