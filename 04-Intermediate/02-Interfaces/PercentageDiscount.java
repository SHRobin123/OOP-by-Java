// =============================================================
// PercentageDiscount.java (used by Practice.java, Example 3)
// A discount of some percent, e.g. 10% off.
// =============================================================

public class PercentageDiscount implements DiscountRule {

    private final double percent;

    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    @Override
    public double apply(double price) {
        return price - price * percent / 100;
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
 *  That is NOT a bug. PercentageDiscount is a blueprint with no main()
 *  method. Practice.java uses it (Example 3), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PercentageDiscount একটা ব্লুপ্রিন্ট, এতে
 *  main() নেই। Practice.java (Example 3) এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  apply() prints nothing. It returns the new price, and
 *  Practice.showDiscount() prints it after "->":
 *     10% student discount: 2000.0 -> 1800.0
 *     Eid sale 25%: 2000.0 -> 1500.0
 *  (new PercentageDiscount(10.0) returns 1800.0, new
 *  PercentageDiscount(25.0) returns 1500.0.)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The math: 2000.0 - 2000.0 * 10.0 / 100 = 2000.0 - 200.0 = 1800.0.
 *     percent is a double, so there is no integer-division problem. If
 *     percent were an int and you wrote  price * (percent / 100),
 *     then 10 / 100 would be 0 and the price would stay 2000.0.
 *     বাংলায়: percent double, তাই integer division-এর সমস্যা নেই।
 *     percent int হলে আর price * (percent / 100) লিখলে 10 / 100 = 0 হতো,
 *     তখন কোনো ছাড়ই হতো না, দাম থাকত 2000.0।
 *
 *  2. Two objects of the SAME class give different results (1800.0 and
 *     1500.0), because each object stores its own percent.
 *     বাংলায়: একই ক্লাসের দুটো অবজেক্ট আলাদা ফল দেয়, কারণ প্রত্যেকের
 *     percent আলাদা।
 */
