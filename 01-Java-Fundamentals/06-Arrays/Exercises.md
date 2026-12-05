# 06 · Arrays: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Arrays exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও, যা এই ফোল্ডারের অন্য কোনো ফাইলে আগে থেকে ব্যবহার হয়নি। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Grocery List ⭐ (Easy)

Create two arrays that work as a pair:

```java
String[] items = {"Rice (5 kg)", "Lentils (1 kg)", "Soybean Oil (2 L)", "Eggs (12)", "Tea (400 g)"};
double[] prices = {450.0, 140.0, 380.0, 155.0, 210.0};
```

Then print:

```
===== Grocery List =====
1. Rice (5 kg) - 450.0
2. Lentils (1 kg) - 140.0
3. Soybean Oil (2 L) - 380.0
4. Eggs (12) - 155.0
5. Tea (400 g) - 210.0

Items      : 5
Total      : 1335.0
First item : Rice (5 kg)
Last item  : Tea (400 g)
```

**Rules:**

- Print the list with a `for` loop and calculate the total with a **for-each** loop.
- Don't type the number `5` anywhere: use `.length`.
- Get the last item with `length - 1`, so it still works if you add a sixth item.

> **বাংলায়:** জোড়া হিসেবে কাজ করে এমন দুটি অ্যারে বানাও: পণ্যের নাম আর দাম। তারপর ওপরের মতো করে নম্বরসহ তালিকা, পণ্যের সংখ্যা, মোট দাম, প্রথম আর শেষ পণ্য প্রিন্ট করো। নিয়ম: তালিকা প্রিন্ট করো `for` লুপ দিয়ে, আর মোট দাম বের করো **for-each** লুপ দিয়ে। কোথাও সরাসরি `5` লিখবে না, `.length` ব্যবহার করবে। শেষ পণ্যটা নাও `length - 1` দিয়ে, যাতে ষষ্ঠ একটি পণ্য যোগ করলেও কোড ঠিক থাকে।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program should print five marks and their average, **71.4**. It has **5 bugs**: three stop it from compiling, one crashes it while running, and one gives a wrong answer without any error. Copy it into `Exercise2.java`, fix every bug, and add a comment next to each fix saying what was wrong.

```java
public class Exercise2 {
    public static void main(String[] args) {
        // Goal: print every mark, then the correct average (71.4)
        int marks[5] = {70, 85, 90, 60, 52};
        int total;
        for (int i = 0; i <= marks.length; i++) {
            System.out.println("Mark " + (i + 1) + ": " + marks[i]);
            total = total + marks[i];
        }
        double average = total / marks.length();
        System.out.println("Average: " + average);
    }
}
```

**Tip:** fix the compile errors first (round by round), then run it and read the crash message carefully: it tells you the index and the line.

> **বাংলায়:** এই প্রোগ্রামের পাঁচটি নম্বর আর তাদের গড় (**71.4**) প্রিন্ট করার কথা। এতে **৫টি বাগ** আছে: তিনটির কারণে কম্পাইল হবে না, একটির কারণে রান করার সময় ক্র্যাশ করবে, আর একটি কোনো error ছাড়াই ভুল উত্তর দেবে। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি বাগ ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। আগে ধাপে ধাপে কম্পাইল error ঠিক করো, তারপর রান করে ক্র্যাশের মেসেজটা মন দিয়ে পড়ো: সেটা index আর লাইন নম্বর বলে দেয়।

---

## Exercise 3: Class Result Analyzer ⭐⭐ (Medium)

These are the marks of 10 students. A student's roll number is their **index + 1**.

```java
int[] marks = {72, 45, 88, 39, 91, 66, 54, 80, 33, 77};
```

Calculate and print:

1. The average, the highest and the lowest mark.
2. How many students **passed** (40 or more) and how many **failed**.
3. How many students scored **above the average**.
4. The **roll number** of the first student who failed (linear search), or a message if nobody failed.
5. The marks in sorted order, **without changing** the original array. Print both arrays to prove the original is unchanged.

Expected output:

```
===== Class Result Analysis =====
Students        : 10
Average         : 64.5
Highest         : 91
Lowest          : 33
Passed / Failed : 8 / 2
Above average   : 6
First fail      : roll 4
Original order  : [72, 45, 88, 39, 91, 66, 54, 80, 33, 77]
Sorted          : [33, 39, 45, 54, 66, 72, 77, 80, 88, 91]
```

**Hint:** part 3 needs a second loop. Why can't you count "above average" in the same loop that calculates the sum?

> **বাংলায়:** ১০ জন ছাত্রের নম্বর দেওয়া আছে; রোল নম্বর হলো **index + 1**। গড়, সর্বোচ্চ আর সর্বনিম্ন নম্বর বের করো; কতজন পাস করেছে (৪০ বা তার বেশি) আর কতজন ফেল; কতজন **গড়ের চেয়ে বেশি** পেয়েছে; প্রথম যে ফেল করেছে তার **রোল নম্বর** (linear search দিয়ে); আর মূল অ্যারে **না বদলে** সাজানো ক্রমে নম্বরগুলো। মূল অ্যারে যে বদলায়নি, তা প্রমাণ করতে দুটো অ্যারেই প্রিন্ট করো। ইঙ্গিত: ৩ নম্বর কাজের জন্য দ্বিতীয় একটি লুপ লাগবে। ভাবো তো, যে লুপে যোগফল বের করছ, সেই লুপেই "গড়ের চেয়ে বেশি" কেন গোনা যায় না?

---

## Exercise 4: Predict the Output ⭐⭐ (Medium)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
import java.util.Arrays;

public class Exercise4 {
    public static void main(String[] args) {
        int[] a = {10, 20, 30};
        int[] b = a;
        int[] c = Arrays.copyOf(a, a.length);
        b[0] = 99;
        c[1] = 55;
        System.out.println(a[0] + " " + a[1]);
        System.out.println(Arrays.toString(b));
        System.out.println(Arrays.toString(c));
        System.out.println(a == b);
        System.out.println(a == c);

        int[] d = new int[4];
        d[1] = 7;
        System.out.println(d[0] + d[1] + d.length);
        String[] e = new String[2];
        System.out.println(e[1]);
        int[] f = Arrays.copyOf(a, 5);
        System.out.println(Arrays.toString(f));
        System.out.println("Length: " + a.length + f.length);
    }
}
```

1. Put your prediction as a comment at the top of `Exercise4.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Careful: there are at least two traps here, and one of them you've met before in 01-Variables. 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise4.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। সাবধান, এখানে অন্তত দুটি ফাঁদ আছে, আর একটি ফাঁদ তুমি 01-Variables-এ আগেই দেখেছ!

---

## Exercise 5: Result Sheet with a 2D Array ⭐⭐⭐ (Challenging)

Use this data:

```java
String[] students = {"Rahim", "Karim", "Nusrat", "Tania"};
String[] subjects = {"Math", "Physics", "Chemistry", "Java"};
int[][] marks = {
    {78, 85, 62, 90},     // Rahim
    {92, 88, 79, 95},     // Karim
    {65, 70, 58, 72},     // Nusrat
    {88, 91, 84, 79}      // Tania
};
```

1. For every student, print their **total**, **average** and **grade**, using this scale on the average: 80+ → `A+`, 70–79 → `A`, 60–69 → `B`, 50–59 → `C`, below 50 → `F`.
2. For every **subject**, print the highest mark and who got it. (You'll need to go **down a column** instead of along a row.)
3. Print the **class topper** (highest total).
4. Use a `Scanner` to ask for a student's name. Search for it in `students` (use `.equals()`), then print that student's mark in every subject, or `Student not found.`

Sample run (the user typed `Tania`):

```
===== Result Sheet =====
Rahim : total 315, average 78.75, grade A
Karim : total 354, average 88.5, grade A+
Nusrat : total 265, average 66.25, grade B
Tania : total 342, average 85.5, grade A+

===== Subject Toppers =====
Math : 92 (Karim)
Physics : 91 (Tania)
Chemistry : 84 (Tania)
Java : 95 (Karim)

Class topper: Karim with 354

Enter a student's name: Tania
Marks of Tania:
  Math : 88
  Physics : 91
  Chemistry : 84
  Java : 79
```

> **বাংলায়:** ওপরের ডেটা ব্যবহার করো। (১) প্রত্যেক ছাত্রের **মোট নম্বর**, **গড়** আর **গ্রেড** প্রিন্ট করো; গ্রেড হবে গড়ের ওপর: ৮০+ হলে `A+`, ৭০–৭৯ `A`, ৬০–৬৯ `B`, ৫০–৫৯ `C`, ৫০-এর নিচে `F`। (২) প্রতিটি **বিষয়ে** সর্বোচ্চ নম্বর আর কে পেয়েছে, প্রিন্ট করো; এর জন্য সারি ধরে নয়, **কলাম ধরে নিচের দিকে** যেতে হবে। (৩) **ক্লাস টপার** (সর্বোচ্চ মোট নম্বর) প্রিন্ট করো। (৪) `Scanner` দিয়ে একজন ছাত্রের নাম জিজ্ঞেস করো, `students` অ্যারেতে খুঁজো (`.equals()` দিয়ে), তারপর সেই ছাত্রের প্রতিটি বিষয়ের নম্বর প্রিন্ট করো; না পেলে `Student not found.` দেখাও।
