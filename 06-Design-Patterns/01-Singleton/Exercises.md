# 01 · Singleton: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). For example, you can write `class GameSettings { … }` (without `public`) below `Exercise1` in the same file.
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Singleton exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও যা এই ফোল্ডারের কোনো ফাইলে আগে থেকে ব্যবহার হয়নি (অথবা ক্লাসটা আলাদা ফাইলে রাখো)। যেমন, একই ফাইলে `Exercise1`-এর নিচে `public` ছাড়া `class GameSettings { … }` লিখতে পারো। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Game Settings ⭐ (Easy)

A mobile game has one set of settings shared by every screen.

1. Write a **lazy** Singleton class `GameSettings` with two private fields: `volume` (an `int`, starts at `50`) and `difficulty` (a `String`, starts as `"Normal"`), plus getters and setters.
2. Put a `println("GameSettings created")` inside the private constructor.
3. In `main`, get the instance twice into two variables, `menuScreen` and `gameScreen`, and print whether they are the same object.
4. Change the volume to `80` and the difficulty to `"Hard"` through `menuScreen`, then print them through `gameScreen`.

Expected output:

```
GameSettings created
Same object? true
Volume     : 80
Difficulty : Hard
```

> **বাংলায়:** একটা মোবাইল গেমের সব স্ক্রিন একই সেটিংস ব্যবহার করে। `volume` (শুরুতে `50`) আর `difficulty` (শুরুতে `"Normal"`) field সহ একটা **lazy** Singleton ক্লাস `GameSettings` লেখো, private constructor-এ `"GameSettings created"` প্রিন্ট করো। `main`-এ দুটো ভেরিয়েবলে (`menuScreen`, `gameScreen`) instance নিয়ে দেখাও যে দুটো একই object। তারপর `menuScreen` দিয়ে মান বদলে `gameScreen` দিয়ে প্রিন্ট করো। ওপরের আউটপুটের সাথে মিলিয়ে নাও।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This "Singleton" for a university printer queue has **4 mistakes**. Some stop it from compiling, and some only show up as wrong output. Copy it into `Exercise2.java`, then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
public class Exercise2 {
    public static void main(String[] args) {
        PrinterQueue q1 = PrinterQueue.getInstance();
        PrinterQueue q2 = PrinterQueue.getInstance();
        q1.addJob("CSE-101 lab report.pdf");
        q2.addJob("Admit card.pdf");
        System.out.println("Same queue? " + (q1 == q2));
        System.out.println("Jobs waiting: " + q1.getJobCount());
    }
}

class PrinterQueue {
    private PrinterQueue instance;
    private int jobCount;

    public PrinterQueue() {
        System.out.println("Printer queue created");
    }

    public PrinterQueue getInstance() {
        instance = new PrinterQueue();
        return instance;
    }

    public void addJob(String fileName) {
        jobCount++;
        System.out.println("Added to queue: " + fileName);
    }

    public int getJobCount() {
        return jobCount;
    }
}
```

When it's fixed, the output must be:

```
Printer queue created
Added to queue: CSE-101 lab report.pdf
Added to queue: Admit card.pdf
Same queue? true
Jobs waiting: 2
```

**Tip:** the compiler won't show all the errors at once. Fix what it reports, compile again, and repeat. When it compiles, compare the output.

> **বাংলায়:** ইউনিভার্সিটির প্রিন্টার কিউয়ের এই "Singleton"-এ **৪টি ভুল** আছে। কিছু ভুলের কারণে কম্পাইলই হবে না, আর কিছু ভুল শুধু ভুল আউটপুট হিসেবে ধরা পড়বে। কোডটি `Exercise2.java`-তে কপি করে সব ভুল ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। কম্পাইলার সব error একবারে দেখাবে না; ঠিক করো, আবার কম্পাইল করো। কম্পাইল হয়ে গেলে আউটপুট ওপরেরটার সাথে মিলিয়ে দেখো।

---

## Exercise 3: Refactor to Singleton ⭐⭐ (Medium)

An online shop shows prices in Taka but stores them in US dollars. Here is the current code:

```java
public class Exercise3 {
    public static void main(String[] args) {
        // The admin updates today's dollar rate
        ExchangeRates adminRates = new ExchangeRates();
        adminRates.setUsdRate(122.0);

        // The product page and the checkout page each do their own thing
        ProductPage productPage = new ProductPage();
        CheckoutPage checkoutPage = new CheckoutPage();

        productPage.showPrice("Laptop", 750);
        checkoutPage.charge("Laptop", 750);
    }
}

class ExchangeRates {
    private double usdRate = 110.0;   // yesterday's rate

    public ExchangeRates() {
        System.out.println("Downloading exchange rates...");
    }

    public double getUsdRate() { return usdRate; }
    public void setUsdRate(double usdRate) { this.usdRate = usdRate; }
}

class ProductPage {
    public void showPrice(String product, double priceUsd) {
        ExchangeRates rates = new ExchangeRates();
        System.out.println("Product page : " + product + " costs " + (priceUsd * rates.getUsdRate()) + " Tk");
    }
}

class CheckoutPage {
    public void charge(String product, double priceUsd) {
        ExchangeRates rates = new ExchangeRates();
        System.out.println("Checkout     : charging " + (priceUsd * rates.getUsdRate()) + " Tk for " + product);
    }
}
```

1. Copy it into `Exercise3.java` and run it. In a comment at the top, explain the **two problems** you see in the output.
2. Refactor `ExchangeRates` into a **lazy Singleton** and change every `new ExchangeRates()` to use it.
3. After the refactor, the output must be:

```
Downloading exchange rates...
Product page : Laptop costs 91500.0 Tk
Checkout     : charging 91500.0 Tk for Laptop
```

> **বাংলায়:** একটা অনলাইন শপ দাম রাখে ডলারে, কিন্তু দেখায় টাকায়। কোডটি `Exercise3.java`-তে কপি করে রান করো, আর শুরুতে কমেন্টে লেখো আউটপুটে কোন **দুটি সমস্যা** দেখছ (ইঙ্গিত: কয়বার ডাউনলোড হচ্ছে? অ্যাডমিনের দেওয়া রেট কি ব্যবহার হচ্ছে?)। তারপর `ExchangeRates`-কে একটা **lazy Singleton** বানাও এবং সব `new ExchangeRates()` বদলে সেটা ব্যবহার করো। শেষে আউটপুট ওপরেরটার মতো হতে হবে: ডাউনলোড একবার, আর দুই পেজেই নতুন রেট 122.0 দিয়ে হিসাব।

---

## Exercise 4: Eager vs Lazy, Seen With Your Own Eyes ⭐⭐ (Medium)

A university gives every new student an ID like `CSE-2026-001`. Write the generator **twice**:

1. `EagerIdGenerator`: an **eager** Singleton.
2. `LazyIdGenerator`: a **lazy** Singleton.

Each class must have:

- a private constructor that prints `   [Eager] created` or `   [Lazy] created` (3 spaces at the start),
- a private `int counter` starting at `1`,
- a **static** method `public static String rules()` that just returns a text such as `"IDs look like CSE-2026-001"`,
- an instance method `public String nextId(String dept)` that returns `dept + "-2026-" + String.format("%03d", counter)` and then increases the counter. (`%03d` prints a number with 3 digits: `1` becomes `001`.)

In `main`, in this order:

1. Print `1. Program started`.
2. Print the result of `EagerIdGenerator.rules()` and then of `LazyIdGenerator.rules()`.
3. Print `2. Rules printed`.
4. Get both instances, then print `3. Got both instances`.
5. Generate IDs: `CSE`, `EEE`, `CSE` with the eager generator and `BBA`, `BBA` with the lazy one. Use `getInstance()` again for at least one of them, to show the counter continues.

**Before running**, write a comment predicting on which line `[Eager] created` and `[Lazy] created` will appear. Then run it and explain the result in a comment. (Hint: calling any `static` method makes Java load the class.)

> **বাংলায়:** নতুন শিক্ষার্থীদের `CSE-2026-001` ধরনের আইডি দেওয়ার জন্য একই generator **দুইভাবে** লেখো: `EagerIdGenerator` (eager) আর `LazyIdGenerator` (lazy)। প্রতিটির private constructor-এ একটা মেসেজ প্রিন্ট হবে, একটা `static` মেথড `rules()` থাকবে যেটা শুধু একটা লেখা ফেরত দেয়, আর `nextId(dept)` মেথড আইডি বানিয়ে counter এক বাড়াবে (`%03d` মানে সংখ্যাটা ৩ ঘরে দেখাবে: `1` হবে `001`)। `main`-এ ওপরের ক্রম অনুযায়ী কাজ করো। **রান করার আগে** কমেন্টে অনুমান লেখো `[Eager] created` আর `[Lazy] created` কোন লাইনে আসবে, তারপর রান করে ব্যাখ্যা করো। ইঙ্গিত: যেকোনো `static` মেথড কল করলেই Java ক্লাসটা লোড করে।

---

## Exercise 5: Connection Pool ⭐⭐⭐ (Challenging)

A student management system may open only **3** database connections at a time. Different features borrow a connection, use it, and give it back.

Write a **thread-safe lazy** Singleton `ConnectionPool`:

1. A constant `POOL_SIZE = 3`.
2. Two lists: `available` and `inUse` (`List<String>`). The private constructor fills `available` with `"Connection-1"`, `"Connection-2"`, `"Connection-3"` and prints `[ConnectionPool] Opened 3 connections`.
3. `getInstance()` must be `synchronized`.
4. `String borrow()`: moves the **first** available connection to `inUse` and returns it. If none is free, throw an `IllegalStateException` with the message `No free connections. Please try again later.`
5. `void release(String connection)`: moves it back to `available`. If that connection is not in `inUse`, throw an `IllegalArgumentException` with the message `<connection> was not borrowed from this pool`.
6. `String status()`: returns text like `available=2, in use=1`.

In `main`: borrow 3 connections (for "Students", "Results" and "Library"), try a 4th borrow and catch the error, release the Library connection, borrow again for "Accounts", try to release `"Connection-9"` and catch the error, and finally prove there is only one pool with `==`.

Expected output:

```
[ConnectionPool] Opened 3 connections
Start        : available=3, in use=0
Students got : Connection-1
Results got  : Connection-2
Library got  : Connection-3
Now          : available=0, in use=3
Error        : No free connections. Please try again later.
After release: available=1, in use=2
Accounts got : Connection-3
Error        : Connection-9 was not borrowed from this pool
One pool?    : true
```

> **বাংলায়:** একটা স্টুডেন্ট ম্যানেজমেন্ট সিস্টেম একসাথে সর্বোচ্চ **৩টি** database connection খুলতে পারে। বিভিন্ন ফিচার একটা connection ধার নেয়, কাজ শেষে ফেরত দেয়। একটা **thread-safe lazy** Singleton `ConnectionPool` লেখো: দুটি লিস্ট (`available`, `inUse`), `synchronized` `getInstance()`, `borrow()` (প্রথম খালি connection দেয়; খালি না থাকলে `IllegalStateException`), `release()` (connection ফেরত নেয়; ধার না নেওয়া connection ফেরত দিতে চাইলে `IllegalArgumentException`), আর `status()`। `main`-এ ওপরের ধাপগুলো করে দেখাও, exception-গুলো `try/catch` দিয়ে ধরো, আর শেষে `==` দিয়ে প্রমাণ করো যে pool একটাই। আউটপুট ওপরেরটার সাথে মিলতে হবে।
