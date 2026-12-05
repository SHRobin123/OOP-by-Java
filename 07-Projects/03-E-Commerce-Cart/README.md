# 03 · E-Commerce Cart

**Roadmap:** (06-Design-Patterns) 04-Observer → 01-Bank-Management-System → 02-Student-Management-System → **03-E-Commerce-Cart**

**Files in this folder**

| File | What it is / what to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Category.java` | Enum: the fixed list of product categories |
| `Product.java` | One product: id, name, category, price, stock |
| `CartItem.java` | One line in a cart: a product + a quantity |
| `Cart.java` | A customer's cart: add, update, remove, subtotal |
| `DiscountStrategy.java` | Interface for every discount rule (Strategy pattern) |
| `PercentageDiscount.java` | Strategy: "10% off, max Tk 500" |
| `FlatDiscount.java` | Strategy: "Tk 200 off on Tk 2,000 or more" |
| `PaymentMethod.java` | Abstract parent of every payment method |
| `CardPayment.java` | Pay by card (16 digits, masked on receipts) |
| `BkashPayment.java` | Pay from a bKash wallet |
| `CashOnDelivery.java` | Pay cash at the door (with an amount limit) |
| `Order.java` | A placed order: frozen items, totals, payment, status |
| `Shop.java` | The service: catalogue, checkout, order history, reports |
| `OutOfStockException.java` | Checked exception: not enough stock |
| `PaymentFailedException.java` | Checked exception: a payment was refused |
| `Main.java` | Scripted demo of every feature (no input needed) |
| `Practice.java` | Interactive menu: shop in the console yourself |
| `Exercises.md` | 5 feature extensions to build |
| `Solutions.md` | Complete solutions (try the exercises first!) |

---

## 1. Why build this project?

Every time you order from an online shop such as Daraz, Chaldal or Rokomari, the same story happens behind the screen: you browse products, put some in a cart, the site checks that enough units are in stock, applies an offer ("Eid Sale: 10% off!"), lets you pay by card, bKash or cash on delivery, and finally creates an order with a receipt.

That story is a perfect OOP exercise, because it is full of **things** (products, carts, orders), **rules** (stock limits, payment limits) and **variations** (many kinds of discounts, many ways to pay). This project puts almost the whole roadmap into one program: classes and constructors, the four pillars, `static` and `final`, interfaces, Strings, exceptions, collections, generics, lambdas and streams, and the **Strategy** pattern.

> **বাংলায়:** Daraz, Chaldal বা Rokomari-র মতো অনলাইন শপ থেকে যখনই কিছু অর্ডার করো, পর্দার পেছনে একই ঘটনা ঘটে: তুমি পণ্য দেখো, কার্টে রাখো, সাইট দেখে নেয় স্টকে যথেষ্ট আছে কিনা, অফার বসায় ("Eid Sale: 10% off!"), তারপর কার্ড, bKash বা ক্যাশ অন ডেলিভারিতে পেমেন্ট নেয়, আর শেষে রসিদসহ একটি অর্ডার তৈরি করে।
>
> OOP চর্চার জন্য এটা দারুণ উদাহরণ, কারণ এখানে আছে অনেক **জিনিস** (product, cart, order), অনেক **নিয়ম** (স্টকের সীমা, পেমেন্টের সীমা) আর অনেক **রকমফের** (নানা ধরনের ডিসকাউন্ট, নানা উপায়ে পেমেন্ট)। এই একটি প্রজেক্টেই প্রায় পুরো রোডম্যাপ চলে এসেছে: ক্লাস, কনস্ট্রাক্টর, চারটি pillar, `static` আর `final`, interface, String, exception, collection, generics, lambda, stream, আর **Strategy** pattern।

---

## 2. What it does: features

- **Catalogue:** products with an id, name, price, stock and a **category** (Electronics, Fashion, Grocery, Books).
- **Browsing:** list all products, filter by category, search by name (case-insensitive), sort by price.
- **Cart:** add products (adding the same product again increases its quantity), change a quantity (0 removes the line), remove a product, see the subtotal and the number of items.
- **Stock validation:** you can never put more units in the cart than the shop has. The check counts what is already in your cart. Checkout checks the stock **again**, because another customer may have bought the last units in the meantime.
- **Discounts (Strategy pattern):** percentage discount with a cap, flat discount above a minimum spend, a lambda discount, or no discount. The checkout code works with any of them.
- **Payments (polymorphism):** card (16 digits, masked), bKash (11 digits starting with 01, wallet balance), cash on delivery (only up to Tk 10,000). A refused payment changes **nothing**: no stock is taken, the cart stays full.
- **Delivery charge:** Tk 60, free for orders of Tk 5,000 or more (after discount).
- **Orders:** automatic order numbers (`ORD-1001`, `ORD-1002`, …), a full receipt, a status (`PAID` or `PAY ON DELIVERY`).
- **Reports:** order history, total sales, cash still to collect from COD orders.

> **বাংলায়:** এই সিস্টেমে পণ্যের একটি তালিকা (catalogue) আছে, যেখানে প্রতিটি পণ্যের id, নাম, দাম, স্টক আর একটি **category** থাকে। তুমি সব পণ্য দেখতে পারো, category অনুযায়ী ফিল্টার করতে পারো, নাম দিয়ে খুঁজতে পারো (বড়-ছোট হাতের অক্ষরে কিছু যায় আসে না), দাম অনুযায়ী সাজাতে পারো।
>
> কার্টে পণ্য যোগ করা, পরিমাণ বদলানো (0 দিলে লাইনটাই মুছে যায়) আর মুছে ফেলা যায়। স্টকের চেয়ে বেশি পণ্য কখনো কার্টে রাখা যাবে না, আর চেকআউটের সময় স্টক **আবার** যাচাই হয়, কারণ এর মধ্যে অন্য কেউ শেষ পণ্যগুলো কিনে ফেলতে পারে। ডিসকাউন্ট আসে Strategy pattern দিয়ে, আর পেমেন্ট হয় polymorphism দিয়ে: কার্ড, bKash, বা ক্যাশ অন ডেলিভারি (সর্বোচ্চ Tk 10,000)। পেমেন্ট ব্যর্থ হলে **কিছুই বদলায় না**: স্টক কমে না, কার্টও আগের মতো থাকে। Tk 5,000 বা তার বেশি অর্ডারে ডেলিভারি ফ্রি, নইলে Tk 60। প্রতিটি অর্ডার নিজে থেকেই একটি নম্বর পায় (`ORD-1001` …), আর শেষে মোট বিক্রি ও COD-তে কত টাকা তোলা বাকি, সেই রিপোর্টও দেখা যায়।

---

## 3. OOP concepts → where they are used

| OOP concept | Where it's used (class / method) | Why here |
|---|---|---|
| Class and object | `Product`, `Cart`, `Order` … ; `new Product("P101", …)` in `Main.createShop()` | Each real thing in the shop becomes a class; each actual product is an object |
| Constructor + validation | `Product(...)`, `Cart(String)`, `BkashPayment(String, double)` | An object is checked once, at birth, so it can never exist in a broken state |
| Encapsulation | `private` fields + getters everywhere; `Product.reduceStock()`, `CardPayment.cardNumber` | Nobody can write `stock = -5`; the card number is never printed in full |
| Inheritance | `CardPayment`, `BkashPayment`, `CashOnDelivery` **extend** `PaymentMethod` | The children reuse `checkAmount()` and `isDigits()` instead of copying them |
| Abstraction | `abstract class PaymentMethod` with `abstract pay(double)` and `getName()` | "A payment method" is an idea; only real methods (card, bKash, COD) can be created |
| Polymorphism | `payment.pay(total)` in `Shop.checkout()`; `isPrepaid()` overridden in `CashOnDelivery` | One line of checkout code works for every payment method, present and future |
| Interface | `DiscountStrategy` implemented by `PercentageDiscount`, `FlatDiscount` | Unrelated discount rules share only a "contract": one method |
| Default method | `DiscountStrategy.getDescription()` | Classes override it; lambda strategies get a sensible default |
| `static` | `Order.nextOrderNumber`, `PaymentMethod.isDigits()` | One counter shared by all orders; a helper that needs no object |
| `final` | `Shop.DELIVERY_CHARGE`, `CashOnDelivery.MAX_ORDER_AMOUNT`, all fields of `Order` | Shop rules are constants; a placed order must never change |
| Method overloading | `Shop.checkout(cart, offer, payment)` and `Shop.checkout(cart, payment)` | Same action, with or without an offer |
| Enum | `Category` with a constructor and `getDisplayName()` | A fixed set of categories: typos become compile errors |
| String methods | `trim()`, `toUpperCase()`, `toLowerCase()`, `contains()`, `replace()`, `substring()`, `String.format()` | Clean user input (" p101 " → "P101"), search, mask card numbers, format money |
| Custom checked exceptions | `OutOfStockException`, `PaymentFailedException` | Business problems the caller **must** handle |
| Unchecked exceptions | `IllegalArgumentException` (bad values), `IllegalStateException` (empty cart) | Programming/input mistakes, caught where it makes sense |
| Collections | `LinkedHashMap<String, Product>` in `Shop`, `LinkedHashMap<String, CartItem>` in `Cart`, `ArrayList<Order>` | Fast lookup by id, predictable order, a growing history |
| Generics | `Map<String, CartItem>`, `List<Order>`, `List<PaymentMethod>` | The compiler knows what is inside each collection: no casts |
| Lambdas and streams | `Shop.getProductsByCategory()`, `Cart.getSubtotal()`, `Shop.getTotalSales()`, `Shop.NO_DISCOUNT = cart -> 0.0` | Filter, add up and transform lists in one readable chain |
| Comparator | `Shop.getProductsSortedByPrice()` uses `Comparator.comparingDouble(Product::getPrice)` | Sort by any field without changing `Product` |
| Pattern matching `instanceof` | `if (payment instanceof BkashPayment bkash)` in `Practice.checkout()` | Test the type and get a typed variable in one step |
| Strategy pattern | `DiscountStrategy` + its implementations, chosen at checkout | New offers = new classes; checkout code never changes |
| Composition (has-a) | `Cart` has `CartItem`s; `CartItem` has a `Product`; `Shop` has products and orders | Objects are built from other objects |

> **বাংলায়:** এই টেবিলটা পুরো প্রজেক্টের "মানচিত্র"। রোডম্যাপের প্রতিটি ধারণা কোথায় ব্যবহার হয়েছে আর কেন, এক নজরে দেখে নাও। কয়েকটি মূল কথা: **Encapsulation** আছে বলে কেউ সরাসরি `stock = -5` লিখতে পারে না, আর কার্ড নম্বর কখনো পুরোটা প্রিন্ট হয় না। **Inheritance** আর **abstraction** দিয়ে তিনটি পেমেন্ট ক্লাস একটি abstract parent `PaymentMethod` থেকে আসে, আর তারা parent-এর `checkAmount()` ও `isDigits()` আবার না লিখেই ব্যবহার করে। **Polymorphism**-এর কারণে `Shop.checkout()`-এর ভেতরে `payment.pay(total)` এই একটি লাইনই কার্ড, bKash, COD সবার জন্য কাজ করে। **Interface** `DiscountStrategy` দিয়ে Strategy pattern তৈরি হয়েছে: নতুন অফার মানে শুধু একটি নতুন ক্লাস, চেকআউটের কোডে হাতই দিতে হয় না।
>
> **Enum** (`Category`) হলো এমন একটি টাইপ, যার মানগুলো আগে থেকেই নির্দিষ্ট ও সীমিত; তাই ভুল বানানের category লিখলে কম্পাইলারই ধরে ফেলে। Collection-এর মধ্যে `LinkedHashMap` ব্যবহার করা হয়েছে, কারণ এতে id দিয়ে দ্রুত খোঁজা যায় এবং যে ক্রমে যোগ করা হয়েছে সেই ক্রমও মনে থাকে। Lambda আর stream দিয়ে ফিল্টার, যোগফল আর সাজানোর কাজ এক লাইনেই পরিষ্কারভাবে হয়ে যায়।

---

## 4. Class diagram

```
Legend:  A ◆──> B   A has a B (B is a part of A)
         P ◁── C    C extends P (solid line)
         I ◁┄┄ C    C implements interface I (dotted line)

 ┌──────────────────────────────────┐             ┌──────────────────────────────┐
 │ Shop                             │             │ «enum» Category              │
 ├──────────────────────────────────┤             ├──────────────────────────────┤
 │ - products: Map<String, Product> │             │ ELECTRONICS, FASHION,        │
 │ - orders: List<Order>            │             │ GROCERY, BOOKS               │
 │ + DELIVERY_CHARGE, NO_DISCOUNT   │             │ + getDisplayName(): String   │
 ├──────────────────────────────────┤             └──────────────────────────────┘
 │ + addProduct(Product)            │                           ▲
 │ + findProduct(String): Product   │                           ◆ category
 │ + getProductsByCategory(Category)│   products  ┌─────────────┴────────────────┐
 │ + searchByName(String)           │◆──────────> │ Product                      │
 │ + checkout(Cart, DiscountStrategy│             ├──────────────────────────────┤
 │            PaymentMethod): Order │             │ - id, name, price, stock     │
 │ + getOrders(), getTotalSales()   │             │ + reduceStock(int)           │
 └────────────────┬─────────────────┘             │ + addStock(int)              │
                  ◆ orders                        └──────────────────────────────┘
                  v                                             ▲
 ┌──────────────────────────────────┐                           ◆ product
 │ Order                            │   copies    ┌─────────────┴────────────────┐
 ├──────────────────────────────────┤◆──────────> │ CartItem                     │
 │ - orderId   (static counter)     │             ├──────────────────────────────┤
 │ - subtotal, discount, delivery   │             │ - quantity                   │
 │ - paymentName, prepaid           │             │ + getSubtotal(): double      │
 │ + getTotal(), getStatus()        │             └──────────────────────────────┘
 │ + printReceipt()                 │                           ▲
 └──────────────────────────────────┘                           ◆ items
                                                  ┌─────────────┴────────────────┐
                                                  │ Cart                         │
                                                  ├──────────────────────────────┤
                                                  │ - items: Map<String,CartItem>│
                                                  │ + addItem(Product, int)      │
                                                  │ + updateQuantity / removeItem│
                                                  │ + getSubtotal(), clear()     │
                                                  └──────────────────────────────┘

        «interface»                                   «abstract class»
      DiscountStrategy                                  PaymentMethod
 ┌──────────────────────────────┐        ┌────────────────────────────────────┐
 │ + calculateDiscount(Cart)    │        │ + getName(): String       abstract │
 │ + getDescription()   default │        │ + pay(double): String     abstract │
 └──────────────────────────────┘        │ + isPrepaid(): boolean             │
        ▲             ▲                  │ # checkAmount(double)              │
        ┆             ┆                  │ # isDigits(String, int)    static  │
 PercentageDiscount  FlatDiscount        └────────────────────────────────────┘
 (+ Shop.NO_DISCOUNT, a lambda)               ▲             ▲             ▲
                                              │             │             │
                                         CardPayment  BkashPayment  CashOnDelivery

 Exceptions (both extend java.lang.Exception, so both are CHECKED):
   OutOfStockException     thrown by Cart.addItem/updateQuantity, Product.reduceStock, Shop.checkout
   PaymentFailedException  thrown by BkashPayment.pay, CashOnDelivery.pay (and so by Shop.checkout)
```

Read the diagram from the top: the `Shop` owns the products and the orders. A `Cart` is made of `CartItem`s, and each `CartItem` points to a `Product`. When you check out, the `Shop` takes your `Cart`, **one** `DiscountStrategy` and **one** `PaymentMethod`, and produces an `Order` that keeps its own copies of the cart lines.

> **বাংলায়:** ডায়াগ্রামটা ওপর থেকে পড়ো: `Shop`-এর কাছে থাকে সব product আর সব order। একটি `Cart` তৈরি হয় অনেকগুলো `CartItem` দিয়ে, আর প্রতিটি `CartItem` একটি `Product`-কে নির্দেশ করে। চেকআউটের সময় `Shop` তোমার `Cart`, **একটি** `DiscountStrategy` আর **একটি** `PaymentMethod` নেয়, তারপর একটি `Order` তৈরি করে, যেটা কার্টের লাইনগুলোর নিজস্ব কপি রেখে দেয়।
>
> নিচের অংশে দুটি "পরিবার" দেখো। বাঁ পাশে interface `DiscountStrategy`, যাকে implement করে দুটি ক্লাস (ডটেড লাইন)। ডান পাশে abstract ক্লাস `PaymentMethod`, যাকে extend করে তিনটি পেমেন্ট ক্লাস (সলিড লাইন)। আর দুটি exception-ই `Exception` থেকে আসে, তাই দুটোই checked।

---

## 5. File-by-file walkthrough

Open each file next to this section. Only the most important lines are shown here; the files themselves are fully commented.

> **বাংলায়:** এই অংশ পড়ার সময় পাশে ফাইলগুলো খুলে রাখো। এখানে শুধু সবচেয়ে গুরুত্বপূর্ণ লাইনগুলো দেখানো হয়েছে; ফাইলগুলোর ভেতরে প্রতিটি অংশে কমেন্ট দেওয়া আছে।

### 5.1 `Category.java`

An **enum** is a type with a fixed set of constant values. Here the shop has exactly four categories, and no code can invent a fifth one by accident.

```java
public enum Category {
    ELECTRONICS("Electronics"),
    FASHION("Fashion"),
    GROCERY("Grocery"),
    BOOKS("Books");

    private final String displayName;

    Category(String displayName) {
        this.displayName = displayName;
    }
```

Each constant is really an object, created once, the first time the enum is used. `ELECTRONICS("Electronics")` calls the enum's constructor, so every category carries a friendly name for printing. Compare with `String category = "Electornics";`: that typo compiles happily and breaks your filters silently. `Category.ELECTORNICS` does not compile at all.

> **বাংলায়:** **Enum** হলো এমন একটি টাইপ, যার মানগুলো আগে থেকে নির্দিষ্ট করা। এই শপে ঠিক চারটি category আছে, আর কোনো কোড ভুল করেও পঞ্চম একটি বানাতে পারবে না। প্রতিটি constant আসলে একটি অবজেক্ট, enum-টা প্রথমবার ব্যবহারের সময় একবারই তৈরি হয়। `ELECTRONICS("Electronics")` লেখা মানে enum-এর কনস্ট্রাক্টর ডাকা হচ্ছে, তাই প্রতিটি category প্রিন্ট করার মতো একটি সুন্দর নাম সাথে রাখে। যদি category-কে `String` হিসেবে রাখতাম, তাহলে `"Electornics"` ভুল বানানটা দিব্যি কম্পাইল হয়ে যেত আর ফিল্টার চুপচাপ ভুল ফল দিত। কিন্তু `Category.ELECTORNICS` লিখলে কোড কম্পাইলই হবে না।

### 5.2 `Product.java`

A product knows its id, name, category, price and stock, and it protects them.

```java
private final String id;            // e.g. "P101" (never changes)
private final Category category;    // an enum value, e.g. Category.BOOKS
private double price;               // can change (sales, price updates)
private int stock;                  // units left in the warehouse
```

`id`, `name` and `category` are `final` because they never change. `price` and `stock` change, but **only through methods** that check the new value:

```java
public void reduceStock(int quantity) throws OutOfStockException {
    if (quantity <= 0) {
        throw new IllegalArgumentException("Quantity must be at least 1.");
    }
    if (quantity > stock) {
        throw new OutOfStockException(name, quantity, stock);
    }
    stock = stock - quantity;
}
```

Notice the two kinds of exception: a quantity of `0` or `-3` is simply **wrong input** (`IllegalArgumentException`, unchecked), while "not enough stock" is a normal **business situation** that the caller must handle (`OutOfStockException`, checked). The constructor also stores ids in one format with `id.trim().toUpperCase()`, so `"p101"` and `"P101"` are the same product.

> **বাংলায়:** একটি product তার id, নাম, category, দাম আর স্টক জানে এবং সেগুলো সুরক্ষিত রাখে। `id`, `name`, `category` কখনো বদলায় না, তাই এগুলো `final`। দাম আর স্টক বদলায়, কিন্তু **শুধু মেথডের মাধ্যমে**, যেখানে নতুন মানটা আগে যাচাই করা হয়।
>
> দুই ধরনের exception খেয়াল করো: পরিমাণ `0` বা `-3` দেওয়া মানে স্রেফ **ভুল ইনপুট**, তাই `IllegalArgumentException` (unchecked)। কিন্তু "স্টকে যথেষ্ট নেই" একটি স্বাভাবিক **ব্যবসায়িক পরিস্থিতি**, যেটা caller-কে অবশ্যই সামলাতে হবে, তাই `OutOfStockException` (checked)। কনস্ট্রাক্টরে `id.trim().toUpperCase()` দিয়ে id সবসময় একই ফরম্যাটে রাখা হয়, ফলে `"p101"` আর `"P101"` একই পণ্য।

### 5.3 `OutOfStockException.java`

```java
public class OutOfStockException extends Exception {

    private final String productName;
    private final int requested;
    private final int available;

    public OutOfStockException(String productName, int requested, int available) {
        super(String.format("Not enough stock for %s: requested %d, available %d.",
                productName, requested, available));
```

`extends Exception` makes it **checked**: any method that calls `addItem()` must either catch it or declare `throws OutOfStockException`. The compiler reminds you, so you cannot forget the "sold out" case. The exception also carries **data** (`getAvailable()`), which `Main` uses to say "You can add at most 2." (The `serialVersionUID` line in the file only silences a compiler warning; you can ignore it.)

> **বাংলায়:** `extends Exception` লেখার ফলে এটা **checked** exception: যে মেথড `addItem()` ডাকে, তাকে হয় এটা catch করতে হবে, নয়তো `throws OutOfStockException` ঘোষণা করতে হবে। কম্পাইলার নিজেই মনে করিয়ে দেয়, তাই "স্টক শেষ" পরিস্থিতিটা ভুলে যাওয়ার সুযোগ নেই। এই exception সাথে কিছু **তথ্যও** বহন করে (`getAvailable()`), যেটা দিয়ে `Main` বলতে পারে "You can add at most 2."। ফাইলের `serialVersionUID` লাইনটা শুধু একটা compiler warning বন্ধ রাখে, আপাতত এটা নিয়ে ভাবার দরকার নেই।

### 5.4 `CartItem.java`

One line of the cart: **which** product and **how many**.

```java
private final Product product;   // HAS-A: a cart item has a product
private int quantity;

public double getSubtotal() {
    return product.getPrice() * quantity;
}
```

The subtotal is **calculated**, not stored. If it were a field, we would have to remember to update it every time the quantity changed, and one day we would forget. `setQuantity()` refuses `0` and negative numbers, so a line can never hold "0 earbuds".

> **বাংলায়:** কার্টের একটি লাইন: **কোন** পণ্য আর **কয়টা**। Subtotal কোনো field-এ রাখা হয় না, প্রতিবার **হিসাব** করা হয়। যদি field-এ রাখতাম, তাহলে quantity বদলালেই সেটা আপডেট করার কথা মনে রাখতে হতো, আর কোনো একদিন ঠিকই ভুলে যেতাম। `setQuantity()` শূন্য বা ঋণাত্মক সংখ্যা নেয় না, তাই কোনো লাইনে কখনো "0টা earbuds" থাকতে পারে না।

### 5.5 `Cart.java`

The cart stores its lines in a `LinkedHashMap` whose key is the product id.

```java
private final Map<String, CartItem> items = new LinkedHashMap<>();
```

A map lets us find "is P101 already in the cart?" instantly, and the **Linked** version remembers the order in which items were added, so the cart always prints in the same order. The most interesting method is `addItem()`:

```java
CartItem existing = items.get(product.getId());
int alreadyInCart = (existing == null) ? 0 : existing.getQuantity();
int wanted = alreadyInCart + quantity;

if (wanted > product.getStock()) {
    throw new OutOfStockException(product.getName(), wanted, product.getStock());
}

if (existing == null) {
    items.put(product.getId(), new CartItem(product, quantity));   // new line
} else {
    existing.setQuantity(wanted);                                  // same line, more units
}
```

The stock check uses `wanted` (what is **already** in the cart + the new units), not just the new units. Otherwise a customer could add 2 smart watches, then 2 more, then 2 more, even though only 2 exist. Adding the same product again increases the quantity instead of creating a second line.

```java
public List<CartItem> getItems() {
    return List.copyOf(items.values());
}

public double getSubtotal() {
    return items.values().stream()
            .mapToDouble(CartItem::getSubtotal)
            .sum();
}
```

`getItems()` returns a **read-only copy**, so outside code can look at the lines but cannot secretly add or delete them (encapsulation for collections). `getSubtotal()` is a stream: turn every line into its subtotal, then add them up. `CartItem::getSubtotal` is a method reference, a short way to write the lambda `item -> item.getSubtotal()`.

> **বাংলায়:** কার্ট তার লাইনগুলো একটি `LinkedHashMap`-এ রাখে, যার key হলো product id। Map থাকায় "P101 কি আগে থেকেই কার্টে আছে?" প্রশ্নের উত্তর সাথে সাথে পাওয়া যায়, আর **Linked** সংস্করণ মনে রাখে কোন ক্রমে পণ্য যোগ হয়েছিল, তাই কার্ট সবসময় একই ক্রমে প্রিন্ট হয়।
>
> `addItem()`-এ স্টক যাচাই হয় `wanted` দিয়ে, অর্থাৎ কার্টে **আগে থেকে যা আছে** তার সাথে নতুন সংখ্যা যোগ করে। শুধু নতুন সংখ্যা দেখলে একজন কাস্টমার স্টকে মাত্র ২টা স্মার্টওয়াচ থাকলেও ২টা, তারপর আরও ২টা, তারপর আরও ২টা যোগ করে ফেলতে পারত। একই পণ্য আবার যোগ করলে নতুন লাইন তৈরি হয় না, আগের লাইনের পরিমাণ বাড়ে।
>
> `getItems()` একটি **read-only কপি** ফেরত দেয়, ফলে বাইরের কোড লাইনগুলো দেখতে পারে কিন্তু গোপনে যোগ বা মুছতে পারে না; এটা collection-এর জন্য encapsulation। `getSubtotal()` একটি stream: প্রতিটি লাইনকে তার subtotal-এ রূপান্তর করো, তারপর সব যোগ করো। `CartItem::getSubtotal` হলো method reference, lambda `item -> item.getSubtotal()`-এর ছোট রূপ।

### 5.6 `DiscountStrategy.java`

This interface is the heart of the **Strategy pattern**.

```java
public interface DiscountStrategy {

    double calculateDiscount(Cart cart);

    default String getDescription() {
        return "Special offer";
    }
}
```

Every discount rule is a separate class with the same method `calculateDiscount(Cart)`. The checkout code only knows "I have *some* strategy" and calls that method. Tomorrow's "Puja offer" or "11.11 sale" is just a new class; `Shop.checkout()` is never touched. Because the interface has only **one abstract** method (`getDescription()` is a `default` method with a body), it is a *functional interface*, so a lambda can be a strategy too: `cart -> 100` means "Tk 100 off any cart".

> **বাংলায়:** এই interface-টাই **Strategy pattern**-এর মূল। প্রতিটি ডিসকাউন্টের নিয়ম আলাদা একটি ক্লাস, কিন্তু সবার মেথড একই: `calculateDiscount(Cart)`। চেকআউটের কোড শুধু জানে "আমার কাছে *কোনো একটা* strategy আছে", আর সেই মেথড ডাকে। কাল যদি "পূজার অফার" বা "11.11 সেল" আসে, শুধু একটি নতুন ক্লাস লিখলেই হবে; `Shop.checkout()`-এ হাত দিতে হবে না। Interface-এ মাত্র **একটি abstract** মেথড আছে (`getDescription()` হলো `default` মেথড, যার নিজস্ব body আছে), তাই এটা *functional interface*, আর সেজন্য একটি lambda-ও strategy হতে পারে: `cart -> 100` মানে "যেকোনো কার্টে Tk 100 ছাড়"।

### 5.7 `PercentageDiscount.java`

```java
@Override
public double calculateDiscount(Cart cart) {
    double discount = cart.getSubtotal() * percent / 100;
    return Math.min(discount, maxDiscount);   // never more than the cap
}
```

"10% off, max Tk 500": real shops put a cap on percentage offers so that a Tk 1,00,000 order doesn't get Tk 10,000 off. `Math.min()` picks the smaller of the two numbers. The offer name, percent and cap are passed to the constructor, so the same class can create an Eid sale, a Pohela Boishakh sale, and so on.

> **বাংলায়:** "10% ছাড়, সর্বোচ্চ Tk 500": বাস্তবের শপগুলো শতাংশ-ছাড়ে একটা সীমা রাখে, যাতে Tk 1,00,000-এর অর্ডারে Tk 10,000 ছাড় না চলে যায়। `Math.min()` দুটি সংখ্যার মধ্যে ছোটটা বেছে নেয়। অফারের নাম, শতাংশ আর সীমা কনস্ট্রাক্টরে দেওয়া হয়, তাই একই ক্লাস দিয়েই Eid sale, পহেলা বৈশাখের sale ইত্যাদি সব বানানো যায়।

### 5.8 `FlatDiscount.java`

```java
@Override
public double calculateDiscount(Cart cart) {
    if (cart.getSubtotal() >= minimumSpend) {
        return amountOff;
    }
    return 0;   // offer does not apply: spend more!
}
```

A completely different rule, behind exactly the same method. Returning `0` when the offer does not apply is part of the contract: the strategy never throws just because a cart is too small.

> **বাংলায়:** সম্পূর্ণ আলাদা একটি নিয়ম, কিন্তু মেথড হুবহু একই। অফার প্রযোজ্য না হলে `0` ফেরত দেওয়া এই চুক্তিরই অংশ: কার্ট ছোট বলে strategy কখনো exception ছোড়ে না, শুধু ছাড় শূন্য হয়।

### 5.9 `PaymentMethod.java`

```java
public abstract class PaymentMethod {

    public abstract String getName();

    public abstract String pay(double amount) throws PaymentFailedException;

    public boolean isPrepaid() {
        return true;
    }

    protected void checkAmount(double amount) { ... }

    protected static boolean isDigits(String text, int length) { ... }
}
```

`abstract` means nobody can write `new PaymentMethod()`: only concrete children exist. The two `abstract` methods are a promise: every child **must** say what it is called and how it takes money. `isPrepaid()` is a normal method with a default answer that only `CashOnDelivery` overrides. Why an abstract **class** here, but an **interface** for discounts? Because the payment children **share real code** (`checkAmount()`, `isDigits()`), and only a class can hold shared code and fields. `protected` means "visible to the children" (and, in Java, to classes in the same package).

> **বাংলায়:** `abstract` মানে কেউ `new PaymentMethod()` লিখতে পারবে না, শুধু concrete child ক্লাসগুলোর অবজেক্ট তৈরি হবে। দুটি `abstract` মেথড হলো একটি প্রতিশ্রুতি: প্রতিটি child-কে **অবশ্যই** বলতে হবে তার নাম কী আর সে কীভাবে টাকা নেয়। `isPrepaid()` একটি সাধারণ মেথড, যার একটি default উত্তর আছে; শুধু `CashOnDelivery` এটাকে override করে।
>
> এখানে abstract **ক্লাস** কেন, আর ডিসকাউন্টের বেলায় **interface** কেন? কারণ পেমেন্টের child ক্লাসগুলো **আসল কোড শেয়ার করে** (`checkAmount()`, `isDigits()`), আর শেয়ার করা কোড ও field রাখা যায় শুধু ক্লাসে। `protected` মানে "child ক্লাসগুলো দেখতে পাবে" (জাভাতে একই package-এর ক্লাসগুলোও দেখতে পায়)।

### 5.10 `CardPayment.java`

```java
String digits = (cardNumber == null) ? "" : cardNumber.replace(" ", "").replace("-", "");
if (!isDigits(digits, 16)) {
    throw new IllegalArgumentException("Card number must have exactly 16 digits.");
}
...
public String getMaskedNumber() {
    return "**** **** **** " + cardNumber.substring(12);
}
```

People type card numbers with spaces or dashes, so `replace()` removes them before checking. `isDigits()` comes from the parent class. The full number stays in a `private` field and only the masked form (`**** **** **** 1111`) is ever printed: encapsulation protecting real money. `pay()` here has no `throws` clause, because a valid card always succeeds in this demo; an overriding method is allowed to throw **fewer** checked exceptions than the parent.

> **বাংলায়:** মানুষ কার্ড নম্বর স্পেস বা ড্যাশ দিয়ে লেখে, তাই যাচাইয়ের আগে `replace()` দিয়ে সেগুলো সরিয়ে ফেলা হয়। `isDigits()` এসেছে parent ক্লাস থেকে। পুরো নম্বরটা একটি `private` field-এ থাকে, আর প্রিন্ট হয় শুধু লুকানো রূপটা (`**** **** **** 1111`): এখানে encapsulation আসল টাকার নিরাপত্তা দিচ্ছে। এই ক্লাসের `pay()`-এ `throws` নেই, কারণ এই ডেমোতে বৈধ কার্ড সবসময় সফল হয়; override করা মেথড parent-এর চেয়ে **কম** checked exception ছুড়তে পারে।

### 5.11 `BkashPayment.java`

```java
if (!isDigits(number, 11) || !number.startsWith("01")) {
    throw new IllegalArgumentException("A bKash number must have 11 digits and start with 01.");
}
...
@Override
public String pay(double amount) throws PaymentFailedException {
    checkAmount(amount);
    if (amount > walletBalance) {
        throw new PaymentFailedException(String.format(
                "bKash balance too low: need Tk %,.2f, wallet has Tk %,.2f.", amount, walletBalance));
    }
    walletBalance = walletBalance - amount;
```

Two different failures, two different exceptions. A wrong **number** is caught in the constructor (`IllegalArgumentException`): the object is never created. A low **balance** is only known at payment time, so `pay()` throws the checked `PaymentFailedException`. The wallet balance is simulated so you can see a payment fail.

> **বাংলায়:** দুই ধরনের ব্যর্থতা, দুই ধরনের exception। ভুল **নম্বর** কনস্ট্রাক্টরেই ধরা পড়ে (`IllegalArgumentException`), ফলে অবজেক্টটাই তৈরি হয় না। কিন্তু ব্যালেন্স কম কিনা, সেটা জানা যায় শুধু পেমেন্টের সময়, তাই `pay()` checked `PaymentFailedException` ছোড়ে। Wallet-এর ব্যালেন্সটা এখানে কাল্পনিক, যাতে তুমি একটি পেমেন্ট ব্যর্থ হতে দেখতে পারো।

### 5.12 `CashOnDelivery.java`

```java
public static final double MAX_ORDER_AMOUNT = 10000.0;
...
@Override
public boolean isPrepaid() {
    return false;
}
```

`static final` makes the limit one fixed value shared by all COD objects. Overriding `isPrepaid()` is a small but real piece of polymorphism: `Order` calls `payment.isPrepaid()` without knowing the type, and gets `false` only for COD, which is why the order status becomes `PAY ON DELIVERY`.

> **বাংলায়:** `static final` হওয়ায় সীমাটা একটি নির্দিষ্ট মান, যা সব COD অবজেক্ট শেয়ার করে। `isPrepaid()` override করা ছোট হলেও আসল polymorphism: `Order` টাইপ না জেনেই `payment.isPrepaid()` ডাকে, আর শুধু COD-এর বেলায় `false` পায়; সেজন্যই অর্ডারের status হয় `PAY ON DELIVERY`।

### 5.13 `PaymentFailedException.java`

A short checked exception with only a message. It exists so that `Shop.checkout()` can say clearly in its signature: "I might fail because of **stock**, or because of **payment**", and the caller can react differently to each one (for example, try another payment method, as `Main` section 9 does).

> **বাংলায়:** শুধু একটি message-সহ ছোট একটি checked exception। এর কাজ হলো `Shop.checkout()`-এর signature-এ পরিষ্কারভাবে বলে দেওয়া: "আমি **স্টকের** কারণে ব্যর্থ হতে পারি, অথবা **পেমেন্টের** কারণে"। তখন caller দুটির জন্য আলাদা ব্যবস্থা নিতে পারে, যেমন `Main`-এর ৯ নম্বর অংশে অন্য পেমেন্ট পদ্ধতি দিয়ে আবার চেষ্টা করা হয়েছে।

### 5.14 `Order.java`

```java
private static int nextOrderNumber = 1001;
...
this.orderId = "ORD-" + nextOrderNumber;
nextOrderNumber++;
this.items = copyItems(cart.getItems());   // later cart changes cannot touch this order
this.subtotal = cart.getSubtotal();
```

`nextOrderNumber` is `static`: there is **one** counter for the whole class, not one per order, so every new order gets the next number. All fields are `final`: a placed order is a historical record and must never change. The order also **copies** the cart lines, because the cart is cleared right after checkout and may be reused. `getTotal()` is calculated as `subtotal - discount + deliveryCharge`, and `getStatus()` turns the `prepaid` flag into `PAID` or `PAY ON DELIVERY`.

> **বাংলায়:** `nextOrderNumber` হলো `static`: পুরো ক্লাসের জন্য **একটিই** কাউন্টার, প্রতিটি অর্ডারের জন্য আলাদা নয়; তাই প্রতিটি নতুন অর্ডার পরের নম্বরটা পায়। সব field `final`, কারণ একবার অর্ডার হয়ে গেলে সেটা ইতিহাসের রেকর্ড, আর কখনো বদলানো উচিত নয়। অর্ডার কার্টের লাইনগুলোর **কপি** রাখে, কারণ চেকআউটের পরপরই কার্ট খালি হয়ে যায় এবং আবার ব্যবহার হতে পারে। `getTotal()` হিসাব হয় `subtotal - discount + deliveryCharge` দিয়ে, আর `getStatus()` `prepaid` flag দেখে `PAID` বা `PAY ON DELIVERY` বলে দেয়।

### 5.15 `Shop.java`

The service class: it owns the catalogue and the order history and runs the checkout. The checkout method is the most important code in the project, and the **order of its steps** is the lesson:

```java
public Order checkout(Cart cart, DiscountStrategy offer, PaymentMethod payment)
        throws OutOfStockException, PaymentFailedException {
    ...
    // Step 1: check the stock AGAIN
    for (CartItem item : cart.getItems()) { ... throw new OutOfStockException(...) ... }

    // Step 2: the money
    double subtotal = cart.getSubtotal();
    double discount = offer.calculateDiscount(cart);
    discount = Math.max(0, Math.min(discount, subtotal));
    double delivery = calculateDeliveryCharge(subtotal - discount);
    double total = subtotal - discount + delivery;

    // Step 3: take the payment
    String paymentMessage = payment.pay(total);

    // Step 4: payment succeeded, so now take the units out of the warehouse
    for (CartItem item : cart.getItems()) {
        item.getProduct().reduceStock(item.getQuantity());
    }

    // Step 5: record the order, then empty the cart
    Order order = new Order(cart, discount, offer.getDescription(), delivery, payment, paymentMessage);
    orders.add(order);
    cart.clear();
    return order;
}
```

If `pay()` throws, Java leaves the method immediately, so steps 4 and 5 never run: no stock is lost and the cart is still full. If we reduced the stock **before** paying, every failed payment would make products disappear from the warehouse. `offer.calculateDiscount(cart)` and `payment.pay(total)` are the two polymorphic calls: the shop does not know or care which strategy or payment method it received. `Math.max(0, Math.min(discount, subtotal))` keeps the discount between 0 and the subtotal, so even a buggy strategy cannot produce a negative total.

```java
public static final DiscountStrategy NO_DISCOUNT = cart -> 0.0;

public Order checkout(Cart cart, PaymentMethod payment)
        throws OutOfStockException, PaymentFailedException {
    return checkout(cart, NO_DISCOUNT, payment);
}
```

**Overloading**: a second `checkout` with fewer parameters, for when there is no offer. It simply calls the full version with the "no discount" strategy, written as a lambda. The other methods (`getProductsByCategory`, `searchByName`, `getProductsSortedByPrice`, `getTotalSales`, `getCashToCollect`) are short stream pipelines: `filter` keeps some items, `sorted` with a `Comparator` orders them, `mapToDouble(...).sum()` adds numbers up.

> **বাংলায়:** এটা service ক্লাস: catalogue আর অর্ডারের ইতিহাস এর কাছে থাকে, আর চেকআউটও এটাই চালায়। পুরো প্রজেক্টের সবচেয়ে গুরুত্বপূর্ণ কোড হলো `checkout()`, আর এর **ধাপগুলোর ক্রমটাই** আসল শিক্ষা। প্রথমে স্টক আবার যাচাই, তারপর টাকার হিসাব, তারপর পেমেন্ট, পেমেন্ট সফল হলে তবেই স্টক কমানো, আর সবশেষে অর্ডার রেকর্ড করে কার্ট খালি করা।
>
> `pay()` যদি exception ছোড়ে, জাভা সাথে সাথে মেথড থেকে বেরিয়ে যায়, ফলে ধাপ ৪ আর ৫ আর চলেই না: স্টক হারায় না, কার্টও ভরা থাকে। যদি পেমেন্টের **আগে** স্টক কমাতাম, তাহলে প্রতিটি ব্যর্থ পেমেন্টে গুদাম থেকে পণ্য "উধাও" হয়ে যেত। `offer.calculateDiscount(cart)` আর `payment.pay(total)` হলো দুটি polymorphic call: শপ জানেও না, জানার দরকারও নেই, কোন strategy বা কোন পেমেন্ট পদ্ধতি এসেছে। `Math.max(0, Math.min(discount, subtotal))` ছাড়কে 0 আর subtotal-এর মধ্যে রাখে, তাই ভুলভাল কোনো strategy-ও মোট টাকা ঋণাত্মক বানাতে পারবে না।
>
> দ্বিতীয় `checkout`-টা হলো **overloading**: একই নাম, কম parameter, যখন কোনো অফার নেই। এটা শুধু lambda দিয়ে লেখা "no discount" strategy নিয়ে পূর্ণ সংস্করণটাকে ডাকে। বাকি মেথডগুলো ছোট ছোট stream: `filter` কিছু জিনিস রাখে, `Comparator`-সহ `sorted` সাজায়, আর `mapToDouble(...).sum()` সংখ্যাগুলো যোগ করে।

### 5.16 `Main.java`

A scripted tour of the whole system in 12 numbered sections, with fixed data and no input, so the output is identical on every run. It is also a catalogue of **how to call** each class correctly. Two patterns are worth copying:

```java
try {
    rahimCart.addItem(shop.findProduct("P103"), 3);   // only 2 smart watches in stock
    System.out.println("[OK] Added 3 smart watches.");
} catch (OutOfStockException e) {
    System.out.println("[ERROR] " + e.getMessage());
    System.out.println("        You can add at most " + e.getAvailable() + ".");
}
```

```java
PaymentMethod[] attempts = { robinCod, rahimBkash, robinCard };     // tried in this order
for (PaymentMethod attempt : attempts) {
    try {
        Order order = shop.checkout(robinCart, flat200, attempt);
        ...
        break;   // paid: stop trying other methods
    } catch (PaymentFailedException e) { ... }
```

The first shows a checked exception being handled and its extra data used. The second is polymorphism in a loop: an array of the **parent** type holds three different children, and the same `checkout` call is tried with each until one works.

> **বাংলায়:** পুরো সিস্টেমের একটি স্ক্রিপ্ট করা ভ্রমণ, ১২টি নম্বর দেওয়া অংশে। ডেটা নির্দিষ্ট আর কোনো ইনপুট লাগে না, তাই প্রতিবার আউটপুট হুবহু একই আসে। প্রতিটি ক্লাস কীভাবে সঠিকভাবে ব্যবহার করতে হয়, `Main` তারও একটি নমুনা। প্রথম অংশে দেখো একটি checked exception কীভাবে ধরা হচ্ছে এবং তার বাড়তি তথ্য (`getAvailable()`) কাজে লাগানো হচ্ছে। দ্বিতীয় অংশে loop-এর ভেতরে polymorphism: **parent** টাইপের একটি array-তে তিনটি আলাদা child আছে, আর একই `checkout` call একে একে প্রত্যেকটি দিয়ে চেষ্টা করা হচ্ছে, যতক্ষণ না একটা সফল হয়।

### 5.17 `Practice.java`

An interactive shop. It uses the same classes as `Main`, plus safe input helpers:

```java
private static String readLine(String prompt) {
    System.out.print(prompt);
    if (!scanner.hasNextLine()) {
        System.out.println();
        System.out.println("No more input. Goodbye!");
        System.exit(0);
    }
    return scanner.nextLine();
}

private static int readInt(String prompt) {
    while (true) {
        String text = readLine(prompt).trim();
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] '" + text + "' is not a whole number. Try again.");
        }
    }
}
```

Every input is read as a whole line with `nextLine()` and converted afterwards, so typing `two` instead of `2` shows a friendly message instead of crashing, and the classic `nextInt()`/`nextLine()` mix-up never happens. If the input ends (for example when it is piped from a file), the program says goodbye instead of throwing `NoSuchElementException`. In `checkout()`, the chosen payment is stored in a variable of the **parent** type, `PaymentMethod payment`, and the line `if (payment instanceof BkashPayment bkash)` uses **pattern matching**: it checks the type and, if it matches, gives you a ready-to-use `BkashPayment` variable called `bkash` in one step.

> **বাংলায়:** একটি ইন্টারঅ্যাক্টিভ শপ। এটা `Main`-এর মতো একই ক্লাসগুলো ব্যবহার করে, সাথে কিছু নিরাপদ ইনপুট helper মেথড আছে। প্রতিটি ইনপুট `nextLine()` দিয়ে পুরো লাইন হিসেবে পড়া হয়, তারপর সংখ্যায় রূপান্তর করা হয়; তাই `2`-এর জায়গায় `two` লিখলে প্রোগ্রাম ক্র্যাশ না করে ভদ্রভাবে আবার জিজ্ঞেস করে, আর `nextInt()`/`nextLine()` মিশিয়ে ফেলার পরিচিত সমস্যাটাও হয় না। ইনপুট শেষ হয়ে গেলে (যেমন ফাইল থেকে pipe করে দিলে) প্রোগ্রাম `NoSuchElementException` না ছুড়ে বিদায় জানিয়ে বন্ধ হয়।
>
> `checkout()`-এ বেছে নেওয়া পেমেন্টটা রাখা হয় **parent** টাইপের ভেরিয়েবলে, `PaymentMethod payment`। আর `if (payment instanceof BkashPayment bkash)` লাইনটা হলো **pattern matching**: এটা টাইপ যাচাই করে, আর মিললে এক ধাপেই `bkash` নামে ব্যবহারের জন্য তৈরি একটি `BkashPayment` ভেরিয়েবল দিয়ে দেয়।

---

## 6. How to run

All the classes are in this one folder, so you only run the file that has `main`. Java 22+ finds and compiles the other `.java` files (`Cart.java`, `Shop.java`, …) automatically.

```bash
cd "/home/saimon/Java Programming/OOP by Java/07-Projects/03-E-Commerce-Cart"

java Main.java        # the scripted demo
java Practice.java    # the interactive shop
```

If you prefer the classic two steps, compile everything into a separate `out` folder so no `.class` files clutter the project:

```bash
javac -d out *.java   # compile all files into ./out
java -cp out Main     # run the compiled Main class
rm -r out             # tidy up afterwards
```

**In VS Code:** open `Main.java` or `Practice.java` and click the small **Run** link above `public static void main`.

> **বাংলায়:** সব ক্লাস একই ফোল্ডারে আছে, তাই শুধু যে ফাইলে `main` আছে সেটা রান করলেই হবে; Java 22+ বাকি `.java` ফাইলগুলো (`Cart.java`, `Shop.java` …) নিজেই খুঁজে কম্পাইল করে নেয়। ফোল্ডারের নামে স্পেস আছে, তাই `cd`-এর পথটা কোটেশনের ভেতরে লেখো। পুরোনো নিয়মে দুই ধাপে চালাতে চাইলে সব ফাইল আলাদা একটি `out` ফোল্ডারে কম্পাইল করো, যাতে প্রজেক্ট ফোল্ডারে `.class` ফাইল জমে না যায়, আর কাজ শেষে `out` মুছে ফেলো। VS Code-এ `main` মেথডের ওপরে **Run** লেখায় ক্লিক করলেও চলবে।

---

## 7. Sample output of `Main.java`

This is the exact output of `java Main.java`:

```
Welcome to Java Bazaar!

=== 1. Product catalogue ===
  P101  Wireless Earbuds          Electronics  Tk   2,500.00  stock: 10
  P102  Power Bank 10000mAh       Electronics  Tk   1,800.00  stock: 5
  P103  Smart Watch               Electronics  Tk   4,500.00  stock: 2
  P201  Cotton Panjabi            Fashion      Tk   1,650.00  stock: 8
  P202  Jamdani Saree             Fashion      Tk   6,500.00  stock: 3
  P301  Miniket Rice 5kg          Grocery      Tk     420.00  stock: 50
  P302  Mustard Oil 1L            Grocery      Tk     290.00  stock: 40
  P401  Java OOP Made Easy        Books        Tk     750.00  stock: 6
  P402  Data Structures Guide     Books        Tk     550.00  stock: 4

=== 2. Browsing the shop ===
Category Electronics:
  P101  Wireless Earbuds          Electronics  Tk   2,500.00  stock: 10
  P102  Power Bank 10000mAh       Electronics  Tk   1,800.00  stock: 5
  P103  Smart Watch               Electronics  Tk   4,500.00  stock: 2
Search "OIL" (case-insensitive):
  P302  Mustard Oil 1L            Grocery      Tk     290.00  stock: 40
Three cheapest products:
  P302  Mustard Oil 1L            Grocery      Tk     290.00  stock: 40
  P301  Miniket Rice 5kg          Grocery      Tk     420.00  stock: 50
  P402  Data Structures Guide     Books        Tk     550.00  stock: 4

=== 3. Filling Rahim's cart ===
[OK] Added earbuds, rice x2, panjabi, then rice x1 again.
Cart of Rahim Uddin:
  P101  Wireless Earbuds            1 x Tk  2,500.00 = Tk   2,500.00
  P301  Miniket Rice 5kg            3 x Tk    420.00 = Tk   1,260.00
  P201  Cotton Panjabi              1 x Tk  1,650.00 = Tk   1,650.00
  Items: 5   Subtotal: Tk 5,410.00

=== 4. Stock validation (exceptions) ===
[ERROR] Not enough stock for Smart Watch: requested 3, available 2.
        You can add at most 2.
[ERROR] Quantity must be at least 1.
[ERROR] No product with id P999.

=== 5. Updating the cart ===
[OK] Rice changed to 2, panjabi removed, 2 Java books added.
Cart of Rahim Uddin:
  P101  Wireless Earbuds            1 x Tk  2,500.00 = Tk   2,500.00
  P301  Miniket Rice 5kg            2 x Tk    420.00 = Tk     840.00
  P401  Java OOP Made Easy          2 x Tk    750.00 = Tk   1,500.00
  Items: 5   Subtotal: Tk 4,840.00

=== 6. Comparing discount offers (Strategy pattern) ===
Eid Sale: 10% off, max Tk 500.00               -> discount Tk   484.00
Tk 200.00 off on orders of Tk 2,000.00 or more -> discount Tk   200.00
Special offer                                  -> discount Tk   100.00

=== 7. Payment methods (polymorphism) ===
bKash 017*****678         (pay now)
Card **** **** **** 1111  (pay now)
Cash on Delivery          (pay at the door)
[ERROR] A bKash number must have 11 digits and start with 01.

=== 8. Checkout: Rahim pays by bKash with the Eid offer ===
[OK] Order placed.
------------------------------------------------------------------
Order ORD-1001   Customer: Rahim Uddin
  P101  Wireless Earbuds            1 x Tk  2,500.00 = Tk   2,500.00
  P301  Miniket Rice 5kg            2 x Tk    420.00 = Tk     840.00
  P401  Java OOP Made Easy          2 x Tk    750.00 = Tk   1,500.00
  Subtotal :  Tk   4,840.00
  Discount : -Tk     484.00  (Eid Sale: 10% off, max Tk 500.00)
  Delivery :  Tk      60.00
  TOTAL    :  Tk   4,416.00
  Payment  :  bKash 017*****678  [PAID]
  Note     :  Tk 4,416.00 paid from bKash 017*****678. Wallet balance left: Tk 1,584.00.
------------------------------------------------------------------
Cart of Rahim Uddin:
  (empty)

=== 9. Checkout: failed payments leave everything unchanged ===
Cart of Sabbir Hossain Robin:
  P202  Jamdani Saree               2 x Tk  6,500.00 = Tk  13,000.00
  P201  Cotton Panjabi              1 x Tk  1,650.00 = Tk   1,650.00
  Items: 3   Subtotal: Tk 14,650.00
[ERROR] Cash on Delivery: Only orders up to Tk 10,000.00 can be paid in cash. Please pay by card or bKash.
        Saree stock is still 3, cart still has 3 items.
[ERROR] bKash 017*****678: bKash balance too low: need Tk 14,450.00, wallet has Tk 1,584.00.
        Saree stock is still 3, cart still has 3 items.
[OK] Paid with Card **** **** **** 1111.
------------------------------------------------------------------
Order ORD-1002   Customer: Sabbir Hossain Robin
  P202  Jamdani Saree               2 x Tk  6,500.00 = Tk  13,000.00
  P201  Cotton Panjabi              1 x Tk  1,650.00 = Tk   1,650.00
  Subtotal :  Tk  14,650.00
  Discount : -Tk     200.00  (Tk 200.00 off on orders of Tk 2,000.00 or more)
  Delivery :  free
  TOTAL    :  Tk  14,450.00
  Payment  :  Card **** **** **** 1111  [PAID]
  Note     :  Tk 14,450.00 charged to Sabbir Hossain Robin's card **** **** **** 1111.
------------------------------------------------------------------

=== 10. Two customers, two smart watches left ===
[OK] Karim has 2 watches in his cart, Sadia has 1.
[OK] Karim checked out first.
------------------------------------------------------------------
Order ORD-1003   Customer: Karim Traders
  P103  Smart Watch                 2 x Tk  4,500.00 = Tk   9,000.00
  Subtotal :  Tk   9,000.00
  Discount :  none
  Delivery :  free
  TOTAL    :  Tk   9,000.00
  Payment  :  Cash on Delivery  [PAY ON DELIVERY]
  Note     :  Please pay Tk 9,000.00 in cash at: House 12, Road 5, Dhanmondi, Dhaka.
------------------------------------------------------------------
[ERROR] Sadia's checkout: Not enough stock for Smart Watch: requested 1, available 0.

=== 11. Price change and restock ===
Smart Watch in stock? false
[OK] Power bank now Tk 1,500.00; 5 smart watches restocked.
[ERROR] Price must be greater than 0.
  P101  Wireless Earbuds          Electronics  Tk   2,500.00  stock: 9
  P102  Power Bank 10000mAh       Electronics  Tk   1,500.00  stock: 5
  P103  Smart Watch               Electronics  Tk   4,500.00  stock: 5

=== 12. Order history and sales summary ===
ORD-1001  Rahim Uddin             5 items  Tk   4,416.00  PAID
ORD-1002  Sabbir Hossain Robin    3 items  Tk  14,450.00  PAID
ORD-1003  Karim Traders           2 items  Tk   9,000.00  PAY ON DELIVERY
Orders placed   : 3
Total sales     : Tk 27,866.00
Cash to collect : Tk 9,000.00
```

**Things to notice:**

- **Section 3:** adding rice twice gives **one** line with quantity 3, not two lines.
- **Section 4:** the out-of-stock message comes from the exception, and `e.getAvailable()` tells the customer the maximum.
- **Section 6:** the same cart, three strategies, three different discounts. The lambda strategy prints the default description `Special offer`.
- **Section 8:** subtotal 4,840 − 10% (484, below the Tk 500 cap) = 4,356, below Tk 5,000, so Tk 60 delivery is added: **4,416**.
- **Section 9:** COD and bKash both fail, and after each failure the saree stock is still 3 and the cart still has 3 items. Then the card works; the total (14,450) is above Tk 5,000, so delivery is free.
- **Section 10:** both carts were valid when the watches were added, but Karim paid first. Sadia's checkout fails at the **re-check**: requested 1, available 0.
- **Section 12:** `Total sales` adds up all three orders, `Cash to collect` only the COD order.

> **বাংলায়:** ওপরের আউটপুট `java Main.java` চালানোর হুবহু ফল। যা খেয়াল করবে: ৩ নম্বর অংশে চাল দুইবার যোগ করায় দুটি লাইন হয়নি, **একটি** লাইনে পরিমাণ 3 হয়েছে। ৪ নম্বরে স্টক শেষের বার্তা এসেছে exception থেকে, আর `e.getAvailable()` বলে দিচ্ছে সর্বোচ্চ কয়টা নেওয়া যাবে। ৬ নম্বরে একই কার্টে তিনটি strategy তিন রকম ছাড় দিচ্ছে; lambda strategy-র বর্ণনা হিসেবে default লেখা `Special offer` এসেছে।
>
> ৮ নম্বরে হিসাবটা মিলিয়ে দেখো: 4,840 থেকে 10% (484, যা Tk 500 সীমার নিচে) বাদ দিলে 4,356; এটা Tk 5,000-এর কম, তাই Tk 60 ডেলিভারি যোগ হয়ে মোট **4,416**। ৯ নম্বরে COD আর bKash দুটোই ব্যর্থ হয়, আর প্রতিবার দেখা যায় শাড়ির স্টক এখনো 3, কার্টেও 3টি আইটেম; তারপর কার্ডে পেমেন্ট সফল হয়। ১০ নম্বরে দুটি কার্টই পণ্য যোগ করার সময় বৈধ ছিল, কিন্তু Karim আগে পেমেন্ট করেছে, তাই Sadia-র চেকআউট **পুনরায় যাচাইয়ের** সময় ব্যর্থ হয়েছে। ১২ নম্বরে `Total sales` তিনটি অর্ডারই যোগ করে, আর `Cash to collect` শুধু COD অর্ডারটা।

---

## 8. Sample session of `Practice.java`

When you run `java Practice.java` yourself and type the answers, each answer appears right after its prompt. For this README the answers were **piped** in with `printf` (each `\n` is one press of Enter), so the typed text itself does **not** appear in the output below, only the program's replies:

```bash
printf 'Rahim Uddin\n2\nabc\n9\n4\n4\np401\ntwo\n2\n4\nP103\n3\n4\nP103\n1\n5\nP401\n1\n8\n3\n2\n01712345678\n8\n3\n1\nRahim Uddin\n4111 1111 1111 1111\n9\nx\n0\n' | java Practice.java
```

What was typed, in order: name `Rahim Uddin` → `2` (by category) → `abc` (not a number) → `9` (out of range) → `4` (Books) → `4` (add) `p401` × `two` (not a number) then `2` → `4` (add) `P103` × `3` (too many) → `4` (add) `P103` × `1` → `5` (change quantity) `P401` to `1` → `8` (checkout) offer `3`, bKash `01712345678` (balance too low) → `8` again, offer `3`, card → `9` (orders) → `x` (not an option) → `0` (exit).

```
===== Welcome to Java Bazaar =====
Your name: 
----- Menu (cart: 0 items) -----
1. All products   2. By category   3. Search      4. Add to cart
5. Change qty     6. Remove item   7. View cart   8. Checkout
9. My orders      0. Exit
Choose an option: 
1. Electronics
2. Fashion
3. Grocery
4. Books
Category number: [ERROR] 'abc' is not a whole number. Try again.
Category number: [ERROR] Please choose a number from 1 to 4.
Category number:   P401  Java OOP Made Easy        Books        Tk     750.00  stock: 6
  P402  Data Structures Guide     Books        Tk     550.00  stock: 4

----- Menu (cart: 0 items) -----
1. All products   2. By category   3. Search      4. Add to cart
5. Change qty     6. Remove item   7. View cart   8. Checkout
9. My orders      0. Exit
Choose an option: 
Product id (e.g. P101): Quantity: [ERROR] 'two' is not a whole number. Try again.
Quantity: [OK] 2 x Java OOP Made Easy added to your cart.

----- Menu (cart: 2 items) -----
1. All products   2. By category   3. Search      4. Add to cart
5. Change qty     6. Remove item   7. View cart   8. Checkout
9. My orders      0. Exit
Choose an option: 
Product id (e.g. P101): Quantity: [ERROR] Not enough stock for Smart Watch: requested 3, available 2.

----- Menu (cart: 2 items) -----
1. All products   2. By category   3. Search      4. Add to cart
5. Change qty     6. Remove item   7. View cart   8. Checkout
9. My orders      0. Exit
Choose an option: 
Product id (e.g. P101): Quantity: [OK] 1 x Smart Watch added to your cart.

----- Menu (cart: 3 items) -----
1. All products   2. By category   3. Search      4. Add to cart
5. Change qty     6. Remove item   7. View cart   8. Checkout
9. My orders      0. Exit
Choose an option: 
Product id in your cart: New quantity (0 removes it): [OK] Cart updated.

----- Menu (cart: 2 items) -----
1. All products   2. By category   3. Search      4. Add to cart
5. Change qty     6. Remove item   7. View cart   8. Checkout
9. My orders      0. Exit
Choose an option: 
Cart of Rahim Uddin:
  P401  Java OOP Made Easy          1 x Tk    750.00 = Tk     750.00
  P103  Smart Watch                 1 x Tk  4,500.00 = Tk   4,500.00
  Items: 2   Subtotal: Tk 5,250.00
Offers:
1. No offer
2. Eid Sale: 10% off, max Tk 500.00
3. Tk 200.00 off on orders of Tk 2,000.00 or more
Choose an offer: Payment methods:
1. Card
2. bKash (your practice wallet has Tk 5,000.00)
3. Cash on Delivery (up to Tk 10,000.00)
Choose a payment method: bKash number (11 digits): [ERROR] Payment failed: bKash balance too low: need Tk 5,050.00, wallet has Tk 5,000.00. Your cart is unchanged.

----- Menu (cart: 2 items) -----
1. All products   2. By category   3. Search      4. Add to cart
5. Change qty     6. Remove item   7. View cart   8. Checkout
9. My orders      0. Exit
Choose an option: 
Cart of Rahim Uddin:
  P401  Java OOP Made Easy          1 x Tk    750.00 = Tk     750.00
  P103  Smart Watch                 1 x Tk  4,500.00 = Tk   4,500.00
  Items: 2   Subtotal: Tk 5,250.00
Offers:
1. No offer
2. Eid Sale: 10% off, max Tk 500.00
3. Tk 200.00 off on orders of Tk 2,000.00 or more
Choose an offer: Payment methods:
1. Card
2. bKash (your practice wallet has Tk 5,000.00)
3. Cash on Delivery (up to Tk 10,000.00)
Choose a payment method: Name on card: 16-digit card number: [OK] Order placed!
------------------------------------------------------------------
Order ORD-1001   Customer: Rahim Uddin
  P401  Java OOP Made Easy          1 x Tk    750.00 = Tk     750.00
  P103  Smart Watch                 1 x Tk  4,500.00 = Tk   4,500.00
  Subtotal :  Tk   5,250.00
  Discount : -Tk     200.00  (Tk 200.00 off on orders of Tk 2,000.00 or more)
  Delivery :  free
  TOTAL    :  Tk   5,050.00
  Payment  :  Card **** **** **** 1111  [PAID]
  Note     :  Tk 5,050.00 charged to Rahim Uddin's card **** **** **** 1111.
------------------------------------------------------------------

----- Menu (cart: 0 items) -----
1. All products   2. By category   3. Search      4. Add to cart
5. Change qty     6. Remove item   7. View cart   8. Checkout
9. My orders      0. Exit
Choose an option: 
ORD-1001  Rahim Uddin             2 items  Tk   5,050.00  PAID
Total spent: Tk 5,050.00

----- Menu (cart: 0 items) -----
1. All products   2. By category   3. Search      4. Add to cart
5. Change qty     6. Remove item   7. View cart   8. Checkout
9. My orders      0. Exit
Choose an option: 
[ERROR] 'x' is not a menu option. Type a number from 0 to 9.

----- Menu (cart: 0 items) -----
1. All products   2. By category   3. Search      4. Add to cart
5. Change qty     6. Remove item   7. View cart   8. Checkout
9. My orders      0. Exit
Choose an option: 
Thank you for shopping at Java Bazaar. Goodbye!
```

Every invalid input was handled without a crash: `abc` and `two` were not numbers, `9` was out of range, 3 smart watches were more than the stock, the bKash wallet (Tk 5,000) could not pay Tk 5,050, and `x` was not a menu option. After the failed bKash payment the cart was unchanged, so the card payment could go through.

> **বাংলায়:** তুমি নিজে `java Practice.java` চালিয়ে উত্তর টাইপ করলে প্রতিটি উত্তর তার প্রশ্নের ঠিক পরেই দেখতে পাবে। এই README-র জন্য উত্তরগুলো `printf` দিয়ে **pipe** করে দেওয়া হয়েছে (প্রতিটি `\n` মানে একবার Enter চাপা), তাই টাইপ করা লেখাগুলো আউটপুটে দেখা যায় না, শুধু প্রোগ্রামের জবাব দেখা যায়। কী কী টাইপ করা হয়েছিল, তা কমান্ডের নিচে ক্রমানুসারে লেখা আছে।
>
> প্রতিটি ভুল ইনপুট ক্র্যাশ ছাড়াই সামলানো হয়েছে: `abc` আর `two` সংখ্যা নয়, `9` সীমার বাইরে, ৩টি স্মার্টওয়াচ স্টকের চেয়ে বেশি, Tk 5,000-এর bKash wallet দিয়ে Tk 5,050 দেওয়া যায়নি, আর `x` কোনো মেনু অপশন নয়। bKash পেমেন্ট ব্যর্থ হওয়ার পরও কার্ট অপরিবর্তিত ছিল, তাই পরে কার্ড দিয়ে পেমেন্ট সফল হয়েছে।

---

## 9. Common mistakes and design decisions

### 9.1 Common mistakes

These are the **real** messages printed by the Java compiler (or at runtime, where marked).

| # | Mistake | What happens | Fix |
|---|---|---|---|
| 1 | Creating the abstract parent: `new PaymentMethod()` | `PaymentMethod is abstract; cannot be instantiated` | Create a child (`new CardPayment(...)`); use `PaymentMethod` only as the variable type |
| 2 | Calling `cart.addItem(...)` with no `try`/`catch` | `unreported exception OutOfStockException; must be caught or declared to be thrown` | Wrap it in `try`/`catch`, or add `throws OutOfStockException` to your method |
| 3 | A new payment class that forgets one abstract method | `NagadPayment is not abstract and does not override abstract method getName() in PaymentMethod` | Implement **every** abstract method of the parent |
| 4 | Wrong parameter type in an override: `@Override public String pay(int amount)` | `method does not override or implement a method from a supertype` | Copy the exact signature: `pay(double amount)` |
| 5 | Touching a private field: `product.stock = 100;` | `stock has private access in Product` | Use the method: `product.addStock(100);` |
| 6 | A String where an enum is expected: `Category c = "BOOKS";` | `incompatible types: String cannot be converted to Category` | Write `Category.BOOKS` |
| 7 | `Category.valueOf("Books")` (wrong case) | Runtime: `java.lang.IllegalArgumentException: No enum constant Category.Books` | Use the exact constant name: `Category.valueOf(text.trim().toUpperCase())` |
| 8 | `catch (Exception e)` **before** `catch (OutOfStockException e)` | `exception OutOfStockException has already been caught` | Put the most specific `catch` first |
| 9 | Changing the copy from `getItems()`: `cart.getItems().clear();` | Runtime: `java.lang.UnsupportedOperationException` | Use the cart's own methods: `cart.clear()`, `cart.removeItem("P101")` |
| 10 | A lambda for an interface with two abstract methods (e.g. removing `default` from `getDescription()`) | `incompatible types: DiscountStrategy is not a functional interface` / `multiple non-overriding abstract methods found in interface DiscountStrategy` | Keep exactly one abstract method, or write a normal class |
| 11 | Reducing stock **before** taking the payment | No error, but every failed payment makes stock disappear | Pay first, reduce stock after (see `Shop.checkout()`) |
| 12 | Checking only the **new** quantity against the stock in `addItem()` | No error, but the cart can hold more units than exist | Check `alreadyInCart + quantity` |
| 13 | Comparing ids with `==`: `if (id == "P101")` | No error, but often `false` even when the text is the same | Use `id.equals("P101")` (or look the id up in the map) |

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: abstract ক্লাসের অবজেক্ট বানাতে যাওয়া; checked exception ধরতে বা ঘোষণা করতে ভুলে যাওয়া; নতুন child ক্লাসে কোনো abstract মেথড লিখতে ভুলে যাওয়া; override করার সময় parameter-এর টাইপ বদলে ফেলা (তখন সেটা আর override থাকে না, `@Override` থাকলে কম্পাইলার ধরে ফেলে); private field সরাসরি বদলাতে যাওয়া; enum-এর জায়গায় String দেওয়া; আর সাধারণ `catch (Exception e)` আগে লিখে ফেলা, যার ফলে পরের নির্দিষ্ট `catch` কখনো পৌঁছানোই যায় না।
>
> শেষ তিনটি ভুলে কোনো error message আসে না, তাই এগুলো সবচেয়ে বিপজ্জনক: পেমেন্টের আগে স্টক কমিয়ে ফেলা, কার্টে আগে থেকে যা আছে তা না গুনে স্টক যাচাই করা, আর String-কে `==` দিয়ে তুলনা করা। এগুলো কম্পাইল হয়, চলেও, কিন্তু ভুল ফল দেয়। এজন্যই `Main`-এ এমন পরিস্থিতিগুলো ইচ্ছা করে পরীক্ষা করা হয়েছে।

### 9.2 Design decisions explained

**Why the Strategy pattern for discounts?** The obvious alternative is one big `if/else` inside `checkout()`: "if Eid then … else if flat then … else if student then …". Every new offer would mean editing (and possibly breaking) the most important method in the shop. With strategies, each rule lives in its own small class, can be tested alone, and new offers need **zero** changes to `Shop`. Exercise 1 proves it.

> **বাংলায়:** **ডিসকাউন্টে Strategy pattern কেন?** সহজ বিকল্প ছিল `checkout()`-এর ভেতরে একটি বিশাল `if/else`: "Eid হলে এটা, flat হলে ওটা, student হলে সেটা…"। তাহলে প্রতিটি নতুন অফারের জন্য শপের সবচেয়ে গুরুত্বপূর্ণ মেথডটা এডিট করতে হতো, আর ভেঙে ফেলার ঝুঁকিও থাকত। Strategy-তে প্রতিটি নিয়ম নিজের ছোট ক্লাসে থাকে, আলাদাভাবে পরীক্ষা করা যায়, আর নতুন অফারের জন্য `Shop`-এ **কোনো** পরিবর্তন লাগে না। Exercise 1-এ তুমি নিজেই এটা প্রমাণ করবে।

**Why is `PaymentMethod` an abstract class but `DiscountStrategy` an interface?** Payment methods share real code (`checkAmount()`, `isDigits()`) and a default behaviour (`isPrepaid()`), so a parent class is useful. Discount rules share nothing except the method signature, so an interface is the lighter, more flexible choice (and it allows lambdas).

> **বাংলায়:** **`PaymentMethod` abstract ক্লাস, কিন্তু `DiscountStrategy` interface কেন?** পেমেন্ট পদ্ধতিগুলো আসল কোড (`checkAmount()`, `isDigits()`) আর একটি default আচরণ (`isPrepaid()`) শেয়ার করে, তাই একটি parent ক্লাস কাজে লাগে। ডিসকাউন্টের নিয়মগুলো মেথডের signature ছাড়া আর কিছুই শেয়ার করে না, তাই interface হালকা ও বেশি নমনীয় পছন্দ (আর এতে lambda-ও ব্যবহার করা যায়)।

**Why checked exceptions for stock and payment, but unchecked for bad values?** "Sold out" and "payment refused" happen every day in a real shop, and the code **must** have a plan for them, so the compiler forces a `catch`. A negative quantity or an empty name means the calling code (or the user) made a mistake; those are `IllegalArgumentException`s that `Practice` catches to show a message, without forcing every caller to write `try`/`catch`.

> **বাংলায়:** **স্টক আর পেমেন্টে checked exception, কিন্তু ভুল মানে unchecked কেন?** "স্টক শেষ" আর "পেমেন্ট ব্যর্থ" বাস্তবের শপে প্রতিদিন ঘটে, তাই কোডে এগুলোর জন্য **অবশ্যই** একটা পরিকল্পনা থাকতে হবে; সেজন্য কম্পাইলার `catch` লিখতে বাধ্য করে। অন্যদিকে ঋণাত্মক পরিমাণ বা খালি নাম মানে caller কোড (বা ইউজার) ভুল করেছে; এগুলো `IllegalArgumentException`, যেটা `Practice` ধরে একটি বার্তা দেখায়, কিন্তু প্রতিটি caller-কে `try`/`catch` লিখতে বাধ্য করে না।

**Why does `Order` copy the cart lines?** The cart is emptied right after checkout and is reused for the next purchase. If the order only pointed at the cart, the receipt would become empty. The order also stores its own `subtotal`, `discount` and `deliveryCharge`, so the amount the customer paid can never change. (One honest limitation: the copied lines still point at the live `Product`, so if a price changes later, an old receipt's *line* would show the new price. A real shop also stores the unit price in each order line.)

> **বাংলায়:** **`Order` কেন কার্টের লাইনগুলো কপি করে?** চেকআউটের পরপরই কার্ট খালি হয়ে যায় এবং পরের কেনাকাটায় আবার ব্যবহার হয়। অর্ডার যদি শুধু কার্টকে নির্দেশ করত, রসিদটাই খালি হয়ে যেত। অর্ডার নিজের `subtotal`, `discount` আর `deliveryCharge`-ও রেখে দেয়, তাই কাস্টমার কত টাকা দিয়েছে সেটা কখনো বদলায় না। (একটি সীমাবদ্ধতা সৎভাবে বলে রাখি: কপি করা লাইনগুলো এখনো আসল `Product`-কেই নির্দেশ করে, তাই পরে দাম বদলালে পুরোনো রসিদের *লাইনে* নতুন দাম দেখাবে। বাস্তবের শপ প্রতিটি অর্ডার লাইনে সেই সময়ের দামটাও আলাদা করে রাখে।)

**Why `LinkedHashMap` and not `HashMap`?** Both find a product by id instantly. A plain `HashMap` does not promise any order, so the catalogue and the cart could print in a strange order. `LinkedHashMap` remembers insertion order, which keeps the output predictable (important for `Main`, whose output must be the same on every run).

> **বাংলায়:** **`HashMap` না নিয়ে `LinkedHashMap` কেন?** দুটোই id দিয়ে সাথে সাথে পণ্য খুঁজে দেয়। কিন্তু সাধারণ `HashMap` কোনো ক্রমের নিশ্চয়তা দেয় না, ফলে catalogue বা কার্ট অদ্ভুত ক্রমে প্রিন্ট হতে পারে। `LinkedHashMap` যোগ করার ক্রম মনে রাখে, তাই আউটপুট সবসময় অনুমানযোগ্য থাকে; `Main`-এর জন্য এটা জরুরি, কারণ প্রতিবার এর আউটপুট একই হতে হবে।

**Why `double` for money?** It keeps the code simple for learning, and all our prices are round numbers. But `double` cannot store most decimal fractions exactly (`0.1 + 0.2` prints `0.30000000000000004`). Real payment systems use `BigDecimal` or store whole **paisa** in a `long` (Tk 25.50 = 2550 paisa).

> **বাংলায়:** **টাকার জন্য `double` কেন?** শেখার সময় কোড সহজ রাখতে, আর আমাদের সব দামই গোল সংখ্যা। কিন্তু `double` বেশিরভাগ দশমিক ভগ্নাংশ হুবহু রাখতে পারে না (`0.1 + 0.2` প্রিন্ট করে `0.30000000000000004`)। বাস্তবের পেমেন্ট সিস্টেম `BigDecimal` ব্যবহার করে, অথবা পুরো টাকাকে **পয়সায়** রূপান্তর করে `long`-এ রাখে (Tk 25.50 = 2550 পয়সা)।

**Why no dates, times or random numbers?** A real order would store `LocalDateTime.now()`, and a real payment gateway can fail at random. Both would make `Main` print something different on every run, so you could not compare your output with this README. Order ids come from a simple `static` counter instead.

> **বাংলায়:** **তারিখ, সময় বা random সংখ্যা নেই কেন?** বাস্তবের অর্ডারে `LocalDateTime.now()` রাখা হয়, আর আসল পেমেন্ট গেটওয়ে যেকোনো সময় ব্যর্থ হতে পারে। কিন্তু এগুলো থাকলে `Main` প্রতিবার আলাদা কিছু প্রিন্ট করত, আর তুমি তোমার আউটপুট এই README-র সাথে মেলাতে পারতে না। তাই অর্ডারের id আসে একটি সাধারণ `static` কাউন্টার থেকে।

**Why do `Cart` and `Order` print things themselves?** To keep the project small. In a bigger application, model classes would only hold data and rules, and a separate "view" class (or a web page) would do all the printing.

> **বাংলায়:** **`Cart` আর `Order` নিজেরাই প্রিন্ট করে কেন?** প্রজেক্টটা ছোট রাখার জন্য। বড় অ্যাপ্লিকেশনে model ক্লাসগুলো শুধু ডেটা আর নিয়ম রাখে, আর প্রিন্ট করার পুরো কাজটা করে আলাদা একটি "view" ক্লাস (বা একটি ওয়েব পেজ)।

---

## 10. Ideas for extending it

- A new discount rule: only one category on sale (Boi Mela: 15% off books). → **Exercise 1**
- A new payment method such as Nagad, without touching `Shop`. → **Exercise 2**
- Coupon codes (`EID10`, `SAVE200`) mapped to strategies with a `HashMap`. → **Exercise 3**
- A sales report per category with `groupingBy`. → **Exercise 4**
- "Notify me when it's back in stock" with the Observer pattern. → **Exercise 5**
- More ideas: a wishlist; product ratings and reviews; delivery charge by district (Dhaka vs outside Dhaka); order cancellation that puts the stock back; saving orders to a text file; a "buy 2, get 1 free" strategy.

> **বাংলায়:** প্রথম পাঁচটি আইডিয়াই `Exercises.md`-এর পাঁচটি অনুশীলনী: একটি category-র জন্য আলাদা ডিসকাউন্ট (বইমেলায় বইয়ে 15% ছাড়), `Shop` না ছুঁয়ে Nagad পেমেন্ট যোগ করা, `HashMap` দিয়ে কুপন কোড, `groupingBy` দিয়ে category অনুযায়ী বিক্রির রিপোর্ট, আর Observer pattern দিয়ে "স্টকে ফিরলে জানাও"। এর বাইরেও চাইলে চেষ্টা করতে পারো: wishlist, রিভিউ ও রেটিং, জেলা অনুযায়ী ডেলিভারি চার্জ (ঢাকার ভেতরে বনাম বাইরে), অর্ডার বাতিল করলে স্টক ফেরত দেওয়া, অর্ডার টেক্সট ফাইলে সেভ করা, বা "২টা কিনলে ১টা ফ্রি" strategy।

---

## 11. Quick revision notes

- **Enum** = a fixed set of constants (`Category.BOOKS`); it can have fields, a constructor and methods.
- **Encapsulation:** private fields, changed only through methods that validate (`reduceStock`, `setQuantity`). Collections are returned as read-only copies (`List.copyOf`).
- **Abstract class** (`PaymentMethod`): cannot be instantiated, holds shared code, forces children to implement `abstract` methods.
- **Interface** (`DiscountStrategy`): a contract; one abstract method = functional interface = lambdas allowed.
- **Polymorphism:** `payment.pay(total)` and `offer.calculateDiscount(cart)` run the child's version, chosen at runtime.
- **Strategy pattern:** swap behaviour by passing a different object; new behaviour = new class, no edits to the caller.
- **Checked** exceptions (`extends Exception`) for business events the caller must handle; **unchecked** (`IllegalArgumentException`) for bad values.
- **Order of steps matters:** validate → calculate → pay → change state. Nothing changes if payment fails.
- **static** counter for ids (`ORD-1001` …); **static final** for shop rules (`DELIVERY_CHARGE`).
- **Overloading:** two `checkout` methods with different parameter lists.
- **Streams:** `filter`, `sorted(Comparator...)`, `mapToDouble(...).sum()`, `toList()`.
- **LinkedHashMap** = fast lookup + insertion order.

> **বাংলায়:** এক নজরে মনে রাখো: **enum** হলো নির্দিষ্ট কিছু constant-এর সেট, যার field, কনস্ট্রাক্টর আর মেথডও থাকতে পারে। **Encapsulation** মানে private field, যা শুধু যাচাই করা মেথড দিয়ে বদলায়, আর collection ফেরত দেওয়া হয় read-only কপি হিসেবে। **Abstract ক্লাসের** অবজেক্ট বানানো যায় না; এটা শেয়ার করা কোড রাখে আর child-দের abstract মেথড লিখতে বাধ্য করে। **Interface** একটি চুক্তি; মাত্র একটি abstract মেথড থাকলে সেটা functional interface, তখন lambda ব্যবহার করা যায়। **Polymorphism**-এ রানটাইমে child-এর মেথডটাই চলে। **Strategy pattern**-এ ভিন্ন অবজেক্ট দিলেই আচরণ বদলে যায়।
>
> ব্যবসায়িক ঘটনার জন্য **checked** exception, আর ভুল মানের জন্য **unchecked**। **ধাপের ক্রম** গুরুত্বপূর্ণ: যাচাই → হিসাব → পেমেন্ট → তারপর অবস্থা বদলানো; পেমেন্ট ব্যর্থ হলে কিছুই বদলায় না। id-র জন্য **static** কাউন্টার, শপের নিয়মের জন্য **static final**। একই নামে দুটি `checkout` হলো **overloading**। আর **LinkedHashMap** দেয় দ্রুত খোঁজা আর যোগ করার ক্রম, দুটোই।

---

## Next step

1. Run `Main.java` and read its output section by section next to section 7 of this README.
2. Run `Practice.java` and try to break it: wrong ids, letters instead of numbers, too many units, a payment that is too big.
3. Open **`Exercises.md`** and build the 5 feature extensions on your own.
4. Tell me **"I finished the E-Commerce Cart exercises"** when you're done, and I'll review your code.

> **বাংলায়:** প্রথমে `Main.java` রান করো, আর এই README-র ৭ নম্বর অংশ পাশে রেখে আউটপুট অংশ ধরে ধরে পড়ো। তারপর `Practice.java` চালিয়ে প্রোগ্রামটা ভাঙার চেষ্টা করো: ভুল id, সংখ্যার জায়গায় অক্ষর, স্টকের চেয়ে বেশি পরিমাণ, বা খুব বড় অঙ্কের পেমেন্ট দিয়ে দেখো। এরপর **`Exercises.md`** খুলে ৫টি নতুন ফিচার নিজে নিজে তৈরি করো। শেষ হলে আমাকে বলো **"I finished the E-Commerce Cart exercises"**, আমি তোমার কোড রিভিউ করব।
