// =============================================================
// DiscountRule.java (used by Practice.java, Example 3)
// A FUNCTIONAL interface: exactly ONE abstract method.
// In 05-Advanced you'll implement interfaces like this with a
// one-line lambda; here we use normal classes.
// =============================================================

@FunctionalInterface
public interface DiscountRule {

    double apply(double price);   // the ONE abstract method
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java DiscountRule.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: DiscountRule
 *
 *  That is NOT a bug. DiscountRule is an interface (a contract) with no
 *  main() method. Practice.java uses it (Example 3), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। DiscountRule একটা ইন্টারফেস, এতে main()
 *  নেই। Practice.java (Example 3) এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  DiscountRule prints NOTHING. Practice.showDiscount() prints one line
 *  per rule, and the number after "->" is what rule.apply(price)
 *  returns:
 *     10% student discount: 2000.0 -> 1800.0
 *     300 Tk coupon: 2000.0 -> 1700.0
 *     Eid sale 25%: 2000.0 -> 1500.0
 *     2500 Tk coupon: 2000.0 -> 0.0
 *  Lines 1 and 3 use PercentageDiscount.apply(); lines 2 and 4 use
 *  FlatDiscount.apply().
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. A FUNCTIONAL interface has exactly ONE abstract method (here
 *     apply). @FunctionalInterface asks the compiler to check that. Add
 *     a second abstract method and  javac DiscountRule.java  says:
 *         error: Unexpected @FunctionalInterface annotation
 *           DiscountRule is not a functional interface
 *             multiple non-overriding abstract methods found in interface DiscountRule
 *     বাংলায়: functional interface-এ ঠিক একটা abstract মেথড থাকে।
 *     @FunctionalInterface কম্পাইলারকে সেটা যাচাই করতে বলে; দ্বিতীয় একটা
 *     abstract মেথড যোগ করলে ওপরের error আসে।
 *
 *  2. showDiscount(String, DiscountRule, double) works with ANY rule
 *     object, so four different discounts use the same method. In
 *     05-Advanced you will pass a one-line lambda instead of a class.
 *     বাংলায়: showDiscount() যেকোনো DiscountRule নেয়, তাই চার রকম ছাড়
 *     একই মেথডে চলে। 05-Advanced-এ ক্লাসের বদলে এক লাইনের lambda দেবে।
 */
