# 03 · Strategy

**Roadmap:** 02-Factory → **03-Strategy** → 04-Observer

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: an online shop's checkout with swappable discount rules |
| `DiscountStrategy.java` | The **strategy interface** |
| `NoDiscount.java`, `PercentageDiscount.java`, `FlatDiscount.java`, `EidSaleDiscount.java` | The concrete strategies (one discount rule each) |
| `ShoppingCart.java` | The **context**: uses whichever strategy it's given |
| `Practice.java` | Four more examples: grading rules, feed sorting, bank interest, export formats |
| `GradingStrategy.java`, `LetterGrading.java`, `PassFailGrading.java`, `ResultSheet.java` | Practice Example 1 |
| `FeedPost.java`, `NewsFeed.java` | Practice Example 2 |
| `InterestStrategy.java`, `SimpleInterest.java`, `CompoundInterest.java`, `FixedDeposit.java` | Practice Example 3 |
| `ExportFormat.java` | Practice Example 4 |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Complete solutions: open only after you've tried |

---

## 1. Why do we need Strategy?

An online shop runs different offers: no discount on normal days, 10% off for new customers, 300 Tk off with a coupon, and a big Eid sale (25% off, but at most 1000 Tk). The first version of the checkout usually looks like this:

```java
// BAD: every discount rule lives inside one method
public double calculateTotal(double subtotal, String discountType) {
    if (discountType.equals("NONE")) {
        return subtotal;
    } else if (discountType.equals("PERCENT_10")) {
        return subtotal - subtotal * 10 / 100;
    } else if (discountType.equals("FLAT_300")) {
        return subtotal - Math.min(300, subtotal);
    } else if (discountType.equals("EID")) {
        double discount = subtotal * 25 / 100;
        if (discount > 1000) {
            discount = 1000;
        }
        return subtotal - discount;
    }
    // Pohela Boishakh? Black Friday? 11.11? ... add more else-ifs here
    return subtotal;
}
```

What goes wrong:

1. **The method never stops growing.** Every festival adds another `else if`. After a year it's 200 lines long.
2. **Adding a rule means editing working code.** To add Black Friday you open a method that already works for Eid. One wrong brace and the Eid sale breaks. You must re-test every rule.
3. **You can't test or reuse one rule alone.** The Eid logic is trapped inside this method. The mobile app can't reuse it without copying it.
4. **Typos fail silently.** `"EID "` with a space, or `"Eid"`, falls through to `return subtotal;`. The customer simply gets no discount, and nobody gets an error.

We want each discount rule in **its own class**, and a checkout that can **plug in** any rule without knowing which one it is. That's the Strategy pattern.

> **বাংলায়:** একটা অনলাইন শপ নানা অফার চালায়: সাধারণ দিনে কোনো ডিসকাউন্ট নেই, নতুন কাস্টমারের জন্য ১০% ছাড়, কুপনে ৩০০ টাকা ছাড়, আর ঈদে বড় সেল (২৫% ছাড়, তবে সর্বোচ্চ ১০০০ টাকা)। প্রথম সংস্করণে সাধারণত সব নিয়ম একটা মেথডের ভেতরে `if/else` দিয়ে লেখা হয়। সমস্যাগুলো: (১) মেথডটা কখনো থামে না, প্রতিটি উৎসবে (পহেলা বৈশাখ, ব্ল্যাক ফ্রাইডে, ১১.১১) আরেকটা `else if` যোগ হয়; (২) নতুন নিয়ম যোগ করতে চালু থাকা কোড এডিট করতে হয়, একটা ভুল ব্র্যাকেটে ঈদের সেলই ভেঙে যেতে পারে, আর সব নিয়ম আবার টেস্ট করতে হয়; (৩) একটা নিয়ম আলাদা করে টেস্ট বা পুনর্ব্যবহার করা যায় না; (৪) বানান ভুল (যেমন `"Eid"`) হলে চুপচাপ শেষের `return subtotal;`-এ চলে যায়, কাস্টমার ডিসকাউন্ট পায় না, কেউ কোনো error-ও দেখে না। আমরা চাই প্রতিটি ডিসকাউন্ট নিয়ম থাকুক **নিজের ক্লাসে**, আর চেকআউট কোনটা কোন নিয়ম তা না জেনেই যেকোনো নিয়ম **লাগিয়ে** নিতে পারুক। এটাই Strategy pattern।

---

## 2. A real-world example: getting to university

You need to get from Mirpur to your university every morning. You have several ways to do it: the **metro rail**, a **bus**, a **ride-sharing bike**, or **walking** part of the way. Every way reaches the same goal; they just differ in time, cost and comfort. When it rains you pick the metro; when you're late you pick the bike; at the end of the month you pick the bus. **You** stay the same person going to the same place. Only the **way of travelling** changes, and you can change it every day.

| Real world | Strategy in Java |
|---|---|
| The goal: reach the university | The task: calculate a discount |
| Metro, bus, bike, walking | `NoDiscount`, `PercentageDiscount`, `FlatDiscount`, `EidSaleDiscount` |
| "Every option gets you there" | They all implement `DiscountStrategy` |
| You, the traveller | `ShoppingCart`, the context |
| Choosing today's option | `cart.setDiscountStrategy(...)` |
| A new option (a new bus route) doesn't change you | A new discount class doesn't change `ShoppingCart` |

> **বাংলায়:** প্রতিদিন সকালে তোমাকে মিরপুর থেকে ইউনিভার্সিটিতে যেতে হয়। যাওয়ার অনেক উপায় আছে: **মেট্রো রেল**, **বাস**, **রাইড-শেয়ারিং বাইক**, বা কিছুটা **হেঁটে**। প্রতিটি উপায়েই একই জায়গায় পৌঁছাও, পার্থক্য শুধু সময়, খরচ আর আরামে। বৃষ্টি হলে মেট্রো, দেরি হলে বাইক, মাসের শেষে বাস। **তুমি** একই মানুষ, একই জায়গায় যাচ্ছ; বদলাচ্ছে শুধু **যাওয়ার উপায়**, আর সেটা প্রতিদিন বদলানো যায়। Java-তে: লক্ষ্য হলো ডিসকাউন্ট হিসাব করা; মেট্রো, বাস, বাইক হলো একেকটা strategy ক্লাস; সবাই `DiscountStrategy` implement করে; আর তুমি নিজে হলে `ShoppingCart`, অর্থাৎ context। নতুন বাস রুট চালু হলে তোমাকে বদলাতে হয় না, ঠিক তেমনি নতুন ডিসকাউন্ট ক্লাস এলে `ShoppingCart` বদলাতে হয় না।

---

## 3. What is the Strategy pattern?

> **Strategy** is a **behavioral** design pattern that puts each version of an algorithm in **its own class** behind a **common interface**, so the object that uses the algorithm (the **context**) can **swap** it at runtime without changing its own code.

("Behavioral" patterns are about **how objects behave and share work**, while "creational" patterns like Singleton and Factory are about **creating** objects.)

**The participants**

| Participant | Its job | In our code |
|---|---|---|
| **Strategy** (interface) | Declares the one task all versions can do | `DiscountStrategy` with `calculateDiscount(subtotal)` |
| **Concrete strategies** | One class per algorithm | `NoDiscount`, `PercentageDiscount`, `FlatDiscount`, `EidSaleDiscount` |
| **Context** | Holds a strategy and **delegates** the task to it | `ShoppingCart` |
| **Client** | Chooses a strategy and gives it to the context | `Main` |

> **বাংলায়:** **Strategy** হলো একটি **behavioral** design pattern: একটা অ্যালগরিদমের প্রতিটি সংস্করণ **আলাদা ক্লাসে** রাখা হয়, সবগুলো একটা **common interface**-এর পেছনে থাকে, ফলে যে object অ্যালগরিদমটা ব্যবহার করে (তাকে বলে **context**), সে নিজের কোড না বদলেই রানটাইমে অ্যালগরিদম **বদলে** নিতে পারে। ("Behavioral" pattern মানে object-গুলো কীভাবে আচরণ করে আর কাজ ভাগ করে নেয়; আর Singleton বা Factory-র মতো "creational" pattern হলো object **তৈরি** নিয়ে।) অংশগুলো: **Strategy interface** (সব সংস্করণ যে একটা কাজ পারে), **Concrete strategies** (প্রতিটি অ্যালগরিদমের জন্য একটা ক্লাস), **Context** (একটা strategy ধরে রাখে আর কাজটা তাকে দিয়ে করায়), আর **Client** (strategy বেছে context-কে দেয়)।

---

## 4. How it works

### 4.1 The structure

```
                  +-------------------------------------------+
                  |          ShoppingCart   (context)         |
                  +-------------------------------------------+
                  | - subtotal : double                       |
                  | - discountStrategy : DiscountStrategy     |
                  +-------------------------------------------+
                  | + setDiscountStrategy(strategy)           |
                  | + getTotal() : double                     |
                  +-------------------------------------------+
                                        |
                                        |  has-a (delegates the calculation)
                                        v
                                  <<interface>>
                  +-------------------------------------------+
                  |             DiscountStrategy              |
                  +-------------------------------------------+
                  | + calculateDiscount(subtotal) : double    |
                  +-------------------------------------------+
      ^                   ^                    ^                   ^
      |                   |     implements     |                   |
+------------+  +--------------------+  +--------------+  +-----------------+
| NoDiscount |  | PercentageDiscount |  | FlatDiscount |  | EidSaleDiscount |
+------------+  +--------------------+  +--------------+  +-----------------+
```

The cart **has a** strategy (composition). It only knows the interface, so any of the four classes (or a lambda) can be plugged in.

> **বাংলায়:** কার্টের ভেতরে একটা strategy **আছে** (has-a, অর্থাৎ composition)। কার্ট শুধু interface চেনে, তাই চারটি ক্লাসের যেকোনোটা (বা একটা lambda) সেখানে বসিয়ে দেওয়া যায়।

### 4.2 Step 1: one interface for the task

```java
@FunctionalInterface
public interface DiscountStrategy {
    double calculateDiscount(double subtotal);
}
```

Every discount rule answers the same question: *"For this subtotal, how much do we take off?"*

> **বাংলায়:** প্রতিটি ডিসকাউন্ট নিয়ম একই প্রশ্নের উত্তর দেয়: "এই subtotal-এর জন্য কত টাকা ছাড় দেব?"

### 4.3 Step 2: one class per rule

```java
public class EidSaleDiscount implements DiscountStrategy {
    @Override
    public double calculateDiscount(double subtotal) {
        double discount = subtotal * 25 / 100;
        return Math.min(discount, 1000);   // capped at 1000 Tk
    }
}
```

Each rule is small, has a clear name, and can be tested on its own. Adding Black Friday means adding **one new class**; nothing else is touched.

> **বাংলায়:** প্রতিটি নিয়ম ছোট, স্পষ্ট নামের, আর আলাদাভাবে টেস্ট করা যায়। ব্ল্যাক ফ্রাইডে যোগ করা মানে **একটা নতুন ক্লাস** লেখা; আর কিছুতে হাত দিতে হয় না।

### 4.4 Step 3: the context holds a strategy and delegates

```java
public class ShoppingCart {
    private DiscountStrategy discountStrategy = new NoDiscount();   // safe default

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double getDiscount() {
        return discountStrategy.calculateDiscount(subtotal);       // delegate
    }
}
```

The cart doesn't calculate the discount itself. It **delegates** (hands the job) to whatever strategy it currently holds. There's no `if/else` about discount types anywhere in `ShoppingCart`.

> **বাংলায়:** কার্ট নিজে ডিসকাউন্ট হিসাব করে না; এই মুহূর্তে তার কাছে যে strategy আছে, কাজটা তাকে **দিয়ে করায়** (delegate)। `ShoppingCart`-এর কোথাও ডিসকাউন্টের ধরন নিয়ে কোনো `if/else` নেই।

### 4.5 Step 4: the client picks and swaps

```java
cart.setDiscountStrategy(new PercentageDiscount(10));
cart.printReceipt("10% off");

cart.setDiscountStrategy(new EidSaleDiscount());
cart.printReceipt("Eid sale (25%, max 1000)");
```

Same cart, same method, different result. The strategy can change while the program runs.

> **বাংলায়:** একই কার্ট, একই মেথড, কিন্তু ফলাফল আলাদা। প্রোগ্রাম চলার মাঝেই strategy বদলানো যায়।

### 4.6 Strategies as lambdas (brief)

`DiscountStrategy` has exactly **one** abstract method, so it's a **functional interface**. That means a small rule doesn't need its own class; a lambda is enough:

```java
cart.setDiscountStrategy(subtotal -> subtotal * 0.05);   // student coupon: 5% off
```

`@FunctionalInterface` on the interface asks the compiler to check that it stays that way. You've already used this idea: `list.sort(comparator)` takes a **sorting strategy**, and `Comparator` is a functional interface (see Practice Example 2).

> **বাংলায়:** `DiscountStrategy`-তে ঠিক **একটা** abstract মেথড আছে, তাই এটা একটা **functional interface**। ফলে ছোট নিয়মের জন্য আলাদা ক্লাস লাগে না, একটা lambda-ই যথেষ্ট। Interface-এর ওপর `@FunctionalInterface` লিখলে কম্পাইলার নিশ্চিত করে যে এতে একটার বেশি abstract মেথড যোগ হবে না। এই ধারণা তুমি আগেই ব্যবহার করেছ: `list.sort(comparator)` আসলে একটা **sorting strategy** নেয়, আর `Comparator` একটা functional interface (Practice-এর Example 2 দেখো)।

### 4.7 Where did the `if/else` go?

The long `if/else` chain is gone from the checkout. Somebody still has to *choose* a strategy, but that choice now happens **once**, in the client, and often needs no `if/else` at all. For example, the choice can be a simple `Map` lookup (Practice Example 4):

```java
Map<String, DiscountStrategy> offers = new HashMap<>();
offers.put("EID", new EidSaleDiscount());
offers.put("NEW10", new PercentageDiscount(10));

cart.setDiscountStrategy(offers.get(promoCode));   // no if/else
```

(A Factory from the previous topic can also create the right strategy from a promo code. The two patterns work well together.)

> **বাংলায়:** চেকআউট থেকে লম্বা `if/else` চেইন উধাও। তবে কাউকে না কাউকে strategy *বেছে* নিতেই হয়; সেই বাছাই এখন হয় **একবার**, client-এ, আর অনেক সময় তাতে কোনো `if/else`-ই লাগে না, যেমন একটা `Map` থেকে প্রোমো কোড দিয়ে খুঁজে নেওয়া (Practice-এর Example 4)। আগের টপিকের Factory দিয়েও প্রোমো কোড থেকে সঠিক strategy বানানো যায়; দুটো pattern একসাথে চমৎকার কাজ করে।

---

## 5. The code: `Main.java` and the class files, line by line

Open the files next to this README. Here is what the important lines do.

---

**`DiscountStrategy.java`**

```java
@FunctionalInterface
public interface DiscountStrategy {
    double calculateDiscount(double subtotal);
}
```

The method returns **how much to take off**, not the final price. That keeps every rule simple, and the cart does the subtraction in one place.

> **বাংলায়:** মেথডটা চূড়ান্ত দাম না, **কত টাকা ছাড়** সেটা ফেরত দেয়। এতে প্রতিটি নিয়ম সহজ থাকে, আর বিয়োগটা কার্ট এক জায়গাতেই করে।

---

**`PercentageDiscount.java`**

```java
public PercentageDiscount(double percent) {
    if (percent < 0 || percent > 100) {
        throw new IllegalArgumentException("Percent must be between 0 and 100");
    }
    this.percent = percent;
}
```

A strategy can have **fields and a constructor**. `new PercentageDiscount(10)` and `new PercentageDiscount(15)` are two configured objects of the same class. The constructor rejects nonsense like 150%.

> **বাংলায়:** Strategy-রও **field আর constructor** থাকতে পারে। `new PercentageDiscount(10)` আর `new PercentageDiscount(15)` একই ক্লাসের দুটো আলাদা কনফিগার করা object। Constructor ১৫০%-এর মতো অর্থহীন মান বাতিল করে দেয়।

---

```java
return subtotal * percent / 100;
```

`subtotal` is a `double`, so the whole calculation is done with decimals. (Writing `percent / 100` first with an `int` percent would give `0`; see section 7.)

> **বাংলায়:** `subtotal` একটা `double`, তাই পুরো হিসাবটা দশমিকে হয়। (`int` percent দিয়ে আগে `percent / 100` লিখলে ফল হতো `0`; section 7 দেখো।)

---

**`FlatDiscount.java`**

```java
return Math.min(amount, subtotal);
```

`Math.min` returns the smaller of two numbers. A 300 Tk coupon on a 250 Tk order gives 250 Tk off, so the total can never go below zero.

> **বাংলায়:** `Math.min` দুটো সংখ্যার মধ্যে ছোটটা দেয়। ২৫০ টাকার অর্ডারে ৩০০ টাকার কুপন দিলে ছাড় হবে ২৫০ টাকা, তাই মোট দাম কখনো শূন্যের নিচে যাবে না।

---

**`EidSaleDiscount.java`**

```java
double discount = subtotal * PERCENT / 100;
return Math.min(discount, MAX_DISCOUNT);   // apply the cap
```

The most complex rule, yet all of its logic sits in one small class. On a 4500 Tk cart, 25% would be 1125 Tk, so the cap brings it down to 1000 Tk.

> **বাংলায়:** এটা সবচেয়ে জটিল নিয়ম, তবু এর পুরো লজিক একটা ছোট ক্লাসেই আছে। ৪৫০০ টাকার কার্টে ২৫% হতো ১১২৫ টাকা, তাই সর্বোচ্চ সীমার কারণে ছাড় হয় ১০০০ টাকা।

---

**`ShoppingCart.java`**

```java
private DiscountStrategy discountStrategy = new NoDiscount();
```

The field's type is the **interface**, so it can hold any strategy. It starts with `NoDiscount`, a "do nothing" strategy, so it's never `null`. (This trick is called a **null object**.)

> **বাংলায়:** Field-এর টাইপ **interface**, তাই এতে যেকোনো strategy রাখা যায়। শুরুতে এতে থাকে `NoDiscount`, একটা "কিছুই না করা" strategy, তাই এটা কখনো `null` হয় না। (এই কৌশলকে বলে **null object**।)

---

```java
public double getDiscount() {
    return discountStrategy.calculateDiscount(subtotal);
}
```

**The heart of the pattern: delegation.** The cart asks its current strategy to do the calculation. Polymorphism decides which `calculateDiscount()` actually runs.

> **বাংলায়:** **Pattern-এর মূল অংশ: delegation।** কার্ট তার বর্তমান strategy-কে হিসাবটা করে দিতে বলে। আসলে কোন `calculateDiscount()` চলবে, সেটা polymorphism ঠিক করে।

---

```java
System.out.println(String.format("%-26s| subtotal %.2f | discount %7.2f | total %.2f",
        label, getSubtotal(), getDiscount(), getTotal()));
```

`String.format` fills the `%` slots in order. `%-26s` prints the text left-aligned in 26 characters (so the columns line up), `%.2f` prints a number with 2 decimals, and `%7.2f` does the same in a 7-character-wide column.

> **বাংলায়:** `String.format` ক্রমানুসারে `%` চিহ্নের জায়গাগুলো পূরণ করে। `%-26s` লেখাটাকে ২৬ ঘরের মধ্যে বাম দিকে সাজিয়ে প্রিন্ট করে (তাই কলামগুলো সোজা থাকে), `%.2f` সংখ্যাকে দুই ঘর দশমিকে দেখায়, আর `%7.2f` একই কাজ ৭ ঘর চওড়া কলামে করে।

---

**`Main.java`**

```java
cart.setDiscountStrategy(new PercentageDiscount(10));
cart.printReceipt("10% off");

cart.setDiscountStrategy(new FlatDiscount(300));
cart.printReceipt("300 Tk off");
```

**The most important lines in this lesson.** The same `cart` object and the same `printReceipt()` produce different totals, because only the plugged-in strategy changed.

> **বাংলায়:** **এই লাইনগুলোই আজকের মূল বিষয়।** একই `cart` object আর একই `printReceipt()` আলাদা আলাদা মোট দাম দেখাচ্ছে, কারণ বদলেছে শুধু লাগানো strategy-টা।

---

```java
cart.setDiscountStrategy(subtotal -> subtotal * 0.05);
```

A lambda as a strategy. Java turns it into a `DiscountStrategy` object whose `calculateDiscount(subtotal)` returns `subtotal * 0.05`.

> **বাংলায়:** এখানে একটা lambda-ই strategy। Java এটাকে একটা `DiscountStrategy` object বানিয়ে নেয়, যার `calculateDiscount(subtotal)` ফেরত দেয় `subtotal * 0.05`।

---

## 6. Expected output

**`java Main.java`**

```
=== STEP 1: Customer fills the cart ===
Added Panjabi (2500.00 Tk)
Added Attar (800.00 Tk)
Added Sandals (1200.00 Tk)

=== STEP 2: Checkout with the default strategy ===
No discount               | subtotal 4500.00 | discount    0.00 | total 4500.00

=== STEP 3: Swap the strategy at runtime ===
10% off                   | subtotal 4500.00 | discount  450.00 | total 4050.00
300 Tk off                | subtotal 4500.00 | discount  300.00 | total 4200.00
Eid sale (25%, max 1000)  | subtotal 4500.00 | discount 1000.00 | total 3500.00

=== STEP 4: A strategy written as a lambda ===
Student coupon 5%         | subtotal 4500.00 | discount  225.00 | total 4275.00
```

The subtotal is always 4500.00; only the discount column changes as we swap strategies.

> **বাংলায়:** Subtotal সবসময় ৪৫০০.০০; strategy বদলানোর সাথে সাথে শুধু discount কলামটা বদলাচ্ছে।

**`java Practice.java`**

```
=== Example 1: Grading Strategies ===
CSE-1101 (letter grades)
  Robin - 86.0 -> A+
  Tanvir - 72.5 -> A-
  Mitu - 58.0 -> B-
  Sabbir - 35.0 -> F
CSE-1101 (pass/fail, pass mark 40)
  Robin - 86.0 -> PASS
  Tanvir - 72.5 -> PASS
  Mitu - 58.0 -> PASS
  Sabbir - 35.0 -> FAIL

=== Example 2: Feed Sorting Strategies ===
Latest first (default):
  Rafi: Finished my Java lab! (12 likes, 5 min ago)
  Tanvir: New coding vlog is live (95 likes, 30 min ago)
  Mitu: Sunset at Cox's Bazar (340 likes, 180 min ago)
  Robin: Exam tips for CSE-1101 (510 likes, 600 min ago)
Most liked first:
  Robin: Exam tips for CSE-1101 (510 likes, 600 min ago)
  Mitu: Sunset at Cox's Bazar (340 likes, 180 min ago)
  Tanvir: New coding vlog is live (95 likes, 30 min ago)
  Rafi: Finished my Java lab! (12 likes, 5 min ago)
Trending (likes per minute):
  Tanvir: New coding vlog is live (95 likes, 30 min ago)
  Rafi: Finished my Java lab! (12 likes, 5 min ago)
  Mitu: Sunset at Cox's Bazar (340 likes, 180 min ago)
  Robin: Exam tips for CSE-1101 (510 likes, 600 min ago)

=== Example 3: Interest Strategies ===
Simple interest   | interest  24000.00 | you get 124000.00 Tk
Compound interest | interest  25971.20 | you get 125971.20 Tk
Promo (+2000 Tk)  | interest  26000.00 | you get 126000.00 Tk

=== Example 4: Export Format Strategies ===
JSON -> {"id": "261010159", "name": "Sabbir Hossain Robin", "cgpa": 3.85}
CSV -> 261010159,Sabbir Hossain Robin,3.85
TEXT -> Sabbir Hossain Robin (261010159) has a CGPA of 3.85
XML -> Sabbir Hossain Robin (261010159) has a CGPA of 3.85
```

In Example 2, the same four posts appear in three different orders: one feed, three sorting strategies. In Example 4, `XML` isn't in the map, so `getOrDefault` falls back to the `TEXT` strategy.

> **বাংলায়:** Example 2-তে একই চারটি পোস্ট তিনটি আলাদা ক্রমে এসেছে: ফিড একটাই, sorting strategy তিনটা। Example 4-এ `XML` ম্যাপে নেই, তাই `getOrDefault` বিকল্প হিসেবে `TEXT` strategy ব্যবহার করেছে।

---

## 7. Common mistakes and how to fix them

These are the **real** messages printed by the Java compiler or the JVM.

| # | Mistake | What you see | Fix |
|---|---|---|---|
| 1 | No default strategy, and checkout runs before one is set | `Exception in thread "main" java.lang.NullPointerException: Cannot invoke "DiscountStrategy.calculateDiscount(double)" because "this.discountStrategy" is null` | Start with a safe default (`new NoDiscount()`), or require a strategy in the constructor |
| 2 | Wrong parameter type in a strategy: `calculateDiscount(int subtotal)` | `FlatDiscount is not abstract and does not override abstract method calculateDiscount(double) in DiscountStrategy` (with `@Override` you also get `method does not override or implement a method from a supertype`) | Copy the exact signature from the interface; always write `@Override` |
| 3 | Using a lambda when the interface has **two** abstract methods | `incompatible types: DiscountStrategy is not a functional interface` … `multiple non-overriding abstract methods found in interface DiscountStrategy` | Keep the strategy interface to one abstract method, or write a class instead of a lambda |
| 4 | Integer division: `int percent` and `subtotal * (percent / 100)` | No error! `discount 0.00` for "10% off", because `10 / 100` is `0` in integer math | Write `subtotal * percent / 100`, or make `percent` a `double` |
| 5 | Flat discount without a limit: `return amount;` | No error! A 300 Tk coupon on a 250 Tk order: `total -50.00` | `return Math.min(amount, subtotal);` |
| 6 | The context's field/setter uses a concrete class: `setDiscountStrategy(PercentageDiscount s)` | `incompatible types: FlatDiscount cannot be converted to PercentageDiscount` | Use the interface type: `DiscountStrategy` |
| 7 | A lambda uses a local variable that is changed later: `rate = 0.10;` then `s -> s * rate` | `local variables referenced from a lambda expression must be final or effectively final` | Don't reassign the variable (or copy it into a new one that never changes) |
| 8 | Putting `if (discountStrategy instanceof PercentageDiscount) …` inside the context | No error, but the `if/else` chain is back | The context should only call `discountStrategy.calculateDiscount(...)` |

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: (১) কোনো default strategy না রাখা, ফলে strategy সেট করার আগেই checkout চালালে `NullPointerException`; শুরুতেই `new NoDiscount()` দিয়ে রাখো। (২) Strategy ক্লাসে প্যারামিটারের টাইপ ভুল (`int` বনাম `double`); interface থেকে হুবহু signature কপি করো আর সবসময় `@Override` লেখো। (৩) দুটো abstract মেথডওয়ালা interface-এর জন্য lambda লেখা; lambda শুধু functional interface-এর জন্যই চলে। (৪) Integer division: `10 / 100` integer হিসাবে `0`, তাই কোনো error ছাড়াই ডিসকাউন্ট শূন্য হয়ে যায়। (৫) Flat ডিসকাউন্টে সীমা না রাখা, ফলে মোট দাম ঋণাত্মক! (৬) Context-এ interface-এর বদলে concrete ক্লাসের টাইপ ব্যবহার করা; তখন অন্য strategy বসানো যায় না। (৭) Lambda-র ভেতরে এমন local ভেরিয়েবল ব্যবহার করা যেটা পরে বদলানো হয়েছে। (৮) Context-এর ভেতরে `instanceof` দিয়ে আবার `if/else` লেখা; এতে pattern-এর পুরো উদ্দেশ্যই নষ্ট হয়ে যায়।

---

## 8. Comparing similar ideas

### Strategy vs a long `if/else` chain

| | `if/else` inside one method | Strategy |
|---|---|---|
| Where do the rules live? | All together in one growing method | One small class (or lambda) per rule |
| Adding a rule | Edit the working method, re-test everything | Add a new class; existing code untouched |
| Testing one rule | Hard: it's tangled with the others | Easy: test that one class |
| Reusing a rule elsewhere | Copy and paste | Pass the same strategy object |
| Choosing at runtime | Pass a magic string like `"EID"` | Pass an object; typos become compiler errors |
| Best when | Two or three tiny rules that never change | Many rules, or rules that change often |

> **বাংলায়:** `if/else`-এ সব নিয়ম একটা ক্রমশ বড় হতে থাকা মেথডে জট পাকিয়ে থাকে; নতুন নিয়ম যোগ করতে চালু কোড এডিট করতে হয়, একটা নিয়ম আলাদা করে টেস্ট বা পুনর্ব্যবহার করা কঠিন, আর `"EID"`-এর মতো স্ট্রিংয়ে বানান ভুল হলে চুপচাপ ভুল ফল আসে। Strategy-তে প্রতিটি নিয়ম একটা ছোট ক্লাসে (বা lambda-য়), নতুন নিয়ম মানে নতুন ক্লাস, পুরোনো কোড অক্ষত। তবে মাত্র দুই-তিনটা ছোট নিয়ম থাকলে, যেগুলো কখনো বদলাবে না, সাধারণ `if/else`-ই বেশি পরিষ্কার।

### Strategy vs Factory

| | Factory | Strategy |
|---|---|---|
| Kind of pattern | Creational | Behavioral |
| Question it answers | "**Which object** should I create?" | "**Which algorithm** should I use?" |
| What you get | A new object | A different behaviour plugged into an existing object |
| Example | `NotificationFactory.create("SMS")` | `cart.setDiscountStrategy(new EidSaleDiscount())` |

They often work **together**: a factory can turn a promo code like `"EID"` into the right `DiscountStrategy` object, and the cart then uses it.

> **বাংলায়:** Factory একটা creational pattern, সে উত্তর দেয় "**কোন object** বানাব?"; Strategy একটা behavioral pattern, সে উত্তর দেয় "**কোন অ্যালগরিদম** ব্যবহার করব?"। Factory তোমাকে একটা নতুন object দেয়; Strategy একটা চালু object-এর আচরণ বদলে দেয়। এরা প্রায়ই **একসাথে** কাজ করে: factory `"EID"`-এর মতো প্রোমো কোড থেকে সঠিক `DiscountStrategy` object বানায়, আর কার্ট সেটা ব্যবহার করে।

### A strategy class vs a lambda

| | Class (`PercentageDiscount`) | Lambda (`s -> s * 0.05`) |
|---|---|---|
| Length | A few lines in its own file | One line |
| Can have fields, a constructor, validation | Yes | No (only what it captures) |
| Works when the interface has 2+ abstract methods | Yes | No |
| Easy to reuse and test by name | Yes | Only if you store it in a variable |
| Best for | Real business rules used in many places | Small, one-off rules |

> **বাংলায়:** **ক্লাস** একটু লম্বা, কিন্তু এতে field, constructor আর যাচাই রাখা যায়, interface-এ একাধিক মেথড থাকলেও চলে, আর নাম ধরে সহজে পুনর্ব্যবহার ও টেস্ট করা যায়; তাই আসল ব্যবসায়িক নিয়মের জন্য ক্লাস ভালো। **Lambda** এক লাইনের, ছোট আর একবারের নিয়মের জন্য দারুণ, তবে শুধু functional interface-এর জন্যই কাজ করে।

### Strategy vs inheritance

You could also write `EidShoppingCart extends ShoppingCart` and override `getDiscount()`. But then a cart's discount is fixed **when the object is created**: an `EidShoppingCart` can't become a normal cart when the sale ends. And with 5 kinds of discount and 3 kinds of cart, you'd need 15 subclasses. With Strategy, you have 5 + 3 classes and you can combine them freely at runtime. This is the famous design advice **"favour composition over inheritance."**

> **বাংলায়:** `EidShoppingCart extends ShoppingCart` লিখে `getDiscount()` override করলেও কাজ হয়। কিন্তু তখন object তৈরির সময়েই কার্টের ডিসকাউন্ট স্থির হয়ে যায়: সেল শেষ হলে একটা `EidShoppingCart` আর সাধারণ কার্টে বদলাতে পারে না। আর ৫ ধরনের ডিসকাউন্ট আর ৩ ধরনের কার্ট থাকলে লাগবে ১৫টা subclass! Strategy-তে লাগে ৫ + ৩টা ক্লাস, আর রানটাইমে ইচ্ছেমতো মেলানো যায়। এটাই বিখ্যাত ডিজাইন পরামর্শ: **"inheritance-এর চেয়ে composition বেছে নাও।"**

---

## 9. When to use it / when NOT to use it

**Use Strategy when:**

- There are **several ways to do the same task** (discounts, fees, sorting, grading, interest, export formats), and the choice depends on the user, the date, or a setting.
- You see a long `if/else` or `switch` on a "type" that picks a calculation.
- New rules keep arriving and you want to add them **without touching tested code**.
- You want to test each rule separately.

**Do NOT use Strategy when:**

- There are only one or two simple rules that will never change. A plain `if` is easier to read.
- The "algorithms" need completely different inputs, so a common interface would be forced and awkward.
- It would create lots of tiny classes for trivial logic. Consider lambdas, or keep it simple.

> **বাংলায়:** **কখন Strategy ব্যবহার করবে:** একই কাজ করার **অনেকগুলো উপায়** থাকলে (ডিসকাউন্ট, ফি, sorting, গ্রেডিং, সুদ, এক্সপোর্ট ফরম্যাট), আর কোনটা লাগবে তা ইউজার, তারিখ বা সেটিংসের ওপর নির্ভর করলে; কোনো "type" দেখে হিসাব বেছে নেওয়ার লম্বা `if/else` বা `switch` দেখলে; নতুন নিয়ম বারবার আসলে আর টেস্ট করা কোডে হাত না দিয়ে যোগ করতে চাইলে; প্রতিটি নিয়ম আলাদা করে টেস্ট করতে চাইলে। **কখন ব্যবহার করবে না:** মাত্র এক-দুইটা সহজ নিয়ম থাকলে যেগুলো কখনো বদলাবে না; "অ্যালগরিদমগুলোর" ইনপুট একদম আলাদা হলে, যেখানে common interface জোর করে বানাতে হয়; আর তুচ্ছ লজিকের জন্য অসংখ্য ছোট ক্লাস তৈরি হলে (তখন lambda ব্যবহার করো বা সহজ রাখো)।

---

## 10. How to run

**In the terminal.** The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/06-Design-Patterns/03-Strategy"

java Main.java        # runs the main example
java Practice.java    # runs the practice examples
```

Since Java 22, `java Main.java` automatically compiles the other files it uses (`ShoppingCart.java`, `DiscountStrategy.java`, …) from the same folder. The classic `javac *.java` then `java Main` also works, but leaves `.class` files behind.

**In VS Code:** open `Main.java` (or `Practice.java`) and click the small **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই পুরো পথ কোটেশনের ভেতরে লেখো। Java 22 থেকে `java Main.java` একই ফোল্ডারের দরকারি ফাইলগুলো (`ShoppingCart.java`, `DiscountStrategy.java` …) নিজেই কম্পাইল করে নেয়। পুরোনো নিয়মে `javac *.java` তারপর `java Main` চালালেও হবে, তবে ফোল্ডারে `.class` ফাইল থেকে যাবে। VS Code-এ `main`-এর ওপরে **Run** ক্লিক করলেও চলবে।

---

## 11. Quick revision notes

- **Strategy** = each version of an algorithm in its own class, behind one interface, **swappable at runtime**.
- Participants: **Strategy** interface, **concrete strategies**, the **context**, the **client**.
- The context **has-a** strategy (composition) and **delegates** the work to it.
- The context's field type is the **interface**, never a concrete strategy.
- Give the context a safe default (`NoDiscount`) so the strategy is never `null`.
- Adding a rule = adding one class (or lambda). The context doesn't change.
- A strategy interface with **one** abstract method is a **functional interface**: lambdas work.
- `Comparator` is the JDK's built-in sorting strategy.
- Strategy replaces long `if/else` chains; the choice moves to the client (often a `Map` lookup).
- Factory = *which object to create*; Strategy = *which algorithm to use*.

> **বাংলায়:** **Strategy** মানে একটা অ্যালগরিদমের প্রতিটি সংস্করণ আলাদা ক্লাসে, একটা interface-এর পেছনে, আর রানটাইমে বদলানো যায়। অংশ চারটি: Strategy interface, concrete strategies, context আর client। Context-এর ভেতরে একটা strategy থাকে (has-a), আর কাজটা সে strategy-কে দিয়ে করায়। Context-এর field-এর টাইপ সবসময় interface, আর একটা নিরাপদ default (`NoDiscount`) রাখো যাতে কখনো `null` না হয়। নতুন নিয়ম মানে একটা নতুন ক্লাস বা lambda, context অপরিবর্তিত। একটা abstract মেথডওয়ালা strategy interface হলো functional interface, তাই lambda চলে; `Comparator` হলো JDK-র নিজস্ব sorting strategy। Strategy লম্বা `if/else` সরিয়ে দেয়। মনে রেখো: Factory ঠিক করে *কোন object বানাব*, Strategy ঠিক করে *কোন অ্যালগরিদম চালাব*।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with section 6.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Check your work against **`Solutions.md`** only after you've tried, then tell me when you're done and I'll review your code.
4. Next topic: **04-Observer**, a pattern for notifying many objects automatically when something changes (like followers getting notified when a creator posts).

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট section 6-এর সাথে মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। নিজে চেষ্টা করার পরেই কেবল **`Solutions.md`** দেখো, তারপর আমাকে জানাও, আমি তোমার কোড রিভিউ করব। পরের টপিক **04-Observer**: কিছু বদলালে অনেকগুলো object-কে স্বয়ংক্রিয়ভাবে জানিয়ে দেওয়ার pattern (যেমন কোনো creator পোস্ট দিলে তার followers নোটিফিকেশন পায়)।
