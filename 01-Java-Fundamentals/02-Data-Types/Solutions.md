# 02 · Data Types: Solutions

🔒 **Spoiler warning: try each exercise yourself first!**

Open a solution only after you have written your own version and run it, or after you've been stuck for a while. Struggling with a problem first is where most of the learning happens. Your answer doesn't need to match mine exactly: different variable names or a slightly different layout are fine, as long as the types and the results are right.

> **বাংলায়:** **সাবধান, নিচে সমাধান আছে!** প্রতিটি অনুশীলনী আগে নিজে লিখে রান করো; অনেকক্ষণ আটকে থাকলে তবেই সমাধান দেখো। নিজে চেষ্টা করার সময়ই সবচেয়ে বেশি শেখা হয়। তোমার উত্তর হুবহু আমার মতো হতে হবে না: ভেরিয়েবলের নাম বা লেআউট একটু আলাদা হলে সমস্যা নেই, টাইপ আর ফলাফল ঠিক থাকলেই হলো।

---

## Exercise 1: Choose the Right Type ⭐

```java
public class Exercise1 {
    public static void main(String[] args) {

        String customerName = "Tanvir Ahmed";      // text -> String
        String mobileNumber = "01712345678";       // a String: no maths on it, and the leading 0 must stay
        int age = 21;                              // whole number -> int (the default)
        double balance = 15750.50;                 // has paisa -> double (the default for decimals)
        int transactionsThisYear = 342;            // whole number -> int
        long appTransactionsEver = 12_000_000_000L; // 12 billion is past int's limit -> long + L
        boolean isVerified = true;                 // yes/no -> boolean
        char accountType = 'P';                    // one letter -> char ('P' = personal, 'A' = agent)

        System.out.println("===== Customer Profile =====");
        System.out.println("Name              : " + customerName);
        System.out.println("Mobile            : " + mobileNumber);
        System.out.println("Age               : " + age);
        System.out.println("Balance           : " + balance);
        System.out.println("Transactions (yr) : " + transactionsThisYear);
        System.out.println("App total (ever)  : " + appTransactionsEver);
        System.out.println("Verified          : " + isVerified);
        System.out.println("Account type      : " + accountType);
    }
}
```

**Output**

```
===== Customer Profile =====
Name              : Tanvir Ahmed
Mobile            : 01712345678
Age               : 21
Balance           : 15750.5
Transactions (yr) : 342
App total (ever)  : 12000000000
Verified          : true
Account type      : P
```

**Key idea.** The two traps:

- **Mobile number → `String`.** It looks like a number, but you never add or multiply phone numbers. Also, `01712345678` is bigger than `int`'s limit, and as a number the leading `0` would disappear. Rule of thumb: if you'd never do maths on it (phone numbers, IDs, postcodes), it's a `String`.
- **App total → `long`.** 12 billion is far past `int`'s maximum of about 2.1 billion, so it needs `long` and an `L` on the literal.

`age` could also be a `byte` (ages fit in -128 to 127), but `int` is the normal, professional choice.

> **বাংলায়:** দুটি ফাঁদ ছিল। **মোবাইল নম্বর `String`**, কারণ দেখতে সংখ্যার মতো হলেও ফোন নম্বর দিয়ে কেউ যোগ-গুণ করে না; তাছাড়া `01712345678` `int`-এর সীমার চেয়ে বড়, আর সংখ্যা হিসেবে রাখলে শুরুর `0` হারিয়ে যেত। সহজ নিয়ম: যেটা দিয়ে কখনো অঙ্ক করবে না (ফোন নম্বর, আইডি, পোস্টকোড), সেটা `String`। **অ্যাপের মোট লেনদেন `long`**, কারণ ১২০০ কোটি `int`-এর সর্বোচ্চ (প্রায় ২১০ কোটি) অনেক ছাড়িয়ে যায়, তাই `L`-সহ `long` লাগবে। বয়স `byte`-এও রাখা যেত, কিন্তু `int`-ই স্বাভাবিক ও পেশাদার পছন্দ।

---

## Exercise 2: Find and Fix the Bugs ⭐

```java
public class Exercise2 {
    public static void main(String[] args) {
        String productName = "USB Cable";   // 1. text needs double quotes, not single quotes
        long totalViews = 5000000000L;      // 2. too big for int: a long literal needs L
        float discount = 0.15f;             // 3. a float literal needs f
        char size = 'L';                    // 4. a char needs single quotes
        boolean isAvailable = true;         // 5. a boolean can only be true or false
        double price = 299.99;              // 6. a price with paisa needs double, not int
        System.out.println(productName + " | " + totalViews + " views | "
                + discount + " off | size " + size + " | "
                + isAvailable + " | " + price);
    }
}
```

**Output**

```
USB Cable | 5000000000 views | 0.15 off | size L | true | 299.99
```

**Key idea.** Each fix matches one row of the "Mistakes the compiler catches" table in the README. For mistake 6, `int price = (int) 299.99;` would also compile, but it would silently drop the 99 paisa and print `299`. The correct fix is to change the **type**, not to force the value into the wrong type. For mistake 3, `double discount = 0.15;` is an equally good fix.

> **বাংলায়:** প্রতিটি সংশোধন README-এর "Mistakes the compiler catches" টেবিলের একটি সারির সাথে মেলে। ৬ নম্বর ভুলে `int price = (int) 299.99;` লিখলেও কম্পাইল হতো, কিন্তু ৯৯ পয়সা চুপচাপ হারিয়ে `299` প্রিন্ট হতো। সঠিক সমাধান হলো **টাইপ** বদলানো, ভুল টাইপে জোর করে মান ঢোকানো নয়। ৩ নম্বরে `double discount = 0.15;` লেখাও সমান ভালো সমাধান।

---

## Exercise 3: Student Result Card ⭐⭐

```java
public class Exercise3 {
    public static void main(String[] args) {

        // Marks are whole numbers -> int
        String studentName = "Farhan Kabir";
        int oopMarks = 78;
        int discreteMathMarks = 85;
        int physicsMarks = 69;
        int englishMarks = 91;
        int courseCount = 4;

        int total = oopMarks + discreteMathMarks + physicsMarks + englishMarks;

        int wrongAverage = total / courseCount;                // int / int -> 80
        double average = (double) total / courseCount;         // cast BEFORE dividing -> 80.75
        double percentage = total * 100.0 / (courseCount * 100); // 100.0 makes it decimal
        int chopped = (int) average;                           // narrowing: chops .75 -> 80
        long rounded = Math.round(average);                    // real rounding -> 81

        System.out.println("======= Result Card =======");
        System.out.println("Student        : " + studentName);
        System.out.println("Total marks    : " + total + " / " + (courseCount * 100));
        System.out.println("Wrong average  : " + wrongAverage + "   (int / int)");
        System.out.println("Average        : " + average);
        System.out.println("Percentage     : " + percentage + "%");
        System.out.println("Chopped (int)  : " + chopped);
        System.out.println("Rounded        : " + rounded);
    }
}
```

**Output**

```
======= Result Card =======
Student        : Farhan Kabir
Total marks    : 323 / 400
Wrong average  : 80   (int / int)
Average        : 80.75
Percentage     : 80.75%
Chopped (int)  : 80
Rounded        : 81
```

**Key idea.** `(double) total / courseCount` converts `323` to `323.0` **before** dividing, so the division keeps the decimals. In the percentage, writing `100.0` instead of `100` does the same job: the first multiplication already produces a `double`. Notice the brackets in `(courseCount * 100)` inside the `println`: without them, `+` would join the text and the numbers instead of multiplying first (you'll study this in 03-Operators).

**Alternatives:** `total / 4.0` also gives `80.75`. `Math.round()` returns a `long`; if you want an `int`, write `int rounded = (int) Math.round(average);`.

> **বাংলায়:** `(double) total / courseCount` ভাগের **আগেই** `323`-কে `323.0` বানিয়ে দেয়, তাই ভাগে দশমিক থাকে। শতকরা হারে `100`-এর বদলে `100.0` লেখাও একই কাজ করে: প্রথম গুণেই ফলাফল `double` হয়ে যায়। `println`-এর ভেতরে `(courseCount * 100)`-এর ব্র্যাকেট খেয়াল করো: ব্র্যাকেট না দিলে `+` আগে লেখা আর সংখ্যা জুড়ে ফেলত (এটা 03-Operators-এ শিখবে)। বিকল্প হিসেবে `total / 4.0` লিখলেও `80.75` আসে। `Math.round()` একটি `long` ফেরত দেয়; `int` চাইলে `(int) Math.round(average)` লেখো।

---

## Exercise 4: Predict the Output ⭐⭐

```java
/*
 Prediction and explanation, line by line:
 3            17 / 5 with two ints -> integer division, .4 thrown away
 3.4          b is cast to double first, so this is decimal division
 3.0          17 / 5 = 3 happens FIRST (inside the brackets), then 3 -> 3.0
 9            (int) chops the decimals; it does not round to 10
 67           'A' is 65; char + int gives an int: 65 + 2 = 67
 C            the cast turns 67 back into a char
 A2           "A" is a String, so + joins text: "A" + 2 = "A2"
 -126         130 doesn't fit in a byte (max 127), so it wraps around
 -2147483648  overflow: MAX_VALUE + 1 wraps to MIN_VALUE
 2.0          10 / 4 = 2 (int division) happens BEFORE storing in the double
*/
public class Exercise4 {
    public static void main(String[] args) {
        int a = 17;
        int b = 5;
        System.out.println(a / b);
        System.out.println(a / (double) b);
        System.out.println((double) (a / b));
        System.out.println((int) 9.99);
        System.out.println('A' + 2);
        System.out.println((char) ('A' + 2));
        System.out.println("A" + 2);
        byte small = (byte) 130;
        System.out.println(small);
        int max = Integer.MAX_VALUE;
        System.out.println(max + 1);
        double d = 10 / 4;
        System.out.println(d);
    }
}
```

**Output**

```
3
3.4
3.0
9
67
C
A2
-126
-2147483648
2.0
```

**Key idea.** Almost every line tests one rule: integer division, *when* a cast happens, casts chop rather than round, `char` is a number, `"A"` (String) vs `'A'` (char), narrowing can wrap around, and overflow. If you got `2.5` for the last line, remember: the type of the **variable** on the left doesn't change how the right side is calculated.

> **বাংলায়:** প্রায় প্রতিটি লাইন একটি করে নিয়ম যাচাই করে: পূর্ণসংখ্যার ভাগ, cast **কখন** হচ্ছে, cast রাউন্ড না করে কেটে ফেলে, `char` আসলে সংখ্যা, `"A"` (String) আর `'A'` (char)-এর পার্থক্য, narrowing-এ মান ঘুরে যাওয়া, আর overflow। শেষ লাইনে `2.5` লিখে থাকলে মনে রাখো: বাম পাশের **ভেরিয়েবলের** টাইপ ডান পাশের হিসাব কীভাবে হবে তা বদলায় না; `10 / 4` আগে `int` হিসেবে `2` হয়, তারপর `2.0` হিসেবে রাখা হয়।

---

## Exercise 5: Viral Video View Counter ⭐⭐⭐

```java
public class Exercise5 {
    public static void main(String[] args) {

        int dailyViews = 350_000_000;   // views added every day
        int intViews = 0;               // counter that CAN overflow
        long longViews = 0;             // counter with plenty of room
        int firstBadDay = 0;            // 0 means "no overflow yet"

        System.out.println("=== Viral Video: 10-Day View Counter ===");

        for (int day = 1; day <= 10; day++) {
            intViews = intViews + dailyViews;
            longViews = longViews + dailyViews;     // dailyViews is widened to long

            System.out.print("Day " + day + ": int = " + intViews + ", long = " + longViews);

            // intViews is widened to long for the comparison, so this is fair
            if (intViews != longViews) {
                System.out.print("  <-- overflow!");
                if (firstBadDay == 0) {
                    firstBadDay = day;              // remember only the FIRST bad day
                }
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("The int counter first went wrong on day " + firstBadDay + ".");
        System.out.println("int can hold at most " + Integer.MAX_VALUE + " views.");
    }
}

// Q1: Why does intViews != longViews compile?
//     Widening: Java automatically converts the int to a long before comparing,
//     so both sides are longs.
// Q2: Why does only the int counter go wrong?
//     On day 7 the total is 2,450,000,000. That is bigger than int's maximum
//     (2,147,483,647), so the int wraps around to a negative number.
//     A long can hold up to about 9.2 * 10^18, so it has plenty of room.
```

**Output**

```
=== Viral Video: 10-Day View Counter ===
Day 1: int = 350000000, long = 350000000
Day 2: int = 700000000, long = 700000000
Day 3: int = 1050000000, long = 1050000000
Day 4: int = 1400000000, long = 1400000000
Day 5: int = 1750000000, long = 1750000000
Day 6: int = 2100000000, long = 2100000000
Day 7: int = -1844967296, long = 2450000000  <-- overflow!
Day 8: int = -1494967296, long = 2800000000  <-- overflow!
Day 9: int = -1144967296, long = 3150000000  <-- overflow!
Day 10: int = -794967296, long = 3500000000  <-- overflow!

The int counter first went wrong on day 7.
int can hold at most 2147483647 views.
```

**Key idea.** Overflow gives no error; the only way to notice it is to compare against a type that has enough room, which is exactly what this program does. The `firstBadDay == 0` check makes sure we save the **first** bad day and don't overwrite it on days 8, 9 and 10. `System.out.print` (without `ln`) lets us add `<-- overflow!` to the same line before `System.out.println()` ends it.

**Bonus.** With `intViews = Math.addExact(intViews, dailyViews);` the program prints days 1 to 6 and then **crashes** on day 7:

```
=== Viral Video: 10-Day View Counter ===
Day 1: int = 350000000, long = 350000000
Day 2: int = 700000000, long = 700000000
Day 3: int = 1050000000, long = 1050000000
Day 4: int = 1400000000, long = 1400000000
Day 5: int = 1750000000, long = 1750000000
Day 6: int = 2100000000, long = 2100000000
Exception in thread "main" java.lang.ArithmeticException: integer overflow
	at java.base/java.lang.Math.addExact(Math.java:915)
	at Exercise5.main(Exercise5.java:12)
```

For a real app, a loud crash is often **better** than a silent wrong number: a developer notices the crash immediately and fixes it, while a wrong view count (or a wrong bank balance!) can go unnoticed for months. (The line number at the end, `Exercise5.java:12`, points to the `addExact` line; in your file it may be a different number.)

> **বাংলায়:** Overflow হলে কোনো error আসে না; ধরার একমাত্র উপায় হলো যথেষ্ট জায়গাওয়ালা একটি টাইপের সাথে তুলনা করা, আর এই প্রোগ্রাম ঠিক সেটাই করছে। `firstBadDay == 0` যাচাই নিশ্চিত করে যে আমরা **প্রথম** ভুল দিনটাই মনে রাখছি, ৮, ৯, ১০ নম্বর দিনে সেটা মুছে যাচ্ছে না। `System.out.print` (শেষে `ln` ছাড়া) একই লাইনে পরে আরও লেখা যোগ করতে দেয়, আর শেষে `System.out.println()` লাইনটা শেষ করে। `intViews != longViews` কম্পাইল হয় widening-এর কারণে: তুলনার আগে জাভা `int`-কে নিজে থেকেই `long` বানিয়ে নেয়।
>
> **বোনাস:** `Math.addExact()` ব্যবহার করলে প্রোগ্রাম ৭ম দিনে `ArithmeticException: integer overflow` দিয়ে থেমে যায়। আসল অ্যাপে চুপচাপ ভুল সংখ্যার চেয়ে এভাবে জোরে থেমে যাওয়া প্রায়ই **ভালো**: ডেভেলপার সাথে সাথে বুঝতে পারে ও ঠিক করে, অথচ ভুল ভিউ সংখ্যা (বা ভুল ব্যাংক ব্যালেন্স!) মাসের পর মাস কারও চোখে না পড়তে পারে।
