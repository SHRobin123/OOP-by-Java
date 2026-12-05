# 03 · Operators: Solutions

🔒 **Spoiler warning: try each exercise yourself first!**

Open a solution only after you have written your own version and run it, or after you've been stuck for a while. Struggling with a problem first is where most of the learning happens. Your answer doesn't need to match mine exactly: different variable names or a slightly different layout are fine, as long as the logic and the results are right.

> **বাংলায়:** **সাবধান, নিচে সমাধান আছে!** প্রতিটি অনুশীলনী আগে নিজে লিখে রান করো; অনেকক্ষণ আটকে থাকলে তবেই সমাধান দেখো। নিজে চেষ্টা করার সময়ই সবচেয়ে বেশি শেখা হয়। তোমার উত্তর হুবহু আমার মতো হতে হবে না: ভেরিয়েবলের নাম বা লেআউট একটু আলাদা হলে সমস্যা নেই, যুক্তি আর ফলাফল ঠিক থাকলেই হলো।

---

## Exercise 1: Video Length Converter ⭐

```java
public class Exercise1 {
    public static void main(String[] args) {

        int totalSeconds = 3725;

        int hours = totalSeconds / 3600;            // 3600 seconds in an hour -> 1
        int minutes = (totalSeconds % 3600) / 60;   // what's left after the hours, in minutes -> 2
        int seconds = totalSeconds % 60;            // what's left after the minutes -> 5

        String evenOrOdd = totalSeconds % 2 == 0 ? "even" : "odd";

        System.out.println("Video length : " + totalSeconds + " seconds");
        System.out.println("Converted    : " + hours + " h " + minutes + " min " + seconds + " s");
        System.out.println("Even or odd? : " + evenOrOdd);
    }
}
```

**Output**

```
Video length : 3725 seconds
Converted    : 1 h 2 min 5 s
Even or odd? : odd
```

With `totalSeconds = 86399`:

```
Video length : 86399 seconds
Converted    : 23 h 59 min 59 s
Even or odd? : odd
```

**Key idea.** `/` counts the **full** units and `%` gives what's **left over**. `3725 % 3600` is `125` seconds left after one full hour, and `125 / 60` is `2` full minutes. For the seconds, `3725 % 60` works directly, because full hours are also full minutes.

**Alternative:** some people first convert everything to minutes: `int totalMinutes = totalSeconds / 60;` then `hours = totalMinutes / 60;` and `minutes = totalMinutes % 60;`. Both give the same answer.

> **বাংলায়:** `/` গোনে কয়টা **পুরো** একক হলো, আর `%` দেয় **বাকি** অংশ। `3725 % 3600` মানে এক ঘণ্টা বাদ দিয়ে বাকি `125` সেকেন্ড, আর `125 / 60` মানে `2` পুরো মিনিট। সেকেন্ডের জন্য সরাসরি `3725 % 60` লিখলেই চলে, কারণ পুরো ঘণ্টাগুলোও তো পুরো মিনিট। বিকল্প উপায়: আগে সব মিনিটে রূপান্তর করো (`totalSeconds / 60`), তারপর সেটাকে `/ 60` আর `% 60` দিয়ে ঘণ্টা-মিনিটে ভাঙো; ফলাফল একই।

---

## Exercise 2: Predict the Output ⭐

```java
/*
 Prediction and explanation, line by line:
 7 5 7         b = a++ gives b the OLD 5 (a becomes 6); c = ++a makes a 7 FIRST, so c is 7
 1             10 -> 15 -> 12 -> 24 -> 24/5 = 4 (int division) -> 4 % 3 = 1
 Sum: 46       text comes first, so 4 and 6 are JOINED, not added
 10 is the sum numbers come first, so 4 + 6 = 10 is added BEFORE the text is joined
 18            20 / 5 = 4, then 4 * 2 = 8 (left to right), then 10 + 8 = 18
 5             17 % 5 = 2 and 17 / 5 = 3, then 2 + 3 = 5
 true          5 > 3 is true, so || skips the right side: 10 / zero never runs, no crash
 false         !(7 > 3) is false, so && is false (and skips 2 < 4)
*/
public class Exercise2 {
    public static void main(String[] args) {
        int a = 5;
        int b = a++;
        int c = ++a;
        System.out.println(a + " " + b + " " + c);
        int x = 10;
        x += 5;
        x -= 3;
        x *= 2;
        x /= 5;
        x %= 3;
        System.out.println(x);
        System.out.println("Sum: " + 4 + 6);
        System.out.println(4 + 6 + " is the sum");
        System.out.println(10 + 20 / 5 * 2);
        System.out.println(17 % 5 + 17 / 5);
        int zero = 0;
        boolean safe = 5 > 3 || 10 / zero == 1;
        System.out.println(safe);
        System.out.println(!(7 > 3) && 2 < 4);
    }
}
```

**Output**

```
7 5 7
1
Sum: 46
10 is the sum
18
5
true
false
```

**Key idea.** This exercise tests the four biggest traps of the topic: postfix vs prefix, integer division inside `/=`, the left-to-right `+` with text, and short-circuiting. If you predicted a crash on the `10 / zero` line, re-read section 4.5: because the left side of `||` is already `true`, Java never evaluates the right side.

> **বাংলায়:** এই অনুশীলনী টপিকের চারটি বড় ফাঁদ যাচাই করে: postfix বনাম prefix, `/=`-এর ভেতরে পূর্ণসংখ্যার ভাগ (`24 / 5` হলো `4`), লেখার সাথে বাম-থেকে-ডান `+`, আর short-circuit। `10 / zero` লাইনে crash হবে ভেবে থাকলে README-র ৪.৫ অংশ আবার পড়ো: `||`-এর বাম পাশ আগেই `true`, তাই জাভা ডান পাশ হিসাবই করে না।

---

## Exercise 3: Scholarship Eligibility ⭐⭐

```java
import java.util.Scanner;

public class Exercise3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter CGPA: ");
        double cgpa = input.nextDouble();
        System.out.print("Enter attendance (%): ");
        int attendance = input.nextInt();
        System.out.print("Enter monthly family income: ");
        int familyIncome = input.nextInt();

        // Each rule is one boolean expression: no if statements needed
        boolean merit = cgpa >= 3.75 && attendance >= 80;
        boolean needBased = cgpa >= 3.00 && familyIncome <= 25000 && attendance >= 75;
        boolean eligible = merit || needBased;

        // Nested ternary: check merit first, because it gives the bigger waiver
        int waiver = merit ? 50 : (needBased ? 25 : 0);
        String result = eligible ? "Congratulations! You are eligible." : "Sorry, not eligible this time.";

        System.out.println();
        System.out.println("Merit scholarship? : " + merit);
        System.out.println("Need-based?        : " + needBased);
        System.out.println("Eligible?          : " + eligible);
        System.out.println("Tuition waiver     : " + waiver + "%");
        System.out.println("Result             : " + result);

        input.close();
    }
}
```

**Output** (three runs; the numbers after the prompts are what you type)

```
Enter CGPA: 3.80
Enter attendance (%): 85
Enter monthly family income: 60000

Merit scholarship? : true
Need-based?        : false
Eligible?          : true
Tuition waiver     : 50%
Result             : Congratulations! You are eligible.
```

```
Enter CGPA: 3.20
Enter attendance (%): 78
Enter monthly family income: 18000

Merit scholarship? : false
Need-based?        : true
Eligible?          : true
Tuition waiver     : 25%
Result             : Congratulations! You are eligible.
```

```
Enter CGPA: 3.90
Enter attendance (%): 70
Enter monthly family income: 15000

Merit scholarship? : false
Need-based?        : false
Eligible?          : false
Tuition waiver     : 0%
Result             : Sorry, not eligible this time.
```

**Key idea.** Each rule from the problem became exactly one `boolean` expression: "and" became `&&`, "or" became `||`, "at least" became `>=`, "at most" became `<=`. Giving each rule a **name** (`merit`, `needBased`) makes the final line `merit || needBased` read like plain English. The third student shows why `&&` matters: a CGPA of 3.90 isn't enough when the attendance part is `false`.

In the nested ternary, the order matters: we test `merit` first because it gives the bigger waiver. A student who qualifies for both gets 50%, not 25%.

> **বাংলায়:** প্রশ্নের প্রতিটি নিয়ম ঠিক একটি করে `boolean` expression হয়েছে: "এবং" হয়েছে `&&`, "অথবা" হয়েছে `||`, "অন্তত" হয়েছে `>=`, আর "সর্বোচ্চ" হয়েছে `<=`। প্রতিটি নিয়মের একটি **নাম** দেওয়ায় (`merit`, `needBased`) শেষ লাইন `merit || needBased` সাধারণ ইংরেজির মতো পড়া যায়। তৃতীয় স্টুডেন্ট দেখায় `&&` কেন গুরুত্বপূর্ণ: উপস্থিতির অংশ `false` হলে 3.90 CGPA-ও যথেষ্ট নয়। Nested ternary-তে ক্রম গুরুত্বপূর্ণ: আগে `merit` যাচাই করা হয়েছে কারণ এতে ছাড় বেশি, তাই দুটিতেই যোগ্য স্টুডেন্ট পায় 50%, 25% নয়।

---

## Exercise 4: ATM Note Breakdown ⭐⭐

```java
public class Exercise4 {
    public static void main(String[] args) {

        int amount = 2780;
        boolean canDispense = amount % 10 == 0;     // the ATM has no notes smaller than 10

        int remaining = amount;                     // keep the original amount for printing

        int thousands = remaining / 1000;           // how many 1000-taka notes fit
        remaining %= 1000;                          // what's left: remaining = remaining % 1000
        int fiveHundreds = remaining / 500;
        remaining %= 500;
        int hundreds = remaining / 100;
        remaining %= 100;
        int fifties = remaining / 50;
        remaining %= 50;
        int twenties = remaining / 20;
        remaining %= 20;
        int tens = remaining / 10;
        remaining %= 10;

        int totalNotes = thousands + fiveHundreds + hundreds + fifties + twenties + tens;

        System.out.println("Amount        : " + amount + " taka");
        System.out.println("Can dispense? : " + canDispense);
        System.out.println("1000 x " + thousands);
        System.out.println(" 500 x " + fiveHundreds);
        System.out.println(" 100 x " + hundreds);
        System.out.println("  50 x " + fifties);
        System.out.println("  20 x " + twenties);
        System.out.println("  10 x " + tens);
        System.out.println("Total notes   : " + totalNotes);
    }
}
```

**Output**

```
Amount        : 2780 taka
Can dispense? : true
1000 x 2
 500 x 1
 100 x 2
  50 x 1
  20 x 1
  10 x 1
Total notes   : 8
```

With `amount = 1990` (the bonus):

```
Amount        : 1990 taka
Can dispense? : true
1000 x 1
 500 x 1
 100 x 4
  50 x 1
  20 x 2
  10 x 0
Total notes   : 9
```

**Key idea.** The same two-step pattern repeats for every note: `/` asks "how many of these notes fit?", and `%=` keeps only what is still left to pay. We work on a **copy** (`remaining`) so the original `amount` is still available for printing. The last `remaining %= 10;` isn't strictly needed, but after it `remaining` holds whatever the ATM *couldn't* pay: try `2785` and you'll see `Can dispense? : false`, because 5 taka would be left over.

For the bonus, add `import java.util.Scanner;` at the top and replace the first line of `main` with `Scanner input = new Scanner(System.in);`, a prompt, and `int amount = input.nextInt();`. Once you know loops (05-Loops) and arrays (06-Arrays), you can store the notes in an array `{1000, 500, 100, 50, 20, 10}` and replace the six repeated pairs of lines with one loop.

> **বাংলায়:** প্রতিটি নোটের জন্য একই দুই ধাপের প্যাটার্ন: `/` জিজ্ঞেস করে "এই নোট কয়টা ধরবে?", আর `%=` শুধু বাকি টাকাটা রেখে দেয়। আমরা একটি **কপি** (`remaining`) নিয়ে কাজ করেছি, যাতে আসল `amount` প্রিন্টের জন্য অক্ষত থাকে। শেষের `remaining %= 10;` আবশ্যক নয়, তবে এর পরে `remaining`-এ থাকে সেই টাকা যা ATM দিতে **পারেনি**; `2785` দিয়ে চালালে দেখবে `Can dispense? : false`, কারণ ৫ টাকা বাকি থেকে যায়। বোনাসের জন্য ফাইলের শুরুতে `import java.util.Scanner;` লিখে `Scanner` দিয়ে `amount` পড়ো। লুপ আর array শেখার পর নোটগুলো একটি array-তে রেখে ছয় জোড়া লাইনের বদলে একটি লুপ লিখতে পারবে।

---

## Exercise 5: PIN Code Analyzer ⭐⭐⭐

```java
import java.util.Scanner;

public class Exercise5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a 4-digit PIN: ");
        int pin = input.nextInt();

        boolean isFourDigits = pin >= 1000 && pin <= 9999;

        // Peel off the digits with / and %
        int d1 = pin / 1000;            // 4729 / 1000 = 4
        int d2 = pin / 100 % 10;        // 4729 / 100 = 47,  47 % 10 = 7
        int d3 = pin / 10 % 10;         // 4729 / 10 = 472, 472 % 10 = 2
        int d4 = pin % 10;              // 4729 % 10 = 9

        int digitSum = d1 + d2 + d3 + d4;
        int reversed = d4 * 1000 + d3 * 100 + d2 * 10 + d1;

        boolean isPalindrome = pin == reversed;
        boolean allSame = d1 == d2 && d2 == d3 && d3 == d4;
        boolean isSequence = d2 == d1 + 1 && d3 == d2 + 1 && d4 == d3 + 1;
        boolean isWeak = allSame || isPalindrome || isSequence;

        System.out.println();
        System.out.println("Valid 4-digit PIN? : " + isFourDigits);
        System.out.println("Digits             : " + d1 + " " + d2 + " " + d3 + " " + d4);
        System.out.println("Sum of digits      : " + digitSum + " (" + (digitSum % 2 == 0 ? "even" : "odd") + ")");
        System.out.println("Reversed           : " + reversed);
        System.out.println("Palindrome?        : " + isPalindrome);
        System.out.println("Strength           : " + (isWeak ? "WEAK, choose another PIN" : "OK"));

        input.close();
    }
}

// What happens with 0123?
// nextInt() reads it as the NUMBER 123: the leading 0 disappears, just like
// a phone number stored in an int. So isFourDigits is false. Real apps store
// PINs as Strings (or char arrays) for exactly this reason.
```

**Output** (four runs; the number after the prompt is what you type)

```
Enter a 4-digit PIN: 4729

Valid 4-digit PIN? : true
Digits             : 4 7 2 9
Sum of digits      : 22 (even)
Reversed           : 9274
Palindrome?        : false
Strength           : OK
```

```
Enter a 4-digit PIN: 1221

Valid 4-digit PIN? : true
Digits             : 1 2 2 1
Sum of digits      : 6 (even)
Reversed           : 1221
Palindrome?        : true
Strength           : WEAK, choose another PIN
```

```
Enter a 4-digit PIN: 1234

Valid 4-digit PIN? : true
Digits             : 1 2 3 4
Sum of digits      : 10 (even)
Reversed           : 4321
Palindrome?        : false
Strength           : WEAK, choose another PIN
```

```
Enter a 4-digit PIN: 0123

Valid 4-digit PIN? : false
Digits             : 0 1 2 3
Sum of digits      : 6 (even)
Reversed           : 3210
Palindrome?        : false
Strength           : WEAK, choose another PIN
```

**Key idea.** `pin / 100 % 10` is a classic trick: dividing by 100 **removes** the last two digits (`4729` → `47`), and `% 10` **keeps** only the last digit of what's left (`7`). Because `/` and `%` are on the same precedence level, Java does them left to right, so no brackets are needed. Building `reversed` is the opposite: each digit is multiplied by its new place value and added up.

Notice the brackets in `(digitSum % 2 == 0 ? "even" : "odd")` and `(isWeak ? … : "OK")` inside the `println`: without them, `+` would join the text with `digitSum % 2` before the comparison, and the code wouldn't compile.

Without `if`, the program can't *stop* when the PIN is invalid; it just reports `false` and carries on. In 04-Conditions you'll learn to print an error and skip the rest.

> **বাংলায়:** `pin / 100 % 10` একটি পরিচিত কৌশল: ১০০ দিয়ে ভাগ করলে শেষ দুই অঙ্ক **বাদ** যায় (`4729` থেকে `47`), আর `% 10` বাকি সংখ্যার শুধু শেষ অঙ্কটা **রাখে** (`7`)। `/` আর `%` একই precedence-এর, তাই বাম থেকে ডানে হিসাব হয়, ব্র্যাকেট লাগে না। উল্টো সংখ্যা বানানো ঠিক বিপরীত কাজ: প্রতিটি অঙ্ককে তার নতুন স্থানীয় মান দিয়ে গুণ করে যোগ করা। `println`-এর ভেতরের ternary-গুলো ব্র্যাকেটে রাখা হয়েছে; না রাখলে `+` আগে লেখা জোড়া লাগাত আর কোড কম্পাইলই হতো না।
>
> `0123` দিলে `nextInt()` সেটাকে সংখ্যা `123` হিসেবে পড়ে; শুরুর `0` হারিয়ে যায়, ঠিক `int`-এ রাখা ফোন নম্বরের মতো। তাই `isFourDigits` হয় `false`। এজন্যই আসল অ্যাপ PIN-কে `String` হিসেবে রাখে। আর `if` ছাড়া প্রোগ্রাম ভুল PIN পেলে থামতে পারে না, শুধু `false` জানিয়ে চলতে থাকে; পরের টপিকে (Conditions) শিখবে কীভাবে error দেখিয়ে বাকি অংশ বাদ দিতে হয়।
