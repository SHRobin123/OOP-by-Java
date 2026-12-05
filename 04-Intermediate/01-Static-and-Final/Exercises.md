# 01 · Static and Final: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). An extra class written in the same file must **not** be `public`, and it goes **below** the `Exercise` class that has `main`.
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Static and Final exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি class লাগলে এমন নাম দাও, যে নামে এই ফোল্ডারে আগে থেকে কোনো ফাইল নেই (অথবা class-টি তার নিজের ফাইলে রাখো)। একই ফাইলে বাড়তি class লিখলে সেটা `public` হবে না, আর `main`-ওয়ালা `Exercise` class-এর **নিচে** বসবে। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Library Book Counter ⭐ (Easy)

Write a class `Book` (in the same file, below `Exercise1`) with:

- a **constant** `LIBRARY_NAME` with the value `"Central Library"`
- a **static** counter `totalBooks` that counts how many books have been created
- **final** fields `bookId`, `title` and `author`. `bookId` is given automatically: the first book gets `1`, the next `2`, and so on
- a method `printInfo()` and a **static** method `getTotalBooks()`

In `main`, print the library name and the number of books **before** creating any book, then create three books, print each one, and print the total again:

```
Library: Central Library
Books before: 0
Book 1: Himu by Humayun Ahmed
Book 2: Padma Nadir Majhi by Manik Bandopadhyay
Book 3: Java: The Complete Reference by Herbert Schildt
Books after: 3
```

> **বাংলায়:** `Exercise1`-এর নিচে একই ফাইলে `Book` নামে একটি class লেখো। এতে থাকবে: `"Central Library"` মানের একটি **constant** `LIBRARY_NAME`; কয়টি বই তৈরি হলো তা গোনার জন্য একটি **static** কাউন্টার `totalBooks`; আর **final** field `bookId`, `title`, `author`। `bookId` নিজে থেকেই বসবে: প্রথম বই পাবে `1`, পরেরটা `2`, এভাবে। সাথে `printInfo()` method আর **static** method `getTotalBooks()` লেখো। `main`-এ কোনো বই বানানোর **আগে** লাইব্রেরির নাম আর বইয়ের সংখ্যা প্রিন্ট করো, তারপর তিনটি বই বানিয়ে প্রতিটির তথ্য আর শেষে মোট সংখ্যা প্রিন্ট করো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program has **5 mistakes** and will not compile. Copy it into `Exercise2.java`, then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
public class Exercise2 {

    public static final double VAT_RATE = 0.15;
    private static int totalOrders = 0;
    private final String shopName;
    private double price;

    public Exercise2(double price) {
        this.price = price;
        totalOrders++;
    }

    public static double addVat(double amount) {
        return price + price * VAT_RATE;
    }

    public void printPrice() {
        System.out.println(shopName + " price: " + price);
    }

    public static void main(String[] args) {
        VAT_RATE = 0.10;
        Exercise2 order = new Exercise2(1000.0);
        printPrice();
        System.out.println("With VAT: " + addVat(1000.0));
        System.out.println("Orders: " + this.totalOrders);
    }
}
```

When everything is fixed (the shop's name is `"Campus Shop"` and the VAT rate stays 15%), it should print:

```
Campus Shop price: 1000.0
With VAT: 1150.0
Orders: 1
```

**Tip:** the compiler won't show all 5 errors at once. One of them only appears after you've fixed the others.

> **বাংলায়:** এই প্রোগ্রামে **৫টি ভুল** আছে, তাই এটা কম্পাইল হবে না। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। দোকানের নাম হবে `"Campus Shop"` আর VAT-এর হার ১৫%-ই থাকবে। সাবধান: কম্পাইলার সব error একসাথে দেখাবে না; একটি ভুল ধরা পড়বে বাকিগুলো ঠিক করার পরে।

---

## Exercise 3: E-commerce Price Calculator ⭐⭐ (Medium)

Write a **utility class** `PriceUtils` (below `Exercise3`) for an online shop. Follow the professional recipe from README section 4.11: `final` class, `private` constructor, only `static` members.

1. Constants: `VAT_RATE = 0.15`, `FREE_DELIVERY_LIMIT = 2000.0`, `DELIVERY_CHARGE = 60.0`.
2. Static methods:
   - `applyDiscount(double amount, double percent)`: the amount after the discount
   - `calculateVat(double amount)`
   - `deliveryCharge(double amount)`: `0.0` if the amount is at least `FREE_DELIVERY_LIMIT`, otherwise `DELIVERY_CHARGE`
   - `finalTotal(double unitPrice, int quantity, double discountPercent)`: discounted amount + VAT + delivery (reuse the other methods)
3. In `Exercise3`, write a static method `printBill(...)` and use it to print two bills:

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

(Headphones: 2 × 1200.0 with 10% discount. Mouse: 3 × 450.0 with no discount.)

4. Finally, try `PriceUtils p = new PriceUtils();` in `main`, write the compiler's error message in a comment, and remove the line again.

> **বাংলায়:** একটি অনলাইন শপের জন্য `Exercise3`-এর নিচে **utility class** `PriceUtils` লেখো। README-এর ৪.১১ অংশের পেশাদার নিয়ম মানো: class হবে `final`, constructor `private`, আর সব member `static`। তিনটি constant আর চারটি static method বানাও (discount, VAT, delivery charge আর সব মিলিয়ে final total; শেষেরটি বাকি method-গুলো ব্যবহার করবে)। তারপর `Exercise3`-এ একটি static method `printBill(...)` লিখে ওপরের মতো দুটি বিল প্রিন্ট করো। শেষে `main`-এ `new PriceUtils()` লিখে দেখো কম্পাইলার কী বলে, error message-টা কমেন্টে লিখে লাইনটি মুছে দাও।

---

## Exercise 4: Predict the Output ⭐⭐ (Medium)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
public class Exercise4 {
    public static void main(String[] args) {
        System.out.println("Start");
        Counter a = new Counter();
        Counter b = new Counter();
        Counter c = new Counter();
        a.increase();
        b.increase();
        b.increase();
        final Counter d = a;
        d.increase();
        System.out.println("a: " + a.getInstanceCount() + ", " + Counter.getStaticCount());
        System.out.println("b: " + b.getInstanceCount() + ", " + Counter.getStaticCount());
        System.out.println("c: " + c.getInstanceCount() + ", " + Counter.getStaticCount());
    }
}

class Counter {
    private static int staticCount = 0;
    private int instanceCount = 0;

    static {
        System.out.println("Static block");
    }

    public Counter() {
        staticCount++;
        instanceCount++;
        System.out.println("Constructor");
    }

    public void increase() {
        staticCount++;
        instanceCount++;
    }

    public int getInstanceCount() {
        return instanceCount;
    }

    public static int getStaticCount() {
        return staticCount;
    }
}
```

1. Put your prediction as a comment at the top of `Exercise4.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Careful: there are two traps: *when* the static block runs, and what `d` really is. 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise4.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। সাবধান, দুটো ফাঁদ আছে: static block ঠিক *কখন* চলে, আর `d` আসলে কে।

---

## Exercise 5: Social Media Login Tracker ⭐⭐⭐ (Challenging)

You are building the login system of **CampusConnect**, a small social network whose server can handle only **3 users online at the same time**.

Write a class `User` (below `Exercise5`) with:

1. Constants: `MAX_ONLINE_USERS = 3` and `SITE = "campusconnect.com"`.
2. Static variables `totalUsers` and `onlineUsers`, set in a **static block** that also prints `[Server] CampusConnect server started.`
3. Final fields `userId` and `username`, and a normal field `online` (`boolean`). The `userId` is generated automatically: `U1001`, `U1002`, …
4. `login()`:
   - if the user is already online, print `<username> is already online.` (and don't count them twice!)
   - else if the server is full, print `<username> cannot log in: server is full.`
   - otherwise mark the user online, increase `onlineUsers` and print `<username> logged in.`
5. `logout()`: the opposite. A user who isn't online can't log out (and `onlineUsers` must never go below 0).
6. A **final** method `getProfileLink()` returning e.g. `campusconnect.com/rafi_dev`, a method `printProfile()`, and static getters `getTotalUsers()` and `getOnlineUsers()`.

In `main`, create four users, print their profiles, log three of them in, let the fourth try (refused), let someone log in twice, log one user out (twice!), and then let the fourth user log in. Print the online count after each phase.

**Bonus:** below your classes, write `class VerifiedUser extends User` and try to override `getProfileLink()`. Write the compiler's error in a comment, then comment out the whole class.

> **বাংলায়:** তুমি **CampusConnect** নামের একটি ছোট সোশ্যাল নেটওয়ার্কের লগইন সিস্টেম বানাচ্ছ, যার সার্ভার একসাথে মাত্র **৩ জন** অনলাইন ইউজার সামলাতে পারে। `Exercise5`-এর নিচে `User` class লেখো: দুটি constant; `totalUsers` আর `onlineUsers` নামে দুটি static variable, যেগুলো একটি **static block**-এ সেট হবে এবং সেই block একটি বার্তা প্রিন্ট করবে; final field `userId` (নিজে থেকে `U1001`, `U1002` … তৈরি হবে) আর `username`; আর একটি `boolean online`। `login()` আর `logout()` এমনভাবে লেখো, যাতে একই ইউজার দুবার গোনা না হয়, সার্ভার ভরা থাকলে লগইন আটকে যায়, আর `onlineUsers` কখনো 0-এর নিচে না নামে। প্রোফাইল লিংকের জন্য একটি **final** method `getProfileLink()` রাখো। `main`-এ ওপরের ধাপগুলো চালিয়ে প্রতিবার অনলাইন সংখ্যা প্রিন্ট করো। **বোনাস:** `VerifiedUser extends User` লিখে `getProfileLink()` override করার চেষ্টা করো, কম্পাইলারের error কমেন্টে লেখো, তারপর পুরো class কমেন্ট করে দাও।
