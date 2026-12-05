# 03 · Strategy: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). For example, `DiscountStrategy` and `ShoppingCart` are taken, but `TransferFeeStrategy` and `MoneyTransfer` are free. You can write them (without `public`) below your `ExerciseN` class in the same file.
- Exercises 2 and 5 **reuse** classes from this folder (`ShoppingCart`, `DiscountStrategy`, `PercentageDiscount`, …). Don't copy them; just use them. `java Exercise2.java` finds them automatically.
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Strategy exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও যা এই ফোল্ডারের কোনো ফাইলে আগে থেকে ব্যবহার হয়নি (অথবা ক্লাসটা আলাদা ফাইলে রাখো)। যেমন `DiscountStrategy` বা `ShoppingCart` নাম আগেই নেওয়া, কিন্তু `TransferFeeStrategy` বা `MoneyTransfer` খালি। Exercise 2 আর 5-এ এই ফোল্ডারের ক্লাসগুলো (`ShoppingCart`, `DiscountStrategy`, `PercentageDiscount` …) **সরাসরি ব্যবহার** করবে, কপি করবে না; `java Exercise2.java` নিজেই সেগুলো খুঁজে নেবে। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Bank Transfer Fees ⭐ (Easy)

A banking app charges different fees depending on where you send money (the fees here are made up):

| Strategy class | `name()` | Fee |
|---|---|---|
| `FreeTransfer` | `Same bank` | 0 |
| `FixedFee` | `Other bank` | a fixed amount given in the constructor (use 25) |
| `PercentFee` | `Mobile wallet` | a percentage given in the constructor (use 0.5%) |

1. Write an interface `TransferFeeStrategy` with `String name()` and `double fee(double amount)`.
2. Write the three strategy classes.
3. Write the context `MoneyTransfer` with a `setFeeStrategy(...)` method (default: `FreeTransfer`) and `send(String to, double amount)`, which prints the amount, the fee and the total.
4. In `main`, send 20000 Tk to Karim three times, switching the strategy before each send.

Expected output:

```
[Same bank] 20000.00 Tk to Karim | fee 0.00 | total 20000.00
[Other bank] 20000.00 Tk to Karim | fee 25.00 | total 20025.00
[Mobile wallet] 20000.00 Tk to Karim | fee 100.00 | total 20100.00
```

> **বাংলায়:** একটা ব্যাংকিং অ্যাপ টাকা কোথায় পাঠানো হচ্ছে তার ওপর ভিত্তি করে আলাদা ফি নেয় (ফিগুলো বানানো)। `name()` আর `fee(amount)` মেথডসহ `TransferFeeStrategy` interface লেখো, তিনটি strategy ক্লাস লেখো, তারপর context `MoneyTransfer` লেখো যেখানে `setFeeStrategy(...)` (default `FreeTransfer`) আর `send(to, amount)` থাকবে। `main`-এ করিমকে তিনবার ২০০০০ টাকা পাঠাও, প্রতিবার পাঠানোর আগে strategy বদলে। আউটপুট ওপরেরটার সাথে মিলিয়ে নাও।

---

## Exercise 2: Discounts as Lambdas ⭐ (Easy)

Use the `ShoppingCart` and `DiscountStrategy` that are **already in this folder**. Don't write any new class: write each discount rule as a **lambda**.

1. Create a cart and add: `Laptop bag` 2200, `Mouse` 850, `Keyboard` 2450.
2. Write three strategies as lambdas, each stored in a `DiscountStrategy` variable:
   - `blackFriday`: 30% off.
   - `spendAndSave`: 500 Tk off if the subtotal is at least 5000, otherwise nothing. (Hint: the `? :` operator.)
   - `walletCashback`: 10% off, but at most 150 Tk. (Hint: `Math.min`.)
3. Apply each one with `setDiscountStrategy` and print a receipt with `printReceipt(label)`.
4. Make a second cart with just `Headphones` 3000 and apply `spendAndSave` to it.
5. In a comment, answer: *when would you write a class instead of a lambda?* Give at least two reasons.

Expected output:

```
Added Laptop bag (2200.00 Tk)
Added Mouse (850.00 Tk)
Added Keyboard (2450.00 Tk)
Black Friday 30%          | subtotal 5500.00 | discount 1650.00 | total 3850.00
Spend 5000, save 500      | subtotal 5500.00 | discount  500.00 | total 5000.00
Wallet cashback (max 150) | subtotal 5500.00 | discount  150.00 | total 5350.00
Added Headphones (3000.00 Tk)
Spend 5000, save 500      | subtotal 3000.00 | discount    0.00 | total 3000.00
```

> **বাংলায়:** এই ফোল্ডারে **আগে থেকেই থাকা** `ShoppingCart` আর `DiscountStrategy` ব্যবহার করো। নতুন কোনো ক্লাস লিখবে না; প্রতিটি ডিসকাউন্ট নিয়ম লিখবে **lambda** দিয়ে। একটা কার্টে তিনটি জিনিস যোগ করো, তারপর তিনটি lambda strategy বানাও: ৩০% ছাড়; ৫০০০ বা তার বেশি হলে ৫০০ টাকা ছাড় (ইঙ্গিত: `? :`); আর ১০% ক্যাশব্যাক তবে সর্বোচ্চ ১৫০ টাকা (ইঙ্গিত: `Math.min`)। প্রতিটি লাগিয়ে রসিদ প্রিন্ট করো। তারপর শুধু একটা হেডফোন (৩০০০) দিয়ে দ্বিতীয় কার্ট বানিয়ে `spendAndSave` লাগাও। শেষে কমেন্টে লেখো: lambda-র বদলে কখন ক্লাস লিখবে? অন্তত দুটি কারণ দাও।

---

## Exercise 3: Refactor the Delivery Fee Calculator ⭐⭐ (Medium)

A food delivery app calculates its delivery fee like this:

```java
public class Exercise3 {
    public static void main(String[] args) {
        double orderAmount = 650.0;
        double distanceKm = 4.0;
        String[] situations = {"REGULAR", "RAINY_DAY", "LATE_NIGHT", "PRO_MEMBER", "RAINYDAY"};

        for (String situation : situations) {
            double fee = calculateFee(situation, orderAmount, distanceKm);
            System.out.println(situation + " -> delivery fee " + fee + " Tk");
        }
    }

    static double calculateFee(String situation, double orderAmount, double distanceKm) {
        if (situation.equals("REGULAR")) {
            return 30 + distanceKm * 5;
        } else if (situation.equals("RAINY_DAY")) {
            return (30 + distanceKm * 5) * 1.5;
        } else if (situation.equals("LATE_NIGHT")) {
            return 30 + distanceKm * 5 + 20;
        } else if (situation.equals("PRO_MEMBER")) {
            if (orderAmount >= 500) {
                return 0;
            }
            return 15;
        } else {
            return 0;
        }
    }
}
```

1. Run it first. Look at the last line of output (`"RAINYDAY"` is a typo). In a comment, explain the hidden bug.
2. Create an interface `DeliveryFeeStrategy` with `double fee(double orderAmount, double distanceKm)`.
3. Move each rule into its own class: `RegularFee`, `RainyDayFee`, `LateNightFee`, `ProMemberFee`. (Hint: `RainyDayFee` and `LateNightFee` can **reuse** a `RegularFee` object instead of repeating `30 + distanceKm * 5`.)
4. Create the context `FoodOrder(orderAmount, distanceKm)` with `setFeeStrategy(...)` and `getDeliveryFee()`.
5. In `main`, put the strategies in a `LinkedHashMap<String, DeliveryFeeStrategy>` and loop over it. Add a new rule `EID_FREE` (always 0) as a **lambda**.
6. Choosing an unknown situation (the typo `"RAINYDAY"`) must now throw an `IllegalArgumentException("Unknown situation: RAINYDAY")`, which `main` catches.

Expected output after the refactor:

```
REGULAR -> delivery fee 50.0 Tk
RAINY_DAY -> delivery fee 75.0 Tk
LATE_NIGHT -> delivery fee 70.0 Tk
PRO_MEMBER -> delivery fee 0.0 Tk
EID_FREE -> delivery fee 0.0 Tk
Error: Unknown situation: RAINYDAY
```

> **বাংলায়:** একটা ফুড ডেলিভারি অ্যাপ লম্বা `if/else` দিয়ে ডেলিভারি ফি হিসাব করে। আগে কোডটা রান করো আর শেষ লাইনটা দেখো (`"RAINYDAY"` একটা বানান ভুল); কমেন্টে লুকানো বাগটা ব্যাখ্যা করো। তারপর `DeliveryFeeStrategy` interface বানাও, প্রতিটি নিয়ম আলাদা ক্লাসে সরাও (ইঙ্গিত: `RainyDayFee` আর `LateNightFee` একটা `RegularFee` object **পুনর্ব্যবহার** করতে পারে), context `FoodOrder` বানাও, আর `main`-এ strategy-গুলো একটা `LinkedHashMap`-এ রেখে loop চালাও। নতুন নিয়ম `EID_FREE` (সবসময় ০) **lambda** দিয়ে যোগ করো। এখন অচেনা situation বাছলে `IllegalArgumentException` ছুড়তে হবে, আর `main` সেটা ধরবে।

---

## Exercise 4: Password Policies ⭐⭐ (Medium)

A banking app's signup form checks passwords. Different apps (or different account types) need different rules:

| Policy class | Rule |
|---|---|
| `BasicPolicy` | at least 6 characters |
| `StrongPolicy` | at least 8 characters, at least one digit, at least one uppercase letter |
| `BankGradePolicy` | at least 12 characters, a digit, an uppercase letter, a lowercase letter, and one of `!@#$%^&*` |

1. Write an interface `PasswordPolicy` with `String description()` and `boolean isValid(String password)`.
2. Write the three policies. (Hint: `password.chars().anyMatch(Character::isDigit)` is `true` if any character is a digit. For the special characters, `SPECIALS.indexOf(c) >= 0` checks whether `c` is in the text `SPECIALS`.)
3. Write the context `SignupForm` with `setPolicy(...)` and `checkAll(String[] passwords)`, which prints the policy's description and then `OK` or `REJECTED` for each password.
4. In `main`, check `{"dhaka1", "Dhaka2026", "Dhaka@2026Bank"}` against all three policies (loop over an array of policies).

Expected output:

```
--- Basic: at least 6 characters ---
dhaka1         -> OK
Dhaka2026      -> OK
Dhaka@2026Bank -> OK
--- Strong: 8+ characters, a digit and an uppercase letter ---
dhaka1         -> REJECTED
Dhaka2026      -> OK
Dhaka@2026Bank -> OK
--- Bank grade: 12+ characters, digit, upper, lower and one of !@#$%^&* ---
dhaka1         -> REJECTED
Dhaka2026      -> REJECTED
Dhaka@2026Bank -> OK
```

(Hint: `String.format("%-15s-> %s", password, result)` lines up the arrows.)

> **বাংলায়:** একটা ব্যাংকিং অ্যাপের সাইনআপ ফর্ম পাসওয়ার্ড যাচাই করে; আলাদা অ্যাপ বা অ্যাকাউন্টের জন্য আলাদা নিয়ম লাগে (ওপরের টেবিল দেখো)। `description()` আর `isValid(password)` মেথডসহ `PasswordPolicy` interface আর তিনটি policy ক্লাস লেখো (ইঙ্গিত: `password.chars().anyMatch(Character::isDigit)` কোনো অক্ষর সংখ্যা হলে `true` দেয়)। তারপর context `SignupForm` লেখো, যেটা policy-র বর্ণনা আর প্রতিটি পাসওয়ার্ডের জন্য `OK` বা `REJECTED` প্রিন্ট করবে। `main`-এ তিনটি পাসওয়ার্ড তিনটি policy দিয়েই যাচাই করো।

---

## Exercise 5: Stacked Discounts and the Best Deal ⭐⭐⭐ (Challenging)

The shop runs several offers at once, and the checkout should automatically pick the **best one for the customer**. Use the classes **already in this folder**: `ShoppingCart`, `DiscountStrategy`, `PercentageDiscount`, `FlatDiscount`, `EidSaleDiscount`.

1. Write `StackedDiscount implements DiscountStrategy`. Its constructor takes **two** strategies. It applies the first one to the subtotal, then the second one to **what's left**, and returns the sum of both discounts. (So "10% then 300 Tk" on 1800 Tk = 180 + 300 = 480.)
2. Write `BestDealFinder` with `public static String findBest(double subtotal, Map<String, DiscountStrategy> offers)`. It prints the subtotal and every offer's discount, and returns the **name** of the offer with the biggest discount.
3. In `main`, build a `LinkedHashMap` of today's offers:
   - `"10% off"`: `new PercentageDiscount(10)`
   - `"300 Tk off"`: `new FlatDiscount(300)`
   - `"Eid sale"`: `new EidSaleDiscount()`
   - `"10% then 300 Tk"`: a `StackedDiscount` of the first two
   - `"Weekend 15% (3000+)"`: a **lambda**: 15% off, but only if the subtotal is at least 3000
4. Write a helper `applyBestOffer(ShoppingCart cart, Map<String, DiscountStrategy> offers)` that finds the best offer, sets it on the cart, and prints the receipt with the label `"Best: " + name`.
5. Run it for two carts: (`Panjabi` 2500, `Attar` 800, `Sandals` 1200) and (`Notebook set` 600, `Pen pack` 300, `Backpack` 900). Notice that the winner is different.

Expected output:

```
Added Panjabi (2500.00 Tk)
Added Attar (800.00 Tk)
Added Sandals (1200.00 Tk)
Cart subtotal: 4500.00 Tk
  10% off             :  450.00 Tk off
  300 Tk off          :  300.00 Tk off
  Eid sale            : 1000.00 Tk off
  10% then 300 Tk     :  750.00 Tk off
  Weekend 15% (3000+) :  675.00 Tk off
Best: Eid sale            | subtotal 4500.00 | discount 1000.00 | total 3500.00

Added Notebook set (600.00 Tk)
Added Pen pack (300.00 Tk)
Added Backpack (900.00 Tk)
Cart subtotal: 1800.00 Tk
  10% off             :  180.00 Tk off
  300 Tk off          :  300.00 Tk off
  Eid sale            :  450.00 Tk off
  10% then 300 Tk     :  480.00 Tk off
  Weekend 15% (3000+) :    0.00 Tk off
Best: 10% then 300 Tk     | subtotal 1800.00 | discount  480.00 | total 1320.00
```

(Hint: the offer lines use `String.format("  %-20s: %7.2f Tk off", name, discount)`.)

> **বাংলায়:** শপে একসাথে অনেকগুলো অফার চলছে, আর চেকআউট নিজে থেকেই কাস্টমারের জন্য **সবচেয়ে ভালো অফার** বেছে নেবে। এই ফোল্ডারের ক্লাসগুলো ব্যবহার করো। (১) `StackedDiscount` লেখো, যেটা দুটো strategy নেয়: প্রথমটা subtotal-এ লাগায়, দ্বিতীয়টা **বাকি অংশে** লাগায়, আর দুটো ছাড়ের যোগফল ফেরত দেয়। (২) `BestDealFinder.findBest(...)` লেখো, যেটা প্রতিটি অফারের ছাড় প্রিন্ট করে আর সবচেয়ে বড় ছাড়ের অফারের **নাম** ফেরত দেয়। (৩) `main`-এ আজকের অফারগুলো দিয়ে একটা `LinkedHashMap` বানাও (শেষেরটা একটা lambda)। (৪) `applyBestOffer(...)` helper লেখো, যেটা সেরা অফার খুঁজে কার্টে লাগায় আর রসিদ প্রিন্ট করে। (৫) দুটো কার্টের জন্য চালাও আর খেয়াল করো, দুই ক্ষেত্রে বিজয়ী অফার আলাদা।
