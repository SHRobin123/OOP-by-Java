// =============================================================
// NoDiscount: a CONCRETE STRATEGY.
// The "do nothing" rule. Used as the cart's safe default.
// =============================================================

public class NoDiscount implements DiscountStrategy {

    @Override
    public double calculateDiscount(double subtotal) {
        return 0;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java NoDiscount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: NoDiscount
 *
 *  That is NOT a bug. NoDiscount is a strategy class with no main()
 *  method. Main.java uses it (as ShoppingCart's default), so run that
 *  instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। NoDiscount একটা strategy ক্লাস, এতে main()
 *  নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (STEP 2 of  java Main.java)
 * =====================================================================
 *
 *  Nothing! calculateDiscount() RETURNS 0 every time, and ShoppingCart
 *  prints the line:
 *     No discount               | subtotal 4500.00 | discount    0.00 | total 4500.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Main never writes "new NoDiscount()". ShoppingCart creates it as
 *     the starting value of its field, so the cart never holds null and
 *     STEP 2 cannot crash with a NullPointerException.
 *     বাংলায়: Main কোথাও new NoDiscount() লেখে না; ShoppingCart নিজেই
 *     ফিল্ডের শুরুর মান হিসেবে এটা বানায়। তাই কার্টে কখনো null থাকে না,
 *     আর STEP 2-এ NullPointerException হয় না।
 *
 *  2. "return 0;" is an int, but the method returns double, so Java
 *     widens it to 0.0 automatically. %7.2f then prints "   0.00".
 *     বাংলায়: return 0; একটা int, কিন্তু মেথড double ফেরত দেয়, তাই Java
 *     নিজেই 0.0 বানিয়ে নেয়। %7.2f সেটা "   0.00" হিসেবে ছাপে।
 */
