// =============================================================
// FlatDiscount.java (used by Practice.java, Example 3)
// A fixed amount off, e.g. a 300 Tk coupon. Never below zero.
// =============================================================

public class FlatDiscount implements DiscountRule {

    private final double amountOff;

    public FlatDiscount(double amountOff) {
        this.amountOff = amountOff;
    }

    @Override
    public double apply(double price) {
        double result = price - amountOff;
        if (result < 0) {
            return 0.0;     // a coupon can't make the price negative
        }
        return result;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java FlatDiscount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: FlatDiscount
 *
 *  That is NOT a bug. FlatDiscount is a blueprint with no main() method.
 *  Practice.java uses it (Example 3), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। FlatDiscount একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java (Example 3) এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  apply() prints nothing. It returns the new price, and
 *  Practice.showDiscount() prints it after "->":
 *     300 Tk coupon: 2000.0 -> 1700.0
 *     2500 Tk coupon: 2000.0 -> 0.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. 2000.0 - 2500.0 = -500.0, which is less than 0, so the if returns
 *     0.0 instead. Without that if, the output would be "-500.0".
 *     বাংলায়: 2000 - 2500 = -500, যা 0-এর কম, তাই if শর্ত 0.0 ফেরত দেয়।
 *     এই if না থাকলে আউটপুটে "-500.0" আসত।
 *
 *  2. The result shows "0.0", not "0", because apply() returns a double.
 *     বাংলায়: apply() double ফেরত দেয়, তাই "0" নয়, "0.0" ছাপে।
 */
