// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: FlatDiscount.java  (used by Practice.java, Example 4)
// =============================================================

public class FlatDiscount extends Discount {

    private double amountOff;

    public FlatDiscount(double amountOff) {
        this.amountOff = amountOff;
    }

    @Override
    public double apply(double price) {
        double result = price - amountOff;
        if (result < 0) {
            return 0;              // a price can't go below zero
        }
        return result;
    }

    @Override
    public String getLabel() {
        return amountOff + " Tk off";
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
 *  That is NOT a bug. FlatDiscount is a blueprint (a CHILD of Discount)
 *  with no main() method. Practice.java uses it (Example 4), so run
 *  that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। FlatDiscount একটা ব্লুপ্রিন্ট (Discount-এর
 *  child), এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints nothing; it returns values to printBill().
 *
 *  new FlatDiscount(250):  getLabel() returns "250.0 Tk off",
 *  apply(1800.0) returns 1550.0, so Practice prints:
 *     250.0 Tk off -> pay 1550.0 Tk
 *
 *  new FlatDiscount(2000): 1800.0 - 2000.0 = -200.0 is below 0, so
 *  apply() returns 0, and Practice prints:
 *     2000.0 Tk off -> pay 0.0 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The label says "250.0", not "250": amountOff is a double, so the
 *     int 250 is stored as 250.0.
 *     বাংলায়: amountOff double, তাই 250 জমা হয় 250.0 হিসেবে, লেবেলেও
 *     তাই "250.0 Tk off"।
 *
 *  2. "return 0;" gives back the int 0, but the method's return type is
 *     double, so the caller receives 0.0. That is why it prints
 *     "pay 0.0 Tk".
 *     বাংলায়: return 0 লেখা হলেও মেথডের return type double, তাই ফেরত
 *     যায় 0.0, আর ছাপা হয় "pay 0.0 Tk"।
 *
 *  3. The constructor does not call super(...). Java inserts super()
 *     automatically, which works because Discount has the default
 *     no-argument constructor.
 *     বাংলায়: constructor-এ super(...) লেখা নেই; Java নিজেই super()
 *     বসায়, আর Discount-এ argument ছাড়া constructor আছে বলে সেটা চলে।
 */
