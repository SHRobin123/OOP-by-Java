// =============================================================
// PercentageDiscount: a CONCRETE STRATEGY.
// Takes a percentage off the whole subtotal, e.g. 10% off.
// =============================================================

public class PercentageDiscount implements DiscountStrategy {

    private double percent;   // 10 means 10%

    public PercentageDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Percent must be between 0 and 100");
        }
        this.percent = percent;
    }

    @Override
    public double calculateDiscount(double subtotal) {
        return subtotal * percent / 100;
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
 *  That is NOT a bug. PercentageDiscount is a strategy class with no
 *  main() method. Main.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PercentageDiscount একটা strategy ক্লাস, এতে
 *  main() নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (STEP 3 of  java Main.java)
 * =====================================================================
 *
 *  Nothing! new PercentageDiscount(10) RETURNS 4500 x 10 / 100 = 450.0,
 *  and ShoppingCart prints the line:
 *     10% off                   | subtotal 4500.00 | discount  450.00 | total 4050.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Integer-division trap: with  int percent  and
 *     subtotal * (percent / 100),  10 / 100 is 0 in int maths, and the
 *     line silently becomes "discount    0.00 | total 4500.00". Here
 *     percent is a double and the multiply comes first, so it works.
 *     বাংলায়: int percent আর subtotal * (percent / 100) লিখলে 10 / 100
 *     int হিসাবে 0 হয়, আর কোনো error ছাড়াই discount 0.00 আসে। এখানে
 *     percent double, আর গুণটা আগে হয়, তাই ঠিক থাকে।
 *
 *  2. The constructor refuses bad values. new PercentageDiscount(150)
 *     stops the program with:
 *         Exception in thread "main" java.lang.IllegalArgumentException: Percent must be between 0 and 100
 *     বাংলায়: কনস্ট্রাক্টর ভুল মান নেয় না। new PercentageDiscount(150)
 *     দিলে ওপরের exception দিয়ে প্রোগ্রাম থেমে যায়।
 */
