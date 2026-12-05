# 01 · Static and Final: Solutions

⚠️ **Spoiler warning.** Attempt each exercise on your own **before** reading its solution. Struggling with a problem first is where most of the learning happens. If you're stuck, re-read the README section that matches the exercise, try again, and only then come here. There is often more than one correct answer: if yours works and follows the rules, it's fine.

> **বাংলায়:** ⚠️ **সাবধান, এখানে সমাধান আছে।** প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো, তারপর সমাধান দেখো। নিজে চেষ্টা করার সময়ই সবচেয়ে বেশি শেখা হয়। আটকে গেলে README-এর সংশ্লিষ্ট অংশ আবার পড়ো, আবার চেষ্টা করো, তারপরই কেবল এখানে এসো। একটি সমস্যার প্রায়ই একাধিক সঠিক সমাধান থাকে: তোমারটা যদি ঠিকমতো চলে আর নিয়ম মানে, তাহলে সেটাও সঠিক।

---

## Exercise 1: Library Book Counter ⭐

### Solution: `Exercise1.java`

```java
public class Exercise1 {

    public static void main(String[] args) {
        System.out.println("Library: " + Book.LIBRARY_NAME);
        System.out.println("Books before: " + Book.getTotalBooks());   // 0: no object yet

        Book b1 = new Book("Himu", "Humayun Ahmed");
        Book b2 = new Book("Padma Nadir Majhi", "Manik Bandopadhyay");
        Book b3 = new Book("Java: The Complete Reference", "Herbert Schildt");

        b1.printInfo();
        b2.printInfo();
        b3.printInfo();

        System.out.println("Books after: " + Book.getTotalBooks());    // 3
    }
}

// Extra class in the same file: NOT public, and placed after Exercise1.
class Book {

    public static final String LIBRARY_NAME = "Central Library";   // constant

    private static int totalBooks = 0;    // shared by all books

    private final int bookId;             // fixed once the book is added
    private final String title;
    private final String author;

    public Book(String title, String author) {
        totalBooks++;
        this.bookId = totalBooks;         // 1, 2, 3, ...
        this.title = title;
        this.author = author;
    }

    public void printInfo() {
        System.out.println("Book " + bookId + ": " + title + " by " + author);
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}
```

### Output

```
Library: Central Library
Books before: 0
Book 1: Himu by Humayun Ahmed
Book 2: Padma Nadir Majhi by Manik Bandopadhyay
Book 3: Java: The Complete Reference by Herbert Schildt
Books after: 3
```

### Key idea

`totalBooks` is `static`, so all three constructors increase the **same** counter, and each book copies the current value into its own **final** `bookId`. `Book.getTotalBooks()` works even before any book exists, because a static method belongs to the class, not to an object. Note the order inside the constructor: increase first, then copy, so the first book gets `1` (not `0`).

> **বাংলায়:** `totalBooks` `static`, তাই তিনটি constructor-ই **একই** কাউন্টার বাড়ায়, আর প্রতিটি বই তখনকার মানটি নিজের **final** `bookId`-তে রেখে দেয়। কোনো বই তৈরির আগেও `Book.getTotalBooks()` কাজ করে, কারণ static method class-এর, কোনো object-এর নয়। constructor-এর ভেতরের ক্রমটা খেয়াল করো: আগে বাড়ানো, তারপর কপি করা; তাই প্রথম বই পায় `1` (`0` নয়)।

---

## Exercise 2: Find and Fix the Bugs ⭐

### The 5 mistakes

| # | Line | What the compiler says | Fix |
|---|---|---|---|
| 1 | `return price + price * VAT_RATE;` | `non-static variable price cannot be referenced from a static context` (shown twice, once per `price`) | Use the parameter: `amount + amount * VAT_RATE` |
| 2 | `VAT_RATE = 0.10;` | `cannot assign a value to static final variable VAT_RATE` | Delete the line: a constant can't change |
| 3 | `printPrice();` | `non-static method printPrice() cannot be referenced from a static context` | Call it on the object: `order.printPrice();` |
| 4 | `this.totalOrders` | `non-static variable this cannot be referenced from a static context` | Use the class name: `Exercise2.totalOrders` (or just `totalOrders`) |
| 5 | The constructor never sets `shopName` | `variable shopName might not have been initialized` (appears only **after** fixing 1–4) | Add `this.shopName = "Campus Shop";` to the constructor |

### Solution: `Exercise2.java`

```java
public class Exercise2 {

    public static final double VAT_RATE = 0.15;
    private static int totalOrders = 0;
    private final String shopName;
    private double price;

    public Exercise2(double price) {
        this.price = price;
        this.shopName = "Campus Shop";   // FIX 5: a final field must be set in the constructor
        totalOrders++;
    }

    public static double addVat(double amount) {
        return amount + amount * VAT_RATE;   // FIX 1: a static method can't use the instance field price; use the parameter
    }

    public void printPrice() {
        System.out.println(shopName + " price: " + price);
    }

    public static void main(String[] args) {
        // FIX 2: removed "VAT_RATE = 0.10;" because a static final constant can't be changed
        Exercise2 order = new Exercise2(1000.0);
        order.printPrice();                  // FIX 3: an instance method needs an object
        System.out.println("With VAT: " + addVat(1000.0));
        System.out.println("Orders: " + Exercise2.totalOrders);   // FIX 4: no "this" in a static method; use the class name
    }
}
```

### Output

```
Campus Shop price: 1000.0
With VAT: 1150.0
Orders: 1
```

### Key idea

Four of the five bugs are the same rule seen from different angles: **a static method (including `main`) has no `this`**, so it can't touch instance fields or instance methods without an object. The fifth bug is about `final`: a final field must be assigned in every constructor. The compiler checks that only after the other errors are gone, which is why it shows up last.

> **বাংলায়:** পাঁচটির মধ্যে চারটি ভুল আসলে একই নিয়মের ভিন্ন রূপ: **static method-এ (`main`-সহ) কোনো `this` নেই**, তাই object ছাড়া সেটা instance field বা instance method ছুঁতে পারে না। পঞ্চম ভুলটি `final` নিয়ে: final field-এ প্রতিটি constructor-এ মান দিতেই হবে। কম্পাইলার এটা যাচাই করে বাকি error-গুলো দূর হওয়ার পরে, তাই এটা সবার শেষে দেখা দেয়।

---

## Exercise 3: E-commerce Price Calculator ⭐⭐

### Solution: `Exercise3.java`

```java
public class Exercise3 {

    public static void main(String[] args) {
        // Cart 1: 2 x 1200.0 with a 10% discount
        printBill("Bluetooth Headphones", 1200.0, 2, 10.0);
        System.out.println();

        // Cart 2: 3 x 450.0 with no discount
        printBill("Wireless Mouse", 450.0, 3, 0.0);

        // PriceUtils p = new PriceUtils();
        // error: PriceUtils() has private access in PriceUtils
    }

    // A static helper in Exercise3, so main can call it without an object.
    public static void printBill(String product, double unitPrice, int quantity, double discountPercent) {
        double subtotal = unitPrice * quantity;
        double afterDiscount = PriceUtils.applyDiscount(subtotal, discountPercent);
        double vat = PriceUtils.calculateVat(afterDiscount);
        double delivery = PriceUtils.deliveryCharge(afterDiscount);
        double total = PriceUtils.finalTotal(unitPrice, quantity, discountPercent);

        System.out.println("----- " + product + " -----");
        System.out.println("Subtotal       : " + subtotal);
        System.out.println("After discount : " + afterDiscount);
        System.out.println("VAT (15%)      : " + vat);
        System.out.println("Delivery       : " + delivery);
        System.out.println("Total          : " + total);
    }
}

// A utility class: final, private constructor, only static members.
final class PriceUtils {

    public static final double VAT_RATE = 0.15;
    public static final double FREE_DELIVERY_LIMIT = 2000.0;
    public static final double DELIVERY_CHARGE = 60.0;

    private PriceUtils() {
    }

    public static double applyDiscount(double amount, double percent) {
        return amount - amount * percent / 100;
    }

    public static double calculateVat(double amount) {
        return amount * VAT_RATE;
    }

    public static double deliveryCharge(double amount) {
        if (amount >= FREE_DELIVERY_LIMIT) {
            return 0.0;
        }
        return DELIVERY_CHARGE;
    }

    // Uses the other static methods: static can call static directly.
    public static double finalTotal(double unitPrice, int quantity, double discountPercent) {
        double afterDiscount = applyDiscount(unitPrice * quantity, discountPercent);
        return afterDiscount + calculateVat(afterDiscount) + deliveryCharge(afterDiscount);
    }
}
```

### Output

```
----- Bluetooth Headphones -----
Subtotal       : 2400.0
After discount : 2160.0
VAT (15%)      : 324.0
Delivery       : 0.0
Total          : 2484.0

----- Wireless Mouse -----
Subtotal       : 1350.0
After discount : 1350.0
VAT (15%)      : 202.5
Delivery       : 60.0
Total          : 1612.5
```

### Key idea

None of these calculations needs an object: each method works only with its parameters and the constants. That makes `PriceUtils` a perfect **utility class**. The `final` keyword stops anyone from extending it, the `private` constructor stops anyone from creating pointless objects, and `printBill` is also `static` so that `main` can call it directly. Inside `finalTotal`, the other static methods are called without the class name because they're in the same class.

**Alternative:** you could also put the constants and methods straight into `Exercise3` as static members. It works, but a separate utility class can be reused by any other class of the shop.

> **বাংলায়:** এই হিসাবগুলোর কোনোটিতেই object লাগে না: প্রতিটি method শুধু নিজের parameter আর constant ব্যবহার করে। তাই `PriceUtils` একটি আদর্শ **utility class**। `final` থাকায় কেউ এটা extend করতে পারে না, `private` constructor থাকায় কেউ অকারণে object বানাতে পারে না, আর `printBill`-ও `static` বলে `main` সরাসরি এটা ডাকতে পারে। `finalTotal`-এর ভেতরে বাকি static method-গুলো class-এর নাম ছাড়াই ডাকা হয়েছে, কারণ সেগুলো একই class-এর।
>
> **বিকল্প উপায়:** constant আর method-গুলো সরাসরি `Exercise3`-এর ভেতরেও static হিসেবে রাখা যেত। সেটাও চলবে, কিন্তু আলাদা utility class হলে দোকানের অন্য যেকোনো class-ও এটা আবার ব্যবহার করতে পারে।

---

## Exercise 4: Predict the Output ⭐⭐

### Actual output

```
Start
Static block
Constructor
Constructor
Constructor
a: 3, 7
b: 3, 7
c: 1, 7
```

### Explanation, step by step

| Code | `staticCount` | `a` | `b` | `c` | Printed |
|---|---|---|---|---|---|
| `println("Start")` | 0 | | | | `Start` |
| `new Counter()` (first use of the class) | | | | | `Static block` (once!) |
| `a = new Counter()` | 1 | 1 | | | `Constructor` |
| `b = new Counter()` | 2 | 1 | 1 | | `Constructor` |
| `c = new Counter()` | 3 | 1 | 1 | 1 | `Constructor` |
| `a.increase()` | 4 | 2 | 1 | 1 | |
| `b.increase()` twice | 6 | 2 | 3 | 1 | |
| `final Counter d = a;` then `d.increase()` | 7 | **3** | 3 | 1 | |

### Key idea

- **Trap 1:** the static block does **not** run when the program starts. It runs at the first use of `Counter`, which is after `"Start"` has been printed. It runs **once**, even though three objects are created.
- **Trap 2:** `final Counter d = a;` does **not** create a new object. `d` is a second name (reference) for the **same** object as `a`, so `d.increase()` increases `a`'s count. `final` only means `d` can never point to a different object; the object itself can still change.
- `staticCount` is shared, so every line shows the same final value `7`. Each `instanceCount` belongs to its own object.

> **বাংলায়:** **প্রথম ফাঁদ:** প্রোগ্রাম শুরু হওয়ার সাথে সাথে static block চলে **না**; এটা চলে `Counter`-এর প্রথম ব্যবহারে, অর্থাৎ `"Start"` প্রিন্ট হওয়ার পরে। আর তিনটি object বানানো হলেও এটা চলে মাত্র **একবার**। **দ্বিতীয় ফাঁদ:** `final Counter d = a;` কোনো নতুন object তৈরি করে না। `d` হলো `a`-এর **একই** object-এর আরেকটি নাম (reference), তাই `d.increase()` আসলে `a`-এর গণনাই বাড়ায়। `final` শুধু বলে যে `d` কখনো অন্য object-কে নির্দেশ করবে না; object নিজে কিন্তু বদলাতে পারে। `staticCount` সবার মধ্যে shared, তাই তিন লাইনেই একই শেষ মান `7` দেখায়; আর প্রতিটি `instanceCount` নিজ নিজ object-এর।

---

## Exercise 5: Social Media Login Tracker ⭐⭐⭐

### Solution: `Exercise5.java`

```java
public class Exercise5 {

    public static void main(String[] args) {
        System.out.println("=== Creating users ===");
        User rafi = new User("rafi_dev");          // the static block runs just before this object is made
        User mitu = new User("mitu.codes");
        User arif = new User("arif99");
        User sadia = new User("sadia_cse");
        rafi.printProfile();
        mitu.printProfile();
        arif.printProfile();
        sadia.printProfile();
        System.out.println("Total users: " + User.getTotalUsers());

        System.out.println();
        System.out.println("=== Logging in (server limit: " + User.MAX_ONLINE_USERS + ") ===");
        rafi.login();
        mitu.login();
        arif.login();
        sadia.login();        // refused: the server is full
        rafi.login();         // already online: must NOT be counted twice
        System.out.println("Online now: " + User.getOnlineUsers());

        System.out.println();
        System.out.println("=== Logging out ===");
        mitu.logout();
        mitu.logout();        // already offline: must NOT go below zero
        sadia.login();        // now there is space
        System.out.println("Online now: " + User.getOnlineUsers());
        System.out.println("Total users: " + User.getTotalUsers());
    }
}

class User {

    public static final int MAX_ONLINE_USERS = 3;          // server capacity
    public static final String SITE = "campusconnect.com";

    private static int totalUsers;
    private static int onlineUsers;

    static {
        totalUsers = 0;
        onlineUsers = 0;
        System.out.println("[Server] CampusConnect server started.");
    }

    private final String userId;        // never changes
    private final String username;      // never changes
    private boolean online;             // changes with login/logout

    public User(String username) {
        totalUsers++;
        this.userId = "U" + (1000 + totalUsers);   // U1001, U1002, ...
        this.username = username;
        this.online = false;
    }

    public void login() {
        if (online) {
            System.out.println(username + " is already online.");
        } else if (onlineUsers >= MAX_ONLINE_USERS) {
            System.out.println(username + " cannot log in: server is full.");
        } else {
            online = true;
            onlineUsers++;
            System.out.println(username + " logged in.");
        }
    }

    public void logout() {
        if (!online) {
            System.out.println(username + " is not online.");
        } else {
            online = false;
            onlineUsers--;
            System.out.println(username + " logged out.");
        }
    }

    // final: no subclass can change how profile links are built
    public final String getProfileLink() {
        return SITE + "/" + username;
    }

    public void printProfile() {
        System.out.println(userId + " | " + username + " | " + getProfileLink());
    }

    public static int getTotalUsers() {
        return totalUsers;
    }

    public static int getOnlineUsers() {
        return onlineUsers;
    }
}

// Bonus part (does NOT compile, so it stays in a comment):
// class VerifiedUser extends User {
//     public VerifiedUser(String username) { super(username); }
//     @Override
//     public String getProfileLink() { return "fake-site.com"; }
// }
// error: getProfileLink() in VerifiedUser cannot override getProfileLink() in User
//   overridden method is final
```

### Output

```
=== Creating users ===
[Server] CampusConnect server started.
U1001 | rafi_dev | campusconnect.com/rafi_dev
U1002 | mitu.codes | campusconnect.com/mitu.codes
U1003 | arif99 | campusconnect.com/arif99
U1004 | sadia_cse | campusconnect.com/sadia_cse
Total users: 4

=== Logging in (server limit: 3) ===
rafi_dev logged in.
mitu.codes logged in.
arif99 logged in.
sadia_cse cannot log in: server is full.
rafi_dev is already online.
Online now: 3

=== Logging out ===
mitu.codes logged out.
mitu.codes is not online.
sadia_cse logged in.
Online now: 3
Total users: 4
```

### Key idea

This program needs **both kinds** of state working together:

- **Per user** (instance): `online`. It answers "is *this* user logged in?", and it's what stops a double login or a double logout from breaking the count.
- **For the whole server** (static): `onlineUsers` and `totalUsers`. Every `login()` and `logout()` updates the **same** shared counters, and `MAX_ONLINE_USERS` is a constant rule all users must respect.

The order of the checks in `login()` matters: "already online" is checked **before** "server full". Otherwise `rafi_dev`'s second login would wrongly say *server is full*. `userId` and `username` are `final` because an account's identity never changes, and `getProfileLink()` is `final` so that no subclass can fake a profile link (the bonus shows the compiler stopping exactly that).

**Alternative:** instead of the static block you could initialise directly: `private static int totalUsers = 0;`. Both work; the static block is useful when you need several statements, or (as here) want to print a startup message.

> **বাংলায়:** এই প্রোগ্রামে **দুই ধরনের** তথ্য একসাথে কাজ করে। **প্রতিটি ইউজারের নিজস্ব** (instance): `online`, যা বলে "*এই* ইউজার কি লগইন করা আছে?"; এটাই দুবার লগইন বা দুবার লগআউটে গণনা নষ্ট হওয়া আটকায়। **পুরো সার্ভারের** (static): `onlineUsers` আর `totalUsers`; প্রতিটি `login()` আর `logout()` এই **একই** shared কাউন্টার আপডেট করে, আর `MAX_ONLINE_USERS` এমন একটি constant নিয়ম, যা সবাইকে মানতে হয়।
>
> `login()`-এর ভেতরে যাচাইয়ের ক্রম গুরুত্বপূর্ণ: "already online" যাচাই হয় "server full"-এর **আগে**; নইলে `rafi_dev`-এর দ্বিতীয় লগইনে ভুল করে *server is full* দেখাত। অ্যাকাউন্টের পরিচয় কখনো বদলায় না বলে `userId` আর `username` `final`; আর কোনো subclass যাতে নকল প্রোফাইল লিংক বানাতে না পারে, তাই `getProfileLink()` `final` (বোনাস অংশে দেখলে কম্পাইলার ঠিক এটাই আটকে দেয়)।
>
> **বিকল্প উপায়:** static block-এর বদলে সরাসরি `private static int totalUsers = 0;` লেখা যেত। দুটোই চলে; তবে কয়েকটা statement লাগলে বা (এখানকার মতো) শুরুতে একটা বার্তা প্রিন্ট করতে চাইলে static block কাজে আসে।
