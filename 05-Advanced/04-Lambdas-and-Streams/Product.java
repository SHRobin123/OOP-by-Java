// =============================================================
// Product: an item in an online shop (used by Main.java)
// =============================================================

public class Product {

    private String name;
    private String category;
    private double price;
    private double rating;     // 0.0 to 5.0 stars
    private int stock;         // units available

    public Product(String name, String category, double price, double rating, int stock) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.rating = rating;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public double getRating() {
        return rating;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public String toString() {
        return name + " (Tk " + price + ")";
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
 *  Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Product একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Product prints NOTHING itself. toString() returns "name (Tk price)",
 *  used whenever a whole Product is printed:
 *  STEP 4  (forEach(System.out::println)):
 *     Wireless Mouse (Tk 850.0)
 *     Mechanical Keyboard (Tk 4500.0)
 *  STEP 6  ("  " + p):
 *       Headphones (Tk 12500.0)
 *       Smart Watch (Tk 6800.0)
 *       Mechanical Keyboard (Tk 4500.0)
 *  STEP 8  (inside the Optional's own text):
 *     cheapestBook          : Optional[Data Structures Book (Tk 780.0)]
 *
 *  The getters return the data that the lambdas and method references
 *  work on: getPrice() for sorting and STEP 3's prices, getCategory()
 *  and getRating() for filtering, getName() for STEP 5, getStock() for
 *  STEP 7.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Main passes whole numbers like 850, but the price field is a
 *     double, so the int is widened and prints as 850.0.
 *     বাংলায়: Main 850 পাঠালেও price ফিল্ড double, তাই 850.0 ছাপে।
 *
 *  2. Product::getPrice is a method reference for p -> p.getPrice().
 *     Comparator.comparingDouble(Product::getPrice) means "compare
 *     products by their price".
 *     বাংলায়: Product::getPrice মানে p -> p.getPrice()। এটা দিয়ে
 *     Comparator দামের ভিত্তিতে তুলনা করে।
 *
 *  3. Optional's text wraps Product's text: Optional[...] comes from
 *     Optional, and "Data Structures Book (Tk 780.0)" from this
 *     toString().
 *     বাংলায়: Optional[...] অংশটা Optional-এর, আর ভেতরের লেখাটা
 *     Product-এর toString() থেকে আসে।
 */
