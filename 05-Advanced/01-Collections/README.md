# 01 · Collections

**Roadmap:** (04-Intermediate) 04-Exception-Handling → **01-Collections** → 02-Generics → 03-File-IO → 04-Lambdas-and-Streams → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: an online shopping cart |
| `Practice.java` | Five more examples: student list, followers, word count, exam marks, bank queue |
| `Student.java` | The `Student` class that `Practice.java` stores in a list |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Complete solutions: open only after you've tried each exercise |

---

## 1. Why do we need collections?

You already know **arrays**. An array is fine when you know the exact number of items in advance. Real software almost never does:

- A shopping cart starts empty and grows or shrinks every time the customer clicks.
- A social media account can have 3 followers today and 3 million next year.
- A bank queue changes every minute.

An array has a **fixed size**. Once you write `new String[3]`, it can never hold a 4th item. Trying to store one crashes the program with an `ArrayIndexOutOfBoundsException`. Removing an item from the middle means shifting every later item by hand. And an array can't answer simple questions like *"is Rahim already in here?"* or *"what is the price of a Keyboard?"* without you writing a loop.

Java solves this with the **Collections Framework**: a set of ready-made, well-tested classes in `java.util` that grow automatically and come with methods for adding, removing, searching and sorting.

> **বাংলায়:** তুমি array জানো। কতগুলো আইটেম থাকবে আগে থেকে জানলে array ঠিক আছে, কিন্তু বাস্তব সফটওয়্যারে প্রায় কখনোই সেটা জানা থাকে না। শপিং কার্ট খালি থেকে শুরু হয়, প্রতি ক্লিকে বাড়ে বা কমে; একটা অ্যাকাউন্টের আজ ৩ জন follower, এক বছর পর হয়তো ৩০ লাখ। Array-এর সাইজ **নির্দিষ্ট**: `new String[3]` লিখলে সেখানে কখনোই ৪ নম্বর আইটেম রাখা যাবে না, রাখতে গেলে `ArrayIndexOutOfBoundsException` দিয়ে প্রোগ্রাম ক্র্যাশ করবে। মাঝখান থেকে কিছু মুছতে হলে পরের সব আইটেম হাতে সরাতে হয়। আবার "Rahim কি এখানে আছে?" বা "Keyboard-এর দাম কত?" এমন সাধারণ প্রশ্নের উত্তরের জন্যও নিজে লুপ লিখতে হয়।
>
> এই সমস্যার সমাধান হলো জাভার **Collections Framework**: `java.util` প্যাকেজে থাকা কিছু তৈরি করা, ভালোভাবে পরীক্ষিত ক্লাস, যেগুলো নিজে নিজে বড় হয় এবং add, remove, search, sort করার মেথড সাথে নিয়েই আসে।

---

## 2. A real-world example: an online shop

Think about an online shop app on your phone. Behind the screens it keeps several groups of data, and each group needs different behaviour:

| Part of the app | What it needs | Collection to use |
|---|---|---|
| Your shopping cart | Keeps the order you added things; grows and shrinks | `ArrayList` (a **List**) |
| Your followers on the shop's social page | No duplicates; fast "does this person follow me?" | `HashSet` (a **Set**) |
| The price list | Find a price **by product name** | `HashMap` (a **Map**) |
| The customer-support queue | Serve whoever came first; add at the back, remove from the front | `LinkedList` |

Choosing the right collection is like choosing the right container in a kitchen: a bottle for liquids, a box for biscuits, a labelled spice rack for spices. All of them "hold things", but each one is good at something different.

> **বাংলায়:** তোমার ফোনের কোনো অনলাইন শপ অ্যাপের কথা ভাবো। এর পেছনে কয়েক ধরনের ডেটা থাকে, আর প্রতিটির চাহিদা আলাদা। শপিং কার্টে তুমি যে ক্রমে জিনিস যোগ করেছ সেই ক্রম ঠিক থাকতে হবে, আর কার্ট বাড়বে-কমবে, তাই **List** (`ArrayList`)। Follower-দের তালিকায় একই মানুষ দুইবার থাকতে পারবে না, আর "এই মানুষটা কি follow করে?" দ্রুত জানতে হবে, তাই **Set** (`HashSet`)। দামের তালিকায় পণ্যের **নাম দিয়ে** দাম খুঁজতে হয়, তাই **Map** (`HashMap`)। আর কাস্টমার সাপোর্টের লাইনে যে আগে এসেছে সে আগে সেবা পাবে, তাই `LinkedList`।
>
> সঠিক collection বাছাই করা অনেকটা রান্নাঘরে সঠিক পাত্র বাছাইয়ের মতো: পানির জন্য বোতল, বিস্কুটের জন্য বাক্স, মসলার জন্য লেবেল লাগানো তাক। সবগুলোই "জিনিস রাখে", কিন্তু প্রতিটি আলাদা কাজে ভালো।

---

## 3. What is a collection?

A **collection** is an object that holds a group of other objects and gives you methods to work with them: add, remove, search, loop, sort.

The Collections Framework has three main families:

| Family | Think of it as | Keeps order? | Duplicates? | Main class |
|---|---|---|---|---|
| **List** | A numbered shopping list | Yes, every item has an index (0, 1, 2 …) | Allowed | `ArrayList` |
| **Set** | A bag of unique stickers | Not guaranteed (for `HashSet`) | **Not** allowed | `HashSet` |
| **Map** | A dictionary: word → meaning | Not guaranteed (for `HashMap`) | Keys are unique, values may repeat | `HashMap` |

```java
ArrayList<String> cart = new ArrayList<>();          // a list of Strings
HashSet<String> followers = new HashSet<>();         // a set of Strings
HashMap<String, Double> prices = new HashMap<>();    // a map from String to Double
```

The part in angle brackets, `<String>`, says **what type of objects** the collection holds. That feature is called **generics**, and it is the whole next topic.

> **বাংলায়:** **Collection** হলো এমন একটি object, যা অনেকগুলো object একসাথে রাখে এবং সেগুলো নিয়ে কাজ করার মেথড দেয়: যোগ করা, মোছা, খোঁজা, লুপ চালানো, সাজানো। এর তিনটি প্রধান পরিবার: **List** (নম্বর দেওয়া তালিকা, ক্রম ঠিক থাকে, একই জিনিস একাধিকবার রাখা যায়), **Set** (ইউনিক জিনিসের ব্যাগ, duplicate রাখা যায় না), আর **Map** (ডিকশনারির মতো, প্রতিটি key-এর সাথে একটি value; key কখনো duplicate হয় না)। Angle bracket-এর ভেতরের `<String>` বলে দেয় collection-টি কোন টাইপের object রাখবে। এর নাম **generics**, যেটা পরের পুরো টপিক।

---

## 4. How collections work

### 4.1 Import them from `java.util`

Collections are not loaded automatically like `String`. Import each class you use at the top of the file:

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
```

> **বাংলায়:** `String`-এর মতো collection ক্লাসগুলো আপনাআপনি পাওয়া যায় না। যে ক্লাস ব্যবহার করবে, ফাইলের একদম ওপরে `java.util` থেকে সেটা import করতে হবে।

### 4.2 The hierarchy: interfaces on top, classes below

You already know interfaces. `List`, `Set` and `Map` are **interfaces** (they say *what* a collection can do). `ArrayList`, `HashSet`, `HashMap` and friends are **classes** that implement them (they decide *how*).

```
                 Collection  (interface)
               ┌─────┴──────┐
             List          Set            (interfaces)
          ┌───┴────┐     ┌──┴─────┐
   ArrayList  LinkedList HashSet TreeSet  (classes)

             Map  (interface: a separate family, key -> value)
          ┌───┴────┐
       HashMap   TreeMap                  (classes)
```

Notice that `Map` is **not** a child of `Collection`: it stores pairs, not single items.

Because `ArrayList` implements `List`, professionals often write the interface type on the left:

```java
List<String> cart = new ArrayList<>();   // "cart is some kind of List"
```

This is the polymorphism you already studied: you could later switch to `new LinkedList<>()` without changing any other line. In this topic we mostly write `ArrayList<String>` on both sides to keep things obvious. Both styles work.

> **বাংলায়:** Interface তুমি আগেই শিখেছ। `List`, `Set` আর `Map` হলো **interface**: এরা বলে একটা collection *কী* করতে পারে। `ArrayList`, `HashSet`, `HashMap` হলো **ক্লাস**, যারা interface-গুলো implement করে ঠিক করে *কীভাবে* করবে। খেয়াল করো, `Map` কিন্তু `Collection`-এর সন্তান নয়, কারণ এটা একক আইটেম নয়, জোড়া (key-value) রাখে।
>
> পেশাদাররা প্রায়ই বাম পাশে interface টাইপ লেখেন: `List<String> cart = new ArrayList<>();`। এটা সেই polymorphism যেটা তুমি আগে শিখেছ: পরে চাইলে শুধু `new LinkedList<>()` লিখে বদলে ফেলা যায়, বাকি কোড ছুঁতে হয় না। এই টপিকে বোঝার সুবিধার জন্য আমরা বেশিরভাগ জায়গায় দুই পাশেই `ArrayList<String>` লিখব। দুটোই সঠিক।

### 4.3 ArrayList: the list you will use most

An `ArrayList` is like an array that resizes itself. Items keep the order you added them, and each has an index starting at **0**.

```java
ArrayList<String> cart = new ArrayList<>();
cart.add("Keyboard");               // [Keyboard]
cart.add("Mouse");                  // [Keyboard, Mouse]
cart.add(0, "Monitor");             // insert at index 0: [Monitor, Keyboard, Mouse]

String first = cart.get(0);         // "Monitor"
cart.set(2, "Wireless Mouse");      // replace index 2: [Monitor, Keyboard, Wireless Mouse]
cart.remove("Keyboard");            // remove by value: [Monitor, Wireless Mouse]
cart.remove(0);                     // remove by index: [Wireless Mouse]

int n = cart.size();                // 1
boolean has = cart.contains("Wireless Mouse");   // true
boolean empty = cart.isEmpty();     // false
```

| Method | What it does |
|---|---|
| `add(item)` | Adds at the end |
| `add(index, item)` | Inserts at a position; later items move right |
| `get(index)` | Returns the item at that index |
| `set(index, item)` | Replaces the item at that index |
| `remove(index)` / `remove(item)` | Removes by position / by value; later items move left |
| `size()` | How many items (not `length`!) |
| `contains(item)` | `true` if the item is in the list |
| `isEmpty()`, `clear()` | Is it empty? / Remove everything |

> **বাংলায়:** `ArrayList` হলো এমন একটা array, যা নিজে নিজে সাইজ বাড়ায়-কমায়। যে ক্রমে আইটেম যোগ করবে সেই ক্রমেই থাকবে, আর প্রতিটি আইটেমের index শুরু হয় **0** থেকে। `add` শেষে যোগ করে, `add(index, item)` নির্দিষ্ট জায়গায় ঢোকায়, `get` পড়ে, `set` বদলায়, `remove` মুছে ফেলে (index দিয়ে বা value দিয়ে), `size()` বলে কয়টা আইটেম আছে, আর `contains` বলে কোনো আইটেম আছে কিনা। মনে রাখো: array-তে `length`, কিন্তু list-এ `size()`।

### 4.4 LinkedList (brief)

A `LinkedList` can do everything an `ArrayList` can, plus it is fast at adding and removing at the **front** and the **back**. That makes it a natural **queue** (first come, first served).

```java
LinkedList<String> queue = new LinkedList<>();
queue.addLast("Token 101");        // join at the back
queue.addFirst("Token 100");       // priority customer jumps to the front
String next = queue.getFirst();    // look at the front: "Token 100"
queue.removeFirst();               // serve (remove) the front customer
```

For everyday lists, choose `ArrayList`. Choose `LinkedList` when you mostly add/remove at the ends.

> **বাংলায়:** `LinkedList` দিয়ে `ArrayList`-এর সব কাজই করা যায়, তবে এর বিশেষ সুবিধা হলো তালিকার **সামনে** আর **পেছনে** দ্রুত যোগ বা মোছা যায়। তাই ব্যাংকের লাইনের মতো **queue** (আগে এলে আগে সেবা) বানাতে এটা খুব মানানসই। সাধারণ তালিকার জন্য `ArrayList` নাও; যখন বেশিরভাগ কাজ দুই প্রান্তে, তখন `LinkedList`।

### 4.5 HashSet: no duplicates allowed

A `Set` stores each value **at most once**. If you add something that's already there, nothing changes, and `add` returns `false`.

```java
HashSet<String> followers = new HashSet<>();
followers.add("rahim_dev");                    // true  (new)
followers.add("robin.codes");                  // true  (new)
boolean again = followers.add("rahim_dev");    // false (already there)
followers.size();                              // 2
followers.contains("rahim_dev");               // true, and very fast
followers.remove("robin.codes");               // unfollow
```

Two things to remember:

- A `HashSet` has **no index**: there is no `get(0)`.
- It does **not** keep insertion order. When you print it, the order may look random, and it can change between Java versions. Never write code that depends on it. If you need order, use `LinkedHashSet` (insertion order) or `TreeSet` (sorted).

> **বাংলায়:** `Set`-এ একটি মান **সর্বোচ্চ একবার** থাকে। আগে থেকে আছে এমন কিছু আবার add করলে কিছুই বদলায় না, আর `add` মেথড `false` ফেরত দেয়। `contains` দিয়ে খোঁজা খুব দ্রুত, লাখ লাখ আইটেম থাকলেও। দুটো কথা মনে রাখো: `HashSet`-এ কোনো index নেই (`get(0)` নেই), আর এটা যোগ করার ক্রম মনে রাখে না। প্রিন্ট করলে ক্রমটা এলোমেলো মনে হতে পারে, এবং জাভার ভার্সন বদলালে বদলেও যেতে পারে। তাই ক্রমের ওপর নির্ভর করে কখনো কোড লিখবে না। ক্রম দরকার হলে `LinkedHashSet` (যোগ করার ক্রম) বা `TreeSet` (সাজানো ক্রম) ব্যবহার করো।

### 4.6 HashMap: look things up by a key

A `Map` stores **key → value** pairs. You look up a value by its key, the way you look up a meaning by its word in a dictionary.

```java
HashMap<String, Double> prices = new HashMap<>();
prices.put("Keyboard", 1500.0);               // add a pair
prices.put("Mouse", 850.0);
prices.put("Mouse", 900.0);                   // same key: the old value is REPLACED

prices.get("Mouse");                          // 900.0
prices.get("Laptop");                         // null (no such key)
prices.getOrDefault("Laptop", 0.0);           // 0.0 instead of null
prices.containsKey("Keyboard");               // true
prices.remove("Keyboard");                    // removes the pair
prices.size();                                // 1
```

To loop over a map, ask it for its keys or its pairs:

```java
for (String name : prices.keySet()) {                       // all keys
    System.out.println(name + " costs " + prices.get(name));
}
for (Map.Entry<String, Double> entry : prices.entrySet()) { // all key-value pairs
    System.out.println(entry.getKey() + " costs " + entry.getValue());
}
```

(`Map.Entry` needs `import java.util.Map;`.) Like `HashSet`, a `HashMap` does **not** promise any order. Use `LinkedHashMap` to keep insertion order, or `TreeMap` to keep keys sorted.

> **বাংলায়:** `Map` রাখে **key → value** জোড়া। ডিকশনারিতে যেমন শব্দ দিয়ে অর্থ খোঁজো, তেমনি এখানে key দিয়ে value খোঁজা হয়। `put` জোড়া যোগ করে; একই key দিয়ে আবার `put` করলে পুরোনো value **বদলে** যায়, কারণ key সবসময় ইউনিক। `get` দিয়ে value পাওয়া যায়; key না থাকলে `get` ফেরত দেয় `null`, আর `getOrDefault` ফেরত দেয় তোমার দেওয়া ডিফল্ট মান। `containsKey` বলে key আছে কিনা। লুপ চালাতে `keySet()` (সব key) বা `entrySet()` (সব key-value জোড়া) ব্যবহার করো। `HashMap`-ও কোনো ক্রমের নিশ্চয়তা দেয় না; ক্রম চাইলে `LinkedHashMap` বা `TreeMap` নাও।

### 4.7 Looping, and removing items safely

There are three ways to walk through a list:

```java
for (String item : cart) { ... }                 // 1. for-each: simplest, read-only
for (int i = 0; i < cart.size(); i++) {          // 2. index loop: when you need i
    System.out.println((i + 1) + ". " + cart.get(i));
}
Iterator<String> it = cart.iterator();           // 3. Iterator: when you REMOVE while looping
while (it.hasNext()) {
    String item = it.next();
    if (item.equals("USB Cable")) {
        it.remove();                             // safe removal
    }
}
```

**Why not just call `cart.remove(item)` inside a for-each loop?** A for-each loop secretly uses an iterator. If you change the list behind that iterator's back, it notices on the next step and throws a `ConcurrentModificationException`. The fix is to use the iterator yourself and call **`it.remove()`**, which removes the current item *and* keeps the iterator up to date.

> **বাংলায়:** List-এর ওপর তিনভাবে লুপ চালানো যায়: (১) for-each, সবচেয়ে সহজ, শুধু পড়ার জন্য; (২) index লুপ, যখন index `i`-এর দরকার হয় (যেমন ক্রমিক নম্বর দেখাতে); (৩) `Iterator`, যখন লুপ চলার সময়ই কিছু মুছতে হবে।
>
> For-each লুপের ভেতরে `cart.remove(item)` কেন চলবে না? For-each লুপ গোপনে একটা iterator ব্যবহার করে। তুমি তার অজান্তে list বদলে ফেললে পরের ধাপে সে সেটা ধরে ফেলে এবং `ConcurrentModificationException` ছুড়ে দেয়। সমাধান: নিজে iterator নিয়ে **`it.remove()`** ডাকো। এটা বর্তমান আইটেমটা মুছে দেয় এবং iterator-কেও হালনাগাদ রাখে।

### 4.8 The `Collections` helper class: sort, reverse, max

`Collections` (with an **s**) is a helper class full of static methods that work on lists:

```java
ArrayList<Integer> marks = new ArrayList<>();
// ... add 78, 92, 65, 88
Collections.sort(marks);        // [65, 78, 88, 92]   smallest first
Collections.reverse(marks);     // [92, 88, 78, 65]   flip the order
Collections.max(marks);         // 92
Collections.min(marks);         // 65
```

`Collections.sort` sorts Strings alphabetically, but **case-sensitively**: every capital letter comes before every small letter (`"Zebra"` before `"apple"`).

> **বাংলায়:** `Collections` (শেষে **s** আছে) হলো একটা helper ক্লাস, যার static মেথডগুলো list নিয়ে কাজ করে: `sort` ছোট থেকে বড় সাজায়, `reverse` ক্রম উল্টে দেয়, `max` আর `min` সবচেয়ে বড় ও ছোট মান দেয়। String সাজানোর সময় খেয়াল রেখো: এটা case-sensitive, অর্থাৎ সব বড় হাতের অক্ষর ছোট হাতের অক্ষরের আগে আসে (`"Zebra"` আসবে `"apple"`-এর আগে)।

### 4.9 Storing your own objects

A collection can hold objects of **your own classes** too. This is how real programs work: a list of `Student`s, a list of `Product`s, a map from account number to `BankAccount`.

```java
ArrayList<Student> students = new ArrayList<>();
students.add(new Student("261010101", "Sabbir Hossain Robin", 3.85));
students.add(new Student("261010102", "Tanvir Hasan", 2.75));

for (Student s : students) {
    System.out.println(s.getName() + ": " + s.getCgpa());
}
```

Give your class a `toString()` method, so that printing an object (or a whole list of them) shows something readable instead of `Student@1b6d3586`. Sorting your own objects needs a **Comparator**, which becomes very easy with lambdas in topic 04.

> **বাংলায়:** Collection-এ **তোমার নিজের ক্লাসের** object-ও রাখা যায়, আর বাস্তব প্রোগ্রাম এভাবেই চলে: `Student`-দের list, `Product`-দের list, অ্যাকাউন্ট নম্বর থেকে `BankAccount`-এর map। ক্লাসে একটা `toString()` মেথড লিখে রাখো, তাহলে object (বা পুরো list) প্রিন্ট করলে `Student@1b6d3586`-এর মতো অদ্ভুত লেখা না এসে পড়ার মতো তথ্য আসবে। নিজের object সাজাতে (sort) **Comparator** লাগে, যেটা টপিক ০৪-এ lambda দিয়ে খুব সহজ হয়ে যাবে।

### 4.10 Wrapper classes and autoboxing

Collections can only hold **objects**, never primitives. So `ArrayList<int>` does not compile. Every primitive type has a matching **wrapper class**:

| Primitive | Wrapper class |
|---|---|
| `int` | `Integer` |
| `double` | `Double` |
| `char` | `Character` |
| `boolean` | `Boolean` |
| `long` | `Long` |

Java converts between them automatically:

```java
ArrayList<Integer> marks = new ArrayList<>();
marks.add(78);              // autoboxing:  int 78  -> Integer object
int first = marks.get(0);   // unboxing:    Integer -> int 78
```

Wrapper classes also have useful static methods, such as `Integer.parseInt("85")` and `Double.parseDouble("3.75")`, which turn text into numbers.

Two warnings:

- An `Integer` can be `null`; an `int` can't. Unboxing `null` throws a `NullPointerException` (see mistake 6 below).
- Compare wrapper objects with **`.equals()`**, not `==`. `==` on objects compares *references*, so `Integer c = 1000, d = 1000; c == d` is `false`, even though `c.equals(d)` is `true`. (Small values from −128 to 127 are cached, so `==` happens to work for them, which makes this bug extra sneaky.)

> **বাংলায়:** Collection-এ শুধু **object** রাখা যায়, primitive নয়। তাই `ArrayList<int>` কম্পাইল হয় না। প্রতিটি primitive-এর একটা জোড়া **wrapper class** আছে: `int`-এর জন্য `Integer`, `double`-এর জন্য `Double`, `char`-এর জন্য `Character` ইত্যাদি। জাভা নিজেই এদের মধ্যে রূপান্তর করে: int থেকে Integer হওয়াকে বলে **autoboxing**, আর Integer থেকে int হওয়াকে **unboxing**। Wrapper ক্লাসে কাজের কিছু মেথডও আছে, যেমন `Integer.parseInt("85")` লেখাকে সংখ্যায় রূপান্তর করে।
>
> দুটো সতর্কতা: `Integer`-এর মান `null` হতে পারে, `int`-এর পারে না; `null` unbox করতে গেলে `NullPointerException` হয়। আর wrapper object তুলনা করবে **`.equals()`** দিয়ে, `==` দিয়ে নয়। Object-এ `==` reference তুলনা করে, তাই `1000 == 1000` দুটো `Integer` হলে `false` আসতে পারে। (−128 থেকে 127 পর্যন্ত ছোট মানগুলো cache করা থাকে বলে সেখানে `==` কাকতালীয়ভাবে কাজ করে, এজন্যই এই bug ধরা কঠিন।)

---

## 5. The code: `Main.java` and `Student.java`, line by line

Open `Main.java` next to this file. Here is what each important line does.

---

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
```

One import per class we use. Without them, the compiler says `cannot find symbol … class ArrayList`.

> **বাংলায়:** যে ক্লাসগুলো ব্যবহার করছি, প্রতিটির জন্য একটা করে import। এগুলো না লিখলে কম্পাইলার `cannot find symbol … class ArrayList` error দেবে।

---

```java
ArrayList<String> cart = new ArrayList<>();
```

Creates an **empty** list that can only hold `String`s. No size is given: it grows by itself. The empty `<>` on the right is the **diamond operator**: Java copies `String` from the left side, so you don't have to type it twice.

> **বাংলায়:** একটা **খালি** list তৈরি হলো, যেখানে শুধু `String` রাখা যাবে। কোনো সাইজ দিতে হয়নি, কারণ এটা নিজে নিজে বড় হয়। ডান পাশের খালি `<>`-কে বলে **diamond operator**: জাভা বাম পাশ থেকে `String` টাইপটা নিজেই বুঝে নেয়, তাই দুইবার লিখতে হয় না।

---

```java
cart.add("Keyboard");
...
System.out.println("Last item  : " + cart.get(cart.size() - 1));
```

`add` appends at the end. The list now has 5 items at indexes 0 to 4, so the last index is always `size() - 1`. Writing `cart.get(cart.size())` would crash with an `IndexOutOfBoundsException`.

> **বাংলায়:** `add` শেষে যোগ করে। এখন list-এ ৫টি আইটেম, index 0 থেকে 4। তাই শেষ index সবসময় `size() - 1`। `cart.get(cart.size())` লিখলে `IndexOutOfBoundsException` দিয়ে প্রোগ্রাম ক্র্যাশ করবে।

---

```java
cart.set(1, "Wireless Mouse");   // replace the item at index 1
cart.remove("Phone Case");       // remove by VALUE
cart.remove(0);                  // remove by INDEX ("Keyboard")
```

`set` **replaces**; it does not insert. `remove` has two versions: give it an object and it removes that value; give it an `int` and it removes the item at that index. After each removal, the later items shift left, so their indexes change.

> **বাংলায়:** `set` আগের আইটেমটা **বদলে** দেয়, নতুন করে ঢোকায় না। `remove`-এর দুটো রূপ: object দিলে সেই মানটা মোছে, আর `int` দিলে সেই index-এর আইটেম মোছে। মোছার পর পরের আইটেমগুলো এক ঘর বামে সরে আসে, তাই তাদের index বদলে যায়।

---

```java
HashMap<String, Double> prices = new HashMap<>();
prices.put("Keyboard", 1500.0);
...
prices.put("USB Cable", 300.0);   // same key again: the old price is REPLACED
```

A map from product name (key) to price (value). We wrote `Double`, not `double`, because collections hold objects. Putting `"USB Cable"` a second time does **not** add a new pair; it replaces 250.0 with 300.0. That's why the map has 5 products, not 6.

> **বাংলায়:** পণ্যের নাম (key) থেকে দাম (value)-এর একটা map। `double` নয়, `Double` লিখেছি, কারণ collection-এ object রাখতে হয়। `"USB Cable"` দ্বিতীয়বার `put` করায় নতুন জোড়া যোগ হয়নি, বরং 250.0 বদলে 300.0 হয়েছে। তাই map-এ পণ্য ৫টি, ৬টি নয়।

---

```java
prices.getOrDefault("Laptop", 0.0)
```

`"Laptop"` is not a key, so `get` would return `null`. `getOrDefault` returns the default we gave (`0.0`) instead, which is much safer when you're about to do maths with the result.

> **বাংলায়:** `"Laptop"` নামে কোনো key নেই, তাই `get` দিলে `null` আসত। `getOrDefault` তার বদলে আমাদের দেওয়া ডিফল্ট মান (`0.0`) দেয়। ফলাফল দিয়ে হিসাব করার আগে এটা অনেক বেশি নিরাপদ।

---

```java
for (String item : cart) {
    double price = prices.getOrDefault(item, 0.0);
    ...
    total = total + price;
}
```

The for-each loop gives us each item of the cart in order. For each one we look up its price in the map. This is the classic **list + map** teamwork: the list says *what* was bought, the map says *how much* each thing costs. `"Gift Wrap"` has no price, so it counts as `0.0`. Notice also that `getOrDefault` returns a `Double` object, which Java **unboxes** into the `double` variable `price` automatically.

> **বাংলায়:** For-each লুপ কার্টের প্রতিটি আইটেম ক্রমানুসারে দেয়, আর প্রতিটির দাম আমরা map থেকে খুঁজি। এটা **list + map**-এর ক্লাসিক জুটি: list বলে *কী* কেনা হয়েছে, map বলে *কত* দাম। `"Gift Wrap"`-এর দাম তালিকায় নেই, তাই সেটা `0.0` ধরা হয়েছে। খেয়াল করো, `getOrDefault` একটা `Double` object ফেরত দেয়, আর জাভা নিজেই সেটাকে unbox করে `double` ভেরিয়েবল `price`-এ রাখে।

---

```java
Iterator<String> it = cart.iterator();
while (it.hasNext()) {
    String item = it.next();
    if (prices.getOrDefault(item, 0.0) > 2000) {
        it.remove();
    }
}
```

**The most important pattern in this lesson.** We remove items *while* looping, so we use an `Iterator`. `hasNext()` asks "is there another item?", `next()` moves to it and returns it, and `it.remove()` deletes the item `next()` just returned. Only `"Headphones"` (2500.0) is over budget, so only it is removed.

> **বাংলায়:** **এই লেসনের সবচেয়ে গুরুত্বপূর্ণ প্যাটার্ন।** লুপ চলার সময়ই আইটেম মুছছি, তাই `Iterator` ব্যবহার করেছি। `hasNext()` জিজ্ঞেস করে "আরও আইটেম আছে?", `next()` পরের আইটেমে গিয়ে সেটা ফেরত দেয়, আর `it.remove()` ঠিক সেই আইটেমটা মুছে দেয় যেটা `next()` এইমাত্র দিয়েছে। শুধু `"Headphones"` (2500.0) বাজেটের বাইরে, তাই শুধু সেটাই মোছা হয়েছে।

---

```java
Collections.sort(cart);
Collections.reverse(cart);
```

`sort` arranges the Strings alphabetically **inside the same list** (it doesn't return a new list). `reverse` flips whatever the current order is.

> **বাংলায়:** `sort` String-গুলোকে বর্ণানুক্রমে সাজায় **একই list-এর ভেতরেই** (নতুন list ফেরত দেয় না)। `reverse` বর্তমান ক্রম যা-ই হোক, সেটা উল্টে দেয়।

---

Now open `Student.java` (used by `Practice.java`, Example 1).

```java
private String id;
private String name;
private double cgpa;
```

A normal encapsulated class: private fields, a constructor, and getters. Nothing special is needed for a class to be stored in a collection.

> **বাংলায়:** একটা সাধারণ encapsulated ক্লাস: private field, একটা constructor আর getter। কোনো ক্লাসের object collection-এ রাখার জন্য বিশেষ কিছু করতে হয় না।

---

```java
@Override
public String toString() {
    return id + " | " + name + " | CGPA " + cgpa;
}
```

`println(s)` and printing a whole list both call `toString()` on each object. Without this method you would see something like `Student@1b6d3586`.

> **বাংলায়:** `println(s)` লিখলে বা পুরো list প্রিন্ট করলে প্রতিটি object-এর `toString()` ডাকা হয়। এই মেথড না থাকলে `Student@1b6d3586`-এর মতো কিছু দেখা যেত।

---

```java
ArrayList<Student> students = new ArrayList<>();
students.add(new Student("261010101", "Sabbir Hossain Robin", 3.85));
```

(In `Practice.java`.) The type in the brackets is now **your** class. Each `new Student(...)` creates an object, and `add` stores a reference to it in the list.

> **বাংলায়:** (`Practice.java`-তে।) এবার bracket-এর ভেতরের টাইপটা **তোমার নিজের** ক্লাস। প্রতিটি `new Student(...)` একটা object তৈরি করে, আর `add` সেই object-এর reference list-এ রেখে দেয়।

---

## 6. Expected output

Output of `java Main.java`:

```
=== STEP 1: Empty cart ===
Cart: [], size: 0

=== STEP 2: Items added ===
Cart       : [Keyboard, Mouse, Headphones, USB Cable, Phone Case]
Size       : 5
First item : Keyboard
Last item  : Phone Case

=== STEP 3: Changed and removed ===
Cart            : [Wireless Mouse, Headphones, USB Cable]
Has Headphones? : true
Has Keyboard?   : false

=== STEP 4: Price list ===
Products in price list : 5
Price of USB Cable     : 300.0
Do we sell a Laptop?   : false
Laptop price (default) : 0.0

=== STEP 5: Bill ===
  Wireless Mouse : 850.0
  Headphones : 2500.0
  USB Cable : 300.0
  Gift Wrap : 0.0
Total: 3650.0

=== STEP 6: Budget mode (max 2000 per item) ===
Removed: Headphones
Cart: [Wireless Mouse, USB Cable, Gift Wrap]

=== STEP 7: Sorting ===
Sorted   : [Gift Wrap, USB Cable, Wireless Mouse]
Reversed : [Wireless Mouse, USB Cable, Gift Wrap]
```

**A list prints itself.** `println(cart)` shows `[item1, item2, …]` because `ArrayList` has its own `toString()`. An array would print something like `[Ljava.lang.String;@5ca881b5`.

**Why is the price of USB Cable `300.0` and the map size 5?** The second `put("USB Cable", 300.0)` replaced the first value instead of adding a pair.

> **বাংলায়:** **List নিজেই নিজেকে প্রিন্ট করতে পারে।** `ArrayList`-এর নিজস্ব `toString()` আছে, তাই `println(cart)` লিখলে `[item1, item2, …]` আসে। Array প্রিন্ট করলে `[Ljava.lang.String;@5ca881b5`-এর মতো অর্থহীন লেখা আসত। আর USB Cable-এর দাম `300.0` এবং map-এর সাইজ ৫, কারণ দ্বিতীয় `put` নতুন জোড়া যোগ না করে আগের মানটা বদলে দিয়েছে।

Output of `java Practice.java`:

```
=== Example 1: Student List ===
  261010101 | Sabbir Hossain Robin | CGPA 3.85
  261010102 | Tanvir Hasan | CGPA 2.75
  261010103 | Rakib Hossain | CGPA 1.95
  261010104 | Farhana Akter | CGPA 3.4
Topper      : Sabbir Hossain Robin
Average CGPA: 2.9875
On probation, removed: Rakib Hossain
Students left: 3

=== Example 2: Followers ===
Followed twice, added again? false
Followers: [robin.codes, tanvir99, rahim_dev, farhana_bd]
Count    : 4
Does tanvir99 follow you? true
After unfollow, count: 3
Story views: 4, unique viewers: 2

=== Example 3: Word Count ===
'java' appears   : 3 times
Has 'python'?    : false
Different words  : 6
Words (keySet)   : [java, powerful, and, everywhere, is, fun]
Alphabetical (entrySet of a TreeMap):
  and -> 2
  everywhere -> 1
  fun -> 1
  is -> 3
  java -> 3
  powerful -> 1

=== Example 4: Exam Marks ===
Marks      : [78, 92, 65, 88, 92]
First mark : 78
Total      : 415
Highest    : 92
Lowest     : 65
Sorted     : [65, 78, 88, 92, 92]
Reversed   : [92, 92, 88, 78, 65]
remove(1)                  : [92, 88, 78, 65]
remove(Integer.valueOf(65)): [92, 88, 78]
Integer.parseInt("85") + 5 = 90

=== Example 5: Bank Queue ===
Waiting      : 4
Next customer: Token 100: Senior citizen (priority)
Last in line : Token 103: Sumi (new account)
Serving -> Token 100: Senior citizen (priority)
Serving -> Token 101: Rahim (deposit)
Serving -> Token 102: Karim (withdraw)
Serving -> Token 103: Sumi (new account)
Queue empty? true
```

**Why is the follower order strange?** We added `rahim_dev, robin.codes, tanvir99, farhana_bd`, but the set printed them in a different order. A `HashSet` places items according to their *hash code*, not the order you added them. The same is true of `counts.keySet()` in Example 3. The order you see is what this Java version happens to produce; it is **not guaranteed**. That's why Example 3 copies the counts into a `TreeMap` before printing them in a promised order (alphabetical).

**Why did `remove(1)` remove a 92 and not the value 1?** For an `ArrayList<Integer>`, `remove(1)` with a plain `int` means "remove **index** 1". To remove a *value*, pass an object: `remove(Integer.valueOf(65))`.

> **বাংলায়:** **Follower-দের ক্রম অদ্ভুত কেন?** আমরা যোগ করেছিলাম `rahim_dev, robin.codes, tanvir99, farhana_bd` ক্রমে, কিন্তু প্রিন্ট হয়েছে অন্য ক্রমে। `HashSet` আইটেম রাখে তাদের *hash code* অনুযায়ী, যোগ করার ক্রমে নয়। Example 3-এর `counts.keySet()`-এর ক্ষেত্রেও একই কথা। তুমি যে ক্রম দেখছ সেটা এই জাভা ভার্সনে এমন এসেছে, এর কোনো **নিশ্চয়তা নেই**। এজন্যই Example 3-এ নির্দিষ্ট ক্রমে (বর্ণানুক্রমে) প্রিন্ট করার আগে count-গুলো একটা `TreeMap`-এ কপি করা হয়েছে।
>
> **`remove(1)` মান 1 না মুছে একটা 92 মুছল কেন?** `ArrayList<Integer>`-এ সাধারণ `int` দিয়ে `remove(1)` মানে "**index** 1-এর আইটেম মোছো"। কোনো *মান* মুছতে চাইলে object দিতে হবে: `remove(Integer.valueOf(65))`।

---

## 7. Common mistakes and how to fix them

These are the **real** messages Java prints.

| # | Mistake | Java says | Fix |
|---|---|---|---|
| 1 | A primitive in the brackets: `ArrayList<int> marks` | `unexpected type` / `required: reference` / `found: int` | Use the wrapper class: `ArrayList<Integer>` |
| 2 | Forgetting the import | `cannot find symbol … symbol: class ArrayList` | Add `import java.util.ArrayList;` at the top |
| 3 | Using array syntax on a list: `cart.length`, `cart[0]` | `cannot find symbol … symbol: variable length` and `array required, but ArrayList<String> found` | Use `cart.size()` and `cart.get(0)` |
| 4 | Forgetting the brackets: `cart.size` | `size has private access in ArrayList` | It's a method: `cart.size()` |
| 5 | Reading past the end: `cart.get(3)` on a 3-item list | Runtime: `IndexOutOfBoundsException: Index 3 out of bounds for length 3` | The last index is `size() - 1` |
| 6 | `int bags = stock.get("Bag");` when `"Bag"` isn't a key | Runtime: `NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "java.util.HashMap.get(Object)" is null` | Use `stock.getOrDefault("Bag", 0)`, or check `containsKey` first |
| 7 | Calling `cart.remove(item)` inside a for-each loop | Runtime: `java.util.ConcurrentModificationException` | Use an `Iterator` and call `it.remove()` |
| 8 | `marks.remove(1)` on an `ArrayList<Integer>` to remove the *value* 1 | No error, but the wrong item (index 1) disappears | `marks.remove(Integer.valueOf(1))` |
| 9 | Comparing `Integer` objects with `==` | No error: `100 == 100` prints `true` but `1000 == 1000` prints `false` | Use `a.equals(b)` |
| 10 | Adding the wrong type: `cart.add(25)` to an `ArrayList<String>` | `incompatible types: int cannot be converted to String` | Add a `String`, or change the list's type |
| 11 | Expecting a `HashSet`/`HashMap` to print in insertion order | No error, just a "random" order | Use `LinkedHashSet`/`LinkedHashMap` (insertion order) or `TreeSet`/`TreeMap` (sorted) |

**Tip:** in mistake 7, the crash happens on the loop's *next* step, not on the `remove` line itself, so the stack trace points at the `for` line. That confuses many students.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: bracket-এর ভেতরে primitive লেখা (`int` না লিখে `Integer` লিখতে হবে); import ভুলে যাওয়া; list-এ array-এর মতো `length` বা `[0]` লেখা (লিখতে হবে `size()` আর `get(0)`); `size`-এর পরে `()` না দেওয়া; শেষ index পার হয়ে যাওয়া (শেষ index হলো `size() - 1`); map-এ নেই এমন key-এর `get` থেকে আসা `null` সরাসরি `int`-এ রাখা (তখন `NullPointerException`, তাই `getOrDefault` ব্যবহার করো); for-each লুপের ভেতরে `remove` করা (তখন `ConcurrentModificationException`, তাই `Iterator` ব্যবহার করো); `Integer` list-এ `remove(1)` দিয়ে মান মুছতে চাওয়া (এটা index মোছে); `Integer` object `==` দিয়ে তুলনা করা; আর `HashSet`/`HashMap` যোগ করার ক্রমে প্রিন্ট হবে বলে আশা করা।
>
> ৭ নম্বর ভুলে ক্র্যাশটা `remove` লাইনে হয় না, হয় লুপের *পরের* ধাপে, তাই error-এর লাইন নম্বর `for` লাইনটা দেখায়। এটা অনেককে বিভ্রান্ত করে।

---

## 8. Comparing similar ideas

### Array vs ArrayList

| | Array | `ArrayList` |
|---|---|---|
| Size | Fixed when created | Grows and shrinks automatically |
| Holds primitives? | Yes: `int[]` | No: use `ArrayList<Integer>` |
| Get an item | `arr[0]` | `list.get(0)` |
| How many | `arr.length` (a field) | `list.size()` (a method) |
| Add / remove | Do it yourself | `add`, `remove` |
| Search | Write a loop | `contains`, `indexOf` |
| Printing | `[I@6d06d69c` (useless) | `[78, 92, 65]` |

> **বাংলায়:** Array-এর সাইজ তৈরির সময়ই ঠিক হয়ে যায়, `ArrayList` নিজে বাড়ে-কমে। Array-তে primitive রাখা যায় (`int[]`), `ArrayList`-এ রাখতে হয় wrapper (`Integer`)। Array-তে `arr[0]` আর `arr.length`, list-এ `get(0)` আর `size()`। আর list-এ যোগ, মোছা, খোঁজার মেথড তৈরি করাই আছে।

### ArrayList vs LinkedList

| | `ArrayList` | `LinkedList` |
|---|---|---|
| Inside | A resizable array | A chain of linked nodes |
| `get(index)` | Very fast | Slow (walks the chain) |
| Add/remove at the front | Slow (shifts everything) | Very fast |
| Use it for | Most lists | Queues, frequent add/remove at the ends |

> **বাংলায়:** `ArrayList`-এর ভেতরে আসলে একটা array থাকে, তাই index দিয়ে পড়া খুব দ্রুত, কিন্তু সামনে যোগ বা মোছা ধীর (সবকিছু সরাতে হয়)। `LinkedList` হলো node-এর শিকল, তাই index দিয়ে পড়া ধীর, কিন্তু দুই প্রান্তে যোগ বা মোছা খুব দ্রুত। বেশিরভাগ ক্ষেত্রে `ArrayList`, queue-এর জন্য `LinkedList`।

### List vs Set vs Map

| | List | Set | Map |
|---|---|---|---|
| Stores | Single items | Single items | Key → value pairs |
| Duplicates | Allowed | Not allowed | Keys not allowed, values allowed |
| Index (`get(0)`) | Yes | No | No (look up by key: `get(key)`) |
| Example | Shopping cart | Followers | Price list, word count |

> **বাংলায়:** List আর Set একক আইটেম রাখে, Map রাখে key-value জোড়া। List-এ duplicate চলে, Set-এ চলে না, Map-এ key duplicate হতে পারে না কিন্তু value পারে। শুধু List-এ index আছে; Map-এ খোঁজা হয় key দিয়ে।

### HashMap vs LinkedHashMap vs TreeMap (same idea for Sets)

| Class | Order when you loop or print | Typical use |
|---|---|---|
| `HashMap` / `HashSet` | No guaranteed order | Fastest general choice |
| `LinkedHashMap` / `LinkedHashSet` | The order you inserted | Keep things as entered (recently viewed items) |
| `TreeMap` / `TreeSet` | Sorted by key | Alphabetical reports, leaderboards |

> **বাংলায়:** `HashMap`/`HashSet` কোনো ক্রমের নিশ্চয়তা দেয় না, তবে সাধারণত সবচেয়ে দ্রুত। `LinkedHashMap`/`LinkedHashSet` যোগ করার ক্রম মনে রাখে। `TreeMap`/`TreeSet` key অনুযায়ী সাজিয়ে রাখে। ক্রম জরুরি হলে শেষের দুটোর একটা বেছে নাও।

### for-each vs index loop vs Iterator

| Loop | Use when | Can remove items safely? |
|---|---|---|
| `for (String s : list)` | You just read every item | No |
| `for (int i = 0; i < list.size(); i++)` | You need the index (numbering, every 2nd item) | Risky: indexes shift after each removal |
| `Iterator` with `it.remove()` | You remove items while looping | **Yes** |

> **বাংলায়:** শুধু পড়ার জন্য for-each; index দরকার হলে (যেমন ক্রমিক নম্বর) index লুপ; আর লুপ চলার সময় মুছতে হলে `Iterator` আর `it.remove()`। Index লুপে মুছলে পরের আইটেমগুলোর index সরে যায়, তাই কোনো আইটেম বাদ পড়ে যেতে পারে।

### `Collection` vs `Collections`

| Name | What it is |
|---|---|
| `Collection` | The **interface** at the top of the hierarchy (List and Set extend it) |
| `Collections` | A **helper class** with static methods: `sort`, `reverse`, `max`, `min` |

> **বাংলায়:** `Collection` (s ছাড়া) হলো hierarchy-র ওপরের **interface**। `Collections` (s সহ) হলো **helper ক্লাস**, যার static মেথড দিয়ে sort, reverse, max, min করা যায়। পরীক্ষায় এই দুটো নিয়ে প্রশ্ন আসতে পারে।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/05-Advanced/01-Collections"

java Main.java       # the shopping cart
java Practice.java   # the five extra examples
```

`Practice.java` uses the `Student` class from `Student.java`. You don't need to compile it separately: since Java 22, `java Practice.java` automatically finds and compiles other classes it needs from `.java` files in the same folder (each class in its own file, named after the class).

If you prefer the classic two steps, `javac *.java` compiles every file in the folder and `java Practice` runs it. That leaves `.class` files behind, which you can delete afterwards.

**In VS Code:** open `Main.java` or `Practice.java` and click the small **Run** link above `public static void main`.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। `Practice.java` ব্যবহার করে `Student.java`-র `Student` ক্লাস, কিন্তু আলাদা করে কম্পাইল করতে হবে না: জাভা ২২ থেকে `java Practice.java` একই ফোল্ডারের অন্য `.java` ফাইল থেকে দরকারি ক্লাস নিজেই খুঁজে কম্পাইল করে নেয় (শর্ত হলো প্রতিটি ক্লাস নিজের নামের ফাইলে থাকবে)। পুরোনো দুই ধাপের পদ্ধতিও চলবে: `javac *.java` তারপর `java Practice`; তবে তাতে `.class` ফাইল তৈরি হবে, পরে মুছে ফেলতে পারো। VS Code-এ `main`-এর ওপরে **Run** ক্লিক করলেও চলবে।

---

## 10. Looking ahead

- **02-Generics:** you've been writing `ArrayList<String>` and `HashMap<String, Double>` all along. Next you'll learn how those angle brackets work and how to write your own generic classes, such as a `Box<T>` that can hold any type safely.
- **03-File-IO:** a list disappears when the program ends. You'll save a list of students to a file and load it back next time.
- **04-Lambdas-and-Streams:** many loops from this topic shrink to one line: `cart.forEach(System.out::println)`, `students.removeIf(s -> s.getCgpa() < 2.0)` (safe removal without an Iterator!) and sorting your own objects with a `Comparator`.
- In the **07 · Projects** stage, every app (banking, student management, e-commerce, social media) is built on lists and maps of your own objects.

> **বাংলায়:** পরের টপিক **Generics**-এ শিখবে `ArrayList<String>`-এর angle bracket আসলে কীভাবে কাজ করে, আর নিজে কীভাবে generic ক্লাস (যেমন যেকোনো টাইপ রাখতে পারে এমন `Box<T>`) লিখতে হয়। **File-IO**-তে শিখবে প্রোগ্রাম বন্ধ হলে হারিয়ে যাওয়া list কীভাবে ফাইলে সেভ করে পরে আবার লোড করতে হয়। **Lambdas-and-Streams**-এ এই টপিকের অনেক লুপ এক লাইনে নেমে আসবে, যেমন `students.removeIf(s -> s.getCgpa() < 2.0)` দিয়ে Iterator ছাড়াই নিরাপদে মোছা, আর `Comparator` দিয়ে নিজের object সাজানো। আর Projects ধাপের প্রতিটি অ্যাপ (ব্যাংকিং, স্টুডেন্ট ম্যানেজমেন্ট, ই-কমার্স, সোশ্যাল মিডিয়া) তোমার নিজের object-এর list আর map দিয়েই তৈরি হবে।

---

## 11. Quick revision notes

- Arrays have a fixed size; collections (in `java.util`) grow and shrink automatically.
- **List** = ordered, indexed, duplicates allowed (`ArrayList`, `LinkedList`). **Set** = no duplicates (`HashSet`). **Map** = key → value, unique keys (`HashMap`).
- `List`, `Set`, `Map` are interfaces; `ArrayList`, `HashSet`, `HashMap` are classes. `Map` does not extend `Collection`.
- ArrayList: `add`, `get`, `set`, `remove`, `size()`, `contains`. Last index = `size() - 1`.
- HashMap: `put` (same key replaces), `get` (missing key → `null`), `getOrDefault`, `containsKey`, `keySet()`, `entrySet()`.
- `HashSet.add` returns `false` for a duplicate. Hash collections have **no guaranteed order**; use `LinkedHash…` or `Tree…` when order matters.
- Remove while looping only with an **Iterator** and `it.remove()`; otherwise you get `ConcurrentModificationException`.
- `Collections.sort / reverse / max / min` work on lists. `Collection` = interface, `Collections` = helper class.
- Collections hold objects only: `int` → `Integer` (autoboxing), `Integer` → `int` (unboxing). Compare wrappers with `.equals()`.
- `remove(1)` on an `ArrayList<Integer>` removes **index** 1; use `remove(Integer.valueOf(1))` for the value.
- **Exam tip:** be ready to explain List vs Set vs Map with one example each, and to write a word-count program with `getOrDefault`.

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো আবার পড়ো: array-এর সাইজ নির্দিষ্ট, collection নিজে বাড়ে-কমে। List মানে ক্রম আর index আছে, duplicate চলে; Set-এ duplicate চলে না; Map-এ key-value জোড়া, key ইউনিক। `List`, `Set`, `Map` interface, আর `ArrayList`, `HashSet`, `HashMap` ক্লাস। লুপের ভেতরে মুছতে হলে শুধু `Iterator` আর `it.remove()`। Hash collection-এ ক্রমের নিশ্চয়তা নেই। Collection-এ শুধু object থাকে, তাই `int`-এর বদলে `Integer`। **পরীক্ষার টিপ:** List, Set, Map-এর পার্থক্য একটা করে উদাহরণসহ বলতে পারা, আর `getOrDefault` দিয়ে word-count প্রোগ্রাম লিখতে পারা, এই দুটো অবশ্যই প্র্যাকটিস করো।

---

## Next step

1. Run `Main.java` and `Practice.java` and compare the output with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Check your work against **`Solutions.md`** only after you've really tried, then tell me when you're done and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করে আউটপুট মিলিয়ে দেখো। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। সত্যিই চেষ্টা করার পরেই কেবল **`Solutions.md`** দেখে মিলিয়ে নাও। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
