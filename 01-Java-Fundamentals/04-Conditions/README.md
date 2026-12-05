# 04 · Conditions

**Roadmap:** 03-Operators → **04-Conditions** → 05-Loops → 06-Arrays → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: a student result processor (CGPA/grade calculator) |
| `Practice.java` | Five more examples: login, delivery fee, ATM menu, fall-through, post visibility |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need conditions?

So far, every program you wrote ran **every line, from top to bottom**, every time. Real software can't work like that. It has to **make decisions**:

- Wrong password? Show an error instead of the dashboard.
- Balance too low? Refuse the withdrawal.
- Marks 80 or more? Give an A+.

A **condition** lets a program choose which code to run, based on the data it has right now. Without conditions, an app could never react to its users.

> **বাংলায়:** এ পর্যন্ত তুমি যত প্রোগ্রাম লিখেছ, সবগুলো প্রতিবার **ওপর থেকে নিচে সব লাইন** চালিয়েছে। আসল সফটওয়্যার এভাবে চলতে পারে না; তাকে **সিদ্ধান্ত নিতে** হয়: পাসওয়ার্ড ভুল হলে ড্যাশবোর্ডের বদলে error দেখাও, ব্যালেন্স কম হলে টাকা তুলতে দিও না, নম্বর ৮০ বা তার বেশি হলে A+ দাও। **Condition** (শর্ত) প্রোগ্রামকে সেই মুহূর্তের ডেটা দেখে ঠিক করতে দেয় কোন কোড চলবে। শর্ত ছাড়া কোনো অ্যাপ ইউজারের কাজে সাড়া দিতে পারত না।

---

## 2. A real-world example: your semester result

When your university publishes results, the result system makes a chain of decisions for every student:

| Question the system asks | Possible answers | Java tool |
|---|---|---|
| Is attendance at least 75%? | yes → allowed to sit the final | `if` |
| Did the student pass (40 or more)? | PASSED / FAILED | `if-else` |
| Which letter grade? | A+, A, A-, B+ … F | `else-if` ladder |
| *If* passed, is the GPA high enough for a scholarship? | eligible / not this semester | nested `if` |
| GPA ≥ 3.75 **and** attendance ≥ 80%? | Dean's list yes / no | `&&` inside an `if` |
| Which remark for this grade? | Excellent / Good / … | `switch` |
| Which department page? | CSE → "Computer Science and Engineering" | enhanced `switch` |

Bangladeshi universities use the **UGC uniform grading scale**:

| Marks | Grade | Point | | Marks | Grade | Point |
|---|---|---|---|---|---|---|
| 80–100 | A+ | 4.00 | | 55–59 | B- | 2.75 |
| 75–79 | A | 3.75 | | 50–54 | C+ | 2.50 |
| 70–74 | A- | 3.50 | | 45–49 | C | 2.25 |
| 65–69 | B+ | 3.25 | | 40–44 | D | 2.00 |
| 60–64 | B | 3.00 | | below 40 | F | 0.00 |

`Main.java` is exactly this result processor, for one student.

> **বাংলায়:** ইউনিভার্সিটি রেজাল্ট প্রকাশ করার সময় রেজাল্ট সিস্টেম প্রতিটি স্টুডেন্টের জন্য পরপর কয়েকটি সিদ্ধান্ত নেয়: উপস্থিতি ৭৫% হয়েছে কি না, পাস করেছে কি না, কোন লেটার গ্রেড, পাস করলে স্কলারশিপ পাবে কি না, GPA আর উপস্থিতি দুটোই ভালো হলে Dean's list-এ নাম উঠবে কি না, ইত্যাদি। প্রতিটি সিদ্ধান্তের জন্য জাভায় আলাদা হাতিয়ার আছে (`if`, `if-else`, `else-if` ladder, nested `if`, `switch`)। বাংলাদেশের ইউনিভার্সিটিগুলো **UGC-র অভিন্ন গ্রেডিং পদ্ধতি** ব্যবহার করে, যা ওপরের টেবিলে দেওয়া আছে। `Main.java` ঠিক এই রেজাল্ট প্রসেসর, একজন স্টুডেন্টের জন্য।

---

## 3. What is a condition?

A **condition** is an expression that gives a `boolean`: `true` or `false`. You build it with the relational and logical operators from 03-Operators: `marks >= 40`, `isMember && total >= 1000`.

A **conditional statement** (`if`, `switch`) uses that answer to decide which block of code runs. Everything else in the program carries on as normal.

```
              marks >= 40 ?
              /           \
          true             false
           |                 |
  print "PASSED"      print "FAILED"
              \           /
           the program continues
```

Java gives you two families of decision tools:

| Tool | Decides using | Best for |
|---|---|---|
| `if` / `if-else` / `else-if` | Any `boolean` condition | Ranges (`marks >= 80`), combined conditions (`&&`, `\|\|`) |
| `switch` | One value matched against fixed options | Menus, codes, names (`case 1`, `case "CSE"`) |

> **বাংলায়:** **Condition** হলো এমন একটি expression, যার ফলাফল একটি `boolean`: `true` অথবা `false`। এটা তুমি বানাও আগের টপিকের relational আর logical অপারেটর দিয়ে, যেমন `marks >= 40`। আর **conditional statement** (`if`, `switch`) সেই উত্তর দেখে ঠিক করে কোন কোড-ব্লক চলবে; প্রোগ্রামের বাকি অংশ স্বাভাবিকভাবে চলতে থাকে। জাভায় দুই ধরনের হাতিয়ার আছে: `if` পরিবার যেকোনো `boolean` শর্তে কাজ করে, তাই সীমা (range) আর জটিল শর্তের জন্য ভালো; আর `switch` একটি মানকে কয়েকটি নির্দিষ্ট বিকল্পের সাথে মেলায়, তাই মেনু বা কোডের জন্য ভালো।

---

## 4. How conditions work

### 4.1 `if`: run a block only when the condition is true

```java
if (attendance >= 75) {
    System.out.println("Allowed to sit for the final exam");
}
```

The condition goes in **round brackets** `( )`, and the code to run goes in **curly braces** `{ }`. If the condition is `false`, Java skips the whole block and continues after the `}`.

**Golden rule: always use braces**, even for one line. Without braces, only the **first** statement belongs to the `if`:

```java
if (marks >= 40)
    System.out.println("Pass");
    System.out.println("Well done");   // NOT part of the if: always runs, even for 25 marks!
```

The indentation lies: Java ignores spaces. Braces make the meaning certain.

> **বাংলায়:** শর্ত বসে **গোল ব্র্যাকেট** `( )`-এর ভেতরে, আর যে কোড চলবে সেটা থাকে **কার্লি ব্রেস** `{ }`-এর ভেতরে। শর্ত `false` হলে জাভা পুরো ব্লকটা বাদ দিয়ে `}`-এর পর থেকে চালায়। **সোনালি নিয়ম: সবসময় ব্রেস দেবে**, এক লাইনের জন্যও। ব্রেস না দিলে শুধু **প্রথম** লাইনটাই `if`-এর অংশ; ওপরের উদাহরণে "Well done" সবসময় প্রিন্ট হবে, ২৫ নম্বর পেলেও! ইনডেন্টেশন দেখে ধোঁকা খেও না; জাভা স্পেস গোনে না, ব্রেস দেখে।

### 4.2 `if-else`: choose one of two paths

```java
if (marks >= 40) {
    System.out.println("PASSED");
} else {
    System.out.println("FAILED");
}
```

Exactly **one** of the two blocks runs, never both and never neither. `else` has no condition of its own: it means "in every other case".

> **বাংলায়:** দুটি ব্লকের মধ্যে ঠিক **একটি** চলবে; কখনো দুটোই নয়, আবার কোনোটাই না চলা, তাও নয়। `else`-এর নিজের কোনো শর্ত নেই; এর মানে "বাকি সব ক্ষেত্রে"।

### 4.3 The `else-if` ladder: choose one of many paths

```java
if (marks >= 80) {
    letterGrade = "A+";
} else if (marks >= 75) {
    letterGrade = "A";
} else if (marks >= 70) {
    letterGrade = "A-";
} else {
    letterGrade = "F";      // (shortened: Main.java has the full UGC scale)
}
```

Java checks the conditions **from top to bottom** and runs the block of the **first** one that is `true`. Then it jumps past the whole ladder. That is why `marks >= 75` doesn't need `&& marks < 80`: if marks were 80 or more, the first block would already have run.

**Order matters.** Put the most demanding condition first. If you wrote `marks >= 40` at the top, every passing student would get that grade, and the A+ check would never be reached.

> **বাংলায়:** জাভা শর্তগুলো **ওপর থেকে নিচে** একে একে দেখে, আর **প্রথম** যে শর্তটি `true` পায়, শুধু সেই ব্লকটা চালিয়ে পুরো ladder থেকে বেরিয়ে যায়। তাই `marks >= 75`-এর সাথে `&& marks < 80` লিখতে হয় না: নম্বর ৮০ বা তার বেশি হলে প্রথম ব্লকটাই আগে চলে যেত। **ক্রম খুব গুরুত্বপূর্ণ।** সবচেয়ে কঠিন শর্তটা সবার ওপরে রাখো। যদি `marks >= 40` সবার ওপরে লিখতে, তাহলে পাস করা সবাই সেই গ্রেডই পেত, A+-এর শর্ত পর্যন্ত জাভা কখনো পৌঁছাতই না।

### 4.4 Nested `if`: a decision inside a decision

Sometimes a second question only makes sense **after** the first one is answered:

```java
if (marks >= 40) {
    if (gradePoint >= 3.75) {
        System.out.println("Eligible for a merit scholarship");
    } else {
        System.out.println("Not this semester");
    }
} else {
    System.out.println("Not possible after failing");
}
```

The inner `if` is only checked when the outer condition is `true`. Each `else` belongs to the nearest `if` above it **in the same pair of braces**, which is another reason to always use braces and indent neatly.

> **বাংলায়:** কখনো কখনো দ্বিতীয় প্রশ্নটার মানে হয় শুধু প্রথম প্রশ্নের উত্তর জানার **পরে**: আগে দেখো পাস করেছে কি না, পাস করলে তবেই দেখো স্কলারশিপের মতো GPA আছে কি না। ভেতরের `if` শুধু তখনই যাচাই হয়, যখন বাইরের শর্ত `true`। প্রতিটি `else` তার ওপরের সবচেয়ে কাছের `if`-এর সাথে যুক্ত হয় (একই ব্রেসের ভেতরে); এজন্যও সবসময় ব্রেস দাও আর সুন্দর করে ইনডেন্ট করো।

### 4.5 Combining conditions with `&&`, `||` and `!`

Many nested `if`s can be flattened with logical operators:

```java
// Nested version
if (gradePoint >= 3.75) {
    if (attendance >= 80) {
        System.out.println("Dean's list");
    }
}

// Same logic with && (shorter and easier to read)
if (gradePoint >= 3.75 && attendance >= 80) {
    System.out.println("Dean's list");
}
```

Typical patterns:

```java
if (marks >= 70 && marks <= 74) { … }             // a range: BOTH ends must hold
if (amount >= 2000 || isPremium) { … }            // free delivery: ONE reason is enough
if (!isBlocked) { … }                             // NOT: run when isBlocked is false
```

Use nesting when the inner part needs its own `else` (like the scholarship example above). Use `&&` when you simply need everything to be true.

> **বাংলায়:** অনেক nested `if`-কে logical অপারেটর দিয়ে এক লাইনে লেখা যায়: "GPA ≥ 3.75 **এবং** উপস্থিতি ≥ 80" হলে `&&`। কোনো সীমার ভেতরে আছে কি না দেখতে দুই প্রান্তই `&&` দিয়ে যাচাই করো (`marks >= 70 && marks <= 74`)। একাধিক কারণের যেকোনো একটিই যথেষ্ট হলে `||` (২০০০ টাকার বেশি অর্ডার **অথবা** প্রিমিয়াম মেম্বার হলে ফ্রি ডেলিভারি)। আর কোনো কিছু "না" হলে চালাতে `!`। ভেতরের অংশের যদি নিজস্ব `else` লাগে, তখন nested `if` ব্যবহার করো; আর শুধু সবগুলো শর্ত সত্য হওয়া দরকার হলে `&&`।

### 4.6 The classic `switch` with `break`

When you compare **one value** against several fixed options, a `switch` is cleaner than a long ladder:

```java
switch (choice) {
    case 1:
        System.out.println("Check balance");
        break;
    case 2:
        System.out.println("Deposit");
        break;
    default:
        System.out.println("Invalid choice");
}
```

How it works: Java jumps to the `case` that matches `choice` and runs from there **until it meets a `break`**. `default` runs when no case matches (like the final `else`).

**Fall-through.** If you forget `break`, Java doesn't stop at the next `case`: it keeps going and runs the code of the cases below too. Usually that's a bug. But it's also how several cases can **share** code on purpose:

```java
switch (day) {
    case "Fri":
    case "Sat":                     // "Fri" has no code, so it falls into "Sat"
        System.out.println("Weekend");
        break;
    default:
        System.out.println("Weekday");
}
```

A classic `switch` works with `int`, `char`, `String` (and `byte`, `short`, and enums, which you'll meet later). It does **not** work with `double`, `float`, `long` or `boolean`, and each `case` must be a **fixed value** (`case 1:`, `case "CSE":`), not a range or a variable.

> **বাংলায়:** একটি মানকে কয়েকটি নির্দিষ্ট বিকল্পের সাথে মেলাতে লম্বা ladder-এর চেয়ে `switch` বেশি পরিষ্কার। জাভা মিলে যাওয়া `case`-এ লাফ দিয়ে যায়, আর সেখান থেকে **`break` না পাওয়া পর্যন্ত** চালাতে থাকে। কোনো `case` না মিললে `default` চলে, ঠিক শেষের `else`-এর মতো। **Fall-through:** `break` ভুলে গেলে জাভা পরের `case`-এ থামে না, নিচের case-গুলোর কোডও চালিয়ে যায়; সাধারণত এটা বাগ। তবে ইচ্ছে করে কয়েকটি case-কে একই কোড ভাগ করে দিতেও এটা কাজে লাগে: বাংলাদেশে শুক্র আর শনিবার সাপ্তাহিক ছুটি, তাই `"Fri"` আর `"Sat"` একই কোড চালায়। মনে রাখো: classic `switch` চলে `int`, `char`, `String`-এ, কিন্তু `double`, `long` বা `boolean`-এ নয়; আর প্রতিটি `case` একটি **নির্দিষ্ট মান** হতে হবে, কোনো সীমা বা ভেরিয়েবল নয়।

### 4.7 The enhanced `switch` with `->`

Modern Java (version 14 and later) has a cleaner `switch`. Each case uses an arrow `->`, and **there is no fall-through**, so you never need `break`:

```java
switch (choice) {
    case 1 -> System.out.println("Check balance");
    case 2 -> System.out.println("Deposit");
    case 3, 4 -> System.out.println("Coming soon");      // several labels, one arrow
    default -> System.out.println("Invalid choice");
}
```

Even better, an enhanced `switch` can **produce a value** (a *switch expression*). Note the `;` after the closing brace:

```java
String departmentName = switch (department) {
    case "CSE" -> "Computer Science and Engineering";
    case "EEE" -> "Electrical and Electronic Engineering";
    default -> "Unknown department";
};
```

When a `switch` produces a value, it must cover **every** possible input, so you'll almost always need a `default`. If a case needs several statements, put them in braces: `case 2 -> { … }`. You can't mix `->` and `:` in the same `switch`.

> **বাংলায়:** আধুনিক জাভায় (ভার্সন ১৪ থেকে) আরও পরিষ্কার একটি `switch` আছে। প্রতিটি case-এ তীরচিহ্ন `->` ব্যবহার হয়, আর এতে **কোনো fall-through নেই**, তাই `break` লাগে না। একটি তীরের আগে কমা দিয়ে কয়েকটি মান লেখা যায় (`case 3, 4 ->`)। আরও ভালো ব্যাপার: enhanced `switch` একটি **মান তৈরি করতে** পারে, যেটা সরাসরি একটি ভেরিয়েবলে রাখা যায়; তখন শেষের `}`-এর পরে `;` দিতে ভুলবে না। মান তৈরি করলে সম্ভাব্য **সব** ইনপুট কভার করতে হয়, তাই প্রায় সবসময় `default` লাগবে। কোনো case-এ একাধিক লাইন লাগলে ব্রেসে রাখো: `case 2 -> { … }`। একই `switch`-এ `->` আর `:` মেশানো যায় না।

### 4.8 Comparing Strings: `.equals()`, not `==`

This is one of the most common bugs in student programs, especially in login checks:

```java
String savedUsername = "robin21";
String typedUsername = input.nextLine();      // the user types: robin21

if (typedUsername == savedUsername) { … }       // false! (usually)
if (typedUsername.equals(savedUsername)) { … }  // true
```

Remember from 02-Data-Types that a `String` is a **reference type**: the variable holds an arrow to an object. `==` compares the **arrows** ("are these the same object in memory?"). Text typed by the user is always a **new** object, so `==` says `false` even though the letters are identical. `.equals()` compares the **letters**, which is what you actually want.

```
savedUsername [ ●-]---->  "robin21"      (object 1)
typedUsername [ ●-]---->  "robin21"      (object 2: same letters, different object)

==       compares the arrows   -> false
.equals  compares the letters  -> true
```

To ignore capital letters (for emails or usernames), use `.equalsIgnoreCase()`: `"Robin@Example.com".equalsIgnoreCase("robin@example.com")` is `true`.

**Why does `==` sometimes seem to work?** When both sides are literals written in your code (`"Dhaka" == "Dhaka"`), Java reuses one object for both, so `==` happens to say `true`. That's what makes this bug so sneaky: it passes your quick test and fails with real keyboard input. Rule: **for Strings, always use `.equals()`.** (`==` is still correct for primitives: `int`, `double`, `char`, `boolean`.)

> **বাংলায়:** স্টুডেন্টদের প্রোগ্রামে, বিশেষ করে লগইন চেকে, এটা সবচেয়ে বেশি হওয়া বাগগুলোর একটি। আগের টপিকে শিখেছ, `String` হলো **reference টাইপ**: ভেরিয়েবলে থাকে অবজেক্টের দিকে একটি তীর। `==` তুলনা করে **তীরগুলো**, অর্থাৎ "দুটো কি মেমরির একই অবজেক্ট?" ইউজার কিবোর্ডে যা টাইপ করে, সেটা সবসময় একটি **নতুন** অবজেক্ট, তাই অক্ষরগুলো হুবহু এক হলেও `==` বলে `false`। আর `.equals()` তুলনা করে **অক্ষরগুলো**, যেটা তুমি আসলে চাও। বড়-ছোট হাতের অক্ষরের পার্থক্য উপেক্ষা করতে (ইমেইল, ইউজারনেম) `.equalsIgnoreCase()` ব্যবহার করো।
>
> মজার ব্যাপার হলো, দুই পাশেই কোডে লেখা literal থাকলে (`"Dhaka" == "Dhaka"`) জাভা একটাই অবজেক্ট ব্যবহার করে, তাই `==` কাকতালীয়ভাবে `true` দেয়। এ কারণেই বাগটা এত ধূর্ত: তোমার ছোট পরীক্ষায় পাস করে যায়, কিন্তু আসল কিবোর্ড ইনপুটে ব্যর্থ হয়। নিয়ম: **String-এর জন্য সবসময় `.equals()`।** তবে primitive টাইপের (`int`, `double`, `char`, `boolean`) জন্য `==`-ই ঠিক।

---

## 5. The code: `Main.java`, line by line

Open `Main.java` next to this file. Here is what each important line does.

---

```java
if (attendance >= 75) {
    System.out.println("Exam        : allowed to sit for the final exam");
}
```

A plain `if`. `85 >= 75` is `true`, so the line is printed. If attendance were, say, 60, Java would skip the block and print nothing at all for this step.

> **বাংলায়:** এটা সাধারণ একটি `if`। `85 >= 75` সত্য, তাই লাইনটি প্রিন্ট হয়। উপস্থিতি যদি ধরো ৬০ হতো, জাভা ব্লকটা বাদ দিত, আর এই ধাপে কিছুই প্রিন্ট হতো না।

---

```java
if (marks >= 40) {
    System.out.println("Status      : PASSED");
} else {
    System.out.println("Status      : FAILED");
}
```

An `if-else`: exactly one of the two lines is printed. `76 >= 40` is `true`, so we see `PASSED`.

> **বাংলায়:** এটা `if-else`: দুটি লাইনের ঠিক একটি প্রিন্ট হবে। `76 >= 40` সত্য, তাই দেখা যায় `PASSED`।

---

```java
String letterGrade;
double gradePoint;
```

Declared **before** the ladder, without values. Every branch of the ladder (including the final `else`) gives them a value, so Java is sure they are set before we print them. Remove the final `else` and the compiler complains: `variable letterGrade might not have been initialized`.

> **বাংলায়:** ভেরিয়েবল দুটি ladder-এর **আগে**, মান ছাড়াই declare করা হয়েছে। ladder-এর প্রতিটি শাখা (শেষের `else` সহ) এদের মান দেয়, তাই জাভা নিশ্চিত থাকে যে প্রিন্ট করার আগে মান বসেছে। শেষের `else` মুছে দিলে কম্পাইলার বলবে `variable letterGrade might not have been initialized`।

---

```java
} else if (marks >= 75) {
    letterGrade = "A";
    gradePoint = 3.75;
```

For 76 marks, the first test (`76 >= 80`) is `false`, so Java moves down. `76 >= 75` is `true`, so this block runs, and Java skips **all** the remaining tests in the ladder.

> **বাংলায়:** ৭৬ নম্বরের জন্য প্রথম শর্ত (`76 >= 80`) মিথ্যা, তাই জাভা নিচে নামে। `76 >= 75` সত্য, তাই এই ব্লক চলে, আর ladder-এর বাকি **সব** শর্ত জাভা বাদ দিয়ে দেয়।

---

```java
if (marks >= 40) {
    if (gradePoint >= 3.75) {
```

A **nested if**. The scholarship question only makes sense for a student who passed, so it sits inside the pass check. The inner `if-else` decides between "eligible" and "not this semester".

> **বাংলায়:** এটা **nested if**। স্কলারশিপের প্রশ্নটা শুধু পাস করা স্টুডেন্টের জন্যই অর্থবহ, তাই এটা পাসের শর্তের ভেতরে বসানো। ভেতরের `if-else` ঠিক করে "eligible" নাকি "not this semester"।

---

```java
boolean deansList = gradePoint >= 3.75 && attendance >= 80;
boolean needsAdvising = gradePoint < 2.50 || attendance < 60;
```

Combined conditions stored in well-named `boolean` variables. Then `if (deansList)` reads almost like English. `if (!needsAdvising)` runs its block when `needsAdvising` is `false`.

> **বাংলায়:** একাধিক শর্ত জোড়া লাগিয়ে ভালো নামের `boolean` ভেরিয়েবলে রাখা হয়েছে, তাই পরে `if (deansList)` প্রায় ইংরেজি বাক্যের মতো পড়া যায়। `if (!needsAdvising)`-এর ব্লক চলে যখন `needsAdvising` হলো `false`।

---

```java
case "A+":
case "A":
case "A-":
    remark = "Excellent";
    break;
```

A classic `switch` on a `String`. `"A"` matches the second label. It has no code of its own, so it **falls through** to `remark = "Excellent";`, and `break` then jumps out of the `switch`. Without that `break`, the code would carry on and overwrite `remark` with `"Good"`.

> **বাংলায়:** এটা `String`-এর ওপর classic `switch`। `"A"` দ্বিতীয় label-এর সাথে মেলে। এর নিজের কোনো কোড নেই, তাই এটা **fall through** করে `remark = "Excellent";`-এ পৌঁছায়, তারপর `break` `switch` থেকে বের করে দেয়। ওই `break` না থাকলে কোড চলতেই থাকত, আর `remark`-এর মান বদলে `"Good"` হয়ে যেত।

---

```java
String departmentName = switch (department) {
    case "CSE" -> "Computer Science and Engineering";
    ...
    default -> "Unknown department";
};
```

An **enhanced switch used as an expression**: it produces a value that goes straight into `departmentName`. No `break` is needed, the `default` makes sure every possible input gets a value, and the statement ends with `;`.

> **বাংলায়:** এটা **expression হিসেবে ব্যবহৃত enhanced switch**: এটা একটি মান তৈরি করে, যা সরাসরি `departmentName`-এ চলে যায়। কোনো `break` লাগে না, `default` নিশ্চিত করে যে যেকোনো ইনপুটেরই একটি মান আছে, আর পুরো স্টেটমেন্ট শেষ হয় `;` দিয়ে।

---

```java
if (department.equals("CSE")) {
```

Strings are compared with `.equals()`, which checks the letters. Here `department` holds `"CSE"`, so the condition is `true`.

> **বাংলায়:** String তুলনা করা হয়েছে `.equals()` দিয়ে, যা অক্ষরগুলো মিলিয়ে দেখে। এখানে `department`-এ আছে `"CSE"`, তাই শর্তটি `true`।

---

## 6. Expected output

**`java Main.java`**

```
=== Result: Sabbir Hossain Robin ===
Marks       : 76
Attendance  : 85%
Exam        : allowed to sit for the final exam
Status      : PASSED
Grade       : A (3.75)
Scholarship : eligible for a merit scholarship
Dean's list : yes
Advising    : not needed
Remark      : Excellent
Department  : Computer Science and Engineering
Lab         : programming lab this semester
```

Try changing `marks` to `82`, `63` and `35` and run again. Predict each output before you run it.

**`java Practice.java`**

```
=== Example 1: Login ===
typedUsername == savedUsername      : false
typedUsername.equals(savedUsername) : true
Login successful. Welcome, robin21!
equals           : false
equalsIgnoreCase : true

=== Example 2: Delivery Fee ===
Dhaka, 2500 taka, premium: false -> fee 0
Dhaka, 800 taka, premium: false -> fee 60
Chattogram, 800 taka, premium: false -> fee 120
Sylhet, 1500 taka, premium: true -> fee 0

=== Example 3: ATM ===
[1] Balance: 5000.0
[2] Deposited 1500.0. New balance: 6500.0
[3] Withdrew 2000.0. New balance: 4500.0
[3] Insufficient balance for 10000.0
[7] Invalid choice
[4] Thank you for banking with us.

=== Example 4: Fall-through ===
Fri (classic switch)  : weekend
Fri (enhanced switch) : weekend
Rating 4 with missing breaks:
  Good
  Average
  Thanks for your feedback

=== Example 5: Who can see Rahim's post? ===
rahim -> can see it
karim -> can see it
sakib -> cannot see it
```

**Things that may surprise you:**

- **`typedUsername == savedUsername : false`**: the letters are identical, but they are two different objects. `.equals()` gives the correct answer.
- **`Grade : A (3.75)`**: 76 marks does not reach the A+ check (`76 >= 80` is false), so the ladder stops at the next true condition, `76 >= 75`.
- **`Rating 4 with missing breaks`** prints three lines: `case 4` matched, and with no `break`, Java fell through into `case 3` and `default` as well. That's the classic `switch` bug.
- **`Sylhet, 1500 taka, premium: true -> fee 0`**: the first condition uses `||`, so being premium is enough, even outside Dhaka and under 2000 taka.

> **বাংলায়:** যেগুলো দেখে অবাক হতে পারো: `typedUsername == savedUsername` লাইনে `false` এসেছে, কারণ অক্ষর এক হলেও অবজেক্ট দুটি আলাদা; `.equals()` সঠিক উত্তর দেয়। ৭৬ নম্বর A+-এর শর্তে পৌঁছায় না (`76 >= 80` মিথ্যা), তাই ladder পরের সত্য শর্ত `76 >= 75`-এ থেমে A দিয়েছে। `break` না থাকায় rating 4-এর জন্য তিনটি লাইন প্রিন্ট হয়েছে: `case 4` মিলেছে, তারপর জাভা `case 3` আর `default`-এও গড়িয়ে গেছে; এটাই classic `switch`-এর পরিচিত বাগ। আর সিলেটের অর্ডারে ফি ০, কারণ প্রথম শর্তে `||` আছে; প্রিমিয়াম মেম্বার হওয়াই যথেষ্ট। `Main.java`-তে `marks` বদলে `82`, `63`, `35` দিয়ে চালিয়ে দেখো; চালানোর আগে আউটপুট অনুমান করো।

---

## 7. Common mistakes and how to fix them

### Mistakes the compiler catches

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | `=` instead of `==`: `if (marks = 40)` | `incompatible types: int cannot be converted to boolean` | `if (marks == 40)` |
| 2 | No brackets around the condition: `if marks >= 40 {` | `'(' expected` | `if (marks >= 40) {` |
| 3 | Two statements under an `if` without braces, then `else` | `'else' without 'if'` | Always use `{ }` around each block |
| 4 | Python-style `elif (marks >= 70)` | `';' expected` | Java writes it as two words: `else if` |
| 5 | Variable not set on every path (ladder with no final `else`), then `println(grade)` | `variable grade might not have been initialized` | Add a final `else`, or give it a starting value |
| 6 | The same `case` twice: two `case 1:` | `duplicate case label` | Each case value must be unique |
| 7 | A variable as a case: `case limit:` | `constant expression required` | Cases must be fixed values. For ranges or variables, use `if-else` |
| 8 | Wrong type in a case: `switch (choice)` with `int choice`, then `case "1":` | `incompatible types: String cannot be converted to int` | Match the type: `case 1:` |
| 9 | `switch` on a `double` (or `boolean`): `switch (amount)` | `primitive patterns are a preview feature and are disabled by default.` | Use an `if-else` ladder for `double` and `boolean` |
| 10 | Switch expression with no `default`: `String action = switch (choice) { case 1 -> …; case 2 -> …; };` | `the switch expression does not cover all possible input values` | Add `default -> …;` |
| 11 | Mixing `->` and `:` in one switch | `different case kinds used in the switch` | Use only `->` or only `:` |

### Mistakes the compiler can't catch

| # | Mistake | What happens | Fix |
|---|---|---|---|
| 1 | Comparing Strings with `==`: `if (typedUsername == savedUsername)` | `false` for keyboard input, even when the text matches | `typedUsername.equals(savedUsername)` |
| 2 | Semicolon after the condition: `if (marks >= 40); { … }` | The `;` ends the `if`, so the block **always** runs, even for 25 marks. (`javac -Xlint:all` warns: `empty statement after if`) | Never put `;` right after `if (…)` |
| 3 | Forgetting `break` in a classic `switch` | Runs the matching case **and every case below it** (`javac -Xlint:all` warns: `possible fall-through into case`) | End each case with `break;`, or use the `->` switch |
| 4 | Ladder in the wrong order: `if (marks >= 40)` before `if (marks >= 80)` | Every passing student gets the lowest passing grade | Most demanding condition first |
| 5 | Missing braces: two lines under an `if` with no `{ }` | Only the first line is conditional; the second always runs | Always use `{ }` |
| 6 | Boundary slip: `if (marks > 80)` for "80 or more" | A student with exactly 80 doesn't get A+ | Read the rule carefully: "80 or more" is `>= 80` |

> **বাংলায়:** প্রথম টেবিলের ভুলগুলো কম্পাইলার ধরে ফেলে: শর্তে `==`-এর বদলে `=`, শর্তের চারপাশে ব্র্যাকেট না দেওয়া, ব্রেস ছাড়া দুই লাইনের পর `else` লেখা, পাইথনের মতো `elif` লেখা, সব শাখায় ভেরিয়েবলের মান না দেওয়া, একই `case` দুইবার লেখা, `case`-এ ভেরিয়েবল বা ভুল টাইপ বসানো, `double`-এর ওপর `switch` চালানো (এর error message একটু অদ্ভুত শোনায়, কিন্তু মানে হলো "`double` দিয়ে `switch` করা যায় না"), switch expression-এ `default` না দেওয়া, আর `->` ও `:` মেশানো।
>
> দ্বিতীয় টেবিলের ভুলগুলো বেশি বিপজ্জনক, কারণ প্রোগ্রাম চলে কিন্তু ভুল কাজ করে। সবচেয়ে বড় তিনটি: String-এ `==` ব্যবহার, `if (…)`-এর ঠিক পরে `;` দেওয়া (তাতে ব্লকটা সবসময় চলে), আর classic `switch`-এ `break` ভুলে যাওয়া। ladder-এর ক্রম উল্টো করা আর "৮০ বা তার বেশি"-কে `> 80` লেখাও খুব সাধারণ ভুল। টিপ: `javac -Xlint:all Main.java` দিয়ে কম্পাইল করলে জাভা কিছু সন্দেহজনক জায়গায় warning দেয়।

---

## 8. Comparing similar ideas

### `if-else` ladder vs `switch`

| | `if-else` ladder | `switch` |
|---|---|---|
| Checks | Any `boolean` condition | One value against fixed options |
| Ranges (`marks >= 80`) | Yes | No |
| Combined conditions (`&&`, `\|\|`) | Yes | No |
| Works with `double`, `boolean` | Yes | No |
| Best for | Grades, prices, limits | Menus, codes, day names |

> **বাংলায়:** `if-else` ladder যেকোনো শর্ত, সীমা আর `&&`/`||` সামলাতে পারে, তাই গ্রেড বা দামের সীমার জন্য উপযুক্ত। `switch` একটি মানকে নির্দিষ্ট কিছু বিকল্পের সাথে মেলায়, তাই ATM মেনু, ডিপার্টমেন্ট কোড বা দিনের নামের জন্য বেশি পরিষ্কার।

### Classic `switch` vs Enhanced `switch`

| | Classic (`case 1:`) | Enhanced (`case 1 ->`) |
|---|---|---|
| Needs `break` | Yes | No |
| Fall-through | Yes (on purpose or by accident) | Never |
| Several values in one case | Stack labels: `case "Fri": case "Sat":` | Commas: `case "Fri", "Sat" ->` |
| Can produce a value | No | Yes: `String x = switch (…) { … };` |
| Must cover every input | No | Yes, when it produces a value |

> **বাংলায়:** Classic `switch`-এ প্রতিটি case-এর শেষে `break` লাগে, আর না দিলে fall-through হয়। Enhanced `switch`-এ `break` লাগে না, fall-through কখনো হয় না, কমা দিয়ে কয়েকটি মান লেখা যায়, আর এটা সরাসরি একটি মান তৈরি করতে পারে। নতুন কোডে সাধারণত enhanced `switch` বেশি নিরাপদ; তবে পরীক্ষা আর পুরোনো কোডের জন্য classic-টাও ভালোভাবে জানতে হবে।

### `==` vs `.equals()` vs `.equalsIgnoreCase()`

| | `==` | `.equals()` | `.equalsIgnoreCase()` |
|---|---|---|---|
| Compares | References (same object?) | The letters, exactly | The letters, ignoring capitals |
| Use it for | Primitives: `int`, `double`, `char`, `boolean` | Strings (and other objects) | Emails, usernames, yes/no answers |
| `"Dhaka"` vs `"dhaka"` | (don't use for Strings) | `false` | `true` |

> **বাংলায়:** `==` primitive টাইপের জন্য (`int`, `double`, `char`, `boolean`)। String-এর অক্ষর হুবহু মেলাতে `.equals()`, আর বড়-ছোট হাতের পার্থক্য উপেক্ষা করে মেলাতে `.equalsIgnoreCase()`। String-এর জন্য কখনো `==` নয়।

### Nested `if` vs `&&`

| | Nested `if` | `&&` |
|---|---|---|
| Example | `if (a) { if (b) { … } }` | `if (a && b) { … }` |
| Can give a different message for each failure | Yes (each level can have its own `else`) | No (one `else` for everything) |
| Readability | Gets deep quickly | Flat and short |

> **বাংলায়:** শুধু "সবগুলো শর্ত সত্য কি না" জানতে চাইলে `&&` ছোট আর পরিষ্কার। কিন্তু কোন শর্তটা ব্যর্থ হলো তার ওপর ভিত্তি করে আলাদা বার্তা দেখাতে চাইলে nested `if` লাগবে, কারণ প্রতিটি স্তরের নিজস্ব `else` থাকতে পারে।

### Ternary vs `if-else`

| | Ternary `? :` | `if-else` |
|---|---|---|
| Produces a value | Yes | No (it runs statements) |
| Good for | A short choice between two values: `fee = isMember ? 0 : 60;` | Anything with several statements or more than two paths |

> **বাংলায়:** দুটি মানের মধ্যে ছোট একটি বাছাইয়ের জন্য ternary (আগের টপিকে শিখেছ)। একাধিক লাইন বা দুইয়ের বেশি পথ থাকলে `if-else`।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/01-Java-Fundamentals/04-Conditions"

java Main.java        # compile and run the main example
java Practice.java    # compile and run the practice examples
```

The two-step way works too: `javac Main.java`, then `java Main`. In VS Code, click the **Run** link above `public static void main`.

Some exercises read input with a `Scanner`. When the program waits, type your answer in the terminal and press **Enter**.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। তারপর `java Main.java` আর `java Practice.java` দিয়ে দুটো প্রোগ্রাম চালাও, অথবা VS Code-এ **Run** ক্লিক করো। কিছু অনুশীলনী `Scanner` দিয়ে ইনপুট নেয়; প্রোগ্রাম অপেক্ষা করলে টার্মিনালে উত্তর টাইপ করে **Enter** চাপো।

---

## 10. Looking ahead: conditions in OOP

- **Next topic (05-Loops):** a loop is a condition that is checked again and again: `while (balance > 0)`. You'll often put `if` statements *inside* loops, and `break` (which you just met in `switch`) also stops a loop.
- **Setters that protect data:** in your encapsulation lab, `setCGPA` should refuse bad values. That is just an `if`:

  ```java
  if (cgpa >= 0.0 && cgpa <= 4.0) {
      this.cgpa = cgpa;
  } else {
      System.out.println("Invalid CGPA");
  }
  ```

- **Methods that make decisions:** a `BankAccount`'s `withdraw` method uses `if (amount <= balance)` to refuse an overdraft, exactly like Example 3 in `Practice.java`. A `VirtualPet` might use an `else-if` ladder to describe its mood from its hunger level.
- **`.equals()` again:** `String`'s `.equals()` is a *method* of the `String` class. In the OOP topics you'll learn how classes can define their own `equals`.

> **বাংলায়:** পরের টপিকে (Loops) দেখবে, লুপ আসলে এমন একটি শর্ত যা বারবার যাচাই হয়, যেমন `while (balance > 0)`; আর লুপের ভেতরে প্রায়ই `if` বসাবে। OOP-তে তোমার encapsulation ল্যাবের `setCGPA` মেথড ভুল মান আটকাবে একটি `if` দিয়েই (`cgpa >= 0.0 && cgpa <= 4.0` হলে তবেই মান রাখবে)। `BankAccount` ক্লাসের `withdraw` মেথড `if (amount <= balance)` দিয়ে ব্যালেন্সের বেশি টাকা তুলতে দেবে না, ঠিক `Practice.java`-র Example 3-এর মতো। আর `.equals()` আসলে `String` ক্লাসের একটি মেথড; OOP টপিকে শিখবে কীভাবে নিজের ক্লাসেও `equals` লেখা যায়।

---

## 11. Quick revision notes

- `if (condition) { … }`: the condition must be a `boolean`, in round brackets.
- `if-else`: exactly one of the two blocks runs.
- `else-if` ladder: checked top to bottom, the **first** true condition wins. Put the most demanding condition first.
- Always use `{ }`, and never put `;` right after `if (…)`.
- Nested `if`: an `if` inside another; use it when each level needs its own `else`. Otherwise prefer `&&`.
- Ranges need both ends: `marks >= 70 && marks <= 74`, never `70 <= marks <= 74`.
- Classic `switch`: `case value:` … `break;`. Without `break`, execution falls through into the next case. `default` is like the final `else`.
- `switch` works with `int`, `char`, `String` (not `double`, `long`, `boolean`), and cases must be fixed values.
- Enhanced `switch`: `case 1 ->`, no `break`, no fall-through, `case "Fri", "Sat" ->`. As an expression, it needs a `default` and ends with `;`.
- Strings: `.equals()` (or `.equalsIgnoreCase()`), **never** `==`.
- A variable assigned inside an `if` must get a value on **every** path before you use it.
- **Exam tip:** "What is printed when `break` is missing?" Find the matching case, then print **every** case below it until a `break` or the end of the `switch`.
- **Exam tip:** "Why is `if (name == "Rahim")` wrong?" Because `==` compares references, not text; use `name.equals("Rahim")`.

> **বাংলায়:** পরীক্ষার আগের রাতে এই লাইনগুলো আবার পড়ে নিও। সবচেয়ে বেশি প্রশ্ন আসে else-if ladder-এর ক্রম, `break` না থাকলে switch-এর আউটপুট (fall-through), classic বনাম enhanced switch, আর String-এ `==` বনাম `.equals()` থেকে।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Tell me when you're done, and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
