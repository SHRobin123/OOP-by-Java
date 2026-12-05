# 01 · Encapsulation: Solutions

⚠️ **Spoiler warning.** Complete solutions are below. Attempt each exercise **on your own first**, run it, and only then compare. Reading a solution before trying teaches far less than struggling for 20 minutes. Your solution doesn't have to match mine exactly: if it follows the rules and produces the right kind of output, it's correct.

> **বাংলায়:** ⚠️ **সতর্কতা: নিচে পূর্ণ সমাধান আছে।** প্রতিটি অনুশীলনী আগে **নিজে** চেষ্টা করো, রান করো, তারপর মিলিয়ে দেখো। চেষ্টা না করে সমাধান পড়লে শেখা হয় অনেক কম; ২০ মিনিট নিজে চেষ্টা করাটাই আসল শেখা। তোমার সমাধান হুবহু আমার মতো হতে হবে না: নিয়ম মেনে সঠিক ধরনের আউটপুট দিলেই সেটা সঠিক।

Each solution is **one complete file**: save it as `ExerciseN.java` in this folder and run it with `java ExerciseN.java`. The extra class is written without `public` at the bottom of the same file.

> **বাংলায়:** প্রতিটি সমাধান **একটি সম্পূর্ণ ফাইল**: এই ফোল্ডারে `ExerciseN.java` নামে সেভ করে `java ExerciseN.java` দিয়ে রান করো। বাড়তি ক্লাসটা একই ফাইলের নিচে `public` ছাড়া লেখা আছে।

---

## Exercise 1: Online Bookshop ⭐

**`Exercise1.java`**

```java
public class Exercise1 {
    public static void main(String[] args) {
        Book book1 = new Book("Himu", "Humayun Ahmed", 300.0);
        Book book2 = new Book("Clean Code", "Robert C. Martin", 2500.0);

        book1.displayInfo();
        book2.displayInfo();

        book1.setPrice(-100);     // rejected: the old price stays
        book1.setPrice(350);      // accepted
        book1.displayInfo();
    }
}

class Book {
    // All fields private
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    // Setter with validation
    public void setPrice(double price) {
        if (price <= 0) {
            System.out.println("Price rejected: price must be more than 0.");
            return;               // keep the old price
        }
        this.price = price;
    }

    public void displayInfo() {
        System.out.println("Title: " + title + " | Author: " + author + " | Price: " + price);
    }
}
```

**Output**

```
Title: Himu | Author: Humayun Ahmed | Price: 300.0
Title: Clean Code | Author: Robert C. Martin | Price: 2500.0
Price rejected: price must be more than 0.
Title: Himu | Author: Humayun Ahmed | Price: 350.0
```

**Key idea.** The three fields are private, so the only way to change the price is `setPrice()`, and `setPrice()` refuses bad values. `return;` stops the method before `this.price = price;` is reached, so the old price survives.

**Alternative:** you could also call `setPrice(price)` inside the constructor, so `new Book("X", "Y", -50)` is caught too (that's what `Student.java` in this folder does).

> **বাংলায়:** তিনটি field-ই private, তাই দাম বদলানোর একমাত্র পথ `setPrice()`, আর `setPrice()` ভুল মান গ্রহণ করে না। `return;` method-টা `this.price = price;` লাইনে পৌঁছানোর আগেই থামিয়ে দেয়, তাই পুরোনো দামই থেকে যায়। চাইলে constructor-এর ভেতরেও `setPrice(price)` ডাকতে পারো, তাহলে `new Book("X", "Y", -50)`-ও আটকে যাবে (এই ফোল্ডারের `Student.java` ঠিক এটাই করে)।

---

## Exercise 2: Find and Fix the Bugs ⭐

**`Exercise2.java`** (fixed)

```java
public class Exercise2 {
    public static void main(String[] args) {
        Wallet w = new Wallet("01700-000000", 500.0);
        // FIX 2: removed  w.balance = 1000.0;  (balance is private; money must come in through addMoney)
        w.addMoney(300.0);
        w.addMoney(-50.0);
        w.setOwnerName("Karim");
        System.out.println("Owner  : " + w.getOwnerName());
        System.out.println("Balance: " + w.getBalance());   // FIX 3: getBalance is a method, so it needs ()
    }
}

class Wallet {   // FIX 1: a top-level class can't be private (was: private class Wallet)
    private String phoneNumber;
    private String ownerName;
    private double balance;

    public Wallet(String phoneNumber, double balance) {
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    public double getBalance() {   // FIX 4: a getter must return the field's type (was: void)
        return balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;   // FIX 5: without "this", the parameter was assigned to itself
    }

    public void addMoney(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount: " + amount);
            return;                   // FIX 6: stop here, otherwise the bad amount is still added
        }
        balance = balance + amount;
    }
}
```

**Output**

```
Invalid amount: -50.0
Owner  : Karim
Balance: 800.0
```

**The six mistakes**

| # | Mistake | Kind | What the compiler says / what happens |
|---|---|---|---|
| 1 | `private class Wallet` | Compile error | `modifier private not allowed here` |
| 2 | `w.balance = 1000.0;` | Compile error | `balance has private access in Wallet` |
| 3 | `w.getBalance` without `()` | Compile error | `cannot find symbol` … `symbol: variable getBalance` |
| 4 | `public void getBalance()` with `return balance;` | Compile error | `incompatible types: unexpected return value` |
| 5 | `ownerName = ownerName;` | Logic bug | Owner prints as `null` |
| 6 | No `return;` after `"Invalid amount"` | Logic bug | The message prints, but -50 is still added: balance `750.0` instead of `800.0` |

**Key idea.** The compiler catches access problems (1–4), but it **cannot** catch bad setter logic (5–6). Only testing with known inputs and a known expected output reveals those.

> **বাংলায়:** প্রথম চারটি ভুল কম্পাইলার নিজেই ধরে: top-level ক্লাস `private` হতে পারে না, private field বাইরে থেকে ব্যবহার করা যায় না, method ডাকতে `()` লাগে, আর `void` method কিছু return করতে পারে না। কিন্তু শেষ দুটি **logic bug** কম্পাইলার ধরতে পারে না: `this` ছাড়া `ownerName = ownerName;` লিখলে parameter নিজেকেই নিজের মান দেয় (মালিকের নাম `null` থেকে যায়), আর `return;` না থাকলে "Invalid amount" প্রিন্ট হওয়ার পরও -50 যোগ হয়ে যায় (ব্যালেন্স `800.0`-এর বদলে `750.0`)। এগুলো ধরার একমাত্র উপায় জানা ইনপুট দিয়ে পরীক্ষা করে প্রত্যাশিত আউটপুটের সাথে মেলানো।

---

## Exercise 3: Student Result Card ⭐⭐

**`Exercise3.java`**

```java
public class Exercise3 {
    public static void main(String[] args) {
        StudentResult r1 = new StudentResult("261010201", "Farhan", 85, 78, 90);
        StudentResult r2 = new StudentResult("261010202", "Riya", 55, 105, 62);   // 105 is invalid

        r2.setMathMarks(48);     // give Riya a valid math mark
        r2.setPhysicsMarks(-5);  // rejected

        r1.printResultCard();
        System.out.println();
        r2.printResultCard();
    }
}

class StudentResult {
    private String studentId;      // read-only: no setter
    private String name;
    private int programmingMarks;
    private int mathMarks;
    private int physicsMarks;

    public StudentResult(String studentId, String name, int programmingMarks, int mathMarks, int physicsMarks) {
        this.studentId = studentId;
        this.name = name;
        // Use the setters so the constructor is validated too
        setProgrammingMarks(programmingMarks);
        setMathMarks(mathMarks);
        setPhysicsMarks(physicsMarks);
    }

    // ---------- Getters ----------
    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getProgrammingMarks() {
        return programmingMarks;
    }

    public int getMathMarks() {
        return mathMarks;
    }

    public int getPhysicsMarks() {
        return physicsMarks;
    }

    // ---------- Setters (0 to 100 only) ----------
    public void setName(String name) {
        this.name = name;
    }

    public void setProgrammingMarks(int marks) {
        if (isValidMark(marks)) {
            programmingMarks = marks;
        } else {
            System.out.println("Rejected programming mark " + marks + " for " + name + " (must be 0-100).");
        }
    }

    public void setMathMarks(int marks) {
        if (isValidMark(marks)) {
            mathMarks = marks;
        } else {
            System.out.println("Rejected math mark " + marks + " for " + name + " (must be 0-100).");
        }
    }

    public void setPhysicsMarks(int marks) {
        if (isValidMark(marks)) {
            physicsMarks = marks;
        } else {
            System.out.println("Rejected physics mark " + marks + " for " + name + " (must be 0-100).");
        }
    }

    // Private helper: the 0-100 rule lives in ONE place
    private boolean isValidMark(int marks) {
        return marks >= 0 && marks <= 100;
    }

    // ---------- Computed getters (no matching fields) ----------
    public double getAverage() {
        return (programmingMarks + mathMarks + physicsMarks) / 3.0;   // 3.0 keeps the decimals
    }

    public String getGrade() {
        double average = getAverage();
        if (average >= 80) {
            return "A+";
        } else if (average >= 70) {
            return "A";
        } else if (average >= 60) {
            return "B";
        } else if (average >= 50) {
            return "C";
        } else if (average >= 40) {
            return "D";
        } else {
            return "F";
        }
    }

    public void printResultCard() {
        System.out.println("----- Result Card -----");
        System.out.println("ID          : " + studentId);
        System.out.println("Name        : " + name);
        System.out.println("Programming : " + programmingMarks);
        System.out.println("Math        : " + mathMarks);
        System.out.println("Physics     : " + physicsMarks);
        System.out.println("Average     : " + String.format("%.2f", getAverage()));   // 2 decimal places
        System.out.println("Grade       : " + getGrade());
    }
}
```

**Output**

```
Rejected math mark 105 for Riya (must be 0-100).
Rejected physics mark -5 for Riya (must be 0-100).
----- Result Card -----
ID          : 261010201
Name        : Farhan
Programming : 85
Math        : 78
Physics     : 90
Average     : 84.33
Grade       : A+

----- Result Card -----
ID          : 261010202
Name        : Riya
Programming : 55
Math        : 48
Physics     : 62
Average     : 55.00
Grade       : C
```

**Key ideas.**

- **Read-only ID:** `studentId` has a getter but no setter, so after the constructor nobody can change it.
- **One rule, one place:** the private helper `isValidMark()` holds the 0–100 rule. If the rule ever changes, you edit one line.
- **Computed getters:** `getAverage()` and `getGrade()` calculate their answer from the marks every time. There's no `grade` field that could get out of date when a mark changes.
- **`3.0`, not `3`:** `(55 + 48 + 62) / 3` would give `55` (integer division); `/ 3.0` gives `55.0`.
- `String.format("%.2f", x)` turns a number into text with exactly 2 decimal places (`84.33333…` → `84.33`).

**Alternative:** the setters could be named with a parameter `programmingMarks` and use `this.programmingMarks = programmingMarks;`. Using a different parameter name (`marks`) also works, because then there's no name clash and `this` isn't needed.

> **বাংলায়:** `studentId`-এর getter আছে কিন্তু setter নেই, তাই constructor-এর পরে কেউ এটা বদলাতে পারে না। 0–100-এর নিয়মটা এক জায়গায় রাখা হয়েছে, private helper `isValidMark()`-এ; নিয়ম বদলালে শুধু এক লাইন বদলাতে হবে। `getAverage()` আর `getGrade()` হলো computed getter: প্রতিবার নম্বর থেকে উত্তর হিসাব করে, তাই `grade` নামে এমন কোনো field নেই যা নম্বর বদলালে পুরোনো হয়ে যেতে পারে। `3` দিয়ে ভাগ করলে integer division হয়ে দশমিক হারিয়ে যায়, তাই `3.0` দিয়ে ভাগ করা হয়েছে। `String.format("%.2f", x)` সংখ্যাকে ঠিক দুই ঘর দশমিকসহ লেখায় রূপান্তর করে। setter-এর parameter-এর নাম field-এর নামের মতো রাখলে `this` লাগবে; ভিন্ন নাম (`marks`) দিলে `this` ছাড়াই চলে।

---

## Exercise 4: Shopping Cart ⭐⭐

**`Exercise4.java`**

```java
public class Exercise4 {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Notebook", 120.0, 5);      // valid: 600.0
        cart.addItem("Pen", -10.0, 2);           // negative price
        cart.addItem("Bag", 1500.0, 0);          // quantity 0
        cart.addItem("Pencil", 10.0, 11);        // quantity 11
        cart.addItem("Water Bottle", 450.0, 2);  // valid: 900.0

        cart.applyCoupon("FREE50");              // wrong code
        cart.applyCoupon("SAVE10");              // success: 1500.0 -> 1350.0
        cart.applyCoupon("SAVE10");              // already used

        cart.printSummary();
    }
}

class ShoppingCart {
    private int itemCount;
    private double total;
    private boolean couponApplied;

    // No constructor needed: the defaults (0, 0.0, false) are exactly right.
    // No setters: the cart changes only through addItem() and applyCoupon().

    public void addItem(String productName, double price, int quantity) {
        if (price <= 0) {
            System.out.println("Rejected " + productName + ": price must be more than 0.");
            return;
        }
        if (quantity < 1 || quantity > 10) {
            System.out.println("Rejected " + productName + ": quantity must be between 1 and 10.");
            return;
        }
        itemCount = itemCount + quantity;
        total = total + price * quantity;
        System.out.println("Added " + quantity + " x " + productName + " (" + price + " each)");
    }

    public void applyCoupon(String code) {
        if (couponApplied) {
            System.out.println("Coupon rejected: a coupon was already used on this cart.");
            return;
        }
        if (!code.equals("SAVE10")) {
            System.out.println("Coupon rejected: '" + code + "' is not a valid code.");
            return;
        }
        double discount = total * 10 / 100;
        total = total - discount;
        couponApplied = true;
        System.out.println("Coupon SAVE10 applied: you saved " + discount + " Tk.");
    }

    // Read-only getters
    public int getItemCount() {
        return itemCount;
    }

    public double getTotal() {
        return total;
    }

    public boolean isCouponApplied() {
        return couponApplied;
    }

    public void printSummary() {
        System.out.println("----- Cart Summary -----");
        System.out.println("Items          : " + itemCount);
        System.out.println("Coupon applied : " + couponApplied);
        System.out.println("Total to pay   : " + total + " Tk");
    }
}
```

**Output**

```
Added 5 x Notebook (120.0 each)
Rejected Pen: price must be more than 0.
Rejected Bag: quantity must be between 1 and 10.
Rejected Pencil: quantity must be between 1 and 10.
Added 2 x Water Bottle (450.0 each)
Coupon rejected: 'FREE50' is not a valid code.
Coupon SAVE10 applied: you saved 150.0 Tk.
Coupon rejected: a coupon was already used on this cart.
----- Cart Summary -----
Items          : 7
Coupon applied : true
Total to pay   : 1350.0 Tk
```

**Key idea.** The cart has **no setters at all**. `itemCount`, `total` and `couponApplied` can only change through `addItem()` and `applyCoupon()`, and each of those enforces its rules. The `couponApplied` flag is what makes "only once" possible: the class remembers its own history.

`total * 10 / 100` is used instead of `total * 0.1` to keep the numbers clean. Because of how computers store decimals, `0.1` can give untidy results: `33.0 * 0.1` is `3.3000000000000003`, while `33.0 * 10 / 100` is `3.3`.

> **বাংলায়:** এই কার্টে **কোনো setter-ই নেই**। `itemCount`, `total` আর `couponApplied` বদলাতে পারে শুধু `addItem()` আর `applyCoupon()` দিয়ে, আর দুটো method-ই নিজেদের নিয়ম প্রয়োগ করে। `couponApplied` ফ্ল্যাগটার জন্যই "মাত্র একবার" নিয়মটা সম্ভব হয়েছে: ক্লাস নিজের ইতিহাস মনে রাখে। `total * 0.1`-এর বদলে `total * 10 / 100` লেখা হয়েছে, কারণ কম্পিউটার দশমিক সংখ্যা যেভাবে রাখে তাতে `0.1` দিয়ে গুণ করলে অগোছালো ফল আসতে পারে: `33.0 * 0.1` দেয় `3.3000000000000003`, অথচ `33.0 * 10 / 100` দেয় `3.3`।

---

## Exercise 5: Secure ATM Account ⭐⭐⭐

**`Exercise5.java`**

```java
public class Exercise5 {
    public static void main(String[] args) {
        SecureAccount acc = new SecureAccount("AC-7001", "1234");

        System.out.println("--- Deposits ---");
        acc.deposit(60000);          // more than 50,000 at once: rejected
        acc.deposit(30000);          // OK

        System.out.println("--- Daily limit ---");
        acc.withdraw(15000, "1234"); // OK, 15,000 withdrawn today
        acc.withdraw(8000, "1234");  // would make 23,000 today: rejected

        System.out.println("--- Wrong PINs ---");
        acc.withdraw(1000, "0000");  // attempt 1
        acc.withdraw(1000, "1111");  // attempt 2
        acc.withdraw(1000, "2222");  // attempt 3 -> locked
        acc.withdraw(1000, "1234");  // correct PIN, but locked
        acc.changePin("1234", "5678"); // not allowed while locked

        System.out.println("--- Unlock ---");
        acc.unlock("12345");         // wrong admin code
        acc.unlock("BANK-ADMIN");    // unlocked

        System.out.println("--- New day ---");
        acc.startNewDay();
        acc.changePin("1234", "56");   // too short
        acc.changePin("1234", "5678"); // OK
        acc.withdraw(8000, "5678");    // OK on a new day

        System.out.println("--- Final status ---");
        System.out.println("Account : " + acc.getAccountNumber());
        System.out.println("Balance : " + acc.getBalance());
        System.out.println("Locked  : " + acc.isLocked());
    }
}

class SecureAccount {
    private String accountNumber;    // read-only
    private double balance;          // read-only (deposit/withdraw only)
    private String pin;              // write-only
    private int failedAttempts;      // no access from outside
    private double withdrawnToday;   // no access from outside
    private boolean locked;          // read-only through isLocked()

    public SecureAccount(String accountNumber, String pin) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        // balance, failedAttempts, withdrawnToday start at 0, locked starts false
    }

    // ---------- Read-only getters ----------
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isLocked() {
        return locked;
    }

    // ---------- Deposit ----------
    public void deposit(double amount) {
        if (amount <= 0 || amount > 50000) {
            System.out.println("Deposit rejected: amount must be more than 0 and at most 50000.");
            return;
        }
        balance = balance + amount;
        System.out.println("Deposited " + amount + ". Balance: " + balance);
    }

    // ---------- Withdraw ----------
    public void withdraw(double amount, String enteredPin) {
        if (locked) {
            System.out.println("Withdrawal rejected: account is LOCKED.");
            return;
        }
        if (!checkPin(enteredPin)) {
            return;                  // checkPin() already printed the message
        }
        if (amount <= 0) {
            System.out.println("Withdrawal rejected: amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Withdrawal rejected: not enough balance.");
            return;
        }
        if (withdrawnToday + amount > 20000) {
            System.out.println("Withdrawal rejected: daily limit is 20000 (already withdrawn today: " + withdrawnToday + ").");
            return;
        }
        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        System.out.println("Withdrew " + amount + ". Balance: " + balance);
    }

    // ---------- PIN (write-only) ----------
    public void changePin(String oldPin, String newPin) {
        if (locked) {
            System.out.println("PIN change rejected: account is LOCKED.");
            return;
        }
        if (!checkPin(oldPin)) {
            return;
        }
        if (newPin == null || newPin.length() != 4) {
            System.out.println("PIN change rejected: the new PIN must have exactly 4 characters.");
            return;
        }
        pin = newPin;
        System.out.println("PIN changed.");
    }

    // ---------- Admin and daily reset ----------
    public void unlock(String adminCode) {
        if (!adminCode.equals("BANK-ADMIN")) {
            System.out.println("Unlock rejected: wrong admin code.");
            return;
        }
        locked = false;
        failedAttempts = 0;
        System.out.println("Account unlocked by admin.");
    }

    public void startNewDay() {
        withdrawnToday = 0;
        System.out.println("A new day: daily withdrawal limit reset.");
    }

    // ---------- Private helper: counts wrong PINs and locks on the 3rd ----------
    private boolean checkPin(String enteredPin) {
        if (pin.equals(enteredPin)) {
            failedAttempts = 0;      // a correct PIN resets the counter
            return true;
        }
        failedAttempts = failedAttempts + 1;
        System.out.println("Wrong PIN (attempt " + failedAttempts + " of 3)");
        if (failedAttempts >= 3) {
            locked = true;
            System.out.println("Too many wrong PINs: account LOCKED.");
        }
        return false;
    }
}
```

**Output**

```
--- Deposits ---
Deposit rejected: amount must be more than 0 and at most 50000.
Deposited 30000.0. Balance: 30000.0
--- Daily limit ---
Withdrew 15000.0. Balance: 15000.0
Withdrawal rejected: daily limit is 20000 (already withdrawn today: 15000.0).
--- Wrong PINs ---
Wrong PIN (attempt 1 of 3)
Wrong PIN (attempt 2 of 3)
Wrong PIN (attempt 3 of 3)
Too many wrong PINs: account LOCKED.
Withdrawal rejected: account is LOCKED.
PIN change rejected: account is LOCKED.
--- Unlock ---
Unlock rejected: wrong admin code.
Account unlocked by admin.
--- New day ---
A new day: daily withdrawal limit reset.
PIN change rejected: the new PIN must have exactly 4 characters.
PIN changed.
Withdrew 8000.0. Balance: 7000.0
--- Final status ---
Account : AC-7001
Balance : 7000.0
Locked  : false
```

**Key ideas.**

- **Different access for different fields:** `failedAttempts` and `withdrawnToday` have no getters or setters at all. They are the account's **private memory**, used only by its own rules.
- **The private helper `checkPin()`** does three jobs in one place: compares the PIN, counts failures, and locks the account on the 3rd one. Both `withdraw()` and `changePin()` reuse it, so the locking rule can't be skipped by calling a different method.
- **The order of checks matters:** "locked?" comes first, so a locked account rejects even a correct PIN.
- **Write-only PIN:** the test script never prints the PIN. It can only prove the PIN changed by using it.

**Alternative:** `withdraw()` could return a `boolean` (`true` if it succeeded) instead of only printing messages. That makes the class easier to use from other code, e.g. `if (acc.withdraw(500, pin)) { printReceipt(); }`.

> **বাংলায়:** ভিন্ন field-এর জন্য ভিন্ন access: `failedAttempts` আর `withdrawnToday`-এর কোনো getter বা setter-ই নেই; এরা অ্যাকাউন্টের **নিজস্ব গোপন স্মৃতি**, শুধু তার নিজের নিয়মে ব্যবহার হয়। private helper `checkPin()` এক জায়গায় তিনটি কাজ করে: PIN মেলায়, ভুলের সংখ্যা গোনে, আর তৃতীয় ভুলে অ্যাকাউন্ট lock করে। `withdraw()` আর `changePin()` দুটোই এটা ব্যবহার করে, তাই অন্য method ডেকে lock-এর নিয়ম এড়ানো যায় না। যাচাইয়ের ক্রমও গুরুত্বপূর্ণ: "lock আছে কি না" সবার আগে দেখা হয়, তাই lock অবস্থায় সঠিক PIN দিলেও কাজ হয় না। PIN write-only, তাই পরীক্ষার স্ক্রিপ্ট কখনো PIN প্রিন্ট করে না; নতুন PIN দিয়ে টাকা তুলে প্রমাণ করে যে PIN বদলেছে। বিকল্প হিসেবে `withdraw()` শুধু মেসেজ প্রিন্ট না করে `boolean` ফেরত দিতে পারে (সফল হলে `true`), তাহলে অন্য কোড থেকে ব্যবহার করা সহজ হয়।
