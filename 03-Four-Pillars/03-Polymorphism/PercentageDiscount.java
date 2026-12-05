// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: PercentageDiscount.java  (used by Practice.java, Example 4)
// =============================================================

public class PercentageDiscount extends Discount {

    private double percent;

    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    @Override
    public double apply(double price) {
        return price - price * percent / 100;
    }

    @Override
    public String getLabel() {
        return percent + "% off";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PercentageDiscount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PercentageDiscount
 *
 *  That is NOT a bug. PercentageDiscount is a blueprint (a CHILD of
 *  Discount) with no main() method. Practice.java uses it (Example 4),
 *  so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PercentageDiscount একটা ব্লুপ্রিন্ট
 *  (Discount-এর child), এতে main() নেই। Practice.java এটা ব্যবহার করে,
 *  তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints nothing; it returns values to printBill().
 *  For new PercentageDiscount(15), getLabel() returns "15.0% off" and
 *  apply(1800.0) returns 1530.0, so Practice prints:
 *     15.0% off -> pay 1530.0 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The maths: 1800.0 - 1800.0 x 15 / 100 = 1800.0 - 270.0 = 1530.0.
 *     বাংলায়: হিসাব: 1800.0 থেকে 15% (270.0) বাদ = 1530.0।
 *
 *  2. "15.0% off": percent is a double, so 15 is stored as 15.0. The
 *     "%" is just a character in the String.
 *     বাংলায়: percent double, তাই 15 ছাপা হয় 15.0; "%" শুধু একটা চিহ্ন।
 *
 *  3. printBill() does not know it got a PercentageDiscount. It just
 *     calls apply() and getLabel(), and Java runs THIS class's versions.
 *     বাংলায়: printBill() জানে না কোন ধরনের discount পেয়েছে; সে শুধু
 *     apply() আর getLabel() ডাকে, আর Java এই ক্লাসের version চালায়।
 */
