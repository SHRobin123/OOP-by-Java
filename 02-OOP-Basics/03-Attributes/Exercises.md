# 03 · Attributes: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). For example, `Product`, `Book` and `Order` are already taken here.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Attributes exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও যা এই ফোল্ডারের কোনো ফাইলে আগে থেকে ব্যবহার হয়নি (যেমন `Product`, `Book`, `Order` এখানে আগেই আছে), অথবা ক্লাসটি নিজের আলাদা ফাইলে রাখো। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Movie: Defaults First, Then Values ⭐ (Easy)

Create `Movie.java` for a streaming app, with these attributes and **no constructor**:

- `title` (text), `releaseYear` (whole number), `rating` (decimal), `isReleased` (true/false)
- `genre` (text), with the **starting value** `"Drama"`

Then, in `Exercise1.java`:

1. Create `Movie m1 = new Movie();` and print all five attributes **before** setting anything.
2. Set `title`, `releaseYear`, `rating` and `isReleased` with the dot operator (leave `genre` alone), and print all five again.
3. Create `m2`, set **only** its title, and print its five attributes, to show that `m1`'s values didn't leak into `m2`.

Expected output:

```
--- m1 before ---
Title    : null
Year     : 0
Rating   : 0.0
Released : false
Genre    : Drama
--- m1 after ---
Title    : The Dhaka Code
Year     : 2024
Rating   : 7.8
Released : true
Genre    : Drama
--- m2 ---
Title    : Rainy Season
Year     : 0
Rating   : 0.0
Released : false
Genre    : Drama
```

**Tip:** you're allowed to add a method `show()` to `Movie` that prints the five lines, so you don't repeat them three times.

> **বাংলায়:** একটি স্ট্রিমিং অ্যাপের জন্য `Movie.java` বানাও, **কোনো constructor ছাড়া**। Attribute থাকবে `title`, `releaseYear` (পূর্ণসংখ্যা), `rating` (দশমিক), `isReleased` (true/false), আর `genre`, যার **শুরুর মান** `"Drama"`। `Exercise1.java`-তে প্রথমে `new Movie()` দিয়ে `m1` বানিয়ে কিছু সেট করার **আগেই** পাঁচটি attribute প্রিন্ট করো। তারপর ডট অপারেটর দিয়ে `title`, `releaseYear`, `rating` আর `isReleased` সেট করে (genre-এ হাত দেবে না) আবার প্রিন্ট করো। শেষে `m2` বানিয়ে **শুধু** তার title সেট করে প্রিন্ট করো, যাতে দেখা যায় `m1`-এর মান `m2`-তে চলে আসেনি। পাঁচ লাইন তিনবার না লিখে চাইলে `Movie`-তে একটি `show()` মেথড যোগ করতে পারো।

---

## Exercise 2: Instance, Local or Static? ⭐ (Easy)

```java
public class Exercise2 {
    public static void main(String[] args) {
        LikeButton a = new LikeButton();
        LikeButton b = new LikeButton();
        a.label = "Post A";
        a.press();
        a.press();
        b.press();
        System.out.println(a.likes + " " + b.likes + " " + LikeButton.allLikes);
        System.out.println(a.label + " / " + b.label);
    }
}

class LikeButton {
    String label;
    int likes;
    static int allLikes;

    void press() {
        int step = 1;
        likes = likes + step;
        allLikes = allLikes + step;
        System.out.println("Liked! likes = " + likes + ", allLikes = " + allLikes);
    }
}
```

**Part A.** At the top of `Exercise2.java`, write a comment that classifies each of these variables as **instance**, **local** or **static**: `label`, `likes`, `allLikes`, `step`, `a`, `b`.

**Part B.** **Without running it**, write down exactly what the program prints.

**Part C.** Paste the code below your comments, run it, and for every line you got wrong, write one sentence explaining why.

(Careful: the last line prints something about `b.label`, which nobody ever set. 🙂)

> **বাংলায়:** **Part A:** `Exercise2.java`-এর শুরুতে কমেন্টে লেখো, `label`, `likes`, `allLikes`, `step`, `a`, `b` এই ভেরিয়েবলগুলোর প্রতিটি **instance**, **local** নাকি **static**। **Part B:** **রান না করে** লেখো প্রোগ্রামটি ঠিক কী প্রিন্ট করবে। **Part C:** কমেন্টের নিচে কোড পেস্ট করে রান করো, আর যে লাইনগুলো ভুল হয়েছে, প্রতিটির জন্য এক বাক্যে লেখো কেন। সাবধান: শেষ লাইনে `b.label` প্রিন্ট হয়, যেটা কেউ কখনো সেট করেনি!

---

## Exercise 3: Inventory Manager ⭐⭐ (Medium)

Use the `Product` class that is **already in this folder** (don't copy it, don't change it). In `Exercise3.java`:

1. Create three products:

   | Variable | Name | Price | Stock |
   |---|---|---|---|
   | `laptop` | Laptop Pro 14 | 65000.0 | 10 |
   | `mouse` | Wireless Mouse | 450.0 | 120 |
   | `keyboard` | Mechanical Keyboard | 3200.0 | 35 |

2. Set the category of the laptop to `"Computers"`, and of the mouse and keyboard to `"Accessories"`.
3. A customer buys 4 mice: update the mouse's stock.
4. 20 keyboards arrive from the supplier: update the keyboard's stock.
5. The laptop goes on sale with a 15% discount: set `discountPercent` and `isOnSale`, and reduce `price` using the old price.
6. Print all three products with `showDetails()`, with an empty line after each.
7. Calculate the **total inventory value** (price × stock, added up for all three) in a **local variable** and print it.
8. Print how many products exist, using the **static** field.

The last part of your output must be:

```
Total inventory value: 780700.0 Tk
Products in the system: 3
```

> **বাংলায়:** এই ফোল্ডারে **আগে থেকেই থাকা** `Product` ক্লাসটি ব্যবহার করো (কপি করবে না, বদলাবেও না)। টেবিল অনুযায়ী তিনটি পণ্য বানাও। ল্যাপটপের ক্যাটাগরি `"Computers"`, মাউস আর কিবোর্ডের `"Accessories"` সেট করো। একজন কাস্টমার ৪টি মাউস কিনেছে: মাউসের স্টক আপডেট করো। সাপ্লায়ার থেকে ২০টি কিবোর্ড এসেছে: কিবোর্ডের স্টক আপডেট করো। ল্যাপটপে ১৫% ছাড়: `discountPercent` আর `isOnSale` সেট করো, আর পুরোনো দাম থেকে হিসাব করে `price` কমাও। `showDetails()` দিয়ে তিনটি পণ্যই প্রিন্ট করো। তারপর একটি **local variable**-এ **মোট ইনভেন্টরি মূল্য** (প্রতিটির দাম × স্টক, তিনটির যোগফল) হিসাব করে প্রিন্ট করো, আর **static** field দিয়ে মোট পণ্যের সংখ্যা প্রিন্ট করো। আউটপুটের শেষ দুই লাইন ওপরের মতো হতে হবে।

---

## Exercise 4: Find and Fix the Bugs ⭐⭐ (Medium)

This program has **5 mistakes**. The compiler finds four of them (in two rounds). The fifth produces **no error message at all**: the program runs, but the output is wrong. Copy the code into `Exercise4.java`, fix all five, and add a comment next to each fix saying what was wrong.

```java
public class Exercise4 {
    public static void main(String[] args) {
        Course c = new Course("CSE 1203", "Object Oriented Programming", 3.0);
        c.show();

        c.Title = "OOP with Java";
        c.credits = "3.0";

        int enrolled;
        enrolled = enrolled + 1;
        System.out.println("Enrolled: " + enrolled);

        c.show();
        c.showRoom();
    }
}

class Course {
    String code;
    String title;
    double credits;

    Course(String code, String courseTitle, double courseCredits) {
        code = code;
        title = courseTitle;
        credits = courseCredits;
    }

    void show() {
        String room = "Room 402";
        System.out.println(code + ": " + title + " (" + credits + " credits)");
    }

    void showRoom() {
        System.out.println("Class room: " + room);
    }
}
```

When everything is fixed, it must print **exactly**:

```
CSE 1203: Object Oriented Programming (3.0 credits)
Enrolled: 1
CSE 1203: OOP with Java (3.0 credits)
Class room: Room 402
```

**Tip:** after the compiler is happy, compare your output with the expected output above, line by line. The silent bug is in the README's mistakes table.

> **বাংলায়:** এই প্রোগ্রামে **৫টি ভুল** আছে। কম্পাইলার চারটি ধরবে (দুই দফায়)। পঞ্চমটির জন্য **কোনো error message-ই আসবে না**: প্রোগ্রাম চলবে, কিন্তু আউটপুট ভুল হবে। কোডটি `Exercise4.java`-তে কপি করে পাঁচটি ভুলই ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। সব ঠিক হলে হুবহু ওপরের আউটপুট আসতে হবে। কম্পাইলার সন্তুষ্ট হওয়ার পর তোমার আউটপুট লাইন ধরে ধরে মিলিয়ে দেখো; নীরব বাগটা README-র ভুলের টেবিলেই আছে।

---

## Exercise 5: Cricket Scoreboard ⭐⭐⭐ (Challenging)

Build the scoreboard for the start of a cricket innings.

**`Batter.java`** (model class):

- instance attributes: `name`, `runs`, `ballsFaced`
- a **static** attribute `teamTotal`: the team's score, shared by all batters
- a constructor that takes the name
- `play(int runsOnThisBall)`: one ball faced. Add the runs to this batter's `runs`, add 1 to `ballsFaced`, **and** add the runs to `teamTotal`.
- `double strikeRate()`: returns runs × 100 ÷ balls faced. A batter who hasn't faced a ball yet must get `0.0`, not `NaN`.
- `showScore()`: prints one line, as in the output below.

**`Exercise5.java`** (Main class):

1. Create three batters: Rafi, Tanvir and Arif.
2. Rafi faces five balls and scores 4, 0, 1, 6, 2. Tanvir faces four balls and scores 1, 0, 0, 4. Arif hasn't batted yet.
3. The bowlers gave away 3 extras (wides). Extras belong to no batter: store them in a **local** variable and add them to `teamTotal` only.
4. Print each batter's score, the extras and the team total.
5. In a comment, answer: why must `runs` be an instance variable but `teamTotal` static? What would go wrong if `teamTotal` were an instance variable?

Expected output:

```
Rafi: 13 (5 balls) SR 260.0
Tanvir: 5 (4 balls) SR 125.0
Arif: 0 (0 balls) SR 0.0
Extras: 3
Team total: 21
```

**Bonus:** remove the "0 balls" check from `strikeRate()` and run again. What does Arif's line print, and why?

> **বাংলায়:** একটি ক্রিকেট ইনিংসের শুরুর স্কোরবোর্ড বানাও। `Batter.java`-তে থাকবে instance attribute `name`, `runs`, `ballsFaced`; আর একটি **static** attribute `teamTotal`, যা দলের স্কোর এবং সব ব্যাটারের মধ্যে শেয়ার করা। নাম নেয় এমন একটি constructor লেখো। `play(int runsOnThisBall)` মানে একটি বল খেলা: এই ব্যাটারের `runs`-এ রান যোগ করো, `ballsFaced` এক বাড়াও, **আর** `teamTotal`-এও রান যোগ করো। `strikeRate()` ফেরত দেবে রান × ১০০ ÷ বল; যে ব্যাটার এখনো কোনো বল খেলেনি, তার জন্য `NaN` নয়, `0.0` আসতে হবে। `showScore()` ওপরের আউটপুটের মতো এক লাইন প্রিন্ট করবে। `Exercise5.java`-তে তিনজন ব্যাটার বানাও; Rafi পাঁচ বলে করে 4, 0, 1, 6, 2 আর Tanvir চার বলে 1, 0, 0, 4; Arif এখনো ব্যাট করেনি। বোলাররা ৩টি অতিরিক্ত রান (ওয়াইড) দিয়েছে; এগুলো কোনো ব্যাটারের নয়, তাই একটি **local** ভেরিয়েবলে রেখে শুধু `teamTotal`-এ যোগ করো। সবার স্কোর, extras আর দলের মোট রান প্রিন্ট করো। শেষে কমেন্টে উত্তর দাও: `runs` কেন instance variable, কিন্তু `teamTotal` কেন static হতে হবে? `teamTotal` instance variable হলে কী সমস্যা হতো? **বোনাস:** `strikeRate()` থেকে "০ বল" পরীক্ষাটি সরিয়ে আবার রান করো। Arif-এর লাইনে কী প্রিন্ট হয়, আর কেন?
