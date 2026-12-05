// =============================================================
// Topic 03: Attributes
// File: Book.java  (model class used by Practice.java)
//
// A book in an online bookshop.
// Run Practice.java, not this file:
//   java Practice.java
// =============================================================

public class Book {

    // Instance variables: every Book object has its own copy
    String title;
    String author;
    double price;
    int pages;

    Book(String bookTitle, String bookAuthor, double bookPrice, int bookPages) {
        title = bookTitle;
        author = bookAuthor;
        price = bookPrice;
        pages = bookPages;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Book.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Book
 *
 *  That is NOT a bug. Book is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Book একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Examples 1 and 5 of  java Practice.java)
 * =====================================================================
 *
 *  NOTHING. Book has no methods, so it prints nothing itself. It only
 *  provides DATA (title, author, price, pages). Practice prints it:
 *
 *  Example 1, before and after the sale on the novel:
 *     Himu by Humayun Ahmed: 300.0 Tk, 120 pages
 *     Clean Code by Robert C. Martin: 1450.0 Tk, 464 pages
 *     Himu: 250.0 Tk
 *     Clean Code: 1450.0 Tk   (unchanged)
 *
 *  Example 5 reads the same codeBook through order.book:
 *     2 x Clean Code (1450.0 Tk each)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Each Book object has its OWN title, author, price and pages.
 *     novel.price = 250.0 changes only the novel, never codeBook.
 *     বাংলায়: প্রতিটি Book অবজেক্টের নিজস্ব title, author, price, pages
 *     থাকে। novel-এর দাম বদলালে codeBook-এর দাম বদলায় না।
 *
 *  2. price is a double, so 300.0 prints with ".0". pages is an int,
 *     so 120 prints without ".0".
 *     বাংলায়: price double, তাই 300.0-তে ".0" থাকে; pages int, তাই 120।
 *
 *  3. A Book can be stored inside another object: Order's book field
 *     points to codeBook itself (not a copy), so Example 5 sees the
 *     same title and price.
 *     বাংলায়: একটা Book আরেকটা অবজেক্টের ভেতরেও রাখা যায়। Order-এর book
 *     ফিল্ড codeBook-কেই দেখায় (কপি নয়), তাই একই title আর দাম আসে।
 */
