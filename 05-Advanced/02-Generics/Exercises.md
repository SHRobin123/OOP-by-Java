# 02 · Generics: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). This folder already has `Main`, `Practice`, `ObjectBox`, `Box`, `Pair`, `Product`, `ApiResponse`, `Repository` and `NumberStats`. You **may use** the existing `Pair<K, V>` class in your solutions.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Generics exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও যেটা এই ফোল্ডারের কোনো ফাইলে আগে থেকে নেই (ওপরের তালিকা দেখো), অথবা ক্লাসটা তার নিজের নামের আলাদা ফাইলে রাখো। ফোল্ডারে থাকা `Pair<K, V>` ক্লাসটা তুমি ব্যবহার করতে পারো। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: A Generic Locker ⭐ (Easy)

Your university gives every student a locker that can hold **one item**.

1. In a new file `Locker.java`, write a generic class `Locker<T>` with:
   - private fields `owner` (a `String`) and `item` (a `T`);
   - a constructor that takes the owner's name (the locker starts empty);
   - `store(T item)`: puts the item in;
   - `take()`: returns the item **and empties the locker** (sets `item` to `null`);
   - `isEmpty()`: `true` when `item` is `null`;
   - `getOwner()`.
2. In `Exercise1.java`, create a `Locker<String>` for Nusrat holding `"Java: The Complete Reference"` and a `Locker<Double>` for Rahim holding `2500.0`.
3. Print whether each is empty, take both items out (no casts!), add 500 to Rahim's cash, and check again.
4. Add a commented-out line that tries `bookLocker.store(100);` and, next to it, the compiler error it gives.

Expected output:

```
Nusrat's locker empty? false
Rahim's locker empty?  false
Nusrat took: Java: The Complete Reference
Nusrat's locker empty? true
Rahim took: 2500.0 (after adding 500: 3000.0)
Rahim's locker empty?  true
```

> **বাংলায়:** তোমার বিশ্ববিদ্যালয় প্রত্যেক স্টুডেন্টকে একটা লকার দেয়, যেখানে **একটা জিনিস** রাখা যায়। `Locker.java` ফাইলে একটা generic ক্লাস `Locker<T>` লেখো: owner আর item field, owner-এর নাম নেয় এমন constructor, `store`, `take` (জিনিসটা ফেরত দেবে **আর লকার খালি করবে**), `isEmpty` আর `getOwner`। তারপর Nusrat-এর জন্য একটা `Locker<String>` (বই) আর Rahim-এর জন্য একটা `Locker<Double>` (টাকা) বানিয়ে ব্যবহার করো, cast ছাড়াই। শেষে কমেন্টে `bookLocker.store(100);` লিখে পাশে কম্পাইলার কী error দেয় সেটা লেখো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program has **5 mistakes**, and none of them let it compile. It uses the `Pair` class from this folder. Copy it into `Exercise2.java`, then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
import java.util.ArrayList;

public class Exercise2 {

    public static T firstItem(ArrayList<T> list) {
        return list.get(0);
    }

    public static void main(String[] args) {
        ArrayList<double> prices = new ArrayList<>();
        prices.add(450.0);
        prices.add(1200.5);

        ArrayList<String> names = new ArrayList<>();
        names.add("Rahim");
        names.add(25);                     // meant to add the name "Karim"

        String firstPrice = firstItem(prices);
        Pair<String> student = new Pair<>("Nusrat", 3.85);

        System.out.println("First price: " + firstPrice);
        System.out.println("First name : " + firstItem(names));
        System.out.println("Names      : " + names);
        System.out.println("Student    : " + student);
    }
}
```

When it's fixed, it should print:

```
First price: 450.0
First name : Rahim
Names      : [Rahim, Karim]
Student    : Nusrat = 3.85
```

**Tip:** one of the bugs only shows up after you've fixed the others.

> **বাংলায়:** এই প্রোগ্রামে **৫টি ভুল** আছে, আর কোনোটার কারণেই এটা কম্পাইল হবে না। এটা এই ফোল্ডারের `Pair` ক্লাস ব্যবহার করে। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। একটা bug বাকিগুলো ঠিক করার পরেই দেখা যাবে।

---

## Exercise 3: Generic Methods for a Social Media Post ⭐⭐ (Medium)

A post received these reactions and ratings:

```java
String[] reactions = {"like", "love", "like", "wow", "like", "love"};
Integer[] ratings = {5, 4, 5, 3, 5, 4};
```

Write these **generic static methods** in `Exercise3.java` and use each one with **both** arrays:

1. `printAll(String title, T[] items)`: prints `=== title ===`, then every item numbered from 1.
2. `countOf(T[] items, T target)`: how many items are equal to `target` (use `equals`, not `==`).
3. `lastItem(T[] items)`: returns the last item.
4. `mostFrequent(T[] items)`: returns a **`Pair<T, Integer>`** holding the most frequent item and how many times it appears. (Hint: you can call `countOf` inside it.)

Expected output:

```
=== Reactions ===
1. like
2. love
3. like
4. wow
5. like
6. love
'like' count  : 3
Last reaction : love
Most frequent : like = 3

=== Ratings ===
1. 5
2. 4
3. 5
4. 3
5. 5
6. 4
Count of 5    : 3
Last rating   : 4
Most frequent : 5 = 3
```

Why must `ratings` be an `Integer[]` and not an `int[]`? Answer in a comment.

> **বাংলায়:** একটা পোস্টে কিছু reaction আর rating এসেছে। `Exercise3.java`-তে চারটি **generic static method** লেখো এবং প্রতিটি **দুটো** array দিয়েই ব্যবহার করো: সব আইটেম নম্বরসহ প্রিন্ট করা, কোনো আইটেম কতবার আছে গোনা (`==` নয়, `equals`), শেষ আইটেম ফেরত দেওয়া, আর সবচেয়ে বেশিবার আসা আইটেম ও তার সংখ্যা একটা `Pair<T, Integer>` হিসেবে ফেরত দেওয়া। `ratings` কেন `int[]` না হয়ে `Integer[]` হতে হবে, সেটা কমেন্টে লেখো।

---

## Exercise 4: A Bounded Ledger ⭐⭐ (Medium)

1. In `Ledger.java`, write a generic class `Ledger<T extends Number>` that stores amounts in an `ArrayList<T>`, with:
   - `add(T amount)`
   - `total()` and `average()` (both return `double`)
   - `largest()`, which returns a **`T`** (so an `Integer` ledger gives back an `Integer`)
   - `countAbove(double limit)`: how many amounts are greater than `limit`
2. In `Exercise4.java`, write a **bounded generic method** `printSummary(String title, Ledger<T> ledger, int limit)` that prints the four results.
3. Use it with a `Ledger<Double>` of bank deposits (1500.0, 250.75, 8000.0, 999.25; limit 1000) and a `Ledger<Integer>` of post likes (120, 45, 300, 87; limit 100).
4. Store `likes.largest()` in an `int` without a cast and print it.
5. Add a commented-out `Ledger<String>` line with the compiler error it gives.

Expected output:

```
=== Bank deposits ===
Total     : 10750.0
Average   : 2687.5
Largest   : 8000.0
Above 1000 : 2

=== Post likes ===
Total     : 552.0
Average   : 138.0
Largest   : 300
Above 100 : 2

Best post got 300 likes
```

> **বাংলায়:** `Ledger.java`-তে একটা bounded generic ক্লাস `Ledger<T extends Number>` লেখো, যেটা যেকোনো সংখ্যা-টাইপের পরিমাণ রাখবে: `add`, `total`, `average`, `largest` (যেটা **`T`** ফেরত দেবে, ফলে Integer ledger থেকে Integer-ই আসবে) আর `countAbove`। তারপর `Exercise4.java`-তে একটা bounded generic method `printSummary` লিখে ব্যাংক ডিপোজিটের `Ledger<Double>` আর পোস্টের লাইকের `Ledger<Integer>` দুটোর সারাংশই প্রিন্ট করো। কমেন্টে `Ledger<String>` লিখলে কী error আসে সেটাও লেখো।

---

## Exercise 5: Undo with a Generic Stack ⭐⭐⭐ (Challenging)

A **stack** is a "last in, first out" collection, like a pile of plates: you always take the top one. Browsers use one for the Back button, and apps use one for Undo.

1. In `HistoryStack.java`, write a generic class `HistoryStack<T>` backed by an `ArrayList<T>`, with:
   - `push(T item)`: put an item on top;
   - `pop()`: remove and return the top item; if the stack is empty, **throw an `IllegalStateException`** with the message `Nothing to undo: the stack is empty`;
   - `peek()`: return the top item without removing it;
   - `isEmpty()`, `size()`, and a `toString()` that returns the list followed by ` <- top`.
2. **Part A (browser):** push four sites onto a `HistoryStack<String>`, press Back twice, and show where you are now.
3. **Part B (bank undo):** use a `HistoryStack<Pair<String, Double>>` to record transactions: Deposit 5000.0, Withdraw 1200.0, Deposit 300.0. Keep a running balance. Then **undo four times**, reversing each transaction's effect on the balance. The fourth undo must fail gracefully: catch the exception and print its message.
4. Write a generic method `printStack(String label, HistoryStack<T> stack)` and use it for both stacks.

Expected output:

```
=== Part A: Browser ===
History (4): [google.com, github.com, stackoverflow.com, docs.oracle.com] <- top
Back from: docs.oracle.com
Back from: stackoverflow.com
Now on   : github.com
History (2): [google.com, github.com] <- top

=== Part B: Bank ===
Transactions (3): [Deposit = 5000.0, Withdraw = 1200.0, Deposit = 300.0] <- top
Balance: 4100.0
Undo Deposit = 300.0 -> balance 3800.0
Undo Withdraw = 1200.0 -> balance 5000.0
Undo Deposit = 5000.0 -> balance 0.0
Undo failed: Nothing to undo: the stack is empty
```

> **বাংলায়:** **Stack** হলো "শেষে এলে আগে যায়" (LIFO) ধরনের collection, থালার স্তূপের মতো: সবসময় ওপরেরটা নাও। ব্রাউজারের Back বাটন আর অ্যাপের Undo এভাবেই কাজ করে। `HistoryStack.java`-তে `ArrayList` দিয়ে একটা generic `HistoryStack<T>` বানাও: `push`, `pop` (খালি থাকলে `IllegalStateException` ছুড়বে), `peek`, `isEmpty`, `size` আর `toString`। **Part A:** একটা `HistoryStack<String>`-এ চারটি সাইট push করে দুইবার Back চাপো। **Part B:** `HistoryStack<Pair<String, Double>>` দিয়ে ব্যাংকের লেনদেন রেকর্ড করো আর ব্যালেন্স হিসাব রাখো, তারপর চারবার undo করো; প্রতিবার লেনদেনের প্রভাব উল্টে দাও। চতুর্থ undo ব্যর্থ হবে: exception catch করে তার message প্রিন্ট করো। দুটো stack প্রিন্ট করার জন্য একটা generic method `printStack` লেখো।
