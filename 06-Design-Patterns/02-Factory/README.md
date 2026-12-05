# 02 · Factory

**Roadmap:** 01-Singleton → **02-Factory** → 03-Strategy

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: an online shop sends Email / SMS / Push notifications |
| `Notification.java` | The product **interface** |
| `EmailNotification.java`, `SmsNotification.java`, `PushNotification.java` | The concrete products |
| `NotificationFactory.java` | The **factory**: the only place that creates notifications |
| `Practice.java` | Four more examples: payments, bank accounts, delivery (factory method), social media posts |
| `PaymentMethod.java`, `BkashPayment.java`, `NagadPayment.java`, `CardPayment.java`, `PaymentFactory.java` | Practice Example 1 |
| `BankAccount.java`, `SavingsAccount.java`, `CurrentAccount.java`, `AccountFactory.java` | Practice Example 2 |
| `DeliveryVehicle.java`, `Motorbike.java`, `CoveredVan.java`, `DeliveryService.java`, `CityDelivery.java`, `NationwideDelivery.java` | Practice Example 3 |
| `SocialPost.java` | Practice Example 4 |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Complete solutions: open only after you've tried |

---

## 1. Why do we need Factory?

An online shop sends notifications from many places: when an order is placed, when it ships, when a password is reset, when a flash sale starts. Each customer chooses **how** they want to be notified: Email, SMS or a Push notification in the app.

Without a factory, every one of those places has to decide which class to create:

```java
// BAD: in OrderService
if (channel.equals("EMAIL")) {
    EmailNotification n = new EmailNotification();
    n.send(contact, "Your order was placed.");
} else if (channel.equals("SMS")) {
    SmsNotification n = new SmsNotification();
    n.send(contact, "Your order was placed.");
} else if (channel.equals("PUSH")) {
    PushNotification n = new PushNotification();
    n.send(contact, "Your order was placed.");
}

// in ShippingService:  the SAME if/else again
// in PasswordService:  the SAME if/else again
// in MarketingService: the SAME if/else again
```

What goes wrong:

1. **The same code in many places.** Four copies of the same `if/else` chain.
2. **Adding a new type is painful.** The shop wants WhatsApp notifications. You must find and edit **every** copy. Forget one, and that feature silently never sends WhatsApp messages.
3. **Everything depends on everything.** Every service knows every concrete class. If `SmsNotification` one day needs an API key in its constructor, every `new SmsNotification()` in the program breaks.
4. **Rules drift apart.** One copy accepts `"email"` in lowercase, another doesn't. Users see different behaviour in different parts of the app.

We need **one place** that knows how to create notifications, so the rest of the program can just say *"give me an SMS notification"*. That place is a **factory**.

> **বাংলায়:** একটা অনলাইন শপ অনেক জায়গা থেকে নোটিফিকেশন পাঠায়: অর্ডার দিলে, শিপ হলে, পাসওয়ার্ড রিসেট করলে, ফ্ল্যাশ সেল শুরু হলে। প্রত্যেক কাস্টমার ঠিক করে দেয় সে কীভাবে খবর পেতে চায়: Email, SMS নাকি অ্যাপে Push। Factory না থাকলে প্রতিটি জায়গায় একই `if/else` লিখে ঠিক করতে হয় কোন ক্লাসের object বানানো হবে। সমস্যাগুলো: (১) একই কোড চার জায়গায়; (২) নতুন টাইপ (যেমন WhatsApp) যোগ করতে হলে সব কপি খুঁজে এডিট করতে হয়, একটা বাদ পড়লে সেই ফিচার চুপচাপ ভুল কাজ করে; (৩) প্রতিটি সার্ভিস সব concrete ক্লাসের ওপর নির্ভর করে, তাই `SmsNotification`-এর constructor বদলালে পুরো প্রোগ্রাম ভেঙে পড়ে; (৪) নিয়মগুলো আলাদা হয়ে যায়: এক জায়গা ছোট হাতের `"email"` মেনে নেয়, আরেক জায়গা নেয় না। তাই আমাদের দরকার **একটা জায়গা** যে জানে কীভাবে নোটিফিকেশন বানাতে হয়, আর বাকি প্রোগ্রাম শুধু বলবে "আমাকে একটা SMS notification দাও"। সেই জায়গাটাই **factory**।

---

## 2. A real-world example: a restaurant kitchen

At a restaurant you tell the waiter *"One kacchi biryani, please."* You don't walk into the kitchen and cook it yourself, and you don't need to know the recipe. The **kitchen** knows how to make every dish on the menu. You say the **name**, and a ready dish arrives. When the restaurant adds a new dish, only the kitchen learns the new recipe; customers still just order by name.

| Restaurant | Factory in Java |
|---|---|
| The dish name you order: "Kacchi" | The type you pass: `"EMAIL"` |
| The kitchen | `NotificationFactory` |
| The recipe, used only in the kitchen | `new EmailNotification()`, written only inside the factory |
| The dish you receive | The `Notification` object you get back |
| "Every dish can be eaten" | The interface: every notification can `send()` |
| A new dish: only the kitchen changes | A new type: only the factory changes |

> **বাংলায়:** রেস্টুরেন্টে গিয়ে তুমি ওয়েটারকে বলো, "একটা কাচ্চি বিরিয়ানি দিন।" তুমি নিজে রান্নাঘরে ঢুকে রান্না করো না, রেসিপিও জানার দরকার নেই। **রান্নাঘর** মেনুর সব খাবার বানাতে জানে; তুমি শুধু **নাম** বলো, তৈরি খাবার চলে আসে। রেস্টুরেন্ট নতুন কোনো খাবার যোগ করলে শুধু রান্নাঘর নতুন রেসিপি শেখে, কাস্টমাররা আগের মতোই নাম বলে অর্ডার দেয়। Java-তে: খাবারের নাম হলো `"EMAIL"`-এর মতো টাইপ, রান্নাঘর হলো `NotificationFactory`, রেসিপি মানে factory-র ভেতরের `new EmailNotification()`, আর হাতে পাওয়া খাবার হলো `Notification` object।

---

## 3. What is the Factory pattern?

> A **Factory** is a class (or method) whose only job is to **create objects for you**. You tell it **what** you want, it decides **which class** to instantiate, and it returns the object through a common **interface**.

Like Singleton, Factory is a **creational** pattern: it's about how objects are created. The version in `Main.java` is called a **Simple Factory**. A close relative, the **Factory Method** pattern, is compared in section 8.

**The participants**

| Participant | Its job | In our code |
|---|---|---|
| **Product** (interface) | What every created object can do | `Notification` |
| **Concrete products** | The real classes, each with its own behaviour | `EmailNotification`, `SmsNotification`, `PushNotification` |
| **Factory** | Chooses the class and calls `new` | `NotificationFactory.create(type)` |
| **Client** | Asks the factory and uses the product through the interface | `Main` |

> **বাংলায়:** **Factory** হলো এমন একটা ক্লাস (বা মেথড), যার একমাত্র কাজ তোমার জন্য **object বানিয়ে দেওয়া**। তুমি বলো **কী** চাও, factory ঠিক করে **কোন ক্লাসের** object বানাবে, তারপর একটা common **interface** টাইপ হিসেবে object-টা ফেরত দেয়। Singleton-এর মতো এটাও **creational** pattern। `Main.java`-র সংস্করণটাকে বলে **Simple Factory**; এর কাছের আত্মীয় **Factory Method** pattern-এর সাথে তুলনা section 8-এ আছে। অংশগুলো: **Product** (interface: সব object কী করতে পারে), **Concrete products** (আসল ক্লাসগুলো), **Factory** (ক্লাস বেছে নিয়ে `new` করে), আর **Client** (factory-র কাছে চায় এবং interface দিয়ে object ব্যবহার করে)।

---

## 4. How it works

### 4.1 The structure

```
                              <<interface>>
                       +---------------------------+
                       |       Notification        |
                       +---------------------------+
                       | + send(recipient, message)|
                       +---------------------------+
                          ^           ^           ^
                          |      implements       |
          +---------------+           |           +---------------+
          |                           |                           |
+-------------------+       +-------------------+       +-------------------+
| EmailNotification |       |  SmsNotification  |       | PushNotification  |
+-------------------+       +-------------------+       +-------------------+
          ^                           ^                           ^
          |                     creates (new)                     |
          +---------------------------+---------------------------+
                                      |
                     +----------------------------------+
                     |       NotificationFactory        |
                     +----------------------------------+
                     | + create(type) : Notification    |   {static}
                     +----------------------------------+
                                      ^
                                      |  create("SMS")
                                 +---------+
                                 |  Main   |   knows only Notification and the factory
                                 +---------+
```

`Main` never touches the three concrete classes. It only knows the `Notification` interface and the factory.

> **বাংলায়:** ডায়াগ্রামে দেখো: তিনটি concrete ক্লাসই `Notification` interface implement করে। শুধু `NotificationFactory` এদের `new` করে। আর `Main` এই তিনটি ক্লাসের কাউকেই সরাসরি চেনে না; সে চেনে শুধু `Notification` interface আর factory-কে।

### 4.2 Step 1: define the product interface

```java
public interface Notification {
    void send(String recipient, String message);
}
```

This is the **promise**: whatever object the factory gives you, you can call `send()` on it.

> **বাংলায়:** এটা একটা **প্রতিশ্রুতি**: factory তোমাকে যে object-ই দিক, তার ওপর `send()` কল করা যাবে।

### 4.3 Step 2: write the concrete products

```java
public class SmsNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[SMS]   To " + recipient + " | " + message + " ...");
    }
}
```

Each class keeps its own details (SMS counts characters, email adds a subject). Nobody outside needs to know them.

> **বাংলায়:** প্রতিটি ক্লাস নিজের খুঁটিনাটি নিজের কাছে রাখে (SMS অক্ষর গোনে, email একটা subject যোগ করে)। বাইরের কারও এগুলো জানার দরকার নেই।

### 4.4 Step 3: put every `new` in the factory

```java
public static Notification create(String type) {
    return switch (type.trim().toUpperCase()) {
        case "EMAIL" -> new EmailNotification();
        case "SMS"   -> new SmsNotification();
        case "PUSH"  -> new PushNotification();
        default      -> throw new IllegalArgumentException("Unknown notification type: " + type);
    };
}
```

This is the **only** `if/else`-style decision in the whole program. Notice the return type: `Notification`, the interface, not a concrete class.

(This is a **switch expression**, available since Java 14: each `case ->` produces one value. If you've only seen the older style, `case "EMAIL": return new EmailNotification();` does the same thing.)

> **বাংলায়:** পুরো প্রোগ্রামে কোন ক্লাস বানাতে হবে সেই সিদ্ধান্ত এখন শুধু **এই এক জায়গায়**। Return type খেয়াল করো: `Notification`, অর্থাৎ interface, কোনো concrete ক্লাস না। (এটা Java 14 থেকে আসা **switch expression**: প্রতিটি `case ->` একটা মান ফেরত দেয়। পুরোনো স্টাইলে `case "EMAIL": return new EmailNotification();` লিখলেও একই কাজ হয়।)

### 4.5 Step 4: the client asks the factory

```java
Notification notification = NotificationFactory.create(channels[i]);
notification.send(contacts[i], "Hi " + names[i] + ", order #1042 has been shipped.");
```

No `new`, no `if/else`. The same two lines work for every channel, today and in the future.

> **বাংলায়:** এখানে কোনো `new` নেই, কোনো `if/else` নেই। এই একই দুই লাইন সব চ্যানেলের জন্য কাজ করে, আজও, ভবিষ্যতেও।

### 4.6 Why it works: interfaces and polymorphism

The factory pattern stands on two OOP ideas you already know:

- **Interfaces:** the factory's return type is `Notification`. The client's variable is also `Notification`. So the client depends only on the interface, never on `SmsNotification` itself.
- **Polymorphism:** at runtime, the variable holds a real `SmsNotification` (or `EmailNotification` …). When you call `notification.send(...)`, Java runs the `send()` of the **actual object**. One line of code, different behaviour.

The factory hides **which class** is created; polymorphism hides **which method** runs. Together, the client code never has to change when a new type is added.

> **বাংলায়:** Factory pattern দাঁড়িয়ে আছে তোমার আগে থেকে জানা দুটো OOP ধারণার ওপর। **Interface:** factory-র return type `Notification`, client-এর ভেরিয়েবলও `Notification`; তাই client শুধু interface-এর ওপর নির্ভর করে, `SmsNotification`-এর ওপর না। **Polymorphism:** রানটাইমে ভেরিয়েবলের ভেতরে আসলে থাকে একটা `SmsNotification` (বা `EmailNotification`)। `notification.send(...)` কল করলে Java **আসল object**-এর `send()` চালায়। কোড এক লাইন, কিন্তু আচরণ আলাদা আলাদা। Factory লুকিয়ে রাখে **কোন ক্লাস** তৈরি হলো, আর polymorphism লুকিয়ে রাখে **কোন মেথড** চলল। ফলে নতুন টাইপ যোগ হলেও client কোড বদলাতে হয় না।

---

## 5. The code: `Main.java` and the class files, line by line

Open the files next to this README. Here is what the important lines do.

---

**`SmsNotification.java`**

```java
public class SmsNotification implements Notification {

    private static final int SMS_LIMIT = 160;
```

`implements Notification` is the promise to provide `send()`. `SMS_LIMIT` is a detail that only SMS cares about, so it lives here and nowhere else.

> **বাংলায়:** `implements Notification` মানে এই ক্লাস `send()` মেথড দেবে বলে প্রতিশ্রুতি দিচ্ছে। `SMS_LIMIT` শুধু SMS-এর দরকারি তথ্য, তাই এটা এখানেই থাকে, আর কোথাও না।

---

**`NotificationFactory.java`**

```java
private NotificationFactory() {
}
```

A private constructor, just like in Singleton, but for a different reason: the factory has only a `static` method, so nobody ever needs a `NotificationFactory` object.

> **বাংলায়:** Singleton-এর মতোই private constructor, তবে কারণ আলাদা: factory-তে শুধু একটা `static` মেথড আছে, তাই `NotificationFactory`-র কোনো object কারও দরকারই নেই।

---

```java
public static Notification create(String type) {
```

`static`, so you call it on the class: `NotificationFactory.create("SMS")`. It returns the **interface** type `Notification`, so it can return any of the three classes.

> **বাংলায়:** `static` হওয়ায় ক্লাসের নাম দিয়েই কল করা যায়: `NotificationFactory.create("SMS")`। এটা **interface** টাইপ `Notification` ফেরত দেয়, তাই তিনটি ক্লাসের যেকোনোটা ফেরত দিতে পারে।

---

```java
String cleanType = type.trim().toUpperCase();   // "  push " -> "PUSH"
```

Text from users is messy. `trim()` removes spaces at both ends and `toUpperCase()` makes `"push"`, `"Push"` and `"PUSH"` all the same. Because this happens inside the factory, **every** caller gets the same friendly behaviour.

> **বাংলায়:** ইউজারের লেখা টেক্সট প্রায়ই অগোছালো থাকে। `trim()` দুই পাশের স্পেস মুছে দেয়, আর `toUpperCase()` `"push"`, `"Push"`, `"PUSH"` সবগুলোকে এক করে দেয়। কাজটা factory-র ভেতরে হয় বলে **সব** caller একই সুবিধা পায়।

---

```java
default -> throw new IllegalArgumentException(
        "Unknown notification type: " + type + " (use EMAIL, SMS or PUSH)");
```

For an unknown type, the factory **fails loudly and immediately** with a clear message. Returning `null` instead would cause a confusing `NullPointerException` somewhere else later (see section 7).

> **বাংলায়:** অচেনা টাইপ এলে factory **সাথে সাথে, স্পষ্ট মেসেজসহ** exception ছোড়ে। এর বদলে `null` ফেরত দিলে পরে অন্য কোথাও একটা বিভ্রান্তিকর `NullPointerException` আসত (section 7 দেখো)।

---

**`Main.java`**

```java
Notification welcome = NotificationFactory.create("EMAIL");
System.out.println("The factory returned: " + welcome.getClass().getSimpleName());
```

The variable type is `Notification`, but `getClass().getSimpleName()` tells us the real object inside is an `EmailNotification`. The factory chose it for us.

> **বাংলায়:** ভেরিয়েবলের টাইপ `Notification`, কিন্তু `getClass().getSimpleName()` দেখিয়ে দেয় ভেতরের আসল object হলো `EmailNotification`। Factory আমাদের হয়ে এটা বেছে নিয়েছে।

---

```java
for (int i = 0; i < names.length; i++) {
    Notification notification = NotificationFactory.create(channels[i]);
    notification.send(contacts[i], "Hi " + names[i] + ", order #1042 has been shipped.");
}
```

**The most important lines in this lesson.** One loop sends an SMS, an email and a push notification, with no `if/else` and no `new`. If the shop adds WhatsApp tomorrow, this loop doesn't change at all: only the factory gets one more `case`.

> **বাংলায়:** **এই লাইনগুলোই আজকের মূল বিষয়।** একটা loop দিয়েই SMS, email আর push পাঠানো হচ্ছে, কোনো `if/else` বা `new` ছাড়া। কাল যদি শপে WhatsApp যোগ হয়, এই loop একটুও বদলাবে না; শুধু factory-তে একটা নতুন `case` যোগ হবে।

---

```java
try {
    NotificationFactory.create("FAX");
} catch (IllegalArgumentException e) {
    System.out.println("Error: " + e.getMessage());
}
```

We catch the factory's exception and show its message, so the program doesn't crash.

> **বাংলায়:** Factory-র ছোড়া exception আমরা ধরে তার মেসেজ দেখাচ্ছি, তাই প্রোগ্রাম crash করে না।

---

## 6. Expected output

**`java Main.java`**

```
=== STEP 1: Ask the factory for an EMAIL notification ===
The factory returned: EmailNotification
[EMAIL] To nusrat@example.com | Subject: Order update | Welcome! Your account is ready.

=== STEP 2: Order shipped, notify every customer ===
[SMS]   To 01711-000111 | Hi Rahim, order #1042 has been shipped. (39/160 chars)
[EMAIL] To nusrat@example.com | Subject: Order update | Hi Nusrat, order #1042 has been shipped.
[PUSH]  To device-7731 | Hi Tanvir, order #1042 has been shipped.

=== STEP 3: Lowercase and extra spaces still work ===
[PUSH]  To device-9020 | Flash sale starts in 10 minutes!

=== STEP 4: An unknown type ===
Error: Unknown notification type: FAX (use EMAIL, SMS or PUSH)
```

In STEP 2, the **same** line `notification.send(...)` printed three different formats. That's polymorphism at work.

> **বাংলায়:** STEP 2-তে **একই** লাইন `notification.send(...)` তিনটি আলাদা ফরম্যাটে প্রিন্ট করেছে। এটাই polymorphism-এর কাজ।

**`java Practice.java`**

```
=== Example 1: Payment Factory ===
bKash : paid 1250.00 Tk + fee 18.75 Tk (OTP sent to your phone)
Card  : paid 4999.00 Tk + fee 99.98 Tk (3-D Secure check passed)
Nagad : paid 780.00 Tk + fee 7.80 Tk (PIN confirmed)

=== Example 2: Account Factory ===
Savings account of Rahim Uddin | balance 20000.00 | interest per year 1200.00
Current account of Karim Traders | balance 150000.00 | interest per year 0.00
Rejected: A savings account needs at least 500.00 Tk to open
Rejected: Unknown account type: CRYPTO

=== Example 3: Factory Method (delivery) ===
Packing "Rice cooker"...
  Motorbike rider weaves through city traffic to Dhanmondi, Dhaka with "Rice cooker"
  Delivered. Tracking SMS sent to the customer.
Packing "Office chair"...
  Covered van drives down the highway to Agrabad, Chattogram with "Office chair"
  Delivered. Tracking SMS sent to the customer.

=== Example 4: Static Factory Methods (posts) ===
[TEXT] Rafi: Finished my Java OOP lab!
[PHOTO] Mitu: Sunset at Cox's Bazar (sunset.jpg)
[VIDEO] Tanvir: My first coding vlog (vlog1.mp4) 245s
Rejected: Videos can be at most 600 seconds
```

`String.format("%.2f", x)` prints a number with exactly 2 decimal places, which is how money should look. (The fees in Example 1 are made up.)

> **বাংলায়:** `String.format("%.2f", x)` একটা সংখ্যাকে ঠিক দুই ঘর দশমিকসহ দেখায়, টাকার হিসাব এভাবেই দেখানো উচিত। (Example 1-এর ফি-গুলো বানানো, বাস্তবের সাথে মেলানো নয়।) Example 2-তে খেয়াল করো, factory অ্যাকাউন্ট বানানোর **আগেই** ব্যাংকের নিয়ম (ন্যূনতম জমা) যাচাই করছে।

---

## 7. Common mistakes and how to fix them

These are the **real** messages printed by the Java compiler or the JVM.

| # | Mistake | What you see | Fix |
|---|---|---|---|
| 1 | The factory returns a concrete class: `public static EmailNotification create(...)` | `incompatible types: bad type in switch expression` … `SmsNotification cannot be converted to EmailNotification` | Return the **interface**: `public static Notification create(...)` |
| 2 | Returning `null` for an unknown type, then calling `send()` on it | `Exception in thread "main" java.lang.NullPointerException: Cannot invoke "Notification.send(String, String)" because "<local1>" is null` | `throw new IllegalArgumentException("Unknown notification type: " + type)` |
| 3 | No `default` in a switch **expression** | `the switch expression does not cover all possible input values` | Add a `default ->` case (usually one that throws) |
| 4 | Case-sensitive matching, then calling `create("email")` | `java.lang.IllegalArgumentException: Unknown notification type: email` | Clean the input first: `type.trim().toUpperCase()` |
| 5 | Comparing strings with `==` in an `if/else` factory: `if (type == "EMAIL")` | Works with literals, but fails for text built at runtime: `Unknown notification type: EMAIL` | Always compare strings with `.equals()` |
| 6 | Forgetting `static` on the factory method | `non-static method create(String) cannot be referenced from a static context` | `public static Notification create(String type)` |
| 7 | Calling a method that only one class has, through the interface: `notification.setSubject("Eid offer");` | `cannot find symbol` … `symbol: method setSubject(String)` … `location: variable notification of type Notification` | Put the method in the interface if **every** product needs it, or pass the value to the factory: `create("EMAIL", subject)` |
| 8 | A product doesn't implement the interface method (e.g. names it `sendPush`) | `PushNotification is not abstract and does not override abstract method send(String,String) in Notification` | Implement exactly `public void send(String recipient, String message)`, with `@Override` |
| 9 | Still writing `new EmailNotification()` in client code "just this once" | No error, but the `if/else` and the coupling come back | Always go through the factory |

In mistake 2, `<local1>` is just Java's name for your local variable (here `notification`), because programs are compiled without variable names by default.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: (১) factory-র return type concrete ক্লাস দেওয়া; তখন অন্য ক্লাসের object ফেরত দেওয়া যায় না, তাই সবসময় interface ফেরত দাও। (২) অচেনা টাইপে `null` ফেরত দেওয়া; পরে অন্য জায়গায় `NullPointerException` আসে (মেসেজের `<local1>` মানে তোমার local ভেরিয়েবল)। এর বদলে স্পষ্ট মেসেজসহ exception ছোড়ো। (৩) switch expression-এ `default` না রাখা। (৪) ছোট-বড় হাতের অক্ষরের পার্থক্য সামলাতে ভুলে যাওয়া। (৫) String তুলনায় `==` ব্যবহার করা; সবসময় `.equals()` ব্যবহার করো। (৬) factory মেথডে `static` ভুলে যাওয়া। (৭) শুধু একটা ক্লাসে থাকা মেথড interface ভেরিয়েবল দিয়ে কল করা; interface শুধু নিজের মেথডগুলোই চেনে। (৮) Product ক্লাসে interface-এর মেথড ঠিক নামে implement না করা। (৯) "শুধু এবারের জন্য" client কোডে সরাসরি `new EmailNotification()` লেখা; error আসে না, কিন্তু pattern-এর সব সুবিধা হারিয়ে যায়।

---

## 8. Comparing similar ideas

### Factory vs calling `new` directly

| | `new EmailNotification()` everywhere | `NotificationFactory.create("EMAIL")` |
|---|---|---|
| Who chooses the class? | Every caller, with its own `if/else` | The factory, in one place |
| Adding a new type | Edit every caller | Add one class + one `case` |
| Client depends on | Every concrete class | Only the interface and the factory |
| Validation and input cleaning | Repeated (or forgotten) in each place | Done once, inside the factory |
| Best when | There's only one class and it will never change | The class depends on data (user choice, settings, input) |

> **বাংলায়:** সব জায়গায় সরাসরি `new` লিখলে প্রত্যেক caller-কে নিজের `if/else` দিয়ে ক্লাস বেছে নিতে হয়, নতুন টাইপ এলে সব জায়গা এডিট করতে হয়, আর client সব concrete ক্লাসের ওপর নির্ভর করে। Factory ব্যবহার করলে ক্লাস বাছাই হয় এক জায়গায়, নতুন টাইপ মানে একটা নতুন ক্লাস আর একটা `case`, আর client নির্ভর করে শুধু interface আর factory-র ওপর। তবে ক্লাস যদি একটাই থাকে এবং কখনো না বদলায়, তাহলে সরাসরি `new`-ই সহজ ও পরিষ্কার।

### Simple Factory vs Factory Method (brief)

These two names sound almost the same, but the structure is different.

**Simple Factory** (in `Main.java`): **one class** with a `switch` decides which object to create.

```java
Notification n = NotificationFactory.create("SMS");
```

**Factory Method** (in `Practice.java`, Example 3): an **abstract class** declares an abstract "create" method, and each **subclass** decides what to create. The parent class has the shared steps and calls the factory method in the middle.

```java
public abstract class DeliveryService {
    protected abstract DeliveryVehicle createVehicle();   // the factory method

    public void shipOrder(String parcel, String address) {
        DeliveryVehicle vehicle = createVehicle();        // subclass decides
        vehicle.deliver(parcel, address);
    }
}

public class CityDelivery extends DeliveryService {
    @Override
    protected DeliveryVehicle createVehicle() {
        return new Motorbike();
    }
}
```

| | Simple Factory | Factory Method |
|---|---|---|
| Who decides? | One factory class with a `switch` | Each subclass, by overriding a method |
| Built with | A `static` method | Inheritance + an `abstract` method |
| Adding a type | Add a `case` to the factory | Add a new subclass (no existing code changes) |
| Typical use | Choosing by a value (`"SMS"`, `"CARD"`) | A framework/base class that lets subclasses plug in their own object |

There's also a third, very common style: **static factory methods** on the class itself, like `SocialPost.photoPost(...)` in Practice Example 4. You've already used them in the JDK: `List.of(1, 2, 3)`, `Integer.valueOf("42")`, `String.valueOf(3.5)`.

> **বাংলায়:** নাম প্রায় একই হলেও গঠন আলাদা। **Simple Factory** (`Main.java`-তে): **একটা ক্লাস** `switch` দিয়ে ঠিক করে কোন object বানাবে। **Factory Method** (`Practice.java`-র Example 3-এ): একটা **abstract ক্লাস** একটা abstract "create" মেথড ঘোষণা করে, আর প্রতিটি **subclass** নিজে ঠিক করে কী বানাবে। Parent ক্লাসে থাকে সাধারণ ধাপগুলো (প্যাক করা, ডেলিভারি দেওয়া, SMS পাঠানো), আর মাঝখানে সে factory method কল করে। নতুন টাইপ যোগ করতে Simple Factory-তে একটা `case` বাড়াতে হয়, আর Factory Method-এ একটা নতুন subclass লিখলেই চলে, পুরোনো কোড বদলাতে হয় না। তৃতীয় একটা জনপ্রিয় স্টাইলও আছে: ক্লাসের নিজের ভেতরে **static factory method**, যেমন Practice-এর `SocialPost.photoPost(...)`। JDK-তে তুমি এগুলো আগেই ব্যবহার করেছ: `List.of(...)`, `Integer.valueOf(...)`।

---

## 9. When to use it / when NOT to use it

**Use a Factory when:**

- Several classes share an interface, and **which one** to create depends on data: a user's setting, a config file, a file extension, a menu choice.
- Creating the object has **rules** (minimum deposit, maximum video length) or **setup** (API keys, default values) that shouldn't be repeated.
- You expect **new types** to be added later and want to add them in one place.
- You want client code to depend on an **interface**, not on concrete classes.

**Do NOT use a Factory when:**

- There's only **one** class and no choice to make. `new Student("Nusrat")` is perfectly clear.
- The factory would just wrap `new` with no decision and no rules. That's extra code with no benefit.
- You're adding it "just in case" in a tiny program. Add a factory when the second or third type actually appears.

> **বাংলায়:** **কখন Factory ব্যবহার করবে:** যখন কয়েকটা ক্লাস একই interface শেয়ার করে, আর **কোনটা** বানাতে হবে তা নির্ভর করে ডেটার ওপর (ইউজারের সেটিং, config ফাইল, ফাইলের এক্সটেনশন, মেনুর পছন্দ); যখন object বানানোর কিছু **নিয়ম** (ন্যূনতম জমা, ভিডিওর সর্বোচ্চ দৈর্ঘ্য) বা **সেটআপ** থাকে যা বারবার লেখা উচিত না; যখন ভবিষ্যতে নতুন টাইপ আসবে বলে মনে হয়; আর যখন চাও client কোড শুধু interface-এর ওপর নির্ভর করুক। **কখন ব্যবহার করবে না:** ক্লাস যদি **একটাই** হয় আর বাছাইয়ের কিছু না থাকে, তাহলে `new Student("Nusrat")`-ই যথেষ্ট পরিষ্কার; factory যদি কোনো সিদ্ধান্ত বা নিয়ম ছাড়া শুধু `new`-কে মুড়ে রাখে, তাহলে সেটা অকারণ বাড়তি কোড; আর ছোট প্রোগ্রামে "যদি লাগে" ভেবে আগেভাগে factory বানিয়ো না, দ্বিতীয় বা তৃতীয় টাইপ সত্যিই এলে তখন বানাও।

---

## 10. How to run

**In the terminal.** The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/06-Design-Patterns/02-Factory"

java Main.java        # runs the main example
java Practice.java    # runs the practice examples
```

Since Java 22, `java Main.java` automatically compiles the other files it uses (`Notification.java`, `NotificationFactory.java`, …) from the same folder. The classic `javac *.java` then `java Main` also works, but leaves `.class` files behind.

**In VS Code:** open `Main.java` (or `Practice.java`) and click the small **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই পুরো পথ কোটেশনের ভেতরে লেখো। Java 22 থেকে `java Main.java` একই ফোল্ডারের দরকারি ফাইলগুলো (`Notification.java`, `NotificationFactory.java` …) নিজেই কম্পাইল করে নেয়। পুরোনো নিয়মে `javac *.java` তারপর `java Main` চালালেও হবে, তবে ফোল্ডারে `.class` ফাইল থেকে যাবে। VS Code-এ `main`-এর ওপরে **Run** ক্লিক করলেও চলবে।

---

## 11. Quick revision notes

- **Factory** = one place that **creates objects for you**: you say *what*, it decides *which class*.
- Participants: **Product** interface, **concrete products**, the **factory**, the **client**.
- The factory's return type is the **interface**, never a concrete class.
- Only the factory writes `new EmailNotification()`; clients write `NotificationFactory.create("EMAIL")`.
- It relies on **interfaces** (clients depend on `Notification`) and **polymorphism** (the real object's `send()` runs).
- Clean the input inside the factory: `type.trim().toUpperCase()`.
- For an unknown type, **throw** `IllegalArgumentException`; never return `null`.
- Adding a type = one new class + one new `case`. Client code doesn't change.
- **Simple Factory**: one class with a `switch`. **Factory Method**: subclasses override an abstract `create...()` method.
- Don't use a factory when there's only one class and nothing to decide.

> **বাংলায়:** **Factory** মানে এমন একটা জায়গা যে তোমার জন্য object বানায়: তুমি বলো *কী* চাও, সে ঠিক করে *কোন ক্লাস*। অংশ চারটি: Product interface, concrete products, factory আর client। Factory-র return type সবসময় interface। `new` লেখা হয় শুধু factory-র ভেতরে। এটা interface আর polymorphism-এর ওপর দাঁড়িয়ে আছে। ইনপুট factory-র ভেতরেই পরিষ্কার করো, আর অচেনা টাইপে `null` না দিয়ে exception ছোড়ো। নতুন টাইপ মানে একটা নতুন ক্লাস আর একটা নতুন `case`, client কোড অপরিবর্তিত। Simple Factory-তে একটা ক্লাস `switch` দিয়ে ঠিক করে; Factory Method-এ subclass একটা abstract মেথড override করে ঠিক করে। ক্লাস একটাই হলে factory দরকার নেই।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with section 6.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Check your work against **`Solutions.md`** only after you've tried, then tell me when you're done and I'll review your code.
4. Next topic: **03-Strategy**, a pattern for swapping algorithms (like discount rules) without long `if/else` chains.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট section 6-এর সাথে মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। নিজে চেষ্টা করার পরেই কেবল **`Solutions.md`** দেখো, তারপর আমাকে জানাও, আমি তোমার কোড রিভিউ করব। পরের টপিক **03-Strategy**: লম্বা `if/else` ছাড়াই অ্যালগরিদম (যেমন ডিসকাউন্টের নিয়ম) বদলানোর pattern।
