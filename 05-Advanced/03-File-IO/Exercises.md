# 03 · File I/O: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). This folder already has `Main`, `Practice` and `Student`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code). Run them from this folder in the terminal, so the data files they create end up here.
- Each exercise creates a small data file (`shopping-list.txt`, `diary.txt`, `statement.txt`, `products.csv`, `class-roster.txt`). Open them in VS Code to check what was really saved, and delete them whenever you like.
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the File I/O exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও যেটা এই ফোল্ডারের কোনো ফাইলে আগে থেকে নেই (এখানে আগেই `Main`, `Practice` আর `Student` আছে), অথবা ক্লাসটা তার নিজের নামের আলাদা ফাইলে রাখো। টার্মিনালে এই ফোল্ডার থেকে রান করো, যাতে তৈরি হওয়া ডেটা ফাইলগুলো এখানেই থাকে। প্রতিটি অনুশীলনী একটা ছোট ডেটা ফাইল তৈরি করবে; VS Code-এ খুলে দেখো আসলে কী সেভ হয়েছে, আর যখন খুশি মুছে ফেলো। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Save and Read a Shopping List ⭐ (Easy)

1. Make a `String` array with five grocery items: `"Rice 5kg"`, `"Lentils 1kg"`, `"Eggs (12)"`, `"Milk 1L"`, `"Tea leaves"`.
2. Write them to `shopping-list.txt`, **one item per line**, using a `PrintWriter` around a `FileWriter` inside **try-with-resources**. Print how many items were saved.
3. Read the file back with a `BufferedReader` (the `while ((line = reader.readLine()) != null)` loop) and print each line numbered from 1.
4. Print how many lines were read.
5. Handle `IOException` with `catch` blocks (don't add `throws` to `main`).

Expected output:

```
Saved 5 items to shopping-list.txt

=== Shopping List ===
1. Rice 5kg
2. Lentils 1kg
3. Eggs (12)
4. Milk 1L
5. Tea leaves
Lines read: 5
```

> **বাংলায়:** পাঁচটি বাজারের জিনিস দিয়ে একটা `String` array বানাও। Try-with-resources-এর ভেতরে `FileWriter`-কে মুড়ে রাখা `PrintWriter` দিয়ে সেগুলো `shopping-list.txt`-এ **প্রতি লাইনে একটা করে** লেখো। তারপর `BufferedReader` দিয়ে ফাইলটা আবার পড়ে প্রতিটি লাইন ১ থেকে নম্বর দিয়ে প্রিন্ট করো, আর মোট কয়টা লাইন পড়া হলো দেখাও। `main`-এ `throws` না লিখে `catch` দিয়ে `IOException` সামলাও।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This diary program has **5 mistakes**. Four of them stop it from compiling. The fifth is the sneaky kind: once the program compiles, it runs without any error but **prints nothing**. Copy it into `Exercise2.java`, then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Exercise2 {
    public static void main(String[] args) {
        PrintWriter writer = new PrintWriter(new FileWriter("diary.txt"));
        writer.println("Day 1: Started learning file I/O");
        writer.println("Day 2: Learned try-with-resources");

        try (BufferedReader reader = new BufferedReader(new FileReader("diary.txt"))) {
            String line;
            while (line = reader.readLine() != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Could not read the diary");
        } catch (FileNotFoundException e) {
            System.out.println("Diary not found");
        }
    }
}
```

When it's fixed, it should print:

```
Day 1: Started learning file I/O
Day 2: Learned try-with-resources
```

**Tip:** the compiler reports the errors in two rounds. If your program finally compiles but prints nothing, open `diary.txt`: is anything in it? Think about what a writer does with your text before it is closed.

> **বাংলায়:** এই ডায়েরি প্রোগ্রামে **৫টি ভুল** আছে। চারটির কারণে কম্পাইল হবে না। পঞ্চমটা চালাক ধরনের: প্রোগ্রাম কম্পাইল হওয়ার পর কোনো error ছাড়াই চলে, কিন্তু **কিছুই প্রিন্ট করে না**। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। কম্পাইলার দুই ধাপে error দেখাবে। সব ঠিক করার পরেও কিছু প্রিন্ট না হলে `diary.txt` খুলে দেখো ভেতরে কিছু আছে কিনা, আর ভাবো close করার আগে writer তোমার লেখাগুলো কোথায় রাখে।

---

## Exercise 3: Bank Statement with Append ⭐⭐ (Medium)

Build a tiny bank statement that is stored in `statement.txt`, one transaction per line, like `DEPOSIT,5000.0`.

1. Open the account by writing the line `OPEN,1000.0` in **overwrite** mode (so every run starts fresh).
2. Write a method `record(String type, double amount) throws IOException` that **appends** one line using `new FileWriter(FILE_NAME, true)` and a `BufferedWriter`.
3. Record: DEPOSIT 5000.0, WITHDRAW 1500.0, WITHDRAW 800.0, DEPOSIT 250.5.
4. Read the file with **`Scanner(File)`**, and for every line print the transaction and the running balance (`OPEN` and `DEPOSIT` add money, `WITHDRAW` subtracts it).
5. Finally print the balance and the number of withdrawals.

Expected output:

```
=== Account Statement ===
OPEN 1000.0 -> balance 1000.0
DEPOSIT 5000.0 -> balance 6000.0
WITHDRAW 1500.0 -> balance 4500.0
WITHDRAW 800.0 -> balance 3700.0
DEPOSIT 250.5 -> balance 3950.5
Final balance: 3950.5
Withdrawals  : 2
```

Run it twice. Does the statement grow to 9 lines on the second run? Explain why not in a comment.

> **বাংলায়:** `statement.txt`-এ একটা ছোট ব্যাংক স্টেটমেন্ট রাখো, প্রতি লাইনে একটা লেনদেন (যেমন `DEPOSIT,5000.0`)। প্রথমে overwrite mode-এ `OPEN,1000.0` লিখে অ্যাকাউন্ট খোলো। তারপর একটা `record` মেথড লেখো, যেটা `new FileWriter(FILE_NAME, true)` দিয়ে প্রতিবার এক লাইন **append** করবে, আর চারটি লেনদেন রেকর্ড করো। এরপর **`Scanner(File)`** দিয়ে ফাইল পড়ে প্রতিটি লেনদেন আর চলতি ব্যালেন্স দেখাও, শেষে মোট ব্যালেন্স আর কয়বার টাকা তোলা হয়েছে সেটা প্রিন্ট করো। দুইবার রান করে দেখো, দ্বিতীয়বার স্টেটমেন্ট কি ৯ লাইনের হয়ে যায়? কেন হয় না, কমেন্টে লেখো।

---

## Exercise 4: Product Report from a Messy CSV ⭐⭐ (Medium)

Real files are messy. Your program must survive bad lines instead of crashing.

1. First, create `products.csv` with `Files.writeString` and exactly this text (each line is `name,price,quantity`):

   ```
   Wireless Mouse,850,10
   Keyboard, 1500 ,5
   USB Cable,abc,40

   Monitor,18000,2
   Headphones,2500
   ```

2. Read it with `Files.readAllLines`. For each line:
   - skip blank lines quietly;
   - if the line doesn't have exactly 3 fields, print `Line N skipped: expected 3 fields, found X`;
   - `trim()` each field, then parse the price (`double`) and quantity (`int`); if parsing fails, catch the `NumberFormatException` and print `Line N skipped: ` followed by the exception's message;
   - otherwise print `name: quantity x price = value`.
3. Print the number of valid products, skipped lines, the total stock value, and the most expensive product.

Expected output:

```
=== Products ===
Wireless Mouse: 10 x 850.0 = 8500.0
Keyboard: 5 x 1500.0 = 7500.0
Line 3 skipped: For input string: "abc"
Monitor: 2 x 18000.0 = 36000.0
Line 6 skipped: expected 3 fields, found 2

Valid products : 3
Skipped lines  : 2
Total value    : 52000.0
Most expensive : Monitor (18000.0)
```

> **বাংলায়:** বাস্তবের ফাইল প্রায়ই অগোছালো হয়; তোমার প্রোগ্রামকে ক্র্যাশ না করে খারাপ লাইন সামলাতে হবে। প্রথমে `Files.writeString` দিয়ে ওপরের লেখা হুবহু `products.csv`-এ রাখো। তারপর `Files.readAllLines` দিয়ে পড়ো: খালি লাইন চুপচাপ বাদ দাও; ঠিক ৩টি field না থাকলে কারণসহ বাদ দাও; প্রতিটি field `trim()` করে দাম আর পরিমাণ parse করো, আর ব্যর্থ হলে `NumberFormatException` catch করে বাদ দাও; বাকিগুলোর মূল্য প্রিন্ট করো। শেষে বৈধ পণ্যের সংখ্যা, বাদ পড়া লাইন, মোট স্টক মূল্য আর সবচেয়ে দামি পণ্য দেখাও।

---

## Exercise 5: A Student Manager That Remembers ⭐⭐⭐ (Challenging)

Make a `StudentStore` class that saves and loads students, then prove the data survives "restarts".

1. **Reuse** the `Student` class in this folder (it already has `toCsvLine()` and `fromCsvLine()`). Don't change it.
2. In `StudentStore.java`, write a class `StudentStore` with:
   - a constructor that takes the file name;
   - `ArrayList<Student> load() throws IOException`: reads every non-blank line into a `Student`. If the file **doesn't exist yet**, catch `FileNotFoundException`, print `(No saved data yet: starting with an empty list)` and return an **empty** list;
   - `void save(ArrayList<Student> list) throws IOException`: writes the whole list, replacing the old contents.
3. In `Exercise5.java`, use the file `class-roster.txt`. First delete it with `Files.deleteIfExists(...)` so the demo always starts clean. Then simulate three runs of an app, each with a **new** `StudentStore` object:
   - **Run 1:** load (empty), add S101 Sabbir Hossain Robin 3.85, S102 Tanvir Hasan 2.90, S103 Farhana Akter 3.40, save.
   - **Run 2:** load (3 students), change Tanvir's CGPA to 3.15 (`Student` has no setter, so replace the object with `set`), remove Farhana, add S104 Rakib Hossain 3.50, save.
   - **Run 3:** load again, print each student, the average CGPA and the topper.
4. Finally print the raw contents of `class-roster.txt` with `Files.readAllLines`.

Expected output:

```
=== Run 1 ===
(No saved data yet: starting with an empty list)
Loaded: 0
Saved : 3

=== Run 2 ===
Loaded: 3
Updated: Tanvir Hasan -> 3.15
Removed: Farhana Akter
Added  : Rakib Hossain

=== Run 3 ===
  Sabbir Hossain Robin (S101), CGPA 3.85
  Tanvir Hasan (S102), CGPA 3.15
  Rakib Hossain (S104), CGPA 3.5
Average CGPA: 3.5
Topper      : Sabbir Hossain Robin

=== class-roster.txt ===
S101,Sabbir Hossain Robin,3.85
S102,Tanvir Hasan,3.15
S104,Rakib Hossain,3.5
```

> **বাংলায়:** একটা `StudentStore` ক্লাস বানাও যেটা স্টুডেন্টদের সেভ আর লোড করবে, তারপর প্রমাণ করো যে অ্যাপ "আবার চালু" হলেও ডেটা থেকে যায়। এই ফোল্ডারের `Student` ক্লাসটাই **ব্যবহার করো** (এতে `toCsvLine()` আর `fromCsvLine()` আছে), কিন্তু বদলিও না। `load()` ফাইল না থাকলে `FileNotFoundException` catch করে একটা বার্তা দেখাবে আর **খালি** list ফেরত দেবে; `save()` পুরো list লিখবে। `Exercise5.java`-তে শুরুতে `Files.deleteIfExists` দিয়ে ফাইল মুছে নাও, যাতে ডেমো সবসময় একইভাবে শুরু হয়। তারপর প্রতিবার **নতুন** `StudentStore` object দিয়ে তিনটি "রান" অনুকরণ করো: প্রথমবার তিনজন যোগ করে সেভ, দ্বিতীয়বার লোড করে একজনের CGPA বদলানো (setter নেই, তাই `set` দিয়ে object বদলাও), একজনকে মোছা আর নতুন একজন যোগ করে সেভ, তৃতীয়বার লোড করে তালিকা, গড় CGPA আর টপার দেখানো। শেষে ফাইলের আসল লেখা প্রিন্ট করো।
