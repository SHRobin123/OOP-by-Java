# 02 · Data Types

**Roadmap:** 01-Variables → **02-Data-Types** → 03-Operators → 04-Conditions → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: a product listing in an online shop |
| `Practice.java` | Five more examples: student average, bank interest, view counter, Unicode, limits |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need data types?

Inside the computer, everything is stored as 0s and 1s. When you create a variable, Java has to know three things:

1. **How much memory** to set aside for it.
2. **Which values** are allowed in it (a whole number? text? true/false?).
3. **What you can do** with it. You can multiply two prices, but multiplying two names makes no sense.

The **data type** answers all three questions. Java checks types when it **compiles** your code, so many mistakes (like putting the text `"twenty"` into an age) are caught before the program even runs.

> **বাংলায়:** কম্পিউটারের ভেতরে সবকিছু 0 আর 1 হিসেবে জমা থাকে। তুমি যখন একটি ভেরিয়েবল বানাও, জাভাকে তিনটি জিনিস জানতে হয়: এর জন্য **কতটুকু মেমরি** রাখতে হবে, এতে **কোন ধরনের মান** রাখা যাবে (পূর্ণসংখ্যা, লেখা, নাকি true/false), আর এটা দিয়ে **কী কী কাজ** করা যাবে। দুটি দাম গুণ করা যায়, কিন্তু দুটি নাম গুণ করার কোনো মানে নেই। **ডেটা টাইপ** এই তিনটি প্রশ্নের উত্তর দেয়। জাভা কম্পাইল করার সময়ই টাইপ যাচাই করে, তাই অনেক ভুল (যেমন বয়সের জায়গায় `"twenty"` লেখা) প্রোগ্রাম চালানোর আগেই ধরা পড়ে।

---

## 2. A real-world example: a product page in an online shop

Open any product page in an online shop. Behind it, the shop stores different **kinds** of information:

| Information | Example | Kind of data | Java type |
|---|---|---|---|
| Product name | Cotton T-Shirt | Text | `String` |
| Product ID | 500123 | Whole number | `int` |
| Price | 1250.50 | Decimal number | `double` |
| Size | M | One character | `char` |
| In stock? | yes | Yes / no | `boolean` |
| Star rating | 4 | Very small whole number (1 to 5) | `byte` |
| Items in the warehouse | 1250 | Small whole number | `short` |
| Total units ever sold | 3,000,000,000 | Huge whole number | `long` |
| Weight | 0.25 kg | Decimal, low precision is fine | `float` |

Choosing a type is like choosing a container. You don't keep one spoon of salt in a 50-litre drum, and you can't pour 50 litres of water into a cup. Each type is a container of a fixed size for one kind of thing.

> **বাংলায়:** যেকোনো অনলাইন শপের একটি প্রোডাক্ট পেজ খোলো। এর পেছনে শপটি নানা **ধরনের** তথ্য রাখে: নাম হলো লেখা, প্রোডাক্ট আইডি পূর্ণসংখ্যা, দাম দশমিক সংখ্যা, সাইজ একটি অক্ষর, স্টকে আছে কি না সেটা হ্যাঁ/না, আর মোট বিক্রির সংখ্যা বিশাল একটি পূর্ণসংখ্যা। টাইপ বেছে নেওয়া অনেকটা পাত্র বেছে নেওয়ার মতো: এক চামচ লবণ রাখতে কেউ ৫০ লিটারের ড্রাম ব্যবহার করে না, আবার ৫০ লিটার পানি একটি কাপে ঢোকানোও যায় না। প্রতিটি টাইপ হলো নির্দিষ্ট মাপের একটি পাত্র, যেখানে নির্দিষ্ট ধরনের জিনিস রাখা যায়।

---

## 3. What is a data type?

A **data type** tells Java what kind of value a variable can hold, how much memory it uses, and what operations are allowed on it.

Java has two families of types:

| Family | What the variable holds | Examples | Names start with |
|---|---|---|---|
| **Primitive** | The value itself | `int`, `double`, `char`, `boolean` (8 in total) | a lowercase letter |
| **Reference** (non-primitive) | A *reference* (an arrow) pointing to an object somewhere else in memory | `String`, arrays, and every class you write (`Car`, `Student`) | a capital letter |

```
int age = 20;               age  [ 20 ]                  the box holds the value itself
String name = "Rahim";      name [ ●-]----> "Rahim"      the box holds an arrow to an object
```

> **বাংলায়:** **ডেটা টাইপ** জাভাকে বলে দেয় একটি ভেরিয়েবলে কোন ধরনের মান রাখা যাবে, এটা কতটুকু মেমরি নেবে, আর এর ওপর কী কী কাজ করা যাবে। জাভাতে টাইপ দুই পরিবারের। **Primitive** টাইপে বাক্সের ভেতরে সরাসরি মানটাই থাকে; এগুলো মোট ৮টি, আর সবগুলোর নাম ছোট হাতের অক্ষরে। **Reference** টাইপে বাক্সের ভেতরে মান থাকে না, থাকে একটি তীরচিহ্নের মতো ঠিকানা (reference), যা মেমরির অন্য জায়গায় থাকা একটি অবজেক্টকে দেখায়। `String`, array, আর তুমি নিজে যে ক্লাস লেখো (`Car`, `Student`), সবই reference টাইপ, আর এদের নাম বড় হাতের অক্ষর দিয়ে শুরু হয়।

---

## 4. How data types work

### 4.1 The 8 primitive types

| Type | Size | Range (what fits inside) | Typical use | Example |
|---|---|---|---|---|
| `byte` | 1 byte (8 bits) | -128 to 127 | Tiny numbers, raw file data | `byte rating = 4;` |
| `short` | 2 bytes (16 bits) | -32,768 to 32,767 | Small numbers (rarely used) | `short stock = 1250;` |
| `int` | 4 bytes (32 bits) | -2,147,483,648 to 2,147,483,647 (about ±2.1 billion) | **Default for whole numbers** | `int productId = 500123;` |
| `long` | 8 bytes (64 bits) | -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807 (about ±9.2 × 10¹⁸) | Very large whole numbers | `long views = 3_000_000_000L;` |
| `float` | 4 bytes (32 bits) | about ±3.4 × 10³⁸, **~7** correct digits | Decimals where precision matters less | `float weight = 0.25f;` |
| `double` | 8 bytes (64 bits) | about ±1.8 × 10³⁰⁸, **~15–16** correct digits | **Default for decimals** | `double price = 1250.50;` |
| `char` | 2 bytes (16 bits) | One Unicode character (codes 0 to 65,535) | A single letter, digit or symbol | `char size = 'M';` |
| `boolean` | Not fixed by Java (it stores 1 bit of information) | `true` or `false` only | Yes/no facts | `boolean inStock = true;` |

The commas in the ranges are only there to help you read; never type commas inside a number in Java.

> **বাংলায়:** জাভায় ৮টি primitive টাইপ আছে। পূর্ণসংখ্যার জন্য চারটি: `byte`, `short`, `int`, `long`, যাদের আকার যথাক্রমে ১, ২, ৪ আর ৮ বাইট। যত বড় আকার, তত বড় সংখ্যা ধরে। দশমিক সংখ্যার জন্য দুটি: `float` (৪ বাইট, প্রায় ৭ ঘর পর্যন্ত নির্ভুল) আর `double` (৮ বাইট, প্রায় ১৫–১৬ ঘর পর্যন্ত নির্ভুল)। একটি অক্ষরের জন্য `char`, আর হ্যাঁ/না বোঝাতে `boolean`, যার মান শুধু `true` বা `false`। টেবিলের range-এ কমা দেওয়া হয়েছে শুধু পড়ার সুবিধার জন্য; জাভা কোডে সংখ্যার ভেতরে কখনো কমা লিখবে না।

### 4.2 Literals and suffixes (`L` and `f`)

A **literal** is a value you type directly into the code: `20`, `3.75`, `'A'`, `"Rahim"`, `true`.

Java gives every literal a type automatically:

- A whole number like `500123` is an **`int`** literal.
- A decimal like `1250.50` is a **`double`** literal.

So when you want something else, you add a **suffix**:

```java
long totalUnitsSold = 3_000_000_000L;   // L = "this is a long literal"
float weightKg = 0.25f;                 // f = "this is a float literal"

long views = 3000000000;   // error: integer number too large
float weight = 0.25;       // error: possible lossy conversion from double to float
```

Two extra tips:

- Use a **capital `L`**. A small `l` looks almost exactly like the digit `1`.
- You may put **underscores** inside long numbers to make them readable: `3_000_000_000L` is the same as `3000000000L`. Java ignores them, and they are never printed.

> **বাংলায়:** কোডে সরাসরি যে মান লিখে দাও (`20`, `3.75`, `'A'`, `"Rahim"`, `true`), তাকে বলে **literal**। জাভা নিজে থেকেই প্রতিটি literal-এর টাইপ ধরে নেয়: পূর্ণসংখ্যা মানেই `int`, আর দশমিক সংখ্যা মানেই `double`। তাই `int`-এর সীমার চেয়ে বড় সংখ্যা লিখতে চাইলে শেষে `L` দিতে হয়, আর `float`-এ দশমিক রাখতে চাইলে শেষে `f` দিতে হয়। না দিলে কম্পাইলার error দেয়। ছোট হাতের `l` দেখতে প্রায় `1`-এর মতো, তাই সবসময় বড় হাতের `L` লিখবে। বড় সংখ্যা সহজে পড়ার জন্য মাঝে `_` দেওয়া যায় (`3_000_000_000L`); জাভা এগুলো উপেক্ষা করে, আর প্রিন্টের সময়ও এগুলো দেখায় না।

### 4.3 `int` and `double`: the default choices

Unless you have a good reason, use **`int` for whole numbers** and **`double` for decimals**. Professionals do this because:

- Literals are already `int` and `double`, so you never need a suffix or a cast.
- Java does arithmetic on `byte` and `short` as `int` anyway, so using them often causes errors:

```java
byte a = 10;
byte b = 20;
byte sum = a + b;    // error: incompatible types: possible lossy conversion from int to byte
int total = a + b;   // fine: 30
```

Switch to `long` only when a value can go past about 2.1 billion (world population, view counts, money stored in paisa). Use `float` only when you are told to, or when storing millions of decimals where memory matters.

> **বাংলায়:** বিশেষ কোনো কারণ না থাকলে **পূর্ণসংখ্যার জন্য `int`** আর **দশমিকের জন্য `double`** ব্যবহার করো। কারণ literal-গুলো এমনিতেই `int` আর `double`, তাই suffix বা cast লাগে না। তাছাড়া জাভা `byte` আর `short`-এর যোগ-বিয়োগ আসলে `int` হিসেবেই করে, তাই ফলাফল আবার `byte`-এ রাখতে গেলে error আসে (ওপরের উদাহরণ দেখো)। মান যদি প্রায় ২১০ কোটি (2.1 billion) ছাড়িয়ে যেতে পারে, যেমন পৃথিবীর জনসংখ্যা, ভিউ সংখ্যা, বা পয়সায় হিসাব করা টাকা, তখন `long` নাও। `float` তখনই নেবে যখন বলা হবে, অথবা লাখ লাখ দশমিক সংখ্যা রাখতে গিয়ে মেমরি বাঁচানো জরুরি হবে।

### 4.4 `String`: a reference type

`String` holds text of any length, even empty text `""`. It is **not** one of the 8 primitives: it is a **class**, which is why it starts with a capital `S`.

Because a `String` is an object, it comes with built-in **methods** (actions you can ask it to do). Primitives have no methods.

```java
String name = "Sabbir Hossain Robin";
System.out.println(name.length());        // 12 (the space counts too)
System.out.println(name.toUpperCase());   // SABBIR HOSSAIN ROBIN
```

Watch the quotes: `'A'` (single quotes) is a `char`, exactly one character. `"A"` (double quotes) is a `String` that happens to contain one character.

> **বাংলায়:** `String` যেকোনো দৈর্ঘ্যের লেখা রাখতে পারে, এমনকি ফাঁকা লেখাও (`""`)। এটা ৮টি primitive-এর একটি নয়; এটা একটি **ক্লাস**, তাই এর S বড় হাতের। `String` একটি অবজেক্ট বলে এর সাথে কিছু তৈরি-করা **মেথড** থাকে, যেমন `length()` লেখার দৈর্ঘ্য বলে আর `toUpperCase()` সব অক্ষর বড় হাতের করে দেয়। Primitive টাইপের কোনো মেথড নেই। কোটেশন খেয়াল করো: `'A'` হলো `char` (ঠিক একটি অক্ষর), আর `"A"` হলো এমন একটি `String`, যার ভেতরে একটি অক্ষর আছে।

### 4.5 Widening: small to big happens automatically

Converting a value to a **bigger** type is always safe, like pouring a glass of water into a bucket. Java does it for you, silently. This is called **widening**.

```
byte → short → int → long → float → double
                ↑
              char
```

```java
int quantity = 3;
double q = quantity;                       // 3 becomes 3.0 automatically
double subtotal = 1250.50 * quantity;      // quantity is widened to 3.0 before multiplying
```

When an expression mixes types, Java widens the smaller one first, so the result has the **bigger** type: `int * double` gives a `double`.

> **বাংলায়:** ছোট টাইপ থেকে **বড়** টাইপে মান নেওয়া সবসময় নিরাপদ, ঠিক যেমন এক গ্লাস পানি বালতিতে ঢাললে কখনো উপচে পড়ে না। জাভা এটা নিজে থেকেই, চুপচাপ করে দেয়; একে বলে **widening**। ওপরের তীরচিহ্নের দিকে (byte থেকে double পর্যন্ত) রূপান্তর স্বয়ংক্রিয়। কোনো হিসাবে দুই রকম টাইপ মিশে থাকলে জাভা আগে ছোটটাকে বড় করে নেয়, তাই ফলাফল হয় **বড়** টাইপের: `int * double` দিলে ফলাফল `double`।

### 4.6 Narrowing: big to small needs an explicit cast

Converting to a **smaller** type can lose data, like pouring a bucket into a glass. Java refuses to do it silently. You must write the target type in brackets. This is called a **cast**.

```java
double subtotal = 3751.5;
// int wholeTaka = subtotal;            // error: possible lossy conversion from double to int
int wholeTaka = (int) subtotal;         // 3751: the .5 is CHOPPED OFF, not rounded
long rounded = Math.round(subtotal);    // 3752: real rounding
byte small = (byte) 130;                // -126: 130 doesn't fit in a byte, so it wraps around
```

By writing `(int)`, you are telling Java: *"I know I might lose something. Do it anyway."* A cast to `int` always throws away the decimal part (`(int) 3.99` is `3`, `(int) -3.9` is `-3`).

> **বাংলায়:** বড় টাইপ থেকে **ছোট** টাইপে নিলে তথ্য হারিয়ে যেতে পারে, যেমন বালতির পানি গ্লাসে ঢাললে উপচে পড়ে। তাই জাভা এটা নিজে থেকে করে না; তোমাকে ব্র্যাকেটে লক্ষ্য টাইপ লিখে দিতে হয়, যেমন `(int)`। একে বলে **cast** বা **narrowing**। `(int)` লিখে তুমি জাভাকে বলছ, "আমি জানি কিছু হারাতে পারে, তবুও করো।" মনে রাখবে: `(int)` দশমিক অংশ **কেটে ফেলে**, রাউন্ড করে না। `(int) 3751.5` হয় `3751`, `3752` নয়। ঠিকমতো রাউন্ড করতে চাইলে `Math.round()` ব্যবহার করো।

### 4.7 Integer division vs decimal division

This is the most common data-type bug in student programs:

- **`int / int` gives an `int`.** The decimal part is thrown away: `7 / 2` is `3`.
- If **at least one side is a decimal**, the answer is a decimal: `7 / 2.0` is `3.5`.

```java
int totalStars = 23;
int reviewCount = 5;
System.out.println(totalStars / reviewCount);              // 4    (int / int)
System.out.println((double) totalStars / reviewCount);     // 4.6  (double / int)
System.out.println((double) (totalStars / reviewCount));   // 4.0  (cast came too late!)
```

In the last line, the brackets force `23 / 5` to happen first, as integer division (`4`). Only then is `4` turned into `4.0`. Storing the answer in a `double` variable doesn't help either: `double avg = 23 / 5;` is still `4.0`. **Cast one of the numbers before dividing.**

> **বাংলায়:** স্টুডেন্টদের প্রোগ্রামে এটাই সবচেয়ে বেশি হওয়া ভুল। **`int`-কে `int` দিয়ে ভাগ করলে ফলাফলও `int` হয়**, দশমিক অংশ ফেলে দেওয়া হয়: `7 / 2` হলো `3`। কিন্তু দুই পাশের **অন্তত একটি দশমিক** হলে ফলাফল দশমিক হয়: `7 / 2.0` হলো `3.5`। শেষ লাইনে ব্র্যাকেটের কারণে আগে `23 / 5` পূর্ণসংখ্যার ভাগ হয়ে `4` হয়ে গেছে, তারপর সেটা `4.0` হয়েছে; তাই cast কোনো কাজে আসেনি। ফলাফল `double` ভেরিয়েবলে রাখলেও লাভ নেই: `double avg = 23 / 5;` তবুও `4.0`। তাই **ভাগ করার আগেই** একটি সংখ্যাকে cast করো।

### 4.8 Overflow: when a number goes past the limit

Think of an old car's odometer with 6 digits. After `999999` it rolls over to `000000`. A Java `int` does the same thing: one step past its maximum, it **wraps around** to its most negative value. There is **no error and no warning**: just a wrong answer.

```java
int maxInt = Integer.MAX_VALUE;   // 2147483647
int tooBig = maxInt + 1;          // -2147483648 (overflow!)
long safe = 2147483647L + 1;      // 2147483648 (a long has room)
```

`Integer.MAX_VALUE` is a ready-made constant holding the biggest `int`. There are similar ones for the other types: `Byte.MAX_VALUE`, `Long.MIN_VALUE`, and so on (see Example 5 in `Practice.java`).

> **বাংলায়:** পুরোনো গাড়ির ৬ ঘরের মিটারের কথা ভাবো: `999999`-এর পর সেটা আবার `000000` হয়ে যায়। জাভার `int`-ও একই কাজ করে: সর্বোচ্চ মানের পর আর এক বাড়ালেই সেটা ঘুরে সবচেয়ে ছোট ঋণাত্মক মানে চলে যায়। একে বলে **overflow**। এতে **কোনো error বা warning আসে না**, শুধু উত্তরটা ভুল হয়ে যায়; তাই এটা বিপজ্জনক। মান অনেক বড় হতে পারলে শুরু থেকেই `long` ব্যবহার করো। `Integer.MAX_VALUE` হলো জাভার তৈরি করে রাখা একটি constant, যাতে `int`-এর সবচেয়ে বড় মান আছে; অন্য টাইপের জন্যও এমন আছে, যেমন `Byte.MAX_VALUE`, `Long.MIN_VALUE`।

### 4.9 `char` and `int`: every character is a number

A computer can only store numbers, so every character has a number code, defined by a worldwide standard called **Unicode**. Java's `char` *is* that number.

| Characters | Codes |
|---|---|
| `'A'` to `'Z'` | 65 to 90 |
| `'a'` to `'z'` | 97 to 122 |
| `'0'` to `'9'` | 48 to 57 |
| `' '` (space) | 32 |
| `'অ'`, `'ক'` (Bangla) | 2437, 2453 |

```java
char size = 'M';
int code = size;                       // char -> int is widening: 77
char next = (char) ('A' + 1);          // int -> char needs a cast: 'B'
System.out.println('A' + 1);           // 66: char + int gives an int!
int digitValue = '7' - '0';            // 55 - 48 = 7
```

> **বাংলায়:** কম্পিউটার শুধু সংখ্যা রাখতে পারে, তাই প্রতিটি অক্ষরের একটি সংখ্যা-কোড আছে, যা **Unicode** নামের একটি আন্তর্জাতিক মান (standard) ঠিক করে দেয়। জাভার `char` আসলে সেই সংখ্যাটাই। `'A'` হলো 65, `'a'` হলো 97, `'0'` হলো 48, আর বাংলা `'ক'` হলো 2453। `char` থেকে `int`-এ নেওয়া widening, তাই স্বয়ংক্রিয়; কিন্তু `int` থেকে `char`-এ নিতে cast লাগে। সাবধান: `'A' + 1` প্রিন্ট করলে `B` নয়, `66` আসে, কারণ `char` আর `int` যোগ করলে ফলাফল `int` হয়। অক্ষর চাইলে `(char) ('A' + 1)` লিখতে হবে।

---

## 5. The code: `Main.java`, line by line

Open `Main.java` next to this file. Here is what each important line does.

---

```java
byte rating = 4;
short stockQuantity = 1250;
```

A star rating is always 1 to 5, so a `byte` (up to 127) is big enough. The stock fits easily in a `short`. These lines are here so you see every primitive type in action. In your own programs, `int` would be perfectly fine for both.

> **বাংলায়:** স্টার রেটিং সবসময় ১ থেকে ৫, তাই `byte` (সর্বোচ্চ 127) যথেষ্ট। স্টকের সংখ্যাও সহজে `short`-এ এঁটে যায়। এই লাইনগুলো রাখা হয়েছে যাতে তুমি ৮টি primitive টাইপই ব্যবহার হতে দেখো। নিজের প্রোগ্রামে এই দুটির জন্য `int` নিলেও একদম ঠিক আছে।

---

```java
long totalUnitsSold = 3_000_000_000L;
```

Three billion is bigger than `int`'s maximum (about 2.1 billion), so it needs a `long`. The `L` marks the literal as a `long`; without it, the compiler says `integer number too large`. The underscores are just for your eyes.

> **বাংলায়:** ৩০০ কোটি (3 billion) `int`-এর সর্বোচ্চ সীমা (প্রায় ২১০ কোটি) ছাড়িয়ে যায়, তাই `long` লাগবে। শেষের `L` জানিয়ে দেয় যে এটা `long` literal; `L` না দিলে কম্পাইলার বলবে `integer number too large`। মাঝের `_` শুধু তোমার পড়ার সুবিধার জন্য।

---

```java
float weightKg = 0.25f;
double price = 1250.50;
```

`0.25` on its own is a `double` literal, so storing it in a `float` needs the `f`. `price` has no suffix because `double` is the default for decimals.

> **বাংলায়:** শুধু `0.25` লিখলে সেটা `double` literal, তাই `float`-এ রাখতে শেষে `f` দিতে হয়। `price`-এ কোনো suffix নেই, কারণ দশমিকের ডিফল্ট টাইপই `double`।

---

```java
char size = 'M';
boolean inStock = true;
String productName = "Cotton T-Shirt";
```

A `char` uses **single** quotes and holds exactly one character. A `boolean` holds only `true` or `false` (no quotes: they are keywords). A `String` uses **double** quotes and is a reference type, not a primitive.

> **বাংলায়:** `char`-এ **সিঙ্গেল** কোটেশন, আর এতে ঠিক একটি অক্ষর থাকে। `boolean`-এ শুধু `true` বা `false` থাকে, কোনো কোটেশন ছাড়া, কারণ এগুলো জাভার keyword। `String`-এ **ডাবল** কোটেশন, আর এটা primitive নয়, reference টাইপ।

---

```java
double subtotal = price * quantity;
```

**Widening in action.** `price` is a `double` and `quantity` is an `int`. Java automatically widens `quantity` from `3` to `3.0`, multiplies, and the result `3751.5` is a `double`.

> **বাংলায়:** এখানে **widening** ঘটছে। `price` হলো `double`, আর `quantity` হলো `int`। জাভা নিজে থেকেই `quantity`-কে `3` থেকে `3.0` বানিয়ে নেয়, তারপর গুণ করে; ফলাফল `3751.5`, যা একটি `double`।

---

```java
int wholeTaka = (int) subtotal;
long rounded = Math.round(subtotal);
```

**Narrowing needs a cast.** `(int)` chops off the decimal part, so `3751.5` becomes `3751`. `Math.round()` rounds properly to `3752`. Note that `Math.round()` of a `double` returns a `long`, which is why `rounded` is a `long`.

> **বাংলায়:** **Narrowing-এর জন্য cast লাগে।** `(int)` দশমিক অংশ কেটে ফেলে, তাই `3751.5` হয়ে যায় `3751`। আর `Math.round()` ঠিকমতো রাউন্ড করে `3752` দেয়। খেয়াল করো, `double`-এর ওপর `Math.round()` একটি `long` ফেরত দেয়, তাই `rounded` ভেরিয়েবলটি `long`।

---

```java
int intAverage = totalStars / reviewCount;
double realAverage = (double) totalStars / reviewCount;
```

**The division trap.** `23 / 5` with two `int`s gives `4`; the `.6` is lost. In the second line, `(double)` turns `23` into `23.0` *before* dividing, so the division is done with decimals and gives `4.6`.

> **বাংলায়:** **ভাগের ফাঁদ।** দুটোই `int` হওয়ায় `23 / 5` দেয় `4`; `.6` হারিয়ে যায়। দ্বিতীয় লাইনে `(double)` ভাগ করার **আগেই** `23`-কে `23.0` বানিয়ে দেয়, তাই দশমিকসহ ভাগ হয় এবং ফলাফল আসে `4.6`।

---

```java
int maxInt = Integer.MAX_VALUE;
int tooBig = maxInt + 1;
```

**Overflow.** `Integer.MAX_VALUE` is `2147483647`. Adding 1 does not cause an error; the value silently wraps around to `-2147483648`.

> **বাংলায়:** **Overflow।** `Integer.MAX_VALUE` হলো `2147483647`। এর সাথে 1 যোগ করলে কোনো error আসে না; মানটা চুপচাপ ঘুরে `-2147483648` হয়ে যায়।

---

```java
int sizeCode = size;
char shelfRow = (char) ('A' + rowNumber - 1);
```

A `char` is a number, so it can go into an `int` automatically: `'M'` is stored as `77`. Going back needs a cast: `'A' + 3 - 1` is `65 + 2 = 67`, and `(char) 67` is `'C'`. This trick turns a row number into a row letter, like seat rows in a cinema hall.

> **বাংলায়:** `char` আসলে একটি সংখ্যা, তাই এটা স্বয়ংক্রিয়ভাবে `int`-এ রাখা যায়: `'M'`-এর কোড `77`। উল্টো দিকে যেতে cast লাগে: `'A' + 3 - 1` মানে `65 + 2 = 67`, আর `(char) 67` হলো `'C'`। এই কৌশলে সারির নম্বর থেকে সারির অক্ষর বানানো যায়, যেমন সিনেমা হলের সিটের সারি।

---

## 6. Expected output

**`java Main.java`**

```
=== Product Listing ===
Name        : Cotton T-Shirt
Product ID  : 500123
Price       : 1250.5
Size        : M
Weight (kg) : 0.25
Rating      : 4 stars
In stock    : true (1250 left)
Units sold  : 3000000000

=== Order ===
Quantity    : 3
Subtotal    : 3751.5
Cast to int : 3751
Rounded     : 3752

=== Reviews ===
int average    : 4
double average : 4.6

=== Limits ===
int max     : 2147483647
int max + 1 : -2147483648

=== Characters ===
'M' is stored as : 77
Shelf row 3 is   : C
```

**`java Practice.java`**

```
=== Example 1: Student Average ===
Student         : Sabbir Hossain Robin
Total marks     : 247
totalMarks / 3  : 82.0
totalMarks / 3.0: 82.33333333333333

=== Example 2: Bank Interest ===
Branch deposits : 50000000000
Balance         : 85350.0
Interest        : 5547.75
Whole taka only : 5547

=== Example 3: View Counter ===
int counter  : -2147483648
long counter : 2147483648
int * int    : -1794967296
long * int   : 2500000000

=== Example 4: Unicode ===
'A' code        : 65
'A' + 32 as char: a
'7' - '0'       : 7
'ক' code        : 2453
'A' + 1         : 66
(char) ('A' + 1): B

=== Example 5: Limits and Precision ===
float  100 / 3 : 33.333332
double 100 / 3 : 33.333333333333336
byte  range : -128 to 127
short range : -32768 to 32767
int   range : -2147483648 to 2147483647
long  range : -9223372036854775808 to 9223372036854775807
```

**Things that may surprise you:**

- **`Units sold : 3000000000`**: the underscores in `3_000_000_000L` are not printed, and neither is the `L`.
- **`int max + 1 : -2147483648`**: overflow. Java gives no error, just a wrong answer.
- **`totalMarks / 3 : 82.0`**: the variable is a `double`, but the division `247 / 3` was done with two `int`s first (giving `82`), and only then stored as `82.0`.
- **`int * int : -1794967296`**: `50_000 * 50_000` is 2.5 billion, which overflows **before** the result is put into the `long`. Casting one side to `long` first fixes it.
- **`33.333332` vs `33.333333333333336`**: a `float` keeps only about 7 correct digits; a `double` keeps about 16. Even a `double` is not perfect: computers store decimals in binary, so most decimals are tiny approximations. (That's why real banking software often stores money as whole paisa in a `long`.)
- **`'ক' code : 2453`**: if your terminal shows `?` instead of `ক`, the terminal isn't set to UTF-8. The number is still correct.

> **বাংলায়:** যেগুলো দেখে অবাক হতে পারো: `3_000_000_000L`-এর `_` আর `L` প্রিন্ট হয় না। `int max + 1` ঋণাত্মক হয়ে গেছে, কারণ overflow হয়েছে, আর জাভা এতে কোনো error দেয় না। `totalMarks / 3` দেখাচ্ছে `82.0`, কারণ ভাগটা আগে দুটি `int` দিয়ে হয়ে `82` হয়েছে, তারপর `double` ভেরিয়েবলে `82.0` হিসেবে রাখা হয়েছে। `int * int` ঋণাত্মক হয়েছে, কারণ `long`-এ রাখার **আগেই** গুণফল `int`-এর সীমা ছাড়িয়ে গেছে; গুণের আগে একটি সংখ্যাকে `(long)` করলে সমস্যা মিটে যায়। `float` প্রায় ৭ ঘর পর্যন্ত নির্ভুল, `double` প্রায় ১৬ ঘর। তবে `double`-ও শতভাগ নিখুঁত নয়: কম্পিউটার দশমিককে বাইনারিতে রাখে, তাই বেশিরভাগ দশমিক আসলে খুব কাছাকাছি একটি মান। এজন্য আসল ব্যাংকিং সফটওয়্যার প্রায়ই টাকাকে পয়সায় রূপান্তর করে `long`-এ রাখে। আর টার্মিনালে `ক`-এর জায়গায় `?` দেখালে বুঝবে টার্মিনাল UTF-8-এ সেট করা নেই; সংখ্যাটা তবুও ঠিক আছে।

---

## 7. Common mistakes and how to fix them

### Mistakes the compiler catches

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | Big whole number without `L`: `long views = 3000000000;` | `integer number too large` | Add `L`: `3000000000L` |
| 2 | Decimal into a `float` without `f`: `float weight = 0.25;` | `incompatible types: possible lossy conversion from double to float` | Add `f`: `0.25f` (or just use `double`) |
| 3 | `double` into an `int`: `int wholeTaka = price;` | `incompatible types: possible lossy conversion from double to int` | Cast if losing the decimals is OK: `(int) price`. Otherwise keep it `double` |
| 4 | Value too big for the type: `byte rating = 200;` | `incompatible types: possible lossy conversion from int to byte` | Use a bigger type: `int rating = 200;` |
| 5 | Adding two `byte`s into a `byte`: `byte sum = a + b;` | `incompatible types: possible lossy conversion from int to byte` | Use `int sum = a + b;` |
| 6 | Double quotes for a `char`: `char size = "M";` | `incompatible types: String cannot be converted to char` | Single quotes: `'M'` |
| 7 | Single quotes for a `String`: `String name = 'Karim';` | `unclosed character literal` | Double quotes: `"Karim"` |
| 8 | Number for a `boolean`: `boolean inStock = 1;` | `incompatible types: int cannot be converted to boolean` | Only `true` or `false` |
| 9 | `int` result into a `char`: `char c = a + 1;` | `incompatible types: possible lossy conversion from int to char` | Cast: `char c = (char) (a + 1);` |
| 10 | Text into a number: `String code = "77";` then `int number = code;` | `incompatible types: String cannot be converted to int` | Convert it: `int number = Integer.parseInt(code);` |
| 11 | Number into a `String`: `String text = count;` | `incompatible types: int cannot be converted to String` | `String text = "" + count;` or `String.valueOf(count)` |

### Mistakes the compiler can't catch

These programs compile and run, but the answer is wrong. They are more dangerous, because nothing warns you.

| # | Mistake | What happens | Fix |
|---|---|---|---|
| 1 | `double avg = total / 3;` with `int total = 247;` | `82.0` instead of `82.333…` | Make one side a decimal: `total / 3.0` or `(double) total / 3` |
| 2 | Casting too late: `(double) (23 / 5)` | `4.0` instead of `4.6` | Cast before dividing: `(double) 23 / 5` |
| 3 | Counting past the limit: `int views = Integer.MAX_VALUE; views = views + 1;` | `-2147483648` | Use `long` for values that can get huge |
| 4 | `long total = a * b;` with two big `int`s (`50_000 * 50_000`) | `-1794967296` | Cast one side first: `(long) a * b` |
| 5 | Expecting `(int)` to round: `(int) 3751.5` | `3751` | Use `Math.round(3751.5)`, which gives `3752` |
| 6 | Expecting `'A' + 1` to print `B` | `66` | Cast back: `(char) ('A' + 1)` |

> **বাংলায়:** প্রথম টেবিলের ভুলগুলো কম্পাইলার ধরে ফেলে, তাই প্রোগ্রাম চালানোর আগেই জানতে পারবে। সবচেয়ে বেশি যা হয়: বড় সংখ্যায় `L` না দেওয়া, `float`-এ `f` না দেওয়া, `double`-কে cast ছাড়া `int`-এ রাখা, টাইপের সীমার চেয়ে বড় মান রাখা, `char`-এ ডাবল কোটেশন আর `String`-এ সিঙ্গেল কোটেশন দেওয়া, আর `boolean`-এ `1` বা `0` রাখা। `"77"`-এর মতো লেখাকে সংখ্যা বানাতে `Integer.parseInt()` লাগে।
>
> দ্বিতীয় টেবিলের ভুলগুলো বেশি বিপজ্জনক, কারণ প্রোগ্রাম ঠিকঠাক চলে কিন্তু উত্তর ভুল আসে, আর কেউ সতর্ক করে না। `int` দিয়ে `int` ভাগ, দেরিতে cast করা, overflow, দুটি বড় `int` গুণ করে `long`-এ রাখা, `(int)` দিয়ে রাউন্ড হবে ভাবা, আর `'A' + 1`-এ `B` আশা করা: এগুলো মনে রাখো, পরীক্ষায় "output কী হবে" ধরনের প্রশ্নে প্রায়ই আসে।

---

## 8. Comparing similar ideas

### Primitive vs Reference types

| | Primitive | Reference |
|---|---|---|
| Examples | `int`, `double`, `char`, `boolean` … (8 only) | `String`, arrays, your own classes |
| Name starts with | lowercase | Capital letter |
| The variable holds | The value itself | A reference (arrow) to an object |
| Has methods? | No | Yes: `name.length()` |
| Can be "nothing" (`null`)? | No | Yes |

> **বাংলায়:** Primitive টাইপ মোট ৮টি, নাম ছোট হাতের, ভেরিয়েবলে সরাসরি মান থাকে, আর এদের কোনো মেথড নেই। Reference টাইপের নাম বড় হাতের, ভেরিয়েবলে থাকে অবজেক্টের দিকে একটি reference, আর এদের মেথড আছে। Reference ভেরিয়েবল কোনো অবজেক্টকে না দেখিয়ে "কিছুই না" (`null`) হতে পারে; primitive তা পারে না।

### Which number type should I use?

| Situation | Use | Why |
|---|---|---|
| Age, marks, quantity, roll number | `int` | Default for whole numbers |
| World population, view counts, money in paisa | `long` | Can go past 2.1 billion |
| Price, CGPA, temperature, percentage | `double` | Default for decimals |
| Only when told to, or millions of decimals in memory | `float` | Saves memory, less precise |
| Phone number, student ID, postcode | `String` | You never do maths on them, and a leading `0` would be lost in a number |

> **বাংলায়:** বয়স, নম্বর, পরিমাণের জন্য `int`; অনেক বড় সংখ্যা (জনসংখ্যা, ভিউ, পয়সায় টাকা) হলে `long`; দাম, CGPA, তাপমাত্রার জন্য `double`। আর ফোন নম্বর বা স্টুডেন্ট আইডি `String`-এ রাখো, কারণ এগুলো দিয়ে কখনো যোগ-গুণ করা হয় না, আর সংখ্যা হিসেবে রাখলে `01712…`-এর শুরুর `0` হারিয়ে যাবে।

### Widening vs Narrowing

| | Widening | Narrowing |
|---|---|---|
| Direction | Small type → big type | Big type → small type |
| Example | `double d = 3;` | `int i = (int) 3.9;` |
| Done by | Java, automatically | You, with a cast `(type)` |
| Can lose data? | No | Yes (decimals chopped, or the value wraps around) |

> **বাংলায়:** Widening মানে ছোট থেকে বড় টাইপে যাওয়া; জাভা নিজে করে, কিছু হারায় না। Narrowing মানে বড় থেকে ছোট টাইপে যাওয়া; তোমাকে cast লিখতে হয়, আর তথ্য হারাতে পারে।

### `char` vs `String`

| | `char` | `String` |
|---|---|---|
| Quotes | Single: `'A'` | Double: `"A"` |
| Holds | Exactly one character | Zero or more characters |
| Kind of type | Primitive (really a number) | Reference (an object) |
| `'A' + 1` / `"A" + 1` | `66` (a number) | `"A1"` (joined text) |

> **বাংলায়:** `char` সিঙ্গেল কোটেশনে, ঠিক একটি অক্ষর, আর এটা আসলে একটি সংখ্যা; তাই `'A' + 1` হয় `66`। `String` ডাবল কোটেশনে, যত খুশি অক্ষর রাখা যায়; `"A" + 1` লেখাগুলো জুড়ে `"A1"` বানায়।

### Integer division vs Decimal division

| Expression | Types | Result |
|---|---|---|
| `7 / 2` | `int / int` | `3` |
| `7 / 2.0` | `int / double` | `3.5` |
| `(double) 7 / 2` | `double / int` | `3.5` |
| `(double) (7 / 2)` | cast after `int / int` | `3.0` |

> **বাংলায়:** দুটোই `int` হলে ফলাফল `int` (দশমিক বাদ)। অন্তত একটি `double` হলে ফলাফল `double`। আর ভাগের পরে cast করলে লাভ নেই, কারণ দশমিক অংশ ততক্ষণে হারিয়ে গেছে।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/01-Java-Fundamentals/02-Data-Types"

java Main.java        # compile and run the main example
java Practice.java    # compile and run the practice examples
```

The two-step way from 01-Variables works too: `javac Main.java`, then `java Main`. In VS Code, click the **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। তারপর `java Main.java` আর `java Practice.java` দিয়ে দুটো প্রোগ্রাম চালাও। চাইলে আগের টপিকের মতো দুই ধাপেও করতে পারো (`javac Main.java`, তারপর `java Main`), অথবা VS Code-এ `main` মেথডের ওপরের **Run** লেখায় ক্লিক করো।

---

## 10. Looking ahead: data types in OOP

- **Next topic (03-Operators):** every operator follows the type rules you just learned. `int / int` stays an `int`, and `"Total: " + 5` turns the number into text.
- **Attributes have types.** When you write a class, choosing the type of each attribute is your first design decision. In your encapsulation lab, `private double cgpa;` is a `double` because a CGPA has decimals. In `VirtualPet`, `int hunger` is an `int` because hunger is a whole-number level.
- **Default values.** A *local* variable (inside `main`) has no value until you give it one. An *attribute* gets a default automatically when an object is created: `0` for `int`, `0.0` for `double`, `false` for `boolean`, and `null` for a `String`. You'll see this in 02-OOP-Basics.
- **Your classes are reference types.** `Car myCar = new Car();` works just like `String`: the variable `myCar` holds a reference (an arrow) to a `Car` object.

> **বাংলায়:** পরের টপিকে (Operators) দেখবে, প্রতিটি অপারেটর আজকের টাইপের নিয়ম মেনে চলে: `int / int` হলে `int`, আর `"Total: " + 5` সংখ্যাকে লেখায় পরিণত করে। OOP-তে ক্লাসের প্রতিটি attribute-এর একটি টাইপ থাকে, আর সঠিক টাইপ বেছে নেওয়াই ক্লাস ডিজাইনের প্রথম সিদ্ধান্ত। তোমার encapsulation ল্যাবে `private double cgpa;` হলো `double`, কারণ CGPA-তে দশমিক থাকে। আরেকটি জিনিস: `main`-এর ভেতরের লোকাল ভেরিয়েবল নিজে থেকে কোনো মান পায় না, কিন্তু অবজেক্ট তৈরি হলে attribute-গুলো ডিফল্ট মান পায় (`int`-এ `0`, `double`-এ `0.0`, `boolean`-এ `false`, `String`-এ `null`)। আর তুমি যে ক্লাস লেখো সেগুলোও reference টাইপ: `Car myCar = new Car();` লিখলে `myCar` ভেরিয়েবলে থাকে একটি `Car` অবজেক্টের reference, ঠিক `String`-এর মতো।

---

## 11. Quick revision notes

- Java has **8 primitive types**: `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`. All lowercase.
- Sizes in bytes: `byte` 1, `short` 2, `int` 4, `long` 8, `float` 4, `double` 8, `char` 2.
- **`int`** is the default for whole numbers, **`double`** for decimals.
- Add **`L`** for a `long` literal past about 2.1 billion, and **`f`** for a `float` literal.
- **`String`** is a reference type (a class), not a primitive: capital `S`, double quotes. `char` uses single quotes.
- **Widening** (small → big) is automatic: `byte → short → int → long → float → double`.
- **Narrowing** (big → small) needs a cast, and `(int)` **chops** decimals; it never rounds.
- **`int / int` is an `int`**: `7 / 2` is `3`. Cast one side *before* dividing to get `3.5`.
- **Overflow** wraps around silently: `Integer.MAX_VALUE + 1` is `Integer.MIN_VALUE`.
- A `char` is a number: `'A'` = 65, `'a'` = 97, `'0'` = 48. `'A' + 1` is `66`, `(char) ('A' + 1)` is `'B'`.
- **Exam tip:** "How many primitive types does Java have? Is `String` one of them?" Answer: 8, and no, `String` is a class (reference type).
- **Exam tip:** "What do `7 / 2`, `7 / 2.0` and `(int) 7.9` print?" Answer: `3`, `3.5`, `7`.

> **বাংলায়:** পরীক্ষার আগের রাতে এই কয়েকটা লাইন আবার পড়ে নিও। সবচেয়ে বেশি প্রশ্ন আসে ৮টি primitive টাইপ ও তাদের আকার, `String` যে primitive নয়, `L` ও `f` suffix, widening বনাম narrowing, `int / int`-এর ফলাফল, আর `(int)` যে রাউন্ড না করে কেটে ফেলে, এগুলো থেকে।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Tell me when you're done, and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
