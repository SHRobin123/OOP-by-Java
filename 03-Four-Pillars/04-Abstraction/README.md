# 04 · Abstraction

**Roadmap:** 03-Polymorphism → **04-Abstraction** → 04-Intermediate / 01-Static-and-Final → 02-Interfaces → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: a company payroll (`Employee` → `FullTimeEmployee`, `PartTimeEmployee`) |
| `Employee.java`, `FullTimeEmployee.java`, `PartTimeEmployee.java` | The classes used by `Main.java` |
| `Practice.java` | Five more examples: notifications, bank loans, a new employee type, a first look at an interface, abstraction you already use |
| `Notification.java`, `EmailNotification.java`, `SmsNotification.java`, `PushNotification.java`, `Loan.java`, `HomeLoan.java`, `PersonalLoan.java`, `Intern.java`, `Shareable.java`, `BlogPost.java`, `Product.java` | The classes (and one interface) used by `Practice.java` |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need abstraction?

Look back at two classes from 03-Polymorphism:

```java
public class Shape {
    public double area() {
        return 0.0;              // a fake answer: a "general shape" has no area
    }
}
```

```java
Payment p = new Payment("Rahim");   // a payment... by card? bKash? cash? Nobody knows.
```

Both work, but both have problems:

1. **Some classes are too general to have objects.** There's no such thing as "just a shape" or "just a payment" in real life, yet Java lets anyone create one.
2. **Nothing forces a child to override.** If someone adds a `Hexagon` class and forgets `area()`, it silently inherits `return 0.0;`. The program runs and prints wrong areas, with no error anywhere.
3. **Users shouldn't need the details.** The payroll department wants to call `calculateSalary()` on any employee. It shouldn't need to know the formula for full-timers, part-timers or interns.

**Abstraction** fixes all three: you mark the general class `abstract` so it can't be instantiated, you declare the essential methods without a body so **every child must write them**, and the rest of the program works only with the essential *what*, never the *how*.

> **বাংলায়:** Polymorphism টপিকের দুটো ক্লাস মনে করো। `Shape`-এর `area()` `0.0` ফেরত দিত, যা একটা নকল উত্তর; আর `new Payment("Rahim")` লিখে কোনো নির্দিষ্ট ধরন ছাড়াই পেমেন্ট বানানো যেত। এতে তিনটা সমস্যা: (১) কিছু ক্লাস এত সাধারণ যে তাদের অবজেক্ট থাকার মানে নেই, বাস্তবে "শুধু একটা আকৃতি" বা "শুধু একটা পেমেন্ট" বলে কিছু নেই, অথচ জাভা সেটা বানাতে দেয়। (২) child-কে override করতে বাধ্য করার কিছু নেই: কেউ `Hexagon` ক্লাস বানিয়ে `area()` লিখতে ভুলে গেলে সেটা চুপচাপ `0.0` পেয়ে যাবে, কোনো error ছাড়াই ভুল ফল দেবে। (৩) ব্যবহারকারীর খুঁটিনাটি জানার দরকার থাকা উচিত না: বেতন বিভাগ যেকোনো কর্মীর ওপর `calculateSalary()` ডাকতে চায়, ফুল-টাইম বা পার্ট-টাইমের সূত্র তার জানার দরকার নেই। **Abstraction** তিনটারই সমাধান: সাধারণ ক্লাসকে `abstract` করো যাতে তার অবজেক্ট বানানো না যায়, জরুরি method-গুলো body ছাড়া ঘোষণা করো যাতে **প্রতিটি child সেগুলো লিখতে বাধ্য হয়**, আর বাকি প্রোগ্রাম শুধু জরুরি *কী* নিয়ে কাজ করে, *কীভাবে* নিয়ে কখনো না।

---

## 2. A real-world example: driving a car

When you drive a car, you use a **steering wheel, an accelerator and a brake**. You don't think about fuel injection, spark timing or how the gearbox works inside. Those details are **hidden**; only the **essentials** are shown.

A company works the same way. Its rule book says: *"Every employee is paid every month."* That's the **what**. It doesn't say *how*, because the "how" depends on the contract:

| | What everyone sees | Hidden details (the "how") |
|---|---|---|
| Car | Steering, accelerator, brake | Engine, fuel injection, gearbox |
| ATM | "Withdraw" button | Bank database, network, cash-counting machine |
| Payroll | `calculateSalary()` on any employee | Full-time: basic + house rent + medical. Part-time: hours × rate. |

And notice: nobody is hired as "just an employee". Everyone is hired as a **full-time** employee, a **part-time** employee or an **intern**. "Employee" is an **idea** that groups them, not something you can hire on its own. In Java, that idea is an **abstract class**.

> **বাংলায়:** গাড়ি চালানোর সময় তুমি স্টিয়ারিং, এক্সিলারেটর আর ব্রেক ব্যবহার করো; ফুয়েল ইনজেকশন, স্পার্ক টাইমিং বা গিয়ারবক্স ভেতরে কীভাবে কাজ করে, তা নিয়ে ভাবো না। খুঁটিনাটি **লুকানো**, শুধু **জরুরি** অংশটুকু দেখানো। একটা কোম্পানিও এভাবেই চলে: নিয়ম বইয়ে লেখা "প্রত্যেক কর্মী প্রতি মাসে বেতন পাবেন", এটা হলো **কী**; **কীভাবে** তা নির্ভর করে চুক্তির ধরনের ওপর। আরেকটা জিনিস খেয়াল করো: কাউকে "শুধু কর্মী" হিসেবে নিয়োগ দেওয়া হয় না; সবাই হয় ফুল-টাইম, পার্ট-টাইম, বা ইন্টার্ন। "কর্মী" একটা **ধারণা**, যা তাদের এক দলে রাখে; একা একা নিয়োগ দেওয়ার মতো কিছু নয়। জাভাতে এমন ধারণাই হলো **abstract class**।

---

## 3. What is abstraction?

**Abstraction** means **showing only the essential features of something and hiding the implementation details**. You focus on **what** an object does, not **how** it does it.

In Java you build abstraction with two tools:

| Tool | What it is |
|---|---|
| **Abstract class** | A class marked `abstract`. You can't create objects of it. It can mix abstract methods (no body) with normal methods, fields and constructors. |
| **Interface** | A pure list of abilities ("can-do"). A class promises to provide them with `implements`. (First look in section 4.7.) |

Two more words you'll use:

| Word | Meaning | Example |
|---|---|---|
| **Abstract method** | Declared with no body: says *what*, not *how* | `public abstract double calculateSalary();` |
| **Concrete** class / method | A normal one, complete, with a body | `FullTimeEmployee`, `printPaySlip()` |

> **বাংলায়:** **Abstraction** মানে কোনো কিছুর শুধু **জরুরি বৈশিষ্ট্যগুলো দেখানো আর ভেতরের বাস্তবায়নের খুঁটিনাটি লুকিয়ে রাখা**। মনোযোগ থাকে অবজেক্ট **কী** করে তার ওপর, **কীভাবে** করে তার ওপর নয়। জাভায় এর দুটো হাতিয়ার: **abstract class** (যার অবজেক্ট বানানো যায় না, এবং যেখানে body ছাড়া abstract method-এর পাশাপাশি সাধারণ method, field আর constructor থাকতে পারে) আর **interface** (সক্ষমতার একটা তালিকা, যা কোনো ক্লাস `implements` লিখে দেওয়ার প্রতিশ্রুতি দেয়)। **Abstract method** মানে body ছাড়া ঘোষণা করা method, যা শুধু *কী* বলে; আর **concrete** মানে সম্পূর্ণ, body-সহ সাধারণ ক্লাস বা method।

---

## 4. How abstraction works

### 4.1 Abstract methods: "what", without "how"

```java
public abstract double calculateSalary();    // no { }, just a semicolon
```

An abstract method has the keyword `abstract`, a normal signature, and **no body**: the line ends with `;`. It's a promise: *"every concrete employee will have this method."*

> **বাংলায়:** abstract method-এ `abstract` keyword থাকে, স্বাভাবিক signature থাকে, কিন্তু **কোনো body থাকে না**; লাইনটা `;` দিয়ে শেষ হয়। এটা একটা প্রতিশ্রুতি: "প্রতিটি concrete কর্মীর এই method থাকবে।"

### 4.2 Abstract classes

```java
public abstract class Employee {
    private String name;                              // fields: allowed
    public Employee(String name, String id) { ... }   // constructor: allowed
    public abstract double calculateSalary();         // abstract method
    public void printPaySlip() { ... }                // concrete method: allowed
}
```

- A class with **at least one** abstract method **must** be declared `abstract`.
- An abstract class can **also** have fields, constructors, getters and fully written methods. It's a normal class with some parts left unfinished.
- A class can even be `abstract` with **zero** abstract methods, just to stop people creating objects of it.

> **বাংলায়:** যে ক্লাসে **অন্তত একটা** abstract method আছে, তাকে **অবশ্যই** `abstract` ঘোষণা করতে হবে। abstract class-এ field, constructor, getter আর পুরোপুরি লেখা method-ও থাকতে পারে; এটা আসলে একটা সাধারণ ক্লাস, যার কিছু অংশ অসমাপ্ত রাখা হয়েছে। এমনকি কোনো abstract method ছাড়াও একটা ক্লাসকে `abstract` করা যায়, শুধু যাতে কেউ তার অবজেক্ট বানাতে না পারে।

### 4.3 You can't create an object of an abstract class

```java
Employee e = new Employee("Rahim", "E-000");   // error: Employee is abstract; cannot be instantiated
```

That makes sense: what would `e.calculateSalary()` even do? There's no body to run. But an abstract class is still a **type**. You can use it for variables, arrays and parameters, and fill them with **concrete children** (upcasting, from Polymorphism):

```java
Employee e = new FullTimeEmployee("Sabbir Hossain Robin", "E-101", 40000);   // OK
Employee[] staff = { robin, arif };                                          // OK
```

> **বাংলায়:** abstract class-এর অবজেক্ট বানানো যায় না; ভেবে দেখো, `e.calculateSalary()` তাহলে কী চালাবে? কোনো body-ই তো নেই। কিন্তু abstract class তবুও একটা **টাইপ**: এটা দিয়ে ভেরিয়েবল, অ্যারে আর parameter বানানো যায়, এবং সেগুলোতে **concrete child** অবজেক্ট রাখা যায় (Polymorphism-এর upcasting)।

### 4.4 A concrete child must implement every abstract method

```java
public class FullTimeEmployee extends Employee {
    @Override
    public double calculateSalary() {
        double houseRent = basicSalary * 50 / 100;
        return basicSalary + houseRent + medicalAllowance;
    }

    @Override
    public String getEmploymentType() {
        return "Full-time";
    }
}
```

This is the big guarantee. If a child forgets even one abstract method, the class **doesn't compile**:

```
Intern is not abstract and does not override abstract method calculateSalary() in Employee
```

So the "forgot `area()`, got 0.0" bug from section 1 becomes **impossible**. (The only alternative is to declare the child `abstract` too, and let *its* children finish the job.)

> **বাংলায়:** এটাই সবচেয়ে বড় নিশ্চয়তা: child যদি একটা abstract method-ও লিখতে ভুলে যায়, ক্লাসটা **কম্পাইলই হবে না**। ফলে ১ নম্বর অংশের "`area()` ভুলে গেলাম, `0.0` পেলাম" ধরনের bug **অসম্ভব** হয়ে যায়। (একমাত্র বিকল্প হলো child-কেও `abstract` ঘোষণা করা, তখন তার child-রা কাজটা শেষ করবে।)

### 4.5 Constructors in abstract classes

You can't write `new Employee(...)`, so why does `Employee` have a constructor? Because every child object **contains** an Employee part, and that part must be set up. The child's `super(...)` calls it:

```java
public FullTimeEmployee(String name, String employeeId, double basicSalary) {
    super(name, employeeId);          // runs Employee's constructor
    this.basicSalary = basicSalary;
}
```

The abstract class's constructor is the perfect place to set and **validate** fields that every child shares. `Loan.java` (Practice Example 2) rejects a negative amount there, once, for every kind of loan.

> **বাংলায়:** `new Employee(...)` লেখা যায় না, তাহলে `Employee`-এর constructor কেন? কারণ প্রতিটি child অবজেক্টের ভেতরে একটা Employee অংশ **থাকে**, আর সেটা তৈরি করতে হয়; child-এর `super(...)` সেই constructor ডাকে। সব child-এর সাধারণ field বসানো আর **যাচাই** করার সেরা জায়গা এটাই: `Loan.java`-তে (Practice Example 2) negative টাকার পরিমাণ সেখানেই একবার আটকানো হয়, সব ধরনের লোনের জন্য।

### 4.6 Concrete methods that call abstract methods

```java
public void printPaySlip() {
    System.out.println("Pay slip for " + name + " (" + employeeId + ")");
    System.out.println("  Type   : " + getEmploymentType());   // abstract
    System.out.println("  Salary : " + calculateSalary() + " Tk");   // abstract
}
```

`printPaySlip()` is written **once**, in the abstract class, but it uses methods that don't exist there yet. At runtime, **dynamic method dispatch** (from Polymorphism) runs the child's versions. The parent defines the **steps**; the children fill in the **details**.

> **বাংলায়:** `printPaySlip()` abstract class-এ **একবারই** লেখা, অথচ এটা এমন method ব্যবহার করে যেগুলোর body সেখানে নেই। রানটাইমে **dynamic method dispatch** (Polymorphism টপিক থেকে) child-এর সংস্করণগুলো চালায়। parent ঠিক করে **ধাপগুলো**, আর child-রা ভরে দেয় **খুঁটিনাটি**।

### 4.7 A first look at interfaces

Sometimes classes that have **nothing in common** share one ability. A blog post and a shop product aren't related at all, but both can be **shared** on Facebook. They can't share a parent class (a product isn't a post), so Java offers an **interface**:

```java
public interface Shareable {
    void share(String platform);     // automatically public and abstract
}
```

```java
public class BlogPost implements Shareable {
    @Override
    public void share(String platform) { ... }
}

public class Product implements Shareable {
    @Override
    public void share(String platform) { ... }
}
```

```java
Shareable[] things = { new BlogPost(...), new Product(...) };
for (int i = 0; i < things.length; i++) {
    things[i].share("Facebook");     // polymorphism, without a common parent class
}
```

What you need to know for now:

- An interface lists **what** a class can do. A class uses **`implements`** to promise it.
- Its methods (like `share`) are automatically `public` and `abstract`. The implementing class must write them as `public`.
- No constructors, and you can't write `new Shareable()`.
- A class can **extend only one** class but can **implement many** interfaces, which is how Java gives you the benefits of multiple inheritance without the diamond problem (02-Inheritance, section 4.9).

That's enough for this topic. Interfaces have more features (default methods, constants, and more), and they get a whole topic of their own in **04-Intermediate / 02-Interfaces**.

> **বাংলায়:** কখনো কখনো একদম সম্পর্কহীন ক্লাসেরও একটা সাধারণ সক্ষমতা থাকে। ব্লগ পোস্ট আর দোকানের পণ্যের মধ্যে কোনো মিল নেই, কিন্তু দুটোই ফেসবুকে **শেয়ার** করা যায়। এদের parent ক্লাস এক হতে পারে না (পণ্য তো পোস্ট নয়), তাই জাভা দেয় **interface**। এখন যতটুকু জানা দরকার: interface বলে একটা ক্লাস **কী** করতে পারে, আর ক্লাস **`implements`** লিখে সেটা দেওয়ার প্রতিশ্রুতি দেয়। interface-এর method (যেমন `share`) নিজে থেকেই `public` আর `abstract`, তাই implement করা ক্লাসে সেগুলো `public` লিখতে হয়। interface-এর constructor নেই, `new Shareable()` লেখা যায় না। একটা ক্লাস কেবল **একটা** ক্লাস extend করতে পারে, কিন্তু **অনেকগুলো** interface implement করতে পারে; এভাবেই জাভা diamond problem ছাড়া multiple inheritance-এর সুবিধা দেয়। এই টপিকের জন্য এটুকুই যথেষ্ট; interface-এর আরও অনেক বৈশিষ্ট্য আছে, যা নিয়ে **04-Intermediate / 02-Interfaces**-এ আলাদা একটা টপিক আছে।

---

## 5. The code: `Main.java` and the employee classes, line by line

Open `Employee.java`, `FullTimeEmployee.java`, `PartTimeEmployee.java` and `Main.java`. Here is what each important line does.

---

```java
public abstract class Employee {
```

**The most important line in this lesson.** The word `abstract` means: *this class is an idea, not something you create directly.*

> **বাংলায়:** **এই টপিকের সবচেয়ে গুরুত্বপূর্ণ লাইন।** `abstract` শব্দটার মানে: এই ক্লাস একটা ধারণা, সরাসরি বানানোর মতো কিছু নয়।

---

```java
public Employee(String name, String employeeId) {
    this.name = name;
    this.employeeId = employeeId;
    System.out.println("  [Employee constructor] " + employeeId + " " + name);
}
```

A constructor in an abstract class. The `println` is there only to **prove it runs**: watch for it in the output each time a full-time or part-time employee is created.

> **বাংলায়:** abstract class-এর constructor। `println` রাখা হয়েছে শুধু এটা **চলে কি না** প্রমাণ করতে: প্রতিবার ফুল-টাইম বা পার্ট-টাইম কর্মী তৈরির সময় আউটপুটে এটা খেয়াল করো।

---

```java
public abstract double calculateSalary();

public abstract String getEmploymentType();
```

Two abstract methods: every employee has a salary and a type, but `Employee` can't know them. No body, just `;`.

> **বাংলায়:** দুটো abstract method: প্রত্যেক কর্মীর বেতন আর ধরন আছে, কিন্তু `Employee` সেগুলো জানতে পারে না। কোনো body নেই, শুধু `;`।

---

```java
public void printPaySlip() {
    ...
    System.out.println("  Type   : " + getEmploymentType());
    System.out.println("  Salary : " + calculateSalary() + " Tk");
}
```

A **concrete** method in the abstract class. It's shared by every employee and calls the abstract methods, which will be the child's versions at runtime.

> **বাংলায়:** abstract class-এর ভেতরে একটা **concrete** method। এটা সব কর্মীর জন্য একই, আর এটা abstract method-গুলো ডাকে, যেগুলো রানটাইমে child-এর সংস্করণ হয়ে চলে।

---

```java
public class FullTimeEmployee extends Employee {
    ...
    super(name, employeeId);
```

A concrete child. It extends the abstract class exactly like normal inheritance, and its constructor calls the abstract parent's constructor.

> **বাংলায়:** একটা concrete child। এটা সাধারণ inheritance-এর মতোই abstract class-কে extend করে, আর এর constructor abstract parent-এর constructor ডাকে।

---

```java
@Override
public double calculateSalary() {
    double houseRent = basicSalary * 50 / 100;
    return basicSalary + houseRent + medicalAllowance;
}
```

The full-time formula: basic + house rent (50% of basic) + medical allowance. For a basic of 40000: 40000 + 20000 + 1500 = **61500**. Remove this method and the class won't compile.

> **বাংলায়:** ফুল-টাইম কর্মীর সূত্র: মূল বেতন + বাড়িভাড়া (মূল বেতনের ৫০%) + চিকিৎসা ভাতা। মূল বেতন 40000 হলে: 40000 + 20000 + 1500 = **61500**। এই method মুছে দিলে ক্লাসটা কম্পাইলই হবে না।

---

```java
// Employee e = new Employee("Rahim", "E-000");   // error: Employee is abstract; cannot be instantiated
```

In `Main.java`: the line that proves the point. Remove the `//` to see the error, then put it back.

> **বাংলায়:** `Main.java`-র এই লাইনটাই মূল কথা প্রমাণ করে। `//` মুছে error-টা দেখো, তারপর আবার বসিয়ে দাও।

---

```java
Employee[] staff = {
    robin,
    arif,
    new FullTimeEmployee("Karim Uddin", "E-103", 55000)
};
```

You can't create an `Employee`, but you **can** make an `Employee[]` array and fill it with concrete employees.

> **বাংলায়:** `Employee` অবজেক্ট বানানো যায় না, কিন্তু `Employee[]` অ্যারে **বানানো যায়**, আর তাতে concrete কর্মীদের রাখা যায়।

---

```java
for (int i = 0; i < staff.length; i++) {
    staff[i].printPaySlip();
    totalPayroll = totalPayroll + staff[i].calculateSalary();
}
```

The payroll loop knows **only** the abstract type `Employee`. The formulas are hidden inside the child classes. That's abstraction in action: the loop uses **what** an employee can do, never **how**.

> **বাংলায়:** বেতনের লুপ **শুধু** abstract টাইপ `Employee` জানে; সূত্রগুলো child ক্লাসের ভেতরে লুকানো। এটাই কাজে abstraction: লুপ কর্মী **কী** করতে পারে তা ব্যবহার করে, **কীভাবে** করে তা কখনো জানে না।

---

## 6. Expected output

**`java Main.java`**

```
=== Hiring ===
  [Employee constructor] E-101 Sabbir Hossain Robin
  [Employee constructor] E-102 Arif Hossain
  [Employee constructor] E-103 Karim Uddin

=== Monthly Payroll ===
Pay slip for Sabbir Hossain Robin (E-101)
  Type   : Full-time
  Salary : 61500.0 Tk
Pay slip for Arif Hossain (E-102)
  Type   : Part-time (80 h x 350.0 Tk)
  Salary : 28000.0 Tk
Pay slip for Karim Uddin (E-103)
  Type   : Full-time
  Salary : 84000.0 Tk

=== Summary ===
Employees     : 3
Total payroll : 173500.0 Tk
```

**`java Practice.java`**

```
=== Example 1: Notifications ===
[Email] To: robin@example.com | Subject: Order shipped
        Your order #5521 is on the way.
   (log) delivered to robin@example.com
[SMS]   To: 01700-000002 | Your OTP is 4821. Do not share it. (34 chars)
   (log) delivered to 01700-000002
[Push]  FriendBook -> @rafi_bd: Mim liked your photo.
   (log) delivered to rafi_bd

=== Example 2: Bank Loans ===
Home loan for Kamal Hossain
  Amount     : 2000000.00 Tk for 10 years at 9.0%
  Interest   : 1800000.00 Tk
  Per month  : 31666.67 Tk
Personal loan for Sumaiya Akter
  Amount     : 200000.00 Tk for 2 years at 12.0%
  Interest   : 48000.00 Tk
  Per month  : 10333.33 Tk

=== Example 3: A New Kind of Employee ===
  [Employee constructor] E-201 Tanvir Ahmed
  [Employee constructor] E-202 Mim Chowdhury
  [Employee constructor] E-203 Sajid Khan

Tanvir Ahmed | Full-time | 54000.0 Tk
Mim Chowdhury | Intern | 12000.0 Tk
Sajid Khan | Part-time (40 h x 400.0 Tk) | 16000.0 Tk
Total: 82000.0 Tk

=== Example 4: Interface Shareable ===
Shared blog post "10 Java tips for beginners" by Sadia on Facebook
Shared product "Wireless Earbuds" (2200.0 Tk) on Facebook
Shared product "Smart Watch" (4500.0 Tk) on WhatsApp

=== Example 5: Abstraction You Already Use ===
Math.sqrt(144)               = 12.0
"bangladesh".toUpperCase()   = BANGLADESH
"Dhaka".length()             = 5
String.format("%.2f", 2.0/3) = 0.67
```

**Things that might surprise you:**

- **`[Employee constructor]` appears although `Employee` is abstract.** You can't call `new Employee(...)` yourself, but every child's `super(...)` runs it.
- **`printPaySlip()` lives in `Employee`, yet prints each child's salary and type.** It calls the abstract methods, and dispatch runs the child's versions.
- **Example 3's `runPayroll()` handled `Intern` without any change.** `Intern` didn't exist when the payroll idea was designed; abstraction made it plug in cleanly.
- **The loan amounts use `String.format("%.2f", …)`.** Without it, the home loan's monthly installment would print as `31666.666666666668`.
- **`Shareable s = new Product(...)` works** even though `Product` has no parent class except `Object`: an interface is a type too.

> **বাংলায়:** কিছু জিনিস অবাক করতে পারে। `Employee` abstract হলেও `[Employee constructor]` প্রিন্ট হয়: তুমি নিজে `new Employee(...)` লিখতে পারো না, কিন্তু প্রতিটি child-এর `super(...)` সেটা চালায়। `printPaySlip()` আছে `Employee`-তে, তবু প্রতিটি child-এর বেতন আর ধরন দেখায়, কারণ এটা abstract method ডাকে আর dispatch child-এর সংস্করণ চালায়। Example 3-এর `runPayroll()` কোনো পরিবর্তন ছাড়াই `Intern` সামলেছে, অথচ বেতনের ধারণা ডিজাইন করার সময় `Intern` ছিলই না। লোনের হিসাবে `String.format("%.2f", …)` ব্যবহার করা হয়েছে, নাহলে মাসিক কিস্তি `31666.666666666668` দেখাত। আর `Product`-এর `Object` ছাড়া কোনো parent না থাকলেও `Shareable s = new Product(...)` চলে, কারণ interface-ও একটা টাইপ।

---

## 7. Common mistakes and how to fix them

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | Creating an object of an abstract class: `new Employee("Rahim", "E-000")` | `Employee is abstract; cannot be instantiated` | Create a concrete child: `new FullTimeEmployee(...)` |
| 2 | Giving an abstract method a body: `public abstract double calculateSalary() { return 0; }` | `abstract methods cannot have a body` | Remove the body and end with `;` (or remove `abstract`) |
| 3 | An abstract method in a class that isn't marked `abstract` | `Employee is not abstract and does not override abstract method calculateSalary() in Employee` | Write `public abstract class Employee` |
| 4 | A child that forgets an abstract method: `class Intern extends Employee` without `calculateSalary()` | `Intern is not abstract and does not override abstract method calculateSalary() in Employee` | Implement every abstract method (or make the child `abstract` too) |
| 5 | Forgetting the word `abstract` on a body-less method: `public double calculateSalary();` | `missing method body, or declare abstract` | Add `abstract`, or write a body |
| 6 | A private abstract method: `private abstract void secret();` | `illegal combination of modifiers: abstract and private` | Abstract methods must be visible to children: use `public` or `protected` |
| 7 | A final abstract class: `final abstract class B` | `illegal combination of modifiers: abstract and final` | `abstract` needs children; `final` forbids them. Pick one. |
| 8 | Creating an object of an interface: `new Shareable()` | `Shareable is abstract; cannot be instantiated` | Create an implementing class: `new BlogPost(...)` |
| 9 | Implementing an interface method without `public`: `void share(String platform)` | `share(String) in Photo cannot implement share(String) in Shareable` … `attempting to assign weaker access privileges; was public` | Write `public void share(String platform)` |
| 10 | A class that implements an interface but forgets its method | `Photo is not abstract and does not override abstract method share(String) in Shareable` | Implement every interface method |
| 11 | Mixing up the keywords: `class Video extends Shareable` / `class Alert implements Notification` | `no interface expected here` / `interface expected here` | **extends** a class, **implements** an interface |

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: abstract class বা interface-এর অবজেক্ট বানানো; abstract method-এ body লিখে ফেলা; abstract method রেখে ক্লাসে `abstract` লিখতে ভুলে যাওয়া; child-এ কোনো abstract method implement করতে ভুলে যাওয়া (কম্পাইলার ঠিক কোন method বাকি আছে তার নাম বলে দেয়); body ছাড়া method-এ `abstract` না লেখা; `abstract`-এর সাথে `private` বা `final` মেশানো (abstract মানে child-কে লিখতেই হবে, অথচ private হলে child দেখতে পায় না, আর final হলে child থাকতেই পারে না); interface-এর method implement করার সময় `public` বাদ দেওয়া; আর `extends` আর `implements` গুলিয়ে ফেলা। মনে রাখো: ক্লাসকে **extends**, interface-কে **implements**।

---

## 8. Comparing similar ideas

### Abstract class vs interface

| | Abstract class | Interface |
|---|---|---|
| Keyword | `abstract class` | `interface` |
| A class uses it with | `extends`, and only **one** | `implements`, and **many** are allowed |
| Methods | Abstract **and** concrete | Abstract by default (automatically `public abstract`); a few special kinds with bodies exist, coming in 04-Intermediate |
| Fields | Any kind: `private`, `protected`, normal instance fields | No normal fields (only constants, coming in 04-Intermediate) |
| Constructor | Yes | No |
| Can you write `new`? | No | No |
| Relationship | **is-a**: a FullTimeEmployee **is an** Employee | **can-do**: a BlogPost **can be** shared |
| Best for | Closely related classes that share code and data | Unrelated classes that share an ability |
| Example here | `Employee`, `Notification`, `Loan` | `Shareable` |

> **বাংলায়:** **Abstract class** `extends` দিয়ে ব্যবহার হয় এবং একটা ক্লাস মাত্র **একটাই** extend করতে পারে; এতে abstract আর concrete দুই ধরনের method, যেকোনো ধরনের field, আর constructor থাকতে পারে; সম্পর্কটা **is-a**, আর ঘনিষ্ঠভাবে সম্পর্কিত ক্লাস, যারা কোড আর ডেটা ভাগ করে, তাদের জন্য সবচেয়ে ভালো। **Interface** `implements` দিয়ে ব্যবহার হয় এবং একটা ক্লাস **অনেকগুলো** implement করতে পারে; এর method ডিফল্টভাবে `public abstract`, সাধারণ field বা constructor নেই; সম্পর্কটা **can-do**, আর সম্পর্কহীন ক্লাস, যাদের একটা সাধারণ সক্ষমতা আছে, তাদের জন্য সবচেয়ে ভালো। দুটোরই `new` দিয়ে অবজেক্ট বানানো যায় না।

### Abstract class vs concrete class

| | Abstract class | Concrete class |
|---|---|---|
| `new` allowed? | No | Yes |
| Abstract methods? | Allowed (zero or more) | Not allowed |
| Purpose | A general idea that groups related classes | A complete, usable class |
| Example | `Employee` | `FullTimeEmployee` |

> **বাংলায়:** abstract class-এর অবজেক্ট বানানো যায় না, এতে abstract method থাকতে পারে, আর এটা সম্পর্কিত ক্লাসগুলোকে এক দলে রাখা একটা সাধারণ ধারণা। concrete class সম্পূর্ণ ও ব্যবহারযোগ্য, এর অবজেক্ট বানানো যায়, কিন্তু এতে abstract method থাকতে পারে না।

### Abstract method vs concrete method

| | Abstract method | Concrete method |
|---|---|---|
| Body | None: ends with `;` | Has `{ ... }` |
| Says | **What** must be done | **How** it's done |
| Where allowed | Abstract classes and interfaces | Any class |
| Child must override? | Yes (if the child is concrete) | No, it's optional |

> **বাংলায়:** abstract method-এর body নেই, এটা শুধু বলে **কী** করতে হবে, থাকতে পারে কেবল abstract class বা interface-এ, আর concrete child-কে এটা override করতেই হবে। concrete method-এর body আছে, এটা বলে **কীভাবে** করা হয়, যেকোনো ক্লাসে থাকতে পারে, আর override করা ঐচ্ছিক।

### Abstraction vs encapsulation

| | Encapsulation | Abstraction |
|---|---|---|
| Main question | *How do I protect the data?* | *What should the outside world see?* |
| Hides | The **data** (private fields) | The **complexity** (how something is done) |
| Java tools | `private` fields, getters, setters | Abstract classes, abstract methods, interfaces |
| Example | `balance` can only change through `deposit()` | Payroll calls `calculateSalary()` without knowing the formula |

They work together: encapsulation hides the inside of **one class**; abstraction decides which **essential operations** a whole group of classes offers.

> **বাংলায়:** encapsulation-এর প্রশ্ন "ডেটা কীভাবে সুরক্ষিত রাখব?", এটা লুকায় **ডেটা** (private field, getter, setter দিয়ে)। abstraction-এর প্রশ্ন "বাইরের দুনিয়া কী দেখবে?", এটা লুকায় **জটিলতা**, অর্থাৎ কাজটা কীভাবে হয় (abstract class, abstract method, interface দিয়ে)। দুটো একসাথে কাজ করে: encapsulation **একটা ক্লাসের** ভেতর লুকায়, আর abstraction ঠিক করে একদল ক্লাস কোন কোন **জরুরি কাজ** দেবে।

### The four pillars together

You've now studied all four pillars of OOP:

| Pillar | One-line idea | Key Java tools | Where you saw it |
|---|---|---|---|
| **Encapsulation** | Protect the data | `private`, getters, setters | `BankAccount`'s balance |
| **Inheritance** | Reuse a parent's code | `extends`, `super` | `SavingsAccount extends Account` |
| **Polymorphism** | One call, many behaviours | Overloading, overriding, upcasting | `payment.pay(amount)` |
| **Abstraction** | Show what, hide how | `abstract`, `interface` | `Employee.calculateSalary()` |

> **বাংলায়:** তুমি এখন OOP-এর চারটি স্তম্ভই শিখে ফেলেছ। **Encapsulation**: ডেটা সুরক্ষা (`private`, getter, setter)। **Inheritance**: parent-এর কোড পুনরায় ব্যবহার (`extends`, `super`)। **Polymorphism**: এক call, অনেক আচরণ (overloading, overriding, upcasting)। **Abstraction**: কী তা দেখাও, কীভাবে তা লুকাও (`abstract`, `interface`)। পরীক্ষায় "OOP-এর চারটি স্তম্ভ উদাহরণসহ ব্যাখ্যা করো" খুব সাধারণ প্রশ্ন, এই টেবিলটা কাজে লাগবে।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/03-Four-Pillars/04-Abstraction"

java Main.java        # Java compiles Employee.java and its children automatically
java Practice.java    # Java compiles Notification.java, Loan.java, Shareable.java, ... automatically
```

The two-step way also works: `javac *.java`, then `java Main`. Remember to run `javac` again after every change.

**In VS Code:** open the built-in terminal (**Terminal → New Terminal**) and type the same commands. If the editor underlines class names like `Employee` in red with *"cannot be resolved to a type"*, or the **Run** button fails, that comes from how VS Code sets up loose Java files that live in different files of a folder, not from your code: `java Main.java` in the terminal still works.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই পুরো পথ কোটেশনের ভেতরে লেখো। `java Main.java` চালালে জাভা দরকারি অন্য ক্লাস আর interface ফাইলগুলো নিজে থেকে কম্পাইল করে নেয়। দুই ধাপের পদ্ধতিও চলে (`javac *.java`, তারপর `java Main`), তবে প্রতিবার কোড বদলানোর পর আবার `javac` চালাতে হবে। VS Code-এ **Terminal → New Terminal** খুলে একই কমান্ড লেখো। এডিটর যদি ক্লাসের নামের নিচে লাল দাগ দিয়ে *"cannot be resolved to a type"* দেখায়, বা **Run** বাটন কাজ না করে, সেটা VS Code-এর আলগা জাভা ফাইল সাজানোর পদ্ধতির কারণে, তোমার কোডের দোষ নয়; টার্মিনালে `java Main.java` ঠিকই চলবে।

---

## 10. Looking ahead

- **04-Intermediate / 01-Static-and-Final:** you'll see why `abstract` and `final` can never go together (mistake 7), and how `static` members belong to a class rather than its objects.
- **04-Intermediate / 02-Interfaces:** the full story of interfaces: implementing several at once, constants, `default` methods, and when to choose an interface over an abstract class.
- **06 · Design Patterns:** patterns like **Strategy** and **Factory** are built almost entirely on abstraction: code talks to an abstract type, and the concrete class can be swapped without touching that code, exactly like `runPayroll()` and `Intern`.

> **বাংলায়:** **Static and Final** টপিকে দেখবে `abstract` আর `final` কেন কখনো একসাথে থাকতে পারে না, আর `static` member কীভাবে অবজেক্টের বদলে ক্লাসের হয়। **Interfaces** টপিকে interface-এর পুরো গল্প: একসাথে কয়েকটা implement করা, constant, `default` method, আর কখন abstract class-এর বদলে interface বেছে নিতে হয়। পরে **Design Patterns**-এ দেখবে Strategy আর Factory-এর মতো প্যাটার্ন প্রায় পুরোটাই abstraction-এর ওপর দাঁড়ানো: কোড একটা abstract টাইপের সাথে কথা বলে, আর সেই কোড না ছুঁয়েই concrete ক্লাস বদলে ফেলা যায়, ঠিক `runPayroll()` আর `Intern`-এর মতো।

---

## 11. Quick revision notes

- **Abstraction** = show the essential **what**, hide the **how**.
- `abstract` method: no body, ends with `;`. `abstract` class: can't be instantiated with `new`.
- A class with even one abstract method **must** be abstract. An abstract class may also have fields, constructors and concrete methods.
- A concrete child **must** override every abstract method, or it won't compile.
- An abstract class can still be a **type**: `Employee e = new FullTimeEmployee(...)`, `Employee[] staff`.
- Abstract classes **have constructors**; they run through the child's `super(...)`.
- A concrete method in the parent can call abstract methods; dispatch runs the child's versions.
- **Interface** = a list of abilities. `implements`, methods automatically `public abstract`, no constructor. A class can implement **many** interfaces but extend only **one** class.
- `abstract` cannot be combined with `private` or `final`.
- **Exam tip:** "Abstract class vs interface" (section 8) and "Can an abstract class have a constructor?" (yes, and why) are favourite questions. Also be ready to explain all **four pillars** with one example each.

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো দেখে নিও। Abstraction মানে জরুরি **কী** দেখাও, **কীভাবে** লুকাও। abstract method-এর body নেই; abstract class-এর অবজেক্ট বানানো যায় না; একটা abstract method থাকলেও ক্লাসকে abstract হতে হবে; concrete child-কে সব abstract method override করতে হবে। abstract class-এর constructor আছে, যা child-এর `super(...)` দিয়ে চলে। interface হলো সক্ষমতার তালিকা; একটা ক্লাস অনেক interface implement করতে পারে, কিন্তু extend করতে পারে মাত্র একটা ক্লাস। **পরীক্ষার টিপস:** "abstract class বনাম interface" আর "abstract class-এর কি constructor থাকতে পারে?" (হ্যাঁ, এবং কেন), এই দুটো প্রিয় প্রশ্ন। চারটি স্তম্ভই একটা করে উদাহরণসহ ব্যাখ্যা করার প্রস্তুতি রাখো।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. In `Intern.java`, delete the whole `calculateSalary()` method and run `Practice.java`. Read the error, then put the method back.
3. Open **`Exercises.md`** and solve the 5 exercises on your own.
4. Tell me when you're done, and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর `Intern.java` থেকে পুরো `calculateSalary()` method মুছে `Practice.java` চালাও, error-টা পড়ো, তারপর method-টা আবার বসিয়ে দাও। এরপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
