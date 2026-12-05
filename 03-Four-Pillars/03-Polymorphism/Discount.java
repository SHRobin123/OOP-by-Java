// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: Discount.java  (used by Practice.java, Example 4)
//
// "No discount". PercentageDiscount and FlatDiscount override
// apply() and getLabel() with their own rules.
// =============================================================

public class Discount {

    public double apply(double price) {
        return price;              // no change
    }

    public String getLabel() {
        return "No discount";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Discount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Discount
 *
 *  That is NOT a bug. Discount is a blueprint (the PARENT of
 *  PercentageDiscount and FlatDiscount) with no main() method.
 *  Practice.java uses it (Example 4), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Discount একটা ব্লুপ্রিন্ট (দুই discount
 *  ক্লাসের parent), এতে main() নেই। Practice.java এটা ব্যবহার করে,
 *  তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints NOTHING; its methods return values. For
 *  printBill(price, new Discount()), getLabel() returns "No discount"
 *  and apply(1800.0) returns 1800.0, so Practice prints:
 *     No discount -> pay 1800.0 Tk
 *
 *  The other three bill lines come from the children's overridden
 *  getLabel() and apply().
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Discount has NO constructor written, so Java adds a default one
 *     (no parameters, empty body). That is why  new Discount()  works,
 *     and why the children's constructors do not need to call super(...)
 *     themselves: Java inserts super() for them.
 *     বাংলায়: Discount-এ কোনো constructor লেখা নেই, তাই Java নিজে একটা
 *     default constructor দেয়। এজন্য new Discount() চলে, আর child
 *     ক্লাসে super(...) না লিখলেও Java নিজেই super() বসিয়ে দেয়।
 *
 *  2. This parent is a real, usable option ("no discount"), not just an
 *     empty idea. In 04-Abstraction you will meet parents that you
 *     cannot create objects from.
 *     বাংলায়: এই parent নিজেও ব্যবহারযোগ্য ("no discount")। পরের টপিকে
 *     (Abstraction) এমন parent দেখবে যার অবজেক্টই বানানো যায় না।
 *
 *  3. printBill(double price, Discount discount) accepts ANY Discount.
 *     At runtime, each object's own getLabel() and apply() run, so the
 *     same printBill line gives four different results.
 *     বাংলায়: printBill() যেকোনো Discount নেয়; runtime-এ প্রতিটি অবজেক্টের
 *     নিজের মেথড চলে, তাই একই লাইন চার রকম ফল দেয়।
 */
