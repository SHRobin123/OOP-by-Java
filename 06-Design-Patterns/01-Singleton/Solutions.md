# 01 · Singleton: Solutions

⚠️ **Spoiler warning.** Complete solutions are below. Attempt each exercise on your own first, and open a solution only after you've tried (or when you want to compare). Struggling with a problem first is where most of the learning happens.

> **বাংলায়:** ⚠️ **সাবধান!** নিচে সম্পূর্ণ সমাধান দেওয়া আছে। প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো; চেষ্টা করার পরে (বা নিজের উত্তর মিলিয়ে দেখতে চাইলে) তবেই সমাধান দেখো। নিজে চেষ্টা করে আটকে যাওয়ার সময়ই সবচেয়ে বেশি শেখা হয়।

**About these files:** each solution is **one file** (`Exercise1.java` … `Exercise5.java`). The helper classes are written in the same file **without** `public`, and their names don't clash with any other file in this folder, so you can run each one with `java ExerciseN.java`. In a real project, each class would go in its own file.

> **বাংলায়:** প্রতিটি সমাধান **একটি ফাইলেই** লেখা। সহায়ক ক্লাসগুলো একই ফাইলে `public` ছাড়া লেখা হয়েছে, আর এদের নাম এই ফোল্ডারের অন্য কোনো ফাইলের সাথে মেলে না, তাই `java ExerciseN.java` দিয়ে সরাসরি রান করা যাবে। আসল প্রজেক্টে অবশ্য প্রতিটি ক্লাস আলাদা ফাইলে রাখা হয়।

---

## Exercise 1: Game Settings ⭐

```java
// Exercise 1: GameSettings Singleton
public class Exercise1 {

    public static void main(String[] args) {
        // Two different "screens" of the game ask for the settings
        GameSettings menuScreen = GameSettings.getInstance();
        GameSettings gameScreen = GameSettings.getInstance();

        System.out.println("Same object? " + (menuScreen == gameScreen));

        // Change the settings through ONE variable...
        menuScreen.setVolume(80);
        menuScreen.setDifficulty("Hard");

        // ...and read them through the OTHER one
        System.out.println("Volume     : " + gameScreen.getVolume());
        System.out.println("Difficulty : " + gameScreen.getDifficulty());
    }
}

// Lazy Singleton (not public, so it can live in this same file)
class GameSettings {

    private static GameSettings instance;

    private int volume = 50;
    private String difficulty = "Normal";

    private GameSettings() {
        System.out.println("GameSettings created");
    }

    public static GameSettings getInstance() {
        if (instance == null) {
            instance = new GameSettings();
        }
        return instance;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}
```

**Output**

```
GameSettings created
Same object? true
Volume     : 80
Difficulty : Hard
```

**Explanation.** `GameSettings` has the three Singleton ingredients: a private static field `instance`, a private constructor, and a public static `getInstance()` with the `if (instance == null)` check. `GameSettings created` prints once, `==` gives `true`, and the values set through `menuScreen` are read back through `gameScreen`, because both variables point to the same object.

> **বাংলায়:** `GameSettings`-এ Singleton-এর তিনটি উপাদানই আছে: private static field `instance`, private constructor, আর `if (instance == null)` চেকসহ public static `getInstance()`। তাই `GameSettings created` মাত্র একবার প্রিন্ট হয়, `==` দেয় `true`, আর `menuScreen` দিয়ে বসানো মান `gameScreen` দিয়ে পড়া যায়, কারণ দুটো ভেরিয়েবলই একই object-কে নির্দেশ করে।

---

## Exercise 2: Find and Fix the Bugs ⭐

```java
// Exercise 2: Find and fix the bugs (fixed version)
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
    private static PrinterQueue instance;         // FIX 1: was not static
    private int jobCount;

    private PrinterQueue() {                      // FIX 2: was public, so anyone could call new
        System.out.println("Printer queue created");
    }

    public static PrinterQueue getInstance() {    // FIX 3: was not static
        if (instance == null) {                   // FIX 4: the null check was missing,
            instance = new PrinterQueue();        //        so a new queue was made on every call
        }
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

**Output**

```
Printer queue created
Added to queue: CSE-101 lab report.pdf
Added to queue: Admit card.pdf
Same queue? true
Jobs waiting: 2
```

**Explanation.** The four bugs:

1. `instance` was not `static`, so a static `getInstance()` couldn't use it, and each object would have had its own "instance".
2. The constructor was `public`, so anyone could still write `new PrinterQueue()`.
3. `getInstance()` was not `static`, so `PrinterQueue.getInstance()` didn't compile: `non-static method getInstance() cannot be referenced from a static context`.
4. There was no `if (instance == null)` check, so every call created a new queue. You would have seen `Printer queue created` twice, `Same queue? false` and `Jobs waiting: 1`.

The compiler first reported only bug 3. After fixing it, bug 1 appeared (`non-static variable instance cannot be referenced from a static context`). Bugs 2 and 4 never cause a compiler error; you find them by looking at the output.

> **বাংলায়:** চারটি ভুল: (১) `instance` field `static` ছিল না; (২) constructor `public` ছিল, ফলে যে কেউ `new PrinterQueue()` লিখতে পারত; (৩) `getInstance()` `static` ছিল না, তাই `PrinterQueue.getInstance()` কম্পাইল হয়নি; (৪) `if (instance == null)` চেক ছিল না, তাই প্রতিটি কলে নতুন কিউ তৈরি হতো, আর আউটপুটে আসত `Same queue? false` ও `Jobs waiting: 1`। কম্পাইলার প্রথমে শুধু ৩ নম্বর ভুলটা দেখিয়েছিল; সেটা ঠিক করার পর ১ নম্বর দেখা দেয়। ২ আর ৪ নম্বর ভুল কখনো কম্পাইলার error দেয় না, আউটপুট দেখেই ধরতে হয়।

---

## Exercise 3: Refactor to Singleton ⭐⭐

```java
// Exercise 3: Refactor to Singleton (exchange rates)
//
// What was wrong with the old code:
// 1. "Downloading exchange rates..." ran 3 times: every class made its own object.
// 2. The admin changed the rate to 122.0 in HIS object only. ProductPage and
//    CheckoutPage made fresh objects with the old rate 110.0, so customers saw
//    the wrong price.
public class Exercise3 {
    public static void main(String[] args) {
        // The admin updates today's dollar rate
        ExchangeRates adminRates = ExchangeRates.getInstance();
        adminRates.setUsdRate(122.0);

        ProductPage productPage = new ProductPage();
        CheckoutPage checkoutPage = new CheckoutPage();

        productPage.showPrice("Laptop", 750);
        checkoutPage.charge("Laptop", 750);
    }
}

class ExchangeRates {
    private static ExchangeRates instance;     // the one shared object
    private double usdRate = 110.0;            // yesterday's rate

    private ExchangeRates() {                  // private: no more "new ExchangeRates()" outside
        System.out.println("Downloading exchange rates...");
    }

    public static ExchangeRates getInstance() {
        if (instance == null) {
            instance = new ExchangeRates();
        }
        return instance;
    }

    public double getUsdRate() { return usdRate; }
    public void setUsdRate(double usdRate) { this.usdRate = usdRate; }
}

class ProductPage {
    public void showPrice(String product, double priceUsd) {
        ExchangeRates rates = ExchangeRates.getInstance();   // was: new ExchangeRates()
        System.out.println("Product page : " + product + " costs " + (priceUsd * rates.getUsdRate()) + " Tk");
    }
}

class CheckoutPage {
    public void charge(String product, double priceUsd) {
        ExchangeRates rates = ExchangeRates.getInstance();   // was: new ExchangeRates()
        System.out.println("Checkout     : charging " + (priceUsd * rates.getUsdRate()) + " Tk for " + product);
    }
}
```

**Output**

```
Downloading exchange rates...
Product page : Laptop costs 91500.0 Tk
Checkout     : charging 91500.0 Tk for Laptop
```

**Explanation.** The old code printed `Downloading exchange rates...` **three** times and charged `82500.0 Tk` (750 × 110), ignoring the admin's new rate. Only three small changes fixed both problems: a `private static ExchangeRates instance`, a `private` constructor, and a `getInstance()` method; then every `new ExchangeRates()` became `ExchangeRates.getInstance()`. Now there's one download, and every page uses 122.0 (750 × 122 = 91500.0).

> **বাংলায়:** পুরোনো কোডে `Downloading exchange rates...` **তিনবার** প্রিন্ট হতো, আর অ্যাডমিনের নতুন রেট উপেক্ষা করে দাম আসত `82500.0 Tk` (750 × 110)। মাত্র তিনটি ছোট পরিবর্তনে দুটো সমস্যাই মিটে গেছে: `private static` field, `private` constructor, আর `getInstance()`; তারপর সব `new ExchangeRates()` বদলে `ExchangeRates.getInstance()` করা হয়েছে। এখন ডাউনলোড একবার হয়, আর সব পেজ 122.0 রেট ব্যবহার করে (750 × 122 = 91500.0)।

---

## Exercise 4: Eager vs Lazy, Seen With Your Own Eyes ⭐⭐

```java
// Exercise 4: Eager vs Lazy student ID generators
//
// My prediction (written BEFORE running):
//   "[Eager] created" appears while EagerIdGenerator.rules() is being called,
//   so before "Eager rules: ...". "[Lazy] created" appears only at the first
//   LazyIdGenerator.getInstance() call, so after "2. Rules printed".
//
// Explanation (after running): calling ANY static method makes Java load and
// initialize the class. For the eager class, initializing it runs
// "INSTANCE = new EagerIdGenerator()". For the lazy class, initializing it only
// sets instance = null; the object is created later, inside getInstance().
public class Exercise4 {
    public static void main(String[] args) {
        System.out.println("1. Program started");

        // Calling a STATIC method makes Java load (initialize) the class
        System.out.println("Eager rules: " + EagerIdGenerator.rules());
        System.out.println("Lazy rules : " + LazyIdGenerator.rules());
        System.out.println("2. Rules printed");

        EagerIdGenerator eager = EagerIdGenerator.getInstance();
        LazyIdGenerator lazy = LazyIdGenerator.getInstance();
        System.out.println("3. Got both instances");

        System.out.println(eager.nextId("CSE"));
        System.out.println(eager.nextId("EEE"));
        System.out.println(EagerIdGenerator.getInstance().nextId("CSE"));   // same counter continues

        System.out.println(lazy.nextId("BBA"));
        System.out.println(LazyIdGenerator.getInstance().nextId("BBA"));
    }
}

// EAGER: the object is created when the class is initialized
class EagerIdGenerator {
    private static final EagerIdGenerator INSTANCE = new EagerIdGenerator();
    private int counter = 1;

    private EagerIdGenerator() {
        System.out.println("   [Eager] created");
    }

    public static EagerIdGenerator getInstance() {
        return INSTANCE;
    }

    public static String rules() {
        return "IDs look like CSE-2026-001";
    }

    public String nextId(String dept) {
        String id = dept + "-2026-" + String.format("%03d", counter);
        counter++;
        return id;
    }
}

// LAZY: the object is created only on the first getInstance() call
class LazyIdGenerator {
    private static LazyIdGenerator instance;
    private int counter = 1;

    private LazyIdGenerator() {
        System.out.println("   [Lazy] created");
    }

    public static LazyIdGenerator getInstance() {
        if (instance == null) {
            instance = new LazyIdGenerator();
        }
        return instance;
    }

    public static String rules() {
        return "IDs look like BBA-2026-001";
    }

    public String nextId(String dept) {
        String id = dept + "-2026-" + String.format("%03d", counter);
        counter++;
        return id;
    }
}
```

**Output**

```
1. Program started
   [Eager] created
Eager rules: IDs look like CSE-2026-001
Lazy rules : IDs look like BBA-2026-001
2. Rules printed
   [Lazy] created
3. Got both instances
CSE-2026-001
EEE-2026-002
CSE-2026-003
BBA-2026-001
BBA-2026-002
```

**Explanation.** This is the real difference between eager and lazy. `[Eager] created` appears **before** `Eager rules: ...`, because calling the static method `rules()` made Java initialize `EagerIdGenerator`, and initializing it runs `new EagerIdGenerator()`. Calling `LazyIdGenerator.rules()` also initializes its class, but that only sets `instance` to `null`; `[Lazy] created` waits until the first `getInstance()` call. Each generator has its own counter, and calling `getInstance()` again continues the same counter (`CSE-2026-003`, `BBA-2026-002`).

> **বাংলায়:** Eager আর lazy-র আসল পার্থক্য এখানেই দেখা যায়। `[Eager] created` এসেছে `Eager rules: ...`-এর **আগে**, কারণ static মেথড `rules()` কল করতেই Java `EagerIdGenerator` ক্লাসটা initialize করেছে, আর তখনই `new EagerIdGenerator()` চলেছে। `LazyIdGenerator.rules()` কল করলেও ক্লাস initialize হয়, কিন্তু তাতে শুধু `instance`-এ `null` বসে; `[Lazy] created` আসে প্রথম `getInstance()` কলের সময়। প্রতিটি generator-এর নিজের counter আছে, আর আবার `getInstance()` কল করলেও একই counter চলতে থাকে (`CSE-2026-003`, `BBA-2026-002`)।

---

## Exercise 5: Connection Pool ⭐⭐⭐

```java
// Exercise 5: A thread-safe ConnectionPool Singleton
import java.util.ArrayList;
import java.util.List;

public class Exercise5 {
    public static void main(String[] args) {
        ConnectionPool pool = ConnectionPool.getInstance();
        System.out.println("Start        : " + pool.status());

        // Three parts of the student management system each borrow one
        String forStudents = pool.borrow();
        String forResults = ConnectionPool.getInstance().borrow();
        String forLibrary = ConnectionPool.getInstance().borrow();
        System.out.println("Students got : " + forStudents);
        System.out.println("Results got  : " + forResults);
        System.out.println("Library got  : " + forLibrary);
        System.out.println("Now          : " + pool.status());

        // A fourth request: the pool is empty
        try {
            ConnectionPool.getInstance().borrow();
        } catch (IllegalStateException e) {
            System.out.println("Error        : " + e.getMessage());
        }

        // The library is done and gives its connection back
        pool.release(forLibrary);
        System.out.println("After release: " + pool.status());

        // Now the fourth request works
        String forAccounts = pool.borrow();
        System.out.println("Accounts got : " + forAccounts);

        // Releasing something that isn't borrowed is a mistake
        try {
            pool.release("Connection-9");
        } catch (IllegalArgumentException e) {
            System.out.println("Error        : " + e.getMessage());
        }

        System.out.println("One pool?    : " + (pool == ConnectionPool.getInstance()));
    }
}

class ConnectionPool {

    private static final int POOL_SIZE = 3;
    private static ConnectionPool instance;

    private List<String> available = new ArrayList<>();
    private List<String> inUse = new ArrayList<>();

    private ConnectionPool() {
        for (int i = 1; i <= POOL_SIZE; i++) {
            available.add("Connection-" + i);
        }
        System.out.println("[ConnectionPool] Opened " + POOL_SIZE + " connections");
    }

    // synchronized: safe even if many threads ask at the same moment
    public static synchronized ConnectionPool getInstance() {
        if (instance == null) {
            instance = new ConnectionPool();
        }
        return instance;
    }

    public synchronized String borrow() {
        if (available.isEmpty()) {
            throw new IllegalStateException("No free connections. Please try again later.");
        }
        String connection = available.remove(0);   // take the first free one
        inUse.add(connection);
        return connection;
    }

    public synchronized void release(String connection) {
        if (!inUse.remove(connection)) {           // remove() returns false if it wasn't there
            throw new IllegalArgumentException(connection + " was not borrowed from this pool");
        }
        available.add(connection);
    }

    public synchronized String status() {
        return "available=" + available.size() + ", in use=" + inUse.size();
    }
}
```

**Output**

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

**Explanation.** `ConnectionPool` is a lazy Singleton whose `getInstance()` is `synchronized`, so even if many threads ask at the same moment, only one pool is created. `borrow()`, `release()` and `status()` are `synchronized` too, because they change the shared lists. `available.remove(0)` takes the first free connection, and `inUse.remove(connection)` returns `false` when the connection wasn't borrowed, which is how `release()` detects the mistake. Using exceptions (`IllegalStateException`, `IllegalArgumentException`) instead of returning `null` makes errors impossible to ignore.

> **বাংলায়:** `ConnectionPool` একটা lazy Singleton, যার `getInstance()` `synchronized`; তাই অনেক thread একসাথে চাইলেও pool একটাই তৈরি হয়। `borrow()`, `release()` আর `status()`-ও `synchronized`, কারণ এগুলো শেয়ার করা লিস্ট বদলায়। `available.remove(0)` প্রথম খালি connection নেয়, আর connection ধার নেওয়া না থাকলে `inUse.remove(connection)` `false` দেয়; এভাবেই `release()` ভুলটা ধরে। `null` ফেরত না দিয়ে exception ছোড়ায় ভুলটা কেউ চুপচাপ এড়িয়ে যেতে পারে না।
