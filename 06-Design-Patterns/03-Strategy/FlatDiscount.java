// =============================================================
// FlatDiscount: a CONCRETE STRATEGY.
// Takes a fixed amount off, e.g. 300 Tk off.
// =============================================================

public class FlatDiscount implements DiscountStrategy {

    private double amount;

    public FlatDiscount(double amount) {
        this.amount = amount;
    }

    @Override
    public double calculateDiscount(double subtotal) {
        // Never take off more than the subtotal: the total can't go below 0
        return Math.min(amount, subtotal);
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
 *  That is NOT a bug. FlatDiscount is a strategy class with no main()
 *  method. Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। FlatDiscount একটা strategy ক্লাস, এতে
 *  main() নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (STEP 3 of  java Main.java)
 * =====================================================================
 *
 *  Nothing! new FlatDiscount(300) RETURNS 300.0 for the 4500 Tk cart,
 *  and ShoppingCart prints the line:
 *     300 Tk off                | subtotal 4500.00 | discount  300.00 | total 4200.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Math.min(amount, subtotal) stops the total going below zero. A
 *     300 Tk coupon on a 250 Tk order gives "discount 250.00 | total
 *     0.00". With just  return amount;  the same order shows
 *     "total -50.00", and there is no error to warn you.
 *     বাংলায়: Math.min(amount, subtotal) মোট দামকে শূন্যের নিচে যেতে
 *     দেয় না। 250 টাকার অর্ডারে 300 টাকার কুপন দিলে total হয় 0.00।
 *     শুধু return amount; লিখলে total হয় -50.00, অথচ কোনো error আসে না।
 *
 *  2. The amount comes in through the constructor, so ONE class can be
 *     "300 Tk off", "500 Tk off" and so on; each object remembers its
 *     own amount.
 *     বাংলায়: amount কনস্ট্রাক্টর দিয়ে আসে, তাই একটা ক্লাস দিয়েই
 *     "300 Tk off", "500 Tk off" ইত্যাদি বানানো যায়।
 */
