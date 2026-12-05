# 02 · Object (and the Main Class)

**Roadmap:** 02-OOP-Basics → 01-Class → **02-Object** → 03-Attributes → 04-Methods → 05-Constructors → (03-Four-Pillars) 01-Encapsulation

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `BankAccount.java` | The model class: the `BankAccount` blueprint (no `main`) |
| `Main.java` | The main example: the Main class that creates bank accounts and uses them |
| `Practice.java` | Five more examples: profiles, default values, shared cart, ride-sharing, comparing references |
| `UserProfile.java`, `Customer.java`, `ShoppingCart.java`, `Driver.java` | Model classes used by `Practice.java` |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've really tried each exercise |

---

## 1. Why do we need objects?

In 01-Class you wrote blueprints. But a blueprint on its own does nothing. The `BankAccount` class says *"an account has an owner, a number and a balance"*, yet it isn't anybody's account. You can't deposit 5,000 Tk into a blueprint, just as you can't live in the drawing of a house.

To actually store Rahim's 5,000 Tk and Karim's 12,000 Tk, the program needs real accounts built from the blueprint: **objects**. A running OOP program is a collection of objects working together. A social media app holds millions of `User` and `Post` objects; an online shop holds `Product`, `Cart` and `Order` objects; your banking app holds one `BankAccount` object per customer.

> **বাংলায়:** 01-Class-এ তুমি নকশা (ক্লাস) লিখেছ। কিন্তু শুধু নকশা দিয়ে কিছু হয় না। `BankAccount` ক্লাস বলে "একটি অ্যাকাউন্টের মালিক, নম্বর আর ব্যালেন্স থাকে", কিন্তু এটা কারো আসল অ্যাকাউন্ট নয়। নকশায় ৫,০০০ টাকা জমা রাখা যায় না, ঠিক যেমন বাড়ির নকশার ভেতরে থাকা যায় না। Rahim-এর ৫,০০০ টাকা আর Karim-এর ১২,০০০ টাকা সত্যি সত্যি রাখতে হলে নকশা থেকে বানানো আসল অ্যাকাউন্ট লাগবে: সেগুলোই **অবজেক্ট**। চলমান যেকোনো OOP প্রোগ্রাম আসলে অনেকগুলো অবজেক্টের একসাথে কাজ করা। সোশ্যাল মিডিয়া অ্যাপে লাখ লাখ `User` আর `Post` অবজেক্ট, অনলাইন শপে `Product`, `Cart`, `Order` অবজেক্ট, আর ব্যাংকিং অ্যাপে প্রতিটি গ্রাহকের জন্য একটি করে `BankAccount` অবজেক্ট।

---

## 2. A real-world example: accounts and debit cards

When you open an account at a bank, the bank doesn't invent a new kind of account for you. It uses the **same account design** for everyone (the class) and creates a **new account** for you (an object) with your own name, number and balance:

| | Rahim's account | Karim's account |
|---|---|---|
| Owner | Rahim Uddin | Karim Hossain |
| Account number | 1001 | 1002 |
| Balance | 3,500 Tk | 12,000 Tk |

Depositing into Rahim's account doesn't change Karim's. Same design, separate accounts.

Now think about Rahim's **debit card**. The card is not the account; it's a way to *reach* the account. If Rahim's wife gets a second card for the same account, either card can withdraw money, and both see the same balance, because there is still **only one account**. And a cancelled card reaches no account at all.

Keep this picture in mind: in Java, a variable like `rahimAccount` works like the card, and the object works like the account.

> **বাংলায়:** ব্যাংকে অ্যাকাউন্ট খুললে ব্যাংক তোমার জন্য নতুন ধরনের অ্যাকাউন্ট আবিষ্কার করে না। সবার জন্য **একই অ্যাকাউন্ট ডিজাইন** (ক্লাস) ব্যবহার করে তোমার জন্য একটি **নতুন অ্যাকাউন্ট** (অবজেক্ট) তৈরি করে, তোমার নিজের নাম, নম্বর আর ব্যালেন্সসহ। Rahim-এর অ্যাকাউন্টে টাকা জমা দিলে Karim-এর অ্যাকাউন্ট বদলায় না।
>
> এবার Rahim-এর **ডেবিট কার্ডের** কথা ভাবো। কার্ড নিজে অ্যাকাউন্ট নয়; কার্ড হলো অ্যাকাউন্টে *পৌঁছানোর* একটা উপায়। Rahim-এর স্ত্রী যদি একই অ্যাকাউন্টের জন্য দ্বিতীয় একটি কার্ড পান, যেকোনো কার্ড দিয়ে টাকা তোলা যাবে, আর দুটো কার্ডেই একই ব্যালেন্স দেখাবে, কারণ অ্যাকাউন্ট তো **একটাই**। আর বাতিল করা কার্ড দিয়ে কোনো অ্যাকাউন্টেই পৌঁছানো যায় না। এই ছবিটা মনে রাখো: জাভাতে `rahimAccount`-এর মতো ভেরিয়েবল হলো কার্ড, আর অবজেক্ট হলো আসল অ্যাকাউন্ট।

---

## 3. What is an object?

An **object** is an **instance of a class**: a real thing created from the class blueprint, with its own values for the class's attributes. Creating an object is called **instantiation**.

Every object has three things:

| Part | Meaning | Example (Rahim's account) |
|---|---|---|
| **State** | Its data: the current values of its fields | `ownerName` = "Rahim Uddin", `balance` = 3500.0 |
| **Behaviour** | What it can do: its methods | `deposit()`, `withdraw()`, `showDetails()` |
| **Identity** | It is a separate thing, even if another object has exactly the same data | Rahim's account is not Karim's account |

Your teacher's slides: an object is *"made from the class structure"*, and it is created *"with new keyword"*.

> **বাংলায়:** **অবজেক্ট** হলো **ক্লাসের একটি instance**: ক্লাসের নকশা থেকে বানানো একটি আসল জিনিস, যার attribute-গুলোর নিজস্ব মান আছে। অবজেক্ট তৈরি করাকে বলে **instantiation**। প্রতিটি অবজেক্টের তিনটি জিনিস থাকে: **State** (অবস্থা): এর ডেটা, অর্থাৎ field-গুলোর বর্তমান মান; **Behaviour** (আচরণ): এটি কী করতে পারে, অর্থাৎ এর method-গুলো; আর **Identity** (পরিচয়): এটি একটি আলাদা জিনিস, অন্য কোনো অবজেক্টের ডেটা হুবহু এক হলেও। স্যারের স্লাইডেও আছে: অবজেক্ট তৈরি হয় ক্লাসের কাঠামো থেকে, `new` keyword দিয়ে।

---

## 4. How objects work

### 4.1 Creating an object with `new`

```java
BankAccount rahimAccount = new BankAccount("Rahim Uddin", 1001);
```

```
BankAccount   rahimAccount   =   new   BankAccount("Rahim Uddin", 1001);
└── type ──┘  └─ variable ─┘      │    └──── constructor call ─────────┘
                                  └─ "build a NEW object"
```

Three things happen, in this order:

1. `new` reserves memory for a brand-new `BankAccount` object and gives every field its **default value** (`null`, `0`, `0.0` …).
2. The **constructor** runs and puts `"Rahim Uddin"` and `1001` into the fields.
3. `new` hands back the **address** of the new object, and `=` stores that address in `rahimAccount`.

> **বাংলায়:** এই এক লাইনে তিনটি ঘটনা ঘটে, এই ক্রমে: (১) `new` একটি একদম নতুন `BankAccount` অবজেক্টের জন্য মেমরি নেয়, আর প্রতিটি field-এ **default value** বসায় (`null`, `0`, `0.0` …)। (২) **Constructor** চলে, আর `"Rahim Uddin"` ও `1001` field-এ রেখে দেয়। (৩) `new` নতুন অবজেক্টটির **ঠিকানা (address)** ফেরত দেয়, আর `=` সেই ঠিকানাটি `rahimAccount`-এ রেখে দেয়।

### 4.2 Reference variables

Here's the surprising part: `rahimAccount` does **not** contain the object. It contains a **reference**: the address where the object lives in memory. That's why it's called a **reference variable**.

It's the debit card from section 2: the card isn't the account, but you use it to reach the account.

```java
int balance = 5000;                                   // primitive: the box holds 5000 itself
BankAccount rahimAccount = new BankAccount(...);      // reference: the box holds an ADDRESS
```

- Variables of **primitive** types (`int`, `double`, `boolean`, `char` …) hold the **value itself**.
- Variables of **class** types (`BankAccount`, `Student`, `String` …) hold a **reference** to an object.

> **বাংলায়:** এখানেই মজার ব্যাপার: `rahimAccount`-এর ভেতরে অবজেক্টটি **থাকে না**। থাকে একটি **reference**: মেমরিতে অবজেক্টটি যেখানে আছে, সেই ঠিকানা। এজন্যই একে বলে **reference variable**। এটা ঠিক ২ নম্বর অংশের ডেবিট কার্ডের মতো: কার্ড অ্যাকাউন্ট নয়, কিন্তু কার্ড দিয়েই অ্যাকাউন্টে পৌঁছাও। **Primitive** টাইপের ভেরিয়েবলে (`int`, `double`, `boolean`, `char` …) **মানটি নিজেই** থাকে; আর **ক্লাস** টাইপের ভেরিয়েবলে (`BankAccount`, `Student`, `String` …) থাকে একটি অবজেক্টের **reference**।

### 4.3 The dot operator

The dot (`.`) follows the reference to the object and then uses one of its fields or methods. Read it as **"'s"**:

| Code | Read it as | What it does |
|---|---|---|
| `rahimAccount.balance` | "Rahim's account's balance" | Reads a field |
| `rahimAccount.balance = 0;` | "set Rahim's account's balance to 0" | Changes a field |
| `rahimAccount.deposit(5000);` | "Rahim's account, deposit 5000" | Calls a method on that object |

> **বাংলায়:** ডট (`.`) reference ধরে অবজেক্ট পর্যন্ত যায়, তারপর সেই অবজেক্টের কোনো field বা method ব্যবহার করে। ডটকে পড়ো **"-এর"** হিসেবে: `rahimAccount.balance` মানে "Rahim-এর অ্যাকাউন্টের ব্যালেন্স"। এভাবে field পড়া যায়, field-এর মান বদলানো যায়, আর ওই অবজেক্টের ওপর method call করা যায়।

### 4.4 Many independent objects

```java
BankAccount rahimAccount = new BankAccount("Rahim Uddin", 1001);
BankAccount karimAccount = new BankAccount("Karim Hossain", 1002);

rahimAccount.deposit(5000);    // only Rahim's balance changes
karimAccount.deposit(12000);   // only Karim's balance changes
```

Every `new` creates a **separate** object with its own copy of every field. Two `new`s, two objects.

> **বাংলায়:** প্রতিটি `new` একটি **আলাদা** অবজেক্ট তৈরি করে, যার প্রতিটি field-এর নিজস্ব কপি আছে। দুইবার `new` মানে দুটি অবজেক্ট; একটিতে টাকা জমা দিলে অন্যটি বদলায় না।

### 4.5 What happens in memory: the stack and the heap

Java uses two areas of memory:

- The **stack** holds the **local variables** of each method while it runs. `rahimAccount` and `karimAccount` are local variables of `main`, so they live on the stack. Each one is small: just an address.
- The **heap** holds **objects**. Every `new` creates an object on the heap.

After the transactions in `Main.java`, memory looks like this:

```
   STACK (main's variables)      HEAP (objects)
  +----------------+          +---------------------------------+
  | rahimAccount  -+--------> | BankAccount                     |
  +----------------+          |   ownerName     "Rahim Uddin"   |
  | karimAccount  -+------+   |   accountNumber 1001            |
  +----------------+      |   |   balance       3500.0          |
                          |   +---------------------------------+
                          |   +---------------------------------+
                          +-> | BankAccount                     |
                              |   ownerName     "Karim Hossain" |
                              |   accountNumber 1002            |
                              |   balance       12000.0         |
                              +---------------------------------+
```

Each arrow is a **reference**. When `main` ends, its stack variables disappear. An object that no variable refers to any more can never be used again, so Java's **garbage collector** removes it automatically. You never delete objects yourself.

If you print a reference directly (`System.out.println(rahimAccount);`), you don't get the balance. You get something like `BankAccount@add0edd`: the class name, `@`, and a code number Java uses to identify the object. It's not useful yet, and the number may be different on your computer. (Later you'll learn to print objects nicely with `toString()`.)

> **বাংলায়:** জাভা মেমরির দুটি জায়গা ব্যবহার করে। **Stack**-এ থাকে প্রতিটি মেথডের **local variable**, যতক্ষণ মেথডটি চলছে। `rahimAccount` আর `karimAccount` হলো `main`-এর local variable, তাই এরা stack-এ থাকে; প্রতিটি ছোট, শুধু একটি ঠিকানা। **Heap**-এ থাকে **অবজেক্টগুলো**; প্রতিটি `new` heap-এ একটি অবজেক্ট বানায়। ছবির প্রতিটি তীরচিহ্ন হলো একটি **reference**। `main` শেষ হলে stack-এর ভেরিয়েবলগুলো মুছে যায়। যে অবজেক্টকে আর কোনো ভেরিয়েবল নির্দেশ করে না, সেটা আর কখনো ব্যবহার করা সম্ভব নয়, তাই জাভার **garbage collector** নিজে থেকেই সেটা সরিয়ে ফেলে। তোমাকে কখনো নিজে অবজেক্ট মুছতে হয় না।
>
> Reference সরাসরি প্রিন্ট করলে (`System.out.println(rahimAccount);`) ব্যালেন্স দেখাবে না; দেখাবে `BankAccount@add0edd`-এর মতো কিছু: ক্লাসের নাম, `@`, আর একটি কোড নম্বর, যা দিয়ে জাভা অবজেক্টটিকে চেনে। এটা এখন কোনো কাজে লাগবে না, আর তোমার কম্পিউটারে নম্বরটা আলাদা হতে পারে। (পরে `toString()` দিয়ে অবজেক্ট সুন্দর করে প্রিন্ট করা শিখবে।)

### 4.6 Default field values

When `new` creates an object, every field starts with a **default value** *before* the constructor runs. Fields the constructor doesn't set simply keep it:

| Field type | Default value |
|---|---|
| `int`, `long`, `short`, `byte` | `0` |
| `double`, `float` | `0.0` |
| `boolean` | `false` |
| `char` | `'\u0000'` (an invisible "empty" character) |
| `String`, arrays, any class type | `null` |

That's why a new `BankAccount` shows `Balance: 0.0`: the constructor never sets `balance`. You'll study this more in 03-Attributes. **Careful:** only fields get default values. A **local** variable inside a method gets none, and Java refuses to compile if you use it before giving it a value.

> **বাংলায়:** `new` যখন অবজেক্ট বানায়, constructor চলার *আগেই* প্রতিটি field একটি **default value** পায়। Constructor যে field সেট করে না, সেটা ওই মানই রেখে দেয়: সংখ্যার জন্য `0` বা `0.0`, `boolean`-এর জন্য `false`, আর `String` বা যেকোনো ক্লাস টাইপের জন্য `null`। এজন্যই নতুন `BankAccount`-এ `Balance: 0.0` দেখায়, কারণ constructor `balance` সেট করে না। বিস্তারিত 03-Attributes-এ। **সাবধান:** default value শুধু field পায়। মেথডের ভেতরের **local** ভেরিয়েবল কোনো default value পায় না; মান না দিয়ে ব্যবহার করলে জাভা কম্পাইলই করবে না।

### 4.7 `null` and NullPointerException

`null` means **"this reference points to no object"**. It's the cancelled debit card.

```java
public class Main {
    public static void main(String[] args) {
        BankAccount closedAccount = null;
        closedAccount.deposit(500);
    }
}
```

This compiles, but crashes when it runs:

```
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "BankAccount.deposit(double)" because "<local1>" is null
	at Main.main(Main.java:4)
```

How to read it: Java tried to **call `deposit`**, but the reference was **`null`**, so there was no object to call it on. The last line tells you **where**: `Main.java`, line 4. `<local1>` is just Java's internal name for one of your local variables (here `closedAccount`), used when the compiled code doesn't keep variable names. Trust the line number.

**The fix:** make sure the variable points to a real object (`new …`) before using it, or check first:

```java
if (closedAccount != null) {
    closedAccount.deposit(500);
}
```

> **বাংলায়:** `null` মানে **"এই reference কোনো অবজেক্টকে নির্দেশ করছে না"**, ঠিক বাতিল করা ডেবিট কার্ডের মতো। ওপরের কোড কম্পাইল হয়, কিন্তু রান করলে ক্র্যাশ করে: **NullPointerException**। মেসেজটা পড়ো এভাবে: জাভা `deposit` **call করতে চেয়েছিল**, কিন্তু reference ছিল **`null`**, অর্থাৎ যার ওপর call করবে এমন কোনো অবজেক্টই নেই। শেষ লাইন বলে **কোথায়**: `Main.java`-এর ৪ নম্বর লাইনে। `<local1>` হলো তোমার একটি local variable-এর (এখানে `closedAccount`) জন্য জাভার ভেতরের নাম; কম্পাইল করা কোডে ভেরিয়েবলের নাম রাখা না থাকলে জাভা এভাবে দেখায়। লাইন নম্বরটার ওপর ভরসা করো। সমাধান: ব্যবহারের আগে নিশ্চিত করো ভেরিয়েবলটি একটি আসল অবজেক্টকে নির্দেশ করছে (`new …`), অথবা আগে `if (closedAccount != null)` দিয়ে পরীক্ষা করে নাও।

### 4.8 Two references to the same object

```java
BankAccount jointAccount = rahimAccount;   // NO "new": no new object!
jointAccount.deposit(2000);                // deposit through jointAccount ...
rahimAccount.showDetails();                // ... and rahimAccount sees it too
```

```
   STACK                         HEAP
  +----------------+          +---------------------------------+
  | rahimAccount  -+------+   | BankAccount                     |
  +----------------+      +-> |   ownerName     "Rahim Uddin"   |
  | jointAccount  -+------+   |   accountNumber 1001            |
  +----------------+          |   balance       5500.0          |
                              +---------------------------------+
```

There's only one `new`, so there's only **one object**. `jointAccount = rahimAccount` copies the **address**, not the object. Now two variables reach the same account: two debit cards, one account. A change made through either name is visible through the other.

Compare this with 01-Variables: there, `int b = a;` copied the **value**, and changing `a` didn't affect `b`. With objects, `=` copies the **reference**.

`==` on two references asks: *"do both point to the **same** object?"* So `jointAccount == rahimAccount` is `true`, while `karimAccount == rahimAccount` is `false`.

> **বাংলায়:** এখানে `new` মাত্র একবার, তাই অবজেক্টও **একটাই**। `jointAccount = rahimAccount` লিখলে অবজেক্ট কপি হয় না, কপি হয় **ঠিকানা**। ফলে দুটি ভেরিয়েবল একই অ্যাকাউন্টে পৌঁছায়: দুটি ডেবিট কার্ড, একটি অ্যাকাউন্ট। যেকোনো একটি নাম দিয়ে পরিবর্তন করলে অন্য নাম দিয়েও সেটা দেখা যায়। 01-Variables-এর সাথে তুলনা করো: সেখানে `int b = a;` **মান** কপি করেছিল, তাই `a` বদলালে `b` বদলায়নি। অবজেক্টের বেলায় `=` কপি করে **reference**। আর দুটি reference-এর মধ্যে `==` জানতে চায়: "দুটোই কি **একই** অবজেক্টকে নির্দেশ করছে?" তাই `jointAccount == rahimAccount` হলো `true`, কিন্তু `karimAccount == rahimAccount` হলো `false`।

### 4.9 The Main class

The **Main class** is the class that holds the `main` method. It's the starting point of the program: it creates objects from the model classes and makes them work together.

```
02-Object/
├── BankAccount.java   ← model class: DESCRIBES an account. No main.
└── Main.java          ← Main class: has main(), CREATES accounts and USES them.
```

You've been doing this in class: `BasicClass` is the Main class for `Car`, `ClassWork` is the Main class for `student`, and `Exercise` is the Main class for `VirtualPet`. The class doesn't have to be *named* `Main`; what makes it the Main class is the `public static void main(String[] args)` method inside it.

**Why don't model classes usually have a `main`?**

- **One job per class.** `BankAccount` describes an account. Starting the program is a different job.
- **Reuse.** The same `BankAccount` class can be used by an ATM program, a mobile app and a monthly report, each with its own Main class.
- **Real software works this way.** A real project has hundreds of classes but only one starting point.

Java does *allow* a `main` inside a model class (your teacher's slide puts `main` inside `Car` to keep the demo short), and it works. But keeping them separate is cleaner, and it's how the course code is written. If you try to run a class with no `main`, Java tells you: `error: can't find main(String[]) or main() method in class: BankAccount`.

> **বাংলায়:** **Main class** হলো সেই ক্লাস, যেখানে `main` মেথড আছে। প্রোগ্রাম এখান থেকেই শুরু হয়: এটি model class থেকে অবজেক্ট বানায় আর সেগুলোকে দিয়ে কাজ করায়। ক্লাসে তুমি এটাই করছ: `Car`-এর জন্য Main class হলো `BasicClass`, `student`-এর জন্য `ClassWork`, আর `VirtualPet`-এর জন্য `Exercise`। ক্লাসের *নাম* `Main` হতেই হবে এমন না; `public static void main(String[] args)` মেথডটি থাকলেই সেটা Main class।
>
> Model class-এ সাধারণত `main` থাকে না কেন? (১) **প্রতিটি ক্লাসের একটাই কাজ:** `BankAccount` অ্যাকাউন্টের বর্ণনা দেয়; প্রোগ্রাম শুরু করা আলাদা কাজ। (২) **পুনঃব্যবহার:** একই `BankAccount` ক্লাস ATM প্রোগ্রাম, মোবাইল অ্যাপ, মাসিক রিপোর্ট সব জায়গায় ব্যবহার করা যায়, প্রত্যেকের নিজস্ব Main class দিয়ে। (৩) **আসল সফটওয়্যার এভাবেই চলে:** শত শত ক্লাস, কিন্তু শুরুর জায়গা একটাই। জাভা অবশ্য model class-এর ভেতরেও `main` রাখতে দেয় (স্যারের স্লাইডে ছোট ডেমোর জন্য `Car`-এর ভেতরেই `main` রাখা হয়েছে), আর সেটা চলেও। তবে আলাদা রাখাই পরিষ্কার, আর কোর্সের কোডও সেভাবেই লেখা। `main` নেই এমন ক্লাস রান করতে চাইলে জাভা error দেয়।

---

## 5. The code: `BankAccount.java` and `Main.java`, line by line

Open `BankAccount.java` and `Main.java` next to this file. Here is what each important line does.

### `BankAccount.java`: the model class

---

```java
String ownerName;
int accountNumber;
double balance;     // the constructor doesn't set this, so it starts at 0.0
```

The fields. Every `BankAccount` object gets its own copy. The constructor below sets only `ownerName` and `accountNumber`, so `balance` keeps its default value, `0.0`: a new account starts empty, which is exactly what we want.

> **বাংলায়:** এগুলো field; প্রতিটি `BankAccount` অবজেক্ট নিজের কপি পায়। নিচের constructor শুধু `ownerName` আর `accountNumber` সেট করে, তাই `balance` তার default value `0.0` নিয়েই থাকে। নতুন অ্যাকাউন্ট খালি থেকেই শুরু হবে, আমরা ঠিক এটাই চাই।

---

```java
void deposit(double amount) {
    balance = balance + amount;
```

A method that changes the object's own field. When you call `rahimAccount.deposit(5000)`, `balance` here means **Rahim's** balance; for `karimAccount.deposit(12000)`, it means Karim's. (`withdraw` works the same way, with an `if` to refuse withdrawals bigger than the balance.)

> **বাংলায়:** এই মেথড অবজেক্টের নিজের field বদলায়। `rahimAccount.deposit(5000)` call করলে এখানে `balance` মানে **Rahim-এর** ব্যালেন্স; `karimAccount.deposit(12000)`-এর বেলায় Karim-এর। (`withdraw`-ও একইভাবে কাজ করে, শুধু ব্যালেন্সের চেয়ে বেশি টাকা তুলতে চাইলে `if` দিয়ে আটকে দেয়।)

---

### `Main.java`: the Main class

---

```java
BankAccount rahimAccount = new BankAccount("Rahim Uddin", 1001);
BankAccount karimAccount = new BankAccount("Karim Hossain", 1002);
```

Two `new`s, so **two objects** on the heap. `rahimAccount` and `karimAccount` are reference variables on the stack, each holding the address of one object.

> **বাংলায়:** দুইবার `new`, তাই heap-এ **দুটি অবজেক্ট**। `rahimAccount` আর `karimAccount` হলো stack-এ থাকা reference variable, প্রত্যেকটিতে একটি অবজেক্টের ঠিকানা।

---

```java
rahimAccount.showDetails();     // balance 0.0: the default value
```

The first output shows `Balance: 0.0` for both accounts. Nobody set `balance`, so it has its default value.

> **বাংলায়:** প্রথম আউটপুটে দুটো অ্যাকাউন্টেই `Balance: 0.0` দেখায়। কেউ `balance` সেট করেনি, তাই সেখানে default value।

---

```java
rahimAccount.deposit(5000);
karimAccount.deposit(12000);
rahimAccount.withdraw(1500);
karimAccount.withdraw(20000);   // more than Karim has: refused
```

The dot operator calls a method **on one specific object**. Each call changes only that object's balance. Karim's big withdrawal is refused by the `if` inside `withdraw`, so his balance stays `12000.0`.

> **বাংলায়:** ডট অপারেটর **একটি নির্দিষ্ট অবজেক্টের** ওপর মেথড call করে, আর প্রতিটি call শুধু সেই অবজেক্টের ব্যালেন্স বদলায়। Karim-এর বড় অঙ্কের উত্তোলন `withdraw`-এর ভেতরের `if` আটকে দেয়, তাই তার ব্যালেন্স `12000.0`-ই থাকে।

---

```java
System.out.println("Rahim's balance : " + rahimAccount.balance);
```

The dot also **reads a field** directly: "Rahim's account's balance".

> **বাংলায়:** ডট দিয়ে সরাসরি **field পড়াও** যায়: "Rahim-এর অ্যাকাউন্টের ব্যালেন্স"।

---

```java
BankAccount jointAccount = rahimAccount;
jointAccount.deposit(2000);
rahimAccount.showDetails();
```

**The most important lines in this lesson.** There's no `new`, so no new object is created. `jointAccount` gets a copy of the **address** in `rahimAccount`, so both variables point to the **same** object. The deposit made through `jointAccount` shows up when we look through `rahimAccount`: `5500.0`.

> **বাংলায়:** **এই লাইনগুলোই আজকের মূল বিষয়।** এখানে `new` নেই, তাই কোনো নতুন অবজেক্ট তৈরি হয় না। `jointAccount` পায় `rahimAccount`-এ রাখা **ঠিকানার** একটি কপি, ফলে দুটি ভেরিয়েবলই **একই** অবজেক্টকে নির্দেশ করে। তাই `jointAccount` দিয়ে জমা দেওয়া টাকা `rahimAccount` দিয়ে দেখলেও দেখা যায়: `5500.0`।

---

```java
System.out.println("jointAccount == rahimAccount ? " + (jointAccount == rahimAccount));
```

`==` compares the two **references**: same address → `true`. The brackets around `(jointAccount == rahimAccount)` matter: without them, Java first joins the text and `jointAccount` with `+`, then tries to compare that text with `rahimAccount`, and the compiler stops you with `incomparable types: String and BankAccount`.

> **বাংলায়:** `==` দুটি **reference** তুলনা করে: ঠিকানা এক, তাই `true`। `(jointAccount == rahimAccount)`-এর চারপাশের ব্র্যাকেট জরুরি: না দিলে জাভা আগে `+` দিয়ে লেখার সাথে `jointAccount` জুড়ে দেয়, তারপর সেই লেখাটিকে `rahimAccount`-এর সাথে তুলনা করতে চায়, আর কম্পাইলার error দেয়: `incomparable types: String and BankAccount`।

---

```java
BankAccount closedAccount = null;
if (closedAccount == null) {
```

A reference that points to no object. We check it with `== null` instead of using it. The commented-out line below it would crash with a `NullPointerException`.

> **বাংলায়:** এই reference কোনো অবজেক্টকে নির্দেশ করে না। তাই এটা ব্যবহার না করে আগে `== null` দিয়ে পরীক্ষা করা হয়েছে। নিচের কমেন্ট করা লাইনটি চালালে `NullPointerException` দিয়ে প্রোগ্রাম ক্র্যাশ করত।

---

## 6. Expected output

```
=== Two new accounts ===
Account 1001 | Rahim Uddin | Balance: 0.0 Tk
Account 1002 | Karim Hossain | Balance: 0.0 Tk

=== Transactions ===
Rahim Uddin deposited 5000.0 Tk. Balance: 5000.0 Tk
Karim Hossain deposited 12000.0 Tk. Balance: 12000.0 Tk
Rahim Uddin withdrew 1500.0 Tk. Balance: 3500.0 Tk
Karim Hossain tried to withdraw 20000.0 Tk: insufficient balance!

=== Reading fields ===
Rahim's balance : 3500.0
Karim's balance : 12000.0

=== Two references, one object ===
Rahim Uddin deposited 2000.0 Tk. Balance: 5500.0 Tk
Account 1001 | Rahim Uddin | Balance: 5500.0 Tk
jointAccount == rahimAccount ? true
karimAccount == rahimAccount ? false

=== null ===
closedAccount points to no object.
```

**Why `5000.0` when the code says `deposit(5000)`?** The parameter `amount` is a `double`, so Java automatically turns the whole number `5000` into `5000.0` when it's passed in.

**Why did Rahim's balance jump from `3500.0` to `5500.0`, when we never wrote `rahimAccount.deposit(2000)`?** Because the deposit went through `jointAccount`, which points to the very same object.

> **বাংলায়:** কোডে `deposit(5000)` লেখা থাকলেও `5000.0` দেখাচ্ছে, কারণ parameter `amount` একটি `double`, তাই পাঠানোর সময় জাভা পূর্ণসংখ্যা `5000`-কে নিজে থেকেই `5000.0` বানিয়ে নেয়। আর আমরা কোথাও `rahimAccount.deposit(2000)` লিখিনি, তবুও Rahim-এর ব্যালেন্স `3500.0` থেকে `5500.0` হলো কেন? কারণ টাকা জমা হয়েছে `jointAccount` দিয়ে, আর সেটা হুবহু একই অবজেক্টকে নির্দেশ করে।

---

## 7. Common mistakes and how to fix them

These are the **real** messages Java prints.

| # | Mistake | Java says | Fix |
|---|---|---|---|
| 1 | Forgetting `new`: `BankAccount acc = BankAccount("Rahim Uddin", 1001);` | `cannot find symbol … symbol: method BankAccount(String,int)` | Add `new`: `new BankAccount("Rahim Uddin", 1001)`. Without it, Java looks for a *method* called `BankAccount` |
| 2 | Using a reference variable that was never given a value: `BankAccount acc;` then `acc.deposit(500);` | `variable acc might not have been initialized` | Create the object first: `BankAccount acc = new BankAccount(...);` |
| 3 | Using a `null` reference: `BankAccount acc = null;` then `acc.deposit(500);` | At runtime: `java.lang.NullPointerException: Cannot invoke "BankAccount.deposit(double)" because "<local1>" is null` | Point it to a real object first, or check `if (acc != null)` |
| 4 | Reading a field through `null`: `System.out.println(acc.balance);` | At runtime: `java.lang.NullPointerException: Cannot read field "balance" because "<local1>" is null` | Same as above |
| 5 | Using the class name instead of an object: `BankAccount.deposit(500);` | `non-static method deposit(double) cannot be referenced from a static context` | Call it on an object: `rahimAccount.deposit(500);` (the class is the blueprint; only objects have balances) |
| 6 | Wrong number of constructor values: `new BankAccount()` | `constructor BankAccount in class BankAccount cannot be applied to given types;` with `required: String,int` / `found: no arguments` | Pass exactly what the constructor asks for, in order |
| 7 | Constructor values in the wrong order: `new BankAccount(1001, "Rahim Uddin")` | the same message, plus `reason: argument mismatch; int cannot be converted to String` | Follow the constructor's order: name first, then number |
| 8 | Forgetting `()` on a method call: `acc.showDetails;` | `not a statement` | Methods always need brackets: `acc.showDetails();` |
| 9 | Thinking `b = a;` makes a copy of the object | No message: it compiles, but changing `b` also changes `a` | To get a separate object, use `new` |
| 10 | Running the model class: `java BankAccount.java` | `error: can't find main(String[]) or main() method in class: BankAccount` | Run the Main class: `java Main.java` |

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: `new` লিখতে ভুলে যাওয়া (তখন জাভা `BankAccount` নামে একটা *মেথড* খোঁজে); কোনো মান না দেওয়া reference variable ব্যবহার করা (কম্পাইলই হবে না); `null` reference দিয়ে মেথড call করা বা field পড়া (কম্পাইল হবে, কিন্তু রান করলে NullPointerException); অবজেক্টের বদলে ক্লাসের নাম দিয়ে মেথড call করা (ক্লাস তো নকশা, ব্যালেন্স থাকে শুধু অবজেক্টের); constructor-এ ভুল সংখ্যক বা ভুল ক্রমে মান দেওয়া; মেথড call-এ `()` ভুলে যাওয়া; `b = a;` লিখে ভাবা যে অবজেক্টের কপি তৈরি হলো (আসলে দুটো নামই একই অবজেক্ট); আর `main` নেই এমন model class রান করার চেষ্টা।
>
> ৯ নম্বর ভুলটায় কোনো error আসে না, তাই এটাই সবচেয়ে বিপজ্জনক। আলাদা অবজেক্ট চাইলে অবশ্যই `new` লিখতে হবে।

---

## 8. Comparing similar ideas

### Class vs Object (a classic exam question)

| | Class | Object |
|---|---|---|
| Definition | A blueprint / template that defines attributes and methods | An instance of a class, with its own values |
| Nature | A **logical** idea: a description | A **physical** thing in memory |
| Memory | No object memory is used just by writing a class | Every object takes memory on the heap |
| Created with | The `class` keyword, written once | The `new` keyword, as many times as needed |
| How many | One | Any number |
| Example | `BankAccount` | `rahimAccount`'s object, `karimAccount`'s object |
| Real world | The account design | Each customer's actual account |

> **বাংলায়:** ক্লাস হলো নকশা: একটি **logical** ধারণা, শুধু বর্ণনা; শুধু ক্লাস লিখলে কোনো অবজেক্টের জন্য মেমরি লাগে না; `class` keyword দিয়ে একবার লেখা হয়। অবজেক্ট হলো ক্লাসের instance: মেমরিতে থাকা **physical** জিনিস; প্রতিটি অবজেক্ট heap-এ জায়গা নেয়; `new` দিয়ে যতবার খুশি বানানো যায়। বাস্তবে: অ্যাকাউন্টের ডিজাইন হলো ক্লাস, আর প্রতিটি গ্রাহকের আসল অ্যাকাউন্ট হলো অবজেক্ট।

### Primitive variable vs reference variable

| | Primitive: `int balance = 500;` | Reference: `BankAccount acc = new BankAccount(...);` |
|---|---|---|
| The variable holds | The value itself (`500`) | The **address** of an object |
| `b = a;` copies | The value: two independent copies | The address: both names reach the **same** object |
| Default value (as a field) | `0`, `0.0`, `false` | `null` |
| Can it be `null`? | No | Yes |
| Type names | lowercase: `int`, `double`, `boolean` | Capitalised class names: `String`, `BankAccount` |

> **বাংলায়:** Primitive ভেরিয়েবলে মানটি নিজেই থাকে, আর `b = a;` লিখলে দুটি স্বাধীন কপি হয়। Reference ভেরিয়েবলে থাকে একটি অবজেক্টের ঠিকানা, আর `b = a;` লিখলে দুটি নামই একই অবজেক্টে পৌঁছায়। Field হিসেবে primitive-এর default `0`, `0.0` বা `false`; reference-এর default `null`। শুধু reference ভেরিয়েবলই `null` হতে পারে।

### Stack vs Heap

| | Stack | Heap |
|---|---|---|
| Holds | Local variables (including reference variables like `rahimAccount`) | Objects (everything made with `new`) |
| Lives until | The method finishes | No variable refers to the object any more (then the garbage collector removes it) |
| Size of each item | Small: a value or an address | As big as the object's fields need |

> **বাংলায়:** Stack-এ থাকে local variable (যেমন `rahimAccount`-এর মতো reference variable), আর মেথড শেষ হলেই সেগুলো মুছে যায়। Heap-এ থাকে `new` দিয়ে বানানো সব অবজেক্ট; কোনো ভেরিয়েবল আর নির্দেশ না করলে garbage collector সেগুলো সরিয়ে ফেলে।

### Uninitialised vs `null`

| | `BankAccount acc;` then `acc.deposit(500);` | `BankAccount acc = null;` then `acc.deposit(500);` |
|---|---|---|
| Compiles? | **No**: `variable acc might not have been initialized` | Yes |
| Runs? | — | **Crashes**: `NullPointerException` |
| Meaning | "No value was ever given" | "Deliberately pointing to no object" |

> **বাংলায়:** `BankAccount acc;` লিখে কোনো মান না দিয়ে ব্যবহার করলে কম্পাইলই হবে না। আর `BankAccount acc = null;` লিখলে কম্পাইল হবে, কিন্তু ব্যবহার করলে রান করার সময় NullPointerException দিয়ে ক্র্যাশ করবে। প্রথমটার মানে "কখনো কোনো মান দেওয়াই হয়নি", আর দ্বিতীয়টার মানে "ইচ্ছা করে কোনো অবজেক্টকে নির্দেশ করা হচ্ছে না"।

### Model class vs Main class

| | Model class (`BankAccount`) | Main class (`Main`) |
|---|---|---|
| Has `main`? | No | Yes |
| Job | Describes one kind of thing (fields + methods) | Starts the program; creates objects and uses them |
| Run it with `java`? | No | Yes |
| How many in a program | As many as there are kinds of things | Usually one starting point |

> **বাংলায়:** Model class একটি জিনিসের বর্ণনা দেয় (field + method), এতে `main` নেই, তাই রান করা যায় না; একটি প্রোগ্রামে যত রকম জিনিস, তত model class থাকতে পারে। Main class-এ `main` থাকে; সে প্রোগ্রাম শুরু করে, অবজেক্ট বানায় আর ব্যবহার করে; সাধারণত শুরুর জায়গা একটাই।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/02-OOP-Basics/02-Object"

java Main.java        # compiles Main.java AND BankAccount.java, then runs
java Practice.java    # compiles Practice.java and the classes it uses, then runs
```

Since Java 22, `java Main.java` also compiles the other `.java` files in the folder that `Main` uses. The classic way (`javac Main.java`, then `java Main`) works too, but leaves `.class` files in the folder.

**In VS Code:** open `Main.java` and click the small **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই পুরো পথ কোটেশনের ভেতরে লিখবে। Java 22 থেকে `java Main.java` চালালে `Main` যে ক্লাসগুলো ব্যবহার করে (এখানে `BankAccount.java`), সেগুলোও নিজে কম্পাইল হয়ে যায়। পুরোনো নিয়মও (`javac Main.java`, তারপর `java Main`) চলে, তবে তাতে ফোল্ডারে `.class` ফাইল তৈরি হয়। VS Code-এ `main`-এর ওপরে **Run** ক্লিক করলেও চলবে।

---

## 10. Looking ahead

- **03-Attributes:** the fields inside each object in depth: default values, instance vs local variables, and `static` fields that are shared by all objects.
- **04-Methods:** how methods like `deposit()` use and change an object's fields.
- **05-Constructors:** what really happens in step 2 of `new`, and how to write several constructors.
- **03-Four-Pillars / 01-Encapsulation:** right now, `rahimAccount.balance = 1000000;` compiles! Anyone can change a balance directly, skipping `deposit()` and `withdraw()`. Encapsulation fixes that by making `balance` `private`.

> **বাংলায়:** **03-Attributes**-এ প্রতিটি অবজেক্টের ভেতরের field নিয়ে গভীরে যাবে: default value, instance বনাম local variable, আর সব অবজেক্টের মধ্যে ভাগ করা `static` field। **04-Methods**-এ দেখবে `deposit()`-এর মতো মেথড কীভাবে অবজেক্টের field ব্যবহার করে আর বদলায়। **05-Constructors**-এ জানবে `new`-এর দ্বিতীয় ধাপে আসলে কী ঘটে, আর কীভাবে একাধিক constructor লেখা যায়। আর **Encapsulation**: এই মুহূর্তে `rahimAccount.balance = 1000000;` লিখলে দিব্যি কম্পাইল হয়! যে কেউ `deposit()` বা `withdraw()` এড়িয়ে সরাসরি ব্যালেন্স বদলে ফেলতে পারে। Encapsulation-এ `balance`-কে `private` করে এই সমস্যার সমাধান করবে।

---

## 11. Quick revision notes

- **Object:** an instance of a class: a real thing made from the blueprint, with its own state (field values) and behaviour (methods).
- Every object has **state**, **behaviour** and **identity**.
- **`new`** creates an object: reserves memory (fields get default values), runs the constructor, returns the object's address.
- A variable of a class type is a **reference variable**: it holds the object's **address**, not the object.
- The **dot operator** reaches into an object: `acc.balance`, `acc.deposit(500)`.
- Each `new` makes a separate object; changing one doesn't affect another.
- **Stack:** local variables (the references). **Heap:** the objects.
- **Default values:** `0`, `0.0`, `false`, `null` (fields only; local variables get none).
- **`null`** = points to no object. Using it → `NullPointerException` at runtime.
- `b = a;` with objects copies the **reference**: two names, one object. `==` checks "same object?".
- **Main class:** the class with `main`; it creates and uses objects. Model classes usually have no `main`.

**Exam tip:** *"Differentiate between class and object"* is one of the most common short questions. Use the Class vs Object table in section 8 (definition, logical vs physical, memory, keyword, how many, example). Draw the stack/heap diagram if you have time: it shows you really understand references.

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো একবার পড়ে নিও। **অবজেক্ট** হলো ক্লাসের instance: নকশা থেকে বানানো আসল জিনিস, যার নিজস্ব state (field-এর মান) আর behaviour (method) আছে; প্রতিটি অবজেক্টের state, behaviour আর identity থাকে। `new` মেমরি নেয় (field পায় default value), constructor চালায়, আর অবজেক্টের ঠিকানা ফেরত দেয়। ক্লাস টাইপের ভেরিয়েবল হলো reference variable: এতে থাকে অবজেক্টের ঠিকানা। ডট দিয়ে অবজেক্টের field আর method ব্যবহার করা হয়। প্রতিটি `new` আলাদা অবজেক্ট বানায়। Stack-এ reference, heap-এ অবজেক্ট। Default value শুধু field পায়। `null` মানে কোনো অবজেক্ট নেই; ব্যবহার করলে NullPointerException। অবজেক্টে `b = a;` মানে একই অবজেক্টের দুটি নাম; `==` দেখে "একই অবজেক্ট কি না"। Main class-এ `main` থাকে, model class-এ সাধারণত থাকে না।
>
> **পরীক্ষার টিপস:** "ক্লাস আর অবজেক্টের পার্থক্য লেখো" সবচেয়ে কমন প্রশ্নগুলোর একটি। ৮ নম্বর অংশের Class vs Object টেবিলটি ব্যবহার করো (সংজ্ঞা, logical বনাম physical, মেমরি, keyword, কয়টি, উদাহরণ)। সময় থাকলে stack/heap-এর ছবিটাও এঁকে দাও; এতে বোঝা যায় তুমি reference সত্যিই বুঝেছ।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Tell me when you're done, and I'll review your code. Use **`Solutions.md`** only to check your work after a real attempt.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব। **`Solutions.md`** খুলবে শুধু নিজে ভালোভাবে চেষ্টা করার পর, নিজের উত্তর মিলিয়ে দেখার জন্য।
