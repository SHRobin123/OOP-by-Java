// =============================================================
// Topic 06-03: Strategy Pattern
// Example: an online shop's checkout with swappable discount rules
//          (no discount, percentage, flat amount, Eid sale, lambda)
//
// Files used by this program (all in this folder):
//   DiscountStrategy.java   -> the strategy interface
//   NoDiscount.java         -> concrete strategy
//   PercentageDiscount.java -> concrete strategy
//   FlatDiscount.java       -> concrete strategy
//   EidSaleDiscount.java    -> concrete strategy
//   ShoppingCart.java       -> the context that USES a strategy
//
// How to run (from this folder):
//   java Main.java
// Java 22+ finds and compiles the other .java files automatically.
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: The customer fills the cart (the CONTEXT)
        System.out.println("=== STEP 1: Customer fills the cart ===");
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Panjabi", 2500.0);
        cart.addItem("Attar", 800.0);
        cart.addItem("Sandals", 1200.0);
        System.out.println();

        // STEP 2: No strategy chosen yet -> the cart uses its default (NoDiscount)
        System.out.println("=== STEP 2: Checkout with the default strategy ===");
        cart.printReceipt("No discount");
        System.out.println();

        // STEP 3: Swap the strategy at runtime.
        // The SAME cart and the SAME printReceipt() give different totals,
        // and ShoppingCart's code never changes.
        System.out.println("=== STEP 3: Swap the strategy at runtime ===");
        cart.setDiscountStrategy(new PercentageDiscount(10));
        cart.printReceipt("10% off");

        cart.setDiscountStrategy(new FlatDiscount(300));
        cart.printReceipt("300 Tk off");

        cart.setDiscountStrategy(new EidSaleDiscount());
        cart.printReceipt("Eid sale (25%, max 1000)");   // 25% would be 1125, capped at 1000
        System.out.println();

        // STEP 4: A small, one-off rule doesn't need its own class.
        // DiscountStrategy has ONE method, so a lambda can be a strategy.
        System.out.println("=== STEP 4: A strategy written as a lambda ===");
        cart.setDiscountStrategy(subtotal -> subtotal * 0.05);   // student coupon: 5% off
        cart.printReceipt("Student coupon 5%");
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === STEP 1: Customer fills the cart ===
 *     Added Panjabi (2500.00 Tk)
 *     Added Attar (800.00 Tk)
 *     Added Sandals (1200.00 Tk)
 *
 *     === STEP 2: Checkout with the default strategy ===
 *     No discount               | subtotal 4500.00 | discount    0.00 | total 4500.00
 *
 *     === STEP 3: Swap the strategy at runtime ===
 *     10% off                   | subtotal 4500.00 | discount  450.00 | total 4050.00
 *     300 Tk off                | subtotal 4500.00 | discount  300.00 | total 4200.00
 *     Eid sale (25%, max 1000)  | subtotal 4500.00 | discount 1000.00 | total 3500.00
 *
 *     === STEP 4: A strategy written as a lambda ===
 *     Student coupon 5%         | subtotal 4500.00 | discount  225.00 | total 4275.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The subtotal is ALWAYS 4500.00 (2500 + 800 + 1200). Only the
 *     discount and total columns change. The cart and its
 *     printReceipt() method stay the same; only the strategy object
 *     inside the cart is swapped. That is the Strategy pattern.
 *     বাংলায়: subtotal সবসময় 4500.00 (2500 + 800 + 1200); বদলায় শুধু
 *     discount আর total। কার্ট আর তার printReceipt() একই থাকে, শুধু
 *     ভেতরের strategy অবজেক্টটা বদলে দেওয়া হয়। এটাই Strategy pattern।
 *
 *  2. Check the discounts: 10% of 4500 = 450, the flat rule gives 300,
 *     the lambda gives 4500 x 0.05 = 225. In the Eid sale, 25% of 4500
 *     would be 1125, but Math.min(1125, 1000) caps it at 1000.00.
 *     বাংলায়: হিসাব মিলিয়ে দেখো: 4500-এর 10% = 450, flat = 300, lambda
 *     দেয় 4500 x 0.05 = 225। Eid sale-এ 25% হলে 1125 হতো, কিন্তু
 *     Math.min(1125, 1000) সেটাকে 1000.00-এ আটকে দেয়।
 *
 *  3. Why the "|" signs line up: %-26s fills the label with spaces up
 *     to 26 characters (the minus sign means "write on the left"), and
 *     %7.2f writes the discount in 7 characters, so 0.0 becomes
 *     "   0.00". %.2f always shows 2 decimals, so you see 4500.00 and
 *     2500.00 here, not 4500.0 as plain println would print.
 *     বাংলায়: "|" চিহ্নগুলো এক লাইনে থাকে কারণ %-26s লেবেলের পরে স্পেস
 *     বসিয়ে ২৬ ঘর পূরণ করে (মাইনাস মানে বাম দিকে লেখা), আর %7.2f
 *     ডিসকাউন্টকে ৭ ঘরে লেখে, তাই 0.0 হয় "   0.00"। %.2f সবসময় দুই
 *     দশমিক দেখায়, তাই println-এর মতো 4500.0 না এসে 4500.00 আসে।
 *
 *  4. STEP 2 shows "discount 0.00" although no strategy was set yet:
 *     the cart starts with a safe default, new NoDiscount(). Without
 *     that default, the program stops at STEP 2 with (one long line):
 *         Exception in thread "main" java.lang.NullPointerException:
 *         Cannot invoke "DiscountStrategy.calculateDiscount(double)"
 *         because "this.discountStrategy" is null
 *     বাংলায়: STEP 2-এ কোনো strategy সেট না করেও "discount 0.00" আসে,
 *     কারণ কার্ট শুরু থেকেই new NoDiscount() নিয়ে বসে থাকে। এই default
 *     না থাকলে STEP 2-তেই ওপরের NullPointerException দিয়ে প্রোগ্রাম
 *     থেমে যায়।
 *
 *  5. STEP 4 needs no new class: subtotal -> subtotal * 0.05 is a
 *     lambda, and it IS a strategy. This works only because
 *     DiscountStrategy has exactly ONE abstract method (see the notes
 *     at the bottom of DiscountStrategy.java).
 *     বাংলায়: STEP 4-এ নতুন কোনো ক্লাস লাগেনি; lambda-টাই একটা
 *     strategy। এটা সম্ভব কারণ DiscountStrategy-তে ঠিক একটাই abstract
 *     মেথড আছে (DiscountStrategy.java-র নিচের নোট দেখো)।
 */
