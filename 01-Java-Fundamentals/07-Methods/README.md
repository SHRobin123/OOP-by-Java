# 07 · Methods

**Roadmap:** 01-Java-Fundamentals → … → 06-Arrays → **07-Methods** → 02-OOP-Basics / 01-Class → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: student report cards |
| `Practice.java` | Five more examples: isPrime and isLeapYear, overloaded totals, pass-by-value, post summary, factorial |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need methods?

Imagine your program checks whether a number is prime in three different places. Without methods you copy the same loop three times. Then you find a bug in it. Now you must fix it in three places, and if you miss one, the program gives different answers in different places.

As programs grow, `main` also becomes a wall of hundreds of lines where it's hard to see what does what.

A **method** solves both problems. You write a piece of code **once**, give it a **name**, and **call** it whenever you need it. This principle has a name every programmer knows: **DRY, "Don't Repeat Yourself"**. Methods also split a big problem into small, named steps (`calculateTotal`, `printReport`) that are easy to read, test and fix.

> **বাংলায়:** ধরো তোমার প্রোগ্রামের তিনটি জায়গায় দেখতে হয় একটি সংখ্যা মৌলিক কি না। মেথড ছাড়া একই লুপ তিনবার কপি করতে হবে। পরে সেই লুপে একটা বাগ পেলে তিন জায়গাতেই ঠিক করতে হবে, আর একটা ভুলে গেলে প্রোগ্রাম একেক জায়গায় একেক উত্তর দেবে। প্রোগ্রাম বড় হলে `main` হয়ে যায় শত শত লাইনের একটা দেয়াল, কোন অংশ কী করে বোঝাই কঠিন। **মেথড** দুটো সমস্যারই সমাধান: কোডের একটি অংশ **একবার** লেখো, তাকে একটি **নাম** দাও, আর যখন দরকার তখন **কল** করো। এই নীতির নাম প্রত্যেক প্রোগ্রামার জানে: **DRY, "Don't Repeat Yourself"** (নিজেকে পুনরাবৃত্তি কোরো না)। মেথড একটি বড় সমস্যাকে ছোট ছোট নাম দেওয়া ধাপে ভাগ করে (`calculateTotal`, `printReport`), যেগুলো পড়া, পরীক্ষা করা আর ঠিক করা সহজ।

---

## 2. A real-world example: the photocopy shop

Think of the photocopy shop near your campus.

| At the shop | In Java |
|---|---|
| The service has a name: "photocopy" | The method's **name**: `calculateCost` |
| You hand over the pages and say how many copies | The **inputs** (parameters): `pages`, `copies` |
| The shopkeeper does the same steps every time | The method's **body** |
| You get back the bill | The **return value**: the total cost |
| You don't need to know how the machine works | You call the method without re-reading its code |

You can use the same shop a hundred times, with different pages each time. Nobody builds a new photocopy machine for every customer.

```java
public static double calculateCost(int pages, int copies) {
    return pages * copies * 2.0;      // 2 taka per page
}

double bill = calculateCost(10, 3);   // 60.0
```

> **বাংলায়:** তোমার ক্যাম্পাসের পাশের ফটোকপির দোকানের কথা ভাবো। সার্ভিসটার একটা নাম আছে ("ফটোকপি"), এটাই মেথডের **নাম**। তুমি পাতাগুলো দিয়ে বলো কয় কপি লাগবে, এগুলো হলো **ইনপুট** (parameters)। দোকানদার প্রতিবার একই ধাপগুলো করেন, এটা মেথডের **বডি**। শেষে তুমি বিল হাতে পাও, এটা **return value**। মেশিন কীভাবে কাজ করে তোমার জানার দরকার নেই; তেমনি মেথড কল করার সময় তার ভেতরের কোড আবার পড়তে হয় না। একই দোকানে তুমি একশোবার যেতে পারো, প্রতিবার ভিন্ন পাতা নিয়ে; প্রত্যেক কাস্টমারের জন্য কেউ নতুন মেশিন বানায় না।

---

## 3. What is a method?

A method is a **named block of code that does one job**. It runs only when it is **called**. It can take **inputs** (parameters) and can give back **one result** (a return value).

You've been using methods since your first program:

| Method you already used | Inputs | Gives back |
|---|---|---|
| `System.out.println("Hi")` | the text | nothing (it just prints) |
| `Math.random()` | nothing | a random `double` |
| `input.nextInt()` | nothing | the `int` the user typed |
| `Arrays.sort(marks)` | an array | nothing (it sorts the array) |

And `main` itself is a method: the one the JVM calls first. In this topic you'll **write your own**.

> **বাংলায়:** মেথড হলো **একটি কাজ করার জন্য নাম দেওয়া একটি কোড ব্লক**। এটা শুধু তখনই চলে, যখন একে **কল** করা হয়। এটা **ইনপুট** (parameters) নিতে পারে, আর **একটি ফলাফল** (return value) ফেরত দিতে পারে। প্রথম প্রোগ্রাম থেকেই তুমি মেথড ব্যবহার করছ: `System.out.println` (লেখা নেয়, কিছু ফেরত দেয় না), `Math.random()` (কিছু নেয় না, একটি র‍্যান্ডম সংখ্যা দেয়), `input.nextInt()`, `Arrays.sort()`। আর `main` নিজেও একটি মেথড, যেটা JVM সবার আগে কল করে। এই টপিকে তুমি **নিজের মেথড লিখবে**।

---

## 4. How methods work

### 4.1 Defining and calling a static method

```java
public class Main {

    public static void main(String[] args) {
        printWelcome();             // call: run the method's code now
        printWelcome();             // call it again: reuse!
    }

    public static void printWelcome() {     // definition
        System.out.println("Welcome to CSE Store!");
    }
}
```

The first line of a method (its **header**) has these parts:

| Part | In the example | Meaning |
|---|---|---|
| Access modifier | `public` | Who may use it (you'll study this in Encapsulation) |
| `static` | `static` | It belongs to the class, so `main` can call it directly, without creating an object |
| Return type | `void` | What it gives back (`void` = nothing) |
| Name | `printWelcome` | camelCase, usually a verb: `calculateTotal`, `printReport`, `isPrime` |
| Parameter list | `()` | The inputs; empty here |
| Body | `{ … }` | The code that runs on every call |

**Where does it go?** Inside the class, but **outside** `main` and every other method. The order doesn't matter: `main` can call a method written below it.

**What happens on a call?** Java jumps into the method, runs its body from top to bottom, then **comes back** to the line right after the call.

> **বাংলায়:** মেথডের প্রথম লাইনকে বলে **header**। এর অংশগুলো: `public` (কে ব্যবহার করতে পারবে, এটা Encapsulation-এ শিখবে); `static` (মেথডটি ক্লাসের, তাই অবজেক্ট না বানিয়েই `main` থেকে সরাসরি কল করা যায়); **return type** (কী ফেরত দেবে, `void` মানে কিছুই না); **নাম** (camelCase-এ, সাধারণত একটি ক্রিয়া: `calculateTotal`, `isPrime`); বন্ধনীর ভেতরে **parameter list** (ইনপুট); আর `{ }`-এর ভেতরে **বডি**। মেথড লিখতে হয় ক্লাসের ভেতরে, কিন্তু `main` বা অন্য কোনো মেথডের **বাইরে**। ক্রম কোনো ব্যাপার না: নিচে লেখা মেথডও `main` কল করতে পারে। কল করলে জাভা মেথডের ভেতরে লাফ দেয়, বডিটা ওপর থেকে নিচে চালায়, তারপর কল করার ঠিক পরের লাইনে **ফিরে আসে**।

### 4.2 Parameters vs arguments

```java
public static void greet(String name, int semester) {    // parameters: name, semester
    System.out.println("Hi " + name + ", you are in semester " + semester);
}

greet("Nusrat", 2);        // arguments: "Nusrat" and 2
```

- **Parameters** are the variables in the method's **definition** (`name`, `semester`). They are empty slots waiting for values.
- **Arguments** are the actual values you pass in the **call** (`"Nusrat"`, `2`).

When the method is called, each parameter gets the value of the matching argument: `name = "Nusrat"`, `semester = 2`. The arguments must match the parameters in **number, order and type**. Memory trick: **P**arameter = **P**laceholder, **A**rgument = **A**ctual value.

> **বাংলায়:** **Parameter** হলো মেথডের **সংজ্ঞায়** লেখা ভেরিয়েবল (`name`, `semester`), মান আসার অপেক্ষায় থাকা খালি জায়গা। **Argument** হলো **কল করার সময়** যে আসল মানগুলো পাঠানো হয় (`"Nusrat"`, `2`)। মেথড কল হলে প্রতিটি parameter তার মিলে যাওয়া argument-এর মান পায়। Argument-গুলোর **সংখ্যা, ক্রম আর টাইপ** parameter-এর সাথে মিলতে হবে। মনে রাখার কৌশল: **P**arameter = **P**laceholder (জায়গা ধরে রাখে), **A**rgument = **A**ctual value (আসল মান)।

### 4.3 `void` vs a return type

```java
public static void printTotal(int a, int b) {   // does a job, gives nothing back
    System.out.println(a + b);
}

public static int add(int a, int b) {           // gives back an int
    return a + b;
}
```

A method with a return type hands a value back to the caller, and the caller can use it like any other value:

```java
int sum = add(2, 3);                    // store it: sum is 5
System.out.println(add(2, 3) * 10);     // use it in a calculation: 50
if (add(2, 3) > 4) { ... }              // use it in a condition
```

A `void` method gives nothing back, so `int x = printTotal(2, 3);` is a compile error.

> **বাংলায়:** `void` মেথড একটি কাজ করে (যেমন প্রিন্ট করা), কিন্তু কিছু ফেরত দেয় না। যে মেথডের return type আছে (`int`, `double`, `String`, `boolean` …), সেটা কলারের হাতে একটি মান ফিরিয়ে দেয়, আর কলার সেটা অন্য যেকোনো মানের মতো ব্যবহার করতে পারে: ভেরিয়েবলে রাখা, হিসাবে ব্যবহার করা, বা শর্তে বসানো। `void` মেথড কিছু ফেরত দেয় না, তাই `int x = printTotal(2, 3);` লিখলে কম্পাইল error হবে।

### 4.4 The `return` statement

```java
public static String gradeFromMarks(int marks) {
    if (marks >= 80) {
        return "A+";          // leaves the method right here
    }
    if (marks >= 40) {
        return "Pass";
    }
    return "F";               // reached only if both ifs were false
}
```

`return` does two things: it **sends a value back** and it **ends the method immediately**. Nothing after it in that path runs. The compiler checks three rules:

1. The returned value must match the return type (`return "A+";` in a `String` method).
2. **Every possible path** must end with a `return`. If some path could reach the closing `}` without one, you get `missing return statement`.
3. A `void` method can't return a value, but it can use a bare `return;` to stop early:

```java
public static void withdraw(double amount) {
    if (amount <= 0) {
        System.out.println("Invalid amount");
        return;               // leave the method early
    }
    System.out.println("Withdrawing " + amount);
}
```

> **বাংলায়:** `return` দুটি কাজ করে: একটি মান **ফেরত পাঠায়**, আর মেথডটি **সাথে সাথে শেষ করে দেয়**; ওই পথে এর পরের কিছুই আর চলে না। কম্পাইলার তিনটি নিয়ম যাচাই করে: (১) ফেরত দেওয়া মানের টাইপ return type-এর সাথে মিলতে হবে; (২) **প্রতিটি সম্ভাব্য পথ** একটি `return` দিয়ে শেষ হতে হবে, নইলে `missing return statement` error আসে; (৩) `void` মেথড কোনো মান ফেরত দিতে পারে না, তবে আগেভাগে থামতে শুধু `return;` লিখতে পারে, যেমন ভুল পরিমাণ দিলে withdraw মেথড সেখানেই থেমে যায়।

### 4.5 Pass-by-value: the method gets a copy

```java
public static void addBonus(int marks) {
    marks = marks + 5;        // changes the COPY only
}

int myMarks = 70;
addBonus(myMarks);
System.out.println(myMarks);  // still 70!
```

Java is **pass-by-value**: when you call a method, each parameter gets a **copy** of the argument's value. The parameter `marks` and the variable `myMarks` are two separate boxes. Changing one doesn't touch the other, just like `int b = a;` in 01-Variables.

To change the caller's variable, **return** the new value and let the caller store it:

```java
public static int addBonus(int marks) {
    return marks + 5;
}

myMarks = addBonus(myMarks);  // now 75
```

**Arrays are the twist.** The value copied for an array variable is the **reference** (06-Arrays, section 4.10). The parameter and the caller's variable become two names for the **same** array, so the method **can** change its elements:

```java
public static void addBonusToAll(int[] marks) {
    for (int i = 0; i < marks.length; i++) {
        marks[i] = marks[i] + 5;    // changes the ONE shared array
    }
}
// classMarks {70, 55, 81} becomes {75, 60, 86}
```

> **বাংলায়:** জাভা **pass-by-value**: মেথড কল করলে প্রতিটি parameter পায় argument-এর মানের একটি **কপি**। Parameter `marks` আর কলারের ভেরিয়েবল `myMarks` দুটো আলাদা বাক্স; একটা বদলালে অন্যটা বদলায় না, ঠিক 01-Variables-এর `int b = a;`-এর মতো। কলারের ভেরিয়েবল বদলাতে চাইলে মেথড থেকে নতুন মান **return** করো, আর কলার সেটা নিজের ভেরিয়েবলে রেখে দিক: `myMarks = addBonus(myMarks);`।
>
> অ্যারের ক্ষেত্রে একটা মোড় আছে। অ্যারে ভেরিয়েবলের যে মানটা কপি হয়, সেটা হলো **reference** (06-Arrays, ৪.১০)। ফলে parameter আর কলারের ভেরিয়েবল **একই** অ্যারের দুটি নাম হয়ে যায়, তাই মেথড অ্যারের element বদলাতে **পারে**। মনে রাখো: জাভা সবসময় কপিই পাঠায়; অ্যারের বেলায় কপিটা হলো ঠিকানার।

### 4.6 Local scope

A variable declared inside a method (parameters included) is **local**: it exists only inside that method, and only while the method is running.

```java
public static void main(String[] args) {
    int total = 500;
    printTotal();
}

public static void printTotal() {
    System.out.println("Total: " + total);   // error: cannot find symbol
}
```

`printTotal` can't see `main`'s `total`. If a method needs a value, **pass it in as a parameter**. The good side of this rule: two methods can each have a variable called `total` and they'll never interfere with each other. In `Main.java`, both `main` and `printReport` have their own `total`.

> **বাংলায়:** মেথডের ভেতরে ডিক্লেয়ার করা ভেরিয়েবল (parameter-সহ) হলো **local**: এটা শুধু সেই মেথডের ভেতরে থাকে, আর শুধু মেথডটি চলার সময়টুকুই বেঁচে থাকে। তাই `printTotal`, `main`-এর `total` দেখতে পায় না, `cannot find symbol` error আসে। কোনো মেথডের কোনো মান দরকার হলে সেটা **parameter হিসেবে পাঠাও**। এই নিয়মের ভালো দিকও আছে: দুটি মেথডে একই নামের (`total`) ভেরিয়েবল থাকতে পারে, আর তারা কখনো একে অপরকে বিরক্ত করবে না। `Main.java`-তে `main` আর `printReport` দুজনেরই নিজস্ব `total` আছে।

### 4.7 Methods calling methods

A method can call other methods. This is how big programs are built: small methods combine into bigger ones.

```java
public static void printReport(String name, int mark1, int mark2, int mark3) {
    int total = calculateTotal(mark1, mark2, mark3);
    double average = calculateAverage(total, 3);
    String grade = gradeFromMarks(average);
    ...
}
```

```
main
 └── printReport("Rahim", 78, 85, 92)
      ├── calculateTotal(78, 85, 92)  → returns 255
      ├── calculateAverage(255, 3)    → returns 85.0
      └── gradeFromMarks(85.0)        → returns "A+"
```

Each call finishes and returns to whoever called it. Java keeps track of "who called whom" in an area of memory called the **call stack**.

> **বাংলায়:** একটি মেথড অন্য মেথডকে কল করতে পারে, আর বড় প্রোগ্রাম এভাবেই তৈরি হয়: ছোট ছোট মেথড মিলে বড় মেথড। `printReport` নিজে কোনো হিসাব করে না; সে `calculateTotal`, `calculateAverage` আর `gradeFromMarks`-কে কাজ ভাগ করে দেয়। প্রতিটি কল শেষ হয়ে যে কল করেছিল তার কাছে ফিরে যায়। "কে কাকে কল করেছে" এই হিসাব জাভা মেমরির যে অংশে রাখে, তাকে বলে **call stack**।

### 4.8 Method overloading (introduction)

**Overloading** means several methods with the **same name** but **different parameter lists** (a different number of parameters, different types, or a different order). Java looks at the arguments in the call and picks the matching version:

```java
public static double calculateTotal(double price, int quantity) {
    return price * quantity;
}

public static double calculateTotal(double price, int quantity, double discountPercent) {
    double subtotal = calculateTotal(price, quantity);     // reuse the first version
    return subtotal - subtotal * discountPercent / 100;
}

calculateTotal(100.0, 3);         // 2 arguments -> first version: 300.0
calculateTotal(100.0, 3, 10.0);   // 3 arguments -> second version: 270.0
```

You've used overloading all along: `System.out.println` has separate versions for `int`, `double`, `String`, `boolean` and more. The **return type alone** is not enough to overload: two methods with the same name and the same parameters are a compile error, even if they return different types.

> **বাংলায়:** **Overloading** মানে একই **নামের** একাধিক মেথড, কিন্তু প্রত্যেকটির **parameter list আলাদা** (parameter-এর সংখ্যা, টাইপ বা ক্রম ভিন্ন)। কল করার সময় কোন argument দেওয়া হলো দেখে জাভা মিলে যাওয়া সংস্করণটি বেছে নেয়। তুমি না জেনেই এটা ব্যবহার করে আসছ: `System.out.println`-এর `int`, `double`, `String`-এর জন্য আলাদা আলাদা সংস্করণ আছে। শুধু return type আলাদা হলে overloading হয় না: একই নাম আর একই parameter দিয়ে দুটি মেথড লিখলে কম্পাইল error হবে, return type ভিন্ন হলেও।

### 4.9 Recursion (a first look)

A **recursive** method is a method that **calls itself**, each time with a **smaller** version of the problem. The classic example is factorial: `4! = 4 × 3 × 2 × 1`, and notice that `4! = 4 × 3!`.

```java
public static long factorial(int n) {
    if (n <= 1) {                    // base case: stop here
        return 1;
    }
    return n * factorial(n - 1);     // recursive case: a smaller problem
}
```

```
factorial(4)
= 4 * factorial(3)
= 4 * 3 * factorial(2)
= 4 * 3 * 2 * factorial(1)      <- base case: returns 1
= 4 * 3 * 2 * 1
= 24
```

Every recursive method needs a **base case**: a condition where it stops calling itself. Without one, it calls itself until Java runs out of call-stack memory and crashes with `java.lang.StackOverflowError`. (`long` is used because factorials grow very fast.)

For factorial, a simple loop works just as well (see `Practice.java`). Recursion shines for problems that naturally contain smaller copies of themselves, like folders inside folders, or comments with replies that have their own replies.

> **বাংলায়:** **Recursive** মেথড হলো এমন মেথড, যা **নিজেকেই কল করে**, প্রতিবার সমস্যার একটি **ছোট** সংস্করণ নিয়ে। ক্লাসিক উদাহরণ factorial: `4! = 4 × 3 × 2 × 1`, আর খেয়াল করো `4! = 4 × 3!`। প্রতিটি recursive মেথডে একটি **base case** লাগে, অর্থাৎ এমন একটি শর্ত যেখানে সে নিজেকে কল করা থামায় (এখানে `n <= 1` হলে `1` ফেরত দেয়)। base case না থাকলে মেথড অনন্তকাল নিজেকে কল করতে থাকে, শেষে call stack-এর মেমরি ফুরিয়ে `StackOverflowError` দিয়ে ক্র্যাশ করে। factorial-এর জন্য সাধারণ লুপও সমান কাজ করে (`Practice.java` দেখো)। Recursion সবচেয়ে কাজে লাগে সেইসব সমস্যায়, যার ভেতরে নিজেরই ছোট ছোট কপি থাকে, যেমন ফোল্ডারের ভেতরে ফোল্ডার, বা কমেন্টের রিপ্লাই, তার আবার রিপ্লাই।

---

## 5. The code: `Main.java`, line by line

Open `Main.java` next to this file. Here is what each important line does.

---

```java
printLine();
```

A **call** to a `void` method with no arguments. The empty `()` are required: they tell Java "run this method now". Java jumps to `printLine`, prints the dashes, and comes back to the next line.

> **বাংলায়:** এটা একটি `void` মেথডের **কল**, কোনো argument ছাড়া। খালি `()` দিতেই হবে; এটাই জাভাকে বলে "এই মেথডটা এখন চালাও"। জাভা `printLine`-এ লাফ দেয়, ড্যাশগুলো প্রিন্ট করে, তারপর পরের লাইনে ফিরে আসে।

---

```java
int total = calculateTotal(78, 85, 92);        // arguments: 78, 85, 92
```

Calls a method that **returns** a value. The arguments `78, 85, 92` are copied into the parameters `mark1, mark2, mark3`. The method returns `255`, and that value is stored in `total`. Read it as: *"`total` = whatever `calculateTotal` gives back."*

> **বাংলায়:** এখানে এমন একটি মেথড কল করা হয়েছে, যা একটি মান **ফেরত দেয়**। Argument `78, 85, 92` কপি হয়ে যায় parameter `mark1, mark2, mark3`-এ। মেথডটি `255` ফেরত দেয়, আর সেই মান রাখা হয় `total`-এ। পড়বে এভাবে: "`calculateTotal` যা ফেরত দেয়, `total` হলো সেটাই।"

---

```java
public static int calculateTotal(int mark1, int mark2, int mark3) {
    int sum = mark1 + mark2 + mark3;
    return sum;
}
```

The **definition**. `int` before the name promises "I will give back an `int`", and `return sum;` keeps that promise. `sum` is a **local variable**: it's created when the method starts and disappears when it returns.

> **বাংলায়:** এটা মেথডের **সংজ্ঞা**। নামের আগের `int` প্রতিশ্রুতি দেয়, "আমি একটি `int` ফেরত দেব", আর `return sum;` সেই প্রতিশ্রুতি রাখে। `sum` একটি **local ভেরিয়েবল**: মেথড শুরু হলে তৈরি হয়, আর return করলেই হারিয়ে যায়।

---

```java
public static double calculateAverage(int total, int subjectCount) {
    return (double) total / subjectCount;
}
```

A method body can be just one `return`. The expression is calculated first, then its value is returned. `(double)` avoids integer division, so `255 / 3` gives `85.0`. This method's parameter is also called `total`, but it is **not** `main`'s `total`: it's a separate local copy.

> **বাংলায়:** মেথডের বডি শুধু একটি `return` লাইনও হতে পারে; আগে এক্সপ্রেশনটা হিসাব হয়, তারপর মানটা ফেরত যায়। `(double)` পূর্ণসংখ্যার ভাগ এড়ায়, তাই `255 / 3` হয় `85.0`। এই মেথডের parameter-এর নামও `total`, কিন্তু এটা `main`-এর `total` **নয়**; এটা আলাদা একটি local কপি।

---

```java
public static String gradeFromMarks(double marks) {
    if (marks >= 80) {
        return "A+";
    } else if (marks >= 70) {
    ...
    } else {
        return "F";
    }
}
```

Several `return` statements, one per grade. Only **one** of them runs per call, and it ends the method immediately. The final `else` makes sure **every** path returns something, so the compiler is satisfied.

> **বাংলায়:** এখানে প্রতিটি গ্রেডের জন্য একটি করে `return`। প্রতিটি কলে এদের মধ্যে **একটিই** চলে, আর সাথে সাথে মেথড শেষ হয়ে যায়। শেষের `else` নিশ্চিত করে যে **প্রতিটি** পথ কিছু না কিছু ফেরত দেয়, তাই কম্পাইলার সন্তুষ্ট থাকে।

---

```java
public static boolean isPassed(double average) {
    return average >= 40;
}
```

A **boolean method** answers a yes/no question. `average >= 40` is already `true` or `false`, so we return it directly. There's no need for `if (average >= 40) return true; else return false;`. Names like `isPassed`, `isPrime`, `isLeapYear` read like questions.

> **বাংলায়:** **boolean মেথড** একটি হ্যাঁ/না প্রশ্নের উত্তর দেয়। `average >= 40` নিজেই `true` বা `false`, তাই সরাসরি সেটাই ফেরত দেওয়া হয়েছে; `if (...) return true; else return false;` লেখার দরকার নেই। `isPassed`, `isPrime`, `isLeapYear`-এর মতো নাম প্রশ্নের মতো শোনায়, পড়তেও সহজ।

---

```java
public static void printReport(String name, int mark1, int mark2, int mark3) {
    int total = calculateTotal(mark1, mark2, mark3);
    double average = calculateAverage(total, 3);
    String grade = gradeFromMarks(average);
```

A method that **calls other methods**. It passes its own parameters along as arguments. Thanks to this one method, `main` prints three full report cards with three short lines, and every calculation is written only once.

> **বাংলায়:** এটা এমন একটি মেথড, যা **অন্য মেথডগুলোকে কল করে**, নিজের parameter-গুলোই argument হিসেবে পাঠিয়ে দেয়। এই একটি মেথডের কারণে `main` মাত্র তিনটি ছোট লাইনে তিনটি পুরো রিপোর্ট কার্ড প্রিন্ট করে, আর প্রতিটি হিসাব লেখা হয়েছে মাত্র একবার।

---

```java
if (isPassed(average)) {
```

A method call used **directly as a condition**. `isPassed(average)` runs first, returns `true` or `false`, and the `if` uses that.

> **বাংলায়:** মেথড কল **সরাসরি শর্ত হিসেবে** ব্যবহার করা হয়েছে। আগে `isPassed(average)` চলে, `true` বা `false` ফেরত দেয়, তারপর `if` সেই মান ব্যবহার করে।

---

```java
tryToAddGrace(nusratMark);
System.out.println("After tryToAddGrace : " + nusratMark);   // still 38
```

**Pass-by-value in action.** `tryToAddGrace` receives a **copy** of `38` in its parameter `mark`. It changes its copy to `40` (and prints it), but `nusratMark` in `main` is untouched.

> **বাংলায়:** এখানে **pass-by-value** হাতেকলমে দেখা যাচ্ছে। `tryToAddGrace` তার parameter `mark`-এ `38`-এর একটি **কপি** পায়। সে নিজের কপিটা `40` বানায় (আর প্রিন্টও করে), কিন্তু `main`-এর `nusratMark` যেমন ছিল তেমনই থাকে।

---

```java
nusratMark = addGrace(nusratMark);
```

The correct way: the method **returns** the new value, and `main` stores it in its own variable. Now `nusratMark` is `40`.

> **বাংলায়:** এটাই সঠিক উপায়: মেথড নতুন মানটা **return** করে, আর `main` সেটা নিজের ভেরিয়েবলে রেখে দেয়। এখন `nusratMark` হলো `40`।

---

## 6. Expected output

```
--------------------------------
     STUDENT REPORT CARDS
--------------------------------
Quick check -> total: 255, average: 85.0, grade: A+
--------------------------------
Name    : Rahim
Marks   : 78, 85, 92
Total   : 255
Average : 85.0
Grade   : A+
Result  : PASSED
--------------------------------
Name    : Karim
Marks   : 72, 68, 76
Total   : 216
Average : 72.0
Grade   : A
Result  : PASSED
--------------------------------
Name    : Nusrat
Marks   : 35, 42, 31
Total   : 108
Average : 36.0
Grade   : F
Result  : FAILED
--------------------------------
Inside tryToAddGrace: 40
After tryToAddGrace : 38
After addGrace      : 40
```

**Why does "Inside tryToAddGrace" say 40 but the next line says 38?** Inside the method, the parameter `mark` (a copy) really did become `40`. But that copy disappeared when the method ended. `nusratMark` in `main` was never changed. Only when we **stored the returned value** (`nusratMark = addGrace(nusratMark);`) did it become `40`.

**Why is there a dashed line after every report?** `printReport` calls `printLine()` at its end. Writing it once inside the method means every report gets one automatically.

> **বাংলায়:** **"Inside tryToAddGrace"-এ 40, অথচ পরের লাইনে 38 কেন?** মেথডের ভেতরে parameter `mark` (একটি কপি) সত্যিই `40` হয়েছিল। কিন্তু মেথড শেষ হতেই সেই কপি হারিয়ে গেছে; `main`-এর `nusratMark` কখনো বদলায়নি। যখন আমরা **ফেরত আসা মানটা রেখে দিলাম** (`nusratMark = addGrace(nusratMark);`), শুধু তখনই এটা `40` হলো।
>
> **প্রতিটি রিপোর্টের পরে ড্যাশের লাইন কেন?** `printReport` শেষে `printLine()` কল করে। মেথডের ভেতরে একবার লিখে দেওয়ায় প্রতিটি রিপোর্ট নিজে থেকেই একটি লাইন পায়।

---

## 7. Common mistakes and how to fix them

### Mistakes the compiler catches

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | No return type: `public static calculateTotal(int price, int quantity)` | `invalid method declaration; return type required` | Add one: `public static int calculateTotal(…)` (or `void`) |
| 2 | A non-void method with no `return` (or a path without one) | `missing return statement` | Make **every** path end with `return value;` (often a final `else`) |
| 3 | Returning a value from a `void` method: `return "Hello, " + name;` | `incompatible types: unexpected return value` | Change `void` to the right type, or print instead of returning |
| 4 | Storing the result of a `void` method: `String s = printGreeting("Nusrat");` | `incompatible types: void cannot be converted to String` | A `void` method gives nothing back; just call it on its own line |
| 5 | Printing a `void` method: `System.out.println(printLine());` | `'void' type not allowed here` | `printLine();` |
| 6 | Wrong number of arguments: `calculateTotal(450)` for two parameters | `method calculateTotal in class Test cannot be applied to given types;` … `required: int,int` `found: int` `reason: actual and formal argument lists differ in length` | Pass exactly as many arguments as there are parameters |
| 7 | Wrong argument type: `calculateTotal("450", 3)` | `incompatible types: String cannot be converted to int` | Pass the right type: `calculateTotal(450, 3)` |
| 8 | Storing a `double` result in an `int`: `int x = average(10, 20);` | `incompatible types: possible lossy conversion from double to int` | `double x = average(10, 20);` |
| 9 | Writing a method **inside** `main` | `illegal start of expression` | Move it outside `main`, but still inside the class |
| 10 | Forgetting `static`, then calling it from `main` | `non-static method printLine() cannot be referenced from a static context` | Add `static` (for now; OOP explains why) |
| 11 | Using another method's variable: `total` from `main` inside `printTotal()` | `cannot find symbol … symbol: variable total` | Pass it as a parameter: `printTotal(total)` |
| 12 | Parameters without types: `public static int add(a, b)` | `<identifier> expected` | Every parameter needs a type: `add(int a, int b)` |
| 13 | A `;` after the header: `public static void printLine(); {` | `missing method body, or declare abstract` | Remove the `;` |
| 14 | Calling without brackets: `printLine;` | `not a statement` | `printLine();` |
| 15 | Two methods that differ only in return type: `int total(int a, int b)` and `double total(int a, int b)` | `method total(int,int) is already defined in class Test` | Overloads need different **parameter lists** |
| 16 | Code after `return` | `unreachable statement` | Move it before the `return` |

> **বাংলায়:** প্রথম টেবিলের ভুলগুলো কম্পাইলার ধরে: return type না লেখা; কোনো পথে `return` না থাকা; `void` মেথড থেকে মান ফেরত দেওয়া, বা `void` মেথডের ফলাফল ভেরিয়েবলে রাখা বা প্রিন্ট করা; argument-এর সংখ্যা বা টাইপ ভুল দেওয়া; `main`-এর **ভেতরে** মেথড লেখা; `static` ভুলে যাওয়া; অন্য মেথডের ভেরিয়েবল ব্যবহার করা; parameter-এর টাইপ না লেখা; header-এর পরে `;` দেওয়া; বন্ধনী ছাড়া কল করা; শুধু return type আলাদা করে overload করার চেষ্টা; আর `return`-এর পরে কোড লেখা।

### Mistakes Java only shows while running, or never

| # | Mistake | What happens | Fix |
|---|---|---|---|
| 17 | Recursion with no base case | Crash: `Exception in thread "main" java.lang.StackOverflowError` | Add a base case: `if (n <= 1) return 1;` |
| 18 | Calling a returning method but ignoring the result: `addGrace(mark);` | No error, but nothing changes | Store it: `mark = addGrace(mark);` |
| 19 | Changing a parameter and expecting the caller's variable to change | No error; the caller's variable stays the same (pass-by-value) | Return the new value |
| 20 | **Printing** inside a method when the caller needs the **value** | The caller can't use the result in calculations | `return` the value; let the caller decide whether to print it |

> **বাংলায়:** দ্বিতীয় টেবিলের ভুলগুলো কম্পাইলার ধরে না: base case ছাড়া recursion রান করার সময় `StackOverflowError` দিয়ে ক্র্যাশ করে; আর বাকিগুলো কোনো মেসেজই দেয় না: ফেরত আসা মান কোথাও না রাখা, parameter বদলে ভাবা যে কলারের ভেরিয়েবলও বদলেছে, আর মান ফেরত না দিয়ে মেথডের ভেতরেই প্রিন্ট করে ফেলা। সবচেয়ে কমন ভুলটি হলো `main`-এর ভেতরে মেথড লেখা; মনে রাখো, মেথড থাকে ক্লাসের ভেতরে, কিন্তু অন্য মেথডের বাইরে।

---

## 8. Comparing similar ideas

### Parameter vs argument

| | Parameter | Argument |
|---|---|---|
| Where | In the method **definition** | In the method **call** |
| What it is | A variable waiting for a value | The actual value sent in |
| Example | `int mark1` in `calculateTotal(int mark1, …)` | `78` in `calculateTotal(78, 85, 92)` |

> **বাংলায়:** Parameter থাকে মেথডের **সংজ্ঞায়**, মান আসার অপেক্ষায় থাকা একটি ভেরিয়েবল। Argument থাকে মেথডের **কলে**, আসল যে মানটা পাঠানো হয়।

### `void` vs a return type

| | `void` method | Method with a return type |
|---|---|---|
| Gives back | Nothing | Exactly one value of that type |
| Must contain `return value;` | No (may use `return;` to stop early) | Yes, on every path |
| Can be stored or used in an expression | No | Yes: `int t = calculateTotal(…);` |
| Typical job | Print, show a menu, change an array | Calculate, check, convert |
| Examples | `printLine()`, `printReport(…)` | `calculateTotal(…)`, `isPrime(n)`, `gradeFromMarks(m)` |

> **বাংলায়:** `void` মেথড কিছু ফেরত দেয় না; প্রিন্ট করা বা মেনু দেখানোর মতো কাজে ব্যবহার হয়। Return type-ওয়ালা মেথড ঠিক একটি মান ফেরত দেয়, প্রতিটি পথে `return` লাগে, আর ফলাফলটা ভেরিয়েবলে রাখা বা হিসাবে ব্যবহার করা যায়; হিসাব করা, যাচাই করা বা রূপান্তরের কাজে এটা ব্যবহার হয়।

### `return` vs `System.out.println`

This is the most common confusion with methods.

| | `return total;` | `System.out.println(total);` |
|---|---|---|
| Who receives the value? | The **caller** (the code) | The **screen** (the human) |
| Can the program use it afterwards? | Yes: store it, add to it, compare it | No: once printed, the code can't get it back |
| Ends the method? | Yes | No |

**Rule of thumb:** calculation methods should **return** values; let `main` (or a `print…` method) decide what to show.

> **বাংলায়:** মেথড নিয়ে সবচেয়ে কমন বিভ্রান্তি এটাই। `return` মানটা পাঠায় **কলারের** কাছে, অর্থাৎ কোডের কাছে, তাই প্রোগ্রাম পরে সেটা রাখতে, যোগ করতে বা তুলনা করতে পারে; আর `return` মেথডও শেষ করে দেয়। `println` মানটা দেখায় **স্ক্রিনে**, মানুষের জন্য; একবার প্রিন্ট হয়ে গেলে কোড আর সেটা ফেরত পায় না। সাধারণ নিয়ম: হিসাবের মেথড মান **return** করবে, আর কী দেখানো হবে সেটা ঠিক করবে `main` (বা কোনো `print…` মেথড)।

### Overloading vs different names

| | Overloading | Different names |
|---|---|---|
| Example | `calculateTotal(price, qty)` and `calculateTotal(price, qty, discount)` | `calculateTotal(price, qty)` and `calculateDiscountedTotal(price, qty, discount)` |
| Good when | The methods do the **same kind of job** with different inputs | The jobs are actually different |
| Java decides by | The number, types and order of the arguments | The name you call |

> **বাংলায়:** একই ধরনের কাজ ভিন্ন ভিন্ন ইনপুট দিয়ে করলে overloading সুন্দর (একই নাম, আলাদা parameter list); জাভা argument দেখে ঠিক সংস্করণটি বেছে নেয়। কাজগুলো আসলেই আলাদা হলে আলাদা নাম দেওয়াই ভালো।

### Recursion vs a loop

| | Recursion | Loop |
|---|---|---|
| How it repeats | The method calls itself | `for` / `while` repeats a block |
| How it stops | A **base case** | The loop **condition** becomes `false` |
| If you forget to stop it | `StackOverflowError` (crash) | Infinite loop (hangs) |
| Best for | Problems made of smaller copies of themselves (folders in folders) | Simple counting and repeating |

> **বাংলায়:** Recursion-এ মেথড নিজেকে কল করে আর **base case**-এ থামে; থামাতে ভুলে গেলে `StackOverflowError` দিয়ে ক্র্যাশ করে। লুপ একটি ব্লক বারবার চালায় আর **শর্ত** মিথ্যা হলে থামে; থামাতে ভুলে গেলে প্রোগ্রাম আটকে যায়। সাধারণ গোনা আর পুনরাবৃত্তির কাজে লুপ সহজ; নিজের ছোট কপি দিয়ে গঠিত সমস্যায় recursion সুন্দর।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/01-Java-Fundamentals/07-Methods"

java Main.java        # compile and run the main example
java Practice.java    # compile and run the practice examples
```

The two-step way works too: `javac Main.java` then `java Main`.

**In VS Code:** open the file and click the small **Run** link just above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। তারপর `java Main.java` আর `java Practice.java` দিয়ে রান করো। দুই ধাপেও করা যায়: আগে `javac Main.java`, তারপর `java Main`। VS Code-এ `main` মেথডের ওপরে **Run** লেখাটিতে ক্লিক করলেও চলবে।

---

## 10. Looking ahead: static methods vs instance methods

Every method in this topic is a **`static` method**. `static` means the method belongs to the **class itself**, not to any object. That's why `main` (also `static`) can call `calculateTotal(…)` directly, and why you call `Math.random()` or `Arrays.sort(…)` with the class name in front. Static methods are perfect for "tools" that only need their parameters: `isPrime(n)`, `isLeapYear(year)`, `calculateTotal(price, qty)`.

In **02-OOP-Basics** you'll meet **instance methods**: methods **without** `static` that belong to **objects**. You've already written some in class:

```java
Car myCar = new Car();
myCar.start();              // start() works on THIS car

VirtualPet pet = new VirtualPet();
pet.feed();                 // feed() lowers THIS pet's hunger

student.setCGPA(3.85);      // from your encapsulation lab
student.getCGPA();
```

An instance method is called **on an object** (`object.method()`) and can use that object's own attributes (like the pet's `hunger` or the student's private `cgpa`). Everything from this topic carries over unchanged: parameters, return types, `return`, pass-by-value, local scope and overloading. The only new idea is *whose* data the method works on.

Remember mistake #10, `non-static method … cannot be referenced from a static context`? Now you can see why: a non-static (instance) method needs an **object** to work on, and `main` doesn't have one until you create it with `new`.

> **বাংলায়:** এই টপিকের সব মেথডই **`static`**। `static` মানে মেথডটি **ক্লাসের নিজের**, কোনো অবজেক্টের নয়। এজন্যই `main` (এটাও `static`) সরাসরি `calculateTotal(…)` কল করতে পারে, আর `Math.random()` বা `Arrays.sort(…)` কল করতে সামনে ক্লাসের নাম লিখতে হয়। যে "টুল"-গুলোর শুধু parameter-ই লাগে (`isPrime(n)`, `isLeapYear(year)`), সেগুলোর জন্য static মেথড একদম ঠিক।
>
> **02-OOP-Basics**-এ তুমি দেখবে **instance মেথড**: `static` **ছাড়া** লেখা মেথড, যেগুলো **অবজেক্টের**। ক্লাসে তুমি এরকম কিছু লিখেও ফেলেছ: `myCar.start()`, `pet.feed()`, আর encapsulation ল্যাবের `getCGPA()`/`setCGPA()`। Instance মেথড কল করা হয় **একটি অবজেক্টের ওপর** (`object.method()`), আর সে ওই অবজেক্টের নিজস্ব attribute (যেমন pet-এর `hunger` বা student-এর private `cgpa`) ব্যবহার করতে পারে। এই টপিকে যা শিখলে (parameter, return type, `return`, pass-by-value, local scope, overloading) সবই সেখানে হুবহু কাজে লাগবে; নতুন বিষয় শুধু একটাই: মেথডটা *কার* ডেটা নিয়ে কাজ করছে। ভুল #10-এর কথা মনে আছে (`non-static method … cannot be referenced from a static context`)? এখন কারণটা বুঝতে পারছ: instance মেথডের কাজ করার জন্য একটি **অবজেক্ট** লাগে, আর `new` দিয়ে না বানানো পর্যন্ত `main`-এর কাছে কোনো অবজেক্ট নেই।

---

## 11. Quick revision notes

- A method = a **named block of code that does one job**. Write it once, call it many times (**DRY**).
- Header: `public static returnType name(parameters) { body }`. Methods go inside the class, **outside** other methods.
- Call it with its name and brackets: `printLine();`, `int t = calculateTotal(78, 85, 92);`
- **Parameters** are in the definition; **arguments** are in the call. They must match in number, order and type.
- `void` = gives nothing back. A return type = must `return` a value of that type on **every** path.
- `return` sends the value back **and** ends the method immediately.
- **Pass-by-value:** a method gets a **copy**. Changing a parameter doesn't change the caller's variable, so return the new value instead. (Arrays: the copy is a reference, so elements *can* be changed.)
- Local variables (and parameters) exist only inside their method. Need a value? Pass it in.
- **Overloading:** same name, different parameter lists. The return type alone doesn't count.
- **Recursion:** a method calling itself on a smaller problem; it must have a **base case**, or you get `StackOverflowError`.
- **Exam tip:** "What's the difference between `return` and `println`?" `return` gives the value to the code; `println` shows it to the user.
- **Exam tip:** in "predict the output" questions with methods, watch for pass-by-value: a `void` method that changes its parameter changes **nothing** outside.

> **বাংলায়:** মেথড হলো একটি কাজের জন্য নাম দেওয়া কোড ব্লক; একবার লিখে বারবার কল করো (DRY)। মেথড থাকে ক্লাসের ভেতরে, কিন্তু অন্য মেথডের বাইরে। Parameter থাকে সংজ্ঞায়, argument থাকে কলে; সংখ্যা, ক্রম আর টাইপ মিলতে হবে। `void` কিছু ফেরত দেয় না; return type থাকলে প্রতিটি পথে `return` লাগবে। `return` মান পাঠায় আর মেথড শেষ করে। Pass-by-value: মেথড কপি পায়, তাই নতুন মান return করো (অ্যারের বেলায় কপিটা reference)। Local ভেরিয়েবল শুধু নিজের মেথডে থাকে। Overloading মানে একই নাম, আলাদা parameter list। Recursion-এ base case না থাকলে `StackOverflowError`। **পরীক্ষার টিপস:** `return` মান দেয় কোডকে, `println` দেখায় মানুষকে; আর আউটপুট অনুমানের প্রশ্নে pass-by-value-এর ফাঁদ খেয়াল রাখো।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Tell me when you're done, and I'll review your code. Open **`Solutions.md`** only after you've tried.
4. After this topic, Java Fundamentals is complete. Next up: **02-OOP-Basics / 01-Class**, where your methods move inside your own classes.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব। **`Solutions.md`** খুলবে শুধু নিজে চেষ্টা করার পরে। এই টপিকের পরে Java Fundamentals শেষ। এরপর **02-OOP-Basics / 01-Class**, যেখানে তোমার মেথডগুলো তোমার নিজের ক্লাসের ভেতরে চলে যাবে।
