// =============================================================
// Product.java (used by Practice.java, Example 3)
// buy() can fail in two different ways, with two different
// exceptions: a bad quantity, or not enough stock.
// =============================================================

public class Product {

    private final String name;
    private final double price;
    private int stock;

    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Returns the cost of the purchase.
    public double buy(int quantity) throws OutOfStockException {
        if (quantity <= 0) {
            // unchecked: a quantity of 0 or less is simply invalid input
            throw new IllegalArgumentException("Quantity must be at least 1, but was " + quantity);
        }
        if (quantity > stock) {
            // checked: a real shop situation the caller must handle
            throw new OutOfStockException("Only " + stock + " " + name
                    + "(s) left, but " + quantity + " were ordered", stock);
        }
        stock = stock - quantity;
        return price * quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Product.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Product
 *
 *  That is NOT a bug. Product is a blueprint with no main() method.
 *  Practice.java uses it (Example 3), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Product একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java (Example 3) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  Product prints NOTHING. buy() returns the cost or THROWS, and
 *  Practice prints the result:
 *    keyboard.buy(2) returns 3000.0, Practice prints:
 *     Bought 2 x Keyboard = 3000.0
 *    monitor.buy(3)  throws OutOfStockException, Practice prints:
 *     Out of stock: Only 2 Monitor(s) left, but 3 were ordered (you can order up to 2)
 *    keyboard.buy(0) throws IllegalArgumentException, Practice prints:
 *     Invalid order: Quantity must be at least 1, but was 0
 *
 *  getName() and getStock() are used in Practice's finally block:
 *       Keyboard stock now: 3
 *       Monitor stock now: 2
 *       Keyboard stock now: 3
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. buy() can fail in TWO ways, so it throws TWO kinds of exception,
 *     and Practice has a separate catch block for each.
 *     বাংলায়: buy() দুইভাবে ব্যর্থ হতে পারে, তাই দুই রকম exception throw
 *     করে, আর Practice প্রতিটির জন্য আলাদা catch রেখেছে।
 *
 *  2. The stock changes ONLY when buy() succeeds: Keyboard 5 - 2 = 3.
 *     A throw stops buy() before "stock = stock - quantity", so the
 *     monitor stays at 2 and the keyboard stays at 3 after the failed
 *     orders.
 *     বাংলায়: শুধু কেনা সফল হলেই স্টক কমে (5 - 2 = 3)। throw হলে স্টক
 *     কমানোর লাইনে পৌঁছানোর আগেই মেথড থেমে যায়, তাই স্টক একই থাকে।
 *
 *  3. buy() declares a CHECKED exception, so it must be called inside a
 *     try (or from a method that declares it). Calling keyboard.buy(1)
 *     outside the try gives:
 *         error: unreported exception OutOfStockException; must be caught or declared to be thrown
 *     বাংলায়: buy() checked exception ঘোষণা করে, তাই try-এর বাইরে ডাকলে
 *     ওপরের compile error আসে।
 *
 *  4. 1500.0 * 2 = 3000.0: price is a double, so the cost is a double
 *     and prints with ".0".
 *     বাংলায়: price double, তাই খরচও double, আর ".0" সহ ছাপা হয়।
 */
