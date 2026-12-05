// =============================================================
// EidSaleDiscount: a CONCRETE STRATEGY with more complex rules.
// Eid sale: 25% off, but the discount is capped at 1000 Tk.
// All of this logic stays inside this one class.
// =============================================================

public class EidSaleDiscount implements DiscountStrategy {

    private static final double PERCENT = 25;
    private static final double MAX_DISCOUNT = 1000;

    @Override
    public double calculateDiscount(double subtotal) {
        double discount = subtotal * PERCENT / 100;
        return Math.min(discount, MAX_DISCOUNT);   // apply the cap
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java EidSaleDiscount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: EidSaleDiscount
 *
 *  That is NOT a bug. EidSaleDiscount is a strategy class with no
 *  main() method. Main.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। EidSaleDiscount একটা strategy ক্লাস, এতে
 *  main() নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (STEP 3 of  java Main.java)
 * =====================================================================
 *
 *  Nothing! calculateDiscount(4500.0) prints nothing; it RETURNS
 *  1000.0. ShoppingCart prints the line:
 *     Eid sale (25%, max 1000)  | subtotal 4500.00 | discount 1000.00 | total 3500.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Math.min() returns the SMALLER number. 25% of 4500 is 1125, which
 *     is more than the 1000 cap, so 1000 wins. For a 250 Tk order the
 *     25% (62.50) is smaller, so the customer gets 62.50. The cap only
 *     matters from 4000 Tk upward.
 *     বাংলায়: Math.min() ছোট সংখ্যাটা দেয়। 4500-এর 25% = 1125, যা 1000-এর
 *     বেশি, তাই 1000-ই থাকে। 250 টাকার অর্ডারে 25% = 62.50, যা ছোট, তাই
 *     সেটাই পাবে। 4000 টাকা থেকে শুরু করে cap কাজ করে।
 *
 *  2. All the Eid rules (25%, the 1000 cap) live inside this class, as
 *     private static final constants. ShoppingCart knows nothing about
 *     caps; it just calls calculateDiscount().
 *     বাংলায়: Eid-এর সব নিয়ম (25%, 1000-এর সীমা) এই ক্লাসের ভেতরেই,
 *     private static final constant হিসেবে। ShoppingCart cap সম্পর্কে
 *     কিছুই জানে না; সে শুধু calculateDiscount() কল করে।
 */
