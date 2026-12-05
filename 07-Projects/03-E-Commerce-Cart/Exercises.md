# 03 · E-Commerce Cart: Exercises

**How to work on these**

- These are **feature extensions**: you add new behaviour to a system that already works.
- Pick one way of working:
  - **Option A:** copy the whole project folder to a new folder (e.g. `03-E-Commerce-Cart-Ex1`) and change the classes there freely.
  - **Option B:** stay in this folder and add **new classes with new names** (e.g. `CategoryDiscount.java`) plus a runner `Exercise1.java` with a `main` method. Don't break the existing classes: `Main.java` and `Practice.java` must keep working.
- Every exercise below can be solved with Option B. The class names suggested in each exercise are the ones used in `Solutions.md`.
- One class per file; the file name must match the class name. Run with `java Exercise1.java`.
- Try on your own first. If you're stuck, re-read section 5 of the README.
- When you've finished, tell me **"I finished the E-Commerce Cart exercises"** and I'll review your code.

> **বাংলায়:** এগুলো **নতুন ফিচার যোগ করার** অনুশীলনী: একটি চালু সিস্টেমে তুমি নতুন আচরণ যোগ করবে। দুইভাবে কাজ করতে পারো। **Option A:** পুরো প্রজেক্ট ফোল্ডারটা একটি নতুন ফোল্ডারে কপি করো (যেমন `03-E-Commerce-Cart-Ex1`), তারপর সেখানে ইচ্ছামতো ক্লাস বদলাও। **Option B:** এই ফোল্ডারেই থাকো, কিন্তু **নতুন নামে নতুন ক্লাস** যোগ করো (যেমন `CategoryDiscount.java`), সাথে `main` মেথডসহ একটি `Exercise1.java`। পুরোনো ক্লাসগুলো ভাঙবে না: `Main.java` আর `Practice.java` যেন আগের মতোই চলে।
>
> নিচের প্রতিটি অনুশীলনী Option B দিয়ে করা যায়, আর প্রতিটিতে যে ক্লাসের নাম বলা আছে, `Solutions.md`-তেও সেই নামই ব্যবহার করা হয়েছে। প্রতিটি ক্লাস আলাদা ফাইলে রাখো, ফাইলের নাম আর ক্লাসের নাম একই হবে। আগে নিজে চেষ্টা করো; আটকে গেলে README-র ৫ নম্বর অংশ আবার পড়ো। শেষ হলে আমাকে বলো **"I finished the E-Commerce Cart exercises"**, আমি কোড রিভিউ করব।

---

## Exercise 1: Boi Mela Offer, a Category Discount ⭐ (Easy)

Every February, during the Ekushey Boi Mela (the book fair), the shop wants to give **15% off books only**. Other products in the same cart must not get any discount.

1. Create `CategoryDiscount` that **implements** `DiscountStrategy`.
2. Constructor: `CategoryDiscount(Category category, double percent)`. Refuse a `null` category and a percent that is not between 0 and 90 (`IllegalArgumentException`).
3. `calculateDiscount(Cart cart)`: take only the cart lines whose product belongs to that category, add up their subtotals, and return `percent` % of that amount.
4. `getDescription()`: return something like `15% off Books`.
5. In `Exercise1.java`, build a small shop and a cart with 2 × `Java OOP Made Easy` (Tk 750), 1 × `Data Structures Guide` (Tk 550) and 1 × `Wireless Earbuds` (Tk 2,500, **not** a book). Print the discount, check out with a card using your new strategy, and print the receipt. Then show that a cart **without** books gets Tk 0 off. Finally, show that `new CategoryDiscount(Category.FASHION, 120)` is refused.

**Rule:** do not change `Shop.java` or `Order.java`. If your strategy works without touching them, you have understood the Strategy pattern.

Expected output (parts):

```
15% off Books -> discount Tk 307.50
...
  Discount : -Tk     307.50  (15% off Books)
...
Cart without books -> discount Tk 0.00
[ERROR] Percent must be between 0 and 90.
```

**Hint:** `cart.getItems().stream().filter(...).mapToDouble(CartItem::getSubtotal).sum()`. Compare categories with `==` (enum constants are unique objects, so `==` is safe for enums).

> **বাংলায়:** প্রতি ফেব্রুয়ারিতে একুশে বইমেলার সময় শপটি **শুধু বইয়ে 15% ছাড়** দিতে চায়; একই কার্টের অন্য পণ্যে কোনো ছাড় থাকবে না। `DiscountStrategy` implement করে `CategoryDiscount` ক্লাস বানাও। কনস্ট্রাক্টরে category আর শতাংশ নাও, আর `null` category বা 0 থেকে 90-এর বাইরের শতাংশ হলে `IllegalArgumentException` ছোড়ো। `calculateDiscount()`-এ শুধু ওই category-র লাইনগুলোর subtotal যোগ করে তার শতাংশ ফেরত দাও।
>
> `Exercise1.java`-তে ২টা Java বই, ১টা Data Structures বই আর ১টা earbuds (যেটা বই নয়) দিয়ে কার্ট বানাও, ছাড় প্রিন্ট করো, কার্ডে চেকআউট করে রসিদ দেখাও। তারপর দেখাও বই ছাড়া কার্টে ছাড় Tk 0, আর 120% দিলে অবজেক্ট তৈরিই হয় না। শর্ত: `Shop.java` বা `Order.java`-তে হাত দেওয়া যাবে না। এগুলো না ছুঁয়েই যদি কাজ হয়, তাহলে বুঝবে Strategy pattern তুমি ধরে ফেলেছ। Enum-এর constant-গুলো অনন্য অবজেক্ট, তাই enum তুলনায় `==` ব্যবহার করা নিরাপদ।

---

## Exercise 2: Pay with Nagad ⭐ (Easy)

Many customers in Bangladesh use Nagad as well as bKash. Add it as a new payment method.

1. Create `NagadPayment` that **extends** `PaymentMethod`.
2. Constructor: `NagadPayment(String walletNumber, double walletBalance)`. The number must have 11 digits and start with `01` (reuse the inherited `isDigits()` helper, don't write it again). The balance cannot be negative.
3. Add a constant `public static final double MAX_PER_PAYMENT = 15000.0;`.
4. `pay(double amount)`: call the inherited `checkAmount()`; throw `PaymentFailedException` if the amount is above `MAX_PER_PAYMENT` **or** above the wallet balance; otherwise subtract the amount and return a confirmation line.
5. `getName()`: return the masked number, e.g. `Nagad 018*****321`.
6. In `Exercise2.java`:
   - show that `new NagadPayment("0181234567", 5000)` (10 digits) is refused;
   - create `new NagadPayment("01898765321", 20000)` and print its name and `isPrepaid()`;
   - put 3 Jamdani Sarees (Tk 19,500) in a cart and check out with Nagad: it must fail because of the limit, and the cart must still have 3 items;
   - change the saree quantity to 1, add 1 pair of earbuds, and check out again with `new FlatDiscount(200, 2000)`: it must succeed. Print the receipt.

Expected output (parts):

```
[ERROR] A Nagad number must have 11 digits and start with 01.
Paying with: Nagad 018*****321 (prepaid: true)
[ERROR] Payment failed: Nagad allows at most Tk 15,000.00 per payment.
        Cart still has 3 items.
...
  Payment  :  Nagad 018*****321  [PAID]
  Note     :  Tk 8,800.00 paid from Nagad 018*****321. Wallet balance left: Tk 11,200.00.
```

**Think about it:** how many lines of `Shop.checkout()` did you have to change to support Nagad? Write the answer as a comment in `Exercise2.java`.

> **বাংলায়:** বাংলাদেশে অনেকেই bKash-এর পাশাপাশি Nagad ব্যবহার করে, তাই এটাকে নতুন পেমেন্ট পদ্ধতি হিসেবে যোগ করো। `PaymentMethod` extend করে `NagadPayment` বানাও। নম্বর হতে হবে ১১ অঙ্কের এবং `01` দিয়ে শুরু; এর জন্য parent-এর `isDigits()` আবার ব্যবহার করো, নতুন করে লিখবে না। প্রতি পেমেন্টে সর্বোচ্চ Tk 15,000-এর একটি constant রাখো, আর সীমা বা ব্যালেন্সের বেশি হলে `pay()` থেকে `PaymentFailedException` ছোড়ো।
>
> `Exercise2.java`-তে দেখাও: ভুল নম্বর বাতিল হচ্ছে; ৩টা শাড়ি (Tk 19,500) সীমার কারণে ব্যর্থ হচ্ছে এবং কার্টে তখনো ৩টা আইটেম আছে; তারপর শাড়ি ১টা করে earbuds যোগ করলে পেমেন্ট সফল হচ্ছে। শেষে ভেবে দেখো: Nagad যোগ করতে `Shop.checkout()`-এর কয়টা লাইন বদলাতে হলো? উত্তরটা `Exercise2.java`-তে কমেন্ট হিসেবে লেখো।

---

## Exercise 3: Coupon Codes ⭐⭐ (Medium)

Customers type coupon codes such as `EID10` at checkout. Each code stands for a discount strategy, and each code can be used **only once**.

1. Create a checked exception `InvalidCouponException` (extends `Exception`, message only).
2. Create `CouponBook` with:
   - a `HashMap<String, DiscountStrategy>` from code to strategy;
   - a `HashSet<String>` of codes that have already been used.
3. `addCoupon(String code, DiscountStrategy strategy)`: store the code **trimmed and in upper case**. A blank code, a `null` strategy, or a code that already exists → `IllegalArgumentException`.
4. `findCoupon(String code)`: return the strategy for the code. It must work for `" eid10 "` as well as `"EID10"`. Throw `InvalidCouponException` if the code does not exist or has already been used.
5. `markUsed(String code)`: remember that the code is used. It must be called only **after** a successful checkout. Write a comment explaining why it is not done inside `findCoupon()`.
6. In `Exercise3.java`, register:
   - `EID10` → `new PercentageDiscount("Eid Sale", 10, 500)`
   - `SAVE200` → `new FlatDiscount(200, 2000)`
   - `WELCOME50` → the lambda `cart -> 50`

   Then, for each typed code `" eid10 "`, `"EID10"`, `"BADCODE"`, `"welcome50"`, build a fresh cart (1 × Cotton Panjabi Tk 1,650 + 2 × Miniket Rice Tk 420), look up the coupon, check out with a card, mark the code as used, and print the result. Finally try to add `"save200"` again.

Expected output:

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

**Hint:** a `HashMap` is fine here because we only **look up** codes; we never print the coupons in order.

> **বাংলায়:** চেকআউটের সময় কাস্টমার `EID10`-এর মতো কুপন কোড লেখে। প্রতিটি কোড একটি discount strategy-কে বোঝায়, আর প্রতিটি কোড **একবারই** ব্যবহার করা যায়। একটি checked exception `InvalidCouponException` বানাও। তারপর `CouponBook` ক্লাসে একটি `HashMap` (কোড → strategy) আর ব্যবহৃত কোডের জন্য একটি `HashSet` রাখো। কোড সবসময় `trim()` আর `toUpperCase()` করে রাখো ও খোঁজো, যাতে `" eid10 "` আর `"EID10"` একই ধরা হয়। অজানা বা আগে ব্যবহৃত কোড হলে `InvalidCouponException` ছোড়ো।
>
> `markUsed()` ডাকবে শুধু চেকআউট **সফল হওয়ার পরে**; কেন `findCoupon()`-এর ভেতরেই কোডটা "ব্যবহৃত" ধরা হয় না, সেটা কমেন্টে ব্যাখ্যা করো (ইঙ্গিত: পেমেন্ট ব্যর্থ হলে কী হবে?)। `Exercise3.java`-তে তিনটি কুপন রেজিস্টার করো, যার একটি lambda, তারপর চারটি টাইপ করা কোড দিয়ে চেষ্টা করো। এখানে `HashMap` ঠিক আছে, কারণ আমরা শুধু কোড দিয়ে **খুঁজি**, কখনো ক্রম অনুযায়ী প্রিন্ট করি না।

---

## Exercise 4: Sales Report by Category ⭐⭐ (Medium)

The shop owner wants to know which categories sell best. Build the report with **streams**.

1. Create `SalesReport` with a constructor `SalesReport(List<Order> orders)` (pass `shop.getOrders()`).
2. Methods:
   - `Map<Category, Integer> unitsByCategory()`: total units sold per category.
   - `Map<Category, Double> revenueByCategory()`: total of the line subtotals per category (before order discounts and delivery).
   - `String bestSellingProduct()`: the product name with the most units, e.g. `Miniket Rice 5kg (6 units)`, or `no sales yet`.
   - `double averageOrderValue()`: the average order total, `0` if there are no orders.
   - `print()`: prints everything as a small report.
3. The categories must print in the order they are declared in `Category` (Electronics, Fashion, Grocery, Books).
4. In `Exercise4.java`: print the report for a shop with **no** orders (nothing may crash), then place these three orders and print the orders and the report:
   - Rahim: 4 × Miniket Rice + 1 × Java OOP Made Easy, card, no offer
   - Nusrat: 2 × Cotton Panjabi + 2 × Miniket Rice, card, `new FlatDiscount(200, 2000)`
   - Karim: 1 × Wireless Earbuds + 2 × Java OOP Made Easy, cash on delivery, no offer

Expected output (the report part):

```
===== Sales report (3 orders) =====
Electronics  units:  1   revenue: Tk   2,500.00
Fashion      units:  2   revenue: Tk   3,300.00
Grocery      units:  6   revenue: Tk   2,520.00
Books        units:  3   revenue: Tk   2,250.00
Best seller   : Miniket Rice 5kg (6 units)
Average order : Tk 3,516.67
```

**Hints:** `flatMap(order -> order.getItems().stream())` turns "a list of orders, each with a list of items" into one stream of items. `Collectors.groupingBy(key, TreeMap::new, Collectors.summingInt(...))` groups and adds up in one step. A `TreeMap` with enum keys sorts them in declaration order.

> **বাংলায়:** শপের মালিক জানতে চান কোন category সবচেয়ে বেশি বিক্রি হচ্ছে। **Stream** দিয়ে `SalesReport` ক্লাস বানাও, যেটা কনস্ট্রাক্টরে অর্ডারের তালিকা নেয়। প্রতিটি category-তে কয়টা ইউনিট বিক্রি হয়েছে, কত টাকার বিক্রি হয়েছে (ডিসকাউন্ট আর ডেলিভারির আগের হিসাব), সবচেয়ে বেশি বিক্রি হওয়া পণ্য কোনটা, আর গড়ে প্রতিটি অর্ডার কত টাকার, এগুলো বের করো। Category-গুলো `Category` enum-এ যে ক্রমে লেখা, সেই ক্রমেই প্রিন্ট হতে হবে।
>
> আগে কোনো অর্ডার ছাড়া রিপোর্ট প্রিন্ট করে দেখাও যে কিছুই ক্র্যাশ করে না, তারপর তিনটি অর্ডার দিয়ে আসল রিপোর্ট দেখাও। ইঙ্গিত: `flatMap` "অর্ডারের তালিকা, যার প্রতিটিতে আইটেমের তালিকা"-কে একটিমাত্র আইটেমের stream বানিয়ে দেয়; `groupingBy` এক ধাপেই দলে ভাগ করে যোগফল বের করে; আর enum key-সহ `TreeMap` সেগুলোকে enum-এর ঘোষণার ক্রমে সাজায়।

---

## Exercise 5: "Notify Me When It's Back in Stock" (Observer Pattern) ⭐⭐⭐ (Challenging)

When a product is sold out, real shops show a **"Notify me"** button. When new stock arrives, everyone who pressed it gets an SMS, once. This is the **Observer pattern** from the design patterns topic: the product's waiting list is the *subject*, the customers are the *observers*.

1. Create the interface `StockListener` with one method: `void onBackInStock(Product product);`
2. Create `CustomerAlert implements StockListener` with a customer name and an 11-digit phone number starting with `01` (validate both). `onBackInStock()` prints a line such as:
   `  SMS to 01811223344 (Sadia Islam): Smart Watch is back in stock, 5 available. Order now!`
3. Create `StockAlertService` with a `Map<String, List<StockListener>>` (product id → waiting list; use `LinkedHashMap` and `ArrayList` so people are notified in the order they joined):
   - `subscribe(Product product, StockListener listener)`: only allowed when the product is **sold out** (otherwise `IllegalArgumentException`: "… is in stock. Just add it to your cart!"). The same listener is never added twice.
   - `int getWaitingCount(Product product)`
   - `int restock(Product product, int quantity)`: add the stock. If the product **was sold out**, notify every listener on its waiting list, then clear the list, and return how many were notified. If it was already in stock, return 0.
4. In `Exercise5.java` (a shop with Wireless Earbuds (10 in stock) and a Smart Watch (2 in stock)):
   1. Karim buys both smart watches (checkout with a card).
   2. Sadia tries to add one to her cart: catch the `OutOfStockException` and subscribe her.
   3. Subscribe Tanvir too, try to subscribe Sadia again (ignored), and subscribe a **lambda** that prints a warehouse log line.
   4. Try to subscribe to the earbuds (in stock): must be refused.
   5. Restock 5 watches: 3 notifications, then the waiting list is empty.
   6. Restock 1 more: nobody is notified again.
   7. Sadia adds a watch to her cart successfully.

Expected output:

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

**Hints:** `map.computeIfAbsent(id, key -> new ArrayList<>())` returns the list for an id, creating an empty one the first time. `map.remove(id)` returns the removed list (or `null`). Because `StockListener` has only one method, `product -> System.out.println(...)` is a valid listener.

> **বাংলায়:** কোনো পণ্য স্টকে না থাকলে বাস্তবের শপগুলো একটি **"Notify me"** বোতাম দেখায়। নতুন স্টক এলে যারা বোতামটা চেপেছিল, তারা সবাই একবার করে SMS পায়। এটাই design patterns টপিকের **Observer pattern**: পণ্যের অপেক্ষার তালিকা হলো *subject*, আর কাস্টমাররা *observer*।
>
> একটি মেথডসহ `StockListener` interface বানাও, তারপর SMS প্রিন্ট করা `CustomerAlert` ক্লাস। `StockAlertService`-এ product id → অপেক্ষার তালিকা, এভাবে একটি `Map` রাখো। শুধু স্টক শেষ হওয়া পণ্যের জন্যই subscribe করা যাবে, আর একই listener দুইবার যোগ হবে না। `restock()`-এ স্টক যোগ করো; পণ্যটা যদি আগে শেষ হয়ে গিয়ে থাকে, তালিকার সবাইকে জানাও, তালিকা খালি করো, আর কতজনকে জানানো হলো সেটা ফেরত দাও। `Exercise5.java`-তে ওপরের সাতটি ধাপ পরপর দেখাও। ইঙ্গিত: `computeIfAbsent` প্রথমবার নিজে থেকেই খালি তালিকা বানিয়ে দেয়, আর `StockListener`-এ একটিমাত্র মেথড থাকায় একটি lambda-ও listener হতে পারে।
