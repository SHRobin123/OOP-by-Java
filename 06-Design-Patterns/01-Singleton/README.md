# 01 · Singleton

**Roadmap:** 05-Advanced / 04-Lambdas-and-Streams → **06-Design-Patterns / 01-Singleton** → 02-Factory

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: one shared config and one shared logger in a banking app |
| `AppConfig.java` | A **lazy** Singleton: the app's settings |
| `AppLogger.java` | An **eager** Singleton: one logger for the whole app |
| `LoginService.java`, `PaymentService.java` | Two parts of the app that use the singletons |
| `Practice.java` | Four more examples: order IDs, database connection, app theme, thread-safe counter |
| `OrderIdGenerator.java`, `DatabaseConnection.java`, `ThemeSettings.java`, `VisitorCounter.java` | The singleton classes used by `Practice.java` |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Complete solutions: open only after you've tried |

---

## 1. Why do we need Singleton?

### 1.1 First: what is a design pattern?

While building software, programmers keep meeting the **same design problems** again and again: "How do I make sure there's only one of this?", "How do I create objects without `new` everywhere?", "How do I tell many objects that something changed?" Over the years, good solutions to these problems were collected and given names. These named, reusable solutions are called **design patterns**.

A design pattern is **not** a library or a piece of code you copy. It's an **idea for how to arrange your classes and objects**, built from the OOP tools you already know: classes, interfaces, `static`, encapsulation and polymorphism.

> **বাংলায়:** সফটওয়্যার বানাতে গিয়ে প্রোগ্রামাররা বারবার একই ধরনের ডিজাইন সমস্যার মুখোমুখি হন: "কোনো কিছুর যেন শুধু একটাই কপি থাকে, কীভাবে নিশ্চিত করব?", "সব জায়গায় `new` না লিখে কীভাবে object বানাব?", "কিছু বদলালে অনেক object-কে একসাথে কীভাবে জানাব?" বছরের পর বছর ধরে এসব সমস্যার ভালো সমাধানগুলো জড়ো করে প্রতিটির একটা নাম দেওয়া হয়েছে। এই নাম দেওয়া, বারবার ব্যবহারযোগ্য সমাধানগুলোকেই বলে **design pattern**। Design pattern কোনো library বা কপি করার মতো কোড না; এটা ক্লাস আর object সাজানোর একটা **আইডিয়া**, যা তুমি আগে থেকে জানা OOP টুল (class, interface, `static`, encapsulation, polymorphism) দিয়েই বানাও।

### 1.2 The problem without Singleton

Imagine a banking app. Its settings (app name, currency, how many wrong passwords are allowed) are loaded from a file. Without any pattern, every part of the app simply creates its own settings object:

```java
// BAD: every class makes its own AppConfig
public class AppConfig {
    private int maxLoginAttempts = 3;

    public AppConfig() {                              // public: anyone can call new
        System.out.println("Loading settings...");    // slow: reads a file
    }
    // getters and setters ...
}

// in LoginService
AppConfig config = new AppConfig();         // copy #1, loads the file

// in PaymentService
AppConfig config = new AppConfig();         // copy #2, loads the file AGAIN

// in AdminPanel
AppConfig config = new AppConfig();         // copy #3, loads the file AGAIN
config.setMaxLoginAttempts(5);              // changes ONLY copy #3
```

What goes wrong:

1. **Wasted work.** The settings file is read three times. In a real app that could be a slow network or database call.
2. **Copies disagree.** The admin raised the limit to 5, but `LoginService` still has its own copy that says 3. Users get locked out and nobody understands why. This kind of bug is very hard to find.
3. **Some things must be one.** One logger writing to one log file, one database connection pool, one order-number counter. Two of them fight each other: two counters both hand out order number 1001.

We need a way to say: **"This class may have only ONE object, and everyone must use that same object."** That's exactly what the Singleton pattern does.

> **বাংলায়:** একটা ব্যাংকিং অ্যাপের কথা ভাবো। এর সেটিংস (অ্যাপের নাম, কারেন্সি, কয়বার ভুল পাসওয়ার্ড দেওয়া যাবে) একটা ফাইল থেকে লোড হয়। কোনো pattern ছাড়া অ্যাপের প্রতিটি অংশ নিজের মতো `new AppConfig()` দিয়ে আলাদা object বানায়। এতে তিনটা সমস্যা হয়: (১) একই ফাইল তিনবার পড়া হয়, অর্থাৎ অযথা সময় আর মেমরি নষ্ট; (২) কপিগুলোর মধ্যে মিল থাকে না: অ্যাডমিন লিমিট 5 করল, কিন্তু `LoginService`-এর নিজের কপিতে এখনো 3, ফলে ইউজার লক হয়ে যায় আর কেউ বুঝতে পারে না কেন; (৩) কিছু জিনিস একটাই থাকা দরকার, যেমন একটা লগ ফাইলের জন্য একটা logger বা অর্ডার নম্বরের একটা counter। দুটো counter থাকলে দুটোই 1001 নম্বর দিয়ে বসবে। তাই আমাদের দরকার এমন ব্যবস্থা: "এই ক্লাসের শুধু **একটাই** object থাকবে, আর সবাই সেই একই object ব্যবহার করবে।" Singleton pattern ঠিক এই কাজটাই করে।

---

## 2. A real-world example: the central bank

Bangladesh has many banks, but only **one central bank**. Every bank that needs the interest-rate policy contacts that same central bank. Nobody is allowed to open a second central bank: the law forbids it. And when the central bank changes a policy, the change applies to **every** bank at once, because there is only one source of truth.

| Real world | Singleton in Java |
|---|---|
| Only one central bank can exist | The class has only **one instance** |
| The law forbids opening another one | The constructor is **`private`** |
| Everyone contacts the same office | Everyone calls the same **`getInstance()`** |
| A policy change reaches every bank | A change to the object is seen by **all** code |

> **বাংলায়:** বাংলাদেশে অনেক ব্যাংক আছে, কিন্তু কেন্দ্রীয় ব্যাংক **একটাই**। সুদের হারের নীতি জানতে হলে সব ব্যাংক সেই একই কেন্দ্রীয় ব্যাংকের কাছে যায়। আইন অনুযায়ী কেউ চাইলেই আরেকটা কেন্দ্রীয় ব্যাংক খুলতে পারে না। আর কেন্দ্রীয় ব্যাংক কোনো নীতি বদলালে সেটা একসাথে **সব** ব্যাংকের জন্য প্রযোজ্য হয়, কারণ তথ্যের উৎস একটাই। Java-তে: একটাই instance মানে একটাই কেন্দ্রীয় ব্যাংক; `private` constructor হলো সেই আইন যা দ্বিতীয়টা বানাতে দেয় না; `getInstance()` হলো সেই একই অফিস যেখানে সবাই যায়।

---

## 3. What is the Singleton pattern?

> **Singleton** is a **creational** design pattern that makes sure a class has **only one instance** and gives the whole program **one global access point** to it.

("Creational" means the pattern is about **how objects are created**.)

**The participants**

| Participant | Its job | In our code |
|---|---|---|
| **Private constructor** | Stops other classes from writing `new` | `private AppConfig()` |
| **Private static field** | Holds the one and only instance | `private static AppConfig instance;` |
| **Public static `getInstance()`** | Creates the instance (if needed) and returns it | `AppConfig.getInstance()` |
| **Clients** | Any code that needs the object; they call `getInstance()` | `Main`, `LoginService`, `PaymentService` |

> **বাংলায়:** **Singleton** হলো একটি **creational** design pattern (অর্থাৎ object কীভাবে তৈরি হবে সেই বিষয়ক pattern), যা নিশ্চিত করে যে একটি ক্লাসের **শুধু একটি instance** থাকবে, আর পুরো প্রোগ্রাম একটি নির্দিষ্ট জায়গা থেকে সেটা পাবে। এর অংশগুলো: **private constructor** (বাইরে থেকে `new` লেখা বন্ধ করে), **private static field** (একমাত্র object-টা ধরে রাখে), **public static `getInstance()`** (দরকার হলে object বানায় এবং সেটা ফেরত দেয়), আর **client** (যে কোড object-টা ব্যবহার করে, যেমন `LoginService`)।

---

## 4. How it works

### 4.1 The structure

```
                +--------------------------------------------+
                |                 AppConfig                  |
                +--------------------------------------------+
                | - instance : AppConfig        {static}     |  <- the ONE object lives here
                | - maxLoginAttempts : int                   |
                +--------------------------------------------+
                | - AppConfig()                              |  <- private: no "new" from outside
                | + getInstance() : AppConfig   {static}     |  <- the only way in
                | + getMaxLoginAttempts() : int              |
                +--------------------------------------------+
                      ^                 ^                 ^
                      | getInstance()   | getInstance()   | getInstance()
                      |                 |                 |
                 +---------+    +--------------+    +----------------+
                 |  Main   |    | LoginService |    | PaymentService |
                 +---------+    +--------------+    +----------------+

   -  means private        +  means public
```

All three clients receive the **same** `AppConfig` object.

> **বাংলায়:** ডায়াগ্রামে `-` মানে private আর `+` মানে public। `instance` নামের static field-এ একমাত্র object-টা থাকে। Constructor private, তাই বাইরে থেকে `new` করা যায় না; ঢোকার একমাত্র পথ `getInstance()`। `Main`, `LoginService`, `PaymentService` তিনজনই `getInstance()` কল করে এবং তিনজনই **একই** object পায়।

### 4.2 Step 1: make the constructor private

```java
private AppConfig() {
    System.out.println("[AppConfig] Loading settings... (this runs only once)");
}
```

Now `new AppConfig()` written anywhere **outside** this class is a compiler error. Inside the class it's still allowed, which is exactly what we need in Step 3.

> **বাংলায়:** Constructor `private` করে দিলে ক্লাসের **বাইরে** কোথাও `new AppConfig()` লিখলে কম্পাইলার error দেবে। কিন্তু ক্লাসের **ভেতরে** `new` লেখা এখনো চলবে, আর Step 3-এ আমাদের ঠিক এটাই লাগবে।

### 4.3 Step 2: a private static field to hold the one instance

```java
private static AppConfig instance;   // null at the start
```

`static` means the field belongs to the **class**, not to an object, so there is exactly one such field in the whole program. `private` means nobody outside can overwrite it.

> **বাংলায়:** `static` থাকায় field-টা কোনো object-এর না, পুরো **ক্লাসের**; তাই পুরো প্রোগ্রামে এমন field একটাই থাকে। `private` থাকায় বাইরে থেকে কেউ এটা বদলে দিতে বা `null` করে দিতে পারে না। শুরুতে এর মান `null`, অর্থাৎ এখনো কোনো object বানানো হয়নি।

### 4.4 Step 3: a public static `getInstance()` method

```java
public static AppConfig getInstance() {
    if (instance == null) {          // nobody has asked before?
        instance = new AppConfig();  // then create the one object now
    }
    return instance;                 // always return the same object
}
```

The method must be `static`: nobody can create an object to call it on (the constructor is private!), so we call it on the class: `AppConfig.getInstance()`.

> **বাংলায়:** প্রথমবার কল হলে `instance` থাকে `null`, তখন object বানানো হয়। এরপর যতবারই কল করো, `if` আর সত্য হয় না, তাই আগের বানানো object-টাই ফেরত আসে। মেথডটা অবশ্যই `static` হতে হবে, কারণ constructor private হওয়ায় কেউ object বানিয়ে তার ওপর মেথড কল করতে পারবে না; তাই ক্লাসের নাম দিয়েই কল করতে হয়: `AppConfig.getInstance()`।

### 4.5 Step 4: use it from anywhere

```java
AppConfig config = AppConfig.getInstance();
int limit = config.getMaxLoginAttempts();
```

Any class can do this. No parameter passing needed, and everybody gets the same object.

> **বাংলায়:** যেকোনো ক্লাস থেকে এভাবে object-টা নেওয়া যায়। প্যারামিটার হিসেবে পাঠানোর দরকার নেই, আর সবাই একই object পায়।

### 4.6 Eager vs lazy initialization

There are two common ways to write a Singleton. They differ in **when** the object is created.

**Lazy** (used in `AppConfig.java`): the object is created inside `getInstance()`, on the **first call**.

```java
private static AppConfig instance;              // null for now

public static AppConfig getInstance() {
    if (instance == null) {
        instance = new AppConfig();             // created on first use
    }
    return instance;
}
```

**Eager** (used in `AppLogger.java`): the object is created **when Java loads the class**, so `getInstance()` just returns it.

```java
private static final AppLogger INSTANCE = new AppLogger();   // created immediately

public static AppLogger getInstance() {
    return INSTANCE;                                          // no if-check needed
}
```

Java loads a class the first time your code uses it. So in a small program like ours, the eager logger is created just before its first use anyway (you'll see this in the output). The real differences are listed in section 8.

> **বাংলায়:** Singleton লেখার দুটি প্রচলিত উপায় আছে, পার্থক্য হলো object **কখন** তৈরি হয়। **Lazy** (`AppConfig.java`-তে): object তৈরি হয় `getInstance()`-এর ভেতরে, **প্রথমবার** কল করার সময়। **Eager** (`AppLogger.java`-তে): ক্লাস **লোড হওয়ার সময়ই** object তৈরি হয়ে যায়, তাই `getInstance()` শুধু সেটা ফেরত দেয়, কোনো `if` লাগে না। খেয়াল রাখো, Java কোনো ক্লাস প্রথমবার ব্যবহারের সময় সেটা লোড করে। তাই আমাদের মতো ছোট প্রোগ্রামে eager logger-ও আসলে প্রথম ব্যবহারের ঠিক আগেই তৈরি হয় (আউটপুটে দেখবে)। আসল পার্থক্যগুলো section 8-এর টেবিলে আছে।

### 4.7 A brief note on thread safety

A **thread** is a separate path of execution: a server might handle 100 users at the same moment, each on its own thread. Look at the lazy check again:

```java
if (instance == null) {          // Thread A checks: null
                                 // Thread B checks at the same moment: also null!
    instance = new AppConfig();  // both create an object -> TWO instances
}
```

If two threads run that `if` at exactly the same moment, both see `null` and both create an object. There are three common fixes:

1. **Use eager initialization.** The JVM creates the object safely while loading the class.
2. **Add `synchronized`** so only one thread at a time can be inside `getInstance()`:

   ```java
   public static synchronized AppConfig getInstance() { ... }
   ```

   `Practice.java` (Example 4) does this with three real threads.
3. **Use an `enum` with one value** (`enum AppSettings { INSTANCE; }`). The JVM guarantees one instance. You'll meet this in books; you don't need it now.

For single-threaded programs like ours (and your university labs), the plain lazy version is fine.

> **বাংলায়:** **Thread** হলো প্রোগ্রামের ভেতরে আলাদা একটা execution পথ; যেমন একটা সার্ভার একই মুহূর্তে ১০০ জন ইউজারকে আলাদা আলাদা thread-এ সার্ভ করতে পারে। Lazy singleton-এর `if (instance == null)` লাইনটা যদি দুটো thread ঠিক একই মুহূর্তে চালায়, দুজনেই `null` দেখবে এবং দুজনেই object বানাবে, ফলে instance হয়ে যাবে দুটো! সমাধান তিনটা: (১) eager initialization ব্যবহার করো, JVM নিজেই ক্লাস লোডের সময় নিরাপদে object বানায়; (২) `getInstance()`-এ `synchronized` লাগাও, তাহলে একসাথে একটার বেশি thread মেথডে ঢুকতে পারবে না (`Practice.java`-র Example 4 দেখো); (৩) একটি মানওয়ালা `enum` ব্যবহার করো, এটা বইয়ে দেখবে, এখনই লাগবে না। আমাদের মতো single-thread প্রোগ্রামে (আর ইউনিভার্সিটির ল্যাবে) সাধারণ lazy version-ই যথেষ্ট।

---

## 5. The code: `Main.java` and the class files, line by line

Open the files next to this README. Here is what the important lines do.

---

**`AppConfig.java`** (lazy Singleton)

```java
private static AppConfig instance;
```

The box that will hold the one object. It starts as `null`. Being `static`, there is only one such box for the whole program.

> **বাংলায়:** এই বাক্সে একমাত্র object-টা থাকবে। শুরুতে এটা `null`। `static` হওয়ায় পুরো প্রোগ্রামে এমন বাক্স একটাই।

---

```java
private AppConfig() {
    System.out.println("[AppConfig] Loading settings... (this runs only once)");
    this.appName = "SmartBank App";
    this.currency = "BDT";
    this.maxLoginAttempts = 3;
}
```

The **private constructor**. The `println` lets you *see* in the output how many times an object is created: if it prints once, we have one object. In a real app, this is where the slow work (reading a file) would happen.

> **বাংলায়:** এটা **private constructor**। ভেতরের `println` দিয়ে তুমি আউটপুটে নিজের চোখে দেখতে পারবে object কয়বার তৈরি হলো: একবার প্রিন্ট হলে object একটাই। আসল অ্যাপে ফাইল পড়ার মতো ধীর কাজগুলো এখানেই হতো।

---

```java
public static AppConfig getInstance() {
    if (instance == null) {
        instance = new AppConfig();
    }
    return instance;
}
```

**The heart of the pattern.** First call: `instance` is `null`, so the object is created. Every later call skips the `if` and returns the object that already exists.

> **বাংলায়:** **এটাই pattern-এর মূল অংশ।** প্রথম কলে `instance` হলো `null`, তাই object তৈরি হয়। পরের প্রতিটি কলে `if` বাদ পড়ে যায় এবং আগে থেকে থাকা object-টাই ফেরত আসে।

---

**`AppLogger.java`** (eager Singleton)

```java
private static final AppLogger INSTANCE = new AppLogger();
```

The object is created right here, when Java loads the class. `final` means this variable can never be pointed at a different object. Constants are named in `UPPER_SNAKE_CASE`, so it's `INSTANCE`.

> **বাংলায়:** ক্লাস লোড হওয়ার সময় এখানেই object তৈরি হয়ে যায়। `final` থাকায় এই ভেরিয়েবল আর কখনো অন্য object-কে নির্দেশ করতে পারবে না। এটা constant, তাই নাম বড় হাতের অক্ষরে: `INSTANCE`।

---

```java
public void log(String source, String message) {
    entryCount++;
    System.out.println("LOG #" + entryCount + " [" + source + "] " + message);
}
```

An ordinary instance method. Because every part of the app writes through the **same** logger, `entryCount` counts the messages of the **whole** app, not just of one class.

> **বাংলায়:** এটা একটা সাধারণ instance মেথড। অ্যাপের সব অংশ **একই** logger দিয়ে লেখে, তাই `entryCount` শুধু একটা ক্লাসের না, **পুরো** অ্যাপের মেসেজ গোনে।

---

**`LoginService.java`**

```java
AppConfig config = AppConfig.getInstance();   // the SAME config everywhere
AppLogger logger = AppLogger.getInstance();   // the SAME logger everywhere
```

`LoginService` doesn't receive the config as a parameter and doesn't create one. It **asks** for the shared objects. `PaymentService` does exactly the same.

> **বাংলায়:** `LoginService` config-টা প্যারামিটার হিসেবে পায় না, নিজেও বানায় না; সে শুধু শেয়ার করা object-গুলো **চেয়ে নেয়**। `PaymentService`-ও হুবহু একই কাজ করে।

---

**`Main.java`**

```java
AppConfig config1 = AppConfig.getInstance();
AppConfig config2 = AppConfig.getInstance();
System.out.println("config1 == config2 : " + (config1 == config2));
```

For objects, `==` checks whether two variables point to the **same object** in memory. It prints `true`: two variables, **one** object.

> **বাংলায়:** Object-এর ক্ষেত্রে `==` দেখে দুটো ভেরিয়েবল মেমরিতে **একই object**-কে নির্দেশ করছে কি না। এখানে `true` প্রিন্ট হয়: ভেরিয়েবল দুটো, কিন্তু object **একটাই**।

---

```java
config2.setMaxLoginAttempts(5);
System.out.println("Max login attempts : " + config1.getMaxLoginAttempts());
```

We change the setting through `config2` and read it through `config1`, and we get `5`. That proves both names refer to one object. Then `loginService.login("karim", 4)` succeeds, because `LoginService` reads the same object too.

> **বাংলায়:** সেটিং বদলানো হলো `config2` দিয়ে, আর পড়া হলো `config1` দিয়ে, তবু মান এলো `5`। এতে প্রমাণ হয় দুটো নামই একই object-এর। তাই এরপর `loginService.login("karim", 4)` সফল হয়, কারণ `LoginService`-ও সেই একই object পড়ে।

---

```java
System.out.println("Total log entries  : " + logger.getEntryCount());
```

Prints `4`: two log lines came from `LoginService` in STEP 2 (one OK, one locked), one from `PaymentService`, and one more from `LoginService` in STEP 3. All of them went into **one** logger.

> **বাংলায়:** এখানে `4` প্রিন্ট হয়: STEP 2-তে `LoginService` থেকে দুটি (একটি সফল, একটি লক), `PaymentService` থেকে একটি, আর STEP 3-তে `LoginService` থেকে আরও একটি। সবগুলোই গেছে **একটাই** logger-এ।

---

## 6. Expected output

**`java Main.java`**

```
=== STEP 1: Get the configuration twice ===
[AppConfig] Loading settings... (this runs only once)
App name           : SmartBank App
config1 == config2 : true

=== STEP 2: Services share the singletons ===
[AppLogger] Logger created (eager: when the class was loaded)
LOG #1 [LoginService] rahim logged in to SmartBank App
LOG #2 [PaymentService] rahim paid 1500.0 BDT
LOG #3 [LoginService] karim is LOCKED (4 failed attempts, limit 3)

=== STEP 3: Admin changes a setting ===
Max login attempts : 5
LOG #4 [LoginService] karim logged in to SmartBank App

=== STEP 4: One logger for the whole app ===
Total log entries  : 4
```

**Things to notice:**

- `[AppConfig] Loading settings...` appears **once**, even though `getInstance()` is called many times (in `Main`, and inside every `login` and `pay`).
- `[AppLogger] Logger created` appears at the start of STEP 2, the first time any code touches `AppLogger`. That's the moment Java loads the class, and an eager singleton is created during loading.
- The log numbers keep counting `#1, #2, #3, #4` across two different services: one shared logger.

> **বাংলায়:** খেয়াল করো: `getInstance()` অনেকবার কল হলেও (`Main`-এ, আর প্রতিটি `login` ও `pay`-এর ভেতরে) `[AppConfig] Loading settings...` মাত্র **একবার** প্রিন্ট হয়েছে। `[AppLogger] Logger created` এসেছে STEP 2-এর শুরুতে, যখন কোড প্রথমবার `AppLogger` ব্যবহার করল; তখনই Java ক্লাসটা লোড করে, আর eager singleton লোডের সময়ই তৈরি হয়। আর লগ নম্বর দুটো আলাদা service জুড়ে `#1, #2, #3, #4` এভাবে চলতে থেকেছে, কারণ logger একটাই।

**`java Practice.java`**

```
=== Example 1: Order ID Generator ===
Website order    : ORD-1001
Mobile app order : ORD-1002
Website order    : ORD-1003
Same generator?  : true

=== Example 2: Database Connection ===
(App started. No connection yet: lazy means 'wait until needed'.)
[DatabaseConnection] Connecting to university_db... (slow, done once)
Query #1 on university_db: SELECT * FROM students WHERE dept = 'CSE'
Query #2 on university_db: UPDATE results SET cgpa = 3.90 WHERE id = 261010159
Query #3 on university_db: SELECT COUNT(*) FROM courses
Total queries on one connection: 3

=== Example 3: Theme Settings ===
Feed screen -> LIGHT mode, font 14px
(User switched on dark mode and font size 16 in Settings)
Feed screen -> DARK mode, font 16px
Profile screen -> DARK mode, font 16px

=== Example 4: Thread-Safe Visitor Counter ===
[VisitorCounter] Created (only once, even with 3 threads)
Total visits: 3000
```

In Example 1, the mobile app gets `ORD-1002`, not `ORD-1001`, because it shares the website's generator. In Example 4, three threads each record 1000 visits at the same time, and the total is exactly 3000.

> **বাংলায়:** Example 1-এ মোবাইল অ্যাপ `ORD-1001` না পেয়ে `ORD-1002` পেয়েছে, কারণ সে ওয়েবসাইটের সাথে একই generator শেয়ার করছে; তাই নম্বর কখনো রিপিট হয় না। Example 4-এ তিনটা thread একই সময়ে ১০০০টা করে ভিজিট যোগ করেছে, আর মোট ঠিক ৩০০০ এসেছে, কারণ মেথডগুলো `synchronized`।

---

## 7. Common mistakes and how to fix them

These are the **real** messages printed by the Java compiler (or the real output of the program).

| # | Mistake | What you see | Fix |
|---|---|---|---|
| 1 | Trying `new AppConfig()` in another class | `AppConfig() has private access in AppConfig` | This error means the pattern is **working**. Use `AppConfig.getInstance()` |
| 2 | Forgetting `static` on `getInstance()`, then calling `AppConfig.getInstance()` | `non-static method getInstance() cannot be referenced from a static context` | Write `public static AppConfig getInstance()` |
| 3 | Forgetting `static` on the field: `private AppConfig instance;` | `non-static variable instance cannot be referenced from a static context` (once for every use) | Write `private static AppConfig instance;` |
| 4 | Leaving the constructor `public` | No error! `Loading settings...` prints twice and `a == b` prints `false` | Make the constructor `private` |
| 5 | Forgetting the `if (instance == null)` check: `instance = new AppConfig(); return instance;` | No error! A new object on every call: `Loading settings...` twice, `false` | Create the object only inside `if (instance == null)` |
| 6 | Copying the lazy `if` into an eager singleton with a `final` field | `cannot assign a value to static final variable INSTANCE` | Eager needs no `if`: just `return INSTANCE;` |
| 7 | A plain lazy singleton used by many threads at once | Usually nothing; **rarely** two objects get created. The worst kind of bug | Use eager, or make `getInstance()` `synchronized` |
| 8 | Making a class a singleton when you need many objects (`ShoppingCart`, `Student`, `BankAccount`) | No error, but **every user shares one cart** | Use Singleton only for things that are truly "one per app" |

**Tip:** mistakes 4, 5, 7 and 8 compile and run without any error message. The `println` inside the constructor is a great debugging trick: count how many times it prints.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: (১) অন্য ক্লাসে `new AppConfig()` লেখা; এই error আসলে প্রমাণ করে pattern ঠিকমতো কাজ করছে, `getInstance()` ব্যবহার করো। (২) `getInstance()`-এ `static` ভুলে যাওয়া। (৩) `instance` field-এ `static` ভুলে যাওয়া। (৪) Constructor `public` রেখে দেওয়া; তখন কোনো error আসে না, কিন্তু `new` দিয়ে দ্বিতীয় object বানানো যায়। (৫) `if (instance == null)` চেক ভুলে যাওয়া; প্রতিবার নতুন object তৈরি হয়। (৬) Eager singleton-এর `final` field-এ lazy-র মতো আবার মান বসানোর চেষ্টা। (৭) অনেক thread থাকা প্রোগ্রামে সাধারণ lazy singleton; মাঝেমধ্যে দুটো object তৈরি হয়ে যায়, আর এই বাগ ধরা সবচেয়ে কঠিন। (৮) যেখানে অনেক object দরকার (যেমন `ShoppingCart`), সেখানে singleton বানানো; তাহলে সব ইউজার একটাই কার্ট শেয়ার করবে!
>
> ৪, ৫, ৭ আর ৮ নম্বর ভুলে কোনো error message আসে না। তাই constructor-এর ভেতরে একটা `println` রাখা দারুণ debugging কৌশল: কয়বার প্রিন্ট হলো গুনে দেখো।

---

## 8. Comparing similar ideas

### Eager vs Lazy

| | Eager | Lazy |
|---|---|---|
| When is the object created? | When the class is loaded | On the first `getInstance()` call |
| Code | `private static final X INSTANCE = new X();` | `if (instance == null) instance = new X();` |
| Thread-safe? | Yes, automatically | Only if you add `synchronized` |
| Can the field be `final`? | Yes | No (it's assigned later) |
| Best for | Cheap objects that are always used (a logger) | Expensive objects that might not be needed (a database connection) |

> **বাংলায়:** **Eager** singleton ক্লাস লোডের সময় তৈরি হয়, কোড সহজ, আর thread-এর দিক থেকে নিজে থেকেই নিরাপদ; যে object সস্তা এবং সবসময় লাগে (যেমন logger), তার জন্য ভালো। **Lazy** singleton প্রথম `getInstance()` কলের সময় তৈরি হয়; যে object বানাতে খরচ বেশি এবং হয়তো কখনো লাগবেই না (যেমন database connection), তার জন্য ভালো। তবে thread-safe করতে হলে `synchronized` লাগাতে হয়।

### Singleton vs a static (utility) class

A class with only `static` methods, like `Math`, is also "one per program". So why not just make everything `static`?

| | Singleton (`AppConfig.getInstance()`) | Static class (`Math.max(a, b)`) |
|---|---|---|
| Is there an object? | Yes, exactly one | No object at all |
| Can it implement an interface? | Yes | No |
| Can you pass it as a parameter? | Yes, it's a normal object | No |
| Can it be created lazily? | Yes | No |
| Best for | Something with **state** (settings, a counter, a connection) | Pure helper functions with **no state** (`Math.sqrt`, `Arrays.sort`) |

> **বাংলায়:** `Math`-এর মতো শুধু `static` মেথডওয়ালা ক্লাসও একভাবে "পুরো প্রোগ্রামে একটাই"। তাহলে পার্থক্য কী? Singleton-এ সত্যিকারের একটা **object** থাকে, তাই সেটা interface implement করতে পারে, প্যারামিটার হিসেবে পাঠানো যায়, আর lazy ভাবে তৈরি করা যায়। Static ক্লাসে কোনো object-ই নেই। নিয়মটা মনে রাখো: যার **state** আছে (সেটিংস, counter, connection) তার জন্য Singleton; আর যেগুলো শুধু হিসাব করে দেয়, কোনো state রাখে না (`Math.sqrt`), তার জন্য static মেথড।

### Singleton vs a public static variable

```java
public class Globals {
    public static AppConfig config = new AppConfig();   // constructor still public!
}
```

This *looks* similar, but anyone can still call `new AppConfig()`, and anyone can even write `Globals.config = null;`. A Singleton **guarantees** one instance with a private constructor and a private field.

> **বাংলায়:** একটা `public static` ভেরিয়েবলে object রেখে দিলে দেখতে Singleton-এর মতো লাগে, কিন্তু এতে constructor এখনো public, তাই যে কেউ আরেকটা `new AppConfig()` বানাতে পারে, এমনকি `Globals.config = null;` লিখে সব নষ্টও করতে পারে। Singleton private constructor আর private field দিয়ে একটাই instance থাকার **নিশ্চয়তা** দেয়।

---

## 9. When to use it / when NOT to use it

**Use Singleton when:**

- There must be **exactly one** of something for the whole app, and having two would cause bugs: a logger, an app configuration, a connection pool, a cache, an ID/order-number generator.
- Creating the object is **expensive** and it should be done once.

**Do NOT use Singleton when:**

- **It's just to avoid passing parameters.** A singleton is **hidden global state**: any class can read and change it without showing it in its parameters. When a value changes unexpectedly, finding *who* changed it is hard.
- **You need to test the code.** Tests share the same singleton, so one test can leave data behind that breaks the next one. You also can't easily swap a real database connection for a fake one.
- **The data belongs to one user** (shopping cart, logged-in user, a student's record). Each user needs their own object.
- **You might need two later**, for example two databases or two different configs for two branches of a bank.

A common alternative: create **one** normal object in `main` and **pass** it to the classes that need it (through their constructors). You still have one instance, but every class shows clearly what it depends on, and tests can pass in a fake. You'll see this idea again as **dependency injection**.

> **বাংলায়:** **কখন Singleton ব্যবহার করবে:** পুরো অ্যাপে কোনো কিছু **ঠিক একটাই** থাকা দরকার আর দুটো হলে বাগ হবে, যেমন logger, অ্যাপের configuration, connection pool, cache, অর্ডার নম্বর generator; অথবা object বানাতে খরচ বেশি, তাই একবারই বানানো উচিত।
>
> **কখন ব্যবহার করবে না:** (১) শুধু প্যারামিটার পাঠানোর ঝামেলা এড়াতে; কারণ singleton আসলে **লুকানো global state**, যেকোনো ক্লাস চুপচাপ এটা পড়তে ও বদলাতে পারে, তাই হঠাৎ কোনো মান বদলে গেলে কে বদলাল খুঁজে পাওয়া কঠিন। (২) টেস্টিং কঠিন হয়ে যায়: সব টেস্ট একই singleton শেয়ার করে, ফলে এক টেস্টের রেখে যাওয়া ডেটা পরের টেস্ট নষ্ট করতে পারে, আর আসল database-এর বদলে নকল (fake) কিছু বসানোও কঠিন। (৩) ডেটা যদি একজন ইউজারের হয় (শপিং কার্ট, লগইন করা ইউজার), তাহলে প্রত্যেকের আলাদা object লাগবে। (৪) ভবিষ্যতে দুটো লাগতে পারে, যেমন দুটো database।
>
> বিকল্প উপায়: `main`-এ একটা সাধারণ object বানিয়ে যেসব ক্লাসের দরকার তাদের constructor-এর মাধ্যমে **পাঠিয়ে দাও**। তাহলেও instance একটাই থাকে, কিন্তু প্রতিটি ক্লাস স্পষ্টভাবে দেখায় সে কীসের ওপর নির্ভর করে, আর টেস্টে নকল object পাঠানো যায়। এই আইডিয়াকে বলে **dependency injection**, পরে আবার দেখবে।

---

## 10. How to run

**In the terminal.** The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/06-Design-Patterns/01-Singleton"

java Main.java        # runs the main example
java Practice.java    # runs the practice examples
```

`Main.java` uses classes from other files (`AppConfig.java`, `AppLogger.java`, …). Since Java 22, `java Main.java` finds and compiles those files automatically, as long as they're in the same folder.

The classic two-step way also works, but it leaves `.class` files in the folder (you can delete them afterwards):

```bash
javac *.java          # compile every .java file in this folder
java Main             # run
```

**In VS Code:** open `Main.java` (or `Practice.java`) and click the small **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। `Main.java` অন্য ফাইলের ক্লাস (`AppConfig.java`, `AppLogger.java` …) ব্যবহার করে; Java 22 থেকে `java Main.java` একই ফোল্ডারের সেই ফাইলগুলো নিজে খুঁজে কম্পাইল করে নেয়। পুরোনো দুই ধাপের নিয়মও (`javac *.java` তারপর `java Main`) কাজ করে, তবে এতে ফোল্ডারে `.class` ফাইল তৈরি হয়, পরে মুছে ফেলতে পারো। VS Code-এ `main` মেথডের ওপরে **Run** ক্লিক করলেও চলবে।

---

## 11. Quick revision notes

- **Singleton** = a class with **only one instance** and **one global access point** to it.
- Three ingredients: a **private constructor**, a **private static field**, a **public static `getInstance()`**.
- The private constructor is what makes it work: no `new` from outside.
- **Lazy:** create inside `getInstance()` on first call (`if (instance == null)`).
- **Eager:** `private static final X INSTANCE = new X();` created when the class loads.
- Eager is automatically thread-safe; lazy needs `synchronized` if many threads use it.
- Check it with `==`: `AppConfig.getInstance() == AppConfig.getInstance()` is `true`.
- Good for: logger, configuration, connection pool, cache, ID generator.
- Bad for: per-user data, avoiding parameters, code that must be easy to test.
- A singleton is **hidden global state**: use it rarely and on purpose.

> **বাংলায়:** **Singleton** মানে একটি ক্লাসের **একটাই instance** আর সেটা পাওয়ার **একটাই পথ**। তিনটি উপাদান: private constructor, private static field, আর public static `getInstance()`। Private constructor-ই আসল চাবি, কারণ এটা বাইরে থেকে `new` বন্ধ করে। Lazy প্রথম কলে তৈরি হয়, eager ক্লাস লোডের সময়। Eager নিজে থেকেই thread-safe, lazy-তে দরকার হলে `synchronized` লাগে। `==` দিয়ে যাচাই করো, `true` আসবে। Logger, configuration, connection pool, cache, ID generator-এর জন্য ভালো; কিন্তু ইউজারভিত্তিক ডেটা বা টেস্ট করতে হবে এমন কোডের জন্য না। মনে রেখো, singleton হলো লুকানো global state, তাই কম এবং ভেবেচিন্তে ব্যবহার করো।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with section 6.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Check your work against **`Solutions.md`** only after you've tried, then tell me when you're done and I'll review your code.
4. Next topic: **02-Factory**, a pattern for creating objects without writing `new` and `if/else` everywhere.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট section 6-এর সাথে মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। নিজে চেষ্টা করার পরেই কেবল **`Solutions.md`** দেখো, তারপর আমাকে জানাও, আমি তোমার কোড রিভিউ করব। পরের টপিক **02-Factory**: সব জায়গায় `new` আর `if/else` না লিখে object তৈরি করার pattern।
