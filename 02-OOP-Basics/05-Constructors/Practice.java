// =============================================================
// Topic 05: Constructors (more practice examples)
//
// Files used: Practice.java (this file) + Player.java, AppSettings.java,
//             BankAccount.java, Order.java, Post.java, BuggyPost.java
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: The default constructor (online game) ----------
        // Player.java has NO constructor, but "new Player()" still works:
        // the compiler added an empty default constructor for us.
        System.out.println("=== Example 1: Default Constructor ===");
        Player guest = new Player();
        guest.showProfile();              // null, 0, 0, false: not a real player yet!

        // We must remember to fill in every field by hand (the 04-Methods way)
        guest.username = "shadow_hunter";
        guest.health = 100;
        guest.level = 1;
        guest.isOnline = true;
        System.out.println("...after setting the fields by hand:");
        guest.showProfile();
        System.out.println();

        // ---------- Example 2: Our own no-arg constructor (app settings) ----------
        // A new install of an app should start with sensible settings,
        // not with null and 0. Our no-arg constructor takes care of that.
        System.out.println("=== Example 2: No-arg Constructor ===");
        AppSettings settings = new AppSettings();
        settings.show();

        // The user changes two settings later: the object was valid from the start
        settings.theme = "Dark";
        settings.language = "Bangla";
        System.out.println("...after the user changed theme and language:");
        settings.show();
        System.out.println();

        // ---------- Example 3: Parameterized constructor with validation (banking) ----------
        // One line per account. The constructor checks the opening deposit
        // and works out isActive by itself.
        System.out.println("=== Example 3: Parameterized Constructor ===");
        BankAccount rahim = new BankAccount("Rahim Uddin", 1001, 5000.0);
        BankAccount karim = new BankAccount("Karim Ali", 1002, 200.0);
        BankAccount mitu = new BankAccount("Mitu Das", 1003, -300.0);   // invalid: fixed by the constructor

        rahim.showDetails();
        karim.showDetails();
        mitu.showDetails();

        karim.deposit(300.0);             // reaches 500 Tk: becomes active
        karim.showDetails();
        System.out.println();

        // ---------- Example 4: Constructor overloading + chaining (e-commerce) ----------
        // Three ways to create an Order. Java picks the constructor
        // by the number and types of the arguments.
        System.out.println("=== Example 4: Overloading and Chaining ===");
        Order order1 = new Order("ORD-101", "Wireless Mouse", 450.0, 2, "Express");   // 5 arguments
        Order order2 = new Order("ORD-102", "Phone Cover", 250.0, 3);                 // 4 arguments
        Order order3 = new Order("ORD-103", "Power Bank", 1500.0);                    // 3 arguments

        order1.printSummary();
        order2.printSummary();
        order3.printSummary();
        System.out.println();

        // ---------- Example 5: Forgetting "this." (social media) ----------
        // Both classes compile. Only one of them works.
        System.out.println("=== Example 5: The Missing this. Bug ===");
        Post goodPost = new Post("Sadia", "Finished my constructors homework!");
        BuggyPost badPost = new BuggyPost("Imran", "Who else is studying OOP tonight?");

        goodPost.display();
        badPost.display();                // prints null: the fields were never set
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Default Constructor ===
 *     Username : null
 *     Health   : 0
 *     Level    : 0
 *     Online   : false
 *     ...after setting the fields by hand:
 *     Username : shadow_hunter
 *     Health   : 100
 *     Level    : 1
 *     Online   : true
 *
 *     === Example 2: No-arg Constructor ===
 *     Volume        : 50
 *     Theme         : Light
 *     Language      : English
 *     Notifications : true
 *     ...after the user changed theme and language:
 *     Volume        : 50
 *     Theme         : Dark
 *     Language      : Bangla
 *     Notifications : true
 *
 *     === Example 3: Parameterized Constructor ===
 *       Mitu Das: opening deposit can't be negative, starting at 0 Tk.
 *     1001 | Rahim Uddin | 5000.0 Tk | Active
 *     1002 | Karim Ali | 200.0 Tk | Inactive (needs 500 Tk)
 *     1003 | Mitu Das | 0.0 Tk | Inactive (needs 500 Tk)
 *     Karim Ali deposited 300.0 Tk. Balance: 500.0 Tk
 *     Karim Ali's account is now ACTIVE.
 *     1002 | Karim Ali | 500.0 Tk | Active
 *
 *     === Example 4: Overloading and Chaining ===
 *     ORD-101: 2 x Wireless Mouse | Express delivery | total 1020.0 Tk | Placed
 *     ORD-102: 3 x Phone Cover | Standard delivery | total 810.0 Tk | Placed
 *     ORD-103: 1 x Power Bank | Standard delivery | total 1560.0 Tk | Placed
 *
 *     === Example 5: The Missing this. Bug ===
 *     Sadia posted: Finished my constructors homework! (0 likes)
 *     null posted: null (0 likes)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Example 1: Player has NO constructor, so Java adds the invisible
 *     DEFAULT constructor  Player() { }. It sets nothing, so the first
 *     profile shows null, 0, 0, false, and Practice must fill all four
 *     fields by hand.
 *     বাংলায়: Player-এ কোনো কনস্ট্রাক্টর নেই, তাই Java একটা খালি default
 *     কনস্ট্রাক্টর দেয়। সেটা কিছুই সেট করে না, তাই প্রথমে null, 0, 0,
 *     false দেখায়, আর পরে হাতে চারটা ফিল্ড ভরতে হয়।
 *
 *  2. Example 2: AppSettings has a NO-ARG constructor that WE wrote, so
 *     the object starts with sensible values (50, Light, English,
 *     true). EXAM POINT: the DEFAULT constructor is added by Java, and
 *     only when a class has no constructor at all; a NO-ARG constructor
 *     is one you write yourself.
 *     বাংলায়: AppSettings-এর no-arg কনস্ট্রাক্টর আমরা নিজেরা লিখেছি,
 *     তাই শুরু থেকেই ঠিকঠাক মান থাকে। পরীক্ষার জন্য: default
 *     কনস্ট্রাক্টর Java নিজে দেয় (শুধু যখন ক্লাসে কোনো কনস্ট্রাক্টর
 *     নেই); no-arg কনস্ট্রাক্টর আমরা নিজেরা লিখি।
 *
 *  3. Example 3: the "Mitu Das: opening deposit can't be negative" line
 *     comes FIRST, before any account is shown. The constructor prints
 *     it while Mitu's object is being created, and all three objects
 *     are created before showDetails() is called. Mitu's balance is
 *     then 0.0, and Karim becomes ACTIVE at exactly 500.0 (>= 500).
 *     বাংলায়: Mitu-র লাইনটা সবার আগে আসে, কারণ অবজেক্ট তৈরির সময়
 *     (new-এর সময়) কনস্ট্রাক্টর এটা ছাপে, আর showDetails() কল হয় তিনটা
 *     অবজেক্ট তৈরির পরে। Karim ঠিক 500.0 হওয়ায় ACTIVE হয় (>= 500)।
 *
 *  4. Example 4: order2 did not give a delivery type, so it got
 *     "Standard"; order3 also got quantity 1. Totals:
 *     450.0 x 2 + 120 = 1020.0, 250.0 x 3 + 60 = 810.0,
 *     1500.0 x 1 + 60 = 1560.0. All three say "Placed": only the full
 *     constructor sets status, and every order reaches it by chaining.
 *     বাংলায়: order2 ডেলিভারি টাইপ দেয়নি, তাই "Standard" পেয়েছে;
 *     order3 quantity 1-ও পেয়েছে। তিনটাতেই "Placed", কারণ chaining-এর
 *     মাধ্যমে সবাই শেষে full কনস্ট্রাক্টরেই পৌঁছায়।
 *
 *  5. Example 5: BuggyPost prints "null posted: null (0 likes)". Its
 *     constructor says  author = author;  which copies the PARAMETER
 *     into itself, so the field stays null. It compiles with no error
 *     and no warning. The fix is  this.author = author;  as in
 *     Post.java.
 *     বাংলায়: BuggyPost-এ author = author; মানে parameter-কে আবার
 *     parameter-এই রাখা; ফিল্ডে কিছুই যায় না, তাই null থাকে। কোনো
 *     error বা warning আসে না। সমাধান: this.author = author;
 */
