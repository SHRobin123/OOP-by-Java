# 02 · Inheritance

**Roadmap:** 01-Encapsulation → **02-Inheritance** → 03-Polymorphism → 04-Abstraction → 04-Intermediate / 01-Static-and-Final

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: bank accounts (`Account` → `SavingsAccount`, `CurrentAccount`) |
| `Account.java`, `SavingsAccount.java`, `CurrentAccount.java` | The classes used by `Main.java` |
| `Practice.java` | Five more examples: multilevel students, hierarchical products, social media users, the chain up to `Object`, one method for every kind of person |
| `Person.java`, `Student.java`, `GraduateStudent.java`, `Product.java`, `Electronics.java`, `Clothing.java`, `User.java`, `VerifiedUser.java` | The classes used by `Practice.java` |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need inheritance?

A bank offers a **savings account** and a **current account**. Without inheritance you would write two classes like this:

```java
public class SavingsAccount {
    private String accountNumber;
    private String holderName;
    private double balance;
    private double interestRate;      // only this line is special
    public void deposit(double amount)  { ... }
    public void withdraw(double amount) { ... }
    public void displayInfo()           { ... }
}

public class CurrentAccount {
    private String accountNumber;     // copied
    private String holderName;        // copied
    private double balance;           // copied
    private String businessName;      // only this line is special
    public void deposit(double amount)  { ... }   // copied
    public void withdraw(double amount) { ... }   // copied
    public void displayInfo()           { ... }   // copied
}
```

Most of the code is **copied**. If you find a bug in `deposit()`, you must fix it in every copy, and sooner or later one copy gets forgotten. Add a third account type and you copy everything again.

**Inheritance** lets you write the shared part **once**, in a parent class `Account`, and let each special account **reuse** it, adding or changing only what makes it different.

> **বাংলায়:** ব্যাংকে savings account আর current account দুটোই আছে। inheritance ছাড়া দুটো ক্লাসেই অ্যাকাউন্ট নম্বর, নাম, ব্যালেন্স, `deposit()`, `withdraw()`, `displayInfo()` হুবহু **কপি** করে লিখতে হতো; আলাদা শুধু এক-দুই লাইন। `deposit()`-এ একটা bug পেলে প্রতিটি কপিতে আলাদা করে ঠিক করতে হবে, আর কোনো না কোনো সময় একটা কপি বাদ পড়ে যাবেই। তৃতীয় ধরনের অ্যাকাউন্ট এলে আবার সব কপি। **Inheritance** দিয়ে সবার মধ্যে যা এক, সেটা একবারই লেখা যায় parent ক্লাস `Account`-এ; প্রতিটি বিশেষ অ্যাকাউন্ট সেটা **পুনরায় ব্যবহার** করে, আর শুধু নিজের আলাদা অংশটুকু যোগ করে বা বদলায়।

---

## 2. A real-world example: types of bank accounts

Ask a bank officer what a savings account is, and they'll say: *"It's an account, plus interest, and you must keep a minimum balance."* A current account? *"It's an account, for businesses, with a cheque book."* Both answers start with **"it's an account"**: that's inheritance.

| | Every account | Savings account adds… | Current account adds… |
|---|---|---|---|
| Data | account number, holder name, balance | interest rate, minimum balance | business name, cheque leaves |
| Actions | deposit, withdraw, show details | add interest; stricter withdraw | issue cheque book |

You inherit things in real life too: you get your family name and some features from your parents, but you also have your own skills that they don't.

> **বাংলায়:** ব্যাংকের কর্মকর্তাকে জিজ্ঞেস করো savings account কী: বলবেন, "এটা একটা অ্যাকাউন্ট, সাথে সুদ পাওয়া যায়, আর একটা ন্যূনতম ব্যালেন্স রাখতে হয়।" current account? "এটাও একটা অ্যাকাউন্ট, ব্যবসার জন্য, সাথে চেক বই।" দুটো উত্তরই শুরু হয় **"এটা একটা অ্যাকাউন্ট"** দিয়ে: এটাই inheritance। বাস্তব জীবনেও তুমি বাবা-মায়ের কাছ থেকে পারিবারিক নাম আর কিছু বৈশিষ্ট্য পাও, আবার তোমার নিজের এমন দক্ষতাও আছে যা তাঁদের নেই।

---

## 3. What is inheritance?

**Inheritance** is the mechanism where a new class **gets the fields and methods of an existing class**, and can then **add** new ones or **change** inherited ones. In Java you write it with the keyword **`extends`**.

```java
public class SavingsAccount extends Account {
    // SavingsAccount automatically has everything Account offers,
    // plus whatever we write here
}
```

| Parent class | Child class |
|---|---|
| also called **superclass** or **base class** | also called **subclass** or **derived class** |
| `Account` | `SavingsAccount` |
| More general | More specific |

Inheritance models an **"is-a"** relationship: *a SavingsAccount **is an** Account*. If that sentence sounds right, inheritance probably fits.

> **বাংলায়:** **Inheritance** হলো এমন ব্যবস্থা, যেখানে একটি নতুন ক্লাস একটি পুরোনো ক্লাসের field আর method **পেয়ে যায়**, তারপর নিজের নতুন জিনিস **যোগ** করতে পারে বা পাওয়া জিনিস **বদলাতে** পারে। জাভাতে এটা লেখা হয় **`extends`** keyword দিয়ে। যে ক্লাস থেকে পাওয়া হয় সেটা **parent** (superclass বা base class), আর যে পায় সেটা **child** (subclass বা derived class)। parent বেশি সাধারণ, child বেশি নির্দিষ্ট। inheritance একটি **"is-a"** সম্পর্ক বোঝায়: "SavingsAccount **একটি** Account"। বাক্যটা ঠিক শোনালে inheritance সম্ভবত মানানসই।

---

## 4. How inheritance works

### 4.1 `extends`: create a child class

```java
public class Account {
    public void deposit(double amount) { ... }
}

public class SavingsAccount extends Account {
    public void addInterest() { ... }
}
```

```java
SavingsAccount savings = new SavingsAccount(...);
savings.deposit(2000);     // inherited from Account: no need to write it again
savings.addInterest();     // SavingsAccount's own method
```

> **বাংলায়:** `class SavingsAccount extends Account` লেখার মানে: `Account`-এর সব public method `SavingsAccount` পেয়ে যায়। তাই `savings.deposit(2000)` কাজ করে, যদিও `SavingsAccount`-এ `deposit()` লেখা নেই। পাশাপাশি `addInterest()`-এর মতো নিজের method-ও থাকে।

### 4.2 The is-a test: when to use inheritance

| Sentence | True? | Use inheritance? |
|---|---|---|
| A SavingsAccount **is an** Account | Yes | ✓ `SavingsAccount extends Account` |
| A GraduateStudent **is a** Student | Yes | ✓ `GraduateStudent extends Student` |
| A Car **is an** Engine | No: a car **has an** engine | ✗ Give `Car` a field `private Engine engine;` |
| A Student **is a** Course | No: a student **takes** courses | ✗ |

Don't use inheritance just to "borrow" some code. If the is-a sentence sounds wrong, use a **field** instead (a **has-a** relationship).

> **বাংলায়:** inheritance ব্যবহারের আগে "is-a" বাক্যটা বলে দেখো। "SavingsAccount একটি Account": ঠিক, তাই inheritance চলবে। কিন্তু "Car একটি Engine": ভুল, গাড়ির একটা ইঞ্জিন **আছে** (has-a)। এ ক্ষেত্রে inheritance নয়, `Car`-এর ভেতরে `private Engine engine;` field রাখো। শুধু কিছু কোড ধার নেওয়ার জন্য inheritance ব্যবহার কোরো না।

### 4.3 What is inherited, and what isn't

| Member of the parent | Does the child get it? | Can the child use it **directly**? |
|---|---|---|
| `public` methods (e.g. `deposit()`) | Yes | Yes |
| `protected` fields and methods (e.g. `balance`) | Yes | Yes |
| `private` fields (e.g. `accountNumber`) | Yes: they **exist inside** the child object | **No**: use the parent's public getter, e.g. `getAccountNumber()` |
| `private` methods | No | No |
| **Constructors** | **No, never** | The child writes its own and calls the parent's with `super(...)` |

Every `SavingsAccount` object really does store an account number, but only `Account`'s own code can touch that field. Inheritance does **not** break encapsulation.

> **বাংলায়:** child কী পায় আর কী পায় না: parent-এর `public` আর `protected` জিনিস child পায় এবং সরাসরি ব্যবহার করতে পারে। parent-এর `private` field-ও child অবজেক্টের **ভেতরে থাকে** (প্রতিটি `SavingsAccount`-এর সত্যিই একটা অ্যাকাউন্ট নম্বর আছে), কিন্তু child সেটা **সরাসরি** ছুঁতে পারে না, parent-এর getter দিয়ে পড়তে হয়। `private` method child পায় না। আর **constructor কখনোই inherit হয় না**: child নিজের constructor লেখে এবং `super(...)` দিয়ে parent-এর constructor ডাকে। অর্থাৎ inheritance encapsulation ভাঙে না।

### 4.4 Constructors and `super(...)`

A child object contains a **parent part** and a **child part**. The parent part must be built first, so a child constructor calls the parent constructor with **`super(...)`**:

```java
public SavingsAccount(String accountNumber, String holderName,
                      double openingBalance, double interestRate) {
    super(accountNumber, holderName, openingBalance);   // 1. build the Account part
    this.interestRate = interestRate;                    // 2. then the SavingsAccount part
}
```

The rules:

- `super(...)` passes values **up** to the parent constructor. The arguments must match one of the parent's constructors.
- If you **don't** write `super(...)`, Java silently inserts `super();` (a call to the parent's **no-argument** constructor). If the parent has no such constructor, you get a compile error (see section 7, mistake 1).
- Write `super(...)` as the **first line** of the constructor. That's the classic rule your course and exams expect. (Java 25 relaxed it a little: a simple statement that doesn't use the object, like a `println`, may come before `super(...)`. But the object itself, its fields and methods, still can't be used before `super(...)` runs. Keep it first and you never have to think about it.)
- In a chain `Person → Student → GraduateStudent`, creating a `GraduateStudent` runs **three** constructors, **top to bottom**: Person, then Student, then GraduateStudent (Practice Example 1).

> **বাংলায়:** প্রতিটি child অবজেক্টের ভেতরে একটা **parent অংশ** আর একটা **child অংশ** থাকে। parent অংশ আগে তৈরি হতে হয়, তাই child-এর constructor **`super(...)`** দিয়ে parent-এর constructor ডাকে এবং দরকারি মানগুলো ওপরে পাঠায়। নিয়মগুলো: (১) `super(...)`-এর argument parent-এর কোনো একটা constructor-এর সাথে মিলতে হবে। (২) `super(...)` না লিখলে জাভা নিজে থেকে `super();` বসিয়ে দেয়, অর্থাৎ parent-এর argument ছাড়া constructor ডাকে; parent-এ এমন constructor না থাকলে compile error হয়। (৩) `super(...)` constructor-এর **প্রথম লাইনে** লেখো; ক্লাস আর পরীক্ষায় এই ক্লাসিক নিয়মটাই আশা করা হয়। (Java 25-এ নিয়মটা একটু শিথিল হয়েছে: অবজেক্ট ব্যবহার করে না এমন সাধারণ স্টেটমেন্ট, যেমন `println`, `super(...)`-এর আগে বসতে পারে; কিন্তু `super(...)` চলার আগে অবজেক্টের field বা method ব্যবহার করা যায় না। প্রথম লাইনে রাখলে এসব নিয়ে ভাবতেই হবে না।) (৪) `Person → Student → GraduateStudent` চেইনে একটা `GraduateStudent` বানালে **তিনটি** constructor চলে, **ওপর থেকে নিচে**।

### 4.5 Adding new fields and methods

A child can add anything the parent doesn't have:

```java
public class SavingsAccount extends Account {
    private double interestRate;          // new field
    public void addInterest() { ... }     // new method
}
```

Inheritance goes **one way only**: the child gets the parent's members, but the parent never gets the child's. A plain `Account` has no `addInterest()`:

```java
basic.addInterest();    // error: cannot find symbol
```

> **বাংলায়:** child চাইলে parent-এ নেই এমন নতুন field আর method যোগ করতে পারে। কিন্তু inheritance **একমুখী**: child parent-এর জিনিস পায়, parent কখনো child-এর জিনিস পায় না। তাই সাধারণ `Account` অবজেক্টে `addInterest()` ডাকলে error আসে।

### 4.6 Changing an inherited method, and `super.method()`

A child can **replace** an inherited method by writing a method with the **same name and parameters**. This is called **overriding** (you'll study its full rules in 03-Polymorphism). Inside it, **`super.methodName()`** calls the parent's version, so you can **reuse** it instead of rewriting it:

```java
@Override
public void withdraw(double amount) {
    if (balance - amount < minimumBalance) {     // the extra savings rule
        System.out.println("...rejected...");
        return;
    }
    super.withdraw(amount);                       // then Account's normal withdraw
}

@Override
public void displayInfo() {
    super.displayInfo();                          // Account's three lines
    System.out.println("Interest rate: " + interestRate + "%");   // plus one more
}
```

`@Override` is a note to the compiler: *"I mean to replace a parent method; please check that one exists."* It's optional, but always write it.

> **বাংলায়:** child চাইলে parent থেকে পাওয়া কোনো method-কে **একই নাম আর একই parameter** দিয়ে নতুন করে লিখে বদলে দিতে পারে; একে বলে **overriding** (পুরো নিয়ম Polymorphism টপিকে শিখবে)। নতুন method-এর ভেতরে **`super.methodName()`** লিখলে parent-এর সংস্করণটা চলে, ফলে পুরো কাজ আবার না লিখে পুনরায় ব্যবহার করা যায়। যেমন savings-এর `withdraw()` আগে নিজের বাড়তি নিয়ম (ন্যূনতম ৫০০ টাকা) যাচাই করে, তারপর `super.withdraw(amount)` দিয়ে `Account`-এর স্বাভাবিক কাজটা করায়। `@Override` কম্পাইলারের জন্য একটা নোট: "আমি parent-এর একটা method বদলাতে চাই, এমন method আছে কি না যাচাই করো।" এটা ঐচ্ছিক, কিন্তু সবসময় লিখবে।

### 4.7 `protected`: shared with children

```java
public class Account {
    private String accountNumber;   // children must use getAccountNumber()
    protected double balance;       // children can use balance directly
}
```

```java
// inside SavingsAccount
double interest = balance * interestRate / 100;   // OK: balance is protected
accountNumber = "X";            // error: accountNumber has private access in Account
```

Remember the access table from Encapsulation: `protected` = same package **+ subclasses**.

**Note for this course:** all our classes are in one default package, so `protected` also lets **`Main`** use `balance` directly here. Nothing stops `Main` from writing `savings.balance = -5000;`, which is exactly what encapsulation tried to prevent. That's why many professional developers keep fields `private` even in parent classes, and give children `protected` or `public` **methods** instead. In this course you'll see both styles; just know the trade-off.

> **বাংলায়:** `protected` মানে একই package **এবং** subclass দেখতে পারে। তাই `SavingsAccount`-এর ভেতরে `balance` সরাসরি ব্যবহার করা যায়, কিন্তু `private` `accountNumber`-এর জন্য `getAccountNumber()` লাগে। **এই কোর্সের জন্য একটা নোট:** আমাদের সব ক্লাস একই default package-এ, তাই এখানে `protected` হওয়ায় **`Main`**-ও সরাসরি `balance` ব্যবহার করতে পারে; `savings.balance = -5000;` লিখলেও কেউ আটকাবে না, অথচ encapsulation ঠিক এটাই ঠেকাতে চেয়েছিল। এ কারণে অনেক পেশাদার ডেভেলপার parent ক্লাসেও field `private` রাখেন, আর child-দের জন্য `protected` বা `public` **method** দেন। এই কোর্সে দুই ধরনই দেখবে; শুধু সুবিধা-অসুবিধাটা মাথায় রেখো।

### 4.8 Types of inheritance

```
Single               Multilevel                Hierarchical

Account              Person                         Account
   │                    │                      ┌───────┴───────┐
   ▼                    ▼                      ▼               ▼
SavingsAccount       Student             SavingsAccount  CurrentAccount
                        │
                        ▼
                  GraduateStudent
```

| Type | Meaning | Example in this folder |
|---|---|---|
| **Single** | One child, one parent | `SavingsAccount extends Account` |
| **Multilevel** | A chain: grandparent → parent → child | `Person → Student → GraduateStudent` |
| **Hierarchical** | One parent, several children | `Account → SavingsAccount, CurrentAccount`; `Product → Electronics, Clothing` |
| **Multiple** | One child, **two or more** parent classes | **Not allowed** for classes in Java |

In a multilevel chain, `GraduateStudent` inherits from **both** `Student` and `Person`: `grad.getName()` works because `getName()` comes all the way down from `Person`.

> **বাংলায়:** inheritance-এর ধরন: **Single**: এক parent, এক child (`SavingsAccount extends Account`)। **Multilevel**: চেইনের মতো, দাদা → বাবা → সন্তান (`Person → Student → GraduateStudent`); এখানে `GraduateStudent` ওপরের **দুই** স্তর থেকেই পায়, তাই `getName()` একদম `Person` থেকে নিচে নেমে আসে। **Hierarchical**: এক parent, একাধিক child (`Account → SavingsAccount, CurrentAccount`)। **Multiple**: এক child-এর দুই বা তার বেশি parent ক্লাস; জাভায় ক্লাসের ক্ষেত্রে এটা **নিষিদ্ধ**।

### 4.9 Why Java has no multiple inheritance of classes

Imagine Java allowed this:

```java
class Camera { public void turnOn() { System.out.println("Lens opens"); } }
class Phone  { public void turnOn() { System.out.println("Screen lights up"); } }
class SmartPhone extends Camera, Phone { }    // error: '{' expected
```

`smartPhone.turnOn()`: should the lens open or the screen light up? Both parents have a `turnOn()`, and there's no good automatic answer. This is called the **diamond problem**, and it gets worse when both parents inherit from the same grandparent. Java's designers avoided it completely: **a class can extend only one class.** When a class needs abilities from several sources, Java uses **interfaces** (a first look in 04-Abstraction, the full story in 04-Intermediate).

> **বাংলায়:** ধরো জাভা `class SmartPhone extends Camera, Phone` অনুমতি দিত। দুই parent-এরই `turnOn()` আছে: একটায় লেন্স খোলে, অন্যটায় স্ক্রিন জ্বলে। তাহলে `smartPhone.turnOn()` কোনটা চালাবে? এর কোনো ভালো স্বয়ংক্রিয় উত্তর নেই। একে বলে **diamond problem**, আর দুই parent একই দাদা-ক্লাস থেকে এলে সমস্যা আরও জটিল হয়। জাভার নির্মাতারা পুরো ঝামেলাটাই এড়িয়ে গেছেন: **একটি ক্লাস কেবল একটি ক্লাসকেই extend করতে পারে।** একাধিক উৎস থেকে সক্ষমতা দরকার হলে জাভা **interface** ব্যবহার করে (Abstraction টপিকে প্রথম পরিচয়, বিস্তারিত পরে)।

### 4.10 Every class extends `Object`

If you write a class with **no** `extends`, Java quietly adds `extends Object`. `Object` is the root of **every** class hierarchy in Java, so every object you create inherits a few methods from it, such as `toString()` and `equals()`.

`toString()` decides what you see when you print an object. Object's version isn't very helpful:

```java
class Laptop { }
System.out.println(new Laptop());    // prints something like Laptop@1dbd16a6
```

(The part after `@` is a code Java made up for that object; it can be different on your computer.) Override it to print something useful:

```java
@Override
public String toString() {
    return name + " | " + price + " Tk";
}
```

```java
System.out.println(laptop);          // println calls toString() for you: Laptop | 76500.0 Tk
```

> **বাংলায়:** কোনো ক্লাসে `extends` না লিখলে জাভা নিজে থেকেই `extends Object` বসিয়ে দেয়। `Object` হলো জাভার **প্রতিটি** ক্লাসের মূল, তাই তুমি যে অবজেক্টই বানাও, সেটা `Object` থেকে `toString()`, `equals()`-এর মতো কিছু method পায়। কোনো অবজেক্ট প্রিন্ট করলে কী দেখাবে, তা ঠিক করে `toString()`। `Object`-এর সংস্করণ খুব একটা কাজের না: `Laptop@1dbd16a6`-এর মতো কিছু দেখায় (`@`-এর পরের অংশ জাভার বানানো একটা কোড, তোমার কম্পিউটারে আলাদা হতে পারে)। তাই `toString()` override করে কাজের তথ্য ফেরত দাও; তখন `System.out.println(laptop)` লিখলেই `println` নিজে থেকে তোমার `toString()` ডেকে নেবে।

---

## 5. The code: `Main.java` and the account classes, line by line

Open `Account.java`, `SavingsAccount.java`, `CurrentAccount.java` and `Main.java`. Here is what each important line does.

---

```java
private String accountNumber;   // private  : even child classes can't touch it directly
private String holderName;
protected double balance;       // protected: child classes can use it directly
```

In `Account.java`: a deliberate mix. The account number and name stay fully private; `balance` is `protected` so `SavingsAccount.addInterest()` can work with it directly.

> **বাংলায়:** `Account.java`-তে ইচ্ছা করেই মিশ্রণ রাখা হয়েছে: অ্যাকাউন্ট নম্বর আর নাম পুরোপুরি private, কিন্তু `balance` `protected`, যাতে `SavingsAccount`-এর `addInterest()` সরাসরি এটা নিয়ে কাজ করতে পারে।

---

```java
System.out.println("  [Account constructor] " + accountNumber + " created for " + holderName);
```

This line exists only to **show you when the constructor runs**. Watch for it in the output: it appears before every child constructor's message.

> **বাংলায়:** এই লাইনটা রাখা হয়েছে শুধু **constructor কখন চলে** তা দেখানোর জন্য। আউটপুটে খেয়াল করো: প্রতিটি child constructor-এর মেসেজের আগেই এটা আসে।

---

```java
public class SavingsAccount extends Account {
```

**The most important line in this lesson.** With two words, `SavingsAccount` receives every field and method of `Account`.

> **বাংলায়:** **এই টপিকের সবচেয়ে গুরুত্বপূর্ণ লাইন।** মাত্র দুটো শব্দে (`extends Account`) `SavingsAccount` পেয়ে যায় `Account`-এর সব field আর method।

---

```java
super(accountNumber, holderName, openingBalance);   // build the Account part FIRST
this.interestRate = interestRate;                    // then the SavingsAccount part
```

The child constructor hands three values **up** to `Account`'s constructor, then stores its own field. `super` = the parent, `this` = the current object.

> **বাংলায়:** child constructor তিনটি মান **ওপরে** `Account`-এর constructor-এ পাঠায়, তারপর নিজের field-এ মান রাখে। `super` মানে parent, `this` মানে বর্তমান অবজেক্ট।

---

```java
double interest = balance * interestRate / 100;   // balance is protected: allowed here
...
System.out.println(getAccountNumber() + ": interest " + interest + " added, balance " + balance);
```

`balance` is used directly (protected). `accountNumber` is private in `Account`, so even the child must use the inherited getter `getAccountNumber()`.

> **বাংলায়:** `balance` সরাসরি ব্যবহার করা যাচ্ছে, কারণ এটা protected। কিন্তু `accountNumber` `Account`-এ private, তাই child-কেও inherit করা getter `getAccountNumber()` ব্যবহার করতে হচ্ছে।

---

```java
@Override
public void withdraw(double amount) {
    if (balance - amount < minimumBalance) { ... return; }
    super.withdraw(amount);
}
```

The savings version adds **one extra rule** and then hands the real work to `Account`'s `withdraw()`. No logic is copied.

> **বাংলায়:** savings-এর সংস্করণ শুধু **একটা বাড়তি নিয়ম** যোগ করে, তারপর আসল কাজটা `Account`-এর `withdraw()`-কে দিয়ে করায়। কোনো লজিক কপি করা হয়নি।

---

```java
@Override
public void displayInfo() {
    super.displayInfo();
    System.out.println("Interest rate: " + interestRate + "%");
}
```

First the parent's three lines, then one more. `CurrentAccount` does the same with its business name and cheque count.

> **বাংলায়:** আগে parent-এর তিনটি লাইন প্রিন্ট হয়, তারপর আরও একটি। `CurrentAccount`-ও একইভাবে নিজের business name আর চেকের সংখ্যা যোগ করে।

---

```java
SavingsAccount savings = new SavingsAccount("SA-2001", "Sabbir Hossain Robin", 10000, 4.0);
```

In `Main.java`: one `new`, but **two** constructor messages appear: `Account`'s first, then `SavingsAccount`'s.

> **বাংলায়:** `Main.java`-তে `new` একবারই লেখা, কিন্তু constructor-এর মেসেজ আসে **দুটি**: আগে `Account`-এর, তারপর `SavingsAccount`-এর।

---

```java
savings.deposit(2000);                 // from Account
savings.addInterest();                 // only SavingsAccount has this
// basic.addInterest();                // error: cannot find symbol
```

The child can use the parent's methods **and** its own; the parent can't use the child's.

> **বাংলায়:** child parent-এর method **এবং** নিজের method দুটোই ব্যবহার করতে পারে; কিন্তু parent child-এর method ব্যবহার করতে পারে না।

---

```java
basic.withdraw(2800);       // Account's rule
savings.withdraw(12200);    // SavingsAccount's rule: rejected
```

Same method name, different behaviour, decided by **which kind of object** you call it on. This is the doorway to the next topic, Polymorphism.

> **বাংলায়:** method-এর নাম একই, কিন্তু আচরণ আলাদা; কোনটা চলবে তা ঠিক হয় কোন **ধরনের অবজেক্টে** ডাকা হচ্ছে তা দিয়ে। এটাই পরের টপিক Polymorphism-এর দরজা।

---

## 6. Expected output

**`java Main.java`**

```
=== Creating accounts ===
  [Account constructor] AC-1001 created for Rahim Uddin
  [Account constructor] SA-2001 created for Sabbir Hossain Robin
  [SavingsAccount constructor] interest rate 4.0%
  [Account constructor] CA-3001 created for Karim Traders
  [CurrentAccount constructor] business: Karim Traders Ltd.

=== Inherited methods ===
SA-2001: deposited 2000.0, balance 12000.0
CA-3001: deposited 15000.0, balance 65000.0
Savings holder: Sabbir Hossain Robin

=== Child-only methods ===
SA-2001: interest 480.0 added, balance 12480.0
CA-3001: cheque book issued, 25 leaves

=== withdraw(): parent vs child ===
AC-1001: withdrew 2800.0, balance 200.0
SA-2001: withdrawal of 12200.0 rejected (savings must keep at least 500.0)
SA-2001: withdrew 2000.0, balance 10480.0

=== Account details ===
Account No.  : AC-1001
Holder       : Rahim Uddin
Balance      : 200.0
---
Account No.  : SA-2001
Holder       : Sabbir Hossain Robin
Balance      : 10480.0
Interest rate: 4.0%
---
Account No.  : CA-3001
Holder       : Karim Traders
Balance      : 65000.0
Business     : Karim Traders Ltd.
Cheques left : 25
```

**`java Practice.java`**

```
=== Example 1: Multilevel Inheritance ===
  1) Person constructor: Tanvir Ahmed
  2) Student constructor: M-2401
  3) GraduateStudent constructor: Bangla speech recognition

Hi, I'm Tanvir Ahmed, 25 years old.
I study CSE (ID M-2401).
My thesis is on Bangla speech recognition, supervised by Dr. Farzana Rahman.
(Tanvir Ahmed is a graduate student.)

=== Example 2: Hierarchical Inheritance ===
Laptop: 10.0% off, new price 76500.0
Panjabi: 20.0% off, new price 2000.0
Laptop | 76500.0 Tk | warranty 24 months
Panjabi | 2000.0 Tk | size L
Warranty only exists on electronics: 24 months

=== Example 3: Social Media Users ===
@rafi_bd: Exam week, wish me luck!
@techwithsadia: [verified] New video: Java OOP in 10 minutes
@rafi_bd | followers: 320
@techwithsadia | followers: 12000
  Verified Tech Creator
Giveaway done! @techwithsadia gained 1200 followers.
@techwithsadia | followers: 13200
  Verified Tech Creator

=== Example 4: The Chain Up to Object ===
GraduateStudent
  extends Student
    extends Person
      extends Object
Parent of Product: Object
laptop.equals(laptop)  : true
laptop.equals(panjabi) : false

=== Example 5: One Method for Every Kind of Person ===
  1) Person constructor: Mr. Kamal
  1) Person constructor: Mim
  2) Student constructor: 261010300

[ID CARD] Mr. Kamal, age 45
[ID CARD] Mim, age 19
[ID CARD] Tanvir Ahmed, age 25
```

**Things that might surprise you:**

- **One `new`, several constructor messages.** Creating a `SavingsAccount` prints the `Account` line first. Creating a `GraduateStudent` prints three lines, always **parent first**. In Example 5, creating the `Student` "Mim" runs `Person`'s constructor too.
- **`savings.withdraw(12200)` is rejected although the balance is 12480.** It's not about having enough money: the savings rule says at least 500 must stay, and 12480 − 12200 = 280.
- **`basic.withdraw(2800)` is accepted**, leaving only 200. A plain `Account` has no minimum-balance rule: the child's stricter rule doesn't affect the parent.
- **`System.out.println(laptop)` prints a nice line**, not `Electronics@…`, because `Electronics` overrides `toString()` (and reuses `Product`'s version through `super.toString()`).
- **`laptop.equals(panjabi)` is `false`.** We never wrote `equals()`; it's inherited from `Object`, which by default checks whether both variables point to the **same object**.
- **`printIdCard()` accepts a `Student` and a `GraduateStudent`**, although its parameter type is `Person`. Because a Student **is a** Person, Java allows it.

> **বাংলায়:** কিছু জিনিস অবাক করতে পারে। একবার `new` লিখলেও একাধিক constructor-এর মেসেজ আসে, সবসময় **parent আগে**; Example 5-এ `Student` "Mim" বানাতেও `Person`-এর constructor চলে। ব্যালেন্স 12480 হওয়া সত্ত্বেও `savings.withdraw(12200)` বাতিল হয়, কারণ savings-এর নিয়মে অন্তত ৫০০ রাখতে হবে, অথচ থাকত মাত্র 280। সাধারণ `Account` থেকে 2800 তোলা যায়, কারণ child-এর কড়া নিয়ম parent-এর ওপর খাটে না। `println(laptop)` সুন্দর একটা লাইন দেখায়, কারণ `Electronics` `toString()` override করেছে। `laptop.equals(panjabi)` `false`, কারণ `equals()` আমরা লিখিনি, এটা `Object` থেকে এসেছে, আর ডিফল্টভাবে এটা দেখে দুটো ভেরিয়েবল **একই অবজেক্টকে** নির্দেশ করছে কি না। আর `printIdCard()`-এর parameter `Person` হলেও এতে `Student` আর `GraduateStudent` পাঠানো যায়, কারণ Student **একজন** Person।

---

## 7. Common mistakes and how to fix them

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | The child constructor doesn't call `super(...)`, and the parent has no no-argument constructor | `constructor Person in class Person cannot be applied to given types;` … `required: String` `found: no arguments` | Call the parent constructor yourself: `super(name);` |
| 2 | Using the parent's private field in the child: `System.out.println(name);` | `name has private access in Person` | Use the getter: `getName()` (or make the field `protected`) |
| 3 | Extending two classes: `class SmartPhone extends Camera, Phone` | `'{' expected` | Extend one class only (interfaces solve this later) |
| 4 | Calling a child-only method on a parent object: `basic.addInterest();` | `cannot find symbol` … `symbol: method addInterest()` `location: variable basic of type Account` | Inheritance goes one way: only a `SavingsAccount` has `addInterest()` |
| 5 | Forgetting `extends`, then calling `super.displayInfo()` | `cannot find symbol` … `symbol: method displayInfo()` | Add `extends Account` to the class header |
| 6 | Trying to reach the grandparent: `super.super.introduce();` | `<identifier> expected` and `not a statement` | You can only go one level up with `super.`; the parent's version calls its own parent |
| 7 | Using the object before `super(...)`: `System.out.println("Creating " + getName());` above `super(name);` | `cannot reference getName() before supertype constructor has been called` | Put `super(...)` first |
| 8 | A typo in the child constructor's name: `public Savings(String name)` inside `SavingsAccount` | `invalid method declaration; return type required` | A constructor's name must be exactly the class name |
| 9 | Extending a `final` class: `class MyText extends String` | `cannot inherit from final String` | Some classes are closed for inheritance; use a field instead |
| 10 | Overriding `displayInfo()` but forgetting `super.displayInfo()` | **No error!** The parent's lines just disappear from the output | Call `super.displayInfo()` where the parent's part should appear |

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: parent-এ argument ছাড়া constructor না থাকলেও child constructor-এ `super(...)` না লেখা (জাভা তখন নিজে `super();` বসায় এবং error দেয়); child থেকে parent-এর private field সরাসরি ব্যবহার করা; দুটো ক্লাস একসাথে extend করা; parent অবজেক্টে child-এর method ডাকা; `extends` লিখতে ভুলে গিয়ে `super.` ব্যবহার করা; `super.super.` দিয়ে দাদা-ক্লাসে পৌঁছানোর চেষ্টা (এক ধাপের বেশি যাওয়া যায় না); `super(...)`-এর আগেই অবজেক্টের method ব্যবহার করা; child constructor-এর নামে বানান ভুল (তখন জাভা এটাকে return type ছাড়া method ভাবে); আর `final` ক্লাস (যেমন `String`) extend করা। শেষেরটা সবচেয়ে চুপচাপ ভুল: override করা method-এ `super.displayInfo()` ভুলে গেলে কোনো error আসে না, শুধু parent-এর লাইনগুলো আউটপুট থেকে গায়েব হয়ে যায়।

---

## 8. Comparing similar ideas

### Is-a (inheritance) vs has-a (a field)

| | Is-a | Has-a |
|---|---|---|
| Sentence | A SavingsAccount **is an** Account | A Car **has an** Engine |
| Java | `class SavingsAccount extends Account` | `class Car { private Engine engine; }` |
| The new class gets… | All the parent's members automatically | Only what it asks the field object to do |
| How many? | Only one parent class | As many fields as you like |

> **বাংলায়:** "is-a" সম্পর্কে inheritance (`extends`) ব্যবহার হয়, নতুন ক্লাস parent-এর সবকিছু নিজে থেকেই পায়, তবে parent ক্লাস মাত্র একটা। "has-a" সম্পর্কে অন্য ক্লাসের অবজেক্টকে field হিসেবে রাখা হয় (যেমন গাড়ির ভেতরে ইঞ্জিন), যত খুশি এমন field রাখা যায়।

### `this` vs `super`

| | `this` | `super` |
|---|---|---|
| Refers to | The current object | The parent part of the current object |
| In a constructor | `this(...)` calls **another constructor of the same class** | `super(...)` calls the **parent's constructor** |
| With a dot | `this.balance`: this object's field | `super.withdraw(amount)`: the parent's version of a method |

> **বাংলায়:** `this` মানে বর্তমান অবজেক্ট, আর `super` মানে বর্তমান অবজেক্টের parent অংশ। constructor-এ `this(...)` একই ক্লাসের আরেকটা constructor ডাকে, আর `super(...)` parent-এর constructor ডাকে। ডট দিয়ে `this.balance` এই অবজেক্টের field বোঝায়, আর `super.withdraw(amount)` method-এর parent সংস্করণটা চালায়।

### Inherited vs added vs overridden methods

| Kind | What the child does | Example in `SavingsAccount` |
|---|---|---|
| **Inherited** | Nothing: just uses the parent's method | `deposit()`, `getBalance()` |
| **Added** | Writes a brand-new method | `addInterest()` |
| **Overridden** | Writes a method with the same name and parameters to replace the parent's | `withdraw()`, `displayInfo()` |

> **বাংলায়:** **Inherited** method child কিছু না লিখেই parent থেকে পায় (`deposit()`)। **Added** method child নিজে একদম নতুন লেখে (`addInterest()`)। **Overridden** method-এ child একই নাম আর parameter দিয়ে parent-এর method-কে বদলে দেয় (`withdraw()`, `displayInfo()`)।

### `private` vs `protected` vs `public` in a parent class

| In the parent | Child class can use it directly? | `Main` (same package) can use it? |
|---|---|---|
| `private` | ✗ (use a getter) | ✗ |
| `protected` | ✓ | ✓ here, because everything is in one package |
| `public` | ✓ | ✓ |

> **বাংলায়:** parent-এর `private` জিনিস child সরাসরি ব্যবহার করতে পারে না, getter লাগে; `Main`-ও পারে না। `protected` child সরাসরি ব্যবহার করতে পারে, আর আমাদের কোর্সে সব ক্লাস একই package-এ থাকায় `Main`-ও পারে। `public` সবাই ব্যবহার করতে পারে।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/03-Four-Pillars/02-Inheritance"

java Main.java        # Java compiles Account.java, SavingsAccount.java, CurrentAccount.java automatically
java Practice.java    # Java compiles Person.java, Student.java, ... automatically
```

The two-step way also works: `javac *.java`, then `java Main`. Remember to run `javac` again after every change.

**In VS Code:** open the built-in terminal (**Terminal → New Terminal**) and type the same commands. If the editor underlines class names like `Account` in red with *"cannot be resolved to a type"*, or the **Run** button fails, that comes from how VS Code sets up loose Java files that live in different files of a folder, not from your code: `java Main.java` in the terminal still works.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই পুরো পথ কোটেশনের ভেতরে লেখো। `java Main.java` চালালে জাভা একই ফোল্ডারের দরকারি অন্য ক্লাস ফাইলগুলো (`Account.java`, `SavingsAccount.java` …) নিজে থেকে কম্পাইল করে নেয়। দুই ধাপের পদ্ধতিও চলে (`javac *.java`, তারপর `java Main`), তবে প্রতিবার কোড বদলানোর পর আবার `javac` চালাতে হবে। VS Code-এ **Terminal → New Terminal** খুলে একই কমান্ড লেখো। এডিটর যদি ক্লাসের নামের নিচে লাল দাগ দিয়ে *"cannot be resolved to a type"* দেখায়, বা **Run** বাটন কাজ না করে, সেটা VS Code-এর আলগা জাভা ফাইল সাজানোর পদ্ধতির কারণে, তোমার কোডের দোষ নয়; টার্মিনালে `java Main.java` ঠিকই চলবে।

---

## 10. Looking ahead

- **03-Polymorphism:** in Practice Example 5, a method that expects a `Person` accepted a `Student`. Next topic, you'll store a child object in a **parent-type variable** (`Account a = new SavingsAccount(...)`) and see Java run the **child's** overridden method automatically. You'll also learn the full **rules of overriding** and `instanceof`.
- **04-Abstraction:** sometimes a parent class is too general to have objects of its own (what would a plain "Employee" with no type even earn?). You'll mark such parents `abstract`, and take a first look at **interfaces**, Java's answer to "I need abilities from more than one source" (section 4.9).
- **04-Intermediate / 01-Static-and-Final:** `final` can also stop a class from being extended (like `String`) or a method from being overridden.

> **বাংলায়:** Practice-এর Example 5-এ দেখেছ, `Person` চায় এমন method-এ `Student` পাঠানো যায়। পরের টপিক **Polymorphism**-এ child অবজেক্টকে **parent টাইপের ভেরিয়েবলে** রাখবে (`Account a = new SavingsAccount(...)`), আর দেখবে জাভা নিজে থেকেই **child-এর** override করা method চালায়; সাথে overriding-এর পুরো নিয়ম আর `instanceof` শিখবে। **Abstraction**-এ দেখবে, কিছু parent ক্লাস এত সাধারণ যে তার নিজের অবজেক্ট বানানোর মানে হয় না; এমন parent-কে `abstract` করা হয়, আর সেখানে **interface**-এর প্রথম পরিচয় পাবে, যা একাধিক উৎস থেকে সক্ষমতা পাওয়ার জাভার সমাধান। পরে **Static and Final**-এ শিখবে, `final` দিয়ে কোনো ক্লাসকে extend করা বা কোনো method-কে override করা বন্ধ করা যায় (যেমন `String`)।

---

## 11. Quick revision notes

- **Inheritance** = a child class gets the fields and methods of a parent class: `class Child extends Parent`.
- Use it only for an **is-a** relationship. For **has-a**, use a field.
- The child **inherits** public and protected members. Private fields exist in the child object but need getters. **Constructors are never inherited.**
- `super(...)` calls the parent constructor: write it as the **first** line. Without it, Java inserts `super();`.
- Constructors run **parent first, then child**, all the way down a chain.
- `super.method()` reuses the parent's version inside an overriding method. `@Override` asks the compiler to check.
- Types: **single**, **multilevel**, **hierarchical**. **Multiple inheritance of classes is not allowed** (diamond problem).
- `protected` = same package + subclasses. In our one-package course it's visible to `Main` too.
- Every class extends **`Object`**, so every object has `toString()` and `equals()`. Override `toString()` to print objects nicely.
- **Exam tip:** be ready to (1) define inheritance with the is-a test, (2) draw single, multilevel and hierarchical diagrams, (3) explain why Java doesn't support multiple inheritance of classes, and (4) predict the order of constructor messages in a chain.

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো দেখে নিও। Inheritance মানে child ক্লাস parent-এর field আর method পায় (`extends`), শুধু "is-a" সম্পর্কে ব্যবহার করবে। private field child-এর ভেতরে থাকে কিন্তু getter লাগে, আর constructor কখনো inherit হয় না। `super(...)` প্রথম লাইনে, না লিখলে জাভা `super();` বসায়; constructor চলে আগে parent, তারপর child। ধরন: single, multilevel, hierarchical; ক্লাসের multiple inheritance নিষিদ্ধ (diamond problem)। প্রতিটি ক্লাস `Object`-কে extend করে। **পরীক্ষার টিপস:** is-a দিয়ে inheritance-এর সংজ্ঞা, তিন ধরনের ডায়াগ্রাম আঁকা, জাভায় কেন multiple inheritance নেই, আর চেইনে constructor-এর মেসেজ কোন ক্রমে আসবে, এই চারটি প্রস্তুত রাখো।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. In `SavingsAccount.java`, delete the line `super.displayInfo();`, run `Main.java` again and see what disappears. Then put it back.
3. Open **`Exercises.md`** and solve the 5 exercises on your own.
4. Tell me when you're done, and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর `SavingsAccount.java` থেকে `super.displayInfo();` লাইনটা মুছে আবার `Main.java` চালাও, দেখো কী গায়েব হয়ে যায়; তারপর লাইনটা আবার বসিয়ে দাও। এরপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
