# 04 · Observer: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). For example, `Observer`, `Follower` and `NoticeBoard` are taken, but `SuperFan`, `OrderListener` and `PriceHistory` are free. You can write them (without `public`) below your `ExerciseN` class in the same file.
- Exercises 1, 2 and 4 **reuse** classes from this folder (`ContentCreator`, `Observer`, `NoticeBoard`, `MonitoredAccount`, …). Don't copy them; just use them. `java Exercise1.java` finds them automatically.
- Watch out for VS Code adding `import java.util.Observer;` at the top of your file. Delete it: you want this folder's `Observer` (see mistake 6 in the README).
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Observer exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও যা এই ফোল্ডারের কোনো ফাইলে আগে থেকে ব্যবহার হয়নি (অথবা ক্লাসটা আলাদা ফাইলে রাখো)। যেমন `Observer`, `Follower` বা `NoticeBoard` নাম আগেই নেওয়া, কিন্তু `SuperFan`, `OrderListener` বা `PriceHistory` খালি। Exercise 1, 2 আর 4-এ এই ফোল্ডারের ক্লাসগুলো (`ContentCreator`, `Observer`, `NoticeBoard`, `MonitoredAccount` …) **সরাসরি ব্যবহার** করবে, কপি করবে না; `java Exercise1.java` নিজেই সেগুলো খুঁজে নেবে। VS Code যদি ফাইলের ওপরে `import java.util.Observer;` যোগ করে দেয়, সেটা মুছে ফেলো; তোমার দরকার এই ফোল্ডারের `Observer` (README-র ৬ নম্বর ভুল দেখো)। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Two New Kinds of Follower ⭐ (Easy)

Use `ContentCreator`, `Observer` and `Follower`, which are **already in this folder**. Don't change any of them.

1. Write `SuperFan implements Observer`. Its constructor takes a name. Its `update(...)` reacts to **every** post and prints:
   `  [SuperFan Mitu] Liked and shared "<post title>" within seconds!`
2. Write `KeywordWatcher implements Observer`. Its constructor takes a name and a keyword. Its `update(...)` reacts **only** if the post title contains the keyword (ignoring upper/lower case) and prints:
   `  [Nusrat's java alert] <creator name>: <post title>`
   (Hint: `postTitle.toLowerCase().contains(keyword)`, with the keyword also in lowercase.)
3. In `main`, create a creator `"Tech With Tania"`. Subscribe a `Follower("Sabbir")`, a `SuperFan("Mitu")` and a `KeywordWatcher("Nusrat", "java")`, and print the subscriber count.
4. Publish `"Java records in 10 minutes"` and `"My desk setup tour"`.
5. Mitu unsubscribes. Print the new count, then publish `"Top 5 Java interview questions"`.
6. In a comment, answer: *why didn't `ContentCreator` need any change to work with your two new classes?*

Expected output:

```
Subscribers: 3

Tech With Tania published post #1: "Java records in 10 minutes"
  [Notification to Sabbir] Tech With Tania posted: Java records in 10 minutes
  [SuperFan Mitu] Liked and shared "Java records in 10 minutes" within seconds!
  [Nusrat's java alert] Tech With Tania: Java records in 10 minutes
Tech With Tania published post #2: "My desk setup tour"
  [Notification to Sabbir] Tech With Tania posted: My desk setup tour
  [SuperFan Mitu] Liked and shared "My desk setup tour" within seconds!

Mitu unsubscribed. Subscribers: 2
Tech With Tania published post #3: "Top 5 Java interview questions"
  [Notification to Sabbir] Tech With Tania posted: Top 5 Java interview questions
  [Nusrat's java alert] Tech With Tania: Top 5 Java interview questions
```

> **বাংলায়:** এই ফোল্ডারে **আগে থেকেই থাকা** `ContentCreator`, `Observer` আর `Follower` ব্যবহার করো, এগুলোর কোনোটাই বদলাবে না। (১) `SuperFan` লেখো, যে **প্রতিটি** পোস্টে সাড়া দেয়। (২) `KeywordWatcher` লেখো, যে constructor-এ একটা নাম আর একটা keyword নেয়, আর শুধু তখনই সাড়া দেয় যখন পোস্টের শিরোনামে keyword-টা থাকে (ছোট-বড় হাতের অক্ষর উপেক্ষা করে; ইঙ্গিত: `toLowerCase().contains(...)`)। (৩) `main`-এ "Tech With Tania" নামে একজন creator বানাও, তিনজনকে subscribe করাও আর subscriber সংখ্যা প্রিন্ট করো। (৪) দুটো পোস্ট দাও। (৫) মিতু unsubscribe করবে; নতুন সংখ্যা প্রিন্ট করে আরেকটা পোস্ট দাও। (৬) কমেন্টে উত্তর দাও: তোমার নতুন দুটো ক্লাসের সাথে কাজ করতে `ContentCreator`-এ কোনো পরিবর্তন লাগল না কেন?

---

## Exercise 2: Lambda Observers on the Notice Board ⭐ (Easy)

Use the `NoticeBoard` and `NoticeListener` that are **already in this folder**. Don't write any new class: write every observer as a **lambda**.

1. Create a `NoticeBoard` and an empty `List<String> archive = new ArrayList<>();`.
2. Subscribe three lambda observers:
   - **Hall screen**: prints every notice as `  [Hall screen] <notice>`.
   - **Library desk**: prints `  [Library desk] <notice>` only if the notice contains the word "library" (any case). Store this one in a `NoticeListener` variable called `libraryDesk`.
   - **Office archive**: adds every notice to `archive`.
3. Publish `"Library will open at 8 AM during exams"` and `"Sports week starts on Sunday"`.
4. Unsubscribe `libraryDesk`, print `(library desk unsubscribed)`, and publish `"New library books for CSE students"`.
5. Now try to remove the hall screen by writing the **same lambda again** inside `board.unsubscribe(...)`. Print `(tried to unsubscribe the hall screen)` and publish `"Convocation registration is open"`.
6. Print the archive, numbered.
7. In a comment, explain: *why is the hall screen still subscribed after step 5?*

Expected output:

```
NOTICE: Library will open at 8 AM during exams
  [Hall screen] Library will open at 8 AM during exams
  [Library desk] Library will open at 8 AM during exams
NOTICE: Sports week starts on Sunday
  [Hall screen] Sports week starts on Sunday
(library desk unsubscribed)
NOTICE: New library books for CSE students
  [Hall screen] New library books for CSE students
(tried to unsubscribe the hall screen)
NOTICE: Convocation registration is open
  [Hall screen] Convocation registration is open
Archive (4 notices):
  1. Library will open at 8 AM during exams
  2. Sports week starts on Sunday
  3. New library books for CSE students
  4. Convocation registration is open
```

(Hint: a lambda can call `archive.add(notice)` because the variable `archive` is never reassigned. It could not do `count++` on a local `int`.)

> **বাংলায়:** এই ফোল্ডারের `NoticeBoard` আর `NoticeListener` ব্যবহার করো; নতুন কোনো ক্লাস লিখবে না, প্রতিটি observer লিখবে **lambda** দিয়ে। তিনটি observer subscribe করাও: হলের স্ক্রিন (সব নোটিশ প্রিন্ট করে), লাইব্রেরি ডেস্ক (শুধু "library" শব্দওয়ালা নোটিশ; এটা `libraryDesk` নামের ভেরিয়েবলে রাখো), আর অফিসের আর্কাইভ (প্রতিটি নোটিশ `archive` তালিকায় যোগ করে)। দুটো নোটিশ দাও, তারপর `libraryDesk` unsubscribe করে আরেকটা দাও। এরপর হলের স্ক্রিনকে সরাতে `unsubscribe(...)`-এর ভেতরে **হুবহু একই lambda আবার লেখো**, তারপর আরেকটা নোটিশ দাও। শেষে আর্কাইভ নম্বরসহ প্রিন্ট করো, আর কমেন্টে ব্যাখ্যা করো: হলের স্ক্রিন এখনো subscribe করা আছে কেন? (ইঙ্গিত: lambda `archive.add(notice)` কল করতে পারে, কারণ `archive` ভেরিয়েবলটা কখনো নতুন করে assign হয় না; কিন্তু local `int`-এ `count++` করতে পারত না।)

---

## Exercise 3: Refactor the Hard-Coded Order Notifications ⭐⭐ (Medium)

An online shop's checkout looks like this. Save it as `Exercise3.java` and run it first:

```java
public class Exercise3 {
    public static void main(String[] args) {
        Checkout checkout = new Checkout();
        checkout.placeOrder("ORD-101", "Nusrat", 2450.0);
        checkout.placeOrder("ORD-102", "Rafi", 780.0);
    }
}

// Checkout knows (and creates) every class that cares about an order
class Checkout {
    private EmailSender email = new EmailSender();
    private Inventory inventory = new Inventory();
    private InvoicePrinter invoice = new InvoicePrinter();
    private LoyaltyProgram loyalty = new LoyaltyProgram();

    public void placeOrder(String orderId, String customer, double amount) {
        System.out.println("Order " + orderId + " placed by " + customer
                + " (" + String.format("%.2f", amount) + " Tk)");
        email.sendConfirmation(orderId, customer);
        inventory.reserveItems(orderId);
        invoice.print(orderId, amount);
        loyalty.addPoints(customer, amount);
    }
}

class EmailSender {
    public void sendConfirmation(String orderId, String customer) {
        System.out.println("  [Email] Order " + orderId + " confirmed. Thank you, " + customer + "!");
    }
}

class Inventory {
    public void reserveItems(String orderId) {
        System.out.println("  [Inventory] Items for " + orderId + " reserved");
    }
}

class InvoicePrinter {
    public void print(String orderId, double amount) {
        System.out.println("  [Invoice] " + orderId + " | " + String.format("%.2f", amount) + " Tk");
    }
}

class LoyaltyProgram {
    public void addPoints(String customer, double amount) {
        int points = (int) (amount / 100);   // 1 point per 100 Tk
        System.out.println("  [Loyalty] " + customer + " earned " + points + " points");
    }
}
```

1. In a comment, list what you would have to change **in `Checkout`** to add an SMS to the rider. Why is that a problem?
2. Create an interface `OrderListener` with `void orderPlaced(String orderId, String customer, double amount)`.
3. Turn `Checkout` into a **subject**: a `List<OrderListener>`, `addListener(...)` (ignore duplicates), `removeListener(...)`, and a loop in `placeOrder` that notifies every listener. When you're done, `Checkout` must **not** mention `EmailSender`, `Inventory`, `InvoicePrinter` or `LoyaltyProgram` anywhere.
4. Make the four helper classes implement `OrderListener` (each one moves its code into `orderPlaced`).
5. In `main`, create the listeners and add them to the checkout. Then add a **new feature as a lambda**, without touching `Checkout`: for orders of 2000 Tk or more, print `  [Rider SMS] Big order <id>: bring a second bag`.
6. Place `ORD-101`. Then the loyalty program ends: remove it, print `(loyalty program ended)`, and place `ORD-102`.

Expected output after the refactor:

```
Order ORD-101 placed by Nusrat (2450.00 Tk)
  [Email] Order ORD-101 confirmed. Thank you, Nusrat!
  [Inventory] Items for ORD-101 reserved
  [Invoice] ORD-101 | 2450.00 Tk
  [Loyalty] Nusrat earned 24 points
  [Rider SMS] Big order ORD-101: bring a second bag
(loyalty program ended)
Order ORD-102 placed by Rafi (780.00 Tk)
  [Email] Order ORD-102 confirmed. Thank you, Rafi!
  [Inventory] Items for ORD-102 reserved
  [Invoice] ORD-102 | 780.00 Tk
```

> **বাংলায়:** একটা অনলাইন শপের চেকআউট ওপরের মতো লেখা: `Checkout` নিজেই চারটি ক্লাসের object বানায় আর তাদের আলাদা আলাদা নামের মেথড সরাসরি কল করে। আগে কোডটা রান করো। (১) কমেন্টে লেখো, রাইডারকে SMS পাঠাতে চাইলে `Checkout`-এ কী কী বদলাতে হতো, আর সেটা সমস্যা কেন। (২) `OrderListener` interface বানাও। (৩) `Checkout`-কে **subject** বানাও: listener-দের তালিকা, `addListener` (একই listener দুবার নয়), `removeListener`, আর `placeOrder`-এর ভেতরে সবাইকে জানানোর loop; শেষে `Checkout`-এর কোথাও চারটি helper ক্লাসের নাম থাকবে না। (৪) চারটি helper ক্লাসকে `OrderListener` implement করাও। (৫) `main`-এ listener-গুলো যোগ করো, তারপর `Checkout`-এ হাত না দিয়ে একটা **নতুন ফিচার lambda দিয়ে** যোগ করো: ২০০০ টাকা বা তার বেশি অর্ডারে রাইডারের জন্য SMS। (৬) প্রথম অর্ডার দাও, তারপর loyalty প্রোগ্রাম শেষ হলো: সেটা remove করে দ্বিতীয় অর্ডার দাও।

---

## Exercise 4: Smarter Bank Alerts ⭐⭐ (Medium)

Use `MonitoredAccount` and `BalanceListener` from **this folder** (Practice Example 1). Write three new listeners:

| Listener class | What it does |
|---|---|
| `MiniStatement` | Remembers only the **last 3** transactions. A `print()` method shows them. |
| `LowBalanceAlert` | Constructor takes a limit. After any transaction, if the new balance is **below** the limit, prints a warning. |
| `SpendingBudget` | Constructor takes a budget. Adds up **withdrawals only**. The first time the total goes **over** the budget, it prints a warning, and never again after that. |

1. Write the three classes. (Hints: for `MiniStatement`, add each line to a `List<String>` and `remove(0)` when the size goes above 3. A line can be built with `String.format("%-8s %9.2f  balance %9.2f", type, amount, newBalance)`. For `SpendingBudget`, use a `boolean warned` field.)
2. In `main`, open account `"2002-7788"` with 15000 Tk and add all three listeners (low-balance limit 2000, budget 10000).
3. Withdraw 4000, withdraw 5500, deposit 1000, withdraw 3000, withdraw 2000.
4. Try to withdraw 5000. `MonitoredAccount` throws an `IllegalArgumentException`; catch it and print `Failed: ` plus the message.
5. Remove the low-balance alert, print `(low-balance alert turned off)`, and withdraw 500.
6. Print an empty line and the mini statement.
7. In a comment, answer: *why did no listener hear about the failed withdrawal?*

Expected output:

```
WITHDRAW 4000.00 -> balance 11000.00
WITHDRAW 5500.00 -> balance 5500.00
DEPOSIT 1000.00 -> balance 6500.00
WITHDRAW 3000.00 -> balance 3500.00
  [Budget] You have spent 12500.00 Tk, over your 10000.00 Tk budget
WITHDRAW 2000.00 -> balance 1500.00
  [Low balance] A/C 2002-7788 has only 1500.00 Tk left
Failed: Insufficient balance
(low-balance alert turned off)
WITHDRAW 500.00 -> balance 1000.00

Mini statement (last 3):
  WITHDRAW   3000.00  balance   3500.00
  WITHDRAW   2000.00  balance   1500.00
  WITHDRAW    500.00  balance   1000.00
```

(The `WITHDRAW … -> balance …` lines are printed by `MonitoredAccount` itself.)

> **বাংলায়:** এই ফোল্ডারের `MonitoredAccount` আর `BalanceListener` (Practice-এর Example 1) ব্যবহার করে তিনটি নতুন listener লেখো: `MiniStatement` (শুধু **শেষ ৩টি** লেনদেন মনে রাখে, `print()` দিয়ে দেখায়), `LowBalanceAlert` (ব্যালান্স নির্দিষ্ট সীমার **নিচে** নামলে সতর্ক করে), আর `SpendingBudget` (শুধু **উত্তোলনগুলো** যোগ করে; মোট খরচ বাজেট **ছাড়ালে প্রথমবার** সতর্ক করে, পরে আর না; ইঙ্গিত: `boolean warned` field)। `main`-এ ১৫০০০ টাকা দিয়ে অ্যাকাউন্ট খুলে তিনটি listener যোগ করো, ওপরের লেনদেনগুলো করো, ৫০০০ টাকা তোলার চেষ্টা করে exception ধরো, তারপর low-balance অ্যালার্ট বন্ধ করে আরও ৫০০ টাকা তোলো আর শেষে মিনি স্টেটমেন্ট প্রিন্ট করো। কমেন্টে উত্তর দাও: ব্যর্থ উত্তোলনের খবর কোনো listener পেল না কেন?

---

## Exercise 5: Price-Drop Alerts ⭐⭐⭐ (Challenging)

An e-commerce site lets customers "watch" products. Build it from scratch:

1. Interface `PriceListener` with `void priceChanged(TrackedProduct product, double oldPrice)`. (This is **pull** for the product, plus **push** for the old price.)
2. Subject `TrackedProduct(name, price)` with `watch(listener)` (ignore duplicates), `unwatch(listener)`, getters `getName()`, `getPrice()`, `getWatcherCount()`, and `setPrice(double newPrice)`:
   - a price of 0 or less throws `IllegalArgumentException("Price must be positive")`;
   - if the price is the same as before, print `<name>: price unchanged (<price> Tk)` and notify **nobody**;
   - otherwise update the price, print `<name>: <old> -> <new> Tk` and notify every listener.
3. Observer `TargetPriceWatcher(customer, targetPrice)`: when the product's price is at or below the target, print an alert and then **unwatch itself** (one alert only).
4. Observer `PriceHistory`: **one** object that watches **several** products. It records `"<name>: <old> -> <new>"` for every change, and `printReport()` prints them all.
5. A **lambda** observer called `hotDeals`: if the price dropped by **20% or more**, print `  [HOT DEAL] <name> is <percent>% cheaper: now <price> Tk`.
6. **First write `setPrice` looping directly over the listener list** (no copy) and run `main` below. Copy the exception's first line into a comment, then fix the loop.

Use this `main`:

```java
TrackedProduct watch = new TrackedProduct("Smart Watch", 6500);
TrackedProduct speaker = new TrackedProduct("Bluetooth Speaker", 3200);
PriceHistory history = new PriceHistory();
// PriceListener hotDeals = ... your lambda ...

watch.watch(new TargetPriceWatcher("Nusrat", 5000));
watch.watch(new TargetPriceWatcher("Tanvir", 5500));
watch.watch(history);
watch.watch(hotDeals);

speaker.watch(new TargetPriceWatcher("Mitu", 2500));
speaker.watch(history);     // the SAME history object watches both products
speaker.watch(hotDeals);

watch.setPrice(5900);
watch.setPrice(5400);       // Tanvir's target
watch.setPrice(5400);       // no change: nobody is notified
speaker.setPrice(2400);     // Mitu's target, and a 25% drop
watch.setPrice(4200);       // Nusrat's target, and a 22% drop
watch.setPrice(4800);       // the price goes UP again

System.out.println();
System.out.println("Watchers left: " + watch.getName() + " " + watch.getWatcherCount()
        + ", " + speaker.getName() + " " + speaker.getWatcherCount());
history.printReport();
```

Expected output (after the fix):

```
Smart Watch: 6500.00 -> 5900.00 Tk
Smart Watch: 5900.00 -> 5400.00 Tk
  [Alert to Tanvir] Smart Watch is now 5400.00 Tk (your target: 5500.00)
Smart Watch: price unchanged (5400.00 Tk)
Bluetooth Speaker: 3200.00 -> 2400.00 Tk
  [Alert to Mitu] Bluetooth Speaker is now 2400.00 Tk (your target: 2500.00)
  [HOT DEAL] Bluetooth Speaker is 25% cheaper: now 2400.00 Tk
Smart Watch: 5400.00 -> 4200.00 Tk
  [Alert to Nusrat] Smart Watch is now 4200.00 Tk (your target: 5000.00)
  [HOT DEAL] Smart Watch is 22% cheaper: now 4200.00 Tk
Smart Watch: 4200.00 -> 4800.00 Tk

Watchers left: Smart Watch 2, Bluetooth Speaker 2
Price history (5 changes):
  Smart Watch: 6500.00 -> 5900.00
  Smart Watch: 5900.00 -> 5400.00
  Bluetooth Speaker: 3200.00 -> 2400.00
  Smart Watch: 5400.00 -> 4200.00
  Smart Watch: 4200.00 -> 4800.00
```

(Hints: the drop percent is `(oldPrice - product.getPrice()) / oldPrice * 100`, printed with `String.format("%.0f", dropPercent)`. A price **rise** gives a negative percent, so the lambda stays quiet.)

> **বাংলায়:** একটা ই-কমার্স সাইটে কাস্টমাররা পণ্য "watch" করতে পারে; পুরোটা নিজে বানাও। (১) `PriceListener` interface (পণ্যটা **pull**, পুরোনো দাম **push**)। (২) Subject `TrackedProduct`: `watch`, `unwatch`, getter-গুলো, আর `setPrice`, যেটা ০ বা ঋণাত্মক দামে exception ছোড়ে, দাম না বদলালে কাউকে জানায় না, আর বদলালে সবাইকে জানায়। (৩) `TargetPriceWatcher`: দাম লক্ষ্যমাত্রায় বা তার নিচে নামলে অ্যালার্ট দেয়, তারপর **নিজেকে unwatch করে** (একবারই অ্যালার্ট)। (৪) `PriceHistory`: **একটাই** object **অনেকগুলো** পণ্য দেখে আর প্রতিটি পরিবর্তন লিখে রাখে। (৫) `hotDeals` নামের একটা **lambda**: দাম **২০% বা তার বেশি** কমলে "HOT DEAL" প্রিন্ট করে। (৬) **প্রথমে `setPrice`-এ সরাসরি listener তালিকার ওপর loop লেখো** (কপি ছাড়া) আর ওপরের `main` রান করো; যে exception আসে তার প্রথম লাইন কমেন্টে লিখে রাখো, তারপর loop ঠিক করো। (ইঙ্গিত: কত শতাংশ কমেছে = `(oldPrice - product.getPrice()) / oldPrice * 100`; দাম **বাড়লে** শতাংশ ঋণাত্মক হয়, তাই lambda চুপ থাকে।)
