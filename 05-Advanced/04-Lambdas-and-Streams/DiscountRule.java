// =============================================================
// DiscountRule: our OWN functional interface (used by Practice.java)
// "Functional" = exactly ONE abstract method, so a lambda can implement it.
// =============================================================

@FunctionalInterface    // optional, but the compiler then checks there is exactly one abstract method
public interface DiscountRule {

    double apply(double price);   // takes the original price, returns the new price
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
 *  That is NOT a bug. DiscountRule is an interface with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। DiscountRule একটা interface, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 *  (The message says "class" even though DiscountRule is an interface.
 *  The launcher uses the word "class" for every kind of type.)
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  DiscountRule prints NOTHING and has no code at all. It only names
 *  ONE method, apply(price). The three lambdas in Practice supply the
 *  code, and printPrice() calls rule.apply(price):
 *    eidSale.apply(2500.0)      returns 2000.0
 *    flat100.apply(2500.0)      returns 2400.0
 *    noDiscount.apply(2500.0)   returns 2500.0
 *
 *  so Practice prints:
 *     Eid sale (20% off): 2500.0 -> 2000.0
 *     Flat 100 Tk off: 2500.0 -> 2400.0
 *     No discount: 2500.0 -> 2500.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. An interface is a CONTRACT. A functional interface has exactly ONE
 *     abstract method, so a lambda can fill it in: price -> price * 0.80
 *     IS the body of apply().
 *     বাংলায়: interface একটা চুক্তি। এতে ঠিক একটা abstract মেথড থাকলে
 *     lambda দিয়ে সেটার কোড লিখে দেওয়া যায়।
 *
 *  2. @FunctionalInterface makes the compiler check that rule. Add a
 *     second abstract method (for example  String label();) and javac
 *     says:
 *         error: Unexpected @FunctionalInterface annotation
 *     with the reason "multiple non-overriding abstract methods found in
 *     interface DiscountRule".
 *     বাংলায়: @FunctionalInterface থাকলে কম্পাইলার দেখে নেয় যে মেথড
 *     ঠিক একটাই। দুটো abstract মেথড দিলে ওপরের error আসে।
 *
 *  3. You cannot write new DiscountRule() by itself: an interface has no
 *     code to run. You need a lambda (or a class that implements it).
 *     বাংলায়: interface থেকে সরাসরি new দিয়ে অবজেক্ট বানানো যায় না;
 *     lambda বা implement করা ক্লাস লাগে।
 */
