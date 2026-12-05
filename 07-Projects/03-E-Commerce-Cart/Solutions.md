# 03 · E-Commerce Cart: Solutions

⚠️ **Spoiler warning:** these are complete, working solutions for all five exercises. Try every exercise yourself first, even if your version is messy or only half works. Struggling with a problem is where most of the learning happens; reading a finished answer too early teaches much less. Use this file to **check** your work or to get unstuck on one small step.

> **বাংলায়:** ⚠️ এখানে পাঁচটি অনুশীলনীরই সম্পূর্ণ, চালু সমাধান আছে। প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো, তোমার কোড অগোছালো হোক বা অর্ধেক কাজ করুক, তাতে সমস্যা নেই। নিজে সমস্যার সাথে লড়াই করার সময়ই সবচেয়ে বেশি শেখা হয়; খুব তাড়াতাড়ি তৈরি উত্তর পড়ে ফেললে অনেক কম শেখা হয়। এই ফাইলটা ব্যবহার করো নিজের কাজ **মিলিয়ে দেখতে**, অথবা ছোট কোনো ধাপে আটকে গেলে।

**How these solutions are organised**

- Every solution uses **Option B**: new classes with new names, plus a runner `ExerciseN.java`, all in the project folder. The original classes are **not changed**.
- Each solution is **independent**: you can do them in any order.
- All new class names are unique (`CategoryDiscount`, `NagadPayment`, `InvalidCouponException`, `CouponBook`, `SalesReport`, `StockListener`, `CustomerAlert`, `StockAlertService`), so all of them can live in the folder together.
- Each output below is the exact output of `java ExerciseN.java`, run from the project folder.

> **বাংলায়:** প্রতিটি সমাধানে **Option B** ব্যবহার করা হয়েছে: নতুন নামে নতুন ক্লাস, সাথে একটি runner `ExerciseN.java`, সব প্রজেক্ট ফোল্ডারেই। মূল ক্লাসগুলো **একটুও বদলানো হয়নি**। প্রতিটি সমাধান স্বাধীন, তাই যেকোনো ক্রমে করতে পারো। সব নতুন ক্লাসের নাম আলাদা, তাই সবগুলো একসাথে একই ফোল্ডারে রাখা যায়। নিচের প্রতিটি আউটপুট প্রজেক্ট ফোল্ডার থেকে `java ExerciseN.java` চালানোর হুবহু ফল।

---

## Exercise 1: Boi Mela Offer, a Category Discount

### New classes

**`CategoryDiscount.java`**

```java
// =============================================================
// Project 03 · E-Commerce Cart (Exercise 1 solution)
// CategoryDiscount.java: "X% off every product of ONE category"
// (e.g. the Ekushey Boi Mela offer: 15% off all books)
// =============================================================

public class CategoryDiscount implements DiscountStrategy {

    private final Category category;   // which category gets the discount
    private final double percent;      // e.g. 15 means 15%

    public CategoryDiscount(Category category, double percent) {
        if (category == null) {
            throw new IllegalArgumentException("Category is required.");
        }
        if (percent <= 0 || percent > 90) {
            throw new IllegalArgumentException("Percent must be between 0 and 90.");
        }
        this.category = category;
        this.percent = percent;
    }

    // Only the lines of the chosen category count.
    // Stream: keep matching lines -> take each line's subtotal -> add them up.
    @Override
    public double calculateDiscount(Cart cart) {
        double categoryTotal = cart.getItems().stream()
                .filter(item -> item.getProduct().getCategory() == category)
                .mapToDouble(CartItem::getSubtotal)
                .sum();
        return categoryTotal * percent / 100;
    }

    @Override
    public String getDescription() {
        return String.format("%.0f%% off %s", percent, category.getDisplayName());
    }
}
```

**`Exercise1.java`**

```java
// =============================================================
// Project 03 · E-Commerce Cart (Exercise 1 solution)
// Exercise1.java: tests the Boi Mela offer (CategoryDiscount)
//
// How to run (from the project folder):
//   java Exercise1.java
// =============================================================

public class Exercise1 {

    public static void main(String[] args) {
        Shop shop = new Shop("Java Bazaar");
        shop.addProduct(new Product("P101", "Wireless Earbuds", Category.ELECTRONICS, 2500, 10));
        shop.addProduct(new Product("P401", "Java OOP Made Easy", Category.BOOKS, 750, 6));
        shop.addProduct(new Product("P402", "Data Structures Guide", Category.BOOKS, 550, 4));

        DiscountStrategy boiMela = new CategoryDiscount(Category.BOOKS, 15);
        PaymentMethod card = new CardPayment("Sabbir Hossain Robin", "4111 1111 1111 1111");

        try {
            // Cart 1: two books + earbuds. Only the books get 15% off.
            Cart cart = new Cart("Sabbir Hossain Robin");
            cart.addItem(shop.findProduct("P401"), 2);   // 1,500
            cart.addItem(shop.findProduct("P402"), 1);   //   550
            cart.addItem(shop.findProduct("P101"), 1);   // 2,500 (not a book)
            cart.printCart();
            System.out.printf("%s -> discount Tk %,.2f%n",
                    boiMela.getDescription(), boiMela.calculateDiscount(cart));
            Order order = shop.checkout(cart, boiMela, card);   // Shop did not change at all
            order.printReceipt();

            // Cart 2: no books, so the same offer gives nothing
            Cart cart2 = new Cart("Karim Traders");
            cart2.addItem(shop.findProduct("P101"), 1);
            System.out.printf("Cart without books -> discount Tk %,.2f%n", boiMela.calculateDiscount(cart2));
        } catch (OutOfStockException | PaymentFailedException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // Validation still works
        try {
            new CategoryDiscount(Category.FASHION, 120);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
}
```

### Output

```
Cart of Sabbir Hossain Robin:
  P401  Java OOP Made Easy          2 x Tk    750.00 = Tk   1,500.00
  P402  Data Structures Guide       1 x Tk    550.00 = Tk     550.00
  P101  Wireless Earbuds            1 x Tk  2,500.00 = Tk   2,500.00
  Items: 4   Subtotal: Tk 4,550.00
15% off Books -> discount Tk 307.50
------------------------------------------------------------------
Order ORD-1001   Customer: Sabbir Hossain Robin
  P401  Java OOP Made Easy          2 x Tk    750.00 = Tk   1,500.00
  P402  Data Structures Guide       1 x Tk    550.00 = Tk     550.00
  P101  Wireless Earbuds            1 x Tk  2,500.00 = Tk   2,500.00
  Subtotal :  Tk   4,550.00
  Discount : -Tk     307.50  (15% off Books)
  Delivery :  Tk      60.00
  TOTAL    :  Tk   4,302.50
  Payment  :  Card **** **** **** 1111  [PAID]
  Note     :  Tk 4,302.50 charged to Sabbir Hossain Robin's card **** **** **** 1111.
------------------------------------------------------------------
Cart without books -> discount Tk 0.00
[ERROR] Percent must be between 0 and 90.
```

### Explanation

`CategoryDiscount` is just one more class that implements `DiscountStrategy`. The interesting part is `calculateDiscount()`: instead of using the whole subtotal, it streams over `cart.getItems()`, keeps only the lines of the chosen category, and adds up their subtotals. The two books cost 1,500 + 550 = 2,050, and 15% of 2,050 is **307.50**; the earbuds are ignored. Comparing enums with `==` is safe, because each enum constant exists exactly once.

The most important result is what you did **not** do: `Shop.checkout()` and `Order` were not touched, yet the receipt shows the new offer's description and amount. The checkout code only depends on the `DiscountStrategy` interface, so a new rule plugs straight in. That is the whole point of the Strategy pattern.

> **বাংলায়:** `CategoryDiscount` হলো `DiscountStrategy` implement করা আরও একটি ক্লাস মাত্র। আসল কাজটা `calculateDiscount()`-এ: পুরো subtotal না নিয়ে এটা `cart.getItems()`-এর ওপর stream চালায়, শুধু নির্দিষ্ট category-র লাইনগুলো রাখে, তারপর সেগুলোর subtotal যোগ করে। দুটি বইয়ের দাম 1,500 + 550 = 2,050, আর তার 15% হলো **307.50**; earbuds হিসাবেই আসেনি। Enum-এর প্রতিটি constant একবারই থাকে, তাই `==` দিয়ে তুলনা নিরাপদ।
>
> সবচেয়ে গুরুত্বপূর্ণ ব্যাপার হলো তুমি যা **করোনি**: `Shop.checkout()` আর `Order`-এ হাত দেওয়া হয়নি, তবুও রসিদে নতুন অফারের বর্ণনা আর ছাড়ের অঙ্ক দেখা যাচ্ছে। চেকআউটের কোড শুধু `DiscountStrategy` interface-এর ওপর নির্ভর করে, তাই নতুন নিয়ম সরাসরি বসে যায়। Strategy pattern-এর মূল কথা এটাই।

---

## Exercise 2: Pay with Nagad

### New classes

**`NagadPayment.java`**

```java
// =============================================================
// Project 03 · E-Commerce Cart (Exercise 2 solution)
// NagadPayment.java: pay from a Nagad mobile wallet
// =============================================================

public class NagadPayment extends PaymentMethod {

    // The most Nagad allows in ONE payment (a made-up limit for this exercise)
    public static final double MAX_PER_PAYMENT = 15000.0;

    private final String walletNumber;
    private double walletBalance;

    public NagadPayment(String walletNumber, double walletBalance) {
        String number = (walletNumber == null) ? "" : walletNumber.trim();
        // isDigits() is inherited from PaymentMethod: no need to write it again
        if (!isDigits(number, 11) || !number.startsWith("01")) {
            throw new IllegalArgumentException("A Nagad number must have 11 digits and start with 01.");
        }
        if (walletBalance < 0) {
            throw new IllegalArgumentException("Wallet balance cannot be negative.");
        }
        this.walletNumber = number;
        this.walletBalance = walletBalance;
    }

    public double getWalletBalance() {
        return walletBalance;
    }

    // "018*****321": hide the middle digits
    public String getMaskedNumber() {
        return walletNumber.substring(0, 3) + "*****" + walletNumber.substring(8);
    }

    @Override
    public String getName() {
        return "Nagad " + getMaskedNumber();
    }

    @Override
    public String pay(double amount) throws PaymentFailedException {
        checkAmount(amount);   // inherited shared rule
        if (amount > MAX_PER_PAYMENT) {
            throw new PaymentFailedException(String.format(
                    "Nagad allows at most Tk %,.2f per payment.", MAX_PER_PAYMENT));
        }
        if (amount > walletBalance) {
            throw new PaymentFailedException(String.format(
                    "Nagad balance too low: need Tk %,.2f, wallet has Tk %,.2f.", amount, walletBalance));
        }
        walletBalance = walletBalance - amount;
        return String.format("Tk %,.2f paid from Nagad %s. Wallet balance left: Tk %,.2f.",
                amount, getMaskedNumber(), walletBalance);
    }
}
```

**`Exercise2.java`**

```java
// =============================================================
// Project 03 · E-Commerce Cart (Exercise 2 solution)
// Exercise2.java: checks out with the new NagadPayment class
//
// How to run (from the project folder):
//   java Exercise2.java
// =============================================================

public class Exercise2 {

    public static void main(String[] args) {
        Shop shop = new Shop("Java Bazaar");
        shop.addProduct(new Product("P101", "Wireless Earbuds", Category.ELECTRONICS, 2500, 10));
        shop.addProduct(new Product("P202", "Jamdani Saree", Category.FASHION, 6500, 3));

        // 1) A wrong number is refused when the object is created
        try {
            new NagadPayment("0181234567", 5000);   // only 10 digits
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        PaymentMethod nagad = new NagadPayment("01898765321", 20000);
        System.out.println("Paying with: " + nagad.getName() + " (prepaid: " + nagad.isPrepaid() + ")");

        Cart cart = new Cart("Sadia Islam");
        try {
            // 2) Three sarees = Tk 19,500: over the per-payment limit
            cart.addItem(shop.findProduct("P202"), 3);
            shop.checkout(cart, nagad);
        } catch (PaymentFailedException e) {
            System.out.println("[ERROR] Payment failed: " + e.getMessage());
            System.out.println("        Cart still has " + cart.getTotalQuantity() + " items.");
        } catch (OutOfStockException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        try {
            // 3) Change the cart and try again: 1 saree + 1 earbuds = Tk 9,000
            cart.updateQuantity("P202", 1);
            cart.addItem(shop.findProduct("P101"), 1);
            Order order = shop.checkout(cart, new FlatDiscount(200, 2000), nagad);
            order.printReceipt();
        } catch (OutOfStockException | PaymentFailedException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // Answer to "how many lines of Shop.checkout() did you change?": ZERO.
        // checkout() only calls payment.pay(total) on a PaymentMethod, so any new
        // child class works with it automatically. That is polymorphism.
    }
}
```

### Output

```
[ERROR] A Nagad number must have 11 digits and start with 01.
Paying with: Nagad 018*****321 (prepaid: true)
[ERROR] Payment failed: Nagad allows at most Tk 15,000.00 per payment.
        Cart still has 3 items.
------------------------------------------------------------------
Order ORD-1001   Customer: Sadia Islam
  P202  Jamdani Saree               1 x Tk  6,500.00 = Tk   6,500.00
  P101  Wireless Earbuds            1 x Tk  2,500.00 = Tk   2,500.00
  Subtotal :  Tk   9,000.00
  Discount : -Tk     200.00  (Tk 200.00 off on orders of Tk 2,000.00 or more)
  Delivery :  free
  TOTAL    :  Tk   8,800.00
  Payment  :  Nagad 018*****321  [PAID]
  Note     :  Tk 8,800.00 paid from Nagad 018*****321. Wallet balance left: Tk 11,200.00.
------------------------------------------------------------------
```

### Explanation

`NagadPayment` extends `PaymentMethod`, so it **inherits** `checkAmount()` and `isDigits()` and only writes what is different: its name, its limit and its `pay()` rules. A wrong number is rejected in the constructor, so an invalid `NagadPayment` object can never exist. The two business failures (over the per-payment limit, not enough balance) throw the checked `PaymentFailedException`, exactly like `BkashPayment`.

The first checkout (Tk 19,500) fails inside `pay()`. Because `Shop.checkout()` takes the payment **before** it reduces stock or clears the cart, the cart still holds 3 items and the customer can simply change it. The second checkout is 9,000 − 200 = 8,800 (free delivery because it is at least Tk 5,000), which is within both the limit and the balance. And the answer to the question: **zero** lines of `Shop.checkout()` changed. It calls `payment.pay(total)` on a `PaymentMethod`, so any new child works automatically.

> **বাংলায়:** `NagadPayment` ক্লাসটি `PaymentMethod` extend করে, তাই `checkAmount()` আর `isDigits()` সে **উত্তরাধিকারসূত্রে** পায়, আর শুধু নিজের আলাদা অংশগুলো লেখে: নাম, সীমা আর `pay()`-এর নিয়ম। ভুল নম্বর কনস্ট্রাক্টরেই বাতিল হয়, তাই অবৈধ কোনো `NagadPayment` অবজেক্ট কখনো তৈরিই হতে পারে না। দুটি ব্যবসায়িক ব্যর্থতা (প্রতি পেমেন্টের সীমা পার হওয়া, ব্যালেন্স কম থাকা) `BkashPayment`-এর মতোই checked `PaymentFailedException` ছোড়ে।
>
> প্রথম চেকআউট (Tk 19,500) `pay()`-এর ভেতরেই ব্যর্থ হয়। `Shop.checkout()` স্টক কমানো বা কার্ট খালি করার **আগে** পেমেন্ট নেয়, তাই কার্টে তখনো ৩টা আইটেম থাকে, আর কাস্টমার শুধু কার্টটা বদলে নিতে পারে। দ্বিতীয় চেকআউটে 9,000 − 200 = 8,800 (Tk 5,000-এর বেশি বলে ডেলিভারি ফ্রি), যা সীমা আর ব্যালেন্স দুটোর মধ্যেই আছে। আর প্রশ্নের উত্তর: `Shop.checkout()`-এর **একটি লাইনও** বদলাতে হয়নি। সেটা একটি `PaymentMethod`-এর ওপর `payment.pay(total)` ডাকে, তাই যেকোনো নতুন child ক্লাস নিজে থেকেই কাজ করে।

---

## Exercise 3: Coupon Codes

### New classes

**`InvalidCouponException.java`**

```java
// =============================================================
// Project 03 · E-Commerce Cart (Exercise 3 solution)
// InvalidCouponException.java: the coupon code is unknown or used
// =============================================================

// Checked: a wrong coupon is a normal event the checkout must handle
public class InvalidCouponException extends Exception {

    private static final long serialVersionUID = 1L;

    public InvalidCouponException(String message) {
        super(message);
    }
}
```

**`CouponBook.java`**

```java
// =============================================================
// Project 03 · E-Commerce Cart (Exercise 3 solution)
// CouponBook.java: maps coupon codes ("EID10") to discount
// strategies, and remembers which codes were already used
// =============================================================

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CouponBook {

    // code -> strategy. A HashMap is perfect: we only LOOK UP by code,
    // we never print the coupons in order.
    private final Map<String, DiscountStrategy> coupons = new HashMap<>();

    // A Set holds each code at most once: perfect for "already used"
    private final Set<String> usedCodes = new HashSet<>();

    // Register a new coupon. Codes are stored in UPPER case.
    public void addCoupon(String code, DiscountStrategy strategy) {
        String key = normalise(code);
        if (strategy == null) {
            throw new IllegalArgumentException("Strategy is required.");
        }
        if (coupons.containsKey(key)) {
            throw new IllegalArgumentException("Coupon " + key + " already exists.");
        }
        coupons.put(key, strategy);
    }

    // Find the strategy for a code typed by the customer (" eid10 " works too).
    // It does NOT mark the code as used: the payment might still fail.
    public DiscountStrategy findCoupon(String code) throws InvalidCouponException {
        String key = normalise(code);
        if (usedCodes.contains(key)) {
            throw new InvalidCouponException("Coupon " + key + " has already been used.");
        }
        DiscountStrategy strategy = coupons.get(key);
        if (strategy == null) {
            throw new InvalidCouponException("Coupon " + key + " does not exist.");
        }
        return strategy;
    }

    // Call this only AFTER a successful checkout
    public void markUsed(String code) {
        usedCodes.add(normalise(code));
    }

    // String methods: remove spaces around the code and ignore upper/lower case
    private static String normalise(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Coupon code cannot be empty.");
        }
        return code.trim().toUpperCase();
    }
}
```

**`Exercise3.java`**

```java
// =============================================================
// Project 03 · E-Commerce Cart (Exercise 3 solution)
// Exercise3.java: checkout with coupon codes
//
// How to run (from the project folder):
//   java Exercise3.java
// =============================================================

public class Exercise3 {

    public static void main(String[] args) {
        Shop shop = new Shop("Java Bazaar");
        shop.addProduct(new Product("P201", "Cotton Panjabi", Category.FASHION, 1650, 8));
        shop.addProduct(new Product("P301", "Miniket Rice 5kg", Category.GROCERY, 420, 50));

        CouponBook coupons = new CouponBook();
        coupons.addCoupon("EID10", new PercentageDiscount("Eid Sale", 10, 500));
        coupons.addCoupon("SAVE200", new FlatDiscount(200, 2000));
        coupons.addCoupon("WELCOME50", cart -> 50);          // a lambda coupon

        PaymentMethod card = new CardPayment("Rahim Uddin", "5500 0000 0000 0004");
        String[] typedCodes = { " eid10 ", "EID10", "BADCODE", "welcome50" };

        for (String typed : typedCodes) {
            System.out.println("Customer types coupon: \"" + typed + "\"");
            try {
                Cart cart = new Cart("Rahim Uddin");
                cart.addItem(shop.findProduct("P201"), 1);
                cart.addItem(shop.findProduct("P301"), 2);
                DiscountStrategy offer = coupons.findCoupon(typed);   // may throw
                Order order = shop.checkout(cart, offer, card);
                coupons.markUsed(typed);                              // only after success
                System.out.printf("[OK] %s: discount Tk %,.2f, total Tk %,.2f%n",
                        order.getOrderId(), order.getDiscount(), order.getTotal());
            } catch (InvalidCouponException e) {
                System.out.println("[ERROR] " + e.getMessage());
            } catch (OutOfStockException | PaymentFailedException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }

        try {
            coupons.addCoupon("save200", new FlatDiscount(100, 1000));   // same code, other case
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
}
```

### Output

```
Customer types coupon: " eid10 "
[OK] ORD-1001: discount Tk 249.00, total Tk 2,301.00
Customer types coupon: "EID10"
[ERROR] Coupon EID10 has already been used.
Customer types coupon: "BADCODE"
[ERROR] Coupon BADCODE does not exist.
Customer types coupon: "welcome50"
[OK] ORD-1002: discount Tk 50.00, total Tk 2,500.00
[ERROR] Coupon SAVE200 already exists.
```

### Explanation

`CouponBook` combines two collections. The `HashMap` answers "which strategy belongs to this code?" in one step, and the `HashSet` answers "has this code been used?". A `HashMap` is a good choice here because we only look codes up; its unpredictable iteration order never matters. The private helper `normalise()` applies `trim()` and `toUpperCase()` in **one** place, so `addCoupon`, `findCoupon` and `markUsed` can never disagree about what a code looks like: `" eid10 "`, `"EID10"` and `"eid10"` are all the same coupon.

Look up and "mark as used" are deliberately two separate steps. If `findCoupon()` marked the code immediately and then the payment failed, the customer would lose the coupon without buying anything. The runner calls `markUsed()` only on the line after a successful `checkout()`; if `checkout()` throws, that line is skipped. The numbers: 1,650 + 840 = 2,490; Eid 10% = 249 (below the Tk 500 cap) → 2,241 + Tk 60 delivery = **2,301**. With `WELCOME50`, a lambda coupon, 2,490 − 50 + 60 = **2,500**.

> **বাংলায়:** `CouponBook` দুটি collection একসাথে ব্যবহার করে। `HashMap` এক ধাপেই বলে দেয় "এই কোডের strategy কোনটা?", আর `HashSet` বলে "এই কোড কি আগে ব্যবহার হয়েছে?"। এখানে `HashMap` ভালো পছন্দ, কারণ আমরা শুধু কোড দিয়ে খুঁজি; এর ক্রম অনিশ্চিত হলেও তাতে কিছু যায় আসে না। private helper `normalise()` এক জায়গাতেই `trim()` আর `toUpperCase()` প্রয়োগ করে, ফলে `addCoupon`, `findCoupon` আর `markUsed` কখনো কোডের চেহারা নিয়ে দ্বিমত করে না: `" eid10 "`, `"EID10"` আর `"eid10"` একই কুপন।
>
> খোঁজা আর "ব্যবহৃত" চিহ্ন দেওয়া ইচ্ছা করেই দুটি আলাদা ধাপ। `findCoupon()` যদি সাথে সাথেই কোডটা ব্যবহৃত ধরে নিত, আর তারপর পেমেন্ট ব্যর্থ হতো, তাহলে কাস্টমার কিছু না কিনেই কুপনটা হারাত। Runner-এ `markUsed()` ডাকা হয়েছে সফল `checkout()`-এর ঠিক পরের লাইনে; `checkout()` exception ছুড়লে সেই লাইন আর চলেই না। হিসাব: 1,650 + 840 = 2,490; Eid 10% = 249 (Tk 500 সীমার নিচে) → 2,241 + Tk 60 ডেলিভারি = **2,301**। আর lambda কুপন `WELCOME50` দিয়ে 2,490 − 50 + 60 = **2,500**।

---

## Exercise 4: Sales Report by Category

### New classes

**`SalesReport.java`**

```java
// =============================================================
// Project 03 · E-Commerce Cart (Exercise 4 solution)
// SalesReport.java: sales statistics built with streams
// =============================================================

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class SalesReport {

    private final List<Order> orders;

    public SalesReport(List<Order> orders) {
        if (orders == null) {
            throw new IllegalArgumentException("Orders are required.");
        }
        this.orders = List.copyOf(orders);
    }

    // Every line of every order in ONE list: flatMap turns
    // "a list of orders, each with a list of items" into "a list of items"
    private List<CartItem> allItems() {
        return orders.stream()
                .flatMap(order -> order.getItems().stream())
                .toList();
    }

    // Units sold per category. TreeMap sorts enum keys in the order they
    // are declared in Category (ELECTRONICS, FASHION, GROCERY, BOOKS).
    public Map<Category, Integer> unitsByCategory() {
        return allItems().stream()
                .collect(Collectors.groupingBy(
                        item -> item.getProduct().getCategory(),
                        TreeMap::new,
                        Collectors.summingInt(CartItem::getQuantity)));
    }

    // Money per category (line subtotals, BEFORE order discounts and delivery)
    public Map<Category, Double> revenueByCategory() {
        return allItems().stream()
                .collect(Collectors.groupingBy(
                        item -> item.getProduct().getCategory(),
                        TreeMap::new,
                        Collectors.summingDouble(CartItem::getSubtotal)));
    }

    // The product name with the most units sold
    public String bestSellingProduct() {
        Map<String, Integer> unitsByProduct = allItems().stream()
                .collect(Collectors.groupingBy(
                        item -> item.getProduct().getName(),
                        LinkedHashMap::new,
                        Collectors.summingInt(CartItem::getQuantity)));
        return unitsByProduct.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(entry -> entry.getKey() + " (" + entry.getValue() + " units)")
                .orElse("no sales yet");
    }

    // Average money per order (0 if there are no orders)
    public double averageOrderValue() {
        return orders.stream()
                .mapToDouble(Order::getTotal)
                .average()
                .orElse(0);
    }

    // Print everything as a small report
    public void print() {
        System.out.println("===== Sales report (" + orders.size() + " orders) =====");
        Map<Category, Integer> units = unitsByCategory();
        Map<Category, Double> revenue = revenueByCategory();
        for (Category category : units.keySet()) {
            System.out.printf("%-12s units: %2d   revenue: Tk %,10.2f%n",
                    category.getDisplayName(), units.get(category), revenue.get(category));
        }
        System.out.println("Best seller   : " + bestSellingProduct());
        System.out.printf("Average order : Tk %,.2f%n", averageOrderValue());
    }
}
```

**`Exercise4.java`**

```java
// =============================================================
// Project 03 · E-Commerce Cart (Exercise 4 solution)
// Exercise4.java: places a few orders, then prints the sales report
//
// How to run (from the project folder):
//   java Exercise4.java
// =============================================================

public class Exercise4 {

    public static void main(String[] args) {
        Shop shop = new Shop("Java Bazaar");
        shop.addProduct(new Product("P101", "Wireless Earbuds", Category.ELECTRONICS, 2500, 10));
        shop.addProduct(new Product("P201", "Cotton Panjabi", Category.FASHION, 1650, 8));
        shop.addProduct(new Product("P301", "Miniket Rice 5kg", Category.GROCERY, 420, 50));
        shop.addProduct(new Product("P401", "Java OOP Made Easy", Category.BOOKS, 750, 6));

        // Empty report first: nothing should crash
        new SalesReport(shop.getOrders()).print();
        System.out.println();

        PaymentMethod card = new CardPayment("Test Customer", "4111111111111111");
        try {
            Cart c1 = new Cart("Rahim Uddin");
            c1.addItem(shop.findProduct("P301"), 4);
            c1.addItem(shop.findProduct("P401"), 1);
            shop.checkout(c1, card);

            Cart c2 = new Cart("Sabbir Hossain Robin");
            c2.addItem(shop.findProduct("P201"), 2);
            c2.addItem(shop.findProduct("P301"), 2);
            shop.checkout(c2, new FlatDiscount(200, 2000), card);

            Cart c3 = new Cart("Karim Traders");
            c3.addItem(shop.findProduct("P101"), 1);
            c3.addItem(shop.findProduct("P401"), 2);
            shop.checkout(c3, new CashOnDelivery("Agrabad, Chattogram"));
        } catch (OutOfStockException | PaymentFailedException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        for (Order order : shop.getOrders()) {
            System.out.println(order);
        }
        System.out.println();
        new SalesReport(shop.getOrders()).print();
    }
}
```

### Output

```
===== Sales report (0 orders) =====
Best seller   : no sales yet
Average order : Tk 0.00

ORD-1001  Rahim Uddin             5 items  Tk   2,490.00  PAID
ORD-1002  Sabbir Hossain Robin    4 items  Tk   4,000.00  PAID
ORD-1003  Karim Traders           3 items  Tk   4,060.00  PAY ON DELIVERY

===== Sales report (3 orders) =====
Electronics  units:  1   revenue: Tk   2,500.00
Fashion      units:  2   revenue: Tk   3,300.00
Grocery      units:  6   revenue: Tk   2,520.00
Books        units:  3   revenue: Tk   2,250.00
Best seller   : Miniket Rice 5kg (6 units)
Average order : Tk 3,516.67
```

### Explanation

Every statistic starts from `allItems()`, which uses `flatMap` to turn the orders' item lists into one flat stream of `CartItem`s. `Collectors.groupingBy(key, TreeMap::new, downstream)` then does three things at once: it groups the items by category, stores the groups in a `TreeMap` (enum keys are sorted in declaration order, so Electronics always comes first), and combines each group with `summingInt` or `summingDouble`. For the best seller, the items are grouped by product name, and `max(Map.Entry.comparingByValue())` picks the entry with the most units; `orElse("no sales yet")` covers the empty case, just as `average().orElse(0)` does for the average.

Note that the report uses `order.getItems()`, the order's **own copies** of the cart lines; the carts were cleared long ago, but the order history still knows exactly what was sold. Check the numbers: Grocery = 4 + 2 rice = 6 units = Tk 2,520; Books = 1 + 2 = 3 units = Tk 2,250; average = (2,490 + 4,000 + 4,060) / 3 = **3,516.67**. Revenue is counted per line **before** discounts, as the exercise asked; that is why the category totals add up to 10,570 while the order totals add up to 10,550 (one Tk 200 discount, three Tk 60 delivery charges).

> **বাংলায়:** প্রতিটি পরিসংখ্যান শুরু হয় `allItems()` থেকে, যেটা `flatMap` দিয়ে সব অর্ডারের আইটেম-তালিকাকে একটিমাত্র `CartItem`-এর stream বানিয়ে দেয়। তারপর `Collectors.groupingBy(key, TreeMap::new, downstream)` একসাথে তিনটি কাজ করে: আইটেমগুলো category অনুযায়ী দলে ভাগ করে, দলগুলো একটি `TreeMap`-এ রাখে (enum key ঘোষণার ক্রমে সাজানো থাকে, তাই Electronics সবসময় প্রথমে আসে), আর `summingInt` বা `summingDouble` দিয়ে প্রতিটি দলের যোগফল বের করে। সবচেয়ে বেশি বিক্রি হওয়া পণ্যের জন্য আইটেমগুলো পণ্যের নাম অনুযায়ী ভাগ করা হয়, আর `max(Map.Entry.comparingByValue())` সবচেয়ে বেশি ইউনিটের entry-টা বেছে নেয়; কোনো বিক্রি না থাকলে `orElse("no sales yet")` কাজে লাগে, ঠিক যেমন গড়ের বেলায় `average().orElse(0)`।
>
> খেয়াল করো, রিপোর্ট ব্যবহার করে `order.getItems()`, অর্থাৎ অর্ডারের **নিজস্ব কপি**; কার্টগুলো অনেক আগেই খালি হয়ে গেছে, তবুও অর্ডারের ইতিহাস ঠিকঠাক জানে কী বিক্রি হয়েছিল। হিসাব মিলিয়ে দেখো: Grocery = 4 + 2 চাল = 6 ইউনিট = Tk 2,520; Books = 1 + 2 = 3 ইউনিট = Tk 2,250; গড় = (2,490 + 4,000 + 4,060) / 3 = **3,516.67**। অনুশীলনীতে যেমন বলা ছিল, বিক্রির টাকা ধরা হয়েছে প্রতিটি লাইনের ডিসকাউন্টের **আগের** দামে; সেজন্যই category-গুলোর যোগফল 10,570, কিন্তু অর্ডারগুলোর মোট 10,550 (একটি Tk 200 ছাড়, তিনটি Tk 60 ডেলিভারি চার্জ)।

---

## Exercise 5: "Notify Me When It's Back in Stock" (Observer Pattern)

### New classes

**`StockListener.java`**

```java
// =============================================================
// Project 03 · E-Commerce Cart (Exercise 5 solution)
// StockListener.java: the Observer interface. Anyone who wants
// to hear "this product is back in stock" implements it.
// =============================================================

public interface StockListener {

    // Called by StockAlertService when a product comes back into stock
    void onBackInStock(Product product);
}
```

**`CustomerAlert.java`**

```java
// =============================================================
// Project 03 · E-Commerce Cart (Exercise 5 solution)
// CustomerAlert.java: an observer that "sends an SMS" to a customer
// =============================================================

public class CustomerAlert implements StockListener {

    private final String customerName;
    private final String phone;

    public CustomerAlert(String customerName, String phone) {
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }
        if (phone == null || !phone.trim().startsWith("01") || phone.trim().length() != 11) {
            throw new IllegalArgumentException("Phone must have 11 digits and start with 01.");
        }
        this.customerName = customerName.trim();
        this.phone = phone.trim();
    }

    @Override
    public void onBackInStock(Product product) {
        System.out.printf("  SMS to %s (%s): %s is back in stock, %d available. Order now!%n",
                phone, customerName, product.getName(), product.getStock());
    }
}
```

**`StockAlertService.java`**

```java
// =============================================================
// Project 03 · E-Commerce Cart (Exercise 5 solution)
// StockAlertService.java: the Subject in the Observer pattern.
// Keeps a waiting list per product and notifies everyone on it
// when the product is restocked.
// =============================================================

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StockAlertService {

    // product id -> the listeners waiting for it (LinkedHashMap + ArrayList:
    // people are notified in the order they joined the waiting list)
    private final Map<String, List<StockListener>> waitingLists = new LinkedHashMap<>();

    // "Notify me": only makes sense for a product that is sold out
    public void subscribe(Product product, StockListener listener) {
        if (product == null || listener == null) {
            throw new IllegalArgumentException("Product and listener are required.");
        }
        if (product.isInStock()) {
            throw new IllegalArgumentException(product.getName() + " is in stock. Just add it to your cart!");
        }
        // computeIfAbsent: get the list for this id, creating an empty one the first time
        List<StockListener> list = waitingLists.computeIfAbsent(product.getId(), id -> new ArrayList<>());
        if (!list.contains(listener)) {   // nobody is added twice
            list.add(listener);
        }
    }

    // How many listeners are waiting for this product
    public int getWaitingCount(Product product) {
        List<StockListener> list = waitingLists.get(product.getId());
        return (list == null) ? 0 : list.size();
    }

    // Add stock. If the product WAS sold out, notify everyone waiting and
    // clear its waiting list (each alert is sent only once).
    // Returns how many listeners were notified.
    public int restock(Product product, int quantity) {
        boolean wasSoldOut = !product.isInStock();
        product.addStock(quantity);                    // validation happens inside Product
        if (!wasSoldOut) {
            return 0;                                  // nobody was waiting for it
        }
        List<StockListener> listeners = waitingLists.remove(product.getId());
        if (listeners == null) {
            return 0;
        }
        for (StockListener listener : listeners) {
            listener.onBackInStock(product);           // polymorphism: each listener reacts its own way
        }
        return listeners.size();
    }
}
```

**`Exercise5.java`**

```java
// =============================================================
// Project 03 · E-Commerce Cart (Exercise 5 solution)
// Exercise5.java: "notify me when it's back in stock" (Observer)
//
// How to run (from the project folder):
//   java Exercise5.java
// =============================================================

public class Exercise5 {

    public static void main(String[] args) {
        Shop shop = new Shop("Java Bazaar");
        shop.addProduct(new Product("P101", "Wireless Earbuds", Category.ELECTRONICS, 2500, 10));
        shop.addProduct(new Product("P103", "Smart Watch", Category.ELECTRONICS, 4500, 2));
        Product watch = shop.findProduct("P103");
        StockAlertService alerts = new StockAlertService();

        // 1) Karim buys the last two smart watches
        try {
            Cart karimCart = new Cart("Karim Traders");
            karimCart.addItem(watch, 2);
            shop.checkout(karimCart, new CardPayment("Karim Traders", "4111 1111 1111 1111"));
            System.out.println("[OK] Karim bought 2 watches. Stock now: " + watch.getStock());
        } catch (OutOfStockException | PaymentFailedException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // 2) Sadia wants one: sold out, so she joins the waiting list
        Cart sadiaCart = new Cart("Sadia Islam");
        StockListener sadia = new CustomerAlert("Sadia Islam", "01811223344");
        try {
            sadiaCart.addItem(watch, 1);
        } catch (OutOfStockException e) {
            System.out.println("[ERROR] " + e.getMessage());
            alerts.subscribe(watch, sadia);
            System.out.println("[OK] Sadia will get an SMS when it is back.");
        }

        // 3) More observers: another customer, Sadia again (ignored), and a lambda
        alerts.subscribe(watch, new CustomerAlert("Tanvir Ahmed", "01922334455"));
        alerts.subscribe(watch, sadia);   // already waiting: not added twice
        alerts.subscribe(watch, product -> System.out.println(
                "  [WAREHOUSE LOG] " + product.getId() + " restocked to " + product.getStock()));
        System.out.println("Waiting for " + watch.getName() + ": " + alerts.getWaitingCount(watch));

        // 4) You cannot wait for something that is in stock
        try {
            alerts.subscribe(shop.findProduct("P101"), sadia);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // 5) The supplier delivers 5 watches: everyone waiting is notified once
        System.out.println("Restocking 5 smart watches...");
        int notified = alerts.restock(watch, 5);
        System.out.println("[OK] Notified: " + notified + ", still waiting: " + alerts.getWaitingCount(watch));

        // 6) Another delivery while in stock: nobody is notified again
        System.out.println("Restocking 1 more...");
        System.out.println("[OK] Notified: " + alerts.restock(watch, 1));

        // 7) Now Sadia can buy it
        try {
            sadiaCart.addItem(watch, 1);
            System.out.println("[OK] Sadia added a watch to her cart. Stock: " + watch.getStock());
        } catch (OutOfStockException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
}
```

### Output

```
[OK] Karim bought 2 watches. Stock now: 0
[ERROR] Not enough stock for Smart Watch: requested 1, available 0.
[OK] Sadia will get an SMS when it is back.
Waiting for Smart Watch: 3
[ERROR] Wireless Earbuds is in stock. Just add it to your cart!
Restocking 5 smart watches...
  SMS to 01811223344 (Sadia Islam): Smart Watch is back in stock, 5 available. Order now!
  SMS to 01922334455 (Tanvir Ahmed): Smart Watch is back in stock, 5 available. Order now!
  [WAREHOUSE LOG] P103 restocked to 5
[OK] Notified: 3, still waiting: 0
Restocking 1 more...
[OK] Notified: 0
[OK] Sadia added a watch to her cart. Stock: 6
```

### Explanation

The three new types are the three roles of the Observer pattern. `StockListener` is the **observer interface**: "anyone who wants to hear about restocks". `CustomerAlert` is one concrete observer, and the warehouse lambda is another; `StockAlertService` never knows which kind it is talking to, it just calls `onBackInStock()` (polymorphism again). `StockAlertService` is the **subject**: it keeps a waiting list per product id in a `Map<String, List<StockListener>>`, a map whose values are lists. `computeIfAbsent()` creates an empty list the first time a product gets a subscriber, and `list.contains(listener)` stops Sadia from being added twice, which is why the count is 3, not 4.

The key logic is in `restock()`. It remembers `wasSoldOut` **before** adding stock, because afterwards the product is always in stock and we could no longer tell whether anyone should be notified. It then uses `waitingLists.remove(id)`, which both returns the list and deletes it, so each alert is sent exactly once: the second restock notifies nobody. `subscribe()` refuses in-stock products, since a customer should simply buy those. Finally, nothing in `Shop`, `Cart` or `Product` changed: the alert service works **beside** the existing classes, using only their public methods (`isInStock()`, `addStock()`, `getId()`).

> **বাংলায়:** তিনটি নতুন টাইপ হলো Observer pattern-এর তিনটি ভূমিকা। `StockListener` হলো **observer interface**: "যে-ই স্টক ফেরার খবর শুনতে চায়"। `CustomerAlert` একটি concrete observer, আর warehouse lambda-টা আরেকটি; `StockAlertService` জানেই না সে কার সাথে কথা বলছে, শুধু `onBackInStock()` ডাকে (আবারও polymorphism)। `StockAlertService` হলো **subject**: এটা প্রতিটি product id-র জন্য একটি অপেক্ষার তালিকা রাখে `Map<String, List<StockListener>>`-এ, অর্থাৎ এমন একটি map যার value-গুলো নিজেরাই list। কোনো পণ্যের প্রথম subscriber এলে `computeIfAbsent()` একটি খালি তালিকা বানিয়ে দেয়, আর `list.contains(listener)` Sadia-কে দুইবার যোগ হতে দেয় না; সেজন্যই গণনা 3, 4 নয়।
>
> মূল যুক্তিটা `restock()`-এ। স্টক যোগ করার **আগেই** এটা `wasSoldOut` মনে রাখে, কারণ পরে পণ্যটা সবসময়ই স্টকে থাকবে, তখন আর বোঝা যাবে না কাউকে জানানো দরকার কিনা। তারপর `waitingLists.remove(id)` তালিকাটা ফেরতও দেয়, মুছেও ফেলে, তাই প্রতিটি alert ঠিক একবারই যায়: দ্বিতীয়বার restock করলে কেউ SMS পায় না। স্টকে থাকা পণ্যের জন্য `subscribe()` রাজি হয় না, কারণ সেটা কাস্টমার সরাসরি কিনে ফেলতে পারে। সবশেষে লক্ষ করো, `Shop`, `Cart` বা `Product`-এ কিছুই বদলায়নি: alert service পুরোনো ক্লাসগুলোর **পাশে** বসে কাজ করে, শুধু তাদের public মেথড (`isInStock()`, `addStock()`, `getId()`) ব্যবহার করে।
