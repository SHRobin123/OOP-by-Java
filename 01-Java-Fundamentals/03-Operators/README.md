# 03 · Operators

**Roadmap:** 02-Data-Types → **03-Operators** → 04-Conditions → 05-Loops → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: checking out a shopping cart |
| `Practice.java` | Five more examples: leap years, bank account, class planner, likes, traps |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need operators?

Variables only **store** data. A program becomes useful when it **does something** with that data:

- *calculate*: what is the total price of 10 notebooks?
- *compare*: is the balance big enough for this withdrawal?
- *decide*: is the user logged in **and** a premium member?

Operators are the tools for these jobs. Every app you use runs thousands of them every second: adding items to a cart, counting likes, checking a password's length.

> **বাংলায়:** ভেরিয়েবল শুধু তথ্য **জমা রাখে**। প্রোগ্রাম কাজের হয় তখনই, যখন সে ওই তথ্য দিয়ে **কিছু করে**: হিসাব করে (১০টা খাতার মোট দাম কত?), তুলনা করে (টাকা তোলার মতো যথেষ্ট ব্যালেন্স আছে কি?), আর সিদ্ধান্ত নেয় (ইউজার লগইন করা **এবং** প্রিমিয়াম মেম্বার কি না?)। এই কাজগুলোর হাতিয়ার হলো অপারেটর। তুমি যেসব অ্যাপ ব্যবহার করো, সেগুলো প্রতি সেকেন্ডে হাজার হাজার অপারেটর চালায়: কার্টে জিনিস যোগ করা, লাইক গোনা, পাসওয়ার্ডের দৈর্ঘ্য যাচাই করা।

---

## 2. A real-world example: checking out a shopping cart

When you press **Checkout** in an online shop, the app answers a list of questions. Each one needs a different kind of operator:

| Question the app asks | Kind of operator | In Java |
|---|---|---|
| How much do 10 notebooks at 45 taka cost? | Arithmetic | `45 * 10` |
| How many full packs of 4, and how many left over? | Arithmetic (`/` and `%`) | `10 / 4`, `10 % 4` |
| Add a 20-taka pen to the total | Compound assignment | `cartTotal += 20` |
| One more item in the cart | Increment | `itemCount++` |
| Is the total at least 500 (free delivery)? | Relational | `cartTotal >= 500` |
| Is the user a member **and** is it a bulk order? | Logical | `isMember && bulkOrder` |
| Delivery fee: 0 or 60? | Ternary | `freeDelivery ? 0 : 60` |
| Show "To pay: 483" | String concatenation | `"To pay: " + toPay` |

That is exactly what `Main.java` does.

> **বাংলায়:** অনলাইন শপে **Checkout** চাপলে অ্যাপটি কয়েকটা প্রশ্নের উত্তর বের করে: ১০টা খাতার দাম কত, ৪টা করে প্যাকেট করলে কয়টা পুরো প্যাকেট হবে আর কয়টা বাকি থাকবে, মোট দাম ৫০০ ছাড়িয়েছে কি না, ইউজার মেম্বার **এবং** অর্ডারটা বড় কি না, ডেলিভারি চার্জ ০ নাকি ৬০। প্রতিটি প্রশ্নের জন্য আলাদা ধরনের অপারেটর লাগে, আর `Main.java` ঠিক এই কাজগুলোই করে।

---

## 3. What is an operator?

An **operator** is a symbol that performs an action on one or more values. The values are called **operands**.

```java
int total = price + tax;
//          ─┬───   ─┬─
//      operand  operand       + is the operator
```

`price + tax` is an **expression**: a piece of code that produces a value. Every expression has a value **and a type** (`int`, `double`, `boolean`, `String` …), and the type rules from 02-Data-Types decide what that type is.

| Group | Operators | Result type |
|---|---|---|
| Arithmetic | `+` `-` `*` `/` `%` | A number |
| Assignment | `=` `+=` `-=` `*=` `/=` `%=` | (stores a value) |
| Increment / decrement | `++` `--` | A number |
| Relational | `==` `!=` `>` `<` `>=` `<=` | `boolean` |
| Logical | `&&` `\|\|` `!` | `boolean` |
| Ternary | `? :` | Whatever the two choices are |
| String concatenation | `+` (when one side is a `String`) | `String` |

> **বাংলায়:** **অপারেটর** হলো এমন একটি চিহ্ন, যা এক বা একাধিক মানের ওপর কোনো কাজ করে; সেই মানগুলোকে বলে **operand**। `price + tax`-এ `+` হলো অপারেটর, আর `price` ও `tax` হলো operand। যে কোড একটি মান তৈরি করে তাকে বলে **expression**। প্রতিটি expression-এর একটি মান আর একটি **টাইপ** থাকে, আর সেই টাইপ ঠিক হয় আগের টপিকের (Data Types) নিয়ম অনুযায়ী। ওপরের টেবিলে অপারেটরগুলোর দলগুলো দেখো; খেয়াল করো, relational আর logical অপারেটরের ফলাফল সবসময় `boolean` (`true` বা `false`)।

---

## 4. How operators work

### 4.1 Arithmetic operators: `+` `-` `*` `/` `%`

| Operator | Meaning | Example | Result |
|---|---|---|---|
| `+` | Add | `45 + 20` | `65` |
| `-` | Subtract | `500 - 47` | `453` |
| `*` | Multiply | `45 * 10` | `450` |
| `/` | Divide | `10 / 4` | `2` (both `int`, so integer division) |
| `/` | Divide | `10 / 4.0` | `2.5` |
| `%` | Remainder (modulus) | `10 % 4` | `2` |

`%` gives what is **left over** after dividing. 10 notebooks in packs of 4: `10 / 4` is `2` full packs, and `10 % 4` is `2` notebooks left over.

`%` is surprisingly useful:

```java
boolean isEven = number % 2 == 0;     // even numbers leave remainder 0
int lastDigit = 4729 % 10;            // 9
int minutes = 135 % 60;               // 15 (minutes left after full hours)
```

**Dividing by zero:** with `int`s, `10 / 0` crashes the program with `java.lang.ArithmeticException: / by zero`. With `double`s, `10.0 / 0` gives `Infinity` instead.

> **বাংলায়:** যোগ, বিয়োগ, গুণ, ভাগ তুমি আগেই জানো। মনে রাখার বিষয় দুটি। প্রথমত, দুটোই `int` হলে `/` পূর্ণসংখ্যার ভাগ করে: `10 / 4` হলো `2`, `2.5` নয়। দ্বিতীয়ত, `%` দেয় **ভাগশেষ**, অর্থাৎ ভাগের পর যা বাকি থাকে: ১০টা খাতা ৪টা করে প্যাকেট করলে `10 / 4 = 2`টা পুরো প্যাকেট, আর `10 % 4 = 2`টা খাতা বাকি। `%` দিয়ে জোড়-বিজোড় যাচাই করা যায় (`number % 2 == 0`), শেষ অঙ্ক বের করা যায় (`4729 % 10` হলো `9`), আর মিনিটকে ঘণ্টা-মিনিটে ভাঙা যায়। সাবধান: `int`-কে `0` দিয়ে ভাগ করলে প্রোগ্রাম `ArithmeticException` দিয়ে থেমে যায়, কিন্তু `double`-এর ক্ষেত্রে ফলাফল আসে `Infinity`।

### 4.2 Assignment and compound assignment

`=` stores the value on the right into the variable on the left (you met it in 01-Variables). **Compound operators** are shortcuts for "update this variable using its old value":

| Shortcut | Means | If `total` was 100 |
|---|---|---|
| `total += 20;` | `total = total + 20;` | `120` |
| `total -= 20;` | `total = total - 20;` | `80` |
| `total *= 2;` | `total = total * 2;` | `200` |
| `total /= 4;` | `total = total / 4;` | `25` |
| `total %= 30;` | `total = total % 30;` | `10` |

There is no space inside the operator: `+=`, never `+ =`. And the order matters: `=+` is **not** a compound operator (see mistake 3 in section 7).

One hidden detail: compound operators include a **silent cast**. If `price` is an `int`, `price = price * 1.5;` is a compile error, but `price *= 1.5;` compiles and quietly chops the decimals.

> **বাংলায়:** `=` ডান পাশের মান বাম পাশের ভেরিয়েবলে রাখে। **Compound** অপারেটরগুলো হলো "পুরোনো মান ব্যবহার করে ভেরিয়েবল আপডেট করো" কাজের শর্টকাট: `total += 20` মানে `total = total + 20`, একইভাবে `-=`, `*=`, `/=`, `%=`। চিহ্নের মাঝে কোনো স্পেস হবে না, আর ক্রমটাও গুরুত্বপূর্ণ: `+=` সঠিক, কিন্তু `=+` সম্পূর্ণ অন্য জিনিস। একটি লুকানো ব্যাপার আছে: compound অপারেটরের ভেতরে চুপচাপ একটি cast হয়। `price` যদি `int` হয়, তাহলে `price = price * 1.5;` লিখলে error আসে, কিন্তু `price *= 1.5;` কম্পাইল হয়ে যায় এবং দশমিক অংশ নিঃশব্দে কেটে ফেলে।

### 4.3 Increment and decrement: `++` and `--`

`++` adds 1 to a variable and `--` subtracts 1. They are the shortest way to write the counter pattern from 01-Variables.

```java
int likes = 99;
likes++;          // likes is now 100  (same as likes = likes + 1)
likes--;          // likes is back to 99
```

Each one has two forms, and the difference only matters when the value is **used in the same statement**:

| Form | Name | What happens |
|---|---|---|
| `x++` | Postfix | **Use** the old value first, **then** add 1 |
| `++x` | Prefix | **Add** 1 first, **then** use the new value |

```java
int lastOrderNumber = 1000;
int orderA = lastOrderNumber++;   // orderA = 1000, then lastOrderNumber becomes 1001
int orderB = ++lastOrderNumber;   // lastOrderNumber becomes 1002, then orderB = 1002
```

**Professional habit:** put `++` and `--` on a line of their own (`count++;`). Then prefix and postfix behave exactly the same, and nobody has to think about it.

> **বাংলায়:** `++` ভেরিয়েবলের মান ১ বাড়ায়, আর `--` ১ কমায়; এটা কাউন্টার প্যাটার্ন লেখার সবচেয়ে ছোট উপায়। এর দুটি রূপ আছে। **Postfix** (`x++`): আগে পুরোনো মান **ব্যবহার** হয়, **তারপর** ১ বাড়ে। **Prefix** (`++x`): আগে ১ **বাড়ে**, **তারপর** নতুন মান ব্যবহার হয়। এই পার্থক্য শুধু তখনই বোঝা যায়, যখন একই লাইনে মানটা ব্যবহারও করা হচ্ছে, যেমন `int orderA = lastOrderNumber++;`। ভালো অভ্যাস: `++` আর `--` আলাদা লাইনে লেখো (`count++;`), তাহলে দুই রূপের আচরণ একদম একই, কাউকে মাথা ঘামাতে হবে না। তবে পরীক্ষায় "output কী হবে" প্রশ্নে এই পার্থক্য প্রায়ই আসে, তাই ভালো করে বুঝে রাখো।

### 4.4 Relational operators: comparing two values

| Operator | Meaning | Example (`cartTotal` is 470) | Result |
|---|---|---|---|
| `==` | equal to | `cartTotal == 470` | `true` |
| `!=` | not equal to | `cartTotal != 470` | `false` |
| `>` | greater than | `cartTotal > 500` | `false` |
| `<` | less than | `cartTotal < 500` | `true` |
| `>=` | greater than or equal to | `cartTotal >= 500` | `false` |
| `<=` | less than or equal to | `cartTotal <= 470` | `true` |

The answer is always a `boolean`, so you can store it:

```java
boolean freeDelivery = cartTotal >= 500;   // false
```

Two rules: the `=` always comes **second** (`<=`, `>=`, `!=`), and you **cannot chain** comparisons like in maths. `18 <= age <= 60` is an error; write `age >= 18 && age <= 60`.

> **বাংলায়:** Relational অপারেটর দুটি মান তুলনা করে, আর উত্তর দেয় সবসময় একটি `boolean` (`true` বা `false`), তাই ফলাফলটা ভেরিয়েবলেও রাখা যায়: `boolean freeDelivery = cartTotal >= 500;`। দুটি নিয়ম মনে রাখো: `=` চিহ্ন সবসময় **পরে** বসে (`<=`, `>=`, `!=`), আর গণিতের মতো পরপর তুলনা লেখা যায় না। `18 <= age <= 60` লিখলে error আসবে; লিখতে হবে `age >= 18 && age <= 60`।

### 4.5 Logical operators: `&&`, `||`, `!`

Logical operators combine `boolean` values:

| Operator | Name | Is `true` when… | Example |
|---|---|---|---|
| `&&` | AND | **both** sides are true | `isMember && bulkOrder` |
| `\|\|` | OR | **at least one** side is true | `hasCoupon \|\| freeDelivery` |
| `!` | NOT | the value is false (it flips it) | `!freeDelivery` |

| `a` | `b` | `a && b` | `a \|\| b` | `!a` |
|---|---|---|---|---|
| `true` | `true` | `true` | `true` | `false` |
| `true` | `false` | `false` | `true` | `false` |
| `false` | `true` | `false` | `true` | `true` |
| `false` | `false` | `false` | `false` | `true` |

**Short-circuiting.** Java evaluates from left to right and stops as soon as the answer is certain:

- `false && anything` is always `false`, so Java **skips** the right side.
- `true || anything` is always `true`, so Java **skips** the right side.

This is not just faster; it protects you:

```java
int reviewCount = 0;
int totalStars = 0;
boolean wellRated = reviewCount > 0 && totalStars / reviewCount >= 4;   // false, no crash
```

Because `reviewCount > 0` is `false`, the division by zero on the right is never run. Swap the two sides and the program crashes.

> **বাংলায়:** Logical অপারেটর একাধিক `boolean`-কে জোড়া লাগায়। `&&` (AND) তখনই `true`, যখন **দুই পাশই** `true`। `||` (OR) `true`, যখন **অন্তত একটি পাশ** `true`। আর `!` (NOT) মান উল্টে দেয়: `true` হয়ে যায় `false`, `false` হয়ে যায় `true`।
>
> **Short-circuit:** জাভা বাম থেকে ডানে হিসাব করে, আর উত্তর নিশ্চিত হওয়া মাত্র থেমে যায়। `&&`-এর বাম পাশ `false` হলে ডান পাশ আর দেখেই না, কারণ উত্তর তো `false` হবেই। একইভাবে `||`-এর বাম পাশ `true` হলে ডান পাশ বাদ। এটা শুধু দ্রুত নয়, তোমাকে রক্ষাও করে: ওপরের উদাহরণে `reviewCount > 0` মিথ্যা, তাই শূন্য দিয়ে ভাগের অংশটা কখনো চলেই না। দুই পাশ উল্টে লিখলে প্রোগ্রাম crash করবে।

### 4.6 Worked example: the leap-year rule

A year is a **leap year** (February has 29 days) if it is divisible by 4 **and not** divisible by 100, **or** if it is divisible by 400. In Java:

```java
boolean isLeap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
```

Read it piece by piece: `year % 4 == 0` means "divisible by 4" (the remainder is 0), and `year % 100 != 0` means "**not** divisible by 100". Here is how Java evaluates it for four years:

| `year` | `year % 4 == 0` | `year % 100 != 0` | left part (`&&`) | `year % 400 == 0` | `isLeap` (`\|\|`) |
|---|---|---|---|---|---|
| 2024 | `true` | `true` | `true` | *(skipped)* | **`true`** |
| 2025 | `false` | *(skipped)* | `false` | `false` | **`false`** |
| 1900 | `true` | `false` | `false` | `false` | **`false`** |
| 2000 | `true` | `false` | `false` | `true` | **`true`** |

Notice the short-circuiting: for 2025, the left side of `&&` is already `false`, so `year % 100 != 0` is skipped. For 2024, the left part of `||` is already `true`, so `year % 400 == 0` is skipped.

Strictly, the brackets aren't required (`&&` is done before `||` anyway), but they make the rule much easier to read. Example 1 in `Practice.java` runs this for all four years.

> **বাংলায়:** কোনো সাল **leap year** (ফেব্রুয়ারিতে ২৯ দিন) হবে যদি সেটা ৪ দিয়ে বিভাজ্য হয় **এবং** ১০০ দিয়ে বিভাজ্য **না** হয়, **অথবা** ৪০০ দিয়ে বিভাজ্য হয়। জাভায় `year % 4 == 0` মানে "৪ দিয়ে ভাগ করলে ভাগশেষ ০", অর্থাৎ ৪ দিয়ে বিভাজ্য; আর `year % 100 != 0` মানে ১০০ দিয়ে বিভাজ্য নয়। টেবিলে দেখো, ১৯০০ সাল ৪ দিয়ে বিভাজ্য হলেও ১০০ দিয়েও বিভাজ্য, তাই leap year নয়; কিন্তু ২০০০ সাল ৪০০ দিয়ে বিভাজ্য, তাই leap year। short-circuit-ও খেয়াল করো: ২০২৫-এর ক্ষেত্রে `&&`-এর বাম পাশ `false`, তাই ডান পাশ বাদ; ২০২৪-এর ক্ষেত্রে `||`-এর বাম অংশ `true`, তাই ৪০০-এর পরীক্ষা বাদ। ব্র্যাকেট না দিলেও ফলাফল একই হতো (কারণ `&&` আগে হয়), কিন্তু ব্র্যাকেট দিলে নিয়মটা পড়তে অনেক সহজ লাগে।

### 4.7 String concatenation and the left-to-right trap

When at least one side of `+` is a `String`, `+` stops adding and starts **joining** text:

```java
"Total: " + 483        // "Total: 483"
```

Java works through `+` from **left to right**. Once the result so far is a `String`, every following `+` joins:

```java
"Total: " + 0 + 11     // ("Total: " + 0) + 11  ->  "Total: 0" + 11  ->  "Total: 011"
"Total: " + (0 + 11)   // brackets first: 0 + 11 = 11  ->  "Total: 11"
0 + 11 + " items"      // (0 + 11) + " items"  ->  11 + " items"  ->  "11 items"
```

The same trap with real variables, from `Main.java`:

```java
"Without brackets: " + cartTotal + deliveryFee     // "Without brackets: 47060"  (wrong!)
"With brackets   : " + (cartTotal + deliveryFee)   // "With brackets   : 530"
```

**Rule:** whenever you want to *calculate* inside a `println` that contains text, put the calculation in **brackets**.

> **বাংলায়:** `+`-এর অন্তত এক পাশে `String` থাকলে `+` আর যোগ করে না, লেখা **জোড়া লাগায়**। আর জাভা `+` হিসাব করে **বাম থেকে ডানে**। একবার ফলাফল `String` হয়ে গেলে পরের সব `+` শুধু জোড়া লাগায়। তাই `"Total: " + 0 + 11` প্রথমে হয় `"Total: 0"`, তারপর `"Total: 011"`, যোগফল `11` নয়! আবার `0 + 11 + " items"`-এ শুরুতে দুটোই সংখ্যা, তাই আগে যোগ হয়ে `11`, তারপর লেখা জোড়া লাগে। `Main.java`-তে একই ফাঁদে `470` আর `60` যোগ না হয়ে `47060` প্রিন্ট হয়েছে। নিয়ম: লেখাসহ `println`-এর ভেতরে কোনো হিসাব করতে চাইলে হিসাবটা **ব্র্যাকেটে** রাখো।

### 4.8 The ternary operator: `? :`

The ternary operator chooses between **two values** based on a condition. It is the only Java operator with three operands:

```java
//         condition    ? value if true : value if false
int deliveryFee = freeDelivery ? 0 : 60;
String status = balance >= 0 ? "OK" : "Overdrawn";
```

Read it as a question: *"Is `freeDelivery` true? If yes, `0`; otherwise `60`."* Both choices must be the same kind of value (two `int`s, or two `String`s). It's perfect for short "this or that" choices. For anything longer, use `if-else` (next topic).

> **বাংলায়:** Ternary অপারেটর একটি শর্তের ওপর ভিত্তি করে **দুটি মানের একটি** বেছে নেয়; জাভায় এটাই একমাত্র অপারেটর যার তিনটি operand। এটাকে প্রশ্নের মতো পড়ো: "`freeDelivery` কি `true`? হ্যাঁ হলে `0`, না হলে `60`।" দুটি বিকল্পই একই ধরনের মান হতে হবে (দুটোই `int` বা দুটোই `String`)। ছোট "এটা নাকি ওটা" ধরনের সিদ্ধান্তের জন্য এটা দারুণ; বড় কিছু হলে `if-else` ব্যবহার করো, যা পরের টপিকে শিখবে।

### 4.9 Operator precedence: who goes first?

Like BODMAS in maths, Java has an order. Higher rows are done first:

| Priority | Operators | Notes |
|---|---|---|
| 1 (highest) | `( )` | Brackets always win |
| 2 | `x++` `x--` | Postfix |
| 3 | `++x` `--x` `!` `-x` `(type)` | Prefix, NOT, minus sign, cast |
| 4 | `*` `/` `%` | |
| 5 | `+` `-` | Also string concatenation |
| 6 | `<` `>` `<=` `>=` | |
| 7 | `==` `!=` | |
| 8 | `&&` | AND before OR |
| 9 | `\|\|` | |
| 10 | `? :` | Ternary |
| 11 (lowest) | `=` `+=` `-=` `*=` `/=` `%=` | Assignment happens last |

Operators on the **same row** are done **left to right** (except assignment, which goes right to left):

```java
2 + 3 * 4       // 14  (* first)
(2 + 3) * 4     // 20  (brackets first)
20 / 2 * 5      // 50  (same row: left to right, so (20 / 2) * 5)
true || false && false   // true  (&& first: true || false)
```

**When in doubt, add brackets.** They never hurt, and they make your intention clear to the next reader.

> **বাংলায়:** গণিতের BODMAS-এর মতো জাভাতেও অপারেটরের একটি ক্রম আছে; টেবিলের ওপরের সারিগুলো আগে হিসাব হয়। ব্র্যাকেট সবার আগে, তারপর `++`/`--` আর `!`, তারপর `* / %`, তারপর `+ -`, তারপর তুলনা, তারপর `&&`, তারপর `||`, তারপর ternary, আর সবশেষে assignment (`=`, `+=` …)। একই সারির অপারেটরগুলো বাম থেকে ডানে হয়, তাই `20 / 2 * 5` হলো `50`, `2` নয়। সন্দেহ হলেই ব্র্যাকেট দাও: এতে কোনো ক্ষতি নেই, বরং যে পরে তোমার কোড পড়বে, তার কাছে উদ্দেশ্যটা পরিষ্কার হয়।

---

## 5. The code: `Main.java`, line by line

Open `Main.java` next to this file. Here is what each important line does.

---

```java
int fullPacks = notebookQuantity / notebooksPerPack;        // 10 / 4 = 2
int looseNotebooks = notebookQuantity % notebooksPerPack;   // 10 % 4 = 2
```

`/` and `%` work as a pair. With two `int`s, `/` gives how many **full** groups fit (2 packs of 4 = 8 notebooks), and `%` gives what is **left over** (2 notebooks).

> **বাংলায়:** `/` আর `%` জোড়ায় কাজ করে। দুটোই `int` হওয়ায় `/` বলে কয়টা **পুরো** দল হয় (৪টা করে ২ প্যাকেট = ৮টা খাতা), আর `%` বলে কয়টা **বাকি** থাকে (২টা খাতা)।

---

```java
cartTotal += 20;
itemCount++;
```

`cartTotal += 20` is short for `cartTotal = cartTotal + 20`. `itemCount++` is short for `itemCount = itemCount + 1`. Both update the variable using its old value. Later, `cartTotal -= 20` and `itemCount--` undo one pen.

> **বাংলায়:** `cartTotal += 20` হলো `cartTotal = cartTotal + 20`-এর শর্টকাট, আর `itemCount++` হলো `itemCount = itemCount + 1`-এর শর্টকাট। দুটোই পুরোনো মান ব্যবহার করে ভেরিয়েবল আপডেট করে। পরে `cartTotal -= 20` আর `itemCount--` একটি কলম বাদ দেয়।

---

```java
int orderA = lastOrderNumber++;
int orderB = ++lastOrderNumber;
```

**Postfix vs prefix.** In the first line, `orderA` receives the **old** value `1000`, and only then does the counter become `1001`. In the second line, the counter becomes `1002` **first**, and `orderB` receives `1002`.

> **বাংলায়:** **Postfix বনাম prefix।** প্রথম লাইনে `orderA` পায় **পুরোনো** মান `1000`, তারপর কাউন্টার হয় `1001`। দ্বিতীয় লাইনে কাউন্টার **আগে** হয় `1002`, তারপর `orderB` পায় `1002`।

---

```java
boolean freeDelivery = cartTotal >= freeDeliveryLimit;
```

A relational operator produces a `boolean`, which we store in a variable with a yes/no name. `470 >= 500` is `false`.

> **বাংলায়:** Relational অপারেটরের ফলাফল একটি `boolean`, যা আমরা হ্যাঁ/না ধরনের নামের একটি ভেরিয়েবলে রাখছি। `470 >= 500` হলো `false`।

---

```java
boolean getsDiscount = isMember && bulkOrder;
boolean anyOffer = hasCoupon || freeDelivery;
boolean showDeliveryTip = !freeDelivery;
```

`&&` needs **both** to be true (`true && true` is `true`). `||` needs **at least one** (`false || false` is `false`). `!` flips the value (`!false` is `true`).

> **বাংলায়:** `&&`-এর জন্য **দুটোই** `true` হতে হবে (`true && true` = `true`)। `||`-এর জন্য **অন্তত একটি** (`false || false` = `false`)। আর `!` মান উল্টে দেয় (`!false` = `true`)।

---

```java
boolean wellRated = reviewCount > 0 && totalStars / reviewCount >= 4;
```

**Short-circuiting.** `reviewCount > 0` is `false`, so `&&` already knows the answer is `false` and never runs `totalStars / reviewCount`. That's lucky, because dividing an `int` by `0` would crash the program. Putting the safety check **first** is a common professional pattern.

> **বাংলায়:** **Short-circuit।** `reviewCount > 0` মিথ্যা, তাই `&&` আগেই জেনে যায় উত্তর `false`, আর `totalStars / reviewCount` কখনো চালায় না। ভাগ্যিস, কারণ `int`-কে `0` দিয়ে ভাগ করলে প্রোগ্রাম crash করত। নিরাপত্তার শর্তটা **আগে** লেখা পেশাদারদের একটি সাধারণ কৌশল।

---

```java
int deliveryFee = freeDelivery ? 0 : 60;
int discount = getsDiscount ? cartTotal / 10 : 0;
```

**Ternary.** `freeDelivery` is `false`, so `deliveryFee` gets `60`. `getsDiscount` is `true`, so `discount` gets `cartTotal / 10`, which is `47` (10%, using integer division).

> **বাংলায়:** **Ternary।** `freeDelivery` মিথ্যা, তাই `deliveryFee` পায় `60`। `getsDiscount` সত্য, তাই `discount` পায় `cartTotal / 10`, অর্থাৎ `47` (১০%, পূর্ণসংখ্যার ভাগে)।

---

```java
System.out.println("Without brackets: " + cartTotal + deliveryFee);
System.out.println("With brackets   : " + (cartTotal + deliveryFee));
```

**The concatenation trap.** In the first line, the text comes first, so `470` is *joined* to the text, and then `60` is joined too: `47060`. In the second line, the brackets make Java add `470 + 60 = 530` first.

> **বাংলায়:** **জোড়া লাগানোর ফাঁদ।** প্রথম লাইনে লেখা আগে আছে, তাই `470` লেখার সাথে *জুড়ে* যায়, তারপর `60`-ও জুড়ে যায়: `47060`। দ্বিতীয় লাইনে ব্র্যাকেটের কারণে জাভা আগে `470 + 60 = 530` যোগ করে, তারপর জোড়া লাগায়।

---

## 6. Expected output

**`java Main.java`**

```
=== Notebooks ===
Cost         : 450
Full packs   : 2
Loose ones   : 2

=== Cart ===
Items        : 11
Cart total   : 470

=== Order Numbers ===
orderA (postfix) : 1000
orderB (prefix)  : 1002
counter now      : 1002

=== Checks ===
Free delivery?   : false
Bulk order?      : true
Gets discount?   : true
Any offer?       : false
Show tip?        : true
Well rated?      : false

=== Checkout ===
Cart total   : 470
Discount     : 47
Delivery fee : 60
To pay       : 483

=== The + Trap ===
Without brackets: 47060
With brackets   : 530
```

**`java Practice.java`**

```
=== Example 1: Leap Years ===
2024 | by 4: true | by 100: false | by 400: false -> LEAP YEAR
2025 | by 4: false | by 100: false | by 400: false -> not a leap year
1900 | by 4: true | by 100: true | by 400: false -> not a leap year
2000 | by 4: true | by 100: true | by 400: true -> LEAP YEAR

=== Example 2: Bank Account ===
Balance     : 16800.0
Daily limit : 4200.0
Request     : 5000.0 -> Declined: over the daily limit

=== Example 3: Class Planner ===
Class length  : 2 h 15 min
Full groups   : 7, left over: 5
Groups needed : 8
Roll 23 -> lab group B (odd rolls)

=== Example 4: Likes ===
Postfix likes++ prints : 99
Now likes is           : 100
Prefix ++likes prints  : 101
Unread messages        : 1

=== Example 5: Traps ===
Total: 011
Total: 11
11 items
14
20
50
131
AB
true
```

**Things that may surprise you:**

- **`orderA (postfix) : 1000`**: `orderA` got the value from *before* the increase. And `counter now` is `1002`, because the counter was increased twice.
- **`Well rated? : false`** and no crash: short-circuiting skipped the division by zero.
- **`Without brackets: 47060`**: text came first, so `+` joined `470` and `60` instead of adding them.
- **`Request : 5000.0`**: `request` is a `double`, so even though we wrote `5000`, it prints with `.0`.
- **`Postfix likes++ prints : 99`**: the `println` received the old value; `likes` became `100` right after.
- **`131`**: `'A' + 'B'` adds the two Unicode numbers (65 + 66). Starting with `""` turns it into text: `AB`.

> **বাংলায়:** যেগুলো দেখে অবাক হতে পারো: `orderA` পেয়েছে বাড়ানোর **আগের** মান `1000`, আর কাউন্টার দুইবার বেড়েছে বলে শেষে `1002`। শূন্য দিয়ে ভাগ থাকা সত্ত্বেও `Well rated?` লাইনে crash হয়নি, কারণ short-circuit ভাগের অংশটা বাদ দিয়েছে। `47060` এসেছে, কারণ লেখা আগে থাকায় `+` যোগ না করে জোড়া লাগিয়েছে। `request` হলো `double`, তাই `5000` লিখলেও `5000.0` প্রিন্ট হয়েছে। `likes++` প্রিন্ট করেছে পুরোনো `99`, তার ঠিক পরে মান `100` হয়েছে। আর `'A' + 'B'` দুটি Unicode সংখ্যা যোগ করে `131` দিয়েছে; শুরুতে `""` দিলে সেটা লেখা হয়ে `AB` হয়।

---

## 7. Common mistakes and how to fix them

### Mistakes the compiler catches

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | `=` instead of `==` in a condition: `if (likes = 5)` | `incompatible types: int cannot be converted to boolean` | Compare with `==`: `if (likes == 5)` |
| 2 | Storing a decimal result in an `int`: `price = price * 1.5;` | `incompatible types: possible lossy conversion from double to int` | Make `price` a `double` (or cast, if chopping is OK) |
| 3 | Chained comparison: `18 <= age <= 60` | `bad operand types for binary operator '<='` | `age >= 18 && age <= 60` |
| 4 | Symbols in the wrong order: `marks =< 100` | `illegal start of type` | `=` comes second: `<=`, `>=`, `!=` |
| 5 | Writing words instead of symbols: `a > 0 and b > 0` | `';' expected` | `a > 0 && b > 0` (use `\|\|` for "or") |
| 6 | `!` on a number: `!stock > 0` | `bad operand type int for unary operator '!'` | Bracket the comparison: `!(stock > 0)` |
| 7 | Subtracting after text: `"To pay: " + price - discount` | `bad operand types for binary operator '-'` | Brackets: `"To pay: " + (price - discount)` |
| 8 | `++` on a literal: `5++;` | `unexpected type` (`required: variable`, `found: value`) | `++` and `--` only work on variables |
| 9 | Ternary with two different types: `int fee = isMember ? 0 : "free";` | `incompatible types: bad type in conditional expression` | Both choices must match the variable's type: `isMember ? 0 : 60` |
| 10 | A comparison on its own line: `x == 5;` | `not a statement` | Use it somewhere: `boolean isFive = x == 5;` (or did you mean `x = 5;`?) |

### Mistakes the compiler can't catch

| # | Mistake | What happens | Fix |
|---|---|---|---|
| 1 | `"Total: " + cartTotal + deliveryFee` | Prints `Total: 47060` | Brackets: `"Total: " + (cartTotal + deliveryFee)` |
| 2 | `5 / 2` when you wanted `2.5` | `2` | `5 / 2.0` or `(double) 5 / 2` |
| 3 | `balance =+ 500;` instead of `+=` | It means `balance = +500;` so the balance **becomes** `500` | `balance += 500;` |
| 4 | Odd check with `n % 2 == 1` | `false` for negative odd numbers (`-7 % 2` is `-1`) | Use `n % 2 != 0` |
| 5 | Risky check first: `100 / friends > 10 && friends > 0` with `friends = 0` | Crash: `Exception in thread "main" java.lang.ArithmeticException: / by zero` | Safety check first: `friends > 0 && 100 / friends > 10` |
| 6 | `int b = a++;` expecting the new value | `b` gets the **old** value | `++a`, or increase on its own line first |

> **বাংলায়:** প্রথম টেবিলের ভুলগুলো কম্পাইলার ধরে ফেলে: শর্তের ভেতরে `==`-এর বদলে `=` লেখা, `int`-এ দশমিক ফলাফল রাখা, গণিতের মতো `18 <= age <= 60` লেখা, `=<` উল্টো লেখা, `&&`-এর বদলে `and` লেখা, সংখ্যার ওপর `!` বসানো, লেখার পরে ব্র্যাকেট ছাড়া বিয়োগ করা, আর ternary-র দুই বিকল্পে দুই রকম টাইপ দেওয়া।
>
> দ্বিতীয় টেবিলের ভুলগুলো বেশি বিপজ্জনক, কারণ প্রোগ্রাম চলে কিন্তু উত্তর ভুল আসে, নয়তো চলতে চলতে crash করে। বিশেষ করে মনে রাখো: `=+` আর `+=` এক জিনিস নয়; `=+ 500` মানে ব্যালেন্সই `500` হয়ে যাওয়া! ঋণাত্মক বিজোড় সংখ্যায় `n % 2` হয় `-1`, তাই বিজোড় যাচাইয়ে `n % 2 != 0` লেখো। আর `&&`-এ নিরাপত্তার শর্ত (যেমন `friends > 0`) সবসময় আগে লেখো।

---

## 8. Comparing similar ideas

### `/` vs `%`

| | `/` (division) | `%` (remainder) |
|---|---|---|
| Question it answers | How many **full** groups? | How many are **left over**? |
| `17 / 5` vs `17 % 5` | `3` | `2` |
| `135 / 60` vs `135 % 60` | `2` (hours) | `15` (minutes) |
| Typical use | Averages, unit conversion | Even/odd, last digit, wrapping around |

> **বাংলায়:** `/` বলে কয়টা **পুরো** দল হয়, আর `%` বলে কয়টা **বাকি** থাকে। ১৩৫ মিনিটে `135 / 60 = 2` ঘণ্টা, আর `135 % 60 = 15` মিনিট।

### `x++` vs `++x`

| | `x++` (postfix) | `++x` (prefix) |
|---|---|---|
| Order | Use, then add 1 | Add 1, then use |
| `x = 5; y = x++;` vs `x = 5; y = ++x;` | `y` is `5`, `x` is `6` | `y` is `6`, `x` is `6` |
| On its own line (`x++;` / `++x;`) | Same effect: `x` goes up by 1 | Same effect: `x` goes up by 1 |

> **বাংলায়:** `x++` আগে ব্যবহার করে, পরে বাড়ায়; `++x` আগে বাড়ায়, পরে ব্যবহার করে। আলাদা লাইনে লিখলে দুটোর ফল একই।

### Three ways to add 1

| Code | When to use it |
|---|---|
| `count = count + 1;` | Clearest for absolute beginners |
| `count += 1;` | When the step might change (`count += 5;`) |
| `count++;` | The usual way for counters and loops |

> **বাংলায়:** তিনটি লাইনই `count`-এর মান ১ বাড়ায়। কাউন্টার আর লুপে সাধারণত `count++` লেখা হয়; ধাপ ১-এর বেশি হলে `+=` সুবিধাজনক।

### `&&` vs `||`

| | `&&` (AND) | `\|\|` (OR) |
|---|---|---|
| `true` when | **Both** sides are true | **At least one** side is true |
| Skips the right side when | The left side is `false` | The left side is `true` |
| Real example | Login: `usernameOk && passwordOk` | Free delivery: `total >= 500 \|\| isPremium` |

> **বাংলায়:** `&&` তখনই `true`, যখন দুই পাশই সত্য; লগইনে ইউজারনেম **এবং** পাসওয়ার্ড দুটোই ঠিক হতে হয়। `||` তখনই `true`, যখন অন্তত একটি সত্য; ৫০০ টাকার বেশি অর্ডার **অথবা** প্রিমিয়াম মেম্বার হলেই ফ্রি ডেলিভারি।

### Ternary vs `if-else`

```java
int deliveryFee = freeDelivery ? 0 : 60;      // ternary: one line, chooses a VALUE

int deliveryFee2;                             // if-else: can run whole blocks of code
if (freeDelivery) {
    deliveryFee2 = 0;
} else {
    deliveryFee2 = 60;
}
```

Use the ternary for a short choice between two values. Use `if-else` when each side needs several statements. You'll study `if-else` properly in the next topic.

> **বাংলায়:** দুটি মানের মধ্যে ছোট একটি বাছাইয়ের জন্য ternary ভালো, এক লাইনেই কাজ শেষ। কিন্তু প্রতিটি দিকে একাধিক কাজ করতে হলে `if-else` লাগবে, যা পরের টপিকে বিস্তারিত শিখবে।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/01-Java-Fundamentals/03-Operators"

java Main.java        # compile and run the main example
java Practice.java    # compile and run the practice examples
```

The two-step way works too: `javac Main.java`, then `java Main`. In VS Code, click the **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। তারপর `java Main.java` আর `java Practice.java` দিয়ে দুটো প্রোগ্রাম চালাও। চাইলে দুই ধাপেও করতে পারো (`javac Main.java`, তারপর `java Main`), অথবা VS Code-এ **Run** লেখায় ক্লিক করো।

---

## 10. Looking ahead: operators in OOP

- **Next topic (04-Conditions):** every `if` needs a `boolean`, and you build that `boolean` with relational and logical operators: `if (cgpa >= 3.5 && attendance >= 75)`.
- **05-Loops:** a typical loop is `for (int i = 0; i < 10; i++)`: a relational operator (`<`) and an increment (`++`) working together.
- **Methods in a class:** a bank account's `deposit` method is essentially one line, `balance += amount;`, and `withdraw` uses `balance -= amount;`.
- **Encapsulation:** in your encapsulation lab, a good `setCGPA` checks the value before saving it, with exactly the logical operators from this topic: `cgpa >= 0.0 && cgpa <= 4.0`.

> **বাংলায়:** পরের টপিকে (Conditions) প্রতিটি `if`-এর জন্য একটি `boolean` লাগবে, আর সেটা তুমি বানাবে আজকের relational আর logical অপারেটর দিয়ে, যেমন `if (cgpa >= 3.5 && attendance >= 75)`। লুপে `for (int i = 0; i < 10; i++)` লিখবে, যেখানে `<` আর `++` একসাথে কাজ করে। OOP-তে ব্যাংক অ্যাকাউন্টের `deposit` মেথড আসলে একটি লাইন, `balance += amount;`। আর তোমার encapsulation ল্যাবে ভালো একটি `setCGPA` মেথড মান রাখার আগে যাচাই করবে: `cgpa >= 0.0 && cgpa <= 4.0`, ঠিক আজকের logical অপারেটর দিয়ে।

---

## 11. Quick revision notes

- `/` with two `int`s gives an `int` (`7 / 2` is `3`); `%` gives the remainder (`7 % 2` is `1`).
- `n % 2 == 0` means even; `n % 10` is the last digit.
- `x += 5` means `x = x + 5` (also `-=`, `*=`, `/=`, `%=`). `=+` is **not** the same!
- `x++` uses the value, then adds 1; `++x` adds 1, then uses the value. On their own line, they're the same.
- Relational operators (`==`, `!=`, `>`, `<`, `>=`, `<=`) always give a `boolean`. `=` stores, `==` compares.
- `&&` needs both sides true; `||` needs at least one; `!` flips.
- **Short-circuit:** `&&` skips the right side if the left is `false`; `||` skips it if the left is `true`. Put safety checks first.
- `+` with a `String` joins text, left to right: `"Total: " + 0 + 11` is `"Total: 011"`. Use brackets to calculate first.
- Ternary: `condition ? valueIfTrue : valueIfFalse`.
- Precedence: `()` → `++ -- !` → `* / %` → `+ -` → comparisons → `&&` → `||` → `?:` → `=`. When in doubt, use brackets.
- Leap year: `(y % 4 == 0 && y % 100 != 0) || y % 400 == 0`.
- **Exam tip:** "`int a = 5; int b = a++ + 2;` What are `a` and `b`?" Answer: `a` is `6`, `b` is `7` (the old value `5` was used).

> **বাংলায়:** পরীক্ষার আগে এই লাইনগুলো আবার পড়ে নিও। সবচেয়ে বেশি প্রশ্ন আসে `/` আর `%`-এর ফলাফল, `x++` বনাম `++x`, short-circuit, `String`-এর সাথে `+`-এর বাম-থেকে-ডান ফাঁদ, আর অপারেটরের ক্রম (precedence) থেকে। leap year-এর নিয়মটাও মুখস্থ রাখো; এটা শর্ত (Conditions) টপিকেও কাজে লাগবে।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Tell me when you're done, and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
