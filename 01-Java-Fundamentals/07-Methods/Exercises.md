# 07 · Methods: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Methods exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও, যা এই ফোল্ডারের অন্য কোনো ফাইলে আগে থেকে ব্যবহার হয়নি। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Your First Toolbox ⭐ (Easy)

Write these five `static` methods in `Exercise1`, below `main`:

| Method | Returns | What it does |
|---|---|---|
| `printLine()` | nothing (`void`) | Prints a line of dashes |
| `square(int n)` | `int` | `n * n` |
| `isEven(int n)` | `boolean` | `true` if `n` is even |
| `maxOfTwo(int a, int b)` | `int` | The bigger of the two |
| `maxOfThree(int a, int b, int c)` | `int` | The biggest of the three. **It must call `maxOfTwo`**: don't repeat the comparison logic |

Then call them from `main` to print:

```
-------------------------------
square(7)             = 49
isEven(10)            = true
isEven(7)             = false
maxOfTwo(12, 30)      = 30
maxOfThree(8, 21, 15) = 21
-------------------------------
```

> **বাংলায়:** `Exercise1` ক্লাসে `main`-এর নিচে ওপরের টেবিলের পাঁচটি `static` মেথড লেখো: ড্যাশের লাইন প্রিন্ট করা (`void`), বর্গ বের করা, জোড় কি না যাচাই করা (`boolean`), দুটির মধ্যে বড়টি, আর তিনটির মধ্যে সবচেয়ে বড়টি। শেষ মেথডটিকে অবশ্যই `maxOfTwo` কল করতে হবে; তুলনার লজিক আবার লিখবে না। তারপর `main` থেকে কল করে ওপরের আউটপুট প্রিন্ট করো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program has **5 bugs** and will not compile. Copy it into `Exercise2.java`, find and fix every bug, and add a comment next to each fix saying what was wrong. (One bug needs a change in **two** places.)

```java
public class Exercise2 {

    public static void main(String[] args) {
        int total = calculateTotal(450, 3);
        System.out.println("Total: " + total);
        printGreeting("Nusrat");
        System.out.println("Grade: " + gradeFromMarks(85));
        System.out.println("Grade: " + gradeFromMarks(55));
    }

    public static calculateTotal(int price, int quantity) {
        int result = price * quantity;
    }

    public static void printGreeting(String name) {
        return "Hello, " + name + "! Your total is " + total;
    }

    // Grade scale: 80+ -> "A+", 60 to 79 -> "A", below 60 -> "B"
    public static String gradeFromMarks(int marks) {
        if (marks >= 80) {
            return "A+";
        } else if (marks >= 60) {
            return "A";
        }
    }
}
```

When it's fixed, the output should be:

```
Total: 1350
Hello, Nusrat! Your total is 1350
Grade: A+
Grade: B
```

**Tip:** the compiler won't show all the errors at once. Fix what it reports, compile again, and repeat.

> **বাংলায়:** এই প্রোগ্রামে **৫টি বাগ** আছে, তাই এটা কম্পাইল হবে না। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি বাগ খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। (একটি বাগ ঠিক করতে **দুই** জায়গায় বদলাতে হবে।) ঠিক হয়ে গেলে আউটপুট ওপরের মতো হওয়া উচিত। কম্পাইলার সব error একবারে দেখাবে না; ঠিক করো, আবার কম্পাইল করো।

---

## Exercise 3: Online Shop Invoice ⭐⭐ (Medium)

Build the invoice part of an online shop using small methods:

1. `calculateSubtotal(double price, int quantity)` returns price × quantity.
2. `calculateDiscount(double subtotal)` returns 10% of the subtotal if it's **5000 or more**, otherwise `0.0`.
3. `calculateDelivery(boolean insideDhaka)` returns `60.0` inside Dhaka, `120.0` outside.
4. `printInvoice(String product, double price, int quantity, boolean insideDhaka)` calls the three methods above and prints the invoice. Total = subtotal − discount + delivery.
5. **Overload** `printInvoice` with a short version, `printInvoice(String product, double price)`, for **one item delivered inside Dhaka**. It must **call the full version**, not repeat its code.

In `main`, print these three invoices:

```java
printInvoice("Wireless Mouse", 450.0, 3, true);
printInvoice("Smart Watch", 2800.0, 2, false);
printInvoice("Power Bank", 1650.0);
```

Expected output for the second one:

```
===== Invoice =====
Product  : Smart Watch x 2
Subtotal : 5600.0
Discount : 560.0
Delivery : 120.0
Total    : 5160.0
```

> **বাংলায়:** ছোট ছোট মেথড দিয়ে একটি অনলাইন শপের ইনভয়েস অংশ বানাও। subtotal, ছাড় (৫০০০ বা তার বেশি হলে ১০%) আর ডেলিভারি চার্জ (ঢাকার ভেতরে ৬০, বাইরে ১২০) হিসাবের জন্য আলাদা আলাদা মেথড লেখো। `printInvoice` মেথডটি এই তিনটিকে কল করে ইনভয়েস প্রিন্ট করবে (মোট = subtotal − ছাড় + ডেলিভারি)। তারপর `printInvoice`-কে **overload** করো: একটি ছোট সংস্করণ, যেটা ঢাকার ভেতরে একটি পণ্যের জন্য; এটা কোড আবার না লিখে **পূর্ণ সংস্করণটিকে কল করবে**। `main`-এ ওপরের তিনটি ইনভয়েস প্রিন্ট করো।

---

## Exercise 4: Predict the Output ⭐⭐ (Medium)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
public class Exercise4 {

    public static void main(String[] args) {
        int balance = 100;
        doubleIt(balance);
        System.out.println("A: " + balance);

        doubleAndReturn(balance);
        System.out.println("B: " + balance);

        balance = doubleAndReturn(balance);
        System.out.println("C: " + balance);

        show(7);
        show(7.0);
        show("7");
        show(10 / 4);
        show(10 / 4.0);

        int x = 5;
        change(x);
        System.out.println("D: " + x);
        System.out.println("E: " + square(square(2)));
        System.out.println("F: " + mystery(4));
    }

    public static void doubleIt(int amount) {
        amount = amount * 2;
        System.out.println("Inside doubleIt: " + amount);
    }

    public static int doubleAndReturn(int amount) {
        amount = amount * 2;
        return amount;
    }

    public static void show(int value) {
        System.out.println("int: " + value);
    }

    public static void show(double value) {
        System.out.println("double: " + value);
    }

    public static void show(String value) {
        System.out.println("String: " + value);
    }

    public static void change(int x) {
        x = 99;
    }

    public static int square(int n) {
        return n * n;
    }

    public static int mystery(int n) {
        if (n == 0) {
            return 0;
        }
        return n + mystery(n - 1);
    }
}
```

1. Put your prediction as a comment at the top of `Exercise4.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Hint: think about pass-by-value, which overload Java picks, and what `mystery` really calculates. 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise4.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। ইঙ্গিত: pass-by-value, জাভা কোন overload বেছে নেয়, আর `mystery` আসলে কী হিসাব করে, এগুলো ভাবো।

---

## Exercise 5: Mini Bank with Methods ⭐⭐⭐ (Challenging)

Build a small menu-driven bank program. The balance starts at `1000.0` and lives in `main`.

1. Show a menu again and again (use a `do-while` loop) until the user chooses `0`:
   ```
   1. Deposit
   2. Withdraw
   3. Check balance
   0. Exit
   ```
2. Write these methods and use them:
   - `showMenu()`: prints the menu.
   - `isValidAmount(double amount)`: `true` if the amount is positive.
   - `deposit(double balance, double amount)`: returns the **new** balance. If the amount isn't valid, print an error and return the **same** balance.
   - `withdraw(double balance, double amount)`: returns the new balance. Refuse invalid amounts **and** amounts larger than the balance (print why).
   - `printBalance(double balance)`: prints the current balance.
3. An invalid menu choice (like `7`) prints `Invalid choice. Try again.`
4. When the user exits, print how many deposits and withdrawals **succeeded**, and the final balance.

**Think about it:** why can't `deposit` simply change `balance` inside the method? (Remember pass-by-value.)

Sample run (the numbers after the prompts are typed by the user; some menus are left out):

```
=== Mini Bank ===

1. Deposit
2. Withdraw
3. Check balance
0. Exit
Choose: 1
Amount to deposit: 500
Deposited 500.0

...
Choose: 2
Amount to withdraw: 2000
Withdrawal failed: insufficient balance.

...
Choose: 3
Current balance: 1200.0

...
Choose: 0

Successful transactions: 2
Current balance: 1200.0
Goodbye!
```

> **বাংলায়:** মেনু দিয়ে চলে এমন একটি ছোট ব্যাংক প্রোগ্রাম বানাও। ব্যালেন্স শুরু হবে `1000.0` থেকে, আর এটা থাকবে `main`-এ। ইউজার `0` না বাছা পর্যন্ত মেনু বারবার দেখাও (`do-while`)। ওপরের মেথডগুলো লেখো আর ব্যবহার করো: মেনু দেখানো, পরিমাণ সঠিক কি না যাচাই, জমা (নতুন ব্যালেন্স ফেরত দেবে; ভুল পরিমাণ হলে error দেখিয়ে আগের ব্যালেন্সই ফেরত দেবে), তোলা (ভুল পরিমাণ **আর** ব্যালেন্সের চেয়ে বেশি পরিমাণ, দুটোই প্রত্যাখ্যান করবে, কারণসহ), আর ব্যালেন্স দেখানো। ভুল মেনু অপশন দিলে `Invalid choice. Try again.` দেখাও। বের হওয়ার সময় কয়টি জমা/তোলা সফল হয়েছে আর শেষ ব্যালেন্স কত, প্রিন্ট করো। ভেবে দেখো: `deposit` মেথডের ভেতরে সরাসরি `balance` বদলালে কেন কাজ হবে না? (pass-by-value মনে করো।)
