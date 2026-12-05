// =============================================================
// Topic 03: Attributes (more practice examples)
//
// Classes used here, each in its own file in this folder:
//   Book.java, AppUser.java, VideoPost.java, SavingsAccount.java, Order.java
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Bookshop: each object has its own copy ----------
        Book novel = new Book("Himu", "Humayun Ahmed", 300.0, 120);
        Book codeBook = new Book("Clean Code", "Robert C. Martin", 1450.0, 464);

        System.out.println("=== Example 1: Two Books, Two Sets of Attributes ===");
        System.out.println(novel.title + " by " + novel.author + ": " + novel.price + " Tk, " + novel.pages + " pages");
        System.out.println(codeBook.title + " by " + codeBook.author + ": " + codeBook.price + " Tk, " + codeBook.pages + " pages");

        novel.price = 250.0;            // a sale on ONE book
        System.out.println("After the sale:");
        System.out.println(novel.title + ": " + novel.price + " Tk");
        System.out.println(codeBook.title + ": " + codeBook.price + " Tk   (unchanged)");
        System.out.println();

        // ---------- Example 2: Social media settings: default vs starting values ----------
        AppUser user = new AppUser("sadia_reads");

        System.out.println("=== Example 2: Default and Starting Values ===");
        user.showSettings();            // bio null, 0, false, but language/maxFriends preset

        user.bio = "Bookworm from Sylhet";
        user.notificationCount = user.notificationCount + 3;
        user.darkMode = true;
        user.language = "Bangla";
        System.out.println("After the user edits the profile:");
        user.showSettings();
        System.out.println();

        // ---------- Example 3: Instance variable vs local variable (lifetime) ----------
        // totalViews (instance) is remembered between calls.
        // viewsThisCall (local) is born and destroyed in every call.
        VideoPost video = new VideoPost("Java OOP in 10 minutes");

        System.out.println("=== Example 3: Instance vs Local Lifetime ===");
        video.watch();
        video.watch();
        video.watch();
        System.out.println();

        // ---------- Example 4: Banking: one static rate shared by all accounts ----------
        SavingsAccount account1 = new SavingsAccount("Rahim", 50000.0);
        SavingsAccount account2 = new SavingsAccount("Karim", 120000.0);

        System.out.println("=== Example 4: Static Interest Rate ===");
        account1.showYearlyInterest();
        account2.showYearlyInterest();

        SavingsAccount.interestRate = 6.5;      // the bank changes the rate ONCE ...
        System.out.println("The bank raises the rate to " + SavingsAccount.interestRate + "%");
        account1.showYearlyInterest();          // ... and EVERY account sees it
        account2.showYearlyInterest();
        System.out.println();

        // ---------- Example 5: An attribute that refers to another object ----------
        // order.book is a Book object, so we can go one dot further:
        // order.book.title means "the title of the book of this order".
        Order order = new Order(5001, "Tanvir Hasan", codeBook, 2);
        double orderTotal = order.book.price * order.quantity;     // local variable

        System.out.println("=== Example 5: Order Holding a Book ===");
        System.out.println("Order #" + order.orderId + " for " + order.customerName);
        System.out.println(order.quantity + " x " + order.book.title + " (" + order.book.price + " Tk each)");
        System.out.println("Total: " + orderTotal + " Tk");
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Two Books, Two Sets of Attributes ===
 *     Himu by Humayun Ahmed: 300.0 Tk, 120 pages
 *     Clean Code by Robert C. Martin: 1450.0 Tk, 464 pages
 *     After the sale:
 *     Himu: 250.0 Tk
 *     Clean Code: 1450.0 Tk   (unchanged)
 *
 *     === Example 2: Default and Starting Values ===
 *     @sadia_reads | bio: null | notifications: 0
 *        darkMode: false | language: English | maxFriends: 5000
 *     After the user edits the profile:
 *     @sadia_reads | bio: Bookworm from Sylhet | notifications: 3
 *        darkMode: true | language: Bangla | maxFriends: 5000
 *
 *     === Example 3: Instance vs Local Lifetime ===
 *     Java OOP in 10 minutes | viewsThisCall = 1 | totalViews = 1
 *     Java OOP in 10 minutes | viewsThisCall = 1 | totalViews = 2
 *     Java OOP in 10 minutes | viewsThisCall = 1 | totalViews = 3
 *
 *     === Example 4: Static Interest Rate ===
 *     Rahim: balance 50000.0 Tk, rate 5.0%, yearly interest 2500.0 Tk
 *     Karim: balance 120000.0 Tk, rate 5.0%, yearly interest 6000.0 Tk
 *     The bank raises the rate to 6.5%
 *     Rahim: balance 50000.0 Tk, rate 6.5%, yearly interest 3250.0 Tk
 *     Karim: balance 120000.0 Tk, rate 6.5%, yearly interest 7800.0 Tk
 *
 *     === Example 5: Order Holding a Book ===
 *     Order #5001 for Tanvir Hasan
 *     2 x Clean Code (1450.0 Tk each)
 *     Total: 2900.0 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: novel.price = 250.0 changes only the novel. Clean Code
 *     is still 1450.0. The words "(unchanged)" are simply part of the
 *     text Practice prints.
 *     বাংলায়: শুধু novel-এর দাম বদলেছে; Clean Code এখনো 1450.0।
 *     "(unchanged)" কথাটা Practice নিজেই লেখা হিসেবে ছাপে।
 *
 *  2. Example 2: bio null, notifications 0 and darkMode false are
 *     DEFAULT values. language English and maxFriends 5000 are
 *     STARTING values written in AppUser.java. After the edits:
 *     notifications 0 + 3 = 3, and maxFriends is still 5000 because
 *     nobody changed it.
 *     বাংলায়: null, 0, false হলো default মান; English আর 5000 হলো
 *     AppUser.java-তে লিখে দেওয়া শুরুর মান। পরে notifications হয়
 *     0 + 3 = 3; maxFriends কেউ বদলায়নি, তাই 5000-ই থাকে।
 *
 *  3. Example 3: viewsThisCall is ALWAYS 1, but totalViews goes 1, 2, 3.
 *     A local variable is created fresh (as 0) on every call and dies
 *     when the call ends. An instance variable lives inside the object,
 *     so it remembers its value between calls.
 *     বাংলায়: local variable প্রতিটি কলে নতুন করে 0 থেকে শুরু হয়, তাই
 *     সবসময় 1। instance variable অবজেক্টের ভেতরে থাকে, আগের মান মনে
 *     রাখে, তাই 1, 2, 3 হয়।
 *
 *  4. Example 4: interestRate is static: ONE value for all accounts.
 *     Changing SavingsAccount.interestRate once changes it for both.
 *     Interest: 50000.0 * 5.0 / 100 = 2500.0, then
 *     50000.0 * 6.5 / 100 = 3250.0 and 120000.0 * 6.5 / 100 = 7800.0.
 *     বাংলায়: interestRate static, তাই সব অ্যাকাউন্টের জন্য একটাই মান।
 *     একবার বদলালে দুটো অ্যাকাউন্টই নতুন রেট 6.5 ব্যবহার করে।
 *
 *  5. Example 5: order.book.title has TWO dots: "the title of the book
 *     of this order". order.book is the same codeBook object from
 *     Example 1 (not a copy), and its price was never changed, so the
 *     total is 1450.0 * 2 = 2900.0.
 *     বাংলায়: order.book.title মানে "এই অর্ডারের বইয়ের title"। order.book
 *     আসলে Example 1-এর সেই codeBook অবজেক্টটাই (কপি নয়); এর দাম
 *     বদলায়নি, তাই মোট 1450.0 * 2 = 2900.0।
 */
