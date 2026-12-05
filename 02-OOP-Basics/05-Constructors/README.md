# 05 · Constructors

**Roadmap:** 02-OOP-Basics → … → 03-Attributes → 04-Methods → **05-Constructors** → (03-Four-Pillars) 01-Encapsulation

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Student.java` | The model class for the main example: three chained constructors |
| `Main.java` | The main class: creates students with each constructor |
| `Practice.java` | Five more examples: default constructor, no-arg constructor, bank account, online order, the missing `this.` bug |
| `Player.java`, `AppSettings.java`, `BankAccount.java`, `Order.java`, `Post.java`, `BuggyPost.java` | The model classes that `Practice.java` uses |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open them only after you've tried each exercise |

---

## 1. Why do we need constructors?

Look back at `Main.java` in 04-Methods. Every account needed four lines after `new`:

```java
BankAccount rahimAccount = new BankAccount();
rahimAccount.ownerName = "Rahim Uddin";
rahimAccount.accountNumber = 1001;
rahimAccount.balance = 5000.0;
```

There are two problems with this:

1. It's **long and repetitive**: 100 accounts means 400 lines.
2. The object is **incomplete** until the last line runs. If you forget a line, it stays incomplete forever: an account whose owner is `null`, a game player with 0 health. Java doesn't warn you.

A real bank never opens an account without the owner's name. An object should be **valid from the moment it is created**. A **constructor** makes sure of that: the required information must be given at the moment you write `new`, otherwise the code doesn't even compile.

> **বাংলায়:** 04-Methods-এর `Main.java` আবার দেখো: প্রতিটি অ্যাকাউন্টের জন্য `new`-এর পরে আরও চার লাইন লেগেছে। এতে দুটি সমস্যা। এক, কোড **লম্বা আর একঘেয়ে**: ১০০টা অ্যাকাউন্ট মানে ৪০০ লাইন। দুই, শেষ লাইন চলার আগ পর্যন্ত অবজেক্টটা **অসম্পূর্ণ** থাকে; একটা লাইন ভুলে গেলে সেটা চিরকাল অসম্পূর্ণই থাকবে, যেমন মালিকের নাম `null` এমন অ্যাকাউন্ট, বা 0 health-এর গেম প্লেয়ার। জাভা কোনো সতর্কও করবে না।
>
> বাস্তবে কোনো ব্যাংক গ্রাহকের নাম ছাড়া অ্যাকাউন্ট খোলে না। একটি অবজেক্টের **তৈরি হওয়ার মুহূর্ত থেকেই সঠিক (valid)** থাকা উচিত। **Constructor** ঠিক এটাই নিশ্চিত করে: `new` লেখার সময়েই দরকারি সব তথ্য দিতে হয়, না দিলে কোড কম্পাইলই হয় না।

---

## 2. A real-world example: signing up for a social media account

When you sign up on Facebook or Instagram, you fill in **one form** and press **one button**. The app refuses to create your account until the required boxes are filled. Some things are set automatically, without you typing them: you start with 0 friends, 0 posts, and the status "Active".

| Sign-up page | In Java |
|---|---|
| The sign-up form | The **constructor** |
| Required boxes: name, email, password | The constructor's **parameters** |
| Set automatically: 0 friends, 0 posts, "Active" | Fields the constructor sets **without** a parameter |
| The "Create account" button | `new` |
| "Please fill in all required fields" | A **compile error** if the arguments are missing |

Your university admission works the same way: you don't get a student ID card until your name, ID and department are all on record.

> **বাংলায়:** Facebook বা Instagram-এ সাইন আপ করার সময় তুমি **একটি ফর্ম** পূরণ করে **একটি বাটন** চাপো। দরকারি ঘরগুলো (নাম, ইমেইল, পাসওয়ার্ড) পূরণ না করলে অ্যাপ অ্যাকাউন্টই তৈরি করে না। আবার কিছু জিনিস নিজে থেকেই ঠিক হয়ে যায়: শুরুতে 0 জন ফ্রেন্ড, 0টি পোস্ট, আর স্ট্যাটাস "Active"। জাভাতে সাইন-আপ ফর্মটাই হলো **constructor**, দরকারি ঘরগুলো হলো তার **parameter**, নিজে থেকে বসানো মানগুলো হলো এমন ফিল্ড যা constructor কোনো parameter ছাড়াই সেট করে, আর "Create account" বাটন হলো `new`। দরকারি তথ্য না দিলে অ্যাপ যেমন আটকে দেয়, জাভাও তেমনি **compile error** দেয়। তোমার বিশ্ববিদ্যালয়ে ভর্তিও একইভাবে হয়: নাম, আইডি আর ডিপার্টমেন্ট রেকর্ডে না উঠলে স্টুডেন্ট আইডি কার্ড পাওয়া যায় না।

---

## 3. What is a constructor?

A **constructor** is a special block of code in a class that runs **automatically** when an object is created with `new`. Its job is to give the new object's fields their **starting values**.

```java
public class Student {
    String name;
    String studentId;

    Student(String name, String studentId) {     // <- the constructor
        this.name = name;
        this.studentId = studentId;
    }
}
```

```java
Student rahim = new Student("Rahim Uddin", "261010160");   // the constructor runs here
```

**The rules:**

1. Its name is **exactly the class name**, with the same capital letter.
2. It has **no return type, not even `void`**.
3. It runs **automatically, once per object**, at the moment of `new`. You never call it with a dot.
4. It can take parameters, and a class can have several constructors (**overloading**).
5. If you write **no** constructor at all, the compiler adds a **default constructor** for you.

> **বাংলায়:** **Constructor** হলো ক্লাসের ভেতরে একটি বিশেষ কোড-ব্লক, যা `new` দিয়ে অবজেক্ট তৈরি করার সময় **নিজে থেকেই** চলে। এর কাজ নতুন অবজেক্টের ফিল্ডগুলোতে **শুরুর মান** বসানো। নিয়মগুলো: (১) এর নাম হুবহু ক্লাসের নামের মতো, বড় হাতের অক্ষরসহ; (২) এর কোনো return type নেই, এমনকি `void`-ও না; (৩) প্রতিটি অবজেক্টের জন্য একবারই, `new`-এর মুহূর্তে নিজে থেকে চলে; ডট দিয়ে কখনো কল করা হয় না; (৪) এটা parameter নিতে পারে, আর একটি ক্লাসে একাধিক constructor থাকতে পারে (**overloading**); (৫) তুমি কোনো constructor না লিখলে কম্পাইলার নিজেই একটি **default constructor** যোগ করে দেয়।

---

## 4. How constructors work

### 4.1 What happens when you write `new`

```java
Student rahim = new Student("Rahim Uddin", "261010160");
```

1. Java makes room in memory for a new `Student` object. Every field starts at its **default value**: `null` for `String`, `0` for `int`, `0.0` for `double`, `false` for `boolean`.
2. The constructor whose parameters match the arguments runs, and replaces those defaults with real values.
3. The finished object is stored in the variable `rahim`.

> **বাংলায়:** `new` লিখলে তিনটি ধাপে কাজ হয়: (১) জাভা মেমরিতে নতুন অবজেক্টের জায়গা বানায়, আর প্রতিটি ফিল্ড শুরুতে **ডিফল্ট মান** পায়: `String`-এ `null`, `int`-এ `0`, `double`-এ `0.0`, `boolean`-এ `false`। (২) যে constructor-এর parameter তোমার দেওয়া argument-এর সাথে মেলে, সেটা চলে এবং ডিফল্ট মানগুলোর জায়গায় আসল মান বসায়। (৩) তৈরি হওয়া অবজেক্টটা `rahim` ভেরিয়েবলে রাখা হয়।

### 4.2 The default constructor: the one the compiler writes

If a class contains **no constructor at all**, the compiler quietly adds an empty one:

```java
public class Player {
    String username;
    int health;
    // You wrote no constructor, so Java adds this invisible one:
    //     Player() { }
}

Player guest = new Player();   // works, but username is null and health is 0
```

That's why `new BankAccount()` worked in 04-Methods even though `BankAccount` had no constructor. The default constructor **sets nothing**, so every field keeps its default value.

> **বাংলায়:** কোনো ক্লাসে **একটিও** constructor না থাকলে কম্পাইলার চুপচাপ একটি খালি constructor যোগ করে দেয়, যেমন `Player() { }`। এ কারণেই 04-Methods-এ `BankAccount`-এ কোনো constructor না থাকলেও `new BankAccount()` কাজ করেছিল। Default constructor **কিছুই সেট করে না**, তাই প্রতিটি ফিল্ড তার ডিফল্ট মানেই থেকে যায় (`null`, `0`, `false`)।

### 4.3 A no-arg constructor: one you write yourself

A **no-arg constructor** has no parameters, but unlike the default constructor, **you** write it, and it can set sensible starting values:

```java
AppSettings() {
    volume = 50;
    theme = "Light";
    language = "English";
}

AppSettings settings = new AppSettings();   // a fresh install starts with good settings
```

> **বাংলায়:** **No-arg constructor**-এর কোনো parameter থাকে না, কিন্তু default constructor-এর সাথে পার্থক্য হলো: এটা **তুমি নিজে** লেখো, আর এতে অর্থবহ শুরুর মান বসাতে পারো। যেমন কোনো অ্যাপ নতুন ইনস্টল করলে volume 50, theme "Light" দিয়ে শুরু হয়; `null` বা `0` দিয়ে নয়।

### 4.4 A parameterized constructor

A **parameterized constructor** receives the starting values from whoever creates the object:

```java
BankAccount(String ownerName, int accountNumber, double openingDeposit) {
    this.ownerName = ownerName;
    this.accountNumber = accountNumber;
    if (openingDeposit < 0) {          // a constructor can validate, too
        this.balance = 0;
    } else {
        this.balance = openingDeposit;
    }
    this.isActive = this.balance >= 500;   // a field that is NOT a parameter
}

BankAccount rahim = new BankAccount("Rahim Uddin", 1001, 5000.0);   // one line!
```

The arguments must match the parameters in **number, type and order**, exactly like a method call. A constructor can contain any normal code: validation with `if`, and fields that are worked out instead of passed in.

> **বাংলায়:** **Parameterized constructor** অবজেক্ট যে তৈরি করছে, তার কাছ থেকে শুরুর মানগুলো নেয়। মেথড কলের মতোই argument-এর সংখ্যা, টাইপ আর ক্রম parameter-এর সাথে মিলতে হবে। Constructor-এর ভেতরে সাধারণ যেকোনো কোড লেখা যায়: `if` দিয়ে validation (যেমন মাইনাস opening deposit হলে 0 বসানো), আর এমন ফিল্ড, যার মান বাইরে থেকে আসে না, ভেতরে হিসাব করে বসানো হয় (যেমন `isActive`)।

### 4.5 The `this` keyword

The best parameter name for the owner's name is `ownerName`, but the field is called `ownerName` too. Inside the constructor, a plain `ownerName` means the **parameter**, because the closest declaration wins. (This is called *shadowing*: the parameter hides the field.)

`this` means **"the object being created right now"** (inside a method: the object the method was called on). So:

```java
this.ownerName = ownerName;
//   ^ field          ^ parameter
```

Read it as: *"this object's `ownerName` gets the value of the parameter `ownerName`."*

What if you forget `this.`?

```java
ownerName = ownerName;   // parameter = parameter. The field is never touched and stays null!
```

It compiles **without any error**, which is what makes it dangerous. `Practice.java` (Example 5) shows this bug in action.

When there is no name clash (for example, the parameter is called `n`, or the constructor has no parameters), `this.` is optional. But matching names + `this.` is the professional convention, and it's what your teacher will expect.

> **বাংলায়:** Parameter-এর জন্য সবচেয়ে ভালো নাম `ownerName`, কিন্তু ফিল্ডের নামও `ownerName`। Constructor-এর ভেতরে শুধু `ownerName` লিখলে তা **parameter**-কে বোঝায়, কারণ সবচেয়ে কাছের declaration-টাই জেতে (একে বলে *shadowing*: parameter ফিল্ডটাকে আড়াল করে)। `this` মানে **"এই মুহূর্তে যে অবজেক্টটা তৈরি হচ্ছে"** (মেথডের ভেতরে: যে অবজেক্টের ওপর মেথড কল হয়েছে)। তাই `this.ownerName = ownerName;` পড়বে এভাবে: "এই অবজেক্টের `ownerName` ফিল্ড পাবে parameter `ownerName`-এর মান।"
>
> `this.` ভুলে গেলে `ownerName = ownerName;` মানে parameter-এর মান আবার parameter-এই রাখা; ফিল্ডে হাতই পড়ে না, তাই সেটা `null` থেকে যায়। সবচেয়ে বিপজ্জনক ব্যাপার হলো, এতে **কোনো error আসে না**। `Practice.java`-এর Example 5-এ এই বাগটা নিজের চোখে দেখতে পারবে। নামের সংঘর্ষ না থাকলে (যেমন parameter-এর নাম `n`, বা constructor-এ কোনো parameter নেই) `this.` না লিখলেও চলে; তবে একই নাম + `this.` হলো পেশাদার নিয়ম, আর তোমার শিক্ষকও এটাই আশা করবেন।

### 4.6 Constructor overloading

A class can have **several constructors**, as long as their parameter lists are different. Java picks one by looking at the arguments, exactly like method overloading:

```java
Student(String name, String studentId, String department, double cgpa) { ... }
Student(String name, String studentId) { ... }
Student() { ... }

new Student("Sabbir Hossain Robin", "261010159", "EEE", 3.85);   // 4 arguments -> 1st constructor
new Student("Rahim Uddin", "261010160");                         // 2 arguments -> 2nd constructor
new Student();                                                   // no arguments -> 3rd constructor
```

This gives the people who use your class **several convenient ways** to create an object.

> **বাংলায়:** একটি ক্লাসে **একাধিক constructor** থাকতে পারে, যদি তাদের parameter list আলাদা হয়। Method overloading-এর মতোই, তুমি কী argument দিচ্ছ তা দেখে জাভা ঠিক করে কোন constructor চলবে। এতে তোমার ক্লাস যারা ব্যবহার করবে, তারা অবজেক্ট তৈরির **কয়েকটি সুবিধাজনক উপায়** পায়।

### 4.7 Constructor chaining with `this(...)`

If all three constructors assign all four fields, the same assignments are written three times. **Constructor chaining** fixes that: one constructor calls another constructor of the same class with `this(...)`.

```java
Student(String name, String studentId) {
    this(name, studentId, "CSE", 0.0);   // call the 4-parameter constructor
}

Student() {
    this("Unknown", "000000000");        // call the 2-parameter constructor
}
```

Now only the 4-parameter constructor really sets the fields. The others just fill in the missing values and pass everything along.

- `this(...)` can be used **only inside a constructor**.
- Write it as the **first statement** of the constructor. (This was a strict rule up to Java 24. Java 25 allows a few simple statements before it, but most textbooks and exams still teach "first statement", so keep it first.)
- The called constructor runs **and finishes first**; then the rest of the calling constructor runs.
- The chain must end somewhere: two constructors that call each other are an error.

> **বাংলায়:** তিনটি constructor-ই যদি চারটি ফিল্ডে মান বসায়, তাহলে একই কোড তিনবার লেখা হয়। **Constructor chaining** এর সমাধান: একটি constructor `this(...)` দিয়ে একই ক্লাসের আরেকটি constructor-কে কল করে। তখন শুধু ৪-parameter-এর constructor-টাই আসলে ফিল্ড সেট করে; বাকিরা শুধু অনুপস্থিত মানগুলো বসিয়ে সব তথ্য সেখানে পাঠিয়ে দেয়।
>
> নিয়ম: `this(...)` শুধু **constructor-এর ভেতরেই** লেখা যায়; এটাকে constructor-এর **প্রথম লাইনে** লেখো (Java 24 পর্যন্ত এটা কড়া নিয়ম ছিল; Java 25-এ এর আগে কিছু সাধারণ statement লেখা যায়, কিন্তু বেশিরভাগ বই আর পরীক্ষায় এখনো "প্রথম লাইন" শেখানো হয়, তাই প্রথমেই রাখো)। যাকে কল করা হলো, সেই constructor **আগে পুরোটা শেষ হয়**, তারপর কলকারী constructor-এর বাকি অংশ চলে। আর chain-এর কোথাও শেষ থাকতে হবে: দুটি constructor একে অপরকে কল করলে error হয়।

### 4.8 Once you write a constructor, the default one disappears

The compiler adds the default constructor **only** when a class has no constructor at all. As soon as you write any constructor, it stops:

```java
public class Student {
    String name;
    Student(String name) {
        this.name = name;
    }
}

Student s = new Student();   // compile error: there is no Student() any more
```

If you still want `new Student()` to work, write a no-arg constructor yourself (like `Student()` in `Student.java`).

> **বাংলায়:** কম্পাইলার default constructor যোগ করে **শুধু তখনই**, যখন ক্লাসে একটিও constructor নেই। তুমি যেকোনো একটি constructor লিখলেই সেটা আর যোগ হয় না। তাই parameterized constructor লেখার পর `new Student()` লিখলে compile error হবে। তবুও যদি `new Student()` চালাতে চাও, তাহলে নিজেই একটি no-arg constructor লেখো (যেমন `Student.java`-এর `Student()`)।

---

## 5. The code: `Student.java` and `Main.java`, line by line

Open `Student.java` (the model class) and `Main.java` (the main class) next to this file. Here is what each important line does.

---

```java
Student(String name, String studentId, String department, double cgpa) {
```

The **4-parameter constructor**. Same name as the class, and **no return type** before it. That's how Java knows it's a constructor and not a method.

> **বাংলায়:** এটা **৪-parameter-এর constructor**। নাম ক্লাসের নামের মতো, আর সামনে **কোনো return type নেই**। এ দুটো দেখেই জাভা বোঝে এটা constructor, মেথড নয়।

---

```java
this.name = name;
this.studentId = studentId;
this.department = department;
this.cgpa = cgpa;
```

Each line copies a parameter into the field with the same name. Left side with `this.` = the field; right side = the parameter.

> **বাংলায়:** প্রতিটি লাইন একটি parameter-এর মান একই নামের ফিল্ডে কপি করে। বাম পাশে `this.` সহ = ফিল্ড; ডান পাশে = parameter।

---

```java
System.out.println("  [4-parameter constructor] all fields set for " + name);
```

Only here **for learning**, so you can see when each constructor runs. Real model classes usually don't print anything from their constructors.

> **বাংলায়:** এই লাইনটা শুধু **শেখার জন্য**, যাতে তুমি দেখতে পাও কোন constructor কখন চলছে। বাস্তবের model ক্লাসে constructor থেকে সাধারণত কিছু প্রিন্ট করা হয় না।

---

```java
Student(String name, String studentId) {
    this(name, studentId, "CSE", 0.0);
```

**Constructor chaining.** This constructor doesn't assign anything itself. It passes its two values, plus the starting values `"CSE"` and `0.0`, to the 4-parameter constructor. `this(...)` is the first statement.

> **বাংলায়:** এটা **constructor chaining**। এই constructor নিজে কোনো ফিল্ডে মান বসায় না; নিজের দুটি মান আর সাথে শুরুর মান `"CSE"` ও `0.0` দিয়ে ৪-parameter-এর constructor-কে কল করে। `this(...)` আছে প্রথম লাইনে।

---

```java
Student() {
    this("Unknown", "000000000");
```

The **no-arg constructor** chains to the 2-parameter one, which chains to the 4-parameter one. A chain of three.

> **বাংলায়:** **No-arg constructor** কল করে ২-parameter-এরটিকে, আর সেটি কল করে ৪-parameter-এরটিকে। তিন ধাপের একটি chain।

---

```java
void updateCgpa(double newCgpa) {
    if (newCgpa >= 0.0 && newCgpa <= 4.0) {
        cgpa = newCgpa;
```

A normal method (it has a return type, `void`). The parameter is called `newCgpa`, so there's no name clash, and `cgpa` alone already means the field. Constructors set the **starting** values; methods change them **later**.

> **বাংলায়:** এটা একটি সাধারণ মেথড (এর return type আছে: `void`)। Parameter-এর নাম `newCgpa`, তাই নামের সংঘর্ষ নেই, আর শুধু `cgpa` লিখলেই ফিল্ড বোঝায়। Constructor **শুরুর** মান বসায়, আর মেথড **পরে** সেই মান বদলায়।

---

Now `Main.java`, the main class:

```java
Student robin = new Student("Sabbir Hossain Robin", "261010159", "EEE", 3.85);
```

**One line** creates a complete student. Four arguments of types `String, String, String, double` match the 4-parameter constructor.

> **বাংলায়:** **এক লাইনেই** একজন সম্পূর্ণ student তৈরি। চারটি argument, টাইপ `String, String, String, double`, যা ৪-parameter-এর constructor-এর সাথে মেলে।

---

```java
Student rahim = new Student("Rahim Uddin", "261010160");
```

Two `String` arguments → the 2-parameter constructor. Rahim gets the department `"CSE"` and CGPA `0.0` from the chain.

> **বাংলায়:** দুটি `String` argument, তাই চলে ২-parameter-এর constructor। Chain-এর মাধ্যমে Rahim পায় ডিপার্টমেন্ট `"CSE"` আর CGPA `0.0`।

---

```java
Student placeholder = new Student();
```

No arguments → the no-arg constructor. This line works **only because** `Student.java` contains a `Student()` constructor. Delete it, and this line stops compiling.

> **বাংলায়:** কোনো argument নেই, তাই চলে no-arg constructor। এই লাইনটা কাজ করছে **শুধু এই কারণে** যে `Student.java`-তে একটি `Student()` constructor আছে। সেটা মুছে দিলে এই লাইন আর কম্পাইল হবে না।

---

```java
rahim.updateCgpa(3.40);
rahim.updateCgpa(4.50);
```

After creation, you change an object with **methods**. You can't "run the constructor again" on an existing object: a constructor runs only once, at `new`.

> **বাংলায়:** অবজেক্ট তৈরির পরে তাকে বদলাতে হয় **মেথড** দিয়ে। একটি বিদ্যমান অবজেক্টের ওপর constructor "আবার চালানো" যায় না; constructor চলে শুধু একবার, `new`-এর সময়।

---

## 6. Expected output

```
=== STEP 1: new Student(name, id, department, cgpa) ===
  [4-parameter constructor] all fields set for Sabbir Hossain Robin

=== STEP 2: new Student(name, id) ===
  [4-parameter constructor] all fields set for Rahim Uddin
  [2-parameter constructor] department and CGPA got starting values

=== STEP 3: new Student() ===
  [4-parameter constructor] all fields set for Unknown
  [2-parameter constructor] department and CGPA got starting values
  [no-arg constructor] placeholder record created

=== STEP 4: The three students ===
Name       : Sabbir Hossain Robin
ID         : 261010159
Department : EEE
CGPA       : 3.85

Name       : Rahim Uddin
ID         : 261010160
Department : CSE
CGPA       : 0.0

Name       : Unknown
ID         : 000000000
Department : CSE
CGPA       : 0.0

=== STEP 5: Updating Rahim after his first semester ===
Rahim Uddin's CGPA is now 3.4
Refused: 4.5 is not a valid CGPA (0.0 to 4.0).
Name       : Rahim Uddin
ID         : 261010160
Department : CSE
CGPA       : 3.4
```

**Why does STEP 3 print the 4-parameter message first, even though we called the no-arg constructor?** The no-arg constructor's first statement is `this(...)`, which jumps to the 2-parameter constructor, whose first statement jumps to the 4-parameter one. The 4-parameter constructor finishes first and prints; then control comes back to the 2-parameter constructor, which prints; and finally back to the no-arg constructor. The messages appear in the **reverse** order of the calls.

**Why `3.4` and not `3.40`?** Java drops trailing zeros when it prints a `double`, so `3.40` prints as `3.4` and `4.50` as `4.5`.

> **বাংলায়:** **STEP 3-এ আমরা no-arg constructor কল করলেও আগে ৪-parameter-এর মেসেজ কেন আসে?** কারণ no-arg constructor-এর প্রথম লাইন `this(...)`, যা চলে যায় ২-parameter-এর constructor-এ, আর তার প্রথম লাইন চলে যায় ৪-parameter-এরটিতে। ৪-parameter-এরটি আগে শেষ হয়ে প্রিন্ট করে; তারপর নিয়ন্ত্রণ ফিরে আসে ২-parameter-এরটিতে, সেটা প্রিন্ট করে; সবশেষে no-arg constructor। তাই মেসেজগুলো আসে কলের **উল্টো** ক্রমে।
>
> **`3.40` না দেখিয়ে `3.4` কেন?** `double` প্রিন্ট করার সময় জাভা শেষের বাড়তি শূন্য বাদ দেয়, তাই `3.40` দেখায় `3.4`, আর `4.50` দেখায় `4.5`।

---

## 7. Common mistakes and how to fix them

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | Adding `void`: `void Student(String name, String id) { … }`, then `new Student("Rahim", "261010160")` | `constructor Student in class Student cannot be applied to given types;` (then `required: no arguments`, `found: String,String`) | Remove `void`. With a return type it's an ordinary **method**, so the class has no real constructor and Java only sees the empty default one |
| 2 | Writing a parameterized constructor, then calling `new Student()` | `constructor Student in class Student cannot be applied to given types;` (then `required: String,String`, `found: no arguments`). With several constructors: `no suitable constructor found for Student(no arguments)` | Pass the arguments, or write a no-arg constructor yourself |
| 3 | Forgetting `this.`: `name = name;` | **No error at all!** The program runs, but the field stays `null` (or `0`, `0.0`) | `this.name = name;` |
| 4 | Wrong capital letter: `student(String name)` inside `class Student` | `invalid method declaration; return type required` | The name must match the class name **exactly**: `Student` |
| 5 | Returning a value: `return name;` inside a constructor | `incompatible types: unexpected return value` | Delete it. A constructor never returns a value |
| 6 | Arguments in the wrong order: `new Student(3.85, "Robin")` for `Student(String name, double cgpa)` | `incompatible types: double cannot be converted to String` | Follow the parameter order: `new Student("Robin", 3.85)` |
| 7 | Two constructors with the same parameter types: `Student(String name)` and `Student(String id)` | `constructor Student(String) is already defined in class Student` | Overloads need different parameter **types** or **number**; the names don't count |
| 8 | Two constructors calling each other with `this(...)` | `recursive constructor invocation` | The chain must end in a constructor that doesn't call `this(...)` |
| 9 | Using `this(...)` inside a normal method | `explicit constructor invocation may only appear within a constructor body` | `this(...)` works only inside a constructor. In a method, set the fields directly |
| 10 | Forgetting `new`: `Student s = Student("Rahim", "261010160");` | `cannot find symbol … method Student(String,String)` | `new Student(...)`. Without `new`, Java looks for a **method** called `Student` |

**Tip:** mistake 1 gives a confusing message. If the compiler says *"required: no arguments"* although you clearly wrote a constructor with parameters, check whether you put `void` (or another type) in front of it.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: constructor-এর সামনে `void` লিখে ফেলা (তখন এটা সাধারণ মেথড হয়ে যায়, আর ক্লাসে আসল constructor বলতে থাকে শুধু খালি default-টা); parameterized constructor লেখার পর `new Student()` কল করা (default constructor তখন আর নেই); `this.` ভুলে যাওয়া (কোনো error আসে না, কিন্তু ফিল্ড `null` থেকে যায়, তাই এটাই সবচেয়ে বিপজ্জনক); নামের বড়-ছোট হাতের অক্ষরে গরমিল; constructor থেকে মান return করা; argument ভুল ক্রমে দেওয়া; একই টাইপের parameter দিয়ে দুটি constructor লেখা; দুটি constructor-এর একে অপরকে কল করা; সাধারণ মেথডে `this(...)` লেখা; আর `new` লিখতে ভুলে যাওয়া।
>
> টিপ: প্রথম ভুলটার মেসেজ বিভ্রান্তিকর। তুমি parameter-সহ constructor লিখেছ, তবুও কম্পাইলার যদি বলে *"required: no arguments"*, তাহলে দেখো constructor-এর সামনে ভুল করে `void` (বা অন্য কোনো টাইপ) লিখে ফেলেছ কি না।

---

## 8. Comparing similar ideas

### Constructor vs method

This is a classic exam question.

| | Constructor | Method |
|---|---|---|
| Name | Exactly the class name | Any name (a verb in camelCase) |
| Return type | None, not even `void` | Always one (`void`, `int`, `double`, `boolean`, …) |
| When it runs | Automatically, at `new` | Only when you call it |
| How many times | Once per object | As many times as you like |
| How you call it | `new Student(...)` (or `this(...)` from another constructor) | `object.methodName(...)` |
| Purpose | Give a **new** object its starting values | Do a job / change an **existing** object |
| Added by the compiler? | Yes, the default one, if you write none | Never |

> **বাংলায়:** এটা পরীক্ষার একটি ক্লাসিক প্রশ্ন। **Constructor**-এর নাম হুবহু ক্লাসের নাম, কোনো return type নেই, `new`-এর সময় নিজে থেকে একবারই চলে, আর এর কাজ **নতুন** অবজেক্টকে শুরুর মান দেওয়া; তুমি না লিখলে কম্পাইলার একটি default constructor যোগ করে। **মেথড**-এর যেকোনো নাম হতে পারে, সবসময় একটি return type থাকে (`void` হলেও), তুমি কল করলেই চলে এবং যতবার খুশি কল করা যায়, আর এর কাজ **বিদ্যমান** অবজেক্টের ওপর কোনো কাজ করা বা তাকে বদলানো।

### Default vs no-arg vs parameterized constructor

| | Default constructor | No-arg constructor | Parameterized constructor |
|---|---|---|---|
| Who writes it? | The compiler | You | You |
| Parameters | None | None | One or more |
| Fields get | Default values (`null`, `0`, `false`) | Values you chose | Values from the caller |
| Exists when… | The class has **no** constructor at all | You write it | You write it |
| Example | `new Player()` | `new AppSettings()` | `new BankAccount("Rahim Uddin", 1001, 5000.0)` |

> **বাংলায়:** **Default constructor** লেখে কম্পাইলার, শুধু তখনই যখন ক্লাসে একটিও constructor নেই, আর এটা ফিল্ডগুলোকে ডিফল্ট মানে (`null`, `0`, `false`) রেখে দেয়। **No-arg constructor**-এও parameter নেই, কিন্তু এটা তুমি নিজে লেখো এবং নিজের পছন্দমতো শুরুর মান বসাও। **Parameterized constructor** তুমি লেখো, আর মানগুলো আসে অবজেক্ট যে তৈরি করছে তার কাছ থেকে। মনে রেখো: "default" আর "no-arg" এক জিনিস নয়।

### `this.field` vs `this(...)`

| | `this.name` | `this(...)` |
|---|---|---|
| What it means | "This object's field `name`" | "Call another constructor of this class" |
| Where you can use it | In constructors and methods | Only in a constructor, as the first statement |
| Typical use | `this.name = name;` | `this(name, studentId, "CSE", 0.0);` |

> **বাংলায়:** `this.name` মানে "এই অবজেক্টের `name` ফিল্ড"; constructor আর মেথড দুই জায়গাতেই ব্যবহার করা যায়। `this(...)` মানে "এই ক্লাসের আরেকটি constructor কল করো"; এটা শুধু constructor-এর ভেতরে, প্রথম লাইনে লেখা যায়। দুটোতেই `this` আছে, কিন্তু কাজ সম্পূর্ণ আলাদা।

### Dot operator setup (04-Methods) vs constructor

| | Setting fields after `new` | Constructor |
|---|---|---|
| Code | `new` + one line per field | One line |
| Can you forget a field? | Yes, silently | No: missing arguments are a compile error |
| Validation at creation? | No | Yes, in the constructor |
| Object valid from the start? | Not until the last line | Yes |

> **বাংলায়:** 04-Methods-এর পদ্ধতিতে `new`-এর পরে প্রতিটি ফিল্ডের জন্য আলাদা লাইন লাগে; কোনোটা ভুলে গেলে কেউ ধরবে না, আর শেষ লাইন পর্যন্ত অবজেক্ট অসম্পূর্ণ থাকে। Constructor দিয়ে এক লাইনেই কাজ হয়; argument বাদ গেলে compile error হয়, তৈরির সময়েই validation করা যায়, আর অবজেক্ট শুরু থেকেই সঠিক থাকে।

### Constructor overloading vs method overloading

| | Constructor overloading | Method overloading |
|---|---|---|
| Same name | The class name | Any method name |
| Must differ in | Parameter list | Parameter list |
| Return type counts? | Constructors have none | No, it doesn't count |
| Reusing code | `this(...)` | Call the other method by name |

> **বাংলায়:** দুই ধরনের overloading-এর নিয়ম একই: নাম এক, কিন্তু parameter list আলাদা হতে হবে। পার্থক্য হলো, constructor-এর নাম সবসময় ক্লাসের নাম, আর কোড আবার ব্যবহার করতে constructor ব্যবহার করে `this(...)`, যেখানে মেথড অন্য মেথডকে শুধু নাম ধরে কল করে।

---

## 9. How to run

```bash
cd "/home/saimon/Java Programming/OOP by Java/02-OOP-Basics/05-Constructors"

java Main.java         # runs the main example (Student.java is compiled automatically)
java Practice.java     # runs the five practice examples

# The classic two steps also work:
javac Main.java Student.java   # creates Main.class and Student.class
java Main
```

As in 04-Methods, Java 22+ compiles the model class files in the same folder automatically. The two-step way leaves `.class` files in the folder; you can delete them at any time.

**In VS Code:** open `Main.java` and click the small **Run** link above `public static void main`.

> **বাংলায়:** 04-Methods-এর মতোই, Java 22 থেকে `java Main.java` একই ফোল্ডারের model ক্লাসের ফাইলগুলো নিজেই কম্পাইল করে নেয়। দুই ধাপের পদ্ধতিতে ফোল্ডারে `.class` ফাইল তৈরি হয়; চাইলে যেকোনো সময় মুছে ফেলতে পারো। VS Code-এ `main` মেথডের ওপরে **Run** লেখায় ক্লিক করলেও চলবে।

---

## 10. Looking ahead

- **Encapsulation (03-Four-Pillars/01-Encapsulation)**, the next topic. Fields become `private`, so nobody outside the class can set them directly. Then the constructor (plus setter methods) becomes the **only** way to put values in, and its validation can never be skipped.
- **Inheritance (03-Four-Pillars/02-Inheritance).** A child class calls its parent's constructor with `super(...)`, which works just like `this(...)`, but goes to the parent class.
- **`static` (04-Intermediate).** You'll learn how a constructor can give every new object an automatic ID (`ORD-101`, `ORD-102`, …) using a counter shared by the whole class.
- **Collections (05-Advanced).** Exercise 5 uses an `ArrayList` field that the constructor creates. You'll study lists properly there.

> **বাংলায়:** **Encapsulation** (পরের টপিক): ফিল্ডগুলো `private` হয়ে যাবে, ফলে ক্লাসের বাইরে থেকে কেউ সরাসরি মান বসাতে পারবে না; তখন constructor (আর setter মেথড) হবে মান বসানোর **একমাত্র** পথ, আর তার validation কেউ এড়াতে পারবে না। **Inheritance:** child ক্লাস `super(...)` দিয়ে parent ক্লাসের constructor কল করে, যা ঠিক `this(...)`-এর মতো, শুধু parent-এ যায়। **`static`** (04-Intermediate): ক্লাসের সব অবজেক্টের মধ্যে ভাগ করা একটি কাউন্টার দিয়ে constructor কীভাবে প্রতিটি নতুন অবজেক্টকে স্বয়ংক্রিয় আইডি দিতে পারে, তা শিখবে। **Collections** (05-Advanced): Exercise 5-এ একটি `ArrayList` ফিল্ড আছে, যা constructor তৈরি করে; list নিয়ে বিস্তারিত সেখানে।

---

## 11. Quick revision notes

- A **constructor** is a special block of code that runs automatically when an object is created with `new`, and gives the object its starting values.
- Rules: **same name as the class**, **no return type** (not even `void`), runs **once per object**.
- If a class has **no** constructor, the compiler adds a **default constructor** (`ClassName() { }`), and the fields keep their default values (`null`, `0`, `0.0`, `false`).
- As soon as you write **any** constructor, the default one is **not** added: `new Student()` fails unless you write a no-arg constructor.
- **No-arg constructor** = written by you, no parameters, sensible starting values. It is **not** the same as the default constructor.
- **Parameterized constructor** = receives starting values as arguments: `new Student("Rahim Uddin", "261010160")`.
- `this.name` = the field; plain `name` = the parameter. Forgetting `this.` compiles but leaves the field `null`/`0`.
- **Constructor overloading** = several constructors with different parameter lists.
- **Constructor chaining** = one constructor calling another with `this(...)`, written as the first statement. The called constructor finishes first.
- Adding `void` turns a constructor into an ordinary method.
- A constructor can validate its input and set fields that aren't parameters (like `isActive` or `status = "Placed"`).

**Exam tip:** short definitions you can write:
- *Constructor:* "A constructor is a special member of a class that has the same name as the class, has no return type, and is called automatically when an object is created, to initialize the object."
- *Default constructor:* "A no-parameter constructor that the compiler provides automatically when a class has no constructor."
- *Constructor overloading:* "Having more than one constructor in a class with different parameter lists."
- *Constructor chaining:* "Calling one constructor from another constructor of the same class using `this()`."
- *`this` keyword:* "A reference to the current object, used to tell a field apart from a parameter with the same name."

Also be ready to write the **constructor vs method** table from section 8.

> **বাংলায়:** পরীক্ষার আগের রাতে এই পয়েন্টগুলো আবার পড়ে নাও। মূল কথা: constructor-এর নাম ক্লাসের নামের মতো, কোনো return type নেই, `new`-এর সময় নিজে থেকে একবার চলে; কোনো constructor না লিখলে কম্পাইলার default constructor দেয়, কিন্তু একটা লিখলেই সেটা আর দেয় না; `this.name` মানে ফিল্ড, শুধু `name` মানে parameter; overloading মানে আলাদা parameter list-সহ একাধিক constructor; chaining মানে `this(...)` দিয়ে আরেকটি constructor কল করা। **Exam tip:** ওপরের সংজ্ঞাগুলো নিজের ভাষায় লেখার অভ্যাস করো, সাথে একটা ছোট কোড উদাহরণ দাও, আর সেকশন ৮-এর "constructor vs method" টেবিলটা লিখতে পারার মতো করে প্রস্তুত থাকো।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Tell me when you're done, and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
