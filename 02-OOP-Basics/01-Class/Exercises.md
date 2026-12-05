# 01 · Class: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). For example, `Student`, `Car` and `Post` are already taken here.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Class exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও যা এই ফোল্ডারের কোনো ফাইলে আগে থেকে ব্যবহার হয়নি (যেমন `Student`, `Car`, `Post` এখানে আগেই আছে), অথবা ক্লাসটি নিজের আলাদা ফাইলে রাখো। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Your First Class: Teacher ⭐ (Easy)

Create a **model class** in its own file, `Teacher.java` (no `main` in it), with:

- three fields: `name` (text), `subject` (text) and `experienceYears` (whole number)
- a constructor that sets all three fields
- a method `introduce()` that prints one sentence about the teacher

Then create `Exercise1.java`, the **Main class**, which creates **two** teachers and calls `introduce()` on each one. Expected output:

```
Hello, I'm Farzana Haque. I teach Object Oriented Programming and have 6 years of experience.
Hello, I'm Mahmudul Hasan. I teach Discrete Mathematics and have 3 years of experience.
```

**Tip:** `Student.java` and `Main.java` in this folder have exactly the shape you need.

> **বাংলায়:** `Teacher.java` নামে আলাদা ফাইলে একটি **model class** বানাও (এতে `main` থাকবে না)। এতে থাকবে তিনটি field: `name`, `subject` আর `experienceYears` (পূর্ণসংখ্যা); তিনটিই সেট করে এমন একটি constructor; আর `introduce()` নামে একটি মেথড, যা শিক্ষক সম্পর্কে এক লাইন প্রিন্ট করবে। তারপর **Main class** হিসেবে `Exercise1.java` বানাও, যেখানে **দুজন** শিক্ষক তৈরি করে প্রত্যেকের ওপর `introduce()` call করবে। এই ফোল্ডারের `Student.java` আর `Main.java` ঠিক এই কাঠামোরই উদাহরণ।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program has **6 mistakes** and will not compile. Copy it into `Exercise2.java`, then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
public class exercise2 {
    public static void main(String[] args) {
        Book novel = new Book("Himu", "Humayun Ahmed", 350.0);
        novel.showDetails();
        novel.Price = 300.0;
        novel.showdetails();
    }
}

Class Book {
    String title;
    String author;
    double price;

    void Book(String bookTitle, String bookAuthor, double bookPrice) {
        title = bookTitle;
        author = bookAuthor;
        price = bookPrice;
    }

    void showDetails() {
        System.out.println(title + " by " + author + ": " + price + " Tk")
    }
}
```

When everything is fixed, it must print:

```
Himu by Humayun Ahmed: 350.0 Tk
Himu by Humayun Ahmed: 300.0 Tk
```

**Tip:** the compiler won't show all 6 errors at once. Fix what it reports, compile again, and repeat. One of the mistakes only shows up as an error on a *different* line from where the mistake is.

> **বাংলায়:** এই প্রোগ্রামে **৬টি ভুল** আছে, তাই এটা কম্পাইল হবে না। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। সব ঠিক হলে ওপরের দুই লাইন প্রিন্ট হবে। কম্পাইলার সব error একবারে দেখাবে না: যা দেখায় ঠিক করো, আবার কম্পাইল করো। একটি ভুলের error আসবে ভুলটা যে লাইনে, তার বদলে *অন্য* একটি লাইনে।

---

## Exercise 3: From Real World to Class: Food Delivery ⭐⭐ (Medium)

You're building part of a food delivery app. Every order has:

- an order ID (whole number)
- the customer's name
- the food item
- the price per item (decimal)
- the quantity (whole number)
- whether it has been delivered yet (a new order is **not** delivered)

1. Write `FoodOrder.java`. **You** choose the field names and types (camelCase!). Add a constructor that takes the first five values. Think about the sixth: does it need to be in the constructor at all?
2. Add two methods:
   - `showOrder()` prints the order on one line, including the **total** (price × quantity) and the delivery status.
   - `markDelivered()` marks the order as delivered and prints a message.
3. In `Exercise3.java`, create the three orders below, show all three, deliver order 102, then show order 102 again.

| ID | Customer | Item | Price | Quantity |
|---|---|---|---|---|
| 101 | Nusrat | Chicken Biryani | 280.0 | 2 |
| 102 | Rafi | Beef Burger | 350.0 | 1 |
| 103 | Tasnim | Mango Lassi | 120.0 | 3 |

Expected output:

```
Order #101 | Nusrat | Chicken Biryani x2 | Total: 560.0 Tk | Delivered: false
Order #102 | Rafi | Beef Burger x1 | Total: 350.0 Tk | Delivered: false
Order #103 | Tasnim | Mango Lassi x3 | Total: 360.0 Tk | Delivered: false
Order #102 delivered to Rafi.
Order #102 | Rafi | Beef Burger x1 | Total: 350.0 Tk | Delivered: true
```

4. In a comment at the top of `FoodOrder.java`, explain in one or two sentences why it has no `main` method.

> **বাংলায়:** তুমি একটি ফুড ডেলিভারি অ্যাপের একটি অংশ বানাচ্ছ। প্রতিটি অর্ডারের আছে: অর্ডার আইডি, কাস্টমারের নাম, খাবারের নাম, প্রতিটির দাম, পরিমাণ, আর ডেলিভারি হয়েছে কি না (নতুন অর্ডার ডেলিভারি হয়নি)। `FoodOrder.java`-তে field-এর নাম আর টাইপ **তুমি নিজে** ঠিক করো (camelCase-এ!)। প্রথম পাঁচটি মান নেয় এমন একটি constructor লেখো; ভেবে দেখো, ষষ্ঠটি constructor-এ রাখার আদৌ দরকার আছে কি না। তারপর দুটি মেথড লেখো: `showOrder()` এক লাইনে অর্ডার দেখাবে (মোট দাম = দাম × পরিমাণ, আর ডেলিভারির অবস্থা সহ), আর `markDelivered()` অর্ডারটিকে ডেলিভারড হিসেবে চিহ্নিত করে একটি মেসেজ প্রিন্ট করবে। `Exercise3.java`-তে টেবিলের তিনটি অর্ডার বানাও, তিনটিই দেখাও, ১০২ নম্বর অর্ডার ডেলিভার করো, তারপর ১০২ আবার দেখাও। শেষে `FoodOrder.java`-এর শুরুতে কমেন্টে এক-দুই বাক্যে লেখো, কেন এতে `main` মেথড নেই।

---

## Exercise 4: Predict the Output ⭐⭐ (Medium)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
public class Exercise4 {
    public static void main(String[] args) {
        Lamp a = new Lamp("Bedroom");
        Lamp b = new Lamp("Kitchen");
        a.turnOn();
        b.turnOn();
        b.turnOff();
        a.brightness = a.brightness + 30;
        b.brightness = 10;
        a.show();
        b.show();
        Lamp c = new Lamp("Hall");
        c.show();
    }
}

class Lamp {
    String room;
    boolean isOn;
    int brightness;

    Lamp(String roomName) {
        room = roomName;
        brightness = 50;
    }

    void turnOn() {
        isOn = true;
        System.out.println(room + " lamp ON");
    }

    void turnOff() {
        isOn = false;
        System.out.println(room + " lamp OFF");
    }

    void show() {
        System.out.println(room + ": on=" + isOn + ", brightness=" + brightness);
    }
}
```

1. Put your prediction as a comment at the top of `Exercise4.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Careful: the Hall lamp is never switched on or off, and the constructor never sets `isOn`. What does it print? 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise4.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। সাবধান: Hall-এর বাতি কখনো জ্বালানো বা নেভানো হয়নি, আর constructor-ও `isOn` সেট করে না। তাহলে কী প্রিন্ট হবে?

---

## Exercise 5: Replace the Loose Variables ⭐⭐⭐ (Challenging)

Here is a program written **without** a class. It works, but it's exactly the mess described in section 1 of the README:

```java
public class Exercise5 {
    public static void main(String[] args) {
        String name1 = "Nusrat";
        String id1 = "261010159";
        int oop1 = 85, math1 = 78, physics1 = 92;

        String name2 = "Rafi";
        String id2 = "261010126";
        int oop2 = 62, math2 = 70, physics2 = 57;

        String name3 = "Tasnim";
        String id3 = "261010171";
        int oop3 = 91, math3 = 88, physics3 = 94;

        System.out.println(name1 + " (" + id1 + ") average: " + (oop1 + math1 + physics1) / 3.0);
        System.out.println(name2 + " (" + id2 + ") average: " + (oop2 + math2 + physics2) / 3.0);
        System.out.println(name3 + " (" + id3 + ") average: " + (oop3 + math3 + physics3) / 3.0);
    }
}
```

(`int oop1 = 85, math1 = 78, physics1 = 92;` declares three `int` variables in one line.)

Rewrite it with a class:

1. Create `StudentRecord.java` with fields for the name, the ID and the three marks, a constructor, and these methods:
   - `double average()`: **returns** the average of the three marks.
   - `char grade()`: **returns** `'A'` if the average is 80 or more, `'B'` if 65 or more, `'C'` if 50 or more, otherwise `'F'`.
   - `void printReportCard()`: prints one line, as in the expected output below.
2. In `Exercise5.java`, store the students as `StudentRecord` objects **in an array**, and print every report card with **one loop**.
3. Add a fourth student, Arif (ID `261010188`, marks 45, 52, 41), by adding **one line**.
4. After the loop, find and print the student with the highest average.
5. In a comment, write two advantages of your class version over the original.

Expected output:

```
Nusrat (261010159) | OOP 85, Math 78, Physics 92 | Average 85.0 | Grade A
Rafi (261010126) | OOP 62, Math 70, Physics 57 | Average 63.0 | Grade C
Tasnim (261010171) | OOP 91, Math 88, Physics 94 | Average 91.0 | Grade A
Arif (261010188) | OOP 45, Math 52, Physics 41 | Average 46.0 | Grade F
Top student: Tasnim (91.0)
```

**Hint:** a method that **returns** a value is written like `double average() { return ...; }`. Whoever calls `s.average()` gets that value back, just like `Math.random()` gives you a number.

> **বাংলায়:** ওপরের প্রোগ্রামটি ক্লাস **ছাড়া** লেখা। এটা চলে, কিন্তু README-এর ১ নম্বর অংশে যে বিশৃঙ্খলার কথা বলা হয়েছে, ঠিক সেটাই। এটাকে ক্লাস দিয়ে নতুন করে লেখো। `StudentRecord.java`-তে নাম, আইডি আর তিনটি নম্বরের field, একটি constructor, আর এই মেথডগুলো রাখো: `average()` তিন নম্বরের গড় **ফেরত দেবে**; `grade()` গড় ৮০ বা বেশি হলে `'A'`, ৬৫ বা বেশি হলে `'B'`, ৫০ বা বেশি হলে `'C'`, নাহলে `'F'` ফেরত দেবে; আর `printReportCard()` ওপরের আউটপুটের মতো এক লাইন প্রিন্ট করবে। `Exercise5.java`-তে স্টুডেন্টদের `StudentRecord` অবজেক্ট হিসেবে **একটি array-তে** রাখো আর **একটি লুপ** দিয়ে সবার রিপোর্ট কার্ড প্রিন্ট করো। **এক লাইন** যোগ করে চতুর্থ স্টুডেন্ট Arif-কে যোগ করো। লুপের পরে সবচেয়ে বেশি গড় যার, তাকে খুঁজে প্রিন্ট করো। শেষে কমেন্টে লেখো, মূল প্রোগ্রামের তুলনায় তোমার ক্লাসভিত্তিক সংস্করণের দুটি সুবিধা। **Hint:** যে মেথড মান ফেরত দেয়, তা লেখা হয় `double average() { return ...; }` এভাবে; `s.average()` call করলে সেই মানটি ফেরত আসে, ঠিক যেমন `Math.random()` একটি সংখ্যা দেয়।
