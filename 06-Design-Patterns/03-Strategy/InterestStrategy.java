// =============================================================
// InterestStrategy: strategy interface (Practice.java, Example 3).
// =============================================================

public interface InterestStrategy {

    // yearlyRate: 0.08 means 8% per year
    double calculateInterest(double principal, double yearlyRate, int years);
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java InterestStrategy.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: InterestStrategy
 *
 *  That is NOT a bug. InterestStrategy is an interface (a contract) with
 *  no main() method. Practice.java uses it (through FixedDeposit), so
 *  run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। InterestStrategy একটা interface, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  Nothing! It only promises calculateInterest(...). The three
 *  implementations return 24000.0 (SimpleInterest), about 25971.2
 *  (CompoundInterest) and 26000.0 (the promo lambda), which become:
 *     Simple interest   | interest  24000.00 | you get 124000.00 Tk
 *     Compound interest | interest  25971.20 | you get 125971.20 Tk
 *     Promo (+2000 Tk)  | interest  26000.00 | you get 126000.00 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The rate is a fraction: 0.08 means 8%. Pass 8 instead and the
 *     simple interest becomes 100000 x 8 x 3 = 2400000, 100 times too
 *     big, with no error.
 *     বাংলায়: rate ভগ্নাংশে দিতে হয়: 0.08 মানে 8%। 8 দিলে সুদ ১০০ গুণ
 *     বেশি হবে (2400000), অথচ কোনো error আসবে না।
 *
 *  2. One abstract method, so the promo rule in Practice can be a
 *     lambda: (principal, rate, years) -> principal * rate * years + 2000
 *     বাংলায়: একটাই abstract মেথড, তাই Practice-এর promo নিয়মটা একটা
 *     lambda দিয়েই লেখা গেছে।
 */
