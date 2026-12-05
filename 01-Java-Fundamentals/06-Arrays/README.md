# 06 · Arrays

**Roadmap:** 01-Java-Fundamentals → … → 05-Loops → **06-Arrays** → 07-Methods → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: a class result sheet |
| `Practice.java` | Five more examples: default values, prices, copies, monthly sales, followers |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need arrays?

Suppose you need the marks of 40 students. With what you know so far, you'd write 40 variables:

```java
int mark1 = 78;
int mark2 = 92;
// ... 37 more lines ...
int mark40 = 71;
```

Now find the average. You'd have to type `mark1 + mark2 + … + mark40` by hand. A loop can't help, because `mark1`, `mark2`, … are completely separate names, and a loop can't "go to the next variable". If a 41st student joins, you edit the code in several places.

An **array** solves this: **one name** for **many values**, each at a numbered position. A loop can then walk through every position with a counter.

> **বাংলায়:** ধরো ৪০ জন ছাত্রের নম্বর রাখতে হবে। এখন পর্যন্ত যা শিখেছ, তাতে ৪০টি আলাদা ভেরিয়েবল লিখতে হবে: `mark1`, `mark2` … `mark40`। এবার গড় বের করতে গেলে হাতে হাতে `mark1 + mark2 + … + mark40` লিখতে হবে। লুপ দিয়েও কাজ হবে না, কারণ এগুলো সম্পূর্ণ আলাদা নাম, আর লুপ "পরের ভেরিয়েবলে" যেতে পারে না। নতুন একজন ছাত্র এলে কোডের অনেক জায়গায় বদলাতে হবে। **অ্যারে** এই সমস্যার সমাধান: **একটি নামের** অধীনে **অনেকগুলো মান**, প্রতিটি একটি নম্বর দেওয়া ঘরে। তখন একটি লুপ কাউন্টার দিয়ে প্রতিটি ঘরে একে একে যেতে পারে।

---

## 2. A real-world example: the teacher's mark sheet

A teacher doesn't keep 40 separate pieces of paper. She keeps **one mark sheet** with numbered rows:

| Row (index) | Student | Mark |
|---|---|---|
| 0 | Rahim | 78 |
| 1 | Karim | 92 |
| 2 | Nusrat | 65 |
| 3 | Tania | 88 |
| 4 | Sabbir | 71 |

- The sheet has **one name** ("CSE-1 marks"), like an array variable.
- Every row holds the **same kind** of data (a mark), like an array's single type.
- To find a mark you say "row 3", like an **index**.
- The sheet has a **fixed number of rows** once it's printed, like an array's fixed length.

Why does the numbering start at 0? Think of a building in Bangladesh: the floor you walk into is the **ground floor**, and the one above it is the **1st floor**. Java numbers array positions the same way: the first position is **0**.

> **বাংলায়:** একজন শিক্ষক ৪০টা আলাদা কাগজ রাখেন না; তিনি রাখেন **একটি মার্কশিট**, যেখানে প্রতিটি সারির নম্বর আছে। শিটটার **একটি নাম** আছে (যেমন অ্যারে ভেরিয়েবলের নাম), প্রতিটি সারিতে **একই ধরনের** তথ্য (নম্বর) থাকে (যেমন অ্যারের একটিই টাইপ), কোনো নম্বর খুঁজতে বলো "৩ নম্বর সারি" (এটাই **index**), আর প্রিন্ট করা শিটে সারির সংখ্যা **নির্দিষ্ট** (যেমন অ্যারের দৈর্ঘ্য নির্দিষ্ট)। গণনা ০ থেকে কেন? বাংলাদেশের বিল্ডিংয়ের কথা ভাবো: ঢুকেই যে তলা, সেটা **গ্রাউন্ড ফ্লোর**, তার ওপরেরটা **১ তলা**। জাভাও অ্যারের ঘরগুলো এভাবে গোনে: প্রথম ঘরের index **0**।

---

## 3. What is an array?

An array is a **fixed-size container** that holds **many values of the same type** under **one name**. Each value sits at a numbered position called an **index**, starting from **0**.

```java
int[] marks = {78, 92, 65, 88, 71};
```

```
marks  ──►  [ 78 | 92 | 65 | 88 | 71 ]
index:        0    1    2    3    4
```

| Term | Meaning | In the example |
|---|---|---|
| **Element** | One value in the array | `65` |
| **Index** | The position number of an element | `65` is at index `2` |
| **Length** | How many elements the array has | `5` |
| **Type** | What every element must be | `int` |

Valid indexes always go from `0` to `length - 1`. Here: 0 to 4.

> **বাংলায়:** অ্যারে হলো একটি **নির্দিষ্ট আকারের পাত্র**, যেখানে **একটি নামের** অধীনে **একই টাইপের অনেকগুলো মান** থাকে। প্রতিটি মান একটি নম্বর দেওয়া জায়গায় থাকে, যাকে বলে **index**, আর index শুরু হয় **0** থেকে। প্রতিটি মানকে বলে **element**, মোট কয়টি element আছে সেটা হলো **length**। ঠিক index সবসময় `0` থেকে `length - 1` পর্যন্ত; এখানে ০ থেকে ৪।

---

## 4. How arrays work

### 4.1 Declare and create

```java
int[] marks;              // 1. declare: "marks will refer to an int array"
marks = new int[5];       // 2. create: make 5 slots in memory

int[] marks = new int[5]; // both steps in one line (the usual way)
```

`int[]` means "array of `int`". The keyword `new` creates the actual array, and the number in `[ ]` is its **length**. Once created, the length **can never change**.

> **বাংলায়:** `int[]` মানে "`int`-এর অ্যারে"। প্রথম লাইনে শুধু ডিক্লেয়ার করা হয়েছে (এখনো কোনো অ্যারে নেই)। `new` কি-ওয়ার্ড আসল অ্যারেটা তৈরি করে, আর `[ ]`-এর ভেতরের সংখ্যাটা তার **দৈর্ঘ্য**। সাধারণত দুটো ধাপ এক লাইনেই লেখা হয়। একবার তৈরি হয়ে গেলে অ্যারের দৈর্ঘ্য **আর কখনো বদলানো যায় না**।

### 4.2 Create with values

When you already know the values, list them in `{ }`:

```java
int[] marks = {78, 92, 65, 88, 71};
String[] names = {"Rahim", "Karim", "Nusrat"};
double[] prices = {1500.0, 650.0, 2400.0};
```

Java counts the values and sets the length for you (5, 3 and 3 here). This short `{ }` form works **only in the declaration line**. To give an existing variable a new list of values later, write `marks = new int[]{1, 2, 3};`.

> **বাংলায়:** মানগুলো আগে থেকে জানা থাকলে `{ }`-এর ভেতরে লিখে দাও। জাভা নিজেই মানগুলো গুনে দৈর্ঘ্য ঠিক করে নেয়। মনে রাখো, এই ছোট `{ }` রূপটা **শুধু ডিক্লেয়ারেশনের লাইনেই** লেখা যায়। পরে কোনো ভেরিয়েবলে নতুন মানের তালিকা দিতে চাইলে লিখতে হবে `marks = new int[]{1, 2, 3};`।

### 4.3 Index and length

```java
marks[0]                   // first element: 78
marks[2] = 70;             // change the third element (65 -> 70)
marks.length               // 5   (no brackets: length is not a method)
marks[marks.length - 1]    // last element, whatever the length is
```

Square brackets with an index **read or change** one element. `marks.length` gives the number of elements. Writing `marks[marks.length - 1]` for the last element keeps working even if the array size changes later.

> **বাংলায়:** তৃতীয় বন্ধনীর (`[ ]`) ভেতরে index লিখে একটি element **পড়া বা বদলানো** যায়। `marks.length` বলে দেয় কয়টি element আছে; খেয়াল করো, এখানে `()` নেই, কারণ `length` কোনো মেথড নয়। শেষ element-এর জন্য `marks[marks.length - 1]` লেখার অভ্যাস করো; পরে অ্যারের আকার বদলালেও এটা ঠিকঠাক কাজ করবে।

### 4.4 Default values

When you create an array with `new` but don't give values, Java fills every slot with a **default value**:

| Array type | Default value | Example |
|---|---|---|
| `int[]` (and `long[]`, `short[]`, `byte[]`) | `0` | `new int[3]` → `[0, 0, 0]` |
| `double[]` (and `float[]`) | `0.0` | `new double[2]` → `[0.0, 0.0]` |
| `boolean[]` | `false` | `new boolean[2]` → `[false, false]` |
| `char[]` | `'\u0000'` (an invisible "empty" character) | |
| `String[]` (and any other object type) | `null` (no object yet) | `new String[2]` → `[null, null]` |

Note the difference from 01-Variables: a **local variable** has no default (using it before giving it a value is a compile error), but **array elements** always start with a default.

> **বাংলায়:** `new` দিয়ে অ্যারে বানালে কিন্তু মান না দিলে, জাভা প্রতিটি ঘরে একটি **ডিফল্ট মান** বসিয়ে দেয়: সংখ্যার জন্য `0` বা `0.0`, `boolean`-এর জন্য `false`, আর `String`-এর জন্য `null` (মানে "এখনো কোনো লেখা নেই")। 01-Variables-এর সাথে পার্থক্যটা খেয়াল করো: সাধারণ লোকাল ভেরিয়েবলের কোনো ডিফল্ট মান নেই (মান না দিয়ে ব্যবহার করলে কম্পাইল error), কিন্তু অ্যারের element সবসময় একটি ডিফল্ট মান নিয়ে শুরু হয়।

### 4.5 Traversal with a `for` loop

**Traversal** means visiting every element, one by one:

```java
for (int i = 0; i < marks.length; i++) {
    System.out.println("Student " + (i + 1) + ": " + marks[i]);
}
```

This is the loop pattern from 05-Loops: start at `0`, stop **before** `length` (`i < marks.length`, not `<=`). Use `marks.length`, not the number `5`, so the loop still works if the array size changes. We print `i + 1` because people count from 1, even though Java counts from 0.

> **বাংলায়:** **Traversal** মানে অ্যারের প্রতিটি element-এ একে একে যাওয়া। এটা 05-Loops-এর সেই প্যাটার্ন: `0` থেকে শুরু, আর `length`-এর **আগেই** থামা (`i < marks.length`, `<=` নয়)। সরাসরি `5` না লিখে `marks.length` লেখো, যাতে অ্যারের আকার বদলালেও লুপ ঠিক থাকে। মানুষ ১ থেকে গোনে, তাই প্রিন্ট করার সময় `i + 1` দেখানো হয়েছে, যদিও জাভা গোনে ০ থেকে।

### 4.6 The for-each loop

When you only need the **values** (not their positions), there's a shorter loop:

```java
for (int mark : marks) {          // read it as: "for each mark in marks"
    System.out.println(mark);
}
```

There's no index, no condition and no `i++`, so there's no way to go out of bounds. But there are two limits: you **don't know the position** of the current element, and you **can't change** the array through it:

```java
for (int mark : marks) {
    mark = mark + 5;    // changes only the copy in 'mark', NOT the array
}
// marks is unchanged
```

> **বাংলায়:** যখন শুধু **মানগুলো** দরকার (কোন ঘরে আছে সেটা না), তখন for-each লুপ ছোট আর সহজ। পড়বে এভাবে: "marks-এর প্রতিটি mark-এর জন্য"। এখানে index, শর্ত বা `i++` কিছুই নেই, তাই সীমার বাইরে যাওয়ার ভয়ও নেই। তবে দুটো সীমাবদ্ধতা আছে: বর্তমান element কোন index-এ আছে জানা যায় না, আর এর মাধ্যমে অ্যারে **বদলানো যায় না**। লুপের ভেতরে `mark = mark + 5` লিখলে শুধু `mark` নামের কপিটা বদলায়, আসল অ্যারে একই থাকে।

### 4.7 Sum, average, maximum and minimum

```java
int sum = 0;
for (int mark : marks) {
    sum = sum + mark;                           // accumulator pattern
}
double average = (double) sum / marks.length;   // 394 / 5 = 78.8

int max = marks[0];                             // start with the FIRST element
for (int i = 1; i < marks.length; i++) {
    if (marks[i] > max) {
        max = marks[i];                         // found a bigger one
    }
}
```

- `(double)` makes the division a decimal division. Without it, `394 / 5` is `78` (integer division drops the `.8`).
- Start `max` (and `min`) with the **first element**, not with `0`. If all values were negative (say, monthly losses of `-500`, `-200`, `-800`), starting at `0` would wrongly report `0` as the maximum.
- If you also need **who** has the maximum, remember the **index** of the maximum instead of the value (that's what `Main.java` does).

> **বাংলায়:** যোগফলের জন্য সেই accumulator প্যাটার্ন। গড় বের করার সময় `(double)` লিখতে হয়, নইলে পূর্ণসংখ্যার ভাগে `394 / 5` হয় `78`, দশমিকের অংশ হারিয়ে যায়। সর্বোচ্চ (বা সর্বনিম্ন) খোঁজার সময় শুরু করো **প্রথম element** দিয়ে, `0` দিয়ে নয়: সব মান ঋণাত্মক হলে (যেমন কয়েক মাসের লোকসান `-500`, `-200`, `-800`) `0` দিয়ে শুরু করলে ভুল করে `0`-কেই সর্বোচ্চ বলবে। সর্বোচ্চ নম্বর **কার**, সেটাও জানতে চাইলে মানের বদলে সর্বোচ্চ মানের **index** মনে রাখো; `Main.java`-তে ঠিক এটাই করা হয়েছে।

### 4.8 Linear search

To find a value, check the elements **one by one** from the start:

```java
int[] ids = {1004, 1017, 1023, 1031};
int target = 1023;
int foundAt = -1;                  // -1 means "not found"; no real index is negative

for (int i = 0; i < ids.length; i++) {
    if (ids[i] == target) {
        foundAt = i;               // remember WHERE we found it
        break;                     // no need to keep looking
    }
}
// foundAt is 2
```

After the loop, `foundAt == -1` means the value isn't in the array. This is called **linear search** because it walks in a straight line through the array. For text, compare with `.equals()`: `if (names[i].equals("Tania"))`.

> **বাংলায়:** কোনো মান খুঁজতে শুরু থেকে **একে একে** প্রতিটি element মিলিয়ে দেখো। শুরুতে `foundAt = -1` রাখা হয়, কারণ কোনো আসল index ঋণাত্মক হয় না, তাই `-1` মানে "পাওয়া যায়নি"। পাওয়া গেলে index মনে রেখে `break` দিয়ে খোঁজা বন্ধ করো। লুপ শেষে `foundAt` যদি তখনো `-1` থাকে, তাহলে মানটা অ্যারেতে নেই। একে **linear search** বলে, কারণ এটা অ্যারের মধ্য দিয়ে সরলরেখায় এগোয়। লেখা (`String`) তুলনা করতে `==` নয়, `.equals()` ব্যবহার করো।

### 4.9 `ArrayIndexOutOfBoundsException`

If you use an index outside `0` to `length - 1`, the code still **compiles**, but the program **crashes** when it reaches that line:

```java
int[] marks = {78, 92, 65, 88, 71};
System.out.println(marks[5]);      // there is no index 5!
```

```
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
	at Test.main(Test.java:5)
```

Read it piece by piece: the **exception name** (what went wrong), `Index 5` (the index you used), `length 5` (the array's real size), and `Test.java:5` (the file and **line number** to look at). The usual cause is `i <= marks.length` instead of `i < marks.length` in a loop.

> **বাংলায়:** `0` থেকে `length - 1`-এর বাইরের কোনো index ব্যবহার করলে কোড ঠিকই **কম্পাইল** হয়, কিন্তু প্রোগ্রাম ওই লাইনে পৌঁছালে **ক্র্যাশ** করে। মেসেজটা টুকরো টুকরো করে পড়ো: exception-এর নাম (কী ভুল হয়েছে), `Index 5` (তুমি কোন index ব্যবহার করেছ), `length 5` (অ্যারের আসল আকার), আর `Test.java:5` (কোন ফাইলের কোন **লাইনে** দেখতে হবে)। সবচেয়ে কমন কারণ: লুপে `i < marks.length`-এর বদলে `i <= marks.length` লেখা।

### 4.10 Array variables are references

In 01-Variables you learned that `int b = a;` copies the **value**. Arrays behave differently. An array variable doesn't hold the elements; it holds a **reference**: the address of the array in memory.

```java
int[] a = {10, 20, 30};
int[] b = a;              // copies the REFERENCE: two names, ONE array
b[0] = 99;                // a[0] is now 99 too!
```

```
a ──┐
    ├──►  [ 99 | 20 | 30 ]
b ──┘
```

To get a **real, separate copy**, create a new array:

```java
int[] c = Arrays.copyOf(a, a.length);   // a brand-new array with the same values
c[1] = 55;                              // a is NOT affected
```

```
a  ──►  [ 99 | 20 | 30 ]
c  ──►  [ 99 | 55 | 30 ]
```

For the same reason, `a == c` asks "are these the **same array**?", not "do they hold the same values?". Two different arrays with equal contents give `false`. To compare contents, use `Arrays.equals(a, c)`.

> **বাংলায়:** 01-Variables-এ শিখেছ, `int b = a;` লিখলে **মানের** কপি হয়। অ্যারের ক্ষেত্রে ব্যাপারটা আলাদা। অ্যারে ভেরিয়েবল element-গুলো নিজে ধরে রাখে না; সে রাখে একটি **reference**, অর্থাৎ মেমরিতে অ্যারেটা কোথায় আছে তার ঠিকানা। তাই `int[] b = a;` লিখলে ঠিকানাটা কপি হয়: নাম দুটি, কিন্তু অ্যারে **একটিই**। `b[0]` বদলালে `a[0]`-ও বদলে যায়, কারণ দুটো একই অ্যারেকে দেখাচ্ছে। সত্যিকারের আলাদা কপি চাইলে `Arrays.copyOf` দিয়ে নতুন অ্যারে বানাও। একই কারণে `a == c` জিজ্ঞেস করে "এরা কি **একই অ্যারে**?", "এদের মান কি একই?" নয়। মান তুলনা করতে `Arrays.equals(a, c)` ব্যবহার করো।

### 4.11 The `Arrays` helper class

Java comes with a ready-made class full of array tools. Add this line at the very top of your file, above the class:

```java
import java.util.Arrays;
```

| Method | What it does | Returns |
|---|---|---|
| `Arrays.toString(arr)` | Turns the array into readable text like `[1, 2, 3]` | a `String` |
| `Arrays.sort(arr)` | Sorts the array **itself**, smallest first | nothing (`void`) |
| `Arrays.copyOf(arr, newLength)` | Makes a new array; cuts it short or pads it with default values | a new array |

```java
int[] prices = {450, 120, 990, 300};
System.out.println(Arrays.toString(prices));   // [450, 120, 990, 300]

Arrays.sort(prices);                           // sorts prices itself
System.out.println(Arrays.toString(prices));   // [120, 300, 450, 990]

int[] firstTwo = Arrays.copyOf(prices, 2);     // [120, 300]
int[] bigger = Arrays.copyOf(prices, 6);       // [120, 300, 450, 990, 0, 0]
```

Because `Arrays.sort` changes the original, sort a **copy** when the original order still matters.

> **বাংলায়:** জাভায় অ্যারের জন্য একটি তৈরি করা ক্লাস আছে: `Arrays`। ব্যবহার করতে ফাইলের একদম ওপরে, ক্লাসের আগে `import java.util.Arrays;` লিখতে হয়। `Arrays.toString` অ্যারেকে পড়ার মতো লেখায় পরিণত করে (`[1, 2, 3]`)। `Arrays.sort` অ্যারেটা **নিজেই** ছোট থেকে বড় ক্রমে সাজিয়ে ফেলে, কিছু রিটার্ন করে না। `Arrays.copyOf` নতুন একটি অ্যারে বানায়; নতুন দৈর্ঘ্য ছোট হলে কেটে ফেলে, বড় হলে বাকি ঘরে ডিফল্ট মান বসায়। যেহেতু `sort` আসল অ্যারেটাই বদলে দেয়, তাই মূল ক্রম দরকার থাকলে আগে একটি **কপি** বানিয়ে সেটা sort করো।

### 4.12 2D arrays: a table

A **2D array** is an array of arrays: a table with **rows** and **columns**. You need **two indexes**: `[row][column]`.

```java
int[][] table = {
    {78, 85, 90},     // row 0: Rahim   (Math, Physics, Java)
    {92, 88, 79}      // row 1: Karim
};

table[1][2]           // row 1, column 2 -> 79 (Karim's Java mark)
table.length          // number of rows: 2
table[0].length       // number of columns in row 0: 3

int[][] seats = new int[3][4];   // 3 rows x 4 columns, all 0
```

```
              col 0   col 1   col 2
row 0  ──►  [  78  |  85   |  90  ]
row 1  ──►  [  92  |  88   |  79  ]
```

To visit every cell, use **nested loops** (05-Loops): the outer loop goes through the rows, the inner loop through the columns of that row.

```java
for (int row = 0; row < table.length; row++) {
    for (int col = 0; col < table[row].length; col++) {
        System.out.print(table[row][col] + " ");
    }
    System.out.println();
}
```

> **বাংলায়:** **2D অ্যারে** হলো অ্যারের অ্যারে: **সারি (row)** আর **কলাম** নিয়ে একটি টেবিল। এখানে **দুটি index** লাগে: `[row][column]`। `table[1][2]` মানে ১ নম্বর সারির ২ নম্বর কলাম (Karim-এর Java নম্বর, 79)। `table.length` বলে কয়টা সারি, আর `table[0].length` বলে ০ নম্বর সারিতে কয়টা কলাম। প্রতিটি ঘরে যেতে **নেস্টেড লুপ** লাগে: বাইরের লুপ সারিগুলোর ওপর, ভেতরের লুপ সেই সারির কলামগুলোর ওপর। 05-Loops-এ নামতার ছক যেভাবে প্রিন্ট করেছিলে, এটা ঠিক সেরকম।

---

## 5. The code: `Main.java`, line by line

Open `Main.java` next to this file. Here is what each important line does.

---

```java
import java.util.Arrays;
```

Makes the `Arrays` helper class available. `import` lines go at the very **top** of the file, **before** `public class Main`.

> **বাংলায়:** এই লাইনটি `Arrays` হেল্পার ক্লাস ব্যবহারের সুযোগ করে দেয়। `import` লাইন সবসময় ফাইলের একদম **ওপরে**, `public class Main`-এর **আগে** লিখতে হয়।

---

```java
String[] names = {"Rahim", "Karim", "Nusrat", "Tania", "Sabbir"};
int[] marks = {78, 92, 65, 88, 71};
```

Two arrays that work as a pair: `names[i]` and `marks[i]` belong to the **same student**. These are called **parallel arrays**. They must stay in the same order, which is why we're careful later not to sort `marks` itself.

> **বাংলায়:** দুটি অ্যারে জোড়া হিসেবে কাজ করছে: `names[i]` আর `marks[i]` একই ছাত্রের তথ্য। এদের বলে **parallel arrays**। দুটির ক্রম সবসময় একই রাখতে হবে; এজন্যই পরে আমরা সরাসরি `marks` sort করিনি।

---

```java
System.out.println("Last student       : " + names[marks.length - 1]
        + " (" + marks[marks.length - 1] + ")");
```

The last index is always `length - 1` (here `4`). A long statement can be split over two lines; Java only cares about the `;` at the end.

> **বাংলায়:** শেষ index সবসময় `length - 1` (এখানে `4`)। লম্বা স্টেটমেন্ট দুই লাইনে ভাগ করে লেখা যায়; জাভা শুধু শেষের `;` দেখে বোঝে স্টেটমেন্ট কোথায় শেষ।

---

```java
marks[3] = marks[3] + 4;                 // 88 -> 92
```

An array element works exactly like a normal variable: read the old value, add 4, store it back in the **same slot**. Tania (index 3) now has 92.

> **বাংলায়:** অ্যারের একটি element ঠিক সাধারণ ভেরিয়েবলের মতোই কাজ করে: পুরোনো মান পড়ো, ৪ যোগ করো, তারপর **একই ঘরে** আবার রেখে দাও। Tania-র (index 3) নম্বর এখন 92।

---

```java
for (int i = 0; i < marks.length; i++) {
    System.out.println((i + 1) + ". " + names[i] + " : " + marks[i]);
}
```

An index loop, because we need `i` to read **both** arrays at the same position. `(i + 1)` turns Java's numbering (0, 1, 2 …) into people's numbering (1, 2, 3 …). The brackets make sure the addition happens **first**. Here it would also work without them, because the line starts with numbers, but `"No. " + i + 1` would print `No. 01` (the string trap from 01-Variables). Brackets make it safe either way.

> **বাংলায়:** এখানে index লুপ, কারণ একই অবস্থানে **দুটি** অ্যারে পড়তে `i` লাগবে। `(i + 1)` জাভার গণনাকে (০, ১, ২ …) মানুষের গণনায় (১, ২, ৩ …) রূপান্তর করে। ব্র্যাকেট নিশ্চিত করে যে যোগটা **আগে** হবে। এই লাইনটা সংখ্যা দিয়ে শুরু বলে ব্র্যাকেট ছাড়াও কাজ করত, কিন্তু `"No. " + i + 1` লিখলে প্রিন্ট হতো `No. 01` (01-Variables-এর সেই string ফাঁদ)। তাই ব্র্যাকেট দেওয়াই নিরাপদ অভ্যাস।

---

```java
for (int mark : marks) {
    sum = sum + mark;
}
double average = (double) sum / marks.length;
```

For the sum we only need the values, so a for-each loop is the cleanest choice. `(double) sum` turns the total into a decimal before dividing, so `398 / 5` gives `79.6` instead of `79`.

> **বাংলায়:** যোগফলের জন্য শুধু মানগুলো দরকার, তাই for-each লুপই সবচেয়ে পরিষ্কার। `(double) sum` ভাগ করার আগে মোট সংখ্যাকে দশমিক সংখ্যায় রূপান্তর করে, ফলে `398 / 5` হয় `79.6`, `79` নয়।

---

```java
int maxIndex = 0;
for (int i = 1; i < marks.length; i++) {
    if (marks[i] > marks[maxIndex]) {
        maxIndex = i;
    }
}
```

We remember the **index** of the highest mark, not just the mark, so we can print the student's name with `names[maxIndex]`. We start by assuming index `0` is the topper, so the loop starts comparing from index `1`.

> **বাংলায়:** এখানে শুধু সর্বোচ্চ নম্বর নয়, সেই নম্বরের **index** মনে রাখা হচ্ছে, যাতে `names[maxIndex]` দিয়ে ছাত্রের নামও প্রিন্ট করা যায়। শুরুতে ধরে নেওয়া হয় index `0`-ই টপার, তাই তুলনা শুরু হয় index `1` থেকে।

---

```java
int foundIndex = -1;
...
if (marks[i] == target) {
    foundIndex = i;
    break;
}
```

Linear search: `-1` means "not found yet". When we find `71`, we save the position and `break`, because there's no need to check the rest.

> **বাংলায়:** Linear search: `-1` মানে "এখনো পাওয়া যায়নি"। `71` পেয়ে গেলে অবস্থানটা মনে রেখে `break` করা হয়, কারণ বাকিগুলো দেখার আর দরকার নেই।

---

```java
int[] sortedMarks = Arrays.copyOf(marks, marks.length);
Arrays.sort(sortedMarks);
```

First make a **real copy**, then sort the copy. If we wrote `int[] sortedMarks = marks;` instead, both names would point to the **same** array, sorting would scramble `marks`, and `names[i]` would no longer match `marks[i]`.

> **বাংলায়:** আগে একটি **সত্যিকারের কপি** বানানো হয়েছে, তারপর কপিটা sort করা হয়েছে। যদি `int[] sortedMarks = marks;` লিখতাম, তাহলে দুটি নাম **একই** অ্যারেকে দেখাত; sort করলে `marks`-এর ক্রম এলোমেলো হয়ে যেত, আর `names[i]`-এর সাথে `marks[i]` আর মিলত না।

---

```java
int[][] table = {
    {78, 85, 90},     // row 0: Rahim
    {92, 88, 79},     // row 1: Karim
    {65, 70, 58}      // row 2: Nusrat
};
```

A 2D array written as a list of rows. Each inner `{ }` is one student's marks in Math, Physics and Java.

> **বাংলায়:** সারির তালিকা হিসেবে লেখা একটি 2D অ্যারে। ভেতরের প্রতিটি `{ }` হলো একজন ছাত্রের Math, Physics আর Java-র নম্বর।

---

```java
for (int row = 0; row < table.length; row++) {
    int rowTotal = 0;
    ...
    for (int col = 0; col < table[row].length; col++) {
        System.out.print(" " + table[row][col]);
        rowTotal = rowTotal + table[row][col];
    }
    System.out.println("  -> total " + rowTotal);
}
```

Nested loops: the outer loop picks a student (row), the inner loop goes through that student's subjects (columns). `rowTotal` is reset to `0` **inside the outer loop**, so each student gets a fresh total.

> **বাংলায়:** নেস্টেড লুপ: বাইরের লুপ একজন ছাত্র (সারি) বাছে, ভেতরের লুপ সেই ছাত্রের বিষয়গুলোর (কলাম) ওপর দিয়ে যায়। `rowTotal` **বাইরের লুপের ভেতরে** `0` করা হয়, তাই প্রত্যেক ছাত্রের যোগফল নতুন করে শুরু হয়।

---

```java
System.out.println("Karim's Java mark: " + table[1][2]);
```

Row 1 is Karim, column 2 is Java, so `table[1][2]` is `79`.

> **বাংলায়:** ১ নম্বর সারি হলো Karim, ২ নম্বর কলাম হলো Java, তাই `table[1][2]` হলো `79`।

---

## 6. Expected output

```
=== STEP 2: Index and length ===
Number of students : 5
First student      : Rahim (78)
Last student       : Sabbir (71)
Tania after re-check: 92

=== STEP 3: Result sheet ===
1. Rahim : 78
2. Karim : 92
3. Nusrat : 65
4. Tania : 92
5. Sabbir : 71

=== STEP 4 and 5: Statistics ===
Total   : 398
Average : 79.6
Highest : 92 (Karim)
Lowest  : 65 (Nusrat)

=== STEP 6: Linear search ===
71 was scored by Sabbir (index 4)

=== STEP 7: Arrays.toString, copyOf, sort ===
Original : [78, 92, 65, 92, 71]
Sorted   : [65, 71, 78, 92, 92]

=== STEP 8: 2D marks table ===
Subjects: [Math, Physics, Java]
Rahim : 78 85 90  -> total 253
Karim : 92 88 79  -> total 259
Nusrat : 65 70 58  -> total 193
Karim's Java mark: 79
```

**Why is Karim the "Highest" when Tania also has 92?** After the re-check, both have 92. The loop only replaces the topper when it finds a mark that is **strictly bigger** (`>`). Tania's 92 is not bigger than Karim's 92, so the first topper found (Karim) stays. With `>=`, the **last** one (Tania) would win instead.

**Why is the original array still in the old order?** We sorted `sortedMarks`, a separate copy. `marks` was never touched, so `names[i]` and `marks[i]` still match.

**Why does the total become 398?** The original marks add up to 394, plus Tania's 4 re-check marks. `398 / 5 = 79.6`.

(In `Practice.java` you'll also see `51566.666666666664`. A `double` prints all the digits it has; you'll learn how to round it for display later.)

> **বাংলায়:** **Tania-রও 92, তাহলে "Highest"-এ Karim কেন?** রি-চেকের পর দুজনেরই 92। লুপ টপার বদলায় শুধু তখনই, যখন **কঠোরভাবে বড়** (`>`) নম্বর পায়। Tania-র 92, Karim-এর 92-এর চেয়ে বড় নয়, তাই প্রথম পাওয়া টপার (Karim) থেকে যায়। `>=` লিখলে **শেষেরজন** (Tania) জিতত।
>
> **মূল অ্যারে আগের ক্রমেই আছে কেন?** আমরা sort করেছি `sortedMarks`, যেটা আলাদা একটি কপি। `marks`-এ হাতই দেওয়া হয়নি, তাই `names[i]` আর `marks[i]` এখনো মেলে।
>
> **মোট 398 কেন?** মূল নম্বরগুলোর যোগফল 394, তার সাথে Tania-র রি-চেকের 4। `398 / 5 = 79.6`। (`Practice.java`-তে `51566.666666666664` দেখবে; `double` তার সবগুলো অঙ্ক প্রিন্ট করে, কীভাবে রাউন্ড করে দেখাতে হয় পরে শিখবে।)

---

## 7. Common mistakes and how to fix them

### Mistakes the compiler catches

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | Size in the declaration: `int marks[5] = {78, 92, 65};` | `']' expected` (plus `not a statement` and `';' expected`) | `int[] marks = {78, 92, 65};` The size never goes on the left |
| 2 | No size with `new`: `int[] a = new int[];` | `array dimension missing` | `new int[5]` |
| 3 | Size **and** values: `new int[3]{1, 2, 3}` | `array creation with both dimension expression and initialization is illegal` | Either `new int[3]` or `{1, 2, 3}` |
| 4 | `{ }` on a later line: `marks = {1, 2, 3};` | `illegal start of expression` | `marks = new int[]{1, 2, 3};` |
| 5 | Brackets after length: `marks.length()` | `cannot find symbol … symbol: method length() … location: variable marks of type int[]` | `marks.length` (arrays: no `()`; Strings: `name.length()`) |
| 6 | Wrong element type: `int[] prices = {10.5, 20.0};` | `incompatible types: possible lossy conversion from double to int` | `double[] prices` |
| 7 | Declared but never created: `int[] marks;` then `marks[0] = 5;` | `variable marks might not have been initialized` | `int[] marks = new int[5];` |
| 8 | Expecting `sort` to give back an array: `int[] sorted = Arrays.sort(marks);` | `incompatible types: void cannot be converted to int[]` | `Arrays.sort(marks);` on its own line (it sorts `marks` itself) |
| 9 | Forgot the import, then used `Arrays.toString(marks)` | `cannot find symbol … symbol: variable Arrays` | Add `import java.util.Arrays;` at the top |
| 10 | One index on a 2D array: `int x = table[1];` | `incompatible types: int[] cannot be converted to int` | Two indexes: `table[1][2]` |

> **বাংলায়:** প্রথম টেবিলের ভুলগুলো কম্পাইলার ধরে: ডিক্লেয়ারেশনে আকার লেখা (`int marks[5]`); `new`-এর সাথে আকার না দেওয়া, বা আকার আর মান দুটোই একসাথে দেওয়া; পরের লাইনে সরাসরি `{ }` দিয়ে মান দেওয়া; অ্যারের `length`-এর পরে `()` লেখা; ভুল টাইপের মান রাখা; ডিক্লেয়ার করে অ্যারে তৈরি না করা; `Arrays.sort` থেকে নতুন অ্যারে আশা করা (এটা কিছু রিটার্ন করে না); `import` ভুলে যাওয়া; আর 2D অ্যারেতে একটি index দেওয়া।

### Crashes while running (the code compiles)

| # | Mistake | Java says | Fix |
|---|---|---|---|
| 11 | `marks[5]` when the length is 5 | `Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5` | Last index is `length - 1` |
| 12 | `for (int i = 0; i <= marks.length; i++)` | Prints every mark, **then** the same exception | `i < marks.length` |
| 13 | A negative index: `marks[-1]` | `ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 3` | Indexes start at `0` |
| 14 | Using an empty `String` slot: `new String[3]`, then `names[0].length()` | `java.lang.NullPointerException: Cannot invoke "String.length()" because "<local1>[0]" is null` | Put a real value in the slot first (`<local1>` is Java's internal name for your array variable) |

> **বাংলায়:** দ্বিতীয় টেবিলের ভুলগুলোতে কোড কম্পাইল হয়, কিন্তু রান করার সময় ক্র্যাশ করে: সীমার বাইরের index (`5`, `-1`, বা লুপে `<=`), আর `null` থাকা `String` ঘর ব্যবহার করা।

### Mistakes with no error message at all

| # | Mistake | What happens | Fix |
|---|---|---|---|
| 15 | `System.out.println(marks);` | Prints something like `[I@6d3af739` (the part after `@` changes) | `System.out.println(Arrays.toString(marks));` |
| 16 | `double average = sum / marks.length;` with `int`s | Integer division: `71.0` instead of `71.4` | `(double) sum / marks.length` |
| 17 | `int[] backup = marks;` thinking it's a copy | Changing one changes the other | `Arrays.copyOf(marks, marks.length)` |
| 18 | Comparing contents with `a == b` | `false` even when the values are equal | `Arrays.equals(a, b)` |
| 19 | Changing elements in a for-each loop | The array stays the same | Use an index loop: `marks[i] = …` |
| 20 | Starting `max` at `0` | Wrong answer when every value is negative | Start at `marks[0]` |

> **বাংলায়:** তৃতীয় টেবিলের ভুলগুলো সবচেয়ে চুপিচুপি ঘটে, কোনো মেসেজই আসে না: সরাসরি অ্যারে প্রিন্ট করলে অদ্ভুত লেখা আসে (`[I@...`); `(double)` ছাড়া গড় করলে দশমিক হারিয়ে যায়; `int[] backup = marks;` আসলে কপি নয়, একই অ্যারের আরেকটি নাম; `==` দিয়ে অ্যারের মান তুলনা হয় না; for-each দিয়ে অ্যারে বদলানো যায় না; আর সর্বোচ্চ মান `0` দিয়ে শুরু করলে ঋণাত্মক সংখ্যায় ভুল উত্তর আসে।

---

## 8. Comparing similar ideas

### `for` loop vs for-each loop

| | `for (int i = 0; i < arr.length; i++)` | `for (int x : arr)` |
|---|---|---|
| Gives you | The index `i` (and `arr[i]`) | Only the value `x` |
| Can change the array? | Yes: `arr[i] = …` | No |
| Can go out of bounds? | Yes, if the condition is wrong | No |
| Can work with two arrays at the same position? | Yes: `names[i]`, `marks[i]` | No |
| Best for | Changing elements, needing positions, parallel arrays | Simply reading every value (sum, print, count) |

> **বাংলায়:** index দিয়ে `for` লুপে তুমি অবস্থান (`i`) পাও, অ্যারে বদলাতে পারো, আর একই অবস্থানে দুটি অ্যারে পড়তে পারো; তবে শর্ত ভুল হলে সীমার বাইরে চলে যাওয়ার ঝুঁকি আছে। for-each শুধু মানগুলো দেয়, অ্যারে বদলাতে পারে না, কিন্তু সীমার বাইরে যাওয়ার ভয় নেই। শুধু পড়ার কাজে (যোগফল, প্রিন্ট, গোনা) for-each, বাকি সব কাজে index লুপ।

### Two names for one array vs a real copy

| | `int[] b = a;` | `int[] b = Arrays.copyOf(a, a.length);` |
|---|---|---|
| How many arrays exist? | **One** (two names) | **Two** |
| Change `b[0]`: does `a[0]` change? | Yes | No |
| `a == b` | `true` | `false` |
| Use when | You want another name for the same data | You need a backup or want to sort without losing the original |

> **বাংলায়:** `int[] b = a;` লিখলে অ্যারে থাকে **একটিই**, শুধু নাম দুটি; তাই একটার মাধ্যমে বদলালে অন্যটাতেও দেখা যায়। `Arrays.copyOf` দিয়ে বানালে অ্যারে হয় **দুটি**, সম্পূর্ণ আলাদা। ব্যাকআপ রাখতে বা মূল ক্রম না হারিয়ে sort করতে কপি বানাও।

### `.length` vs `.length()`

| | Arrays | Strings |
|---|---|---|
| How to get the size | `marks.length` | `name.length()` |
| Why | `length` is a **field** (a stored value) of the array | `length()` is a **method** (an action) of String |
| Example | `int[] marks = {78, 92, 65};` → `marks.length` is `3` | `String name = "Rahim";` → `name.length()` is `5` |

> **বাংলায়:** অ্যারের আকার জানতে `marks.length` (ব্র্যাকেট ছাড়া), কারণ এটা অ্যারের একটি **field** বা জমা রাখা মান। String-এর দৈর্ঘ্য জানতে `name.length()` (ব্র্যাকেটসহ), কারণ এটা String-এর একটি **মেথড**। এই দুটো গুলিয়ে ফেলা খুব কমন ভুল।

### 1D array vs 2D array

| | 1D array | 2D array |
|---|---|---|
| Shape | A single row (a list) | Rows and columns (a table) |
| Declare | `int[] marks` | `int[][] table` |
| Access | `marks[i]` | `table[row][col]` |
| Size | `marks.length` | `table.length` (rows), `table[row].length` (columns) |
| Visit everything | One loop | Nested loops |
| Example | Marks in one subject | Marks of every student in every subject |

> **বাংলায়:** 1D অ্যারে হলো একটি তালিকা (এক সারি), এক index-এই যেকোনো element পাওয়া যায়, আর একটি লুপেই সব দেখা যায়। 2D অ্যারে হলো সারি আর কলামের টেবিল; দুটি index লাগে (`[row][col]`), আর সব ঘর দেখতে নেস্টেড লুপ লাগে। একটি বিষয়ের নম্বর রাখতে 1D, সব ছাত্রের সব বিষয়ের নম্বর রাখতে 2D।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/01-Java-Fundamentals/06-Arrays"

java Main.java        # compile and run the main example
java Practice.java    # compile and run the practice examples
```

The two-step way works too: `javac Main.java` then `java Main`.

**In VS Code:** open the file and click the small **Run** link just above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। তারপর `java Main.java` আর `java Practice.java` দিয়ে রান করো। দুই ধাপেও করা যায়: আগে `javac Main.java`, তারপর `java Main`। VS Code-এ `main` মেথডের ওপরে **Run** লেখাটিতে ক্লিক করলেও চলবে।

---

## 10. Looking ahead: arrays in methods and in OOP

- **07-Methods:** you'll pass arrays into methods, like `calculateAverage(int[] marks)`, and write the sum, max and search loops **once**, then reuse them for any array. Because array variables are references, a method that receives an array can change its elements: you'll see why in "pass-by-value".
- **OOP:** the parallel arrays `names[]` and `marks[]` are a bit fragile: if you sort one and forget the other, the data no longer matches. In OOP you'll make a `Student` class that keeps a name and a mark **together**, then store the objects in **one** array: `Student[] students = new Student[40];`. A new `Student[]` starts full of `null`, exactly like the `String[]` in `Practice.java`, until you create each object with `new`.
- **Later (05 · Advanced):** `ArrayList`, a list that **can grow and shrink**, so you no longer need the `Arrays.copyOf` trick to add an item.

> **বাংলায়:** **07-Methods:** অ্যারেকে মেথডে পাঠাবে, যেমন `calculateAverage(int[] marks)`; যোগফল, সর্বোচ্চ মান আর খোঁজার লুপ **একবার** লিখে যেকোনো অ্যারের জন্য বারবার ব্যবহার করবে। অ্যারে ভেরিয়েবল reference বলে কোনো মেথড অ্যারে পেলে তার element বদলে দিতে পারে; কেন, সেটা "pass-by-value"-এ দেখবে। **OOP:** `names[]` আর `marks[]`-এর মতো parallel arrays একটু ভঙ্গুর: একটা sort করে অন্যটা ভুলে গেলে তথ্য আর মেলে না। OOP-তে তুমি একটি `Student` ক্লাস বানাবে, যেখানে নাম আর নম্বর **একসাথে** থাকবে, তারপর অবজেক্টগুলো রাখবে **একটি** অ্যারেতে: `Student[] students = new Student[40];`। নতুন `Student[]` শুরুতে `null`-এ ভরা থাকে, ঠিক `Practice.java`-র `String[]`-এর মতো, যতক্ষণ না `new` দিয়ে প্রতিটি অবজেক্ট তৈরি করো। **পরে (05 · Advanced):** `ArrayList` শিখবে, এমন একটি তালিকা যা **বাড়তে-কমতে পারে**, তখন নতুন আইটেম যোগ করতে আর `Arrays.copyOf`-এর কৌশল লাগবে না।

---

## 11. Quick revision notes

- An array = **one name, many values, same type, fixed length**. Indexes go from `0` to `length - 1`.
- Create: `int[] a = new int[5];` (defaults) or `int[] a = {1, 2, 3};` (values). The size never goes on the left side.
- Defaults: `0`, `0.0`, `false`, `null` (for `String` and other objects).
- Size: `arr.length` (no brackets). Last element: `arr[arr.length - 1]`.
- Standard loop: `for (int i = 0; i < arr.length; i++)`. Using `<=` → `ArrayIndexOutOfBoundsException`.
- for-each (`for (int x : arr)`) is for **reading**; it can't change the array and gives no index.
- Average: `(double) sum / arr.length`. Max/min: start with `arr[0]`, not `0`.
- Linear search: start with `foundAt = -1`, set the index and `break` when found.
- `int[] b = a;` → two names, **one** array. Real copy: `Arrays.copyOf(a, a.length)`.
- `Arrays.toString` to print, `Arrays.sort` sorts the array **itself** (returns nothing), `Arrays.copyOf` makes a new array. Needs `import java.util.Arrays;`.
- 2D: `int[][] t`, access `t[row][col]`, rows = `t.length`, columns = `t[row].length`, visit with nested loops.
- **Exam tip:** "What does `System.out.println(arr)` print?" Not the values: something like `[I@6d3af739`. And `a == b` compares references, not contents.

> **বাংলায়:** অ্যারে মানে একটি নাম, একই টাইপের অনেক মান, নির্দিষ্ট দৈর্ঘ্য; index ০ থেকে `length - 1`। ডিফল্ট মান `0`, `0.0`, `false`, `null`। আকার জানতে `arr.length` (ব্র্যাকেট ছাড়া)। লুপে `i < arr.length`; `<=` দিলে `ArrayIndexOutOfBoundsException`। for-each শুধু পড়ার জন্য। গড়ে `(double)`, সর্বোচ্চ/সর্বনিম্নে শুরু `arr[0]` দিয়ে। Linear search-এ `-1` মানে পাওয়া যায়নি। `int[] b = a;` কপি নয়, একই অ্যারের আরেকটি নাম; আসল কপির জন্য `Arrays.copyOf`। `Arrays.sort` আসল অ্যারেটাই সাজায়। 2D-তে `t[row][col]` আর নেস্টেড লুপ। **পরীক্ষার টিপস:** `System.out.println(arr)` মান প্রিন্ট করে না, আর `a == b` মান নয়, reference তুলনা করে।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Tell me when you're done, and I'll review your code. Open **`Solutions.md`** only after you've tried.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব। **`Solutions.md`** খুলবে শুধু নিজে চেষ্টা করার পরে।
