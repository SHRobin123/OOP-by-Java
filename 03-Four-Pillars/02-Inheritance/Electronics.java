// =============================================================
// Topic 02: Inheritance (03 · Four Pillars)
// File: Electronics.java  (used by Practice.java, Example 2)
//
// Electronics IS-A Product, with a warranty.
// =============================================================

public class Electronics extends Product {

    private int warrantyMonths;

    public Electronics(String name, double price, int warrantyMonths) {
        super(name, price);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    @Override
    public String toString() {
        return super.toString() + " | warranty " + warrantyMonths + " months";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Electronics.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Electronics
 *
 *  That is NOT a bug. Electronics is a blueprint (a CHILD of Product)
 *  with no main() method. Practice.java uses it (Examples 2 and 4), so
 *  run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Electronics একটা ব্লুপ্রিন্ট (Product-এর
 *  child), এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Practice.java  runs)
 * =====================================================================
 *
 *  laptop.applyDiscount(10)  has no code here; Product's method prints:
 *     Laptop: 10.0% off, new price 76500.0
 *
 *  System.out.println(laptop)  calls THIS class's toString():
 *     Laptop | 76500.0 Tk | warranty 24 months
 *  "Laptop | 76500.0 Tk" comes from super.toString() (PARENT), and
 *  " | warranty 24 months" is added here (THIS class).
 *
 *  laptop.getWarrantyMonths() returns 24, and Practice prints:
 *     Warranty only exists on electronics: 24 months
 *
 *  laptop.equals(...) is inherited from Object (not written here):
 *     laptop.equals(laptop)  : true
 *     laptop.equals(panjabi) : false
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The price inside toString() is the DISCOUNTED price (76500.0, not
 *     85000.0), because applyDiscount() already changed Product's price
 *     before the laptop was printed.
 *     বাংলায়: toString()-এ ছাড়ের পরের দাম (76500.0) আসে, কারণ ছাপার
 *     আগেই applyDiscount() দাম বদলে দিয়েছে।
 *
 *  2. super.toString() reuses the parent's text. The child does not
 *     repeat "name | price Tk"; it only adds what is new (the warranty).
 *     বাংলায়: super.toString() দিয়ে parent-এর লেখাটা নেওয়া হয়; child
 *     শুধু নতুন অংশটুকু (warranty) যোগ করে।
 *
 *  3. warrantyMonths is an int, so it prints as "24", not "24.0".
 *     বাংলায়: warrantyMonths int, তাই 24 ছাপা হয়, 24.0 নয়।
 *
 *  4. getWarrantyMonths() exists only here. panjabi (a Clothing) does
 *     not have it, even though both are Products.
 *     বাংলায়: getWarrantyMonths() শুধু এই ক্লাসে আছে; দুটোই Product
 *     হলেও panjabi (Clothing)-এর এটা নেই।
 */
