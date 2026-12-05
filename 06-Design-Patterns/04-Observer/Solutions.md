# 04 · Observer: Solutions

⚠️ **Spoiler warning.** Complete solutions are below. Attempt each exercise on your own first, and open a solution only after you've tried (or when you want to compare). Struggling with a problem first is where most of the learning happens.

> **বাংলায়:** ⚠️ **সাবধান!** নিচে সম্পূর্ণ সমাধান দেওয়া আছে। প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো; চেষ্টা করার পরে (বা নিজের উত্তর মিলিয়ে দেখতে চাইলে) তবেই সমাধান দেখো। নিজে চেষ্টা করে আটকে যাওয়ার সময়ই সবচেয়ে বেশি শেখা হয়।

**About these files:** each solution is **one file** (`Exercise1.java` … `Exercise5.java`). The interfaces and helper classes are written in the same file **without** `public`, and their names don't clash with any other file in this folder (or with each other), so you can run each one with `java ExerciseN.java`. Exercises 1, 2 and 4 also use `ContentCreator`, `Observer`, `Follower`, `NoticeBoard`, `NoticeListener`, `MonitoredAccount` and `BalanceListener` from this folder, which Java finds automatically. In a real project, each class would go in its own file.

> **বাংলায়:** প্রতিটি সমাধান **একটি ফাইলেই** লেখা। Interface আর সহায়ক ক্লাসগুলো একই ফাইলে `public` ছাড়া লেখা, আর এদের নাম এই ফোল্ডারের অন্য কোনো ফাইলের সাথে (বা একে অপরের সাথে) মেলে না, তাই `java ExerciseN.java` দিয়ে সরাসরি রান করা যাবে। Exercise 1, 2 আর 4 এই ফোল্ডারের `ContentCreator`, `Observer`, `NoticeBoard`, `MonitoredAccount` ইত্যাদি ক্লাসও ব্যবহার করে, Java নিজেই সেগুলো খুঁজে নেয়। আসল প্রজেক্টে অবশ্য প্রতিটি ক্লাস আলাদা ফাইলে রাখা হয়।

---

## Exercise 1: Two New Kinds of Follower ⭐

```java
// Exercise 1: Two new kinds of observer for a content creator
// Uses Observer, ContentCreator and Follower from this folder.
public class Exercise1 {
    public static void main(String[] args) {
        ContentCreator tania = new ContentCreator("Tech With Tania");

        SuperFan mitu = new SuperFan("Mitu");
        tania.subscribe(new Follower("Sabbir"));
        tania.subscribe(mitu);
        tania.subscribe(new KeywordWatcher("Nusrat", "java"));
        System.out.println("Subscribers: " + tania.getSubscriberCount());
        System.out.println();

        tania.publishPost("Java records in 10 minutes");
        tania.publishPost("My desk setup tour");
        System.out.println();

        tania.unsubscribe(mitu);
        System.out.println("Mitu unsubscribed. Subscribers: " + tania.getSubscriberCount());
        tania.publishPost("Top 5 Java interview questions");

        // Why didn't ContentCreator need any change?
        // Its list holds the Observer INTERFACE and it only ever calls update().
        // SuperFan and KeywordWatcher implement Observer, so the creator
        // treats them exactly like a Follower, without knowing what they are.
    }
}

// An observer that reacts to EVERY post
class SuperFan implements Observer {
    private String name;

    public SuperFan(String name) {
        this.name = name;
    }

    @Override
    public void update(String creatorName, String postTitle) {
        System.out.println("  [SuperFan " + name + "] Liked and shared \"" + postTitle + "\" within seconds!");
    }
}

// An observer that decides for itself which posts are interesting
class KeywordWatcher implements Observer {
    private String name;
    private String keyword;

    public KeywordWatcher(String name, String keyword) {
        this.name = name;
        this.keyword = keyword.toLowerCase();
    }

    @Override
    public void update(String creatorName, String postTitle) {
        if (postTitle.toLowerCase().contains(keyword)) {
            System.out.println("  [" + name + "'s " + keyword + " alert] " + creatorName + ": " + postTitle);
        }
    }
}
```

**Output**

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

**Explanation.** `SuperFan` and `KeywordWatcher` are two new **concrete observers**. `ContentCreator` keeps a `List<Observer>` and only ever calls `update(...)`, so it accepts any class that implements `Observer`, including classes written long after it. Each observer decides for itself what to do: `SuperFan` reacts to everything, while `KeywordWatcher` **filters** and stays silent for "My desk setup tour". The keyword is lowercased once in the constructor, and the title is lowercased in `update`, so "Java" and "java" both match. After `unsubscribe(mitu)`, the third post reaches only Sabbir and Nusrat. We kept the `SuperFan` in a variable (`mitu`) precisely so we could unsubscribe it later.

> **বাংলায়:** `SuperFan` আর `KeywordWatcher` দুটো নতুন **concrete observer**। `ContentCreator` একটা `List<Observer>` রাখে আর শুধু `update(...)` কল করে, তাই `Observer` implement করা যেকোনো ক্লাসই সে মেনে নেয়, এমনকি তার অনেক পরে লেখা ক্লাসও। প্রত্যেক observer নিজেই ঠিক করে কী করবে: `SuperFan` সব পোস্টে সাড়া দেয়, আর `KeywordWatcher` **বেছে নেয়**, তাই "My desk setup tour"-এ চুপ থাকে। Keyword-টা constructor-এ একবারই ছোট হাতের করা হয়েছে, আর `update`-এ শিরোনামও ছোট হাতের করা হয়, তাই "Java" আর "java" দুটোই মেলে। `unsubscribe(mitu)`-এর পর তৃতীয় পোস্ট পৌঁছায় শুধু সাব্বির আর নুসরাতের কাছে। পরে unsubscribe করার জন্যই `SuperFan`-কে একটা ভেরিয়েবলে (`mitu`) রাখা হয়েছিল।

---

## Exercise 2: Lambda Observers on the Notice Board ⭐

```java
// Exercise 2: Lambda observers on the university notice board
// Uses NoticeBoard and NoticeListener from this folder.
import java.util.ArrayList;
import java.util.List;

public class Exercise2 {
    public static void main(String[] args) {
        NoticeBoard board = new NoticeBoard();
        List<String> archive = new ArrayList<>();

        // 1. Every notice goes to the hall's screen
        board.subscribe(notice -> System.out.println("  [Hall screen] " + notice));

        // 2. The library only cares about library notices (kept in a variable so we can remove it)
        NoticeListener libraryDesk = notice -> {
            if (notice.toLowerCase().contains("library")) {
                System.out.println("  [Library desk] " + notice);
            }
        };
        board.subscribe(libraryDesk);

        // 3. The office archives every notice. Calling archive.add() is fine:
        //    the variable 'archive' itself is never reassigned (effectively final).
        board.subscribe(notice -> archive.add(notice));

        board.publish("Library will open at 8 AM during exams");
        board.publish("Sports week starts on Sunday");

        board.unsubscribe(libraryDesk);
        System.out.println("(library desk unsubscribed)");
        board.publish("New library books for CSE students");

        // 4. Try to remove the hall screen with a NEW lambda that looks the same
        board.unsubscribe(notice -> System.out.println("  [Hall screen] " + notice));
        System.out.println("(tried to unsubscribe the hall screen)");
        board.publish("Convocation registration is open");

        System.out.println("Archive (" + archive.size() + " notices):");
        for (int i = 0; i < archive.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + archive.get(i));
        }

        // Why is the hall screen still subscribed?
        // Every lambda expression creates a NEW object. The lambda passed to
        // unsubscribe() looks identical, but it is a different object from the
        // one in the list, so remove() finds nothing to remove (no error either).
        // To unsubscribe a lambda later, store it in a variable (like libraryDesk)
        // and pass that same variable to unsubscribe().
    }
}
```

**Output**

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

**Explanation.** `NoticeListener` has one abstract method, so each observer is a lambda and no new class is needed. `libraryDesk` is stored in a variable, so `board.unsubscribe(libraryDesk)` passes the **same object** that is in the list and removes it. The attempt in step 4 fails silently: the lambda written inside `unsubscribe(...)` is a **brand-new object** that merely looks the same, so `List.remove` doesn't find it and the hall screen keeps receiving notices. The archive lambda captures `archive`; changing the list's **contents** is allowed, because the variable itself is never reassigned (it is "effectively final").

> **বাংলায়:** `NoticeListener`-এ একটাই abstract মেথড, তাই প্রতিটি observer একটা lambda, নতুন কোনো ক্লাস লাগেনি। `libraryDesk` একটা ভেরিয়েবলে রাখা, তাই `board.unsubscribe(libraryDesk)` তালিকায় থাকা **সেই একই object** পাঠায় আর সেটা বাদ যায়। ধাপ ৪-এর চেষ্টাটা কোনো error ছাড়াই ব্যর্থ হয়: `unsubscribe(...)`-এর ভেতরে লেখা lambda একটা **একদম নতুন object**, শুধু দেখতে একই রকম, তাই `List.remove` তাকে খুঁজে পায় না আর হলের স্ক্রিন নোটিশ পেতেই থাকে। আর্কাইভের lambda `archive` ব্যবহার করে; তালিকার **ভেতরের জিনিস** বদলানো চলে, কারণ ভেরিয়েবলটা নিজে কখনো নতুন করে assign হয় না ("effectively final")।

---

## Exercise 3: Refactor the Hard-Coded Order Notifications ⭐⭐

```java
// Exercise 3: Refactor hard-coded order notifications into Observer
import java.util.ArrayList;
import java.util.List;

public class Exercise3 {
    public static void main(String[] args) {
        Checkout checkout = new Checkout();
        LoyaltyProgram loyalty = new LoyaltyProgram();

        // Wiring happens HERE, in the client, not inside Checkout
        checkout.addListener(new EmailSender());
        checkout.addListener(new Inventory());
        checkout.addListener(new InvoicePrinter());
        checkout.addListener(loyalty);

        // A brand-new feature, added without touching Checkout: a lambda
        checkout.addListener((orderId, customer, amount) -> {
            if (amount >= 2000) {
                System.out.println("  [Rider SMS] Big order " + orderId + ": bring a second bag");
            }
        });

        checkout.placeOrder("ORD-101", "Nusrat", 2450.0);

        checkout.removeListener(loyalty);
        System.out.println("(loyalty program ended)");
        checkout.placeOrder("ORD-102", "Rafi", 780.0);

        // What did adding an SMS cost BEFORE the refactor?
        // Add a new field to Checkout, create the SMS object there, and add a
        // new line inside placeOrder(): editing working, tested code every time.
        // After the refactor, Checkout knows only the OrderListener interface,
        // so a new feature is just one more addListener(...) call in main.
    }
}

// The observer interface
interface OrderListener {
    void orderPlaced(String orderId, String customer, double amount);
}

// The subject: it no longer knows any of the classes below
class Checkout {
    private List<OrderListener> listeners = new ArrayList<>();

    public void addListener(OrderListener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(OrderListener listener) {
        listeners.remove(listener);
    }

    public void placeOrder(String orderId, String customer, double amount) {
        System.out.println("Order " + orderId + " placed by " + customer
                + " (" + String.format("%.2f", amount) + " Tk)");
        for (OrderListener listener : listeners) {
            listener.orderPlaced(orderId, customer, amount);
        }
    }
}

// The four old helper classes, now observers
class EmailSender implements OrderListener {
    @Override
    public void orderPlaced(String orderId, String customer, double amount) {
        System.out.println("  [Email] Order " + orderId + " confirmed. Thank you, " + customer + "!");
    }
}

class Inventory implements OrderListener {
    @Override
    public void orderPlaced(String orderId, String customer, double amount) {
        System.out.println("  [Inventory] Items for " + orderId + " reserved");
    }
}

class InvoicePrinter implements OrderListener {
    @Override
    public void orderPlaced(String orderId, String customer, double amount) {
        System.out.println("  [Invoice] " + orderId + " | " + String.format("%.2f", amount) + " Tk");
    }
}

class LoyaltyProgram implements OrderListener {
    @Override
    public void orderPlaced(String orderId, String customer, double amount) {
        int points = (int) (amount / 100);   // 1 point per 100 Tk
        System.out.println("  [Loyalty] " + customer + " earned " + points + " points");
    }
}
```

**Output**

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

**Explanation.** Before the refactor, `Checkout` created four helper objects and called four differently named methods, so every new feature meant editing `Checkout` itself. Now `Checkout` is a **subject** that knows only the `OrderListener` interface: its `placeOrder` loops over the list and calls `orderPlaced(...)`. The four helpers became **observers** by implementing that one method. The "wiring" (who listens) moved to `main`, the client. The rider SMS is a brand-new feature added as a lambda **without touching `Checkout`**, and it filters for itself (`amount >= 2000`), so it stays silent for the 780 Tk order. Removing `loyalty` before the second order shows that listeners can come and go while the program runs. We kept `loyalty` in a variable for exactly that reason.

> **বাংলায়:** রিফ্যাক্টরের আগে `Checkout` নিজেই চারটি helper object বানাত আর চারটি আলাদা নামের মেথড কল করত, তাই প্রতিটি নতুন ফিচারের জন্য `Checkout`-ই এডিট করতে হতো। এখন `Checkout` একটা **subject**, যে শুধু `OrderListener` interface চেনে: তার `placeOrder` তালিকার ওপর loop চালিয়ে `orderPlaced(...)` কল করে। চারটি helper ওই একটা মেথড implement করে **observer** হয়ে গেছে। কে কার কথা শুনবে, সেই "সংযোগ" চলে গেছে `main`-এ, অর্থাৎ client-এ। রাইডারের SMS একটা নতুন ফিচার, যেটা **`Checkout`-এ হাত না দিয়েই** lambda হিসেবে যোগ হয়েছে, আর সে নিজেই বেছে নেয় (`amount >= 2000`), তাই ৭৮০ টাকার অর্ডারে চুপ থাকে। দ্বিতীয় অর্ডারের আগে `loyalty` বাদ দেওয়া দেখায় যে প্রোগ্রাম চলার মাঝেই listener যোগ-বিয়োগ করা যায়; এজন্যই `loyalty`-কে একটা ভেরিয়েবলে রাখা হয়েছিল।

---

## Exercise 4: Smarter Bank Alerts ⭐⭐

```java
// Exercise 4: Three new listeners for a bank account
// Uses MonitoredAccount and BalanceListener from this folder.
import java.util.ArrayList;
import java.util.List;

public class Exercise4 {
    public static void main(String[] args) {
        MonitoredAccount account = new MonitoredAccount("2002-7788", 15000);

        MiniStatement statement = new MiniStatement();
        LowBalanceAlert lowBalance = new LowBalanceAlert(2000);
        SpendingBudget budget = new SpendingBudget(10000);

        account.addListener(statement);
        account.addListener(lowBalance);
        account.addListener(budget);

        account.withdraw(4000);
        account.withdraw(5500);
        account.deposit(1000);
        account.withdraw(3000);    // total spent 12500: over the budget
        account.withdraw(2000);    // balance 1500: below the limit

        try {
            account.withdraw(5000);
        } catch (IllegalArgumentException e) {
            System.out.println("Failed: " + e.getMessage());
        }

        account.removeListener(lowBalance);
        System.out.println("(low-balance alert turned off)");
        account.withdraw(500);

        System.out.println();
        statement.print();

        // Why did nobody hear about the failed withdrawal?
        // withdraw() throws the exception BEFORE it changes the balance and
        // BEFORE it calls notifyListeners(). Observers only hear about changes
        // that really happened.
    }
}

// Keeps only the last 3 transactions
class MiniStatement implements BalanceListener {
    private List<String> lines = new ArrayList<>();

    @Override
    public void onTransaction(String accountNo, String type, double amount, double newBalance) {
        lines.add(String.format("%-8s %9.2f  balance %9.2f", type, amount, newBalance));
        if (lines.size() > 3) {
            lines.remove(0);   // drop the oldest
        }
    }

    public void print() {
        System.out.println("Mini statement (last " + lines.size() + "):");
        for (String line : lines) {
            System.out.println("  " + line);
        }
    }
}

// Warns when the balance drops below a limit
class LowBalanceAlert implements BalanceListener {
    private double limit;

    public LowBalanceAlert(double limit) {
        this.limit = limit;
    }

    @Override
    public void onTransaction(String accountNo, String type, double amount, double newBalance) {
        if (newBalance < limit) {
            System.out.println("  [Low balance] A/C " + accountNo + " has only "
                    + String.format("%.2f", newBalance) + " Tk left");
        }
    }
}

// Adds up withdrawals and warns ONCE when they go over the budget
class SpendingBudget implements BalanceListener {
    private double budget;
    private double spent;
    private boolean warned;

    public SpendingBudget(double budget) {
        this.budget = budget;
    }

    @Override
    public void onTransaction(String accountNo, String type, double amount, double newBalance) {
        if (!type.equals("WITHDRAW")) {
            return;   // deposits are not spending
        }
        spent += amount;
        if (spent > budget && !warned) {
            System.out.println("  [Budget] You have spent " + String.format("%.2f", spent)
                    + " Tk, over your " + String.format("%.2f", budget) + " Tk budget");
            warned = true;
        }
    }
}
```

**Output**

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

**Explanation.** All three classes implement the folder's `BalanceListener`, so `MonitoredAccount` notifies them without any change. Each one keeps its **own state**: `MiniStatement` a list capped at 3 lines (`remove(0)` drops the oldest), `SpendingBudget` a running total plus a `warned` flag so the warning appears only once, and `LowBalanceAlert` just its limit. `SpendingBudget` ignores deposits by returning early. The budget warning fires on the third withdrawal (4000 + 5500 + 3000 = 12500 > 10000), and the low-balance warning when the balance drops to 1500. The failed 5000 Tk withdrawal reaches nobody, because `withdraw` throws **before** it changes the balance and before `notifyListeners` runs. After `removeListener(lowBalance)`, the balance falls to 1000 Tk with no warning.

> **বাংলায়:** তিনটি ক্লাসই ফোল্ডারের `BalanceListener` implement করে, তাই `MonitoredAccount` কোনো পরিবর্তন ছাড়াই এদের জানায়। প্রত্যেকে **নিজের তথ্য** রাখে: `MiniStatement` সর্বোচ্চ ৩ লাইনের একটা তালিকা (`remove(0)` সবচেয়ে পুরোনোটা বাদ দেয়), `SpendingBudget` মোট খরচ আর একটা `warned` flag (যাতে সতর্কবার্তা একবারই আসে), আর `LowBalanceAlert` শুধু তার সীমা। `SpendingBudget` আগেভাগে `return` করে জমা উপেক্ষা করে। বাজেটের সতর্কবার্তা আসে তৃতীয় উত্তোলনে (৪০০০ + ৫৫০০ + ৩০০০ = ১২৫০০ > ১০০০০), আর ব্যালান্স ১৫০০-তে নামলে আসে low-balance সতর্কবার্তা। ব্যর্থ ৫০০০ টাকার উত্তোলনের খবর কেউ পায় না, কারণ `withdraw` ব্যালান্স বদলানো আর `notifyListeners` চালানোর **আগেই** exception ছোড়ে। `removeListener(lowBalance)`-এর পর ব্যালান্স ১০০০ টাকায় নামলেও কোনো সতর্কবার্তা আসে না।

---

## Exercise 5: Price-Drop Alerts ⭐⭐⭐

```java
// Exercise 5: Price-drop alerts: one-time watchers, one observer on many
// subjects, and a lambda that only reacts to big drops
import java.util.ArrayList;
import java.util.List;

public class Exercise5 {
    public static void main(String[] args) {
        TrackedProduct watch = new TrackedProduct("Smart Watch", 6500);
        TrackedProduct speaker = new TrackedProduct("Bluetooth Speaker", 3200);

        PriceHistory history = new PriceHistory();
        PriceListener hotDeals = (product, oldPrice) -> {
            double dropPercent = (oldPrice - product.getPrice()) / oldPrice * 100;
            if (dropPercent >= 20) {
                System.out.println("  [HOT DEAL] " + product.getName() + " is "
                        + String.format("%.0f", dropPercent) + "% cheaper: now "
                        + String.format("%.2f", product.getPrice()) + " Tk");
            }
        };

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

        // Step 1 (looping over 'listeners' directly) crashed with:
        // Exception in thread "main" java.util.ConcurrentModificationException
        // Tanvir's watcher called unwatch(this) WHILE setPrice() was still
        // looping over the same list. Looping over a copy
        // (new ArrayList<>(listeners)) fixes it: removing from the real list
        // doesn't disturb the copy we are walking through.
    }
}

// The observer interface: PULL (the product itself) plus PUSH (the old price)
interface PriceListener {
    void priceChanged(TrackedProduct product, double oldPrice);
}

// The subject
class TrackedProduct {
    private String name;
    private double price;
    private List<PriceListener> listeners = new ArrayList<>();

    public TrackedProduct(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void watch(PriceListener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void unwatch(PriceListener listener) {
        listeners.remove(listener);
    }

    public void setPrice(double newPrice) {
        if (newPrice <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        if (newPrice == price) {
            System.out.println(name + ": price unchanged (" + String.format("%.2f", price) + " Tk)");
            return;   // nothing changed, so nobody is notified
        }
        double oldPrice = price;
        price = newPrice;
        System.out.println(name + ": " + String.format("%.2f", oldPrice) + " -> "
                + String.format("%.2f", newPrice) + " Tk");

        // Loop over a COPY: a watcher may unwatch itself during the loop
        for (PriceListener listener : new ArrayList<>(listeners)) {
            listener.priceChanged(this, oldPrice);
        }
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getWatcherCount() {
        return listeners.size();
    }
}

// A one-time alert: fires when the price reaches the target, then stops watching
class TargetPriceWatcher implements PriceListener {
    private String customer;
    private double targetPrice;

    public TargetPriceWatcher(String customer, double targetPrice) {
        this.customer = customer;
        this.targetPrice = targetPrice;
    }

    @Override
    public void priceChanged(TrackedProduct product, double oldPrice) {
        if (product.getPrice() <= targetPrice) {
            System.out.println("  [Alert to " + customer + "] " + product.getName() + " is now "
                    + String.format("%.2f", product.getPrice()) + " Tk (your target: "
                    + String.format("%.2f", targetPrice) + ")");
            product.unwatch(this);
        }
    }
}

// One observer, many subjects: it knows which product changed because
// the product is passed in
class PriceHistory implements PriceListener {
    private List<String> log = new ArrayList<>();

    @Override
    public void priceChanged(TrackedProduct product, double oldPrice) {
        log.add(product.getName() + ": " + String.format("%.2f", oldPrice) + " -> "
                + String.format("%.2f", product.getPrice()));
    }

    public void printReport() {
        System.out.println("Price history (" + log.size() + " changes):");
        for (String entry : log) {
            System.out.println("  " + entry);
        }
    }
}
```

**Output**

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

**What step 6 looked like** (the loop written as `for (PriceListener listener : listeners)`, without the copy):

```
Smart Watch: 6500.00 -> 5900.00 Tk
Smart Watch: 5900.00 -> 5400.00 Tk
  [Alert to Tanvir] Smart Watch is now 5400.00 Tk (your target: 5500.00)
Exception in thread "main" java.util.ConcurrentModificationException
	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
	at TrackedProduct.setPrice(Exercise5.java:91)
	at Exercise5.main(Exercise5.java:31)
```

**Explanation.**

- **The crash.** Tanvir's `TargetPriceWatcher` called `product.unwatch(this)` while `setPrice` was still looping over the same `ArrayList`, so the loop's hidden iterator noticed the change and threw `ConcurrentModificationException`. Looping over `new ArrayList<>(listeners)` fixes it: the real list can change while we walk through the copy. (Order matters here. If the self-removing watcher happens to be second-to-last in the list, Java throws nothing and the next listener is just **skipped**. That's why you should always use the copy, even when your test run doesn't crash.)
- **Pull plus push.** `priceChanged(product, oldPrice)` hands over the subject itself (pull) and the old price (push). The product reference is what lets `PriceHistory` watch **two** products with one object (it reads `product.getName()` to know which one changed), and what lets `TargetPriceWatcher` call `product.unwatch(this)`.
- **Only real changes notify.** `setPrice(5400)` a second time returns early, so nobody hears about it. A price **rise** still notifies, so `PriceHistory` records it, but the watchers and `hotDeals` decide for themselves that it doesn't interest them (the drop percent is negative).
- **Counting watchers.** At the end, both products have 2 watchers left (`history` and `hotDeals`), because every `TargetPriceWatcher` removed itself after its one alert.

> **বাংলায়:**
> - **ক্র্যাশ।** `setPrice` যখন একই `ArrayList`-এর ওপর loop চালাচ্ছিল, তখনই তানভীরের `TargetPriceWatcher` `product.unwatch(this)` কল করে; loop-এর গোপন iterator পরিবর্তনটা ধরে ফেলে `ConcurrentModificationException` ছোড়ে। `new ArrayList<>(listeners)`-এর ওপর loop চালালে সমস্যা মেটে: আমরা কপির ওপর হাঁটছি, আসল তালিকা বদলালেও অসুবিধা নেই। (ক্রম এখানে গুরুত্বপূর্ণ: নিজেকে বাদ দেওয়া watcher যদি তালিকার শেষের আগেরটা হয়, Java কোনো error দেয় না, শুধু পরের listener চুপচাপ **বাদ পড়ে যায়**। তাই টেস্টে ক্র্যাশ না হলেও সবসময় কপি ব্যবহার করো।)
> - **Pull আর push একসাথে।** `priceChanged(product, oldPrice)` subject-কেই পাঠায় (pull) আর পুরোনো দামটাও পাঠায় (push)। পণ্যের রেফারেন্স থাকার কারণেই একটা `PriceHistory` object **দুটো** পণ্য দেখতে পারে (`product.getName()` পড়ে বোঝে কোনটা বদলেছে), আর `TargetPriceWatcher` `product.unwatch(this)` কল করতে পারে।
> - **শুধু আসল পরিবর্তনেই খবর।** দ্বিতীয়বার `setPrice(5400)` আগেভাগেই `return` করে, তাই কেউ খবর পায় না। দাম **বাড়লেও** খবর যায়, তাই `PriceHistory` সেটা লিখে রাখে; কিন্তু watcher-রা আর `hotDeals` নিজেরাই ঠিক করে যে এতে তাদের আগ্রহ নেই (কমার শতাংশ ঋণাত্মক)।
> - **Watcher গোনা।** শেষে দুটো পণ্যেরই ২ জন করে watcher বাকি (`history` আর `hotDeals`), কারণ প্রত্যেক `TargetPriceWatcher` একবার অ্যালার্ট দেওয়ার পর নিজেকে বাদ দিয়েছে।
