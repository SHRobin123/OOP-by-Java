# 01 · Variables: Solutions

⚠️ **Spoiler warning.** These are complete solutions. Attempt each exercise on your own **first**, even if your code doesn't fully work yet. Struggling with a problem is where most of the learning happens. Then compare: your solution can be different and still be correct.

> **বাংলায়:** ⚠️ **সতর্কতা:** এখানে পূর্ণ সমাধান দেওয়া আছে। প্রতিটি অনুশীলনী **আগে** নিজে চেষ্টা করো, তোমার কোড পুরোপুরি কাজ না করলেও। সমস্যা নিয়ে নিজে লড়াই করার সময়ই সবচেয়ে বেশি শেখা হয়। তারপর মিলিয়ে দেখো: তোমার সমাধান আলাদা হয়েও সঠিক হতে পারে।

---

## Exercise 1: My Student Profile

```java
public class Exercise1 {

    public static void main(String[] args) {

        // Sample values: replace them with your own details
        String studentName = "Tanvir Hasan";   // text            -> String
        String studentId = "241-15-0371";      // an ID is text: we never do math on it
        String department = "CSE";
        int semester = 2;                      // whole number    -> int
        double cgpa = 3.62;                    // decimal number  -> double

        System.out.println("===== Student Profile =====");
        System.out.println("Name       : " + studentName);
        System.out.println("ID         : " + studentId);
        System.out.println("Department : " + department);
        System.out.println("Semester   : " + semester);
        System.out.println("CGPA       : " + cgpa);
    }
}
```

**Output:**

```
===== Student Profile =====
Name       : Tanvir Hasan
ID         : 241-15-0371
Department : CSE
Semester   : 2
CGPA       : 3.62
```

**Key idea:** the type follows the **kind of data**. The interesting one is the student ID. It looks like a number, but it's really a **label**: you never add or multiply IDs, it may contain dashes (`241-15-0371`), and some IDs start with `0`, which an `int` would silently drop. So it's a `String`. The names are camelCase and say exactly what they hold: `studentName`, not `n` or `Name`.

> **বাংলায়:** টাইপ ঠিক হয় **তথ্যের ধরন** দেখে। সবচেয়ে মজার হলো স্টুডেন্ট আইডি। দেখতে সংখ্যার মতো হলেও এটা আসলে একটি **লেবেল**: আইডি কখনো যোগ বা গুণ করা হয় না, এতে ড্যাশ থাকতে পারে (`241-15-0371`), আর কোনো আইডি `0` দিয়ে শুরু হলে `int` সেই শূন্য চুপচাপ বাদ দিয়ে দেবে। তাই আইডি `String`। নামগুলো camelCase-এ, আর প্রতিটি নাম ঠিক বলে দেয় ভেতরে কী আছে: `n` বা `Name` নয়, `studentName`। ওপরের মানগুলো শুধু উদাহরণ; তুমি নিজের তথ্য বসাবে।

---

## Exercise 2: Find and Fix the Bugs

```java
public class Exercise2 {
    public static void main(String[] args) {
        String productName = "Wireless Mouse";            // Fix 1: string -> String (capital S)
        int secondPrice = 450;                            // Fix 2: a name can't start with a digit (2ndPrice)
        double discount = 0.0;                            // Fix 3: give discount a value before printing it
        int quantity = 3;                                 // Fix 4: the statement was missing its ;
        System.out.println("Product: " + productName);   // Fix 5: ProductName -> productName (case-sensitive)
        System.out.println("Discount: " + discount);
        quantity = 5;                                     // Fix 6: no type when updating (it was declared twice)
    }
}
```

**Output:**

```
Product: Wireless Mouse
Discount: 0.0
```

**What the compiler reports along the way** (real messages, one round at a time):

| Round | Compiler says | Bug |
|---|---|---|
| 1 | `Exercise2.java:4: error: not a statement` and `Exercise2.java:4: error: ';' expected` | Fix 2: `int 2ndPrice` |
| 1 | `Exercise2.java:6: error: ';' expected` | Fix 4: `int quantity = 3` |
| 2 | `Exercise2.java:3: error: cannot find symbol … symbol: class string` | Fix 1 |
| 2 | `Exercise2.java:7: error: cannot find symbol … symbol: variable ProductName` | Fix 5 |
| 2 | `Exercise2.java:9: error: variable quantity is already defined in method main(String[])` | Fix 6 |
| 3 | `Exercise2.java:8: error: variable discount might not have been initialized` | Fix 3 |

**Key idea:** the compiler works in stages. First it checks the **grammar** (round 1: missing `;`, a name starting with a digit). Then it checks **names and types** (round 2: `string`, `ProductName`, a second `int quantity`). Last, it checks that every variable **has a value** before it's used (round 3). That's why fixing one round can reveal new errors: you're not making things worse, you're getting further.

`secondPrice` and `quantity` are never printed. That's fine: the exercise only asked to fix the errors. (VS Code may show a yellow warning that a variable is never used. Warnings don't stop the program.)

> **বাংলায়:** কম্পাইলার ধাপে ধাপে কাজ করে। প্রথমে দেখে **ব্যাকরণ** (প্রথম রাউন্ড: `;` নেই, নাম সংখ্যা দিয়ে শুরু)। তারপর দেখে **নাম আর টাইপ** (দ্বিতীয় রাউন্ড: ছোট হাতের `string`, ভুল বানানের `ProductName`, দ্বিতীয়বার `int quantity`)। সবশেষে দেখে, ব্যবহারের আগে প্রতিটি ভেরিয়েবলের **মান আছে কি না** (তৃতীয় রাউন্ড: `discount`)। এজন্যই এক রাউন্ড ঠিক করলে নতুন error দেখা দিতে পারে; এতে অবস্থা খারাপ হচ্ছে না, বরং তুমি সামনে এগোচ্ছ। `secondPrice` আর `quantity` কোথাও প্রিন্ট হয়নি, এতে সমস্যা নেই; অনুশীলনীতে শুধু error ঠিক করতে বলা হয়েছিল। (VS Code হলুদ রঙের একটি warning দেখাতে পারে যে ভেরিয়েবলটি ব্যবহার হয়নি; warning প্রোগ্রাম থামায় না।)

---

## Exercise 3: Shopping Receipt

```java
public class Exercise3 {

    public static void main(String[] args) {

        // STEP 1: the input values
        String productName = "Wireless Mouse";
        double unitPrice = 450.0;
        int quantity = 3;              // change ONLY this line to 5 and run again
        double deliveryCharge = 60.0;

        // STEP 2: calculated values, each in its own variable
        double subtotal = unitPrice * quantity;      // 450.0 * 3 = 1350.0
        double total = subtotal + deliveryCharge;    // 1350.0 + 60.0 = 1410.0

        // STEP 3: the receipt
        System.out.println("----- Receipt -----");
        System.out.println("Product   : " + productName);
        System.out.println("Price     : " + unitPrice);
        System.out.println("Quantity  : " + quantity);
        System.out.println("Subtotal  : " + subtotal);
        System.out.println("Delivery  : " + deliveryCharge);
        System.out.println("Total     : " + total);
    }
}
// Why it works: subtotal and total are CALCULATED from quantity every time the program runs,
// so changing quantity once changes every number that depends on it.
```

**Output** (with `quantity = 3`):

```
----- Receipt -----
Product   : Wireless Mouse
Price     : 450.0
Quantity  : 3
Subtotal  : 1350.0
Delivery  : 60.0
Total     : 1410.0
```

**Output** (after changing only that line to `int quantity = 5;`):

```
----- Receipt -----
Product   : Wireless Mouse
Price     : 450.0
Quantity  : 5
Subtotal  : 2250.0
Delivery  : 60.0
Total     : 2310.0
```

**Key idea:** never type a calculated number by hand (like `1350.0`). Store the **inputs** in variables and **calculate** everything else from them. Then one change at the top flows through the whole program automatically. This is how a real checkout page works: the customer changes the quantity, and the subtotal and total update by themselves.

`unitPrice * quantity` mixes a `double` and an `int`. Java turns the `int` into a `double` for the calculation, so the result is a `double` (`1350.0`).

> **বাংলায়:** হিসাব করা কোনো সংখ্যা (যেমন `1350.0`) কখনো হাতে লিখে বসাবে না। **ইনপুটগুলো** ভেরিয়েবলে রাখো, আর বাকি সবকিছু সেগুলো থেকে **হিসাব** করো। তখন ওপরে একটি পরিবর্তন পুরো প্রোগ্রামে নিজে থেকেই ছড়িয়ে পড়ে। আসল চেকআউট পেজও এভাবেই কাজ করে: কাস্টমার পরিমাণ বদলালে subtotal আর total নিজেরাই আপডেট হয়। `unitPrice * quantity`-তে একটি `double` আর একটি `int` আছে; হিসাবের সময় জাভা `int`-টাকে `double` বানিয়ে নেয়, তাই ফলাফলও `double` (`1350.0`)।

---

## Exercise 4: Predict the Output

```java
public class Exercise4 {
    public static void main(String[] args) {
        int likes = 10;
        int backup = likes;
        likes = likes + 5;
        likes = likes * 2;
        backup = backup + 1;
        String status = "Likes: " + likes;
        likes = 0;
        System.out.println(likes);
        System.out.println(backup);
        System.out.println(status);
        System.out.println("Total: " + likes + backup);
    }
}
```

**Output:**

```
0
11
Likes: 30
Total: 011
```

**First, trace the values** line by line:

| Line | `likes` | `backup` | `status` |
|---|---|---|---|
| `int likes = 10;` | 10 | | |
| `int backup = likes;` | 10 | 10 (a **copy**) | |
| `likes = likes + 5;` | 15 | 10 | |
| `likes = likes * 2;` | 30 | 10 | |
| `backup = backup + 1;` | 30 | 11 | |
| `String status = "Likes: " + likes;` | 30 | 11 | `"Likes: 30"` |
| `likes = 0;` | **0** | 11 | `"Likes: 30"` |

**Then explain each printed line:**

| Output | Why |
|---|---|
| `0` | The last thing stored in `likes` was `0`. Earlier values are gone. |
| `11` | `backup` got a **copy** of `10` back when `likes` was 10. Later changes to `likes` didn't touch it; only `backup + 1` did. |
| `Likes: 30` | `status` was built **at that moment**, when `likes` was 30. It's a finished piece of text, not a live link to `likes`, so setting `likes = 0` afterwards doesn't change it. |
| `Total: 011` | **The trap.** Java evaluates `+` from **left to right**. Step 1: `"Total: " + likes` is text + number, so it **joins** them: `"Total: 0"`. Step 2: `"Total: 0" + backup` is again text + number, so it joins again: `"Total: 011"`. Java never adds `0 + 11`. |

**How to fix the last line** if you want the sum: put the addition in brackets so it happens first:

```java
System.out.println("Total: " + (likes + backup));   // prints: Total: 11
```

**Key idea:** `+` has two jobs. Between two **numbers** it adds. As soon as one side is a **String**, it joins text, and because Java works left to right, everything after the first String gets joined too. When you want a calculation inside a printed message, wrap it in brackets.

> **বাংলায়:** প্রথম তিন লাইন ভেরিয়েবলের মূল নিয়মগুলো যাচাই করে। `likes`-এ সবশেষে রাখা হয়েছিল `0`, আগের মানগুলো মুছে গেছে। `backup` পেয়েছিল `10`-এর একটি **কপি**, পরে `likes` বদলালেও এটা বদলায়নি, শুধু `backup + 1` এটাকে `11` করেছে। `status` তৈরি হয়েছিল **সেই মুহূর্তে**, যখন `likes` ছিল `30`; এটা একটা তৈরি হয়ে যাওয়া লেখা, `likes`-এর সাথে কোনো জীবন্ত সংযোগ নেই, তাই পরে `likes = 0` করলেও `status` বদলায় না।
>
> শেষ লাইনটাই **ফাঁদ**। জাভা `+` হিসাব করে **বাম থেকে ডানে**। প্রথম ধাপে `"Total: " + likes` হলো লেখা + সংখ্যা, তাই জোড়া লাগে: `"Total: 0"`। দ্বিতীয় ধাপে `"Total: 0" + backup` আবার লেখা + সংখ্যা, তাই আবার জোড়া: `"Total: 011"`। জাভা কখনো `0 + 11` যোগই করে না। যোগফল চাইলে যোগটা ব্র্যাকেটে রাখো: `"Total: " + (likes + backup)`, তখন প্রিন্ট হবে `Total: 11`। মনে রাখো, `+`-এর দুটি কাজ: দুই পাশে সংখ্যা থাকলে যোগ, আর একপাশে String থাকলে লেখা জোড়া।

---

## Exercise 5: Swap Two Balances

### Part A: with a temporary variable

```java
public class Exercise5 {

    public static void main(String[] args) {
        double accountA = 2500.0;
        double accountB = 7800.0;

        System.out.println("Before swap:");
        System.out.println("accountA = " + accountA);
        System.out.println("accountB = " + accountB);

        // Part A: swap using a third (temporary) variable
        double temp = accountA;     // 1. keep A's value safe   (temp = 2500.0)
        accountA = accountB;        // 2. copy B into A         (accountA = 7800.0)
        accountB = temp;            // 3. copy the saved value into B (accountB = 2500.0)

        System.out.println();
        System.out.println("After swap:");
        System.out.println("accountA = " + accountA);
        System.out.println("accountB = " + accountB);
    }
}
```

**Output:**

```
Before swap:
accountA = 2500.0
accountB = 7800.0

After swap:
accountA = 7800.0
accountB = 2500.0
```

**Key idea:** why not just `accountA = accountB; accountB = accountA;`? Because the first line **overwrites** `2500.0`, so it's lost forever, and both accounts end up with `7800.0`. The temp variable is like a third glass when you swap the drinks in two glasses: pour A into the empty glass, pour B into A, then pour the saved drink into B.

> **বাংলায়:** শুধু `accountA = accountB; accountB = accountA;` লিখলে কেন হবে না? কারণ প্রথম লাইনেই `2500.0` **মুছে যায়**, চিরতরে হারিয়ে যায়, আর দুটো অ্যাকাউন্টেই থাকে `7800.0`। Temp ভেরিয়েবলটা হলো দুই গ্লাসের শরবত অদলবদল করার সময় তৃতীয় একটি খালি গ্লাসের মতো: আগে A-এর শরবত খালি গ্লাসে ঢালো, তারপর B-এরটা A-তে, শেষে রেখে দেওয়া শরবতটা B-তে।

### Part B (bonus): without a third variable

```java
public class Exercise5 {

    public static void main(String[] args) {
        double accountA = 2500.0;
        double accountB = 7800.0;

        System.out.println("Before swap:");
        System.out.println("accountA = " + accountA);
        System.out.println("accountB = " + accountB);

        // Part B: swap WITHOUT a third variable, using + and -
        accountA = accountA + accountB;   // accountA holds the SUM:           10300.0
        accountB = accountA - accountB;   // sum - old B = old A -> accountB = 2500.0
        accountA = accountA - accountB;   // sum - old A = old B -> accountA = 7800.0

        System.out.println();
        System.out.println("After swap:");
        System.out.println("accountA = " + accountA);
        System.out.println("accountB = " + accountB);
    }
}
```

**Output:**

```
Before swap:
accountA = 2500.0
accountB = 7800.0

After swap:
accountA = 7800.0
accountB = 2500.0
```

**Key idea:** the sum remembers **both** values at once. Once `accountA` holds the sum (`10300.0`), subtracting one value gives back the other. Both parts use only the variables, never the numbers `2500.0` or `7800.0`, so they work for **any** two balances.

**A warning about Part B with `double`:** decimal numbers are stored in binary, so some values (like `0.1`) can't be stored exactly. Adding and then subtracting can leave a tiny rounding error. Here is a real run with `accountA = 1250.75` and `accountB = 0.1` using the same three lines:

```
accountA = 0.09999999999990905
accountB = 1250.75
```

`accountA` should be `0.1`, but it's off by a tiny amount. With `2500.0` and `7800.0` the result happens to be exact, but you can't rely on that. Part A only **copies** values and never calculates, so it is always exact. In real programs, always use the temp-variable swap: it's clearer, and it's always correct.

> **বাংলায়:** যোগফলটা **দুটো** মানই একসাথে মনে রাখে। `accountA`-তে যোগফল (`10300.0`) রাখার পর একটি মান বিয়োগ করলেই অন্যটি ফিরে আসে। দুটো সমাধানেই শুধু ভেরিয়েবল ব্যবহার হয়েছে, `2500.0` বা `7800.0` আর লেখা হয়নি, তাই যেকোনো দুটি ব্যালেন্সের জন্য কাজ করবে।
>
> **`double`-এ Part B নিয়ে সতর্কতা:** দশমিক সংখ্যা মেমরিতে বাইনারিতে রাখা হয়, তাই কিছু মান (যেমন `0.1`) হুবহু রাখা যায় না। যোগ করে আবার বিয়োগ করলে খুব সামান্য রাউন্ডিং ভুল থেকে যেতে পারে। ওপরের আসল রানে `1250.75` আর `0.1` অদলবদল করতে গিয়ে `accountA` হয়েছে `0.09999999999990905`, যেখানে হওয়ার কথা `0.1`। `2500.0` আর `7800.0`-এর বেলায় ফলাফল কাকতালীয়ভাবে নিখুঁত, কিন্তু এর ওপর ভরসা করা যায় না। Part A শুধু মান **কপি** করে, কোনো হিসাব করে না, তাই সবসময় নিখুঁত। আসল প্রোগ্রামে সবসময় temp ভেরিয়েবল দিয়ে swap করো: এটা পড়তে সহজ, আর সবসময় সঠিক।
