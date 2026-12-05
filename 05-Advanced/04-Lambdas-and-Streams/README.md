# 04 · Lambdas and Streams

**Roadmap:** … → 02-Generics → 03-File-IO → **04-Lambdas-and-Streams** → (06-Design-Patterns) 01-Singleton

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: filtering and analysing products in an online shop |
| `Product.java` | The `Product` class used by `Main.java` |
| `Practice.java` | Five more examples: functional interfaces, top students, post statistics, method references, banking |
| `DiscountRule.java`, `Student.java`, `Post.java`, `Account.java` | Interface and classes used by `Practice.java` |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Complete solutions: open only after you've tried each exercise |

---

## 1. Why do we need lambdas and streams?

Look at a very ordinary task: *"give me the names of all electronics under 5000 Tk."* With what you know so far:

```java
List<String> result = new ArrayList<>();
for (Product p : products) {
    if (p.getCategory().equals("Electronics")) {
        if (p.getPrice() < 5000) {
            result.add(p.getName());
        }
    }
}
```

It works, but most of these lines are *housekeeping*: create an empty list, loop, check, add. The actual question is buried inside. Sorting your own objects was even worse: you needed a whole (anonymous) class just to say "compare by price".

Java 8 (2014) added two features that let you write **what** you want instead of **how** to loop:

- A **lambda** is a short way to write a piece of behaviour, a "mini-method", and pass it around like a value: `p -> p.getPrice() < 5000`.
- A **stream** is a pipeline that processes a collection step by step using those lambdas:

```java
List<String> result = products.stream()
        .filter(p -> p.getCategory().equals("Electronics"))
        .filter(p -> p.getPrice() < 5000)
        .map(Product::getName)
        .collect(Collectors.toList());
```

It reads almost like the English sentence. Modern Java code (Spring, Android, every company codebase) uses this style everywhere, so you'll need to read and write it.

> **বাংলায়:** একটা খুব সাধারণ কাজ ধরো: "৫০০০ টাকার কম দামের সব ইলেকট্রনিক্সের নাম দাও।" এ পর্যন্ত যা জানো তা দিয়ে লিখলে খালি list বানানো, লুপ, শর্ত যাচাই, add করা, এসব *ঘর-গোছানোর* লাইনই বেশি হয়, আর আসল প্রশ্নটা ভেতরে চাপা পড়ে যায়। নিজের object sort করা তো আরও ঝামেলার ছিল: শুধু "দাম দিয়ে তুলনা করো" বলার জন্য একটা পুরো (anonymous) ক্লাস লিখতে হতো।
>
> জাভা ৮ (২০১৪) দুটো জিনিস যোগ করেছে, যাতে লুপ *কীভাবে* চলবে না লিখে তুমি *কী* চাও সেটা লিখতে পারো। **Lambda** হলো একটুকরো আচরণ (একটা "ছোট্ট মেথড") সংক্ষেপে লেখার উপায়, যেটা মানের মতো এদিক-ওদিক পাঠানো যায়: `p -> p.getPrice() < 5000`। আর **stream** হলো একটা pipeline, যেটা lambda ব্যবহার করে ধাপে ধাপে collection প্রসেস করে। Stream দিয়ে লেখা কোড প্রায় ইংরেজি বাক্যের মতো পড়া যায়। আধুনিক জাভা কোডে (Spring, Android, যেকোনো কোম্পানির কোডবেস) এই স্টাইল সব জায়গায়, তাই এটা পড়তে ও লিখতে পারা জরুরি।

---

## 2. A real-world example: the product filter on a shopping app

Open any shopping app and use its filter panel: *Category: Electronics*, *Price: under 5000*, *Sort by: price, low to high*, *Show: top 3*. You're not telling the app *how* to loop through its database; you're choosing **rules**, and the app applies them one after another.

| On the app's screen | In Java streams |
|---|---|
| Tick "Electronics" | `.filter(p -> p.getCategory().equals("Electronics"))` |
| Set "under 5000" | `.filter(p -> p.getPrice() < 5000)` |
| "Sort by price" | `.sorted(Comparator.comparingDouble(Product::getPrice))` |
| "Show top 3" | `.limit(3)` |
| "Show names only" | `.map(Product::getName)` |
| The results page | `.collect(Collectors.toList())` |
| "12 results" | `.count()` |
| "No products found" | an empty `Optional` |

Each rule is a **lambda**; the chain of rules is a **stream**.

> **বাংলায়:** যেকোনো শপিং অ্যাপের ফিল্টার প্যানেল ব্যবহার করে দেখো: *Category: Electronics*, *Price: ৫০০০-এর কম*, *Sort by: দাম, কম থেকে বেশি*, *Show: সেরা ৩টি*। তুমি অ্যাপকে বলছ না ডাটাবেসের ওপর *কীভাবে* লুপ চালাতে হবে; তুমি শুধু **নিয়ম** বেছে দিচ্ছ, আর অ্যাপ একটার পর একটা নিয়ম প্রয়োগ করছে। জাভাতে প্রতিটি নিয়ম হলো একটা **lambda**, আর নিয়মগুলোর শিকল হলো একটা **stream**: টিক দেওয়া মানে `filter`, সাজানো মানে `sorted`, সেরা ৩টি মানে `limit(3)`, শুধু নাম দেখানো মানে `map`, ফলাফলের পাতা মানে `collect`, আর "কোনো পণ্য পাওয়া যায়নি" মানে একটা খালি `Optional`।

---

## 3. What are lambdas and streams?

A **lambda expression** is an anonymous function: a block of code with parameters and a body, but no name, no class around it, and no return type written out.

```java
(parameters) -> body
p -> p.getPrice() < 5000            // takes a Product, returns true/false
(a, b) -> a + b                     // takes two values, returns their sum
() -> System.out.println("Hi")      // takes nothing, returns nothing
```

A lambda can only be used where Java expects a **functional interface**: an interface with **exactly one abstract method** (you met these as a preview in the Interfaces topic). The lambda becomes the body of that one method.

A **stream** (`java.util.stream.Stream<T>`) is a sequence of elements that flows through a **pipeline** of operations:

```
source  ──►  intermediate operations  ──►  terminal operation
list.stream()   .filter(...).map(...).sorted(...)   .collect(...) / .count() / .forEach(...)
```

A stream **does not store data** and **does not change the original list**: it reads from it and produces a new result.

> **বাংলায়:** **Lambda expression** হলো নামহীন একটা function: প্যারামিটার আর body আছে, কিন্তু কোনো নাম নেই, চারপাশে কোনো ক্লাস নেই, return type-ও লিখতে হয় না। গঠন: `(parameters) -> body`। Lambda শুধু সেখানেই ব্যবহার করা যায় যেখানে জাভা একটা **functional interface** আশা করে, অর্থাৎ যে interface-এ **ঠিক একটা abstract method** আছে (Interfaces টপিকে এর প্রিভিউ দেখেছ)। Lambda-টাই সেই একমাত্র মেথডের body হয়ে যায়।
>
> **Stream** হলো এমন একটা উপাদানের ধারা, যেটা কয়েকটা ধাপের **pipeline**-এর মধ্য দিয়ে প্রবাহিত হয়: শুরুতে একটা source (`list.stream()`), মাঝে intermediate operation (`filter`, `map`, `sorted`), আর শেষে একটা terminal operation (`collect`, `count`, `forEach`)। Stream নিজে কোনো ডেটা **জমা রাখে না** এবং আসল list-কে **বদলায় না**; সেখান থেকে পড়ে নতুন ফলাফল তৈরি করে।

---

## 4. How lambdas and streams work

### 4.1 Functional interfaces

Any interface with exactly one abstract method can be implemented by a lambda. You can write your own:

```java
@FunctionalInterface
public interface DiscountRule {
    double apply(double price);
}

DiscountRule eidSale = price -> price * 0.80;   // the lambda IS the apply method
eidSale.apply(2500);                            // 2000.0
```

`@FunctionalInterface` is optional, but then the compiler checks that there really is only one abstract method. Most of the time you don't need your own: `java.util.function` has ready-made ones, all **generic** (from the previous topic):

| Interface | Method | Takes → returns | Example |
|---|---|---|---|
| `Predicate<T>` | `test` | `T` → `boolean` | `age -> age >= 18` |
| `Function<T, R>` | `apply` | `T` → `R` | `text -> text.length()` |
| `Consumer<T>` | `accept` | `T` → nothing | `msg -> System.out.println(msg)` |
| `Supplier<T>` | `get` | nothing → `T` | `() -> "OTP-4821"` |
| `Comparator<T>` (in `java.util`) | `compare` | `T, T` → `int` | `(a, b) -> Double.compare(a.getPrice(), b.getPrice())` |

> **বাংলায়:** ঠিক একটা abstract method আছে এমন যেকোনো interface lambda দিয়ে implement করা যায়, নিজেরটাও লিখতে পারো (যেমন `DiscountRule`)। `@FunctionalInterface` লেখা বাধ্যতামূলক নয়, তবে লিখলে কম্পাইলার যাচাই করে যে সত্যিই একটাই abstract method আছে। বেশিরভাগ সময় নিজের interface লাগে না: `java.util.function`-এ তৈরি করা কিছু আছে, আর সবগুলোই **generic**: `Predicate<T>` (T নিয়ে `boolean` দেয়, যাচাইয়ের জন্য), `Function<T, R>` (T নিয়ে R দেয়, রূপান্তরের জন্য), `Consumer<T>` (T নেয়, কিছু ফেরত দেয় না, যেমন প্রিন্ট করা), `Supplier<T>` (কিছু নেয় না, T দেয়), আর `Comparator<T>` (দুটো T তুলনা করে `int` দেয়)।

### 4.2 From anonymous class to lambda, step by step

Here's the journey for "compare two products by price":

**Step 1: an anonymous class** (a class with no name, created on the spot):

```java
Comparator<Product> byPrice = new Comparator<Product>() {
    @Override
    public int compare(Product a, Product b) {
        return Double.compare(a.getPrice(), b.getPrice());
    }
};
```

**Step 2: remove everything Java already knows.** `Comparator` has only one method, so the compiler already knows its name (`compare`), its return type (`int`), and that you're overriding it. Keep only the parameters and the body, and put `->` between them:

```java
Comparator<Product> byPrice = (Product a, Product b) -> {
    return Double.compare(a.getPrice(), b.getPrice());
};
```

**Step 3: drop the parameter types.** Java infers them from `Comparator<Product>`:

```java
Comparator<Product> byPrice = (a, b) -> {
    return Double.compare(a.getPrice(), b.getPrice());
};
```

**Step 4: if the body is a single expression, drop the braces, `return` and `;`:**

```java
Comparator<Product> byPrice = (a, b) -> Double.compare(a.getPrice(), b.getPrice());
```

**Step 5 (bonus): use a ready-made comparator with a method reference** (4.4):

```java
Comparator<Product> byPrice = Comparator.comparingDouble(Product::getPrice);
```

Five lines became one, and the one line says exactly what it means.

> **বাংলায়:** "দাম দিয়ে দুটো product তুলনা করো" কথাটার যাত্রা দেখো। **ধাপ ১:** anonymous class, অর্থাৎ নামহীন একটা ক্লাস, যেটা সেখানেই তৈরি হয়। **ধাপ ২:** জাভা যা আগে থেকেই জানে সব মুছে ফেলো: `Comparator`-এ একটাই মেথড, তাই এর নাম (`compare`), return type (`int`) আর override করার কথা কম্পাইলার নিজেই জানে; শুধু প্যারামিটার আর body রাখো, মাঝে `->` বসাও। **ধাপ ৩:** প্যারামিটারের টাইপ বাদ দাও, জাভা `Comparator<Product>` দেখে বুঝে নেয়। **ধাপ ৪:** body যদি একটাই expression হয়, তাহলে `{ }`, `return` আর `;` বাদ দাও। **ধাপ ৫ (বোনাস):** method reference দিয়ে তৈরি করা comparator ব্যবহার করো। পাঁচ লাইন হয়ে গেল এক লাইন, আর সেই এক লাইন ঠিক যা বোঝাতে চায় তা-ই বলে।

### 4.3 Lambda syntax rules

```java
() -> "Assalamu Alaikum!"                  // no parameters: empty brackets are required
price -> price * 0.80                      // one parameter: brackets are optional
(a, b) -> a + b                            // two or more: brackets are required
p -> {                                     // block body: several statements...
    double vat = p.getPrice() * 0.15;
    return p.getPrice() + vat;             // ...so you must write return
}
```

**The "effectively final" rule:** a lambda may *read* local variables from the surrounding method, but only if they never change after being set. A lambda can't change them either:

```java
int total = 0;
likes.forEach(n -> total = total + n);     // compile error!
```

Use a stream with `sum()` instead (4.11). (Fields of objects are fine to change, like `a.addInterest(0.05)` in `Practice.java`.)

> **বাংলায়:** প্যারামিটার না থাকলে খালি `()` লিখতেই হবে; একটা প্যারামিটার হলে bracket ঐচ্ছিক; দুই বা ততোধিক হলে bracket বাধ্যতামূলক। Body-তে একাধিক statement থাকলে `{ }` দিতে হবে এবং `return` লিখতে হবে। **"Effectively final" নিয়ম:** lambda চারপাশের মেথডের local ভেরিয়েবল *পড়তে* পারে, কিন্তু শুধু তখনই যখন সেই ভেরিয়েবলের মান একবার দেওয়ার পর আর কখনো বদলায় না; lambda নিজেও সেটা বদলাতে পারে না। তাই `forEach`-এর ভেতরে `total = total + n` লিখলে কম্পাইল error হয়; তার বদলে stream-এর `sum()` ব্যবহার করো। (তবে object-এর field বদলানো চলে, যেমন `Practice.java`-তে `a.addInterest(0.05)`।)

### 4.4 Method references `::`

When a lambda does nothing except call one existing method, you can name that method directly with `::`:

| Kind | Method reference | Same as the lambda |
|---|---|---|
| Static method | `Integer::parseInt` | `s -> Integer.parseInt(s)` |
| Instance method of a **particular** object | `System.out::println` | `x -> System.out.println(x)` |
| Instance method of **any** object of a type | `Product::getName` | `p -> p.getName()` |
| Constructor | `ArrayList::new` | `() -> new ArrayList<>()` |

```java
products.stream().map(Product::getName)      // each Product -> its name
names.forEach(System.out::println);          // print each name
```

Note: no brackets after the method name. `Product::getName()` is a syntax error.

> **বাংলায়:** কোনো lambda যদি শুধু একটা বিদ্যমান মেথড ডাকা ছাড়া আর কিছু না করে, তাহলে `::` দিয়ে সরাসরি সেই মেথডের নাম লেখা যায়। চার ধরনের method reference আছে: static মেথড (`Integer::parseInt`), নির্দিষ্ট একটা object-এর মেথড (`System.out::println`), কোনো টাইপের যেকোনো object-এর মেথড (`Product::getName`, মানে "প্রতিটি product-এর `getName()` ডাকো"), আর constructor (`ArrayList::new`)। খেয়াল রেখো, মেথডের নামের পরে `()` হবে না; `Product::getName()` লিখলে syntax error।

### 4.5 `forEach`, `removeIf` and `sort` on lists

Lists themselves accept lambdas, no stream needed:

```java
cart.forEach(item -> System.out.println(item));    // do something with every element
cart.forEach(System.out::println);                 // the same, with a method reference
accounts.removeIf(a -> a.getBalance() == 0);       // safe removal, no Iterator needed
products.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));   // sort in place
```

`removeIf` is the modern answer to the `ConcurrentModificationException` problem from the Collections topic.

> **বাংলায়:** List নিজেই lambda নিতে পারে, stream লাগে না: `forEach` প্রতিটি element-এর ওপর কাজ করে, `removeIf` শর্ত মিললে মুছে দেয় (Iterator ছাড়াই নিরাপদে), আর `sort` list-টাকে সেখানেই সাজিয়ে দেয়। Collections টপিকের `ConcurrentModificationException` সমস্যার আধুনিক সমাধান হলো `removeIf`।

### 4.6 Comparators with lambdas

The `Comparator` interface has helpful static and default methods that build comparators for you:

```java
Comparator.comparing(Product::getName)                  // by name, A to Z (any Comparable value)
Comparator.comparingDouble(Product::getPrice)           // by a double value
Comparator.comparingInt(Post::getLikes)                 // by an int value
Comparator.comparingDouble(Student::getCgpa).reversed() // highest first
Comparator.comparingDouble(Student::getCgpa).reversed()
          .thenComparing(Student::getName)              // tie? then by name
```

Use these instead of writing `a.getPrice() - b.getPrice()` yourself: subtraction doesn't even compile for `double`s and can overflow for big `int`s.

> **বাংলায়:** `Comparator` interface-এ কিছু সাহায্যকারী মেথড আছে, যেগুলো তোমার জন্য comparator বানিয়ে দেয়: `comparing` (নাম দিয়ে A থেকে Z), `comparingDouble` আর `comparingInt` (সংখ্যা দিয়ে), `reversed()` (উল্টো ক্রম, যেমন সবচেয়ে বেশি CGPA আগে), আর `thenComparing` (সমান হলে দ্বিতীয় শর্ত দিয়ে)। নিজে `a.getPrice() - b.getPrice()` লিখো না: `double`-এর ক্ষেত্রে এটা কম্পাইলই হয় না, আর বড় `int`-এ overflow হতে পারে।

### 4.7 Streams: source, intermediate, terminal

```java
long count = products.stream()          // 1. SOURCE: start a stream from a collection
        .filter(p -> p.getStock() > 0)  // 2. INTERMEDIATE: returns another stream
        .count();                       // 3. TERMINAL: produces the final result
```

Three facts to remember:

1. **Intermediate operations are lazy.** `filter`, `map` and `sorted` do nothing until a terminal operation (`collect`, `count`, `sum`, `forEach`, …) asks for a result. A stream with no terminal operation never runs.
2. **A stream can be used only once.** After the terminal operation, it's finished; call `products.stream()` again to start a new one.
3. **The source is not changed.** Filtering a stream doesn't remove anything from the list.

> **বাংলায়:** প্রতিটি stream-এর তিন অংশ: **source** (collection থেকে `stream()` দিয়ে শুরু), **intermediate** operation (আরেকটা stream ফেরত দেয়, যেমন `filter`, `map`), আর **terminal** operation (চূড়ান্ত ফলাফল দেয়, যেমন `count`, `collect`)। তিনটি কথা মনে রাখো: (১) intermediate operation **অলস (lazy)**: কোনো terminal operation ফলাফল না চাওয়া পর্যন্ত এরা কিছুই করে না; terminal operation ছাড়া stream কখনো চলেই না। (২) একটা stream **একবারই** ব্যবহার করা যায়; আবার লাগলে নতুন করে `stream()` ডাকো। (৩) **আসল list বদলায় না**; filter করলে list থেকে কিছু মুছে যায় না।

### 4.8 `filter` and `map`

```java
.filter(p -> p.getPrice() < 5000)    // KEEP the elements for which the lambda returns true
.map(Product::getName)               // TRANSFORM each element into something else
```

`filter` takes a `Predicate` and changes **how many** elements there are (never their type). `map` takes a `Function` and changes **what** each element is (a `Stream<Product>` becomes a `Stream<String>`), but never how many.

> **বাংলায়:** `filter` একটা `Predicate` নেয়, আর যেগুলোর জন্য lambda `true` দেয় শুধু সেগুলো **রাখে**; এতে element-এর **সংখ্যা** বদলায়, টাইপ নয়। `map` একটা `Function` নেয়, আর প্রতিটি element-কে অন্য কিছুতে **রূপান্তর** করে (যেমন `Stream<Product>` থেকে `Stream<String>`); এতে প্রতিটি element *কী* সেটা বদলায়, সংখ্যা নয়।

### 4.9 `sorted`, `distinct`, `limit`

```java
.sorted()                                            // natural order (numbers, Strings A-Z)
.sorted(Comparator.comparingDouble(Product::getPrice).reversed())   // your own order
.distinct()                                          // remove duplicates (uses equals)
.limit(3)                                            // keep only the first 3
```

> **বাংলায়:** `sorted()` স্বাভাবিক ক্রমে সাজায় (সংখ্যা ছোট থেকে বড়, String A থেকে Z), আর comparator দিলে তোমার দেওয়া ক্রমে। `distinct()` duplicate বাদ দেয়। `limit(3)` শুধু প্রথম ৩টি রাখে; `sorted`-এর পরে `limit` দিলে "সেরা ৩টি" পাওয়া যায়।

### 4.10 `collect`: turn the stream back into a collection

```java
List<String> names = products.stream()
        .map(Product::getName)
        .collect(Collectors.toList());              // a List (import java.util.stream.Collectors)

String joined = names.stream().collect(Collectors.joining(", "));   // "Mouse, Keyboard, ..."
```

Since Java 16 there's also the shorter `.toList()`, which returns a list you **can't modify**. This course uses `collect(Collectors.toList())` because you'll see it in most books and older code.

> **বাংলায়:** `collect` stream-কে আবার collection-এ ফিরিয়ে আনে: `Collectors.toList()` দিয়ে একটা `List`, আর `Collectors.joining(", ")` দিয়ে সব String কমা দিয়ে জুড়ে একটা String। জাভা ১৬ থেকে ছোট রূপ `.toList()`-ও আছে, তবে সেটা এমন list দেয় যেটা বদলানো যায় না। বেশিরভাগ বই আর পুরোনো কোডে `collect(Collectors.toList())` দেখবে, তাই এই কোর্সে সেটাই ব্যবহার করছি।

### 4.11 Counting and number crunching

```java
long inStock = products.stream().filter(p -> p.getStock() > 0).count();

int totalLikes = posts.stream().mapToInt(Post::getLikes).sum();
double average = posts.stream().mapToInt(Post::getLikes).average().orElse(0);
double value   = products.stream().mapToDouble(p -> p.getPrice() * p.getStock()).sum();

Optional<Post> mostLiked = posts.stream().max(Comparator.comparingInt(Post::getLikes));
boolean anyFree  = products.stream().anyMatch(p -> p.getPrice() == 0);
boolean allRated = products.stream().allMatch(p -> p.getRating() > 0);
```

`sum()` and `average()` exist only on **number streams** (`IntStream`, `DoubleStream`), so first convert with `mapToInt` or `mapToDouble`. `average()` returns an `OptionalDouble`, because the average of zero elements doesn't exist: `orElse(0)` gives a fallback.

> **বাংলায়:** `count()` কয়টা element আছে গোনে (ফলাফল `long`)। `sum()` আর `average()` শুধু **সংখ্যার stream**-এ (`IntStream`, `DoubleStream`) আছে, তাই আগে `mapToInt` বা `mapToDouble` দিয়ে রূপান্তর করতে হয়। `average()` ফেরত দেয় `OptionalDouble`, কারণ শূন্যটা element-এর গড় হয় না; `orElse(0)` বিকল্প মান দেয়। `max`/`min` comparator নিয়ে সবচেয়ে বড়/ছোট element দেয় (একটা `Optional`-এ মুড়ে), আর `anyMatch`/`allMatch` বলে কোনো একটা বা সবগুলো শর্ত মানে কিনা।

### 4.12 `Optional` (brief)

Some questions might have **no answer**: "the first toy in the shop" when there are no toys. Instead of returning `null` (and risking a `NullPointerException`), stream operations like `findFirst`, `max` and `min` return an **`Optional<T>`**: a box that either holds one value or is empty.

```java
Optional<String> firstToy = products.stream()
        .filter(p -> p.getCategory().equals("Toys"))
        .map(Product::getName)
        .findFirst();

firstToy.isPresent();                 // false
firstToy.orElse("No toys found");     // the value, or this default if empty
firstToy.ifPresent(name -> System.out.println(name));   // runs only if there is a value
firstToy.get();                       // the value, but CRASHES if empty: check isPresent() first
```

> **বাংলায়:** কিছু প্রশ্নের **কোনো উত্তর নাও থাকতে পারে**, যেমন দোকানে কোনো খেলনাই না থাকলে "প্রথম খেলনা কোনটা?"। তখন `null` ফেরত দিলে `NullPointerException`-এর ঝুঁকি থাকে, তাই `findFirst`, `max`, `min` ফেরত দেয় একটা **`Optional<T>`**: এমন একটা বাক্স, যেখানে হয় একটা মান আছে, নয়তো খালি। `isPresent()` বলে মান আছে কিনা, `orElse(...)` মান না থাকলে ডিফল্ট দেয়, `ifPresent(...)` মান থাকলেই শুধু কাজ করে, আর `get()` মান দেয় কিন্তু খালি হলে ক্র্যাশ করে, তাই আগে `isPresent()` দেখে নাও।

---

## 5. The code: `Main.java` and `Product.java`, line by line

Open `Main.java` and `Product.java` next to this file. `Product` is a plain class with private fields (`name`, `category`, `price`, `rating`, `stock`), getters and a `toString()`. Here is what each important line in `Main.java` does.

---

```java
List<Product> products = new ArrayList<>();
```

The interface type `List` on the left and the class `ArrayList` on the right, the professional style from the Collections topic.

> **বাংলায়:** বাম পাশে interface টাইপ `List`, ডান পাশে ক্লাস `ArrayList`: Collections টপিকে দেখা পেশাদার স্টাইল।

---

```java
Collections.sort(copy1, new Comparator<Product>() {
    @Override
    public int compare(Product a, Product b) {
        return Double.compare(a.getPrice(), b.getPrice());
    }
});
```

(STEP 2a.) The **old way**: an anonymous class that implements `Comparator<Product>`. `Double.compare(x, y)` returns a negative number if `x < y`, zero if equal, positive if `x > y`, exactly what `compare` must return.

> **বাংলায়:** (STEP 2a।) **পুরোনো পদ্ধতি**: `Comparator<Product>` implement করা একটা anonymous class। `Double.compare(x, y)` দেয় ঋণাত্মক সংখ্যা যদি `x < y`, শূন্য যদি সমান, আর ধনাত্মক যদি `x > y`; `compare` মেথডকে ঠিক এটাই ফেরত দিতে হয়।

---

```java
copy2.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));
```

(STEP 2b.) **The same comparator as a lambda.** `(a, b)` are the two products; everything else the compiler already knew. `copy2.sort(...)` is the list's own sort method, which takes a `Comparator`.

> **বাংলায়:** (STEP 2b।) **একই comparator, lambda হিসেবে।** `(a, b)` হলো দুটো product; বাকি সবকিছু কম্পাইলার আগে থেকেই জানত। `copy2.sort(...)` হলো list-এর নিজের sort মেথড, যেটা একটা `Comparator` নেয়।

---

```java
byPrice.sort(Comparator.comparingDouble(Product::getPrice));
```

(STEP 2c.) Read it as *"sort by comparing each product's `getPrice()`"*. `Product::getPrice` is a method reference meaning `p -> p.getPrice()`.

> **বাংলায়:** (STEP 2c।) পড়বে এভাবে: "প্রতিটি product-এর `getPrice()` তুলনা করে সাজাও"। `Product::getPrice` হলো method reference, যার মানে `p -> p.getPrice()`।

---

```java
byPrice.forEach(p -> System.out.println(String.format("%9.1f", p.getPrice()) + "  " + p.getName()));
```

(STEP 3.) `forEach` takes a `Consumer<Product>`: a lambda that receives each product and returns nothing. `String.format("%9.1f", …)` right-aligns the price in 9 characters so the column lines up.

> **বাংলায়:** (STEP 3।) `forEach` একটা `Consumer<Product>` নেয়: এমন lambda, যেটা প্রতিটি product পায় আর কিছু ফেরত দেয় না। `String.format("%9.1f", …)` দামটাকে ৯ ঘরের মধ্যে ডান দিকে সাজায়, যাতে কলাম সোজা থাকে।

---

```java
List<Product> cheapElectronics = products.stream()
        .filter(p -> p.getCategory().equals("Electronics"))
        .filter(p -> p.getPrice() < 5000)
        .collect(Collectors.toList());
```

(STEP 4.) **The most important pattern in this lesson.** Start a stream, keep only the elements that pass both tests, and collect the survivors into a new `List`. Each `filter` takes a `Predicate<Product>`. Writing each rule on its own line keeps the pipeline readable.

> **বাংলায়:** (STEP 4।) **এই লেসনের সবচেয়ে গুরুত্বপূর্ণ প্যাটার্ন।** একটা stream শুরু করো, দুটো পরীক্ষাতেই পাস করা element-গুলো রাখো, আর টিকে থাকাগুলো একটা নতুন `List`-এ জড়ো করো। প্রতিটি `filter` একটা `Predicate<Product>` নেয়। প্রতিটি নিয়ম আলাদা লাইনে লিখলে pipeline পড়তে সহজ হয়।

---

```java
cheapElectronics.forEach(System.out::println);
```

A method reference to `println` on the particular object `System.out`. Printing a `Product` calls its `toString()`, which gives `Wireless Mouse (Tk 850.0)`.

> **বাংলায়:** নির্দিষ্ট object `System.out`-এর `println` মেথডের method reference। `Product` প্রিন্ট করলে তার `toString()` ডাকা হয়, তাই `Wireless Mouse (Tk 850.0)` আসে।

---

```java
.map(Product::getName)
```

(STEP 5.) After `filter`, we still have products; `map` turns each `Product` into its name, so the stream becomes a `Stream<String>` and the result a `List<String>`.

> **বাংলায়:** (STEP 5।) `filter`-এর পরেও আমাদের হাতে product-ই থাকে; `map` প্রতিটি `Product`-কে তার নামে রূপান্তর করে, ফলে stream হয়ে যায় `Stream<String>`, আর ফলাফল `List<String>`।

---

```java
.sorted(Comparator.comparingDouble(Product::getPrice).reversed())
.limit(3)
```

(STEP 6.) Sort from most to least expensive, then keep the first three. The order matters: `limit(3)` before `sorted` would give "three products, sorted", not "the top three".

> **বাংলায়:** (STEP 6।) সবচেয়ে দামি থেকে কম দামি সাজাও, তারপর প্রথম তিনটি রাখো। ক্রমটা গুরুত্বপূর্ণ: `sorted`-এর আগে `limit(3)` দিলে পেতে "যেকোনো তিনটি, সাজানো", "সেরা তিনটি" নয়।

---

```java
double stockValue = products.stream()
        .mapToDouble(p -> p.getPrice() * p.getStock())
        .sum();
double averageRating = products.stream()
        .mapToDouble(Product::getRating)
        .average()
        .orElse(0.0);
```

(STEP 7.) `mapToDouble` turns each product into one `double` (here: its stock value), giving a `DoubleStream` that has `sum()` and `average()`. `average()` returns an `OptionalDouble`; `orElse(0.0)` unwraps it.

> **বাংলায়:** (STEP 7।) `mapToDouble` প্রতিটি product-কে একটা `double`-এ রূপান্তর করে (এখানে তার স্টকের মূল্য), ফলে পাওয়া যায় একটা `DoubleStream`, যেখানে `sum()` আর `average()` আছে। `average()` দেয় `OptionalDouble`; `orElse(0.0)` সেটা খুলে আসল সংখ্যা দেয়।

---

```java
Optional<Product> cheapestBook = products.stream()
        .filter(p -> p.getCategory().equals("Books"))
        .min(Comparator.comparingDouble(Product::getPrice));
...
System.out.println("firstToy.orElse(...)  : " + firstToy.orElse("No toys found"));
```

(STEP 8.) `min` might find nothing (if there were no books), so it returns an `Optional`. Printing an `Optional` directly shows `Optional[...]` or `Optional.empty`; use `isPresent()`/`get()` or `orElse(...)` to get the value out.

> **বাংলায়:** (STEP 8।) `min` কিছু নাও পেতে পারে (কোনো বই না থাকলে), তাই ফেরত দেয় `Optional`। `Optional` সরাসরি প্রিন্ট করলে `Optional[...]` বা `Optional.empty` দেখায়; ভেতরের মান বের করতে `isPresent()`/`get()` বা `orElse(...)` ব্যবহার করো।

---

## 6. Expected output

Output of `java Main.java`:

```
=== STEP 1: 8 products in the catalogue ===

=== STEP 2: Sorting by price, three ways ===
Anonymous class  -> cheapest: Data Structures Book
Lambda           -> cheapest: Data Structures Book
Method reference -> cheapest: Data Structures Book

=== STEP 3: forEach (sorted by price) ===
    780.0  Data Structures Book
    850.0  Wireless Mouse
    950.0  Java Programming Book
   1600.0  Backpack
   2200.0  Cotton Panjabi
   4500.0  Mechanical Keyboard
   6800.0  Smart Watch
  12500.0  Headphones

=== STEP 4: Electronics under 5000 Tk ===
Wireless Mouse (Tk 850.0)
Mechanical Keyboard (Tk 4500.0)

=== STEP 5: Names of products rated 4.5 or more ===
[Wireless Mouse, Mechanical Keyboard, Headphones, Java Programming Book]

=== STEP 6: Top 3 most expensive ===
  Headphones (Tk 12500.0)
  Smart Watch (Tk 6800.0)
  Mechanical Keyboard (Tk 4500.0)

=== STEP 7: Numbers ===
Products in stock : 6
Total stock value : 268550.0
Average rating    : 4.40

=== STEP 8: Optional ===
cheapestBook          : Optional[Data Structures Book (Tk 780.0)]
Cheapest book         : Data Structures Book
firstToy              : Optional.empty
firstToy.orElse(...)  : No toys found

Original first product is still: Wireless Mouse
```

**Why does the original list still start with Wireless Mouse?** Every sort in STEP 2 worked on a **copy** (`new ArrayList<>(products)`), and streams never change their source. The filters, maps and sorts all produced *new* results.

**Why `Optional[...]` and `Optional.empty`?** That's how an `Optional` prints itself: the box, not just the value. Use `get()` (after checking) or `orElse(...)` to take the value out.

> **বাংলায়:** আসল list এখনো Wireless Mouse দিয়েই শুরু, কারণ STEP 2-এর প্রতিটি sort হয়েছে একটা **কপির** ওপর (`new ArrayList<>(products)`), আর stream কখনো তার source বদলায় না; সব filter, map, sort *নতুন* ফলাফল তৈরি করেছে। আর `Optional` প্রিন্ট করলে শুধু মান নয়, পুরো বাক্সটাই দেখায়: `Optional[...]` বা `Optional.empty`। মান বের করতে (যাচাই করে) `get()` বা `orElse(...)` ব্যবহার করো।

Output of `java Practice.java`:

```
=== Example 1: Functional Interfaces ===
Eid sale (20% off): 2500.0 -> 2000.0
Flat 100 Tk off: 2500.0 -> 2400.0
No discount: 2500.0 -> 2500.0
canVote.test(17)       : false
wordCount.apply(...)   : 4
  [Notification] Your order has been shipped
greeting.get()         : Assalamu Alaikum!

=== Example 2: Top Students ===
Top 3:
  Rakib Hossain (BBA, 3.92)
  Sabbir Hossain Robin (CSE, 3.92)
  Mehedi Hasan (EEE, 3.88)
CSE students (A-Z) : [Farhana Akter, Sabbir Hossain Robin, Sadia Islam]
CSE average CGPA   : 3.62
Dean's list (3.75+): 4
Anyone with 4.00?  : false
Everyone above 3.0?: true
EEE students       : Tanvir Hasan, Mehedi Hasan

=== Example 3: Post Statistics ===
Total likes      : 610
Average likes    : 122.0
Most liked       : robin.codes: "Finished my first Java project!" (240 likes, 18 shares)
Viral (100+)     : [Finished my first Java project!, Lambdas explained in 1 minute]
Authors          : [rahim_dev, robin.codes, tanvir99]
Best engagement  : Lambdas explained in 1 minute

=== Example 4: Method References ===
Sum of prices: 2600
JAVA
OOP
STREAMS
Wishlist: [Smart Watch, Headphones]

=== Example 5: Banking ===
  AC-102 Karim: 8400.0
  AC-101 Rahim: 52500.0
  AC-103 Sumi: 12600.0
Money in the bank: 73500.0
Owner of AC-102  : Karim
Owner of AC-999  : No such account
```

**Why is Rakib before Robin?** Both have 3.92. `.reversed()` puts the highest CGPA first, and `.thenComparing(Student::getName)` breaks the tie alphabetically: "Rakib Hossain" starts with R, "Sabbir Hossain Robin" with S.

**Why is "most liked" different from "best engagement"?** Robin's post has more likes (240), but Tanvir's has many more shares: 180 + 2 × 50 = 280 beats 240 + 2 × 18 = 276.

**Where did Jabbar go?** His balance was 0, so `removeIf` deleted his account before the interest and sorting steps.

> **বাংলায়:** Rakib আর Robin দুজনেরই CGPA 3.92; `.reversed()` বেশি CGPA আগে আনে, আর সমান হলে `.thenComparing(Student::getName)` নামের বর্ণানুক্রমে ঠিক করে। "Rakib Hossain" শুরু হয় R দিয়ে আর "Sabbir Hossain Robin" S দিয়ে, তাই Rakib আগে। "সবচেয়ে বেশি লাইক" আর "সেরা engagement" আলাদা, কারণ Robin-এর পোস্টে লাইক বেশি (240) হলেও Tanvir-এর পোস্ট অনেক বেশি share হয়েছে: 180 + 2 × 50 = 280, যা 240 + 2 × 18 = 276-এর চেয়ে বেশি। আর Jabbar-এর ব্যালেন্স ছিল 0, তাই interest আর sort-এর আগেই `removeIf` তার অ্যাকাউন্ট মুছে দিয়েছে।

---

## 7. Common mistakes and how to fix them

These are the **real** messages Java prints (the runtime ones are shown without the long stack trace).

| # | Mistake | Java says | Fix |
|---|---|---|---|
| 1 | Changing a local variable inside a lambda: `likes.forEach(n -> total = total + n);` | `local variables referenced from a lambda expression must be final or effectively final` | Let the stream compute it: `int total = likes.stream().mapToInt(n -> n).sum();` |
| 2 | Using a stream twice | Runtime: `IllegalStateException: stream has already been operated upon or closed` | Call `list.stream()` again for each pipeline |
| 3 | Forgetting the terminal operation: `names.stream().map(String::toUpperCase);` | No error, and **nothing happens**: the list prints unchanged; a `filter` with a `println` inside printed nothing | End with `collect`, `forEach`, `count`… (and remember streams never change the source) |
| 4 | A lambda for an interface with two abstract methods | `incompatible types: Calculator is not a functional interface` / `multiple non-overriding abstract methods found in interface Calculator` | Only interfaces with exactly **one** abstract method work with lambdas |
| 5 | Storing `average()` directly in a `double` | `incompatible types: OptionalDouble cannot be converted to double` | `.average().orElse(0.0)` |
| 6 | Calling `get()` on an empty `Optional` | Runtime: `NoSuchElementException: No value present` | Check `isPresent()` first, or use `orElse(...)` |
| 7 | A block body without `return`: `x -> { x > 5; }` | `not a statement` | `x -> x > 5` or `x -> { return x > 5; }` |
| 8 | Forgetting `import java.util.stream.Collectors;` | `cannot find symbol … symbol: variable Collectors` | Add the import |
| 9 | `sum()` on a normal stream: `.map(Product::getStock).sum()` | `cannot find symbol … symbol: method sum() … location: interface Stream<Integer>` | Use `mapToInt(Product::getStock).sum()` |
| 10 | Subtracting doubles in a comparator: `(a, b) -> a.getPrice() - b.getPrice()` | `incompatible types: bad return type in lambda expression` / `possible lossy conversion from double to int` | `Double.compare(a.getPrice(), b.getPrice())` or `Comparator.comparingDouble(Product::getPrice)` |
| 11 | Brackets in a method reference: `Product::getPrice()` | `')' or ',' expected` | `Product::getPrice` |
| 12 | `removeIf` (or `add`, `sort`) on a `List.of(...)` list | Runtime: `java.lang.UnsupportedOperationException` | `List.of` lists are fixed; copy first: `new ArrayList<>(List.of(...))` |

**Tip:** when a stream gives a confusing compile error, split the pipeline into steps with a variable after each one (`Stream<Product> step1 = …;`). The compiler then tells you exactly which step has the wrong type.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: lambda-র ভেতরে local ভেরিয়েবল বদলানো (effectively final নিয়ম); একই stream দুইবার ব্যবহার করা; terminal operation ভুলে যাওয়া (তখন কোনো error নেই, কিন্তু কিছুই ঘটে না); দুই abstract method-ওয়ালা interface-এ lambda দেওয়া; `average()`-এর ফলাফল সরাসরি `double`-এ রাখা (`orElse` লাগবে); খালি `Optional`-এ `get()` ডাকা; block body-তে `return` না লেখা; `Collectors` import না করা; সাধারণ stream-এ `sum()` ডাকা (আগে `mapToInt`); comparator-এ double বিয়োগ করা; method reference-এ `()` লেখা; আর `List.of(...)` দিয়ে বানানো list-এ `removeIf` বা `add` করা (এই list বদলানো যায় না)।
>
> Stream-এ বিভ্রান্তিকর কম্পাইল error পেলে pipeline-টা কয়েক ধাপে ভাগ করো, প্রতিটি ধাপের পরে একটা ভেরিয়েবলে রাখো; তখন কম্পাইলার ঠিক কোন ধাপে টাইপ ভুল সেটা বলে দেবে।

---

## 8. Comparing similar ideas

### Anonymous class vs lambda vs method reference

| | Anonymous class | Lambda | Method reference |
|---|---|---|---|
| Example | `new Comparator<Product>() { public int compare(…) {…} }` | `(a, b) -> Double.compare(a.getPrice(), b.getPrice())` | `Comparator.comparingDouble(Product::getPrice)` |
| Length | Long | Short | Shortest |
| Works with | Any interface or abstract class, any number of methods | Functional interfaces only | Functional interfaces, when the lambda just calls one method |
| Can have fields/state | Yes | No | No |

> **বাংলায়:** Anonymous class লম্বা, কিন্তু যেকোনো interface বা abstract class (একাধিক মেথডসহ) implement করতে পারে, আর নিজের field রাখতে পারে। Lambda ছোট, কিন্তু শুধু functional interface-এর জন্য। Method reference সবচেয়ে ছোট, যখন lambda শুধু একটা মেথড ডাকে। একই কাজের তিনটি রূপ; যেটা সবচেয়ে পরিষ্কার পড়া যায় সেটা বেছে নাও।

### Loop vs stream

| | `for` loop | Stream |
|---|---|---|
| Style | **How**: step-by-step instructions | **What**: a chain of rules |
| Changing the source | Easy (and risky) | Never changes the source |
| `break` / early exit | Yes | Use `findFirst`, `anyMatch`, `limit` |
| Changing local variables | Yes | No (effectively final) |
| Best for | Simple logic, changing things, index-based work | Filtering, transforming, summarising data |

Streams are not "always better". A plain loop is fine, and sometimes clearer. Use streams when the task is naturally *filter → transform → summarise*.

> **বাংলায়:** লুপে তুমি লেখো *কীভাবে* (ধাপে ধাপে নির্দেশ), stream-এ লেখো *কী* (নিয়মের শিকল)। লুপ source বদলাতে পারে, `break` দিতে পারে, local ভেরিয়েবল বদলাতে পারে; stream এগুলো করে না, বরং `findFirst`, `anyMatch`, `limit` দিয়ে আগেভাগে থামে। Stream সবসময় "ভালো" নয়: সাধারণ লুপও ঠিক আছে, কখনো কখনো বেশি পরিষ্কার। কাজটা যখন স্বাভাবিকভাবেই *filter → রূপান্তর → সারাংশ*, তখন stream ব্যবহার করো।

### Intermediate vs terminal operations

| | Intermediate | Terminal |
|---|---|---|
| Returns | Another stream | A result (`List`, `long`, `double`, `Optional`, nothing) |
| Runs when called? | No, lazy | Yes, and triggers the whole pipeline |
| How many per pipeline | Any number | Exactly one, at the end |
| Examples | `filter`, `map`, `mapToInt`, `sorted`, `distinct`, `limit` | `collect`, `forEach`, `count`, `sum`, `average`, `max`, `min`, `findFirst`, `anyMatch`, `allMatch` |

> **বাংলায়:** Intermediate operation আরেকটা stream ফেরত দেয়, অলস (ডাকলেই চলে না), আর যত খুশি দেওয়া যায়। Terminal operation ফলাফল দেয়, পুরো pipeline চালু করে, আর শেষে ঠিক একটাই থাকে। পরীক্ষায় উদাহরণসহ এই পার্থক্য জিজ্ঞেস করা হতে পারে।

### `filter` vs `map`

| | `filter` | `map` |
|---|---|---|
| Takes | `Predicate<T>` (returns boolean) | `Function<T, R>` (returns a new value) |
| Changes the number of elements? | Yes (some are dropped) | No |
| Changes the type of elements? | No | Can (`Product` → `String`) |

> **বাংলায়:** `filter` একটা `Predicate` নেয় আর কিছু element বাদ দেয়, তাই সংখ্যা বদলায়, টাইপ নয়। `map` একটা `Function` নেয় আর প্রতিটি element রূপান্তর করে, তাই টাইপ বদলাতে পারে, সংখ্যা নয়।

### `Predicate` vs `Function` vs `Consumer` vs `Supplier`

| Interface | Input | Output | Used by |
|---|---|---|---|
| `Predicate<T>` | one `T` | `boolean` | `filter`, `removeIf`, `anyMatch` |
| `Function<T, R>` | one `T` | one `R` | `map` |
| `Consumer<T>` | one `T` | nothing | `forEach` |
| `Supplier<T>` | nothing | one `T` | `ArrayList::new`, factories |

> **বাংলায়:** `Predicate` একটা ইনপুট নিয়ে হ্যাঁ/না দেয় (`filter`, `removeIf`-এ লাগে); `Function` একটা ইনপুট নিয়ে নতুন মান দেয় (`map`-এ লাগে); `Consumer` ইনপুট নেয় কিন্তু কিছু ফেরত দেয় না (`forEach`-এ লাগে); `Supplier` কিছু নেয় না, শুধু একটা মান দেয়।

### `null` vs `Optional`

| | Returning `null` | Returning `Optional<T>` |
|---|---|---|
| "No result" looks like | `null`, which looks like a normal value | `Optional.empty`, clearly "maybe nothing" |
| Forgetting to check | `NullPointerException` somewhere later | The type reminds you to check |
| Default value | `x != null ? x : "default"` | `opt.orElse("default")` |

> **বাংলায়:** `null` ফেরত দিলে সেটা দেখতে সাধারণ মানের মতোই, আর যাচাই করতে ভুলে গেলে পরে কোথাও `NullPointerException` হয়। `Optional` ফেরত দিলে টাইপ দেখেই বোঝা যায় "হয়তো কিছু নেই", আর `orElse` দিয়ে সহজে ডিফল্ট মান দেওয়া যায়।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/05-Advanced/04-Lambdas-and-Streams"

java Main.java       # the product filter
java Practice.java   # the five extra examples
```

`java Main.java` compiles `Product.java` automatically, and `java Practice.java` compiles the classes it uses (Java 22+). The classic `javac *.java` then `java Main` also works but leaves `.class` files behind.

**In VS Code:** open `Main.java` or `Practice.java` and click the small **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। `java Main.java` নিজেই `Product.java` কম্পাইল করে নেয়, আর `java Practice.java` তার দরকারি ক্লাসগুলো (জাভা ২২+)। পুরোনো পদ্ধতি `javac *.java` তারপর `java Main`-ও চলে, তবে `.class` ফাইল থেকে যায়। VS Code-এ `main`-এর ওপরে **Run** ক্লিক করলেও চলবে।

---

## 10. Looking ahead

- **06-Design-Patterns:** `DiscountRule` in `Practice.java` is really the **Strategy** pattern: different behaviours behind one interface, chosen at runtime. With lambdas, each strategy is one line. You'll also see lambdas as event listeners in the **Observer** pattern. The next stop is **01-Singleton**.
- **07-Projects:** reports in your banking, e-commerce and social media apps ("top 5 customers", "total sales this month", "posts with more than 100 likes") are natural stream pipelines.
- **Back to File I/O:** `Files.readAllLines(path).stream()` (or `Files.lines(path)`) lets you load a CSV file, `map` each line to an object, and `filter` it, all in one pipeline.
- **Beyond this course:** `Collectors.groupingBy` (e.g. average CGPA per department in one line) and parallel streams are the next things to explore once you're comfortable here.

> **বাংলায়:** **Design Patterns**-এ দেখবে `Practice.java`-র `DiscountRule` আসলে **Strategy** প্যাটার্ন: এক interface-এর পেছনে নানা আচরণ, যেটা রান করার সময় বেছে নেওয়া হয়; lambda দিয়ে প্রতিটি strategy মাত্র এক লাইন। **Observer** প্যাটার্নেও event listener হিসেবে lambda দেখবে। পরের টপিক **01-Singleton**। **Projects**-এ "সেরা ৫ কাস্টমার", "এই মাসের মোট বিক্রি", "১০০-এর বেশি লাইকের পোস্ট" এসব রিপোর্ট stream দিয়েই সহজে বানাবে। File I/O-এর সাথে মিলিয়ে `Files.readAllLines(path).stream()` দিয়ে CSV ফাইল লোড করে প্রতিটি লাইন `map` করে object বানানো আর `filter` করা যায়, এক pipeline-এই। আর এখানে স্বচ্ছন্দ হয়ে গেলে `Collectors.groupingBy` (যেমন এক লাইনে প্রতিটি ডিপার্টমেন্টের গড় CGPA) আর parallel stream শিখে দেখতে পারো।

---

## 11. Quick revision notes

- A **lambda** is a short anonymous function: `(parameters) -> body`. It implements a **functional interface** (exactly one abstract method).
- Built-ins: `Predicate<T>` (test → boolean), `Function<T, R>` (apply), `Consumer<T>` (accept), `Supplier<T>` (get).
- Anonymous class → lambda: keep parameters and body, add `->`, drop types; single expression → no `{}`, no `return`.
- Lambdas can only use local variables that are **effectively final**.
- Method references: `Class::staticMethod`, `object::method`, `Class::instanceMethod`, `Class::new`. No `()`.
- Lists: `forEach`, `removeIf`, `sort(comparator)`. Comparators: `Comparator.comparing…(…)`, `.reversed()`, `.thenComparing(…)`.
- Stream = **source → intermediate (lazy) → terminal**. Single use; never changes the source.
- `filter` keeps (Predicate), `map` transforms (Function), `sorted`, `distinct`, `limit`, `collect(Collectors.toList())`, `count()`.
- `sum()`/`average()` need `mapToInt`/`mapToDouble`; `average()` returns `OptionalDouble` → `.orElse(0)`.
- `findFirst`, `max`, `min` return `Optional`: use `isPresent()`, `orElse()`, `ifPresent()`; `get()` on empty crashes.
- **Exam tip:** practise converting an anonymous `Comparator` class into a lambda step by step, and be able to explain intermediate vs terminal operations with two examples each.

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো আবার পড়ো: lambda হলো `(parameters) -> body` আকারের নামহীন function, যেটা functional interface (ঠিক একটা abstract method) implement করে। চারটি built-in: `Predicate`, `Function`, `Consumer`, `Supplier`। Lambda শুধু effectively final local ভেরিয়েবল ব্যবহার করতে পারে। Method reference-এ `()` হয় না। Stream মানে source → intermediate (অলস) → terminal; একবারই ব্যবহার করা যায়, আর source বদলায় না। `filter` রাখে, `map` রূপান্তর করে। `sum`/`average`-এর জন্য আগে `mapToInt`/`mapToDouble`। `findFirst`, `max`, `min` দেয় `Optional`। **পরীক্ষার টিপ:** anonymous `Comparator` ক্লাসকে ধাপে ধাপে lambda-তে রূপান্তর করা, আর দুটো করে উদাহরণসহ intermediate ও terminal operation-এর পার্থক্য ব্যাখ্যা করা প্র্যাকটিস করো।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Check your work against **`Solutions.md`** only after you've really tried, then tell me when you're done and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। সত্যিই চেষ্টা করার পরেই কেবল **`Solutions.md`** দেখে মিলিয়ে নাও। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
