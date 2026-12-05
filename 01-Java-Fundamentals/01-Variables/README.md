# 01 · Variables

**Roadmap:** 01-Java-Fundamentals → **01-Variables** → 02-Data-Types → 03-Operators → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: a bank account |
| `Practice.java` | Five more examples: student, copy, cart, likes, delivery |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Stays empty until you've attempted the exercises and ask |

---

## 1. Why do we need variables?

A program has to remember things while it runs: a user's name, a bank balance, how many likes a post has. That information changes. If we typed the values straight into the code, we would have to edit and recompile the program every time a value changed.

A variable gives a value a **name**, so the program can store it, read it, and change it later.

> **বাংলায়:** প্রোগ্রাম চলার সময় অনেক তথ্য মনে রাখতে হয়, যেমন ইউজারের নাম, ব্যাংক ব্যালেন্স, বা কোনো পোস্টে কয়টা লাইক পড়েছে। এই তথ্যগুলো বারবার বদলায়। মানগুলো যদি সরাসরি কোডে লিখে রাখি, তাহলে প্রতিবার মান বদলালে কোড এডিট করে আবার কম্পাইল করতে হবে। ভেরিয়েবল একটি মানকে একটি **নাম** দেয়, ফলে প্রোগ্রাম সেই মানটি রাখতে, পড়তে এবং পরে বদলাতে পারে।

---

## 2. A real-world example: your bank account

Think about your bank account. The bank remembers three things about it:

| Information | Does it change? | Kind of data | Java type |
|---|---|---|---|
| Account holder's name | Rarely | Text | `String` |
| Account number | Never | Whole number | `int` |
| Balance | Every deposit and withdrawal | Number with paisa (decimal) | `double` |

Each of these is a **variable**. The kind of data decides the **type**.

> **বাংলায়:** তোমার ব্যাংক অ্যাকাউন্টের কথা ভাবো। ব্যাংক তিনটি জিনিস মনে রাখে: অ্যাকাউন্টধারীর নাম (খুব কম বদলায়), অ্যাকাউন্ট নম্বর (কখনো বদলায় না), আর ব্যালেন্স (প্রতিবার টাকা জমা দিলে বা তুললে বদলায়)। প্রতিটি তথ্যই একটি ভেরিয়েবল। তথ্যের ধরন অনুযায়ী টাইপ ঠিক হয়: নাম হলো লেখা (`String`), অ্যাকাউন্ট নম্বর পূর্ণসংখ্যা (`int`), আর ব্যালেন্সে পয়সা থাকতে পারে বলে দশমিক সংখ্যা (`double`)।

---

## 3. What is a variable?

A variable is a **named box in the computer's memory** that holds one value.

Every variable in Java has three parts:

| Part | Meaning | Example |
|---|---|---|
| **Type** | What kind of value the box can hold | `int` |
| **Name** | The label on the box | `age` |
| **Value** | What is inside the box right now | `20` |

```java
int age = 20;
```

Read it as: *"Create a box named `age` that holds whole numbers, and put `20` in it."*

> **বাংলায়:** ভেরিয়েবল হলো কম্পিউটারের মেমরিতে একটি **নাম দেওয়া বাক্স**, যার ভেতরে একটি মান থাকে। জাভাতে প্রতিটি ভেরিয়েবলের তিনটি অংশ: **টাইপ** (বাক্সে কোন ধরনের মান রাখা যাবে), **নাম** (বাক্সের গায়ের লেবেল), আর **মান** (এই মুহূর্তে বাক্সে কী আছে)। `int age = 20;` লাইনটি পড়বে এভাবে: "`age` নামে একটি বাক্স বানাও যেখানে পূর্ণসংখ্যা রাখা যায়, তারপর তাতে `20` রাখো।"

---

## 4. How variables work

### 4.1 Declaration: create the box

```java
int score;          // a box named score for whole numbers, empty for now
```

### 4.2 Assignment: put a value in the box

```java
score = 50;         // no type here: the box already exists
```

### 4.3 Initialization: both in one line

```java
int score = 50;     // create the box AND fill it
```

### 4.4 Updating: replace the old value

```java
score = 80;             // 50 is gone, score is now 80
score = score + 10;     // read 80, add 10, store 90 back into score
```

In Java, `=` does **not** mean "equals" like in math. It means: *"work out the value on the right, then **store** it in the variable on the left."* That is why `score = score + 10;` is perfectly normal in Java, even though it would be impossible in math.

> **বাংলায়:** **Declaration** মানে বাক্স তৈরি করা (এখনো খালি)। **Assignment** মানে বাক্সে মান রাখা। **Initialization** মানে এক লাইনেই দুটো কাজ: বাক্স তৈরি করে সাথে সাথে মান রাখা। পরে নতুন মান রাখলে পুরোনো মান মুছে যায়।
>
> জাভাতে `=` চিহ্নের মানে গণিতের মতো "সমান" নয়। এর মানে হলো: "ডান পাশের মান হিসাব করো, তারপর সেটা বাম পাশের ভেরিয়েবলে **রাখো**।" তাই গণিতে `score = score + 10` অসম্ভব হলেও জাভাতে এটা একদম স্বাভাবিক। আগে পুরোনো মান 80 পড়া হয়, তার সাথে 10 যোগ হয়, তারপর 90 আবার `score`-এ রাখা হয়।

### 4.5 Copying a value

```java
int a = 10;
int b = a;      // b gets a COPY of 10
a = 99;         // changing a does NOT change b
// now: a is 99, b is still 10
```

> **বাংলায়:** `int b = a;` লেখার সময় `b` পায় `a`-এর মানের একটি **কপি**। এরা দুটো আলাদা বাক্স। পরে `a` বদলালে `b`-এর কোনো পরিবর্তন হয় না।

### 4.6 The five types you need today

You will study types properly in the next topic (02-Data-Types). For now, these are enough:

| Type | Holds | Example |
|---|---|---|
| `int` | Whole numbers | `int age = 20;` |
| `double` | Decimal numbers | `double cgpa = 3.75;` |
| `String` | Text, in **double** quotes | `String name = "Rahim";` |
| `char` | One character, in **single** quotes | `char grade = 'A';` |
| `boolean` | Only `true` or `false` | `boolean isActive = true;` |

Note: `String` starts with a **capital S**. The other four are all lowercase.

> **বাংলায়:** আজকের জন্য শুধু এই পাঁচটি টাইপ জানলেই চলবে; পরের টপিকে (Data Types) বিস্তারিত শিখব। মনে রাখো: লেখা থাকে ডাবল কোটেশনে (`"Rahim"`), একটি অক্ষর থাকে সিঙ্গেল কোটেশনে (`'A'`), আর `String`-এর S বড় হাতের, বাকি চারটি টাইপ ছোট হাতের।

### 4.7 Naming rules (the compiler enforces these)

- A name can contain letters, digits, `_` and `$`.
- It **cannot start with a digit**: `2ndPrice` ✗
- It **cannot contain spaces**: `first name` ✗
- It **cannot be a Java keyword**: `int class = 5;` ✗ (`class`, `int`, `public`, `if` … are reserved)
- Java is **case-sensitive**: `age`, `Age` and `AGE` are three different variables.

### 4.8 Naming conventions (professionals follow these)

The compiler won't stop you if you break these, but other programmers will find your code hard to read.

- Use **camelCase**: start lowercase, capitalize each new word: `accountBalance`, `studentName`, `totalPrice`.
- Use **meaningful names**: `balance`, not `b` or `x1`.
- Make **booleans read like a yes/no question**: `isActive`, `hasFriends`, `isEnrolled`.

> **বাংলায়:** নামকরণের **নিয়ম** কম্পাইলার নিজেই যাচাই করে: নাম সংখ্যা দিয়ে শুরু হতে পারবে না, মাঝে স্পেস থাকতে পারবে না, আর জাভার কি-ওয়ার্ড (`int`, `class`, `public` ইত্যাদি) নাম হিসেবে ব্যবহার করা যাবে না। জাভা case-sensitive, অর্থাৎ `age` আর `Age` সম্পূর্ণ আলাদা দুটি ভেরিয়েবল। নিয়ম না মানলে কোড কম্পাইলই হবে না।
>
> আর **convention** হলো পেশাদার প্রোগ্রামারদের অভ্যাস: camelCase ব্যবহার করো (`accountBalance`) এবং অর্থবহ নাম দাও (`b`-এর বদলে `balance`)। এগুলো না মানলেও কোড চলবে, কিন্তু অন্যদের পক্ষে পড়া কঠিন হবে।

---

## 5. The code: `Main.java`, line by line

Open `Main.java` next to this file. Here is what each important line does.

---

```java
public class Main {
```

Every Java program lives inside a **class**. The file is named `Main.java`, so the public class must be named exactly `Main`, with the same capital M.

> **বাংলায়:** জাভার প্রতিটি প্রোগ্রাম একটি ক্লাসের ভেতরে থাকে। ফাইলের নাম `Main.java`, তাই public ক্লাসের নামও হুবহু `Main` হতে হবে, বড় হাতের M সহ।

---

```java
public static void main(String[] args) {
```

The **starting point**. When you run the program, the JVM looks for this exact line and executes the code inside it from top to bottom. You will learn what `public`, `static` and `void` mean in the OOP topics. For now, think of it as the program's front door.

> **বাংলায়:** এটা প্রোগ্রামের শুরুর জায়গা। প্রোগ্রাম রান করলে JVM ঠিক এই লাইনটি খুঁজে নেয় এবং এর ভেতরের কোড ওপর থেকে নিচে চালায়। `public`, `static`, `void`-এর অর্থ OOP টপিকে শিখব; আপাতত এটাকে প্রোগ্রামের প্রবেশদরজা হিসেবে ভাবো।

---

```java
String accountHolder = "Rahim Uddin";
int accountNumber = 1001;
double balance = 5000.0;
int transactionCount = 0;
```

Declaration and initialization in one line each: **type**, then **name**, then `=` and the **value**. `transactionCount` starts at `0` because no transactions have happened yet.

> **বাংলায়:** প্রতিটি লাইনে declaration আর initialization একসাথে: আগে **টাইপ**, তারপর **নাম**, তারপর `=` আর **মান**। এখনো কোনো লেনদেন হয়নি, তাই `transactionCount` শুরু হয় `0` থেকে।

---

```java
System.out.println("Holder       : " + accountHolder);
```

Prints one line. The `+` joins the text in quotes with the **value** stored in the variable. The variable name is *not* in quotes: `"accountHolder"` would print the word itself, not the value.

> **বাংলায়:** একটি লাইন প্রিন্ট করে। `+` কোটেশনের ভেতরের লেখার সাথে ভেরিয়েবলের **মান** জুড়ে দেয়। খেয়াল করো, ভেরিয়েবলের নাম কোটেশনের বাইরে। `"accountHolder"` লিখলে মান না দেখিয়ে শব্দটাই প্রিন্ট হতো।

---

```java
balance = balance + depositAmount;
```

**The most important line in this lesson.** There is no type at the start, because `balance` already exists: we are *updating* it, not creating it. Java works out the right side first (`5000.0 + 1500.0 = 6500.0`), then stores the result in `balance`. The old `5000.0` is gone.

> **বাংলায়:** **এই লাইনটাই আজকের মূল বিষয়।** শুরুতে টাইপ লেখা নেই, কারণ `balance` আগেই তৈরি হয়েছে; আমরা নতুন বাক্স বানাচ্ছি না, শুধু মান বদলাচ্ছি। জাভা আগে ডান পাশ হিসাব করে (`5000.0 + 1500.0 = 6500.0`), তারপর ফলাফল `balance`-এ রাখে। পুরোনো `5000.0` মুছে যায়।

---

```java
transactionCount = transactionCount + 1;
```

The **counter pattern**: take the old value, add 1, store it back. You will see this everywhere: likes on a post, items in a cart, login attempts.

> **বাংলায়:** এটা **কাউন্টার প্যাটার্ন**: পুরোনো মান নাও, 1 যোগ করো, আবার রেখে দাও। এটা সব জায়গায় দেখবে, যেমন পোস্টের লাইক, কার্টের আইটেম, বা লগইনের চেষ্টা গোনা।

---

```java
System.out.println();
```

With nothing inside the brackets, it prints an empty line. It's used here for spacing.

> **বাংলায়:** ব্র্যাকেটের ভেতরে কিছু না থাকলে এটা একটি খালি লাইন প্রিন্ট করে। এখানে আউটপুটে ফাঁকা জায়গা রাখার জন্য ব্যবহার করা হয়েছে।

---

```java
System.out.println(accountHolder + " made " + transactionCount + " transactions.");
System.out.println("Final balance: " + balance);
```

The same variables now print their **latest** values (`2` and `4500.0`), because every update replaced the old value.

> **বাংলায়:** একই ভেরিয়েবলগুলো এখন **সর্বশেষ** মান দেখাচ্ছে (`2` আর `4500.0`), কারণ প্রতিটি আপডেট পুরোনো মান বদলে দিয়েছে।

---

## 6. Expected output

```
=== Account Opened ===
Holder       : Rahim Uddin
Account No.  : 1001
Balance      : 5000.0

Deposited    : 1500.0
Balance      : 6500.0

Withdrew     : 2000.0
Balance      : 4500.0

=== Summary ===
Rahim Uddin made 2 transactions.
Final balance: 4500.0
```

**Why `5000.0` and not `5000`?** `balance` is a `double`, and Java always prints at least one decimal place for a `double`. `accountNumber` is an `int`, so it prints `1001` with no decimal. (In `Practice.java` you'll also see `1200.50` printed as `1200.5`: Java drops trailing zeros.)

> **বাংলায়:** ব্যালেন্স `5000` না দেখিয়ে `5000.0` দেখাচ্ছে, কারণ এটা `double`, আর জাভা `double` প্রিন্ট করার সময় অন্তত এক ঘর দশমিক দেখায়। অ্যাকাউন্ট নম্বর `int`, তাই দশমিক নেই। (`Practice.java`-তে দেখবে `1200.50` প্রিন্ট হচ্ছে `1200.5` হিসেবে, কারণ জাভা শেষের বাড়তি শূন্য বাদ দেয়।)

---

## 7. Common mistakes and how to fix them

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | Using a variable before giving it a value: `int total;` then `println(total);` | `variable total might not have been initialized` | Give it a value first: `int total = 0;` |
| 2 | Writing the type again when updating: `int age = 20;` then `int age = 21;` | `variable age is already defined in method main(String[])` | Drop the type on the update: `age = 21;` |
| 3 | Wrong kind of value: `int age = "20";` | `incompatible types: String cannot be converted to int` | Remove the quotes: `int age = 20;` |
| 4 | Different capital letters: `int Age = 20;` then `println(age);` | `cannot find symbol … variable age` | Use exactly the same spelling and case |
| 5 | Forgetting the semicolon: `int age = 20` | `';' expected` | Every statement ends with `;` |
| 6 | Lowercase string: `string name = "Rahim";` | `cannot find symbol … class string` | Capital S: `String` |
| 7 | Name starts with a digit: `int 2ndPrice = 450;` | `not a statement` and `';' expected` | Start with a letter: `secondPrice` |
| 8 | Using a variable outside the `{ }` block it was created in | `cannot find symbol … variable bonus` | Declare it *before* the block so it's visible after it |

**Tip:** the compiler doesn't always show every error at once. It reports the "grammar" errors (like a missing `;`) first. Fix those, compile again, and new errors may appear. That's normal.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: মান দেওয়ার আগেই ভেরিয়েবল ব্যবহার করা; আপডেট করার সময় আবার টাইপ লিখে ফেলা (তাতে একই নাম দুইবার declare হয়ে যায়); ভুল টাইপের মান রাখা; বানানে বা বড়-ছোট হাতের অক্ষরে গরমিল; সেমিকোলন ভুলে যাওয়া; `string` ছোট হাতে লেখা; নাম সংখ্যা দিয়ে শুরু করা; আর `{ }` ব্লকের ভেতরে তৈরি ভেরিয়েবল ব্লকের বাইরে ব্যবহার করা।
>
> কম্পাইলারের error message মনোযোগ দিয়ে পড়ো। সেটা লাইন নম্বরসহ ঠিক কী ভুল হয়েছে বলে দেয়। কম্পাইলার সব error একবারে নাও দেখাতে পারে: আগে "ব্যাকরণগত" ভুল (যেমন `;` নেই) দেখায়, সেগুলো ঠিক করে আবার কম্পাইল করলে নতুন error আসতে পারে। এটা স্বাভাবিক।

---

## 8. Comparing similar ideas

### Declaration vs Assignment vs Initialization

| Term | Example | What happens |
|---|---|---|
| Declaration | `int score;` | Box created, empty |
| Assignment | `score = 50;` | Value put in an existing box |
| Initialization | `int score = 50;` | Both at once |

### `=` vs `==`

| Symbol | Meaning | Example |
|---|---|---|
| `=` | **Store** a value | `balance = 4500.0;` |
| `==` | **Compare** two values, giving `true` or `false` | `if (a == random)` |

In your GuessTheNumber game, `if(a==random)` compares the two numbers. If you accidentally write `if(a=random)`, the compiler stops you with: `incompatible types: int cannot be converted to boolean`.

> **বাংলায়:** `=` মান **রাখে**, আর `==` দুটি মান **তুলনা** করে `true` বা `false` দেয়। তোমার GuessTheNumber গেমে `if(a==random)` দুটি সংখ্যা তুলনা করছে। ভুল করে `if(a=random)` লিখলে কম্পাইলার error দেবে।

### Variable vs Constant

A **constant** is a variable whose value can never change after it's set. You make one with the word `final`:

```java
final double VAT_RATE = 0.15;
VAT_RATE = 0.10;   // error: cannot assign a value to final variable VAT_RATE
```

Constants are named in `UPPER_SNAKE_CASE`. You will study `final` properly later; for now, just recognize it.

> **বাংলায়:** **Constant** হলো এমন ভেরিয়েবল, যার মান একবার দেওয়ার পর আর বদলানো যায় না। এর জন্য সামনে `final` লিখতে হয়। Constant-এর নাম সাধারণত বড় হাতের অক্ষরে, শব্দের মাঝে `_` দিয়ে লেখা হয় (`VAT_RATE`)। `final` নিয়ে বিস্তারিত পরে শিখব, আপাতত শুধু চিনে রাখো।

---

## 9. How to compile and run

Java runs a program in **two steps**:

```
Main.java  ──javac──►  Main.class  ──java (JVM)──►  output
(source code)          (bytecode)
```

1. `javac` (the **compiler**, part of the JDK) checks your code and translates `Main.java` into `Main.class` (bytecode).
2. `java` starts the **JVM**, which runs that bytecode.

**In the terminal.** The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/01-Java-Fundamentals/01-Variables"

javac Main.java      # step 1: compile (creates Main.class)
java Main            # step 2: run (no .java, no .class at the end!)

java Main.java       # shortcut: compile and run in one step
```

**In VS Code:** open `Main.java` and click the small **Run** link that appears just above `public static void main`.

> **বাংলায়:** জাভা প্রোগ্রাম দুই ধাপে চলে। প্রথমে `javac` (JDK-এর কম্পাইলার) তোমার কোড যাচাই করে `Main.java` সোর্স কোডকে `Main.class` বাইটকোডে রূপান্তর করে। তারপর `java` কমান্ড JVM চালু করে, আর JVM সেই বাইটকোড রান করে। খেয়াল করো, `java Main` লেখার সময় শেষে `.java` বা `.class` লিখতে হয় না।
>
> শর্টকাট `java Main.java` দুটো ধাপ একসাথে করে। ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লিখতে হবে। VS Code-এ `main` মেথডের ঠিক ওপরে **Run** লেখাটিতে ক্লিক করলেও চলবে।

---

## 10. Looking ahead: variables in OOP

In the OOP topics, variables move **inside a class** and become **attributes** (also called **fields**). You've already seen this in class: in your `VirtualPet` class, `String Name; int Hunger;` are variables that belong to each pet object. Everything here about types, names and updating applies there too.

One professional habit to start now: attribute names should be camelCase as well, so `name` and `hunger` rather than `Name` and `Hunger`.

> **বাংলায়:** OOP টপিকে ভেরিয়েবলগুলো **ক্লাসের ভেতরে** চলে যাবে এবং তখন সেগুলোকে বলা হবে **attribute** বা **field**। ক্লাসে তুমি এটা দেখেছ: `VirtualPet` ক্লাসের `String Name; int Hunger;` হলো এমন ভেরিয়েবল, যা প্রতিটি pet object-এর নিজস্ব। আজ টাইপ, নামকরণ আর মান আপডেট করা নিয়ে যা শিখলে, সেখানেও একই নিয়ম খাটবে। একটি পেশাদার অভ্যাস এখন থেকেই শুরু করো: attribute-এর নামও camelCase-এ লেখো, অর্থাৎ `Name`-এর বদলে `name`, `Hunger`-এর বদলে `hunger`।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Tell me when you're done, and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
