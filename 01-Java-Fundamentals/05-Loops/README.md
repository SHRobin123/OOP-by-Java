# 05 · Loops

**Roadmap:** 01-Java-Fundamentals → … → 04-Conditions → **05-Loops** → 06-Arrays → 07-Methods → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: a savings plan and a guessing game |
| `Practice.java` | Five more examples: times table, grid, star patterns, primes, followers |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need loops?

Programs repeat work all the time: print the 7 times table, send a notification to 500 followers, let a user try their PIN up to 3 times, keep asking "guess again" until the guess is right.

Without loops you would copy and paste the same line again and again. That makes the code long and easy to get wrong. Worse, for "repeat **until** something happens" (until the guess is right), you can't copy-paste at all, because you don't know in advance how many lines you'd need.

A loop tells Java: *"run this block of code again and again, as long as this condition is true."*

> **বাংলায়:** প্রোগ্রামে একই কাজ বারবার করতে হয়: ৭-এর নামতা প্রিন্ট করা, ৫০০ জন ফলোয়ারকে নোটিফিকেশন পাঠানো, ইউজারকে ৩ বার পর্যন্ত PIN দেওয়ার সুযোগ দেওয়া, কিংবা সঠিক সংখ্যা না মেলা পর্যন্ত "আবার চেষ্টা করো" বলা। লুপ ছাড়া একই লাইন বারবার কপি-পেস্ট করতে হতো, এতে কোড লম্বা হয় আর ভুলের সুযোগ বাড়ে। তার চেয়েও বড় সমস্যা: "কোনো কিছু না ঘটা পর্যন্ত চালিয়ে যাও" ধরনের কাজে কপি-পেস্ট সম্ভবই না, কারণ আগে থেকে জানোই না কয়টা লাইন লাগবে। লুপ জাভাকে বলে: "যতক্ষণ এই শর্ত সত্য, ততক্ষণ এই কোড ব্লকটি বারবার চালাও।"

---

## 2. A real-world example: three kinds of repeating

Look at three everyday jobs. Each one repeats, but in a different way:

| Situation | Do we know how many times? | Java loop |
|---|---|---|
| An invigilator collects exam scripts from 40 students | Yes, exactly 40 | `for` |
| A bus helper keeps calling "Gulistan! Gulistan!" until every seat is full | No, it depends on how many people come | `while` |
| You taste the curry, add salt if needed, and taste again | No, but you always taste **at least once** | `do-while` |

All three have the same ingredients: a **job to repeat** (collect a script, call out, taste), a **condition** that decides when to stop (40 scripts done, bus full, curry tastes right), and **progress**: something changes each time, so the repeating can actually end.

> **বাংলায়:** প্রতিদিনের তিনটি কাজ দেখো। তিনটিতেই কিছু একটা বারবার হয়, কিন্তু ভিন্নভাবে। পরীক্ষার হলে গার্ড ৪০ জন ছাত্রের খাতা নেন: কতবার করতে হবে আগে থেকেই জানা (ঠিক ৪০ বার), তাই এটা `for`। বাসের হেলপার "গুলিস্তান! গুলিস্তান!" বলে ডাকতেই থাকে যতক্ষণ না সিট ভরে: কতবার ডাকতে হবে জানা নেই, তাই এটা `while`। তরকারির লবণ চেখে দেখা: অন্তত একবার তো চাখতেই হবে, তারপর দরকার হলে লবণ দিয়ে আবার চাখা, তাই এটা `do-while`। তিনটিতেই একই উপাদান আছে: বারবার করার মতো একটি **কাজ**, কখন থামবে সেটা ঠিক করার একটি **শর্ত**, আর প্রতিবার কিছু একটা **বদলানো**, যাতে কাজটা একসময় শেষ হয়।

---

## 3. What is a loop?

A loop is a statement that **runs a block of code again and again while a condition is true**. One run of the block is called an **iteration** (or a round).

Almost every correct loop has four parts:

| Part | Question it answers | Example |
|---|---|---|
| **Start** (initialization) | Where do we begin? | `int count = 1;` |
| **Condition** | Should we run the block (again)? | `count <= 3` |
| **Body** | What do we repeat? | `System.out.println("Hello " + count);` |
| **Update** | What changes so we move toward the end? | `count++;` |

```java
int count = 1;                              // 1. start
while (count <= 3) {                        // 2. condition
    System.out.println("Hello " + count);   // 3. body
    count++;                                // 4. update
}
```

This prints `Hello 1`, `Hello 2`, `Hello 3`. When `count` becomes `4`, the condition `4 <= 3` is `false`, and the loop ends.

> **বাংলায়:** লুপ হলো এমন একটি স্টেটমেন্ট, যা **একটি শর্ত সত্য থাকা পর্যন্ত একটি কোড ব্লক বারবার চালায়**। ব্লকটি একবার চলাকে বলে একটি **iteration** (বা এক রাউন্ড)। প্রায় প্রতিটি সঠিক লুপের চারটি অংশ থাকে: **শুরু** (কোথা থেকে শুরু করব), **শর্ত** (আবার চালাব কি না), **বডি** (কী বারবার করব), আর **আপডেট** (কী বদলাবে যাতে লুপ শেষের দিকে এগোয়)। ওপরের উদাহরণে `Hello 1`, `Hello 2`, `Hello 3` প্রিন্ট হয়। যখন `count`-এর মান `4` হয়, তখন `4 <= 3` মিথ্যা, তাই লুপ থেমে যায়।

---

## 4. How loops work

### 4.1 The `for` loop: when you know the count

```java
for (int i = 1; i <= 5; i++) {
    System.out.println("Receipt #" + i);
}
```

The header has three parts, separated by **semicolons**: `for (start; condition; update)`. Java runs them in this order:

1. `int i = 1` runs **once**, at the very beginning.
2. Check `i <= 5`. If it's `false`, the loop ends.
3. Run the body.
4. Run the update `i++`, then go back to step 2.

| Round | `i` | `i <= 5`? | Prints |
|---|---|---|---|
| 1 | 1 | true | `Receipt #1` |
| 2 | 2 | true | `Receipt #2` |
| 3 | 3 | true | `Receipt #3` |
| 4 | 4 | true | `Receipt #4` |
| 5 | 5 | true | `Receipt #5` |
| — | 6 | **false** | (loop ends) |

The loop can also count down or jump in steps:

```java
for (int i = 10; i >= 1; i--) { ... }     // 10, 9, 8, ... 1
for (int i = 0; i <= 10; i += 2) { ... }  // 0, 2, 4, 6, 8, 10
```

A variable declared in the header (like `i`) exists **only inside the loop**. After the closing `}` it's gone.

> **বাংলায়:** `for` লুপের হেডারে তিনটি অংশ থাকে, মাঝে **সেমিকোলন** দিয়ে আলাদা করা: শুরু, শর্ত, আপডেট। জাভা এগুলো এই ক্রমে চালায়: শুরুর অংশ (`int i = 1`) একদম শুরুতে **একবারই** চলে। তারপর শর্ত (`i <= 5`) দেখা হয়; মিথ্যা হলে লুপ শেষ। সত্য হলে বডি চলে, তারপর আপডেট (`i++`), তারপর আবার শর্ত দেখা হয়। ওপরের টেবিলে দেখো, `i` যখন `6` হয়, শর্ত মিথ্যা হয়ে লুপ থামে, তাই মোট ৫ বার চলে। লুপ উল্টো দিকেও গুনতে পারে (`i--`), আবার ২ করে লাফিয়েও যেতে পারে (`i += 2`)। হেডারে তৈরি করা ভেরিয়েবল (`i`) শুধু লুপের ভেতরেই থাকে; `}`-এর পরে এটার আর অস্তিত্ব নেই।

### 4.2 The `while` loop: when you don't know the count

```java
int balance = 1000;
int months = 0;

while (balance < 5000) {        // checked BEFORE every round
    balance = balance + 1000;
    months++;
}
// months is now 4
```

We don't know beforehand how many months it will take, so `while` is the natural choice. The condition is checked **before** each round. If it's `false` at the very start, the body runs **zero** times:

```java
int stock = 0;
while (stock > 0) {             // false immediately
    System.out.println("Selling one item...");   // never runs
    stock--;
}
```

> **বাংলায়:** কত মাস লাগবে আগে থেকে জানি না, তাই এখানে `while` সবচেয়ে মানানসই। `while` লুপে প্রতিটি রাউন্ডের **আগে** শর্ত দেখা হয়। শুরুতেই শর্ত মিথ্যা হলে বডি **একবারও** চলবে না। যেমন দোকানে স্টক `0` হলে "একটি আইটেম বিক্রি হচ্ছে" লাইনটি কখনো প্রিন্ট হবে না, আর এটাই সঠিক আচরণ।

### 4.3 The `do-while` loop: run at least once

```java
int number = 10;
do {
    System.out.println("This prints once, even though 10 < 5 is false.");
} while (number < 5);           // checked AFTER the round; note the ;
```

`do-while` runs the body **first** and checks the condition **after**. So the body always runs **at least once**. This is perfect when you can't check anything until the body has run: a game (you must guess before we can check the guess), a menu (show it, then see what the user picked), or input checking (read a PIN, then see if it's right).

Two things to remember:

- It ends with a **semicolon**: `} while (condition);`
- A variable used in the condition must be declared **before** `do`, not inside the body.

> **বাংলায়:** `do-while` আগে বডি চালায়, **পরে** শর্ত দেখে। তাই বডি **অন্তত একবার** চলবেই, শুরুতে শর্ত মিথ্যা হলেও। যেখানে বডি না চালিয়ে কিছু যাচাই করাই সম্ভব না, সেখানে এটা দারুণ কাজে লাগে: গেম (আগে অনুমান করতে হবে, তবেই মিলিয়ে দেখা যাবে), মেনু (আগে দেখাও, তারপর ইউজার কী বাছল দেখো), বা ইনপুট যাচাই (আগে PIN নাও, তারপর ঠিক কি না দেখো)। দুটো জিনিস মনে রাখো: এটা **সেমিকোলন** দিয়ে শেষ হয় (`} while (condition);`), আর শর্তে যে ভেরিয়েবল ব্যবহার করবে সেটা `do`-এর **আগেই** ডিক্লেয়ার করতে হবে, বডির ভেতরে নয়।

### 4.4 Choosing the right loop

Ask yourself these questions, in order:

1. Do I know **how many times** (or am I going through a range like 1 to 10)? → **`for`**
2. Am I repeating **until something happens**, and it might not need to run at all? → **`while`**
3. Must the body run **at least once** before I can check? → **`do-while`**

Any loop can be rewritten as another kind; pick the one that makes the code **easiest to read**.

```java
// Same job, two loops: print 1 to 3
for (int i = 1; i <= 3; i++) { System.out.println(i); }

int j = 1;
while (j <= 3) { System.out.println(j); j++; }
```

> **বাংলায়:** নিজেকে এই প্রশ্নগুলো ক্রমানুসারে করো: (১) কতবার চলবে জানি, বা ১ থেকে ১০-এর মতো একটা সীমার মধ্যে যাচ্ছি? তাহলে **`for`**। (২) কোনো কিছু না ঘটা পর্যন্ত চালাতে হবে, আর হয়তো একবারও চালানোর দরকার নাও হতে পারে? তাহলে **`while`**। (৩) যাচাই করার আগে বডি অন্তত একবার চালাতেই হবে? তাহলে **`do-while`**। যেকোনো লুপকে অন্য ধরনের লুপে রূপান্তর করা যায়; যেটায় কোড **সবচেয়ে সহজে পড়া যায়**, সেটাই বেছে নাও।

### 4.5 `break` and `continue`

```java
for (int i = 1; i <= 10; i++) {
    if (i == 3) {
        continue;       // skip 3, jump to i = 4
    }
    if (i == 6) {
        break;          // stop the whole loop at 6
    }
    System.out.print(i + " ");
}
// prints: 1 2 4 5
```

- **`break`** leaves the loop **immediately**. Use it when the job is done early: the correct guess was found, the PIN matched, the search found its item.
- **`continue`** skips the **rest of this round** and jumps to the next one. Use it to skip bad data: a negative price, a blocked user, a holiday.

In nested loops (next section), `break` and `continue` affect only the **innermost** loop they're in.

> **বাংলায়:** **`break`** সাথে সাথে পুরো লুপ থেকে বেরিয়ে যায়। কাজ আগেভাগে শেষ হয়ে গেলে এটা ব্যবহার করো: সঠিক সংখ্যা পাওয়া গেছে, PIN মিলে গেছে, বা খুঁজতে থাকা জিনিসটা পাওয়া গেছে। **`continue`** শুধু **এই রাউন্ডের বাকি অংশ** বাদ দিয়ে পরের রাউন্ডে চলে যায়; লুপ চলতেই থাকে। ভুল বা অপ্রয়োজনীয় ডেটা বাদ দিতে এটা কাজে লাগে, যেমন ঋণাত্মক দাম বা ব্লক করা ইউজার। ওপরের উদাহরণে `3` বাদ পড়েছে (`continue`), আর `6`-এ পৌঁছে পুরো লুপ থেমে গেছে (`break`), তাই প্রিন্ট হয় `1 2 4 5`। নেস্টেড লুপে `break` আর `continue` শুধু যে লুপের ভেতরে লেখা, সেই **সবচেয়ে ভেতরের** লুপের ওপর কাজ করে।

### 4.6 Nested loops: a loop inside a loop

```java
for (int row = 1; row <= 3; row++) {        // outer loop: 3 rows
    for (int col = 1; col <= 4; col++) {    // inner loop: 4 stars per row
        System.out.print("* ");             // print: stay on the same line
    }
    System.out.println();                   // row done: move to the next line
}
```

```
* * * * 
* * * * 
* * * * 
```

For **every** round of the outer loop, the inner loop runs **completely**. So the body runs 3 × 4 = 12 times. Think of the outer loop as **rows** and the inner loop as **columns**. This is exactly how multiplication tables, seat plans and star patterns are printed.

**Trick for star patterns:** before coding, write a small table of row number → number of stars (and spaces), then find the formula.

| Row `i` | Stars in a right triangle | Spaces in a pyramid (5 rows) | Stars in a pyramid |
|---|---|---|---|
| 1 | 1 | 4 | 1 |
| 2 | 2 | 3 | 3 |
| 3 | 3 | 2 | 5 |
| formula | `i` | `5 - i` | `2 * i - 1` |

> **বাংলায়:** লুপের ভেতরে আরেকটি লুপকে বলে **nested loop**। বাইরের লুপের **প্রতিটি** রাউন্ডে ভেতরের লুপ **পুরোটা** চলে। তাই ওপরের উদাহরণে বডি মোট ৩ × ৪ = ১২ বার চলে। বাইরের লুপকে **সারি (row)** আর ভেতরের লুপকে **কলাম** হিসেবে ভাবো। নামতার ছক, পরীক্ষার সিট প্ল্যান, স্টার প্যাটার্ন সবই এভাবে প্রিন্ট হয়। খেয়াল করো: ভেতরের লুপে `print` (একই লাইনে থাকে), আর সারি শেষ হলে `println` (নতুন লাইনে যায়)। স্টার প্যাটার্নের কৌশল: কোড লেখার আগে একটা ছোট টেবিল বানাও, কোন সারিতে কয়টা স্টার আর কয়টা স্পেস, তারপর সূত্রটা বের করো (যেমন পিরামিডে স্টার `2 * i - 1`)।

### 4.7 Off-by-one errors

An **off-by-one error** means the loop runs **one time too many or one time too few**. It's the most common loop bug, and the compiler can't catch it: the program runs, it's just wrong.

| Loop header | Values of `i` | Runs |
|---|---|---|
| `for (int i = 1; i <= n; i++)` | 1 … n | n times ✓ |
| `for (int i = 0; i < n; i++)` | 0 … n-1 | n times ✓ (you'll use this with arrays) |
| `for (int i = 1; i < n; i++)` | 1 … n-1 | n-1 times ✗ |
| `for (int i = 0; i <= n; i++)` | 0 … n | n+1 times ✗ |

**Habit:** after writing a loop, ask *"What is `i` in the first round? What is it in the last round?"*

> **বাংলায়:** **Off-by-one error** মানে লুপ একবার বেশি বা একবার কম চলছে। এটা লুপের সবচেয়ে কমন ভুল, আর কম্পাইলার এটা ধরতে পারে না: প্রোগ্রাম ঠিকই চলে, শুধু ফলাফল ভুল আসে। নিয়মটা মনে রাখো: `1` থেকে শুরু করলে `<= n`, আর `0` থেকে শুরু করলে `< n`; দুটোই ঠিক n বার চলে। লুপ লেখার পর নিজেকে জিজ্ঞেস করার অভ্যাস করো: "প্রথম রাউন্ডে `i` কত? শেষ রাউন্ডে `i` কত?"

### 4.8 Infinite loops

An **infinite loop** never ends, because its condition never becomes `false`. The usual causes:

```java
int n = 5;
while (n > 0) {
    System.out.println(n);
    // forgot n--;  ->  n stays 5 forever
}

for (int i = 10; i >= 1; i++) { ... }   // i goes UP, but we're counting DOWN

while (n > 0); {                        // the ; is an empty body that repeats forever
    n--;
}
```

If your program seems frozen or prints the same line endlessly, press **Ctrl + C** in the terminal (or the red **Stop** button in VS Code).

Sometimes an endless loop is on purpose: `while (true) { ... }` with a `break` inside is common in games and servers. Without any `break`, Java even refuses code written after it: `unreachable statement`.

> **বাংলায়:** **Infinite loop** কখনো শেষ হয় না, কারণ এর শর্ত কখনো মিথ্যা হয় না। সাধারণ কারণগুলো: আপডেট লিখতে ভুলে যাওয়া (`n--` নেই, তাই `n` চিরকাল `5`), আপডেট উল্টো দিকে যাওয়া (নিচের দিকে গুনছি কিন্তু `i++` লিখেছি), আর `while (...)`-এর পরে ভুল করে `;` দেওয়া (তখন `;` নিজেই একটা খালি বডি হয়ে অনন্তকাল চলতে থাকে)। প্রোগ্রাম আটকে গেলে বা একই লাইন অনবরত প্রিন্ট করলে টার্মিনালে **Ctrl + C** চাপো (VS Code-এ লাল **Stop** বাটন)। কখনো কখনো ইচ্ছা করেই অসীম লুপ লেখা হয়: ভেতরে `break` রেখে `while (true)` গেম আর সার্ভারে খুব কমন।

### 4.9 Putting it together: the guessing game

Remember your **GuessTheNumber** program with `Math.random()` and `if(a==random)`? With a loop, the player can keep guessing until they get it right. Here is the real version with keyboard input:

```java
Scanner input = new Scanner(System.in);
int secret = (int) (Math.random() * 100) + 1;   // 1 to 100
int guess;                                      // declared before the loop
int attempts = 0;

do {
    System.out.print("Your guess: ");
    guess = input.nextInt();
    attempts++;

    if (guess > secret) {
        System.out.println("Too high!");
    } else if (guess < secret) {
        System.out.println("Too low!");
    }
} while (guess != secret);

System.out.println("Correct! You needed " + attempts + " attempts.");
```

`Main.java` uses the same loop, but replaces `Math.random()` with a fixed secret (`37`) and the keyboard with a "demo player", so the output is identical every time you run it. You'll build the full game, with an attempt limit and "play again", in Exercise 5.

> **বাংলায়:** তোমার **GuessTheNumber** প্রোগ্রামটা মনে আছে, যেখানে `Math.random()` আর `if(a==random)` ছিল? লুপ যোগ করলে প্লেয়ার সঠিক সংখ্যা না পাওয়া পর্যন্ত অনুমান করে যেতে পারে। এখানে `do-while` সবচেয়ে মানানসই, কারণ অন্তত একবার অনুমান না করলে মিলিয়ে দেখার কিছুই থাকে না। `Main.java`-তে একই লুপ আছে, তবে `Math.random()`-এর বদলে একটি নির্দিষ্ট সংখ্যা (`37`) আর কিবোর্ডের বদলে একজন "ডেমো প্লেয়ার" ব্যবহার করা হয়েছে, যাতে প্রতিবার রান করলে একই আউটপুট আসে। চেষ্টার সীমা আর "আবার খেলবে?" সহ পুরো গেমটা তুমি Exercise 5-এ বানাবে।

---

## 5. The code: `Main.java`, line by line

Open `Main.java` next to this file. Here is what each important line does.

---

```java
for (int month = 1; month <= 6; month++) {
```

A `for` loop, because we know the exact count: 6 months. `month` starts at `1`, the loop runs while `month <= 6`, and `month++` adds 1 after every round. So `month` is 1, 2, 3, 4, 5, 6 inside the body.

> **বাংলায়:** এখানে `for` লুপ, কারণ ঠিক কতবার চলবে জানি: ৬ মাস। `month` শুরু হয় `1` থেকে, `month <= 6` যতক্ষণ সত্য ততক্ষণ চলে, আর প্রতি রাউন্ডের শেষে `month++` মান ১ বাড়ায়। তাই বডির ভেতরে `month` হয় ১, ২, ৩, ৪, ৫, ৬।

---

```java
balance = balance + monthlyDeposit;
```

The **accumulator pattern** from 01-Variables, now inside a loop. Each round adds another 2000 to the running total. `balance` was declared **before** the loop, so it keeps its value between rounds and still exists after the loop.

> **বাংলায়:** 01-Variables-এ শেখা **accumulator প্যাটার্ন**, এবার লুপের ভেতরে। প্রতি রাউন্ডে মোট টাকার সাথে আরও ২০০০ যোগ হয়। `balance` লুপের **আগে** ডিক্লেয়ার করা, তাই রাউন্ড থেকে রাউন্ডে এর মান থেকে যায়, আর লুপ শেষ হওয়ার পরেও এটা ব্যবহার করা যায়।

---

```java
while (balance < goal) {
    balance = balance + monthlyDeposit;
    extraMonths++;
}
```

A `while` loop, because we **don't** know how many months it takes; we only know when to stop. Before each round Java asks "is `balance < goal`?" `extraMonths++` is the **counter pattern**: it counts how many rounds happened. When `balance` reaches `20000.0`, the condition is `false` and the loop stops.

> **বাংলায়:** এখানে `while` লুপ, কারণ কত মাস লাগবে আমরা **জানি না**; শুধু জানি কখন থামতে হবে। প্রতিটি রাউন্ডের আগে জাভা জিজ্ঞেস করে: "`balance` কি এখনো `goal`-এর চেয়ে কম?" `extraMonths++` হলো **কাউন্টার প্যাটার্ন**: কয়টা রাউন্ড চলল সেটা গোনে। `balance` যখন `20000.0`-এ পৌঁছায়, শর্ত মিথ্যা হয় আর লুপ থেমে যায়।

---

```java
int guess;           // declared OUTSIDE the loop: the condition needs it
```

The condition `while (guess != secret)` is written **outside** the `{ }` of the loop body. A variable declared inside the body would not be visible there, so `guess` is declared before `do`. It gets its first value inside the body, and Java is happy because a `do-while` body always runs before the condition is checked.

> **বাংলায়:** শর্ত `while (guess != secret)` লেখা হয়েছে লুপের বডির `{ }`-এর **বাইরে**। বডির ভেতরে ডিক্লেয়ার করা ভেরিয়েবল সেখান থেকে দেখা যায় না, তাই `guess` ডিক্লেয়ার করা হয়েছে `do`-এর আগে। প্রথম মানটা সে পায় বডির ভেতরে, আর জাভা এতে আপত্তি করে না, কারণ `do-while`-এ শর্ত দেখার আগে বডি সবসময় একবার চলে।

---

```java
guess = (low + high) / 2;        // real game: guess = input.nextInt();
```

The demo player guesses the **middle** of the range that's still possible. Both sides are `int`, so `/` is integer division: `(1 + 49) / 2` is `25`, not `25.0`. In a real game, this line would read the guess from the keyboard instead.

> **বাংলায়:** ডেমো প্লেয়ার সবসময় যে সীমার মধ্যে উত্তর থাকতে পারে, তার **মাঝের** সংখ্যাটা অনুমান করে। দুই পাশই `int`, তাই `/` এখানে পূর্ণসংখ্যার ভাগ: `(1 + 49) / 2` হয় `25`, `25.0` নয়। আসল গেমে এই লাইনে কিবোর্ড থেকে ইনপুট নেওয়া হতো।

---

```java
high = guess - 1;            // the secret must be smaller
...
low = guess + 1;             // the secret must be bigger
```

This is the loop's **progress**. Each hint shrinks the range, so the player gets closer every round and the loop is guaranteed to end. Without these updates, the demo player would guess `50` forever: an infinite loop.

> **বাংলায়:** এটাই এই লুপের **অগ্রগতি (progress)**। প্রতিটি হিন্টে সম্ভাব্য সীমা ছোট হয়, ফলে প্রতি রাউন্ডে প্লেয়ার উত্তরের কাছাকাছি যায় আর লুপ নিশ্চিতভাবে শেষ হয়। এই আপডেটগুলো না থাকলে ডেমো প্লেয়ার চিরকাল `50`-ই অনুমান করত, অর্থাৎ infinite loop হয়ে যেত।

---

```java
} while (guess != secret);
```

The condition is checked **after** each round: "keep going while the guess is wrong". Don't forget the **semicolon** at the end; `do-while` is the only loop that needs one.

> **বাংলায়:** প্রতিটি রাউন্ডের **পরে** শর্ত দেখা হয়: "অনুমান যতক্ষণ ভুল, ততক্ষণ চালিয়ে যাও।" শেষে **সেমিকোলন** দিতে ভুলো না; তিন ধরনের লুপের মধ্যে শুধু `do-while`-এরই এটা লাগে।

---

```java
for (int month = 1; month <= 12; month++) {
```

We use the name `month` again. That's allowed: the first `month` (from STEP 1) stopped existing when its loop ended, so this is a brand-new variable.

> **বাংলায়:** এখানে আবার `month` নামটা ব্যবহার করা হয়েছে, আর এটা বৈধ। STEP 1-এর `month` তার লুপ শেষ হওয়ার সাথে সাথেই হারিয়ে গেছে, তাই এটা একদম নতুন একটি ভেরিয়েবল।

---

```java
if (month == 4) {
    System.out.println("Month " + month + " : skipped (Eid expenses)");
    continue;
}
```

In month 4, `continue` jumps straight to the update (`month++`) and the next round. The deposit lines below it are **skipped for this month only**; the loop itself keeps going.

> **বাংলায়:** ৪ নম্বর মাসে `continue` সরাসরি আপডেট (`month++`) আর পরের রাউন্ডে চলে যায়। নিচের টাকা জমার লাইনগুলো **শুধু এই মাসের জন্য** বাদ পড়ে; লুপ নিজে চলতেই থাকে।

---

```java
if (savings >= 10000) {
    System.out.println("Target reached. Stopping early.");
    break;
}
```

When the savings reach the target, `break` ends the loop **immediately**. The header says "up to 12 months", but months 6 to 12 never run.

> **বাংলায়:** সঞ্চয় লক্ষ্যে পৌঁছালে `break` সাথে সাথে লুপ শেষ করে দেয়। হেডারে "১২ মাস পর্যন্ত" লেখা থাকলেও ৬ থেকে ১২ নম্বর মাস আর কখনো চলে না।

---

## 6. Expected output

```
=== STEP 1: for (6 monthly deposits) ===
Month 1 : balance = 2000.0
Month 2 : balance = 4000.0
Month 3 : balance = 6000.0
Month 4 : balance = 8000.0
Month 5 : balance = 10000.0
Month 6 : balance = 12000.0

=== STEP 2: while (save until the goal) ===
Goal         : 20000.0
Extra months : 4
Balance      : 20000.0

=== STEP 3: do-while (guessing game) ===
Attempt 1: 50 is too high
Attempt 2: 25 is too low
Attempt 3: 37 is correct!
Found it in 3 attempts.

=== STEP 4: break and continue ===
Month 1 : savings = 3000.0
Month 2 : savings = 6000.0
Month 3 : savings = 9000.0
Month 4 : skipped (Eid expenses)
Month 5 : savings = 12000.0
Target reached. Stopping early.
```

**Why 4 extra months?** STEP 2 starts where STEP 1 stopped: `balance` is already `12000.0`. It needs 14000, 16000, 18000, 20000: four rounds. At `20000.0` the condition `balance < goal` is `false` (20000 is not *less than* 20000), so the loop stops exactly at the goal.

**Why does the demo player guess 50, then 25, then 37?** The range starts as 1 to 100, so the middle is `(1 + 100) / 2 = 50` (integer division drops the `.5`). 50 is too high, so the range becomes 1 to 49, middle `25`. 25 is too low, so the range becomes 26 to 49, middle `(26 + 49) / 2 = 37`. Correct!

**Why does STEP 4 stop at month 5?** Month 4 adds nothing (`continue`), so after month 5 the savings are `12000.0`, which is `>= 10000`, and `break` ends the loop. Months 6 to 12 never run.

> **বাংলায়:** **বাড়তি ৪ মাস কেন?** STEP 2 শুরু হয় যেখানে STEP 1 থেমেছিল: `balance` আগেই `12000.0`। লক্ষ্যে যেতে লাগে 14000, 16000, 18000, 20000, অর্থাৎ চার রাউন্ড। `20000.0`-এ এসে `balance < goal` মিথ্যা হয় (20000, 20000-এর চেয়ে *কম* নয়), তাই লুপ ঠিক লক্ষ্যে এসে থামে।
>
> **ডেমো প্লেয়ার কেন 50, তারপর 25, তারপর 37 বলল?** শুরুতে সীমা ১ থেকে ১০০, তাই মাঝখান `(1 + 100) / 2 = 50` (পূর্ণসংখ্যার ভাগে `.5` বাদ যায়)। 50 বেশি হয়ে গেল, তাই সীমা হলো ১ থেকে ৪৯, মাঝখান `25`। 25 কম হলো, তাই সীমা হলো ২৬ থেকে ৪৯, মাঝখান `37`। মিলে গেছে!
>
> **STEP 4 কেন ৫ নম্বর মাসে থামল?** ৪ নম্বর মাসে কিছু জমা হয়নি (`continue`), তাই ৫ নম্বর মাসের পরে সঞ্চয় হয় `12000.0`, যা `10000`-এর সমান বা বেশি, ফলে `break` লুপ শেষ করে দেয়। ৬ থেকে ১২ নম্বর মাস আর চলেই না।

---

## 7. Common mistakes and how to fix them

### Mistakes the compiler catches

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | A `;` right after the `for` header: `for (int i = 1; i <= 5; i++); { println(i); }` | `cannot find symbol … variable i` | Remove the `;`. It ended the loop, so the `{ }` block is no longer the body |
| 2 | Using the loop variable after the loop: `println("Last: " + i);` after the `}` | `cannot find symbol … variable i` | If you need it later, declare it before the loop |
| 3 | Declaring the do-while variable inside the body, then using it in `while (guess != 7)` | `cannot find symbol … variable guess` | Declare `int guess;` before `do` |
| 4 | Forgetting the `;` after do-while: `} while (n < 5)` | `';' expected` | `} while (n < 5);` |
| 5 | Commas instead of semicolons: `for (int i = 1, i <= 5, i++)` | `';' expected` and `illegal start of expression` | `for (int i = 1; i <= 5; i++)` |
| 6 | Update that calculates but doesn't store: `for (int i = 2; i <= 10; i + 2)` | `not a statement` | `i = i + 2` or `i += 2` |
| 7 | Counter with no starting value: `int count;` then `while (count < 5)` | `variable count might not have been initialized` | `int count = 0;` |
| 8 | `=` instead of `==` in the condition: `while (x = 5)` | `incompatible types: int cannot be converted to boolean` | `while (x == 5)` |
| 9 | Code right after `break` in the same block | `unreachable statement` | Remove it, or move it before `break` |
| 10 | `break` used outside any loop (for example inside a plain `if`) | `break outside switch or loop` | `break` only works inside a loop (or a `switch`) |

> **বাংলায়:** প্রথম টেবিলের ভুলগুলো কম্পাইলার নিজেই ধরে: `for (...)`-এর পরে ভুল করে `;` দেওয়া (তখন লুপ ওখানেই শেষ, `{ }` আর বডি থাকে না); লুপ শেষ হওয়ার পর লুপের ভেরিয়েবল ব্যবহার করা; `do-while`-এর শর্তে এমন ভেরিয়েবল ব্যবহার করা যেটা বডির ভেতরে ডিক্লেয়ার করা; `do-while`-এর শেষে `;` ভুলে যাওয়া; `for` হেডারে সেমিকোলনের বদলে কমা দেওয়া; `i + 2` লিখে মান জমা না রাখা; কাউন্টারের শুরুর মান না দেওয়া; `==`-এর বদলে `=` লেখা; `break`-এর পরে কোড লেখা; আর লুপের বাইরে `break` ব্যবহার করা।

### Mistakes the compiler does NOT catch

These compile fine, so they're more dangerous. You only notice them when you run the program and look carefully at the output.

| # | Mistake | What happens | Fix |
|---|---|---|---|
| 11 | `for (int i = 1; i < 10; i++)` when you wanted 1 to 10 | Prints 1 to 9 (off-by-one) | `i <= 10` |
| 12 | Forgetting the update in a `while` loop | Runs forever (infinite loop) | Add `n--;` / `count++;`. Press **Ctrl + C** to stop the program |
| 13 | Counting down with `i++`: `for (int i = 10; i >= 1; i++)` | Runs (practically) forever | Use `i--` when counting down |
| 14 | `while (n > 0);` with a `;` after the condition | Freezes with no output: the `;` is an empty body | Remove the `;` |
| 15 | `;` after `for (...)` when the variable was declared earlier: `int k; for (k = 1; k <= 5; k++); { println(k); }` | No error; prints only `k = 6`, once | Remove the `;` |
| 16 | `println` instead of `print` inside a pattern's inner loop | Every star lands on its own line | `print` inside, `println` after the inner loop |
| 17 | Resetting a total inside the loop: `sum = 0;` as the first line of the body | The total starts over every round | Set `sum = 0;` once, **before** the loop |

> **বাংলায়:** দ্বিতীয় টেবিলের ভুলগুলো আরও বিপজ্জনক, কারণ কোড ঠিকঠাক কম্পাইল হয়, শুধু আউটপুট ভুল আসে বা প্রোগ্রাম আটকে যায়: একবার কম বা বেশি চলা (off-by-one), আপডেট ভুলে যাওয়া বা উল্টো দিকে আপডেট করা (infinite loop), `while (...)`-এর পরে `;`, প্যাটার্নে `print`-এর জায়গায় `println`, আর লুপের ভেতরে টোটাল আবার শূন্য করে ফেলা। প্রোগ্রাম আটকে গেলে **Ctrl + C** চাপো। আউটপুট সবসময় মনোযোগ দিয়ে মিলিয়ে দেখো: প্রথম আর শেষ মান ঠিক আছে কি না।

---

## 8. Comparing similar ideas

### `for` vs `while` vs `do-while`

| | `for` | `while` | `do-while` |
|---|---|---|---|
| Best when | You know the count | You repeat until a condition changes | The body must run at least once |
| Condition checked | Before each round | Before each round | **After** each round |
| Minimum number of runs | 0 | 0 | **1** |
| Ends with `;`? | No | No | **Yes**: `} while (...);` |
| Typical use | Times table, 1 to n, going through an array | Savings goal, reading until the user types 0 | Menus, games, checking input |

> **বাংলায়:** কতবার চলবে জানা থাকলে `for`; কোনো শর্ত না বদলানো পর্যন্ত চালাতে হলে `while`; আর বডি অন্তত একবার চালাতেই হলে `do-while`। `for` আর `while` রাউন্ডের আগে শর্ত দেখে, তাই একবারও না চলতে পারে; `do-while` রাউন্ডের পরে শর্ত দেখে, তাই অন্তত একবার চলবেই। শুধু `do-while`-এর শেষে `;` লাগে।

### `break` vs `continue`

| | `break` | `continue` |
|---|---|---|
| What it does | Leaves the loop completely | Skips the rest of **this** round |
| Does the loop keep going? | No | Yes, with the next round |
| Real example | Stop when the guess is correct | Skip an invalid (negative) price |

> **বাংলায়:** `break` পুরো লুপ থেকে বেরিয়ে যায়, লুপ আর চলে না। `continue` শুধু এই রাউন্ডের বাকিটা বাদ দেয়, তারপর লুপ পরের রাউন্ড থেকে চলতে থাকে।

### `print` vs `println`

| Method | After printing… | Use it for |
|---|---|---|
| `System.out.print(x)` | Stays on the same line | Stars or numbers **in a row** |
| `System.out.println(x)` | Moves to a new line | Ending a row, one item per line |

> **বাংলায়:** `print` প্রিন্ট করার পর একই লাইনে থাকে, তাই এক সারিতে স্টার বা সংখ্যা সাজাতে এটা লাগে। `println` প্রিন্ট করার পর নতুন লাইনে চলে যায়, তাই সারি শেষ করতে এটা ব্যবহার করো।

### Counter vs accumulator

| Pattern | Code inside the loop | Answers | Example |
|---|---|---|---|
| Counter | `count++;` | "How many times?" | Attempts, days, items in a cart |
| Accumulator | `total = total + x;` | "How much in total?" | Balance, sum of prices, total marks |

Both are declared and given a starting value (usually `0`) **before** the loop.

> **বাংলায়:** **কাউন্টার** গোনে "কতবার হলো" (চেষ্টার সংখ্যা, দিন, কার্টের আইটেম)। **Accumulator** হিসাব রাখে "মোট কত হলো" (ব্যালেন্স, দামের যোগফল, মোট নম্বর)। দুটোই লুপের **আগে** ডিক্লেয়ার করে শুরুর মান (সাধারণত `0`) দিতে হয়।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/01-Java-Fundamentals/05-Loops"

java Main.java        # compile and run the main example
java Practice.java    # compile and run the practice examples
```

The two-step way works too: `javac Main.java` then `java Main`. If a program gets stuck in an infinite loop, press **Ctrl + C**.

**In VS Code:** open the file and click the small **Run** link just above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। তারপর `java Main.java` আর `java Practice.java` দিয়ে রান করো। দুই ধাপেও করা যায়: আগে `javac Main.java`, তারপর `java Main`। কোনো প্রোগ্রাম infinite loop-এ আটকে গেলে **Ctrl + C** চাপো। VS Code-এ `main` মেথডের ওপরে **Run** লেখাটিতে ক্লিক করলেও চলবে।

---

## 10. Looking ahead: loops everywhere

- **06-Arrays:** loops and arrays are best friends. `for (int i = 0; i < marks.length; i++)` visits every mark in an array. That's why `i = 0` and `i < n` matter so much. You'll also meet a new loop, the **for-each** loop.
- **07-Methods:** the prime-checking loop from `Practice.java` moves into its own method, `isPrime(int n)`, so you can reuse it anywhere with one line.
- **OOP:** you'll loop over many **objects**, for example printing every `Student` in a class of 40, or a `do-while` menu for your `VirtualPet` (1 = feed, 2 = play, 3 = sleep, 0 = exit) that calls the pet's methods each round. Games, ATMs and chat apps all run on a loop like this.

> **বাংলায়:** **06-Arrays:** লুপ আর অ্যারে একসাথে চলে। `for (int i = 0; i < marks.length; i++)` দিয়ে অ্যারের প্রতিটি নম্বরে যাওয়া যায়; এজন্যই `i = 0` আর `i < n` এত গুরুত্বপূর্ণ। সেখানে নতুন একটি লুপও দেখবে: **for-each**। **07-Methods:** `Practice.java`-র মৌলিক সংখ্যা যাচাইয়ের লুপটা আলাদা একটি মেথডে (`isPrime(int n)`) চলে যাবে, তখন এক লাইনেই যেকোনো জায়গায় ব্যবহার করতে পারবে। **OOP:** অনেকগুলো **অবজেক্টের** ওপর লুপ চালাবে, যেমন ৪০ জন `Student`-এর তথ্য প্রিন্ট করা, অথবা তোমার `VirtualPet`-এর জন্য একটি `do-while` মেনু (1 = খাওয়াও, 2 = খেলো, 3 = ঘুমাও, 0 = বের হও), যা প্রতি রাউন্ডে pet-এর মেথড কল করবে। গেম, ATM, চ্যাট অ্যাপ সবই এমন একটি লুপের ওপর চলে।

---

## 11. Quick revision notes

- A loop repeats a block **while** a condition is `true`. Every loop needs a start, a condition, a body and an update.
- `for` = you know the count. `while` = you don't; it may run **0** times. `do-while` = runs **at least once** and ends with `;`.
- `for` order: start (once) → condition → body → update → condition → …
- A variable declared in the `for` header or inside the body **disappears** when the loop ends.
- `break` leaves the loop; `continue` skips to the next round. In nested loops they affect only the **inner** loop.
- Nested loops: outer = rows, inner = columns. The inner loop runs completely for every outer round (3 rows × 4 columns = 12 runs).
- In patterns: `print` inside the inner loop, `println` after it.
- Off-by-one: start at `1` → use `<= n`; start at `0` → use `< n`. Check the first and last round.
- Infinite loop = the condition never becomes `false` (usually a missing update). Stop it with **Ctrl + C**.
- **Exam tip:** for "how many times does this loop run?" or "what is the output?", draw a small trace table (round, variable values, condition, output).
- **Exam tip:** for pattern questions, first write row number → spaces → stars in a table, then turn it into a formula.

> **বাংলায়:** লুপ একটি শর্ত সত্য থাকা পর্যন্ত কোড ব্লক বারবার চালায়; প্রতিটি লুপে শুরু, শর্ত, বডি আর আপডেট লাগে। জানা সংখ্যক বার হলে `for`, অজানা হলে `while` (শূন্যবারও চলতে পারে), অন্তত একবার চালাতে হলে `do-while` (শেষে `;`)। লুপের ভেতরে ডিক্লেয়ার করা ভেরিয়েবল লুপ শেষে হারিয়ে যায়। `break` লুপ থেকে বের করে, `continue` পরের রাউন্ডে নিয়ে যায়। নেস্টেড লুপে বাইরেরটা সারি, ভেতরেরটা কলাম। `1` থেকে শুরু করলে `<= n`, `0` থেকে শুরু করলে `< n`। **পরীক্ষার টিপস:** আউটপুট বা "কতবার চলবে" জাতীয় প্রশ্নে একটা ছোট trace টেবিল আঁকো; প্যাটার্নের প্রশ্নে আগে সারি অনুযায়ী স্পেস আর স্টারের টেবিল বানিয়ে সূত্র বের করো।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Tell me when you're done, and I'll review your code. Open **`Solutions.md`** only after you've tried.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব। **`Solutions.md`** খুলবে শুধু নিজে চেষ্টা করার পরে।
