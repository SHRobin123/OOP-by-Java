# 04 · Methods: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). For example, put the `Room` class of Exercise 1 in its own file, `Room.java`. (`BankAccount`, `GameCharacter`, `StudentResult`, `ShoppingCart` and `SocialPost` are already taken.)
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Methods exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও, যে নামে এই ফোল্ডারে আগে থেকে কোনো ফাইল নেই (অথবা ক্লাসটা নিজের আলাদা ফাইলে রাখো), যেমন Exercise 1-এর `Room` ক্লাস রাখো `Room.java` ফাইলে। `BankAccount`, `GameCharacter`, `StudentResult`, `ShoppingCart` আর `SocialPost` নামগুলো আগেই ব্যবহার হয়ে গেছে। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Flat Area Calculator ⭐ (Easy)

A property website shows the size of every room in a flat. Write a model class `Room` (in `Room.java`) with:

- fields: `name` (text), `length` and `width` (decimals, in feet)
- a method `getArea()` that **returns** `length × width`
- a method `getPerimeter()` that **returns** `2 × (length + width)`
- a `void` method `printDetails()` that prints the room's name, size, area and perimeter. It must **call** `getArea()` and `getPerimeter()`, not repeat the formulas.

In `Exercise1.java`, create three rooms: a bedroom (12 × 10), a kitchen (8 × 7.5) and a drawing room (15 × 12). Call `printDetails()` on each, then use `getArea()` to print the **total area** of the flat:

```
Room      : Bedroom
Size      : 12.0 x 10.0 ft
Area      : 120.0 sq ft
Perimeter : 44.0 ft
...
Total flat area: 360.0 sq ft
```

**Bonus:** add `boolean isLarge()`, which returns `true` when the area is 150 sq ft or more, and use it in an `if`.

> **বাংলায়:** একটি প্রপার্টি ওয়েবসাইট ফ্ল্যাটের প্রতিটি রুমের মাপ দেখায়। `Room.java` ফাইলে `Room` নামে একটি model ক্লাস লেখো: ফিল্ড `name`, `length` আর `width`; মেথড `getArea()` (দৈর্ঘ্য × প্রস্থ **ফেরত দেবে**), `getPerimeter()` (২ × (দৈর্ঘ্য + প্রস্থ) **ফেরত দেবে**), আর একটি `void` মেথড `printDetails()`, যা রুমের সব তথ্য প্রিন্ট করবে। সূত্রগুলো আবার না লিখে `printDetails()`-এর ভেতর থেকে `getArea()` আর `getPerimeter()` **কল করবে**। `Exercise1.java`-তে তিনটি রুম বানিয়ে প্রতিটির `printDetails()` কল করো, তারপর `getArea()` ব্যবহার করে পুরো ফ্ল্যাটের মোট আয়তন প্রিন্ট করো। **বোনাস:** `boolean isLarge()` মেথড যোগ করো, যা আয়তন ১৫০ বর্গফুট বা তার বেশি হলে `true` দেবে, আর সেটা একটি `if`-এ ব্যবহার করো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This mobile wallet program has **6 mistakes** and will not compile. Copy all of it into `Exercise2.java` (a file may contain several classes, but only one of them can be `public`), then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
class MobileWallet {
    String owner;
    double balance;

    void addMoney(double amount) {
        balance = balance + amount;
        return balance;
    }

    double getBalance() {
        System.out.println("Balance: " + balance);
    }

    boolean sendMoney(double amount) {
        if (amount > balance) {
            System.out.println("Not enough balance!");
            return false;
        }
        balance = balance - amount;
        return true;
    }
}

public class Exercise2 {
    public static void main(String[] args) {
        MobileWallet wallet = new MobileWallet();
        wallet.owner = "Sadia";
        wallet.addMoney("1000");
        wallet.SendMoney(300);
        System.out.println(wallet.owner + " has " + wallet.getBalance + " Tk");
        addMoney(200);
        System.out.println("After top-up: " + wallet.getBalance() + " Tk");
    }
}
```

When everything is fixed, the program prints exactly:

```
Sadia has 700.0 Tk
After top-up: 900.0 Tk
```

**Tip:** the compiler won't show all 6 errors at once. Fix what it reports, compile again, and repeat.

> **বাংলায়:** এই মোবাইল ওয়ালেট প্রোগ্রামে **৬টি ভুল** আছে, তাই এটা কম্পাইল হবে না। পুরো কোডটি `Exercise2.java`-তে কপি করো (একটি ফাইলে একাধিক ক্লাস থাকতে পারে, কিন্তু `public` হতে পারে শুধু একটি)। তারপর প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। সব ঠিক হলে প্রোগ্রাম ঠিক ওপরের দুই লাইন প্রিন্ট করবে। কম্পাইলার সব error একবারে দেখাবে না, তাই ঠিক করো, আবার কম্পাইল করো।

---

## Exercise 3: Predict the Output ⭐⭐ (Medium)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
class Batter {
    String name;
    int runs;
    int balls;

    void hit(int r) {
        runs = runs + r;
        balls = balls + 1;
    }

    void hit() {            // overloaded: no argument means a single run
        hit(1);
    }

    void dotBall() {
        balls = balls + 1;
    }

    int getRuns() {
        return runs;
    }

    String getStatus() {
        if (runs >= 10) {
            return name + " is batting well";
        } else {
            return name + " needs more runs";
        }
    }
}

public class Exercise3 {
    public static void main(String[] args) {
        Batter a = new Batter();
        a.name = "Tamim";
        Batter b = new Batter();
        b.name = "Shakib";

        a.hit(4);
        a.hit();
        b.hit(6);
        a.dotBall();
        b.hit(a.getRuns());
        a.hit(6);
        b.dotBall();

        System.out.println(a.name + ": " + a.runs + " runs from " + a.balls + " balls");
        System.out.println(b.name + ": " + b.runs + " runs from " + b.balls + " balls");
        System.out.println(a.getStatus());
        a.getRuns();
        System.out.println(a.getRuns() + b.getRuns());
        System.out.println("Total: " + a.getRuns() + b.getRuns());
    }
}
```

1. Put your prediction as a comment at the top of `Exercise3.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Careful: there are **three** traps. One line prints nothing at all, and the last line is not what it looks like. 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise3.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। সাবধান, এখানে **তিনটি** ফাঁদ আছে: একটি লাইন কিছুই প্রিন্ট করে না, আর শেষ লাইনটা দেখতে যেমন, আসলে তেমন নয়!

---

## Exercise 4: Online Shop Inventory ⭐⭐ (Medium)

An online gadget shop needs to track its stock. Write a model class `ProductStock` (in `ProductStock.java`) with:

- fields: `productName`, `price` (decimal), `quantity` (whole number)
- `void addStock(int amount)`: adds to the stock. **Validation:** refuse an amount of 0 or less.
- `boolean sell(int amount)`: sells pieces and returns `true` if the sale happened. **Validation:** refuse (return `false`) if the amount is 0 or less, or more than the quantity in stock.
- `boolean sell()`: an **overloaded** version that sells exactly one piece. It must **reuse** `sell(int)`, not copy its code.
- `double getStockValue()`: returns `price × quantity`.
- `boolean isLowStock()`: returns `true` when fewer than 5 pieces are left.
- `void showStatus()`: prints the name, price, quantity and stock value, plus a warning line `LOW STOCK: reorder soon!` when `isLowStock()` is true.

In `Exercise4.java`:

1. Create a "Wireless Mouse" (450.0 Tk, 10 in stock) and a "Mechanical Keyboard" (2500.0 Tk, 3 in stock). Show both.
2. Try these sales: mouse 4, mouse 1 (with `sell()`), keyboard 5, keyboard 2, mouse 0.
3. **Count the successful sales** by checking the `boolean` each `sell` call returns.
4. Restock the mouse with 10, and try to restock the keyboard with -2.
5. Show both products again, then print the number of successful sales and the **total stock value** of the shop.

> **বাংলায়:** একটি অনলাইন গ্যাজেট শপের স্টক হিসাব রাখতে হবে। `ProductStock.java` ফাইলে `ProductStock` ক্লাস লেখো। `addStock()` স্টক বাড়াবে (0 বা কম হলে প্রত্যাখ্যান করবে)। `sell(int amount)` বিক্রি করবে এবং সফল হলে `true` ফেরত দেবে; পরিমাণ 0 বা কম হলে, অথবা স্টকের চেয়ে বেশি হলে `false` দেবে। `sell()` হলো **overloaded** সংস্করণ, যা ঠিক একটি পিস বিক্রি করবে এবং কোড কপি না করে `sell(int)`-কেই কল করবে। `getStockValue()` দাম × পরিমাণ ফেরত দেবে, `isLowStock()` ৫টির কম থাকলে `true` দেবে, আর `showStatus()` সব তথ্য প্রিন্ট করবে, স্টক কম থাকলে একটি সতর্কবার্তাও দেখাবে। `Exercise4.java`-তে ওপরের ধাপগুলো অনুযায়ী দুটি পণ্য বানাও, বিক্রি করো, প্রতিটি `sell`-এর ফেরত দেওয়া `boolean` দেখে সফল বিক্রির সংখ্যা গোনো, রিস্টক করো, আর শেষে মোট স্টকের মূল্য প্রিন্ট করো।

---

## Exercise 5: The Archaeologist (text adventure) ⭐⭐⭐ (Challenging)

This is the Archaeologist exercise from your class, written with professional method names. Create `Archaeologist.java` and `Exercise5.java`.

The class has the attributes `name`, `health`, `stamina` and `level`. Add two more `int` fields: `cluesFound` and `exploreCount` (both start at 0 automatically). The **constructor is given**. Copy it exactly:

```java
Archaeologist(String name, int health, int stamina, int level) {
    this.name = name;
    this.health = health;
    this.stamina = stamina;
    this.level = level;
}
```

*It runs when you write `new Archaeologist("Ayesha", 100, 50, 1)` and fills in the four fields, just like the constructor of your `VirtualPet`. `this.name` means "this object's field `name`". Constructors are explained fully in the next topic, 05-Constructors.*

Write these methods:

| Method | What it does |
|---|---|
| `boolean isAlive()` | Returns `true` while `health` is above 0 |
| `void explore()` | Refuse if the archaeologist has fainted, or if `stamina` is below 10. Otherwise use 10 stamina and add 1 to `exploreCount`. On an **odd** `exploreCount` (1st, 3rd, 5th … explore) a clue is found: add 1 to `cluesFound`. After **every 2nd clue**, call `levelUp()`. On an **even** `exploreCount` it's a trap: lose 5 health. |
| `void fight(int enemyPower)` | Refuse if fainted. If `stamina` is below 15, the archaeologist runs away instead. Otherwise use 15 stamina and lose `enemyPower - level × 2` health (never less than 0 damage). If health drops to 0 or below, set it to 0 and print that they fainted. |
| `void rest()` | Gain 20 stamina |
| `void levelUp()` | Add 1 to `level`, 20 to `health` and 10 to `stamina`, and print a "LEVEL UP!" message |
| `void showStatus()` | Print name, level, health, stamina and clues on one line |

In `Exercise5.java`, create `new Archaeologist("Ayesha", 100, 50, 1)` and play this fixed script: `showStatus`, `explore`, `explore`, `fight(20)`, `explore`, `explore`, `fight(25)`, `rest`, `fight(25)`, `explore`, `showStatus`. Print a story message in every method so the output reads like a text adventure. If she is still alive at the end, print how many clues she found.

We use `exploreCount` instead of `Math.random()` so that the output is the **same every time** and you can check it. **Bonus:** make a copy that uses `Math.random()` to decide between clue and trap (for example, `if (Math.random() < 0.5)`). The output will then be different on every run.

> **বাংলায়:** এটা তোমার ক্লাসের Archaeologist অনুশীলনী, পেশাদার নামকরণে লেখা। ক্লাসে থাকবে `name`, `health`, `stamina`, `level`, সাথে আরও দুটি `int` ফিল্ড `cluesFound` আর `exploreCount` (দুটোই নিজে থেকে 0 থেকে শুরু হয়)। Constructor দেওয়া আছে, হুবহু কপি করো; `new Archaeologist("Ayesha", 100, 50, 1)` লিখলে এটা চার ফিল্ডে মান বসিয়ে দেয়, ঠিক তোমার `VirtualPet`-এর constructor-এর মতো। বিস্তারিত পরের টপিকে।
>
> মেথডগুলো: `isAlive()` health 0-এর বেশি থাকলে `true` দেবে। `explore()` অজ্ঞান হলে বা stamina 10-এর কম হলে প্রত্যাখ্যান করবে; নইলে 10 stamina খরচ করে `exploreCount` এক বাড়াবে। বিজোড় বারে (১ম, ৩য়, ৫ম …) একটি clue পাওয়া যাবে, আর প্রতি ২টি clue পর `levelUp()` কল হবে; জোড় বারে ফাঁদ, health 5 কমবে। `fight()` stamina 15-এর কম হলে পালিয়ে যাবে; নইলে 15 stamina খরচ করে `enemyPower - level × 2` health হারাবে (ক্ষতি কখনো 0-এর কম নয়), health 0-তে নামলে অজ্ঞান হবে। `rest()` 20 stamina দেবে, `levelUp()` level 1, health 20 আর stamina 10 বাড়াবে। ওপরের নির্দিষ্ট ক্রমে মেথডগুলো কল করো, আর প্রতিটি মেথডে গল্পের মতো মেসেজ প্রিন্ট করো। আমরা `Math.random()`-এর বদলে `exploreCount` ব্যবহার করছি, যাতে প্রতিবার একই আউটপুট আসে এবং তুমি মিলিয়ে দেখতে পারো। **বোনাস:** `Math.random()` দিয়ে clue না ফাঁদ ঠিক করে আরেকটি সংস্করণ বানাও; তখন প্রতিবার রান করলে আউটপুট আলাদা হবে।
