# 05 · Constructors: Solutions

⚠️ **Spoiler warning.** These are complete solutions. Attempt each exercise on your own first, and only open a solution after you've really tried (or after you've finished, to compare). Copying the answer teaches you nothing; getting stuck and then un-stuck is where the learning happens.

> **বাংলায়:** **সাবধান, এখানে পূর্ণ সমাধান আছে।** প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো, আর সত্যিই চেষ্টা করার পরে (অথবা শেষ করে নিজের উত্তর মেলানোর জন্য) তবেই সমাধান দেখো। উত্তর কপি করলে কিছুই শেখা হয় না; আটকে যাওয়া আর নিজে বের হয়ে আসার মধ্যেই আসল শেখা।

Each solution uses two files where needed: the model class in its own file, and the `ExerciseN` main class. Put both in this folder and run `java ExerciseN.java`.

> **বাংলায়:** যেখানে দরকার, সমাধানে দুটি ফাইল আছে: model ক্লাস নিজের ফাইলে, আর `ExerciseN` হলো main ক্লাস। দুটোই এই ফোল্ডারে রেখে `java ExerciseN.java` চালাও।

---

## Exercise 1: Library Books

**`Book.java`**

```java
public class Book {

    // ---------- Attributes ----------
    String title;
    String author;
    double price;
    boolean isAvailable;   // not a parameter: every new book starts on the shelf

    // ---------- Constructor ----------
    Book(String title, String author, double price) {
        this.title = title;          // field = parameter
        this.author = author;
        this.price = price;
        this.isAvailable = true;     // set by the constructor itself
    }

    // ---------- Methods ----------
    void showInfo() {
        System.out.print(title + " by " + author + " | " + price + " Tk | ");
        if (isAvailable) {
            System.out.println("Available");
        } else {
            System.out.println("Borrowed");
        }
    }

    // Bonus
    void borrow() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("You borrowed '" + title + "'.");
        } else {
            System.out.println("Sorry, '" + title + "' is already borrowed.");
        }
    }
}
```

**`Exercise1.java`**

```java
public class Exercise1 {

    public static void main(String[] args) {

        // STEP 1: One line per book, thanks to the constructor
        Book book1 = new Book("Java: The Complete Reference", "Herbert Schildt", 1250.0);
        Book book2 = new Book("Head First Java", "Kathy Sierra", 980.0);
        Book book3 = new Book("Clean Code", "Robert C. Martin", 1100.0);

        // STEP 2: The objects are complete and ready to use
        System.out.println("===== Library =====");
        book1.showInfo();
        book2.showInfo();
        book3.showInfo();

        // Bonus: borrow a book twice
        System.out.println();
        book2.borrow();
        book2.borrow();
        book2.showInfo();
    }
}
```

**Output**

```
===== Library =====
Java: The Complete Reference by Herbert Schildt | 1250.0 Tk | Available
Head First Java by Kathy Sierra | 980.0 Tk | Available
Clean Code by Robert C. Martin | 1100.0 Tk | Available

You borrowed 'Head First Java'.
Sorry, 'Head First Java' is already borrowed.
Head First Java by Kathy Sierra | 980.0 Tk | Borrowed
```

**Key idea:** the constructor sets **two kinds** of fields: three that come from parameters (`this.title = title;` …) and one that doesn't (`this.isAvailable = true;`). Nobody creating a `Book` can forget to make it available, and nobody can create a book without a title, author and price: Java won't compile `new Book()` because there is no no-arg constructor.

**Alternative:** you could also write `isAvailable = true;` at the field itself (`boolean isAvailable = true;`). Both work. Setting it in the constructor keeps all the "starting values" in one place.

> **বাংলায়:** মূল ভাবনা: constructor **দুই ধরনের** ফিল্ড সেট করে: তিনটি আসে parameter থেকে (`this.title = title;` …), আর একটি আসে না (`this.isAvailable = true;`)। ফলে `Book` তৈরির সময় কেউ বইটাকে available করতে ভুলতে পারবে না, আর title, author, price ছাড়া কেউ বই তৈরিও করতে পারবে না: no-arg constructor নেই বলে `new Book()` কম্পাইলই হবে না। বিকল্প হিসেবে ফিল্ডেই সরাসরি `boolean isAvailable = true;` লেখা যায়; দুটোই চলে, তবে constructor-এ লিখলে সব "শুরুর মান" এক জায়গায় থাকে।

---

## Exercise 2: Find and Fix the Bugs

**`Exercise2.java`** (fixed)

```java
class Smartphone {
    String brand;
    String model;
    double price;

    // FIX 1: removed "void". With void, this was an ordinary METHOD, not a constructor.
    Smartphone(String brand, String model, double price) {
        this.brand = brand;      // FIX 2: was "brand = brand;", which left the field null
        this.model = model;
        this.price = price;
    }

    // FIX 3: "smartphone" -> "Smartphone". A constructor's name must match the class exactly.
    Smartphone(String brand, String model) {
        this(brand, model, 15000);
    }

    // FIX 4: added a no-arg constructor, because new Smartphone() needs one.
    // (Once you write any constructor, Java no longer adds the default one.)
    Smartphone() {
        this("Unknown", "phone", 0);
    }

    void showInfo() {
        System.out.println(brand + " " + model + ": " + price + " Tk");
    }
}

public class Exercise2 {
    public static void main(String[] args) {
        Smartphone p1 = new Smartphone("Samsung", "Galaxy A15", 22000);
        Smartphone p2 = new Smartphone("Walton", "Primo S8");
        Smartphone p3 = new Smartphone();
        Smartphone p4 = new Smartphone("Xiaomi", "Redmi 13", 18000);   // FIX 5: added "new"
        p1.showInfo();
        p2.showInfo();
        p3.showInfo();
        p4.showInfo();
    }
}
```

**Output**

```
Samsung Galaxy A15: 22000.0 Tk
Walton Primo S8: 15000.0 Tk
Unknown phone: 0.0 Tk
Xiaomi Redmi 13: 18000.0 Tk
```

**The five mistakes, in the order the compiler finds them:**

| # | Mistake | What you saw | Fix |
|---|---|---|---|
| 1 | `smartphone(...)` with a small s | `invalid method declaration; return type required` | `Smartphone(...)`: the exact class name |
| 2 | `void Smartphone(String, String, double)` | `constructor Smartphone in class Smartphone cannot be applied to given types;` (`required: String,String`, `found: String,String,int`) for `new Smartphone("Samsung", "Galaxy A15", 22000)` and for the `this(...)` call | Remove `void`, so it becomes a real constructor |
| 3 | `new Smartphone()`, but there is no no-arg constructor | `no suitable constructor found for Smartphone(no arguments)` | Add `Smartphone() { this("Unknown", "phone", 0); }` |
| 4 | `Smartphone("Xiaomi", ...)` without `new` | `cannot find symbol … method Smartphone(String,String,int)` | `new Smartphone("Xiaomi", ...)` |
| 5 | `brand = brand;` | **No error.** The output showed `null Galaxy A15: 22000.0 Tk` | `this.brand = brand;` |

Notice how mistake 2 hid behind mistake 1: only after the class name was fixed could the compiler see that the **3-parameter "constructor" was really a method**, so `new Smartphone("Samsung", "Galaxy A15", 22000)` had nothing to match.

**Why does `new Smartphone("Xiaomi", "Redmi 13", 18000)` work with `int` arguments when the parameter is `double`?** Java automatically widens an `int` to a `double` (`18000` → `18000.0`). That's also why the output shows `18000.0`.

> **বাংলায়:** পাঁচটি ভুল: (১) ছোট হাতের `smartphone`, তাই জাভা ভেবেছে এটা return type ছাড়া একটি মেথড; (২) constructor-এর সামনে `void`, ফলে সেটা আসলে একটা সাধারণ মেথড, তাই ৩টি argument-এর সাথে মেলার মতো কোনো constructor ছিল না; (৩) `new Smartphone()`-এর জন্য কোনো no-arg constructor ছিল না, তাই নিজেই একটা লিখতে হয়েছে; (৪) `new` ছাড়া `Smartphone(...)` লেখা, তাই জাভা একই নামের একটা মেথড খুঁজেছে; (৫) `brand = brand;`, যাতে কোনো error আসেনি, কিন্তু আউটপুটে brand এসেছে `null`।
>
> খেয়াল করো, ১ নম্বর ভুল ঠিক না করা পর্যন্ত ২ নম্বরটা লুকিয়ে ছিল। আর parameter `double` হলেও `18000` (`int`) দেওয়া যায়, কারণ জাভা নিজে থেকেই `int`-কে `double`-এ রূপান্তর করে নেয়; সে কারণেই আউটপুটে `18000.0` দেখাচ্ছে।

---

## Exercise 3: Predict the Output

**`Exercise3.java`** (the given code, with the answer at the top)

```java
// Exercise 3: Predict the Output
//
// Correct output:
//   C
//   B
//   A
//   C
//   D
//   C
//   B
//   Medium Latte, sugar 1
//   Small Cappuccino, sugar 2
//   Large Latte, sugar 1
//
// Trap 1: the constructor called with this(...) finishes FIRST, so C prints before B, and B before A.
// Trap 2: "sugar = 5;" changes the PARAMETER sugar, not the field (no "this."), so c2 keeps sugar 2.
// Trap 3: new CoffeeOrder("Large") uses the 1-parameter constructor, not the (String, int) one.

class CoffeeOrder {
    String size;
    String type;
    int sugar;

    CoffeeOrder() {
        this("Medium");
        System.out.println("A");
    }

    CoffeeOrder(String size) {
        this(size, "Latte", 1);
        System.out.println("B");
    }

    CoffeeOrder(String size, String type, int sugar) {
        System.out.println("C");
        this.size = size;
        this.type = type;
        this.sugar = sugar;
    }

    CoffeeOrder(String type, int sugar) {
        this("Small", type, sugar);
        sugar = 5;
        System.out.println("D");
    }

    void show() {
        System.out.println(size + " " + type + ", sugar " + sugar);
    }
}

public class Exercise3 {
    public static void main(String[] args) {
        CoffeeOrder c1 = new CoffeeOrder();
        CoffeeOrder c2 = new CoffeeOrder("Cappuccino", 2);
        CoffeeOrder c3 = new CoffeeOrder("Large");
        c1.show();
        c2.show();
        c3.show();
    }
}
```

**Output**

```
C
B
A
C
D
C
B
Medium Latte, sugar 1
Small Cappuccino, sugar 2
Large Latte, sugar 1
```

**Step by step:**

| Line in `main` | Constructor chosen | Chain | Prints |
|---|---|---|---|
| `new CoffeeOrder()` | no-arg | no-arg → `(String)` → `(String, String, int)` | `C`, `B`, `A` |
| `new CoffeeOrder("Cappuccino", 2)` | `(String, int)` | `(String, int)` → `(String, String, int)` | `C`, `D` |
| `new CoffeeOrder("Large")` | `(String)` | `(String)` → `(String, String, int)` | `C`, `B` |

**The three traps:**

1. **Order of the messages.** Every constructor calls `this(...)` *before* its own `println`, so the deepest constructor prints first. The messages come out in the **reverse** order of the calls: `C B A`, not `A B C`.
2. **`sugar = 5;`** has no `this.`, so it changes the **parameter** `sugar`, which disappears when the constructor ends. The field was already set to `2` by the 3-parameter constructor, so c2 shows `sugar 2`.
3. **`new CoffeeOrder("Large")`** has one `String` argument, so Java picks `CoffeeOrder(String size)`: "Large" becomes the **size**, not the type.

> **বাংলায়:** তিনটি ফাঁদ: (১) প্রতিটি constructor নিজের `println`-এর **আগে** `this(...)` কল করে, তাই সবচেয়ে ভেতরের constructor আগে প্রিন্ট করে; মেসেজগুলো আসে কলের **উল্টো** ক্রমে: `C B A`, `A B C` নয়। (২) `sugar = 5;`-এ `this.` নেই, তাই এটা বদলায় **parameter** `sugar`-কে, যা constructor শেষ হলেই হারিয়ে যায়; ফিল্ডে ৩-parameter-এর constructor আগেই `2` বসিয়ে দিয়েছে, তাই c2 দেখায় `sugar 2`। (৩) `new CoffeeOrder("Large")`-এ একটি মাত্র `String` argument, তাই জাভা বেছে নেয় `CoffeeOrder(String size)`; ফলে "Large" হয় **size**, type নয়।

---

## Exercise 4: Bus Ticket Booking

**`BusTicket.java`**

```java
public class BusTicket {

    // ---------- Attributes ----------
    String passengerName;
    String route;
    String seatType;     // "Non-AC" or "AC"
    double fare;
    String status;       // not a parameter: every new ticket starts as "Booked"

    // ---------- Constructors ----------

    // FULL constructor: the ONLY one that assigns the fields
    BusTicket(String passengerName, String route, String seatType, double fare) {
        this.passengerName = passengerName;
        this.route = route;
        this.seatType = seatType;
        if (fare < 0) {                          // validation
            System.out.println("  Invalid fare " + fare + " for " + passengerName + ", set to 0.");
            this.fare = 0;
        } else {
            this.fare = fare;
        }
        this.status = "Booked";
    }

    // Name + route -> a Non-AC seat for 800 Tk
    BusTicket(String passengerName, String route) {
        this(passengerName, route, "Non-AC", 800);
    }

    // Name only -> the most popular route (and then Non-AC, 800 Tk)
    BusTicket(String passengerName) {
        this(passengerName, "Dhaka - Chattogram");
    }

    // ---------- Methods ----------
    void upgradeToAc() {
        if (seatType.equals("AC")) {             // .equals() compares the text of two Strings
            System.out.println(passengerName + " already has an AC seat.");
        } else {
            seatType = "AC";
            fare = fare + 600;
            System.out.println(passengerName + " upgraded to AC. New fare: " + fare + " Tk");
        }
    }

    void printTicket() {
        System.out.println("----------------------------");
        System.out.println("Passenger : " + passengerName);
        System.out.println("Route     : " + route);
        System.out.println("Seat      : " + seatType);
        System.out.println("Fare      : " + fare + " Tk");
        System.out.println("Status    : " + status);
    }
}
```

**`Exercise4.java`**

```java
public class Exercise4 {

    public static void main(String[] args) {

        // STEP 1: Four tickets, three different constructors
        System.out.println("=== Booking ===");
        BusTicket t1 = new BusTicket("Farhana Islam", "Dhaka - Sylhet", "AC", 1400);   // 4 arguments
        BusTicket t2 = new BusTicket("Sabbir Ahmed", "Dhaka - Rajshahi");              // 2 arguments
        BusTicket t3 = new BusTicket("Jannat Ara");                                    // 1 argument
        BusTicket t4 = new BusTicket("Test User", "Dhaka - Khulna", "Non-AC", -50);    // invalid fare

        // STEP 2: Upgrades
        System.out.println();
        System.out.println("=== Upgrades ===");
        t3.upgradeToAc();
        t1.upgradeToAc();      // already AC

        // STEP 3: Print every ticket
        System.out.println();
        System.out.println("=== Tickets ===");
        t1.printTicket();
        t2.printTicket();
        t3.printTicket();
        t4.printTicket();
    }
}
```

**Output**

```
=== Booking ===
  Invalid fare -50.0 for Test User, set to 0.

=== Upgrades ===
Jannat Ara upgraded to AC. New fare: 1400.0 Tk
Farhana Islam already has an AC seat.

=== Tickets ===
----------------------------
Passenger : Farhana Islam
Route     : Dhaka - Sylhet
Seat      : AC
Fare      : 1400.0 Tk
Status    : Booked
----------------------------
Passenger : Sabbir Ahmed
Route     : Dhaka - Rajshahi
Seat      : Non-AC
Fare      : 800.0 Tk
Status    : Booked
----------------------------
Passenger : Jannat Ara
Route     : Dhaka - Chattogram
Seat      : AC
Fare      : 1400.0 Tk
Status    : Booked
----------------------------
Passenger : Test User
Route     : Dhaka - Khulna
Seat      : Non-AC
Fare      : 0.0 Tk
Status    : Booked
```

**Key idea:** all the real work (assigning, validating, setting `status`) lives in **one** constructor. The 1-parameter constructor chains to the 2-parameter one, which chains to the full one. If the company changes the default fare from 800 to 850, you change exactly one number in one place.

The invalid-fare warning appears under "Booking", **while the object is being created**: validation in the constructor means an invalid ticket can never exist, not even for one line.

**Alternative:** constructor 3 could chain straight to the full constructor: `this(passengerName, "Dhaka - Chattogram", "Non-AC", 800);`. It works, but then the defaults `"Non-AC"` and `800` are written in two places. Chaining step by step avoids that.

> **বাংলায়:** মূল ভাবনা: আসল সব কাজ (মান বসানো, validation, `status` সেট করা) আছে **একটিমাত্র** constructor-এ। ১-parameter-এর constructor কল করে ২-parameter-এরটিকে, আর সেটা কল করে full constructor-কে। কোম্পানি যদি ডিফল্ট ভাড়া 800 থেকে 850 করে, তাহলে এক জায়গায় একটা সংখ্যা বদলালেই হবে। ভুল ভাড়ার সতর্কবার্তা আসে "Booking"-এর নিচে, অর্থাৎ **অবজেক্ট তৈরি হওয়ার সময়েই**: constructor-এ validation থাকলে ভুল টিকিট এক লাইনের জন্যও তৈরি হতে পারে না। বিকল্প হিসেবে constructor 3 সরাসরি full constructor-কে কল করতে পারত, কিন্তু তখন `"Non-AC"` আর `800` দুই জায়গায় লিখতে হতো; ধাপে ধাপে chaining করলে সেটা এড়ানো যায়।

---

## Exercise 5: Social Network User Profile

**`UserProfile.java`**

```java
import java.util.ArrayList;     // ArrayList lives in the java.util package

public class UserProfile {

    // ---------- Attributes ----------
    String username;
    String bio;
    ArrayList<String> friends;   // a growable list of friend names
    ArrayList<String> posts;     // a growable list of post texts

    // ---------- Constructors ----------

    // Main constructor: username and bio come from the caller.
    // The two lists are NOT parameters, but the constructor must still create them.
    UserProfile(String username, String bio) {
        this.username = username;
        this.bio = bio;
        this.friends = new ArrayList<>();   // an empty list, ready for add()
        this.posts = new ArrayList<>();
    }

    // Bonus: username only -> a default bio (chains to the main constructor)
    UserProfile(String username) {
        this(username, "Hey there! I'm new here.");
    }

    // ---------- Methods ----------

    // Validation: you can't befriend yourself, and no duplicates
    void addFriend(String friendName) {
        if (friendName.equals(username)) {
            System.out.println(username + " can't add themselves as a friend.");
        } else if (friends.contains(friendName)) {
            System.out.println(friendName + " is already " + username + "'s friend.");
        } else {
            friends.add(friendName);
            System.out.println(username + " and " + friendName + " are now friends.");
        }
    }

    // Validation: a post can't be empty
    void createPost(String text) {
        if (text.length() == 0) {
            System.out.println(username + " tried to publish an empty post. Refused.");
        } else {
            posts.add(text);
            System.out.println(username + " published post #" + posts.size() + ".");
        }
    }

    int getFriendCount() {
        return friends.size();
    }

    void displayProfile() {
        System.out.println("==============================");
        System.out.println("@" + username);
        System.out.println(bio);
        System.out.println("Friends (" + getFriendCount() + "): " + friends);
        System.out.println("Posts:");
        if (posts.size() == 0) {
            System.out.println("  (no posts yet)");
        }
        for (int i = 0; i < posts.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + posts.get(i));
        }
    }
}
```

**`Exercise5.java`**

```java
public class Exercise5 {

    public static void main(String[] args) {

        // STEP 1: Two profiles, created with the two constructors
        UserProfile sadia = new UserProfile("sadia_codes", "CSE student | Java learner | Dhaka");
        UserProfile imran = new UserProfile("imran_99");

        // STEP 2: Friends (with two invalid attempts)
        System.out.println("=== Friends ===");
        sadia.addFriend("imran_99");
        sadia.addFriend("nafisa.a");
        sadia.addFriend("imran_99");        // duplicate: refused
        sadia.addFriend("sadia_codes");     // herself: refused
        imran.addFriend("sadia_codes");

        // STEP 3: Posts (with one invalid attempt)
        System.out.println();
        System.out.println("=== Posts ===");
        sadia.createPost("Just learned constructor chaining!");
        sadia.createPost("");               // empty: refused
        sadia.createPost("Class Test 1 tomorrow. Wish me luck!");

        // STEP 4: Show both profiles
        System.out.println();
        sadia.displayProfile();
        imran.displayProfile();
    }
}
```

**Output**

```
=== Friends ===
sadia_codes and imran_99 are now friends.
sadia_codes and nafisa.a are now friends.
imran_99 is already sadia_codes's friend.
sadia_codes can't add themselves as a friend.
imran_99 and sadia_codes are now friends.

=== Posts ===
sadia_codes published post #1.
sadia_codes tried to publish an empty post. Refused.
sadia_codes published post #2.

==============================
@sadia_codes
CSE student | Java learner | Dhaka
Friends (2): [imran_99, nafisa.a]
Posts:
  1. Just learned constructor chaining!
  2. Class Test 1 tomorrow. Wish me luck!
==============================
@imran_99
Hey there! I'm new here.
Friends (1): [sadia_codes]
Posts:
  (no posts yet)
```

**Key ideas:**

- **The constructor creates the lists.** `friends` and `posts` aren't parameters, but `this.friends = new ArrayList<>();` is what turns `null` into a real, empty list. Delete that line and the very first `addFriend` call crashes with a `NullPointerException`.
- **Chaining for the bonus.** `UserProfile(String username)` only supplies a default bio and passes everything to the main constructor, so the lists are created in one place for **both** constructors.
- **Validation order.** `addFriend` checks "is it me?" first, then "already a friend?", and only then calls `add`. Each refused attempt leaves the list unchanged.
- `posts.size()` is used twice: as the post number in `createPost` (after adding, so the first post is `#1`) and as the loop limit in `displayProfile`.

**Alternative: arrays with a counter.** Without `ArrayList`, you could write `String[] friends = new String[50];` plus `int friendCount = 0;`, and in `addFriend` do `friends[friendCount] = friendName; friendCount++;`. The constructor would still have to create the arrays. That works, but you must also check `friendCount < friends.length` before adding, and write your own loop instead of `contains`. That extra work is exactly why `ArrayList` was chosen here.

> **বাংলায়:** মূল ভাবনা: **লিস্ট তৈরি করে constructor।** `friends` আর `posts` parameter নয়, কিন্তু `this.friends = new ArrayList<>();` লাইনটাই `null`-কে একটি আসল, খালি লিস্টে পরিণত করে; এই লাইন মুছে দিলে প্রথম `addFriend` কলেই `NullPointerException` দিয়ে প্রোগ্রাম বন্ধ হয়ে যায়। **বোনাসে chaining:** `UserProfile(String username)` শুধু একটা ডিফল্ট bio দিয়ে সব তথ্য মূল constructor-এ পাঠিয়ে দেয়, তাই **দুই** constructor-এর জন্যই লিস্ট তৈরি হয় এক জায়গায়। **Validation-এর ক্রম:** `addFriend` আগে দেখে "এটা কি আমি নিজে?", তারপর "আগে থেকেই ফ্রেন্ড?", তারপরেই `add` করে; প্রত্যাখ্যাত হলে লিস্ট একটুও বদলায় না।
>
> **বিকল্প: array আর কাউন্টার।** `ArrayList` ছাড়াও `String[] friends = new String[50];` আর `int friendCount = 0;` দিয়ে করা যায়; constructor-কে তখনও array তৈরি করতে হবে। কিন্তু তখন যোগ করার আগে `friendCount < friends.length` যাচাই করতে হবে, আর `contains`-এর বদলে নিজেই লুপ লিখতে হবে। এই বাড়তি ঝামেলার কারণেই এখানে `ArrayList` বেছে নেওয়া হয়েছে।
