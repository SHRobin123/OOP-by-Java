// =============================================================
// Project 03 · E-Commerce Cart
// Main.java: a scripted demo that uses EVERY feature of the shop
// (no input needed, the output is the same on every run)
//
// How to run (from this folder):
//   java Main.java
// (Java 22+ compiles the other .java files in this folder automatically)
// =============================================================

import java.util.List;

public class Main {

    public static void main(String[] args) {

        Shop shop = createShop();
        System.out.println("Welcome to " + shop.getName() + "!");
        System.out.println();

        // ---------- 1. The catalogue ----------
        System.out.println("=== 1. Product catalogue ===");
        printProducts(shop.getAllProducts());
        System.out.println();

        // ---------- 2. Browsing: category, search, sort ----------
        System.out.println("=== 2. Browsing the shop ===");
        System.out.println("Category " + Category.ELECTRONICS.getDisplayName() + ":");
        printProducts(shop.getProductsByCategory(Category.ELECTRONICS));
        System.out.println("Search \"OIL\" (case-insensitive):");
        printProducts(shop.searchByName("OIL"));
        System.out.println("Three cheapest products:");
        printProducts(shop.getProductsSortedByPrice().subList(0, 3));
        System.out.println();

        // ---------- 3. Filling a cart ----------
        System.out.println("=== 3. Filling Rahim's cart ===");
        Cart rahimCart = new Cart("Rahim Uddin");
        try {
            rahimCart.addItem(shop.findProduct("P101"), 1);
            rahimCart.addItem(shop.findProduct("P301"), 2);
            rahimCart.addItem(shop.findProduct("P201"), 1);
            rahimCart.addItem(shop.findProduct("P301"), 1);   // same product again: 2 + 1 = 3
            System.out.println("[OK] Added earbuds, rice x2, panjabi, then rice x1 again.");
        } catch (OutOfStockException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        rahimCart.printCart();
        System.out.println();

        // ---------- 4. Stock validation and bad input ----------
        System.out.println("=== 4. Stock validation (exceptions) ===");
        try {
            rahimCart.addItem(shop.findProduct("P103"), 3);   // only 2 smart watches in stock
            System.out.println("[OK] Added 3 smart watches.");
        } catch (OutOfStockException e) {
            // a CHECKED exception: the compiler made us write this catch block
            System.out.println("[ERROR] " + e.getMessage());
            System.out.println("        You can add at most " + e.getAvailable() + ".");
        }
        try {
            rahimCart.addItem(shop.findProduct("P101"), 0);   // quantity 0 makes no sense
        } catch (IllegalArgumentException | OutOfStockException e) {   // multi-catch
            System.out.println("[ERROR] " + e.getMessage());
        }
        try {
            shop.findProduct("P999");                         // no such product
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        System.out.println();

        // ---------- 5. Updating the cart ----------
        System.out.println("=== 5. Updating the cart ===");
        try {
            rahimCart.updateQuantity("p301", 2);              // lower-case id works too
            rahimCart.removeItem("P201");
            rahimCart.addItem(shop.findProduct("P401"), 2);
            System.out.println("[OK] Rice changed to 2, panjabi removed, 2 Java books added.");
        } catch (OutOfStockException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        rahimCart.printCart();
        System.out.println();

        // ---------- 6. Strategy pattern: same cart, different offers ----------
        System.out.println("=== 6. Comparing discount offers (Strategy pattern) ===");
        DiscountStrategy eidSale = new PercentageDiscount("Eid Sale", 10, 500);
        DiscountStrategy flat200 = new FlatDiscount(200, 2000);
        DiscountStrategy studentOffer = cart -> 100;   // a lambda is a strategy too!
        List<DiscountStrategy> offers = List.of(eidSale, flat200, studentOffer);
        for (DiscountStrategy offer : offers) {
            // the loop does not know WHICH strategy it has: each one calculates its own way
            System.out.printf("%-46s -> discount Tk %,8.2f%n",
                    offer.getDescription(), offer.calculateDiscount(rahimCart));
        }
        System.out.println();

        // ---------- 7. Polymorphism: three ways to pay ----------
        System.out.println("=== 7. Payment methods (polymorphism) ===");
        PaymentMethod rahimBkash = new BkashPayment("01712345678", 6000);
        PaymentMethod robinCard = new CardPayment("Sabbir Hossain Robin", "4111 1111 1111 1111");
        PaymentMethod karimCod = new CashOnDelivery("House 12, Road 5, Dhanmondi, Dhaka");
        List<PaymentMethod> methods = List.of(rahimBkash, robinCard, karimCod);
        for (PaymentMethod method : methods) {
            String when = method.isPrepaid() ? "pay now" : "pay at the door";
            System.out.printf("%-25s (%s)%n", method.getName(), when);
        }
        try {
            new BkashPayment("1712345678", 1000);             // 10 digits, no leading 0
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        System.out.println();

        // ---------- 8. A successful checkout ----------
        System.out.println("=== 8. Checkout: Rahim pays by bKash with the Eid offer ===");
        try {
            Order order = shop.checkout(rahimCart, eidSale, rahimBkash);
            System.out.println("[OK] Order placed.");
            order.printReceipt();
        } catch (OutOfStockException | PaymentFailedException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        rahimCart.printCart();   // emptied by checkout
        System.out.println();

        // ---------- 9. Failed payments change nothing ----------
        System.out.println("=== 9. Checkout: failed payments leave everything unchanged ===");
        Cart robinCart = new Cart("Sabbir Hossain Robin");
        try {
            robinCart.addItem(shop.findProduct("P202"), 2);
            robinCart.addItem(shop.findProduct("P201"), 1);
        } catch (OutOfStockException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        robinCart.printCart();
        PaymentMethod robinCod = new CashOnDelivery("Flat 3B, Zindabazar, Sylhet");
        PaymentMethod[] attempts = { robinCod, rahimBkash, robinCard };     // tried in this order
        for (PaymentMethod attempt : attempts) {
            try {
                Order order = shop.checkout(robinCart, flat200, attempt);
                System.out.println("[OK] Paid with " + attempt.getName() + ".");
                order.printReceipt();
                break;   // paid: stop trying other methods
            } catch (PaymentFailedException e) {
                System.out.println("[ERROR] " + attempt.getName() + ": " + e.getMessage());
                System.out.println("        Saree stock is still " + shop.findProduct("P202").getStock()
                        + ", cart still has " + robinCart.getTotalQuantity() + " items.");
            } catch (OutOfStockException e) {
                System.out.println("[ERROR] " + e.getMessage());
                break;
            }
        }
        System.out.println();

        // ---------- 10. Why checkout checks the stock again ----------
        System.out.println("=== 10. Two customers, two smart watches left ===");
        Cart karimCart = new Cart("Karim Traders");
        Cart sadiaCart = new Cart("Sadia Islam");
        try {
            karimCart.addItem(shop.findProduct("P103"), 2);   // both carts are OK on their own...
            sadiaCart.addItem(shop.findProduct("P103"), 1);
            System.out.println("[OK] Karim has 2 watches in his cart, Sadia has 1.");
        } catch (OutOfStockException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        try {
            Order order = shop.checkout(karimCart, karimCod);  // overloaded checkout: no offer
            System.out.println("[OK] Karim checked out first.");
            order.printReceipt();
            shop.checkout(sadiaCart, robinCard);                // ...but now the stock is gone
        } catch (OutOfStockException e) {
            System.out.println("[ERROR] Sadia's checkout: " + e.getMessage());
        } catch (PaymentFailedException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        System.out.println();

        // ---------- 11. Managing products ----------
        System.out.println("=== 11. Price change and restock ===");
        Product powerBank = shop.findProduct("P102");
        powerBank.setPrice(1500);                              // flash sale
        Product watch = shop.findProduct("P103");
        System.out.println("Smart Watch in stock? " + watch.isInStock());
        watch.addStock(5);                                     // new delivery from the supplier
        System.out.println("[OK] Power bank now Tk 1,500.00; 5 smart watches restocked.");
        try {
            powerBank.setPrice(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        printProducts(shop.getProductsByCategory(Category.ELECTRONICS));
        System.out.println();

        // ---------- 12. Reports ----------
        System.out.println("=== 12. Order history and sales summary ===");
        for (Order order : shop.getOrders()) {
            System.out.println(order);
        }
        System.out.printf("Orders placed   : %d%n", shop.getOrders().size());
        System.out.printf("Total sales     : Tk %,.2f%n", shop.getTotalSales());
        System.out.printf("Cash to collect : Tk %,.2f%n", shop.getCashToCollect());
    }

    // Builds the shop with its starting catalogue
    private static Shop createShop() {
        Shop shop = new Shop("Java Bazaar");
        shop.addProduct(new Product("P101", "Wireless Earbuds", Category.ELECTRONICS, 2500, 10));
        shop.addProduct(new Product("P102", "Power Bank 10000mAh", Category.ELECTRONICS, 1800, 5));
        shop.addProduct(new Product("P103", "Smart Watch", Category.ELECTRONICS, 4500, 2));
        shop.addProduct(new Product("P201", "Cotton Panjabi", Category.FASHION, 1650, 8));
        shop.addProduct(new Product("P202", "Jamdani Saree", Category.FASHION, 6500, 3));
        shop.addProduct(new Product("P301", "Miniket Rice 5kg", Category.GROCERY, 420, 50));
        shop.addProduct(new Product("P302", "Mustard Oil 1L", Category.GROCERY, 290, 40));
        shop.addProduct(new Product("P401", "Java OOP Made Easy", Category.BOOKS, 750, 6));
        shop.addProduct(new Product("P402", "Data Structures Guide", Category.BOOKS, 550, 4));
        return shop;
    }

    // Prints a list of products, one per line
    private static void printProducts(List<Product> products) {
        for (Product product : products) {
            System.out.println("  " + product);
        }
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     Welcome to Java Bazaar!
 *
 *     === 1. Product catalogue ===
 *       P101  Wireless Earbuds          Electronics  Tk   2,500.00  stock: 10
 *       P102  Power Bank 10000mAh       Electronics  Tk   1,800.00  stock: 5
 *       P103  Smart Watch               Electronics  Tk   4,500.00  stock: 2
 *       P201  Cotton Panjabi            Fashion      Tk   1,650.00  stock: 8
 *       P202  Jamdani Saree             Fashion      Tk   6,500.00  stock: 3
 *       P301  Miniket Rice 5kg          Grocery      Tk     420.00  stock: 50
 *       P302  Mustard Oil 1L            Grocery      Tk     290.00  stock: 40
 *       P401  Java OOP Made Easy        Books        Tk     750.00  stock: 6
 *       P402  Data Structures Guide     Books        Tk     550.00  stock: 4
 *
 *     === 2. Browsing the shop ===
 *     Category Electronics:
 *       P101  Wireless Earbuds          Electronics  Tk   2,500.00  stock: 10
 *       P102  Power Bank 10000mAh       Electronics  Tk   1,800.00  stock: 5
 *       P103  Smart Watch               Electronics  Tk   4,500.00  stock: 2
 *     Search "OIL" (case-insensitive):
 *       P302  Mustard Oil 1L            Grocery      Tk     290.00  stock: 40
 *     Three cheapest products:
 *       P302  Mustard Oil 1L            Grocery      Tk     290.00  stock: 40
 *       P301  Miniket Rice 5kg          Grocery      Tk     420.00  stock: 50
 *       P402  Data Structures Guide     Books        Tk     550.00  stock: 4
 *
 *     === 3. Filling Rahim's cart ===
 *     [OK] Added earbuds, rice x2, panjabi, then rice x1 again.
 *     Cart of Rahim Uddin:
 *       P101  Wireless Earbuds            1 x Tk  2,500.00 = Tk   2,500.00
 *       P301  Miniket Rice 5kg            3 x Tk    420.00 = Tk   1,260.00
 *       P201  Cotton Panjabi              1 x Tk  1,650.00 = Tk   1,650.00
 *       Items: 5   Subtotal: Tk 5,410.00
 *
 *     === 4. Stock validation (exceptions) ===
 *     [ERROR] Not enough stock for Smart Watch: requested 3, available 2.
 *             You can add at most 2.
 *     [ERROR] Quantity must be at least 1.
 *     [ERROR] No product with id P999.
 *
 *     === 5. Updating the cart ===
 *     [OK] Rice changed to 2, panjabi removed, 2 Java books added.
 *     Cart of Rahim Uddin:
 *       P101  Wireless Earbuds            1 x Tk  2,500.00 = Tk   2,500.00
 *       P301  Miniket Rice 5kg            2 x Tk    420.00 = Tk     840.00
 *       P401  Java OOP Made Easy          2 x Tk    750.00 = Tk   1,500.00
 *       Items: 5   Subtotal: Tk 4,840.00
 *
 *     === 6. Comparing discount offers (Strategy pattern) ===
 *     Eid Sale: 10% off, max Tk 500.00               -> discount Tk   484.00
 *     Tk 200.00 off on orders of Tk 2,000.00 or more -> discount Tk   200.00
 *     Special offer                                  -> discount Tk   100.00
 *
 *     === 7. Payment methods (polymorphism) ===
 *     bKash 017*****678         (pay now)
 *     Card **** **** **** 1111  (pay now)
 *     Cash on Delivery          (pay at the door)
 *     [ERROR] A bKash number must have 11 digits and start with 01.
 *
 *     === 8. Checkout: Rahim pays by bKash with the Eid offer ===
 *     [OK] Order placed.
 *     ------------------------------------------------------------------
 *     Order ORD-1001   Customer: Rahim Uddin
 *       P101  Wireless Earbuds            1 x Tk  2,500.00 = Tk   2,500.00
 *       P301  Miniket Rice 5kg            2 x Tk    420.00 = Tk     840.00
 *       P401  Java OOP Made Easy          2 x Tk    750.00 = Tk   1,500.00
 *       Subtotal :  Tk   4,840.00
 *       Discount : -Tk     484.00  (Eid Sale: 10% off, max Tk 500.00)
 *       Delivery :  Tk      60.00
 *       TOTAL    :  Tk   4,416.00
 *       Payment  :  bKash 017*****678  [PAID]
 *       Note     :  Tk 4,416.00 paid from bKash 017*****678. Wallet balance left: Tk 1,584.00.
 *     ------------------------------------------------------------------
 *     Cart of Rahim Uddin:
 *       (empty)
 *
 *     === 9. Checkout: failed payments leave everything unchanged ===
 *     Cart of Sabbir Hossain Robin:
 *       P202  Jamdani Saree               2 x Tk  6,500.00 = Tk  13,000.00
 *       P201  Cotton Panjabi              1 x Tk  1,650.00 = Tk   1,650.00
 *       Items: 3   Subtotal: Tk 14,650.00
 *     [ERROR] Cash on Delivery: Only orders up to Tk 10,000.00 can be paid in cash. Please pay by card or bKash.
 *             Saree stock is still 3, cart still has 3 items.
 *     [ERROR] bKash 017*****678: bKash balance too low: need Tk 14,450.00, wallet has Tk 1,584.00.
 *             Saree stock is still 3, cart still has 3 items.
 *     [OK] Paid with Card **** **** **** 1111.
 *     ------------------------------------------------------------------
 *     Order ORD-1002   Customer: Sabbir Hossain Robin
 *       P202  Jamdani Saree               2 x Tk  6,500.00 = Tk  13,000.00
 *       P201  Cotton Panjabi              1 x Tk  1,650.00 = Tk   1,650.00
 *       Subtotal :  Tk  14,650.00
 *       Discount : -Tk     200.00  (Tk 200.00 off on orders of Tk 2,000.00 or more)
 *       Delivery :  free
 *       TOTAL    :  Tk  14,450.00
 *       Payment  :  Card **** **** **** 1111  [PAID]
 *       Note     :  Tk 14,450.00 charged to Sabbir Hossain Robin's card **** **** **** 1111.
 *     ------------------------------------------------------------------
 *
 *     === 10. Two customers, two smart watches left ===
 *     [OK] Karim has 2 watches in his cart, Sadia has 1.
 *     [OK] Karim checked out first.
 *     ------------------------------------------------------------------
 *     Order ORD-1003   Customer: Karim Traders
 *       P103  Smart Watch                 2 x Tk  4,500.00 = Tk   9,000.00
 *       Subtotal :  Tk   9,000.00
 *       Discount :  none
 *       Delivery :  free
 *       TOTAL    :  Tk   9,000.00
 *       Payment  :  Cash on Delivery  [PAY ON DELIVERY]
 *       Note     :  Please pay Tk 9,000.00 in cash at: House 12, Road 5, Dhanmondi, Dhaka.
 *     ------------------------------------------------------------------
 *     [ERROR] Sadia's checkout: Not enough stock for Smart Watch: requested 1, available 0.
 *
 *     === 11. Price change and restock ===
 *     Smart Watch in stock? false
 *     [OK] Power bank now Tk 1,500.00; 5 smart watches restocked.
 *     [ERROR] Price must be greater than 0.
 *       P101  Wireless Earbuds          Electronics  Tk   2,500.00  stock: 9
 *       P102  Power Bank 10000mAh       Electronics  Tk   1,500.00  stock: 5
 *       P103  Smart Watch               Electronics  Tk   4,500.00  stock: 5
 *
 *     === 12. Order history and sales summary ===
 *     ORD-1001  Rahim Uddin             5 items  Tk   4,416.00  PAID
 *     ORD-1002  Sabbir Hossain Robin    3 items  Tk  14,450.00  PAID
 *     ORD-1003  Karim Traders           2 items  Tk   9,000.00  PAY ON DELIVERY
 *     Orders placed   : 3
 *     Total sales     : Tk 27,866.00
 *     Cash to collect : Tk 9,000.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Every amount uses "%,.2f" (sometimes with a width, like
 *     "%,10.2f"): commas every 3 digits and ALWAYS 2 decimals, so 2500
 *     prints "2,500.00". The width makes short and long amounts end in
 *     the same column, which is why the tables line up.
 *     বাংলায়: সব টাকার অঙ্কে "%,.2f": প্রতি ৩ অঙ্কে কমা আর সবসময় ২
 *     দশমিক। সাথে width দিলে ছোট-বড় সব অঙ্ক একই কলামে শেষ হয়।
 *
 *  2. Section 3: adding rice again does NOT make a second line; the old
 *     line goes from 2 to 3. "Items: 5" counts units (1 + 3 + 1), not
 *     lines. Subtotal 2,500 + 1,260 + 1,650 = 5,410.
 *     বাংলায়: একই পণ্য আবার যোগ করলে নতুন লাইন হয় না, আগের লাইনের
 *     পরিমাণ বাড়ে। "Items: 5" মানে মোট একক (১ + ৩ + ১), লাইনের সংখ্যা নয়।
 *
 *  3. Section 6: ONE cart, three strategies, three answers: 10% of
 *     4,840 = 484 (under the 500 cap), a flat 200, and the lambda's 100.
 *     The lambda has no getDescription() of its own, so it prints the
 *     interface's default text "Special offer".
 *     বাংলায়: একই কার্ট, তিনটা আলাদা অফার, তিনটা আলাদা ডিসকাউন্ট। lambda-র
 *     নিজের বর্ণনা নেই, তাই interface-এর default লেখা "Special offer" আসে।
 *
 *  4. Section 8: 4,840 - 484 = 4,356 is under 5,000, so delivery costs
 *     Tk 60: TOTAL 4,416. The bKash wallet goes from 6,000 to 1,584.
 *     After checkout the cart is emptied: "(empty)".
 *     বাংলায়: ডিসকাউন্টের পরে 4,356, যা 5,000-এর কম, তাই ডেলিভারি 60
 *     টাকা: মোট 4,416। চেকআউটের পর কার্ট খালি হয়ে যায়।
 *
 *  5. Section 9: Cash on Delivery refuses 14,450 (limit 10,000), and the
 *     wallet has only 1,584 left. After each failure the saree stock is
 *     still 3 and the cart still has 3 items: checkout takes the money
 *     BEFORE it changes anything. The card works, and break stops the
 *     loop.
 *     বাংলায়: ক্যাশ অন ডেলিভারি আর bKash ব্যর্থ হয়, কিন্তু স্টক আর কার্ট
 *     একই থাকে, কারণ পেমেন্ট সফল হওয়ার আগে কিছুই বদলায় না। কার্ড সফল
 *     হলে break লুপ থামিয়ে দেয়।
 *
 *  6. Section 10: both carts were fine when filled, but Karim buys the
 *     last 2 watches first, so checkout checks the stock AGAIN and
 *     Sadia gets "requested 1, available 0". Section 12: total sales
 *     4,416 + 14,450 + 9,000 = 27,866; only the COD order (9,000) is
 *     still to be collected.
 *     বাংলায়: করিম আগে শেষ ২টা ঘড়ি কিনে নেয়, তাই চেকআউটে আবার স্টক
 *     যাচাই হয় আর সাদিয়ার অর্ডার বাতিল হয়। মোট বিক্রি 27,866; শুধু COD
 *     অর্ডারের 9,000 টাকা এখনো তোলা বাকি।
 */
