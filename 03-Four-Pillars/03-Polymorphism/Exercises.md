# 03 · Polymorphism: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or type the command in VS Code's terminal).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). Names already taken here: `Main`, `Practice`, `Checkout`, `Payment`, `CardPayment`, `BkashPayment`, `CashPayment`, `Shape`, `Circle`, `Rectangle`, `Triangle`, `Post`, `PhotoPost`, `VideoPost`, `Discount`, `PercentageDiscount`, `FlatDiscount`. The easiest way: write the extra classes **without** `public` below your `Exercise` class in the same file.
- Write `@Override` on every overriding method, and keep fields `private`.
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Polymorphism exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java` … `Exercise5.java`, আর ক্লাসের নাম ফাইলের নামের সাথে মিলিয়ে রাখো। বাড়তি ক্লাস লাগলে এমন নাম দাও যা এই ফোল্ডারের কোনো ফাইলে আগে থেকে নেই (ওপরের তালিকা দেখো), অথবা ক্লাসটা আলাদা ফাইলে রাখো; সবচেয়ে সহজ হলো একই ফাইলে `public` ছাড়া ক্লাসগুলো লেখা। প্রতিটি override করা method-এ `@Override` লেখো, আর field `private` রাখো। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও।

---

## Exercise 1: Delivery Charge Calculator ⭐ (Easy)

An e-commerce site calculates delivery charges. Create a class `DeliveryCalculator` with **three overloaded** methods named `calculate`:

| Method | Rule |
|---|---|
| `calculate(String city)` | `60` Tk inside `"Dhaka"`, `120` Tk anywhere else |
| `calculate(String city, double weightKg)` | the city charge, plus `20` Tk for every kg **above** 1 kg |
| `calculate(String city, double weightKg, boolean express)` | the previous charge, plus `100` Tk if `express` is `true` |

Tip: let the bigger versions **call the smaller ones** instead of repeating the rules.

In `main`, call all three versions with a few cities and weights and print the results, for example:

```
Dhaka, small parcel          : 60.0
Chattogram, small parcel     : 120.0
Dhaka, 3 kg                  : 100.0
Sylhet, 2.5 kg, express      : 250.0
```

> **বাংলায়:** একটা ই-কমার্স সাইটের ডেলিভারি চার্জ হিসাবের জন্য `DeliveryCalculator` ক্লাস বানাও, যেখানে `calculate` নামে **তিনটি overloaded** method থাকবে: শুধু শহর দিলে ঢাকায় ৬০ টাকা, বাইরে ১২০ টাকা; শহর আর ওজন দিলে তার সাথে ১ কেজির **ওপরে** প্রতি কেজিতে ২০ টাকা; আর express `true` হলে আরও ১০০ টাকা। টিপস: বড় method-গুলো ছোটগুলোকে ডেকে নিক, নিয়ম বারবার লিখো না। `main`-এ কয়েকটা শহর আর ওজন দিয়ে তিনটি সংস্করণই ডেকে ফলাফল প্রিন্ট করো।

---

## Exercise 2: Ride-Sharing Fares ⭐ (Easy)

A ride-sharing app offers bikes, cars and CNGs. Create:

- A parent class `Ride` with private `riderName` and `distanceKm`, a constructor, getters, and two methods: `getVehicleType()` returning `"Unknown"` and `calculateFare()` returning `0`.
- Three child classes that **override both methods**. Use these example rates:

| Class | `getVehicleType()` | `calculateFare()` |
|---|---|---|
| `BikeRide` | `"Bike"` | 20 + 12 per km |
| `CarRide` | `"Car"` | 50 + 25 per km |
| `CngRide` | `"CNG"` | 30 + 18 per km |

In `main`, create **one `Ride[]` array** holding at least one of each, then loop through it and print a line per ride using only `getRiderName()`, `getVehicleType()` and `calculateFare()`. The loop must **not** contain any `if` that checks the type: let polymorphism do the work.

```
Tania | Bike | 8.0 km | fare 116.0 Tk
...
```

> **বাংলায়:** একটা রাইড শেয়ারিং অ্যাপে বাইক, কার আর সিএনজি আছে। parent ক্লাস `Ride`-এ private `riderName` আর `distanceKm`, আর দুটো method: `getVehicleType()` আর `calculateFare()`। তিনটি child ক্লাস (`BikeRide`, `CarRide`, `CngRide`) দুটো method-ই override করবে ওপরের টেবিলের ভাড়া অনুযায়ী। `main`-এ **একটা `Ride[]` অ্যারেতে** সব ধরনের রাইড রাখো, তারপর লুপ চালিয়ে প্রতিটির জন্য একটা লাইন প্রিন্ট করো। লুপের ভেতরে টাইপ যাচাই করার কোনো `if` থাকবে **না**; কাজটা polymorphism-কে করতে দাও।

---

## Exercise 3: Predict the Output ⭐⭐ (Medium)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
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

1. Put your prediction as a comment at the top of `Exercise3.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why. In your explanation, use the words **overloading** or **overriding**, and **compile time** or **runtime**.

(Watch out for `a.describe()`: `describe()` is written in `BankAccount`, but which `monthlyFee()` does it call? 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। অনুমানটা `Exercise3.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে কারণ লেখো, আর ব্যাখ্যায় **overloading** বা **overriding**, এবং **compile time** বা **runtime** শব্দগুলো ব্যবহার করো। `a.describe()`-এর দিকে খেয়াল রেখো: `describe()` লেখা আছে `BankAccount`-এ, কিন্তু সেটা কোন `monthlyFee()` ডাকে?

---

## Exercise 4: Shopping Cart with Special Items ⭐⭐ (Medium)

An online shop sells normal items, laptops and digital products. Create:

- `Item`: private `name`, `price`; getters; `getShippingCost()` returns `60`; `toString()` returns the name and price.
- `Laptop extends Item`: adds private `warrantyYears` and a getter `getWarrantyYears()`; overrides `getShippingCost()` to return `150` (laptops need careful packing).
- `DigitalItem extends Item`: adds private `downloadLink` and a getter `getDownloadLink()`; overrides `getShippingCost()` to return `0`.

In `main`, put at least four items (including at least one laptop and one digital item) into an `Item[] cart`, and then:

1. Print each item with its shipping cost, and the **grand total** (prices + shipping). No type checks here: just polymorphism.
2. Using the **classic** `instanceof` + downcast, print the warranty for every laptop.
3. Using **pattern-matching** `instanceof`, print the download link for every digital item.

> **বাংলায়:** একটা অনলাইন শপে সাধারণ পণ্য, ল্যাপটপ আর ডিজিটাল পণ্য বিক্রি হয়। `Item`-এর শিপিং খরচ ৬০ টাকা; `Laptop` সেটা override করে ১৫০ টাকা করে এবং ওয়ারেন্টির তথ্য রাখে; `DigitalItem` শিপিং ০ টাকা করে এবং একটা ডাউনলোড লিংক রাখে। `main`-এ অন্তত চারটি পণ্য একটা `Item[] cart`-এ রাখো। তারপর (১) টাইপ যাচাই ছাড়া শুধু polymorphism দিয়ে প্রতিটি পণ্য শিপিং খরচসহ প্রিন্ট করো এবং সর্বমোট দাম বের করো, (২) **ক্লাসিক** `instanceof` আর downcast দিয়ে প্রতিটি ল্যাপটপের ওয়ারেন্টি প্রিন্ট করো, (৩) **pattern-matching** `instanceof` দিয়ে প্রতিটি ডিজিটাল পণ্যের ডাউনলোড লিংক প্রিন্ট করো।

---

## Exercise 5: Food Delivery Order ⭐⭐⭐ (Challenging)

Build the order system of a food delivery app, using **both kinds of polymorphism**.

**Menu items** (a hierarchy with overriding):

| Class | Extra field | `getPrice()` | `getDescription()` |
|---|---|---|---|
| `MenuItem` (parent) | `name`, `basePrice` | `basePrice` | the name |
| `Pizza` | `size` (`'S'`, `'M'` or `'L'`) | S: base, M: base + 150, L: base + 300 | e.g. `"Chicken Pizza (L)"` |
| `Burger` | `extraCheese` (`boolean`) | base, + 50 with extra cheese | e.g. `"Beef Burger + cheese"` |
| `Drink` | `sizeMl` | base, + 20 if more than 500 ml | e.g. `"Coke 1000ml"` |

**The order** (a class `FoodOrder` with overloading):

- It stores up to 20 lines in two arrays: `MenuItem[] items` and `int[] quantities`, plus a `count`.
- Two **overloaded** methods: `add(MenuItem item, int quantity)` and `add(MenuItem item)`, which simply calls `add(item, 1)`.
- `printBill()` prints one line per item (description × quantity = line total), then the total.
- **Promotion:** if the order contains **at least one `Pizza`**, the **first `Drink`** in the order gets one unit free (subtract its price once). Use `instanceof` to detect pizzas and drinks, and print a line saying which drink was free.

In `main`, build one order with at least one of each item type (with a pizza, so the promotion triggers) and print the bill. Then build a second order **without** a pizza and show that no drink is free.

> **বাংলায়:** একটা ফুড ডেলিভারি অ্যাপের অর্ডার সিস্টেম বানাও, যেখানে **দুই ধরনের polymorphism**-ই থাকবে। মেনু আইটেমগুলো একটা hierarchy: `MenuItem` parent, আর `Pizza`, `Burger`, `Drink` নিজেদের নিয়মে `getPrice()` আর `getDescription()` override করে (ওপরের টেবিল দেখো)। `FoodOrder` ক্লাস দুটো অ্যারেতে সর্বোচ্চ ২০টি লাইন রাখে, আর এতে দুটো **overloaded** `add()` method থাকে; ছোটটা শুধু `add(item, 1)` ডাকে। `printBill()` প্রতিটি আইটেমের লাইন আর মোট দাম প্রিন্ট করে। **অফার:** অর্ডারে অন্তত একটা `Pizza` থাকলে প্রথম `Drink`-এর একটা ইউনিট ফ্রি; `instanceof` দিয়ে পিৎজা আর ড্রিংক খুঁজে বের করো, আর কোন ড্রিংক ফ্রি হলো তা প্রিন্ট করো। `main`-এ পিৎজাসহ একটা অর্ডার আর পিৎজা ছাড়া আরেকটা অর্ডার বানিয়ে দুটোর বিল প্রিন্ট করো।
