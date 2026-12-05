# 03 · Polymorphism

**Roadmap:** 02-Inheritance → **03-Polymorphism** → 04-Abstraction → 04-Intermediate / 01-Static-and-Final

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: an online shop's checkout and payments |
| `Checkout.java`, `Payment.java`, `CardPayment.java`, `BkashPayment.java`, `CashPayment.java` | The classes used by `Main.java` |
| `Practice.java` | Five more examples: shapes, overloaded results, a social media feed, discounts, compile time vs runtime |
| `Shape.java`, `Circle.java`, `Rectangle.java`, `Triangle.java`, `Post.java`, `PhotoPost.java`, `VideoPost.java`, `Discount.java`, `PercentageDiscount.java`, `FlatDiscount.java` | The classes used by `Practice.java` |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've tried each exercise |

---

## 1. Why do we need polymorphism?

An online shop accepts **card**, **bKash** and **cash on delivery**. Without polymorphism, the payment code turns into a chain of `if`s:

```java
if (method.equals("card")) {
    // charge the card, add the bank fee ...
} else if (method.equals("bkash")) {
    // send OTP, transfer from the phone number ...
} else if (method.equals("cash")) {
    // tell the delivery person ...
}
```

And the same chain appears again in the receipt code, the refund code, the order history… When the shop adds **Nagad**, someone has to find and edit **every** chain. Miss one, and you have a bug.

There's a smaller problem too: calculating a total for one item, for several pieces, or with a discount would need three different method names (`totalForOne`, `totalForMany`, `totalWithDiscount`) that all mean "calculate the total".

**Polymorphism** solves both:

- With **overriding**, you write `payment.pay(amount);` **once**. Each kind of payment object knows how to pay itself. Adding Nagad means adding one new class; the existing code doesn't change.
- With **overloading**, one name, `calculateTotal(...)`, works with different inputs.

> **বাংলায়:** একটা অনলাইন শপে কার্ড, বিকাশ আর ক্যাশ অন ডেলিভারি, তিনভাবেই পেমেন্ট নেওয়া হয়। polymorphism ছাড়া কোড হয়ে যায় `if`-এর লম্বা শিকল, আর একই শিকল রসিদ, রিফান্ড, অর্ডার হিস্ট্রি, সব জায়গায় বারবার লিখতে হয়। শপ যখন **নগদ** যোগ করবে, তখন **প্রতিটি** শিকল খুঁজে খুঁজে বদলাতে হবে; একটা বাদ পড়লেই bug। আরেকটা ছোট সমস্যা: এক পিস, কয়েক পিস, বা ছাড়সহ মোট দাম হিসাবের জন্য তিনটা আলাদা method নাম লাগত, অথচ সবগুলোর মানে একই: "মোট দাম হিসাব করো"। **Polymorphism** দুটো সমস্যারই সমাধান: **overriding** দিয়ে `payment.pay(amount);` মাত্র **একবার** লিখলেই হয়, প্রতিটি পেমেন্ট অবজেক্ট নিজেই জানে কীভাবে পেমেন্ট করতে হয়, আর নগদ যোগ করতে শুধু একটা নতুন ক্লাস লাগে; পুরোনো কোড বদলায় না। আর **overloading** দিয়ে একটাই নাম `calculateTotal(...)` ভিন্ন ভিন্ন ইনপুটের সাথে কাজ করে।

---

## 2. A real-world example: "Please pay" at the counter

At a shop counter, the cashier says the same two words to everyone: **"Please pay."**

- A customer with a **card** taps it on the machine.
- A customer with **bKash** scans the QR code and enters a PIN.
- A customer with **cash** hands over notes.

The cashier doesn't need to know how each method works inside. One request, **many forms** of response. That's exactly what the word means: *poly* = many, *morph* = form.

You behave polymorphically too: when someone says "introduce yourself", you answer differently in a viva, at a job interview and at a family dinner. Same request, different behaviour depending on the situation.

> **বাংলায়:** দোকানের কাউন্টারে ক্যাশিয়ার সবাইকে একই কথা বলেন: **"বিলটা দিন।"** কার্ড থাকলে কেউ মেশিনে কার্ড ছোঁয়ায়, বিকাশ থাকলে কেউ QR কোড স্ক্যান করে PIN দেয়, আর কেউ নগদ টাকা দেয়। প্রতিটি পদ্ধতি ভেতরে কীভাবে কাজ করে, ক্যাশিয়ারের তা জানার দরকার নেই। একটা অনুরোধ, **অনেক রূপের** সাড়া; শব্দটার মানেও তাই: *poly* = অনেক, *morph* = রূপ। তুমি নিজেও এমন: "নিজের পরিচয় দাও" শুনলে ভাইভায়, চাকরির ইন্টারভিউতে আর পারিবারিক দাওয়াতে তুমি ভিন্ন ভিন্নভাবে উত্তর দাও।

---

## 3. What is polymorphism?

**Polymorphism** is the ability of **one method name** (or one variable) to **behave in different ways** depending on the inputs or on the actual object. Java has two kinds:

| | Compile-time polymorphism | Runtime polymorphism |
|---|---|---|
| Also called | Static polymorphism, **early binding** | Dynamic polymorphism, **late binding** |
| How you write it | **Method overloading**: same name, different parameter lists, usually in one class | **Method overriding**: a child class redefines a parent's method |
| Who decides which method runs? | The **compiler**, from the arguments | The **JVM** while the program runs, from the actual object |
| Example here | `calculateTotal(450.0)` vs `calculateTotal(450.0, 3)` | `payment.pay(2000)` on a card, bKash or cash object |

> **বাংলায়:** **Polymorphism** হলো **একটি method নামের** (বা একটি ভেরিয়েবলের) ইনপুট বা আসল অবজেক্ট অনুযায়ী **ভিন্ন ভিন্ন আচরণ** করার ক্ষমতা। জাভায় এর দুটি ধরন। **Compile-time polymorphism** (static বা early binding) আসে **method overloading** থেকে: একই নাম, ভিন্ন parameter list; কোন method চলবে তা **কম্পাইলার** argument দেখে ঠিক করে। **Runtime polymorphism** (dynamic বা late binding) আসে **method overriding** থেকে: child ক্লাস parent-এর method নতুন করে লেখে; কোনটা চলবে তা প্রোগ্রাম চলার সময় **JVM** আসল অবজেক্ট দেখে ঠিক করে।

---

## 4. How polymorphism works

### 4.1 Method overloading (compile-time)

Several methods in the same class share **one name** but have **different parameter lists**:

```java
public double calculateTotal(double price) { ... }
public double calculateTotal(double price, int quantity) { ... }
public double calculateTotal(double price, int quantity, double discountPercent) { ... }
public double calculateTotal(double[] prices) { ... }
```

The parameter lists must differ in at least one of: the **number** of parameters, their **types**, or their **order**. The **return type alone doesn't count**: two methods that differ only in return type are a compile error.

```java
checkout.calculateTotal(450.0);          // calls version 1
checkout.calculateTotal(450.0, 3);       // calls version 2
checkout.calculateTotal(450.0, 3, 10);   // calls version 3
```

The compiler looks at the arguments and picks the matching version **before the program runs**. If no version matches exactly, it tries automatic widening (e.g. an `int` can become a `double`). You already use overloading every day: `println(int)`, `println(double)` and `println(String)` are different methods with one name.

> **বাংলায়:** একই ক্লাসে কয়েকটি method-এর **নাম এক**, কিন্তু **parameter list আলাদা**: parameter-এর **সংখ্যা**, **টাইপ**, বা **ক্রম**, এর অন্তত একটা ভিন্ন হতে হবে। শুধু return type আলাদা হলে চলবে না, সেটা compile error। কম্পাইলার argument দেখে প্রোগ্রাম চলার **আগেই** ঠিক করে কোন সংস্করণ চলবে; হুবহু মিল না পেলে স্বয়ংক্রিয় রূপান্তর চেষ্টা করে (যেমন `int` থেকে `double`)। তুমি প্রতিদিনই overloading ব্যবহার করো: `println(int)`, `println(double)`, `println(String)` আসলে একই নামের আলাদা আলাদা method।

### 4.2 Method overriding (runtime)

A child class gives its **own version** of a method it inherited, with the **same name and the same parameter list**:

```java
public class Payment {
    public void pay(double amount) {
        System.out.println(customerName + " paid " + amount + " Tk.");
    }
}

public class BkashPayment extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("[bKash] " + getCustomerName() + ": " + amount + " Tk sent from " + phoneNumber);
    }
}
```

You met this in Inheritance (`withdraw()`, `displayInfo()`, `toString()`). Here you'll see its real power: **the right version is picked automatically while the program runs.**

> **বাংলায়:** child ক্লাস inherit করা কোনো method-এর **নিজস্ব সংস্করণ** লেখে, **একই নাম আর একই parameter list** দিয়ে। Inheritance টপিকে এটা দেখেছ (`withdraw()`, `displayInfo()`, `toString()`)। এখানে দেখবে এর আসল শক্তি: প্রোগ্রাম চলার সময় **সঠিক সংস্করণটা নিজে থেকেই বেছে নেওয়া হয়।**

### 4.3 `@Override`: let the compiler check you

```java
@Override
public void Pay(double amount) { ... }   // error: method does not override or implement a method from a supertype
```

`@Override` tells the compiler: *"This method is supposed to replace a parent method."* If you misspell the name (`Pay` instead of `pay`) or change the parameters, the compiler stops you. **Without** `@Override`, the misspelled method compiles silently as a brand-new method, the parent's `pay()` keeps running, and you're left wondering why. Always write it.

> **বাংলায়:** `@Override` কম্পাইলারকে বলে: "এই method parent-এর একটা method-কে বদলানোর কথা।" নামে বানান ভুল করলে (`pay`-এর বদলে `Pay`) বা parameter বদলে ফেললে কম্পাইলার সাথে সাথে আটকে দেয়। `@Override` **না** লিখলে ভুল নামের method-টা চুপচাপ একটা নতুন method হিসেবে কম্পাইল হয়ে যায়, parent-এর `pay()`-ই চলতে থাকে, আর তুমি বুঝতেই পারো না কেন। তাই সবসময় লিখবে।

### 4.4 The rules of overriding

| # | Rule | If you break it, the compiler says |
|---|---|---|
| 1 | Same name and **same parameter list** (number, types, order) | With `@Override`: `method does not override or implement a method from a supertype` |
| 2 | Same **return type** (or a subclass of it) | `return type int is not compatible with void` |
| 3 | Access can stay the same or become **more open**, never more closed (`public` can't become default, `protected` or `private`) | `attempting to assign weaker access privileges; was public` |
| 4 | A **`final`** method can't be overridden | `overridden method is final` |
| 5 | **`private`** methods aren't inherited, so they can't be overridden | (a method with the same name in the child is just a new method) |
| 6 | **Constructors** are never overridden (they aren't inherited) | |
| 7 | **`static`** methods belong to the class, not the object: a child's static method with the same name *hides* the parent's, it doesn't override it | (more in 04-Intermediate / 01-Static-and-Final) |

There's one more rule about exceptions; you'll meet it when you study exception handling.

> **বাংলায়:** overriding-এর নিয়ম: (১) নাম আর parameter list হুবহু এক হতে হবে। (২) return type একই হতে হবে (অথবা তার subclass)। (৩) access একই রাখা যায় বা আরও খোলা করা যায়, কিন্তু কখনো আরও বন্ধ করা যায় না: `public` method child-এ default, `protected` বা `private` হতে পারবে না। (৪) `final` method override করা যায় না। (৫) `private` method inherit-ই হয় না, তাই override-ও হয় না। (৬) constructor কখনো override হয় না। (৭) `static` method অবজেক্টের নয়, ক্লাসের; child-এ একই নামের static method parent-এরটাকে override করে না, শুধু আড়াল (hide) করে (Static and Final টপিকে বিস্তারিত)। exception নিয়ে আরও একটা নিয়ম আছে, সেটা exception handling শেখার সময় দেখবে।

### 4.5 Upcasting: a child object in a parent variable

```java
Payment payment = new CardPayment("Rahim", "4821");
```

The **variable** is a `Payment`; the **object** is a `CardPayment`. This is called **upcasting** ("up" the family tree), and it's **always allowed and automatic**, because a CardPayment **is a** Payment.

But the compiler only knows the variable's type. Through a `Payment` variable you can call only methods that `Payment` declares:

```java
payment.pay(2000);              // OK: Payment has pay()
payment.getLastFourDigits();    // error: cannot find symbol (Payment has no such method)
```

> **বাংলায়:** এখানে **ভেরিয়েবলটা** `Payment` টাইপের, কিন্তু **অবজেক্টটা** `CardPayment`। একে বলে **upcasting** (পারিবারিক গাছ বেয়ে "ওপরের" টাইপে রাখা), আর এটা **সবসময় বৈধ এবং স্বয়ংক্রিয়**, কারণ CardPayment একটি Payment। তবে কম্পাইলার শুধু ভেরিয়েবলের টাইপটা জানে, তাই `Payment` ভেরিয়েবল দিয়ে শুধু সেই method-গুলোই ডাকা যায় যেগুলো `Payment`-এ আছে; `getLastFourDigits()` ডাকলে error আসে।

### 4.6 Dynamic method dispatch: the object decides

```java
Payment[] payments = {
    new CardPayment("Nusrat", "1234"),
    new BkashPayment("Karim", "01700-000001"),
    new CashPayment("Mitu")
};
for (int i = 0; i < payments.length; i++) {
    payments[i].pay(amounts[i]);     // ONE line, THREE different methods
}
```

When the program runs, the JVM looks at the **actual object** in each slot and runs **that object's** `pay()`. This is **dynamic method dispatch**, and it's the heart of runtime polymorphism. Remember this sentence:

> **The variable's type decides WHAT you are allowed to call. The object's type decides WHICH version runs.**

> **বাংলায়:** প্রোগ্রাম চলার সময় JVM অ্যারের প্রতিটি ঘরের **আসল অবজেক্টটা** দেখে এবং **সেই অবজেক্টের** `pay()` চালায়। একে বলে **dynamic method dispatch**, এটাই runtime polymorphism-এর প্রাণ। এক লাইন কোড, কিন্তু তিনবার তিনটি আলাদা method চলে। এই বাক্যটা মনে রাখো: **ভেরিয়েবলের টাইপ ঠিক করে তুমি কী ডাকতে পারবে; অবজেক্টের টাইপ ঠিক করে কোন সংস্করণটা চলবে।**

### 4.7 `instanceof` and downcasting

Sometimes you need a child-only method, like `sendOtp()` on a `BkashPayment`. First **check** the object's real type with `instanceof`, then **cast** the reference down:

```java
if (p instanceof BkashPayment) {               // is the real object a BkashPayment?
    BkashPayment bkash = (BkashPayment) p;     // downcast: now we can use bKash-only methods
    bkash.sendOtp();
}
```

**Downcasting** ("down" the family tree) must be written explicitly with `(ChildType)`, because it can fail. If the object isn't really that type, the program **crashes at runtime**:

```java
CardPayment wrong = (CardPayment) payments[1];   // payments[1] is a BkashPayment
// Exception in thread "main" java.lang.ClassCastException: class BkashPayment cannot be cast to class CardPayment (…)
```

That's why you always check with `instanceof` first.

> **বাংলায়:** কখনো কখনো child-এর নিজস্ব method দরকার হয়, যেমন `BkashPayment`-এর `sendOtp()`। তখন আগে `instanceof` দিয়ে **যাচাই** করো অবজেক্টটা আসলে কোন টাইপের, তারপর reference-টাকে নিচের টাইপে **cast** করো। একে বলে **downcasting**। এটা `(ChildType)` লিখে নিজে করতে হয়, কারণ এটা ব্যর্থ হতে পারে: অবজেক্ট আসলে সেই টাইপের না হলে প্রোগ্রাম চলার সময় `ClassCastException` দিয়ে **ক্র্যাশ** করে। তাই আগে সবসময় `instanceof` দিয়ে যাচাই করবে।

### 4.8 Pattern-matching `instanceof`: the modern shortcut

Since Java 16 you can check and cast in **one step**:

```java
if (payments[i] instanceof CardPayment card) {
    System.out.println(card.getLastFourDigits());   // 'card' is already a CardPayment
}
```

`card` is a new variable that exists only inside the `if`, and only when the check succeeds. It does exactly what the classic form does, with less typing and no chance of casting to the wrong type. Learn the **classic form first** (exams and older code use it), then enjoy the shortcut.

> **বাংলায়:** Java 16 থেকে যাচাই আর cast **এক ধাপেই** করা যায়: `if (payments[i] instanceof CardPayment card)`। এখানে `card` একটা নতুন ভেরিয়েবল, যা শুধু ওই `if`-এর ভেতরে থাকে এবং যাচাই সফল হলেই তৈরি হয়। ক্লাসিক পদ্ধতির কাজই করে, কিন্তু কম লিখতে হয় আর ভুল টাইপে cast করার সুযোগ থাকে না। আগে **ক্লাসিক পদ্ধতিটা** ভালো করে শেখো (পরীক্ষায় আর পুরোনো কোডে ওটাই থাকে), তারপর শর্টকাটটা ব্যবহার করো।

### 4.9 Compile time vs runtime: the classic trap

```java
Shape s = new Circle(1);
identify(s);      // overloaded identify(Shape) and identify(Circle): which one?
s.area();         // overridden area(): which one?
```

- `identify(s)` → **`identify(Shape)`**. Overloading is decided by the **compiler**, which only sees the variable type `Shape`.
- `s.area()` → **Circle's `area()`**. Overriding is decided at **runtime** by the actual object, a `Circle`.

Practice Example 5 runs exactly this. If you understand why the two answers differ, you understand the two kinds of polymorphism.

> **বাংলায়:** `Shape s = new Circle(1);` লেখার পর `identify(s)` চালালে চলে **`identify(Shape)`**, কারণ overloading ঠিক করে **কম্পাইলার**, আর সে শুধু ভেরিয়েবলের টাইপ `Shape` দেখে। কিন্তু `s.area()` চালালে চলে **Circle-এর `area()`**, কারণ overriding ঠিক হয় **রানটাইমে**, আসল অবজেক্ট (`Circle`) দেখে। Practice-এর Example 5 ঠিক এটাই চালায়। দুটো উত্তর কেন আলাদা, সেটা বুঝলে polymorphism-এর দুই ধরনই বুঝে গেছ।

---

## 5. The code: `Main.java` and the class files, line by line

Open `Main.java` and the payment classes. Here is what each important line does.

---

```java
public double calculateTotal(double price) { ... }
public double calculateTotal(double price, int quantity) { ... }
public double calculateTotal(double price, int quantity, double discountPercent) { ... }
public double calculateTotal(double[] prices) { ... }
```

In `Checkout.java`: four **overloaded** methods. Their parameter lists differ in number (1, 2, 3) and type (`double` vs `double[]`).

> **বাংলায়:** `Checkout.java`-তে চারটি **overloaded** method। এদের parameter list-এ সংখ্যা (১, ২, ৩) আর টাইপ (`double` বনাম `double[]`) আলাদা।

---

```java
System.out.println("3 pieces, 10% off    : " + checkout.calculateTotal(450.0, 3, 10));
```

Three arguments, so the compiler picks version 3. Notice `10` is an `int`, but the parameter is `double discountPercent`: Java widens `10` to `10.0` automatically.

> **বাংলায়:** তিনটি argument, তাই কম্পাইলার ৩ নম্বর সংস্করণ বেছে নেয়। খেয়াল করো, `10` একটা `int`, কিন্তু parameter `double`; জাভা নিজে থেকেই `10`-কে `10.0` বানিয়ে নেয়।

---

```java
Payment payment = new CardPayment("Rahim", "4821");
payment.pay(2000);
```

**Upcasting**, then the first taste of dynamic dispatch: the variable says `Payment`, but the output comes from `CardPayment`'s `pay()`.

> **বাংলায়:** এটা **upcasting**, আর সাথে dynamic dispatch-এর প্রথম স্বাদ: ভেরিয়েবল বলছে `Payment`, কিন্তু আউটপুট আসে `CardPayment`-এর `pay()` থেকে।

---

```java
@Override
public void pay(double amount) {
    double bankFee = amount * 1.5 / 100;     // example fee: 1.5%
    ...
}
```

In `CardPayment.java`: the override. Same name, same parameter (`double amount`), same return type (`void`), same access (`public`): all the rules from 4.4 are followed.

> **বাংলায়:** `CardPayment.java`-তে override: একই নাম, একই parameter (`double amount`), একই return type (`void`), একই access (`public`); ৪.৪-এর সব নিয়ম মানা হয়েছে।

---

```java
Payment[] payments = {
    new CardPayment("Nusrat", "1234"),
    new BkashPayment("Karim", "01700-000001"),
    new CashPayment("Mitu")
};
```

**One array, three types.** This only works because each object **is a** `Payment`. Each element is upcast automatically.

> **বাংলায়:** **একটা অ্যারে, তিন ধরনের অবজেক্ট।** এটা সম্ভব কারণ প্রতিটি অবজেক্টই একটি `Payment`; প্রতিটি element নিজে থেকেই upcast হয়।

---

```java
public static void processPayment(Payment p, double amount) {
    p.pay(amount);
}
```

**The most important method in this lesson.** It's written once, knows nothing about cards or bKash, and still does the right thing for each. If you add a `NagadPayment` class tomorrow, this method works with it **without any change**.

> **বাংলায়:** **এই টপিকের সবচেয়ে গুরুত্বপূর্ণ method।** এটা একবারই লেখা, কার্ড বা বিকাশ সম্পর্কে কিছুই জানে না, তবু প্রতিটির জন্য সঠিক কাজটাই করে। কাল যদি `NagadPayment` ক্লাস যোগ করো, এই method **কোনো পরিবর্তন ছাড়াই** সেটার সাথেও কাজ করবে।

---

```java
if (p instanceof BkashPayment) {
    BkashPayment bkash = (BkashPayment) p;
    ...
    bkash.sendOtp();
}
```

The classic **check, then downcast** pattern. After the cast, `bkash` and `p` point to the **same object**; `bkash` simply lets the compiler see the bKash-only method.

> **বাংলায়:** ক্লাসিক **আগে যাচাই, তারপর downcast** প্যাটার্ন। cast-এর পর `bkash` আর `p` **একই অবজেক্টকে** নির্দেশ করে; `bkash` শুধু কম্পাইলারকে বিকাশের নিজস্ব method-টা দেখতে দেয়।

---

```java
if (payments[i] instanceof CardPayment card) {
```

The same idea with pattern matching: check and cast in one line.

> **বাংলায়:** একই কাজ pattern matching দিয়ে: এক লাইনেই যাচাই আর cast।

---

## 6. Expected output

**`java Main.java`**

```
=== 1. Overloading: one name, many parameter lists ===
One item             : 450.0
3 pieces             : 1350.0
3 pieces, 10% off    : 1215.0
Whole cart           : 2070.0

=== 2. Upcasting ===
[Card]  Rahim: 2000.0 Tk charged to card ****4821 (bank fee 30.0 Tk)

=== 3. Dynamic method dispatch ===
[Card]  Nusrat: 1200.0 Tk charged to card ****1234 (bank fee 18.0 Tk)
[bKash] Karim: 850.0 Tk sent from 01700-000001
[Cash]  Mitu: please keep 640.0 Tk ready for the delivery person

=== 4. instanceof + downcasting ===
Nusrat does not need an OTP
Karim uses bKash:
        OTP sent to 01700-000001
Mitu does not need an OTP

=== 5. Pattern-matching instanceof ===
Card on file for Nusrat: ****1234
```

**`java Practice.java`**

```
=== Example 1: Shapes ===
Circle with area 153.94
Rectangle with area 20.00
Triangle with area 9.00
Total area   : 182.94
Largest shape: Circle

=== Example 2: Overloaded printResult() ===
Sakib scored 78 marks
Sakib has a CGPA of 3.67
Sakib scored 39 out of 50 (78%)

=== Example 3: Social Media Feed ===
@rafi_bd shared a post (12 likes)
@travel_with_mim posted 3 photo(s): "Sunset at Cox's Bazar" (340 likes)
@techwithsadia uploaded a video: "Java OOP in 10 minutes" [600s] (1200 likes)
@cook_with_amma uploaded a video: "Perfect khichuri" [300s] (860 likes)
Videos in feed: 15 minutes of watch time

=== Example 4: Discounts ===
No discount -> pay 1800.0 Tk
15.0% off -> pay 1530.0 Tk
250.0 Tk off -> pay 1550.0 Tk
2000.0 Tk off -> pay 0.0 Tk

=== Example 5: Compile Time vs Runtime ===
identify(Shape) was chosen
area() = 3.14
identify(Circle) was chosen
After the check, radius = 1.0
```

**Things that might surprise you:**

- **Section 2 prints `[Card]`**, not `Rahim paid 2000.0 Tk.`, although the variable's type is `Payment`. The object decides.
- **`Payment`'s own `pay()` never runs at all**: every object in the program is a child that overrides it.
- **`identify(s)` chooses `identify(Shape)`** even though `s` holds a `Circle`, while `s.area()` runs Circle's version. Overloading looks at the variable type at compile time; overriding looks at the object at runtime (section 4.9).
- **`String.format("%.2f", x)`** turns a number into text with 2 decimal places: the circle's real area is `153.93804002589985`.
- **`39 out of 50 (78%)`**: `marks * 100 / totalMarks` is `3900 / 50` with `int`s, so the result is the whole number `78`.
- **`15.0% off`**: `percent` is a `double`, so `15` was stored as `15.0`.

> **বাংলায়:** কিছু জিনিস অবাক করতে পারে। ভেরিয়েবলের টাইপ `Payment` হওয়া সত্ত্বেও ২ নম্বর অংশে `[Card]` প্রিন্ট হয়, কারণ সিদ্ধান্ত নেয় অবজেক্ট। `Payment`-এর নিজের `pay()` একবারও চলে না, কারণ প্রোগ্রামের প্রতিটি অবজেক্টই এমন child, যে method-টা override করেছে। `s`-এ `Circle` থাকলেও `identify(s)` বেছে নেয় `identify(Shape)`, অথচ `s.area()` চালায় Circle-এরটা: overloading কম্পাইলের সময় ভেরিয়েবলের টাইপ দেখে, overriding রানটাইমে অবজেক্ট দেখে। `String.format("%.2f", x)` সংখ্যাকে দুই ঘর দশমিকসহ লেখায় রূপান্তর করে (বৃত্তের আসল ক্ষেত্রফল `153.93804002589985`)। `marks * 100 / totalMarks` পুরোটাই `int` হিসাব, তাই ফল পূর্ণসংখ্যা `78`। আর `percent` `double` বলে `15` জমা হয়েছে `15.0` হিসেবে।

---

## 7. Common mistakes and how to fix them

These are the **real** messages Java prints.

| # | Mistake | Java says | Fix |
|---|---|---|---|
| 1 | Misspelled override with `@Override`: `public void Pay(double amount)` | `method does not override or implement a method from a supertype` | Use exactly the parent's name and parameters |
| 2 | The same misspelling **without** `@Override` | **No error!** The parent's `pay()` runs instead, silently | Always write `@Override` |
| 3 | Different parameter type in the "override": `public void pay(int amount)` with `@Override` | `method does not override or implement a method from a supertype` | Keep the parameter list identical: `pay(double amount)` |
| 4 | Making the override less visible: `void pay(double amount)` (no `public`) | `pay(double) in RocketPayment cannot override pay(double) in Payment` … `attempting to assign weaker access privileges; was public` | Keep it `public` |
| 5 | Changing the return type: `public int pay(double amount)` | `pay(double) in UpayPayment cannot override pay(double) in Payment` … `return type int is not compatible with void` | Use the parent's return type |
| 6 | Overriding a `final` method | `printLogo() in MyBank cannot override printLogo() in Bank` … `overridden method is final` | You can't; `final` exists to forbid it |
| 7 | "Overloading" by return type only: `double calculateTotal(double p)` and `int calculateTotal(double p)` | `method calculateTotal(double) is already defined in class Checkout` | Change the parameter list, not just the return type |
| 8 | A call that matches two overloads equally: `show(5, 10)` with `show(int, double)` and `show(double, int)` | `reference to show is ambiguous` | Pass exact types, e.g. `show(5, 10.0)` |
| 9 | Calling a child-only method through a parent variable: `p.sendOtp();` | `cannot find symbol` … `symbol: method sendOtp()` `location: variable p of type Payment` | Check with `instanceof`, then downcast |
| 10 | Downcasting without a cast: `BkashPayment b = p;` | `incompatible types: Payment cannot be converted to BkashPayment` | `BkashPayment b = (BkashPayment) p;` (after an `instanceof` check) |
| 11 | Casting to the wrong child: `(CardPayment) p` when `p` holds a `BkashPayment` | Compiles, then crashes: `Exception in thread "main" java.lang.ClassCastException: class BkashPayment cannot be cast to class CardPayment (…)` | Always check with `instanceof` before casting |
| 12 | `instanceof` with an unrelated type: `p instanceof String` | `incompatible types: Payment cannot be converted to String` | Only check types in the same family tree |

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: override করতে গিয়ে নামের বানান বা parameter বদলে ফেলা (`@Override` থাকলে কম্পাইলার ধরে, না থাকলে চুপচাপ parent-এর method চলতে থাকে, যা সবচেয়ে বিপজ্জনক); override-এ access কমিয়ে ফেলা (`public` বাদ দেওয়া); return type বদলে ফেলা; `final` method override করার চেষ্টা; শুধু return type বদলে overloading করার চেষ্টা; দুটো overload-এর সাথেই সমানভাবে মেলে এমন call; parent ভেরিয়েবল দিয়ে child-এর method ডাকা; cast ছাড়া downcast করা; আর ভুল child টাইপে cast করা, যা কম্পাইল হয়ে যায় কিন্তু চলার সময় `ClassCastException` দিয়ে ক্র্যাশ করে। শেষেরটা এড়াতে cast করার আগে সবসময় `instanceof` দিয়ে যাচাই করো।
>
> নোট: ১১ নম্বর মেসেজের ব্র্যাকেটের অংশ তুমি কীভাবে রান করছ তার ওপর নির্ভর করে একটু আলাদা দেখায়, তাই সেখানে `(…)` দেওয়া আছে।

---

## 8. Comparing similar ideas

### Overloading vs overriding (the most common exam question on this topic)

| | Overloading | Overriding |
|---|---|---|
| Where | Usually in the **same class** | In a **child class** |
| Method name | Same | Same |
| Parameter list | **Must be different** | **Must be the same** |
| Return type | Can be anything (but can't be the *only* difference) | Same (or a subclass) |
| Access modifier | Anything | Same or more open |
| Needs inheritance? | No | Yes |
| Decided by | Compiler (**compile time**) | JVM (**runtime**) |
| Purpose | One name for similar actions with different inputs | A child does the same action **its own way** |
| Example | `calculateTotal(double)` / `calculateTotal(double, int)` | `pay()` in `CardPayment`, `BkashPayment`, `CashPayment` |

> **বাংলায়:** **Overloading** সাধারণত একই ক্লাসে হয়, নাম এক কিন্তু parameter list **অবশ্যই আলাদা**, inheritance লাগে না, আর কোনটা চলবে তা ঠিক করে কম্পাইলার। উদ্দেশ্য: ভিন্ন ইনপুটে একই ধরনের কাজের জন্য একটাই নাম। **Overriding** হয় child ক্লাসে, নাম আর parameter list **অবশ্যই এক**, return type একই, access একই বা আরও খোলা, inheritance লাগবেই, আর কোনটা চলবে তা রানটাইমে JVM ঠিক করে। উদ্দেশ্য: child একই কাজ **নিজের মতো করে** করবে। পরীক্ষায় এই টেবিলটা প্রায়ই আসে।

### Upcasting vs downcasting

| | Upcasting | Downcasting |
|---|---|---|
| Direction | Child → parent type | Parent → child type |
| Example | `Payment p = new CardPayment(...);` | `CardPayment c = (CardPayment) p;` |
| Written explicitly? | No, automatic | Yes, `(ChildType)` |
| Can it fail? | Never | Yes: `ClassCastException` if the object isn't that type |
| Why do it? | Treat many child types the same way | Use a child-only method |

> **বাংলায়:** **Upcasting** হয় child থেকে parent টাইপে, স্বয়ংক্রিয়ভাবে, এবং কখনো ব্যর্থ হয় না; উদ্দেশ্য অনেক ধরনের child-কে একইভাবে ব্যবহার করা। **Downcasting** হয় parent থেকে child টাইপে, `(ChildType)` লিখে নিজে করতে হয়, এবং অবজেক্ট সেই টাইপের না হলে `ClassCastException` দেয়; উদ্দেশ্য child-এর নিজস্ব method ব্যবহার করা।

### Classic `instanceof` vs pattern-matching `instanceof`

| Classic | Pattern matching (Java 16+) |
|---|---|
| `if (p instanceof CardPayment) {` | `if (p instanceof CardPayment card) {` |
| `    CardPayment card = (CardPayment) p;` | `    // card is ready to use` |
| `    card.getLastFourDigits();` | `    card.getLastFourDigits();` |
| `}` | `}` |
| Works in every Java version; common in exams | Shorter and safer; common in modern code |

> **বাংলায়:** ক্লাসিক পদ্ধতিতে আগে `instanceof` দিয়ে যাচাই, তারপর আলাদা লাইনে cast করতে হয়; এটা সব জাভা ভার্সনে চলে আর পরীক্ষায় বেশি আসে। pattern matching-এ এক লাইনেই যাচাই আর নতুন ভেরিয়েবল তৈরি হয়; এটা ছোট, নিরাপদ, আর আধুনিক কোডে বেশি দেখা যায়।

### Variable type vs object type

| | Variable (static) type | Object (dynamic) type |
|---|---|---|
| In `Payment p = new CardPayment(...)` | `Payment` | `CardPayment` |
| Known when? | At compile time | At runtime |
| Decides | Which methods you **may call**, and which **overload** is chosen | Which **override** actually runs |

> **বাংলায়:** `Payment p = new CardPayment(...)`-এ ভেরিয়েবলের টাইপ `Payment`, যা কম্পাইলের সময়েই জানা; এটা ঠিক করে কোন method ডাকা যাবে আর কোন overload বাছা হবে। অবজেক্টের টাইপ `CardPayment`, যা রানটাইমে জানা যায়; এটা ঠিক করে কোন override আসলে চলবে।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/03-Four-Pillars/03-Polymorphism"

java Main.java        # Java compiles Checkout.java and the payment classes automatically
java Practice.java    # Java compiles Shape.java, Post.java, Discount.java, ... automatically
```

The two-step way also works: `javac *.java`, then `java Main`. Remember to run `javac` again after every change.

**In VS Code:** open the built-in terminal (**Terminal → New Terminal**) and type the same commands. If the editor underlines class names like `Payment` in red with *"cannot be resolved to a type"*, or the **Run** button fails, that comes from how VS Code sets up loose Java files that live in different files of a folder, not from your code: `java Main.java` in the terminal still works.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই পুরো পথ কোটেশনের ভেতরে লেখো। `java Main.java` চালালে জাভা দরকারি অন্য ক্লাস ফাইলগুলো নিজে থেকে কম্পাইল করে নেয়। দুই ধাপের পদ্ধতিও চলে (`javac *.java`, তারপর `java Main`), তবে প্রতিবার কোড বদলানোর পর আবার `javac` চালাতে হবে। VS Code-এ **Terminal → New Terminal** খুলে একই কমান্ড লেখো। এডিটর যদি ক্লাসের নামের নিচে লাল দাগ দিয়ে *"cannot be resolved to a type"* দেখায়, বা **Run** বাটন কাজ না করে, সেটা VS Code-এর আলগা জাভা ফাইল সাজানোর পদ্ধতির কারণে, তোমার কোডের দোষ নয়; টার্মিনালে `java Main.java` ঠিকই চলবে।

---

## 10. Looking ahead

- **04-Abstraction:** look at `Shape.area()` in this folder: it returns `0.0`, a fake answer, because a "general shape" has no real area. And nothing stops someone from writing `new Payment("X")`, a payment of no particular kind. In the next topic you'll make such classes **abstract**: `area()` becomes a method with **no body** that every child **must** override, and `new Shape(...)` becomes impossible. Polymorphism keeps working exactly as here.
- **Interfaces** (first look in 04-Abstraction, in depth in 04-Intermediate) give you the same polymorphism across classes that **don't** share a parent.
- **04-Intermediate / 01-Static-and-Final:** why `static` methods can't be overridden, and how `final` locks a method against overriding.

> **বাংলায়:** এই ফোল্ডারের `Shape.area()` দেখো: এটা `0.0` ফেরত দেয়, একটা নকল উত্তর, কারণ "সাধারণ আকৃতির" কোনো আসল ক্ষেত্রফল নেই। আবার `new Payment("X")` লিখে কোনো নির্দিষ্ট ধরন ছাড়া একটা পেমেন্ট বানানো থেকেও কেউ আটকাচ্ছে না। পরের টপিক **Abstraction**-এ এমন ক্লাসকে **abstract** করবে: `area()` হবে **body ছাড়া** method, যা প্রতিটি child-কে override করতেই **হবে**, আর `new Shape(...)` লেখা অসম্ভব হয়ে যাবে। polymorphism ঠিক এখানকার মতোই কাজ করবে। **Interface** দিয়ে এমন ক্লাসগুলোর মধ্যেও একই polymorphism পাওয়া যায়, যাদের parent এক নয়। আর **Static and Final** টপিকে দেখবে `static` method কেন override হয় না, আর `final` কীভাবে method-কে override থেকে আটকায়।

---

## 11. Quick revision notes

- **Polymorphism** = one name, many forms. *Poly* = many, *morph* = form.
- **Compile-time** (static, early binding) = **overloading**: same name, different parameter lists; the compiler picks.
- **Runtime** (dynamic, late binding) = **overriding**: a child redefines a parent method with the same signature; the JVM picks by the actual object.
- Overloads must differ in parameter **number, type or order**. Return type alone is not enough.
- Overriding rules: same name and parameters, same return type, access not weaker, not `final`/`private`/`static`. Always write `@Override`.
- **Upcasting** (`Payment p = new CardPayment(...)`) is automatic and safe.
- **Dynamic method dispatch:** the variable's type decides *what you may call*; the object's type decides *which version runs*.
- **Downcasting** needs `(ChildType)` and can throw `ClassCastException`: check with `instanceof` first.
- Pattern matching: `if (p instanceof CardPayment card)` checks and casts in one step.
- **Exam tip:** the overloading-vs-overriding table (section 8) is the classic question. Also practise "predict the output" with a parent variable holding a child object: the overridden method of the **object** runs.

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো দেখে নিও। Polymorphism মানে এক নাম, অনেক রূপ। Compile-time = overloading (নাম এক, parameter list আলাদা, কম্পাইলার বাছে); runtime = overriding (child একই signature দিয়ে method নতুন করে লেখে, JVM আসল অবজেক্ট দেখে বাছে)। শুধু return type আলাদা হলে overloading হয় না। override-এর নিয়ম মনে রাখো, আর সবসময় `@Override` লেখো। upcasting স্বয়ংক্রিয় ও নিরাপদ; downcasting-এ `(ChildType)` লাগে, আর আগে `instanceof` দিয়ে যাচাই করতে হয়। **পরীক্ষার টিপস:** overloading বনাম overriding টেবিলটা প্রায় নিশ্চিত প্রশ্ন। আর parent ভেরিয়েবলে child অবজেক্ট রেখে "আউটপুট কী হবে" ধরনের প্রশ্ন অনুশীলন করো: সবসময় **অবজেক্টের** override করা method চলে।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. In `CashPayment.java`, rename `pay` to `Pay`, keep `@Override`, and read the error. Then delete `@Override` too, run `Main.java`, and see what Mitu's line becomes. Put everything back afterwards.
3. Open **`Exercises.md`** and solve the 5 exercises on your own.
4. Tell me when you're done, and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর `CashPayment.java`-তে `pay`-এর নাম বদলে `Pay` করো, `@Override` রেখে error-টা পড়ো; এরপর `@Override`-ও মুছে `Main.java` চালাও, দেখো Mitu-র লাইনটা কী হয়ে যায়। শেষে সব আগের মতো করে দিও। এরপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
