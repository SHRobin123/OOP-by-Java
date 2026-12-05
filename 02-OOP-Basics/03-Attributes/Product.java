// =============================================================
// Topic 03: Attributes
// File: Product.java  (the MODEL class for an online shop)
//
// Run Main.java, not this file:
//   java Main.java
// =============================================================

public class Product {

    // ---------- Instance variables (attributes) ----------
    // Declared INSIDE the class but OUTSIDE every method.
    // EVERY Product object gets its OWN copy of each one.
    String name;
    double price;
    int stock;

    // The constructor doesn't set these, so they start with DEFAULT values:
    String category;            // null
    int discountPercent;        // 0
    boolean isOnSale;           // false

    // An attribute can also get a starting value right where it is declared:
    String currency = "Tk";

    // ---------- Static variable (a first look) ----------
    // "static" means ONE copy, shared by ALL Product objects.
    // It belongs to the class itself, not to any single object.
    static int totalProducts = 0;

    // Constructor: fills in the first three attributes
    Product(String productName, double productPrice, int productStock) {
        name = productName;
        price = productPrice;
        stock = productStock;
        totalProducts = totalProducts + 1;      // count every new product
    }

    // Inside the class, a method uses attributes directly (no dot needed)
    void showDetails() {
        System.out.println("Product  : " + name);
        System.out.println("Price    : " + price + " " + currency);
        System.out.println("Stock    : " + stock);
        System.out.println("Category : " + category);
        System.out.println("Discount : " + discountPercent + "%");
        System.out.println("On sale  : " + isOnSale);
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
 *  That is NOT a bug. Product is the model class (a blueprint) with no
 *  main() method. Main.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Product একটা model class, এতে main() নেই।
 *  Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  phone.showDetails()  (a new product) prints:
 *     Product  : Smartphone X1
 *     Price    : 18500.0 Tk
 *     Stock    : 25
 *     Category : null
 *     Discount : 0%
 *     On sale  : false
 *
 *  phone.showDetails()  (after Main updates it) prints:
 *     Product  : Smartphone X1
 *     Price    : 16650.0 Tk
 *     Stock    : 22
 *     Category : Electronics
 *     Discount : 10%
 *     On sale  : true
 *
 *  headphones.showDetails() prints the same 6 lines with its own
 *  values (Wireless Headphones, 2200.0 Tk, 40, null, 0%, false).
 *
 *  The constructor prints NOTHING. It only sets three attributes and
 *  adds 1 to totalProducts. The full output is at the bottom of
 *  Main.java.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. INSTANCE variables (name, price, stock, ...): one copy PER
 *     object. STATIC variable (totalProducts): ONE copy for the whole
 *     class. The constructor adds 1 to it for every new Product, which
 *     is why Main prints 2, and then 3.
 *     বাংলায়: instance variable প্রতিটি অবজেক্টে আলাদা কপি; static
 *     variable পুরো ক্লাসের একটাই কপি। প্রতিটি new Product-এ কনস্ট্রাক্টর
 *     এতে 1 যোগ করে, তাই Main-এ প্রথমে 2, পরে 3 দেখায়।
 *
 *  2. Inside the class, showDetails() uses the attributes directly
 *     (price, stock): no dot is needed. Outside, in Main, you need an
 *     object and a dot: phone.price.
 *     বাংলায়: ক্লাসের ভেতরে মেথড সরাসরি ফিল্ডের নাম লেখে (price)।
 *     বাইরে, Main-এ, অবজেক্ট আর ডট লাগে: phone.price।
 *
 *  3. Only a STATIC variable can be read with the class name. Writing
 *     Product.price in Main does not compile:
 *         Main.java:55: error: non-static variable price cannot be referenced from a static context
 *     price belongs to each object, so Java asks: "which product?"
 *     বাংলায়: ক্লাসের নাম দিয়ে শুধু static variable পড়া যায়।
 *     Product.price লিখলে ওপরের error আসে, কারণ price প্রতিটি অবজেক্টের
 *     আলাদা; Java বুঝতে পারে না কোন প্রোডাক্টের দাম চাইছ।
 */
