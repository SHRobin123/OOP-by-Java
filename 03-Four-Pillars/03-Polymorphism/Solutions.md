# 03 · Polymorphism: Solutions

⚠️ **Spoiler warning.** Complete solutions are below. Attempt each exercise **on your own first**, run it, and only then compare. Reading a solution before trying teaches far less than struggling for 20 minutes. Your solution doesn't have to match mine exactly: if it follows the rules and produces the right kind of output, it's correct.

> **বাংলায়:** ⚠️ **সতর্কতা: নিচে পূর্ণ সমাধান আছে।** প্রতিটি অনুশীলনী আগে **নিজে** চেষ্টা করো, রান করো, তারপর মিলিয়ে দেখো। চেষ্টা না করে সমাধান পড়লে শেখা হয় অনেক কম। তোমার সমাধান হুবহু আমার মতো হতে হবে না: নিয়ম মেনে সঠিক ধরনের আউটপুট দিলেই সেটা সঠিক।

Each solution is **one complete file**: save it as `ExerciseN.java` in this folder and run it with `java ExerciseN.java`. The extra classes are written without `public` at the bottom of the same file.

> **বাংলায়:** প্রতিটি সমাধান **একটি সম্পূর্ণ ফাইল**: এই ফোল্ডারে `ExerciseN.java` নামে সেভ করে `java ExerciseN.java` দিয়ে রান করো। বাড়তি ক্লাসগুলো একই ফাইলের নিচে `public` ছাড়া লেখা আছে।

---

## Exercise 1: Delivery Charge Calculator ⭐

**`Exercise1.java`**

```java
public class Exercise1 {
    public static void main(String[] args) {
        DeliveryCalculator calc = new DeliveryCalculator();

        // The compiler picks the version by the number and types of the arguments
        System.out.println("Dhaka, small parcel          : " + calc.calculate("Dhaka"));
        System.out.println("Chattogram, small parcel     : " + calc.calculate("Chattogram"));
        System.out.println("Dhaka, 3 kg                  : " + calc.calculate("Dhaka", 3));
        System.out.println("Rajshahi, 0.8 kg             : " + calc.calculate("Rajshahi", 0.8));
        System.out.println("Sylhet, 2.5 kg, express      : " + calc.calculate("Sylhet", 2.5, true));
        System.out.println("Dhaka, 1 kg, not express     : " + calc.calculate("Dhaka", 1, false));
    }
}

class DeliveryCalculator {

    // 1) city only
    public double calculate(String city) {
        if (city.equals("Dhaka")) {
            return 60;
        }
        return 120;
    }

    // 2) city + weight: reuses version 1
    public double calculate(String city, double weightKg) {
        double charge = calculate(city);
        if (weightKg > 1) {
            charge = charge + (weightKg - 1) * 20;
        }
        return charge;
    }

    // 3) city + weight + express: reuses version 2
    public double calculate(String city, double weightKg, boolean express) {
        double charge = calculate(city, weightKg);
        if (express) {
            charge = charge + 100;
        }
        return charge;
    }
}
```

**Output**

```
Dhaka, small parcel          : 60.0
Chattogram, small parcel     : 120.0
Dhaka, 3 kg                  : 100.0
Rajshahi, 0.8 kg             : 120.0
Sylhet, 2.5 kg, express      : 250.0
Dhaka, 1 kg, not express     : 60.0
```

**Key idea.** Three methods share the name `calculate`; the compiler picks one by the **number and types of the arguments** (compile-time polymorphism). Each bigger version **calls the smaller one** and adds only its own rule, so the "60 or 120" rule is written once. Notice `calc.calculate("Dhaka", 3)`: `3` is an `int`, and Java widens it to `3.0` to match `double weightKg`.

> **বাংলায়:** তিনটি method-এর নাম `calculate`; কম্পাইলার argument-এর **সংখ্যা আর টাইপ** দেখে কোনটা চলবে ঠিক করে (compile-time polymorphism)। প্রতিটি বড় সংস্করণ ছোটটাকে **ডেকে নেয়** এবং শুধু নিজের নিয়মটুকু যোগ করে, তাই "৬০ নাকি ১২০" নিয়মটা একবারই লেখা হয়েছে। খেয়াল করো, `calc.calculate("Dhaka", 3)`-এ `3` একটা `int`, জাভা সেটাকে `3.0` বানিয়ে `double weightKg`-এর সাথে মিলিয়ে নেয়।

---

## Exercise 2: Ride-Sharing Fares ⭐

**`Exercise2.java`**

```java
public class Exercise2 {
    public static void main(String[] args) {
        Ride[] rides = {
            new BikeRide("Tania", 8),
            new CarRide("Shuvo", 12.5),
            new CngRide("Labiba", 6),
            new BikeRide("Rakib", 3.5)
        };

        double totalEarnings = 0;
        for (int i = 0; i < rides.length; i++) {
            Ride r = rides[i];
            // No type checks: each object runs its own getVehicleType() and calculateFare()
            System.out.println(r.getRiderName() + " | " + r.getVehicleType() + " | "
                    + r.getDistanceKm() + " km | fare " + r.calculateFare() + " Tk");
            totalEarnings = totalEarnings + r.calculateFare();
        }
        System.out.println("Total fares today: " + totalEarnings + " Tk");
    }
}

class Ride {
    private String riderName;
    private double distanceKm;

    public Ride(String riderName, double distanceKm) {
        this.riderName = riderName;
        this.distanceKm = distanceKm;
    }

    public String getRiderName() {
        return riderName;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public String getVehicleType() {
        return "Unknown";
    }

    public double calculateFare() {
        return 0;
    }
}

class BikeRide extends Ride {
    public BikeRide(String riderName, double distanceKm) {
        super(riderName, distanceKm);
    }

    @Override
    public String getVehicleType() {
        return "Bike";
    }

    @Override
    public double calculateFare() {
        return 20 + 12 * getDistanceKm();
    }
}

class CarRide extends Ride {
    public CarRide(String riderName, double distanceKm) {
        super(riderName, distanceKm);
    }

    @Override
    public String getVehicleType() {
        return "Car";
    }

    @Override
    public double calculateFare() {
        return 50 + 25 * getDistanceKm();
    }
}

class CngRide extends Ride {
    public CngRide(String riderName, double distanceKm) {
        super(riderName, distanceKm);
    }

    @Override
    public String getVehicleType() {
        return "CNG";
    }

    @Override
    public double calculateFare() {
        return 30 + 18 * getDistanceKm();
    }
}
```

**Output**

```
Tania | Bike | 8.0 km | fare 116.0 Tk
Shuvo | Car | 12.5 km | fare 362.5 Tk
Labiba | CNG | 6.0 km | fare 138.0 Tk
Rakib | Bike | 3.5 km | fare 62.0 Tk
Total fares today: 678.5 Tk
```

**Key idea.** The loop only knows the type `Ride`, yet every line shows the right vehicle and fare: **dynamic method dispatch** picks each object's own `getVehicleType()` and `calculateFare()` at runtime. To add a new vehicle (say, `AutoRickshawRide`), you write one new class and add it to the array; the loop doesn't change.

> **বাংলায়:** লুপ শুধু `Ride` টাইপটা জানে, তবু প্রতিটি লাইনে সঠিক গাড়ি আর ভাড়া দেখা যায়: **dynamic method dispatch** রানটাইমে প্রতিটি অবজেক্টের নিজস্ব `getVehicleType()` আর `calculateFare()` বেছে নেয়। নতুন কোনো গাড়ি (যেমন `AutoRickshawRide`) যোগ করতে শুধু একটা নতুন ক্লাস লিখে অ্যারেতে রাখলেই হবে; লুপ একটুও বদলাতে হবে না।

---

## Exercise 3: Predict the Output ⭐⭐

**`Exercise3.java`** (the given code, with the correct prediction at the top)

```java
// My prediction (the correct one):
// 0.0
// 200.0
// Account with fee 0.0
// Premium account!
// Account with fee 200.0
// printType(BankAccount)
// printType(StudentAccount)
// printType(StudentAccount)
// true
// false
// Total fees: 250.0

public class Exercise3 {
    public static void main(String[] args) {
        BankAccount a = new StudentAccount();
        StudentAccount s = new StudentAccount();
        BankAccount p = new PremiumAccount();

        System.out.println(a.monthlyFee());
        System.out.println(p.monthlyFee());
        a.describe();
        p.describe();
        printType(a);
        printType(s);
        printType((StudentAccount) a);
        System.out.println(p instanceof BankAccount);
        System.out.println(p instanceof StudentAccount);

        BankAccount[] list = { new BankAccount(), s, p };
        double total = 0;
        for (int i = 0; i < list.length; i++) {
            total = total + list[i].monthlyFee();
        }
        System.out.println("Total fees: " + total);
    }

    public static void printType(BankAccount account) {
        System.out.println("printType(BankAccount)");
    }

    public static void printType(StudentAccount account) {
        System.out.println("printType(StudentAccount)");
    }
}

class BankAccount {
    public double monthlyFee() {
        return 50;
    }

    public void describe() {
        System.out.println("Account with fee " + monthlyFee());
    }
}

class StudentAccount extends BankAccount {
    @Override
    public double monthlyFee() {
        return 0;
    }
}

class PremiumAccount extends BankAccount {
    @Override
    public double monthlyFee() {
        return super.monthlyFee() * 4;
    }

    @Override
    public void describe() {
        System.out.println("Premium account!");
        super.describe();
    }
}
```

**Output**

```
0.0
200.0
Account with fee 0.0
Premium account!
Account with fee 200.0
printType(BankAccount)
printType(StudentAccount)
printType(StudentAccount)
true
false
Total fees: 250.0
```

**Line by line**

| Output | Why |
|---|---|
| `0.0` | `a` holds a `StudentAccount`. **Overriding** is decided at **runtime** by the object, so `StudentAccount.monthlyFee()` runs. It returns `0`, printed as `0.0` because the return type is `double`. |
| `200.0` | `PremiumAccount.monthlyFee()` runs and calls `super.monthlyFee()` (50) × 4. |
| `Account with fee 0.0` | `describe()` exists only in `BankAccount`, but inside it, `monthlyFee()` is called **on the same object**, a `StudentAccount`, so the overridden version runs. |
| `Premium account!` / `Account with fee 200.0` | `PremiumAccount.describe()` prints its line, then `super.describe()` runs `BankAccount`'s version, which again calls the **object's** `monthlyFee()`: 200. |
| `printType(BankAccount)` | **Overloading** is decided at **compile time** from the variable type. `a` is declared as `BankAccount`. |
| `printType(StudentAccount)` | `s` is declared as `StudentAccount`. |
| `printType(StudentAccount)` | The cast `(StudentAccount) a` changes the expression's type at compile time, so the other overload is chosen. |
| `true` | A `PremiumAccount` **is a** `BankAccount`. |
| `false` | A `PremiumAccount` is **not** a `StudentAccount`: they are siblings. |
| `Total fees: 250.0` | 50 (plain) + 0 (student) + 200 (premium), each chosen by dispatch. |

> **বাংলায়:** মূল কথা দুটো। **Overriding** ঠিক হয় **রানটাইমে**, আসল অবজেক্ট দেখে: তাই `a.monthlyFee()` চালায় `StudentAccount`-এরটা (`0.0`)। এমনকি `BankAccount`-এর ভেতরে লেখা `describe()` যখন `monthlyFee()` ডাকে, তখনও একই অবজেক্টের (`StudentAccount`) override করা সংস্করণ চলে। অন্যদিকে **overloading** ঠিক হয় **কম্পাইলের সময়**, ভেরিয়েবলের টাইপ দেখে: `a` ঘোষণা করা `BankAccount` হিসেবে, তাই `printType(a)` বেছে নেয় `printType(BankAccount)`; কিন্তু `(StudentAccount) a` লিখলে কম্পাইলের সময় টাইপ বদলে যায়, তাই অন্য overload চলে। `PremiumAccount` একটি `BankAccount` (`true`), কিন্তু `StudentAccount` নয়, ওরা ভাইবোন (`false`)। মোট ফি: 50 + 0 + 200 = 250।

---

## Exercise 4: Shopping Cart with Special Items ⭐⭐

**`Exercise4.java`**

```java
public class Exercise4 {
    public static void main(String[] args) {
        Item[] cart = {
            new Item("Notebook pack", 350),
            new Laptop("Laptop", 72000, 2),
            new DigitalItem("Java course (video)", 1500, "https://example.com/java-course"),
            new Item("Backpack", 1800),
            new DigitalItem("Bangla font pack", 300, "https://example.com/fonts")
        };

        // 1) Polymorphism only: each item knows its own shipping cost
        System.out.println("--- Cart ---");
        double grandTotal = 0;
        for (int i = 0; i < cart.length; i++) {
            Item item = cart[i];
            System.out.println(item + " | shipping " + item.getShippingCost());
            grandTotal = grandTotal + item.getPrice() + item.getShippingCost();
        }
        System.out.println("Grand total: " + grandTotal + " Tk");

        // 2) Classic instanceof + downcast
        System.out.println("--- Warranty ---");
        for (int i = 0; i < cart.length; i++) {
            if (cart[i] instanceof Laptop) {
                Laptop laptop = (Laptop) cart[i];
                System.out.println(laptop.getName() + ": " + laptop.getWarrantyYears() + " year(s) warranty");
            }
        }

        // 3) Pattern-matching instanceof
        System.out.println("--- Downloads ---");
        for (int i = 0; i < cart.length; i++) {
            if (cart[i] instanceof DigitalItem digital) {
                System.out.println(digital.getName() + ": " + digital.getDownloadLink());
            }
        }
    }
}

class Item {
    private String name;
    private double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getShippingCost() {
        return 60;
    }

    @Override
    public String toString() {
        return name + " (" + price + " Tk)";
    }
}

class Laptop extends Item {
    private int warrantyYears;

    public Laptop(String name, double price, int warrantyYears) {
        super(name, price);
        this.warrantyYears = warrantyYears;
    }

    public int getWarrantyYears() {
        return warrantyYears;
    }

    @Override
    public double getShippingCost() {
        return 150;            // careful packing
    }
}

class DigitalItem extends Item {
    private String downloadLink;

    public DigitalItem(String name, double price, String downloadLink) {
        super(name, price);
        this.downloadLink = downloadLink;
    }

    public String getDownloadLink() {
        return downloadLink;
    }

    @Override
    public double getShippingCost() {
        return 0;              // nothing to ship
    }
}
```

**Output**

```
--- Cart ---
Notebook pack (350.0 Tk) | shipping 60.0
Laptop (72000.0 Tk) | shipping 150.0
Java course (video) (1500.0 Tk) | shipping 0.0
Backpack (1800.0 Tk) | shipping 60.0
Bangla font pack (300.0 Tk) | shipping 0.0
Grand total: 76220.0 Tk
--- Warranty ---
Laptop: 2 year(s) warranty
--- Downloads ---
Java course (video): https://example.com/java-course
Bangla font pack: https://example.com/fonts
```

**Key ideas.**

- **Part 1 needs no type checks:** `item.getShippingCost()` is overridden, so dispatch gives 60, 150 or 0 automatically. `println(item)` uses `Item`'s `toString()`, which every child inherits.
- **Parts 2 and 3 need `instanceof`**, because `getWarrantyYears()` and `getDownloadLink()` exist only in the children. The classic form needs two steps (check, then cast); the pattern-matching form does both in the `if`.
- **Rule of thumb:** if *every* item can answer the question (shipping cost), put the method in the parent and override it. Use `instanceof` only for questions that make sense for *some* items (warranty, download link).

> **বাংলায়:** প্রথম অংশে কোনো টাইপ যাচাই লাগে না: `getShippingCost()` override করা, তাই dispatch নিজে থেকেই ৬০, ১৫০ বা ০ দেয়। দ্বিতীয় আর তৃতীয় অংশে `instanceof` লাগে, কারণ `getWarrantyYears()` আর `getDownloadLink()` শুধু child-দের আছে; ক্লাসিক পদ্ধতিতে দুই ধাপ (যাচাই, তারপর cast), আর pattern matching-এ দুটোই `if`-এর ভেতরে। মনে রাখার নিয়ম: যে প্রশ্নের উত্তর *সব* আইটেম দিতে পারে (শিপিং খরচ), সেই method parent-এ রেখে override করো; `instanceof` ব্যবহার করো শুধু সেই প্রশ্নের জন্য, যা *কিছু* আইটেমের ক্ষেত্রেই অর্থবহ (ওয়ারেন্টি, ডাউনলোড লিংক)।

---

## Exercise 5: Food Delivery Order ⭐⭐⭐

**`Exercise5.java`**

```java
public class Exercise5 {
    public static void main(String[] args) {
        System.out.println("===== Order 1 =====");
        FoodOrder order1 = new FoodOrder();
        order1.add(new Pizza("Chicken Pizza", 450, 'L'));          // overload with 1 argument
        order1.add(new Burger("Beef Burger", 280, true), 2);       // overload with 2 arguments
        order1.add(new Drink("Coke", 40, 1000), 2);
        order1.add(new Drink("Mineral Water", 20, 500));
        order1.printBill();

        System.out.println();
        System.out.println("===== Order 2 =====");
        FoodOrder order2 = new FoodOrder();
        order2.add(new Burger("Chicken Burger", 220, false));
        order2.add(new Drink("Sprite", 40, 250));
        order2.printBill();
    }
}

// ---------------- Menu items (overriding) ----------------

class MenuItem {
    private String name;
    private double basePrice;

    public MenuItem(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public double getPrice() {
        return basePrice;
    }

    public String getDescription() {
        return name;
    }
}

class Pizza extends MenuItem {
    private char size;      // 'S', 'M' or 'L'

    public Pizza(String name, double basePrice, char size) {
        super(name, basePrice);
        this.size = size;
    }

    @Override
    public double getPrice() {
        if (size == 'L') {
            return getBasePrice() + 300;
        } else if (size == 'M') {
            return getBasePrice() + 150;
        }
        return getBasePrice();
    }

    @Override
    public String getDescription() {
        return getName() + " (" + size + ")";
    }
}

class Burger extends MenuItem {
    private boolean extraCheese;

    public Burger(String name, double basePrice, boolean extraCheese) {
        super(name, basePrice);
        this.extraCheese = extraCheese;
    }

    @Override
    public double getPrice() {
        if (extraCheese) {
            return getBasePrice() + 50;
        }
        return getBasePrice();
    }

    @Override
    public String getDescription() {
        if (extraCheese) {
            return getName() + " + cheese";
        }
        return getName();
    }
}

class Drink extends MenuItem {
    private int sizeMl;

    public Drink(String name, double basePrice, int sizeMl) {
        super(name, basePrice);
        this.sizeMl = sizeMl;
    }

    @Override
    public double getPrice() {
        if (sizeMl > 500) {
            return getBasePrice() + 20;
        }
        return getBasePrice();
    }

    @Override
    public String getDescription() {
        return getName() + " " + sizeMl + "ml";
    }
}

// ---------------- The order (overloading + instanceof) ----------------

class FoodOrder {
    private MenuItem[] items = new MenuItem[20];
    private int[] quantities = new int[20];
    private int count = 0;

    // Overload 1: item + quantity
    public void add(MenuItem item, int quantity) {
        if (count == items.length) {
            System.out.println("Order is full!");
            return;
        }
        if (quantity < 1) {
            System.out.println("Quantity must be at least 1.");
            return;
        }
        items[count] = item;
        quantities[count] = quantity;
        count = count + 1;
    }

    // Overload 2: just the item (quantity 1) -> reuses overload 1
    public void add(MenuItem item) {
        add(item, 1);
    }

    public void printBill() {
        double total = 0;
        boolean hasPizza = false;

        for (int i = 0; i < count; i++) {
            double lineTotal = items[i].getPrice() * quantities[i];   // runtime polymorphism
            System.out.println(items[i].getDescription() + " x " + quantities[i] + " = " + lineTotal);
            total = total + lineTotal;
            if (items[i] instanceof Pizza) {
                hasPizza = true;
            }
        }

        // Promotion: with a pizza, one unit of the FIRST drink is free
        if (hasPizza) {
            for (int i = 0; i < count; i++) {
                if (items[i] instanceof Drink drink) {
                    total = total - drink.getPrice();
                    System.out.println("Promotion: one " + drink.getDescription() + " is free (-" + drink.getPrice() + ")");
                    break;        // only the first drink
                }
            }
        }
        System.out.println("Total: " + total + " Tk");
    }
}
```

**Output**

```
===== Order 1 =====
Chicken Pizza (L) x 1 = 750.0
Beef Burger + cheese x 2 = 660.0
Coke 1000ml x 2 = 120.0
Mineral Water 500ml x 1 = 20.0
Promotion: one Coke 1000ml is free (-60.0)
Total: 1490.0 Tk

===== Order 2 =====
Chicken Burger x 1 = 220.0
Sprite 250ml x 1 = 40.0
Total: 260.0 Tk
```

**Key ideas.**

- **Runtime polymorphism:** `printBill()` calls `items[i].getPrice()` and `items[i].getDescription()` without knowing whether the item is a pizza, a burger or a drink. Each class applies its own pricing rule.
- **Compile-time polymorphism:** `add(item)` and `add(item, 2)` are two overloads. The one-argument version simply calls the two-argument version, so the validation lives in one place.
- **`instanceof` for a business rule:** the promotion depends on *which kinds* of items are in the order, so checking types is the right tool here. `break` stops the second loop after the first drink, so only one drink is free.
- **Parallel arrays:** `items[i]` and `quantities[i]` belong together. (Later, in 05-Advanced, collections like `ArrayList` make this much easier.)

**Alternative:** instead of two arrays, you could create a small class `OrderLine` with fields `item` and `quantity`, and keep one `OrderLine[]` array. That's closer to how real systems store orders.

> **বাংলায়:** `printBill()` আইটেমটা পিৎজা, বার্গার নাকি ড্রিংক তা না জেনেই `getPrice()` আর `getDescription()` ডাকে; প্রতিটি ক্লাস নিজের দামের নিয়ম প্রয়োগ করে (runtime polymorphism)। `add(item)` আর `add(item, 2)` দুটো overload (compile-time polymorphism); এক-argument-এর সংস্করণ শুধু দুই-argument-এরটাকে ডাকে, তাই যাচাইয়ের কোড এক জায়গাতেই। অফারটা নির্ভর করে অর্ডারে *কোন ধরনের* আইটেম আছে তার ওপর, তাই এখানে টাইপ যাচাই করাই সঠিক উপায়; `break` প্রথম ড্রিংক পাওয়ার পর লুপ থামিয়ে দেয়, ফলে শুধু একটা ড্রিংকই ফ্রি হয়। `items[i]` আর `quantities[i]` একসাথে একটা লাইন বোঝায় (parallel arrays); পরে `ArrayList`-এর মতো collection শিখলে এটা অনেক সহজ হবে। বিকল্প হিসেবে `item` আর `quantity` field-সহ ছোট একটা `OrderLine` ক্লাস বানিয়ে একটাই `OrderLine[]` অ্যারে রাখতে পারো; বাস্তব সিস্টেম অর্ডার এভাবেই রাখে।
