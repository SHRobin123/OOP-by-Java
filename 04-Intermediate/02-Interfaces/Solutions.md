# 02 · Interfaces: Solutions

⚠️ **Spoiler warning.** Attempt each exercise on your own **before** reading its solution. Struggling with a problem first is where most of the learning happens. If you're stuck, re-read the README section that matches the exercise, try again, and only then come here. There is often more than one correct answer: if yours works and follows the rules, it's fine.

> **বাংলায়:** ⚠️ **সাবধান, এখানে সমাধান আছে।** প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো, তারপর সমাধান দেখো। নিজে চেষ্টা করার সময়ই সবচেয়ে বেশি শেখা হয়। আটকে গেলে README-এর সংশ্লিষ্ট অংশ আবার পড়ো, আবার চেষ্টা করো, তারপরই কেবল এখানে এসো। একটি সমস্যার প্রায়ই একাধিক সঠিক সমাধান থাকে: তোমারটা যদি ঠিকমতো চলে আর নিয়ম মানে, তাহলে সেটাও সঠিক।

---

## Exercise 1: Ride-Sharing Fares ⭐

### Solution: `Exercise1.java`

```java
public class Exercise1 {

    public static void main(String[] args) {
        // One array of the INTERFACE type holds every kind of ride
        Ride[] rides = { new BikeRide(), new CarRide(), new CngRide() };
        double distance = 10.0;

        System.out.println("=== Fares for a " + distance + " km trip ===");
        for (int i = 0; i < rides.length; i++) {
            System.out.println(rides[i].getType() + ": " + rides[i].calculateFare(distance) + " Tk");
        }
    }
}

// The contract every ride type must follow
interface Ride {

    String getType();

    double calculateFare(double km);
}

class BikeRide implements Ride {

    @Override
    public String getType() {
        return "Bike";
    }

    @Override
    public double calculateFare(double km) {
        return km * 20;                 // 20 Tk per km
    }
}

class CarRide implements Ride {

    @Override
    public String getType() {
        return "Car";
    }

    @Override
    public double calculateFare(double km) {
        return 50 + km * 40;            // 50 Tk base fare + 40 Tk per km
    }
}

// Bonus: a new ride type. The loop in main did not change at all.
class CngRide implements Ride {

    @Override
    public String getType() {
        return "CNG";
    }

    @Override
    public double calculateFare(double km) {
        return 30 + km * 25;            // 30 Tk base fare + 25 Tk per km
    }
}
```

### Output

```
=== Fares for a 10.0 km trip ===
Bike: 200.0 Tk
Car: 450.0 Tk
CNG: 280.0 Tk
```

### Key idea

`Ride` is the contract; `BikeRide`, `CarRide` and `CngRide` each keep the promise in their own way. Because the array has the **interface type** `Ride[]`, the loop only calls `getType()` and `calculateFare()`, the two methods every ride is guaranteed to have. That's why adding `CngRide` (the bonus) needed **no change** to the loop: you just put one more object in the array. This is "programming to an interface".

> **বাংলায়:** `Ride` হলো চুক্তি; `BikeRide`, `CarRide` আর `CngRide` প্রত্যেকে নিজের মতো করে সেই প্রতিশ্রুতি রেখেছে। array-এর টাইপ **interface** `Ride[]` হওয়ায় loop শুধু `getType()` আর `calculateFare()` ডাকে, যে দুটি method প্রতিটি রাইডে থাকার নিশ্চয়তা আছে। এজন্যই বোনাসে `CngRide` যোগ করতে loop-এ **কোনো পরিবর্তন** লাগেনি: array-তে শুধু আরেকটি object বসিয়ে দিলেই হলো। এটাই "programming to an interface"।

---

## Exercise 2: Find and Fix the Bugs ⭐

### The 6 mistakes

| # | Line | What the compiler says | Fix |
|---|---|---|---|
| 1 | `new Shippable()` | `Shippable is abstract; cannot be instantiated` | Create an object of the implementing class: `new Parcel(2.5)` |
| 2 | `Shippable.MAX_WEIGHT = 50.0;` | `cannot assign a value to static final variable MAX_WEIGHT` | Delete the line: interface fields are constants |
| 3 | `double shippingCost() { return 0.0; }` in the interface | `interface abstract methods cannot have body` | `double shippingCost();` |
| 4 | `class Parcel extends Shippable` | `no interface expected here` | `class Parcel implements Shippable` |
| 5 | `double shippingCost()` in `Parcel` (no `public`) | `shippingCost() in Parcel cannot implement shippingCost() in Shippable` and `attempting to assign weaker access privileges; was public` (appears only after fixing 3 and 4) | `public double shippingCost()` |
| 6 | `Parcel` has no `getLabel()` | `Parcel is not abstract and does not override abstract method getLabel() in Shippable` (appears only after fixing 3 and 4) | Add `public String getLabel()` |

### Solution: `Exercise2.java`

```java
public class Exercise2 {
    public static void main(String[] args) {
        Shippable box = new Parcel(2.5);              // FIX 1: an interface can't be created with new; create a Parcel
        // FIX 2: removed "Shippable.MAX_WEIGHT = 50.0;" because interface fields are constants
        System.out.println(box.getLabel());
        System.out.println("Cost: " + box.shippingCost());
        System.out.println("Max weight: " + Shippable.MAX_WEIGHT);
    }
}

interface Shippable {
    double MAX_WEIGHT = 30.0;

    double shippingCost();                            // FIX 3: an abstract interface method has no body

    String getLabel();
}

class Parcel implements Shippable {                   // FIX 4: a class IMPLEMENTS an interface (not extends)
    private double weight;

    public Parcel(double weight) {
        this.weight = weight;
    }

    @Override
    public double shippingCost() {                    // FIX 5: must be public (interface methods are public)
        return weight * 20;
    }

    @Override
    public String getLabel() {                        // FIX 6: every abstract method must be implemented
        return "Parcel (" + weight + " kg)";
    }
}
```

### Output

```
Parcel (2.5 kg)
Cost: 50.0
Max weight: 30.0
```

### Key idea

Each bug breaks one rule of interfaces: you can't create an interface object (1); its fields are `public static final` (2); its abstract methods have no body (3); a class **implements** an interface (4); implemented methods must stay `public` (5); and the contract must be kept **completely** (6). Bugs 5 and 6 only show up in the second round, because the compiler can't check `Parcel` against the contract until `Parcel` is properly declared as implementing it.

> **বাংলায়:** প্রতিটি ভুল interface-এর একটি করে নিয়ম ভেঙেছে: interface-এর object বানানো যায় না (১); এর field মানেই `public static final` (২); abstract method-এর body থাকে না (৩); class interface-কে **implements** করে (৪); implement করা method অবশ্যই `public` থাকবে (৫); আর চুক্তি **পুরোপুরি** মানতে হবে (৬)। ৫ আর ৬ নম্বর ভুল ধরা পড়ে দ্বিতীয় দফায়, কারণ `Parcel` সঠিকভাবে `implements Shippable` না লেখা পর্যন্ত কম্পাইলার এটাকে চুক্তির সাথে মিলিয়ে দেখতে পারে না।

---

## Exercise 3: The Campus Smart Card ⭐⭐

### Solution: `Exercise3.java`

```java
public class Exercise3 {

    public static void main(String[] args) {
        StudentCard card = new StudentCard("Mitu Akter", 300.0);

        // The SAME card object, seen through two different interfaces
        LibraryAccess library = card;
        CafeteriaPayment cafeteria = card;

        System.out.println("=== Library (max " + LibraryAccess.MAX_BOOKS + " books) ===");
        library.borrowBook("Java: The Complete Reference");
        library.borrowBook("Discrete Mathematics");
        library.borrowBook("Data Structures");
        library.borrowBook("Physics I");          // a 4th book: refused
        library.returnBook();
        library.borrowBook("Physics I");          // now it works
        System.out.println("Books borrowed: " + library.getBorrowedCount());

        System.out.println();
        System.out.println("=== Cafeteria ===");
        cafeteria.payMeal(120.0);
        cafeteria.payMeal(150.0);
        cafeteria.payMeal(80.0);                  // only 30.0 left: refused
        System.out.println("Balance left: " + cafeteria.getBalance());

        // library.payMeal(50.0);
        // Does not compile: the variable's type is LibraryAccess, and
        // LibraryAccess has no payMeal() method (error: cannot find symbol).
    }
}

interface LibraryAccess {

    int MAX_BOOKS = 3;                  // public static final

    boolean borrowBook(String title);

    void returnBook();

    int getBorrowedCount();
}

interface CafeteriaPayment {

    boolean payMeal(double price);

    double getBalance();
}

// One class, two contracts
class StudentCard implements LibraryAccess, CafeteriaPayment {

    private final String studentName;
    private int borrowedCount;
    private double balance;

    public StudentCard(String studentName, double balance) {
        this.studentName = studentName;
        this.balance = balance;
        this.borrowedCount = 0;
    }

    // ---------- LibraryAccess ----------

    @Override
    public boolean borrowBook(String title) {
        if (borrowedCount >= MAX_BOOKS) {
            System.out.println(studentName + " cannot borrow \"" + title + "\": limit reached.");
            return false;
        }
        borrowedCount++;
        System.out.println(studentName + " borrowed \"" + title + "\" (" + borrowedCount + "/" + MAX_BOOKS + ")");
        return true;
    }

    @Override
    public void returnBook() {
        if (borrowedCount > 0) {
            borrowedCount--;
            System.out.println(studentName + " returned a book (" + borrowedCount + "/" + MAX_BOOKS + ")");
        }
    }

    @Override
    public int getBorrowedCount() {
        return borrowedCount;
    }

    // ---------- CafeteriaPayment ----------

    @Override
    public boolean payMeal(double price) {
        if (price > balance) {
            System.out.println("Meal of " + price + " Tk refused: balance is only " + balance + " Tk.");
            return false;
        }
        balance = balance - price;
        System.out.println("Paid " + price + " Tk for a meal. Balance: " + balance);
        return true;
    }

    @Override
    public double getBalance() {
        return balance;
    }
}
```

### Output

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

### Key idea

There is only **one** `StudentCard` object, but `library` and `cafeteria` look at it through two different interfaces. Each variable can only call the methods of **its own type**, so `library.payMeal(50.0)` fails with `cannot find symbol`, even though the real object could pay. This is useful in real software: the library system receives a `LibraryAccess` and simply *cannot* touch the student's money. Inside `StudentCard`, the constant `MAX_BOOKS` is used without the interface name, because a class inherits the constants of the interfaces it implements.

**Alternative:** you could keep the titles of the borrowed books in a `String[]` array. That's a nice extension, but the counter is enough to practise the interface ideas.

> **বাংলায়:** `StudentCard` object আছে মাত্র **একটি**, কিন্তু `library` আর `cafeteria` দুটি ভিন্ন interface-এর চোখ দিয়ে সেটাকে দেখে। প্রতিটি variable শুধু **নিজের টাইপের** method ডাকতে পারে, তাই আসল object খাবারের দাম দিতে পারলেও `library.payMeal(50.0)` লিখলে `cannot find symbol` error আসে। বাস্তব সফটওয়্যারে এটা খুব কাজের: লাইব্রেরি সিস্টেম একটি `LibraryAccess` পায়, ফলে ছাত্রের টাকায় হাত দেওয়ার কোনো উপায়ই তার থাকে না। `StudentCard`-এর ভেতরে constant `MAX_BOOKS` interface-এর নাম ছাড়াই ব্যবহার করা হয়েছে, কারণ class যে interface implement করে, তার constant-গুলো সে inherit করে।
>
> **বিকল্প উপায়:** ধার করা বইগুলোর নাম একটি `String[]` array-তে রাখা যেত। সেটা ভালো একটা বাড়তি কাজ, তবে interface-এর ধারণা অনুশীলনের জন্য কাউন্টারই যথেষ্ট।

---

## Exercise 4: Predict the Output ⭐⭐

### Actual output

```
Email: [Exam on Sunday]
Push: Exam on Sunday!
1 3
4 points
[Done]
Total priority: 7
```

### Explanation, line by line

| Code | Printed | Why |
|---|---|---|
| `a.send("Exam on Sunday")` | `Email: [Exam on Sunday]` | `EmailAlert`'s `send()` uses the static method `Notification.format()` |
| `b.send("Exam on Sunday")` | `Push: Exam on Sunday!` | `PushAlert`'s own `send()` |
| `a.priority() + " " + b.priority()` | `1 3` | `EmailAlert` uses the **default** `priority()` (1); `PushAlert` **overrides** it (1 + 2 = 3) |
| `a.priority() + b.priority() + " points"` | `4 points` | Java works left to right: `1 + 3` is **number addition** (4), and only then is `" points"` joined |
| `Notification.format("Done")` | `[Done]` | Static interface method, called on the interface name |
| The loop over `{ b, a, b }` | `Total priority: 7` | 3 + 1 + 3 = 7: each element runs its **own** object's `priority()` |

### Key idea

The variables are all of type `Notification`, but Java always runs the method of the **real object**: the default `priority()` for `EmailAlert`, the overridden one for `PushAlert`. The `" points"` line uses the same left-to-right `+` rule as the last line of Exercise 4 in 01-Variables, just the other way round: here the two numbers come **first**, so they are added (`1 + 3 = 4`) before any text appears; only then is `" points"` joined.

> **বাংলায়:** সব variable-এর টাইপ `Notification` হলেও জাভা সবসময় **আসল object**-এর method চালায়: `EmailAlert`-এর জন্য default `priority()` (1), আর `PushAlert`-এর জন্য override করা সংস্করণ (3)। `" points"`-ওয়ালা লাইনে কাজ করছে সেই একই নিয়ম, যা 01-Variables-এর Exercise 4-এর শেষ লাইনে দেখেছিলে: `+` চিহ্ন বাঁ থেকে ডানে কাজ করে। তবে এবার উল্টো দিক থেকে: এখানে দুটি সংখ্যা **আগে** আছে, তাই কোনো লেখা আসার আগেই সেগুলো যোগ হয়ে যায় (`1 + 3 = 4`), তারপর `" points"` জোড়া লাগে। তাই আউটপুট `4 points`, `13 points` নয়।

---

## Exercise 5: Food Delivery Checkout ⭐⭐⭐

### Solution: `Exercise5.java`

```java
public class Exercise5 {

    public static void main(String[] args) {
        // The same three items for every order
        FoodItem[] items = {
            new MenuItem("Chicken Burger", 400.0),
            new MenuItem("French Fries", 120.0),
            new MenuItem("Lemonade", 80.0)
        };

        System.out.println("VAT rate: " + FoodItem.VAT_RATE);
        System.out.println();

        // Three orders, three different discount rules.
        // FoodOrder itself never changes: it only knows "some MealDiscount".
        FoodOrder order1 = new FoodOrder("Rafi", items, new StudentDiscount());
        FoodOrder order2 = new FoodOrder("Sadia", items, new CouponDiscount(100.0));
        FoodOrder order3 = new FoodOrder("Karim", items, new NoDiscount());

        order1.printBill();
        System.out.println();
        order2.printBill();
        System.out.println();
        order3.printBill();

        // Step 5: a "Ramadan 15% off" discount needs only ONE new class:
        //   class RamadanDiscount implements MealDiscount { ... }
        // FoodOrder, MenuItem and FoodItem don't change at all.
    }
}

// ---------- Interfaces ----------

interface FoodItem {

    double VAT_RATE = 0.05;                       // constant: public static final

    String getName();                             // abstract

    double getPrice();                            // abstract

    default double getPriceWithVat() {            // default: built on getPrice()
        return getPrice() + getPrice() * VAT_RATE;
    }

    static double total(FoodItem[] items) {       // static: a helper for arrays of items
        double sum = 0;
        for (int i = 0; i < items.length; i++) {
            sum = sum + items[i].getPriceWithVat();
        }
        return sum;
    }
}

@FunctionalInterface
interface MealDiscount {

    double apply(double amount);                  // exactly ONE abstract method
}

// ---------- Classes ----------

class MenuItem implements FoodItem {

    private final String name;
    private final double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }
}

class StudentDiscount implements MealDiscount {

    @Override
    public double apply(double amount) {
        return amount - amount * 10 / 100;        // 10% off
    }
}

class CouponDiscount implements MealDiscount {

    private final double amountOff;

    public CouponDiscount(double amountOff) {
        this.amountOff = amountOff;
    }

    @Override
    public double apply(double amount) {
        if (amount - amountOff < 0) {
            return 0.0;                           // never below zero
        }
        return amount - amountOff;
    }
}

class NoDiscount implements MealDiscount {

    @Override
    public double apply(double amount) {
        return amount;
    }
}

class FoodOrder {

    private final String customer;
    private final FoodItem[] items;
    private final MealDiscount discount;

    public FoodOrder(String customer, FoodItem[] items, MealDiscount discount) {
        this.customer = customer;
        this.items = items;
        this.discount = discount;
    }

    public void printBill() {
        System.out.println("--- Order for " + customer + " ---");
        for (int i = 0; i < items.length; i++) {
            System.out.println("  " + items[i].getName() + " -> " + items[i].getPriceWithVat());
        }
        double total = FoodItem.total(items);     // static interface method
        System.out.println("  Total with VAT : " + total);
        System.out.println("  After discount : " + discount.apply(total));
    }
}
```

### Output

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

### Key idea

- `FoodItem` uses all four kinds of interface members: a **constant** (`VAT_RATE`), **abstract** methods (`getName()`, `getPrice()`), a **default** method built on them (`getPriceWithVat()`), and a **static** helper (`FoodItem.total(items)`) that works on a whole array of items.
- `MealDiscount` is a **functional interface**: one abstract method, `apply()`. Each discount class is one small "rule".
- `FoodOrder` stores a `MealDiscount`, not a `StudentDiscount` or `CouponDiscount`. So the **same** `printBill()` code gives three different results depending on which rule object was passed in. Adding a "Ramadan 15% off" rule means writing **one new class**; nothing else changes. This is the *Strategy* pattern you'll meet again in 06-Design-Patterns, and in 05-Advanced you'll be able to write such a rule as a one-line lambda.

**Alternative:** instead of `NoDiscount` you could allow `null` and check for it in `printBill()`. A "do-nothing" class is cleaner: `FoodOrder` never needs an extra `if`.

> **বাংলায়:** `FoodItem` interface-এর চার ধরনের member-ই ব্যবহার করেছে: **constant** (`VAT_RATE`), **abstract** method (`getName()`, `getPrice()`), তাদের ওপর ভিত্তি করে লেখা একটি **default** method (`getPriceWithVat()`), আর পুরো array-এর জন্য একটি **static** helper (`FoodItem.total(items)`)। `MealDiscount` একটি **functional interface**: এতে abstract method একটিই, `apply()`; প্রতিটি discount class একেকটি ছোট "নিয়ম"।
>
> `FoodOrder` রাখে একটি `MealDiscount`, কোনো নির্দিষ্ট `StudentDiscount` বা `CouponDiscount` নয়। তাই **একই** `printBill()` কোড কোন নিয়মের object পেয়েছে তার ওপর নির্ভর করে তিন রকম ফল দেয়। "রমজান ১৫% ছাড়" যোগ করতে শুধু **একটি নতুন class** লিখতে হবে; আর কিছুই বদলাবে না। এটাই *Strategy* pattern, যা 06-Design-Patterns-এ আবার দেখবে; আর 05-Advanced-এ এমন একটি নিয়ম এক লাইনের lambda দিয়েই লিখতে পারবে।
>
> **বিকল্প উপায়:** `NoDiscount`-এর বদলে `null` রেখে `printBill()`-এ সেটা যাচাই করা যেত। কিন্তু "কিছুই না করা" একটি class রাখাই বেশি পরিচ্ছন্ন: তাহলে `FoodOrder`-এ বাড়তি কোনো `if` লাগে না।
