# 04 · Methods: Solutions

⚠️ **Spoiler warning.** These are complete solutions. Attempt each exercise on your own first, and only open a solution after you've really tried (or after you've finished, to compare). Copying the answer teaches you nothing; getting stuck and then un-stuck is where the learning happens.

> **বাংলায়:** **সাবধান, এখানে পূর্ণ সমাধান আছে।** প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো, আর সত্যিই চেষ্টা করার পরে (অথবা শেষ করে নিজের উত্তর মেলানোর জন্য) তবেই সমাধান দেখো। উত্তর কপি করলে কিছুই শেখা হয় না; আটকে যাওয়া আর নিজে বের হয়ে আসার মধ্যেই আসল শেখা।

Each solution uses two files where needed: the model class in its own file, and the `ExerciseN` main class. Put both in this folder and run `java ExerciseN.java`.

> **বাংলায়:** যেখানে দরকার, সমাধানে দুটি ফাইল আছে: model ক্লাস নিজের ফাইলে, আর `ExerciseN` হলো main ক্লাস। দুটোই এই ফোল্ডারে রেখে `java ExerciseN.java` চালাও।

---

## Exercise 1: Flat Area Calculator

**`Room.java`**

```java
public class Room {

    // ---------- Attributes ----------
    String name;
    double length;   // in feet
    double width;    // in feet

    // ---------- Methods ----------

    // Returns the floor area: length x width
    double getArea() {
        return length * width;
    }

    // Returns the distance around the room: 2 x (length + width)
    double getPerimeter() {
        return 2 * (length + width);
    }

    // Prints everything. It CALLS the two returning methods above.
    void printDetails() {
        System.out.println("Room      : " + name);
        System.out.println("Size      : " + length + " x " + width + " ft");
        System.out.println("Area      : " + getArea() + " sq ft");
        System.out.println("Perimeter : " + getPerimeter() + " ft");
    }

    // Bonus: a yes/no question about the room
    boolean isLarge() {
        return getArea() >= 150;
    }
}
```

**`Exercise1.java`**

```java
public class Exercise1 {

    public static void main(String[] args) {

        // STEP 1: Create three Room objects and set their fields
        Room bedroom = new Room();
        bedroom.name = "Bedroom";
        bedroom.length = 12;
        bedroom.width = 10;

        Room kitchen = new Room();
        kitchen.name = "Kitchen";
        kitchen.length = 8;
        kitchen.width = 7.5;

        Room drawingRoom = new Room();
        drawingRoom.name = "Drawing room";
        drawingRoom.length = 15;
        drawingRoom.width = 12;

        // STEP 2: The same method on three different objects
        System.out.println("===== Flat Details =====");
        bedroom.printDetails();
        System.out.println();
        kitchen.printDetails();
        System.out.println();
        drawingRoom.printDetails();
        System.out.println();

        // STEP 3: Use the RETURNED values in a calculation
        double totalArea = bedroom.getArea() + kitchen.getArea() + drawingRoom.getArea();
        System.out.println("Total flat area: " + totalArea + " sq ft");

        // Bonus: use the boolean method in an if
        if (drawingRoom.isLarge()) {
            System.out.println(drawingRoom.name + " is a large room.");
        }
        if (!kitchen.isLarge()) {
            System.out.println(kitchen.name + " is not a large room.");
        }
    }
}
```

**Output**

```
===== Flat Details =====
Room      : Bedroom
Size      : 12.0 x 10.0 ft
Area      : 120.0 sq ft
Perimeter : 44.0 ft

Room      : Kitchen
Size      : 8.0 x 7.5 ft
Area      : 60.0 sq ft
Perimeter : 31.0 ft

Room      : Drawing room
Size      : 15.0 x 12.0 ft
Area      : 180.0 sq ft
Perimeter : 54.0 ft

Total flat area: 360.0 sq ft
Drawing room is a large room.
Kitchen is not a large room.
```

**Key idea:** `printDetails()` **calls** `getArea()` and `getPerimeter()` instead of repeating the formulas. If the formula ever changes, you fix it in one place. And because `getArea()` *returns* the area (instead of printing it), `main` can add the three areas together. A method that only printed the area would be useless for that calculation.

> **বাংলায়:** মূল ভাবনা: `printDetails()` সূত্রগুলো আবার না লিখে `getArea()` আর `getPerimeter()`-কে **কল করে**। সূত্র কখনো বদলালে এক জায়গায় ঠিক করলেই হবে। আর `getArea()` আয়তন প্রিন্ট না করে **ফেরত দেয়** বলেই `main` তিনটি আয়তন যোগ করতে পারছে। যে মেথড শুধু প্রিন্ট করত, তাকে দিয়ে এই হিসাব করা যেত না।

---

## Exercise 2: Find and Fix the Bugs

**`Exercise2.java`** (fixed)

```java
class MobileWallet {
    String owner;
    double balance;

    void addMoney(double amount) {
        balance = balance + amount;
        // FIX 1: removed "return balance;" -> a void method can't return a value
    }

    double getBalance() {
        return balance;   // FIX 2: a double method MUST return a double (printing is not returning)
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
        wallet.addMoney(1000);        // FIX 3: "1000" was a String; the parameter is a double
        wallet.sendMoney(300);        // FIX 4: SendMoney -> sendMoney (Java is case-sensitive)
        System.out.println(wallet.owner + " has " + wallet.getBalance() + " Tk");   // FIX 5: added ()
        wallet.addMoney(200);         // FIX 6: an instance method needs an object before the dot
        System.out.println("After top-up: " + wallet.getBalance() + " Tk");
    }
}
```

**Output**

```
Sadia has 700.0 Tk
After top-up: 900.0 Tk
```

**The six mistakes:**

| # | Mistake | Compiler said | Fix |
|---|---|---|---|
| 1 | `return balance;` inside the `void` method `addMoney` | `incompatible types: unexpected return value` | Remove it: a `void` method returns nothing |
| 2 | `getBalance()` prints instead of returning | `missing return statement` | `return balance;` |
| 3 | `addMoney("1000")` passes a `String` | `incompatible types: String cannot be converted to double` | `addMoney(1000)` |
| 4 | `SendMoney` with a capital S | `cannot find symbol … method SendMoney(int)` | `sendMoney` |
| 5 | `wallet.getBalance` without `()` | `cannot find symbol … variable getBalance` | `wallet.getBalance()` |
| 6 | `addMoney(200);` with no object | `cannot find symbol … method addMoney(int)` | `wallet.addMoney(200);` |

The compiler first reported mistakes 1, 3, 4, 5 and 6 together. Mistake 2 (`missing return statement`) appeared only after those were fixed.

**Why not keep the `println` inside `getBalance()` and just add `return`?** It would compile, but then every call would also print an extra `Balance: …` line, even in the middle of another sentence. A getter should **answer**, not **talk**: let the caller decide what to print.

> **বাংলায়:** ছয়টি ভুল: `void` মেথড থেকে মান ফেরত দেওয়া; `getBalance()`-এ return-এর বদলে প্রিন্ট করা; `double`-এর জায়গায় `"1000"` (String) পাঠানো; `SendMoney`-তে বড় হাতের S (জাভা case-sensitive); `getBalance`-এর পরে `()` না দেওয়া; আর অবজেক্ট ছাড়া `addMoney(200)` কল করা। কম্পাইলার প্রথমে পাঁচটি error একসাথে দেখিয়েছিল; "missing return statement" এসেছে বাকিগুলো ঠিক করার পরে।
>
> `getBalance()`-এর ভেতরে `println` রেখে শুধু `return` যোগ করলেও কম্পাইল হতো, কিন্তু তখন প্রতিবার কল করলে একটা বাড়তি "Balance: …" লাইন প্রিন্ট হতো। Getter-এর কাজ **উত্তর দেওয়া**, কথা বলা নয়; কী প্রিন্ট হবে, সেটা কলার ঠিক করবে।

---

## Exercise 3: Predict the Output

**`Exercise3.java`** (the given code, with the answer at the top)

```java
// Exercise 3: Predict the Output
//
// Correct output:
//   Tamim: 11 runs from 4 balls
//   Shakib: 11 runs from 3 balls
//   Tamim is batting well
//   22
//   Total: 1111
//
// Trap 1: b.hit(a.getRuns()) gives Shakib a's runs AT THAT MOMENT (5), not 11.
// Trap 2: a.getRuns(); on its own line returns 11, but nobody prints it.
// Trap 3: "Total: " + 11 + 11 joins text from left to right -> "Total: 1111".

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

**Output**

```
Tamim: 11 runs from 4 balls
Shakib: 11 runs from 3 balls
Tamim is batting well
22
Total: 1111
```

**Step by step:**

| Call | Tamim (`a`) runs / balls | Shakib (`b`) runs / balls |
|---|---|---|
| start | 0 / 0 | 0 / 0 |
| `a.hit(4)` | 4 / 1 | 0 / 0 |
| `a.hit()` → calls `hit(1)` | 5 / 2 | 0 / 0 |
| `b.hit(6)` | 5 / 2 | 6 / 1 |
| `a.dotBall()` | 5 / 3 | 6 / 1 |
| `b.hit(a.getRuns())` → `b.hit(5)` | 5 / 3 | 11 / 2 |
| `a.hit(6)` | 11 / 4 | 11 / 2 |
| `b.dotBall()` | 11 / 4 | 11 / 3 |

**The three traps:**

1. `b.hit(a.getRuns())`: Java calls `a.getRuns()` **first**, at that moment it returns `5`, and that 5 becomes the argument. Later changes to `a` don't affect `b`.
2. `a.getRuns();` on its own line: the method returns 11, but nothing stores or prints it, so **nothing appears**. Returning is not printing.
3. `"Total: " + a.getRuns() + b.getRuns()`: Java works left to right. `"Total: " + 11` is the text `"Total: 11"`, and then `+ 11` glues on more text: `"Total: 1111"`. The line before prints `22` because `11 + 11` is done with two numbers. To get a real sum, use brackets: `"Total: " + (a.getRuns() + b.getRuns())`.

> **বাংলায়:** তিনটি ফাঁদ: (১) `b.hit(a.getRuns())`-এ জাভা **আগে** `a.getRuns()` কল করে; সেই মুহূর্তে মান `5`, তাই Shakib পায় 5 রান। পরে `a` বদলালেও `b`-এর কিছু হয় না। (২) `a.getRuns();` আলাদা লাইনে লিখলে মেথড 11 ফেরত দেয় ঠিকই, কিন্তু কেউ সেটা রাখে না বা প্রিন্ট করে না, তাই **কিছুই দেখা যায় না**। ফেরত দেওয়া মানেই প্রিন্ট করা নয়। (৩) `"Total: " + a.getRuns() + b.getRuns()`-এ জাভা বাম থেকে ডানে কাজ করে: আগে `"Total: " + 11` মিলে লেখা হয় `"Total: 11"`, তারপর `+ 11` আরও লেখা জুড়ে দেয়: `"Total: 1111"`। আগের লাইনে `22` আসে, কারণ সেখানে দুটোই সংখ্যা। আসল যোগফল চাইলে ব্র্যাকেট দাও: `"Total: " + (a.getRuns() + b.getRuns())`।

---

## Exercise 4: Online Shop Inventory

**`ProductStock.java`**

```java
public class ProductStock {

    // ---------- Attributes ----------
    String productName;
    double price;
    int quantity;

    // ---------- Methods ----------

    // Adds new pieces to the stock. Validation: amount must be positive.
    void addStock(int amount) {
        if (amount <= 0) {
            System.out.println("Restock refused: amount must be more than 0.");
        } else {
            quantity = quantity + amount;
            System.out.println("Restocked " + amount + " x " + productName + ". In stock: " + quantity);
        }
    }

    // Sells some pieces. Returns true if the sale happened, false if not.
    boolean sell(int amount) {
        if (amount <= 0) {
            System.out.println("Sale refused: amount must be more than 0.");
            return false;
        } else if (amount > quantity) {
            System.out.println("Sale refused: only " + quantity + " x " + productName + " left, customer wants " + amount + ".");
            return false;
        } else {
            quantity = quantity - amount;
            System.out.println("Sold " + amount + " x " + productName + ". In stock: " + quantity);
            return true;
        }
    }

    // OVERLOADED sell(): no argument means "sell one piece".
    // It reuses sell(int) instead of repeating the same checks.
    boolean sell() {
        return sell(1);
    }

    // Returns the money value of everything still in stock
    double getStockValue() {
        return price * quantity;
    }

    // Yes/no question: are we running out?
    boolean isLowStock() {
        return quantity < 5;
    }

    // Prints the status. Calls getStockValue() and isLowStock().
    void showStatus() {
        System.out.println(productName + " | price " + price + " Tk | in stock " + quantity
                + " | value " + getStockValue() + " Tk");
        if (isLowStock()) {
            System.out.println("   LOW STOCK: reorder soon!");
        }
    }
}
```

**`Exercise4.java`**

```java
public class Exercise4 {

    public static void main(String[] args) {

        // STEP 1: Two products in the shop
        ProductStock mouse = new ProductStock();
        mouse.productName = "Wireless Mouse";
        mouse.price = 450.0;
        mouse.quantity = 10;

        ProductStock keyboard = new ProductStock();
        keyboard.productName = "Mechanical Keyboard";
        keyboard.price = 2500.0;
        keyboard.quantity = 3;

        System.out.println("=== Morning stock ===");
        mouse.showStatus();
        keyboard.showStatus();

        // STEP 2: A day of sales. Count the successful ones using the returned boolean.
        System.out.println();
        System.out.println("=== Sales ===");
        int successfulSales = 0;

        if (mouse.sell(4)) {           // OK
            successfulSales++;
        }
        if (mouse.sell()) {            // overloaded version: sells 1
            successfulSales++;
        }
        if (keyboard.sell(5)) {        // refused: only 3 left
            successfulSales++;
        }
        if (keyboard.sell(2)) {        // OK
            successfulSales++;
        }
        if (mouse.sell(0)) {           // refused: invalid amount
            successfulSales++;
        }

        // STEP 3: Restock
        System.out.println();
        System.out.println("=== Restock ===");
        mouse.addStock(10);
        keyboard.addStock(-2);         // refused

        // STEP 4: Evening report
        System.out.println();
        System.out.println("=== Evening stock ===");
        mouse.showStatus();
        keyboard.showStatus();

        double totalValue = mouse.getStockValue() + keyboard.getStockValue();
        System.out.println("Successful sales today : " + successfulSales);
        System.out.println("Total stock value      : " + totalValue + " Tk");
    }
}
```

**Output**

```
=== Morning stock ===
Wireless Mouse | price 450.0 Tk | in stock 10 | value 4500.0 Tk
Mechanical Keyboard | price 2500.0 Tk | in stock 3 | value 7500.0 Tk
   LOW STOCK: reorder soon!

=== Sales ===
Sold 4 x Wireless Mouse. In stock: 6
Sold 1 x Wireless Mouse. In stock: 5
Sale refused: only 3 x Mechanical Keyboard left, customer wants 5.
Sold 2 x Mechanical Keyboard. In stock: 1
Sale refused: amount must be more than 0.

=== Restock ===
Restocked 10 x Wireless Mouse. In stock: 15
Restock refused: amount must be more than 0.

=== Evening stock ===
Wireless Mouse | price 450.0 Tk | in stock 15 | value 6750.0 Tk
Mechanical Keyboard | price 2500.0 Tk | in stock 1 | value 2500.0 Tk
   LOW STOCK: reorder soon!
Successful sales today : 3
Total stock value      : 9250.0 Tk
```

**Key idea:** the overloaded `sell()` is a single line, `return sell(1);`. It reuses all the checks of `sell(int)`, and it passes on that method's answer with `return`. Writing `sell(1);` without `return` would not compile (`missing return statement`), because `sell()` promised to return a `boolean`.

Each `sell` call is placed inside an `if`, so the method runs **and** its answer decides whether `successfulSales` goes up. Only 3 of the 5 sales worked.

**Alternative:** instead of five `if` blocks, you could write `boolean ok = mouse.sell(4);` and then `if (ok) successfulSales++;`. Both styles are fine; the important part is that you *use* the returned value.

> **বাংলায়:** মূল ভাবনা: overloaded `sell()` মাত্র এক লাইনের: `return sell(1);`। এটা `sell(int)`-এর সব যাচাই আবার ব্যবহার করে, আর সেই মেথডের উত্তরই `return` দিয়ে ফেরত পাঠায়। `return` ছাড়া শুধু `sell(1);` লিখলে কম্পাইল হতো না ("missing return statement"), কারণ `sell()` একটি `boolean` ফেরত দেওয়ার কথা দিয়েছে। প্রতিটি `sell` কল `if`-এর ভেতরে রাখা হয়েছে, তাই মেথড চলে **এবং** তার উত্তর দেখে `successfulSales` বাড়ে। বিকল্প হিসেবে আগে `boolean ok = mouse.sell(4);` লিখে পরে `if (ok)` দিয়েও করা যায়; আসল কথা হলো ফেরত আসা মানটা **ব্যবহার করা**।

---

## Exercise 5: The Archaeologist (text adventure)

**`Archaeologist.java`**

```java
public class Archaeologist {

    // ---------- Attributes ----------
    String name;
    int health;
    int stamina;
    int level;
    int cluesFound;      // starts at 0 automatically
    int exploreCount;    // how many times explore() has worked (starts at 0)

    // ---------- Constructor (given in the exercise) ----------
    Archaeologist(String name, int health, int stamina, int level) {
        this.name = name;
        this.health = health;
        this.stamina = stamina;
        this.level = level;
    }

    // ---------- Methods ----------

    // Yes/no: is the archaeologist still standing?
    boolean isAlive() {
        return health > 0;
    }

    // Exploring costs 10 stamina. Odd turns find a clue, even turns hit a trap.
    void explore() {
        if (!isAlive()) {
            System.out.println(name + " has fainted and can't explore.");
        } else if (stamina < 10) {
            System.out.println(name + " is too tired to explore (stamina " + stamina + "). Rest first!");
        } else {
            stamina = stamina - 10;
            exploreCount++;
            if (exploreCount % 2 == 1) {                  // 1st, 3rd, 5th ... explore
                cluesFound++;
                System.out.println(name + " explores the ruins... and finds clue #" + cluesFound + "!");
                if (cluesFound % 2 == 0) {                // every 2nd clue
                    levelUp();                            // a method calling another method
                }
            } else {                                      // 2nd, 4th, 6th ... explore
                health = health - 5;
                System.out.println(name + " explores the ruins... a trap! Loses 5 health.");
            }
        }
    }

    // Fighting costs 15 stamina. A higher level means less damage.
    void fight(int enemyPower) {
        if (!isAlive()) {
            System.out.println(name + " has fainted and can't fight.");
        } else if (stamina < 15) {
            System.out.println(name + " is too tired to fight and runs away!");
        } else {
            int damage = enemyPower - level * 2;          // level 1 blocks 2, level 2 blocks 4 ...
            if (damage < 0) {
                damage = 0;
            }
            stamina = stamina - 15;
            health = health - damage;
            if (health < 0) {
                health = 0;
            }
            System.out.println(name + " fights an enemy (power " + enemyPower + ") and takes " + damage + " damage.");
            if (!isAlive()) {
                System.out.println(name + " has fainted! GAME OVER.");
            }
        }
    }

    // Resting gives back 20 stamina
    void rest() {
        stamina = stamina + 20;
        System.out.println(name + " rests by the campfire. Stamina is now " + stamina + ".");
    }

    // Increases the level and improves the other attributes
    void levelUp() {
        level++;
        health = health + 20;
        stamina = stamina + 10;
        System.out.println("*** LEVEL UP! " + name + " is now level " + level
                + " (+20 health, +10 stamina) ***");
    }

    void showStatus() {
        System.out.println("[" + name + "] level " + level + " | health " + health
                + " | stamina " + stamina + " | clues " + cluesFound);
    }
}
```

**`Exercise5.java`**

```java
public class Exercise5 {

    public static void main(String[] args) {

        // STEP 1: Create the hero with the given constructor
        Archaeologist ayesha = new Archaeologist("Ayesha", 100, 50, 1);
        System.out.println("=== The Lost Temple of Paharpur ===");
        ayesha.showStatus();
        System.out.println();

        // STEP 2: The adventure (a fixed script, so the output is the same every time)
        ayesha.explore();      // explore #1: clue #1
        ayesha.explore();      // explore #2: trap
        ayesha.fight(20);
        ayesha.explore();      // explore #3: clue #2 -> levelUp() is called
        ayesha.explore();      // explore #4: trap
        ayesha.fight(25);      // only 5 stamina: runs away
        ayesha.rest();
        ayesha.fight(25);
        ayesha.explore();      // explore #5: clue #3 (uses her last 10 stamina)
        System.out.println();

        // STEP 3: Final status
        ayesha.showStatus();
        if (ayesha.isAlive()) {
            System.out.println(ayesha.name + " survived the temple with " + ayesha.cluesFound + " clues!");
        }
    }
}
```

**Output**

```
=== The Lost Temple of Paharpur ===
[Ayesha] level 1 | health 100 | stamina 50 | clues 0

Ayesha explores the ruins... and finds clue #1!
Ayesha explores the ruins... a trap! Loses 5 health.
Ayesha fights an enemy (power 20) and takes 18 damage.
Ayesha explores the ruins... and finds clue #2!
*** LEVEL UP! Ayesha is now level 2 (+20 health, +10 stamina) ***
Ayesha explores the ruins... a trap! Loses 5 health.
Ayesha is too tired to fight and runs away!
Ayesha rests by the campfire. Stamina is now 25.
Ayesha fights an enemy (power 25) and takes 21 damage.
Ayesha explores the ruins... and finds clue #3!

[Ayesha] level 2 | health 71 | stamina 0 | clues 3
Ayesha survived the temple with 3 clues!
```

**Key ideas:**

- **Methods calling methods:** `explore()` and `fight()` both call `isAlive()`, and `explore()` calls `levelUp()` after every 2nd clue. `main` never calls `levelUp()` itself: the object levels up on its own when the rule says so.
- **Validation:** every action first checks whether it's allowed (fainted? enough stamina?) and only then changes the fields.
- **The level matters:** at level 1 the 20-power enemy does `20 - 2 = 18` damage; after the level-up, the 25-power enemy does `25 - 4 = 21`.
- **Deterministic:** `exploreCount % 2 == 1` is true on the 1st, 3rd, 5th … explore, so the same script always gives the same story.

**Alternative (bonus):** replace `if (exploreCount % 2 == 1)` with `if (Math.random() < 0.5)`. Clues and traps then come randomly (about half each), and the output changes on every run, so you can't compare it with the output above.

> **বাংলায়:** মূল ভাবনা: **মেথড থেকে মেথড কল:** `explore()` আর `fight()` দুটোই `isAlive()` কল করে, আর প্রতি ২টি clue পর `explore()` নিজেই `levelUp()` কল করে; `main`-কে কখনো `levelUp()` কল করতে হয় না, নিয়ম অনুযায়ী অবজেক্ট নিজেই লেভেল আপ করে। **Validation:** প্রতিটি কাজ আগে দেখে নেয় কাজটা করা যাবে কি না (অজ্ঞান? যথেষ্ট stamina আছে?), তারপর ফিল্ড বদলায়। **লেভেলের প্রভাব:** লেভেল 1-এ ২০ শক্তির শত্রু `20 - 2 = 18` ক্ষতি করে; লেভেল আপের পরে ২৫ শক্তির শত্রু করে `25 - 4 = 21`। **নির্দিষ্ট আউটপুট:** `exploreCount % 2 == 1` শর্তটি ১ম, ৩য়, ৫ম … বারে সত্য হয়, তাই একই স্ক্রিপ্ট সবসময় একই গল্প দেয়।
>
> **বিকল্প (বোনাস):** `if (exploreCount % 2 == 1)`-এর জায়গায় `if (Math.random() < 0.5)` লিখলে clue আর ফাঁদ এলোমেলোভাবে আসবে (মোটামুটি অর্ধেক অর্ধেক), আর প্রতিবার রান করলে আউটপুট বদলে যাবে, তাই ওপরের আউটপুটের সাথে মেলানো যাবে না।
