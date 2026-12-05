# 01 · Class: Solutions

⚠️ **Spoiler warning.** Try each exercise on your own first. Struggling with a problem is where most of the learning happens; reading a solution before you've tried only feels like learning. Open a solution when you've finished an exercise (to compare) or when you've been stuck for a good while (and then try again without looking).

> **বাংলায়:** **সাবধান, এখানে সমাধান আছে।** প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো। কোনো সমস্যার সাথে লড়াই করার সময়ই সবচেয়ে বেশি শেখা হয়; চেষ্টা না করে সমাধান পড়লে শুধু মনে হয় শিখছ। সমাধান খুলবে অনুশীলনী শেষ করার পর (মিলিয়ে দেখতে), অথবা অনেকক্ষণ আটকে থাকার পর (তারপর না দেখে আবার নিজে চেষ্টা করবে)।

---

## Exercise 1: Your First Class: Teacher

**`Teacher.java`**

```java
// Model class: describes a teacher. No main method.
public class Teacher {

    // Fields: what every teacher HAS
    String name;
    String subject;
    int experienceYears;

    // Constructor: sets up a new teacher
    Teacher(String teacherName, String teacherSubject, int years) {
        name = teacherName;
        subject = teacherSubject;
        experienceYears = years;
    }

    // Method: what every teacher can DO
    void introduce() {
        System.out.println("Hello, I'm " + name + ". I teach " + subject
                + " and have " + experienceYears + " years of experience.");
    }
}
```

**`Exercise1.java`**

```java
// Main class: creates two Teacher objects and uses them.
public class Exercise1 {

    public static void main(String[] args) {
        Teacher farzana = new Teacher("Farzana Haque", "Object Oriented Programming", 6);
        Teacher mahmud = new Teacher("Mahmudul Hasan", "Discrete Mathematics", 3);

        farzana.introduce();
        mahmud.introduce();
    }
}
```

**Output** (`java Exercise1.java`):

```
Hello, I'm Farzana Haque. I teach Object Oriented Programming and have 6 years of experience.
Hello, I'm Mahmudul Hasan. I teach Discrete Mathematics and have 3 years of experience.
```

**Key idea:** the same three-part shape as `Student.java`: fields, constructor, method. The class is written once; the two teachers are two objects with their own data, so the same `introduce()` prints two different sentences. A long `println` can be split over two lines with `+` at the start of the second line.

> **বাংলায়:** `Student.java`-এর মতো একই তিন অংশের কাঠামো: field, constructor, method। ক্লাস একবার লেখা হয়েছে; দুজন শিক্ষক দুটি আলাদা অবজেক্ট, প্রত্যেকের নিজস্ব ডেটা, তাই একই `introduce()` দুটি ভিন্ন বাক্য প্রিন্ট করে। লম্বা `println` দুই লাইনে ভাগ করে লেখা যায়; দ্বিতীয় লাইনের শুরুতে `+` দিলেই হয়।

---

## Exercise 2: Find and Fix the Bugs

**`Exercise2.java`** (fixed)

```java
public class Exercise2 {                    // FIX 1: was "exercise2"; must match the file name Exercise2.java
    public static void main(String[] args) {
        Book novel = new Book("Himu", "Humayun Ahmed", 350.0);
        novel.showDetails();
        novel.price = 300.0;                // FIX 2: was "Price"; the field is "price" (Java is case-sensitive)
        novel.showDetails();                // FIX 3: was "showdetails()"; the method is "showDetails()"
    }
}

class Book {                                // FIX 4: was "Class"; the keyword is lowercase "class"
    String title;
    String author;
    double price;

    Book(String bookTitle, String bookAuthor, double bookPrice) {   // FIX 5: removed "void"; a constructor has no return type
        title = bookTitle;
        author = bookAuthor;
        price = bookPrice;
    }

    void showDetails() {
        System.out.println(title + " by " + author + ": " + price + " Tk");   // FIX 6: added the missing ";"
    }
}
```

**Output:**

```
Himu by Humayun Ahmed: 350.0 Tk
Himu by Humayun Ahmed: 300.0 Tk
```

**What the compiler showed, round by round:**

1. First compile: `class, interface, annotation type, enum, record, method or field expected` (twice: once for `Class Book` and once for its closing `}`) and `';' expected`.
2. After fixing those: `class exercise2 is public, should be declared in a file named exercise2.java`, `constructor Book in class Book cannot be applied to given types;`, and two `cannot find symbol` errors (for `Price` and `showdetails()`).

**Key idea:** bug 5 is the sneaky one from the README. With `void`, `Book(...)` becomes an ordinary method, so the class has no constructor that takes three values. The error appears on line 3, where `new Book(...)` is called, not on the line with the actual mistake.

> **বাংলায়:** প্রথমবার কম্পাইলে আসে "ব্যাকরণগত" error: `Class` বড় হাতের C আর `;` নেই। সেগুলো ঠিক করলে আসে বাকিগুলো: ফাইলের নামের সাথে ক্লাসের নাম না মেলা, constructor-এর সমস্যা, আর `Price` ও `showdetails()` খুঁজে না পাওয়া। ৫ নম্বর বাগটাই সবচেয়ে চালাক: `void` বসালে `Book(...)` একটা সাধারণ মেথড হয়ে যায়, ফলে তিনটি মান নেয় এমন কোনো constructor ক্লাসে থাকে না। আর error দেখায় ৩ নম্বর লাইনে, যেখানে `new Book(...)` call করা হয়েছে, আসল ভুলের লাইনে নয়।

---

## Exercise 3: From Real World to Class: Food Delivery

**`FoodOrder.java`**

```java
// Model class for a food delivery app.
// It has no main method because it only DESCRIBES an order;
// the Main class (Exercise3) creates orders and uses them.
public class FoodOrder {

    // Fields: what every order HAS
    int orderId;
    String customerName;
    String foodItem;
    double pricePerItem;
    int quantity;
    boolean isDelivered;        // not set in the constructor: starts as false

    // Constructor: sets up a new order
    FoodOrder(int id, String customer, String item, double price, int qty) {
        orderId = id;
        customerName = customer;
        foodItem = item;
        pricePerItem = price;
        quantity = qty;
    }

    // Methods: what every order can DO
    void showOrder() {
        double total = pricePerItem * quantity;
        System.out.println("Order #" + orderId + " | " + customerName + " | " + foodItem + " x" + quantity
                + " | Total: " + total + " Tk | Delivered: " + isDelivered);
    }

    void markDelivered() {
        isDelivered = true;
        System.out.println("Order #" + orderId + " delivered to " + customerName + ".");
    }
}
```

**`Exercise3.java`**

```java
// Main class: creates three FoodOrder objects and uses them.
public class Exercise3 {

    public static void main(String[] args) {
        FoodOrder order1 = new FoodOrder(101, "Nusrat", "Chicken Biryani", 280.0, 2);
        FoodOrder order2 = new FoodOrder(102, "Rafi", "Beef Burger", 350.0, 1);
        FoodOrder order3 = new FoodOrder(103, "Tasnim", "Mango Lassi", 120.0, 3);

        order1.showOrder();
        order2.showOrder();
        order3.showOrder();

        order2.markDelivered();
        order2.showOrder();
    }
}
```

**Output:**

```
Order #101 | Nusrat | Chicken Biryani x2 | Total: 560.0 Tk | Delivered: false
Order #102 | Rafi | Beef Burger x1 | Total: 350.0 Tk | Delivered: false
Order #103 | Tasnim | Mango Lassi x3 | Total: 360.0 Tk | Delivered: false
Order #102 delivered to Rafi.
Order #102 | Rafi | Beef Burger x1 | Total: 350.0 Tk | Delivered: true
```

**Key idea:** designing a class means turning a description into **fields** (the nouns: ID, name, item, price, quantity, delivered) and **methods** (the verbs: show, mark delivered). `isDelivered` doesn't need to be in the constructor: a `boolean` field starts as `false` automatically (you'll see why in 02-Object and 03-Attributes). The total is not a field, because it can always be calculated from the price and the quantity; storing it would risk it getting out of date.

**Alternative:** you could write `isDelivered = false;` inside the constructor. It does the same thing, and some programmers like it because it makes the starting value visible.

> **বাংলায়:** ক্লাস ডিজাইন মানে একটি বর্ণনাকে **field** (বিশেষ্যগুলো: আইডি, নাম, খাবার, দাম, পরিমাণ, ডেলিভারড কি না) আর **method**-এ (ক্রিয়াগুলো: দেখানো, ডেলিভারড চিহ্নিত করা) ভাগ করা। `isDelivered` constructor-এ রাখার দরকার নেই, কারণ `boolean` field নিজে থেকেই `false` দিয়ে শুরু হয় (কেন, তা 02-Object আর 03-Attributes-এ দেখবে)। মোট দাম field হিসেবে রাখা হয়নি, কারণ দাম আর পরিমাণ থেকে এটা সবসময় হিসাব করা যায়; আলাদা করে রাখলে পরে পুরোনো হয়ে যাওয়ার ঝুঁকি থাকে। চাইলে constructor-এ `isDelivered = false;` লিখতে পারো; ফল একই, শুধু শুরুর মানটা চোখে পড়ে।

---

## Exercise 4: Predict the Output

**Output** (`java Exercise4.java`):

```
Bedroom lamp ON
Kitchen lamp ON
Kitchen lamp OFF
Bedroom: on=true, brightness=80
Kitchen: on=false, brightness=10
Hall: on=false, brightness=50
```

**Explanation, line by line:**

- The first three lines come from the methods `turnOn()`, `turnOn()` and `turnOff()`, in the order they were called.
- Bedroom: turned on and never off, so `on=true`; brightness started at 50 (constructor) and got `+ 30`, so `80`.
- Kitchen: turned on, then off, so `on=false`. Its brightness was set straight to `10`. A lamp can have a brightness even while it's off: the fields are independent.
- Hall: the trap. Nobody called `turnOn()`, and the constructor never sets `isOn`, so it still has the **default value** for a `boolean`: `false`. The constructor *does* set `brightness = 50`.

**Key idea:** every `Lamp` object has its own `room`, `isOn` and `brightness`. Changing `a.brightness` never touches `b` or `c`. Fields that nobody sets keep their default values (`false` for `boolean`, `0` for `int`, `null` for `String`).

> **বাংলায়:** প্রথম তিন লাইন আসে `turnOn()`, `turnOn()`, `turnOff()` মেথড থেকে, যে ক্রমে call করা হয়েছে সেই ক্রমে। Bedroom-এর বাতি জ্বালানো হয়েছে, আর নেভানো হয়নি, তাই `on=true`; brightness শুরুতে 50 (constructor), তার সাথে 30 যোগ হয়ে 80। Kitchen জ্বালিয়ে আবার নেভানো হয়েছে, তাই `on=false`, আর brightness সরাসরি 10 করা হয়েছে; বাতি নেভানো থাকলেও brightness থাকতে পারে, কারণ field-গুলো একে অপরের থেকে স্বাধীন। ফাঁদটা হলো Hall: কেউ `turnOn()` call করেনি, constructor-ও `isOn` সেট করে না, তাই এতে আছে `boolean`-এর **default value**: `false`। তবে constructor `brightness = 50` ঠিকই সেট করে। মূল কথা: প্রতিটি `Lamp` অবজেক্টের নিজস্ব field আছে; `a`-কে বদলালে `b` বা `c` বদলায় না।

---

## Exercise 5: Replace the Loose Variables

**`StudentRecord.java`**

```java
// Model class: one student's marks in three subjects.
public class StudentRecord {

    // Fields
    String name;
    String id;
    int oopMarks;
    int mathMarks;
    int physicsMarks;

    // Constructor
    StudentRecord(String studentName, String studentId, int oop, int math, int physics) {
        name = studentName;
        id = studentId;
        oopMarks = oop;
        mathMarks = math;
        physicsMarks = physics;
    }

    // Gives back the average of the three marks
    double average() {
        return (oopMarks + mathMarks + physicsMarks) / 3.0;   // 3.0, not 3: keep the decimals
    }

    // Gives back a letter grade based on the average
    char grade() {
        double avg = average();         // a method can call another method of the same object
        if (avg >= 80) {
            return 'A';
        } else if (avg >= 65) {
            return 'B';
        } else if (avg >= 50) {
            return 'C';
        } else {
            return 'F';
        }
    }

    // Prints one line of the report card
    void printReportCard() {
        System.out.println(name + " (" + id + ") | OOP " + oopMarks + ", Math " + mathMarks
                + ", Physics " + physicsMarks + " | Average " + average() + " | Grade " + grade());
    }
}
```

**`Exercise5.java`**

```java
// Main class: the loose-variable program rewritten with a class.
//
// Advantages of the class version:
// 1. Each student's data is kept together in ONE object, so a name can
//    never get mixed up with someone else's marks.
// 2. The printing and grading code is written ONCE (in StudentRecord)
//    and reused for every student; adding a student is one line.
public class Exercise5 {

    public static void main(String[] args) {
        StudentRecord[] students = {
            new StudentRecord("Nusrat", "261010159", 85, 78, 92),
            new StudentRecord("Rafi", "261010126", 62, 70, 57),
            new StudentRecord("Tasnim", "261010171", 91, 88, 94),
            new StudentRecord("Arif", "261010188", 45, 52, 41)     // the 4th student: one line
        };

        // Print every report card
        for (int i = 0; i < students.length; i++) {
            students[i].printReportCard();
        }

        // Find the top student: start with the first, then compare
        StudentRecord top = students[0];
        for (int i = 1; i < students.length; i++) {
            if (students[i].average() > top.average()) {
                top = students[i];
            }
        }
        System.out.println("Top student: " + top.name + " (" + top.average() + ")");
    }
}
```

**Output:**

```
Nusrat (261010159) | OOP 85, Math 78, Physics 92 | Average 85.0 | Grade A
Rafi (261010126) | OOP 62, Math 70, Physics 57 | Average 63.0 | Grade C
Tasnim (261010171) | OOP 91, Math 88, Physics 94 | Average 91.0 | Grade A
Arif (261010188) | OOP 45, Math 52, Physics 41 | Average 46.0 | Grade F
Top student: Tasnim (91.0)
```

**Key idea:** this is the whole reason classes exist. Fifteen loose variables became four objects; three copied `println` lines became one method and one loop. `StudentRecord[]` is an array whose elements are `StudentRecord` objects, so `students[i].average()` means "the average of student number `i`". The "find the top" loop is the same "keep the best so far" pattern you use for finding the largest number in an `int` array, except it remembers the whole object, not just a number. (Notice `top = students[i];` creates no new object; what that line really does is explained in 02-Object.)

**Alternatives:**

- Instead of the array initializer `{ ... }`, you could write `StudentRecord[] students = new StudentRecord[4];` and fill `students[0] = new StudentRecord(...);` and so on.
- You could store the average in a field, but then it must be updated whenever a mark changes. Calculating it in a method is safer.

> **বাংলায়:** ক্লাস কেন দরকার, এই অনুশীলনীটাই তার পুরো উত্তর। পনেরোটি আলাদা ভেরিয়েবল হয়ে গেল চারটি অবজেক্ট; তিনটি কপি করা `println` লাইন হয়ে গেল একটি মেথড আর একটি লুপ। `StudentRecord[]` এমন একটি array, যার প্রতিটি উপাদান একটি `StudentRecord` অবজেক্ট; তাই `students[i].average()` মানে "`i` নম্বর স্টুডেন্টের গড়"। সর্বোচ্চ খোঁজার লুপটি `int` array-তে সবচেয়ে বড় সংখ্যা খোঁজার মতোই ("এখন পর্যন্ত সেরাটা মনে রাখো"), পার্থক্য শুধু এখানে পুরো অবজেক্টটি মনে রাখা হচ্ছে। (খেয়াল করো, `top = students[i];` কোনো নতুন অবজেক্ট বানায় না; এই লাইন আসলে কী করে, তা 02-Object-এ শিখবে।)
>
> বিকল্প উপায়: `{ ... }` না লিখে `new StudentRecord[4]` দিয়ে array বানিয়ে একে একে `students[0] = new StudentRecord(...);` লিখতে পারো। গড় একটি field-এ রাখাও যায়, কিন্তু তখন প্রতিবার নম্বর বদলালে সেটাও আপডেট করতে হবে; মেথডে হিসাব করাই বেশি নিরাপদ।
