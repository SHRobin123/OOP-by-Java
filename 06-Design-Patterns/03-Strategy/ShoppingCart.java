// =============================================================
// ShoppingCart: the CONTEXT.
// It HAS-A DiscountStrategy and uses it at checkout.
// It does NOT know which rule it is using, and it contains
// no if/else about discount types.
// =============================================================

public class ShoppingCart {

    private double subtotal;

    // The current strategy. Starts with a safe default, so it is never null.
    private DiscountStrategy discountStrategy = new NoDiscount();

    public void addItem(String name, double price) {
        subtotal += price;
        System.out.println("Added " + name + " (" + String.format("%.2f", price) + " Tk)");
    }

    // Swap the algorithm at runtime
    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDiscount() {
        return discountStrategy.calculateDiscount(subtotal);   // DELEGATE to the strategy
    }

    public double getTotal() {
        return subtotal - getDiscount();
    }

    // label = a short description of the current offer, for the printout
    public void printReceipt(String label) {
        System.out.println(String.format("%-26s| subtotal %.2f | discount %7.2f | total %.2f",
                label, getSubtotal(), getDiscount(), getTotal()));
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java ShoppingCart.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: ShoppingCart
 *
 *  That is NOT a bug. ShoppingCart is a blueprint (the context) with no
 *  main() method. Main.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। ShoppingCart একটা ব্লুপ্রিন্ট (context), এতে
 *  main() নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  addItem(...) x 3                          prints:
 *     Added Panjabi (2500.00 Tk)
 *     Added Attar (800.00 Tk)
 *     Added Sandals (1200.00 Tk)
 *  printReceipt("No discount")  (NoDiscount)  prints:
 *     No discount               | subtotal 4500.00 | discount    0.00 | total 4500.00
 *  printReceipt(...) after each swap in STEP 3 and STEP 4 prints:
 *     10% off                   | subtotal 4500.00 | discount  450.00 | total 4050.00
 *     300 Tk off                | subtotal 4500.00 | discount  300.00 | total 4200.00
 *     Eid sale (25%, max 1000)  | subtotal 4500.00 | discount 1000.00 | total 3500.00
 *     Student coupon 5%         | subtotal 4500.00 | discount  225.00 | total 4275.00
 *
 *  getSubtotal(), getDiscount() and getTotal() print nothing; they
 *  return numbers that printReceipt() puts into the line.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Every line in this class's output comes from the SAME
 *     printReceipt() code. ShoppingCart has no if/else about discount
 *     types; getDiscount() just asks the current strategy.
 *     বাংলায়: সব রসিদ লাইন একই printReceipt() কোড থেকে আসে।
 *     ShoppingCart-এ ডিসকাউন্টের ধরন নিয়ে কোনো if/else নেই; getDiscount()
 *     শুধু বর্তমান strategy-কে জিজ্ঞেস করে।
 *
 *  2. String.format("%.2f", price) is why "Added Attar (800.00 Tk)"
 *     shows 800.00 and not 800.0.
 *     বাংলায়: String.format("%.2f", price)-এর কারণেই 800.0 না এসে
 *     800.00 ছাপা হয়।
 *
 *  3. The field starts as new NoDiscount(), so printReceipt() works even
 *     before setDiscountStrategy() is ever called (STEP 2).
 *     বাংলায়: ফিল্ডটা শুরু থেকেই new NoDiscount(), তাই
 *     setDiscountStrategy() কল করার আগেও printReceipt() চলে (STEP 2)।
 */
