// =============================================================
// Topic 03: Attributes
// File: Order.java  (model class used by Practice.java)
//
// An attribute can be of ANY type, even another class:
// here every Order holds a reference to a Book object.
// Run Practice.java, not this file:
//   java Practice.java
// =============================================================

public class Order {

    int orderId;
    String customerName;
    Book book;          // a reference to a Book object (default: null)
    int quantity;

    Order(int id, String customer, Book orderedBook, int orderedQuantity) {
        orderId = id;
        customerName = customer;
        book = orderedBook;
        quantity = orderedQuantity;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Order.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Order
 *
 *  That is NOT a bug. Order is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Order একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 5 of  java Practice.java)
 * =====================================================================
 *
 *  NOTHING. Order has no methods. It only holds data, and Practice
 *  prints that data:
 *     Order #5001 for Tanvir Hasan
 *     2 x Clean Code (1450.0 Tk each)
 *     Total: 2900.0 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. An attribute can have a CLASS type: Book book; holds a reference
 *     to a Book object. order.book.title means "the title of this
 *     order's book", which is "Clean Code".
 *     বাংলায়: attribute-এর টাইপ একটা ক্লাসও হতে পারে। Book book; একটা
 *     Book অবজেক্টের ঠিকানা রাখে। order.book.title মানে এই অর্ডারের
 *     বইয়ের title, অর্থাৎ "Clean Code"।
 *
 *  2. The total is worked out in Practice, not here:
 *     order.book.price * order.quantity = 1450.0 * 2 = 2900.0.
 *     বাংলায়: মোট দাম Practice-এ হিসাব হয়: 1450.0 * 2 = 2900.0।
 *
 *  3. A reference field starts as null. If Practice passed null
 *     instead of codeBook, the code still compiles, but at run time
 *     it crashes (one long line):
 *         Exception in thread "main" java.lang.NullPointerException:
 *         Cannot read field "price" because "<local7>.book" is null
 *     ("<local7>" is the variable order.)
 *     বাংলায়: reference ফিল্ডের default মান null। codeBook-এর জায়গায়
 *     null দিলে কম্পাইল হবে, কিন্তু রান করার সময় NullPointerException
 *     দিয়ে ক্র্যাশ করবে, কারণ null-এর কোনো price নেই।
 */
