# 02 · Generics

**Roadmap:** 01-Collections → **02-Generics** → 03-File-IO → 04-Lambdas-and-Streams → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: boxes and pairs in an online shop |
| `ObjectBox.java` | The "old way" box that stores `Object` (used by `Main.java`) |
| `Box.java` | The generic class `Box<T>` (used by `Main.java`) |
| `Pair.java` | The generic class `Pair<K, V>` (used by `Main.java`) |
| `Practice.java` | Five more examples: API responses, a repository, number statistics, generic methods, wildcards |
| `Product.java`, `ApiResponse.java`, `Repository.java`, `NumberStats.java` | Classes used by `Practice.java` |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Complete solutions: open only after you've tried each exercise |

---

## 1. Why do we need generics?

In the last topic you wrote `ArrayList<String>` many times. What if the `<String>` part didn't exist?

That was real life before Java 5 (2004). A list stored plain `Object`s, so it accepted **anything**: a name, a number, a `Student`. Two problems followed:

1. **Casts everywhere.** Every time you took something out, you had to tell Java what it was: `String name = (String) list.get(0);`
2. **Mistakes were found too late.** If someone put an `Integer` into a list of names by accident, the compiler said nothing. The program crashed later, at runtime, with a `ClassCastException`, maybe in front of a customer, far away from the line that caused it.

There was also a third, quieter problem: **code duplication**. Without generics, a type-safe box needs a `StringBox`, an `IntegerBox`, a `ProductBox`… all identical except for one type name.

**Generics** fix all three. You write a class or method **once**, with a *placeholder* for the type, and the compiler checks every use. Mistakes move from *runtime* (crash) to *compile time* (a red line in your editor), which is where you want them.

> **বাংলায়:** আগের টপিকে তুমি বারবার `ArrayList<String>` লিখেছ। ভাবো তো, `<String>` অংশটা যদি না থাকত? জাভা ৫-এর (২০০৪) আগে বাস্তবে এমনই ছিল। List-এ থাকত সাধারণ `Object`, তাই সেখানে নাম, সংখ্যা, `Student` সবকিছুই ঢুকে যেত। এতে দুটো সমস্যা হতো: (১) কিছু বের করার সময় প্রতিবার cast করতে হতো: `(String) list.get(0)`; (২) ভুল ধরা পড়ত অনেক দেরিতে। কেউ ভুল করে নামের list-এ একটা `Integer` রাখলে কম্পাইলার কিছুই বলত না; প্রোগ্রাম পরে রান করার সময় `ClassCastException` দিয়ে ক্র্যাশ করত, হয়তো কাস্টমারের সামনেই, আর ভুলের আসল লাইন থেকে অনেক দূরে।
>
> তৃতীয় একটা চুপচাপ সমস্যাও ছিল: **একই কোড বারবার লেখা**। টাইপ-নিরাপদ বাক্স চাইলে `StringBox`, `IntegerBox`, `ProductBox` সব আলাদা করে লিখতে হতো, যদিও শুধু টাইপের নামটা ছাড়া সব একই। **Generics** তিনটি সমস্যারই সমাধান করে: ক্লাস বা মেথড **একবার** লেখো, টাইপের জায়গায় একটা *placeholder* রাখো, আর কম্পাইলার প্রতিটি ব্যবহার যাচাই করবে। ভুল ধরা পড়বে *রান করার সময়* (ক্র্যাশ) নয়, বরং *কম্পাইলের সময়*, যেখানে ধরা পড়াটাই ভালো।

---

## 2. A real-world example: labelled parcels

Think about a courier company. Every parcel uses the **same box design**, but each box has a **label** saying what's inside: "Books", "Electronics", "Clothes".

| Situation | Without labels (`Object`) | With labels (generics) |
|---|---|---|
| Unpacking at the warehouse | Open the box and guess what's inside (a **cast**) | The label already tells you: no guessing |
| Someone tries to put shoes into a box labelled "Books" | Nobody notices until the customer opens it (**runtime crash**) | The counter refuses it immediately (**compile error**) |
| New kind of product | Design a new box | Same box, new label |

In Java, the box design is the **generic class** `Box<T>`, and the label is the **type argument**: `Box<String>`, `Box<Integer>`, `Box<Product>`.

> **বাংলায়:** একটা কুরিয়ার কোম্পানির কথা ভাবো। সব পার্সেলের বাক্সের নকশা **একই**, কিন্তু প্রতিটির গায়ে একটা **লেবেল** থাকে: "বই", "ইলেকট্রনিক্স", "কাপড়"। লেবেল না থাকলে গুদামে বাক্স খুলে অনুমান করতে হতো ভেতরে কী আছে (এটাই cast)। কেউ "বই" লেখা বাক্সে জুতা ঢোকাতে চাইলে লেবেল না থাকলে কেউ টেরই পেত না, কাস্টমার খুলে দেখার আগ পর্যন্ত (runtime crash); লেবেল থাকলে কাউন্টারেই সেটা ফিরিয়ে দেওয়া হয় (compile error)। নতুন ধরনের পণ্য এলে নতুন বাক্স বানাতে হয় না, শুধু নতুন লেবেল। জাভাতে বাক্সের নকশা হলো **generic class** `Box<T>`, আর লেবেল হলো **type argument**: `Box<String>`, `Box<Integer>`, `Box<Product>`।

---

## 3. What are generics?

**Generics** let a class, interface or method take a **type as a parameter**, the same way a method takes a value as a parameter.

```java
public class Box<T> {       // T is a type parameter: "some type, chosen later"
    private T item;
    public T get() { return item; }
}

Box<String> b = new Box<>("Laptop");   // here T becomes String
```

Some words you'll see in books and exams:

| Term | Example | Meaning |
|---|---|---|
| Type parameter | `T` in `class Box<T>` | The placeholder |
| Type argument | `String` in `Box<String>` | The real type that fills the placeholder |
| Generic type | `Box<T>` | The class written with a placeholder |
| Parameterized type | `Box<String>` | The class with the placeholder filled in |

By convention, type parameters are **single capital letters**:

| Letter | Usually means | Example |
|---|---|---|
| `T` | Type (any type) | `Box<T>` |
| `E` | Element (of a collection) | `ArrayList<E>` |
| `K`, `V` | Key, Value | `HashMap<K, V>`, `Pair<K, V>` |
| `N` | Number | `<N extends Number>` |

> **বাংলায়:** **Generics** দিয়ে একটা ক্লাস, interface বা মেথড একটা **টাইপকে প্যারামিটার হিসেবে** নিতে পারে, ঠিক যেমন মেথড একটা মানকে প্যারামিটার হিসেবে নেয়। `class Box<T>`-এ `T` হলো **type parameter**, মানে "কোনো একটা টাইপ, যেটা পরে ঠিক হবে"। `Box<String>` লিখলে `T`-এর জায়গায় বসে `String`, একে বলে **type argument**। প্রচলিত নিয়মে type parameter হয় একটা বড় হাতের অক্ষর: `T` (যেকোনো টাইপ), `E` (collection-এর element), `K` আর `V` (key আর value), `N` (number)। এগুলো শুধু নাম, চাইলে অন্য নামও দেওয়া যায়, কিন্তু সবাই এই নিয়ম মানে।

---

## 4. How generics work

### 4.1 You have already used them

Every collection in `java.util` is generic. Look at how `ArrayList` is declared in the JDK:

```java
public class ArrayList<E> ... {
    public boolean add(E e) { ... }
    public E get(int index) { ... }
}
```

When you write `ArrayList<String>`, every `E` becomes `String`: `add` only accepts Strings and `get` returns a String. That's why you never needed a cast in the Collections topic.

> **বাংলায়:** `java.util`-এর সব collection আসলে generic। JDK-তে `ArrayList` লেখা আছে `ArrayList<E>` হিসেবে। তুমি `ArrayList<String>` লিখলে প্রতিটি `E` হয়ে যায় `String`: `add` শুধু String নেয়, আর `get` String ফেরত দেয়। এজন্যই Collections টপিকে কখনো cast লাগেনি।

### 4.2 Writing your own generic class: `Box<T>`

Put the type parameter in angle brackets **after the class name**, then use `T` like any other type inside the class:

```java
public class Box<T> {
    private T item;

    public Box(T item) { this.item = item; }
    public T get() { return item; }
    public void put(T item) { this.item = item; }
}
```

```java
Box<String> productBox = new Box<>("Laptop");
String name = productBox.get();      // no cast
productBox.put(85000);               // compile error: int cannot be converted to String

Box<Integer> quantityBox = new Box<>(3);   // same class, different type
```

> **বাংলায়:** নিজের generic ক্লাস লিখতে ক্লাসের নামের **পরেই** angle bracket-এ type parameter দাও, তারপর ক্লাসের ভেতরে `T`-কে অন্য যেকোনো টাইপের মতোই ব্যবহার করো। `Box<String>` বানালে `get()` সরাসরি String দেয়, cast লাগে না; আর `put(85000)` লিখলে কম্পাইলার সাথে সাথে আটকে দেয়। একই `Box` ক্লাস দিয়ে `Box<Integer>`-ও বানানো যায়।

### 4.3 More than one type parameter: `Pair<K, V>`

Separate them with commas:

```java
public class Pair<K, V> {
    private K key;
    private V value;
    public Pair(K key, V value) { this.key = key; this.value = value; }
    public K getKey() { return key; }
    public V getValue() { return value; }
}

Pair<String, Double> cgpa = new Pair<>("Sabbir Hossain Robin", 3.85);
Pair<Integer, String> order = new Pair<>(1001, "Delivered");
```

Generic types can also be **nested**: `ArrayList<Pair<String, Integer>>` is a list where each element is a (product, quantity) pair.

> **বাংলায়:** একাধিক type parameter লাগলে কমা দিয়ে আলাদা করো: `Pair<K, V>`। তখন `Pair<String, Double>` (নাম আর CGPA) বা `Pair<Integer, String>` (অর্ডার নম্বর আর স্ট্যাটাস) দুটোই বানানো যায়। Generic টাইপ একটার ভেতরে আরেকটাও বসানো যায়: `ArrayList<Pair<String, Integer>>` হলো এমন একটা list, যার প্রতিটি element একটা (পণ্য, পরিমাণ) জোড়া।

### 4.4 The diamond operator `<>`

Since Java 7 you don't have to repeat the type argument on the right side. The compiler infers it from the left:

```java
Box<String> a = new Box<String>("Laptop");   // full form (old style)
Box<String> b = new Box<>("Laptop");         // diamond: same meaning, less typing
```

The diamond is **not** "no type". It means "the same type as on the left".

> **বাংলায়:** জাভা ৭ থেকে ডান পাশে আবার type argument লিখতে হয় না; কম্পাইলার বাম পাশ দেখে নিজেই বুঝে নেয়। খালি `<>`-কে বলে **diamond operator**। মনে রেখো, diamond মানে "কোনো টাইপ নেই" নয়, বরং "বাম পাশে যে টাইপ, সেটাই"।

### 4.5 Generic methods

A **single method** can be generic too, even in a normal (non-generic) class. Declare the type parameter in angle brackets **before the return type**:

```java
public static <T> T lastOf(ArrayList<T> list) {
    return list.get(list.size() - 1);
}

String lastCustomer = lastOf(customers);   // T is inferred as String
int lastRating = lastOf(ratings);          // T is inferred as Integer
```

You don't write the type when calling: Java infers it from the argument.

**Static methods and the class's `T`:** inside `class Box<T>`, a `static` method can't use `T`, because static methods belong to the class, not to an object, so no `T` has been chosen yet. A static method that needs a type parameter must declare its own, like `ApiResponse.ok(...)` in `Practice.java`:

```java
public static <T> ApiResponse<T> ok(T data) { ... }
```

> **বাংলায়:** শুধু একটা **মেথডও** generic হতে পারে, এমনকি সাধারণ (non-generic) ক্লাসের ভেতরেও। এর জন্য **return type-এর আগে** angle bracket-এ type parameter লিখতে হয়: `public static <T> T lastOf(...)`। মেথড ডাকার সময় টাইপ লিখতে হয় না; জাভা argument দেখে নিজেই বুঝে নেয়।
>
> একটা গুরুত্বপূর্ণ নিয়ম: `class Box<T>`-এর ভেতরের কোনো `static` মেথড ক্লাসের `T` ব্যবহার করতে পারে না, কারণ static মেথড object-এর নয়, ক্লাসের, আর তখনো কোনো `T` ঠিক হয়নি। Static মেথডে type parameter লাগলে নিজেরটা নিজেকেই declare করতে হয়, যেমন `Practice.java`-তে `ApiResponse.ok(...)`।

### 4.6 Bounded types: `<T extends Number>`

Sometimes "any type" is too much. To add up values, we need to call `doubleValue()`, which only numbers have. A **bound** limits which types are allowed:

```java
public static <T extends Number> double total(ArrayList<T> numbers) {
    double sum = 0;
    for (T n : numbers) {
        sum = sum + n.doubleValue();   // allowed: every T is a Number
    }
    return sum;
}

total(ratings);     // ArrayList<Integer>: OK, Integer extends Number
total(prices);      // ArrayList<Double>:  OK, Double extends Number
total(customers);   // ArrayList<String>:  compile error
```

`extends` here means "is this type **or a subclass of it**", and it's also used for **interfaces**. A very common bound is `<T extends Comparable<T>>`, meaning "any type that can be compared", which lets you call `compareTo` (see `findMax` in `Practice.java`; `Integer`, `Double` and `String` all qualify).

> **বাংলায়:** কখনো কখনো "যেকোনো টাইপ" খুব বেশি ঢালাও। যোগফল বের করতে `doubleValue()` ডাকতে হয়, যেটা শুধু সংখ্যার আছে। **Bound** দিয়ে কোন টাইপগুলো চলবে সেটা সীমিত করা যায়: `<T extends Number>` মানে T হতে হবে `Number` বা তার কোনো subclass (`Integer`, `Double`, `Long`…)। তখন `ArrayList<Integer>` আর `ArrayList<Double>` দুটোই চলবে, কিন্তু `ArrayList<String>` দিলে কম্পাইল error। এখানে `extends` মানে "এই টাইপ **বা এর subclass**", আর interface-এর ক্ষেত্রেও `extends`-ই লেখা হয়। খুব প্রচলিত একটা bound হলো `<T extends Comparable<T>>`, মানে "যেকোনো টাইপ যাকে তুলনা করা যায়"; তখন `compareTo` ডাকা যায় (`Practice.java`-এর `findMax` দেখো)।

### 4.7 Wildcards `?` (brief)

Here is a surprise: an `ArrayList<Integer>` is **not** an `ArrayList<Number>`, even though `Integer` is a `Number`.

```java
ArrayList<Integer> marks = new ArrayList<>();
ArrayList<Number> numbers = marks;   // compile error!
```

Why? If it were allowed, you could then call `numbers.add(3.5)` and put a `Double` into a list of `Integer`s. So when a method should accept "a list of *some* kind of number", use a **wildcard**:

| Wildcard | Read it as | You can… |
|---|---|---|
| `ArrayList<?>` | "a list of some unknown type" | Read items as `Object`, call `size()`, print it |
| `ArrayList<? extends Number>` | "a list of `Number` or any subclass" | **Read** items as `Number` (not add) |
| `ArrayList<? super Integer>` | "a list of `Integer` or any superclass" | **Add** `Integer`s (e.g. into an `ArrayList<Number>`) |

```java
public static double sumAll(ArrayList<? extends Number> numbers) {
    double sum = 0;
    for (Number n : numbers) sum = sum + n.doubleValue();
    return sum;
}
sumAll(ratings);      // ArrayList<Integer>  OK
sumAll(cartPrices);   // ArrayList<Double>   OK
```

A memory aid: **"extends to read, super to write."** At this stage you mainly need to *recognize* wildcards in code and documentation; you'll rarely write `? super` yourself.

> **বাংলায়:** একটা চমক: `Integer` একটা `Number` হলেও `ArrayList<Integer>` কিন্তু `ArrayList<Number>` নয়। এটা চললে `numbers.add(3.5)` লিখে Integer-এর list-এ একটা `Double` ঢুকিয়ে ফেলা যেত। তাই কোনো মেথড যদি "যেকোনো ধরনের সংখ্যার list" নিতে চায়, তখন **wildcard** `?` লাগে। `ArrayList<?>` মানে অজানা কোনো টাইপের list (শুধু পড়া, সাইজ দেখা, প্রিন্ট করা যায়); `ArrayList<? extends Number>` মানে `Number` বা তার subclass-এর list, যেখান থেকে **পড়া** যায় কিন্তু যোগ করা যায় না; `ArrayList<? super Integer>` মানে `Integer` বা তার superclass-এর list, যেখানে Integer **যোগ** করা যায়। মনে রাখার কৌশল: **"পড়তে extends, লিখতে super"**। এই পর্যায়ে wildcard কোডে দেখলে চিনতে পারাই যথেষ্ট; `? super` নিজে খুব কমই লিখবে।

### 4.8 Only reference types, and what happens behind the scenes

Type arguments must be **classes**, never primitives: `Box<Integer>`, not `Box<int>`. Autoboxing (from the Collections topic) converts between them for you.

Behind the scenes, Java uses **type erasure**: the compiler checks all your types, then *erases* them, so at runtime a `Box<String>` and a `Box<Integer>` are both just `Box`. That's why a few things are impossible inside a generic class: `new T()`, `new T[10]`, and using `T` in a static method. You don't need the details yet; just remember that the checking happens at **compile time**.

> **বাংলায়:** Type argument হিসেবে শুধু **ক্লাস** দেওয়া যায়, primitive নয়: `Box<int>` নয়, `Box<Integer>`। Autoboxing নিজেই রূপান্তর করে দেয়। ভেতরে ভেতরে জাভা **type erasure** ব্যবহার করে: কম্পাইলার আগে সব টাইপ যাচাই করে, তারপর সেগুলো *মুছে* ফেলে, ফলে রান করার সময় `Box<String>` আর `Box<Integer>` দুটোই শুধু `Box`। এজন্যই generic ক্লাসের ভেতরে `new T()`, `new T[10]` বা static মেথডে `T` ব্যবহার করা যায় না। বিস্তারিত এখন লাগবে না; শুধু মনে রাখো, সব যাচাই হয় **কম্পাইলের সময়**।

---

## 5. The code: `Main.java` and the class files, line by line

Open `Main.java`, `ObjectBox.java`, `Box.java` and `Pair.java` next to this file. Here is what each important line does.

---

```java
public class ObjectBox {
    private Object item;
    public Object get() { return item; }
```

(`ObjectBox.java`.) The pre-generics way. Every class extends `Object`, so this field accepts *anything*, and `get()` can only promise to return an `Object`.

> **বাংলায়:** (`ObjectBox.java`।) Generics আসার আগের পদ্ধতি। প্রতিটি ক্লাসই `Object`-এর subclass, তাই এই field-এ *যেকোনো কিছু* রাখা যায়, আর `get()` শুধু এটুকুই কথা দিতে পারে যে একটা `Object` ফেরত দেবে।

---

```java
String product = (String) oldBox.get();      // cast needed
oldBox.put(85000);                           // nothing stops an Integer going in!
String broken = (String) oldBox.get();       // compiles fine... crashes when it runs
```

(`Main.java`, STEP 1.) The cast `(String)` tells the compiler "trust me, it's a String". After `put(85000)` that promise is false, but the compiler can't know. The program throws a `ClassCastException` at runtime, which we catch so the rest of the demo can continue.

> **বাংলায়:** (`Main.java`, STEP 1।) `(String)` cast দিয়ে আমরা কম্পাইলারকে বলি "বিশ্বাস করো, এটা String"। `put(85000)`-এর পর সেই কথা মিথ্যা, কিন্তু কম্পাইলারের জানার উপায় নেই। ফলে রান করার সময় `ClassCastException` হয়; বাকি ডেমো চালু রাখার জন্য আমরা সেটা catch করেছি।

---

```java
public class Box<T> {
    private T item;
    public T get() { return item; }
    public void put(T item) { this.item = item; }
```

(`Box.java`.) `<T>` after the class name declares the type parameter. Every `T` inside is replaced by the real type when someone writes `Box<String>` or `Box<Integer>`.

> **বাংলায়:** (`Box.java`।) ক্লাসের নামের পরের `<T>` type parameter declare করে। কেউ `Box<String>` বা `Box<Integer>` লিখলে ভেতরের প্রতিটি `T` সেই আসল টাইপে বদলে যায়।

---

```java
Box<String> productBox = new Box<>("Laptop");
String name = productBox.get();
System.out.println("Name length: " + productBox.get().length());
```

(STEP 2.) `get()` now returns a `String`, so no cast is needed and we can call String methods like `length()` straight away. The commented line `productBox.put(85000);` would be rejected by the compiler, the safest possible moment to catch the mistake.

> **বাংলায়:** (STEP 2।) এবার `get()` সরাসরি `String` ফেরত দেয়, তাই cast লাগে না, আর `length()`-এর মতো String মেথড সাথে সাথে ডাকা যায়। কমেন্ট করা লাইন `productBox.put(85000);` কম্পাইলারই আটকে দিত, আর ভুল ধরার জন্য এর চেয়ে নিরাপদ মুহূর্ত আর নেই।

---

```java
Box<Integer> quantityBox = new Box<>(3);
Box<Double> priceBox = new Box<>(1250.0);
double lineTotal = quantityBox.get() * priceBox.get();
```

(STEP 3.) **The same class** with two other types. `get()` returns an `Integer` and a `Double`, which Java unboxes automatically for the multiplication.

> **বাংলায়:** (STEP 3।) **একই ক্লাস**, আরও দুটি টাইপ নিয়ে। `get()` একবার `Integer`, একবার `Double` ফেরত দেয়, আর গুণ করার জন্য জাভা নিজেই সেগুলো unbox করে নেয়।

---

```java
public class Pair<K, V> {
```

```java
Pair<String, Double> cgpa = new Pair<>("Sabbir Hossain Robin", 3.85);
double gpa = cgpa.getValue();
int units = stock.getValue();
```

(`Pair.java` and STEP 4.) Two type parameters, filled independently. `getValue()` returns a `Double` for `cgpa` but an `Integer` for `stock`: the same method, different return types, all checked by the compiler.

> **বাংলায়:** (`Pair.java` আর STEP 4।) দুটি type parameter, আলাদাভাবে পূরণ হয়। `cgpa`-র জন্য `getValue()` দেয় `Double`, আর `stock`-এর জন্য `Integer`: একই মেথড, আলাদা return type, আর সবকিছুই কম্পাইলার যাচাই করে।

---

```java
ArrayList<Pair<String, Integer>> cart = new ArrayList<>();
cart.add(new Pair<>("Mouse", 2));
for (Pair<String, Integer> line : cart) { ... }
```

(STEP 5.) A generic class inside a generic collection. Read the type from the outside in: "an ArrayList of Pairs of (String, Integer)".

> **বাংলায়:** (STEP 5।) Generic collection-এর ভেতরে generic ক্লাস। টাইপটা বাইরে থেকে ভেতরে পড়ো: "(String, Integer) Pair-এর একটা ArrayList"।

---

```java
public static <T> T lastOf(ArrayList<T> list) {
    return list.get(list.size() - 1);
}
```

(Bottom of `Main.java`.) A **generic method**. The `<T>` before the return type declares it; then `T` is used twice: "you give me a list of T, I give you back a T". Called with `customers` it returns a `String`; called with `ratings` it returns an `Integer`.

> **বাংলায়:** (`Main.java`-এর নিচে।) একটা **generic method**। Return type-এর আগের `<T>` সেটা declare করে, তারপর `T` দুইবার ব্যবহার হয়েছে: "তুমি আমাকে T-এর list দাও, আমি তোমাকে একটা T ফেরত দেব"। `customers` দিলে ফেরত আসে `String`, `ratings` দিলে `Integer`।

---

```java
public static <T extends Number> double total(ArrayList<T> numbers) {
    ...
    sum = sum + n.doubleValue();
```

**The key line for bounded types.** Without `extends Number`, `n.doubleValue()` would not compile, because a plain `T` could be a `String`. The bound promises the compiler that every `T` is a `Number`.

> **বাংলায়:** **Bounded type-এর মূল লাইন।** `extends Number` না থাকলে `n.doubleValue()` কম্পাইল হতো না, কারণ সাধারণ `T` তো একটা `String`-ও হতে পারত। Bound কম্পাইলারকে কথা দেয় যে প্রতিটি `T` একটা `Number`।

---

## 6. Expected output

Output of `java Main.java`:

```
=== STEP 1: Without generics (ObjectBox) ===
Product: Laptop
Runtime crash: ClassCastException (an Integer is not a String)

=== STEP 2: With generics (Box<String>) ===
Product: Laptop
Name length: 6

=== STEP 3: The same Box class with other types ===
Box[3] x Box[1250.0] = 3750.0
Is the empty box empty? true

=== STEP 4: Pair<K, V> ===
Student CGPA : Sabbir Hossain Robin = 3.85
Stock        : Keyboard = 25
Order status : 1001 = Delivered
CGPA + 0.10 = 3.95, units - 5 = 20

=== STEP 5: A cart of Pair<String, Integer> ===
  Mouse x2
  USB Cable x3
  Monitor x1
Total units: 6

=== STEP 6: Generic method lastOf(...) ===
Last customer: Sumi
Last rating  : 3

=== STEP 7: Bounded type <T extends Number> ===
Total rating points: 12.0
Total price        : 19700.5
```

**Why `Box[3]`?** Printing a box calls `Box.toString()`, which we wrote as `"Box[" + item + "]"`.

**Why is the total of the ratings `12.0` and not `12`?** `total(...)` adds everything as `double` (it has to work for `Double` lists too), so the result is always a `double`.

> **বাংলায়:** বাক্স প্রিন্ট করলে `Box.toString()` ডাকা হয়, যেটা আমরা `"Box[" + item + "]"` হিসেবে লিখেছি, তাই `Box[3]` আসে। আর rating-এর যোগফল `12` না হয়ে `12.0`, কারণ `total(...)` সবকিছু `double` হিসেবে যোগ করে (Double list-এর জন্যও কাজ করতে হবে বলে), তাই ফলাফল সবসময় `double`।

Output of `java Practice.java`:

```
=== Example 1: API Responses ===
GET /products/P100 : SUCCESS -> Wireless Mouse (Tk 850.0)
GET /products/P999 : ERROR -> No product with code P999
GET /balance       : SUCCESS -> 15250.75
Price for 2 units  : 1700.0

=== Example 2: Generic Repository ===
Products: 3 saved
Usernames: 2 saved
Product at position 1 : Keyboard (Tk 1500.0)
Username at position 0: rahim_dev
Product at position 9 : null
Total of all prices   : 4850.0

=== Example 3: NumberStats<T extends Number> ===
Marks    -> total 323.0, average 80.75, best 92
Deposits -> total 8000.0, average 2000.0, largest 5000.0

=== Example 4: Generic Methods ===
Seats after swap   : Sumi, Karim, Rahim
Scores after swap  : 20, 10, 30
'like' reactions   : 3
Best rating        : 5
Max reaction (A-Z) : love

=== Example 5: Wildcards ===
Reactions (5 items): [like, love, like, haha, like]
Ratings (3 items): [4, 5, 3]
Sum of ratings     : 12.0
Sum of cart prices : 2350.0
```

**Why `best 92` but `largest 5000.0`?** `largest()` returns the original `T`. For `NumberStats<Integer>` that's an `Integer` (printed `92`); for `NumberStats<Double>` it's a `Double` (printed `5000.0`). Meanwhile `total()` and `average()` always return `double`.

**Why is the "max" reaction `love`?** For Strings, `compareTo` compares alphabetically, and `"love"` comes after `"haha"` and `"like"`.

> **বাংলায়:** `largest()` আসল `T` ফেরত দেয়: `NumberStats<Integer>`-এর জন্য সেটা `Integer` (প্রিন্ট হয় `92`), আর `NumberStats<Double>`-এর জন্য `Double` (প্রিন্ট হয় `5000.0`)। অথচ `total()` আর `average()` সবসময় `double` দেয়। আর String-এর ক্ষেত্রে `compareTo` বর্ণানুক্রমে তুলনা করে; `"love"` আসে `"haha"` আর `"like"`-এর পরে, তাই সেটাই "সবচেয়ে বড়"।

---

## 7. Common mistakes and how to fix them

These are the **real** messages Java prints.

| # | Mistake | Java says | Fix |
|---|---|---|---|
| 1 | A primitive as type argument: `Box<int>` | `unexpected type` / `required: reference` / `found: int` | Use the wrapper: `Box<Integer>` |
| 2 | Putting the wrong type in: `Box<String> b …; b.put(85000);` | `incompatible types: int cannot be converted to String` | That's generics protecting you: put a `String`, or use a different box |
| 3 | Using a **raw type**: `ArrayList list = new ArrayList();` | Warning: `Note: Test.java uses unchecked or unsafe operations.` and later, at runtime: `ClassCastException: class java.lang.Integer cannot be cast to class java.lang.String …` | Always give the type: `ArrayList<String> list = new ArrayList<>();` |
| 4 | A type outside the bound: `NumberStats<String>` | `type argument String is not within bounds of type-variable T` | Use a `Number` type: `NumberStats<Integer>` |
| 5 | Expecting `ArrayList<Integer>` to be an `ArrayList<Number>` | `incompatible types: ArrayList<Integer> cannot be converted to ArrayList<Number>` | Make the parameter `ArrayList<? extends Number>` |
| 6 | Forgetting `<T>` on a generic method: `public static T firstOf(ArrayList<T> list)` | `cannot find symbol` / `symbol: class T` | Declare it before the return type: `public static <T> T firstOf(…)` |
| 7 | Using the class's `T` in a static method | `non-static type variable T cannot be referenced from a static context` | Give the static method its own `<T>` |
| 8 | Creating a `T`: `new T()` | `unexpected type` / `required: class` / `found: type parameter T` | Ask the caller to pass in an object instead |
| 9 | Creating a generic array: `new T[10]` | `generic array creation` | Use an `ArrayList<T>` inside the class |
| 10 | Wrong number of type arguments: `Pair<String> p` | `wrong number of type arguments; required 2` | `Pair<String, Double> p` |
| 11 | Passing `int[]` to a generic method that takes `T[]` | `method swap in class Test cannot be applied to given types;` … `found: int[],int,int` | Use `Integer[]` (generics need objects) |
| 12 | Adding to a `? extends` list: `nums.add(5)` | `incompatible types: int cannot be converted to CAP#1` | `? extends` lists are read-only; use `? super Integer` to add |

**Tip:** when a generics message mentions `CAP#1` or `inference variable T has incompatible bounds`, read it as *"the type you gave me doesn't fit the type I expected"*. Look at the `required:` and `found:` lines.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: type argument হিসেবে primitive দেওয়া (`int` নয়, `Integer`); ভুল টাইপের মান রাখা (এখানে generics-ই তোমাকে রক্ষা করছে); টাইপ ছাড়া **raw type** লেখা (তখন warning আসে আর পরে রান করার সময় `ClassCastException` হতে পারে); bound-এর বাইরের টাইপ দেওয়া; `ArrayList<Integer>`-কে `ArrayList<Number>` ভাবা (সমাধান: `? extends Number`); generic method-এ `<T>` লিখতে ভুলে যাওয়া; static মেথডে ক্লাসের `T` ব্যবহার করা; `new T()` বা `new T[10]` লেখা; ভুল সংখ্যক type argument দেওয়া; `T[]` নেয় এমন মেথডে `int[]` পাঠানো; আর `? extends` list-এ কিছু add করতে চাওয়া।
>
> Generics-এর error message-এ `CAP#1` বা `inference variable T has incompatible bounds` দেখলে ঘাবড়ে যেও না। এর মানে মোটামুটি "তুমি যে টাইপ দিয়েছ সেটা আমার প্রত্যাশিত টাইপের সাথে মেলে না"। `required:` আর `found:` লাইন দুটো মিলিয়ে দেখো।

---

## 8. Comparing similar ideas

### `Object` vs generics

| | `Object` (old way) | Generics |
|---|---|---|
| What can go in | Anything | Only the declared type |
| Taking something out | Needs a cast | No cast |
| Wrong type detected | At **runtime** (`ClassCastException`) | At **compile time** |
| Readability | `ObjectBox` says nothing | `Box<Product>` tells you what's inside |

> **বাংলায়:** `Object` দিয়ে যেকোনো কিছু রাখা যায়, কিন্তু বের করতে cast লাগে আর ভুল ধরা পড়ে রান করার সময়। Generics-এ শুধু ঘোষিত টাইপই রাখা যায়, cast লাগে না, ভুল ধরা পড়ে কম্পাইলের সময়, আর `Box<Product>` দেখেই বোঝা যায় ভেতরে কী আছে।

### Generic class vs generic method

| | Generic class | Generic method |
|---|---|---|
| Where `<T>` goes | After the class name: `class Box<T>` | Before the return type: `static <T> T lastOf(…)` |
| `T` is fixed | When you create an object: `new Box<String>` | Each time you call the method (inferred) |
| Use it when | The type matters for the whole object (its fields) | Only one method needs to work with many types |

> **বাংলায়:** Generic ক্লাসে `<T>` বসে ক্লাসের নামের পরে, আর `T` ঠিক হয় object তৈরির সময়; পুরো object-এর জন্য (তার field-এর জন্য) টাইপ গুরুত্বপূর্ণ হলে এটা ব্যবহার করো। Generic method-এ `<T>` বসে return type-এর আগে, আর প্রতিবার মেথড ডাকার সময় `T` আলাদাভাবে ঠিক হয়; শুধু একটা মেথডকে নানা টাইপের সাথে কাজ করাতে চাইলে এটা ব্যবহার করো।

### `<T>` vs `<T extends Number>` vs `<?>` vs `<? extends Number>`

| Syntax | Accepts | You can call |
|---|---|---|
| `<T>` | Any reference type | Only `Object` methods (`toString`, `equals`) |
| `<T extends Number>` | `Number` and its subclasses | `Number` methods too (`doubleValue()`, `intValue()`) |
| `ArrayList<?>` | A list of any type | Read as `Object`; `size()`; print |
| `ArrayList<? extends Number>` | A list of any `Number` type | Read as `Number`; cannot add |

`<T extends Number>` and `<? extends Number>` often do the same job. Use the named `T` when you need to *refer to* the type again (for example to return a `T`); use `?` when you don't.

> **বাংলায়:** `<T>` যেকোনো টাইপ নেয়, কিন্তু তখন শুধু `Object`-এর মেথড ডাকা যায়। `<T extends Number>` শুধু সংখ্যার টাইপ নেয়, তাই `doubleValue()`-এর মতো `Number`-এর মেথডও ডাকা যায়। `ArrayList<?>` যেকোনো টাইপের list নেয়, শুধু পড়া যায়। `ArrayList<? extends Number>` যেকোনো সংখ্যার list নেয়, পড়া যায় কিন্তু add করা যায় না। টাইপটাকে আবার উল্লেখ করতে হলে (যেমন `T` ফেরত দিতে) নাম দেওয়া `T` ব্যবহার করো; না হলে `?`-ই যথেষ্ট।

### `? extends` vs `? super`

| | `? extends Number` | `? super Integer` |
|---|---|---|
| Means | Number **or a subclass** | Integer **or a superclass** |
| Accepts | `ArrayList<Integer>`, `ArrayList<Double>`, `ArrayList<Number>` | `ArrayList<Integer>`, `ArrayList<Number>`, `ArrayList<Object>` |
| Good for | **Reading** values out | **Writing** values in |

> **বাংলায়:** `? extends Number` মানে Number বা তার subclass, তাই এখান থেকে মান **পড়া** নিরাপদ। `? super Integer` মানে Integer বা তার superclass, তাই এখানে Integer **লেখা** (add করা) নিরাপদ। মনে রাখো: পড়তে extends, লিখতে super।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/05-Advanced/02-Generics"

java Main.java       # boxes and pairs
java Practice.java   # the five extra examples
```

You don't need to compile `Box.java`, `Pair.java` and the other class files yourself: `java Main.java` finds and compiles the classes it uses from the same folder automatically (Java 22+). The classic way, `javac *.java` followed by `java Main`, also works but leaves `.class` files behind.

**In VS Code:** open `Main.java` or `Practice.java` and click the small **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। `Box.java`, `Pair.java` বা অন্য ক্লাস ফাইল আলাদা করে কম্পাইল করতে হবে না: `java Main.java` একই ফোল্ডার থেকে দরকারি ক্লাসগুলো নিজেই খুঁজে কম্পাইল করে নেয় (জাভা ২২+)। পুরোনো পদ্ধতি `javac *.java` তারপর `java Main`-ও চলে, তবে তাতে `.class` ফাইল থেকে যায়। VS Code-এ `main`-এর ওপরে **Run** ক্লিক করলেও চলবে।

---

## 10. Looking ahead

- **03-File-IO:** you'll read lines from a file into an `ArrayList<String>` and turn them into a `List<Student>`. Every method signature there uses generics.
- **04-Lambdas-and-Streams:** the built-in functional interfaces are all generic: `Predicate<T>`, `Function<T, R>`, `Consumer<T>`, `Comparator<T>`. Streams are `Stream<T>`, and an optional result is an `Optional<T>`. After this topic, those signatures will look familiar instead of scary.
- **06-Design-Patterns and 07-Projects:** a generic `Repository<T>` like the one in `Practice.java` is a real pattern used in almost every backend to store users, products and orders with one class.

> **বাংলায়:** **File-IO**-তে ফাইল থেকে লাইন পড়ে `ArrayList<String>`-এ রাখবে আর সেগুলোকে `List<Student>`-এ রূপান্তর করবে; সেখানে প্রায় সব মেথডেই generics আছে। **Lambdas-and-Streams**-এ যে built-in functional interface-গুলো দেখবে, সবগুলোই generic: `Predicate<T>`, `Function<T, R>`, `Consumer<T>`, `Comparator<T>`; stream হলো `Stream<T>`, আর ঐচ্ছিক ফলাফল `Optional<T>`। এই টপিকের পর সেগুলো আর ভয়ের মনে হবে না। আর `Practice.java`-এর মতো generic `Repository<T>` একটা বাস্তব প্যাটার্ন, যেটা প্রায় সব ব্যাকএন্ডে user, product, order এক ক্লাস দিয়েই সংরক্ষণ করতে ব্যবহার হয়।

---

## 11. Quick revision notes

- Generics let classes and methods take a **type as a parameter**: `Box<T>`, `Pair<K, V>`.
- Benefits: **type safety** (errors at compile time, not runtime), **no casts**, **reusable code**.
- Generic class: `<T>` after the class name. Generic method: `<T>` **before the return type**.
- Diamond `<>`: `new Box<>(…)` copies the type from the left side (Java 7+).
- Type arguments must be reference types: `Box<Integer>`, never `Box<int>`.
- Bounded type `<T extends Number>`: only `Number` and subclasses; lets you call `doubleValue()`. `extends` is used for interfaces too (`<T extends Comparable<T>>`).
- A static method can't use the class's `T`; give it its own `<T>`.
- `ArrayList<Integer>` is **not** an `ArrayList<Number>`; use `? extends Number` to accept both.
- Wildcards: `?` = unknown type, `? extends X` = read, `? super X` = write.
- Avoid raw types (`ArrayList list`): they bring back casts and `ClassCastException`.
- **Exam tip:** be able to write a generic class `Box<T>` with a getter and setter from memory, and explain in one sentence why generics catch errors at compile time.

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো আবার পড়ো: generics দিয়ে ক্লাস আর মেথড একটা টাইপকে প্যারামিটার হিসেবে নেয়। সুবিধা তিনটি: টাইপ-নিরাপত্তা (ভুল ধরা পড়ে কম্পাইলের সময়), cast লাগে না, আর কোড বারবার লিখতে হয় না। Generic ক্লাসে `<T>` ক্লাসের নামের পরে, generic method-এ return type-এর আগে। `<>` diamond বাম পাশ থেকে টাইপ নেয়। Primitive চলবে না, wrapper লাগবে। `<T extends Number>` শুধু সংখ্যা নেয়। Static মেথডের নিজের `<T>` লাগে। `ArrayList<Integer>` কিন্তু `ArrayList<Number>` নয়। Raw type এড়িয়ে চলো। **পরীক্ষার টিপ:** মুখস্থ থেকে getter-setter সহ একটা `Box<T>` ক্লাস লিখতে পারা, আর generics কেন কম্পাইলের সময় ভুল ধরে সেটা এক বাক্যে ব্যাখ্যা করতে পারা প্র্যাকটিস করো।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Check your work against **`Solutions.md`** only after you've really tried, then tell me when you're done and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। সত্যিই চেষ্টা করার পরেই কেবল **`Solutions.md`** দেখে মিলিয়ে নাও। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
