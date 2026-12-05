# 04 · Exception Handling

**Roadmap:** 04-Intermediate → 03-Strings → **04-Exception-Handling** → 05-Advanced/01-Collections → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: a bank account that throws exceptions, and code that handles them |
| `BankAccount.java`, `InsufficientBalanceException.java` | The classes used by `Main.java` |
| `Practice.java` | Five more examples: built-in exceptions, marks, shop orders, posts, a chat connection |
| `Student.java`, `InvalidMarksException.java`, `Product.java`, `OutOfStockException.java`, `InvalidPostException.java`, `ChatConnection.java` | The classes used by `Practice.java` |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need exception handling?

Things go wrong while a program runs. A user types `abc` where a number was expected. A customer tries to withdraw more than their balance. A file is missing, or the internet connection drops. You can't prevent all of these, so your program needs a plan for them.

**If we do nothing**, the program **crashes**: Java prints an error and stops immediately, and everything after that line is lost. Imagine a banking app closing in the middle of a transfer.

**The old ways have problems.** In 01-Static-and-Final, `withdraw()` printed `Withdrawal … refused` by itself. Another old trick is to return a special value like `false` or `-1`. Both are weak:

- The method decides *how* to report the problem (printing to the console), but the caller might be a mobile app screen, a web page or an ATM that needs to show it differently.
- The caller can easily ignore a return value: `account.withdraw(9000);` compiles fine even if it returned `false`.
- A single `false` can't say *what* went wrong: not enough money? An invalid amount? A blocked account?
- Error checks get mixed into the normal code everywhere.

**Exceptions solve this.** The method that *discovers* a problem **throws** an object describing it. The code that *knows what to do* about it **catches** it. Normal code and error-handling code stay separate, the problem carries its own description, and for *checked* exceptions the compiler won't even let the caller ignore it.

> **বাংলায়:** প্রোগ্রাম চলার সময় নানা সমস্যা হয়: ইউজার সংখ্যার জায়গায় `abc` লিখে ফেলে, গ্রাহক ব্যালেন্সের চেয়ে বেশি টাকা তুলতে চায়, কোনো ফাইল খুঁজে পাওয়া যায় না, ইন্টারনেট চলে যায়। এগুলো সব আটকানো সম্ভব নয়, তাই প্রোগ্রামে এগুলোর জন্য আগে থেকে পরিকল্পনা রাখতে হয়।
>
> **কিছু না করলে** প্রোগ্রাম **crash** করে: জাভা একটা error দেখিয়ে সাথে সাথে থেমে যায়, আর ওই লাইনের পরের কিছুই চলে না। ভাবো, টাকা ট্রান্সফারের মাঝপথে ব্যাংকিং অ্যাপ বন্ধ হয়ে গেল!
>
> **পুরোনো পদ্ধতিগুলোরও সমস্যা আছে।** 01-Static-and-Final-এ `withdraw()` নিজেই `refused` প্রিন্ট করত; আরেকটা পুরোনো কৌশল হলো `false` বা `-1` ফেরত দেওয়া। কিন্তু এতে method নিজেই ঠিক করে ফেলে সমস্যাটা কীভাবে জানানো হবে, অথচ যে ডাকছে সে হয়তো মোবাইল অ্যাপ বা ATM-এর স্ক্রিন। return value উপেক্ষা করাও খুব সহজ। একটা `false` বলতে পারে না আসলে *কী* ভুল হয়েছে। আর সব জায়গায় স্বাভাবিক কোডের সাথে error-চেক মিশে যায়।
>
> **Exception এই সমস্যাগুলোর সমাধান।** যে method সমস্যাটা *খুঁজে পায়*, সে সমস্যার বিবরণসহ একটি object **throw** করে; আর যে কোড জানে এখন *কী করতে হবে*, সে সেটা **catch** করে। এতে স্বাভাবিক কোড আর error সামলানোর কোড আলাদা থাকে, সমস্যার সাথে তার বিবরণও থাকে, আর *checked* exception হলে কম্পাইলার caller-কে সেটা উপেক্ষা করতেই দেয় না।

---

## 2. A real-world example: the ATM

You ask an ATM for 20,000 taka, but your account has only 5,000. The ATM doesn't crash and doesn't swallow your card. Deep inside, the bank's system **detects** the problem and reports it; the screen **shows** "Insufficient balance"; and **whatever happens**, your card comes back. Then you can try a smaller amount.

| At the ATM | In Java |
|---|---|
| The bank's system detects "not enough money" | `throw new InsufficientBalanceException(…)` |
| The *kind* of problem (no money, wrong PIN, machine empty) | The exception's **class** |
| The details shown on the screen | The exception's **message**: `e.getMessage()` |
| The screen shows a friendly message | A **`catch`** block |
| The card is returned, no matter what | A **`finally`** block |
| You try again with a smaller amount | The program **keeps running** |

> **বাংলায়:** ধরো, তুমি ATM থেকে ২০,০০০ টাকা তুলতে চাইলে, অথচ অ্যাকাউন্টে আছে মাত্র ৫,০০০। ATM তখন crash করে না, কার্ডও আটকে রাখে না। ভেতরে ব্যাংকের সিস্টেম সমস্যাটা **ধরে** এবং জানায় (`throw`); স্ক্রিনে "Insufficient balance" **দেখায়** (`catch`); আর যা-ই ঘটুক, কার্ড **ফেরত আসে** (`finally`)। সমস্যার *ধরন* (টাকা নেই, ভুল PIN, মেশিনে টাকা শেষ) হলো exception-এর **class**, আর স্ক্রিনের বিস্তারিত লেখাটা হলো exception-এর **message**। এরপর তুমি কম টাকা দিয়ে আবার চেষ্টা করতে পারো, অর্থাৎ প্রোগ্রাম **চলতেই থাকে**।

---

## 3. What is an exception?

An **exception** is an **object** that describes a problem that happened while the program was running, and that **interrupts the normal flow** of the program.

When a problem happens:

1. Java (or your own code, with `throw`) creates an exception object. It knows its **type** (e.g. `ArithmeticException`), a **message**, and **where** it happened.
2. The current method **stops at that line**: the remaining lines of the block don't run.
3. Java looks for a matching **`catch`** block: first in the current method, then in the method that called it, and so on.
4. If it finds one, that catch block runs and the program **continues** after it. If it finds none, the program **crashes** and prints a **stack trace**.

Here is a program that doesn't catch anything:

```java
public class Crash {
    public static void main(String[] args) {
        int[] marks = {80, 75, 90};
        System.out.println("Before");
        System.out.println(marks[3]);     // there is no index 3!
        System.out.println("After");
    }
}
```

Running `java Crash.java` really prints:

```
Before
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
	at Crash.main(Crash.java:5)
```

How to read it: the first line names the **exception class** (`java.lang.ArrayIndexOutOfBoundsException`) and its **message** (`Index 3 out of bounds for length 3`). Each `at` line says **where**: method `Crash.main`, file `Crash.java`, **line 5**. And `After` was never printed: the program died at line 5.

> **বাংলায়:** **Exception** হলো একটি **object**, যা প্রোগ্রাম চলার সময় ঘটা কোনো সমস্যার বিবরণ দেয় এবং প্রোগ্রামের **স্বাভাবিক প্রবাহ থামিয়ে দেয়**। সমস্যা হলে জাভা (বা `throw` দিয়ে তোমার কোড) একটি exception object তৈরি করে, যাতে থাকে এর **টাইপ**, একটি **message** আর সমস্যাটা **কোথায়** হয়েছে। চলতি method ঠিক ওই লাইনেই থেমে যায়। তারপর জাভা মিলে যায় এমন একটি **`catch`** block খোঁজে: আগে এই method-এ, তারপর যে method একে ডেকেছে সেখানে, এভাবে ওপরের দিকে। পেলে সেই catch block চলে আর প্রোগ্রাম এগিয়ে যায়; না পেলে প্রোগ্রাম **crash** করে এবং একটি **stack trace** প্রিন্ট করে।
>
> stack trace পড়ার নিয়ম: প্রথম লাইনে থাকে exception-এর **class** আর **message**। প্রতিটি `at` লাইন বলে সমস্যাটা **কোথায়**: কোন method, কোন ফাইল, কত নম্বর **লাইন**। খেয়াল করো, `After` কখনো প্রিন্ট হয়নি, কারণ প্রোগ্রাম ৫ নম্বর লাইনেই থেমে গেছে।

---

## 4. How exception handling works

### 4.1 The exception hierarchy

Every exception is an object of a **class**, and all those classes form one family tree (inheritance from 03-Four-Pillars at work):

```
Throwable
├── Error                                  ← serious JVM problems: don't catch these
│   ├── OutOfMemoryError
│   └── StackOverflowError
└── Exception                              ← CHECKED (except the RuntimeException branch)
    ├── IOException                        e.g. a file can't be read
    ├── SQLException                       e.g. a database problem
    ├── InsufficientBalanceException       our own (Main.java)
    └── RuntimeException                   ← UNCHECKED
        ├── ArithmeticException            10 / 0
        ├── NullPointerException           using a variable that holds null
        ├── ArrayIndexOutOfBoundsException marks[3] in an array of 3
        ├── IllegalArgumentException       a bad value passed to a method
        │   └── NumberFormatException      Integer.parseInt("abc")
        └── InvalidMarksException          our own (Practice.java)
```

- **`Error`**: problems with the JVM itself, like running out of memory or a method that calls itself forever (`StackOverflowError`). Your program can't fix these, so you don't catch them.
- **`Exception`**: problems your program **can** react to. This is what we handle.

Because of inheritance, a `NumberFormatException` **is an** `IllegalArgumentException`, which **is a** `RuntimeException`, which **is an** `Exception`. That's polymorphism again, and it decides which `catch` block matches (section 4.4).

> **বাংলায়:** প্রতিটি exception আসলে কোনো একটি **class**-এর object, আর এই সব class মিলে একটি পরিবার-গাছ তৈরি করে (03-Four-Pillars-এর inheritance এখানেই কাজে লাগছে)। সবার ওপরে `Throwable`। এর একটি শাখা **`Error`**: JVM-এর নিজের গুরুতর সমস্যা, যেমন মেমরি শেষ হয়ে যাওয়া বা কোনো method নিজেকে অনন্তকাল ডাকতে থাকা (`StackOverflowError`)। প্রোগ্রাম এগুলো ঠিক করতে পারে না, তাই এগুলো catch করা হয় না। অন্য শাখা **`Exception`**: যেসব সমস্যায় প্রোগ্রাম সাড়া দিতে **পারে**, আমরা এগুলোই সামলাই।
>
> inheritance-এর কারণে `NumberFormatException` একটি `IllegalArgumentException`, সেটা আবার একটি `RuntimeException`, আর সেটা একটি `Exception`। এটা polymorphism-এরই আরেক রূপ, আর কোন `catch` block মিলবে তা এর ওপরই নির্ভর করে (৪.৪ অংশে দেখবে)।

### 4.2 Checked vs unchecked exceptions

| | Checked | Unchecked |
|---|---|---|
| Which classes | `Exception` and its children, **except** the `RuntimeException` branch | `RuntimeException` and its children |
| Does the compiler force you to handle it? | **Yes**: catch it or declare it with `throws` | No |
| Usually means | A problem even a correct program can meet: missing file, database down, not enough balance | A **bug** or bad input: `null`, wrong index, divide by zero, invalid argument |
| Examples | `IOException`, `SQLException`, `InsufficientBalanceException` | `NullPointerException`, `ArithmeticException`, `NumberFormatException` |

Because `withdraw()` throws the **checked** `InsufficientBalanceException`, simply calling it without a plan doesn't compile:

```java
rahim.withdraw(1000.0);   // ✗ error: unreported exception InsufficientBalanceException; must be caught or declared to be thrown
```

The rule is called **"catch or declare"**: either handle it with `try-catch`, or warn your own caller by adding `throws InsufficientBalanceException` to your method header.

> **বাংলায়:** **Checked** exception হলো `Exception` আর তার child class-গুলো, তবে `RuntimeException` শাখা বাদে। কম্পাইলার এগুলো সামলাতে **বাধ্য করে**। এগুলো এমন সমস্যা, যা একটা নির্ভুল প্রোগ্রামেও ঘটতে পারে: ফাইল নেই, ডেটাবেস বন্ধ, ব্যালেন্স কম। **Unchecked** exception হলো `RuntimeException` আর তার child class-গুলো। কম্পাইলার এগুলোর জন্য জোর করে না; এগুলো সাধারণত কোডের **bug** বা ভুল ইনপুট নির্দেশ করে: `null`, ভুল index, শূন্য দিয়ে ভাগ।
>
> `withdraw()` checked exception throw করে, তাই কোনো পরিকল্পনা ছাড়া শুধু `rahim.withdraw(1000.0);` লিখলে কম্পাইলই হয় না। নিয়মটির নাম **"catch or declare"**: হয় `try-catch` দিয়ে সামলাও, নয়তো নিজের method-এর header-এ `throws InsufficientBalanceException` লিখে তোমার caller-কে সতর্ক করো।

### 4.3 `try-catch`: handle the problem

```java
try {
    int age = Integer.parseInt("2O");          // letter O, not zero: throws NumberFormatException
    System.out.println("Age: " + age);         // skipped
} catch (NumberFormatException e) {
    System.out.println("Please type digits only: " + e.getMessage());
}
System.out.println("The program continues");   // runs either way
```

```
try block runs line by line
   │
   ├── no exception ───────────────► all catch blocks are skipped ──► continue after them
   │
   └── exception at some line ──► rest of the try block is skipped
                                  ──► the matching catch block runs ──► continue after it
```

`e` is a variable that holds the exception object, just like a method parameter. `e.getMessage()` gives its message, here `For input string: "2O"`.

> **বাংলায়:** যে কোডে সমস্যা হতে পারে, সেটা `try` block-এ রাখো, আর সমস্যা হলে কী করবে, সেটা `catch` block-এ লেখো। try block-এ কোনো exception না হলে catch block পুরোপুরি বাদ যায়। কোনো লাইনে exception হলে try block-এর বাকি লাইনগুলো বাদ পড়ে, মিলে যাওয়া catch block চলে, তারপর প্রোগ্রাম catch-এর পরের লাইন থেকে চলতে থাকে। `e` হলো exception object-টি ধরে রাখা একটি variable, অনেকটা method parameter-এর মতো; `e.getMessage()` দিয়ে এর message পাওয়া যায়।

### 4.4 Multiple `catch` blocks: specific before general

One `try` can have several `catch` blocks. Java checks them **from top to bottom** and runs **only the first one that matches**:

```java
try {
    int amount = Integer.parseInt(input);   // may throw NumberFormatException
    rahim.withdraw(amount);                 // may throw IllegalArgumentException or InsufficientBalanceException
} catch (NumberFormatException e) {         // the CHILD class first...
    System.out.println("Please type digits only.");
} catch (IllegalArgumentException e) {      // ...then its PARENT
    System.out.println(e.getMessage());
} catch (InsufficientBalanceException e) {
    System.out.println(e.getMessage());
}
```

Because `NumberFormatException` is a child of `IllegalArgumentException`, the order matters. If the parent came first, it would catch everything, and the child's block could never run. The compiler refuses that: `exception NumberFormatException has already been caught`.

If two exceptions need **exactly the same** handling, a **multi-catch** saves repetition:

```java
catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
    System.out.println("Calculation problem: " + e.getMessage());
}
```

(The types in a multi-catch can't be parent and child; the compiler says `Alternatives in a multi-catch statement cannot be related by subclassing`.)

> **বাংলায়:** একটি `try`-এর সাথে একাধিক `catch` block থাকতে পারে। জাভা এগুলো **ওপর থেকে নিচে** দেখে এবং **প্রথম যেটা মেলে শুধু সেটাই** চালায়। তাই নিয়ম হলো: **নির্দিষ্ট (child) আগে, সাধারণ (parent) পরে**। `NumberFormatException` হলো `IllegalArgumentException`-এর child; parent আগে থাকলে সে-ই সব ধরে ফেলত, child-এর block কখনো চলত না। কম্পাইলার তাই এটা হতেই দেয় না। দুটি exception যদি **হুবহু একইভাবে** সামলাতে হয়, তাহলে `|` দিয়ে **multi-catch** লিখতে পারো; তবে সেখানে parent আর child একসাথে রাখা যায় না।

### 4.5 `finally`: code that always runs

```java
try {
    rahim.withdraw(amount);
} catch (InsufficientBalanceException e) {
    System.out.println(e.getMessage());
} finally {
    System.out.println("Card returned.");   // runs whether withdraw worked or not
}
```

The `finally` block runs **after** the try (if nothing went wrong) or **after** the catch (if something did). It runs even if the try or catch block executes a `return` (Exercise 4 shows this). Practically the only thing that skips it is stopping the whole JVM. Use it for clean-up that must never be forgotten: closing a connection, returning the ATM card, printing a receipt.

> **বাংলায়:** `finally` block **সবসময়** চলে: কোনো সমস্যা না হলে try-এর পরে, আর সমস্যা হলে catch-এর পরে। try বা catch-এর ভেতরে `return` থাকলেও এটা চলে (Exercise 4-এ দেখবে)। পুরো JVM বন্ধ করে দেওয়া ছাড়া কার্যত একে আটকানো যায় না। যে পরিষ্কার-পরিচ্ছন্নতার কাজ কখনো ভোলা চলবে না, সেটা এখানে লেখো: connection বন্ধ করা, ATM কার্ড ফেরত দেওয়া, রসিদ প্রিন্ট করা।

### 4.6 `try-with-resources`: automatic closing (brief)

Some objects must be **closed** after use: files, database connections, network connections. Java can do that for you:

```java
try (ChatConnection chat = new ChatConnection("Mitu")) {
    chat.send("Hi everyone!");
}   // chat.close() is called automatically here, even if send() threw an exception
```

The object created inside the `( )` is a **resource**. Its class must implement the **`AutoCloseable`** interface, which has one method: `close()`. (You met interfaces in 02-Interfaces: this is a contract saying "I can be closed".) Java calls `close()` at the end of the try block, even when an exception happens, and **before** any `catch` block runs.

Without it, you'd have to remember the clean-up yourself:

```java
ChatConnection chat = new ChatConnection("Mitu");
try {
    chat.send("Hi everyone!");
} finally {
    chat.close();   // easy to forget!
}
```

> **বাংলায়:** কিছু object ব্যবহারের পর **বন্ধ (close)** করতে হয়: ফাইল, ডেটাবেস connection, নেটওয়ার্ক connection। `try`-এর পরের `( )`-এর ভেতরে এমন object তৈরি করলে জাভা নিজেই কাজ শেষে সেটা বন্ধ করে দেয়। একে বলে **resource**, আর এর class-কে অবশ্যই **`AutoCloseable`** interface implement করতে হয়, যার একটিমাত্র method `close()`। (02-Interfaces-এ শেখা interface এখানেই কাজে লাগছে: এটা একটা চুক্তি, "আমাকে বন্ধ করা যায়"।) exception হলেও জাভা try block-এর শেষে `close()` ডাকে, এবং কোনো `catch` block চলার **আগেই** ডাকে। এটা না থাকলে `finally`-তে নিজেকেই `close()` লিখতে হতো, যা ভুলে যাওয়া খুব সহজ।

### 4.7 `throw` vs `throws`

```java
public void withdraw(double amount) throws InsufficientBalanceException {   // throws: a WARNING LABEL in the header
    if (amount > balance) {
        throw new InsufficientBalanceException("…", amount - balance);      // throw: actually throws ONE object
    }
    balance = balance - amount;
}
```

- **`throw`** is a **statement** inside a method body. It creates and throws one exception object right now. The method stops there.
- **`throws`** is part of the **method header**. It lists the **checked** exceptions the method *might* throw, so callers know they must handle them. It can list several: `throws AccountNotFoundException, InsufficientFundsException`.

Memory trick: thro**ws** ends with **s**, like a **list** of possibilities.

> **বাংলায়:** **`throw`** হলো method-এর ভেতরের একটি **statement**: এটা এই মুহূর্তে একটি exception object তৈরি করে ছুড়ে দেয়, আর method সেখানেই থেমে যায়। **`throws`** থাকে **method-এর header-এ**: এটা জানিয়ে দেয় method কোন কোন **checked** exception ছুড়তে *পারে*, যাতে caller সেগুলো সামলানোর ব্যবস্থা রাখে। এতে কমা দিয়ে একাধিক exception লেখা যায়। মনে রাখার কৌশল: thro**ws**-এর শেষে **s**, যেন সম্ভাব্য সমস্যার একটা **তালিকা**।

### 4.8 How an exception travels up the call stack

In `Main.java`, `main()` calls `transfer()`, which calls `withdraw()`. When `withdraw()` throws, Java leaves `withdraw()`, then leaves `transfer()` (its remaining lines are skipped too), and finally finds the `catch` in `main()`:

```
main()  ── calls ──►  transfer()  ── calls ──►  withdraw()
  ▲                                                  │
  │                                                  │ throw new InsufficientBalanceException(…)
  └─────────── exception travels back up ◄───────────┘
  catch (InsufficientBalanceException e) { … }   ← handled here
```

`transfer()` doesn't catch anything; it only declares `throws InsufficientBalanceException` to pass the problem on. If **no one** catches it (for example, if `main` also just says `throws InsufficientBalanceException`), the program crashes, and the stack trace lists the whole path. This is a real run of such a version:

```
Exception in thread "main" InsufficientBalanceException: Cannot withdraw 10000.0 from ACC-1002: balance is only 2000.0
	at BankAccount.withdraw(BankAccount.java:41)
	at Main.transfer(Main.java:5)
	at Main.main(Main.java:12)
```

Read it top to bottom: thrown in `withdraw` (line 41), which was called by `transfer` (line 5), which was called by `main` (line 12). So adding `throws` to `main` is **not** handling the exception: it just gives up.

> **বাংলায়:** `Main.java`-তে `main()` ডাকে `transfer()`-কে, আর `transfer()` ডাকে `withdraw()`-কে। `withdraw()` exception throw করলে জাভা `withdraw()` থেকে বেরিয়ে যায়, তারপর `transfer()` থেকেও বেরোয় (তার বাকি লাইনগুলোও বাদ পড়ে), শেষে `main()`-এ মিলে যাওয়া `catch` খুঁজে পায়। `transfer()` নিজে কিছু catch করে না, শুধু `throws` লিখে সমস্যাটা ওপরে পাঠিয়ে দেয়। **কেউই** catch না করলে (যেমন `main`-ও যদি শুধু `throws` লেখে) প্রোগ্রাম crash করে, আর stack trace-এ পুরো পথটা দেখা যায়। ওপর থেকে পড়ো: `withdraw`-এ throw হয়েছে, তাকে ডেকেছে `transfer`, তাকে ডেকেছে `main`। তাই `main`-এ `throws` লেখা মানে exception সামলানো **নয়**, বরং হাল ছেড়ে দেওয়া।

### 4.9 Custom exceptions: your own exception classes

Built-in names like `IllegalArgumentException` are very general. Your own exception class says **exactly** what happened, and it can carry extra information:

```java
public class InsufficientBalanceException extends Exception {   // extends Exception → CHECKED
    private final double shortfall;

    public InsufficientBalanceException(String message, double shortfall) {
        super(message);              // the parent class stores the message for getMessage()
        this.shortfall = shortfall;
    }

    public double getShortfall() {
        return shortfall;
    }
}
```

```java
public class InvalidMarksException extends RuntimeException {   // extends RuntimeException → UNCHECKED
    public InvalidMarksException(String message) {
        super(message);
    }
}
```

The recipe: **extend** `Exception` (checked) or `RuntimeException` (unchecked), end the name with `Exception`, pass the message to `super(message)`, and add any extra fields with getters. Choose **checked** when the caller can reasonably recover (show a message, try a smaller amount); choose **unchecked** for programming mistakes and invalid input.

(You'll also see `private static final long serialVersionUID = 1L;` in our exception classes. Every exception is `Serializable`, and without this line `javac -Xlint` and VS Code show a warning. You can ignore it for now.)

Useful things every exception object has:

| Method | What it gives | Example output |
|---|---|---|
| `e.getMessage()` | Just the message | `/ by zero` |
| `System.out.println(e)` | Class name + message (its `toString()`) | `java.lang.ArithmeticException: / by zero` |
| `e.getClass().getSimpleName()` | Just the class name | `ArithmeticException` |
| `e.printStackTrace()` | The full stack trace (printed to the error stream) | useful while debugging |

> **বাংলায়:** `IllegalArgumentException`-এর মতো built-in নামগুলো খুব সাধারণ। নিজের exception class বানালে সেটা **ঠিক কী** হয়েছে তা বলে দেয়, আর বাড়তি তথ্যও বহন করতে পারে (যেমন কত টাকা কম পড়েছে)। নিয়ম: checked চাইলে `Exception`, unchecked চাইলে `RuntimeException` **extend** করো; নামের শেষে `Exception` রাখো; constructor-এ `super(message)` দিয়ে message parent class-কে দাও; আর দরকারি বাড়তি field ও getter যোগ করো। caller যদি যুক্তিসঙ্গতভাবে সামলে নিতে পারে (বার্তা দেখানো, কম টাকা দিয়ে আবার চেষ্টা), তাহলে **checked**; আর প্রোগ্রামিং ভুল বা অবৈধ ইনপুটের জন্য **unchecked**।
>
> আমাদের exception class-গুলোতে `serialVersionUID` লাইনটা দেখবে; এটা না থাকলে `javac -Xlint` আর VS Code একটা warning দেখায়। আপাতত এটা নিয়ে ভাবার দরকার নেই। টেবিলের method-গুলো যেকোনো exception object-এ পাবে: শুধু message চাইলে `getMessage()`, class-এর নামসহ চাইলে `println(e)`।

### 4.10 Good practice

1. **Never swallow an exception.** An empty `catch` hides the problem, and the program silently gives wrong results. This really prints `Cart total: 1700`, with no hint that a price was skipped:

   ```java
   String[] prices = {"1200", "8OO", "500"};   // "8OO" has the letter O, not zeros
   int total = 0;
   for (int i = 0; i < prices.length; i++) {
       try {
           total = total + Integer.parseInt(prices[i]);
       } catch (NumberFormatException e) {
           // empty: the problem is swallowed   ✗
       }
   }
   ```

   At the very least, print a clear message. Better: tell the user, or stop the calculation.
2. **Catch specific exceptions**, not `Exception` everywhere. A `catch (Exception e)` also catches bugs you never expected (like a `NullPointerException`) and hides them.
3. **Write meaningful messages** that include the values: `Cannot withdraw 9000.0 from ACC-1001: balance is only 2500.0` helps; `Error` doesn't.
4. **Don't use exceptions for normal decisions.** If an `if` can check it (`if (index < marks.length)`), check it. Exceptions are for *exceptional* situations.
5. **Throw early, catch where you can act.** Check arguments at the start of a method; catch in the code that can actually do something useful, such as talking to the user.
6. **Don't catch `Error` or `Throwable`.** Your program can't repair those.

> **বাংলায়:** ভালো অভ্যাসগুলো: (১) **কখনো exception গিলে ফেলো না।** খালি `catch` সমস্যা লুকিয়ে ফেলে, আর প্রোগ্রাম চুপচাপ ভুল ফল দেয়; ওপরের কোড সত্যিই `Cart total: 1700` দেখায়, একটা দাম যে বাদ পড়েছে তার কোনো ইঙ্গিত ছাড়াই। অন্তত একটা স্পষ্ট বার্তা প্রিন্ট করো। (২) সব জায়গায় `Exception` না ধরে **নির্দিষ্ট exception** ধরো; নইলে অপ্রত্যাশিত bug-ও (যেমন `NullPointerException`) চাপা পড়ে যায়। (৩) মানসহ **অর্থবহ message** লেখো। (৪) সাধারণ সিদ্ধান্তের জন্য exception ব্যবহার কোরো না; `if` দিয়ে যাচাই করা গেলে `if` ব্যবহার করো। (৫) **আগেভাগে throw করো, যেখানে কিছু করা যায় সেখানে catch করো।** (৬) `Error` বা `Throwable` catch কোরো না।

---

## 5. The code: `Main.java` and the class files, line by line

Open `InsufficientBalanceException.java`, `BankAccount.java` and `Main.java` next to this file. Here is what each important line does.

---

```java
public class InsufficientBalanceException extends Exception {
```

Our own exception class. Because it extends `Exception` (and not `RuntimeException`), it is **checked**: every caller of a method that throws it must catch it or declare it.

> **বাংলায়:** এটা আমাদের নিজের exception class। এটা `Exception` extend করে (`RuntimeException` নয়), তাই এটা **checked**: যে method এটা throw করে, তাকে যে-ই ডাকুক, তাকে হয় catch করতে হবে, নয়তো declare করতে হবে।

---

```java
public InsufficientBalanceException(String message, double shortfall) {
    super(message);
    this.shortfall = shortfall;
}
```

`super(message)` passes the message up to the `Exception` class, which stores it. That's what `e.getMessage()` returns later. `shortfall` is extra information that built-in exceptions don't have.

> **বাংলায়:** `super(message)` message-টি parent class `Exception`-এর কাছে পাঠায়, যে সেটা জমা রাখে; পরে `e.getMessage()` এটাই ফেরত দেয়। `shortfall` হলো বাড়তি তথ্য, যা built-in exception-এ থাকে না।

---

```java
public void deposit(double amount) {
    if (amount <= 0) {
        throw new IllegalArgumentException("Deposit amount must be positive, but was " + amount);
    }
```

A bad argument is an input mistake, so we throw the **unchecked** `IllegalArgumentException`. Note: `deposit` needs no `throws` in its header, because unchecked exceptions don't have to be declared.

> **বাংলায়:** ভুল argument একটা ইনপুটের ভুল, তাই আমরা **unchecked** `IllegalArgumentException` throw করছি। খেয়াল করো, `deposit`-এর header-এ `throws` লাগেনি, কারণ unchecked exception declare করা বাধ্যতামূলক নয়।

---

```java
public void withdraw(double amount) throws InsufficientBalanceException {
```

`throws` in the header is the **warning label**: "calling me may produce an `InsufficientBalanceException`". The compiler now checks that every caller has a plan for it.

> **বাংলায়:** header-এর `throws` হলো একটা **সতর্কবার্তা**: "আমাকে ডাকলে `InsufficientBalanceException` আসতে পারে"। এখন কম্পাইলার যাচাই করবে, প্রত্যেক caller-এর কাছে এর জন্য পরিকল্পনা আছে কি না।

---

```java
if (amount > balance) {
    throw new InsufficientBalanceException(
            "Cannot withdraw " + amount + " from " + accountNumber
            + ": balance is only " + balance, amount - balance);
}
balance = balance - amount;
```

**The heart of this lesson.** `throw` creates the exception object and throws it. `withdraw()` stops **immediately**: the balance is not changed and the success message is not printed. Compare this with topic 01, where `withdraw()` printed "refused" itself: now the caller decides what to do.

> **বাংলায়:** **এটাই এই টপিকের মূল অংশ।** `throw` exception object তৈরি করে ছুড়ে দেয়, আর `withdraw()` **সাথে সাথে** থেমে যায়: ব্যালেন্স বদলায় না, সফলতার বার্তাও প্রিন্ট হয় না। 01 টপিকে `withdraw()` নিজেই "refused" প্রিন্ট করত; এখন কী করা হবে, সেই সিদ্ধান্ত নেয় caller।

---

```java
public static void transfer(BankAccount from, BankAccount to, double amount)
        throws InsufficientBalanceException {
    …
    from.withdraw(amount);      // if this throws, the two lines below never run
    to.deposit(amount);
```

`transfer()` calls `withdraw()` but doesn't catch its exception. Instead it **declares** it with `throws`, passing the problem up to `main()`. Because the withdrawal comes first, a failed transfer never deposits money that wasn't taken.

> **বাংলায়:** `transfer()` `withdraw()` ডাকে, কিন্তু তার exception catch করে না; বরং `throws` দিয়ে **declare** করে সমস্যাটা `main()`-এর দিকে পাঠিয়ে দেয়। টাকা তোলা আগে হয় বলে ট্রান্সফার ব্যর্থ হলে, যে টাকা তোলাই হয়নি তা কখনো জমা হয় না।

---

```java
try {
    robin.withdraw(3500.0);
    System.out.println("This line is skipped.");
} catch (InsufficientBalanceException e) {
    System.out.println("Error: " + e.getMessage());
    System.out.println("Short by: " + e.getShortfall());
}
```

STEP 2. `withdraw` throws, so `"This line is skipped."` is never printed and Java jumps into the `catch`. `e` is our exception object: we read its message and our own extra field.

> **বাংলায়:** STEP 2-এ `withdraw` exception throw করে, তাই `"This line is skipped."` কখনো প্রিন্ট হয় না, জাভা সোজা `catch`-এ চলে যায়। `e` হলো আমাদের exception object: এর message আর আমাদের নিজের বাড়তি field দুটোই পড়া যায়।

---

```java
try {
    rahim.deposit(-500.0);
} catch (IllegalArgumentException e) {
    System.out.println("Error: " + e.getMessage());
}
```

STEP 3. The compiler would **not** force us to catch this unchecked exception. We catch it anyway because we know a bad amount is possible here, and we want the program to keep running.

> **বাংলায়:** STEP 3-এ এই unchecked exception catch করতে কম্পাইলার বাধ্য **করত না**। তবু আমরা catch করছি, কারণ জানি এখানে ভুল amount আসতে পারে, আর আমরা চাই প্রোগ্রাম চলতে থাকুক।

---

```java
int amount = Integer.parseInt(atmInputs[i]);   // may throw NumberFormatException
rahim.withdraw(amount);                         // may throw two other kinds
} catch (NumberFormatException e) {
    …
} catch (IllegalArgumentException e) {
    …
} catch (InsufficientBalanceException e) {
    …
} finally {
    System.out.println("  Card returned.");
}
```

STEP 4. Three kinds of problem, three `catch` blocks. `NumberFormatException` must come **before** `IllegalArgumentException` because it's a child of it. `finally` prints `Card returned.` after **every** input, successful or not.

> **বাংলায়:** STEP 4-এ তিন ধরনের সমস্যা, তাই তিনটি `catch` block। `NumberFormatException` হলো `IllegalArgumentException`-এর child, তাই এটা **আগে** বসাতে হয়েছে। আর `finally` প্রতিটি ইনপুটের পরেই `Card returned.` প্রিন্ট করে, সফল হোক বা না হোক।

---

```java
try {
    transfer(rahim, robin, 1000.0);
    transfer(robin, rahim, 10000.0);
    System.out.println("Both transfers done.");                // skipped
} catch (InsufficientBalanceException e) {
```

STEP 5. The first transfer works. The second fails deep inside `withdraw()`; the exception travels up through `transfer()` into this `catch`, and `"Both transfers done."` is skipped.

> **বাংলায়:** STEP 5-এ প্রথম ট্রান্সফার ঠিকঠাক হয়। দ্বিতীয়টি `withdraw()`-এর ভেতরে ব্যর্থ হয়; exception `transfer()` পেরিয়ে এই `catch`-এ এসে পৌঁছায়, আর `"Both transfers done."` বাদ পড়ে।

---

```java
System.out.println("The program ended normally: every exception was handled.");
```

STEP 6. Without exception handling, the program would have crashed at STEP 2. Because every exception was caught, it reaches the last line.

> **বাংলায়:** exception handling না থাকলে প্রোগ্রাম STEP 2-তেই crash করত। প্রতিটি exception catch করা হয়েছে বলেই প্রোগ্রাম শেষ লাইন পর্যন্ত পৌঁছায়।

---

## 6. Expected output

### `java Main.java`

```
=== STEP 1: Everything works ===
Rahim Uddin withdrew 1000.0. Balance: 4000.0
Withdrawal successful.

=== STEP 2: Not enough money ===
Error: Cannot withdraw 3500.0 from ACC-1002: balance is only 2000.0
Short by: 1500.0

=== STEP 3: Invalid amount ===
Error: Deposit amount must be positive, but was -500.0

=== STEP 4: ATM inputs (multiple catch + finally) ===
ATM input: "1500"
Rahim Uddin withdrew 1500.0. Balance: 2500.0
  Card returned.
ATM input: "abc"
  Please type digits only.
  Card returned.
ATM input: "-200"
  Withdrawal amount must be positive, but was -200.0
  Card returned.
ATM input: "9000"
  Cannot withdraw 9000.0 from ACC-1001: balance is only 2500.0
  Card returned.

=== STEP 5: Transfers (an exception travels up) ===
Transferring 1000.0 from Rahim Uddin to Sabbir Hossain Robin...
Rahim Uddin withdrew 1000.0. Balance: 1500.0
Sabbir Hossain Robin deposited 1000.0. Balance: 3000.0
Transfer complete.
Transferring 10000.0 from Sabbir Hossain Robin to Rahim Uddin...
Transfer failed: Cannot withdraw 10000.0 from ACC-1002: balance is only 3000.0

=== Summary ===
Rahim Uddin  : 1500.0
Sabbir Hossain Robin : 3000.0
The program ended normally: every exception was handled.
```

**Why does `Card returned.` appear even after the successful `1500`?** Because `finally` runs every time, not only when something goes wrong.

**Why is `-200` shown as `-200.0`?** `parseInt` gives the `int` `-200`, but `withdraw` takes a `double`, so Java widens it to `-200.0` before the message is built.

**Why did Robin's balance stay `3000.0` after the failed transfer?** `withdraw()` threw *before* changing anything, and `to.deposit(amount)` never ran.

> **বাংলায়:** **সফল `1500`-এর পরেও `Card returned.` কেন?** কারণ `finally` প্রতিবারই চলে, শুধু সমস্যা হলে নয়। **`-200` কেন `-200.0` দেখাচ্ছে?** `parseInt` দেয় `int` `-200`, কিন্তু `withdraw` নেয় `double`, তাই message তৈরির আগেই জাভা এটাকে `-200.0` বানিয়ে ফেলে। **ব্যর্থ ট্রান্সফারের পরেও রবিনের ব্যালেন্স `3000.0` কেন?** কারণ `withdraw()` কিছু বদলানোর *আগেই* exception throw করেছে, আর `to.deposit(amount)` কখনো চলেনি।

### `java Practice.java`

```
=== Example 1: Built-in exceptions ===
ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
ArithmeticException: / by zero
NumberFormatException: For input string: "2024A"
NullPointerException: nickname is null, so it has no length()

=== Example 2: Entering marks ===
Robin: 88 saved
Rejected -> Marks for Arif must be between 0 and 100, but got 105
Rejected -> Marks for Mitu must be between 0 and 100, but got -5

=== Example 3: Online shop orders ===
Bought 2 x Keyboard = 3000.0
  Keyboard stock now: 3
Out of stock: Only 2 Monitor(s) left, but 3 were ordered (you can order up to 2)
  Monitor stock now: 2
Invalid order: Quantity must be at least 1, but was 0
  Keyboard stock now: 3

=== Example 4: Publishing posts ===
  publishPost: checking Rafi's post...
  publishPost: published -> Rafi: Learning exceptions today!
  publishPost: checking Rafi's post...
  main: could not publish: A post cannot be empty.
  publishPost: checking Rafi's post...
  main: could not publish: A post can have at most 40 characters, but this one has 48.

=== Example 5: try-with-resources ===
  [open]  Chat connection for Mitu
  Mitu says: Hi everyone!
  Mitu says: Is the lab test on Sunday?
  [close] Chat connection for Mitu closed
  [open]  Chat connection for Arif
  Arif says: Hello!
  [close] Chat connection for Arif closed
  Caught: Cannot send an empty message.
```

In Example 4, the `published ->` line is missing for the two bad posts: `validatePost()` threw, so the rest of `publishPost()` was skipped too. In Example 5, look at the last two lines: `[close]` comes **before** `Caught:`. try-with-resources closes the resource first, then runs the `catch`. And `This is never sent.` never appears.

> **বাংলায়:** Example 4-এ খারাপ দুটি পোস্টের জন্য `published ->` লাইন নেই: `validatePost()` exception throw করেছে, তাই `publishPost()`-এর বাকি অংশও বাদ পড়েছে। Example 5-এর শেষ দুই লাইন খেয়াল করো: `Caught:`-এর **আগে** `[close]` এসেছে। try-with-resources আগে resource বন্ধ করে, তারপর `catch` চালায়। আর `This is never sent.` কখনো প্রিন্ট হয়নি।

---

## 7. Common mistakes and how to fix them

These are the **real** messages the Java compiler prints, and the real behaviour at runtime.

| # | Mistake | Java says | Fix |
|---|---|---|---|
| 1 | Calling a method that throws a checked exception without a plan: `rahim.withdraw(1000.0);` | `unreported exception InsufficientBalanceException; must be caught or declared to be thrown` | Wrap it in `try-catch`, or add `throws InsufficientBalanceException` to your method |
| 2 | General catch before specific: `catch (Exception e)` then `catch (NumberFormatException e)` | `exception NumberFormatException has already been caught` | Put the child class first, the parent last |
| 3 | A `try` with nothing after it | `'try' without 'catch', 'finally' or resource declarations` | Add at least one `catch` or a `finally` |
| 4 | Catching a checked exception that can't happen: `catch (IOException e)` around `parseInt` | `exception IOException is never thrown in body of corresponding try statement` | Catch what the code really throws: `NumberFormatException` |
| 5 | Throwing something that isn't an exception: `throw "Not enough money";` | `incompatible types: String cannot be converted to Throwable` | Throw an exception object: `throw new IllegalArgumentException("Not enough money");` |
| 6 | A custom exception class without `extends`: `public class InsufficientBalanceException { … }` | `incompatible types: InsufficientBalanceException cannot be converted to Throwable` | Add `extends Exception` (or `extends RuntimeException`) |
| 7 | Writing `throws` inside a method body: `throws new IllegalArgumentException(…);` | `illegal start of expression` | `throw` in the body, `throws` in the header |
| 8 | Using a variable declared inside `try` after the block: `int age` inside, `println(age)` outside | `cannot find symbol` … `variable age` | Declare it **before** the `try` (with a starting value) |
| 9 | Parent and child in one multi-catch: `catch (NumberFormatException \| IllegalArgumentException e)` | `Alternatives in a multi-catch statement cannot be related by subclassing` | Catch only the parent, or use two separate catch blocks |
| 10 | Forgetting `super(message)` in a custom exception's constructor | **No error!** But `e.getMessage()` returns `null`, so the program prints `Error: null` | Always call `super(message);` |
| 11 | An empty `catch` block | **No error!** The problem is hidden and the result is silently wrong: `Cart total: 1700` | Print a clear message, or handle it properly (see 4.10) |
| 12 | Adding `throws` to `main` instead of handling the exception | Compiles, but the program still **crashes** with a stack trace (see 4.8) | Catch the exception where you can show a useful message |

Mistakes 10–12 are the sneaky ones: the compiler is happy, but the program misbehaves.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: checked exception throw করে এমন method কোনো পরিকল্পনা ছাড়া ডাকা; সাধারণ (`Exception`) catch আগে আর নির্দিষ্টটা পরে লেখা; `catch` বা `finally` ছাড়া শুধু `try` লেখা; যে checked exception ঘটতেই পারে না তা catch করা; exception নয় এমন কিছু (যেমন String) throw করা; custom exception-এ `extends Exception` লিখতে ভুলে যাওয়া; method-এর ভেতরে `throw`-এর জায়গায় `throws` লেখা; `try`-এর ভেতরে declare করা variable বাইরে ব্যবহার করা; আর multi-catch-এ parent ও child একসাথে রাখা। এগুলোতে কম্পাইলার নিজেই error দেয়।
>
> ১০ থেকে ১২ নম্বর ভুলগুলো সবচেয়ে চতুর, কারণ কম্পাইলার কিছুই বলে না: custom exception-এ `super(message)` না ডাকলে message হয়ে যায় `null`; খালি `catch` সমস্যা লুকিয়ে চুপচাপ ভুল ফল দেয়; আর `main`-এ শুধু `throws` লিখলে প্রোগ্রাম ঠিকই crash করে।

---

## 8. Comparing similar ideas

### Checked vs unchecked

| | Checked | Unchecked |
|---|---|---|
| Parent class | `Exception` (not `RuntimeException`) | `RuntimeException` |
| Compiler forces catch-or-declare? | Yes | No |
| Typical cause | Outside problems a correct program can meet | Bugs and invalid input |
| Example | `InsufficientBalanceException`, `IOException` | `InvalidMarksException`, `NullPointerException` |

> **বাংলায়:** checked exception-এর parent `Exception` (তবে `RuntimeException` নয়), আর কম্পাইলার এর জন্য catch বা declare করতে বাধ্য করে; এগুলো এমন বাইরের সমস্যা, যা নির্ভুল প্রোগ্রামেও ঘটে। unchecked exception-এর parent `RuntimeException`, কম্পাইলার জোর করে না; এগুলো সাধারণত bug বা ভুল ইনপুট থেকে আসে।

### `throw` vs `throws`

| | `throw` | `throws` |
|---|---|---|
| Where | Inside a method body | In a method header |
| What follows it | One exception **object**: `throw new X("…");` | One or more exception **class names**: `throws X, Y` |
| What it does | Actually throws the exception now | Warns callers that it *might* happen |
| Needed for | Any exception you want to raise | Checked exceptions that leave the method |

> **বাংলায়:** `throw` থাকে method-এর ভেতরে, এর পরে থাকে একটি exception **object**, আর এটা এই মুহূর্তে exception ছুড়ে দেয়। `throws` থাকে method-এর header-এ, এর পরে থাকে এক বা একাধিক exception **class-এর নাম**, আর এটা শুধু caller-কে জানায় যে exception আসতে *পারে*; যে checked exception method থেকে বাইরে যায়, তার জন্য এটা লাগে।

### `Error` vs `Exception`

| | `Error` | `Exception` |
|---|---|---|
| Problem with | The JVM / the environment | Your program's work |
| Examples | `OutOfMemoryError`, `StackOverflowError` | `IOException`, `ArithmeticException` |
| Should you catch it? | No | Yes, where you can handle it |

> **বাংলায়:** `Error` হলো JVM বা পরিবেশের গুরুতর সমস্যা (মেমরি শেষ, অসীম recursion); এগুলো catch করা উচিত নয়। `Exception` হলো প্রোগ্রামের কাজের মধ্যে ঘটা সমস্যা; যেখানে সামলানো সম্ভব, সেখানে এগুলো catch করো।

### `try`, `catch` and `finally`

| Block | Runs when | Used for |
|---|---|---|
| `try` | Always (until an exception happens) | The normal code that might fail |
| `catch` | Only if a matching exception happened | Reacting to the problem |
| `finally` | Always, after `try`/`catch` | Clean-up that must never be skipped |

> **বাংলায়:** `try`-তে থাকে স্বাভাবিক কোড, যেটা ব্যর্থ হতে পারে; exception না হওয়া পর্যন্ত এটা চলে। `catch` চলে শুধু মিলে যাওয়া exception ঘটলে, সমস্যায় সাড়া দেওয়ার জন্য। `finally` সবসময় চলে, এমন পরিষ্কারের কাজের জন্য যা কখনো বাদ দেওয়া যাবে না।

### Returning an error value vs throwing an exception

| | Return `false` / `-1` / print a message | Throw an exception |
|---|---|---|
| Can the caller ignore it? | Easily | Not a checked one: the compiler insists |
| Says *what* went wrong? | Hardly | Yes: the class name and the message |
| Who decides how to show it? | The method itself | The caller |
| Normal code and error code | Mixed together | Kept apart |

> **বাংলায়:** `false`/`-1` ফেরত দেওয়া বা method-এর ভেতরেই বার্তা প্রিন্ট করার পদ্ধতিতে caller সহজেই সমস্যাটা উপেক্ষা করতে পারে, কী ভুল হয়েছে তাও বোঝা যায় না, আর method নিজেই ঠিক করে ফেলে বার্তা কীভাবে দেখানো হবে। exception-এ class-এর নাম আর message দেখেই বোঝা যায় কী হয়েছে, checked হলে উপেক্ষা করা যায় না, আর কীভাবে দেখানো হবে তা caller ঠিক করে।

### `final` vs `finally`

| | `final` | `finally` |
|---|---|---|
| What it is | A keyword for variables, methods, classes (topic 01) | A block after `try`/`catch` |
| Meaning | "Cannot be changed / overridden / extended" | "Always run this code" |

(You may also hear of `finalize()`: an old method for clean-up that is deprecated today. Don't use it; use `finally` or try-with-resources.)

> **বাংলায়:** নাম কাছাকাছি হলেও এরা সম্পূর্ণ আলাদা। `final` (01 টপিক) মানে "বদলানো, override বা extend করা যাবে না"; আর `finally` হলো `try`/`catch`-এর পরের একটি block, যা "সবসময় চলবে"। `finalize()` নামে একটা পুরোনো method-এর কথাও শুনতে পারো; এটা এখন deprecated, ব্যবহার কোরো না। ভাইভায় "final, finally, finalize-এর পার্থক্য কী?" খুব পরিচিত প্রশ্ন।

### `try-catch-finally` vs `try-with-resources`

| | `try` + `finally` | `try-with-resources` |
|---|---|---|
| Who closes the resource? | You, in `finally` | Java, automatically |
| Can you forget to close it? | Yes | No |
| Requirement | None | The class implements `AutoCloseable` |

> **বাংলায়:** `try` + `finally`-তে resource বন্ধ করার দায়িত্ব তোমার, তাই ভুলে যাওয়ার সুযোগ থাকে। `try-with-resources`-এ জাভা নিজেই বন্ধ করে, ভুলে যাওয়ার প্রশ্নই নেই; শর্ত একটাই: class-কে `AutoCloseable` implement করতে হবে।

---

## 9. How to run

**In the terminal.** The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/04-Intermediate/04-Exception-Handling"

java Main.java        # also compiles BankAccount.java and InsufficientBalanceException.java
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

- **05-Advanced / 01-Collections:** lists, sets and maps throw exceptions you now recognise, such as `IndexOutOfBoundsException` (asking a list for an index it doesn't have) and `NullPointerException`.
- **05-Advanced / file I/O:** reading and writing files throws the **checked** `IOException` (for example `FileNotFoundException`), so the compiler will make you use `try-catch` or `throws`. Files must be closed, so **try-with-resources** becomes an everyday tool.
- **05-Advanced / JDBC:** every database call can throw the **checked** `SQLException`, and connections are closed with try-with-resources too.
- **06-Design-Patterns and 07-Projects:** in real applications, low-level code throws specific exceptions, and the layer that talks to the user catches them and shows a friendly message, exactly like the ATM in section 2.

> **বাংলায়:** পরের ধাপ **05-Advanced**-এ Collections (list, set, map) এমন exception দেয়, যেগুলো এখন তুমি চেনো, যেমন `IndexOutOfBoundsException` আর `NullPointerException`। ফাইল পড়া-লেখার (file I/O) সময় আসে **checked** `IOException`, তাই কম্পাইলার তোমাকে `try-catch` বা `throws` ব্যবহার করতে বাধ্য করবে; আর ফাইল বন্ধ করতে হয় বলে **try-with-resources** তখন প্রতিদিনের হাতিয়ার। JDBC দিয়ে ডেটাবেসের কাজেও আসে **checked** `SQLException`। আর আসল প্রজেক্টে নিচের স্তরের কোড নির্দিষ্ট exception throw করে, আর ইউজারের সাথে কথা বলা স্তর সেটা catch করে সুন্দর বার্তা দেখায়, ঠিক দ্বিতীয় অংশের ATM-এর মতো।

---

## 11. Quick revision notes

- An **exception** is an object describing a problem at runtime. Uncaught, it **crashes** the program and prints a **stack trace**.
- Hierarchy: `Throwable` → `Error` (don't catch) and `Exception` → `RuntimeException`.
- **Checked** = `Exception` but not `RuntimeException`: the compiler forces **catch or declare**. **Unchecked** = `RuntimeException` and its children.
- In `try`, the line that throws **stops** the block; the first matching `catch` runs; then the program continues.
- Multiple catch blocks: **specific (child) first, general (parent) last**.
- `finally` **always** runs, even after a `return`: use it for clean-up.
- `try (Resource r = …) { }` closes `r` automatically; the class must implement `AutoCloseable`.
- `throw` (in the body) throws **one object**; `throws` (in the header) **declares** possible checked exceptions.
- Custom exception: `extends Exception` (checked) or `extends RuntimeException` (unchecked), and call `super(message)`.
- Never leave a `catch` block empty; catch specific types; write messages that include the values.
- **Exam tip:** "Difference between `throw` and `throws`?" and "checked vs unchecked?" are the two most common viva questions on this topic. Give one example of each.
- **Exam tip:** "What is the output?" questions love `finally` with `return`: `finally` runs **before** the method actually returns.

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো একবার পড়ে নাও: exception হলো runtime-এর সমস্যার বিবরণ দেওয়া একটি object, catch না করলে প্রোগ্রাম crash করে; checked হলে কম্পাইলার catch বা declare করতে বাধ্য করে, unchecked (`RuntimeException`) হলে করে না; try-এর যে লাইনে exception হয় সেখানেই block থেমে যায়; catch-এ নির্দিষ্টটা আগে, সাধারণটা পরে; `finally` সবসময় চলে; try-with-resources নিজেই `close()` ডাকে; `throw` একটি object ছোড়ে, `throws` header-এ ঘোষণা দেয়; custom exception-এ `super(message)` ডাকতে ভুলো না; আর কখনো খালি catch রেখো না। ভাইভায় সবচেয়ে কমন প্রশ্ন: `throw` বনাম `throws`, আর checked বনাম unchecked; প্রতিটির একটা করে উদাহরণ দিতে পারলে ভালো।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Check your work against **`Solutions.md`** only after you've tried, then tell me when you're done and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। নিজে চেষ্টা করার পরেই কেবল **`Solutions.md`** খুলে মিলিয়ে দেখো, আর শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
