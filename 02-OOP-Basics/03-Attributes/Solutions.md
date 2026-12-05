# 03 · Attributes: Solutions

⚠️ **Spoiler warning.** Try each exercise on your own first. Struggling with a problem is where most of the learning happens; reading a solution before you've tried only feels like learning. Open a solution when you've finished an exercise (to compare) or when you've been stuck for a good while (and then try again without looking).

> **বাংলায়:** **সাবধান, এখানে সমাধান আছে।** প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো। কোনো সমস্যার সাথে লড়াই করার সময়ই সবচেয়ে বেশি শেখা হয়; চেষ্টা না করে সমাধান পড়লে শুধু মনে হয় শিখছ। সমাধান খুলবে অনুশীলনী শেষ করার পর (মিলিয়ে দেখতে), অথবা অনেকক্ষণ আটকে থাকার পর (তারপর না দেখে আবার নিজে চেষ্টা করবে)।

Exercise 3 uses the `Product.java` that is already in this folder, so there's no need to repeat it here.

> **বাংলায়:** অনুশীলনী ৩ এই ফোল্ডারে আগে থেকেই থাকা `Product.java` ব্যবহার করে, তাই এখানে সেটা আবার দেখানো হয়নি।

---

## Exercise 1: Movie: Defaults First, Then Values

**`Movie.java`**

```java
// Model class: a movie in a streaming app.
// No constructor, so "new Movie()" leaves the attributes at their
// default values (except genre, which has a starting value).
public class Movie {

    String title;               // default: null
    int releaseYear;            // default: 0
    double rating;              // default: 0.0
    boolean isReleased;         // default: false
    String genre = "Drama";     // starting value

    // Prints all five attributes, so main doesn't repeat five printlns
    void show() {
        System.out.println("Title    : " + title);
        System.out.println("Year     : " + releaseYear);
        System.out.println("Rating   : " + rating);
        System.out.println("Released : " + isReleased);
        System.out.println("Genre    : " + genre);
    }
}
```

**`Exercise1.java`**

```java
// Main class: shows default values, then values set with the dot operator.
public class Exercise1 {

    public static void main(String[] args) {
        // 1. A brand-new movie: nothing set yet
        Movie m1 = new Movie();
        System.out.println("--- m1 before ---");
        m1.show();

        // 2. Set four attributes (genre keeps its starting value)
        m1.title = "The Dhaka Code";
        m1.releaseYear = 2024;
        m1.rating = 7.8;
        m1.isReleased = true;
        System.out.println("--- m1 after ---");
        m1.show();

        // 3. A second movie has its OWN copies: only its title is set
        Movie m2 = new Movie();
        m2.title = "Rainy Season";
        System.out.println("--- m2 ---");
        m2.show();
    }
}
```

**Output** (`java Exercise1.java`):

```
--- m1 before ---
Title    : null
Year     : 0
Rating   : 0.0
Released : false
Genre    : Drama
--- m1 after ---
Title    : The Dhaka Code
Year     : 2024
Rating   : 7.8
Released : true
Genre    : Drama
--- m2 ---
Title    : Rainy Season
Year     : 0
Rating   : 0.0
Released : false
Genre    : Drama
```

**Key idea:** three kinds of starting point in one class. Attributes with no value get Java's **defaults** (`null`, `0`, `0.0`, `false`); `genre` has a **starting value** you chose (`"Drama"`); and attributes set with the dot operator get **your** values. `m2` proves that each object has its own copy: setting `m1`'s year to 2024 did nothing to `m2`'s year, which is still `0`. A class with no constructor still allows `new Movie()`, because Java quietly provides an empty constructor (more in 05-Constructors).

> **বাংলায়:** একটি ক্লাসেই তিন রকম শুরু। যেসব attribute-এ মান দেওয়া হয়নি, সেগুলো পায় জাভার **default** (`null`, `0`, `0.0`, `false`); `genre` পায় তোমার বেছে নেওয়া **শুরুর মান** (`"Drama"`); আর ডট দিয়ে সেট করা attribute পায় **তোমার** দেওয়া মান। `m2` প্রমাণ করে প্রতিটি অবজেক্টের নিজস্ব কপি আছে: `m1`-এর year 2024 করলেও `m2`-এর year `0`-ই থাকে। কোনো constructor না থাকলেও `new Movie()` লেখা যায়, কারণ জাভা নিজে থেকেই একটি খালি constructor দিয়ে দেয় (বিস্তারিত 05-Constructors-এ)।

---

## Exercise 2: Instance, Local or Static?

**Part A:**

| Variable | Kind | Why |
|---|---|---|
| `label` | instance | Declared in the class, outside methods, no `static`: one per `LikeButton` |
| `likes` | instance | Same: each button has its own count |
| `allLikes` | static | Declared with `static`: one copy shared by all buttons |
| `step` | local | Declared inside the method `press()` |
| `a`, `b` | local | Declared inside `main` (they are local **reference** variables) |

**Part B / C, the output** (`java Exercise2.java`):

```
Liked! likes = 1, allLikes = 1
Liked! likes = 2, allLikes = 2
Liked! likes = 1, allLikes = 3
2 1 3
Post A / null
```

**Explanation:**

- The first two presses are on `a`: `a.likes` goes 1, 2, and the shared `allLikes` goes 1, 2.
- The third press is on `b`: `b.likes` starts from **its own** 0 and becomes 1, but `allLikes` is shared, so it continues from 2 to 3.
- `step` is created fresh (as `1`) on every call to `press()` and destroyed at the end of the call. It never "remembers" anything.
- `b.label` was never set, so it still has the default value for a `String`: `null`.

**Key idea:** instance variables count **per object**, static variables count **for the whole class**, and local variables only live during one method call.

> **বাংলায়:** `label` আর `likes` হলো instance variable (প্রতিটি বাটনের নিজস্ব); `allLikes` static (সব বাটনের মধ্যে একটিই কপি); `step` local, কারণ `press()` মেথডের ভেতরে declare করা; আর `a`, `b`-ও local, কারণ `main`-এর ভেতরে declare করা (এরা local **reference** variable)। প্রথম দুইবার চাপ পড়ে `a`-তে: `a.likes` হয় 1, 2, আর শেয়ার করা `allLikes`-ও 1, 2। তৃতীয়বার চাপ পড়ে `b`-তে: `b.likes` শুরু হয় **নিজের** 0 থেকে, হয় 1; কিন্তু `allLikes` শেয়ার করা, তাই 2 থেকে বেড়ে 3। `step` প্রতিবার call-এ নতুন করে `1` হিসেবে তৈরি হয় আর call শেষে মুছে যায়। আর `b.label` কেউ সেট করেনি, তাই `String`-এর default value `null`। মূল কথা: instance variable গোনে **প্রতিটি অবজেক্টের জন্য আলাদা**, static গোনে **পুরো ক্লাসের জন্য একসাথে**, আর local শুধু একটি মেথড call চলার সময়টুকু বাঁচে।

---

## Exercise 3: Inventory Manager

**`Exercise3.java`**

```java
// Main class: an inventory manager using the Product class from this folder.
public class Exercise3 {

    public static void main(String[] args) {
        // 1. Three products
        Product laptop = new Product("Laptop Pro 14", 65000.0, 10);
        Product mouse = new Product("Wireless Mouse", 450.0, 120);
        Product keyboard = new Product("Mechanical Keyboard", 3200.0, 35);

        // 2. Categories (they were null until now)
        laptop.category = "Computers";
        mouse.category = "Accessories";
        keyboard.category = "Accessories";

        // 3. A customer buys 4 mice
        mouse.stock = mouse.stock - 4;

        // 4. 20 keyboards arrive
        keyboard.stock = keyboard.stock + 20;

        // 5. The laptop goes on sale: 15% off
        laptop.discountPercent = 15;
        laptop.isOnSale = true;
        laptop.price = laptop.price - (laptop.price * laptop.discountPercent / 100);

        // 6. Show all three
        laptop.showDetails();
        System.out.println();
        mouse.showDetails();
        System.out.println();
        keyboard.showDetails();
        System.out.println();

        // 7. Total inventory value, kept in a LOCAL variable
        double totalValue = laptop.price * laptop.stock
                + mouse.price * mouse.stock
                + keyboard.price * keyboard.stock;
        System.out.println("Total inventory value: " + totalValue + " Tk");

        // 8. The static counter, read through the class name
        System.out.println("Products in the system: " + Product.totalProducts);
    }
}
```

**Output:**

```
Product  : Laptop Pro 14
Price    : 55250.0 Tk
Stock    : 10
Category : Computers
Discount : 15%
On sale  : true

Product  : Wireless Mouse
Price    : 450.0 Tk
Stock    : 116
Category : Accessories
Discount : 0%
On sale  : false

Product  : Mechanical Keyboard
Price    : 3200.0 Tk
Stock    : 55
Category : Accessories
Discount : 0%
On sale  : false

Total inventory value: 780700.0 Tk
Products in the system: 3
```

**Key idea:** every change uses the **"old value → new value"** pattern on one object's attribute: `mouse.stock = mouse.stock - 4;` touches only the mouse. The laptop's new price is `65000.0 - (65000.0 × 15 / 100)` = `65000.0 - 9750.0` = `55250.0`. The total is a **local** variable because it's a one-off calculation for this report, not a fact that belongs to any product. `Product.totalProducts` is `3` because the constructor added 1 to the shared counter for each of the three `new`s.

> **বাংলায়:** প্রতিটি পরিবর্তনে একটি অবজেক্টের attribute-এ **"পুরোনো মান → নতুন মান"** নিয়ম ব্যবহার হয়েছে: `mouse.stock = mouse.stock - 4;` শুধু মাউসকেই বদলায়। ল্যাপটপের নতুন দাম `65000.0 - 9750.0` = `55250.0`। মোট মূল্য রাখা হয়েছে **local** ভেরিয়েবলে, কারণ এটা এই রিপোর্টের জন্য একবারের হিসাব, কোনো পণ্যের নিজস্ব তথ্য নয়। আর `Product.totalProducts` হলো `3`, কারণ তিনবার `new`-এর প্রতিবারই constructor শেয়ার করা কাউন্টারে 1 যোগ করেছে।

---

## Exercise 4: Find and Fix the Bugs

**`Exercise4.java`** (fixed)

```java
public class Exercise4 {
    public static void main(String[] args) {
        Course c = new Course("CSE 1203", "Object Oriented Programming", 3.0);
        c.show();

        c.title = "OOP with Java";      // FIX 1: was "Title"; the attribute is "title"
        c.credits = 3.0;                // FIX 2: was "3.0" (a String); credits is a double

        int enrolled = 0;               // FIX 3: a LOCAL variable gets no default value; give it one
        enrolled = enrolled + 1;
        System.out.println("Enrolled: " + enrolled);

        c.show();
        c.showRoom();
    }
}

class Course {
    String code;
    String title;
    double credits;
    String room = "Room 402";           // FIX 4: room is now an ATTRIBUTE, so every method can use it

    Course(String courseCode, String courseTitle, double courseCredits) {
        code = courseCode;              // FIX 5: was "code = code;" which copied the parameter onto itself
        title = courseTitle;
        credits = courseCredits;
    }

    void show() {
        System.out.println(code + ": " + title + " (" + credits + " credits)");
    }

    void showRoom() {
        System.out.println("Class room: " + room);
    }
}
```

**Output:**

```
CSE 1203: Object Oriented Programming (3.0 credits)
Enrolled: 1
CSE 1203: OOP with Java (3.0 credits)
Class room: Room 402
```

**What Java showed, round by round:**

1. First compile: `cannot find symbol … symbol: variable Title`, `incompatible types: String cannot be converted to double`, and `cannot find symbol … symbol: variable room … location: class Course`.
2. Second compile: `variable enrolled might not have been initialized`.
3. Then it ran, but printed `null: Object Oriented Programming (3.0 credits)`. That's the silent bug: inside the constructor, `code` means the **parameter**, so `code = code;` copied the parameter onto itself, and the attribute `code` kept its default value, `null`.

**Key idea:** these five bugs are the five rules of this topic: exact attribute names, matching types, local variables need a value, a local variable lives only in its own method, and a parameter with the same name hides the attribute.

**Alternatives:**

- For FIX 4, you could also keep `room` local and simply declare it again inside `showRoom()`. Making it an attribute is better here, because the room is a fact about the course that several methods need.
- For FIX 5, the professional style is to keep the name `code` and write `this.code = code;`. `this.code` means "this object's attribute", so the parameter no longer hides it. You'll learn `this` in 05-Constructors.

> **বাংলায়:** প্রথম দফায় কম্পাইলার তিনটি error দেখায়: `Title` খুঁজে পায় না, `"3.0"` (String) `double`-এ রাখা যায় না, আর `showRoom()`-এ `room` খুঁজে পায় না (কারণ `room` ছিল `show()`-এর local variable)। দ্বিতীয় দফায় দেখায় `enrolled`-এ মান দেওয়া হয়নি। তারপর প্রোগ্রাম চলে, কিন্তু প্রিন্ট করে `null: ...`: এটাই নীরব বাগ। Constructor-এর ভেতরে `code` মানে **parameter**, তাই `code = code;` parameter-এর মান parameter-এই রাখে, আর attribute `code` থেকে যায় তার default value `null`। পাঁচটি বাগ আসলে এই টপিকের পাঁচটি নিয়ম: attribute-এর হুবহু নাম, টাইপ মেলানো, local variable-এ মান দেওয়া, local variable শুধু নিজের মেথডেই বাঁচে, আর একই নামের parameter attribute-কে আড়াল করে। পেশাদার স্টাইলে ৫ নম্বর ঠিক করা হয় `this.code = code;` লিখে; `this.code` মানে "এই অবজেক্টের attribute"। `this` শিখবে 05-Constructors-এ।

---

## Exercise 5: Cricket Scoreboard

**`Batter.java`**

```java
// Model class: one batter in a cricket match.
public class Batter {

    // Instance variables: every batter has their OWN
    String name;
    int runs;
    int ballsFaced;

    // Static variable: ONE team total, shared by all batters
    static int teamTotal = 0;

    Batter(String batterName) {
        name = batterName;
    }

    // One ball faced: update this batter AND the shared team total
    void play(int runsOnThisBall) {
        runs = runs + runsOnThisBall;
        ballsFaced = ballsFaced + 1;
        teamTotal = teamTotal + runsOnThisBall;
    }

    // Runs per 100 balls. A batter who hasn't faced a ball gets 0.0
    // (otherwise 0 * 100.0 / 0 would give NaN: "not a number").
    double strikeRate() {
        if (ballsFaced == 0) {
            return 0.0;
        }
        return runs * 100.0 / ballsFaced;
    }

    void showScore() {
        System.out.println(name + ": " + runs + " (" + ballsFaced + " balls) SR " + strikeRate());
    }
}
```

**`Exercise5.java`**

```java
// Main class: simulates the start of an innings.
//
// Why is "runs" an instance variable but "teamTotal" static?
// - runs belongs to ONE batter: Rafi's runs and Tanvir's runs are different
//   numbers, so every Batter object needs its own copy.
// - teamTotal belongs to the whole TEAM: there is only one team score, and
//   every batter's runs must be added to that same number, so it is shared.
// If teamTotal were an instance variable, every batter would have a private
// "team total" that only counted their own runs: Rafi's would say 13,
// Tanvir's 5, and none of them would show the real total of 21.
public class Exercise5 {

    public static void main(String[] args) {
        Batter rafi = new Batter("Rafi");
        Batter tanvir = new Batter("Tanvir");
        Batter arif = new Batter("Arif");      // yet to bat

        // Rafi's balls: 4, 0, 1, 6, 2
        rafi.play(4);
        rafi.play(0);
        rafi.play(1);
        rafi.play(6);
        rafi.play(2);

        // Tanvir's balls: 1, 0, 0, 4
        tanvir.play(1);
        tanvir.play(0);
        tanvir.play(0);
        tanvir.play(4);

        // Extras (wides) belong to no batter: add them to the team only
        int extras = 3;                         // local variable
        Batter.teamTotal = Batter.teamTotal + extras;

        rafi.showScore();
        tanvir.showScore();
        arif.showScore();
        System.out.println("Extras: " + extras);
        System.out.println("Team total: " + Batter.teamTotal);
    }
}
```

**Output:**

```
Rafi: 13 (5 balls) SR 260.0
Tanvir: 5 (4 balls) SR 125.0
Arif: 0 (0 balls) SR 0.0
Extras: 3
Team total: 21
```

**Bonus answer:** without the check, Arif's line prints `Arif: 0 (0 balls) SR NaN`. `0 * 100.0 / 0` is `0.0 / 0`, which has no sensible answer, so Java gives the special `double` value **NaN** ("Not a Number") instead of crashing. (With whole numbers only, `0 / 0` would crash with an `ArithmeticException`; with a `double` involved, you get `NaN`.)

**Key idea:** one class, three kinds of variable, each chosen for a reason. `runs` and `ballsFaced` are **instance** variables (each batter's own); `teamTotal` is **static** (one score shared by the team: Rafi's 13 + Tanvir's 5 + 3 extras = 21); `extras` is **local** (only `main` needs it, for this one calculation). `100.0` (not `100`) makes the strike-rate calculation use decimals: `13 * 100.0 / 5` = `260.0`.

**Alternative:** in a bigger program you'd create a separate `Team` class with an instance variable `total`, and give each `Batter` a reference to its team. That lets two teams have separate totals, which a single static field can't do. Here, static is the simplest way to practise "one value shared by all objects".

> **বাংলায়:** একটি ক্লাসে তিন ধরনের ভেরিয়েবল, প্রতিটি বেছে নেওয়ার পেছনে কারণ আছে। `runs` আর `ballsFaced` হলো **instance** variable, কারণ প্রত্যেক ব্যাটারের নিজস্ব; `teamTotal` **static**, কারণ পুরো দলের স্কোর একটাই (Rafi-র 13 + Tanvir-এর 5 + 3 extras = 21); আর `extras` **local**, কারণ শুধু `main`-এ এই একটি হিসাবের জন্য দরকার। `teamTotal` instance variable হলে প্রত্যেক ব্যাটারের নিজের একটা "দলের মোট" থাকত, যেখানে শুধু তার নিজের রান গোনা হতো, আসল মোট 21 কোথাও দেখা যেত না। `100` না লিখে `100.0` লেখায় হিসাবটা দশমিকে হয়। বোনাস প্রশ্নের উত্তর: পরীক্ষাটি সরিয়ে দিলে Arif-এর জন্য `0.0 / 0` হিসাব হয়, যার কোনো অর্থপূর্ণ উত্তর নেই, তাই জাভা ক্র্যাশ না করে বিশেষ মান **NaN** ("Not a Number") দেয়। বড় প্রোগ্রামে আলাদা একটি `Team` ক্লাস বানানো হতো, যাতে দুই দলের মোট রান আলাদা রাখা যায়; এখানে "সব অবজেক্টের মধ্যে একটি শেয়ার করা মান" অনুশীলনের জন্য static-ই সবচেয়ে সহজ।
