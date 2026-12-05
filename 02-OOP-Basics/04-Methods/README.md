# 04 · Methods

**Roadmap:** 02-OOP-Basics → 01-Class → 02-Object → 03-Attributes → **04-Methods** → 05-Constructors → (03-Four-Pillars) 01-Encapsulation

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `BankAccount.java` | The model class for the main example: fields + methods |
| `Main.java` | The main class: creates two accounts and calls their methods |
| `Practice.java` | Five more examples: game character, student results, shopping cart, social post, static vs instance |
| `GameCharacter.java`, `StudentResult.java`, `ShoppingCart.java`, `SocialPost.java` | The model classes that `Practice.java` uses |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open them only after you've tried each exercise |

---

## 1. Why do we need methods?

In 03-Attributes, objects could only **remember** things: an account had an `ownerName` and a `balance`. But a real bank account also **does** things: you deposit money, you withdraw money, you check the balance.

Without methods, the main class has to change the fields directly, every time:

```java
rahimAccount.balance = rahimAccount.balance - 8000;   // nobody checks if there is enough money!
```

If ten places in a program do this, the rule *"you can't withdraw more than you have"* must be written ten times, and one forgotten check gives a customer a negative balance. A **method** lets you write the action **once, inside the class**, together with its rules. Every object of that class can then use it.

> **বাংলায়:** 03-Attributes-এ অবজেক্ট শুধু তথ্য **মনে রাখতে** পারত, যেমন একটি অ্যাকাউন্টের `ownerName` আর `balance`। কিন্তু আসল ব্যাংক অ্যাকাউন্ট কাজও **করে**: টাকা জমা দেওয়া, টাকা তোলা, ব্যালেন্স দেখা। মেথড না থাকলে main ক্লাসকে প্রতিবার সরাসরি ফিল্ড বদলাতে হয়, আর কেউ যাচাই করে না যে অ্যাকাউন্টে যথেষ্ট টাকা আছে কি না। প্রোগ্রামের দশ জায়গায় এমন কোড থাকলে "যত টাকা আছে তার বেশি তোলা যাবে না" নিয়মটা দশবার লিখতে হবে, আর একবার ভুলে গেলেই কোনো গ্রাহকের ব্যালেন্স মাইনাস হয়ে যাবে। **মেথড** দিয়ে কাজটা তার নিয়মসহ **একবার, ক্লাসের ভেতরে** লিখে রাখা যায়, আর সেই ক্লাসের প্রতিটি অবজেক্ট সেটা ব্যবহার করতে পারে।

---

## 2. A real-world example: your mobile banking app

Open any mobile banking app (bKash, Nagad, or your bank's app). Every button is an action the account can perform. For each button, ask three questions:

| Button | Needs information from you? | Gives an answer back? | Changes the account? |
|---|---|---|---|
| Check Balance | No | Yes: the balance | No |
| Add Money | Yes: the amount | No, just a message | Yes: the balance goes up |
| Cash Out | Yes: the amount | Yes: success or failed | Only if there is enough money |
| Mini Statement | No | No, it just shows a list | No |

These are exactly the three decisions you make when you write a method:

- Information from you → **parameters**
- An answer back → a **return value**
- Changes the account → the method **updates fields**

> **বাংলায়:** যেকোনো মোবাইল ব্যাংকিং অ্যাপ (bKash, Nagad বা তোমার ব্যাংকের অ্যাপ) খুলে দেখো। প্রতিটি বাটন হলো অ্যাকাউন্টের একটি কাজ। প্রতিটি বাটনের জন্য তিনটি প্রশ্ন করো: তোমার কাছ থেকে কোনো তথ্য লাগে কি না (Cash Out-এ টাকার পরিমাণ লাগে), কোনো উত্তর ফেরত দেয় কি না (Check Balance ব্যালেন্স জানায়), আর অ্যাকাউন্টে কোনো পরিবর্তন করে কি না। মেথড লেখার সময় তুমি ঠিক এই তিনটি সিদ্ধান্তই নাও: তোমার কাছ থেকে নেওয়া তথ্য হলো **parameter**, ফেরত দেওয়া উত্তর হলো **return value**, আর অ্যাকাউন্টের পরিবর্তন মানে মেথডটি **ফিল্ড আপডেট** করছে।

---

## 3. What is a method?

A **method** is a named block of code inside a class that does one job.

- **Attributes (fields)** = what an object **knows**: `balance`
- **Methods** = what an object **does**: `deposit()`, `withdraw()`

The methods in this topic are **instance methods**: they belong to each object (each *instance* of the class) and work with **that object's** fields. You call them with the dot operator: `rahimAccount.deposit(1500.0);`

```java
boolean withdraw(double amount) {
    // body: the code that runs every time the method is called
}
```

| Part | In the example | Meaning |
|---|---|---|
| Return type | `boolean` | What kind of answer the method gives back (`void` = nothing) |
| Name | `withdraw` | A verb in camelCase that describes the action |
| Parameters | `(double amount)` | Information the method needs from the caller (can be empty: `()`) |
| Body | `{ ... }` | The statements that run each time the method is called |

The first line, `boolean withdraw(double amount)`, is the method's **header**. The name together with the parameter types, `withdraw(double)`, is called the method's **signature**.

> **বাংলায়:** **মেথড** হলো ক্লাসের ভেতরে একটি নাম দেওয়া কোড-ব্লক, যা একটি নির্দিষ্ট কাজ করে। Attribute বা field হলো অবজেক্ট কী **জানে** (`balance`), আর মেথড হলো অবজেক্ট কী **করে** (`deposit()`, `withdraw()`)। এই টপিকের মেথডগুলো **instance method**: এগুলো প্রতিটি অবজেক্টের নিজস্ব, আর যে অবজেক্টের ওপর কল করা হয়, সেই অবজেক্টের ফিল্ড নিয়েই কাজ করে। কল করতে হয় ডট অপারেটর দিয়ে: `rahimAccount.deposit(1500.0);`
>
> একটি মেথডের চারটি অংশ: **return type** (কী ধরনের উত্তর ফেরত দেবে; কিছু না দিলে `void`), **নাম** (camelCase-এ লেখা একটি ক্রিয়াপদ), **parameter** (কাজের জন্য বাইরে থেকে কী তথ্য লাগবে; না লাগলে খালি `()`), আর **body** (`{ }`-এর ভেতরের কোড, যা প্রতিবার মেথড কল করলে চলে)। প্রথম লাইনটিকে বলে মেথডের **header**, আর নাম ও parameter-এর টাইপ মিলিয়ে (`withdraw(double)`) বলে **signature**।

**Note:** the classes in this topic don't have a constructor yet, so the main class fills in the fields with the dot operator, like in 03-Attributes. Your `VirtualPet` class already had a constructor; that's the next topic, 05-Constructors.

> **বাংলায়:** খেয়াল করো, এই টপিকের ক্লাসগুলোতে এখনো কোনো constructor নেই, তাই main ক্লাস 03-Attributes-এর মতো ডট অপারেটর দিয়ে ফিল্ডে মান বসায়। তোমার `VirtualPet` ক্লাসে constructor ছিল; সেটা পরের টপিক, 05-Constructors-এ শিখবে।

---

## 4. How methods work

### 4.1 A method that uses the object's fields

```java
void showDetails() {
    System.out.println("Owner   : " + ownerName);
    System.out.println("Balance : " + balance);
}
```

Inside a method, you use a field just by its name: `balance`, not `rahimAccount.balance`. Whose balance is it? The balance of the object the method was **called on**:

```java
rahimAccount.showDetails();    // inside the method, balance means Rahim's balance
robinAccount.showDetails();    // inside the method, balance means Robin's balance
```

> **বাংলায়:** মেথডের ভেতরে ফিল্ড ব্যবহার করতে শুধু নাম লিখলেই হয়: `balance`, `rahimAccount.balance` নয়। তাহলে কার balance? যে অবজেক্টের ওপর মেথডটি **কল করা হয়েছে**, তার। `rahimAccount.showDetails()` লিখলে ভেতরের `balance` মানে Rahim-এর ব্যালেন্স, আর `robinAccount.showDetails()` লিখলে Robin-এর।

### 4.2 Parameters: giving the method information

```java
void deposit(double amount) {      // amount is a PARAMETER
    balance = balance + amount;
}

rahimAccount.deposit(1500.0);      // 1500.0 is an ARGUMENT
```

- A **parameter** is a variable in the method header. It waits to receive a value.
- An **argument** is the actual value you pass when you call the method.
- The argument is **copied** into the parameter: here `amount` becomes `1500.0`.
- Arguments must match the parameters in **number, type and order**.
- A parameter lives only while the method runs. After the method finishes, `amount` is gone (but the change to the field `balance` stays).

> **বাংলায়:** **Parameter** হলো মেথডের header-এ লেখা একটি ভেরিয়েবল, যা একটি মান পাওয়ার অপেক্ষায় থাকে। **Argument** হলো মেথড কল করার সময় তুমি যে আসল মানটা পাঠাও। Argument-এর মান parameter-এ **কপি** হয়: এখানে `amount` হয়ে যায় `1500.0`। Argument-এর সংখ্যা, টাইপ আর ক্রম parameter-এর সাথে মিলতে হবে। Parameter শুধু মেথড চলার সময়টুকু বেঁচে থাকে; মেথড শেষ হলে `amount` হারিয়ে যায়, কিন্তু ফিল্ড `balance`-এ যে পরিবর্তন হয়েছে, সেটা থেকে যায়।

### 4.3 Return values: getting an answer back

```java
double getBalance() {
    return balance;                // send this value back to the caller
}

double money = rahimAccount.getBalance();   // the call is replaced by the returned value
```

- The **return type** before the name says what kind of value comes back (`double` here).
- `return` sends the value back and **ends the method immediately**. Code after it doesn't run.
- The caller can store the result in a variable, print it, or use it in a calculation or an `if`.
- A method returns **at most one** value.

> **বাংলায়:** নামের আগের **return type** বলে দেয় কী ধরনের মান ফেরত আসবে (এখানে `double`)। `return` মানটা কলারের কাছে পাঠিয়ে দেয় এবং **সাথে সাথে মেথড শেষ করে**; এর পরের কোড আর চলে না। কলার ফেরত পাওয়া মান ভেরিয়েবলে রাখতে পারে, প্রিন্ট করতে পারে, অথবা হিসাবে বা `if`-এর শর্তে ব্যবহার করতে পারে। একটি মেথড সর্বোচ্চ **একটি** মান ফেরত দিতে পারে। সহজভাবে ভাবো: `rahimAccount.getBalance()` লেখাটা কল হওয়ার পর ফেরত আসা মান দিয়ে বদলে যায়।

### 4.4 `void` vs returning methods

```java
void deposit(double amount) { ... }       // does a job, gives nothing back
boolean withdraw(double amount) { ... }   // does a job AND reports whether it worked
```

Use `void` when the caller only wants the job done. Use a return type when the caller needs an **answer**: a number to calculate with, or `true`/`false` to make a decision:

```java
boolean ok = robinAccount.withdraw(8000.0);
if (ok) {
    System.out.println("Take your money!");
}
```

You are also allowed to **ignore** a returned value: `robinAccount.withdraw(500.0);` on its own line is legal. The answer is simply thrown away.

> **বাংলায়:** কলার যদি শুধু কাজটা করিয়ে নিতে চায়, তাহলে `void` ব্যবহার করো। আর কলারের যদি একটা **উত্তর** দরকার হয়, যেমন হিসাব করার জন্য একটি সংখ্যা বা সিদ্ধান্ত নেওয়ার জন্য `true`/`false`, তাহলে return type দাও। ফেরত আসা মান ব্যবহার না করাও বৈধ: `robinAccount.withdraw(500.0);` আলাদা লাইনে লিখলে কোনো error হবে না, উত্তরটা শুধু ফেলে দেওয়া হবে।

### 4.5 Same method, different objects

Every object has its **own copy of the fields**, but the method's code is written **only once**, in the class. A call works on the object written before the dot:

```java
rahimAccount.deposit(1500.0);    // Rahim:  5000.0 -> 6500.0
robinAccount.deposit(3000.0);    // Robin: 2000.0 -> 5000.0   (Rahim's balance is untouched)
```

It's the same with your `VirtualPet`: `pet1.feed()` makes only `pet1` less hungry. `pet2` stays as hungry as before.

> **বাংলায়:** প্রতিটি অবজেক্টের ফিল্ডের **নিজস্ব কপি** থাকে, কিন্তু মেথডের কোড ক্লাসে **একবারই** লেখা হয়। মেথড কল করলে সেটা ডটের আগে লেখা অবজেক্টের ওপর কাজ করে। তাই `rahimAccount.deposit(1500.0)` শুধু Rahim-এর ব্যালেন্স বাড়ায়, Robin-এর ব্যালেন্সে হাত দেয় না। তোমার `VirtualPet`-এও একই ব্যাপার: `pet1.feed()` শুধু `pet1`-এর ক্ষুধা কমায়, `pet2` আগের মতোই ক্ষুধার্ত থাকে।

### 4.6 Methods with validation

A method can **check** its input before it changes anything. This is the big advantage of a method over changing a field directly.

```java
boolean withdraw(double amount) {
    if (amount > balance) {
        System.out.println("Withdrawal refused: not enough money.");
        return false;              // balance is NOT changed
    }
    balance = balance - amount;
    return true;
}
```

This is a shortened version. The full version in `BankAccount.java` also refuses amounts of 0 or less.

> **বাংলায়:** মেথড কোনো কিছু বদলানোর আগে ইনপুট **যাচাই (validation)** করতে পারে। সরাসরি ফিল্ড বদলানোর চেয়ে মেথডের এটাই সবচেয়ে বড় সুবিধা। ওপরের `withdraw()` আগে দেখে নেয় যথেষ্ট টাকা আছে কি না; না থাকলে একটি মেসেজ দেখিয়ে `false` ফেরত দেয়, আর ব্যালেন্স একটুও বদলায় না। এটা ছোট করা সংস্করণ; `BankAccount.java`-এর পূর্ণ সংস্করণ 0 বা তার কম পরিমাণও প্রত্যাখ্যান করে।

### 4.7 Methods calling other methods of the same object

```java
void addInterest(double ratePercent) {
    double interest = balance * ratePercent / 100;
    deposit(interest);             // call another method of THIS object
}
```

Inside a class, a method can call another method of the same object just by its name: no object name, no dot. When you write `rahimAccount.addInterest(2.0)`, the `deposit(interest)` inside it also runs on `rahimAccount`. This saves you from copying code: all of deposit's rules (validation, counting the transaction, printing the message) are reused.

> **বাংলায়:** ক্লাসের ভেতরে একটি মেথড একই অবজেক্টের আরেকটি মেথডকে শুধু নাম দিয়ে কল করতে পারে; অবজেক্টের নাম বা ডট লাগে না। `rahimAccount.addInterest(2.0)` লিখলে ভেতরের `deposit(interest)`-ও `rahimAccount`-এর ওপরেই চলে। এতে কোড কপি করতে হয় না: deposit-এর সব নিয়ম (validation, লেনদেন গোনা, মেসেজ প্রিন্ট) আবার ব্যবহার হয়ে যায়।

### 4.8 Method overloading

**Method overloading** means having two or more methods with the **same name** in the same class, but with **different parameter lists**: a different number of parameters, different types, or a different order of types.

```java
void deposit(double amount) { ... }
void deposit(double amount, String note) { ... }

rahimAccount.deposit(1500.0);                        // calls version 1
rahimAccount.deposit(2500.0, "Freelance payment");   // calls version 2
```

Java chooses the version by looking at the **arguments** in the call. The return type does **not** count: two methods that differ only in their return type are a compile error.

You already use an overloaded method every day: `System.out.println()` works with a `String`, an `int`, a `double`, or with nothing at all.

> **বাংলায়:** **Method overloading** মানে একই ক্লাসে **একই নামের** একাধিক মেথড, কিন্তু প্রতিটির **parameter list আলাদা**: parameter-এর সংখ্যা, টাইপ, বা টাইপের ক্রম ভিন্ন। কল করার সময় তুমি কী argument দিচ্ছ, সেটা দেখে জাভা ঠিক করে কোন সংস্করণটা চলবে। শুধু return type আলাদা হলে চলবে না; তাতে compile error হয়। তুমি প্রতিদিনই একটি overloaded মেথড ব্যবহার করো: `System.out.println()`, যা `String`, `int`, `double` বা কিছু না দিয়েও কাজ করে।

### 4.9 Static methods vs instance methods

In 01-Java-Fundamentals/07-Methods you wrote **static** methods inside the main class:

```java
public class Main {
    static int square(int n) {            // static: belongs to the class
        return n * n;
    }

    public static void main(String[] args) {
        System.out.println(square(5));    // no object needed
    }
}
```

A static method works only with its parameters. An instance method (no `static` keyword) works with an object's fields, so you need an object to call it:

```java
rahimAccount.deposit(1500.0);   // instance method: called on an object
Math.max(3, 7);                 // static method: called on the class name
```

You'll find the full comparison in section 8. `static` is covered properly in 04-Intermediate.

> **বাংলায়:** 01-Java-Fundamentals/07-Methods-এ তুমি main ক্লাসের ভেতরে **static** মেথড লিখেছ। Static মেথড শুধু তার parameter নিয়ে কাজ করে, তাই কোনো অবজেক্ট লাগে না। আর instance মেথডে (`static` শব্দটা ছাড়া) অবজেক্টের ফিল্ড ব্যবহার হয়, তাই কল করতে একটি অবজেক্ট লাগে: `rahimAccount.deposit(1500.0)`। `Math.max(3, 7)` হলো static মেথড, যা ক্লাসের নাম দিয়ে কল করা হয়। পূর্ণ তুলনা সেকশন ৮-এ আছে; `static` নিয়ে বিস্তারিত 04-Intermediate-এ শিখবে।

### 4.10 Naming methods like a professional

- Method names are **verbs** (actions) in **camelCase**: `deposit`, `withdraw`, `showDetails`, `checkHealth`.
- In class you wrote `check_health()`. It compiles, but Java programmers write `checkHealth()`. By convention, Java uses underscores only in constant names like `VAT_RATE`.
- Methods that return a `boolean` usually start with `is`, `has` or `can`: `isTired()`, `hasPassed()`, `canAfford()`.
- Methods that hand back a field's value usually start with `get`: `getBalance()`.

> **বাংলায়:** মেথডের নাম হয় একটি **ক্রিয়াপদ** (কাজ), camelCase-এ লেখা: `deposit`, `withdraw`, `showDetails`, `checkHealth`। ক্লাসে তুমি লিখেছ `check_health()`; এটা কম্পাইল হয় ঠিকই, কিন্তু জাভা প্রোগ্রামাররা লেখে `checkHealth()`। জাভার প্রচলিত নিয়মে underscore শুধু constant-এর নামে ব্যবহার হয়, যেমন `VAT_RATE`। যে মেথড `boolean` ফেরত দেয়, তার নাম সাধারণত `is`, `has` বা `can` দিয়ে শুরু হয় (`isTired()`, `hasPassed()`); আর যে মেথড কোনো ফিল্ডের মান ফেরত দেয়, তার নাম শুরু হয় `get` দিয়ে (`getBalance()`)।

---

## 5. The code: `BankAccount.java` and `Main.java`, line by line

Open `BankAccount.java` (the model class) and `Main.java` (the main class) next to this file. Here is what each important line does.

---

```java
public class BankAccount {
    String ownerName;
    int accountNumber;
    double balance;
    int transactionCount;
```

The model class: fields at the top, methods below them. This file has **no `main` method**, so you never run it directly. `Main.java` uses it, and Java compiles it automatically.

> **বাংলায়:** এটা model ক্লাস: ওপরে ফিল্ড, নিচে মেথড। এই ফাইলে কোনো `main` মেথড নেই, তাই এটা সরাসরি রান করা যায় না। `Main.java` এটা ব্যবহার করে, আর জাভা নিজে থেকেই এটা কম্পাইল করে নেয়।

---

```java
void showDetails() {
    System.out.println("Account No.  : " + accountNumber);
```

A `void` method with no parameters. It only **reads** fields and prints them. It uses `accountNumber` directly: inside the class, the object's fields are always available to its methods.

> **বাংলায়:** Parameter ছাড়া একটি `void` মেথড। এটা শুধু ফিল্ডগুলো **পড়ে** প্রিন্ট করে। খেয়াল করো, `accountNumber` সরাসরি লেখা হয়েছে: ক্লাসের ভেতরে অবজেক্টের সব ফিল্ড তার মেথডগুলো সবসময় ব্যবহার করতে পারে।

---

```java
void deposit(double amount) {
    if (amount > 0) {
        balance = balance + amount;
        transactionCount++;
```

`amount` is the parameter. The `if` is **validation**: the balance changes only for a positive amount. `transactionCount++` is a shortcut for `transactionCount = transactionCount + 1`.

> **বাংলায়:** `amount` হলো parameter। `if` অংশটা হলো **validation**: পরিমাণ ধনাত্মক হলে তবেই ব্যালেন্স বদলায়। `transactionCount++` হলো `transactionCount = transactionCount + 1`-এর সংক্ষিপ্ত রূপ।

---

```java
void deposit(double amount, String note) {
    System.out.println("Note: " + note);
    deposit(amount);
}
```

**Overloading**: a second `deposit` with a different parameter list `(double, String)`. It prints the note and then **calls the first `deposit`**, so the validation and counting are written only once.

> **বাংলায়:** এটা **overloading**: ভিন্ন parameter list `(double, String)` নিয়ে দ্বিতীয় একটি `deposit`। এটা আগে note প্রিন্ট করে, তারপর **প্রথম `deposit`-কে কল করে**। ফলে validation আর লেনদেন গোনার কোড একবারই লিখতে হয়েছে।

---

```java
boolean withdraw(double amount) {
    if (amount <= 0) {
        ...
        return false;
    } else if (amount > balance) {
        ...
        return false;
    } else {
        balance = balance - amount;
        transactionCount++;
        ...
        return true;
    }
}
```

The return type is `boolean`, so **every path** through the method must end with `return true` or `return false`. The two refusals return `false` **without touching `balance`**. Only the last path changes the money.

> **বাংলায়:** Return type `boolean`, তাই মেথডের **প্রতিটি পথ** শেষ হতে হবে `return true` বা `return false` দিয়ে। দুটি প্রত্যাখ্যানের পথে `balance`-এ হাত না দিয়েই `false` ফেরত দেওয়া হয়। শুধু শেষ পথটিতেই টাকা বদলায়।

---

```java
double getBalance() {
    return balance;
}
```

A returning method that changes nothing. It answers one question: *"how much money is in this account?"* Methods like this are called **getters**. They become very important in 03-Four-Pillars/01-Encapsulation.

> **বাংলায়:** এই মেথড কিছুই বদলায় না, শুধু একটা প্রশ্নের উত্তর দেয়: "এই অ্যাকাউন্টে কত টাকা আছে?" এ ধরনের মেথডকে বলে **getter**। 03-Four-Pillars/01-Encapsulation-এ এগুলো খুব গুরুত্বপূর্ণ হয়ে উঠবে।

---

```java
double interest = balance * ratePercent / 100;
deposit(interest);
```

`interest` is a **local variable**: it exists only while `addInterest` runs, unlike the field `balance`, which lives as long as the object. Then `deposit(interest)` calls another method of the **same object**: no dot needed.

> **বাংলায়:** `interest` হলো একটি **local variable**: এটা শুধু `addInterest` চলার সময়টুকু থাকে। অন্যদিকে ফিল্ড `balance` অবজেক্ট যতদিন আছে, ততদিন থাকে। তারপর `deposit(interest)` **একই অবজেক্টের** আরেকটি মেথড কল করছে, তাই ডট লাগেনি।

---

Now `Main.java`, the main class:

```java
BankAccount rahimAccount = new BankAccount();
rahimAccount.ownerName = "Rahim Uddin";
rahimAccount.accountNumber = 1001;
rahimAccount.balance = 5000.0;
```

Create an object with `new`, then fill in its fields with the dot operator, just as in 03-Attributes. `transactionCount` isn't set, so it keeps its default value `0`.

> **বাংলায়:** `new` দিয়ে অবজেক্ট তৈরি করে ডট অপারেটর দিয়ে ফিল্ডে মান বসানো হচ্ছে, ঠিক 03-Attributes-এর মতো। `transactionCount`-এ কোনো মান দেওয়া হয়নি, তাই এটা ডিফল্ট মান `0`-ই থাকে।

---

```java
rahimAccount.deposit(1500.0);
robinAccount.deposit(3000.0);
rahimAccount.deposit(-100.0);
```

The **same method** on two **different objects**: each call changes only its own object's balance. The third call is refused by the validation, and nothing changes.

> **বাংলায়:** **একই মেথড** দুটি **আলাদা অবজেক্টে** কল করা হয়েছে: প্রতিটি কল শুধু নিজের অবজেক্টের ব্যালেন্স বদলায়। তৃতীয় কলটি validation-এ আটকে যায়, তাই কিছুই বদলায় না।

---

```java
rahimAccount.deposit(2500.0, "Freelance payment");
```

Two arguments, a `double` and a `String`, so Java picks the **2-parameter** `deposit`.

> **বাংলায়:** দুটি argument, একটি `double` আর একটি `String`, তাই জাভা **২-parameter-এর** `deposit` সংস্করণটা বেছে নেয়।

---

```java
boolean success = robinAccount.withdraw(8000.0);
System.out.println("Did it work? " + success);
```

The returned `boolean` is **stored** in a variable and printed. Robin has only 5000.0, so `withdraw` returns `false`.

> **বাংলায়:** ফেরত আসা `boolean` মানটা একটি ভেরিয়েবলে **রাখা** হয়েছে, তারপর প্রিন্ট করা হয়েছে। Robin-এর আছে মাত্র 5000.0, তাই `withdraw` ফেরত দেয় `false`।

---

```java
if (robinAccount.withdraw(1200.0)) {
```

The method is called **inside** the `if` condition. It runs (and takes the money), then its `true`/`false` answer decides whether the `if` block runs.

> **বাংলায়:** এখানে মেথডটি `if`-এর শর্তের **ভেতরেই** কল করা হয়েছে। মেথড আগে চলে (এবং টাকা কেটে নেয়), তারপর তার `true`/`false` উত্তর দেখে ঠিক হয় `if` ব্লক চলবে কি না।

---

```java
double total = rahimAccount.getBalance() + robinAccount.getBalance();
```

Each call is **replaced by its returned value** (`9000.0` and `3800.0`), and then Java adds them.

> **বাংলায়:** প্রতিটি কল তার **ফেরত দেওয়া মান দিয়ে বদলে যায়** (`9000.0` আর `3800.0`), তারপর জাভা দুটো যোগ করে।

---

```java
rahimAccount.addInterest(2.0);
```

One call from `main`, but two methods run: `addInterest` works out `9000.0 × 2 / 100 = 180.0`, then calls `deposit(180.0)` on the same account.

> **বাংলায়:** `main` থেকে কল একটাই, কিন্তু চলে দুটো মেথড: `addInterest` হিসাব করে `9000.0 × 2 / 100 = 180.0`, তারপর একই অ্যাকাউন্টে `deposit(180.0)` কল করে।

---

## 6. Expected output

```
=== STEP 1: Accounts opened ===
Account No.  : 1001
Owner        : Rahim Uddin
Balance      : 5000.0 Tk
Transactions : 0

Account No.  : 1002
Owner        : Sabbir Hossain Robin
Balance      : 2000.0 Tk
Transactions : 0

=== STEP 2: Deposits ===
Rahim Uddin deposited 1500.0 Tk. New balance: 6500.0 Tk
Sabbir Hossain Robin deposited 3000.0 Tk. New balance: 5000.0 Tk
Deposit refused: amount must be more than 0.

=== STEP 3: Deposit with a note (overloading) ===
Note: Freelance payment
Rahim Uddin deposited 2500.0 Tk. New balance: 9000.0 Tk

=== STEP 4: Withdrawals ===
Withdrawal of 8000.0 Tk refused: Sabbir Hossain Robin has only 5000.0 Tk.
Did it work? false
Sabbir Hossain Robin withdrew 1200.0 Tk. New balance: 3800.0 Tk
Cash out complete. Take your money!

=== STEP 5: Total money in both accounts ===
Total: 12800.0 Tk

=== STEP 6: Interest ===
Adding 2.0% interest to Rahim Uddin's account...
Rahim Uddin deposited 180.0 Tk. New balance: 9180.0 Tk

=== STEP 7: Final details ===
Account No.  : 1001
Owner        : Rahim Uddin
Balance      : 9180.0 Tk
Transactions : 3

Account No.  : 1002
Owner        : Sabbir Hossain Robin
Balance      : 3800.0 Tk
Transactions : 2
```

**Why does the refusal message come before "Did it work? false"?** The message is printed **inside** `withdraw()`, while the method runs. Only after the method finishes does `main` get the `false` back and print it.

**Why does Rahim have 3 transactions, not 4?** He called `deposit` four times (1500, -100, 2500, and 180 via `addInterest`), but the `-100` deposit was refused, so it wasn't counted. The interest *was* counted, because `addInterest` uses `deposit`.

> **বাংলায়:** **"Did it work? false"-এর আগে প্রত্যাখ্যানের মেসেজ কেন আসে?** কারণ মেসেজটা প্রিন্ট হয় `withdraw()`-এর **ভেতরে**, মেথড চলার সময়েই। মেথড শেষ হওয়ার পরেই কেবল `main` ফেরত পাওয়া `false` হাতে পায় এবং প্রিন্ট করে।
>
> **Rahim-এর লেনদেন ৪টা না হয়ে ৩টা কেন?** সে `deposit` চারবার কল করেছে (1500, -100, 2500, আর `addInterest`-এর মাধ্যমে 180), কিন্তু `-100` জমা প্রত্যাখ্যাত হয়েছে, তাই গোনা হয়নি। সুদের জমাটা গোনা হয়েছে, কারণ `addInterest` ভেতরে `deposit`-ই ব্যবহার করে।

---

## 7. Common mistakes and how to fix them

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | Printing instead of returning: `double getBalance() { System.out.println(balance); }` | `missing return statement` | A returning method must `return` a value: `return balance;` |
| 2 | Returning a value from a `void` method: `void deposit(...) { ... return balance; }` | `incompatible types: unexpected return value` | Remove the value (`return;` or nothing), or change `void` to a real return type |
| 3 | Only one path returns: `if (amount <= balance) { ... return true; }` and nothing after it | `missing return statement` | Every path needs a `return`: add `return false;` at the end (or an `else`) |
| 4 | Calling a `BankAccount` method in `Main` without an object: `deposit(500);` | `cannot find symbol … method deposit(int)` | Call it on an object: `rahimAccount.deposit(500);` |
| 5 | Writing an instance method in the main class and calling it straight from `main` | `non-static method deposit(double) cannot be referenced from a static context` | Put the method in a model class and call it on an object (or make it `static` if it uses no fields) |
| 6 | Wrong argument type: `rahimAccount.deposit("500");` | `incompatible types: String cannot be converted to double` | Remove the quotes: `deposit(500)` |
| 7 | Wrong number of arguments: `rahimAccount.withdraw();` | `method withdraw in class BankAccount cannot be applied to given types;` (then `required: double`, `found: no arguments`) | Pass exactly the arguments the header asks for |
| 8 | Forgetting the brackets: `rahimAccount.getBalance` | `cannot find symbol … variable getBalance` | A method call always needs `()`: `getBalance()` |
| 9 | Using the result of a `void` method: `double b = rahimAccount.deposit(500);` | `incompatible types: void cannot be converted to double` (inside `println`: `'void' type not allowed here`) | A `void` method gives nothing back. Call it on its own line, then use `getBalance()` |
| 10 | Overloading by return type only: `double getBalance()` and `int getBalance()` | `method getBalance() is already defined in class BankAccount` | Overloads need different **parameter lists**; give the second method a different name |
| 11 | Writing a method **inside** `main` | `illegal start of expression` | Methods go inside the class but **outside** every other method |
| 12 | Writing code after `return` | `unreachable statement` | `return` ends the method. Move that code above the `return` |

**Tip:** "missing return statement" often appears only after you've fixed the other errors. The compiler checks the grammar and the types first, and the paths through your methods later.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: return করার বদলে প্রিন্ট করা (প্রিন্ট করা আর ফেরত দেওয়া এক জিনিস নয়!); `void` মেথড থেকে মান ফেরত দেওয়ার চেষ্টা; `if`-এর ভেতরে `return` আছে কিন্তু অন্য পথে নেই; অবজেক্ট ছাড়া instance মেথড কল করা; ভুল টাইপ বা ভুল সংখ্যক argument পাঠানো; মেথড কলের পরে `()` দিতে ভুলে যাওয়া; `void` মেথডের "ফলাফল" ভেরিয়েবলে রাখার চেষ্টা; শুধু return type বদলে overloading করার চেষ্টা; `main`-এর ভেতরে মেথড লিখে ফেলা; আর `return`-এর পরে কোড লেখা।
>
> টিপ: "missing return statement" error অনেক সময় অন্য error-গুলো ঠিক করার পরে দেখা দেয়। কম্পাইলার আগে ব্যাকরণ আর টাইপ যাচাই করে, তারপর মেথডের প্রতিটি পথ পরীক্ষা করে।

---

## 8. Comparing similar ideas

### `void` method vs returning method

| | `void` method | Returning method |
|---|---|---|
| Header | `void deposit(double amount)` | `double getBalance()` |
| Gives a value back? | No | Yes, exactly one value of the declared type |
| `return` inside? | Optional, and only `return;` with no value | Required on every path: `return value;` |
| How you call it | On its own line: `acc.deposit(500);` | Usually inside an expression: `double b = acc.getBalance();` |
| Typical use | Do a job: change fields, print | Answer a question: a number, a text, `true`/`false` |

> **বাংলায়:** `void` মেথড শুধু কাজ করে, কিছু ফেরত দেয় না; তাই সাধারণত আলাদা লাইনে কল করা হয়। Returning মেথড ঠিক একটি মান ফেরত দেয়, প্রতিটি পথে `return value;` লাগবে, আর সাধারণত একে কোনো expression-এর ভেতরে ব্যবহার করা হয়, যেমন ভেরিয়েবলে রাখা বা হিসাবে বসানো।

### Printing vs returning

| `System.out.println(balance);` | `return balance;` |
|---|---|
| Shows the value **on the screen**, for a human | Hands the value **back to the code** that called the method |
| The caller can't use the value | The caller can store it, calculate with it, compare it |
| The method keeps running | The method ends immediately |

> **বাংলায়:** `println` মানটা **স্ক্রিনে দেখায়**, মানুষের পড়ার জন্য; কলার সেই মান দিয়ে কিছু করতে পারে না। `return` মানটা **কলারের কোডের হাতে তুলে দেয়**, যাতে সেটা রাখা, হিসাব করা বা তুলনা করা যায়, এবং মেথড সেখানেই শেষ হয়ে যায়। পরীক্ষায় এই পার্থক্যটা খুব জিজ্ঞেস করা হয়।

### Parameter vs argument

| | Parameter | Argument |
|---|---|---|
| Where | In the method **header** | In the method **call** |
| Example | `void deposit(double amount)` | `rahimAccount.deposit(1500.0);` |
| What it is | A variable waiting for a value | The actual value sent in |

> **বাংলায়:** **Parameter** থাকে মেথডের header-এ; এটা একটি ভেরিয়েবল, যা মানের অপেক্ষায় থাকে। **Argument** থাকে মেথড কলের সময়; এটা আসল মান, যা পাঠানো হয়।

### Field vs parameter vs local variable

| | Field | Parameter | Local variable |
|---|---|---|---|
| Declared | Inside the class, outside methods | In the method header | Inside a method body |
| Example | `double balance;` | `double amount` | `double interest = ...;` |
| Lives | As long as the object exists | While the method runs | While the method (or its block) runs |
| Default value? | Yes (`0`, `0.0`, `false`, `null`) | Gets the argument's value | **No**: you must give it a value before use |

> **বাংলায়:** **Field** ক্লাসের ভেতরে কিন্তু মেথডের বাইরে declare হয় এবং অবজেক্ট যতদিন আছে ততদিন থাকে; মান না দিলে ডিফল্ট মান পায়। **Parameter** মেথডের header-এ থাকে এবং কল করার সময় argument-এর মান পায়। **Local variable** মেথডের ভেতরে declare হয়, মেথড শেষ হলেই হারিয়ে যায়, আর এর কোনো ডিফল্ট মান নেই: ব্যবহারের আগে মান দিতেই হবে।

### Static method vs instance method

| | Static method | Instance method |
|---|---|---|
| Keyword | `static` | no `static` |
| Belongs to | The class | Each object |
| How to call | `ClassName.method()`, or just `method()` inside the same class | `objectName.method()` |
| Can use the object's fields? | No | Yes |
| Example | `Math.max(3, 7)`, `Practice.addVat(500)` | `rahimAccount.deposit(500)` |
| Use it when | The job needs only the parameters (a calculation) | The job needs an object's data |

> **বাংলায়:** **Static মেথড** ক্লাসের নিজস্ব; ক্লাসের নাম দিয়ে কল করা হয় এবং অবজেক্টের ফিল্ড ব্যবহার করতে পারে না, যেমন `Math.max(3, 7)`। শুধু parameter দিয়ে কাজ সারা গেলে (যেমন একটি হিসাব) static মেথড ঠিক আছে। **Instance মেথড** প্রতিটি অবজেক্টের; অবজেক্টের নাম দিয়ে কল করা হয় এবং সেই অবজেক্টের ফিল্ড ব্যবহার করে, যেমন `rahimAccount.deposit(500)`। কাজের জন্য অবজেক্টের তথ্য লাগলে instance মেথড লাগবে।

### Which pairs are valid overloads?

| Method A | Method B | Valid overload? | Why |
|---|---|---|---|
| `deposit(double)` | `deposit(double, String)` | ✓ Yes | Different number of parameters |
| `addItem(String, double)` | `addItem(String, int)` | ✓ Yes | Different parameter types |
| `send(String, int)` | `send(int, String)` | ✓ Yes | Different order of types |
| `getBalance()` returning `double` | `getBalance()` returning `int` | ✗ No | Only the return type differs |
| `deposit(double amount)` | `deposit(double money)` | ✗ No | Only the parameter **names** differ |

> **বাংলায়:** Overloading বৈধ হতে হলে parameter list আলাদা হতে হবে: parameter-এর সংখ্যা, টাইপ, অথবা টাইপের ক্রম। শুধু return type আলাদা হলে, বা শুধু parameter-এর নাম আলাদা হলে, জাভার কাছে দুটো মেথড একই, তাই compile error হয়।

---

## 9. How to run

The main example now uses **two files**: `Main.java` and `BankAccount.java`. Since Java 22, `java Main.java` finds and compiles the other `.java` files in the same folder automatically, so one command is enough. (You have Java 25.)

```bash
cd "/home/saimon/Java Programming/OOP by Java/02-OOP-Basics/04-Methods"

java Main.java         # runs the main example (BankAccount.java is compiled automatically)
java Practice.java     # runs the five practice examples

# The classic two steps also work:
javac Main.java BankAccount.java   # creates Main.class and BankAccount.class
java Main
```

The two-step way leaves `.class` files in the folder. They're harmless, and you can delete them at any time.

**In VS Code:** open `Main.java` and click the small **Run** link above `public static void main`.

> **বাংলায়:** মূল উদাহরণে এখন **দুটি ফাইল**: `Main.java` আর `BankAccount.java`। Java 22 থেকে `java Main.java` একই ফোল্ডারের অন্য `.java` ফাইলগুলো নিজেই খুঁজে কম্পাইল করে নেয়, তাই একটা কমান্ডই যথেষ্ট (তোমার আছে Java 25)। পুরোনো নিয়মে দুই ধাপেও চালাতে পারো: আগে `javac Main.java BankAccount.java`, তারপর `java Main`। এতে ফোল্ডারে `.class` ফাইল তৈরি হয়; এগুলো ক্ষতিকর নয়, চাইলে মুছে ফেলতে পারো। VS Code-এ `main` মেথডের ওপরে **Run** লেখায় ক্লিক করলেও চলবে।

---

## 10. Looking ahead

- **Constructors (05-Constructors).** Look at STEP 1 of `Main.java`: four lines to set up each account, and nothing stops you from forgetting one. A constructor sets up an object in a single line: `new BankAccount("Rahim Uddin", 1001, 5000.0)`.
- **Encapsulation (03-Four-Pillars/01-Encapsulation).** Our `withdraw()` protects the balance, but `Main` can still skip it and write `rahimAccount.balance = -999;`. Encapsulation makes fields `private`, so methods like `deposit()`, `withdraw()` and `getBalance()` become the **only** way in.
- **Polymorphism (03-Four-Pillars/03-Polymorphism).** Method overloading is one form of polymorphism ("one name, many forms"). You'll meet it again there.

> **বাংলায়:** **Constructor (05-Constructors):** `Main.java`-এর STEP 1 দেখো: প্রতিটি অ্যাকাউন্ট সাজাতে চার লাইন লেগেছে, আর একটা ভুলে গেলে কেউ আটকাবে না। Constructor এক লাইনেই অবজেক্ট সাজিয়ে দেয়: `new BankAccount("Rahim Uddin", 1001, 5000.0)`। **Encapsulation (03-Four-Pillars/01-Encapsulation):** আমাদের `withdraw()` ব্যালেন্স রক্ষা করে, কিন্তু `Main` চাইলে মেথড এড়িয়ে সরাসরি `rahimAccount.balance = -999;` লিখতে পারে। Encapsulation ফিল্ডগুলোকে `private` করে দেয়, ফলে `deposit()`, `withdraw()`, `getBalance()`-এর মতো মেথডই হয়ে ওঠে ভেতরে ঢোকার **একমাত্র** পথ। **Polymorphism:** Method overloading হলো polymorphism-এর ("এক নাম, অনেক রূপ") একটি ধরন; সেখানে আবার দেখা হবে।

---

## 11. Quick revision notes

- A **method** is a named block of code inside a class that performs a task. Fields = what an object knows; methods = what it does.
- An **instance method** (no `static`) is called on an object (`acc.deposit(500)`) and works with **that object's** fields.
- Header: **return type**, **name**, **(parameters)**. Signature = name + parameter types.
- **Parameter** = variable in the header; **argument** = value in the call. They must match in number, type and order.
- `void` = returns nothing. Any other return type = must `return` a value of that type on **every** path.
- `return` sends a value back **and ends the method**. Printing is **not** returning.
- Same method, different objects → each call changes only the object before the dot.
- A method can call another method of the same object by name alone: `deposit(interest);`
- Put **validation** inside methods (e.g. `withdraw` refuses an overdraft) so the rule is written once.
- **Overloading** = same name, different parameter list (number, type or order). Return type alone doesn't count. `println` is overloaded.
- **Static** methods belong to the class (`Math.max`); **instance** methods need an object.
- Name methods with camelCase verbs: `checkHealth()`, not `check_health()`.

**Exam tip:** short definitions you can write:
- *Method:* "A method is a block of code inside a class that defines the behaviour of objects and runs when it is called."
- *Method overloading:* "Defining multiple methods with the same name in the same class but with different parameter lists."
- *Parameter vs argument:* "A parameter is the variable in the method definition; an argument is the actual value passed when calling the method."

> **বাংলায়:** পরীক্ষার আগের রাতে এই পয়েন্টগুলো আবার পড়ে নাও। মূল কথা: মেথড হলো অবজেক্টের আচরণ; instance মেথড অবজেক্টের ওপর কল হয় এবং সেই অবজেক্টের ফিল্ড নিয়ে কাজ করে; parameter থাকে header-এ, argument থাকে কলে; `void` কিছু ফেরত দেয় না, অন্য return type হলে প্রতিটি পথে `return` লাগবে; প্রিন্ট করা আর return করা এক নয়; overloading মানে একই নাম কিন্তু আলাদা parameter list, শুধু return type আলাদা হলে চলবে না। **Exam tip:** ওপরের তিনটি সংজ্ঞা (method, method overloading, parameter vs argument) মুখস্থ না করে বুঝে নিজের ভাষায় লেখার অভ্যাস করো, আর সাথে একটা ছোট কোড উদাহরণ দিলে পূর্ণ নম্বর পাওয়া সহজ হয়।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Tell me when you're done, and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
