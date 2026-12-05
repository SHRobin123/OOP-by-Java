# 01 · Class

**Roadmap:** (01-Java-Fundamentals) 07-Methods → 02-OOP-Basics → **01-Class** → 02-Object → 03-Attributes → 04-Methods → 05-Constructors → (03-Four-Pillars) 01-Encapsulation

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Student.java` | The model class: the `Student` blueprint |
| `Main.java` | The main example: the Main class that creates students and uses them |
| `Practice.java` | Five more examples: a batch of students, mobile wallet, cart, posts, cars |
| `MobileWallet.java`, `CartItem.java`, `Post.java`, `Car.java` | Model classes used by `Practice.java` |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've really tried each exercise |

---

## 1. Why do we need classes?

Imagine you're writing software for your university's student office. For one student you need a name, an ID, a department and a CGPA. With what you know so far, that's four variables:

```java
String student1Name = "Sabbir Hossain Robin";
String student1Id = "261010159";
String student1Department = "CSE";
double student1Cgpa = 3.85;
```

Now do the same for 100 students: **400 loose variables**. And the problems don't stop there:

- Nothing ties `student1Name` to `student1Cgpa`. Java sees them as unrelated boxes; only *you* know they belong together.
- To print a student's details you copy the same four `println` lines again for every student.
- Adding one new piece of data (say, a phone number) means adding 100 more variables.
- The actions (print a student, check a scholarship) live far away from the data they use.

Arrays help a little (`String[] names; double[] cgpas;`), but then you must keep several arrays in exactly the same order forever. Sort one and forget the others, and Robin suddenly has Rafi's CGPA.

A **class** solves this. It lets you create your own type, `Student`, that keeps the **data** (name, ID, department, CGPA) and the **behaviour** (show info, check scholarship) together in one place. Then one student is one value of type `Student`, and 100 students are 100 `Student` objects.

> **বাংলায়:** ধরো, তুমি তোমার ইউনিভার্সিটির স্টুডেন্ট অফিসের জন্য একটি সফটওয়্যার বানাচ্ছ। একজন স্টুডেন্টের জন্য লাগবে নাম, আইডি, ডিপার্টমেন্ট আর CGPA, অর্থাৎ চারটি ভেরিয়েবল। ১০০ জন স্টুডেন্ট হলে লাগবে **৪০০টি আলাদা ভেরিয়েবল**! সমস্যা এখানেই শেষ না। `student1Name` আর `student1Cgpa` যে একই স্টুডেন্টের, জাভা তা জানে না; শুধু তুমি জানো। প্রত্যেক স্টুডেন্টের তথ্য প্রিন্ট করতে একই `println` লাইনগুলো বারবার কপি করতে হয়। নতুন একটি তথ্য (যেমন ফোন নম্বর) যোগ করতে চাইলে আরও ১০০টি ভেরিয়েবল লাগে। আর ডেটা থাকে এক জায়গায়, কাজগুলো (তথ্য দেখানো, স্কলারশিপ চেক করা) থাকে আরেক জায়গায়।
>
> Array দিয়ে কিছুটা সামলানো যায়, কিন্তু তখন কয়েকটি array সবসময় হুবহু একই ক্রমে রাখতে হয়। একটা sort করে বাকিগুলোর কথা ভুলে গেলেই Robin-এর পাশে চলে আসবে Rafi-র CGPA। **ক্লাস** এই সমস্যার সমাধান। ক্লাস দিয়ে তুমি নিজের একটি টাইপ বানাতে পারো, যেমন `Student`, যেখানে **ডেটা** (নাম, আইডি, ডিপার্টমেন্ট, CGPA) আর **আচরণ** (তথ্য দেখানো, স্কলারশিপ চেক করা) এক জায়গায় একসাথে থাকে। তখন একজন স্টুডেন্ট মানে একটি `Student` অবজেক্ট, আর ১০০ জন মানে ১০০টি `Student` অবজেক্ট।

---

## 2. A real-world example: blueprints and cookie cutters

An architect draws **one blueprint** for a house. From that single drawing, a builder can build many houses. Every house has the same rooms, doors and windows, but each one has its own owner, its own paint colour and its own furniture. Nobody lives in the blueprint; people live in the houses.

A **cookie cutter** works the same way: one cutter, many cookies. Every cookie has the same shape, but one can have chocolate on top and another sprinkles.

You've seen this at university too: the **admission form** is designed once (Name, ID, Department, …), then thousands of students each fill in their own copy.

| Real world | The design (class) | The real things (objects) |
|---|---|---|
| Housing | House blueprint | Rahim's house, Karim's house |
| Kitchen | Cookie cutter | Each cookie |
| University | Blank admission form | Each filled-in form |
| Your class slides | The drawing of a car | `toyota`, `ferrari`, `bmw` |

In Java, the design is the **class**, and each real thing built from it is an **object**.

> **বাংলায়:** একজন আর্কিটেক্ট একটি বাড়ির **একটি নকশা (blueprint)** আঁকেন। সেই একটি নকশা দেখে অনেকগুলো বাড়ি বানানো যায়। সব বাড়িতে একই রকম ঘর, দরজা, জানালা থাকে, কিন্তু প্রতিটির মালিক, রং আর আসবাব আলাদা। নকশার ভেতরে কেউ থাকে না; মানুষ থাকে বাড়িতে। **কুকি কাটার**-ও একই রকম: একটি কাটার দিয়ে অনেক কুকি, সবগুলোর আকার এক, কিন্তু কোনোটার ওপরে চকলেট, কোনোটায় স্প্রিংকলস। ইউনিভার্সিটিতেও দেখেছ: **ভর্তি ফরম** একবার ডিজাইন করা হয় (নাম, আইডি, ডিপার্টমেন্ট …), তারপর হাজার হাজার স্টুডেন্ট নিজের নিজের কপি পূরণ করে। জাভাতে নকশাটি হলো **ক্লাস**, আর সেই নকশা থেকে বানানো প্রতিটি আসল জিনিস হলো **অবজেক্ট**।

---

## 3. What is a class?

A **class** is a **blueprint (template)** that describes what data and what behaviour its objects will have.

- The **data** are called **attributes** or **fields**: what every object *has* (a student has a name, an ID, a CGPA).
- The **behaviour** is written as **methods**: what every object can *do* (a student can show their info, study, check their scholarship).

Your teacher's slides say it in two lines: a class is the *"blue print of an object"*, and an object is *"made from the class structure"*.

A class is also a **new data type** that you create yourself. Java already has types like `int` and `String`. After you write `class Student`, you can use `Student` as a type too:

```java
int age = 20;                    // a built-in type
String name = "Robin";           // a type from Java's library
Student s1 = new Student(...);   // YOUR OWN type
```

Writing a class does **not** create any student. It only describes what a student looks like. Students (objects) are created later, with `new`.

> **বাংলায়:** **ক্লাস** হলো একটি **নকশা বা টেমপ্লেট**, যা বলে দেয় এর অবজেক্টগুলোর কী কী ডেটা থাকবে আর তারা কী কী কাজ করতে পারবে। ডেটাগুলোকে বলে **attribute** বা **field**: প্রতিটি অবজেক্টের যা *আছে* (যেমন স্টুডেন্টের নাম, আইডি, CGPA)। আর কাজগুলো লেখা হয় **method** হিসেবে: প্রতিটি অবজেক্ট যা *করতে পারে* (যেমন নিজের তথ্য দেখানো, পড়াশোনা করা, স্কলারশিপ চেক করা)। তোমার স্যারের স্লাইডেও একই কথা: ক্লাস হলো অবজেক্টের *blueprint*, আর অবজেক্ট তৈরি হয় ক্লাসের কাঠামো থেকে।
>
> ক্লাস আসলে তোমার নিজের বানানো একটি **নতুন ডেটা টাইপ**। জাভাতে `int`, `String`-এর মতো টাইপ আগে থেকেই আছে; `class Student` লেখার পর `Student`-কেও তুমি টাইপ হিসেবে ব্যবহার করতে পারবে। মনে রাখো, ক্লাস লিখলেই কোনো স্টুডেন্ট তৈরি হয় না; ক্লাস শুধু বর্ণনা দেয় একজন স্টুডেন্ট দেখতে কেমন। আসল স্টুডেন্ট (অবজেক্ট) তৈরি হয় পরে, `new` দিয়ে।

---

## 4. How a class works

### 4.1 The smallest possible class

```java
public class Student {
}
```

This is a complete, valid class: a name (`Student`) and a body between `{` and `}`. It's empty, so it isn't useful yet, but it compiles.

> **বাংলায়:** এটি একটি সম্পূর্ণ, বৈধ ক্লাস: একটি নাম (`Student`) আর `{` `}`-এর ভেতরে বডি। ভেতরে কিছু নেই বলে এখনো কোনো কাজে লাগবে না, কিন্তু কম্পাইল ঠিকই হবে।

### 4.2 The anatomy of a class: fields, constructor, methods

A typical class has three parts, usually in this order:

```java
public class Student {

    // 1. FIELDS: what every student HAS
    String name;
    double cgpa;

    // 2. CONSTRUCTOR: how a new student is SET UP
    Student(String studentName, double studentCgpa) {
        name = studentName;
        cgpa = studentCgpa;
    }

    // 3. METHODS: what every student can DO
    void showInfo() {
        System.out.println(name + " has CGPA " + cgpa);
    }
}
```

| Part | Answers the question | How to recognise it | Details in |
|---|---|---|---|
| **Fields** (attributes) | What does it *have*? | A variable declared in the class body: `String name;` | 03-Attributes |
| **Constructor** | How is a new one *set up*? | Same name as the class, **no return type** | 05-Constructors |
| **Methods** | What can it *do*? | A return type (`void` = gives nothing back), a name, `( )` and a body | 04-Methods |

You'll study each part in its own topic. For now, just learn to recognise them.

> **বাংলায়:** একটি সাধারণ ক্লাসে তিনটি অংশ থাকে, সাধারণত এই ক্রমে। **Field (attribute):** প্রতিটি অবজেক্টের যা *আছে*; ক্লাসের বডিতে ভেরিয়েবলের মতো লেখা হয় (`String name;`)। **Constructor:** নতুন অবজেক্ট তৈরির সময় সেটিকে *সাজিয়ে দেয়*; এর নাম ক্লাসের নামের হুবহু এক, আর এর কোনো return type থাকে না। **Method:** অবজেক্ট যা *করতে পারে*; এতে একটি return type (`void` মানে কিছু ফেরত দেয় না), একটি নাম, `( )` আর একটি বডি থাকে। প্রতিটি অংশ আলাদা টপিকে বিস্তারিত শিখবে (03-Attributes, 04-Methods, 05-Constructors); আপাতত শুধু দেখে চিনতে শেখো।

### 4.3 Naming a class

The **rules** are the same as for variables: letters, digits, `_` and `$`; it can't start with a digit; it can't be a keyword. The **conventions** are different:

- Class names use **PascalCase**: every word starts with a capital letter: `Student`, `BankAccount`, `ShoppingCart`.
- A class name is usually a **singular noun**: `Student`, not `Students` or `ManageStudent`.
- The fields and methods inside it use **camelCase**: `name`, `cgpa`, `showInfo()`.

In class you wrote `student.java` with `class student`, and fields like `Name` and `Brand`. Java accepts all of that, but professionals would write `Student`, `name` and `brand`. That one habit makes code much easier to read: a capital letter at the start means "this is a class".

> **বাংলায়:** ক্লাসের নামের **নিয়ম** ভেরিয়েবলের মতোই: অক্ষর, সংখ্যা, `_`, `$` চলবে; সংখ্যা দিয়ে শুরু করা যাবে না; কোনো keyword হতে পারবে না। তবে **convention** আলাদা। ক্লাসের নাম লেখা হয় **PascalCase**-এ, অর্থাৎ প্রতিটি শব্দের প্রথম অক্ষর বড় হাতের (`Student`, `BankAccount`)। নামটি সাধারণত একবচন বিশেষ্য হয় (`Students` নয়, `Student`)। আর ক্লাসের ভেতরের field ও method-এর নাম **camelCase**-এ (`name`, `showInfo()`)।
>
> ক্লাসে তুমি `class student` আর `Name`, `Brand` লিখেছ। জাভা এগুলো মেনে নেয়, কিন্তু পেশাদাররা লিখবেন `Student`, `name`, `brand`। শুরুতে বড় হাতের অক্ষর দেখলেই যেন বোঝা যায় "এটা একটা ক্লাস", এই ছোট্ট অভ্যাসটাই কোড পড়া অনেক সহজ করে দেয়।

### 4.4 One public class per file, and the file name must match

```
Student.java   →   public class Student { ... }    ✓
Student.java   →   public class student { ... }    ✗ (lowercase s)
Main.java      →   public class Main { ... }       ✓
```

- A `.java` file can contain **at most one `public` class**.
- The file name must be **exactly** the public class name plus `.java`, **including capital letters**.
- A file *may* contain extra classes that aren't `public`, but the clean habit (and your course's style) is **one class per file**.

> **বাংলায়:** একটি `.java` ফাইলে **সর্বোচ্চ একটি `public` ক্লাস** থাকতে পারে, আর ফাইলের নাম হতে হবে **হুবহু** সেই public ক্লাসের নাম + `.java`, বড়-ছোট হাতের অক্ষরসহ। তাই `Student.java` ফাইলে `public class student` লিখলে কম্পাইল হবে না। একটি ফাইলে public নয় এমন বাড়তি ক্লাসও রাখা যায়, তবে ভালো অভ্যাস (আর তোমার কোর্সের স্টাইল) হলো **প্রতিটি ক্লাস আলাদা ফাইলে**।

### 4.5 A model class in its own file, plus a Main class

This is exactly how you work in class (`Car.java` + `BasicClass.java`):

```
01-Class/
├── Student.java   ← the MODEL class: describes a student, has NO main
└── Main.java      ← the MAIN class: has main(), creates students and uses them
```

```java
// Main.java
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Sabbir Hossain Robin", 3.85);
        s1.showInfo();
    }
}
```

When you run `java Main.java`, Java sees that `Main` uses `Student`, finds `Student.java` in the same folder and compiles it automatically (Java 22 and newer). You'll learn more about the Main class in the next topic.

**A note on `package`:** NetBeans adds a line like `package basicclass;` at the top of your class files. A package is a way to group classes into folders, which you'll meet later. The folders in this course use **no package**, so don't copy that line here.

> **বাংলায়:** ক্লাসে তুমি ঠিক এভাবেই কাজ করো (`Car.java` + `BasicClass.java`)। **Model class** (`Student.java`) শুধু বর্ণনা দেয় একজন স্টুডেন্ট কেমন; এতে `main` থাকে না। **Main class** (`Main.java`)-এ `main` থাকে; সে-ই স্টুডেন্ট তৈরি করে আর ব্যবহার করে। `java Main.java` চালালে জাভা দেখে যে `Main` ক্লাস `Student` ব্যবহার করছে, তখন একই ফোল্ডার থেকে `Student.java` খুঁজে নিজেই কম্পাইল করে নেয় (Java 22 ও তার পরের ভার্সনে)। Main class নিয়ে বিস্তারিত পরের টপিকে।
>
> NetBeans তোমার ফাইলের শুরুতে `package basicclass;`-এর মতো একটি লাইন যোগ করে। Package হলো ক্লাসগুলোকে ফোল্ডারে ভাগ করে রাখার একটি উপায়, পরে শিখবে। এই কোর্সের ফোল্ডারগুলোতে কোনো package নেই, তাই এখানে ওই লাইনটি কপি করবে না।

### 4.6 A first look at objects

Once the class exists, `new` builds objects from it, and the **dot** (`.`) lets you use an object's fields and methods:

```java
Student robin = new Student("Sabbir Hossain Robin", 3.85);   // build one student
Student rafi = new Student("Rafi Ahmed", 3.40);              // build another one

robin.showInfo();       // Sabbir Hossain Robin has CGPA 3.85
rafi.showInfo();        // Rafi Ahmed has CGPA 3.4
```

One class, two objects, each with its own data. You'll study objects properly in the next topic (02-Object).

> **বাংলায়:** ক্লাস তৈরি হয়ে গেলে `new` দিয়ে সেই ক্লাস থেকে অবজেক্ট বানানো যায়, আর **ডট** (`.`) দিয়ে অবজেক্টের field ও method ব্যবহার করা যায়। একটি ক্লাস, দুটি অবজেক্ট, প্রত্যেকের নিজস্ব ডেটা। অবজেক্ট নিয়ে বিস্তারিত শিখবে পরের টপিকে (02-Object)।

---

## 5. The code: `Student.java` and `Main.java`, line by line

Open `Student.java` and `Main.java` next to this file. Here is what each important line does.

### `Student.java`: the model class

---

```java
public class Student {
```

Starts the class. Because it's `public`, the file **must** be named `Student.java`. The name is PascalCase: capital S.

> **বাংলায়:** এখান থেকে ক্লাস শুরু। ক্লাসটি `public`, তাই ফাইলের নাম অবশ্যই `Student.java` হতে হবে। নামটি PascalCase-এ: বড় হাতের S।

---

```java
String name;
String id;
String department;
double cgpa;
```

The **fields**. They're declared inside the class but outside every method, and they have no values yet. **Every** `Student` object will get its **own** `name`, `id`, `department` and `cgpa`. `id` is a `String` because we never do arithmetic with an ID (same idea as in 01-Variables).

> **বাংলায়:** এগুলো **field**। ক্লাসের ভেতরে কিন্তু সব মেথডের বাইরে declare করা, আর এখনো কোনো মান দেওয়া হয়নি। **প্রতিটি** `Student` অবজেক্ট নিজের **আলাদা** `name`, `id`, `department` আর `cgpa` পাবে। আইডি দিয়ে কখনো যোগ-বিয়োগ করা হয় না, তাই `id` রাখা হয়েছে `String` হিসেবে (01-Variables-এর মতোই)।

---

```java
Student(String studentName, String studentId, String studentDepartment, double studentCgpa) {
    name = studentName;
    id = studentId;
    department = studentDepartment;
    cgpa = studentCgpa;
}
```

The **constructor**: same name as the class, no return type. It runs automatically every time you write `new Student(...)` and copies the four values it receives into the new student's fields. The parameter names (`studentName` …) are deliberately different from the field names, so it's always clear which is which. (05-Constructors shows another common style.)

> **বাংলায়:** এটা **constructor**: নাম ক্লাসের নামের হুবহু এক, কোনো return type নেই। প্রতিবার `new Student(...)` লিখলে এটা নিজে থেকেই চলে, আর যে চারটি মান পায় সেগুলো নতুন স্টুডেন্টের field-এ রেখে দেয়। Parameter-এর নামগুলো (`studentName` …) ইচ্ছা করেই field-এর নাম থেকে আলাদা রাখা হয়েছে, যাতে কোনটা কী তা সবসময় পরিষ্কার থাকে। (05-Constructors-এ আরেকটি প্রচলিত স্টাইল দেখবে।)

---

```java
void showInfo() {
    System.out.println("Name       : " + name);
    ...
}
```

A **method**. `void` means it doesn't give back a value; it just does something (here, it prints). Inside the class it uses `name`, `id` … directly, with no dot. *Whose* name? **The student the method was called on**: `robin.showInfo()` prints Robin's data, `rafi.showInfo()` prints Rafi's.

> **বাংলায়:** এটা একটি **method**। `void` মানে এটি কোনো মান ফেরত দেয় না, শুধু একটা কাজ করে (এখানে প্রিন্ট করে)। ক্লাসের ভেতরে এটি `name`, `id` … সরাসরি ব্যবহার করে, কোনো ডট লাগে না। কিন্তু *কার* নাম? **যে স্টুডেন্টের ওপর মেথডটি call করা হয়েছে, তার।** `robin.showInfo()` দেখাবে Robin-এর তথ্য, `rafi.showInfo()` দেখাবে Rafi-র।

---

```java
void checkScholarship() {
    if (cgpa >= 3.75) {
```

A method that makes a decision using the object's own data. The same code gives different answers for different students, because each one has a different `cgpa`.

> **বাংলায়:** এই মেথডটি অবজেক্টের নিজের ডেটা দেখে সিদ্ধান্ত নেয়। কোড একই, কিন্তু ভিন্ন ভিন্ন স্টুডেন্টের জন্য উত্তর ভিন্ন, কারণ প্রত্যেকের `cgpa` আলাদা।

---

Notice what `Student.java` does **not** have: a `main` method. It's a blueprint, not a program, so you can't run it by itself.

> **বাংলায়:** খেয়াল করো, `Student.java`-তে **নেই** একটি জিনিস: `main` মেথড। এটা একটা নকশা, পুরো প্রোগ্রাম নয়, তাই একে আলাদাভাবে রান করা যায় না।

### `Main.java`: the Main class

---

```java
public class Main {
    public static void main(String[] args) {
```

The **Main class**: the class that holds the `main` method, where the program starts. Its job is to create objects and use them.

> **বাংলায়:** এটা **Main class**: যে ক্লাসে `main` মেথড আছে, প্রোগ্রাম সেখান থেকেই শুরু হয়। এর কাজ হলো অবজেক্ট তৈরি করা আর সেগুলো ব্যবহার করা।

---

```java
Student robin = new Student("Sabbir Hossain Robin", "261010159", "CSE", 3.85);
```

**The most important line in this lesson.** Read it in three pieces:

- `new Student(...)` builds a new student object. The constructor puts the four values into its fields, **in the same order** as the constructor's parameters: name, ID, department, CGPA.
- `Student robin` declares a variable named `robin` whose **type is `Student`**: our own class, used exactly like `int` or `String`.
- `=` stores the new student in `robin`, so we can use it later. (What exactly is stored? That's in 02-Object.)

> **বাংলায়:** **এই লাইনটাই আজকের মূল বিষয়।** তিন ভাগে পড়ো। `new Student(...)` একটি নতুন স্টুডেন্ট অবজেক্ট বানায়; constructor চারটি মান তার field-এ রেখে দেয়, **constructor-এর parameter-এর ক্রম অনুযায়ী**: নাম, আইডি, ডিপার্টমেন্ট, CGPA। `Student robin` মানে `robin` নামে একটি ভেরিয়েবল, যার **টাইপ হলো `Student`**: আমাদের নিজের ক্লাস, ঠিক `int` বা `String`-এর মতো করে ব্যবহার হচ্ছে। আর `=` নতুন স্টুডেন্টটিকে `robin`-এ রেখে দেয়, যাতে পরে ব্যবহার করা যায়। (ঠিক কী রাখা হয়, সেটা 02-Object-এ দেখবে।)

---

```java
robin.showInfo();
rafi.showInfo();
```

The dot means "this object's …". `robin.showInfo()` reads as "Robin, show your info". Same method, two different outputs.

> **বাংলায়:** ডট মানে "এই অবজেক্টের …"। `robin.showInfo()` পড়বে এভাবে: "Robin, তোমার তথ্য দেখাও।" মেথড একটাই, কিন্তু আউটপুট দুই রকম।

---

```java
rafi.cgpa = 3.80;
```

Changes **one field of one object**. Rafi's CGPA becomes 3.8; Robin's stays 3.85. This is what "each object has its own data" means.

> **বাংলায়:** এখানে **একটি অবজেক্টের একটি field** বদলানো হচ্ছে। Rafi-র CGPA হয়ে যায় 3.8, কিন্তু Robin-এর থাকে 3.85-ই। "প্রতিটি অবজেক্টের নিজস্ব ডেটা" কথাটির মানে এটাই।

---

## 6. Expected output

```
=== Student 1 ===
Name       : Sabbir Hossain Robin
ID         : 261010159
Department : CSE
CGPA       : 3.85

=== Student 2 ===
Name       : Rafi Ahmed
ID         : 261010126
Department : CSE
CGPA       : 3.4

=== What they do ===
Sabbir Hossain Robin is studying Java OOP.
Rafi Ahmed is studying Java OOP.
Sabbir Hossain Robin gets a merit scholarship.
Rafi Ahmed needs a CGPA of 3.75 for a scholarship.

=== After Rafi's new result ===
Rafi Ahmed gets a merit scholarship.
Robin's CGPA is still 3.85
```

**Why `3.4` and not `3.40`?** `cgpa` is a `double`, and Java drops trailing zeros when it prints a `double` (you saw `1200.50` print as `1200.5` in 01-Variables). The same thing happens to `3.80`, which is stored as `3.8`.

**In `Practice.java`** you'll see `Average CGPA: 3.723333333333333`. A `double` prints all of its digits. You'll learn to round output (with `printf`) later; for now, it's not a bug.

> **বাংলায়:** `3.40` না দেখিয়ে `3.4` দেখাচ্ছে, কারণ `cgpa` একটি `double`, আর জাভা `double` প্রিন্ট করার সময় শেষের বাড়তি শূন্য বাদ দেয় (01-Variables-এ দেখেছ `1200.50` প্রিন্ট হয় `1200.5`)। `3.80`-ও তাই জমা থাকে `3.8` হিসেবে। `Practice.java`-তে দেখবে `Average CGPA: 3.723333333333333`; `double` তার সব অঙ্ক প্রিন্ট করে। আউটপুট রাউন্ড করা (`printf` দিয়ে) পরে শিখবে; আপাতত এটা কোনো ভুল নয়।

---

## 7. Common mistakes and how to fix them

These are the **real** messages Java prints.

| # | Mistake | Java says | Fix |
|---|---|---|---|
| 1 | File name and public class name differ: `public class student` inside `Student.java` | `class student is public, should be declared in a file named student.java` | Make them identical, capitals included: `public class Student` in `Student.java` |
| 2 | Two public classes in one file | `class Course is public, should be declared in a file named Course.java` | Put each class in its own file |
| 3 | Capital C in the keyword: `public Class Student {` | `class, interface, annotation type, enum, record, method or field expected` | Keywords are all lowercase: `class` |
| 4 | Different capital letters when using the class: `student s = new student("Robin");` | `cannot find symbol … symbol: class student` | Use the exact name: `Student` |
| 5 | A statement written directly in the class body, e.g. `System.out.println("Hello");` under the fields | `<identifier> expected` | Statements belong inside a method (or a constructor) |
| 6 | A return type on the constructor: `void Student(String n) { … }` | When you call `new Student("Robin")`: `constructor Student in class Student cannot be applied to given types;` | A constructor has **no** return type, not even `void` |
| 7 | One `}` too many, so the class closes early | `class, interface, annotation type, enum, record, method or field expected` | Count your braces; use VS Code's **Format Document** so the indentation shows where each block ends |
| 8 | Running the model class: `java Student.java` | `error: can't find main(String[]) or main() method in class: Student` | Run the Main class: `java Main.java` |
| 9 | Copying NetBeans' `package basicclass;` line into these folders | `error: end of path to source file does not match its package name basicclass: Main.java` | Delete the `package` line |

**Why mistake 6 is sneaky:** with `void` in front, `Student(...)` is no longer a constructor; it's an ordinary method that happens to have the class's name. The class then has no constructor that takes a name, so `new Student("Robin")` fails.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: ফাইলের নাম আর public ক্লাসের নাম না মেলা (বড়-ছোট হাতের অক্ষরসহ মিলতে হবে); এক ফাইলে দুটি public ক্লাস রাখা; `class`-এর বদলে `Class` লেখা; ক্লাস ব্যবহারের সময় নামের বানানে বা বড়-ছোট অক্ষরে গরমিল; মেথডের বাইরে, সরাসরি ক্লাসের বডিতে স্টেটমেন্ট লেখা; constructor-এর সামনে `void` লেখা; একটা `}` বেশি দিয়ে ক্লাস আগেই বন্ধ করে ফেলা; `main` ছাড়া model class রান করার চেষ্টা; আর NetBeans থেকে `package` লাইন কপি করে আনা।
>
> ৬ নম্বর ভুলটা সবচেয়ে চালাক: সামনে `void` বসালে `Student(...)` আর constructor থাকে না, ক্লাসের নামে একটা সাধারণ মেথড হয়ে যায়। তখন নাম নেয় এমন কোনো constructor ক্লাসে থাকে না, তাই `new Student("Robin")` কাজ করে না।

---

## 8. Comparing similar ideas

### Class vs Object (a first look)

| | Class | Object |
|---|---|---|
| What it is | A blueprint / template | A real thing built from the blueprint |
| How many | Written once | As many as you need |
| Created with | The `class` keyword | The `new` keyword |
| Data | *Describes* the fields (`String name;`) | *Holds* actual values (`name` is `"Sabbir Hossain Robin"`) |
| Example | `Student` | `robin`, `rafi` |

The full comparison (with memory) is in 02-Object.

> **বাংলায়:** ক্লাস হলো নকশা, একবার লেখা হয়, `class` keyword দিয়ে; এটি শুধু বলে কী কী field থাকবে। অবজেক্ট হলো সেই নকশা থেকে বানানো আসল জিনিস, যত খুশি বানানো যায়, `new` দিয়ে; এর field-এ আসল মান থাকে (যেমন `name`-এ `"Sabbir Hossain Robin"`)। মেমরিসহ পূর্ণ তুলনা 02-Object-এ।

### Constructor vs Method

| | Constructor | Method |
|---|---|---|
| Name | Exactly the class name: `Student` | Any camelCase name, usually a verb: `showInfo` |
| Return type | **None**, not even `void` | Always one (`void` if it gives nothing back) |
| When it runs | Automatically, once, for each `new` | Every time you call it |
| Job | Set up a new object | Do something with an existing object |

> **বাংলায়:** Constructor-এর নাম হুবহু ক্লাসের নাম, আর এর কোনো return type নেই (এমনকি `void`-ও না); প্রতিটি `new`-এর সময় একবার নিজে থেকেই চলে, কাজ হলো নতুন অবজেক্টকে সাজিয়ে দেওয়া। মেথডের নাম যেকোনো camelCase শব্দ (সাধারণত একটি ক্রিয়া), সবসময় একটি return type থাকে, আর যতবার call করবে ততবার চলবে।

### Model class vs Main class

| | Model class | Main class |
|---|---|---|
| Has `main`? | No | Yes |
| Job | Describes one kind of thing | Starts the program, creates objects, uses them |
| Can you run it? | No | Yes |
| In this folder | `Student.java` | `Main.java` |
| In your class code | `Car.java`, `student.java`, `VirtualPet.java` | `BasicClass.java`, `ClassWork.java`, `Exercise.java` |

> **বাংলায়:** Model class একটি জিনিসের বর্ণনা দেয়, এতে `main` থাকে না, তাই রান করা যায় না (যেমন `Student.java`, ক্লাসের `Car.java`)। Main class-এ `main` থাকে; সে প্রোগ্রাম শুরু করে, অবজেক্ট বানায় আর ব্যবহার করে (যেমন `Main.java`, ক্লাসের `BasicClass.java`)।

### Naming styles

| What | Style | Examples |
|---|---|---|
| Class | PascalCase | `Student`, `BankAccount`, `MobileWallet` |
| Field, variable | camelCase | `name`, `cgpa`, `phoneNumber` |
| Method | camelCase, usually a verb | `showInfo()`, `payBill()`, `drive()` |
| Constant | UPPER_SNAKE_CASE | `VAT_RATE` |

> **বাংলায়:** ক্লাসের নাম PascalCase (`BankAccount`), field আর ভেরিয়েবল camelCase (`phoneNumber`), মেথড camelCase এবং সাধারণত একটি ক্রিয়া (`payBill()`), আর constant বড় হাতের অক্ষরে, শব্দের মাঝে `_` দিয়ে (`VAT_RATE`)।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/02-OOP-Basics/01-Class"

java Main.java        # compiles Main.java AND Student.java, then runs
java Practice.java    # compiles Practice.java and the classes it uses, then runs
```

You only ever run a file that has a `main` method. Since Java 22, `java Main.java` also compiles the other `.java` files in the folder that `Main` uses (here `Student.java`), so you don't need a separate compile step.

The classic two-step way works too:

```bash
javac Main.java       # compiles Main.java and Student.java into .class files
java Main             # runs the Main class (no .java at the end)
```

This leaves `.class` files in the folder; you can delete them afterwards.

**In VS Code:** open `Main.java` and click the small **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লিখবে। রান করবে শুধু সেই ফাইল, যেখানে `main` মেথড আছে। Java 22 থেকে `java Main.java` লিখলে `Main` যে ক্লাসগুলো ব্যবহার করে (এখানে `Student.java`), সেগুলোও একই ফোল্ডার থেকে নিজে কম্পাইল হয়ে যায়, আলাদা করে কম্পাইল করতে হয় না। পুরোনো দুই ধাপের নিয়মও (`javac Main.java`, তারপর `java Main`) কাজ করে, তবে তাতে ফোল্ডারে `.class` ফাইল তৈরি হয়; পরে মুছে ফেলতে পারো। VS Code-এ `main` মেথডের ঠিক ওপরে **Run** লেখাটিতে ক্লিক করলেও চলবে।

---

## 10. Looking ahead

Every OOP topic from here on builds on this one:

- **02-Object:** what `new` really does, what a variable like `robin` actually stores, what happens in memory, `null`, and the Main class in detail.
- **03-Attributes:** fields in depth: default values, instance vs local variables, and a first look at `static`.
- **04-Methods** and **05-Constructors:** the other two parts of the class anatomy.
- **03-Four-Pillars / 01-Encapsulation:** right now anyone can write `rafi.cgpa = 4.0;` from any class. Your fields have no access modifier, just like your class code. In Encapsulation you'll make them `private` and control changes with getters and setters.

> **বাংলায়:** সামনের সব OOP টপিক এই টপিকের ওপর দাঁড়িয়ে। **02-Object**-এ শিখবে `new` আসলে কী করে, `robin`-এর মতো ভেরিয়েবলে আসলে কী জমা থাকে, মেমরিতে কী ঘটে, `null` কী, আর Main class বিস্তারিত। **03-Attributes**-এ field নিয়ে গভীরে: default value, instance বনাম local variable, আর `static`-এর প্রথম পরিচয়। **04-Methods** আর **05-Constructors**-এ ক্লাসের বাকি দুটি অংশ। আর **Encapsulation**-এ: এখন যেকোনো ক্লাস থেকে `rafi.cgpa = 4.0;` লিখে ফেলা যায়, কারণ তোমার field-গুলোর সামনে কোনো access modifier নেই (ক্লাসের কোডের মতোই)। সেখানে field-গুলো `private` করে getter আর setter দিয়ে পরিবর্তন নিয়ন্ত্রণ করতে শিখবে।

---

## 11. Quick revision notes

- **Class:** a blueprint (template) that defines the **attributes** (data) and **methods** (behaviour) of its objects.
- A class is a **user-defined data type**: after writing `class Student`, you can declare `Student s1;` just like `int x;`.
- Writing a class creates **no objects**. Objects are created with `new`.
- **Anatomy:** fields = what it *has*; constructor = how a new one is *set up*; methods = what it can *do*.
- **Constructor:** same name as the class, **no return type**.
- **Naming:** classes in PascalCase (`BankAccount`); fields and methods in camelCase (`balance`, `showInfo()`).
- **One public class per file**, and the file name must equal the public class name (`Student.java` ↔ `public class Student`).
- **Model class** (no `main`, describes a thing) + **Main class** (has `main`, creates and uses objects).
- Run the file that has `main`: `java Main.java`.

**Exam tip:** a classic short question is *"What is a class? Give an example."* Write the one-line definition above, then a small class with two fields and one method:

```java
class Student {
    String name;          // attribute
    double cgpa;          // attribute

    void showInfo() {     // method
        System.out.println(name + " " + cgpa);
    }
}
```

Label the attributes and the method, and add one line: *"`Student` is the class; `new Student()` creates an object of it."*

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো একবার পড়ে নিও। **ক্লাস** হলো একটি নকশা, যা তার অবজেক্টগুলোর attribute (ডেটা) আর method (আচরণ) নির্ধারণ করে। ক্লাস একটি user-defined data type। ক্লাস লিখলে কোনো অবজেক্ট তৈরি হয় না, অবজেক্ট তৈরি হয় `new` দিয়ে। ক্লাসের তিন অংশ: field (কী আছে), constructor (নতুন অবজেক্ট কীভাবে সাজানো হবে), method (কী করতে পারে)। Constructor-এর নাম ক্লাসের নামের সমান, কোনো return type নেই। ক্লাসের নাম PascalCase, field আর মেথড camelCase। এক ফাইলে একটিমাত্র public ক্লাস, আর ফাইলের নাম = public ক্লাসের নাম। Model class-এ `main` থাকে না; Main class-এ থাকে।
>
> **পরীক্ষার টিপস:** "ক্লাস কী? উদাহরণ দাও" ধরনের প্রশ্নে আগে এক লাইনের সংজ্ঞাটি লেখো, তারপর দুটি attribute আর একটি method সহ ছোট্ট একটি ক্লাস লেখো, কোনটা attribute আর কোনটা method তা চিহ্নিত করো, আর শেষে এক লাইন যোগ করো: "`Student` হলো ক্লাস; `new Student()` এর একটি অবজেক্ট তৈরি করে।"

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Tell me when you're done, and I'll review your code. Use **`Solutions.md`** only to check your work after a real attempt.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব। **`Solutions.md`** খুলবে শুধু নিজে ভালোভাবে চেষ্টা করার পর, নিজের উত্তর মিলিয়ে দেখার জন্য।
