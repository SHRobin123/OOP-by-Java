# 02 · Data Types: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder.
- Try on your own first. If you're stuck, re-read the README before asking. Full solutions are in `Solutions.md`, but open it only after you've really tried.
- When you've finished, tell me **"I finished the Data Types exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও, যে নামে এই ফোল্ডারে আগে থেকে কোনো ফাইল নেই। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। পুরো সমাধান `Solutions.md`-তে আছে, কিন্তু সত্যিই চেষ্টা করার পরেই সেটা খুলবে। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Choose the Right Type ⭐ (Easy)

You're building the profile screen of a mobile banking app. Create one variable for each piece of information below. Pick the **best type** for each one and give it a **good camelCase name**.

| Information | Value |
|---|---|
| Customer's name | Tanvir Ahmed |
| Mobile number | 01712345678 |
| Age | 21 |
| Account balance | 15750.50 |
| Number of transactions this year | 342 |
| Total transactions ever made on the whole app | 12,000,000,000 |
| Is the account verified? | yes |
| Account type (`P` = personal, `A` = agent) | P |

Next to each variable, write a short comment explaining **why** you chose that type. Then print:

```
===== Customer Profile =====
Name              : ...
Mobile            : ...
Age               : ...
Balance           : ...
Transactions (yr) : ...
App total (ever)  : ...
Verified          : ...
Account type      : ...
```

**Hint:** two of these are traps. Think carefully about the mobile number and the app total.

> **বাংলায়:** তুমি একটি মোবাইল ব্যাংকিং অ্যাপের প্রোফাইল স্ক্রিন বানাচ্ছ। টেবিলের প্রতিটি তথ্যের জন্য একটি করে ভেরিয়েবল বানাও, সবচেয়ে উপযুক্ত টাইপ আর ভালো camelCase নাম বেছে নাও। প্রতিটি ভেরিয়েবলের পাশে কমেন্টে লেখো **কেন** ওই টাইপ নিলে। তারপর ওপরের ফরম্যাটে প্রিন্ট করো। ইঙ্গিত: এর মধ্যে দুটি ফাঁদ আছে; মোবাইল নম্বর আর অ্যাপের মোট লেনদেন নিয়ে ভালো করে ভাবো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program has **6 mistakes** and will not compile. Copy it into `Exercise2.java`, then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
public class Exercise2 {
    public static void main(String[] args) {
        String productName = 'USB Cable';
        long totalViews = 5000000000;
        float discount = 0.15;
        char size = "L";
        boolean isAvailable = 1;
        int price = 299.99;
        System.out.println(productName + " | " + totalViews + " views | "
                + discount + " off | size " + size + " | "
                + isAvailable + " | " + price);
    }
}
```

When everything is fixed, it should print exactly:

```
USB Cable | 5000000000 views | 0.15 off | size L | true | 299.99
```

**Tip:** the compiler won't show all 6 errors at once. Fix what it reports, compile again, and repeat.

> **বাংলায়:** এই প্রোগ্রামে **৬টি ভুল** আছে, তাই এটা কম্পাইল হবে না। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। সব ঠিক হলে ওপরের লাইনটি হুবহু প্রিন্ট হবে। কম্পাইলার সব error একবারে দেখাবে না, তাই ঠিক করো, আবার কম্পাইল করো।

---

## Exercise 3: Student Result Card ⭐⭐ (Medium)

A student took 4 courses. Each course is out of 100.

| Course | Marks |
|---|---|
| OOP | 78 |
| Discrete Math | 85 |
| Physics | 69 |
| English | 91 |

1. Store the student's name and the four marks in variables (marks are whole numbers).
2. Calculate the **total**.
3. Calculate the average **the wrong way** (`int / int`) and store it in an `int` called `wrongAverage`.
4. Calculate the **correct average** as a `double`, using a cast.
5. Calculate the **percentage** (total out of 400).
6. Turn the correct average into a whole number in two ways: once with an `(int)` cast and once with `Math.round()`.
7. Print a result card like this:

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

**Rule:** don't type `80.75`, `80` or `81` anywhere. Every number must be calculated from the marks.

> **বাংলায়:** একজন স্টুডেন্ট ৪টি কোর্স নিয়েছে, প্রতিটি ১০০ নম্বরের। নাম আর চারটি নম্বর ভেরিয়েবলে রাখো, মোট নম্বর বের করো। তারপর গড় বের করো দুইভাবে: একবার **ভুল উপায়ে** (`int / int`, ফলাফল `int`), আরেকবার cast ব্যবহার করে **সঠিক উপায়ে** (`double`)। মোট ৪০০-এর মধ্যে শতকরা হার বের করো। শেষে সঠিক গড়টিকে পূর্ণসংখ্যা বানাও দুইভাবে: `(int)` cast দিয়ে আর `Math.round()` দিয়ে। শর্ত: `80.75`, `80` বা `81` কোথাও নিজে লিখবে না; সব সংখ্যা নম্বরগুলো থেকে হিসাব করে আসতে হবে।

---

## Exercise 4: Predict the Output ⭐⭐ (Medium)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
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

1. Put your prediction as a comment at the top of `Exercise4.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Careful: at least half of these lines hide a trap. 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise4.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। সাবধান, অন্তত অর্ধেক লাইনে একটা করে ফাঁদ লুকিয়ে আছে!

---

## Exercise 5: Viral Video View Counter ⭐⭐⭐ (Challenging)

A video on a social media app goes viral and gets **350,000,000 views every day**. The developer stored the total in an `int`. Your job is to prove that this is a bug.

1. Store the daily views in an `int` called `dailyViews`.
2. Create **two** counters that both start at `0`: an `int intViews` and a `long longViews`.
3. Use a `for` loop for **days 1 to 10**. Each day, add `dailyViews` to **both** counters and print one line, for example:

```
Day 1: int = 350000000, long = 350000000
```

4. If the two counters are **different** on a day, add `  <-- overflow!` at the end of that day's line.
5. After the loop, print the **first** day on which the `int` counter went wrong (store it in a variable; don't just read it off the screen).
6. Answer these in comments at the bottom of your file:
   - Why does `intViews != longViews` compile, even though one is an `int` and the other a `long`?
   - Why is it the `int` counter that goes wrong and not the `long` one?

**Bonus:** replace `intViews = intViews + dailyViews;` with `intViews = Math.addExact(intViews, dailyViews);` and run again. What happens now? Write one comment explaining why this behaviour might be *better* for a real app.

> **বাংলায়:** একটি সোশ্যাল মিডিয়া অ্যাপের ভিডিও ভাইরাল হয়ে **প্রতিদিন ৩৫ কোটি ভিউ** পাচ্ছে, আর ডেভেলপার মোট ভিউ রেখেছে একটি `int`-এ। তোমার কাজ প্রমাণ করা যে এটা একটি বাগ। দুটি কাউন্টার বানাও, `int intViews` আর `long longViews`, দুটোই `0` থেকে শুরু। `for` লুপে ১ থেকে ১০ দিন পর্যন্ত প্রতিদিন দুটিতেই `dailyViews` যোগ করো আর এক লাইনে প্রিন্ট করো। যেদিন দুটি কাউন্টার আলাদা হয়ে যাবে, সেই লাইনের শেষে `<-- overflow!` লেখো। লুপ শেষে প্রথম কোন দিন `int` কাউন্টার ভুল হয়েছিল সেটা প্রিন্ট করো (একটি ভেরিয়েবলে রেখে, স্ক্রিন দেখে নয়)। ফাইলের শেষে কমেন্টে দুটি প্রশ্নের উত্তর দাও: ভিন্ন টাইপ হওয়া সত্ত্বেও `intViews != longViews` কেন কম্পাইল হয়, আর কেন `int` কাউন্টারই ভুল হয়। **বোনাস:** `+`-এর বদলে `Math.addExact()` ব্যবহার করে আবার চালাও; কী হয়, আর কেন সেটা আসল অ্যাপের জন্য ভালো হতে পারে, এক লাইনের কমেন্টে লেখো।
