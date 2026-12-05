# 05 · Loops: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Loops exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও, যা এই ফোল্ডারের অন্য কোনো ফাইলে আগে থেকে ব্যবহার হয়নি। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Countdown and Sum ⭐ (Easy)

Write one program that does all three parts:

1. With a **`for`** loop, count down from 10 to 1 (one number per line), then print `Liftoff!`.
2. With a **`while`** loop, add up the whole numbers from 1 to 100 and print:
   ```
   Sum of 1 to 100 = 5050
   ```
3. With any loop, print the odd numbers from 1 to 19 **on one line**:
   ```
   1 3 5 7 9 11 13 15 17 19
   ```

> **বাংলায়:** একটি প্রোগ্রামে তিনটি কাজ করো। (১) **`for`** লুপ দিয়ে ১০ থেকে ১ পর্যন্ত উল্টো দিকে গোনো (প্রতি লাইনে একটি সংখ্যা), তারপর `Liftoff!` প্রিন্ট করো। (২) **`while`** লুপ দিয়ে ১ থেকে ১০০ পর্যন্ত সব পূর্ণসংখ্যা যোগ করে যোগফল প্রিন্ট করো (উত্তর 5050 হওয়া উচিত)। (৩) যেকোনো লুপ দিয়ে ১ থেকে ১৯ পর্যন্ত বিজোড় সংখ্যাগুলো **এক লাইনে** প্রিন্ট করো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program has **5 bugs**. Three of them stop it from compiling. The other two compile fine but give the **wrong result** when you run it (one of them never stops: press **Ctrl + C**). Copy it into `Exercise2.java`, find and fix every bug, and add a comment next to each fix saying what was wrong.

```java
public class Exercise2 {
    public static void main(String[] args) {
        // Part 1 goal: print "Day 1" to "Day 7", then the total 1 + 2 + ... + 7 = 28
        int total;
        for (int day = 1; day < 7; day++); {
            System.out.println("Day " + day);
            total = total + day;
        }
        System.out.println("Total = " + total);

        // Part 2 goal: print the even numbers 2 4 6 8 10 on one line
        for (int i = 2; i <= 10; i + 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Part 3 goal: count down 5, 4, 3, 2, 1, then print "Go!"
        int n = 5;
        while (n > 0) {
            System.out.println(n);
        }
        System.out.println("Go!");
    }
}
```

**Tip:** the compiler won't show all the errors at once. Fix what it reports, compile again, and repeat. When it finally compiles, check the output carefully against the goals in the comments.

> **বাংলায়:** এই প্রোগ্রামে **৫টি বাগ** আছে। তিনটির কারণে কোড কম্পাইলই হবে না। বাকি দুটি ঠিকঠাক কম্পাইল হবে, কিন্তু রান করলে **ভুল ফলাফল** দেবে (একটি কখনো থামবেই না, তখন **Ctrl + C** চাপো)। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি বাগ খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। কম্পাইলার সব error একবারে দেখাবে না; ঠিক করো, আবার কম্পাইল করো। কম্পাইল হয়ে গেলে কমেন্টে লেখা লক্ষ্যের সাথে আউটপুট ভালো করে মিলিয়ে দেখো।

---

## Exercise 3: Shopping Cart Total ⭐⭐ (Medium)

You're building the checkout of an online shop. Use a `Scanner` to read item prices **one at a time** until the user types `0`.

1. Use a `while` loop. `0` means "I'm finished" (it is not an item).
2. If the user types a **negative** price, print `Invalid price, skipped.` and use **`continue`** to ignore it.
3. After the loop, print the number of items, the total, and the most expensive item.
4. If the total is **5000 or more**, give a 10% discount and print the discount and the payable amount. Otherwise, the payable amount is just the total.

Sample run (the numbers after `Price:` are typed by the user):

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

**Hint:** be careful with `continue` in a `while` loop. Make sure the next price is read **before** you jump back to the condition, or the loop will never end.

> **বাংলায়:** একটি অনলাইন শপের চেকআউট বানাও। `Scanner` দিয়ে একটা একটা করে পণ্যের দাম পড়ো, যতক্ষণ না ইউজার `0` লেখে (`0` মানে "শেষ", এটা কোনো পণ্য নয়)। ঋণাত্মক দাম দিলে `Invalid price, skipped.` প্রিন্ট করে **`continue`** দিয়ে বাদ দাও। লুপ শেষে পণ্যের সংখ্যা, মোট দাম আর সবচেয়ে দামি পণ্যের দাম প্রিন্ট করো। মোট ৫০০০ বা তার বেশি হলে ১০% ছাড় দিয়ে ছাড়ের পরিমাণ আর পরিশোধযোগ্য টাকা দেখাও। সাবধান: `while` লুপে `continue` দেওয়ার **আগে** পরের দামটা পড়ে নিতে হবে, নইলে লুপ কখনো শেষ হবে না।

---

## Exercise 4: Pattern Printer ⭐⭐ (Medium)

Use **nested loops** to print these three patterns. Store the size in one variable, `int n = 5;`. If you change `n` to `4` or `7`, every pattern must change size automatically.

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

**Hint:** for each pattern, first make a small table: row number → what is printed on that row. For Pattern C, ask: "Is this position on the border (first row, last row, first column or last column)?"

> **বাংলায়:** **নেস্টেড লুপ** দিয়ে ওপরের তিনটি প্যাটার্ন প্রিন্ট করো। সাইজ একটি ভেরিয়েবলে রাখো: `int n = 5;`। `n`-এর মান `4` বা `7` করে দিলে প্রতিটি প্যাটার্নের সাইজ নিজে থেকেই বদলে যেতে হবে। কৌশল: প্রতিটি প্যাটার্নের জন্য আগে একটা ছোট টেবিল বানাও, কোন সারিতে কী প্রিন্ট হবে। Pattern C-এর জন্য নিজেকে জিজ্ঞেস করো: "এই ঘরটা কি সীমানায় (প্রথম সারি, শেষ সারি, প্রথম কলাম বা শেষ কলাম)?"

---

## Exercise 5: The Full Guessing Game ⭐⭐⭐ (Challenging)

Upgrade your **GuessTheNumber** game into a complete game:

1. The computer picks a secret number from 1 to 100 with `Math.random()`.
2. The player has **at most 7 attempts**. After each wrong guess, print `Too high!` or `Too low!` and how many attempts are left.
3. If the player types a number outside 1 to 100, print a warning. That guess must **not** count as an attempt (use `continue`).
4. On a correct guess, print the number of attempts and stop the guessing loop (use `break`).
5. If all 7 attempts are used up, print `Out of attempts! The number was X.`
6. Then ask `Play again? (y/n):`. Keep playing new games while the answer is `y` (use an outer `do-while`).
7. When the player stops, print how many games they played and how many they won.

Sample run (your numbers will be different, because the secret is random):

```
=== Guess the Number ===

I'm thinking of a number from 1 to 100.
You have 7 attempts.
Guess: 150
Please enter a number from 1 to 100 (not counted).
Guess: 50
Too high! Attempts left: 6
Guess: 25
Too low! Attempts left: 5
...
Guess: 46
Too low! Attempts left: 2
Guess: 48
Correct! You got it in 6 attempts.
Play again? (y/n): n

Games played: 1
Games won   : 1
Bye!
```

**Hints:** to read `y` or `n`, use `String answer = input.next();` and compare with `answer.equals("y")` (not `==`). Declare `answer` **before** the `do`, because the `while` condition needs it.

> **বাংলায়:** তোমার **GuessTheNumber** গেমটাকে একটি পূর্ণাঙ্গ গেমে পরিণত করো। কম্পিউটার `Math.random()` দিয়ে ১ থেকে ১০০-এর মধ্যে একটি গোপন সংখ্যা বাছবে। প্লেয়ার **সর্বোচ্চ ৭ বার** চেষ্টা করতে পারবে; প্রতিটি ভুল অনুমানের পর `Too high!` বা `Too low!` আর কয়টা চেষ্টা বাকি আছে দেখাবে। ১ থেকে ১০০-এর বাইরের সংখ্যা দিলে সতর্কবার্তা দেখাবে, আর সেটা চেষ্টা হিসেবে গোনা হবে না (`continue`)। সঠিক অনুমান হলে কয়বারে পেল দেখিয়ে লুপ থামাবে (`break`)। ৭টি চেষ্টাই শেষ হয়ে গেলে গোপন সংখ্যাটি জানিয়ে দেবে। তারপর জিজ্ঞেস করবে `Play again? (y/n):`; উত্তর `y` হলে নতুন গেম শুরু হবে (বাইরে একটি `do-while`)। শেষে মোট কয়টা গেম খেলা হলো আর কয়টায় জিতল দেখাবে। `y`/`n` পড়তে `input.next()` ব্যবহার করো আর তুলনা করো `answer.equals("y")` দিয়ে (`==` দিয়ে নয়)। `answer` ভেরিয়েবলটা `do`-এর **আগে** ডিক্লেয়ার করো, কারণ `while`-এর শর্তে এটা লাগবে।
