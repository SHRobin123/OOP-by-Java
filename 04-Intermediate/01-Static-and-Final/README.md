# 01 · Static and Final

**Roadmap:** 03-Four-Pillars/04-Abstraction → 04-Intermediate → **01-Static-and-Final** → 02-Interfaces → 03-Strings → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: a bank that counts its accounts |
| `BankAccount.java` | The class used by `Main.java` |
| `Practice.java` | Five more examples: students, grades, checkout, posts, payments |
| `Student.java`, `GradeUtils.java`, `ShopSettings.java`, `Post.java`, `Payment.java`, `CardPayment.java` | The classes used by `Practice.java` |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need `static` and `final`?

Up to now, every field you wrote belonged to **one object**: each `BankAccount` had its own balance, each `Student` its own name. That is usually what we want, but not always.

**Problem 1: some information belongs to the whole class.** A bank wants to know how many accounts it has opened *in total*. If every account object kept its own `totalAccounts` field, each one would only count itself. We need **one** value that all objects share. The same goes for methods: checking whether an amount is valid, or turning marks into a grade, doesn't need any particular object. Creating an object just to call such a method is pointless. Java's own `Math.sqrt(25)` works without `new Math()`. The keyword **`static`** solves this.

**Problem 2: some things must never change.** The minimum balance rule, an account number once it's given, the VAT rate: if any line of code could accidentally change them, the bug would be very hard to find. The keyword **`final`** asks the compiler to guarantee "this is set once and never changed". `final` can also stop a method from being overridden, or a class from being extended, when changing them would break important rules.

> **বাংলায়:** এতদিন তুমি যত field লিখেছ, সবই ছিল **একটি object-এর নিজস্ব**: প্রতিটি `BankAccount`-এর নিজের balance, প্রতিটি `Student`-এর নিজের নাম। বেশিরভাগ সময় এটাই দরকার, কিন্তু সবসময় নয়।
>
> **প্রথম সমস্যা: কিছু তথ্য পুরো class-এর।** ব্যাংক জানতে চায় এ পর্যন্ত *মোট* কয়টা অ্যাকাউন্ট খোলা হয়েছে। প্রতিটি object যদি নিজের আলাদা `totalAccounts` রাখে, তাহলে প্রত্যেকে শুধু নিজেকেই গুনবে। আমাদের দরকার এমন **একটি** মান, যা সব object মিলে ভাগ করে নেয়। method-এর ক্ষেত্রেও একই কথা: কোনো amount বৈধ কি না যাচাই করা বা নম্বর থেকে গ্রেড বের করার জন্য কোনো নির্দিষ্ট object লাগে না। শুধু একটা method ডাকার জন্য object বানানো অর্থহীন। জাভার নিজের `Math.sqrt(25)` চলে `new Math()` ছাড়াই। এই সমস্যার সমাধান **`static`**।
>
> **দ্বিতীয় সমস্যা: কিছু জিনিস কখনো বদলানো যাবে না।** minimum balance-এর নিয়ম, একবার দেওয়া অ্যাকাউন্ট নম্বর, VAT-এর হার: কোডের কোনো লাইন ভুল করে এগুলো বদলে দিলে সেই bug খুঁজে পাওয়া খুব কঠিন। **`final`** দিয়ে আমরা কম্পাইলারকে বলি, "এটা একবারই সেট হবে, আর কখনো বদলাবে না"। গুরুত্বপূর্ণ নিয়ম ভেঙে যাওয়ার ভয় থাকলে `final` দিয়ে কোনো method-কে override করা বা কোনো class-কে extend করাও বন্ধ করা যায়।

---

## 2. A real-world example: a bank branch

Walk into a bank branch. Some things are **per customer**, some are **for the whole bank**, and some are **fixed forever**:

| Information | Belongs to | Does it change? | In Java |
|---|---|---|---|
| Account holder's name | each account | Never (in our bank) | `private final String holderName` |
| Account number | each account | Never, once opened | `private final int accountNumber` |
| Balance | each account | Every transaction | `private double balance` |
| Total accounts opened | the whole bank | With every new account | `private static int totalAccounts` |
| Yearly interest rate | the whole bank | Sometimes, for everyone at once | `private static double interestRate` |
| Bank name, minimum balance | the whole bank | Never | `public static final …` |

Think of the **notice board** on the bank's wall: there is only one board, and every customer reads the same notice. That's `static`. Each customer's **passbook** is their own. That's an instance field. Anything **carved in stone** (the bank's name above the door, your account number) is `final`.

> **বাংলায়:** একটি ব্যাংকের শাখায় ঢুকলে দেখবে, কিছু তথ্য **প্রতিটি গ্রাহকের আলাদা**, কিছু **পুরো ব্যাংকের জন্য একটাই**, আর কিছু **চিরদিনের জন্য স্থির**। নাম, অ্যাকাউন্ট নম্বর আর ব্যালেন্স প্রতিটি অ্যাকাউন্টের নিজস্ব; মোট অ্যাকাউন্টের সংখ্যা আর সুদের হার পুরো ব্যাংকের; আর ব্যাংকের নাম ও minimum balance কখনো বদলায় না।
>
> ব্যাংকের দেয়ালের **নোটিশ বোর্ডের** কথা ভাবো: বোর্ড একটাই, আর সব গ্রাহক একই নোটিশ পড়ে। এটাই `static`। প্রত্যেক গ্রাহকের **পাসবই** তার নিজের, এটা instance field। আর যা **পাথরে খোদাই করা** (দরজার ওপরে ব্যাংকের নাম, তোমার অ্যাকাউন্ট নম্বর), সেটাই `final`।

---

## 3. What are `static` and `final`?

**`static`** means *"belongs to the class itself, not to any object"*. A static field exists **exactly once**, no matter how many objects you create (even zero). A static method is called on the **class name**, without any object.

**`final`** means *"cannot be changed"*. What exactly can't change depends on where you write it:

| Where you write `final` | Meaning |
|---|---|
| On a **variable** (local or field) | It can be given a value only **once** |
| On a **method** | Child classes **cannot override** it |
| On a **class** | **No class can extend** it |

**`static final`** together means *"one shared value that never changes"*: a **constant**.

```java
public static final double MIN_BALANCE = 500.0;
```

> **বাংলায়:** **`static`** মানে "এটা class-এর নিজের, কোনো object-এর নয়"। যতগুলো object-ই বানাও (এমনকি একটাও না বানালেও), একটি static field থাকে **ঠিক একটাই**। static method ডাকা হয় **class-এর নাম** দিয়ে, কোনো object লাগে না।
>
> **`final`** মানে "বদলানো যাবে না"। কোথায় লিখছ তার ওপর অর্থ নির্ভর করে: **variable**-এ লিখলে মান দেওয়া যাবে মাত্র **একবার**; **method**-এ লিখলে child class সেটা **override করতে পারবে না**; আর **class**-এ লিখলে কোনো class সেটাকে **extend করতে পারবে না**। দুটো একসাথে, অর্থাৎ **`static final`** মানে "সবার জন্য একটাই মান, যা কখনো বদলায় না", মানে একটি **constant**।

---

## 4. How `static` and `final` work

### 4.1 Instance variables vs static variables

```java
public class BankAccount {
    private double balance;              // instance: EVERY object has its own
    private static int totalAccounts;    // static: ONE copy for the whole class

    public BankAccount(double balance) {
        this.balance = balance;
        totalAccounts++;                 // every new account adds 1 to the SAME counter
    }
}
```

After creating three accounts, memory looks like this:

```
              BankAccount class (loaded once)
              ┌──────────────────────┐
              │  totalAccounts = 3   │   ← ONE shared box
              └──────────────────────┘

   rahim                 robin                 tanvir
 ┌──────────────────┐  ┌──────────────────┐  ┌──────────────────┐
 │ balance = 5000.0 │  │ balance = 12000.0│  │ balance = 800.0  │   ← one box PER object
 └──────────────────┘  └──────────────────┘  └──────────────────┘
```

All three constructors increased the **same** `totalAccounts`, so it holds `3`. Each object's `balance` is separate.

> **বাংলায়:** `balance` হলো instance variable, তাই প্রতিটি object-এর নিজের আলাদা একটি `balance` বাক্স থাকে। কিন্তু `totalAccounts` static, তাই পুরো class-এর জন্য বাক্স মাত্র **একটি**। তিনটি অ্যাকাউন্ট বানানোর সময় তিনটি constructor-ই সেই **একই** বাক্সে 1 করে যোগ করেছে, তাই এখন এর মান `3`। অথচ প্রত্যেকের `balance` আলাদা থেকে গেছে।

### 4.2 Using static members: through the class name

```java
int total = BankAccount.getTotalAccounts();   // ✓ clear: "ask the class"
int same  = rahim.getTotalAccounts();         // compiles, but misleading
```

The second line works, but it *looks* as if the answer were about Rahim's account only. Professionals always use the class name. If you compile with `javac -Xlint:static`, Java even warns you: `static method should be qualified by type name, BankAccount, instead of by an expression`.

> **বাংলায়:** static member ব্যবহার করবে **class-এর নাম** দিয়ে: `BankAccount.getTotalAccounts()`। object দিয়ে (`rahim.getTotalAccounts()`) লিখলেও কম্পাইল হয়, কিন্তু দেখে মনে হয় উত্তরটা শুধু রহিমের অ্যাকাউন্ট নিয়ে, যা বিভ্রান্তিকর। তাই পেশাদাররা সবসময় class-এর নাম ব্যবহার করে। `javac -Xlint:static` দিয়ে কম্পাইল করলে জাভা নিজেই এ নিয়ে warning দেয়।

### 4.3 Static methods, and why they can't use instance fields

A static method is perfect for **utility** work: it needs only its parameters, not an object.

```java
Math.max(3, 7);                     // 7: Java's own static method
Math.sqrt(16);                      // 4.0
BankAccount.isValidAmount(250.0);   // true: our own static method
```

But a static method is called on the **class**, not on an object, so inside it there is **no `this`**. If it tried to read `balance`, Java would ask: *whose* balance? Rahim's? Robin's? Maybe no account exists yet!

```java
public static void printBalance() {
    System.out.println(balance);   // ✗ error: non-static variable balance cannot be referenced from a static context
}
```

| Inside a … | can use static fields / methods? | can use instance fields / methods? |
|---|---|---|
| static method | ✓ directly | ✗ only through an object, e.g. `account.getBalance()` |
| instance method | ✓ directly | ✓ directly |

> **বাংলায়:** যে কাজে শুধু parameter লাগে, কোনো object লাগে না, সেই **utility** কাজের জন্য static method একদম উপযুক্ত, যেমন `Math.max(3, 7)` বা আমাদের `BankAccount.isValidAmount(250.0)`।
>
> কিন্তু static method ডাকা হয় **class**-এর ওপর, কোনো object-এর ওপর নয়। তাই এর ভেতরে **`this` বলে কিছু নেই**। এটা `balance` পড়তে চাইলে জাভা জিজ্ঞেস করবে: *কার* balance? রহিমের, নাকি রবিনের? হয়তো এখনো কোনো অ্যাকাউন্টই তৈরি হয়নি! এজন্য static method সরাসরি instance field বা instance method ব্যবহার করতে পারে না; করতে হলে একটি object লাগবে। উল্টো দিকে instance method কিন্তু static আর instance দুটোই ব্যবহার করতে পারে।

### 4.4 Why `main` is static

When you run a program, **no object exists yet**. The JVM has to start somewhere, so it calls `main` on the class itself: that's why `main` must be `static`. Back in 01-Variables we said you'd learn what `public`, `static` and `void` mean later: this is the `static` part.

It also explains a common error: from `main` you can't call an instance method directly. Either create an object first, or make the helper method `static` (as you did in the Methods topic).

```java
public class Main {
    public void greet() { System.out.println("Hi"); }

    public static void main(String[] args) {
        greet();              // ✗ error: non-static method greet() cannot be referenced from a static context
        new Main().greet();   // ✓ create an object, then call the method on it
    }
}
```

> **বাংলায়:** প্রোগ্রাম রান করার মুহূর্তে **কোনো object থাকে না**। JVM-কে কোথাও থেকে শুরু করতে হয়, তাই সে class-এর ওপরেই `main` ডাকে। এজন্যই `main` অবশ্যই `static`। 01-Variables টপিকে বলেছিলাম `static`-এর অর্থ পরে শিখবে; এই সেই জায়গা।
>
> এ থেকেই একটা পরিচিত error-এর ব্যাখ্যা পাওয়া যায়: `main` থেকে সরাসরি কোনো instance method ডাকা যায় না। হয় আগে একটি object বানাও (`new Main().greet()`), নয়তো helper method-টিকে `static` করো (যেমনটা তুমি Methods টপিকে করেছিলে)।

### 4.5 Static blocks: run once, when the class is first used

```java
static {
    interestRate = 0.04;
    System.out.println("[static block] BankAccount class loaded.");
}
```

A **static block** runs **exactly once**: the first time the class is actually used (for example, when you create the first object or call a static method). It runs **before** any constructor. Use it when preparing static data takes more than one simple line: filling an array, setting several values, (later) reading settings from a file.

```
first use of BankAccount ──► static block (ONCE) ──► constructor (EVERY "new")
```

> **বাংলায়:** **static block** চলে **ঠিক একবার**: যখন class-টি প্রথমবার সত্যিকারভাবে ব্যবহার হয় (যেমন প্রথম object বানালে বা কোনো static method ডাকলে)। এটা যেকোনো constructor-এর **আগে** চলে। static data প্রস্তুত করতে যদি এক লাইনের বেশি লাগে (array ভরা, কয়েকটা মান সেট করা, পরে ফাইল থেকে settings পড়া), তখন static block ব্যবহার করো। মনে রাখো: static block একবার, constructor প্রতিটি `new`-এ একবার করে।

### 4.6 `final` variables: assigned once

A `final` **local variable** can't be changed after it gets a value:

```java
final double VAT_RATE = 0.15;
VAT_RATE = 0.10;   // ✗ error: cannot assign a value to final variable VAT_RATE
```

A `final` **field** must get its value **exactly once**: either where it's declared, or in **every** constructor. That's perfect for values that are fixed when an object is created, like an account number:

```java
private final int accountNumber;   // no value yet (a "blank final")

public BankAccount(String holderName, double openingDeposit) {
    this.accountNumber = nextAccountNumber;   // ✓ assigned once, in the constructor
}
```

A final field has a getter but **no setter**, because nothing may change it later.

> **বাংলায়:** `final` **local variable**-এ একবার মান দেওয়ার পর আর বদলানো যায় না। `final` **field**-এ মান দিতে হয় **ঠিক একবার**: হয় declare করার জায়গায়, নয়তো **প্রতিটি** constructor-এ। যে মান object তৈরির সময় ঠিক হয়ে যায় আর পরে কখনো বদলায় না (যেমন অ্যাকাউন্ট নম্বর), তার জন্য এটা আদর্শ। final field-এর getter থাকে, কিন্তু **setter থাকে না**, কারণ পরে কেউ এটা বদলাতে পারবে না।

### 4.7 `static final` constants

```java
public static final String BANK_NAME = "Shapla Bank";
public static final double MIN_BALANCE = 500.0;
```

- `static`: there is no reason for every account to carry its own copy of `500.0`; one copy is enough.
- `final`: nobody may change the rule.
- Named in **UPPER_SNAKE_CASE**, so everyone can see at a glance that it's a constant.
- Usually `public`: that's safe, because nobody can change it. (This is the one kind of field that doesn't need a getter.)

Java has many of these: `Math.PI`, `Integer.MAX_VALUE`. Trying to change one gives:

```java
BankAccount.MIN_BALANCE = 100.0;   // ✗ error: cannot assign a value to static final variable MIN_BALANCE
```

> **বাংলায়:** `static final` হলো constant। `static` কারণ প্রতিটি অ্যাকাউন্টের নিজের আলাদা `500.0` রাখার কোনো দরকার নেই, একটাই যথেষ্ট; `final` কারণ নিয়মটা কেউ বদলাতে পারবে না। এর নাম লেখা হয় **UPPER_SNAKE_CASE**-এ, যাতে দেখেই বোঝা যায় এটা constant। constant সাধারণত `public` হয়, আর তাতে কোনো ঝুঁকি নেই, কারণ কেউ এটা বদলাতে পারবে না। (encapsulation-এর নিয়মে এটাই একমাত্র field, যার getter লাগে না।) জাভাতেই এমন অনেক constant আছে, যেমন `Math.PI`, `Integer.MAX_VALUE`।

### 4.8 `final` on an object variable: the variable is locked, not the object

```java
final Post pinnedPost = new Post("Admin", "Welcome to CampusConnect!");
pinnedPost.like();      // ✓ the OBJECT can still change
pinnedPost = post2;     // ✗ error: cannot assign a value to final variable pinnedPost
```

An object variable holds a **reference** (an arrow pointing to the object). `final` locks the **arrow**: it must always point to the same object. But the object itself can still change through its methods.

```
pinnedPost ══(final arrow, can't move)══► [ Post: likes = 3 ]  ← contents CAN change
```

> **বাংলায়:** object variable-এর ভেতরে আসলে থাকে একটি **reference**, মানে object-এর দিকে নির্দেশ করা একটি তীর। `final` এই **তীরটাকে** আটকে দেয়: এটা সবসময় একই object-কে নির্দেশ করবে, অন্য object-এ সরানো যাবে না। কিন্তু object-টির ভেতরের মান (যেমন likes) তার method দিয়ে ঠিকই বদলানো যায়। এটা পরীক্ষায় খুব জনপ্রিয় একটি ফাঁদ।

### 4.9 `final` methods: cannot be overridden

```java
public class Payment {
    public final double calculateServiceFee() {      // the fee rule is fixed
        return amount * FEE_RATE;
    }
}

public class CardPayment extends Payment {
    @Override
    public double calculateServiceFee() {            // ✗ compile error
        return 0.0;
    }
}
```

```
error: calculateServiceFee() in CardPayment cannot override calculateServiceFee() in Payment
  overridden method is final
```

A final method is still **inherited** and can be **called** on a `CardPayment`; it just can't be replaced. Use it for rules that must be the same for every child class: fees, security checks, how a statement is printed.

> **বাংলায়:** `final` method child class-এ **override করা যায় না**। তবে এটা ঠিকই **inherit** হয় এবং child class-এর object দিয়ে **ডাকা** যায়; শুধু বদলে ফেলা যায় না। যে নিয়ম সব child class-এর জন্য একই থাকতে হবে (যেমন ফি হিসাব, নিরাপত্তা যাচাই, স্টেটমেন্টের ফরম্যাট), সেখানে final method ব্যবহার করো।

### 4.10 `final` classes: cannot be extended

```java
public final class GradeUtils { … }

public class MyGrades extends GradeUtils { }   // ✗ error: cannot inherit from final GradeUtils
```

Java's own `String`, `Math` and `Integer` are final classes. Nobody can create a "fake" `String` subclass that behaves differently, which keeps every Java program safe and predictable.

> **বাংলায়:** `final` class-কে কেউ **extend করতে পারে না**। জাভার নিজের `String`, `Math`, `Integer` সবই final class। ফলে কেউ `String`-এর একটা "নকল" subclass বানিয়ে এর আচরণ বদলে দিতে পারে না, আর সব জাভা প্রোগ্রাম নিরাপদ ও অনুমেয় থাকে।

### 4.11 Putting it together: a utility class

A **utility class** is a class that only holds static methods and constants, like `Math`. The professional recipe:

```java
public final class GradeUtils {                    // final: nobody extends it
    public static final double PASS_MARK = 40.0;   // constant

    private GradeUtils() { }                       // private: nobody creates objects of it

    public static boolean isPass(double marks) {   // static: call it on the class
        return marks >= PASS_MARK;
    }
}
```

```java
GradeUtils.isPass(72.5);   // true
new GradeUtils();          // ✗ error: GradeUtils() has private access in GradeUtils
```

> **বাংলায়:** যে class-এ শুধু static method আর constant থাকে, তাকে **utility class** বলে, যেমন `Math`। পেশাদার নিয়ম হলো: class-টি `final` করো (কেউ extend করতে পারবে না), constructor `private` করো (কেউ object বানাতে পারবে না), আর method-গুলো `static` করো (class-এর নাম দিয়ে ডাকা যাবে)। তখন `GradeUtils.isPass(72.5)` চলবে, কিন্তু `new GradeUtils()` লিখলে error।

---

## 5. The code: `Main.java` and `BankAccount.java`, line by line

Open `BankAccount.java` and `Main.java` next to this file. Here is what each important line does.

---

```java
public static final String BANK_NAME = "Shapla Bank";
public static final double MIN_BALANCE = 500.0;
```

Two **constants**. They are shared by every account (`static`), can never change (`final`), and are `public` because reading them is harmless.

> **বাংলায়:** দুটি **constant**। সব অ্যাকাউন্ট এগুলো ভাগ করে নেয় (`static`), কখনো বদলানো যায় না (`final`), আর পড়লে কোনো ক্ষতি নেই বলে এগুলো `public`।

---

```java
private static int totalAccounts;
private static int nextAccountNumber;
private static double interestRate;
```

Three **static variables**: one copy each, shared by all accounts. They are `private` (encapsulation still applies!), so other classes use static getters and setters to reach them.

> **বাংলায়:** তিনটি **static variable**: প্রতিটির মাত্র একটি কপি, সব অ্যাকাউন্ট মিলে ব্যবহার করে। এগুলো `private` (encapsulation-এর নিয়ম এখানেও খাটে!), তাই অন্য class এগুলোতে পৌঁছায় static getter আর setter দিয়ে।

---

```java
static {
    totalAccounts = 0;
    nextAccountNumber = 1001;
    interestRate = 0.04;
    System.out.println("[static block] BankAccount class loaded. Interest rate: "
            + (interestRate * 100) + "%");
}
```

The **static block**. It runs once, the first time `Main` uses `BankAccount`, and prepares the shared data. The `println` is only there so you can *see* when it runs.

> **বাংলায়:** এটা **static block**। `Main` যখন প্রথমবার `BankAccount` ব্যবহার করে, তখন এটা একবার চলে এবং shared data প্রস্তুত করে। ভেতরের `println` রাখা হয়েছে শুধু যাতে তুমি *দেখতে* পাও এটা কখন চলছে।

---

```java
private final int accountNumber;
private final String holderName;
private double balance;
```

**Instance variables**: every account has its own. `accountNumber` and `holderName` are `final` because they never change after the account is opened. `balance` is not final, because deposits and withdrawals change it.

> **বাংলায়:** এগুলো **instance variable**, প্রতিটি অ্যাকাউন্টের নিজের। অ্যাকাউন্ট খোলার পর নম্বর আর মালিকের নাম আর বদলায় না, তাই এ দুটি `final`। কিন্তু টাকা জমা ও তোলার সাথে `balance` বদলায়, তাই এটা final নয়।

---

```java
this.accountNumber = nextAccountNumber;   // give this account the next free number
nextAccountNumber++;                      // shared: the next account gets a new number
this.holderName = holderName;
this.balance = openingDeposit;
totalAccounts++;                          // shared counter goes up by one
```

**The heart of this lesson.** The constructor reads the shared `nextAccountNumber` (1001 for the first account) and stores it in this object's final `accountNumber`. Then it increases the shared counter, so the next account gets 1002. Because `nextAccountNumber` and `totalAccounts` are static, every constructor call sees the value left by the previous one.

> **বাংলায়:** **এটাই এই টপিকের মূল অংশ।** constructor shared `nextAccountNumber` পড়ে (প্রথম অ্যাকাউন্টের জন্য 1001) এবং সেটা এই object-এর final `accountNumber`-এ রাখে। তারপর shared কাউন্টার বাড়িয়ে দেয়, যাতে পরের অ্যাকাউন্ট পায় 1002। `nextAccountNumber` আর `totalAccounts` static বলেই প্রতিটি constructor আগের constructor-এর রেখে যাওয়া মান দেখতে পায়।

---

```java
public double calculateYearlyInterest() {
    return balance * interestRate;
}
```

An **instance** method using an instance field (`balance`) *and* a static field (`interestRate`). Instance methods can use both.

> **বাংলায়:** এই **instance** method একই সাথে instance field (`balance`) আর static field (`interestRate`) ব্যবহার করছে। instance method দুটোই ব্যবহার করতে পারে।

---

```java
public final void printStatement() {
```

A **final method**: if someone later writes `class SavingsAccount extends BankAccount`, they can't override it, so every statement keeps the bank's official format.

> **বাংলায়:** এটা **final method**। পরে কেউ `class SavingsAccount extends BankAccount` লিখলেও এটা override করতে পারবে না, ফলে প্রতিটি স্টেটমেন্ট ব্যাংকের অফিসিয়াল ফরম্যাটেই থাকবে।

---

```java
public static void setInterestRate(double newRate) {
    interestRate = newRate;
}
```

A **static method** changing a **static field**. One call changes the rate for every account at once. Writing `balance` inside this method would be a compile error, because a static method has no particular account to read it from.

> **বাংলায়:** একটি **static method** একটি **static field** বদলাচ্ছে। একবার ডাকলেই সব অ্যাকাউন্টের সুদের হার একসাথে বদলে যায়। এই method-এর ভেতরে `balance` লিখলে compile error হতো, কারণ static method-এর কাছে কোনো নির্দিষ্ট অ্যাকাউন্ট নেই।

---

```java
public static boolean isValidAmount(double amount) {
    return amount > 0;
}
```

A small **utility method**: it needs only its parameter. `deposit()` and `withdraw()` call it, and `Main` calls it as `BankAccount.isValidAmount(250.0)` without any object.

> **বাংলায়:** একটি ছোট **utility method**, যার শুধু parameter-টুকু লাগে। `deposit()` আর `withdraw()` এটা ব্যবহার করে, আবার `Main` কোনো object ছাড়াই `BankAccount.isValidAmount(250.0)` লিখে ডাকে।

---

```java
System.out.println("=== Program started ===");
System.out.println("Accounts opened so far: " + BankAccount.getTotalAccounts());
```

In `Main`: we call a static method **before any object exists**. This is the first use of `BankAccount`, so Java loads the class and runs its static block first. Only then does `getTotalAccounts()` return `0`.

> **বাংলায়:** `Main`-এ **কোনো object তৈরির আগেই** আমরা একটি static method ডাকছি। এটাই `BankAccount`-এর প্রথম ব্যবহার, তাই জাভা আগে class-টি লোড করে এর static block চালায়। তারপর `getTotalAccounts()` ফেরত দেয় `0`।

---

```java
BankAccount rahim = new BankAccount("Rahim Uddin", 5000.0);
BankAccount robin = new BankAccount("Sabbir Hossain Robin", 12000.0);
BankAccount tanvir = new BankAccount("Tanvir Ahmed", 800.0);
```

Three objects. The static block does **not** run again. Each constructor call takes the next account number and adds 1 to the shared counter.

> **বাংলায়:** তিনটি object। static block **আর চলে না**। প্রতিটি constructor পরের অ্যাকাউন্ট নম্বরটি নেয় এবং shared কাউন্টারে 1 যোগ করে।

---

```java
tanvir.withdraw(500.0);      // 800 - 500 = 300, below 500: refused
```

`withdraw()` compares against the constant `MIN_BALANCE`. Because it's `final`, no code anywhere can "lower the rule" to let this withdrawal through.

> **বাংলায়:** `withdraw()` constant `MIN_BALANCE`-এর সাথে তুলনা করে। এটা `final` বলে কোডের কোথাও থেকে কেউ নিয়ম "নামিয়ে" দিয়ে এই উত্তোলন চালিয়ে দিতে পারবে না।

---

```java
BankAccount.setInterestRate(0.05);   // one line changes the rate for all accounts
```

One call on the **class name**, and all three accounts now earn 5%. If `interestRate` were an instance field, we'd have to update every account one by one (and could easily forget one).

> **বাংলায়:** **class-এর নাম** দিয়ে মাত্র একটি call, আর তিনটি অ্যাকাউন্টই এখন 5% সুদ পাবে। `interestRate` যদি instance field হতো, তাহলে প্রতিটি অ্যাকাউন্ট আলাদা করে আপডেট করতে হতো (আর একটা ভুলে যাওয়ার সম্ভাবনাও থাকত)।

---

```java
// BankAccount.MIN_BALANCE = 100.0;   // error: cannot assign a value to static final variable MIN_BALANCE
// rahim.accountNumber = 9999;        // error: accountNumber has private access (and it is final too)
```

These lines are commented out because they would **not compile**. Remove the `//` on one of them to see the real error for yourself, then put it back.

> **বাংলায়:** এই লাইনগুলো কমেন্ট করে রাখা হয়েছে, কারণ এগুলো **কম্পাইল হবে না**। যেকোনো একটির সামনের `//` মুছে নিজে error-টা দেখো, তারপর আবার ফিরিয়ে দাও।

---

## 6. Expected output

### `java Main.java`

```
=== Program started ===
[static block] BankAccount class loaded. Interest rate: 4.0%
Accounts opened so far: 0

=== Accounts opened ===
[Shapla Bank] Account 1001 | Rahim Uddin | Balance: 5000.0
[Shapla Bank] Account 1002 | Sabbir Hossain Robin | Balance: 12000.0
[Shapla Bank] Account 1003 | Tanvir Ahmed | Balance: 800.0
Total accounts: 3

=== Transactions (minimum balance: 500.0) ===
Rahim Uddin deposited 1500.0. New balance: 6500.0
Sabbir Hossain Robin withdrew 2000.0. New balance: 10000.0
Withdrawal of 500.0 refused for Tanvir Ahmed: balance cannot go below 500.0.
Deposit refused: -200.0 is not a valid amount.

=== Static utility method ===
Is 250.0 a valid amount? true
Is 0.0 a valid amount?   false

=== Yearly interest at 4.0% ===
Rahim Uddin  : 260.0
Sabbir Hossain Robin : 400.0
Tanvir Ahmed : 32.0

=== Yearly interest at 5.0% ===
Rahim Uddin  : 325.0
Sabbir Hossain Robin : 500.0
Tanvir Ahmed : 40.0

=== Summary ===
Bank            : Shapla Bank
Accounts opened : 3
Rahim's account number is still 1001
```

**Why does the `[static block]` line appear *between* the first two lines?** The first `println` doesn't touch `BankAccount`. The second one calls `BankAccount.getTotalAccounts()`, which is the class's first use. Java loads the class, runs the static block (which prints its line), and only then finishes building the text `"Accounts opened so far: 0"`.

**Why 1001, 1002, 1003?** All three constructors share one `nextAccountNumber`, so each takes the next value.

**Why did all three interest values change after one line?** `setInterestRate(0.05)` changed the single, shared `interestRate`.

> **বাংলায়:** **`[static block]` লাইনটা প্রথম দুই লাইনের *মাঝখানে* কেন?** প্রথম `println` `BankAccount`-কে ছোঁয় না। দ্বিতীয়টি `BankAccount.getTotalAccounts()` ডাকে, আর এটাই class-টির প্রথম ব্যবহার। জাভা তখন class লোড করে, static block চালায় (যেটা নিজের লাইন প্রিন্ট করে), তারপর `"Accounts opened so far: 0"` লেখাটি তৈরি করে প্রিন্ট করে।
>
> **নম্বরগুলো 1001, 1002, 1003 কেন?** তিনটি constructor একই `nextAccountNumber` ভাগ করে নেয়, তাই প্রত্যেকে পরের মানটি পায়। **এক লাইনেই তিনজনের সুদ কেন বদলে গেল?** কারণ `setInterestRate(0.05)` সেই একমাত্র shared `interestRate`-টাই বদলে দিয়েছে।

### `java Practice.java`

```
=== Example 1: Student Registration ===
University: Dhaka Science University
STU-1 | Sabbir Hossain Robin | CSE
STU-2 | Arif Hossain | EEE
STU-3 | Mitu Akter | CSE
Total students: 3
After correction: STU-2 is Arif Hossain Khan

=== Example 2: Grade Calculator (utility class) ===
Marks 85.0 -> Grade A+, GPA 4.0, Passed: true
Marks 72.5 -> Grade A, GPA 3.75, Passed: true
Marks 38.0 -> Grade F, GPA 0.0, Passed: false
Pass mark is 40.0

=== Example 3: Checkout (static block) ===
[static block] Loading shop settings...
[static block] 3 delivery zones ready.
Order 1 -> Subtotal: 1200.0, VAT: 180.0, Delivery: 60.0, Total: 1440.0
Order 2 -> Subtotal: 3500.0, VAT: 525.0, Delivery: 0.0, Total: 4025.0

=== Example 4: Social Media Posts ===
Admin: "Welcome to CampusConnect!" (3 likes)
Rafi: "Finished my Java lab!" (2 likes)
Total posts on the platform: 2

=== Example 5: Payments (final method) ===
Cash | Amount: 1000.0 | Fee: 20.0
Card ending 4321 | Amount: 2500.0 | Fee: 50.0
Fee rate for every payment: 0.02
```

Notice that the shop's static block printed its two lines only **once**, right after the Example 3 heading, even though `ShopSettings` was used four times. In Example 4, `pinnedPost` is `final`, yet its likes went from 0 to 3: the object changed, the variable didn't.

> **বাংলায়:** খেয়াল করো, `ShopSettings` চারবার ব্যবহার হলেও এর static block-এর দুটি লাইন প্রিন্ট হয়েছে মাত্র **একবার**, Example 3-এর শিরোনামের ঠিক পরে। আর Example 4-এ `pinnedPost` `final` হওয়া সত্ত্বেও এর likes 0 থেকে 3 হয়েছে: object বদলেছে, variable নয়।

---

## 7. Common mistakes and how to fix them

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | Using an instance field inside a static method: `println(balance);` in a `static` method | `non-static variable balance cannot be referenced from a static context` | Remove `static` from the method, or work through an object: `account.getBalance()` |
| 2 | Using `this` in a static method: `this.balance = 0;` | `non-static variable this cannot be referenced from a static context` | A static method has no `this`. Make the method an instance method |
| 3 | Calling an instance method straight from `main`: `greet();` | `non-static method greet() cannot be referenced from a static context` | Create an object first: `new Main().greet();`, or make `greet()` static if it uses no instance data |
| 4 | Changing a constant: `BankAccount.MIN_BALANCE = 100.0;` | `cannot assign a value to static final variable MIN_BALANCE` | Constants are read-only. If the value really must change, it shouldn't be `final` (like `interestRate`) |
| 5 | Reassigning a final local variable or reference: `pinnedPost = post2;` | `cannot assign a value to final variable pinnedPost` | Use a different variable, or drop `final` if reassigning is really intended |
| 6 | A constructor that forgets to set a final field | `variable accountNumber might not have been initialized` | Assign every final field in **every** constructor |
| 7 | A final field and no constructor at all | `variable accountNumber not initialized in the default constructor` | Add a constructor that assigns it, or give it a value where it's declared |
| 8 | Overriding a final method | `calculateServiceFee() in CardPayment cannot override calculateServiceFee() in Payment` and on the next line `overridden method is final` | Don't override it. Override a non-final method instead |
| 9 | Extending a final class: `class MyGrades extends GradeUtils` | `cannot inherit from final GradeUtils` (here also `GradeUtils() has private access in GradeUtils`, because its constructor is private) | Don't extend it: just call its static methods |
| 10 | Creating an object of a utility class: `new GradeUtils()` | `GradeUtils() has private access in GradeUtils` | Call its methods on the class name: `GradeUtils.isPass(72.5)` |
| 11 | Making a per-object field static by mistake: `private static double balance;` | **No error!** But every object shows the last value set: `Rahim: 12000.0` and `Robin: 12000.0` | Ask: "does each object need its own value?" If yes, it must **not** be static |

Mistake 11 is the most dangerous one, because the compiler can't help you: the program runs, it's just wrong.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: static method-এর ভেতরে instance field বা `this` ব্যবহার করা; `main` থেকে object ছাড়াই instance method ডাকা; constant বা final variable-এ নতুন মান দেওয়ার চেষ্টা; constructor-এ final field-এ মান দিতে ভুলে যাওয়া; final method override বা final class extend করার চেষ্টা; আর private constructor-ওয়ালা utility class-এর object বানানো। এগুলোতে কম্পাইলার নিজেই error দেয়, আর message-টা পড়লেই বোঝা যায় কী ভুল হয়েছে।
>
> সবচেয়ে বিপজ্জনক হলো ১১ নম্বর: প্রতিটি object-এর নিজস্ব হওয়া উচিত এমন field (যেমন `balance`) ভুল করে `static` করে ফেলা। এতে কোনো error হয় না, প্রোগ্রাম চলে, কিন্তু সব object শেষবার সেট করা একই মান দেখায়। তাই প্রতিবার নিজেকে জিজ্ঞেস করো: "প্রতিটি object-এর কি আলাদা মান দরকার?" উত্তর হ্যাঁ হলে সেটা static হবে **না**।

---

## 8. Comparing similar ideas

### Instance variable vs static variable

| | Instance variable | Static variable |
|---|---|---|
| Belongs to | Each object | The class |
| Number of copies | One per object | Exactly one |
| Created when | `new` creates an object | The class is first used |
| Accessed through | An object: `rahim.getBalance()` | The class name: `BankAccount.getTotalAccounts()` |
| Example | `balance`, `holderName` | `totalAccounts`, `interestRate` |

> **বাংলায়:** instance variable প্রতিটি object-এর নিজের, তাই যতগুলো object, ততগুলো কপি; `new` দিয়ে object তৈরি হলে এটা তৈরি হয়। static variable পুরো class-এর, কপি মাত্র একটি; class প্রথমবার ব্যবহারের সময় তৈরি হয় এবং class-এর নাম দিয়ে ব্যবহার করা হয়।

### Instance method vs static method

| | Instance method | Static method |
|---|---|---|
| Called on | An object: `rahim.deposit(500.0)` | The class: `BankAccount.isValidAmount(500.0)` |
| Has `this`? | Yes | No |
| Can use instance fields? | Yes | No (only through an object) |
| Can use static fields? | Yes | Yes |
| Takes part in overriding/polymorphism? | Yes | No |
| Good for | What *one* object does | Utilities and class-wide information |

> **বাংলায়:** instance method ডাকা হয় object দিয়ে, এর ভেতরে `this` থাকে, আর এটা instance ও static দুই ধরনের field-ই ব্যবহার করতে পারে; polymorphism-এ এটাই override হয়। static method ডাকা হয় class-এর নাম দিয়ে, এতে `this` নেই, তাই শুধু static field সরাসরি ব্যবহার করতে পারে; এটা utility কাজ আর পুরো class-সংক্রান্ত তথ্যের জন্য।

### The three uses of `final`

| `final` on a … | Meaning | Example | If you break the rule |
|---|---|---|---|
| Variable | Can be assigned only once | `private final int accountNumber;` | `cannot assign a value to final variable …` |
| Method | Cannot be overridden | `public final void printStatement()` | `… cannot override …` / `overridden method is final` |
| Class | Cannot be extended | `public final class GradeUtils` | `cannot inherit from final GradeUtils` |

> **বাংলায়:** `final` তিন জায়গায় বসে: variable-এ (মান একবারই দেওয়া যাবে), method-এ (override করা যাবে না) আর class-এ (extend করা যাবে না)। তিনটির মূল ভাব একই: "এটা যেমন আছে, তেমনই থাকবে।"

### `static` vs `final` vs `static final`

| | `static` | `final` | `static final` |
|---|---|---|---|
| One shared copy? | Yes | No (a final field exists in every object) | Yes |
| Can the value change? | Yes | No | No |
| Typical use | Counters, shared settings | Values fixed when an object is created | Constants |
| Example | `totalAccounts` | `accountNumber` | `MIN_BALANCE` |

> **বাংলায়:** এই দুটো কি-ওয়ার্ড প্রায়ই গুলিয়ে যায়। `static` মানে **shared** (সবার জন্য একটা), কিন্তু মান বদলাতে পারে, যেমন কাউন্টার। `final` মানে **অপরিবর্তনীয়**, কিন্তু final field প্রতিটি object-এ আলাদা থাকে, যেমন অ্যাকাউন্ট নম্বর। আর `static final` মানে সবার জন্য একটা এবং কখনো বদলায় না, অর্থাৎ constant।

### Static block vs constructor

| | Static block | Constructor |
|---|---|---|
| Runs | Once, when the class is first used | Every time `new` is called |
| Prepares | Static fields | Instance fields |
| Can take parameters? | No | Yes |

> **বাংলায়:** static block চলে মাত্র একবার, class প্রথমবার ব্যবহারের সময়, আর static field প্রস্তুত করে; এর কোনো parameter থাকে না। constructor চলে প্রতিটি `new`-এ, instance field প্রস্তুত করে, আর parameter নিতে পারে।

---

## 9. How to run

**In the terminal.** The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/04-Intermediate/01-Static-and-Final"

java Main.java        # also compiles BankAccount.java automatically
java Practice.java    # also compiles the six classes Practice uses
```

Since Java 22, `java Main.java` looks in the same folder for any other class the program uses (`BankAccount` → `BankAccount.java`) and compiles it too. That only works because each class lives in its **own file** with the **same name** as the class.

The classic two-step way also works: `javac *.java` compiles every file in the folder, then `java Main` runs it. It leaves `.class` files behind; you can delete them afterwards with `rm *.class`.

**In VS Code:** open `Main.java` (or `Practice.java`) and click the small **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। Java 22 থেকে `java Main.java` চালালে জাভা একই ফোল্ডারে প্রোগ্রামের ব্যবহার করা অন্য class-গুলোর ফাইলও (যেমন `BankAccount.java`) খুঁজে নিয়ে নিজেই কম্পাইল করে। এটা কাজ করে কারণ প্রতিটি class তার **নিজের নামের আলাদা ফাইলে** আছে।
>
> পুরোনো দুই ধাপের নিয়মও চলে: `javac *.java` দিয়ে সব ফাইল কম্পাইল করো, তারপর `java Main`। এতে ফোল্ডারে `.class` ফাইল তৈরি হয়; পরে চাইলে `rm *.class` দিয়ে মুছে ফেলতে পারো। VS Code-এ `main` method-এর ওপরে **Run** লেখাটিতে ক্লিক করলেও চলবে।

---

## 10. Looking ahead

- **02-Interfaces:** every field you write in an interface is automatically `public static final`, a constant. Interfaces can also have `static` methods.
- **03-Strings:** `String` is a `final` class, and String objects can never change (they're *immutable*). Methods like `String.valueOf()`, `String.join()` and `String.format()` are static utility methods, just like `GradeUtils`.
- **04-Exception-Handling:** `Integer.parseInt("12a")` is a static method that can fail; you'll learn how to handle that failure.
- **05-Advanced:** `Collections.sort(list)` is another static utility method.
- **06-Design-Patterns:** the **Singleton** pattern (a class that allows only one object, like a single database connection) is built from a private constructor, a `private static` field and a `public static` method.

> **বাংলায়:** পরের টপিক **Interfaces**-এ দেখবে, interface-এর ভেতরে লেখা প্রতিটি field আপনা-আপনি `public static final`, মানে constant; interface-এ `static` method-ও থাকতে পারে। **Strings** টপিকে জানবে `String` একটি `final` class, আর String object কখনো বদলায় না (*immutable*); `String.valueOf()`, `String.join()`, `String.format()` হলো `GradeUtils`-এর মতোই static utility method। **Exception Handling**-এ শিখবে `Integer.parseInt("12a")`-এর মতো static method ব্যর্থ হলে কী করতে হয়। পরে **Design Patterns**-এ **Singleton** pattern দেখবে, যা private constructor, `private static` field আর `public static` method দিয়ে তৈরি।

---

## 11. Quick revision notes

- `static` = belongs to the **class**: one shared copy. Use it through the class name: `BankAccount.getTotalAccounts()`.
- No `static` = belongs to **each object**: every object has its own copy.
- A static method has **no `this`**, so it can't use instance fields or methods directly.
- `main` is static because the JVM calls it **before any object exists**.
- A **static block** runs **once**, when the class is first used, before any constructor.
- A `final` variable is assigned **once**. A final field must be set at its declaration or in **every** constructor.
- A `final` reference can't point to another object, but the **object itself can still change**.
- `final` method → can't be **overridden**. `final` class → can't be **extended** (`String`, `Math`).
- `static final` = a **constant**, named in `UPPER_SNAKE_CASE`: `MIN_BALANCE`, `Math.PI`.
- **Utility class** = `final` class + `private` constructor + `static` methods (like `Math`).
- **Exam tip:** "What is the difference between `static` and `final`?" is a classic viva question. Short answer: `static` = *shared by all objects*; `final` = *cannot be changed*. `static final` = both = a constant.
- **Exam tip:** if you see `non-static … cannot be referenced from a static context`, you are using an instance member inside a static method (often `main`).

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো একবার পড়ে নাও: `static` মানে class-এর, সবার জন্য একটি কপি; static method-এ `this` নেই; `main` static কারণ তখনো কোনো object থাকে না; static block চলে একবার; `final` variable-এ মান একবার; final reference অন্য object-এ সরানো যায় না, কিন্তু object নিজে বদলাতে পারে; final method override হয় না, final class extend হয় না; `static final` মানে constant। ভাইভায় "`static` আর `final`-এর পার্থক্য কী?" খুব কমন প্রশ্ন: `static` = সবার মধ্যে shared, `final` = বদলানো যায় না।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Check your work against **`Solutions.md`** only after you've tried, then tell me when you're done and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। নিজে চেষ্টা করার পরেই কেবল **`Solutions.md`** খুলে মিলিয়ে দেখো, আর শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
