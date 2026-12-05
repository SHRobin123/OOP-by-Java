// =============================================================
// Project 03 · E-Commerce Cart
// Practice.java: an interactive shop in the console. Browse,
// fill your cart, pick an offer and a payment method, check out.
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

import java.util.List;
import java.util.Scanner;

public class Practice {

    // static: shared by all the helper methods below
    private static final Scanner scanner = new Scanner(System.in);
    private static final Shop shop = createShop();
    private static Cart cart;

    // A pretend bKash wallet for this session (it remembers what you spend)
    private static double bkashBalance = 5000.0;

    public static void main(String[] args) {
        System.out.println("===== Welcome to " + shop.getName() + " =====");
        cart = createCart();

        boolean running = true;
        while (running) {
            printMenu();
            String choice = readLine("Choose an option: ").trim();
            System.out.println();

            // Arrow-style switch (Java 14+): no "break" needed, only one case runs
            switch (choice) {
                case "1" -> showProducts(shop.getAllProducts());
                case "2" -> showByCategory();
                case "3" -> searchProducts();
                case "4" -> addToCart();
                case "5" -> changeQuantity();
                case "6" -> removeFromCart();
                case "7" -> cart.printCart();
                case "8" -> checkout();
                case "9" -> showOrders();
                case "0" -> running = false;
                default -> System.out.println("[ERROR] '" + choice + "' is not a menu option. Type a number from 0 to 9.");
            }
        }
        System.out.println("Thank you for shopping at " + shop.getName() + ". Goodbye!");
    }

    // ---------- menu actions ----------

    private static void printMenu() {
        System.out.println();
        System.out.println("----- Menu (cart: " + cart.getTotalQuantity() + " items) -----");
        System.out.println("1. All products   2. By category   3. Search      4. Add to cart");
        System.out.println("5. Change qty     6. Remove item   7. View cart   8. Checkout");
        System.out.println("9. My orders      0. Exit");
    }

    private static void showByCategory() {
        Category[] categories = Category.values();   // every enum has values()
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i].getDisplayName());
        }
        int number = readIntInRange("Category number: ", 1, categories.length);
        showProducts(shop.getProductsByCategory(categories[number - 1]));
    }

    private static void searchProducts() {
        String keyword = readLine("Search for: ");
        List<Product> found = shop.searchByName(keyword);
        if (found.isEmpty()) {
            System.out.println("No products match \"" + keyword.trim() + "\".");
        } else {
            showProducts(found);
        }
    }

    private static void addToCart() {
        String productId = readLine("Product id (e.g. P101): ");
        int quantity = readInt("Quantity: ");
        try {
            Product product = shop.findProduct(productId);
            cart.addItem(product, quantity);
            System.out.println("[OK] " + quantity + " x " + product.getName() + " added to your cart.");
        } catch (OutOfStockException | IllegalArgumentException e) {   // multi-catch: same handling
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void changeQuantity() {
        String productId = readLine("Product id in your cart: ");
        int quantity = readInt("New quantity (0 removes it): ");
        try {
            cart.updateQuantity(productId, quantity);
            System.out.println("[OK] Cart updated.");
        } catch (OutOfStockException | IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void removeFromCart() {
        String productId = readLine("Product id to remove: ");
        try {
            cart.removeItem(productId);
            System.out.println("[OK] Removed from your cart.");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void checkout() {
        if (cart.isEmpty()) {
            System.out.println("[ERROR] Your cart is empty. Add something first (option 4).");
            return;
        }
        cart.printCart();

        // 1) Choose the discount strategy
        System.out.println("Offers:");
        System.out.println("1. No offer");
        System.out.println("2. Eid Sale: 10% off, max Tk 500.00");
        System.out.println("3. Tk 200.00 off on orders of Tk 2,000.00 or more");
        int offerChoice = readIntInRange("Choose an offer: ", 1, 3);
        DiscountStrategy offer;
        if (offerChoice == 2) {
            offer = new PercentageDiscount("Eid Sale", 10, 500);
        } else if (offerChoice == 3) {
            offer = new FlatDiscount(200, 2000);
        } else {
            offer = Shop.NO_DISCOUNT;
        }

        // 2) Choose the payment method. The variable type is the PARENT class:
        //    after this point the code does not care which child it holds.
        System.out.println("Payment methods:");
        System.out.println("1. Card");
        System.out.printf("2. bKash (your practice wallet has Tk %,.2f)%n", bkashBalance);
        System.out.println("3. Cash on Delivery (up to Tk 10,000.00)");
        int payChoice = readIntInRange("Choose a payment method: ", 1, 3);
        PaymentMethod payment;
        try {
            if (payChoice == 1) {
                String holder = readLine("Name on card: ");
                String number = readLine("16-digit card number: ");
                payment = new CardPayment(holder, number);
            } else if (payChoice == 2) {
                String number = readLine("bKash number (11 digits): ");
                payment = new BkashPayment(number, bkashBalance);
            } else {
                String address = readLine("Delivery address: ");
                payment = new CashOnDelivery(address);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage() + " Your cart is unchanged.");
            return;
        }

        // 3) Check out. Each failure is a different exception, each gets its own message.
        try {
            Order order = shop.checkout(cart, offer, payment);
            if (payment instanceof BkashPayment bkash) {   // pattern matching: test AND cast in one step
                bkashBalance = bkash.getWalletBalance();   // remember what is left in the wallet
            }
            System.out.println("[OK] Order placed!");
            order.printReceipt();
        } catch (OutOfStockException e) {
            System.out.println("[ERROR] " + e.getMessage() + " Please change the quantity.");
        } catch (PaymentFailedException e) {
            System.out.println("[ERROR] Payment failed: " + e.getMessage() + " Your cart is unchanged.");
        }
    }

    private static void showOrders() {
        List<Order> orders = shop.getOrders();
        if (orders.isEmpty()) {
            System.out.println("You have no orders yet.");
            return;
        }
        for (Order order : orders) {
            System.out.println(order);
        }
        System.out.printf("Total spent: Tk %,.2f%n", shop.getTotalSales());
    }

    // ---------- setup ----------

    // Same catalogue as Main.java
    private static Shop createShop() {
        Shop newShop = new Shop("Java Bazaar");
        newShop.addProduct(new Product("P101", "Wireless Earbuds", Category.ELECTRONICS, 2500, 10));
        newShop.addProduct(new Product("P102", "Power Bank 10000mAh", Category.ELECTRONICS, 1800, 5));
        newShop.addProduct(new Product("P103", "Smart Watch", Category.ELECTRONICS, 4500, 2));
        newShop.addProduct(new Product("P201", "Cotton Panjabi", Category.FASHION, 1650, 8));
        newShop.addProduct(new Product("P202", "Jamdani Saree", Category.FASHION, 6500, 3));
        newShop.addProduct(new Product("P301", "Miniket Rice 5kg", Category.GROCERY, 420, 50));
        newShop.addProduct(new Product("P302", "Mustard Oil 1L", Category.GROCERY, 290, 40));
        newShop.addProduct(new Product("P401", "Java OOP Made Easy", Category.BOOKS, 750, 6));
        newShop.addProduct(new Product("P402", "Data Structures Guide", Category.BOOKS, 550, 4));
        return newShop;
    }

    // Ask for the customer's name until it is not empty
    private static Cart createCart() {
        while (true) {
            String name = readLine("Your name: ");
            try {
                return new Cart(name);
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }
    }

    private static void showProducts(List<Product> products) {
        for (Product product : products) {
            System.out.println("  " + product);
        }
    }

    // ---------- safe input helpers ----------

    // Read one line. If the input has ended (e.g. piped input ran out), exit politely.
    private static String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("No more input. Goodbye!");
            System.exit(0);
        }
        return scanner.nextLine();
    }

    // Keep asking until the user types a whole number
    private static int readInt(String prompt) {
        while (true) {
            String text = readLine(prompt).trim();
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] '" + text + "' is not a whole number. Try again.");
            }
        }
    }

    // Keep asking until the number is between min and max
    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            int number = readInt(prompt);
            if (number >= min && number <= max) {
                return number;
            }
            System.out.println("[ERROR] Please choose a number from " + min + " to " + max + ".");
        }
    }
}

/*
 * =====================================================================
 *  SAMPLE RUN 1   (run from this folder:  java Practice.java)
 *  (you type the values after the prompts)
 * =====================================================================
 *
 *     ===== Welcome to Java Bazaar =====
 *     Your name: Rahim Uddin
 *
 *     ----- Menu (cart: 0 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 1
 *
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
 *     ----- Menu (cart: 0 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 2
 *
 *     1. Electronics
 *     2. Fashion
 *     3. Grocery
 *     4. Books
 *     Category number: abc
 *     [ERROR] 'abc' is not a whole number. Try again.
 *     Category number: 9
 *     [ERROR] Please choose a number from 1 to 4.
 *     Category number: 4
 *       P401  Java OOP Made Easy        Books        Tk     750.00  stock: 6
 *       P402  Data Structures Guide     Books        Tk     550.00  stock: 4
 *
 *     ----- Menu (cart: 0 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 3
 *
 *     Search for: oil
 *       P302  Mustard Oil 1L            Grocery      Tk     290.00  stock: 40
 *
 *     ----- Menu (cart: 0 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 4
 *
 *     Product id (e.g. P101): p401
 *     Quantity: two
 *     [ERROR] 'two' is not a whole number. Try again.
 *     Quantity: 2
 *     [OK] 2 x Java OOP Made Easy added to your cart.
 *
 *     ----- Menu (cart: 2 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 4
 *
 *     Product id (e.g. P101): P103
 *     Quantity: 3
 *     [ERROR] Not enough stock for Smart Watch: requested 3, available 2.
 *
 *     ----- Menu (cart: 2 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 4
 *
 *     Product id (e.g. P101): P103
 *     Quantity: 1
 *     [OK] 1 x Smart Watch added to your cart.
 *
 *     ----- Menu (cart: 3 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 4
 *
 *     Product id (e.g. P101): P302
 *     Quantity: 2
 *     [OK] 2 x Mustard Oil 1L added to your cart.
 *
 *     ----- Menu (cart: 5 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 5
 *
 *     Product id in your cart: P401
 *     New quantity (0 removes it): 1
 *     [OK] Cart updated.
 *
 *     ----- Menu (cart: 4 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 6
 *
 *     Product id to remove: P302
 *     [OK] Removed from your cart.
 *
 *     ----- Menu (cart: 2 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 7
 *
 *     Cart of Rahim Uddin:
 *       P401  Java OOP Made Easy          1 x Tk    750.00 = Tk     750.00
 *       P103  Smart Watch                 1 x Tk  4,500.00 = Tk   4,500.00
 *       Items: 2   Subtotal: Tk 5,250.00
 *
 *     ----- Menu (cart: 2 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 8
 *
 *     Cart of Rahim Uddin:
 *       P401  Java OOP Made Easy          1 x Tk    750.00 = Tk     750.00
 *       P103  Smart Watch                 1 x Tk  4,500.00 = Tk   4,500.00
 *       Items: 2   Subtotal: Tk 5,250.00
 *     Offers:
 *     1. No offer
 *     2. Eid Sale: 10% off, max Tk 500.00
 *     3. Tk 200.00 off on orders of Tk 2,000.00 or more
 *     Choose an offer: 3
 *     Payment methods:
 *     1. Card
 *     2. bKash (your practice wallet has Tk 5,000.00)
 *     3. Cash on Delivery (up to Tk 10,000.00)
 *     Choose a payment method: 2
 *     bKash number (11 digits): 01712345678
 *     [ERROR] Payment failed: bKash balance too low: need Tk 5,050.00, wallet has Tk 5,000.00. Your cart is unchanged.
 *
 *     ----- Menu (cart: 2 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 8
 *
 *     Cart of Rahim Uddin:
 *       P401  Java OOP Made Easy          1 x Tk    750.00 = Tk     750.00
 *       P103  Smart Watch                 1 x Tk  4,500.00 = Tk   4,500.00
 *       Items: 2   Subtotal: Tk 5,250.00
 *     Offers:
 *     1. No offer
 *     2. Eid Sale: 10% off, max Tk 500.00
 *     3. Tk 200.00 off on orders of Tk 2,000.00 or more
 *     Choose an offer: 3
 *     Payment methods:
 *     1. Card
 *     2. bKash (your practice wallet has Tk 5,000.00)
 *     3. Cash on Delivery (up to Tk 10,000.00)
 *     Choose a payment method: 1
 *     Name on card: Rahim Uddin
 *     16-digit card number: 4111 1111 1111 1111
 *     [OK] Order placed!
 *     ------------------------------------------------------------------
 *     Order ORD-1001   Customer: Rahim Uddin
 *       P401  Java OOP Made Easy          1 x Tk    750.00 = Tk     750.00
 *       P103  Smart Watch                 1 x Tk  4,500.00 = Tk   4,500.00
 *       Subtotal :  Tk   5,250.00
 *       Discount : -Tk     200.00  (Tk 200.00 off on orders of Tk 2,000.00 or more)
 *       Delivery :  free
 *       TOTAL    :  Tk   5,050.00
 *       Payment  :  Card **** **** **** 1111  [PAID]
 *       Note     :  Tk 5,050.00 charged to Rahim Uddin's card **** **** **** 1111.
 *     ------------------------------------------------------------------
 *
 *     ----- Menu (cart: 0 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 9
 *
 *     ORD-1001  Rahim Uddin             2 items  Tk   5,050.00  PAID
 *     Total spent: Tk 5,050.00
 *
 *     ----- Menu (cart: 0 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: x
 *
 *     [ERROR] 'x' is not a menu option. Type a number from 0 to 9.
 *
 *     ----- Menu (cart: 0 items) -----
 *     1. All products   2. By category   3. Search      4. Add to cart
 *     5. Change qty     6. Remove item   7. View cart   8. Checkout
 *     9. My orders      0. Exit
 *     Choose an option: 0
 *
 *     Thank you for shopping at Java Bazaar. Goodbye!
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The program asks "Your name:" before the first menu, and prints an
 *     empty line right after every menu choice (the System.out.println()
 *     after reading the choice). The menu title shows how many UNITS are
 *     in the cart: 0, 2, 3, 5, 4, 2, then 0 after checkout.
 *     বাংলায়: প্রথমে নাম জিজ্ঞেস করে, আর প্রতিটি অপশন বেছে নেওয়ার পর
 *     একটা ফাঁকা লাইন ছাপে। মেনুর শিরোনামে কার্টের মোট একক দেখায়।
 *
 *  2. Bad input never crashes the program: "abc" and "two" are not whole
 *     numbers, 9 is outside 1-4, 3 watches are more than the stock of 2,
 *     and "x" is not a menu option. Each time it explains and goes on.
 *     বাংলায়: ভুল ইনপুটে প্রোগ্রাম ক্র্যাশ করে না; প্রতিবার কারণ বলে দিয়ে
 *     আবার চালিয়ে যায়।
 *
 *  3. Checkout with offer 3: 5,250 - 200 = 5,050. That is at least
 *     5,000, so delivery is free. The practice bKash wallet has only
 *     5,000, so the payment fails and the cart is unchanged; the card
 *     then pays the same 5,050.
 *     বাংলায়: 5,250 - 200 = 5,050, যা 5,000 বা তার বেশি, তাই ডেলিভারি ফ্রি।
 *     bKash-এ মাত্র 5,000 আছে, তাই পেমেন্ট ব্যর্থ, কার্ট অপরিবর্তিত; পরে
 *     কার্ডে পেমেন্ট সফল।
 *
 *  4. Product ids are not case-sensitive: "p401" finds P401, because the
 *     shop trims and upper-cases the id.
 *     বাংলায়: "p401" ছোট হাতে লিখলেও P401 পাওয়া যায়, কারণ id বড় হাতের
 *     অক্ষরে বদলে নেওয়া হয়।
 *
 *  5. Nothing is saved to a file. Every run starts with the full stock,
 *     an empty cart, a Tk 5,000 bKash wallet, and order number ORD-1001.
 *     বাংলায়: কিছুই ফাইলে সেভ হয় না; প্রতিবার পুরো স্টক, খালি কার্ট আর
 *     ORD-1001 থেকে শুরু হয়।
 *
 *  6. If you PIPE the input (printf '...' | java Practice.java), the
 *     typed text is not shown on screen, and when the input runs out the
 *     program prints "No more input. Goodbye!" and stops.
 *     বাংলায়: ইনপুট pipe করে দিলে টাইপ করা লেখা স্ক্রিনে দেখা যায় না,
 *     আর ইনপুট শেষ হলে প্রোগ্রাম "No more input. Goodbye!" ছেপে থামে।
 */
