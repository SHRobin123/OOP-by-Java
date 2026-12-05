// =============================================================
// Project 03 · E-Commerce Cart
// CartItem.java: one line in the cart = a product + a quantity
// =============================================================

public class CartItem {

    private final Product product;   // HAS-A: a cart item has a product
    private int quantity;

    public CartItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product is required.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    // Validation in the setter: a cart line can never hold 0 or -3 units
    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        this.quantity = quantity;
    }

    // Price of this line: unit price x quantity (calculated, never stored,
    // so it can never get out of date)
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    // e.g.  P101  Wireless Earbuds            2 x Tk  2,500.00 = Tk   5,000.00
    @Override
    public String toString() {
        return String.format("%-5s %-25s %3d x Tk %,9.2f = Tk %,10.2f",
                product.getId(), product.getName(), quantity, product.getPrice(), getSubtotal());
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CartItem.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CartItem
 *
 *  That is NOT a bug. CartItem is a blueprint with no main(). Main and
 *  Practice never create one directly: Cart and Order do. Run one of
 *  them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CartItem একটা ব্লুপ্রিন্ট, এতে main() নেই;
 *  Cart আর Order এটা তৈরি করে। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  CartItem prints NOTHING itself. Its toString() makes one line, and
 *  Cart.printCart() and Order.printReceipt() print it after 2 spaces:
 *
 *  The rice line, quantity 3 (section 3):
 *       P301  Miniket Rice 5kg            3 x Tk    420.00 = Tk   1,260.00
 *  The same line after updateQuantity("p301", 2) (section 5):
 *       P301  Miniket Rice 5kg            2 x Tk    420.00 = Tk     840.00
 *  A line on Nusrat's receipt (section 9):
 *       P202  Jamdani Saree               2 x Tk  6,500.00 = Tk  13,000.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The subtotal is never stored: getSubtotal() works out price x
 *     quantity every time, so 3 x 420 = 1,260 becomes 2 x 420 = 840 as
 *     soon as the quantity changes.
 *     বাংলায়: subtotal জমা রাখা হয় না, প্রতিবার দাম x পরিমাণ হিসাব হয়;
 *     তাই পরিমাণ বদলালেই লাইনের টাকাও বদলায়।
 *
 *  2. "%3d" right-aligns the quantity, and "%,9.2f" / "%,10.2f" add
 *     commas and 2 decimals with a fixed width, so the columns line up.
 *     বাংলায়: "%3d" আর width দেওয়া "%,9.2f"-এর কারণে সব লাইনের কলাম
 *     সোজা থাকে।
 *
 *  3. setQuantity(0) throws "Quantity must be at least 1." That is why
 *     Cart.updateQuantity(id, 0) removes the line instead.
 *     বাংলায়: পরিমাণ ০ রাখা যায় না; তাই Cart-এ ০ দিলে লাইনটাই মুছে
 *     ফেলা হয়।
 */
