# 03 · Attributes

**Roadmap:** 02-OOP-Basics → 01-Class → 02-Object → **03-Attributes** → 04-Methods → 05-Constructors → (03-Four-Pillars) 01-Encapsulation

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Product.java` | The model class: a product in an online shop, with instance and static attributes |
| `Main.java` | The main example: reads and updates product attributes |
| `Practice.java` | Five more examples: books, app settings, video views, interest rate, an order |
| `Book.java`, `AppUser.java`, `VideoPost.java`, `SavingsAccount.java`, `Order.java` | Model classes used by `Practice.java` |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Full solutions: open only after you've really tried each exercise |

---

## 1. Why do we need attributes?

An object is only useful if it **remembers things about itself**. A product page in an online shop must remember the product's name, its price and how many are left in stock. A bank account must remember its balance between one deposit and the next. A social media post must remember how many likes it has.

Without attributes, every `Product` object would be identical and empty: a blank form with no boxes to write in. **Attributes** are the boxes inside each object where it keeps its data, for as long as the object exists.

> **বাংলায়:** একটি অবজেক্ট তখনই কাজের, যখন সে **নিজের সম্পর্কে তথ্য মনে রাখতে পারে**। অনলাইন শপের একটি পণ্যের পেজকে মনে রাখতে হয় পণ্যের নাম, দাম আর স্টকে কয়টি আছে। একটি ব্যাংক অ্যাকাউন্টকে এক জমা থেকে পরের জমা পর্যন্ত ব্যালেন্স মনে রাখতে হয়। একটি পোস্টকে মনে রাখতে হয় কয়টি লাইক পড়েছে। Attribute না থাকলে প্রতিটি `Product` অবজেক্ট হতো একই রকম আর ফাঁকা, যেন লেখার কোনো ঘর নেই এমন একটি খালি ফরম। **Attribute** হলো প্রতিটি অবজেক্টের ভেতরের সেই ঘরগুলো, যেখানে অবজেক্টটি যতদিন আছে ততদিন নিজের ডেটা রাখে।

---

## 2. A real-world example: products in an online shop

Open any two product pages in an online shop. They show the **same kinds** of information, but **different values**:

| Attribute | Product 1 | Product 2 |
|---|---|---|
| name | Smartphone X1 | Wireless Headphones |
| price | 18500.0 Tk | 2200.0 Tk |
| stock | 25 | 40 |
| category | Electronics | (not filled in yet) |
| on sale? | yes | no |

The **class** decides *which* attributes exist: the left column, the same for every product. Each **object** holds its *own values*: one column of values per product.

> **বাংলায়:** যেকোনো অনলাইন শপের দুটি পণ্যের পেজ খুলে দেখো। দুটোতেই **একই ধরনের** তথ্য (নাম, দাম, স্টক, ক্যাটাগরি, সেল চলছে কি না), কিন্তু **মানগুলো আলাদা**। **ক্লাস** ঠিক করে *কোন কোন* attribute থাকবে (টেবিলের বাম কলাম, সব পণ্যের জন্য একই)। আর প্রতিটি **অবজেক্ট** রাখে *নিজের মানগুলো* (প্রতিটি পণ্যের জন্য মানের একটি করে কলাম)।

---

## 3. What is an attribute?

An **attribute** is a **variable declared inside a class but outside every method**. It stores part of an object's data (its **state**), and **each object gets its own copy**.

```java
public class Product {
    String name;      // attribute
    double price;     // attribute
    int stock;        // attribute
}
```

You'll hear several names for the same thing:

| Name | Where you'll hear it |
|---|---|
| **Attribute** | Your slides and class: *"Attributes: variables of class/object"* |
| **Field** | Java's official documentation and most textbooks |
| **Instance variable** | When comparing with local and static variables |
| **Property** / **member variable** | Other books and other languages |

Why "**instance** variable"? An object is an *instance* of its class, and every instance has its own copy of the variable.

> **বাংলায়:** **Attribute** হলো এমন একটি **ভেরিয়েবল, যা ক্লাসের ভেতরে কিন্তু সব মেথডের বাইরে declare করা হয়**। এটি অবজেক্টের ডেটার (তার **state**-এর) একটি অংশ রাখে, আর **প্রতিটি অবজেক্ট এর নিজস্ব কপি পায়**। একই জিনিসের কয়েকটি নাম শুনবে: **attribute** (তোমার স্লাইড আর ক্লাসে), **field** (জাভার অফিশিয়াল ডকুমেন্টেশন আর বেশিরভাগ বইয়ে), **instance variable** (local আর static ভেরিয়েবলের সাথে তুলনার সময়), আর **property** বা **member variable** (অন্য বই বা অন্য ভাষায়)। "Instance variable" বলে কেন? অবজেক্ট হলো ক্লাসের একটি *instance*, আর প্রতিটি instance ভেরিয়েবলটির নিজস্ব কপি পায়।

---

## 4. How attributes work

### 4.1 Declaring attributes

An attribute is declared like any variable, `type name;`, but **directly inside the class body**, not inside a method. You can also give it a **starting value** right there:

```java
public class Product {
    String name;                // no starting value: gets the default (null)
    int stock;                  // no starting value: gets the default (0)
    String currency = "Tk";     // starting value: every new Product begins with "Tk"
}
```

> **বাংলায়:** Attribute declare করা হয় সাধারণ ভেরিয়েবলের মতোই, `type name;` লিখে, তবে **সরাসরি ক্লাসের বডিতে**, কোনো মেথডের ভেতরে নয়। চাইলে সেখানেই একটি **শুরুর মান** দিয়ে দিতে পারো, যেমন `String currency = "Tk";`; তখন প্রতিটি নতুন `Product` অবজেক্ট `"Tk"` দিয়ে শুরু হবে। মান না দিলে default value বসে।

### 4.2 Each object has its own copy

```java
Product phone = new Product("Smartphone X1", 18500.0, 25);
Product headphones = new Product("Wireless Headphones", 2200.0, 40);
```

```
   phone ──────►  +---------------------------+
                  | name     "Smartphone X1"  |
                  | price    18500.0          |
                  | stock    25               |
                  +---------------------------+

   headphones ──► +---------------------------+
                  | name     "Wireless Head…" |
                  | price    2200.0           |
                  | stock    40               |
                  +---------------------------+
```

The class says "every product has a `price`". There's no single `price` box shared by everyone: each object carries its own. Changing `phone.price` cannot touch `headphones.price`.

> **বাংলায়:** ক্লাস বলে "প্রতিটি পণ্যের একটি `price` আছে"। কিন্তু সবার জন্য একটি `price` বাক্স নেই; প্রতিটি অবজেক্টের ভেতরে তার নিজের `price` বাক্স। তাই `phone.price` বদলালে `headphones.price`-এর কিছুই হয় না।

### 4.3 Default values

If an attribute isn't given a value (not at the declaration, not in the constructor), Java fills it with a **default value** when the object is created:

| Attribute type | Default value |
|---|---|
| `int`, `long`, `short`, `byte` | `0` |
| `double`, `float` | `0.0` |
| `boolean` | `false` |
| `char` | `'\u0000'` (an invisible "empty" character) |
| `String`, arrays, any class type | `null` |

```java
Product phone = new Product("Smartphone X1", 18500.0, 25);
System.out.println(phone.category);          // null   (never set)
System.out.println(phone.discountPercent);   // 0
System.out.println(phone.isOnSale);          // false
```

**Local variables get no default value.** Java refuses to compile code that reads a local variable before giving it a value (see 4.6).

> **বাংলায়:** কোনো attribute-এ যদি মান দেওয়া না হয় (declaration-এও না, constructor-এও না), তাহলে অবজেক্ট তৈরির সময় জাভা নিজেই একটি **default value** বসিয়ে দেয়: সংখ্যার জন্য `0` বা `0.0`, `boolean`-এর জন্য `false`, আর `String`, array বা যেকোনো ক্লাস টাইপের জন্য `null`। কিন্তু মনে রাখো, **local variable কোনো default value পায় না**; মান না দিয়ে পড়তে গেলে জাভা কম্পাইলই করবে না (৪.৬ দেখো)।

### 4.4 Reading and updating attributes through an object

Outside the class, you reach an attribute through an object with the **dot operator**:

```java
System.out.println(phone.price);        // READ:   18500.0
phone.category = "Electronics";         // WRITE:  replace the old value (null)
phone.stock = phone.stock - 3;          // UPDATE: read the old value, change it, store it back
```

The update line is the same idea as `balance = balance + depositAmount;` in 01-Variables. Java works out the right side first (`25 - 3`), then stores `22` in `phone.stock`. The only difference is that the box now lives **inside an object**.

> **বাংলায়:** ক্লাসের বাইরে থেকে attribute-এ পৌঁছাতে হয় অবজেক্টের মাধ্যমে, **ডট অপারেটর** দিয়ে। `phone.price` লিখে মান **পড়া** যায়, `phone.category = "Electronics";` লিখে পুরোনো মান (`null`) বদলে নতুন মান **রাখা** যায়, আর `phone.stock = phone.stock - 3;` লিখে পুরোনো মান থেকে হিসাব করে **আপডেট** করা যায়। শেষেরটা 01-Variables-এর `balance = balance + depositAmount;`-এর মতোই: আগে ডান পাশ হিসাব হয় (`25 - 3`), তারপর `22` রাখা হয় `phone.stock`-এ। পার্থক্য শুধু এটুকু যে বাক্সটা এখন একটি **অবজেক্টের ভেতরে**।

### 4.5 Using attributes inside the class's own methods

Inside the class, a method uses the attributes **directly, without a dot**:

```java
void showDetails() {
    System.out.println("Product  : " + name);      // whose name? the object's
    System.out.println("Price    : " + price);
}
```

When you call `phone.showDetails()`, `name` and `price` mean **phone's** attributes; for `headphones.showDetails()`, they mean headphones'. The object before the dot decides whose attributes are used.

> **বাংলায়:** ক্লাসের ভেতরে মেথড attribute ব্যবহার করে **সরাসরি, কোনো ডট ছাড়া**। `phone.showDetails()` call করলে `name` আর `price` মানে **phone-এর** attribute; `headphones.showDetails()` call করলে headphones-এর। ডটের আগে যে অবজেক্ট, তার attribute-ই ব্যবহার হয়।

### 4.6 Instance variables vs local variables

You now know two kinds of variables. They behave very differently:

```java
public class Product {
    double price;                              // INSTANCE variable: in the class, outside methods

    void showBill(int quantity) {              // quantity: a parameter (a kind of local variable)
        double bill = price * quantity;        // LOCAL variable: inside a method
        System.out.println("Bill: " + bill);
    }                                          // bill and quantity disappear here
}
```

| | Instance variable (attribute) | Local variable |
|---|---|---|
| **Where declared** | Inside the class, outside every method | Inside a method, constructor or block (parameters count too) |
| **Default value** | Yes: `0`, `0.0`, `false`, `null` | **None**: must be given a value before it's read |
| **Lifetime** | As long as its object exists | Only while the method (or block) is running; created fresh on every call |
| **Scope (where it can be used)** | In every method of the class; outside the class through an object (`phone.price`) | Only inside the method or block where it's declared |
| **How many copies** | One per object | One per method call |
| **Lives in memory** | Inside the object, on the heap | On the stack |

`Practice.java` (Example 3) shows the lifetime difference clearly: a local counter resets to 1 on every call, while the attribute keeps counting.

> **বাংলায়:** এখন তুমি দুই ধরনের ভেরিয়েবল চেনো, আর এদের আচরণ একদম আলাদা। **Instance variable** declare হয় ক্লাসের ভেতরে, সব মেথডের বাইরে; এটি default value পায়; যতদিন অবজেক্ট আছে ততদিন বেঁচে থাকে; ক্লাসের সব মেথডে ব্যবহার করা যায়, আর ক্লাসের বাইরে থেকে অবজেক্টের মাধ্যমে (`phone.price`); প্রতিটি অবজেক্টে একটি করে কপি থাকে, heap-এ, অবজেক্টের ভেতরে। **Local variable** declare হয় মেথড, constructor বা কোনো ব্লকের ভেতরে (parameter-ও local variable); কোনো default value পায় না; শুধু মেথড চলার সময়টুকু বেঁচে থাকে আর প্রতিবার call-এ নতুন করে তৈরি হয়; শুধু যে মেথড বা ব্লকে declare করা হয়েছে সেখানেই ব্যবহার করা যায়; আর থাকে stack-এ। `Practice.java`-র Example 3-এ পার্থক্যটা পরিষ্কার দেখবে: local কাউন্টার প্রতিবার 1-এ ফিরে যায়, কিন্তু attribute গুনতেই থাকে।

### 4.7 A first look at `static` fields

Sometimes a value belongs to the **class as a whole**, not to any one object. Example: *how many products have been created so far?* That number isn't phone's or headphones'; it's the shop's. Writing `static` in front of a field makes **one shared copy** for the whole class:

```java
public class Product {
    String name;                    // instance: one per object
    static int totalProducts = 0;   // static: ONE copy, shared by all products

    Product(String productName, double productPrice, int productStock) {
        name = productName;
        // ...
        totalProducts = totalProducts + 1;   // every new product adds 1 to the SAME counter
    }
}
```

```
   phone      ──► [ name "Smartphone X1" | price … | stock … ]
   headphones ──► [ name "Wireless …"    | price … | stock … ]
   charger    ──► [ name "Fast Charger"  | price … | stock … ]

   Product (the class itself) ──► [ totalProducts  3 ]    ← one box, shared
```

You read a static field through the **class name**: `Product.totalProducts`. This is only a first look, so you can tell the two kinds apart. You'll study `static` properly in stage 04 · Intermediate.

> **বাংলায়:** কখনো কখনো একটি মান কোনো একটি অবজেক্টের নয়, পুরো **ক্লাসের**। যেমন: *এ পর্যন্ত মোট কয়টি পণ্য তৈরি হয়েছে?* এই সংখ্যাটা phone-এরও না, headphones-এরও না; এটা পুরো দোকানের। কোনো field-এর সামনে `static` লিখলে পুরো ক্লাসের জন্য **একটিমাত্র শেয়ার করা কপি** তৈরি হয়। প্রতিটি নতুন পণ্য তৈরি হলে constructor সেই **একই** কাউন্টারে 1 যোগ করে। Static field পড়া হয় **ক্লাসের নাম** দিয়ে: `Product.totalProducts`। এটা শুধু প্রথম পরিচয়, যাতে তুমি দুই ধরনের field আলাদা করে চিনতে পারো; `static` বিস্তারিত শিখবে stage 04 · Intermediate-এ।

### 4.8 Naming attributes

- Use **camelCase**: `price`, `stockCount`, `discountPercent`, not `Price` or `Stock_Count`.
- Make booleans read like a yes/no question: `isOnSale`, `isDelivered`, `hasWarranty`.
- Use nouns that describe the data: `price`, not `p` or `x1`.

Your class code uses `Brand`, `Model`, `Color`, `Name`, `ID`. Java accepts them, but the professional names are `brand`, `model`, `color`, `name`, `id`. A capital first letter is a signal that something is a **class**; a field that starts with a capital letter confuses every Java programmer who reads it.

> **বাংলায়:** Attribute-এর নাম লেখো **camelCase**-এ (`price`, `stockCount`), `Price` বা `Stock_Count` নয়। `boolean`-এর নাম হ্যাঁ/না প্রশ্নের মতো করো (`isOnSale`, `hasWarranty`), আর এমন বিশেষ্য ব্যবহার করো যা ডেটার বর্ণনা দেয় (`p` বা `x1` নয়, `price`)। তোমার ক্লাসের কোডে `Brand`, `Model`, `Name`, `ID` আছে; জাভা এগুলো মেনে নেয়, কিন্তু পেশাদার নাম হবে `brand`, `model`, `name`, `id`। প্রথম অক্ষর বড় হাতের হলে বোঝায় এটা একটা **ক্লাস**; তাই বড় হাতের অক্ষরে শুরু হওয়া field যেকোনো জাভা প্রোগ্রামারকে বিভ্রান্ত করে।

### 4.9 A warning: anyone can change these attributes

Right now, any class can do this, and Java won't complain:

```java
phone.price = -500.0;     // a negative price!
phone.stock = -10;        // minus ten phones in stock?
```

The attributes in this topic have no access modifier (the same as in your class code), so they are open to every class in the folder. In **03-Four-Pillars / 01-Encapsulation** you'll make attributes `private` and allow changes only through methods (getters and setters) that can check the values first.

> **বাংলায়:** এই মুহূর্তে যেকোনো ক্লাস `phone.price = -500.0;` বা `phone.stock = -10;` লিখে ফেলতে পারে, আর জাভা কোনো আপত্তি করবে না! এই টপিকের attribute-গুলোর সামনে কোনো access modifier নেই (তোমার ক্লাসের কোডের মতোই), তাই ফোল্ডারের সব ক্লাসের জন্য এগুলো খোলা। **Encapsulation** টপিকে attribute-গুলো `private` করবে, আর শুধু এমন মেথড (getter ও setter) দিয়ে পরিবর্তন করতে দেবে, যারা আগে মানটা যাচাই করে নিতে পারে।

---

## 5. The code: `Product.java` and `Main.java`, line by line

Open `Product.java` and `Main.java` next to this file. Here is what each important line does.

### `Product.java`: the model class

---

```java
String name;
double price;
int stock;
```

Three **instance variables**, set by the constructor. Every `Product` object gets its own `name`, `price` and `stock`.

> **বাংলায়:** তিনটি **instance variable**, constructor এগুলো সেট করে। প্রতিটি `Product` অবজেক্ট নিজের আলাদা `name`, `price` আর `stock` পায়।

---

```java
String category;            // null
int discountPercent;        // 0
boolean isOnSale;           // false
```

Three more attributes that the constructor does **not** set, so each new product starts with their **default values**.

> **বাংলায়:** আরও তিনটি attribute, যেগুলো constructor সেট **করে না**; তাই প্রতিটি নতুন পণ্য এগুলোর **default value** নিয়ে শুরু হয়।

---

```java
String currency = "Tk";
```

An attribute with a **starting value** at the declaration. Every new product begins with `"Tk"`, without the constructor doing anything.

> **বাংলায়:** Declaration-এর সাথেই **শুরুর মান** দেওয়া একটি attribute। Constructor কিছু না করলেও প্রতিটি নতুন পণ্য `"Tk"` দিয়ে শুরু হয়।

---

```java
static int totalProducts = 0;
```

A **static** field: one copy for the whole class, not one per object. It counts how many products have been created.

> **বাংলায়:** একটি **static** field: প্রতিটি অবজেক্টের জন্য আলাদা নয়, পুরো ক্লাসের জন্য একটিমাত্র কপি। এটা গোনে মোট কয়টি পণ্য তৈরি হয়েছে।

---

```java
Product(String productName, double productPrice, int productStock) {
    name = productName;
    price = productPrice;
    stock = productStock;
    totalProducts = totalProducts + 1;
}
```

The constructor copies its parameters into the attributes, then adds 1 to the shared counter. The parameter names (`productName` …) differ from the attribute names on purpose; see mistake 2 in section 7 for what goes wrong if they're the same.

> **বাংলায়:** Constructor তার parameter-গুলোর মান attribute-এ রাখে, তারপর শেয়ার করা কাউন্টারে 1 যোগ করে। Parameter-এর নাম (`productName` …) ইচ্ছা করেই attribute-এর নাম থেকে আলাদা রাখা হয়েছে; নাম এক হলে কী গোলমাল হয়, তা ৭ নম্বর অংশের ২ নম্বর ভুলে দেখো।

---

```java
void showDetails() {
    System.out.println("Product  : " + name);
```

A method uses attributes directly, without a dot. Whose `name`? The object it was called on.

> **বাংলায়:** মেথড attribute সরাসরি ব্যবহার করে, ডট ছাড়াই। কার `name`? যে অবজেক্টের ওপর মেথডটি call করা হয়েছে, তার।

---

### `Main.java`

---

```java
phone.showDetails();
```

The first time, `Category` prints `null`, `Discount` prints `0%`, and `On sale` prints `false`: the default values, because nobody has set those attributes yet.

> **বাংলায়:** প্রথমবার `Category`-তে `null`, `Discount`-এ `0%` আর `On sale`-এ `false` দেখায়: এগুলো default value, কারণ তখনো কেউ এই attribute-গুলো সেট করেনি।

---

```java
phone.category = "Electronics";
phone.discountPercent = 10;
phone.isOnSale = true;
```

**Writing** attributes from outside the class with the dot operator. Each line replaces the old (default) value of **phone's** attribute only.

> **বাংলায়:** ক্লাসের বাইরে থেকে ডট অপারেটর দিয়ে attribute-এ মান **লেখা** হচ্ছে। প্রতিটি লাইন শুধু **phone-এর** attribute-এর পুরোনো (default) মান বদলায়।

---

```java
phone.price = phone.price - (phone.price * phone.discountPercent / 100);
phone.stock = phone.stock - 3;
```

**The most important lines in this lesson.** Updating attributes using their old values: `18500.0 - (18500.0 * 10 / 100)` = `18500.0 - 1850.0` = `16650.0`, and `25 - 3` = `22`. It's the 01-Variables update pattern, applied to a box inside an object.

> **বাংলায়:** **এই লাইনগুলোই আজকের মূল বিষয়।** পুরোনো মান ব্যবহার করে attribute আপডেট: `18500.0 - (18500.0 * 10 / 100)` = `18500.0 - 1850.0` = `16650.0`, আর `25 - 3` = `22`। এটা 01-Variables-এর আপডেট করার নিয়মই, শুধু বাক্সটা এখন একটি অবজেক্টের ভেতরে।

---

```java
headphones.showDetails();
```

Proof that each object has its own copy: after all those changes to `phone`, `headphones` still shows its original values, with `null`, `0%` and `false`.

> **বাংলায়:** প্রতিটি অবজেক্টের যে নিজস্ব কপি আছে, এটা তার প্রমাণ: `phone`-এ এত পরিবর্তনের পরও `headphones` তার আগের মানগুলোই দেখায়, `null`, `0%` আর `false` সহ।

---

```java
int quantity = 2;
double bill = headphones.price * quantity;
```

Two **local variables** of `main`. They aren't part of any object; they exist only while `main` runs. They had to be given values before use, because local variables get no defaults.

> **বাংলায়:** এ দুটি `main`-এর **local variable**। এরা কোনো অবজেক্টের অংশ নয়; শুধু `main` চলার সময় থাকে। ব্যবহারের আগে এদের মান দিতে হয়েছে, কারণ local variable কোনো default value পায় না।

---

```java
System.out.println("Products created: " + Product.totalProducts);
Product charger = new Product("Fast Charger", 950.0, 100);
System.out.println("Products created: " + Product.totalProducts);
```

The static field is read through the **class name**. It shows `2`, and after one more `new Product(...)` it shows `3`. The constructor added 1 to the one shared counter each time.

> **বাংলায়:** Static field পড়া হচ্ছে **ক্লাসের নাম** দিয়ে। প্রথমে দেখায় `2`, আরেকটি `new Product(...)`-এর পর দেখায় `3`। প্রতিবার constructor ওই একটিমাত্র শেয়ার করা কাউন্টারে 1 যোগ করেছে।

---

## 6. Expected output

```
=== New product: default values ===
Product  : Smartphone X1
Price    : 18500.0 Tk
Stock    : 25
Category : null
Discount : 0%
On sale  : false

=== Reading attributes ===
Smartphone X1 costs 18500.0 Tk
Wireless Headphones costs 2200.0 Tk

=== phone after updating ===
Product  : Smartphone X1
Price    : 16650.0 Tk
Stock    : 22
Category : Electronics
Discount : 10%
On sale  : true

=== headphones did not change ===
Product  : Wireless Headphones
Price    : 2200.0 Tk
Stock    : 40
Category : null
Discount : 0%
On sale  : false

=== A local calculation ===
Bill for 2 headphones: 4400.0 Tk

=== Static (shared) variable ===
Products created: 2
Created Fast Charger
Products created: 3
```

**Why does `Category` print the word `null`?** When you join `null` to text with `+`, Java writes the four letters `null`. Printing it is safe; calling a method on it (like `phone.category.toUpperCase()`) is not. See mistake 8 below.

**Why `Products created: 2` and then `3`, when we never wrote `totalProducts = 3`?** The constructor runs once per `new` and adds 1 each time. Three `new Product(...)` calls in total, one shared counter, so `3`.

> **বাংলায়:** `Category`-তে `null` শব্দটা প্রিন্ট হচ্ছে কেন? `+` দিয়ে লেখার সাথে `null` জুড়লে জাভা চারটি অক্ষর `null` লিখে দেয়। প্রিন্ট করা নিরাপদ, কিন্তু এর ওপর কোনো মেথড call করা (যেমন `phone.category.toUpperCase()`) নিরাপদ নয়; নিচের ৮ নম্বর ভুল দেখো। আর আমরা কোথাও `totalProducts = 3` না লিখলেও `2`-এর পরে `3` এলো কেন? প্রতিটি `new`-এ constructor একবার চলে আর প্রতিবার 1 যোগ করে। মোট তিনবার `new Product(...)`, কাউন্টার একটাই, তাই `3`।

---

## 7. Common mistakes and how to fix them

These are the **real** messages Java prints.

| # | Mistake | Java says | Fix |
|---|---|---|---|
| 1 | Reading a **local** variable before giving it a value: `int discount;` then `println(discount);` | `variable discount might not have been initialized` | Give it a value: `int discount = 0;` (only attributes get defaults) |
| 2 | Parameter with the same name as the attribute: `Course(String code) { code = code; }` | **Nothing!** It compiles, but the attribute stays `null`, because `code = code` copies the parameter onto itself | Give the parameter a different name (`courseCode`), or use `this.code = code;` (you'll learn `this` in 05-Constructors) |
| 3 | Using an attribute through the class name: `Product.price = 17000.0;` | `non-static variable price cannot be referenced from a static context` | Use an object: `phone.price = 17000.0;` (only `static` fields belong to the class) |
| 4 | Using an attribute directly inside `static main` of the same class: `price = 100.0;` | `non-static variable price cannot be referenced from a static context` | Create an object first, then use `item.price` |
| 5 | Wrong capital letter: `phone.Price = 17000.0;` | `cannot find symbol … symbol: variable Price … location: variable phone of type Product` | Use the exact name: `price` |
| 6 | Wrong type of value: `phone.price = "17000";` | `incompatible types: String cannot be converted to double` | Remove the quotes: `phone.price = 17000.0;` |
| 7 | Writing the type again when updating: `double phone.price = 17000.0;` | `';' expected` | The attribute already exists: `phone.price = 17000.0;` |
| 8 | Calling a method on an attribute that is still `null`: `phone.category.toUpperCase()` | At runtime: `java.lang.NullPointerException: Cannot invoke "String.toUpperCase()" because "<local1>.category" is null` | Give the attribute a value first, or check `if (phone.category != null)` |
| 9 | Using a local variable in a different method from the one it was declared in | `cannot find symbol … symbol: variable room … location: class Course` | If several methods need it, make it an attribute |
| 10 | Declaring the same attribute twice in one class | `variable title is already defined in class Course` | Delete the duplicate |

**Mistake 2 is the most dangerous** because nothing warns you: the program runs and prints `null`. Inside the constructor, the name `code` means the *parameter*, which hides the attribute with the same name. Different names make the problem impossible.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: **local** ভেরিয়েবলে মান না দিয়ে পড়া (default value শুধু attribute পায়); parameter আর attribute-এর নাম এক রাখা; ক্লাসের নাম দিয়ে instance attribute ব্যবহার করা (ক্লাসের নাম দিয়ে শুধু `static` field ব্যবহার করা যায়); একই ক্লাসের `static main`-এ অবজেক্ট ছাড়া attribute ব্যবহার করা; বড়-ছোট হাতের অক্ষরে ভুল; ভুল টাইপের মান রাখা; আপডেট করার সময় আবার টাইপ লেখা; `null` attribute-এর ওপর মেথড call করা; এক মেথডের local variable আরেক মেথডে ব্যবহার করা; আর একই attribute দুইবার declare করা।
>
> **২ নম্বর ভুলটাই সবচেয়ে বিপজ্জনক**, কারণ কেউ সতর্ক করে না: প্রোগ্রাম চলে, শুধু `null` প্রিন্ট করে। Constructor-এর ভেতরে `code` নামটা মানে *parameter*, যা একই নামের attribute-কে আড়াল করে ফেলে; ফলে `code = code;` parameter-এর মান parameter-এই রাখে, attribute পায় না কিছুই। নাম আলাদা রাখলে এই সমস্যা হওয়াই সম্ভব না।

---

## 8. Comparing similar ideas

### Instance variable vs static variable

| | Instance variable | Static variable |
|---|---|---|
| Declared as | `int stock;` | `static int totalProducts;` |
| How many copies | One **per object** | **One** for the whole class |
| Belongs to | Each object | The class itself |
| Accessed with | An object: `phone.stock` | The class name: `Product.totalProducts` |
| Example | Each product's own stock | How many products exist; one interest rate for every account |
| Changing it | Affects only that object | Every object sees the new value |

> **বাংলায়:** Instance variable প্রতিটি **অবজেক্টের জন্য একটি করে**, অবজেক্টের নিজস্ব, অবজেক্ট দিয়ে ব্যবহার করা হয় (`phone.stock`), আর বদলালে শুধু সেই অবজেক্টই বদলায়। Static variable পুরো ক্লাসের জন্য **একটিমাত্র**, ক্লাসের নিজস্ব, ক্লাসের নাম দিয়ে ব্যবহার করা হয় (`Product.totalProducts`), আর বদলালে সব অবজেক্টই নতুন মান দেখে (যেমন সব অ্যাকাউন্টের জন্য একটিই সুদের হার)।

### Attribute vs method

| | Attribute | Method |
|---|---|---|
| Answers | What does the object **have**? | What can the object **do**? |
| Looks like | `double price;` | `void showDetails() { … }` |
| Used as | `phone.price` (no brackets) | `phone.showDetails()` (with brackets) |
| Example | `balance`, `likes`, `stock` | `deposit()`, `like()`, `restock()` |

> **বাংলায়:** Attribute বলে অবজেক্টের কী **আছে** (`price`, `balance`); ব্যবহার করা হয় ব্র্যাকেট ছাড়া (`phone.price`)। Method বলে অবজেক্ট কী **করতে পারে** (`deposit()`, `like()`); ব্যবহার করা হয় ব্র্যাকেটসহ (`phone.showDetails()`)।

### Default value vs starting value

| | Default value | Starting value |
|---|---|---|
| Written as | `int stock;` | `int maxFriends = 5000;` |
| Who chooses it | Java (`0`, `0.0`, `false`, `null`) | You |
| Use it when | "Empty" is the right start (0 likes, not delivered) | Every new object should begin with a specific value (`"Tk"`, `"English"`) |

> **বাংলায়:** **Default value** বসায় জাভা নিজে (`0`, `0.0`, `false`, `null`), যখন তুমি কোনো মান দাও না; "খালি" দিয়ে শুরু করাই যখন ঠিক (০ লাইক, ডেলিভারি হয়নি), তখন এটাই যথেষ্ট। **Starting value** দাও তুমি নিজে, declaration-এর সাথেই (`int maxFriends = 5000;`); যখন প্রতিটি নতুন অবজেক্ট একটি নির্দিষ্ট মান দিয়ে শুরু হওয়া উচিত।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/02-OOP-Basics/03-Attributes"

java Main.java        # compiles Main.java AND Product.java, then runs
java Practice.java    # compiles Practice.java and the classes it uses, then runs
```

Since Java 22, `java Main.java` also compiles the other `.java` files in the folder that `Main` uses. The classic way (`javac Main.java`, then `java Main`) works too, but leaves `.class` files in the folder.

**In VS Code:** open `Main.java` and click the small **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই পুরো পথ কোটেশনের ভেতরে লিখবে। Java 22 থেকে `java Main.java` চালালে `Main` যে ক্লাসগুলো ব্যবহার করে (এখানে `Product.java`), সেগুলোও নিজে কম্পাইল হয়ে যায়। পুরোনো নিয়মও (`javac Main.java`, তারপর `java Main`) চলে, তবে তাতে ফোল্ডারে `.class` ফাইল তৈরি হয়। VS Code-এ `main`-এর ওপরে **Run** ক্লিক করলেও চলবে।

---

## 10. Looking ahead

- **04-Methods:** methods are where attributes come alive. `deposit()` changes `balance`; `like()` changes `likes`; a method can check a value before changing an attribute.
- **05-Constructors:** giving attributes their values the moment an object is created, and the keyword `this`, which fixes mistake 2 (`this.code = code;`).
- **03-Four-Pillars / 01-Encapsulation:** `private` attributes with getters and setters, so nobody can set `price = -500.0`.
- **04 · Intermediate:** `static` (and `final`) properly.

> **বাংলায়:** **04-Methods**-এ দেখবে attribute আসলে প্রাণ পায় মেথডের মাধ্যমে: `deposit()` বদলায় `balance`, `like()` বদলায় `likes`, আর মেথড চাইলে attribute বদলানোর আগে মানটা যাচাই করতে পারে। **05-Constructors**-এ শিখবে অবজেক্ট তৈরির মুহূর্তেই attribute-এ মান দেওয়া, আর `this` keyword, যা ২ নম্বর ভুলের সমাধান (`this.code = code;`)। **Encapsulation**-এ `private` attribute আর getter/setter, যাতে কেউ `price = -500.0` করতে না পারে। আর **04 · Intermediate**-এ `static` (আর `final`) বিস্তারিত।

---

## 11. Quick revision notes

- **Attribute** (= field = instance variable): a variable declared inside a class, outside every method; it stores the object's data (state).
- **Each object has its own copy** of every instance variable.
- Attributes get **default values**: `0`, `0.0`, `false`, `'\u0000'`, `null`. You can also give a **starting value** at the declaration (`String currency = "Tk";`).
- Outside the class: read and update through an object with the dot: `phone.price = phone.price - 500;`.
- Inside the class's methods: use the attribute name directly (no dot).
- **Local variable:** declared inside a method; **no default value**; lives only during the method call; usable only inside that method.
- **Static variable:** `static` = **one copy shared by all objects**, accessed with the class name (`Product.totalProducts`).
- Don't give a parameter the same name as an attribute (`code = code;` silently does nothing).
- Name attributes in camelCase: `brand`, not `Brand`.
- Attributes without an access modifier can be changed by any class in the folder; `private` + getters/setters come in Encapsulation.

**Exam tip:** two favourite short questions are *"What is an instance variable?"* and *"Differentiate between instance and local variables."* For the first, write the one-line definition and a two-line example. For the second, use the table in section 4.6 (where declared, default value, lifetime, scope). If they ask about `static`, add one line: *"A static variable has one copy shared by all objects of the class."*

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো একবার পড়ে নিও। **Attribute** (= field = instance variable) হলো ক্লাসের ভেতরে কিন্তু সব মেথডের বাইরে declare করা ভেরিয়েবল, যা অবজেক্টের ডেটা (state) রাখে। প্রতিটি অবজেক্টের প্রতিটি instance variable-এর নিজস্ব কপি থাকে। Attribute default value পায় (`0`, `0.0`, `false`, `null`), আর declaration-এর সাথেই শুরুর মানও দেওয়া যায়। ক্লাসের বাইরে থেকে ডট দিয়ে পড়তে আর আপডেট করতে হয়; ক্লাসের মেথডের ভেতরে সরাসরি নাম লিখলেই চলে। **Local variable** মেথডের ভেতরে declare হয়, কোনো default value পায় না, শুধু মেথড চলার সময় বেঁচে থাকে আর শুধু সেই মেথডেই ব্যবহার করা যায়। **Static variable** সব অবজেক্টের মধ্যে শেয়ার করা একটিমাত্র কপি, ক্লাসের নাম দিয়ে ব্যবহার করা হয়। Parameter আর attribute-এর নাম এক রাখবে না। Attribute-এর নাম camelCase-এ লিখবে। `private` আর getter/setter আসবে Encapsulation-এ।
>
> **পরীক্ষার টিপস:** দুটি প্রিয় ছোট প্রশ্ন: "Instance variable কী?" আর "Instance আর local variable-এর পার্থক্য লেখো।" প্রথমটির জন্য এক লাইনের সংজ্ঞা আর দুই লাইনের একটি উদাহরণ লেখো। দ্বিতীয়টির জন্য ৪.৬ অংশের টেবিলটি ব্যবহার করো (কোথায় declare হয়, default value, lifetime, scope)। `static` নিয়ে জিজ্ঞেস করলে এক লাইন যোগ করো: "Static variable-এর একটিমাত্র কপি থাকে, যা ক্লাসের সব অবজেক্ট শেয়ার করে।"

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Tell me when you're done, and I'll review your code. Use **`Solutions.md`** only to check your work after a real attempt.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব। **`Solutions.md`** খুলবে শুধু নিজে ভালোভাবে চেষ্টা করার পর, নিজের উত্তর মিলিয়ে দেখার জন্য।
