# 02 · Interfaces

**Roadmap:** 04-Intermediate → 01-Static-and-Final → **02-Interfaces** → 03-Strings → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: an online shop's checkout with several payment methods |
| `Payable.java`, `Refundable.java` | The two interfaces (contracts) used by `Main.java` |
| `CreditCard.java`, `MobileWallet.java`, `CashOnDelivery.java` | The classes that implement them |
| `Practice.java` | Four more examples: social media, notifications, discounts, a smartphone |
| `Likeable.java`, `Shareable.java`, `PhotoPost.java`, `PostComment.java` | Used by Practice Example 1 |
| `Notifier.java`, `EmailNotifier.java`, `SmsNotifier.java` | Used by Practice Example 2 |
| `DiscountRule.java`, `PercentageDiscount.java`, `FlatDiscount.java` | Used by Practice Example 3 |
| `Camera.java`, `MusicPlayer.java`, `Smartphone.java` | Used by Practice Example 4 |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need interfaces?

In 03-Four-Pillars/04-Abstraction you met interfaces as fully abstract "contracts". This topic shows why professional Java code uses them **everywhere**.

Imagine the checkout page of an online shop. Today it accepts credit cards. Next month the owner wants mobile wallets. Next year: cash on delivery, and later something that doesn't even exist yet. If the checkout code said *"if it's a card do this, else if it's a wallet do that…"*, every new payment method would mean editing (and maybe breaking) the checkout.

The better way: the shop writes down a **contract**: *"anything that wants to be a payment method must have a `pay(amount)` method and a `getMethodName()` method."* The checkout talks **only to the contract**. Any class that signs the contract can plug in, and the checkout never changes.

There is a second reason. A Java class can `extend` only **one** class. But a credit card is *something you can pay with* **and** *something that can give refunds*. A class can sign **many** contracts (interfaces) at once.

So interfaces give us three things:

1. A **guarantee**: every class that implements the interface really has those methods (the compiler checks).
2. **Loose coupling**: code depends on *what* an object can do, not on *which class* it is.
3. **Several roles** for one class, even though it has only one parent class.

> **বাংলায়:** 03-Four-Pillars/04-Abstraction টপিকে তুমি interface-কে চিনেছ পুরোপুরি abstract একটি "চুক্তি" (contract) হিসেবে। এই টপিকে দেখবে পেশাদার জাভা কোডে কেন **সব জায়গায়** interface ব্যবহার হয়।
>
> একটি অনলাইন শপের চেকআউট পেজের কথা ভাবো। আজ এটা ক্রেডিট কার্ড নেয়। পরের মাসে মালিক মোবাইল ওয়ালেট চান, পরের বছর ক্যাশ অন ডেলিভারি, তারপর হয়তো এমন কিছু, যা এখনো আবিষ্কারই হয়নি। চেকআউটের কোডে যদি লেখা থাকে "কার্ড হলে এটা করো, ওয়ালেট হলে ওটা করো…", তাহলে প্রতিটি নতুন পেমেন্ট পদ্ধতির জন্য চেকআউটের কোড বদলাতে হবে, আর ভেঙে যাওয়ার ঝুঁকিও থাকবে।
>
> ভালো উপায় হলো একটি **চুক্তি** লিখে ফেলা: "যে-ই পেমেন্ট পদ্ধতি হতে চায়, তার অবশ্যই `pay(amount)` আর `getMethodName()` method থাকতে হবে।" চেকআউট কথা বলে **শুধু এই চুক্তির সাথে**। যে class এই চুক্তিতে সই করবে, সেটাই প্লাগ-ইন করা যাবে, আর চেকআউটের কোড কখনো বদলাতে হবে না।
>
> দ্বিতীয় কারণ: জাভাতে একটি class মাত্র **একটি** class-কে `extend` করতে পারে। কিন্তু একটি ক্রেডিট কার্ড দিয়ে টাকা দেওয়াও যায়, **আবার** রিফান্ডও নেওয়া যায়। একটি class একসাথে **অনেকগুলো** interface-এ সই করতে পারে। সংক্ষেপে interface দেয়: (১) একটি **নিশ্চয়তা** যে method-গুলো সত্যিই আছে (কম্পাইলার যাচাই করে), (২) **loose coupling**: কোড নির্ভর করে object *কী করতে পারে* তার ওপর, *কোন class* তার ওপর নয়, আর (৩) একটি class-এর জন্য **একাধিক ভূমিকা**।

---

## 2. A real-world example: the power socket on your wall

Look at the power socket in your room. A phone charger, a table fan, a laptop and a rice cooker are completely different machines, but they all have a **plug of the same shape**. The socket doesn't know or care what is plugged in: if the plug fits, it works. And when a new device is invented, the socket doesn't need to be rebuilt.

| Real world | Java |
|---|---|
| The socket's shape (the rule every plug must follow) | `interface Payable` |
| A device built with the right plug | `class CreditCard implements Payable` |
| Plugging a device in | `Payable p = new CreditCard(...);` |
| The socket works with any device that fits | A checkout loop that works with any `Payable` |
| A new device, same socket | A new class `CashOnDelivery implements Payable`, checkout unchanged |

Now think of a person with several **roles**. Rafi is a *student* (he attends classes), a *tutor* (he teaches), and a *blood donor* (he donates blood). Each role is a separate contract, and one person fulfils all three. In Java, that's **one class implementing several interfaces**.

> **বাংলায়:** তোমার ঘরের দেয়ালের পাওয়ার সকেটের দিকে তাকাও। ফোনের চার্জার, টেবিল ফ্যান, ল্যাপটপ আর রাইস কুকার একদম আলাদা যন্ত্র, কিন্তু সবগুলোর **প্লাগের আকার একই**। কী লাগানো হলো, সকেট তা জানে না, জানার দরকারও নেই: প্লাগ মিললেই কাজ করে। নতুন কোনো যন্ত্র আবিষ্কার হলেও সকেট নতুন করে বানাতে হয় না। এখানে সকেটের আকার হলো interface, আর সঠিক প্লাগওয়ালা প্রতিটি যন্ত্র হলো সেই interface implement করা একটি class।
>
> এবার একজন মানুষের কয়েকটি **ভূমিকার** কথা ভাবো। রাফি একজন *ছাত্র* (ক্লাস করে), একজন *টিউটর* (পড়ায়), আবার একজন *রক্তদাতা*। প্রতিটি ভূমিকা একটি আলাদা চুক্তি, আর একজন মানুষই তিনটি পালন করছে। জাভাতে এটাই হলো **একটি class-এর একাধিক interface implement করা**।

---

## 3. What is an interface?

An **interface** is a named **contract**: a list of methods that a class promises to provide. It says **what** must be done, not **how**. The class that `implements` the interface decides how.

```java
public interface Payable {
    boolean pay(double amount);     // WHAT every payment method must do
    String getMethodName();
}
```

An interface may contain these members:

| Member | How you write it | Java adds automatically | Has a body? |
|---|---|---|---|
| Abstract method | `boolean pay(double amount);` | `public abstract` | No |
| Constant | `double MAX_AMOUNT = 50000.0;` | `public static final` | (a value) |
| Default method | `default void printReceipt(double amount) { … }` | `public` | Yes |
| Static method | `static boolean isValidAmount(double amount) { … }` | `public` | Yes |

(Since Java 9 an interface can also have `private` helper methods for its default methods. You won't need them yet.)

An interface can **not** have instance fields (it keeps no per-object data), constructors, or objects of its own: `new Payable()` is not allowed.

> **বাংলায়:** **interface** হলো একটি নাম দেওয়া **চুক্তি**: কিছু method-এর তালিকা, যেগুলো একটি class দেবে বলে প্রতিশ্রুতি দেয়। interface বলে **কী** করতে হবে, **কীভাবে** নয়। কীভাবে করবে, তা ঠিক করে যে class interface-টি `implements` করে।
>
> interface-এর ভেতরে থাকতে পারে: **abstract method** (body নেই; জাভা নিজে থেকে `public abstract` ধরে নেয়), **constant** (জাভা নিজে থেকে `public static final` ধরে নেয়), **default method** (body আছে) আর **static method** (body আছে)। (Java 9 থেকে default method-এর সাহায্যের জন্য `private` method-ও রাখা যায়, তবে এখন তোমার এটা লাগবে না।) interface-এ instance field (object-ভিত্তিক তথ্য), constructor বা নিজের object থাকতে পারে না: `new Payable()` লেখা যায় না।

---

## 4. How interfaces work

### 4.1 Writing a contract and implementing it

```java
public interface Refundable {
    void refund(double amount);        // the contract: one method
}

public class MobileWallet implements Refundable {
    private double balance;

    @Override
    public void refund(double amount) {   // the class keeps its promise
        balance = balance + amount;
    }
}
```

- A class signs the contract with the keyword **`implements`**.
- It must write a body for **every** abstract method of the interface.
- Those methods must be **`public`**, because interface methods are automatically public, and you can't make them *less* visible.
- `@Override` is optional but recommended: the compiler then checks that you really match a method of the interface.

> **বাংলায়:** class **`implements`** কি-ওয়ার্ড দিয়ে চুক্তিতে সই করে। তারপর interface-এর **প্রতিটি** abstract method-এর body তাকে লিখতেই হবে। এই method-গুলো অবশ্যই **`public`** হতে হবে, কারণ interface-এর method নিজে থেকেই public, আর তুমি সেগুলোকে এর চেয়ে *কম* উন্মুক্ত করতে পারো না। `@Override` লেখা বাধ্যতামূলক নয়, তবে লেখাই ভালো: তাহলে কম্পাইলার যাচাই করে দেয় যে তুমি সত্যিই interface-এর কোনো method-এর সাথে মিলিয়ে লিখেছ।

### 4.2 The compiler enforces the contract

If a class "forgets" one method, it doesn't compile:

```java
public class CashOnDelivery implements Payable {
    @Override
    public boolean pay(double amount) { return true; }
    // getMethodName() is missing!
}
```

```
error: CashOnDelivery is not abstract and does not override abstract method getMethodName() in Payable
```

That's the **guarantee**: if a class says `implements Payable`, every other part of the program can safely call `pay()` and `getMethodName()` on it.

> **বাংলায়:** কোনো class একটি method লিখতে "ভুলে গেলে" কোড কম্পাইলই হয় না। এটাই interface-এর **নিশ্চয়তা**: কোনো class যদি `implements Payable` লেখে, তাহলে প্রোগ্রামের অন্য যেকোনো অংশ নিশ্চিন্তে তার ওপর `pay()` আর `getMethodName()` ডাকতে পারে।

### 4.3 One class, several interfaces

```java
public class CreditCard implements Payable, Refundable {
    // must write pay(), getMethodName() AND refund()
}
```

List the interfaces after `implements`, separated by commas. The class must keep **all** the promises. A class can also extend a parent class and implement interfaces at the same time; `extends` comes first:

```java
public class SavingsAccount extends BankAccount implements Refundable, Taxable { … }
```

> **বাংলায়:** `implements`-এর পরে কমা দিয়ে একাধিক interface-এর নাম লেখো। তখন class-কে **সবগুলো** চুক্তির প্রতিশ্রুতি রাখতে হবে। একটি class একসাথে একটি parent class extend করতে পারে এবং কয়েকটি interface implement করতে পারে; সেক্ষেত্রে আগে `extends`, তারপর `implements` লিখতে হয়।

### 4.4 Interface constants

```java
public interface Payable {
    double MAX_AMOUNT = 50000.0;   // really: public static final double MAX_AMOUNT
}
```

Every field in an interface is automatically **`public static final`**: exactly the constants you learned in 01-Static-and-Final. Use them through the interface name: `Payable.MAX_AMOUNT`. Trying to change one fails:

```java
Payable.MAX_AMOUNT = 100000.0;   // ✗ error: cannot assign a value to static final variable MAX_AMOUNT
```

And because a field must be `final`, it **must** have a value: `double maxAmount;` in an interface is an error (`= expected`).

> **বাংলায়:** interface-এর প্রতিটি field নিজে থেকেই **`public static final`**, অর্থাৎ ঠিক সেই constant, যা তুমি 01-Static-and-Final টপিকে শিখেছ। এগুলো ব্যবহার করো interface-এর নাম দিয়ে: `Payable.MAX_AMOUNT`। মান বদলানোর চেষ্টা করলে error হয়। আর field যেহেতু `final`, তাই এতে মান দিতেই হবে: interface-এ শুধু `double maxAmount;` লিখলে error (`= expected`)।

### 4.5 Default methods: a method with a body, inside an interface

```java
public interface Payable {
    String getMethodName();

    default void printReceipt(double amount) {
        System.out.println("  Receipt: " + amount + " Tk paid by " + getMethodName());
    }
}
```

A **default method** has a body. Every implementing class gets it **for free**, and may **override** it if it needs something different (our `CashOnDelivery` does).

Why does this exist? Before Java 8, adding one new method to an interface broke **every** class that implemented it, because none of them had written that method. A default method lets an interface grow without breaking old code.

Notice that `printReceipt()` calls `getMethodName()`, an abstract method. That's fine: by the time any object exists, its class has written `getMethodName()`.

> **বাংলায়:** **default method**-এর body থাকে। interface implement করা প্রতিটি class এটা **বিনা পরিশ্রমে** পেয়ে যায়, আর দরকার হলে **override** করে নিজের মতো বদলে নিতে পারে (আমাদের `CashOnDelivery` তা-ই করেছে)।
>
> এটা কেন আছে? Java 8-এর আগে interface-এ একটি নতুন method যোগ করলেই সেটা implement করা **সব** class ভেঙে যেত, কারণ কেউই সেই method লেখেনি। default method থাকায় পুরোনো কোড না ভেঙেই interface-এ নতুন method যোগ করা যায়। খেয়াল করো, `printReceipt()` ভেতরে abstract method `getMethodName()` ডাকছে। এতে সমস্যা নেই: যখনই কোনো object তৈরি হবে, তার class অবশ্যই `getMethodName()` লিখে রেখেছে।

### 4.6 When two default methods clash

What if a class implements two interfaces that **both** have a default method with the same name?

```java
public interface Camera      { default String getInfo() { return "Camera: 50 MP"; } }
public interface MusicPlayer { default String getInfo() { return "Music: MP3 player"; } }

public class Smartphone implements Camera, MusicPlayer { … }
```

Java refuses to guess which one you mean:

```
error: types Camera and MusicPlayer are incompatible;
  class Smartphone inherits unrelated defaults for getInfo() from types Camera and MusicPlayer
```

The fix: override the method in the class. Inside, `InterfaceName.super.method()` calls a specific interface's default version:

```java
@Override
public String getInfo() {
    return model + " | " + Camera.super.getInfo() + " | " + MusicPlayer.super.getInfo();
}
```

> **বাংলায়:** একটি class যদি এমন দুটি interface implement করে, যাদের **দুটোতেই** একই নামের default method আছে, তাহলে জাভা আন্দাজ করে একটা বেছে নেয় না, বরং error দেয়। সমাধান: class-এর ভেতরে method-টি override করো। চাইলে ভেতরে `InterfaceName.super.method()` লিখে নির্দিষ্ট interface-এর default সংস্করণটি ডাকতে পারো, যেমন `Camera.super.getInfo()`।

### 4.7 Static methods in an interface

```java
public interface Payable {
    static boolean isValidAmount(double amount) {
        return amount > 0 && amount <= MAX_AMOUNT;
    }
}

Payable.isValidAmount(1200.0);   // ✓ true: called on the INTERFACE name
```

A static interface method is a **utility** that belongs to the interface itself, like the static methods in 01-Static-and-Final. One important difference from classes: it is **not inherited** by implementing classes. You must always use the interface name:

```java
CreditCard.isValidAmount(100.0);   // ✗ error: cannot find symbol
Payable p = rahimCard;
p.isValidAmount(100.0);            // ✗ error: illegal static interface method call
```

> **বাংলায়:** interface-এর static method হলো interface-এর নিজের একটি **utility** method, ঠিক 01-Static-and-Final টপিকের static method-এর মতো। তবে class-এর সাথে একটি গুরুত্বপূর্ণ পার্থক্য আছে: implement করা class এটা **inherit করে না**। তাই সবসময় interface-এর নাম দিয়েই ডাকতে হবে: `Payable.isValidAmount(...)`। `CreditCard.isValidAmount(...)` বা interface-টাইপের variable দিয়ে ডাকলে error হয়।

### 4.8 An interface as a type (polymorphism)

You can't create an object of an interface, but you **can** use an interface as the **type** of a variable, an array, or a method parameter:

```java
Payable p = new CreditCard("Rahim Uddin", "4321", 20000.0);   // variable
Payable[] methods = { rahimCard, nusratWallet, tanvirCash };   // array

public static void publishResult(Notifier notifier, String[] recipients) { … }   // parameter
```

When you call `methods[i].pay(2500.0)`, Java runs the `pay()` of the **real object** (card, wallet or cash): that's **polymorphism**, exactly as with parent classes in 03-Polymorphism. Writing code against an interface type instead of a specific class is called **programming to an interface**, and it's one of the most important habits of a professional.

One rule to remember: the variable's type decides **which methods you may call**.

```java
Payable asPayable = rahimCard;
asPayable.pay(100.0);       // ✓ pay() is in Payable
asPayable.refund(100.0);    // ✗ error: cannot find symbol (Payable has no refund())
```

To check whether an object has signed a contract, use `instanceof`: `rahimCard instanceof Refundable` is `true`.

> **বাংলায়:** interface-এর object বানানো যায় না, কিন্তু interface-কে variable, array বা method parameter-এর **টাইপ** হিসেবে ঠিকই ব্যবহার করা যায়। `methods[i].pay(2500.0)` ডাকলে জাভা চালায় **আসল object**-এর (কার্ড, ওয়ালেট বা ক্যাশ) `pay()`: এটাই **polymorphism**, ঠিক 03-Polymorphism টপিকে parent class-এর ক্ষেত্রে যেমন দেখেছ। নির্দিষ্ট class-এর বদলে interface-টাইপ দিয়ে কোড লেখাকে বলে **programming to an interface**, আর এটা পেশাদার প্রোগ্রামারের সবচেয়ে গুরুত্বপূর্ণ অভ্যাসগুলোর একটি।
>
> একটা নিয়ম মনে রাখো: variable-এর টাইপ ঠিক করে দেয় **কোন method ডাকা যাবে**। `Payable` টাইপের variable দিয়ে `refund()` ডাকা যায় না, যদিও আসল object-টা (ক্রেডিট কার্ড) refund করতে পারে। কোনো object কোনো চুক্তিতে সই করেছে কি না জানতে `instanceof` ব্যবহার করো।

### 4.9 Functional interfaces: a preview of lambdas

An interface with **exactly one abstract method** is called a **functional interface**. You can mark it with `@FunctionalInterface`, and the compiler then checks that it really has only one:

```java
@FunctionalInterface
public interface DiscountRule {
    double apply(double price);   // the ONE abstract method
}
```

(It may still have default and static methods; only *abstract* methods are counted.) In this topic we implement it with normal classes (`PercentageDiscount`, `FlatDiscount`). Why give it a special name? Because a functional interface can also be implemented with a **lambda**, which you'll learn in 05-Advanced.

**Sneak peek only (you don't need to write this yet):**

```java
DiscountRule halfPrice = price -> price / 2;   // a whole class in one line!
```

> **বাংলায়:** যে interface-এ **ঠিক একটি abstract method** থাকে, তাকে বলে **functional interface**। এর ওপরে `@FunctionalInterface` লিখলে কম্পাইলার যাচাই করে যে সত্যিই একটাই আছে। (default আর static method থাকলেও সমস্যা নেই; শুধু *abstract* method গোনা হয়।) এই টপিকে আমরা এটা সাধারণ class দিয়ে implement করছি। তাহলে আলাদা নাম কেন? কারণ functional interface **lambda** দিয়েও implement করা যায়, যা তুমি 05-Advanced-এ শিখবে। ওপরের লাইনটা শুধু একটু আগাম ঝলক: পুরো একটা class-এর কাজ এক লাইনে! এখনই এটা লিখতে হবে না।

---

## 5. The code: `Main.java` and the payment files, line by line

Open `Payable.java`, `Refundable.java`, `CreditCard.java`, `CashOnDelivery.java` and `Main.java` next to this file. Here is what each important line does.

---

```java
public interface Payable {
    double MAX_AMOUNT = 50000.0;
```

The keyword `interface` instead of `class`. `MAX_AMOUNT` has no `public static final` written, but Java adds all three: it's a constant.

> **বাংলায়:** `class`-এর বদলে কি-ওয়ার্ড `interface`। `MAX_AMOUNT`-এর সামনে `public static final` লেখা নেই, কিন্তু জাভা নিজেই তিনটি যোগ করে নেয়: এটা একটি constant।

---

```java
boolean pay(double amount);

String getMethodName();
```

Two **abstract methods**: no body, just a semicolon. They are automatically `public abstract`. This is the heart of the contract.

> **বাংলায়:** দুটি **abstract method**: কোনো body নেই, শুধু সেমিকোলন। এগুলো নিজে থেকেই `public abstract`। এটাই চুক্তির মূল অংশ।

---

```java
default void printReceipt(double amount) {
    System.out.println("  Receipt: " + amount + " Tk paid by " + getMethodName());
}
```

A **default method**. `CreditCard` and `MobileWallet` don't write it, so they use this version. It calls the abstract `getMethodName()`, which each class has written in its own way.

> **বাংলায়:** এটা একটি **default method**। `CreditCard` আর `MobileWallet` এটা লেখেনি, তাই এই সংস্করণটাই ব্যবহার করে। এটা abstract method `getMethodName()` ডাকে, যা প্রতিটি class নিজের মতো করে লিখেছে।

---

```java
static boolean isValidAmount(double amount) {
    return amount > 0 && amount <= MAX_AMOUNT;
}
```

A **static method** of the interface: one shared rule for every payment method. All three classes call it as `Payable.isValidAmount(amount)`.

> **বাংলায়:** interface-এর একটি **static method**: সব পেমেন্ট পদ্ধতির জন্য একটি সাধারণ নিয়ম। তিনটি class-ই এটা ডাকে `Payable.isValidAmount(amount)` লিখে।

---

```java
public interface Refundable {
    int REFUND_DAYS = 7;
    void refund(double amount);
}
```

A **second, separate** contract. Card and wallet payments can be refunded online; cash can't, so `CashOnDelivery` doesn't sign this one.

> **বাংলায়:** এটা **দ্বিতীয়, আলাদা** একটি চুক্তি। কার্ড আর ওয়ালেটের টাকা অনলাইনে ফেরত দেওয়া যায়, ক্যাশের টাকা যায় না; তাই `CashOnDelivery` এই চুক্তিতে সই করেনি।

---

```java
public class CreditCard implements Payable, Refundable {
```

**One class, two interfaces.** `CreditCard` must now write `pay()`, `getMethodName()` **and** `refund()`, or it won't compile.

> **বাংলায়:** **একটি class, দুটি interface।** এখন `CreditCard`-কে `pay()`, `getMethodName()` **এবং** `refund()` তিনটিই লিখতে হবে, নইলে কম্পাইল হবে না।

---

```java
@Override
public boolean pay(double amount) {
    if (!Payable.isValidAmount(amount)) {
```

The class keeps its promise: `public`, the same name, the same parameter, the same return type. Inside, it uses the interface's static method through the interface name.

> **বাংলায়:** class তার প্রতিশ্রুতি রাখছে: `public`, একই নাম, একই parameter, একই return type। ভেতরে interface-এর static method-টি ব্যবহার করছে interface-এর নাম দিয়ে।

---

```java
public class CashOnDelivery implements Payable {
    …
    @Override
    public void printReceipt(double amount) {
        System.out.println("  Receipt: " + amount + " Tk, to be paid in cash at the door");
    }
```

`CashOnDelivery` signs only `Payable`, and it **overrides the default method** because a cash receipt needs different words.

> **বাংলায়:** `CashOnDelivery` শুধু `Payable`-এ সই করেছে, আর ক্যাশের রসিদে ভিন্ন লেখা দরকার বলে এটা **default method override** করেছে।

---

```java
Payable[] methods = { rahimCard, nusratWallet, tanvirCash };
```

**The most important line in this lesson.** One array of the **interface type** holds three objects of three different classes. The loop below doesn't know or care which class each one is.

> **বাংলায়:** **এটাই এই টপিকের সবচেয়ে গুরুত্বপূর্ণ লাইন।** **interface টাইপের** একটি array-তে তিনটি ভিন্ন class-এর তিনটি object রাখা হয়েছে। নিচের loop জানে না, জানার দরকারও নেই, কোনটা কোন class-এর।

---

```java
if (method.pay(2500.0)) {
    method.printReceipt(2500.0);   // default method (CashOnDelivery overrides it)
}
```

Polymorphism: `method.pay(...)` runs the card's, the wallet's or the cash's own `pay()`. `printReceipt()` runs the default version for the card and wallet, and the overridden version for cash.

> **বাংলায়:** এটা polymorphism: `method.pay(...)` চালায় কার্ড, ওয়ালেট বা ক্যাশের নিজের `pay()`। `printReceipt()`-এর ক্ষেত্রে কার্ড আর ওয়ালেটের জন্য চলে default সংস্করণ, আর ক্যাশের জন্য চলে override করা সংস্করণ।

---

```java
System.out.println("Maximum per payment : " + Payable.MAX_AMOUNT);
System.out.println("Is 75000.0 valid?   : " + Payable.isValidAmount(75000.0));
```

The constant and the static method are used through the **interface name**, without any object.

> **বাংলায়:** constant আর static method দুটোই ব্যবহার করা হয়েছে **interface-এর নাম** দিয়ে, কোনো object ছাড়াই।

---

```java
Refundable[] refundables = { rahimCard, nusratWallet };
```

The **same** `rahimCard` object that sat in the `Payable` array now sits in a `Refundable` array: one object, two "views". Putting `tanvirCash` here would be a compile error, because `CashOnDelivery` never signed `Refundable`.

> **বাংলায়:** যে `rahimCard` object আগে `Payable` array-তে ছিল, **সেই একই** object এখন `Refundable` array-তে: একটি object, দুটি "দৃষ্টিভঙ্গি"। এখানে `tanvirCash` রাখলে compile error হতো, কারণ `CashOnDelivery` কখনো `Refundable`-এ সই করেনি।

---

```java
System.out.println("tanvirCash is Refundable? " + (tanvirCash instanceof Refundable));
```

`instanceof` answers "has this object signed that contract?". Here: `false`.

> **বাংলায়:** `instanceof` প্রশ্নের উত্তর দেয়: "এই object কি ওই চুক্তিতে সই করেছে?" এখানে উত্তর `false`।

---

```java
Payable asPayable = rahimCard;
// asPayable.refund(100.0);   // error: cannot find symbol (Payable has no refund method)
```

The object can refund, but the **variable** is of type `Payable`, and `Payable` has no `refund()`. The variable's type decides what you're allowed to call.

> **বাংলায়:** object-টা refund করতে পারে, কিন্তু **variable**-এর টাইপ `Payable`, আর `Payable`-এ `refund()` নেই। কোন method ডাকা যাবে, তা ঠিক করে variable-এর টাইপ।

---

## 6. Expected output

### `java Main.java`

```
=== Order 1: three customers each pay 2500.0 Tk ===
Credit card ****4321:
  Card ****4321 charged 2500.0 Tk. Credit left: 17500.0
  Receipt: 2500.0 Tk paid by Credit card ****4321
Mobile wallet 01700-000111:
  Wallet 01700-000111 paid 2500.0 Tk. Balance left: 500.0
  Receipt: 2500.0 Tk paid by Mobile wallet 01700-000111
Cash on delivery:
  Order confirmed. The delivery person will collect 2500.0 Tk.
  Receipt: 2500.0 Tk, to be paid in cash at the door

=== Order 2: Nusrat pays 1000.0 Tk ===
Mobile wallet 01700-000111:
  Refused: wallet balance is only 500.0 Tk.

=== Interface constant and static method ===
Maximum per payment : 50000.0
Is 1200.0 valid?    : true
Is 75000.0 valid?   : false
Credit card ****4321:
  Refused: 75000.0 is not a valid amount.

=== Refunds (allowed within 7 days) ===
  Refunded 500.0 Tk to card ****4321. Credit left: 18000.0
  Refunded 500.0 Tk to wallet 01700-000111. Balance: 1000.0

=== Who implements what? ===
rahimCard  is Payable?    true
rahimCard  is Refundable? true
tanvirCash is Payable?    true
tanvirCash is Refundable? false
Credit card ****4321 belongs to Rahim Uddin
```

**Why is the cash receipt worded differently?** The card and the wallet use the **default** `printReceipt()` from `Payable`; `CashOnDelivery` **overrides** it. The loop calls the same method on all three.

**Why was Nusrat's second payment refused?** The wallet's own `pay()` checks its balance: after paying 2500.0 out of 3000.0, only 500.0 was left. The interface only promises that `pay()` *exists*; each class decides what it does.

> **বাংলায়:** **ক্যাশের রসিদের লেখা আলাদা কেন?** কার্ড আর ওয়ালেট `Payable`-এর **default** `printReceipt()` ব্যবহার করে, কিন্তু `CashOnDelivery` এটা **override** করেছে। loop কিন্তু তিনজনের ওপর একই method ডেকেছে।
>
> **নুসরাতের দ্বিতীয় পেমেন্ট কেন বাতিল হলো?** ওয়ালেটের নিজের `pay()` ব্যালেন্স যাচাই করে: 3000.0 থেকে 2500.0 দেওয়ার পর বাকি ছিল মাত্র 500.0। interface শুধু প্রতিশ্রুতি দেয় যে `pay()` *আছে*; সেটা আসলে কী করবে, তা প্রতিটি class নিজে ঠিক করে।

### `java Practice.java`

```
=== Example 1: Social Media Reactions ===
Nusrat's photo shared to Messenger
Nusrat's photo shared to WhatsApp
Photo by Nusrat "Sunset at Cox's Bazar": 3 likes, 2 shares
Comment by Arif "Beautiful!": 2 likes

=== Example 2: Result Notifications ===
Sending via Email to 2 students:
  [Email] To: nusrat@dsu.edu | Subject: Notice | CSE 2nd semester results are published.
  [Email] To: arif@dsu.edu | Subject: Notice | CSE 2nd semester results are published.
Sending via SMS to 3 students:
  [SMS] 01711-000001: CSE 2nd semester results are published.
  [SMS] 01811-000002: CSE 2nd semester results are published.
  [SMS] 01911-000003: CSE 2nd semester results are published.

=== Example 3: Discount Rules (functional interface) ===
10% student discount: 2000.0 -> 1800.0
300 Tk coupon: 2000.0 -> 1700.0
Eid sale 25%: 2000.0 -> 1500.0
2500 Tk coupon: 2000.0 -> 0.0

=== Example 4: Smartphone (default method clash) ===
Nova X5 took a photo.
Nova X5 is playing "Ami Banglay Gaan Gai".
Phone info : Nova X5 | Camera: 50 MP | Music: MP3 player
Camera view: Nova X5 | Camera: 50 MP | Music: MP3 player
```

In Example 2, the line `Sending via … to … students:` comes from the **default** method `sendToAll()`, written once in `Notifier`; the lines below it come from each class's own `send()`. In Example 4, `camera.getInfo()` prints the **Smartphone's** version, not just `Camera: 50 MP`: the variable is a `Camera`, but the object is a `Smartphone`, and Java always runs the object's own method.

> **বাংলায়:** Example 2-এ `Sending via … to … students:` লাইনটি আসে `Notifier`-এ একবার লেখা **default** method `sendToAll()` থেকে; তার নিচের লাইনগুলো আসে প্রতিটি class-এর নিজের `send()` থেকে। Example 4-এ `camera.getInfo()` শুধু `Camera: 50 MP` না দেখিয়ে **Smartphone**-এর সংস্করণ দেখিয়েছে: variable-টা `Camera` টাইপের হলেও object-টা আসলে `Smartphone`, আর জাভা সবসময় object-এর নিজের method-ই চালায়।

---

## 7. Common mistakes and how to fix them

These are the **real** messages the Java compiler prints.

| # | Mistake | Compiler says | Fix |
|---|---|---|---|
| 1 | Not writing every method of the interface | `CashOnDelivery is not abstract and does not override abstract method getMethodName() in Payable` | Implement **all** abstract methods |
| 2 | Implementing a method without `public`: `String getMethodName() { … }` | `getMethodName() in CashOnDelivery cannot implement getMethodName() in Payable` and on the next line `attempting to assign weaker access privileges; was public` | Add `public` |
| 3 | Creating an object of an interface: `new Payable()` | `Payable is abstract; cannot be instantiated` | Create an object of an implementing class: `Payable p = new CreditCard(…);` |
| 4 | Giving an abstract interface method a body | `interface abstract methods cannot have body` | End it with `;`, or make it a `default` method if a body is really wanted |
| 5 | Changing an interface constant: `Payable.MAX_AMOUNT = 100000.0;` | `cannot assign a value to static final variable MAX_AMOUNT` | Interface fields are constants. Keep changing data in a class instead |
| 6 | A field without a value in an interface: `double maxAmount;` | `= expected` | Give it a value (it's a constant), or move the field into a class |
| 7 | Mixing up the keywords: `class CashOnDelivery extends Payable` / `class Savings implements Account` (where `Account` is a class) | `no interface expected here` / `interface expected here` | A class **extends** a class and **implements** an interface |
| 8 | Two interfaces with the same default method, not overridden | `types Camera and MusicPlayer are incompatible;` and `class Smartphone inherits unrelated defaults for getInfo() from types Camera and MusicPlayer` | Override the method in the class; use `Camera.super.getInfo()` to reuse a version |
| 9 | Calling a static interface method on a class or a variable: `CreditCard.isValidAmount(100.0)` / `p.isValidAmount(100.0)` | `cannot find symbol` / `illegal static interface method call` | Always use the interface name: `Payable.isValidAmount(100.0)` |
| 10 | Calling a method the variable's type doesn't have: `asPayable.refund(100.0);` | `cannot find symbol` … `symbol: method refund(double)` … `location: variable asPayable of type Payable` | Use a variable of the right type: `Refundable r = rahimCard; r.refund(100.0);` |
| 11 | Putting an object where its class never signed the interface: `Refundable[] refundables = { rahimCard, tanvirCash };` | `incompatible types: CashOnDelivery cannot be converted to Refundable` | Only objects whose class `implements Refundable` can go there |
| 12 | `@FunctionalInterface` on an interface with two abstract methods | `Unexpected @FunctionalInterface annotation`, then `DiscountRule is not a functional interface` and `multiple non-overriding abstract methods found in interface DiscountRule` | Keep exactly one abstract method, or remove the annotation |

**Tip:** like in earlier topics, the compiler doesn't always show every error at once. Fix the ones it reports, compile again, and new ones may appear.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: interface-এর সব method না লেখা; implement করার সময় `public` লিখতে ভুলে যাওয়া; `new` দিয়ে interface-এর object বানাতে চাওয়া; abstract method-এ body দেওয়া; interface-এর constant বদলানোর চেষ্টা; `extends` আর `implements` গুলিয়ে ফেলা (class **extends** class, class **implements** interface); দুটি interface-এর একই নামের default method override না করা; static interface method-কে interface-এর নাম ছাড়া অন্যভাবে ডাকা; variable-এর টাইপে নেই এমন method ডাকা; আর `@FunctionalInterface`-ওয়ালা interface-এ একাধিক abstract method রাখা।
>
> কম্পাইলারের error message মনোযোগ দিয়ে পড়ো: কোন class, কোন method আর কোন interface নিয়ে সমস্যা, সব বলে দেয়। আগের টপিকগুলোর মতোই, কম্পাইলার সব error একবারে নাও দেখাতে পারে; যেগুলো দেখায় সেগুলো ঠিক করে আবার কম্পাইল করো।

---

## 8. Comparing similar ideas

### Abstract class vs interface (a quick recap from 04-Abstraction)

| | Abstract class | Interface |
|---|---|---|
| Keyword to use it | `extends` (only **one**) | `implements` (**many**) |
| Instance fields (per-object data) | Yes | No, only constants |
| Constructors | Yes | No |
| Methods with a body | Yes (normal methods) | Only `default`, `static` (and `private`) |
| Relationship it describes | "**is a**" (a `SavingsAccount` *is a* `BankAccount`) | "**can do**" (a `CreditCard` *can* pay, *can* refund) |
| Choose it when | Related classes share data and code | Unrelated classes must share a capability |

> **বাংলায়:** abstract class `extends` দিয়ে মাত্র **একটি** নেওয়া যায়, এতে instance field আর constructor থাকতে পারে; এটা "**is a**" সম্পর্ক বোঝায়, আর সম্পর্কিত class-গুলো যখন একই data আর কোড ভাগ করে, তখন এটা বেছে নাও। interface `implements` দিয়ে **অনেকগুলো** নেওয়া যায়, এতে শুধু constant থাকে, constructor থাকে না; এটা "**can do**" (করতে পারে) সম্পর্ক বোঝায়, আর সম্পর্কহীন class-গুলোকে যখন একই ক্ষমতা দিতে হয়, তখন এটা বেছে নাও।

### `extends` vs `implements`

| Code | Allowed? |
|---|---|
| `class A extends B` (B is a class) | ✓ only one parent class |
| `class A implements X, Y` (X, Y are interfaces) | ✓ as many as you like |
| `class A extends B implements X, Y` | ✓ `extends` first, then `implements` |
| `interface X extends Y, Z` (all interfaces) | ✓ an interface can extend several interfaces |
| `class A extends X` (X is an interface) | ✗ `no interface expected here` |
| `class A implements B` (B is a class) | ✗ `interface expected here` |

> **বাংলায়:** class একটি class-কে **extends** করে (মাত্র একটি), আর interface-কে **implements** করে (যত খুশি)। দুটো একসাথে করলে আগে `extends`, পরে `implements`। আর একটি interface অন্য interface-কে `extends` করতে পারে, এমনকি একাধিককেও। উল্টাপাল্টা করলে কম্পাইলার error দেয়।

### The four kinds of members in an interface

| | Abstract method | Default method | Static method | Constant |
|---|---|---|---|---|
| Has a body / value? | No | Yes | Yes | Yes (a value) |
| Must implementing classes write it? | **Yes** | No (may override) | No (can't override) | No |
| How to use it | `obj.pay(…)` | `obj.printReceipt(…)` | `Payable.isValidAmount(…)` | `Payable.MAX_AMOUNT` |
| Inherited by implementing classes? | Yes (as a duty) | Yes | **No** | Yes |

> **বাংলায়:** interface-এ চার ধরনের member থাকে। **abstract method**-এর body নেই, implement করা class-কে এটা লিখতেই হবে। **default method**-এর body আছে, class চাইলে override করতে পারে। **static method**-এর body আছে, কিন্তু এটা inherit হয় না, তাই শুধু interface-এর নাম দিয়ে ডাকতে হয়। আর **constant** হলো `public static final` মান।

### Class-type variable vs interface-type variable

| | `CreditCard card = …` | `Payable p = …` |
|---|---|---|
| Can hold | Only `CreditCard` objects (and its subclasses) | **Any** object whose class implements `Payable` |
| Methods you can call | All public methods of `CreditCard` | Only the methods of `Payable` |
| Good for | Code that needs card-specific features | General code: checkouts, loops, method parameters |

> **বাংলায়:** `CreditCard` টাইপের variable-এ শুধু `CreditCard` object রাখা যায়, তবে তার সব public method ডাকা যায়। `Payable` টাইপের variable-এ `Payable` implement করা **যেকোনো** class-এর object রাখা যায়, কিন্তু শুধু `Payable`-এর method-গুলোই ডাকা যায়। সাধারণ কোডের (চেকআউট, loop, method parameter) জন্য interface টাইপই ভালো।

### Normal interface vs functional interface

| | Normal interface | Functional interface |
|---|---|---|
| Abstract methods | Any number | **Exactly one** |
| Annotation | None | `@FunctionalInterface` (optional, but lets the compiler check) |
| Implemented by | Classes | Classes **or** lambdas (05-Advanced) |
| Examples | `Payable`, `Notifier` | `DiscountRule` |

> **বাংলায়:** সাধারণ interface-এ যতগুলো খুশি abstract method থাকতে পারে, আর এটা class দিয়ে implement করা হয়। functional interface-এ abstract method থাকে **ঠিক একটি**; `@FunctionalInterface` লিখলে কম্পাইলার সেটা যাচাই করে, আর এটা class দিয়ে অথবা (05-Advanced-এ শিখবে) lambda দিয়েও implement করা যায়।

---

## 9. How to run

**In the terminal.** The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/04-Intermediate/02-Interfaces"

java Main.java        # also compiles the five payment files automatically
java Practice.java    # also compiles the thirteen files Practice uses
```

Since Java 22, `java Main.java` looks in the same folder for any other class or interface the program uses (`Payable` → `Payable.java`) and compiles it too. That only works because each class and interface lives in its **own file** with the **same name**.

The classic two-step way also works: `javac *.java` compiles every file in the folder, then `java Main` runs it. It leaves `.class` files behind; you can delete them afterwards with `rm *.class`.

**In VS Code:** open `Main.java` (or `Practice.java`) and click the small **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। Java 22 থেকে `java Main.java` চালালে জাভা একই ফোল্ডারে প্রোগ্রামের ব্যবহার করা অন্য class আর interface-এর ফাইলও (যেমন `Payable.java`) খুঁজে নিয়ে নিজেই কম্পাইল করে। এটা কাজ করে কারণ প্রতিটি class আর interface তার **নিজের নামের আলাদা ফাইলে** আছে।
>
> পুরোনো দুই ধাপের নিয়মও চলে: `javac *.java` দিয়ে সব ফাইল কম্পাইল করো, তারপর `java Main`। এতে ফোল্ডারে `.class` ফাইল তৈরি হয়; পরে চাইলে `rm *.class` দিয়ে মুছে ফেলতে পারো। VS Code-এ `main` method-এর ওপরে **Run** লেখাটিতে ক্লিক করলেও চলবে।

---

## 10. Looking ahead

- **03-Strings:** the `String` class itself implements interfaces, for example `Comparable<String>`. That's where its `compareTo()` method comes from, so strings can be sorted.
- **04-Exception-Handling:** try-with-resources works with any object whose class implements the `AutoCloseable` interface. The contract guarantees a `close()` method.
- **05-Advanced / 01-Collections:** `List`, `Set` and `Map` are **interfaces**. You'll write `List<String> names = new ArrayList<>();`: an interface type on the left, a class on the right, exactly like `Payable p = new CreditCard(…)`. Lambdas will let you implement functional interfaces such as `Comparator` in one line.
- **06-Design-Patterns:** our `DiscountRule` is already the **Strategy** pattern: swap the rule object, keep the rest of the code unchanged.

> **বাংলায়:** **Strings** টপিকে দেখবে `String` class নিজেই কয়েকটি interface implement করে, যেমন `Comparable<String>`; এখান থেকেই আসে `compareTo()` method, যার জন্য String সাজানো যায়। **Exception Handling**-এ try-with-resources কাজ করে সেই সব object-এর সাথে, যাদের class `AutoCloseable` interface implement করে। **Collections**-এ `List`, `Set`, `Map` সবই **interface**; তুমি লিখবে `List<String> names = new ArrayList<>();`, অর্থাৎ বাঁ পাশে interface টাইপ আর ডান পাশে class, ঠিক `Payable p = new CreditCard(…)`-এর মতো। আর **Design Patterns**-এ দেখবে আমাদের `DiscountRule` আসলে **Strategy** pattern: নিয়মের object বদলাও, বাকি কোড একই থাকবে।

---

## 11. Quick revision notes

- An **interface** is a contract: it says **what** a class must do, not **how**.
- A class signs it with **`implements`** and must write **every** abstract method, as **`public`**.
- A class can **extend one** class but **implement many** interfaces: `class A extends B implements X, Y`.
- Interface methods without a body are automatically **`public abstract`**; interface fields are automatically **`public static final`** constants.
- A **default** method has a body; classes get it for free and may override it. Two clashing defaults must be overridden (`X.super.method()` reuses one).
- A **static** interface method is called only through the interface name (`Payable.isValidAmount(…)`); it is **not inherited**.
- You can't write `new Payable()`, but you **can** use `Payable` as the type of a variable, array or parameter: that's polymorphism.
- The **variable's type** decides which methods you may call; the **object's class** decides which code runs.
- A **functional interface** has exactly **one** abstract method (`@FunctionalInterface`); lambdas (05-Advanced) implement it in one line.
- **Exam tip:** "Abstract class vs interface" is a favourite question. Key points: `extends` one vs `implements` many; fields and constructors vs constants only; "is a" vs "can do".
- **Exam tip:** "Can we create an object of an interface?" No, but we can create a variable of the interface type that refers to an object of an implementing class.

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো একবার পড়ে নাও: interface হলো চুক্তি, যা বলে **কী** করতে হবে, **কীভাবে** নয়; class `implements` দিয়ে সই করে আর প্রতিটি abstract method `public` করে লেখে; একটি class একটিমাত্র class extend করতে পারে কিন্তু অনেক interface implement করতে পারে; interface-এর field মানেই `public static final` constant; default method-এর body আছে, static method শুধু interface-এর নাম দিয়ে ডাকা যায়; interface-এর object বানানো যায় না, কিন্তু interface টাইপের variable বানানো যায়; variable-এর টাইপ ঠিক করে কোন method ডাকা যাবে, আর object-এর class ঠিক করে কোন কোড চলবে; functional interface-এ abstract method ঠিক একটি। ভাইভায় "abstract class আর interface-এর পার্থক্য কী?" খুব কমন প্রশ্ন: একটি `extends` বনাম অনেক `implements`; field ও constructor বনাম শুধু constant; "is a" বনাম "can do"।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Check your work against **`Solutions.md`** only after you've tried, then tell me when you're done and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। নিজে চেষ্টা করার পরেই কেবল **`Solutions.md`** খুলে মিলিয়ে দেখো, আর শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
