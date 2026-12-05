# 01 · Encapsulation: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). Names already taken here: `Main`, `Practice`, `BankAccount`, `Student`, `Product`, `UserAccount`, `Course`, `AccessDemo`. The easiest way: write the extra class **without** `public` below your `Exercise` class in the same file, e.g. `class Book { … }`.
- **Every field must be `private`** in all five exercises.
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Encapsulation exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও যা এই ফোল্ডারের কোনো ফাইলে আগে থেকে ব্যবহার হয়নি (ওপরের তালিকা দেখো), অথবা ক্লাসটা আলাদা ফাইলে রাখো। সবচেয়ে সহজ উপায়: একই ফাইলে `Exercise` ক্লাসের নিচে `public` ছাড়া ক্লাসটা লেখো, যেমন `class Book { … }`। পাঁচটি অনুশীলনীতেই **সব field `private`** রাখতে হবে। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Online Bookshop ⭐ (Easy)

Create a class `Book` for an online bookshop with:

- private fields `title`, `author` and `price` (a decimal number)
- a constructor that takes all three
- a getter for each field
- a setter `setPrice(double price)` that **rejects** a price of 0 or less with a message, and keeps the old price
- a method `displayInfo()` that prints the book in one line

In `main`, create two books, print them, then try `setPrice(-100)` on one (rejected) and `setPrice(350)` (accepted), and print it again. Your output should look something like:

```
Title: Himu | Author: Humayun Ahmed | Price: 300.0
Title: Clean Code | Author: Robert C. Martin | Price: 2500.0
Price rejected: price must be more than 0.
Title: Himu | Author: Humayun Ahmed | Price: 350.0
```

> **বাংলায়:** একটি অনলাইন বইয়ের দোকানের জন্য `Book` ক্লাস বানাও: private field `title`, `author` আর `price` (দশমিক সংখ্যা); তিনটিই নেয় এমন একটি constructor; প্রতিটি field-এর getter; আর `setPrice(double price)` setter, যা 0 বা তার কম দাম পেলে মেসেজ দেখিয়ে বাতিল করবে এবং পুরোনো দাম রেখে দেবে। এক লাইনে বইয়ের তথ্য প্রিন্ট করার জন্য `displayInfo()` method লেখো। `main`-এ দুটো বই বানিয়ে প্রিন্ট করো, তারপর একটার ওপর `setPrice(-100)` (বাতিল হবে) আর `setPrice(350)` (গ্রহণ হবে) চেষ্টা করে আবার প্রিন্ট করো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This mobile-wallet program has **6 mistakes**. Four of them stop it from compiling. The other two are **logic bugs**: the program compiles but prints the wrong thing. Copy it into `Exercise2.java`, find and fix every mistake, and next to each fix add a comment saying what was wrong.

```java
public class Exercise2 {
    public static void main(String[] args) {
        Wallet w = new Wallet("01700-000000", 500.0);
        w.balance = 1000.0;
        w.addMoney(300.0);
        w.addMoney(-50.0);
        w.setOwnerName("Karim");
        System.out.println("Owner  : " + w.getOwnerName());
        System.out.println("Balance: " + w.getBalance);
    }
}

private class Wallet {
    private String phoneNumber;
    private String ownerName;
    private double balance;

    public Wallet(String phoneNumber, double balance) {
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    public void getBalance() {
        return balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        ownerName = ownerName;
    }

    public void addMoney(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount: " + amount);
        }
        balance = balance + amount;
    }
}
```

When everything is fixed, the program must print **exactly**:

```
Invalid amount: -50.0
Owner  : Karim
Balance: 800.0
```

**Tip:** fix the compiler errors first. Then run it and compare the output with the one above: the difference leads you to the two logic bugs.

> **বাংলায়:** এই মোবাইল ওয়ালেট প্রোগ্রামে **৬টি ভুল** আছে। চারটির কারণে কোড কম্পাইলই হবে না। বাকি দুটি **logic bug**: কোড কম্পাইল হয়, কিন্তু ভুল আউটপুট দেয়। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। সব ঠিক হলে প্রোগ্রাম হুবহু ওপরের তিন লাইন প্রিন্ট করবে। আগে কম্পাইলারের error-গুলো ঠিক করো, তারপর রান করে আউটপুট মিলিয়ে দেখো; যেখানে মিলবে না, সেখানেই logic bug দুটো লুকিয়ে আছে।

---

## Exercise 3: Student Result Card ⭐⭐ (Medium)

Create a class `StudentResult` for a university result system:

- private fields: `studentId` (read-only: getter, **no** setter), `name`, and marks for three courses: `programmingMarks`, `mathMarks`, `physicsMarks` (whole numbers).
- A setter for each mark that only accepts **0 to 100**. Anything else is rejected with a message, and the old mark stays.
- The constructor takes the ID, the name and the three marks, and must **use the setters** so a new object is validated too.
- A **computed getter** `getAverage()` that returns the average of the three marks as a `double`. (Careful: `(a + b + c) / 3` with three `int`s throws away the decimal part. Divide by `3.0`.)
- A computed getter `getGrade()` that returns a `String` from the average, using this simplified scale: 80+ → `"A+"`, 70–79 → `"A"`, 60–69 → `"B"`, 50–59 → `"C"`, 40–49 → `"D"`, below 40 → `"F"`. There is **no** `grade` field.
- A method `printResultCard()`.

In `main`, create two students (one of them with an invalid mark like `105` in the constructor), change a mark with a setter, and print both result cards.

> **বাংলায়:** একটি ইউনিভার্সিটির রেজাল্ট সিস্টেমের জন্য `StudentResult` ক্লাস বানাও। private field: `studentId` (read-only, অর্থাৎ getter আছে কিন্তু setter নেই), `name`, আর তিনটি কোর্সের নম্বর (`programmingMarks`, `mathMarks`, `physicsMarks`)। প্রতিটি নম্বরের setter শুধু 0 থেকে 100 গ্রহণ করবে, বাকি সব বাতিল। constructor-এর ভেতরেও setter ব্যবহার করতে হবে, যাতে নতুন অবজেক্টও যাচাই হয়। `getAverage()` গড় হিসাব করে `double` দেবে (তিনটি `int`-কে `3` দিয়ে ভাগ করলে দশমিক অংশ হারিয়ে যায়, তাই `3.0` দিয়ে ভাগ করো)। `getGrade()` গড় থেকে গ্রেড বের করবে; `grade` নামে কোনো field থাকবে **না**, এটা computed getter। `main`-এ দুইজন স্টুডেন্ট বানাও (একজনের constructor-এ `105`-এর মতো ভুল নম্বর দাও), setter দিয়ে একটা নম্বর বদলাও, তারপর দুজনের রেজাল্ট কার্ড প্রিন্ট করো।

---

## Exercise 4: Shopping Cart ⭐⭐ (Medium)

Build the cart of an e-commerce site. Create a class `ShoppingCart` with these **private** fields and **no setters at all**:

- `itemCount` (total number of items), `total` (total price), `couponApplied` (`boolean`)

Methods:

- `addItem(String productName, double price, int quantity)`: reject the item if `price <= 0` or if `quantity` is not between 1 and 10. Otherwise add to `itemCount` and `total` and print what was added.
- `applyCoupon(String code)`: the only valid code is `"SAVE10"`, which takes **10% off** the current total. A coupon can be used **only once** per cart. Print a clear message for: wrong code, already used, success.
- Read-only getters: `getItemCount()`, `getTotal()`, `isCouponApplied()`.
- `printSummary()`.

In `main`, test **every** rule: a valid item, a negative price, a quantity of 0, a quantity of 11, a wrong coupon, the right coupon, and the right coupon a second time. Finish with the summary.

> **বাংলায়:** একটি ই-কমার্স সাইটের কার্ট বানাও। `ShoppingCart` ক্লাসে তিনটি private field থাকবে (`itemCount`, `total`, `couponApplied`) এবং **কোনো setter থাকবে না**। `addItem()` দাম 0 বা কম হলে, অথবা পরিমাণ 1 থেকে 10-এর বাইরে হলে আইটেম বাতিল করবে। `applyCoupon()`-এ একমাত্র সঠিক কোড `"SAVE10"`, যা বর্তমান মোট দামের ওপর ১০% ছাড় দেয়, এবং একটি কার্টে কুপন **মাত্র একবার** ব্যবহার করা যাবে। ভুল কোড, আগেই ব্যবহৃত, আর সফল, তিন ক্ষেত্রেই পরিষ্কার মেসেজ দেখাও। `main`-এ **প্রতিটি** নিয়ম পরীক্ষা করো, শেষে summary প্রিন্ট করো।

---

## Exercise 5: Secure ATM Account ⭐⭐⭐ (Challenging)

Create a class `SecureAccount` that behaves like a real ATM account. All fields private:

| Field | Access from outside |
|---|---|
| `accountNumber` | read-only |
| `balance` | read-only (changes only through `deposit()`/`withdraw()`) |
| `pin` | write-only |
| `failedAttempts`, `withdrawnToday` | no access at all |
| `locked` | read-only, through `isLocked()` |

Rules:

1. `deposit(double amount)`: the amount must be more than 0 and at most 50,000 per deposit.
2. `withdraw(double amount, String enteredPin)`:
   - If the account is locked, reject it immediately.
   - A wrong PIN increases `failedAttempts` and prints `Wrong PIN (attempt X of 3)`. On the **3rd** wrong PIN in a row, the account becomes **locked**.
   - A correct PIN resets `failedAttempts` to 0.
   - Then the amount must be positive, not more than the balance, and the total withdrawn **today** must not go over **20,000**.
3. `changePin(String oldPin, String newPin)`: the new PIN must be exactly 4 characters long. (Changing the PIN is not allowed while the account is locked.)
4. `unlock(String adminCode)`: only the code `"BANK-ADMIN"` unlocks the account and resets `failedAttempts`.
5. `startNewDay()`: resets `withdrawnToday` to 0.

In `main`, write a test script that proves **every** rule works: deposit too much, withdraw over the daily limit, three wrong PINs, a withdrawal while locked, a wrong admin code, unlock, and finally a successful withdrawal on a new day. Print the balance and the locked status at the end.

> **বাংলায়:** বাস্তব ATM অ্যাকাউন্টের মতো আচরণ করে এমন একটি `SecureAccount` ক্লাস বানাও; সব field private, আর ওপরের টেবিল অনুযায়ী বাইরে থেকে access দাও। নিয়মগুলো: একবারে জমা 0-এর বেশি এবং সর্বোচ্চ ৫০,০০০ টাকা। টাকা তোলার সময় অ্যাকাউন্ট lock থাকলে সাথে সাথে বাতিল; ভুল PIN দিলে `failedAttempts` বাড়বে, আর পরপর **তৃতীয়** ভুলে অ্যাকাউন্ট **lock** হয়ে যাবে; সঠিক PIN দিলে `failedAttempts` আবার 0 হবে। এরপর পরিমাণ positive হতে হবে, ব্যালেন্সের বেশি হতে পারবে না, আর **আজকের** মোট উত্তোলন ২০,০০০ টাকা ছাড়াতে পারবে না। নতুন PIN ঠিক ৪ অক্ষরের হতে হবে (lock অবস্থায় PIN বদলানো যাবে না)। শুধু `"BANK-ADMIN"` কোড দিয়ে `unlock()` করা যাবে। `startNewDay()` আজকের উত্তোলনের হিসাব 0 করে দেবে। `main`-এ এমন একটি পরীক্ষার স্ক্রিপ্ট লেখো যা প্রমাণ করে **প্রতিটি** নিয়ম কাজ করছে, শেষে ব্যালেন্স আর lock অবস্থা প্রিন্ট করো।
