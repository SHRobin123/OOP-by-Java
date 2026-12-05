# 05 · Loops: Solutions

⚠️ **Spoiler warning.** These are complete solutions. Attempt each exercise on your own **first**, even if your code doesn't fully work yet. Struggling with a problem is where most of the learning happens. Then compare: your solution can be different and still be correct.

> **বাংলায়:** ⚠️ **সতর্কতা:** এখানে পূর্ণ সমাধান দেওয়া আছে। প্রতিটি অনুশীলনী **আগে** নিজে চেষ্টা করো, তোমার কোড পুরোপুরি কাজ না করলেও। সমস্যা নিয়ে নিজে লড়াই করার সময়ই সবচেয়ে বেশি শেখা হয়। তারপর মিলিয়ে দেখো: তোমার সমাধান আলাদা হয়েও সঠিক হতে পারে।

---

## Exercise 1: Countdown and Sum

```java
public class Exercise1 {

    public static void main(String[] args) {

        // Part 1: for loop counting DOWN (start at 10, keep going while >= 1, subtract 1)
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
        System.out.println("Liftoff!");
        System.out.println();

        // Part 2: while loop that adds 1 + 2 + ... + 100
        int number = 1;
        int sum = 0;                 // the running total starts at 0
        while (number <= 100) {
            sum = sum + number;      // add the current number to the total
            number++;                // move to the next number (don't forget this!)
        }
        System.out.println("Sum of 1 to 100 = " + sum);
        System.out.println();

        // Part 3: odd numbers from 1 to 19 on ONE line
        for (int odd = 1; odd <= 19; odd = odd + 2) {
            System.out.print(odd + " ");     // print, not println: stay on the same line
        }
        System.out.println();                // finish the line
    }
}
```

**Output:**

```
10
9
8
7
6
5
4
3
2
1
Liftoff!

Sum of 1 to 100 = 5050

1 3 5 7 9 11 13 15 17 19 
```

**Key idea:** a countdown is a normal `for` loop with the three parts reversed: start high (`i = 10`), keep going while `i >= 1`, and go down (`i--`). The sum uses the **accumulator pattern**: `sum` starts at `0` *before* the loop and grows inside it. For odd numbers, start at 1 and jump by 2.

**Another way:** Part 3 can also loop over every number from 1 to 19 and print only the odd ones with `if (i % 2 != 0)`. Jumping by 2 is shorter and does half the work.

> **বাংলায়:** উল্টো দিকে গোনা আসলে সাধারণ `for` লুপই, শুধু তিনটি অংশ উল্টো: বড় সংখ্যা থেকে শুরু (`i = 10`), `i >= 1` যতক্ষণ সত্য ততক্ষণ চলবে, আর প্রতিবার কমবে (`i--`)। যোগফলের জন্য **accumulator প্যাটার্ন**: লুপের *আগে* `sum = 0`, তারপর লুপের ভেতরে প্রতিটি সংখ্যা যোগ। বিজোড় সংখ্যার জন্য ১ থেকে শুরু করে ২ করে লাফাও। চাইলে ১ থেকে ১৯ পর্যন্ত সব সংখ্যায় গিয়ে `if (i % 2 != 0)` দিয়ে শুধু বিজোড়গুলো প্রিন্ট করতে পারো, তবে ২ করে লাফানো ছোট আর অর্ধেক কাজে হয়।

---

## Exercise 2: Find and Fix the Bugs

```java
public class Exercise2 {
    public static void main(String[] args) {
        // Part 1 goal: print "Day 1" to "Day 7", then the total 1 + 2 + ... + 7 = 28
        int total = 0;                                // Fix 1: total must start at 0 before we add to it
        for (int day = 1; day <= 7; day++) {          // Fix 2: removed the ';' after for(...)
                                                      // Fix 3: < 7 stopped at 6 (off-by-one), so use <= 7
            System.out.println("Day " + day);
            total = total + day;
        }
        System.out.println("Total = " + total);

        // Part 2 goal: print the even numbers 2 4 6 8 10 on one line
        for (int i = 2; i <= 10; i = i + 2) {         // Fix 4: "i + 2" calculates but never stores; use i = i + 2
            System.out.print(i + " ");
        }
        System.out.println();

        // Part 3 goal: count down 5, 4, 3, 2, 1, then print "Go!"
        int n = 5;
        while (n > 0) {
            System.out.println(n);
            n--;                                      // Fix 5: n never changed, so the loop never ended
        }
        System.out.println("Go!");
    }
}
```

**Output:**

```
Day 1
Day 2
Day 3
Day 4
Day 5
Day 6
Day 7
Total = 28
2 4 6 8 10 
5
4
3
2
1
Go!
```

**What the compiler reports along the way** (real messages, one round at a time):

| Round | Compiler says | Bug |
|---|---|---|
| 1 | `Exercise2.java:12: error: not a statement` (pointing at `i + 2`) | Fix 4 |
| 2 | `Exercise2.java:6: error: cannot find symbol … symbol: variable day` (twice) | Fix 2: the `;` ended the loop, so `day` doesn't exist in the `{ }` block |
| 3 | `Exercise2.java:7: error: variable total might not have been initialized` (twice) | Fix 1 |
| run | Prints `Day 1` … `Day 6` and `Total = 21` | Fix 3: off-by-one |
| run | Prints `5` again and again, forever | Fix 5: infinite loop |

**Key idea:** the last two bugs are **logic errors**: the compiler is happy, but the output is wrong. That's why you must always compare the output with what the program was *supposed* to do. A good check for any loop: "What happens in the first round? In the last round? What changes each round so it can end?"

> **বাংলায়:** প্রথম তিনটি বাগ কম্পাইলার ধরে ফেলে, তবে একসাথে নয়, ধাপে ধাপে: আগে `i + 2` (মান হিসাব হয় কিন্তু কোথাও জমা হয় না), তারপর `for`-এর পরের `;` (লুপ ওখানেই শেষ, তাই `{ }`-এর ভেতরে `day` আর নেই), তারপর `total`-এর শুরুর মান না থাকা। শেষ দুটি বাগ **লজিক এরর**: কম্পাইলার কিছু বলে না, কিন্তু আউটপুট ভুল। `< 7` দিলে ৭ নম্বর দিন বাদ পড়ে (off-by-one, তাই টোটাল 21), আর `n--` না থাকায় `5` অনন্তকাল প্রিন্ট হতে থাকে। তাই সবসময় আউটপুটকে প্রোগ্রামের লক্ষ্যের সাথে মিলিয়ে দেখবে। যেকোনো লুপের জন্য তিনটি প্রশ্ন: প্রথম রাউন্ডে কী হয়? শেষ রাউন্ডে কী হয়? প্রতি রাউন্ডে কী বদলায়, যাতে লুপ শেষ হতে পারে?

---

## Exercise 3: Shopping Cart Total

```java
import java.util.Scanner;

public class Exercise3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int itemCount = 0;
        double total = 0.0;
        double mostExpensive = 0.0;

        System.out.println("Enter the price of each item. Type 0 to finish.");

        System.out.print("Price: ");
        double price = input.nextDouble();     // read the FIRST price before the loop

        while (price != 0) {                   // 0 is the "sentinel": it means stop
            if (price < 0) {
                System.out.println("Invalid price, skipped.");
                System.out.print("Price: ");
                price = input.nextDouble();    // read the next price BEFORE continue,
                continue;                      // otherwise the loop would never end
            }

            itemCount++;
            total = total + price;
            if (price > mostExpensive) {
                mostExpensive = price;         // remember the biggest price so far
            }

            System.out.print("Price: ");
            price = input.nextDouble();        // read the next price for the next round
        }

        System.out.println();
        System.out.println("----- Cart Summary -----");
        System.out.println("Items          : " + itemCount);
        System.out.println("Total          : " + total);
        System.out.println("Most expensive : " + mostExpensive);

        if (total >= 5000) {
            double discount = total * 0.10;
            System.out.println("Discount (10%) : " + discount);
            System.out.println("Payable        : " + (total - discount));
        } else {
            System.out.println("Payable        : " + total);
        }

        input.close();
    }
}
```

**Output** (run 1; the numbers after `Price:` were typed by the user):

```
Enter the price of each item. Type 0 to finish.
Price: 1200
Price: 850
Price: -50
Invalid price, skipped.
Price: 3500
Price: 0

----- Cart Summary -----
Items          : 3
Total          : 5550.0
Most expensive : 3500.0
Discount (10%) : 555.0
Payable        : 4995.0
```

**Output** (run 2, a small order with no discount):

```
Enter the price of each item. Type 0 to finish.
Price: 400
Price: 250
Price: 0

----- Cart Summary -----
Items          : 2
Total          : 650.0
Most expensive : 400.0
Payable        : 650.0
```

**Key idea:** this is a **sentinel-controlled loop**: a special value (`0`) means "stop". We read the first price *before* the loop, so the condition has something to check, and read the next price at the *end* of every round. The `continue` trap: `continue` jumps straight back to the condition, so if we didn't read a new price first, `price` would still be `-50` and the loop would print "Invalid price" forever.

`mostExpensive` starts at `0.0`. That's safe here because every valid price is positive, so the first real price always replaces it.

**Another way:** use `while (true)`, read the price at the top of the body, and `break` when it's `0`. Then you only need one `nextDouble()` line, and `continue` is safe because the next price is read at the top.

> **বাংলায়:** এটা **sentinel-controlled loop**: একটি বিশেষ মান (`0`) মানে "থামো"। প্রথম দামটা লুপের *আগেই* পড়া হয়, যাতে শর্তে যাচাই করার মতো কিছু থাকে, আর প্রতিটি রাউন্ডের *শেষে* পরের দাম পড়া হয়। `continue`-এর ফাঁদ: `continue` সরাসরি শর্তে ফিরে যায়, তাই আগে নতুন দাম না পড়লে `price` থেকে যেত `-50`, আর "Invalid price" অনন্তকাল প্রিন্ট হতো। `mostExpensive` শুরু হয় `0.0` থেকে; এখানে এটা নিরাপদ, কারণ সব সঠিক দামই ধনাত্মক। বিকল্প উপায়: `while (true)` লিখে বডির শুরুতে দাম পড়ো, আর `0` হলে `break` করো। তখন `nextDouble()` একবারই লিখতে হয়, আর `continue`-ও নিরাপদ।

---

## Exercise 4: Pattern Printer

```java
public class Exercise4 {

    public static void main(String[] args) {
        int n = 5;    // change this one number and every pattern changes size

        // Pattern A: row i prints the numbers 1 to i
        System.out.println("Pattern A");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");    // print j (the column), not i (the row)
            }
            System.out.println();
        }

        // Pattern B: row i prints (n - i + 1) stars: 5, 4, 3, 2, 1
        System.out.println("Pattern B");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Pattern C: hollow square
        // A star goes on the border: first/last row OR first/last column.
        // Everything else is a space.
        System.out.println("Pattern C");
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                if (row == 1 || row == n || col == 1 || col == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
```

**Output:**

```
Pattern A
1 
1 2 
1 2 3 
1 2 3 4 
1 2 3 4 5 
Pattern B
*****
****
***
**
*
Pattern C
*****
*   *
*   *
*   *
*****
```

**Key idea:** the row table gives you the formula for the inner loop.

| Row `i` | Pattern A prints | Pattern B stars |
|---|---|---|
| 1 | `1` | 5 |
| 2 | `1 2` | 4 |
| 5 | `1 2 3 4 5` | 1 |
| formula | `j` from 1 to `i` | `n - i + 1` |

In Pattern A, printing `i` instead of `j` would give `1`, `2 2`, `3 3 3`… a very common slip. Pattern C visits every position of an `n × n` grid and uses an `if` to decide: border → `*`, inside → space.

**Another way:** for Pattern B, let the outer loop count down: `for (int i = n; i >= 1; i--)` and print `i` stars on each row.

> **বাংলায়:** সারির টেবিলটাই ভেতরের লুপের সূত্র বলে দেয়। Pattern A-তে সারি `i`-তে ১ থেকে `i` পর্যন্ত সংখ্যা, তাই ভেতরের লুপে `j` প্রিন্ট করতে হবে; ভুল করে `i` প্রিন্ট করলে আসবে `1`, `2 2`, `3 3 3`, এটা খুব কমন ভুল। Pattern B-তে সারি `i`-তে `n - i + 1`টি স্টার। Pattern C-তে `n × n` গ্রিডের প্রতিটি ঘরে গিয়ে `if` দিয়ে ঠিক করা হয়: সীমানায় হলে `*`, ভেতরে হলে স্পেস। বিকল্প: Pattern B-তে বাইরের লুপ উল্টো দিকে চালাও (`for (int i = n; i >= 1; i--)`), আর প্রতি সারিতে `i`টি স্টার প্রিন্ট করো।

---

## Exercise 5: The Full Guessing Game

```java
import java.util.Scanner;

public class Exercise5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int MAX_ATTEMPTS = 7;
        int gamesPlayed = 0;
        int gamesWon = 0;
        String answer;

        System.out.println("=== Guess the Number ===");

        // OUTER loop: one round = one full game. Play at least once -> do-while.
        do {
            int secret = (int) (Math.random() * 100) + 1;   // 1 to 100
            int attempts = 0;
            boolean won = false;
            gamesPlayed++;

            System.out.println();
            System.out.println("I'm thinking of a number from 1 to 100.");
            System.out.println("You have " + MAX_ATTEMPTS + " attempts.");

            // INNER loop: the guesses of this game
            while (attempts < MAX_ATTEMPTS) {
                System.out.print("Guess: ");
                int guess = input.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Please enter a number from 1 to 100 (not counted).");
                    continue;                  // skip the rest; this guess is not counted
                }

                attempts++;

                if (guess > secret) {
                    System.out.println("Too high! Attempts left: " + (MAX_ATTEMPTS - attempts));
                } else if (guess < secret) {
                    System.out.println("Too low! Attempts left: " + (MAX_ATTEMPTS - attempts));
                } else {
                    System.out.println("Correct! You got it in " + attempts + " attempts.");
                    won = true;
                    break;                     // game over: leave the guessing loop
                }
            }

            if (won) {
                gamesWon++;
            } else {
                System.out.println("Out of attempts! The number was " + secret + ".");
            }

            System.out.print("Play again? (y/n): ");
            answer = input.next();             // declared before the loop: the condition needs it

        } while (answer.equals("y"));          // compare text with .equals(), not ==

        System.out.println();
        System.out.println("Games played: " + gamesPlayed);
        System.out.println("Games won   : " + gamesWon);
        System.out.println("Bye!");

        input.close();
    }
}
```

**Output** (a real run; the numbers after the prompts were typed by the user, and your secret numbers will be different):

```
=== Guess the Number ===

I'm thinking of a number from 1 to 100.
You have 7 attempts.
Guess: 150
Please enter a number from 1 to 100 (not counted).
Guess: 50
Too high! Attempts left: 6
Guess: 25
Too high! Attempts left: 5
Guess: 12
Too low! Attempts left: 4
Guess: 18
Too high! Attempts left: 3
Guess: 15
Too low! Attempts left: 2
Guess: 16
Too low! Attempts left: 1
Guess: 17
Correct! You got it in 7 attempts.
Play again? (y/n): y

I'm thinking of a number from 1 to 100.
You have 7 attempts.
Guess: 1
Too low! Attempts left: 6
Guess: 2
Too low! Attempts left: 5
Guess: 3
Too low! Attempts left: 4
Guess: 4
Too low! Attempts left: 3
Guess: 5
Too low! Attempts left: 2
Guess: 6
Too low! Attempts left: 1
Guess: 7
Too low! Attempts left: 0
Out of attempts! The number was 83.
Play again? (y/n): n

Games played: 2
Games won   : 1
Bye!
```

**Key idea:** two loops with two different jobs.

- The **outer `do-while`** is one complete game per round. It's a `do-while` because you always play at least one game.
- The **inner `while`** is the guesses inside one game. It stops for one of two reasons: the attempts run out (the condition becomes `false`) or the guess is correct (`break`). The `boolean won` remembers *which* reason it was, so we know whether to print "Out of attempts".
- `continue` skips an out-of-range guess **before** `attempts++`, so it isn't counted.
- `break` leaves only the **inner** loop; the outer game loop continues and asks "Play again?".
- A smart player never needs more than 7 guesses for 1 to 100: always guess the middle of the remaining range (like the demo player in `Main.java`), and the range halves every time: 100 → 50 → 25 → 12 → 6 → 3 → 1.

**Another way:** the inner loop can be a `for` loop, `for (int attempts = 1; attempts <= MAX_ATTEMPTS; attempts++)`. But then the invalid-guess rule is harder: `continue` would still run `attempts++`, so an invalid guess *would* be counted. The `while` loop with a manual `attempts++` avoids that.

> **বাংলায়:** এখানে দুটি লুপ, দুটির কাজ আলাদা। **বাইরের `do-while`**-এর প্রতিটি রাউন্ড মানে একটি পুরো গেম; অন্তত একটি গেম তো খেলা হবেই, তাই `do-while`। **ভেতরের `while`** একটি গেমের ভেতরের অনুমানগুলো চালায়। এটা দুই কারণে থামতে পারে: চেষ্টা শেষ হয়ে গেলে (শর্ত মিথ্যা), অথবা সঠিক অনুমান হলে (`break`)। `boolean won` মনে রাখে কোন কারণে থামল, যাতে বোঝা যায় "Out of attempts" দেখাতে হবে কি না। `continue` ভুল সীমার অনুমানকে `attempts++`-এর **আগেই** বাদ দেয়, তাই সেটা গোনা হয় না। `break` শুধু **ভেতরের** লুপ থেকে বের করে; বাইরের লুপ চলতে থাকে আর "Play again?" জিজ্ঞেস করে। মজার তথ্য: ১ থেকে ১০০-এর মধ্যে বুদ্ধিমান প্লেয়ারের কখনো ৭টির বেশি অনুমান লাগে না, যদি সে সবসময় বাকি সীমার মাঝখানটা বলে (`Main.java`-র ডেমো প্লেয়ারের মতো)। বিকল্প হিসেবে ভেতরে `for` লুপ লেখা যায়, কিন্তু তখন `continue` দিলেও `attempts++` চলে যাবে, ফলে ভুল সীমার অনুমানও গোনা হবে; `while` লুপে নিজে হাতে `attempts++` লেখায় এই সমস্যা হয় না।
