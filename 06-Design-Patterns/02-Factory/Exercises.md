# 02 · Factory: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). For example, `Notification` and `PaymentFactory` are taken, but `Ride` and `RideFactory` are free. You can write them (without `public`) below your `ExerciseN` class in the same file.
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Factory exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও যা এই ফোল্ডারের কোনো ফাইলে আগে থেকে ব্যবহার হয়নি (অথবা ক্লাসটা আলাদা ফাইলে রাখো)। যেমন `Notification` বা `PaymentFactory` নাম আগেই নেওয়া, কিন্তু `Ride` বা `RideFactory` খালি; এগুলো `public` ছাড়া একই ফাইলে তোমার `ExerciseN` ক্লাসের নিচে লিখতে পারো। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Ride-Sharing Fares ⭐ (Easy)

A ride-sharing app offers three kinds of rides. Each one calculates its fare differently:

| Type | Fare formula |
|---|---|
| `BIKE` | 20 + 12 × km |
| `CAR` | 50 + 25 × km |
| `CNG` | 30 + 18 × km |

1. Write an interface `Ride` with two methods: `String name()` and `double fare(double km)`.
2. Write three classes `BikeRide`, `CarRide`, `CngRide` that implement it.
3. Write `RideFactory` with `public static Ride create(String type)`. It must accept any capitalization (`"car"`, `"Cng"`) and throw an `IllegalArgumentException` for unknown types.
4. In `main`, loop over `{"BIKE", "car", "Cng"}`, ask the factory for each ride, and print the fare for 8 km. Then try `"BUS"` and catch the error.

Expected output:

```
Bike for 8.0 km: 116.00 Tk
Car for 8.0 km: 250.00 Tk
CNG for 8.0 km: 174.00 Tk
Error: Unknown ride type: BUS
```

> **বাংলায়:** একটা রাইড-শেয়ারিং অ্যাপে তিন ধরনের রাইড আছে, প্রত্যেকটির ভাড়ার হিসাব আলাদা (ওপরের টেবিল দেখো)। `name()` আর `fare(km)` মেথডসহ একটা `Ride` interface লেখো, তিনটি ক্লাস দিয়ে সেটা implement করো, তারপর `RideFactory.create(type)` লেখো যেটা যেকোনো ছোট-বড় হাতের লেখা মেনে নেবে আর অচেনা টাইপে `IllegalArgumentException` ছুড়বে। `main`-এ loop চালিয়ে ৮ কিলোমিটারের ভাড়া প্রিন্ট করো, তারপর `"BUS"` দিয়ে error ধরো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This document-opening program uses a factory, but it has **5 mistakes**. Copy it into `Exercise2.java`, then find and fix every mistake. **Do not change `main()`**: all fixes go in the other classes. Next to each fix, add a comment saying what was wrong.

```java
public class Exercise2 {
    public static void main(String[] args) {
        Document report = DocumentFactory.create("pdf");
        report.open("CSE-101-Report");
        Document notes = DocumentFactory.create("WORD");
        notes.open("Lecture-Notes");
        Document sheet = DocumentFactory.create("EXCEL");
        sheet.open("Marks-Sheet");

        try {
            Document archive = DocumentFactory.create("ZIP");
            archive.open("Old-Files");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

interface Document {
    void open(String fileName);
}

class PdfDocument implements Document {
    public void open(String fileName) {
        System.out.println("Opening " + fileName + ".pdf in the PDF viewer");
    }
}

class WordDocument implements Document {
    public void open(String fileName) {
        System.out.println("Opening " + fileName + ".docx in the word processor");
    }
}

class SpreadsheetDocument implements Document {
    public void show(String fileName) {
        System.out.println("Opening " + fileName + ".xlsx in the spreadsheet app");
    }
}

class DocumentFactory {
    public Document create(String type) {
        if (type == "PDF") {
            return new PdfDocument();
        } else if (type == "WORD") {
            return new WordDocument();
        } else if (type == "EXCEL") {
            return new SpreadsheetDocument();
        }
        return null;
    }
}
```

When it's fixed, the output must be:

```
Opening CSE-101-Report.pdf in the PDF viewer
Opening Lecture-Notes.docx in the word processor
Opening Marks-Sheet.xlsx in the spreadsheet app
Error: Unknown document type: ZIP
```

**Tip:** two mistakes are compiler errors. After you fix them, the program compiles but crashes. Read the exception message carefully: it tells you which line. One mistake hides behind another: it only shows up after you fix the case problem.

> **বাংলায়:** এই প্রোগ্রামে একটা factory আছে, কিন্তু **৫টি ভুল** আছে। কোডটি `Exercise2.java`-তে কপি করে সব ভুল ঠিক করো; তবে `main()` **একদম বদলাবে না**, সব সংশোধন হবে অন্য ক্লাসগুলোতে। প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। দুটো ভুল কম্পাইলার error দেবে; সেগুলো ঠিক করলে প্রোগ্রাম কম্পাইল হবে কিন্তু crash করবে, তখন exception মেসেজ মন দিয়ে পড়ো। একটা ভুল আরেকটার পেছনে লুকিয়ে আছে: ছোট-বড় হাতের সমস্যা ঠিক করার পরেই সেটা ধরা পড়বে।

---

## Exercise 3: Refactor the Shipping Options ⭐⭐ (Medium)

An online shop calculates shipping in two different pages, each with its own `if/else` chain:

```java
public class Exercise3 {
    public static void main(String[] args) {
        String[] orderTypes = {"STANDARD", "EXPRESS", "PICKUP"};
        double weightKg = 3.0;

        // Checkout page: show the cost of each option
        for (String type : orderTypes) {
            double cost;
            if (type.equals("STANDARD")) {
                cost = 60 + weightKg * 10;
            } else if (type.equals("EXPRESS")) {
                cost = 120 + weightKg * 20;
            } else if (type.equals("PICKUP")) {
                cost = 0;
            } else {
                cost = -1;
            }
            System.out.println("Checkout: " + type + " costs " + cost + " Tk");
        }

        // Order tracking page: show the delivery time of each option
        for (String type : orderTypes) {
            String time;
            if (type.equals("STANDARD")) {
                time = "3-5 days";
            } else if (type.equals("EXPRESS")) {
                time = "1 day";
            } else if (type.equals("PICKUP")) {
                time = "Ready in 2 hours";
            } else {
                time = "unknown";
            }
            System.out.println("Tracking: " + type + " -> " + time);
        }
    }
}
```

1. Create an interface `ShippingOption` with `double cost(double weightKg)` and `String deliveryTime()`.
2. Move each option's rules into its own class: `StandardShipping`, `ExpressShipping`, `StorePickup`.
3. Write `ShippingFactory.create(String type)`.
4. Rewrite `main` with **one** loop and **no** `if/else`.
5. Now the shop adds a new option, `SAME_DAY`: 150 + 25 × kg, delivered `"Today by 9 PM"`. Add it. In a comment, write how many places you had to change, and compare with how many you'd have changed in the old code.

Expected output after the refactor (with `SAME_DAY` added to the array):

```
STANDARD costs 90.0 Tk (3-5 days)
EXPRESS costs 180.0 Tk (1 day)
PICKUP costs 0.0 Tk (Ready in 2 hours)
SAME_DAY costs 225.0 Tk (Today by 9 PM)
```

> **বাংলায়:** একটা অনলাইন শপ দুটো আলাদা পেজে শিপিং হিসাব করে, প্রতিটিতে নিজস্ব `if/else` চেইন। `cost()` আর `deliveryTime()` মেথডসহ `ShippingOption` interface বানাও, প্রতিটি অপশনের নিয়ম আলাদা ক্লাসে সরিয়ে নাও, `ShippingFactory` লেখো, আর `main`-কে **একটা** loop দিয়ে, কোনো `if/else` ছাড়া আবার লেখো। এরপর নতুন অপশন `SAME_DAY` যোগ করো (150 + 25 × কেজি, "Today by 9 PM")। কমেন্টে লেখো কয় জায়গায় পরিবর্তন করতে হলো, আর পুরোনো কোডে হলে কয় জায়গায় করতে হতো।

---

## Exercise 4: University Portal Users ⭐⭐ (Medium)

A university portal has three kinds of users. Their permissions are:

| Role | Permissions |
|---|---|
| Student | view results, register courses |
| Teacher | view results, upload marks |
| Admin | view results, upload marks, register courses, manage users |

1. Write an **abstract class** `PortalUser` with a private `name`, a getter, an abstract `String getRole()`, an abstract `List<String> getPermissions()`, and a normal method `boolean canDo(String action)` that checks the permission list.
2. Write `StudentUser`, `TeacherUser` and `AdminUser`.
3. Write `UserFactory.create(String role, String name)`:
   - Role matching ignores case (`"student"`, `"STUDENT"`).
   - A blank name (`"   "`) is rejected with `IllegalArgumentException("Name must not be empty")`. Do this check **once**, in the factory, not in each class.
   - Unknown roles are rejected with `"Unknown role: <role>"`.
   - The factory **counts** how many users of each role it has created, in a `Map<String, Integer>` (use a `TreeMap` so the keys are sorted). Add `getCreatedCount()`.
4. In `main`, create users from this data (as if read from a CSV file), print each one, and catch the errors:

```java
String[][] rows = {
    {"student", "Nusrat"},
    {"teacher", "Dr. Karim"},
    {"STUDENT", "Tanvir"},
    {"admin", "Registrar Office"},
    {"student", "   "},
    {"guest", "Visitor"}
};
```

Finally, print whether Tanvir can upload marks, and the count report.

Expected output:

```
Student: Nusrat | can: view results, register courses
Teacher: Dr. Karim | can: view results, upload marks
Student: Tanvir | can: view results, register courses
Admin: Registrar Office | can: view results, upload marks, register courses, manage users
Rejected: Name must not be empty
Rejected: Unknown role: guest
Can Tanvir upload marks? false
Created so far: {ADMIN=1, STUDENT=2, TEACHER=1}
```

(Hint: `String.join(", ", list)` joins a list into one text.)

> **বাংলায়:** একটা ইউনিভার্সিটি পোর্টালে তিন ধরনের ইউজার আছে, প্রত্যেকের অনুমতি আলাদা (ওপরের টেবিল দেখো)। একটা abstract ক্লাস `PortalUser` আর তিনটি subclass লেখো। তারপর `UserFactory.create(role, name)` লেখো, যেটা: ছোট-বড় হাতের লেখা মেনে নেবে; ফাঁকা নাম বাতিল করবে (এই যাচাই শুধু factory-তে **একবার** হবে, প্রতিটি ক্লাসে না); অচেনা role বাতিল করবে; আর একটা `TreeMap`-এ গুনে রাখবে কোন role-এর কয়জন ইউজার তৈরি হলো। `main`-এ CSV ফাইল থেকে পড়া ডেটার মতো ওপরের সারিগুলো থেকে ইউজার বানাও, error ধরো, আর শেষে রিপোর্ট প্রিন্ট করো। (ইঙ্গিত: `String.join(", ", list)` একটা লিস্টকে এক লাইনের লেখায় জুড়ে দেয়।)

---

## Exercise 5: A Menu Registry for a Food Delivery App ⭐⭐⭐ (Challenging)

A `switch` factory must be **edited** every time a new type is added. A **registry factory** avoids that: types are *registered* with the factory at runtime, using a `Supplier` (a recipe that makes an object).

```java
Supplier<Meal> recipe = Biryani::new;   // a constructor reference
Meal meal = recipe.get();               // runs new Biryani()
```

1. Write an interface `Meal` with `String name()` and `double price()`, and four classes:

   | Class | `name()` | `price()` |
   |---|---|---|
   | `Biryani` | `Kacchi Biryani` | 350 |
   | `Khichuri` | `Bhuna Khichuri` | 180 |
   | `FuchkaPlate` | `Fuchka (1 plate)` | 120 |
   | `Tehari` | `Beef Tehari` | 280 |

2. Write `MealFactory` with a `private static final Map<String, Supplier<Meal>> registry` and three static methods:
   - `register(String code, Supplier<Meal> supplier)`: stores it under the upper-case code. If the code already exists, throw `IllegalArgumentException("Meal code already registered: " + code)`.
   - `create(String code)`: case-insensitive lookup; calls `get()` on the supplier. For an unknown code, throw an exception whose message also lists the available codes.
   - `availableCodes()`: returns the codes as a **sorted** `List<String>`.
3. In `main`:
   - Register `BIRYANI`, `KHICHURI` and `FUCHKA` using constructor references, and print the menu codes.
   - Create an order from `{"biryani", "FUCHKA", "fuchka"}`, print each meal and the total.
   - Try to create `"PIZZA"` and print the error.
   - The restaurant adds Tehari: register `TEHARI` with a **lambda** (`() -> new Tehari()`), **without editing `MealFactory`**. Print the menu codes and create one Tehari.
   - Try to register `BIRYANI` again and print the error.

Expected output:

```
Menu codes: [BIRYANI, FUCHKA, KHICHURI]
Order:
  Kacchi Biryani - 350.00 Tk
  Fuchka (1 plate) - 120.00 Tk
  Fuchka (1 plate) - 120.00 Tk
Total: 590.00 Tk
Error: Unknown meal code: PIZZA. Available: [BIRYANI, FUCHKA, KHICHURI]
New item added! Menu codes: [BIRYANI, FUCHKA, KHICHURI, TEHARI]
  Beef Tehari - 280.00 Tk
Error: Meal code already registered: BIRYANI
```

> **বাংলায়:** `switch` দিয়ে লেখা factory-তে নতুন টাইপ এলেই factory-র কোড **এডিট** করতে হয়। **Registry factory** এই সমস্যা এড়ায়: রানটাইমে factory-তে টাইপ *রেজিস্টার* করা হয়, একটা `Supplier` দিয়ে (Supplier মানে object বানানোর একটা রেসিপি; `Biryani::new` লিখলে `get()` কল করলেই `new Biryani()` চলে)। `Meal` interface আর চারটি খাবারের ক্লাস লেখো। তারপর `MealFactory`-তে একটা `Map<String, Supplier<Meal>>` রাখো, আর `register`, `create`, `availableCodes` মেথড লেখো (ডুপ্লিকেট কোড আর অচেনা কোডে exception)। `main`-এ ওপরের ধাপগুলো করো; বিশেষ করে খেয়াল রাখো, Tehari যোগ করার সময় `MealFactory`-র কোড **একটুও এডিট করা যাবে না**, শুধু একটা lambda দিয়ে রেজিস্টার করবে। আউটপুট ওপরেরটার সাথে মিলতে হবে।
