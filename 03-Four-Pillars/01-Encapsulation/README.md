# 01 · Encapsulation

**Roadmap:** 02-OOP-Basics / 05-Constructors → **01-Encapsulation** → 02-Inheritance → 03-Polymorphism → 04-Abstraction

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: a bank account that protects its balance |
| `BankAccount.java` | The class used by `Main.java` |
| `Practice.java` | Five more examples: your student lab, product stock, social media account, course seats, access modifiers |
| `Student.java`, `Product.java`, `UserAccount.java`, `Course.java`, `AccessDemo.java` | The classes used by `Practice.java` |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need encapsulation?

Look at this class. It works, but it has a dangerous problem:

```java
public class BankAccount {
    double balance;            // no protection at all
}
```

```java
// anywhere else in the program:
account.balance = -5000;       // compiles and runs! Nobody stops it.
```

A bank balance must **never** become -5000 just because some line of code said so. But when a field is open to everyone, any class, any teammate, or any bug can put an object into an impossible state: a negative balance, a CGPA of 7.5, a product with -3 items in stock.

You already saw this in your encapsulation lab: `s1.name = "Sifat";` worked from `Encapsulation.java` because `name` was not private. If `cgpa` had not been private, `s1.cgpa = 7.5;` would have worked too.

**Encapsulation** fixes this: the class locks its own data away and decides which changes are allowed.

> **বাংলায়:** ওপরের ক্লাসে `balance` কোনোভাবে সুরক্ষিত নয়, তাই প্রোগ্রামের যেকোনো জায়গা থেকে `account.balance = -5000;` লেখা যায়, আর জাভা কোনো আপত্তি করে না। অথচ ব্যাংক ব্যালেন্স কখনোই এভাবে -5000 হতে পারে না। field সবার জন্য খোলা থাকলে যেকোনো ক্লাস, যেকোনো টিমমেট বা একটা ছোট bug অবজেক্টকে অসম্ভব অবস্থায় ফেলে দিতে পারে: negative ব্যালেন্স, 7.5 CGPA, বা স্টকে -3টি পণ্য। তোমার ল্যাবেও দেখেছ: `name` private ছিল না বলে `Encapsulation.java` থেকে সরাসরি `s1.name = "Sifat";` লেখা গেছে। `cgpa` private না হলে `s1.cgpa = 7.5;`-ও চলে যেত। **Encapsulation** এই সমস্যার সমাধান: ক্লাস নিজের ডেটা তালাবদ্ধ করে রাখে, আর কোন পরিবর্তন চলবে তা নিজেই ঠিক করে।

---

## 2. A real-world example: your bank and its ATM

You never walk into the bank's vault and rewrite the numbers in its ledger yourself. Instead:

- You go to the **counter or the ATM** and make a request: *"deposit 5000"*, *"withdraw 1500"*.
- The bank **checks** the request first: Is the PIN correct? Is the amount positive? Is there enough money?
- Only then does it change your balance.
- You can **see** your balance in the app, but you can't **type in** a new balance.
- You can **change** your PIN, but the bank will never **show** it to you.

| In the real bank | In Java |
|---|---|
| The vault and the ledger | `private` fields such as `balance` |
| The counter and the ATM | `public` methods such as `deposit()` and `withdraw()` |
| Checking your balance in the app | A getter: `getBalance()` |
| The bank's rules (correct PIN, enough money) | Validation (`if` checks) inside the methods |
| A PIN you can change but never see | A write-only field |

> **বাংলায়:** তুমি কখনো নিজে ব্যাংকের ভল্টে ঢুকে খাতার হিসাব বদলে দাও না। তুমি কাউন্টারে বা ATM-এ গিয়ে অনুরোধ করো: "৫০০০ টাকা জমা দেব", "১৫০০ টাকা তুলব"। ব্যাংক আগে যাচাই করে: PIN ঠিক আছে কি না, টাকার পরিমাণ positive কি না, অ্যাকাউন্টে যথেষ্ট টাকা আছে কি না। সব ঠিক থাকলে তবেই ব্যালেন্স বদলায়। অ্যাপে তুমি ব্যালেন্স **দেখতে** পারো, কিন্তু নিজে নতুন ব্যালেন্স **লিখে** দিতে পারো না। PIN তুমি **বদলাতে** পারো, কিন্তু ব্যাংক কখনো সেটা তোমাকে **দেখায়** না। জাভাতে ভল্ট হলো `private` field, কাউন্টার বা ATM হলো `public` method, আর ব্যাংকের নিয়মগুলো হলো method-এর ভেতরের `if` দিয়ে করা validation।

---

## 3. What is encapsulation?

**Encapsulation** means keeping an object's **data** (fields) and the **methods** that work on that data together in one class, and **hiding the data** from the outside, so it can only be read or changed through the class's own methods.

Think of a medicine **capsule**: the powder inside is wrapped in a shell. You can't touch the powder directly; you only use the capsule as a whole.

In practice, encapsulation is a simple three-step recipe:

1. Make the fields **`private`**.
2. Add **public getters** for the data others may **read**.
3. Add **public setters** (or better, meaningful methods like `deposit()`) for the data others may **change**, and **validate** every change inside them.

> **বাংলায়:** **Encapsulation** মানে অবজেক্টের **ডেটা** (field) আর সেই ডেটা নিয়ে কাজ করা **method**-গুলো একই ক্লাসে একসাথে রাখা, এবং ডেটাকে বাইরে থেকে **লুকিয়ে** রাখা, যাতে শুধু ক্লাসের নিজের method দিয়েই ডেটা পড়া বা বদলানো যায়। ওষুধের **ক্যাপসুলের** কথা ভাবো: ভেতরের পাউডার একটা খোসায় মোড়ানো, তুমি পাউডার সরাসরি ধরো না, পুরো ক্যাপসুলটা ব্যবহার করো। বাস্তবে encapsulation তিন ধাপের একটা রেসিপি: (১) field-গুলো `private` করো, (২) যে ডেটা অন্যরা **পড়তে** পারবে তার জন্য public getter দাও, (৩) যে ডেটা অন্যরা **বদলাতে** পারবে তার জন্য public setter (অথবা `deposit()`-এর মতো অর্থবহ method) দাও, আর ভেতরে প্রতিটি পরিবর্তন যাচাই (validate) করো।

---

## 4. How encapsulation works

### 4.1 `private` fields: lock the data

```java
public class BankAccount {
    private double balance;     // only code inside BankAccount can use this
}
```

```java
// in Main.java
account.balance = -5000;        // error: balance has private access in BankAccount
```

`private` means: *visible only inside this class's own `{ }`*. Methods **inside** `BankAccount` can read and change `balance` freely. Code **outside** the class can't even read it.

> **বাংলায়:** `private` মানে: শুধু এই ক্লাসের নিজের `{ }`-এর ভেতর থেকে দেখা যাবে। `BankAccount`-এর **ভেতরের** method-গুলো `balance` ইচ্ছেমতো পড়তে ও বদলাতে পারে, কিন্তু ক্লাসের **বাইরের** কোড (যেমন `Main`) এটা পড়তেও পারে না। চেষ্টা করলে কম্পাইলার error দেয়।

### 4.2 Getters: give read access

```java
public double getBalance() {
    return balance;             // hand out a copy of the value
}
```

```java
System.out.println(account.getBalance());   // reading is allowed
```

**Naming:** `get` + the field name with a capital first letter: `getBalance()`, `getName()`, `getCgpa()`. For a `boolean`, use `is`: `isActive()`, `isInStock()`. The return type must match the field's type.

> **বাংলায়:** getter হলো field-এর মান **পড়ার** জন্য একটি public method। নামের নিয়ম: `get` + field-এর নাম, প্রথম অক্ষর বড় হাতের, যেমন `getBalance()`, `getName()`, `getCgpa()`। `boolean` হলে `is` দিয়ে শুরু করো: `isActive()`, `isInStock()`। getter-এর return type অবশ্যই field-এর টাইপের সাথে মিলতে হবে।

### 4.3 Setters with validation: give controlled write access

```java
public void setCgpa(double cgpa) {
    if (cgpa < 0.0 || cgpa > 4.0) {
        System.out.println("Invalid CGPA " + cgpa);
        return;                 // reject: stop here, the old value stays
    }
    this.cgpa = cgpa;           // accept: this.cgpa = field, cgpa = parameter
}
```

A setter is the **gatekeeper**: it checks the new value and only stores it if it makes sense. Two things to notice:

- `return;` in a `void` method means *"stop the method right here"*. The line that stores the value is never reached.
- `this.cgpa = cgpa;` works exactly like in constructors: `this.cgpa` is the field, plain `cgpa` is the parameter.

> **বাংলায়:** setter হলো **দারোয়ান**: নতুন মানটা যাচাই করে, ঠিক থাকলে তবেই field-এ রাখে। দুটো জিনিস খেয়াল করো। `void` method-এর ভেতরে `return;` মানে "এখানেই method থামাও", ফলে মান রাখার লাইন পর্যন্ত আর যাওয়াই হয় না, পুরোনো মান থেকে যায়। আর `this.cgpa = cgpa;` ঠিক constructor-এর মতোই কাজ করে: `this.cgpa` হলো field, শুধু `cgpa` হলো parameter।

### 4.4 Even better: methods named after real actions

Not every field needs a setter. A real bank never "sets" your balance; it records **deposits** and **withdrawals**. So `BankAccount` has **no** `setBalance()` at all:

```java
public void deposit(double amount) {
    if (amount <= 0) {
        System.out.println("Deposit rejected: amount must be positive.");
        return;
    }
    balance = balance + amount;   // the ONLY way balance can grow
}
```

Methods like `deposit()`, `withdraw()`, `sell()`, `enroll()` describe **what is allowed to happen**, and each one can enforce its own rules.

> **বাংলায়:** প্রতিটি field-এর জন্য setter লাগবেই, এমন না। বাস্তবে ব্যাংক কখনো তোমার ব্যালেন্স "set" করে না; সে **জমা** আর **উত্তোলন** হিসাব রাখে। তাই `BankAccount`-এ `setBalance()` নেই-ই। `deposit()`, `withdraw()`, `sell()`, `enroll()`-এর মতো method নাম দেখেই বোঝা যায় **কী ঘটতে পারবে**, আর প্রতিটি method নিজের নিয়ম নিজেই প্রয়োগ করে।

### 4.5 Read-only, write-only and read-write fields

By choosing which getters and setters to write, **you** decide what the outside world may do with each field:

| Kind of field | Getter? | Setter or change method? | Examples in this folder |
|---|---|---|---|
| **Read-write** | Yes | Yes (with validation) | `holderName`, `cgpa`, `price` |
| **Read-only** | Yes | No, set once in the constructor | `accountNumber`, student `id`, `username` |
| **Write-only** | No | Yes | `pin`, `password` |
| **Read-only, changed by actions** | Yes | No setter, but action methods | `balance` (`deposit`/`withdraw`), `stock` (`sell`/`restock`), `followers` |

```java
private String pin;                                    // write-only:
public void changePin(String oldPin, String newPin)    // you can change it...
// ...but there is no getPin(), so nobody can ever read it
```

A getter doesn't even need a matching field. `getAvailableSeats()` in `Course.java` **calculates** its answer (`maxSeats - enrolledCount`), and `isInStock()` in `Product.java` returns `stock > 0`. These are called **computed getters**.

> **বাংলায়:** কোন getter আর কোন setter লিখবে, সেটা বেছে নিয়েই **তুমি** ঠিক করো বাইরের কোড প্রতিটি field নিয়ে কী করতে পারবে। **Read-write**: getter আর setter দুটোই আছে (যেমন নাম, CGPA)। **Read-only**: শুধু getter, মান একবার constructor-এ বসে যায় (যেমন অ্যাকাউন্ট নম্বর, স্টুডেন্ট আইডি)। **Write-only**: বদলানো যায় কিন্তু পড়া যায় না, কোনো getter নেই (যেমন PIN, password)। আর কিছু field বাইরে থেকে শুধু পড়া যায়, কিন্তু বদলায় নির্দিষ্ট কাজের মাধ্যমে (যেমন `deposit()`/`withdraw()` দিয়ে `balance`)। getter-এর পেছনে আলাদা field থাকতেই হবে, এমনও না: `getAvailableSeats()` উত্তরটা হিসাব করে দেয় (`maxSeats - enrolledCount`)। এগুলোকে **computed getter** বলে।

### 4.6 Access modifiers: who can see what?

`private` and `public` are two of Java's four **access levels**:

| Modifier | Same class | Same package | Subclass in another package | Everywhere |
|---|---|---|---|---|
| `private` | ✓ | ✗ | ✗ | ✗ |
| *(default: no keyword)* | ✓ | ✓ | ✗ | ✗ |
| `protected` | ✓ | ✓ | ✓ | ✗ |
| `public` | ✓ | ✓ | ✓ | ✓ |

- **Default** (also called *package-private*) is what you get when you write **no** modifier, like `String name;` in your lab.
- A **package** is a group of related classes (a folder with a `package` line at the top of each file). You'll create packages later in the course.
- **Subclass** means a child class (next topic: Inheritance).

**Important note for this course:** none of our files has a `package` line, so every class in a folder belongs to the same **default package**. That means **default and `protected` behave exactly like "same package" here**: `Practice.java` can see them both (Example 5 shows this). To see the full difference between default, `protected` and `public`, you need classes in **different packages**, which we'll do later. For now, learn the table and use the professional rule:

> **Fields `private`. Methods that other classes need `public`. Helper methods `private`.**

> **বাংলায়:** জাভায় চারটি access level আছে: `private` (শুধু নিজের ক্লাস), default (কোনো keyword না লিখলে; একই package-এর সব ক্লাস), `protected` (একই package + অন্য package-এর subclass), আর `public` (সবাই, সব জায়গা থেকে)। তোমার ল্যাবের `String name;`-এ কোনো modifier ছিল না, তাই সেটা ছিল default। **Package** হলো সম্পর্কিত ক্লাসগুলোর একটা দল (একটা ফোল্ডার, যার প্রতিটি ফাইলের শুরুতে `package` লাইন থাকে); package পরে শিখবে। **Subclass** মানে child class, যা পরের টপিক Inheritance-এ আসছে।
>
> **এই কোর্সের জন্য গুরুত্বপূর্ণ:** আমাদের কোনো ফাইলে `package` লাইন নেই, তাই একটা ফোল্ডারের সব ক্লাস একই **default package**-এ থাকে। ফলে এখানে default আর `protected` দুটোই "একই package"-এর মতো আচরণ করে: `Practice.java` দুটোকেই দেখতে পায় (Example 5-এ দেখবে)। default, `protected` আর `public`-এর পুরো পার্থক্য দেখতে হলে **আলাদা package**-এ ক্লাস রাখতে হয়, সেটা পরে করব। আপাতত টেবিলটা মুখস্থ রাখো আর পেশাদার নিয়মটা মানো: **field `private`, অন্য ক্লাসের দরকারি method `public`, ভেতরের helper method `private`।**

### 4.7 Private helper methods

Methods can be `private` too. In `BankAccount`, only the class itself needs to check a PIN, so the helper is private:

```java
private boolean isPinCorrect(String enteredPin) {
    return pin.equals(enteredPin);    // compare text with equals(), not ==
}
```

```java
account.isPinCorrect("4321");   // error: isPinCorrect(String) has private access in BankAccount
```

> **বাংলায়:** method-ও `private` হতে পারে। `BankAccount`-এ PIN যাচাই করার দরকার শুধু ক্লাসের নিজের, তাই `isPinCorrect()` private। বাইরে থেকে ডাকলে কম্পাইলার error দেয়। খেয়াল করো, দুটো `String` (লেখা) তুলনা করতে `equals()` ব্যবহার করতে হয়, `==` নয়।

---

## 5. The code: `Main.java` and `BankAccount.java`, line by line

Open `BankAccount.java` and `Main.java` next to this file. Here is what each important line does.

---

```java
private String accountNumber;   // read-only
private String holderName;      // read-write
private double balance;         // read-only from outside
private String pin;             // write-only
```

All four fields are `private`. The comments record a **design decision** for each one: what the outside world may do with it. The getters and setters below follow those decisions.

> **বাংলায়:** চারটি field-ই `private`। পাশের কমেন্টগুলোতে প্রতিটি field-এর জন্য একটা **ডিজাইনের সিদ্ধান্ত** লেখা আছে: বাইরের কোড এটা নিয়ে কী করতে পারবে। নিচের getter আর setter-গুলো সেই সিদ্ধান্ত মেনেই লেখা।

---

```java
public BankAccount(String accountNumber, String holderName, String pin) {
    this.accountNumber = accountNumber;
    this.holderName = holderName;
    this.pin = pin;
    this.balance = 0.0;
}
```

The constructor is the **only** place where `accountNumber` gets a value, which is what makes it read-only. There's no `balance` parameter: every new account starts at `0.0`, and money can only come in through `deposit()`.

> **বাংলায়:** `accountNumber` মান পায় শুধু এই constructor-এ, আর কোথাও বদলানোর উপায় নেই। এ কারণেই এটা read-only। খেয়াল করো, `balance`-এর কোনো parameter নেই: প্রতিটি নতুন অ্যাকাউন্ট `0.0` দিয়ে শুরু হয়, টাকা ঢোকার একমাত্র পথ `deposit()`।

---

```java
public double getBalance() {
    return balance;
}
```

A getter: it lets other classes **read** the balance. Because it returns the value (a copy), the caller can't use it to change the field.

> **বাংলায়:** এটা getter: অন্য ক্লাসকে ব্যালেন্স **পড়তে** দেয়। এটা মানের একটা কপি ফেরত দেয়, তাই যে ডাকছে সে এটা দিয়ে field বদলাতে পারে না।

---

```java
// Notice: there is NO getPin(). The PIN is write-only.
// Notice: there is NO setBalance(). Nobody can just "set" a balance.
```

What you **don't** write matters as much as what you do. Leaving out `getPin()` makes the PIN unreadable; leaving out `setBalance()` forces every balance change through `deposit()` and `withdraw()`.

> **বাংলায়:** কী লেখো না, সেটাও কী লেখো তার মতোই গুরুত্বপূর্ণ। `getPin()` না লেখায় PIN কেউ পড়তে পারে না; `setBalance()` না লেখায় ব্যালেন্সের প্রতিটি পরিবর্তন `deposit()` আর `withdraw()` দিয়েই হতে বাধ্য।

---

```java
public void setHolderName(String holderName) {
    if (holderName == null || holderName.isBlank()) {
        System.out.println("Name change rejected: name cannot be empty.");
        return;
    }
    this.holderName = holderName;
    ...
}
```

A setter with validation. `isBlank()` is `true` for `""` or a string of only spaces. If the name is bad, `return;` ends the method early and the old name stays.

> **বাংলায়:** validation-সহ setter। স্ট্রিং খালি (`""`) হলে বা শুধু স্পেস থাকলে `isBlank()` `true` দেয়। নাম ঠিক না হলে `return;` method-টা আগেই থামিয়ে দেয়, পুরোনো নামই থেকে যায়।

---

```java
public void deposit(double amount) {
    if (amount <= 0) {
        System.out.println("Deposit rejected: amount must be positive (got " + amount + ").");
        return;
    }
    balance = balance + amount;
    ...
}
```

**The most important method in this lesson.** This is the gate that stops `-5000`. Because `balance` is private and this is the only method that adds to it, there is **no way** for any other class to put a negative deposit into the account.

> **বাংলায়:** **এই টপিকের সবচেয়ে গুরুত্বপূর্ণ method।** এই গেটটাই `-5000` আটকায়। `balance` private, আর এতে টাকা যোগ করার একমাত্র method এটাই। ফলে অন্য কোনো ক্লাসের পক্ষে negative টাকা জমা দেওয়ার **কোনো উপায়ই নেই**।

---

```java
public void withdraw(double amount, String enteredPin) {
    if (!isPinCorrect(enteredPin)) { ... return; }
    if (amount <= 0)               { ... return; }
    if (amount > balance)          { ... return; }
    balance = balance - amount;
    ...
}
```

Three checks in a row, each one able to reject the request: wrong PIN, nonsense amount, not enough money. Only a request that passes **all three** reaches the line that changes `balance`. `!` means "not", so `!isPinCorrect(enteredPin)` reads *"if the PIN is not correct"*.

> **বাংলায়:** পরপর তিনটি যাচাই, প্রতিটিই অনুরোধ বাতিল করতে পারে: ভুল PIN, অর্থহীন পরিমাণ, অথবা যথেষ্ট টাকা নেই। তিনটি পরীক্ষাই পার হলে তবেই `balance` বদলানোর লাইনে পৌঁছানো যায়। `!` মানে "না", তাই `!isPinCorrect(enteredPin)` পড়বে "PIN যদি সঠিক না হয়"।

---

```java
private boolean isPinCorrect(String enteredPin) {
    return pin.equals(enteredPin);
}
```

A **private helper**. `withdraw()` and `changePin()` both need to check the PIN, so the check lives in one method. It's private because no other class needs it, and it never reveals the PIN: it only answers `true` or `false`.

> **বাংলায়:** এটা একটা **private helper**। `withdraw()` আর `changePin()` দুটোরই PIN যাচাই করা লাগে, তাই কাজটা এক জায়গায় রাখা হয়েছে। অন্য কোনো ক্লাসের এটা দরকার নেই বলে private। আর এটা কখনো PIN দেখায় না, শুধু `true` বা `false` উত্তর দেয়।

---

```java
BankAccount account = new BankAccount("AC-1001", "Rahim Uddin", "4321");
```

In `Main.java`: create the object. The constructor fills the private fields; `Main` never touches them directly.

> **বাংলায়:** `Main.java`-তে অবজেক্ট তৈরি হচ্ছে। private field-গুলো constructor ভরে দেয়; `Main` কখনো সেগুলো সরাসরি ছোঁয় না।

---

```java
account.deposit(5000);       // valid
account.deposit(-5000);      // invalid: rejected, balance unchanged
```

`Main` **asks** the object to deposit; the object **decides**. The second call is refused, and the balance stays `5000.0`.

> **বাংলায়:** `Main` অবজেক্টকে টাকা জমা দিতে **অনুরোধ** করে, আর সিদ্ধান্ত নেয় অবজেক্ট **নিজে**। দ্বিতীয় অনুরোধটা বাতিল হয়, ব্যালেন্স `5000.0`-ই থাকে।

---

```java
// account.balance = -5000;     // error: balance has private access in BankAccount
```

The line from section 1, now impossible. If you remove the `//`, the program won't even compile. Try it, read the error, then put the `//` back.

> **বাংলায়:** ১ নম্বর অংশের সেই বিপজ্জনক লাইন, যা এখন অসম্ভব। সামনের `//` মুছে দিলে প্রোগ্রাম কম্পাইলই হবে না। একবার চেষ্টা করে error-টা পড়ো, তারপর `//` আবার বসিয়ে দাও।

---

## 6. Expected output

**`java Main.java`**

```
=== Account Opened ===
Account No.  : AC-1001
Holder       : Rahim Uddin
Balance      : 0.0

=== Deposits ===
Deposited 5000.0 Tk. New balance: 5000.0
Deposit rejected: amount must be positive (got -5000.0).

=== Withdrawals ===
Withdrawal rejected: wrong PIN.
Withdrawal rejected: not enough balance (balance 5000.0, asked 9000.0).
Withdrew 1500.0 Tk. New balance: 3500.0

=== Name Change ===
Name change rejected: name cannot be empty.
Name changed to: Rahim Uddin Ahmed

=== PIN Change ===
PIN change rejected: old PIN is wrong.
PIN change rejected: new PIN must have exactly 4 digits.
PIN changed successfully.
Withdrawal rejected: wrong PIN.
Withdrew 500.0 Tk. New balance: 3000.0

=== Summary ===
Account No.  : AC-1001
Holder       : Rahim Uddin Ahmed
Final balance: 3000.0
```

**`java Practice.java`**

```
=== Example 1: Student Record (your lab, improved) ===
Name: Sifat | ID: 261010159 | CGPA: 3.65
Invalid CGPA 5.2 for Sifat. It must be between 0.0 and 4.0.
Name: Sifat Hasan | ID: 261010159 | CGPA: 3.8
Invalid CGPA -1.0 for Nusrat. It must be between 0.0 and 4.0.
Name: Nusrat | ID: 261010160 | CGPA: 0.0
Read-only ID: 261010160

=== Example 2: Product Stock ===
Sold 3 x Walton Phone. Stock left: 2
Sale rejected: only 2 Walton Phone left in stock.
Sale rejected: quantity must be at least 1.
Restocked 10 x Walton Phone. Stock now: 12
Price rejected for Walton Phone: price must be more than 0.
Walton Phone | Price: 14999.0 | Stock: 12 | In stock: true

=== Example 3: Social Media Account ===
@tasnim_codes has 2 followers
Login with 'hello123'  : false
Login with 'dhaka2025' : true
Password change rejected: use at least 8 characters.
Password changed for @tasnim_codes.
Old password works now? false

=== Example 4: Course Enrollment ===
Arif enrolled in CSE-1201.
Mitu enrolled in CSE-1201.
Jamal could not enroll: CSE-1201 is full.
Arif dropped CSE-1201.
Jamal enrolled in CSE-1201.
CSE-1201: 2 enrolled, 0 seat(s) free

=== Example 5: Access Modifiers ===
public    -> every class, everywhere
protected -> same package + subclasses
default   -> any class in the same package
private   -> only AccessDemo itself
```

**Things that might surprise you:**

- **`deposit(5000)` prints `5000.0`.** The parameter is a `double`, so Java automatically turns the `int` `5000` into `5000.0`.
- **The withdrawal of 9000 is rejected, not the account emptied.** The method checks `amount > balance` *before* subtracting.
- **After the PIN change, `"4321"` fails.** The field now holds `"2468"`, and there's no way to read the PIN to find that out: only to test a guess.
- **`Nusrat`'s CGPA is `0.0`.** Her constructor called `setCgpa(-1.0)`, which rejected the value, so `cgpa` kept the default value of a `double` field: `0.0`. Reusing the setter inside the constructor means even a brand-new object is validated.
- **`3.80` prints as `3.8`.** As you saw in Variables, Java drops trailing zeros when printing a `double`.

> **বাংলায়:** কিছু জিনিস অবাক করতে পারে। `deposit(5000)` প্রিন্ট করে `5000.0`, কারণ parameter-টা `double`, তাই জাভা `int` `5000`-কে নিজে থেকেই `5000.0` বানিয়ে নেয়। ৯০০০ টাকা তোলার অনুরোধ বাতিল হয়, কারণ টাকা কাটার **আগেই** `amount > balance` যাচাই হয়। PIN বদলানোর পর `"4321"` আর কাজ করে না; নতুন PIN কী, সেটা পড়ার কোনো উপায় নেই, শুধু অনুমান করে যাচাই করা যায়। `Nusrat`-এর CGPA `0.0`, কারণ তার constructor `setCgpa(-1.0)` ডেকেছিল, setter মানটা বাতিল করেছে, তাই `cgpa`-তে `double` field-এর default মান `0.0` থেকে গেছে। constructor-এর ভেতরে setter ব্যবহার করলে একদম নতুন অবজেক্টও যাচাই হয়ে তৈরি হয়। আর Variables টপিকের মতোই, `3.80` প্রিন্ট হয় `3.8` হিসেবে।

---

## 7. Common mistakes and how to fix them

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | Using a private field from another class: `account.balance = -5000;` | `balance has private access in BankAccount` | Use the class's methods: `account.deposit(...)`, `account.getBalance()` |
| 2 | Calling a setter that was deliberately left out: `account.setBalance(100);` | `cannot find symbol` … `symbol: method setBalance(int)` | The field is read-only by design: use `deposit()` / `withdraw()` |
| 3 | Forgetting the `()` on a getter: `println(account.getBalance);` | `cannot find symbol` … `symbol: variable getBalance` | A getter is a method: `account.getBalance()` |
| 4 | Wrong capital letters in a method name: `s1.getCGPA()` when the method is `getCgpa()` | `cannot find symbol` … `symbol: method getCGPA()` | Use exactly the spelling in the class |
| 5 | A getter declared `void`: `public void getBalance() { return balance; }` | `incompatible types: unexpected return value` | The return type must match the field: `public double getBalance()` |
| 6 | A getter that forgets to return: `public double getBalance() { }` | `missing return statement` | Add `return balance;` |
| 7 | Setter without `this`: `cgpa = cgpa;` | **No error!** The field is never changed, and the getter keeps returning `0.0` | `this.cgpa = cgpa;` |
| 8 | Validation without `return;` or `else`: it prints "Invalid" and then saves the bad value anyway | **No error** (a logic bug) | Add `return;` after the message, or put the saving line in an `else` |
| 9 | Calling a private helper from outside: `account.isPinCorrect("4321");` | `isPinCorrect(String) has private access in BankAccount` | It's internal to the class; use the public methods |
| 10 | Making a top-level class private: `private class Wallet { … }` | `modifier private not allowed here` | A top-level class is `public` or default (no keyword) |

**Mistakes 7 and 8 are the dangerous ones**: the program compiles and runs, and only the *output* tells you something is wrong. Always test a setter with one valid and one invalid value.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: অন্য ক্লাস থেকে private field সরাসরি ব্যবহার করা; ইচ্ছা করে বাদ রাখা setter ডাকা (যেমন `setBalance()`); getter-এর শেষে `()` ভুলে যাওয়া; method-এর নামে বড়-ছোট হাতের অক্ষর না মেলা (`getCGPA` বনাম `getCgpa`); getter-কে `void` লেখা বা `return` ভুলে যাওয়া; private helper method বাইরে থেকে ডাকা; আর top-level ক্লাসকে `private` লেখা।
>
> **৭ আর ৮ নম্বর ভুল সবচেয়ে বিপজ্জনক**, কারণ কোনো error আসে না, প্রোগ্রাম ঠিকঠাক চলে, শুধু আউটপুট দেখে বোঝা যায় গোলমাল আছে। setter-এ `this` ছাড়া `cgpa = cgpa;` লিখলে parameter নিজেকেই নিজের মান দেয়, field বদলায় না। আর validation-এ "Invalid" প্রিন্ট করার পর `return;` বা `else` না দিলে ভুল মানটা তবুও সেভ হয়ে যায়। তাই প্রতিটি setter একটা সঠিক আর একটা ভুল মান দিয়ে পরীক্ষা করে দেখো।

---

## 8. Comparing similar ideas

### Public field vs private field with methods

| | `public double balance;` | `private double balance;` + methods |
|---|---|---|
| Who can change it? | Any class, any time | Only the class's own methods |
| Can it become `-5000`? | Yes | No: `deposit()`/`withdraw()` check every change |
| If the rules change later (e.g. a minimum balance of 500) | You must hunt down every line that writes `balance` | You change **one** method |

> **বাংলায়:** public field যেকোনো ক্লাস যেকোনো সময় বদলাতে পারে, তাই `-5000` হওয়া সম্ভব। private field শুধু ক্লাসের নিজের method বদলাতে পারে, আর সেগুলো প্রতিটি পরিবর্তন যাচাই করে। আরেকটা বড় সুবিধা: পরে নিয়ম বদলালে (ধরো, ন্যূনতম ব্যালেন্স ৫০০ টাকা রাখতে হবে) public field-এর বেলায় পুরো প্রোগ্রামে খুঁজে খুঁজে প্রতিটি লাইন ঠিক করতে হয়, কিন্তু encapsulation থাকলে শুধু **একটা** method বদলালেই হয়।

### Getter vs setter

| | Getter | Setter |
|---|---|---|
| Purpose | **Read** a value | **Change** a value |
| Name | `getX()` (or `isX()` for boolean) | `setX(...)` |
| Parameters | None | One: the new value |
| Return type | The field's type | Usually `void` |
| Contains validation? | Rarely | Usually: that's its main job |

> **বাংলায়:** getter মান **পড়ে**, কোনো parameter নেয় না, আর field-এর টাইপে মান ফেরত দেয়। setter মান **বদলায়**, নতুন মানটা parameter হিসেবে নেয়, সাধারণত `void` হয়, আর এর ভেতরেই validation থাকে।

### Constructor vs setter

| | Constructor | Setter |
|---|---|---|
| When does it run? | Once, when the object is created | Any time later, as often as needed |
| Good for | Values every object **must** start with; read-only fields | Values that may **change** later |
| Example | `accountNumber`, student `id` | `holderName`, `cgpa` |

> **বাংলায়:** constructor চলে শুধু একবার, অবজেক্ট তৈরির সময়; যে মান নিয়ে প্রতিটি অবজেক্টকে শুরু করতেই হবে, আর read-only field, সেগুলোর জন্য এটা উপযুক্ত। setter পরে যেকোনো সময়, যতবার দরকার ডাকা যায়; যে মান পরে বদলাতে পারে, তার জন্য এটা।

### Encapsulation vs data hiding

| Term | Meaning |
|---|---|
| **Data hiding** | Making fields `private` so outside code can't reach them |
| **Encapsulation** | The bigger idea: data **and** the methods that guard it live together in one class, and the class controls all access. Data hiding is one part of it. |

> **বাংলায়:** **Data hiding** মানে শুধু field-গুলো `private` করে বাইরে থেকে লুকিয়ে রাখা। **Encapsulation** আরও বড় ধারণা: ডেটা **আর** সেটা পাহারা দেওয়া method-গুলো একই ক্লাসে থাকে, এবং সব রকম access ক্লাস নিজে নিয়ন্ত্রণ করে। Data hiding হলো encapsulation-এর একটা অংশ।

### Your lab vs the improved version (`Student.java`)

| Your lab | Improved | Why |
|---|---|---|
| `class student` | `class Student` | Class names use PascalCase |
| Only `cgpa` is private | **All** fields are private | `s1.name = "Sifat"` should go through `setName()` too |
| `getCGPA()`, `setCGPA(double c)` | `getCgpa()`, `setCgpa(double cgpa)` | camelCase treats an abbreviation like a normal word; a meaningful parameter name with `this` |
| `setCGPA` accepts anything | `setCgpa` rejects values outside 0.0–4.0 | Without validation, a setter is just a public field with extra typing |
| `id` can be changed | `id` is read-only | A student ID should never change |

Both `getCGPA()` and `getCgpa()` compile; many teachers accept either. `getCgpa()` follows the standard Java naming convention, so we'll use it.

> **বাংলায়:** তোমার ল্যাবের ক্লাস আর উন্নত সংস্করণের পার্থক্য: ক্লাসের নাম PascalCase-এ `Student`; শুধু `cgpa` নয়, **সব** field private (তাই `s1.name = "Sifat"`-এর বদলে `setName()` ব্যবহার করতে হবে); method-এর নাম `getCgpa()`/`setCgpa(double cgpa)`, parameter-এর অর্থবহ নাম আর `this` সহ; setter এখন 0.0–4.0-এর বাইরের মান বাতিল করে (validation ছাড়া setter আসলে public field-এরই আরেক রূপ); আর আইডি read-only, কারণ স্টুডেন্ট আইডি কখনো বদলায় না। `getCGPA()` আর `getCgpa()` দুটোই কম্পাইল হয়, অনেক শিক্ষক দুটোই মেনে নেন। তবে জাভার standard naming convention মেনে আমরা `getCgpa()` লিখব।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/03-Four-Pillars/01-Encapsulation"

java Main.java        # runs Main; Java compiles BankAccount.java automatically
java Practice.java    # runs Practice; Java compiles Student.java, Product.java, ... automatically
```

Since Java 22, when you run `java Main.java`, Java also finds and compiles the **other `.java` files in the same folder** that `Main` uses. That's why each class can live in its own file, just like in your lab.

**The two-step way also works:**

```bash
javac *.java          # compile every .java file in the folder (creates .class files)
java Main             # run Main
```

If you use this way, remember to run `javac` again after every change, or `java Main` will run the **old** `.class` files. `java Main.java` always uses your latest code.

**In VS Code:** open the built-in terminal (**Terminal → New Terminal**) and type the same commands. If the editor underlines `BankAccount` in red with *"cannot be resolved to a type"*, or the **Run** button fails, that comes from how VS Code sets up loose Java files that live in different files of a folder, not from your code: `java Main.java` in the terminal still works.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। Java 22 থেকে `java Main.java` চালালে জাভা একই ফোল্ডারে থাকা অন্য যেসব `.java` ফাইল `Main` ব্যবহার করে (যেমন `BankAccount.java`), সেগুলোও নিজে থেকে খুঁজে কম্পাইল করে নেয়। এজন্যই তোমার ল্যাবের মতো প্রতিটি ক্লাস আলাদা ফাইলে রাখা যায়। দুই ধাপের পদ্ধতিও চলে: `javac *.java` দিয়ে সব ফাইল কম্পাইল করো, তারপর `java Main`। তবে এভাবে করলে প্রতিবার কোড বদলানোর পর আবার `javac` চালাতে হবে, নাহলে `java Main` **পুরোনো** `.class` ফাইল চালাবে। `java Main.java` সবসময় তোমার সর্বশেষ কোডই চালায়।
>
> VS Code-এ **Terminal → New Terminal** খুলে একই কমান্ডগুলো লেখো। এডিটর যদি `BankAccount`-এর নিচে লাল দাগ দিয়ে *"cannot be resolved to a type"* দেখায়, বা **Run** বাটন কাজ না করে, ঘাবড়ে যেও না: আলাদা আলাদা ফাইলে থাকা ক্লাসগুলো VS Code যেভাবে সাজায়, সমস্যাটা সেখান থেকে আসে, তোমার কোডে নয়। টার্মিনালে `java Main.java` ঠিকই চলবে।

---

## 10. Looking ahead

- **02-Inheritance:** a child class (`SavingsAccount extends Account`) **cannot** see its parent's `private` fields. You'll use getters, or the `protected` modifier from the table above.
- **03-Polymorphism and 04-Abstraction** build on the same idea as encapsulation: other code talks to an object through its **public methods**, without knowing (or caring) how it works inside.
- **04-Intermediate / 01-Static-and-Final:** the `final` keyword can make a field truly unchangeable once the constructor sets it, which is a stronger kind of read-only.
- From now on, **every class in this course has private fields**, with getters and setters only where they make sense.

> **বাংলায়:** পরের টপিক **Inheritance**-এ দেখবে, child class (যেমন `SavingsAccount extends Account`) তার parent-এর `private` field দেখতে পায় না; তখন getter অথবা ওপরের টেবিলের `protected` ব্যবহার করবে। **Polymorphism** আর **Abstraction**-ও একই ধারণার ওপর দাঁড়িয়ে: অন্য কোড অবজেক্টের সাথে কথা বলে তার **public method** দিয়ে, ভেতরে কীভাবে কাজ হচ্ছে তা না জেনেই। পরে **Static and Final** টপিকে `final` keyword শিখবে, যা দিয়ে constructor-এ একবার মান বসানোর পর field-কে একেবারে অপরিবর্তনীয় করা যায়, read-only-এর চেয়েও শক্ত সুরক্ষা। আর এখন থেকে এই কোর্সের **প্রতিটি ক্লাসের field হবে private**, getter আর setter থাকবে শুধু যেখানে দরকার।

---

## 11. Quick revision notes

- **Encapsulation** = data + the methods that guard it, in one class, with the data hidden.
- Recipe: fields `private` → public **getters** for reading → public **setters** or action methods for changing, **with validation**.
- `private` = visible only inside the same class. Outside access gives `… has private access in …`.
- Getter: `public double getBalance() { return balance; }`. Boolean getters start with `is`.
- Setter: check the value, `return;` if it's bad, otherwise `this.field = value;`.
- Not every field needs a setter. Prefer action methods like `deposit()`, `withdraw()`, `enroll()`.
- **Read-only** = getter only. **Write-only** = setter only (PIN, password). **Read-write** = both.
- Access levels, from most closed to most open: `private` → default → `protected` → `public`.
- All our files are in one (default) package, so default and `protected` act like "same package" here.
- **Exam tip:** a common short question is *"How does encapsulation protect data? Give an example."* Answer: private fields + public getter/setter with validation, e.g. `setCgpa()` rejecting values outside 0.0–4.0. Also be ready to draw the access-modifier table from memory.

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো একবার দেখে নিও। Encapsulation = ডেটা আর তার পাহারাদার method একই ক্লাসে, ডেটা লুকানো। রেসিপি: field `private`, পড়ার জন্য getter, বদলানোর জন্য validation-সহ setter বা action method। Read-only মানে শুধু getter, write-only মানে শুধু setter, read-write মানে দুটোই। Access level সবচেয়ে বন্ধ থেকে সবচেয়ে খোলা: `private` → default → `protected` → `public`। **পরীক্ষার টিপস:** "Encapsulation কীভাবে ডেটা সুরক্ষিত রাখে? উদাহরণ দাও", এই প্রশ্নটা প্রায়ই আসে। উত্তর: private field আর validation-সহ public getter/setter, যেমন `setCgpa()` 0.0–4.0-এর বাইরের মান বাতিল করে। access modifier-এর টেবিলটা মুখস্থ আঁকতে পারার মতো করে রাখো।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Un-comment one of the "compiler will NOT allow" lines in `Main.java`, read the error, then comment it out again.
3. Open **`Exercises.md`** and solve the 5 exercises on your own.
4. Tell me when you're done, and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর `Main.java`-র "compiler will NOT allow" লাইনগুলোর একটার `//` মুছে error-টা পড়ো, তারপর আবার কমেন্ট করে দাও। এরপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
