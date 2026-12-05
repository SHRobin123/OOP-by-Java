# 03 · Strategy: Solutions

⚠️ **Spoiler warning.** Complete solutions are below. Attempt each exercise on your own first, and open a solution only after you've tried (or when you want to compare). Struggling with a problem first is where most of the learning happens.

> **বাংলায়:** ⚠️ **সাবধান!** নিচে সম্পূর্ণ সমাধান দেওয়া আছে। প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো; চেষ্টা করার পরে (বা নিজের উত্তর মিলিয়ে দেখতে চাইলে) তবেই সমাধান দেখো। নিজে চেষ্টা করে আটকে যাওয়ার সময়ই সবচেয়ে বেশি শেখা হয়।

**About these files:** each solution is **one file** (`Exercise1.java` … `Exercise5.java`). The interfaces and helper classes are written in the same file **without** `public`, and their names don't clash with any other file in this folder, so you can run each one with `java ExerciseN.java`. Exercises 2 and 5 also use `ShoppingCart`, `DiscountStrategy`, `PercentageDiscount`, `FlatDiscount` and `EidSaleDiscount` from this folder, which Java finds automatically. In a real project, each class would go in its own file.

> **বাংলায়:** প্রতিটি সমাধান **একটি ফাইলেই** লেখা। Interface আর সহায়ক ক্লাসগুলো একই ফাইলে `public` ছাড়া লেখা, আর এদের নাম এই ফোল্ডারের অন্য কোনো ফাইলের সাথে মেলে না, তাই `java ExerciseN.java` দিয়ে সরাসরি রান করা যাবে। Exercise 2 আর 5 এই ফোল্ডারের `ShoppingCart`, `DiscountStrategy` ইত্যাদি ক্লাসও ব্যবহার করে, Java নিজেই সেগুলো খুঁজে নেয়। আসল প্রজেক্টে অবশ্য প্রতিটি ক্লাস আলাদা ফাইলে রাখা হয়।

---

## Exercise 1: Bank Transfer Fees ⭐

```java
// Exercise 1: Bank transfer fee strategies
public class Exercise1 {
    public static void main(String[] args) {
        MoneyTransfer transfer = new MoneyTransfer();

        transfer.setFeeStrategy(new FreeTransfer());
        transfer.send("Karim", 20000);

        transfer.setFeeStrategy(new FixedFee(25));
        transfer.send("Karim", 20000);

        transfer.setFeeStrategy(new PercentFee(0.5));
        transfer.send("Karim", 20000);
    }
}

// The strategy interface
interface TransferFeeStrategy {
    String name();
    double fee(double amount);
}

// Concrete strategies (the fees are made up for this exercise)
class FreeTransfer implements TransferFeeStrategy {
    public String name() { return "Same bank"; }
    public double fee(double amount) { return 0; }
}

class FixedFee implements TransferFeeStrategy {
    private double feeAmount;

    public FixedFee(double feeAmount) {
        this.feeAmount = feeAmount;
    }

    public String name() { return "Other bank"; }
    public double fee(double amount) { return feeAmount; }
}

class PercentFee implements TransferFeeStrategy {
    private double percent;

    public PercentFee(double percent) {
        this.percent = percent;
    }

    public String name() { return "Mobile wallet"; }
    public double fee(double amount) { return amount * percent / 100; }
}

// The context: uses whatever strategy it is given
class MoneyTransfer {
    private TransferFeeStrategy feeStrategy = new FreeTransfer();   // safe default

    public void setFeeStrategy(TransferFeeStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
    }

    public void send(String to, double amount) {
        double fee = feeStrategy.fee(amount);
        System.out.println("[" + feeStrategy.name() + "] " + String.format("%.2f", amount) + " Tk to " + to
                + " | fee " + String.format("%.2f", fee)
                + " | total " + String.format("%.2f", amount + fee));
    }
}
```

**Output**

```
[Same bank] 20000.00 Tk to Karim | fee 0.00 | total 20000.00
[Other bank] 20000.00 Tk to Karim | fee 25.00 | total 20025.00
[Mobile wallet] 20000.00 Tk to Karim | fee 100.00 | total 20100.00
```

**Explanation.** `TransferFeeStrategy` is the strategy interface and the three fee classes are the concrete strategies. `MoneyTransfer` is the context: its `send()` method never asks *which* fee rule it has; it just calls `feeStrategy.fee(amount)` and `feeStrategy.name()`. `FixedFee` and `PercentFee` take their numbers in the constructor, so the same class can be reused with different values (`new FixedFee(25)`, `new FixedFee(10)`).

> **বাংলায়:** `TransferFeeStrategy` হলো strategy interface, আর তিনটি ফি ক্লাস concrete strategy। `MoneyTransfer` হলো context: তার `send()` মেথড কখনো জিজ্ঞেস করে না কোন ফি নিয়ম আছে, শুধু `feeStrategy.fee(amount)` আর `feeStrategy.name()` কল করে। `FixedFee` আর `PercentFee` constructor-এ সংখ্যা নেয়, তাই একই ক্লাস আলাদা মান দিয়ে বারবার ব্যবহার করা যায় (`new FixedFee(25)`, `new FixedFee(10)`)।

---

## Exercise 2: Discounts as Lambdas ⭐

```java
// Exercise 2: Discount strategies as lambdas
// Uses ShoppingCart and DiscountStrategy from this folder.
public class Exercise2 {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Laptop bag", 2200.0);
        cart.addItem("Mouse", 850.0);
        cart.addItem("Keyboard", 2450.0);

        // Three strategies, each one line, no new classes
        DiscountStrategy blackFriday = subtotal -> subtotal * 0.30;
        DiscountStrategy spendAndSave = subtotal -> subtotal >= 5000 ? 500 : 0;
        DiscountStrategy walletCashback = subtotal -> Math.min(subtotal * 0.10, 150);

        cart.setDiscountStrategy(blackFriday);
        cart.printReceipt("Black Friday 30%");

        cart.setDiscountStrategy(spendAndSave);
        cart.printReceipt("Spend 5000, save 500");

        cart.setDiscountStrategy(walletCashback);
        cart.printReceipt("Wallet cashback (max 150)");

        // The same lambda on a smaller cart: below 5000, no discount
        ShoppingCart smallCart = new ShoppingCart();
        smallCart.addItem("Headphones", 3000.0);
        smallCart.setDiscountStrategy(spendAndSave);
        smallCart.printReceipt("Spend 5000, save 500");

        // When would I write a class instead of a lambda?
        // - when the rule needs fields/constructor parameters (like PercentageDiscount(10)),
        // - when it is long, reused in many places, or needs its own tests,
        // - when the interface has more than one abstract method (a lambda is impossible then).
    }
}
```

**Output**

```
Added Laptop bag (2200.00 Tk)
Added Mouse (850.00 Tk)
Added Keyboard (2450.00 Tk)
Black Friday 30%          | subtotal 5500.00 | discount 1650.00 | total 3850.00
Spend 5000, save 500      | subtotal 5500.00 | discount  500.00 | total 5000.00
Wallet cashback (max 150) | subtotal 5500.00 | discount  150.00 | total 5350.00
Added Headphones (3000.00 Tk)
Spend 5000, save 500      | subtotal 3000.00 | discount    0.00 | total 3000.00
```

**Explanation.** Because `DiscountStrategy` has a single abstract method, each rule fits in one line. Storing the lambdas in named variables (`blackFriday`, `spendAndSave`) makes them reusable: `spendAndSave` is used on both carts, and gives 0 on the second because 3000 is below 5000. `Math.min(subtotal * 0.10, 150)` is the "percentage with a cap" idea from `EidSaleDiscount`, in one line.

> **বাংলায়:** `DiscountStrategy`-তে একটাই abstract মেথড, তাই প্রতিটি নিয়ম এক লাইনেই লেখা গেছে। Lambda-গুলো নাম দেওয়া ভেরিয়েবলে (`blackFriday`, `spendAndSave`) রাখায় এগুলো পুনর্ব্যবহার করা যায়: `spendAndSave` দুটো কার্টেই লাগানো হয়েছে, আর দ্বিতীয় কার্টে ৩০০০ টাকা ৫০০০-এর কম বলে ছাড় এসেছে ০। `Math.min(subtotal * 0.10, 150)` হলো `EidSaleDiscount`-এর "সীমাসহ শতাংশ" ধারণাটাই, এক লাইনে।

---

## Exercise 3: Refactor the Delivery Fee Calculator ⭐⭐

```java
// Exercise 3: Refactor the delivery fee if/else chain into strategies
//
// In the OLD code, a typo such as "RAINYDAY" fell into the final else and
// returned 0: free delivery, with no error at all! The new code throws instead.
import java.util.LinkedHashMap;
import java.util.Map;

public class Exercise3 {
    public static void main(String[] args) {
        FoodOrder order = new FoodOrder(650.0, 4.0);

        // Each situation is mapped to its strategy: no if/else needed to choose
        Map<String, DeliveryFeeStrategy> strategies = new LinkedHashMap<>();
        strategies.put("REGULAR", new RegularFee());
        strategies.put("RAINY_DAY", new RainyDayFee());
        strategies.put("LATE_NIGHT", new LateNightFee());
        strategies.put("PRO_MEMBER", new ProMemberFee());
        strategies.put("EID_FREE", (orderAmount, distanceKm) -> 0);   // new rule, as a lambda

        for (String situation : strategies.keySet()) {
            order.setFeeStrategy(pick(strategies, situation));
            System.out.println(situation + " -> delivery fee " + order.getDeliveryFee() + " Tk");
        }

        try {
            order.setFeeStrategy(pick(strategies, "RAINYDAY"));   // a typo
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Looks up a strategy; an unknown name is an error, not "free delivery"
    static DeliveryFeeStrategy pick(Map<String, DeliveryFeeStrategy> strategies, String situation) {
        DeliveryFeeStrategy strategy = strategies.get(situation);
        if (strategy == null) {
            throw new IllegalArgumentException("Unknown situation: " + situation);
        }
        return strategy;
    }
}

interface DeliveryFeeStrategy {
    double fee(double orderAmount, double distanceKm);
}

class RegularFee implements DeliveryFeeStrategy {
    public double fee(double orderAmount, double distanceKm) {
        return 30 + distanceKm * 5;
    }
}

class RainyDayFee implements DeliveryFeeStrategy {
    private RegularFee regular = new RegularFee();   // reuse the regular rule

    public double fee(double orderAmount, double distanceKm) {
        return regular.fee(orderAmount, distanceKm) * 1.5;
    }
}

class LateNightFee implements DeliveryFeeStrategy {
    private RegularFee regular = new RegularFee();

    public double fee(double orderAmount, double distanceKm) {
        return regular.fee(orderAmount, distanceKm) + 20;
    }
}

class ProMemberFee implements DeliveryFeeStrategy {
    public double fee(double orderAmount, double distanceKm) {
        return orderAmount >= 500 ? 0 : 15;
    }
}

// The context
class FoodOrder {
    private double orderAmount;
    private double distanceKm;
    private DeliveryFeeStrategy feeStrategy = new RegularFee();

    public FoodOrder(double orderAmount, double distanceKm) {
        this.orderAmount = orderAmount;
        this.distanceKm = distanceKm;
    }

    public void setFeeStrategy(DeliveryFeeStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
    }

    public double getDeliveryFee() {
        return feeStrategy.fee(orderAmount, distanceKm);
    }
}
```

**Output**

```
REGULAR -> delivery fee 50.0 Tk
RAINY_DAY -> delivery fee 75.0 Tk
LATE_NIGHT -> delivery fee 70.0 Tk
PRO_MEMBER -> delivery fee 0.0 Tk
EID_FREE -> delivery fee 0.0 Tk
Error: Unknown situation: RAINYDAY
```

**Explanation.** The hidden bug in the old code: any unknown situation, including the typo `"RAINYDAY"`, reached the final `else` and returned `0`, which means **free delivery** without any error. Now each rule is its own class, `RainyDayFee` and `LateNightFee` reuse `RegularFee` instead of repeating the formula, and choosing a strategy is a `Map` lookup. The `pick()` helper turns a missing key (`null`) into a clear exception. The new `EID_FREE` rule needed only one line.

> **বাংলায়:** পুরোনো কোডের লুকানো বাগ: যেকোনো অচেনা situation, এমনকি বানান ভুল `"RAINYDAY"`-ও, শেষের `else`-এ গিয়ে `0` ফেরত দিত, অর্থাৎ কোনো error ছাড়াই **ফ্রি ডেলিভারি**! এখন প্রতিটি নিয়ম আলাদা ক্লাসে, `RainyDayFee` আর `LateNightFee` সূত্রটা আবার না লিখে `RegularFee` পুনর্ব্যবহার করে, আর strategy বাছাই হয় একটা `Map` থেকে খুঁজে। `pick()` helper না-পাওয়া key (`null`)-কে স্পষ্ট exception-এ পরিণত করে। নতুন `EID_FREE` নিয়মের জন্য লেগেছে মাত্র এক লাইন।

---

## Exercise 4: Password Policies ⭐⭐

```java
// Exercise 4: Password policy strategies for a banking app
public class Exercise4 {
    public static void main(String[] args) {
        String[] passwords = {"dhaka1", "Dhaka2026", "Dhaka@2026Bank"};
        PasswordPolicy[] policies = {new BasicPolicy(), new StrongPolicy(), new BankGradePolicy()};

        SignupForm form = new SignupForm();
        for (PasswordPolicy policy : policies) {
            form.setPolicy(policy);        // swap the rule
            form.checkAll(passwords);      // same method, different rule
        }
    }
}

interface PasswordPolicy {
    String description();
    boolean isValid(String password);
}

class BasicPolicy implements PasswordPolicy {
    public String description() {
        return "Basic: at least 6 characters";
    }

    public boolean isValid(String password) {
        return password.length() >= 6;
    }
}

class StrongPolicy implements PasswordPolicy {
    public String description() {
        return "Strong: 8+ characters, a digit and an uppercase letter";
    }

    public boolean isValid(String password) {
        return password.length() >= 8
                && password.chars().anyMatch(Character::isDigit)
                && password.chars().anyMatch(Character::isUpperCase);
    }
}

class BankGradePolicy implements PasswordPolicy {
    private static final String SPECIALS = "!@#$%^&*";

    public String description() {
        return "Bank grade: 12+ characters, digit, upper, lower and one of " + SPECIALS;
    }

    public boolean isValid(String password) {
        return password.length() >= 12
                && password.chars().anyMatch(Character::isDigit)
                && password.chars().anyMatch(Character::isUpperCase)
                && password.chars().anyMatch(Character::isLowerCase)
                && password.chars().anyMatch(c -> SPECIALS.indexOf(c) >= 0);
    }
}

// The context
class SignupForm {
    private PasswordPolicy policy = new BasicPolicy();

    public void setPolicy(PasswordPolicy policy) {
        this.policy = policy;
    }

    public void checkAll(String[] passwords) {
        System.out.println("--- " + policy.description() + " ---");
        for (String password : passwords) {
            String result = policy.isValid(password) ? "OK" : "REJECTED";
            System.out.println(String.format("%-15s-> %s", password, result));
        }
    }
}
```

**Output**

```
--- Basic: at least 6 characters ---
dhaka1         -> OK
Dhaka2026      -> OK
Dhaka@2026Bank -> OK
--- Strong: 8+ characters, a digit and an uppercase letter ---
dhaka1         -> REJECTED
Dhaka2026      -> OK
Dhaka@2026Bank -> OK
--- Bank grade: 12+ characters, digit, upper, lower and one of !@#$%^&* ---
dhaka1         -> REJECTED
Dhaka2026      -> REJECTED
Dhaka@2026Bank -> OK
```

**Explanation.** Each policy is a strategy, and `SignupForm` is the context that delegates the check. `password.chars()` gives a stream of the characters, and `anyMatch(...)` is `true` if at least one character passes the test (you saw streams in the previous topic). The `&&` chain stops at the first failed rule. `PasswordPolicy` has two abstract methods, so these strategies **can't** be lambdas: that's a good example of when classes are the right choice.

> **বাংলায়:** প্রতিটি policy একটা strategy, আর `SignupForm` হলো context যে যাচাইয়ের কাজটা policy-কে দিয়ে করায়। `password.chars()` অক্ষরগুলোর একটা stream দেয়, আর অন্তত একটা অক্ষর শর্ত পূরণ করলেই `anyMatch(...)` হয় `true` (stream তুমি আগের টপিকে দেখেছ)। `&&` চেইন প্রথম ব্যর্থ শর্তেই থেমে যায়। `PasswordPolicy`-তে দুটো abstract মেথড, তাই এই strategy-গুলো lambda **হতে পারে না**; কখন ক্লাসই সঠিক পছন্দ, এটা তার ভালো উদাহরণ।

---

## Exercise 5: Stacked Discounts and the Best Deal ⭐⭐⭐

```java
// Exercise 5: Stacked discounts and a best-deal finder
// Uses ShoppingCart, DiscountStrategy, PercentageDiscount, FlatDiscount
// and EidSaleDiscount from this folder.
import java.util.LinkedHashMap;
import java.util.Map;

public class Exercise5 {
    public static void main(String[] args) {
        // All offers the shop is running today (LinkedHashMap keeps this order)
        Map<String, DiscountStrategy> offers = new LinkedHashMap<>();
        offers.put("10% off", new PercentageDiscount(10));
        offers.put("300 Tk off", new FlatDiscount(300));
        offers.put("Eid sale", new EidSaleDiscount());
        offers.put("10% then 300 Tk", new StackedDiscount(new PercentageDiscount(10), new FlatDiscount(300)));
        offers.put("Weekend 15% (3000+)", subtotal -> subtotal >= 3000 ? subtotal * 0.15 : 0);

        ShoppingCart bigCart = new ShoppingCart();
        bigCart.addItem("Panjabi", 2500.0);
        bigCart.addItem("Attar", 800.0);
        bigCart.addItem("Sandals", 1200.0);
        applyBestOffer(bigCart, offers);

        System.out.println();

        ShoppingCart smallCart = new ShoppingCart();
        smallCart.addItem("Notebook set", 600.0);
        smallCart.addItem("Pen pack", 300.0);
        smallCart.addItem("Backpack", 900.0);
        applyBestOffer(smallCart, offers);
    }

    // Finds the best offer for this cart, sets it, and prints the receipt
    static void applyBestOffer(ShoppingCart cart, Map<String, DiscountStrategy> offers) {
        String best = BestDealFinder.findBest(cart.getSubtotal(), offers);
        cart.setDiscountStrategy(offers.get(best));
        cart.printReceipt("Best: " + best);
    }
}

// Applies two strategies one after the other:
// the second one works on what is left after the first.
class StackedDiscount implements DiscountStrategy {
    private DiscountStrategy first;
    private DiscountStrategy second;

    public StackedDiscount(DiscountStrategy first, DiscountStrategy second) {
        this.first = first;
        this.second = second;
    }

    @Override
    public double calculateDiscount(double subtotal) {
        double firstDiscount = first.calculateDiscount(subtotal);
        double secondDiscount = second.calculateDiscount(subtotal - firstDiscount);
        return firstDiscount + secondDiscount;
    }
}

class BestDealFinder {
    private BestDealFinder() {
    }

    // Prints every offer's discount and returns the name of the biggest one
    public static String findBest(double subtotal, Map<String, DiscountStrategy> offers) {
        System.out.println("Cart subtotal: " + String.format("%.2f", subtotal) + " Tk");
        String bestName = null;
        double bestDiscount = -1;

        for (Map.Entry<String, DiscountStrategy> offer : offers.entrySet()) {
            double discount = offer.getValue().calculateDiscount(subtotal);
            System.out.println(String.format("  %-20s: %7.2f Tk off", offer.getKey(), discount));
            if (discount > bestDiscount) {
                bestDiscount = discount;
                bestName = offer.getKey();
            }
        }
        return bestName;
    }
}
```

**Output**

```
Added Panjabi (2500.00 Tk)
Added Attar (800.00 Tk)
Added Sandals (1200.00 Tk)
Cart subtotal: 4500.00 Tk
  10% off             :  450.00 Tk off
  300 Tk off          :  300.00 Tk off
  Eid sale            : 1000.00 Tk off
  10% then 300 Tk     :  750.00 Tk off
  Weekend 15% (3000+) :  675.00 Tk off
Best: Eid sale            | subtotal 4500.00 | discount 1000.00 | total 3500.00

Added Notebook set (600.00 Tk)
Added Pen pack (300.00 Tk)
Added Backpack (900.00 Tk)
Cart subtotal: 1800.00 Tk
  10% off             :  180.00 Tk off
  300 Tk off          :  300.00 Tk off
  Eid sale            :  450.00 Tk off
  10% then 300 Tk     :  480.00 Tk off
  Weekend 15% (3000+) :    0.00 Tk off
Best: 10% then 300 Tk     | subtotal 1800.00 | discount  480.00 | total 1320.00
```

**Explanation.** `StackedDiscount` is a strategy **made of two other strategies**: it doesn't care whether they are classes or lambdas, only that they implement `DiscountStrategy`. (Wrapping strategies inside a strategy like this is the idea behind the *Composite* and *Decorator* patterns you'll meet later.) `BestDealFinder` treats every offer the same way through the interface, so it works with classes, stacked offers and lambdas alike. The winner changes with the cart: for 4500 Tk the capped Eid sale is best, but for 1800 Tk "10% then 300 Tk" wins, and the weekend offer gives nothing because the subtotal is under 3000.

> **বাংলায়:** `StackedDiscount` এমন একটা strategy যা **আরও দুটো strategy দিয়ে তৈরি**: সেগুলো ক্লাস নাকি lambda তাতে তার কিছু যায় আসে না, শুধু `DiscountStrategy` implement করলেই হলো। (এভাবে একটা strategy-র ভেতরে অন্য strategy মুড়ে রাখা হলো *Composite* আর *Decorator* pattern-এর মূল ধারণা, পরে দেখবে।) `BestDealFinder` interface-এর মাধ্যমে সব অফারকে একইভাবে দেখে, তাই ক্লাস, stacked অফার আর lambda সবকিছুর সাথেই কাজ করে। কার্ট বদলালে বিজয়ীও বদলায়: ৪৫০০ টাকায় সীমাসহ ঈদ সেল সেরা, কিন্তু ১৮০০ টাকায় "10% then 300 Tk" জেতে, আর subtotal ৩০০০-এর কম বলে উইকেন্ড অফারে ছাড় শূন্য।
