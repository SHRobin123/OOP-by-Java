// =============================================================
// Project 03 · E-Commerce Cart
// Product.java: one item the shop sells (name, price, category,
// and how many units are left in the warehouse)
// =============================================================

public class Product {

    // private: nobody outside this class can set stock = -5 or price = 0
    private final String id;            // e.g. "P101" (never changes)
    private final String name;
    private final Category category;    // an enum value, e.g. Category.BOOKS
    private double price;               // can change (sales, price updates)
    private int stock;                  // units left in the warehouse

    public Product(String id, String name, Category category, double price, int stock) {
        // Validate EVERYTHING before storing it: a Product is never half-valid
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        if (category == null) {
            throw new IllegalArgumentException("Product category is required.");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0.");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }
        this.id = id.trim().toUpperCase();   // store ids in one format: "p101" -> "P101"
        this.name = name.trim();
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    // ---------- getters (read-only access) ----------

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    // ---------- behaviour ----------

    // Change the price, but only to a sensible value
    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0.");
        }
        this.price = price;
    }

    // true if at least one unit is left
    public boolean isInStock() {
        return stock > 0;
    }

    // Take units out of the warehouse (called only after a successful payment)
    public void reduceStock(int quantity) throws OutOfStockException {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        if (quantity > stock) {
            throw new OutOfStockException(name, quantity, stock);
        }
        stock = stock - quantity;
    }

    // Put units back into the warehouse (a new delivery from the supplier)
    public void addStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        stock = stock + quantity;
    }

    // One neat line for product lists, e.g.
    // P101  Wireless Earbuds          Electronics   Tk   2,500.00  stock: 10
    @Override
    public String toString() {
        return String.format("%-5s %-25s %-12s Tk %,10.2f  stock: %d",
                id, name, category.getDisplayName(), price, stock);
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
 *  That is NOT a bug. Product is a blueprint with no main(). Main.java
 *  and Practice.java both build the same 9 products, so run one of them
 *  instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Product একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Product prints NOTHING itself. Its toString() gives one catalogue
 *  line, and Main prints all 9 (section 1):
 *       P101  Wireless Earbuds          Electronics  Tk   2,500.00  stock: 10
 *       P102  Power Bank 10000mAh       Electronics  Tk   1,800.00  stock: 5
 *       P103  Smart Watch               Electronics  Tk   4,500.00  stock: 2
 *       P201  Cotton Panjabi            Fashion      Tk   1,650.00  stock: 8
 *       P202  Jamdani Saree             Fashion      Tk   6,500.00  stock: 3
 *       P301  Miniket Rice 5kg          Grocery      Tk     420.00  stock: 50
 *       P302  Mustard Oil 1L            Grocery      Tk     290.00  stock: 40
 *       P401  Java OOP Made Easy        Books        Tk     750.00  stock: 6
 *       P402  Data Structures Guide     Books        Tk     550.00  stock: 4
 *  isInStock() returns false (no watches left), section 11:
 *     Smart Watch in stock? false
 *  setPrice(-10) throws:
 *     [ERROR] Price must be greater than 0.
 *  After the orders, setPrice(1500) and addStock(5) (section 11):
 *       P101  Wireless Earbuds          Electronics  Tk   2,500.00  stock: 9
 *       P102  Power Bank 10000mAh       Electronics  Tk   1,500.00  stock: 5
 *       P103  Smart Watch               Electronics  Tk   4,500.00  stock: 5
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Stock changes only after a successful payment: earbuds 10 -> 9
 *     (Rahim's order), watches 2 -> 0 (Karim's order) -> 5 after
 *     addStock(5). The failed payments in section 9 changed nothing.
 *     বাংলায়: সফল পেমেন্টের পরেই শুধু স্টক কমে: earbuds 10 থেকে 9, ঘড়ি
 *     2 থেকে 0, তারপর restock-এ 5।
 *
 *  2. The price 2500 is a double; "%,10.2f" shows it as "2,500.00".
 *     "%-12s" gives the category 12 characters, so the "Tk" column
 *     lines up after "Electronics" and after "Books".
 *     বাংলায়: "%,10.2f" দাম দেখায় "2,500.00"; "%-12s" ক্যাটেগরিকে ১২ ঘর
 *     জায়গা দেয়, তাই কলাম সোজা থাকে।
 *
 *  3. The id is stored in upper case, so Practice finds P401 even when
 *     you type "p401".
 *     বাংলায়: id বড় হাতের অক্ষরে রাখা হয়, তাই "p401" লিখলেও পাওয়া যায়।
 */
