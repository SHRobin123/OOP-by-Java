// =============================================================
// DiscountStrategy: the STRATEGY interface.
// Every discount rule answers one question:
//   "For this subtotal, how many Taka should we take off?"
//
// It has exactly ONE abstract method, so it is a functional
// interface: a lambda can be a strategy too (see Main, STEP 4).
// =============================================================

@FunctionalInterface
public interface DiscountStrategy {

    // Returns the DISCOUNT amount in Tk (not the final price)
    double calculateDiscount(double subtotal);
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java DiscountStrategy.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: DiscountStrategy
 *
 *  That is NOT a bug. DiscountStrategy is an interface (a contract)
 *  with no main() method. Main.java uses it (through ShoppingCart), so
 *  run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। DiscountStrategy একটা interface (চুক্তি),
 *  এতে main() নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান
 *  করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Nothing! An interface has no code to run. It only promises that
 *  every strategy has  double calculateDiscount(double subtotal).
 *  Each strategy's answer fills the "discount" column in Main:
 *  NoDiscount 0.00, PercentageDiscount(10) 450.00, FlatDiscount(300)
 *  300.00, EidSaleDiscount 1000.00 and the STEP 4 lambda 225.00.
 *  For example, the lambda strategy in STEP 4 gives this line:
 *     Student coupon 5%         | subtotal 4500.00 | discount  225.00 | total 4275.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. ONE abstract method = a functional interface, so a lambda can be
 *     a strategy (STEP 4). @FunctionalInterface asks javac to check
 *     this. Add a second abstract method and javac says:
 *         error: Unexpected @FunctionalInterface annotation
 *           DiscountStrategy is not a functional interface
 *             multiple non-overriding abstract methods found in interface DiscountStrategy
 *     বাংলায়: একটাই abstract মেথড থাকলে সেটা functional interface, তাই
 *     lambda দিয়েও strategy বানানো যায় (STEP 4)। @FunctionalInterface
 *     javac-কে এটা পরীক্ষা করতে বলে; দ্বিতীয় মেথড যোগ করলে ওপরের error।
 *
 *  2. Interface methods are public automatically. If a strategy class
 *     forgets "public" before calculateDiscount (say, in NoDiscount),
 *     javac says:
 *         error: calculateDiscount(double) in NoDiscount cannot implement calculateDiscount(double) in DiscountStrategy
 *           attempting to assign weaker access privileges; was public
 *     বাংলায়: interface-এর মেথড নিজে থেকেই public। কোনো strategy ক্লাসে
 *     calculateDiscount-এর আগে public না লিখলে ওপরের error আসে।
 */
