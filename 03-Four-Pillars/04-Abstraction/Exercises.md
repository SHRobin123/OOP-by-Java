# 04 · Abstraction: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or type the command in VS Code's terminal).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). Names already taken here: `Main`, `Practice`, `Employee`, `FullTimeEmployee`, `PartTimeEmployee`, `Intern`, `Notification`, `EmailNotification`, `SmsNotification`, `PushNotification`, `Loan`, `HomeLoan`, `PersonalLoan`, `Shareable`, `BlogPost`, `Product`. The easiest way: write the extra classes (and interfaces) **without** `public` below your `Exercise` class in the same file.
- Keep fields `private`, and write `@Override` on every method that implements an abstract method.
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Abstraction exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java` … `Exercise5.java`, আর ক্লাসের নাম ফাইলের নামের সাথে মিলিয়ে রাখো। বাড়তি ক্লাস লাগলে এমন নাম দাও যা এই ফোল্ডারের কোনো ফাইলে আগে থেকে নেই (ওপরের তালিকা দেখো), অথবা ক্লাসটা আলাদা ফাইলে রাখো; সবচেয়ে সহজ হলো একই ফাইলে `public` ছাড়া ক্লাস (আর interface) লেখা। field `private` রাখো, আর abstract method implement করা প্রতিটি method-এ `@Override` লেখো। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও।

---

## Exercise 1: Fix the Fake Area ⭐ (Easy)

In 03-Polymorphism, `Shape.area()` returned a fake `0.0`. Fix that design with abstraction:

1. Create an **abstract** class `Shape` with a private `name`, a constructor, `getName()`, two **abstract** methods `area()` and `perimeter()` (both return `double`), and a **concrete** method `describe()` that prints the name, the area and the perimeter (2 decimal places).
2. Create two concrete children: `Circle` (radius) and `Square` (side).
3. In `main`, put one of each into a `Shape[]` array and call `describe()` in a loop.
4. Add the line `Shape s = new Shape("Mystery");`, read the compiler error, then turn the line into a comment with the error message next to it.

```
Circle | area 78.54 | perimeter 31.42
Square | area 16.00 | perimeter 16.00
```

> **বাংলায়:** Polymorphism টপিকে `Shape.area()` একটা নকল `0.0` ফেরত দিত। abstraction দিয়ে ডিজাইনটা ঠিক করো: **abstract** ক্লাস `Shape` বানাও, যেখানে private `name`, constructor, `getName()`, দুটো **abstract** method `area()` আর `perimeter()`, আর একটা **concrete** method `describe()` থাকবে, যা নাম, ক্ষেত্রফল আর পরিসীমা (দুই ঘর দশমিকসহ) প্রিন্ট করে। তারপর দুটো concrete child বানাও: `Circle` (ব্যাসার্ধ) আর `Square` (বাহু)। `main`-এ একটা `Shape[]` অ্যারেতে দুটোকে রেখে লুপে `describe()` ডাকো। শেষে `Shape s = new Shape("Mystery");` লিখে কম্পাইলারের error পড়ো, তারপর লাইনটা কমেন্ট করে পাশে error মেসেজটা লিখে রাখো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program has **5 mistakes** and will not compile. Copy it into `Exercise2.java`, find and fix every mistake, and next to each fix add a comment saying what was wrong. A motorbike's toll fee is `30` Tk (an example value).

```java
public class Exercise2 {
    public static void main(String[] args) {
        Vehicle v = new Vehicle("Generic");
        Vehicle bus = new Bus("Double-decker bus", 60);
        Vehicle bike = new Motorbike("Yamaha FZ");
        bus.describe();
        bike.describe();
    }
}

class Vehicle {
    private String model;

    public Vehicle(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public abstract int getWheels() {
        return 0;
    }

    public abstract double getTollFee();

    public void describe() {
        System.out.println(model + " | wheels: " + getWheels() + " | toll: " + getTollFee() + " Tk");
    }
}

class Bus extends Vehicle {
    private int seats;

    public Bus(String model, int seats) {
        super(model);
        this.seats = seats;
    }

    @Override
    public int getWheels() {
        return 6;
    }

    @Override
    double getTollFee() {
        return 450;
    }
}

class Motorbike extends Vehicle {
    public Motorbike(String model) {
        super(model);
    }

    @Override
    public int getWheels() {
        return 2;
    }
}
```

When everything is fixed, the program must print **exactly**:

```
Double-decker bus | wheels: 6 | toll: 450.0 Tk
Yamaha FZ | wheels: 2 | toll: 30.0 Tk
```

**Tip:** the compiler shows the mistakes in two rounds: fixing the first two reveals the next three.

> **বাংলায়:** এই প্রোগ্রামে **৫টি ভুল** আছে, তাই এটা কম্পাইল হবে না। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। মোটরবাইকের টোল ৩০ টাকা (উদাহরণ মান)। সব ঠিক হলে প্রোগ্রাম হুবহু ওপরের দুই লাইন প্রিন্ট করবে। কম্পাইলার ভুলগুলো দুই দফায় দেখাবে: প্রথম দুটো ঠিক করলে পরের তিনটা সামনে আসবে।

---

## Exercise 3: University Tuition Fees ⭐⭐ (Medium)

A university calculates tuition differently for different students. Build:

- An **abstract** class `UniversityStudent` with private `name`, `studentId`, `credits`; a constructor; getters; two abstract methods `calculateTuition()` (returns `double`) and `getProgram()` (returns `String`); and a concrete `printInvoice()` that prints the name, ID, program, credits and tuition.
- `UndergraduateStudent`: tuition = credits × **5,500** Tk.
- `PostgraduateStudent`: tuition = credits × **7,000** Tk + a **10,000** Tk research fee.
- `ScholarshipStudent extends UndergraduateStudent`: gets a **50% waiver**. Override `calculateTuition()` using `super.calculateTuition()`, and override `getProgram()` to say it's a scholarship.

(All amounts are example values.) In `main`, put at least one of each into a `UniversityStudent[]` array, print every invoice, and print the total tuition the university will collect.

> **বাংলায়:** একটা ইউনিভার্সিটি ভিন্ন ভিন্ন স্টুডেন্টের টিউশন ভিন্নভাবে হিসাব করে। **abstract** ক্লাস `UniversityStudent` বানাও, যেখানে নাম, আইডি, ক্রেডিট, দুটো abstract method (`calculateTuition()` আর `getProgram()`), আর একটা concrete `printInvoice()` থাকবে। `UndergraduateStudent`: ক্রেডিট × ৫,৫০০ টাকা। `PostgraduateStudent`: ক্রেডিট × ৭,০০০ টাকা + ১০,০০০ টাকা রিসার্চ ফি। `ScholarshipStudent` (যেটা `UndergraduateStudent`-কে extend করে) ৫০% ছাড় পায়: `super.calculateTuition()` ব্যবহার করে `calculateTuition()` override করো। সব টাকার পরিমাণ উদাহরণ মান। `main`-এ সব ধরনের স্টুডেন্ট একটা `UniversityStudent[]` অ্যারেতে রেখে প্রতিটি ইনভয়েস প্রিন্ট করো, আর ইউনিভার্সিটি মোট কত টিউশন পাবে তা দেখাও।

---

## Exercise 4: Everyone Who Gets Paid ⭐⭐ (Medium)

A company pays **suppliers** (by invoice) and **freelancers** (by the hour). These two have nothing in common, so they can't share a parent class, but both need to be paid. Use an **interface**:

```java
interface Payable {
    double getPaymentAmount();
    String getPayeeName();
}
```

1. `SupplierInvoice implements Payable`: private `supplierName`, `itemName`, `quantity`, `pricePerItem`. The payment is quantity × price.
2. `Freelancer implements Payable`: private `name`, `hoursWorked`, `hourlyRate`. The payment is hours × rate.
3. In `main`, create a `Payable[]` array with at least two invoices and two freelancers. Loop through it, print who gets how much, and print the total.

**Bonus:** this folder already has the abstract class `Employee`. Create `Consultant extends Employee implements Payable` (a fixed monthly fee): it must implement `Employee`'s two abstract methods **and** `Payable`'s two methods. Add a consultant to your `Payable[]` array. One class, one parent, one interface.

> **বাংলায়:** একটা কোম্পানি **সাপ্লায়ারদের** (ইনভয়েস অনুযায়ী) আর **ফ্রিল্যান্সারদের** (ঘণ্টা অনুযায়ী) টাকা দেয়। এদের মধ্যে কোনো মিল নেই, তাই parent ক্লাস এক হতে পারে না, কিন্তু দুজনকেই টাকা দিতে হবে। তাই ওপরের **interface** `Payable` ব্যবহার করো। `SupplierInvoice`-এ টাকা = পরিমাণ × একক দাম; `Freelancer`-এ টাকা = ঘণ্টা × ঘণ্টাপ্রতি রেট। `main`-এ একটা `Payable[]` অ্যারেতে অন্তত দুটো ইনভয়েস আর দুজন ফ্রিল্যান্সার রেখে কে কত পাবে আর মোট কত, তা প্রিন্ট করো। **বোনাস:** এই ফোল্ডারে আগে থেকেই abstract ক্লাস `Employee` আছে। `Consultant extends Employee implements Payable` বানাও (নির্দিষ্ট মাসিক ফি): এটাকে `Employee`-এর দুটো abstract method **এবং** `Payable`-এর দুটো method, সবগুলোই লিখতে হবে। তারপর একজন consultant-কে তোমার `Payable[]` অ্যারেতে যোগ করো।

---

## Exercise 5: E-commerce Delivery Options ⭐⭐⭐ (Challenging)

An online shop offers several delivery services. Build this design:

```
              Delivery (abstract)               Trackable (interface)
        ┌──────────┼──────────────┐                     │
StandardDelivery  ExpressDelivery  PickupPointDelivery  │
                       └──────── implements ────────────┘
```

1. **`Delivery`** (abstract): private `orderId`, `weightKg`, `distanceKm`.
   - The constructor **validates**: if the weight is 0 or less, print a warning and use the minimum chargeable weight `0.5` kg; if the distance is negative, use `0`.
   - Getters, and three abstract methods: `double calculateCharge()`, `int getEstimatedDays()`, `String getServiceName()`.
   - A concrete `printReceipt()` that prints the order ID, service, weight, charge and estimated days.
2. **`StandardDelivery`**: charge = 60 + 15 × weight; days = 2 if the distance is 50 km or less, otherwise 4.
3. **`ExpressDelivery`**: charge = 120 + 25 × weight + 0.5 × distance; days = 1. It also **implements** the interface below.
4. **`PickupPointDelivery`**: adds a private `pointName`; charge is a flat 40; days = 3; the service name includes the pickup point.
5. **`interface Trackable`** with one method: `String getTrackingCode();`. `ExpressDelivery` returns `"EXP-"` + the order ID.

In `main`: create at least four deliveries (one of them with a weight of `-2`, to trigger the warning) in a `Delivery[]` array. Then:

- print every receipt and the **total** delivery charges,
- find and print the **fastest** delivery (fewest days),
- print the tracking code of every delivery that is `Trackable` (use `instanceof`).

> **বাংলায়:** একটা অনলাইন শপের কয়েক ধরনের ডেলিভারি সার্ভিস আছে। ওপরের ডিজাইনটা বানাও। abstract `Delivery`-র constructor ওজন আর দূরত্ব **যাচাই** করবে (ওজন ০ বা কম হলে সতর্কবার্তা দিয়ে ন্যূনতম ০.৫ কেজি ধরবে; দূরত্ব negative হলে ০), আর এতে থাকবে তিনটি abstract method ও একটা concrete `printReceipt()`। `StandardDelivery`, `ExpressDelivery` আর `PickupPointDelivery` নিজেদের নিয়মে চার্জ আর দিন হিসাব করবে। শুধু `ExpressDelivery` **interface** `Trackable` implement করবে, যার tracking code হবে `"EXP-"` + অর্ডার আইডি। `main`-এ অন্তত চারটি ডেলিভারি একটা `Delivery[]` অ্যারেতে রাখো (একটার ওজন `-2`, যাতে সতর্কবার্তা আসে)। তারপর প্রতিটি রসিদ আর মোট চার্জ প্রিন্ট করো, সবচেয়ে **দ্রুত** ডেলিভারিটা খুঁজে বের করো, আর `instanceof` দিয়ে যেগুলো `Trackable`, সেগুলোর tracking code প্রিন্ট করো।
