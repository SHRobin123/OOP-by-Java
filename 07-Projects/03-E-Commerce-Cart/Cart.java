// =============================================================
// Project 03 · E-Commerce Cart
// Cart.java: a customer's shopping cart (products + quantities)
// =============================================================

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Cart {

    private final String customerName;

    // key   = product id (e.g. "P101")
    // value = the cart line for that product
    // LinkedHashMap: fast lookup by id AND it remembers the order items were added,
    // so the cart always prints in the same, predictable order.
    private final Map<String, CartItem> items = new LinkedHashMap<>();

    public Cart(String customerName) {
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }
        this.customerName = customerName.trim();
    }

    public String getCustomerName() {
        return customerName;
    }

    // Add a product. Adding the same product again INCREASES its quantity.
    // Stock check counts what is already in the cart: if the shop has 3 units
    // and the cart already holds 2, you can add only 1 more.
    public void addItem(Product product, int quantity) throws OutOfStockException {
        if (product == null) {
            throw new IllegalArgumentException("Product is required.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        CartItem existing = items.get(product.getId());
        int alreadyInCart = (existing == null) ? 0 : existing.getQuantity();
        int wanted = alreadyInCart + quantity;

        if (wanted > product.getStock()) {
            throw new OutOfStockException(product.getName(), wanted, product.getStock());
        }

        if (existing == null) {
            items.put(product.getId(), new CartItem(product, quantity));   // new line
        } else {
            existing.setQuantity(wanted);                                  // same line, more units
        }
    }

    // Set a new quantity for a product that is already in the cart.
    // A new quantity of 0 means "remove it".
    public void updateQuantity(String productId, int newQuantity) throws OutOfStockException {
        CartItem item = getItemOrThrow(productId);
        if (newQuantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        if (newQuantity == 0) {
            items.remove(item.getProduct().getId());
            return;
        }
        Product product = item.getProduct();
        if (newQuantity > product.getStock()) {
            throw new OutOfStockException(product.getName(), newQuantity, product.getStock());
        }
        item.setQuantity(newQuantity);
    }

    // Remove a product completely
    public void removeItem(String productId) {
        CartItem item = getItemOrThrow(productId);
        items.remove(item.getProduct().getId());
    }

    // Read-only copy of the lines: callers can look, but cannot change our map
    public List<CartItem> getItems() {
        return List.copyOf(items.values());
    }

    // Sum of all line subtotals (a stream: map each line to its subtotal, then add up)
    public double getSubtotal() {
        return items.values().stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum();
    }

    // Total number of units (2 earbuds + 1 book = 3)
    public int getTotalQuantity() {
        return items.values().stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Empty the cart (done automatically after a successful checkout)
    public void clear() {
        items.clear();
    }

    // Print the cart as a small table
    public void printCart() {
        System.out.println("Cart of " + customerName + ":");
        if (items.isEmpty()) {
            System.out.println("  (empty)");
            return;
        }
        for (CartItem item : items.values()) {
            System.out.println("  " + item);
        }
        System.out.printf("  Items: %d   Subtotal: Tk %,.2f%n", getTotalQuantity(), getSubtotal());
    }

    // Shared helper: find a line by product id, or explain clearly what went wrong.
    // trim() + toUpperCase() lets the user type " p101 " and still find "P101".
    private CartItem getItemOrThrow(String productId) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        CartItem item = items.get(productId.trim().toUpperCase());
        if (item == null) {
            throw new IllegalArgumentException("Product " + productId.trim().toUpperCase() + " is not in the cart.");
        }
        return item;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Cart.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Cart
 *
 *  That is NOT a bug. Cart is a blueprint with no main(). Main.java and
 *  Practice.java both use it, so run one of them instead (from this
 *  folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Cart একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  rahimCart.printCart()  (section 3) prints:
 *     Cart of Rahim Uddin:
 *       P101  Wireless Earbuds            1 x Tk  2,500.00 = Tk   2,500.00
 *       P301  Miniket Rice 5kg            3 x Tk    420.00 = Tk   1,260.00
 *       P201  Cotton Panjabi              1 x Tk  1,650.00 = Tk   1,650.00
 *       Items: 5   Subtotal: Tk 5,410.00
 *  rahimCart.printCart()  (section 5) prints:
 *     Cart of Rahim Uddin:
 *       P101  Wireless Earbuds            1 x Tk  2,500.00 = Tk   2,500.00
 *       P301  Miniket Rice 5kg            2 x Tk    420.00 = Tk     840.00
 *       P401  Java OOP Made Easy          2 x Tk    750.00 = Tk   1,500.00
 *       Items: 5   Subtotal: Tk 4,840.00
 *  rahimCart.printCart()  (after checkout, section 8) prints:
 *     Cart of Rahim Uddin:
 *       (empty)
 *  robinCart.printCart()  (section 9) prints:
 *     Cart of Sabbir Hossain Robin:
 *       P202  Jamdani Saree               2 x Tk  6,500.00 = Tk  13,000.00
 *       P201  Cotton Panjabi              1 x Tk  1,650.00 = Tk   1,650.00
 *       Items: 3   Subtotal: Tk 14,650.00
 *  addItem(P103, 3) throws (section 4); Main's catch block prints:
 *     [ERROR] Not enough stock for Smart Watch: requested 3, available 2.
 *
 *  In  java Practice.java,  option 7 also calls printCart().
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Adding the same product again increases the old line (rice: 2 + 1
 *     = 3) instead of adding a second line. The LinkedHashMap keeps the
 *     lines in the order they were first added.
 *     বাংলায়: একই পণ্য আবার যোগ করলে আগের লাইনের পরিমাণ বাড়ে; নতুন
 *     লাইন হয় না। LinkedHashMap যোগ করার ক্রম মনে রাখে।
 *
 *  2. "Items:" counts UNITS, not lines: 1 + 3 + 1 = 5 in section 3, and
 *     1 + 2 + 2 = 5 in section 5, even though the products changed.
 *     বাংলায়: "Items:" মানে মোট একক, লাইনের সংখ্যা নয়।
 *
 *  3. The stock check counts what is already in the cart: wanted =
 *     already in cart + new quantity. Shop.checkout() calls clear() after
 *     a successful payment, which is why the cart then prints "(empty)".
 *     বাংলায়: স্টক যাচাইয়ে কার্টে আগে থেকে থাকা পরিমাণও ধরা হয়। সফল
 *     চেকআউটের পর clear() কল হয়, তাই কার্ট "(empty)" দেখায়।
 */
