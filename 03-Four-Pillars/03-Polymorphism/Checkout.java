// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: Checkout.java  (used by Main.java)
//
// COMPILE-TIME polymorphism: four methods with the SAME name
// but DIFFERENT parameter lists (method overloading).
// The compiler picks the right one from the arguments you pass.
// =============================================================

public class Checkout {

    // 1) one item
    public double calculateTotal(double price) {
        return price;
    }

    // 2) one item, several pieces
    public double calculateTotal(double price, int quantity) {
        return price * quantity;
    }

    // 3) several pieces with a discount
    public double calculateTotal(double price, int quantity, double discountPercent) {
        double subtotal = price * quantity;
        return subtotal - subtotal * discountPercent / 100;
    }

    // 4) a whole cart of different prices
    public double calculateTotal(double[] prices) {
        double sum = 0;
        for (int i = 0; i < prices.length; i++) {
            sum = sum + prices[i];
        }
        return sum;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Checkout.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Checkout
 *
 *  That is NOT a bug. Checkout is a blueprint with no main() method.
 *  Main.java uses it (Part 1), so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Checkout একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Part 1 of  java Main.java)
 * =====================================================================
 *
 *  This class prints NOTHING. Every method RETURNS a double, and Main
 *  prints it:
 *
 *  calculateTotal(450.0)          returns 450.0, Main prints:
 *     One item             : 450.0
 *  calculateTotal(450.0, 3)       returns 1350.0, Main prints:
 *     3 pieces             : 1350.0
 *  calculateTotal(450.0, 3, 10)   returns 1215.0, Main prints:
 *     3 pieces, 10% off    : 1215.0
 *  calculateTotal(cart)           returns 2070.0, Main prints:
 *     Whole cart           : 2070.0
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Overloading = the SAME method name with DIFFERENT parameter lists
 *     (a different number or different types of parameters). The
 *     compiler chooses the method before the program runs.
 *     বাংলায়: overloading মানে একই নাম, কিন্তু আলাদা parameter list
 *     (সংখ্যা বা type আলাদা)। কোনটা চলবে তা compiler আগেই ঠিক করে।
 *
 *  2. In calculateTotal(450.0, 3, 10), the 10 is an int, but it fits
 *     the double parameter discountPercent. 450.0 x 3 = 1350.0, and
 *     1350.0 - 1350.0 x 10 / 100 = 1215.0.
 *     বাংলায়: 10 একটা int, কিন্তু double parameter-এ বসে যায়।
 *     1350.0 থেকে 10% বাদ = 1215.0।
 *
 *  3. A different RETURN type alone is not overloading. Add
 *     public int calculateTotal(double price)  and you get:
 *         error: method calculateTotal(double) is already defined in class Checkout
 *     বাংলায়: শুধু return type আলাদা হলে overloading হয় না; তখন ওপরের
 *     "already defined" error আসে।
 *
 *  4. Every result is a double, so even whole numbers print with ".0"
 *     (1350.0, 2070.0).
 *     বাংলায়: সব ফলাফল double, তাই পূর্ণ সংখ্যাও ".0" সহ ছাপা হয়।
 */
