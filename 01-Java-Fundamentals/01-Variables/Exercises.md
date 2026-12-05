# 01 · Variables: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Variables exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: My Student Profile ⭐ (Easy)

Create variables for:

- your name
- your student ID
- your department
- your current semester (a whole number)
- your CGPA (a decimal number)

Choose the **right type** and a **good camelCase name** for each one. Then print:

```
===== Student Profile =====
Name       : ...
ID         : ...
Department : ...
Semester   : ...
CGPA       : ...
```

> **বাংলায়:** তোমার নাম, স্টুডেন্ট আইডি, ডিপার্টমেন্ট, বর্তমান সেমিস্টার (পূর্ণসংখ্যা) আর CGPA (দশমিক) এর জন্য ভেরিয়েবল বানাও। প্রতিটির জন্য সঠিক টাইপ আর ভালো camelCase নাম বেছে নাও, তারপর ওপরের ফরম্যাটে প্রিন্ট করো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program has **6 mistakes** and will not compile. Copy it into `Exercise2.java`, then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
public class Exercise2 {
    public static void main(String[] args) {
        string productName = "Wireless Mouse";
        int 2ndPrice = 450;
        double discount;
        int quantity = 3
        System.out.println("Product: " + ProductName);
        System.out.println("Discount: " + discount);
        int quantity = 5;
    }
}
```

**Tip:** the compiler won't show all 6 errors at once. Fix what it reports, compile again, and repeat.

> **বাংলায়:** এই প্রোগ্রামে **৬টি ভুল** আছে, তাই এটা কম্পাইল হবে না। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। কম্পাইলার সব error একবারে দেখাবে না, তাই ঠিক করো, আবার কম্পাইল করো।

---

## Exercise 3: Shopping Receipt ⭐⭐ (Medium)

You're building the checkout page of an online shop. A customer buys one product.

1. Store these in variables: product name, unit price (decimal), quantity (whole number), delivery charge (decimal).
2. Calculate **subtotal** = unit price × quantity, and store it in its **own variable**.
3. Calculate **total** = subtotal + delivery charge, also in its own variable.
4. Print a receipt like this:

```
----- Receipt -----
Product   : Wireless Mouse
Price     : 450.0
Quantity  : 3
Subtotal  : 1350.0
Delivery  : 60.0
Total     : 1410.0
```

5. Now change **only** the quantity variable to `5` and run again. Every number on the receipt should update by itself. Write a one-line comment at the bottom explaining why this works.

> **বাংলায়:** একটি অনলাইন শপের চেকআউট পেজ বানাচ্ছ। পণ্যের নাম, একক দাম, পরিমাণ আর ডেলিভারি চার্জ ভেরিয়েবলে রাখো। subtotal আর total আলাদা ভেরিয়েবলে হিসাব করে রসিদ প্রিন্ট করো। তারপর শুধু quantity বদলে `5` করো। রসিদের সব সংখ্যা নিজে থেকেই বদলে যাবে। কেন এমন হয়, এক লাইনের কমেন্টে লেখো।

---

## Exercise 4: Predict the Output ⭐⭐ (Medium)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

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

1. Put your prediction as a comment at the top of `Exercise4.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Careful: the last line has a trap. 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise4.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। সাবধান, শেষ লাইনে একটা ফাঁদ আছে!

---

## Exercise 5: Swap Two Balances ⭐⭐⭐ (Challenging)

A bank clerk entered two customers' balances into the wrong accounts:

```java
double accountA = 2500.0;
double accountB = 7800.0;
```

Write a program that **swaps** them, so that `accountA` ends up with `7800.0` and `accountB` with `2500.0`. Print both balances **before** and **after** the swap.

**Rule:** after those first two lines you may **not** type `2500.0` or `7800.0` anywhere again. Your code must work for *any* two balances.

- **Part A:** do it using a third (temporary) variable.
- **Part B (bonus):** do it **without** a third variable.

> **বাংলায়:** একজন ব্যাংক কর্মচারী দুইজন গ্রাহকের ব্যালেন্স ভুল অ্যাকাউন্টে বসিয়ে ফেলেছেন। এমন একটি প্রোগ্রাম লেখো যা দুটি মান **অদলবদল (swap)** করবে, এবং swap-এর আগে ও পরে দুটো ব্যালেন্সই প্রিন্ট করবে। শর্ত: প্রথম দুই লাইনের পরে `2500.0` বা `7800.0` আর কোথাও লেখা যাবে না; কোডটি যেকোনো দুটি মানের জন্য কাজ করতে হবে। **Part A:** একটি তৃতীয় (temporary) ভেরিয়েবল ব্যবহার করে। **Part B (বোনাস):** তৃতীয় ভেরিয়েবল ছাড়া।
