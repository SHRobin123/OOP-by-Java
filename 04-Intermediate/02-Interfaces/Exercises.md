# 02 · Interfaces: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). An extra class or interface written in the same file must **not** be `public`, and it goes **below** the `Exercise` class that has `main`.
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Interfaces exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি class লাগলে এমন নাম দাও, যে নামে এই ফোল্ডারে আগে থেকে কোনো ফাইল নেই (অথবা class-টি তার নিজের ফাইলে রাখো)। একই ফাইলে বাড়তি class বা interface লিখলে সেটা `public` হবে না, আর `main`-ওয়ালা `Exercise` class-এর **নিচে** বসবে। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Ride-Sharing Fares ⭐ (Easy)

You're writing part of a ride-sharing app. Every kind of ride must be able to tell its type and calculate a fare.

1. Write an interface `Ride` with two abstract methods: `String getType()` and `double calculateFare(double km)`.
2. Write two classes that implement it:
   - `BikeRide`: 20 Tk per km
   - `CarRide`: 50 Tk base fare + 40 Tk per km
3. In `main`, put one object of each class into a **`Ride[]` array** and use a loop to print the fare for a 10 km trip:

```
=== Fares for a 10.0 km trip ===
Bike: 200.0 Tk
Car: 450.0 Tk
```

4. **Bonus:** add a third class `CngRide` (30 Tk base fare + 25 Tk per km) and add it to the array. Your loop should not need any change.

> **বাংলায়:** তুমি একটি রাইড-শেয়ারিং অ্যাপের একটি অংশ লিখছ। প্রতিটি রাইডকে নিজের ধরন বলতে আর ভাড়া হিসাব করতে পারতে হবে। `Ride` নামে একটি interface লেখো, যাতে দুটি abstract method থাকবে। তারপর দুটি class লেখো: `BikeRide` (প্রতি কিলোমিটার ২০ টাকা) আর `CarRide` (৫০ টাকা বেস ভাড়া + প্রতি কিলোমিটার ৪০ টাকা)। `main`-এ প্রতিটি class-এর একটি করে object একটি **`Ride[]` array**-তে রেখে loop দিয়ে ১০ কিলোমিটারের ভাড়া প্রিন্ট করো। **বোনাস:** তৃতীয় class `CngRide` যোগ করো (৩০ টাকা বেস + প্রতি কিলোমিটার ২৫ টাকা); তোমার loop-এ কোনো পরিবর্তন লাগা উচিত নয়।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program has **6 mistakes** and will not compile. Copy it into `Exercise2.java`, then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
public class Exercise2 {
    public static void main(String[] args) {
        Shippable box = new Shippable();
        Shippable.MAX_WEIGHT = 50.0;
        System.out.println(box.getLabel());
        System.out.println("Cost: " + box.shippingCost());
        System.out.println("Max weight: " + Shippable.MAX_WEIGHT);
    }
}

interface Shippable {
    double MAX_WEIGHT = 30.0;

    double shippingCost() {
        return 0.0;
    }

    String getLabel();
}

class Parcel extends Shippable {
    private double weight;

    public Parcel(double weight) {
        this.weight = weight;
    }

    double shippingCost() {
        return weight * 20;
    }
}
```

When everything is fixed (the box is a `Parcel` of 2.5 kg, and its label is `Parcel (2.5 kg)`), it should print:

```
Parcel (2.5 kg)
Cost: 50.0
Max weight: 30.0
```

**Tip:** the compiler won't show all 6 errors at once. Two of them only appear after you've fixed the others.

> **বাংলায়:** এই প্রোগ্রামে **৬টি ভুল** আছে, তাই এটা কম্পাইল হবে না। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। ঠিক করার পর box হবে ২.৫ কেজির একটি `Parcel`, যার label `Parcel (2.5 kg)`। সাবধান: কম্পাইলার সব error একসাথে দেখাবে না; দুটি ভুল ধরা পড়বে বাকিগুলো ঠিক করার পরে।

---

## Exercise 3: The Campus Smart Card ⭐⭐ (Medium)

Your university gives every student one smart card that works in the **library** and in the **cafeteria**. Model this with **one class and two interfaces**.

1. Interface `LibraryAccess`:
   - a constant `MAX_BOOKS = 3`
   - `boolean borrowBook(String title)`, `void returnBook()`, `int getBorrowedCount()`
2. Interface `CafeteriaPayment`:
   - `boolean payMeal(double price)`, `double getBalance()`
3. Class `StudentCard implements LibraryAccess, CafeteriaPayment` with a student name, the number of borrowed books, and a balance.
   - Borrowing a 4th book is refused. Returning a book makes space again.
   - A meal that costs more than the balance is refused.
4. In `main`, create **one** card for "Mitu Akter" with 300.0 Tk, then store it in **two variables**: `LibraryAccess library = card;` and `CafeteriaPayment cafeteria = card;`. Use only `library` for library work and only `cafeteria` for meals:

```
=== Library (max 3 books) ===
Mitu Akter borrowed "Java: The Complete Reference" (1/3)
Mitu Akter borrowed "Discrete Mathematics" (2/3)
Mitu Akter borrowed "Data Structures" (3/3)
Mitu Akter cannot borrow "Physics I": limit reached.
Mitu Akter returned a book (2/3)
Mitu Akter borrowed "Physics I" (3/3)
Books borrowed: 3

=== Cafeteria ===
Paid 120.0 Tk for a meal. Balance: 180.0
Paid 150.0 Tk for a meal. Balance: 30.0
Meal of 80.0 Tk refused: balance is only 30.0 Tk.
Balance left: 30.0
```

5. At the end of `main`, write `library.payMeal(50.0);`, see what the compiler says, then turn it into a comment explaining **why** it doesn't compile even though the object *can* pay for meals.

> **বাংলায়:** তোমার বিশ্ববিদ্যালয় প্রত্যেক ছাত্রকে একটি স্মার্ট কার্ড দেয়, যা **লাইব্রেরি** আর **ক্যাফেটেরিয়া** দুই জায়গাতেই চলে। এটা মডেল করো **একটি class আর দুটি interface** দিয়ে: `LibraryAccess` (constant `MAX_BOOKS = 3` আর বই নেওয়া-ফেরত দেওয়ার method) আর `CafeteriaPayment` (খাবারের দাম দেওয়া আর ব্যালেন্স দেখা)। `StudentCard` দুটোই implement করবে: চতুর্থ বই নেওয়া যাবে না, আর ব্যালেন্সের চেয়ে দামি খাবার কেনা যাবে না। `main`-এ একটি কার্ডকে **দুটি variable**-এ রাখো (`library` আর `cafeteria`), আর লাইব্রেরির কাজ শুধু `library` দিয়ে, খাবারের কাজ শুধু `cafeteria` দিয়ে করো। শেষে `library.payMeal(50.0);` লিখে দেখো কম্পাইলার কী বলে, তারপর সেটা কমেন্ট করে ব্যাখ্যা লেখো: object খাবারের দাম দিতে পারলেও এটা কেন কম্পাইল হয় না।

---

## Exercise 4: Predict the Output ⭐⭐ (Medium)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
public class Exercise4 {
    public static void main(String[] args) {
        Notification a = new EmailAlert();
        Notification b = new PushAlert();
        a.send("Exam on Sunday");
        b.send("Exam on Sunday");
        System.out.println(a.priority() + " " + b.priority());
        System.out.println(a.priority() + b.priority() + " points");
        System.out.println(Notification.format("Done"));
        Notification[] all = { b, a, b };
        int total = 0;
        for (int i = 0; i < all.length; i++) {
            total = total + all[i].priority();
        }
        System.out.println("Total priority: " + total);
    }
}

interface Notification {
    int DEFAULT_PRIORITY = 1;

    void send(String message);

    default int priority() {
        return DEFAULT_PRIORITY;
    }

    static String format(String text) {
        return "[" + text + "]";
    }
}

class EmailAlert implements Notification {
    public void send(String message) {
        System.out.println("Email: " + Notification.format(message));
    }
}

class PushAlert implements Notification {
    public void send(String message) {
        System.out.println("Push: " + message + "!");
    }

    public int priority() {
        return DEFAULT_PRIORITY + 2;
    }
}
```

1. Put your prediction as a comment at the top of `Exercise4.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Careful: think about which `priority()` runs for each object, and look closely at the line ending in `" points"`. 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise4.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। সাবধান: প্রতিটি object-এর জন্য কোন `priority()` চলছে ভাবো, আর `" points"` দিয়ে শেষ হওয়া লাইনটা খুব খেয়াল করে দেখো।

---

## Exercise 5: Food Delivery Checkout ⭐⭐⭐ (Challenging)

You're building the checkout of a food delivery app. Use **everything** from this topic: abstract methods, a constant, a default method, a static method, a functional interface, and interface types.

1. Interface `FoodItem`:
   - constant `VAT_RATE = 0.05`
   - abstract methods `String getName()` and `double getPrice()`
   - a **default** method `getPriceWithVat()` (price + VAT)
   - a **static** method `total(FoodItem[] items)` that adds up the prices **with VAT**
2. A **functional interface** `MealDiscount` (use `@FunctionalInterface`) with one method: `double apply(double amount)`.
3. Classes:
   - `MenuItem implements FoodItem` (a name and a price)
   - `StudentDiscount implements MealDiscount`: 10% off
   - `CouponDiscount implements MealDiscount`: a fixed amount off (given in the constructor), never below 0
   - `NoDiscount implements MealDiscount`: no change
   - `FoodOrder`: has a customer name, a `FoodItem[]` and a `MealDiscount`, plus a method `printBill()`. **`FoodOrder` must not know which discount class it got**: it only uses the `MealDiscount` type.
4. In `main`, create the items Chicken Burger (400.0), French Fries (120.0) and Lemonade (80.0), and three orders with the **same items** but different discounts (student for Rafi, a 100 Tk coupon for Sadia, none for Karim):

```
VAT rate: 0.05

--- Order for Rafi ---
  Chicken Burger -> 420.0
  French Fries -> 126.0
  Lemonade -> 84.0
  Total with VAT : 630.0
  After discount : 567.0

--- Order for Sadia ---
  Chicken Burger -> 420.0
  French Fries -> 126.0
  Lemonade -> 84.0
  Total with VAT : 630.0
  After discount : 530.0

--- Order for Karim ---
  Chicken Burger -> 420.0
  French Fries -> 126.0
  Lemonade -> 84.0
  Total with VAT : 630.0
  After discount : 630.0
```

5. Think about it: if next month the app adds a "Ramadan 15% off" discount, which classes would you have to change? (Write your answer as a comment.)

> **বাংলায়:** তুমি একটি ফুড ডেলিভারি অ্যাপের চেকআউট বানাচ্ছ। এই টপিকের **সবকিছু** ব্যবহার করো: abstract method, constant, default method, static method, functional interface আর interface টাইপ। `FoodItem` interface-এ থাকবে VAT-এর constant, দুটি abstract method, VAT-সহ দামের জন্য একটি **default** method, আর VAT-সহ মোট দামের জন্য একটি **static** method। `MealDiscount` হবে একটি **functional interface**। তারপর `MenuItem`, তিন ধরনের discount class আর `FoodOrder` লেখো। খেয়াল রাখবে: `FoodOrder` জানবে না সে কোন discount class পেয়েছে, সে শুধু `MealDiscount` টাইপ ব্যবহার করবে। `main`-এ একই খাবার দিয়ে তিনটি অর্ডার বানিয়ে ভিন্ন ভিন্ন discount দাও। শেষে ভাবো: আগামী মাসে অ্যাপে "রমজান ১৫% ছাড়" যোগ হলে কোন কোন class বদলাতে হবে? উত্তর কমেন্টে লেখো।
