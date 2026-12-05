// =============================================================
// Topic 02: Inheritance (03 · Four Pillars)
// File: Product.java  (used by Practice.java, Example 2)
//
// The parent of a HIERARCHY: Product -> Electronics, Clothing
// It also overrides toString(), which it inherits from Object.
// =============================================================

public class Product {

    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // Shared behaviour: every product can be discounted
    public void applyDiscount(double percent) {
        if (percent <= 0 || percent >= 100) {
            System.out.println("Invalid discount for " + name);
            return;
        }
        price = price - price * percent / 100;
        System.out.println(name + ": " + percent + "% off, new price " + price);
    }

    // toString() comes from Object. Without this override,
    // printing a Product would show something like Product@1dbd16a6.
    @Override
    public String toString() {
        return name + " | " + price + " Tk";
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
 *  That is NOT a bug. Product is a blueprint (the PARENT of Electronics
 *  and Clothing) with no main() method. Practice.java uses it
 *  (Examples 2 and 4), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Product একটা ব্লুপ্রিন্ট (Electronics আর
 *  Clothing-এর parent), এতে main() নেই। Practice.java এটা ব্যবহার
 *  করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Practice.java  runs)
 * =====================================================================
 *
 *  applyDiscount() (inherited by laptop and panjabi)  prints:
 *     Laptop: 10.0% off, new price 76500.0
 *     Panjabi: 20.0% off, new price 2000.0
 *
 *  toString() prints nothing; it RETURNS "Laptop | 76500.0 Tk" and
 *  "Panjabi | 2000.0 Tk". The children add their part to it, and
 *  println shows:
 *     Laptop | 76500.0 Tk | warranty 24 months
 *     Panjabi | 2000.0 Tk | size L
 *
 *  Example 4, new Product("Pen", 20) prints nothing. Practice asks for
 *  its parent class and prints:
 *     Parent of Product: Object
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "10.0%" and "20.0%": percent is a double, so the int 10 becomes
 *     10.0. The maths: 85000 - 85000 x 10 / 100 = 76500.0 and
 *     2500 - 2500 x 20 / 100 = 2000.0.
 *     বাংলায়: percent হলো double, তাই 10 ছাপা হয় 10.0। হিসাব:
 *     85000 থেকে 10% কমে 76500.0, আর 2500 থেকে 20% কমে 2000.0।
 *
 *  2. println(laptop) calls toString() automatically. Remove this
 *     override and Object's toString() is used instead; then the laptop
 *     line becomes something like
 *         Electronics@19e4fcac | warranty 24 months
 *     (tested; the code after @ changes from run to run).
 *     বাংলায়: println(laptop) নিজে থেকেই toString() ডাকে। এই override
 *     না থাকলে Object-এর toString() চলে, তখন Electronics@19e4fcac-এর মতো
 *     অদ্ভুত লেখা আসে (@-এর পরের অংশ প্রতিবার বদলায়)।
 *
 *  3. Product has no "extends", but Java adds "extends Object" for you.
 *     That is why the parent is "Object", and why laptop.equals(...)
 *     works: equals() is inherited from Object. It is true only for the
 *     SAME object, so laptop.equals(panjabi) is false.
 *     বাংলায়: extends না লিখলেও Java নিজে extends Object বসায়। তাই
 *     parent হলো Object, আর equals() পাওয়া যায়; একই অবজেক্ট হলে true,
 *     আলাদা হলে false।
 *
 *  4. Unlike Person, this constructor prints nothing, so creating a
 *     product (laptop, panjabi, pen) adds no lines to the output.
 *     বাংলায়: Person-এর মতো এই constructor কিছু ছাপে না, তাই product
 *     তৈরি করলে আউটপুটে কোনো লাইন যোগ হয় না।
 */
