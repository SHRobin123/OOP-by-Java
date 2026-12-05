# 04 · Conditions: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder.
- Try on your own first. If you're stuck, re-read the README before asking. Full solutions are in `Solutions.md`, but open it only after you've really tried.
- When you've finished, tell me **"I finished the Conditions exercises"** and I'll review your code.

All five exercises read input with a `Scanner`. Test each program **several times** with different inputs, including the awkward ones (zero, negative numbers, exactly-on-the-limit values).

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও, যে নামে এই ফোল্ডারে আগে থেকে কোনো ফাইল নেই। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। পুরো সমাধান `Solutions.md`-তে আছে, কিন্তু সত্যিই চেষ্টা করার পরেই সেটা খুলবে। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব। পাঁচটি অনুশীলনীই `Scanner` দিয়ে ইনপুট নেয়; প্রতিটি প্রোগ্রাম আলাদা আলাদা ইনপুট দিয়ে **কয়েকবার** চালিয়ে দেখো, বিশেষ করে ঝামেলার ইনপুট দিয়ে (শূন্য, ঋণাত্মক সংখ্যা, ঠিক সীমার ওপরের মান)।

---

## Exercise 1: Number Checker ⭐ (Easy)

Read a whole number from the keyboard.

1. Use an **else-if ladder** to print whether it is positive, negative or zero.
2. If the number is **not zero**, use a **nested if** to also print whether it is even or odd.

```
Enter a whole number: 17
17 is positive.
17 is odd.
```

```
Enter a whole number: 0
The number is zero.
```

Test with `17`, `-8`, `0` and `-7`.

> **বাংলায়:** কিবোর্ড থেকে একটি পূর্ণসংখ্যা পড়ো। **else-if ladder** দিয়ে প্রিন্ট করো সংখ্যাটি ধনাত্মক, ঋণাত্মক নাকি শূন্য। সংখ্যাটি শূন্য **না** হলে একটি **nested if** দিয়ে জোড় নাকি বিজোড় সেটাও প্রিন্ট করো। `17`, `-8`, `0` আর `-7` দিয়ে পরীক্ষা করো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program has **6 bugs**. Only **two** of them stop it from compiling; the other four compile happily but give wrong results. Copy it into `Exercise2.java`, then find and fix every bug. Next to each fix, add a comment saying what was wrong.

```java
import java.util.Scanner;

public class Exercise2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Username: ");
        String username = input.nextLine();
        System.out.print("Marks: ");
        int marks = input.nextInt();

        if (username == "admin") {
            System.out.println("Welcome, admin!");
        } else {
            System.out.println("Welcome, student!");
        }

        if (marks = 100) {
            System.out.println("Perfect score!");
        }

        if (marks >= 40); {
            System.out.println("You passed.");
        }

        String grade;
        if (marks >= 40) {
            grade = "D";
        } else if (marks >= 60) {
            grade = "B";
        } else if (marks >= 80) {
            grade = "A+";
        }
        System.out.println("Grade: " + grade);

        int choice = 2;
        switch (choice) {
            case 1:
                System.out.println("You chose: View result");
            case 2:
                System.out.println("You chose: Print transcript");
            case 3:
                System.out.println("You chose: Logout");
        }

        input.close();
    }
}
```

The grading rule is: 80 or more is `A+`, 60 or more is `B`, 40 or more is `D`, below 40 is `F`.

When everything is fixed, typing `admin` and `85` should print:

```
Username: admin
Marks: 85
Welcome, admin!
You passed.
Grade: A+
You chose: Print transcript
```

and typing `rahim` and `25` should print:

```
Username: rahim
Marks: 25
Welcome, student!
Grade: F
You chose: Print transcript
```

**Tip:** fix the compile errors first. Then run the program with both test inputs and compare its output with the expected output line by line.

> **বাংলায়:** এই প্রোগ্রামে **৬টি বাগ** আছে। এর মধ্যে মাত্র **দুটি** কম্পাইল হতে দেয় না; বাকি চারটি দিব্যি কম্পাইল হয়, কিন্তু ভুল ফলাফল দেয়। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি বাগ খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। গ্রেডের নিয়ম: ৮০ বা বেশি `A+`, ৬০ বা বেশি `B`, ৪০ বা বেশি `D`, ৪০-এর কম `F`। আগে কম্পাইলের error ঠিক করো, তারপর দুটি টেস্ট ইনপুট দিয়ে চালিয়ে প্রত্যাশিত আউটপুটের সাথে লাইন ধরে ধরে মেলাও।

---

## Exercise 3: Delivery Fee and Discount ⭐⭐ (Medium)

An online shop calculates the final price of an order with these rules:

- **Delivery inside Dhaka:** 60 taka, but **free** if the order is 2000 taka or more.
- **Delivery outside Dhaka:** 120 taka, but **free** if the order is 3000 taka or more.
- **Members** get a **10% discount** if the order is 1000 taka or more.
- Total = order amount − discount + delivery fee.

Read the **city** (`String`), the **order amount** (`double`) and whether the customer is a **member** (`yes` or `no`). The city and the yes/no answer must work no matter how the user types the capital letters (`dhaka`, `DHAKA`, `Yes` …).

```
City: sylhet
Order amount: 1500
Member (yes/no): yes

----- Receipt -----
Order amount : 1500.0
Discount     : 150.0
Delivery fee : 120.0
Total        : 1470.0
```

Test with: `Dhaka / 2500 / no`, `sylhet / 1500 / yes`, `DHAKA / 800 / yes` and `Cox's Bazar / 3200 / YES`.

**Hints:** use `input.nextLine()` for the city (city names can have spaces), `input.nextDouble()` for the amount and `input.next()` for the one-word yes/no answer, **in that order**. Which String method ignores capital letters?

> **বাংলায়:** একটি অনলাইন শপ এই নিয়মে অর্ডারের দাম হিসাব করে: ঢাকার ভেতরে ডেলিভারি ৬০ টাকা, তবে অর্ডার ২০০০ টাকা বা বেশি হলে **ফ্রি**; ঢাকার বাইরে ১২০ টাকা, তবে ৩০০০ টাকা বা বেশি হলে **ফ্রি**; আর **মেম্বাররা** ১০০০ টাকা বা বেশি অর্ডারে **১০% ছাড়** পায়। শহর (`String`), অর্ডারের পরিমাণ (`double`) আর মেম্বার কি না (`yes`/`no`) পড়ো। ইউজার বড় বা ছোট হাতের অক্ষর যেভাবেই লিখুক (`dhaka`, `DHAKA`), প্রোগ্রাম যেন ঠিকমতো কাজ করে। ইঙ্গিত: শহরের জন্য `nextLine()` (নামে স্পেস থাকতে পারে), পরিমাণের জন্য `nextDouble()`, আর yes/no-এর জন্য `next()`, **এই ক্রমেই**। কোন String মেথড বড়-ছোট হাতের পার্থক্য উপেক্ষা করে, মনে করো।

---

## Exercise 4: ATM Menu ⭐⭐ (Medium)

Build a one-transaction ATM. The account starts with a balance of `5000.0` taka.

1. Print this menu and read the user's choice:

```
===== ATM Menu =====
1. Check balance
2. Deposit
3. Withdraw
4. Exit
Choose an option:
```

2. Use an **enhanced switch** (`case 1 ->`) to handle the choice:
   - **1:** print the balance.
   - **2:** ask for an amount. If it is positive, add it to the balance and print the new balance; otherwise print `Invalid amount.`
   - **3:** ask for an amount. If it is zero or negative, print `Invalid amount.`; if it is more than the balance, print `Insufficient balance.` and the current balance; otherwise subtract it and print the cash and the remaining balance.
   - **4:** print a goodbye message.
   - Anything else: print `Invalid choice. Please choose 1 to 4.`

```
Choose an option: 3
Amount to withdraw: 2000
Please take your cash: 2000.0 taka.
Remaining balance: 3000.0 taka.
```

Test all five paths, including withdrawing `8000` and choosing `9`.

**Hint:** a case that needs several statements uses braces: `case 2 -> { … }`.

**Bonus:** once you've finished, wrap the menu in a loop so the customer can do several transactions until they choose 4.

> **বাংলায়:** একবারের লেনদেনের একটি ATM বানাও; শুরুতে ব্যালেন্স `5000.0` টাকা। মেনু প্রিন্ট করে ইউজারের পছন্দ পড়ো, তারপর **enhanced switch** (`case 1 ->`) দিয়ে সামলাও: ১ হলে ব্যালেন্স দেখাও; ২ হলে টাকার পরিমাণ নাও, ধনাত্মক হলে যোগ করে নতুন ব্যালেন্স দেখাও, নইলে `Invalid amount.`; ৩ হলে পরিমাণ নাও, শূন্য বা ঋণাত্মক হলে `Invalid amount.`, ব্যালেন্সের বেশি হলে `Insufficient balance.`, নইলে বিয়োগ করে টাকা আর বাকি ব্যালেন্স দেখাও; ৪ হলে বিদায়বার্তা; অন্য কিছু হলে `Invalid choice.`। পাঁচটি পথই পরীক্ষা করো। ইঙ্গিত: একাধিক লাইনের case-এ ব্রেস লাগে: `case 2 -> { … }`। **বোনাস:** শেষ হলে মেনুটাকে একটি লুপের ভেতরে রাখো, যাতে গ্রাহক ৪ না চাপা পর্যন্ত একাধিক লেনদেন করতে পারে।

---

## Exercise 5: Date Validator ⭐⭐⭐ (Challenging)

A form in a university admission website asks for a date of birth. Write a program that checks whether a date is real.

1. Read the **day**, **month** and **year** as three whole numbers.
2. Use the leap-year rule from 03-Operators to decide whether the year is a leap year.
3. Use a **classic switch with intentional fall-through** to find how many days the month has (31, 30, or 28/29 for February). Use `0` for an invalid month.
4. Use an **enhanced switch expression** to turn the month number into its name (`2` → `"February"`).
5. Use an **else-if ladder** to print exactly one result:
   - year less than 1 → `Invalid date: the year must be 1 or later.`
   - invalid month → `Invalid date: there is no month 13.`
   - day less than 1 → `Invalid date: the day must be at least 1.`
   - day too big → `Invalid date: February 2023 has only 28 days.`
   - otherwise → `21 February 2025 is a valid date.`

```
Enter day: 21
Enter month: 2
Enter year: 2025

21 February 2025 is a valid date.
```

```
Enter day: 29
Enter month: 2
Enter year: 2023

Invalid date: February 2023 has only 28 days.
```

Test with: `21 2 2025`, `29 2 2024`, `29 2 2023`, `31 4 2025`, `16 12 2025` and `10 13 2025`.

**Bonus:** for a valid date, also print which **day of the year** it is (`21 February` is day 52; `31 December 2024` is day 366). There's a clever way to do this with another fall-through `switch`: start at the given month and keep falling down, adding the days of each **earlier** month.

> **বাংলায়:** ইউনিভার্সিটি ভর্তির একটি ওয়েবসাইটের ফর্মে জন্মতারিখ চাওয়া হয়। এমন একটি প্রোগ্রাম লেখো যা যাচাই করবে তারিখটি আসল কি না। দিন, মাস আর বছর পড়ো; 03-Operators-এর leap year নিয়ম দিয়ে বছরটি leap year কি না দেখো; **ইচ্ছাকৃত fall-through সহ classic switch** দিয়ে মাসটিতে কত দিন তা বের করো (ভুল মাসের জন্য `0`); **enhanced switch expression** দিয়ে মাসের নম্বরকে নামে রূপান্তর করো; আর **else-if ladder** দিয়ে ঠিক একটি ফলাফল প্রিন্ট করো (ভুল বছর, ভুল মাস, দিন খুব ছোট, দিন খুব বড়, নইলে বৈধ তারিখ)। **বোনাস:** বৈধ তারিখের জন্য সেটা বছরের কততম দিন তাও প্রিন্ট করো (২১ ফেব্রুয়ারি হলো ৫২তম দিন)। এর একটি চমৎকার উপায় আছে: আরেকটি fall-through `switch`, যা দেওয়া মাস থেকে শুরু করে নিচে নামতে নামতে **আগের** প্রতিটি মাসের দিন যোগ করে।
