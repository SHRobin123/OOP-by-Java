# 05 · Constructors: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). For example, put the `Book` class of Exercise 1 in its own file, `Book.java`. (`Student`, `Player`, `AppSettings`, `BankAccount`, `Order`, `Post` and `BuggyPost` are already taken.)
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Constructors exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও, যে নামে এই ফোল্ডারে আগে থেকে কোনো ফাইল নেই (অথবা ক্লাসটা নিজের আলাদা ফাইলে রাখো), যেমন Exercise 1-এর `Book` ক্লাস রাখো `Book.java` ফাইলে। `Student`, `Player`, `AppSettings`, `BankAccount`, `Order`, `Post` আর `BuggyPost` নামগুলো আগেই ব্যবহার হয়ে গেছে। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Library Books ⭐ (Easy)

Your university library is going digital. Write a model class `Book` (in `Book.java`) with:

- fields: `title`, `author`, `price` (decimal) and `isAvailable` (boolean)
- a **parameterized constructor** that takes `title`, `author` and `price`, and uses `this.` to store them. Every new book is on the shelf, so the constructor also sets `isAvailable` to `true` (it is **not** a parameter).
- a method `showInfo()` that prints one line: title, author, price, and "Available" or "Borrowed".

In `Exercise1.java`, create **three books in one line each** and call `showInfo()` on all of them:

```
===== Library =====
Java: The Complete Reference by Herbert Schildt | 1250.0 Tk | Available
...
```

**Bonus:** add a method `borrow()` that sets `isAvailable` to `false`, but prints a "Sorry, already borrowed" message if the book is already out. Borrow the same book twice.

> **বাংলায়:** তোমার বিশ্ববিদ্যালয়ের লাইব্রেরি ডিজিটাল হচ্ছে। `Book.java` ফাইলে `Book` ক্লাস লেখো, যার ফিল্ড `title`, `author`, `price` আর `isAvailable`। একটি **parameterized constructor** লেখো, যা `title`, `author` আর `price` নেবে এবং `this.` দিয়ে ফিল্ডে রাখবে। নতুন বই সবসময় তাকে থাকে, তাই constructor নিজেই `isAvailable`-কে `true` করবে (এটা parameter **নয়**)। `showInfo()` মেথড এক লাইনে বইয়ের সব তথ্য প্রিন্ট করবে। `Exercise1.java`-তে **প্রতিটি বই এক লাইনে** তৈরি করে সবগুলোর `showInfo()` কল করো। **বোনাস:** `borrow()` মেথড যোগ করো, যা `isAvailable`-কে `false` করবে, কিন্তু বই আগেই ধার দেওয়া থাকলে "Sorry" মেসেজ দেখাবে। একই বই দুইবার ধার নিয়ে দেখো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This phone shop program has **5 mistakes**. Four of them stop it from compiling. The fifth compiles without any error but prints the wrong thing. Copy all of it into `Exercise2.java` (a file may contain several classes, but only one of them can be `public`), then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
class Smartphone {
    String brand;
    String model;
    double price;

    void Smartphone(String brand, String model, double price) {
        brand = brand;
        this.model = model;
        this.price = price;
    }

    smartphone(String brand, String model) {
        this(brand, model, 15000);
    }

    void showInfo() {
        System.out.println(brand + " " + model + ": " + price + " Tk");
    }
}

public class Exercise2 {
    public static void main(String[] args) {
        Smartphone p1 = new Smartphone("Samsung", "Galaxy A15", 22000);
        Smartphone p2 = new Smartphone("Walton", "Primo S8");
        Smartphone p3 = new Smartphone();
        Smartphone p4 = Smartphone("Xiaomi", "Redmi 13", 18000);
        p1.showInfo();
        p2.showInfo();
        p3.showInfo();
        p4.showInfo();
    }
}
```

Don't delete any line of `main`. When everything is fixed, the program prints exactly:

```
Samsung Galaxy A15: 22000.0 Tk
Walton Primo S8: 15000.0 Tk
Unknown phone: 0.0 Tk
Xiaomi Redmi 13: 18000.0 Tk
```

**Tips:** the compiler won't show all the errors at once: fix what it reports, compile again, and repeat. When it finally compiles, **check the output carefully**: one bug only shows up there.

> **বাংলায়:** এই ফোন শপ প্রোগ্রামে **৫টি ভুল** আছে। চারটির কারণে কম্পাইল হয় না; পঞ্চমটি কোনো error ছাড়াই কম্পাইল হয়, কিন্তু ভুল জিনিস প্রিন্ট করে। পুরো কোডটি `Exercise2.java`-তে কপি করো (একটি ফাইলে একাধিক ক্লাস থাকতে পারে, কিন্তু `public` হতে পারে শুধু একটি)। তারপর প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। `main`-এর কোনো লাইন মুছবে না; সব ঠিক হলে প্রোগ্রাম ঠিক ওপরের চার লাইন প্রিন্ট করবে। কম্পাইলার সব error একবারে দেখাবে না। আর কম্পাইল হয়ে গেলে **আউটপুট মনোযোগ দিয়ে দেখো**: একটা বাগ শুধু সেখানেই ধরা পড়ে।

---

## Exercise 3: Predict the Output ⭐⭐ (Medium)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
class CoffeeOrder {
    String size;
    String type;
    int sugar;

    CoffeeOrder() {
        this("Medium");
        System.out.println("A");
    }

    CoffeeOrder(String size) {
        this(size, "Latte", 1);
        System.out.println("B");
    }

    CoffeeOrder(String size, String type, int sugar) {
        System.out.println("C");
        this.size = size;
        this.type = type;
        this.sugar = sugar;
    }

    CoffeeOrder(String type, int sugar) {
        this("Small", type, sugar);
        sugar = 5;
        System.out.println("D");
    }

    void show() {
        System.out.println(size + " " + type + ", sugar " + sugar);
    }
}

public class Exercise3 {
    public static void main(String[] args) {
        CoffeeOrder c1 = new CoffeeOrder();
        CoffeeOrder c2 = new CoffeeOrder("Cappuccino", 2);
        CoffeeOrder c3 = new CoffeeOrder("Large");
        c1.show();
        c2.show();
        c3.show();
    }
}
```

1. Put your prediction as a comment at the top of `Exercise3.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Careful: think about **which** constructor each `new` picks, **when** each `println` runs, and what `sugar = 5;` really changes. 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise3.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। সাবধান: প্রতিটি `new` **কোন** constructor বেছে নেয়, প্রতিটি `println` **কখন** চলে, আর `sugar = 5;` আসলে কী বদলায়, সেটা ভালো করে ভাবো!

---

## Exercise 4: Bus Ticket Booking ⭐⭐ (Medium)

You're building the booking system of an intercity bus company. Write a model class `BusTicket` (in `BusTicket.java`):

- fields: `passengerName`, `route`, `seatType` (`"Non-AC"` or `"AC"`), `fare` (decimal), `status`
- **three overloaded constructors**:
  1. `BusTicket(String passengerName, String route, String seatType, double fare)`: the **full** constructor. **Validation:** if the fare is negative, print a warning and use 0. It also sets `status` to `"Booked"` (not a parameter).
  2. `BusTicket(String passengerName, String route)`: a Non-AC seat for 800 Tk.
  3. `BusTicket(String passengerName)`: the route `"Dhaka - Chattogram"`, and then the same defaults as constructor 2.
- **Rule:** only the full constructor may assign the fields. The other two must use **constructor chaining** with `this(...)`. (Constructor 3 should chain to constructor 2, not straight to constructor 1.)
- `void upgradeToAc()`: changes a Non-AC seat to AC and adds 600 Tk to the fare. If the seat is already AC, print a message instead. (To compare two Strings, use `seatType.equals("AC")`, not `==`.)
- `void printTicket()`: prints all the fields.

In `Exercise4.java`, book four tickets: one with each constructor, plus one with a fare of `-50` to test the validation. Upgrade the ticket made with constructor 3, try to upgrade the AC ticket again, then print all four tickets.

> **বাংলায়:** একটি আন্তঃজেলা বাস কোম্পানির বুকিং সিস্টেম বানাচ্ছ। `BusTicket.java` ফাইলে `BusTicket` ক্লাস লেখো, যার ফিল্ড `passengerName`, `route`, `seatType`, `fare` আর `status`। তিনটি **overloaded constructor** লাগবে: (১) সব তথ্যসহ **full** constructor, যা fare মাইনাস হলে সতর্কবার্তা দিয়ে 0 বসাবে, আর `status`-কে `"Booked"` করবে; (২) নাম আর রুট দিলে 800 টাকার Non-AC সিট; (৩) শুধু নাম দিলে রুট `"Dhaka - Chattogram"`, বাকি সব constructor 2-এর মতো। **নিয়ম:** শুধু full constructor ফিল্ডে মান বসাতে পারবে; বাকি দুটিকে `this(...)` দিয়ে **constructor chaining** করতে হবে (constructor 3 কল করবে constructor 2-কে)। `upgradeToAc()` Non-AC সিটকে AC করবে আর ভাড়া 600 টাকা বাড়াবে; আগেই AC হলে একটি মেসেজ দেখাবে (দুটি String তুলনা করতে `==` নয়, `seatType.equals("AC")` ব্যবহার করো)। `Exercise4.java`-তে চারটি টিকিট বুক করো, constructor 3 দিয়ে বানানো টিকিটটা আপগ্রেড করো, AC টিকিটটা আবার আপগ্রেড করার চেষ্টা করো, তারপর চারটি টিকিটই প্রিন্ট করো।

---

## Exercise 5: Social Network User Profile ⭐⭐⭐ (Challenging)

This is the UserProfile exercise from your class. Write a model class `UserProfile` (in `UserProfile.java`) for a small social network:

- fields: `username`, `bio`, a **friends list** and a **posts list**
- a constructor `UserProfile(String username, String bio)`
- `void addFriend(String friendName)`: **Validation:** refuse if `friendName` is the user's own username, or if that person is already a friend.
- `void createPost(String text)`: **Validation:** refuse an empty post (`text.length() == 0`).
- `int getFriendCount()`: returns the number of friends.
- `void displayProfile()`: prints the username, the bio, the friends (with the count), and every post with a number in front of it. If there are no posts, print `(no posts yet)`.
- **Bonus (constructor chaining):** a second constructor `UserProfile(String username)` that uses `this(...)` to give the default bio `"Hey there! I'm new here."`

In `Exercise5.java`, create two profiles (one with each constructor). Add some friends, including one duplicate and one attempt to add yourself. Create two posts and one empty post. Then display both profiles.

**📦 New tool: `ArrayList<String>`.** A user can have any number of friends, but an array has a **fixed size** that you must choose in advance. If you used `new String[10]`, you'd also need a counter, and a check for when the array is full. An `ArrayList` is a list that **grows by itself**. You'll study it properly in 05-Advanced; for this exercise, these lines are all you need:

```java
import java.util.ArrayList;              // first line of the file, above the class

ArrayList<String> friends;               // a field: a list that holds Strings
friends = new ArrayList<>();             // create an EMPTY list (do this in the constructor!)

friends.add("imran_99");                 // add to the end of the list
friends.size()                           // how many items (like array.length)
friends.get(0)                           // the item at position 0 (like array[0])
friends.contains("imran_99")             // true if it's already in the list
System.out.println(friends);             // prints like [imran_99, nafisa.a]
```

**Important:** the lists are **not** parameters of the constructor, but the constructor must still **create** them with `new ArrayList<>()`. If you forget, the field stays `null`, and the program crashes the first time you call `add` or `contains` on it, with a message like this:

```
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "java.util.ArrayList.contains(Object)" because "this.friends" is null
```

(Also: compare two Strings with `.equals()`, for example `friendName.equals(username)`, not with `==`.)

> **বাংলায়:** এটা তোমার ক্লাসের UserProfile অনুশীলনী। একটি ছোট সোশ্যাল নেটওয়ার্কের জন্য `UserProfile.java` ফাইলে `UserProfile` ক্লাস লেখো, যাতে থাকবে `username`, `bio`, একটি **ফ্রেন্ড লিস্ট** আর একটি **পোস্ট লিস্ট**। Constructor নেবে username আর bio। `addFriend()` নিজেকে বা আগে থেকেই ফ্রেন্ড এমন কাউকে যোগ করতে দেবে না; `createPost()` খালি পোস্ট নেবে না; `getFriendCount()` ফ্রেন্ডের সংখ্যা ফেরত দেবে; `displayProfile()` সব তথ্য আর নম্বরসহ প্রতিটি পোস্ট প্রিন্ট করবে। **বোনাস:** `UserProfile(String username)` নামে দ্বিতীয় একটি constructor লেখো, যা `this(...)` দিয়ে ডিফল্ট bio বসাবে।
>
> **নতুন টুল `ArrayList<String>`:** একজন ইউজারের যত খুশি ফ্রেন্ড থাকতে পারে, কিন্তু array-এর আকার **নির্দিষ্ট**, আগেই ঠিক করে দিতে হয়; তার সাথে একটি কাউন্টার আর array ভরে গেছে কি না সেই যাচাইও লাগত। `ArrayList` এমন একটি লিস্ট, যা **নিজে নিজে বড় হয়**। এটা 05-Advanced-এ বিস্তারিত শিখবে; এই অনুশীলনীর জন্য ওপরের কয়েকটি লাইনই যথেষ্ট: `add` (শেষে যোগ), `size` (কয়টা আছে), `get` (নির্দিষ্ট অবস্থানের আইটেম), `contains` (আগে থেকে আছে কি না)।
>
> **জরুরি:** লিস্ট দুটি constructor-এর parameter **নয়**, তবুও constructor-কেই `new ArrayList<>()` দিয়ে এগুলো **তৈরি** করতে হবে। ভুলে গেলে ফিল্ড `null` থেকে যাবে, আর প্রথমবার `add` বা `contains` কল করলেই প্রোগ্রাম ওপরের `NullPointerException` দিয়ে বন্ধ হয়ে যাবে। আর দুটি String তুলনা করতে `==` নয়, `.equals()` ব্যবহার করো।
