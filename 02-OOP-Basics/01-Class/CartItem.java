// =============================================================
// Topic 01: Class
// File: CartItem.java  (model class used by Practice.java)
//
// One line in an online shopping cart.
// Run Practice.java, not this file:
//   java Practice.java
// =============================================================

public class CartItem {

    // Fields: what every cart item HAS
    String productName;
    double unitPrice;
    int quantity;

    // Constructor: sets up a new cart item
    CartItem(String name, double price, int qty) {
        productName = name;
        unitPrice = price;
        quantity = qty;
    }

    // Method that GIVES BACK (returns) a value instead of printing it.
    // (Methods with return values are covered in 04-Methods.)
    double getSubtotal() {
        return unitPrice * quantity;
    }

    // Method that prints one line of the cart
    void showLine() {
        System.out.println(productName + " x" + quantity + " @ " + unitPrice + " = " + getSubtotal() + " Tk");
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
 *  That is NOT a bug. CartItem is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CartItem একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  shirt.showLine()  prints:
 *     Cotton T-Shirt x2 @ 450.0 = 900.0 Tk
 *  mouse.showLine()  prints:
 *     Wireless Mouse x1 @ 650.0 = 650.0 Tk
 *
 *  getSubtotal() prints NOTHING. It gives back (returns) a number:
 *  900.0 for the shirt and 650.0 for the mouse. Practice adds them and
 *  prints the line "Cart total: 1550.0 Tk" itself.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. PRINT vs RETURN: showLine() shows text on the screen;
 *     getSubtotal() hands a value back to whoever called it, so that
 *     code can use it (for example, to add up a total).
 *     বাংলায়: print মানে স্ক্রিনে দেখানো; return মানে মানটা যে কল
 *     করেছে তাকে ফেরত দেওয়া, যাতে সে সেটা ব্যবহার করতে পারে (যেমন যোগ
 *     করে মোট বের করা)।
 *
 *  2. showLine() calls getSubtotal() inside it. A method can call
 *     another method of the same object.
 *     বাংলায়: showLine()-এর ভেতরে getSubtotal() কল হয়েছে; একই
 *     অবজেক্টের এক মেথড আরেক মেথডকে কল করতে পারে।
 *
 *  3. 450.0 * 2 gives 900.0 (a double), because when a double and an int
 *     are multiplied, the answer is a double.
 *     বাংলায়: double আর int গুণ করলে ফলাফল double হয়, তাই 450.0 * 2
 *     = 900.0।
 */
