// =============================================================
// Project 03 · E-Commerce Cart
// Category.java: the fixed list of product categories (an enum)
// =============================================================

// An enum is a type with a FIXED set of constant values.
// Nobody can create a new Category at runtime, so a typo such as
// "Electronic" or "electornics" is impossible: the compiler checks it.
public enum Category {

    // Each constant calls the constructor below with its display name
    ELECTRONICS("Electronics"),
    FASHION("Fashion"),
    GROCERY("Grocery"),
    BOOKS("Books");

    private final String displayName;   // the friendly name we print

    // Enum constructors are always private: only the constants above use them
    Category(String displayName) {
        this.displayName = displayName;
    }

    // Returns the friendly name, e.g. "Electronics" instead of "ELECTRONICS"
    public String getDisplayName() {
        return displayName;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Category.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Category
 *
 *  That is NOT a bug. Category is an enum (a fixed list of values) with
 *  no main(). Main.java and Practice.java (option 2) use it, so run one
 *  of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Category একটা enum, এতে main() নেই।
 *  Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces
 * =====================================================================
 *
 *  An enum prints NOTHING itself. getDisplayName() returns the friendly
 *  name, and other code prints it.
 *
 *  java Main.java, Category.ELECTRONICS.getDisplayName() (section 2):
 *     Category Electronics:
 *  Product.toString() uses it for the category column:
 *       P101  Wireless Earbuds          Electronics  Tk   2,500.00  stock: 10
 *  java Practice.java, option 2 loops over Category.values():
 *     1. Electronics
 *     2. Fashion
 *     3. Grocery
 *     4. Books
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Printing Category.ELECTRONICS itself would show "ELECTRONICS" (the
 *     constant's name). getDisplayName() gives the nicer "Electronics".
 *     বাংলায়: সরাসরি ছাপলে "ELECTRONICS" দেখাত; getDisplayName() দেয়
 *     সুন্দর নাম "Electronics"।
 *
 *  2. values() returns the constants in the order they are written, so
 *     the menu numbers are 1-4 and "Category number: 4" means BOOKS
 *     (values()[3]).
 *     বাংলায়: values() লেখার ক্রমেই মানগুলো দেয়, তাই 4 মানে BOOKS।
 *
 *  3. Nobody can add a category at runtime.  new Category("Toys")  gives:
 *         error: enum classes may not be instantiated
 *     and a typo such as  Category.ELECTRONIC  gives:
 *         error: cannot find symbol
 *     বাংলায়: enum-এর নতুন মান বানানো যায় না, আর বানান ভুল হলে
 *     কম্পাইলার ধরে ফেলে।
 */
