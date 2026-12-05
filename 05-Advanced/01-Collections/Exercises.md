# 01 · Collections: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). This folder already has `Main`, `Practice` and `Student`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Collections exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও যেটা এই ফোল্ডারের কোনো ফাইলে আগে থেকে নেই (এখানে আগেই `Main`, `Practice` আর `Student` আছে), অথবা ক্লাসটা তার নিজের নামের আলাদা ফাইলে রাখো। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: My To-Do List ⭐ (Easy)

1. Create an `ArrayList<String>` called `tasks`.
2. Add these five tasks: `"Submit OOP assignment"`, `"Pay hostel fee"`, `"Buy notebook"`, `"Call Ammu"`, `"Practice Java"`.
3. Print them **numbered from 1** using an index loop (`for (int i = 0; i < tasks.size(); i++)`).
4. You bought the notebook: remove `"Buy notebook"` **by value**.
5. Change `"Call Ammu"` to `"Call Ammu and Abbu"` with `set`. Find its position with `tasks.indexOf("Call Ammu")` (it returns the item's index, or `-1` if it isn't there). Don't hard-code the index.
6. Print whether the list still contains `"Pay hostel fee"` and `"Buy notebook"`.
7. Print the updated list, numbered again, and how many tasks are left.

Expected output:

```
=== My To-Do List ===
1. Submit OOP assignment
2. Pay hostel fee
3. Buy notebook
4. Call Ammu
5. Practice Java

Still need to pay hostel fee? true
Still need to buy notebook?   false

=== Updated List ===
1. Submit OOP assignment
2. Pay hostel fee
3. Call Ammu and Abbu
4. Practice Java
Tasks left: 4
```

> **বাংলায়:** `tasks` নামে একটা `ArrayList<String>` বানাও, তাতে পাঁচটি কাজ যোগ করো, তারপর index লুপ দিয়ে ১ থেকে নম্বর দিয়ে প্রিন্ট করো। নোটবুক কেনা হয়ে গেছে, তাই `"Buy notebook"` **মান দিয়ে** মুছে ফেলো। এরপর `indexOf` দিয়ে `"Call Ammu"`-এর অবস্থান খুঁজে `set` দিয়ে সেটা `"Call Ammu and Abbu"` করো (index হাতে লিখে দিও না)। শেষে `contains` দিয়ে দুটি কাজ আছে কিনা দেখাও, আর নতুন তালিকা ও বাকি কাজের সংখ্যা প্রিন্ট করো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program has **5 mistakes**. Four of them stop it from compiling; the fifth crashes it while it runs. Copy it into `Exercise2.java`, then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
import java.util.ArrayList;

public class Exercise2 {
    public static void main(String[] args) {
        ArrayList<int> marks = new ArrayList<>();
        marks.add(75);
        marks.add(82);
        marks.add(90);

        HashSet<String> courses = new HashSet<>();
        courses.add("CSE110");
        courses.add("CSE111");
        courses.add("CSE110");

        System.out.println("Number of marks: " + marks.length);
        System.out.println("Last mark: " + marks.get(marks.size()));
        System.out.println("Courses: " + courses.size);
    }
}
```

When it's fixed, it should print:

```
Number of marks: 3
Last mark: 90
Courses: 2
```

**Tip:** the compiler won't show every error at once. Fix what it reports, compile again, and repeat. The last bug only appears when the program runs.

> **বাংলায়:** এই প্রোগ্রামে **৫টি ভুল** আছে: চারটির কারণে কম্পাইলই হবে না, আর পঞ্চমটি রান করার সময় প্রোগ্রাম ক্র্যাশ করাবে। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। কম্পাইলার সব error একবারে দেখাবে না, তাই ঠিক করো, আবার কম্পাইল করো। শেষ bug-টা শুধু রান করলেই দেখা যাবে। (ইঙ্গিত: `"CSE110"` দুইবার add করা কিন্তু ভুল নয়!)

---

## Exercise 3: Shop Stock Manager ⭐⭐ (Medium)

You're writing the stock system of a small stationery shop. Use a `HashMap<String, Integer>` (product name → units in stock).

1. Put these products in the map: Pen 50, Notebook 30, Calculator 8, Backpack 5.
2. A customer buys **3 Calculators**: read the current amount, subtract 3, and put it back.
3. A delivery brings **20 more Notebooks**.
4. Print the stock of `"Pen"` and of `"Stapler"` (which the shop doesn't sell yet) using `getOrDefault`, so the missing product shows `0`.
5. Add `"Stapler"` with 12 units, but **only if** it isn't already a key (`containsKey`).
6. Print a stock report in **alphabetical order** (hint: copy the map into a `TreeMap` and loop over its `entrySet()`), followed by the total number of units.
7. Print every product with **fewer than 10** units under a "Low Stock" heading.

Expected output:

```
Sold 3 Calculators.
Received 20 Notebooks.
Pens in stock    : 50
Staplers in stock: 0
New product added: Stapler

=== Stock Report ===
Backpack : 5
Calculator : 5
Notebook : 50
Pen : 50
Stapler : 12
Total units: 122

=== Low Stock (under 10) ===
Backpack (only 5 left)
Calculator (only 5 left)
```

> **বাংলায়:** একটা ছোট স্টেশনারি দোকানের স্টক সিস্টেম বানাচ্ছ। `HashMap<String, Integer>`-এ পণ্যের নাম থেকে স্টকের পরিমাণ রাখো। একজন ক্রেতা ৩টি ক্যালকুলেটর কিনল (পুরোনো মান পড়ো, ৩ বাদ দাও, আবার `put` করো); ২০টি নোটবুক নতুন এল। `getOrDefault` দিয়ে Pen আর Stapler-এর স্টক দেখাও (Stapler নেই, তাই `0`)। Stapler আগে থেকে না থাকলে তবেই ১২টি যোগ করো। এরপর `TreeMap`-এ কপি করে বর্ণানুক্রমে রিপোর্ট আর মোট ইউনিট প্রিন্ট করো, আর ১০টির কম আছে এমন পণ্যগুলো "Low Stock" শিরোনামে দেখাও।

---

## Exercise 4: Predict the Output ⭐⭐ (Medium)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Exercise4 {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.remove(1);
        nums.remove(Integer.valueOf(40));
        nums.add(0, 5);
        System.out.println(nums);
        System.out.println(nums.size());

        HashSet<String> tags = new HashSet<>();
        tags.add("java");
        tags.add("Java");
        tags.add("java");
        System.out.println(tags.size());
        System.out.println(tags.add("JAVA"));

        HashMap<String, Integer> score = new HashMap<>();
        score.put("Rahim", 50);
        score.put("Karim", 70);
        score.put("Rahim", 90);
        System.out.println(score.get("Rahim"));
        System.out.println(score.size());
        System.out.println(score.get("Jabbar"));
        System.out.println(score.getOrDefault("Jabbar", 0) + score.get("Karim"));
    }
}
```

1. Put your prediction as a comment at the top of `Exercise4.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Careful: `remove(1)` and `remove(Integer.valueOf(40))` do very different things. 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise4.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। সাবধান: `remove(1)` আর `remove(Integer.valueOf(40))` একদম আলাদা কাজ করে, আর Set-এ বড়-ছোট হাতের অক্ষরও গুরুত্বপূর্ণ!

---

## Exercise 5: Student Result Manager ⭐⭐⭐ (Challenging)

Build a mini student management system that uses a **list, a map and a set together**.

1. Create a class `StudentRecord` in its own file, `StudentRecord.java`, with private fields `id`, `name`, `department` and `cgpa`, a constructor, getters, and a `toString()` that returns `id | name | department | cgpa`.
2. In `Exercise5.java`, store these six students in an `ArrayList<StudentRecord>` and print them all:

   | ID | Name | Department | CGPA |
   |---|---|---|---|
   | S101 | Sabbir Hossain Robin | CSE | 3.85 |
   | S102 | Tanvir Hasan | EEE | 1.80 |
   | S103 | Farhana Akter | CSE | 3.40 |
   | S104 | Rakib Hossain | BBA | 2.95 |
   | S105 | Sadia Islam | EEE | 3.65 |
   | S106 | Mehedi Hasan | CSE | 1.95 |

3. Build a `HashMap<String, StudentRecord>` from ID to student. Use it to look up `"S103"` (print the name) and `"S999"` (print `No student with ID S999`).
4. Count the students in each department with a map, and print the counts in alphabetical order of department.
5. Find and print the topper (highest CGPA).
6. Students with CGPA **below 2.0** are on probation. Remove them from **both** the list and the map, using an `Iterator` for the list, and print each removed name.
7. Use a `HashSet<String>` to find how many **different** departments are left.
8. Print the final list, the size of the list and of the map (they must match!), the number of departments, and whether `"S102"` is still in the map.

Your output should end like this:

```
=== Final List ===
S101 | Sabbir Hossain Robin | CSE | 3.85
S103 | Farhana Akter | CSE | 3.4
S104 | Rakib Hossain | BBA | 2.95
S105 | Sadia Islam | EEE | 3.65
Students in list : 4
Students in map  : 4
Departments      : 3
Is S102 still in the map? false
```

> **বাংলায়:** এবার একটা ছোট স্টুডেন্ট ম্যানেজমেন্ট সিস্টেম বানাবে, যেখানে **list, map আর set একসাথে** কাজ করবে। প্রথমে নিজের ফাইলে `StudentRecord` ক্লাস বানাও (private field, constructor, getter আর `toString()`)। ছয়জন স্টুডেন্টকে `ArrayList`-এ রাখো। ID থেকে স্টুডেন্ট খোঁজার জন্য একটা `HashMap` বানাও, আর তা দিয়ে একটা আছে এমন ও একটা নেই এমন ID খুঁজে দেখাও। Map দিয়ে প্রতিটি ডিপার্টমেন্টে কতজন আছে গুনে বর্ণানুক্রমে প্রিন্ট করো, আর টপার বের করো। CGPA 2.0-এর নিচে যারা, তাদের list (`Iterator` দিয়ে) আর map **দুটো থেকেই** মুছে ফেলো। শেষে `HashSet` দিয়ে কয়টা আলাদা ডিপার্টমেন্ট বাকি আছে বের করো, আর চূড়ান্ত তালিকা ও সারাংশ প্রিন্ট করো। List আর map-এর সাইজ অবশ্যই মিলতে হবে!
