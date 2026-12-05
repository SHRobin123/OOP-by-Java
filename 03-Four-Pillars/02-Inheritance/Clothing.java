// =============================================================
// Topic 02: Inheritance (03 · Four Pillars)
// File: Clothing.java  (used by Practice.java, Example 2)
//
// Clothing IS-A Product, with a size.
// =============================================================

public class Clothing extends Product {

    private String size;

    public Clothing(String name, double price, String size) {
        super(name, price);
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    @Override
    public String toString() {
        return super.toString() + " | size " + size;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Clothing.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Clothing
 *
 *  That is NOT a bug. Clothing is a blueprint (a CHILD of Product) with
 *  no main() method. Practice.java uses it (Examples 2 and 4), so run
 *  that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Clothing একটা ব্লুপ্রিন্ট (Product-এর child),
 *  এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Practice.java  runs)
 * =====================================================================
 *
 *  panjabi.applyDiscount(20)  has no code here; Product's method prints:
 *     Panjabi: 20.0% off, new price 2000.0
 *
 *  System.out.println(panjabi)  calls THIS class's toString():
 *     Panjabi | 2000.0 Tk | size L
 *  "Panjabi | 2000.0 Tk" comes from super.toString() (PARENT), and
 *  " | size L" is added here (THIS class).
 *
 *  getSize() is never called by Practice, so it prints nothing.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Same parent, different extra part: Electronics adds a warranty,
 *     Clothing adds a size. That is hierarchical inheritance: one
 *     parent (Product), two children.
 *     বাংলায়: একই parent, কিন্তু আলাদা বাড়তি অংশ: Electronics যোগ করে
 *     warranty, Clothing যোগ করে size। এক parent, দুই child।
 *
 *  2. The maths: 2500 - 2500 x 20 / 100 = 2000.0. The 2500 was an int
 *     in Practice, but price is a double, so it prints "2000.0".
 *     বাংলায়: 2500 থেকে 20% কমে 2000.0। price double, তাই ".0" সহ ছাপে।
 *
 *  3. The text "size L" comes from toString(), which reads the size
 *     field directly. getSize() is there for other code to use, but this
 *     program never needs it.
 *     বাংলায়: "size L" আসে toString() থেকে, সে সরাসরি size field পড়ে।
 *     getSize() আছে, কিন্তু এই প্রোগ্রামে কেউ ডাকে না।
 */
