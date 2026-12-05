// =============================================================
// CompoundInterest: concrete strategy (Practice.java, Example 3).
// Interest is added to the balance every year, so next year's
// interest is calculated on a bigger amount.
// Interest = principal x (1 + rate)^years - principal
// =============================================================

public class CompoundInterest implements InterestStrategy {

    @Override
    public double calculateInterest(double principal, double yearlyRate, int years) {
        return principal * Math.pow(1 + yearlyRate, years) - principal;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CompoundInterest.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CompoundInterest
 *
 *  That is NOT a bug. CompoundInterest is a strategy class with no
 *  main() method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CompoundInterest একটা strategy ক্লাস, এতে
 *  main() নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  Nothing! calculateInterest() prints nothing. It RETURNS the interest
 *  for 100000 Tk at 8% for 3 years (about 25971.2), and FixedDeposit
 *  prints it:
 *     Compound interest | interest  25971.20 | you get 125971.20 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Year by year: 100000 -> 108000 -> 116640 -> 125971.20. Each
 *     year's interest is on the NEW, bigger balance, so compound
 *     (25971.20) gives more than simple interest (24000.00).
 *     বাংলায়: প্রতি বছরের সুদ নতুন (বড়) ব্যালান্সের ওপর হিসাব হয়:
 *     100000 -> 108000 -> 116640 -> 125971.20। তাই compound (25971.20)
 *     simple-এর (24000.00) চেয়ে বেশি দেয়।
 *
 *  2. The exact double returned is 25971.20000000001: a tiny rounding
 *     error, normal for double. You don't see it because FixedDeposit
 *     prints with %9.2f, which rounds to 2 decimals.
 *     বাংলায়: আসলে ফেরত আসে 25971.20000000001 (double-এ এমন ছোট্ট ভুল
 *     স্বাভাবিক)। FixedDeposit %9.2f দিয়ে দুই দশমিকে গোল করে ছাপে, তাই
 *     এটা চোখে পড়ে না।
 */
