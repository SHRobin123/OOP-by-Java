# 02 · Inheritance: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or type the command in VS Code's terminal).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). Names already taken here: `Main`, `Practice`, `Account`, `SavingsAccount`, `CurrentAccount`, `Person`, `Student`, `GraduateStudent`, `Product`, `Electronics`, `Clothing`, `User`, `VerifiedUser`. The easiest way: write the extra classes **without** `public` below your `Exercise` class in the same file.
- Keep fields `private` unless the exercise asks for `protected`. Use `super(...)` in every child constructor.
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Inheritance exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java` … `Exercise5.java`, আর ক্লাসের নাম ফাইলের নামের সাথে মিলিয়ে রাখো। বাড়তি ক্লাস লাগলে এমন নাম দাও যা এই ফোল্ডারের কোনো ফাইলে আগে থেকে নেই (ওপরের তালিকা দেখো), অথবা ক্লাসটা আলাদা ফাইলে রাখো। সবচেয়ে সহজ: একই ফাইলে `Exercise` ক্লাসের নিচে `public` ছাড়া ক্লাসগুলো লেখো। অনুশীলনীতে `protected` চাওয়া না হলে field `private` রাখো, আর প্রতিটি child constructor-এ `super(...)` ব্যবহার করো। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও।

---

## Exercise 1: Vehicle and Car ⭐ (Easy)

1. Create a class `Vehicle` with private fields `brand` and `year`, a constructor, getters, and a method `displayInfo()` that prints both.
2. Create a class `Car` that **extends** `Vehicle` and adds a private field `numberOfDoors`.
   - Its constructor takes all three values and passes `brand` and `year` to the parent with `super(...)`.
   - It overrides `displayInfo()`: first call `super.displayInfo()`, then print the number of doors.
3. In `main`, create one `Vehicle` and one `Car`, call `displayInfo()` on both, and also print `car.getBrand()` to prove the getter was inherited.

Expected output (your values may differ):

```
Brand : Toyota
Year  : 2018
---
Brand : Honda
Year  : 2022
Doors : 4
---
The car's brand (inherited getter): Honda
```

> **বাংলায়:** `Vehicle` ক্লাস বানাও: private field `brand` আর `year`, constructor, getter, আর দুটো তথ্য প্রিন্ট করার জন্য `displayInfo()`। তারপর `Vehicle`-কে **extend** করে `Car` ক্লাস বানাও, যেখানে বাড়তি private field `numberOfDoors`। এর constructor তিনটি মান নেবে এবং `super(...)` দিয়ে `brand` আর `year` parent-কে পাঠাবে। `displayInfo()` override করো: আগে `super.displayInfo()`, তারপর দরজার সংখ্যা। `main`-এ একটা `Vehicle` আর একটা `Car` বানিয়ে দুটোর `displayInfo()` ডাকো, আর `car.getBrand()` প্রিন্ট করে দেখাও যে getter-টা inherit হয়েছে।

---

## Exercise 2: Predict the Output ⭐ (Easy)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
public class Exercise2 {
    public static void main(String[] args) {
        System.out.println("Creating a SmartPhone...");
        SmartPhone p = new SmartPhone("Galaxy A15");
        System.out.println("---");
        p.describe();
        System.out.println("---");
        Phone basic = new Phone("Nokia 105");
        basic.describe();
        System.out.println("Model: " + p.getModel());
    }
}

class Device {
    public Device() {
        System.out.println("A. Device constructor");
    }

    public void describe() {
        System.out.println("I am a device.");
    }
}

class Phone extends Device {
    private String model;

    public Phone(String model) {
        this.model = model;
        System.out.println("B. Phone constructor: " + model);
    }

    public String getModel() {
        return model;
    }

    @Override
    public void describe() {
        super.describe();
        System.out.println("I can make calls.");
    }
}

class SmartPhone extends Phone {
    public SmartPhone(String model) {
        super(model);
        System.out.println("C. SmartPhone constructor");
    }

    @Override
    public void describe() {
        System.out.println("I can browse the internet.");
        super.describe();
    }
}
```

1. Put your prediction as a comment at the top of `Exercise2.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why.

(Two traps: `Phone`'s constructor never writes `super()`, and `SmartPhone.describe()` prints its own line **before** calling `super.describe()`. 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise2.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন। দুটো ফাঁদ আছে: `Phone`-এর constructor-এ কোথাও `super()` লেখা নেই, আর `SmartPhone`-এর `describe()` নিজের লাইন `super.describe()` ডাকার **আগে** প্রিন্ট করে।

---

## Exercise 3: University Members ⭐⭐ (Medium)

A university system stores teachers and office staff. Both have a name and an ID, but each has its own details. Build this **hierarchy**:

```
          UniversityMember
           ┌─────┴─────┐
        Teacher      Officer
```

- `UniversityMember`: private `name`, `memberId`; constructor; getters; override **`toString()`** to return e.g. `"Dr. Ayesha Siddiqua (T-101)"`.
- `Teacher`: adds private `designation` (e.g. `"Assistant Professor"`) and `department`; a method `teach(String courseCode)` that prints e.g. `Dr. Ayesha Siddiqua is teaching CSE-1201`. Override `toString()` so it returns **the parent's text** (use `super.toString()`) plus the designation and department.
- `Officer`: adds private `office` (e.g. `"Exam Controller Office"`); a method `issueCertificate(String studentName)`. Override `toString()` the same way.

In `main`, create two teachers and one officer, print each with just `System.out.println(member);`, and call each child-only method once.

> **বাংলায়:** ইউনিভার্সিটির একটা সিস্টেমে শিক্ষক আর অফিসের কর্মকর্তাদের তথ্য রাখা হয়। দুজনেরই নাম আর আইডি আছে, কিন্তু প্রত্যেকের নিজস্ব তথ্যও আছে। ওপরের মতো একটা **hierarchy** বানাও: `UniversityMember` parent, `Teacher` আর `Officer` তার দুই child। প্রতিটি ক্লাসে `toString()` override করো; child-এর `toString()` অবশ্যই `super.toString()` দিয়ে parent-এর লেখাটা নিয়ে তার সাথে নিজের তথ্য যোগ করবে। `Teacher`-এর নিজস্ব method `teach()`, আর `Officer`-এর `issueCertificate()`। `main`-এ দুজন শিক্ষক আর একজন কর্মকর্তা বানিয়ে শুধু `System.out.println(member);` দিয়ে প্রিন্ট করো, আর child-দের নিজস্ব method একবার করে ডাকো।

---

## Exercise 4: Delivery Orders ⭐⭐ (Medium)

An e-commerce site has three kinds of orders. Build this **multilevel** chain:

```
Order  →  ExpressOrder  →  InternationalOrder
```

- `Order`: private `orderId`, `customerName`, `amount`; constructor; getters.
  - `calculateTotal()` returns `amount + 60` (normal delivery charge).
  - `printReceipt()` prints the order ID, the customer, the amount and the total (using `calculateTotal()`).
- `ExpressOrder extends Order`: `calculateTotal()` returns **`super.calculateTotal()` + 100** (express fee).
- `InternationalOrder extends ExpressOrder`: adds private `country`.
  - `calculateTotal()` returns `super.calculateTotal()` + a **customs duty of 15% of the amount**. (The amount is private in `Order`: how will you get it?)
  - Override `printReceipt()` so it prints `Ship to: <country>` and then the normal receipt.

In `main`, create one order of each kind, all with an amount of `2000`, and print their receipts. Check the totals by hand: `2060.0`, `2160.0`, `2460.0`.

> **বাংলায়:** একটা ই-কমার্স সাইটে তিন ধরনের অর্ডার আছে। `Order → ExpressOrder → InternationalOrder` এই **multilevel** চেইন বানাও। `Order`-এর `calculateTotal()` দেয় দাম + ৬০ টাকা ডেলিভারি চার্জ। `ExpressOrder` তার সাথে `super.calculateTotal()` ব্যবহার করে আরও ১০০ টাকা express fee যোগ করে। `InternationalOrder` আবার `super.calculateTotal()`-এর সাথে দামের ১৫% customs duty যোগ করে (দাম `Order`-এ private, তাহলে সেটা কীভাবে পাবে, ভেবে দেখো)। `InternationalOrder`-এর `printReceipt()` আগে দেশের নাম, তারপর স্বাভাবিক রসিদ প্রিন্ট করবে। `main`-এ ২০০০ টাকার তিন ধরনের তিনটি অর্ডার বানিয়ে রসিদ প্রিন্ট করো, আর হাতে হিসাব করে মোট মিলিয়ে দেখো: `2060.0`, `2160.0`, `2460.0`।

---

## Exercise 5: Library Management System ⭐⭐⭐ (Challenging)

Build a small library system that uses **both hierarchical and multilevel** inheritance:

```
              LibraryItem
             ┌─────┴─────┐
           Book       Magazine
             │
           EBook
```

1. **`LibraryItem`**: private `itemId`, `title`; a **`protected boolean available`** that starts as `true`.
   - `borrow(String memberName)`: if available, mark it unavailable and print who borrowed it; otherwise print that it's already borrowed.
   - `returnItem()`: if it's borrowed, mark it available again; otherwise print that it wasn't borrowed.
   - `toString()` returns e.g. `"[B-001] Amar Bondhu Rashed (available)"` or `"(borrowed)"`.
2. **`Book extends LibraryItem`**: adds `author` and `pages`. `toString()` adds them to the parent's text.
3. **`EBook extends Book`**: adds `fileSizeMb`. An e-book can be borrowed by **any number of members at once**, so override `borrow()` to always succeed and print e.g. `Rafi downloaded the e-book ...`, and override `returnItem()` to print that there's nothing to return. `toString()` adds the file size.
4. **`Magazine extends LibraryItem`**: adds `issueNumber`. Magazines are for the **reading room only**: override `borrow()` to always refuse with a message.

In `main`: create a book, an e-book and a magazine; borrow the book twice (the second time must fail), borrow the e-book twice (both succeed), try to borrow the magazine, return the book twice, and print all three items with `println`. **Bonus:** print the parent chain of `EBook` up to `Object` using `getClass().getSuperclass()`.

> **বাংলায়:** একটা ছোট লাইব্রেরি সিস্টেম বানাও, যেখানে hierarchical আর multilevel দুই ধরনের inheritance-ই থাকবে। `LibraryItem`-এ private `itemId` আর `title`, আর একটা **`protected boolean available`** (শুরুতে `true`); `borrow()` আর `returnItem()` এই ফ্ল্যাগ বদলায়, আর `toString()` অবস্থাসহ তথ্য দেয়। `Book` লেখক আর পৃষ্ঠাসংখ্যা যোগ করে। `EBook` (যেটা `Book`-কে extend করে) একসাথে যতজন খুশি নিতে পারে, তাই এর `borrow()` সবসময় সফল হয়, আর `returnItem()` বলে ফেরত দেওয়ার কিছু নেই। `Magazine` শুধু রিডিং রুমে পড়া যায়, তাই এর `borrow()` সবসময় না বলে দেয়। `main`-এ বইটা দুবার ধার নাও (দ্বিতীয়বার ব্যর্থ হবে), e-book দুবার (দুবারই সফল), ম্যাগাজিন একবার, বইটা দুবার ফেরত দাও, শেষে `println` দিয়ে তিনটিই প্রিন্ট করো। **বোনাস:** `getClass().getSuperclass()` দিয়ে `EBook` থেকে `Object` পর্যন্ত parent-এর চেইন প্রিন্ট করো।
