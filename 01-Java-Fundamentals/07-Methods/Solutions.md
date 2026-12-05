# 07 · Methods: Solutions

⚠️ **Spoiler warning.** These are complete solutions. Attempt each exercise on your own **first**, even if your code doesn't fully work yet. Struggling with a problem is where most of the learning happens. Then compare: your solution can be different and still be correct.

> **বাংলায়:** ⚠️ **সতর্কতা:** এখানে পূর্ণ সমাধান দেওয়া আছে। প্রতিটি অনুশীলনী **আগে** নিজে চেষ্টা করো, তোমার কোড পুরোপুরি কাজ না করলেও। সমস্যা নিয়ে নিজে লড়াই করার সময়ই সবচেয়ে বেশি শেখা হয়। তারপর মিলিয়ে দেখো: তোমার সমাধান আলাদা হয়েও সঠিক হতে পারে।

---

## Exercise 1: Your First Toolbox

```java
public class Exercise1 {

    public static void main(String[] args) {
        printLine();
        System.out.println("square(7)             = " + square(7));
        System.out.println("isEven(10)            = " + isEven(10));
        System.out.println("isEven(7)             = " + isEven(7));
        System.out.println("maxOfTwo(12, 30)      = " + maxOfTwo(12, 30));
        System.out.println("maxOfThree(8, 21, 15) = " + maxOfThree(8, 21, 15));
        printLine();
    }

    // void: does a job (prints), returns nothing
    public static void printLine() {
        System.out.println("-------------------------------");
    }

    public static int square(int n) {
        return n * n;
    }

    // A boolean method answers a yes/no question
    public static boolean isEven(int n) {
        return n % 2 == 0;        // the comparison itself is already true or false
    }

    public static int maxOfTwo(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    // Reuse: the biggest of three = the bigger of (the bigger of a and b) and c
    public static int maxOfThree(int a, int b, int c) {
        int biggerOfAB = maxOfTwo(a, b);
        return maxOfTwo(biggerOfAB, c);
    }
}
```

**Output:**

```
-------------------------------
square(7)             = 49
isEven(10)            = true
isEven(7)             = false
maxOfTwo(12, 30)      = 30
maxOfThree(8, 21, 15) = 21
-------------------------------
```

**Key idea:** `maxOfThree` doesn't compare anything itself; it **reuses** `maxOfTwo` twice. If you ever improve `maxOfTwo`, `maxOfThree` gets better for free. `isEven` returns the comparison directly, because `n % 2 == 0` is already a `boolean`.

**Another way:** `maxOfThree` fits in one line: `return maxOfTwo(maxOfTwo(a, b), c);`. The inner call runs first and its result becomes an argument of the outer call. (Java also has a ready-made `Math.max(a, b)`.)

> **বাংলায়:** `maxOfThree` নিজে কোনো তুলনা করে না; সে `maxOfTwo`-কে দুবার **পুনরায় ব্যবহার** করে। পরে কখনো `maxOfTwo` উন্নত করলে `maxOfThree`-ও বিনা পরিশ্রমে উন্নত হয়ে যাবে। `isEven` তুলনাটাই সরাসরি ফেরত দেয়, কারণ `n % 2 == 0` নিজেই একটি `boolean`। বিকল্প: `maxOfThree` এক লাইনেও লেখা যায়, `return maxOfTwo(maxOfTwo(a, b), c);`; ভেতরের কল আগে চলে, তার ফলাফল বাইরের কলের argument হয়। (জাভায় তৈরি করা `Math.max(a, b)`-ও আছে।)

---

## Exercise 2: Find and Fix the Bugs

```java
public class Exercise2 {

    public static void main(String[] args) {
        int total = calculateTotal(450, 3);
        System.out.println("Total: " + total);
        printGreeting("Nusrat", total);             // Fix 3b: pass total in as an argument
        System.out.println("Grade: " + gradeFromMarks(85));
        System.out.println("Grade: " + gradeFromMarks(55));
    }

    public static int calculateTotal(int price, int quantity) {   // Fix 1: added the return type int
        int result = price * quantity;
        return result;                              // Fix 4: a non-void method must return a value
    }

    public static void printGreeting(String name, int total) {   // Fix 3a: total is a new parameter
        // Fix 2: a void method can't return a value, so print the message instead
        System.out.println("Hello, " + name + "! Your total is " + total);
    }

    // Grade scale: 80+ -> "A+", 60 to 79 -> "A", below 60 -> "B"
    public static String gradeFromMarks(int marks) {
        if (marks >= 80) {
            return "A+";
        } else if (marks >= 60) {
            return "A";
        } else {
            return "B";                             // Fix 5: every path must return something
        }
    }
}
```

**Output:**

```
Total: 1350
Hello, Nusrat! Your total is 1350
Grade: A+
Grade: B
```

**What the compiler reports along the way** (real messages, one round at a time):

| Round | Compiler says | Bug |
|---|---|---|
| 1 | `Exercise2.java:11: error: invalid method declaration; return type required` | Fix 1 |
| 2 | `Exercise2.java:16: error: incompatible types: unexpected return value` | Fix 2 |
| 2 | `Exercise2.java:16: error: cannot find symbol … symbol: variable total` | Fix 3: `total` belongs to `main` (local scope) |
| 3 | `Exercise2.java:13: error: missing return statement` | Fix 4 |
| 3 | `Exercise2.java:26: error: missing return statement` | Fix 5: a mark below 60 had no `return` |

**Key idea:** each bug breaks one rule from the README. A method needs a return type (1). `void` means "returns nothing" (2). A method can only see its own variables and parameters, so data must be **passed in** (3). A method that promises a value must return one on **every** path (4, 5). The scope fix is the one that needs two changes: a new parameter in the definition **and** a new argument in the call.

> **বাংলায়:** প্রতিটি বাগ README-র একটি করে নিয়ম ভাঙে। মেথডের return type লাগবেই (১)। `void` মানে "কিছু ফেরত দেয় না" (২)। মেথড শুধু নিজের ভেরিয়েবল আর parameter দেখতে পায়, তাই অন্য মেথডের ডেটা লাগলে সেটা **পাঠাতে** হয় (৩)। যে মেথড মান ফেরত দেওয়ার প্রতিশ্রুতি দেয়, তাকে **প্রতিটি** পথে মান ফেরত দিতে হবে (৪, ৫)। Scope-এর বাগটি ঠিক করতে দুই জায়গায় বদলাতে হয়: সংজ্ঞায় নতুন parameter **এবং** কলে নতুন argument।

---

## Exercise 3: Online Shop Invoice

```java
public class Exercise3 {

    public static void main(String[] args) {
        printInvoice("Wireless Mouse", 450.0, 3, true);
        printInvoice("Smart Watch", 2800.0, 2, false);
        printInvoice("Power Bank", 1650.0);          // the short (overloaded) version
    }

    public static double calculateSubtotal(double price, int quantity) {
        return price * quantity;
    }

    // 10% off for orders of 5000 or more
    public static double calculateDiscount(double subtotal) {
        if (subtotal >= 5000) {
            return subtotal * 0.10;
        }
        return 0.0;
    }

    public static double calculateDelivery(boolean insideDhaka) {
        if (insideDhaka) {
            return 60.0;
        } else {
            return 120.0;
        }
    }

    // The full version: calls the three calculation methods
    public static void printInvoice(String product, double price, int quantity, boolean insideDhaka) {
        double subtotal = calculateSubtotal(price, quantity);
        double discount = calculateDiscount(subtotal);
        double delivery = calculateDelivery(insideDhaka);
        double total = subtotal - discount + delivery;

        System.out.println("===== Invoice =====");
        System.out.println("Product  : " + product + " x " + quantity);
        System.out.println("Subtotal : " + subtotal);
        System.out.println("Discount : " + discount);
        System.out.println("Delivery : " + delivery);
        System.out.println("Total    : " + total);
        System.out.println();
    }

    // Overloaded: one item, delivered inside Dhaka. It reuses the full version.
    public static void printInvoice(String product, double price) {
        printInvoice(product, price, 1, true);
    }
}
```

**Output:**

```
===== Invoice =====
Product  : Wireless Mouse x 3
Subtotal : 1350.0
Discount : 0.0
Delivery : 60.0
Total    : 1410.0

===== Invoice =====
Product  : Smart Watch x 2
Subtotal : 5600.0
Discount : 560.0
Delivery : 120.0
Total    : 5160.0

===== Invoice =====
Product  : Power Bank x 1
Subtotal : 1650.0
Discount : 0.0
Delivery : 60.0
Total    : 1710.0

```

**Key idea:** the three calculation methods **return** values and print nothing; only `printInvoice` prints. That separation means you could reuse `calculateDiscount` on a checkout page, in an email, or in a sales report without changing it. The overloaded `printInvoice(product, price)` fills in the "usual" values (1 item, inside Dhaka) and **delegates** to the full version, so the invoice layout exists in only one place.

In `calculateDiscount`, no `else` is needed: if the `if` returns, the method is over; otherwise Java continues to `return 0.0;`.

> **বাংলায়:** হিসাবের তিনটি মেথড শুধু মান **return** করে, কিছু প্রিন্ট করে না; প্রিন্ট করে শুধু `printInvoice`। এই ভাগাভাগির ফলে `calculateDiscount` কোনো পরিবর্তন ছাড়াই চেকআউট পেজে, ইমেইলে বা সেলস রিপোর্টে ব্যবহার করা যাবে। Overload করা `printInvoice(product, price)` "সাধারণ" মানগুলো (১টি পণ্য, ঢাকার ভেতরে) বসিয়ে দিয়ে বাকি কাজটা পূর্ণ সংস্করণের **হাতে তুলে দেয়**, তাই ইনভয়েসের ফরম্যাট লেখা আছে মাত্র এক জায়গায়। `calculateDiscount`-এ `else` লাগেনি: `if`-এর ভেতরে `return` হলে মেথড ওখানেই শেষ, নইলে জাভা পরের লাইন `return 0.0;`-এ চলে যায়।

---

## Exercise 4: Predict the Output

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

**Output:**

```
Inside doubleIt: 200
A: 100
B: 100
C: 200
int: 7
double: 7.0
String: 7
int: 2
double: 2.5
D: 5
E: 16
F: 10
```

**Line by line:**

| Output | Why |
|---|---|
| `Inside doubleIt: 200` | The parameter `amount` is a copy of `100`; the method doubles **its copy** and prints it. |
| `A: 100` | Pass-by-value: `balance` in `main` was never touched. |
| `B: 100` | `doubleAndReturn` returned `200`, but nobody **stored** it. The returned value was thrown away. |
| `C: 200` | This time the result is stored: `balance = doubleAndReturn(balance);` |
| `int: 7` | `7` is an `int`, so Java picks `show(int)`. |
| `double: 7.0` | `7.0` is a `double` → `show(double)`. |
| `String: 7` | `"7"` is a `String` → `show(String)`. |
| `int: 2` | `10 / 4` is **integer division** = `2` (an `int`), worked out **before** the call → `show(int)`. |
| `double: 2.5` | `10 / 4.0` is a `double` division = `2.5` → `show(double)`. |
| `D: 5` | `change` has its **own** `x` (its parameter). Setting it to `99` doesn't affect `main`'s `x`. Same name, different variables. |
| `E: 16` | Inner call first: `square(2)` = `4`. Then `square(4)` = `16`. |
| `F: 10` | `mystery(4)` = `4 + mystery(3)` = `4 + 3 + mystery(2)` = `4 + 3 + 2 + 1 + mystery(0)` = `4 + 3 + 2 + 1 + 0` = `10`. It adds up 1 to n recursively, and `n == 0` is the base case. |

**Key idea:** three rules explain everything here. (1) Methods get **copies**, so a `void` method can't change the caller's variables. (2) A returned value is lost unless you **store or use** it. (3) For overloaded methods, Java looks at the **type of each argument** (after working out expressions like `10 / 4`) and picks the matching version.

> **বাংলায়:** তিনটি নিয়ম দিয়েই সব ব্যাখ্যা করা যায়। (১) মেথড পায় **কপি**, তাই `void` মেথড কলারের ভেরিয়েবল বদলাতে পারে না; এজন্য `A: 100` আর `D: 5` (`change`-এর `x` আর `main`-এর `x` একই নামের দুটি আলাদা ভেরিয়েবল)। (২) ফেরত আসা মান **রাখা বা ব্যবহার করা** না হলে হারিয়ে যায়; তাই `B: 100`, কিন্তু রেখে দেওয়ায় `C: 200`। (৩) Overload করা মেথডে জাভা প্রতিটি argument-এর **টাইপ** দেখে (আগে `10 / 4`-এর মতো এক্সপ্রেশন হিসাব করে নিয়ে) মিলে যাওয়া সংস্করণ বাছে; `10 / 4` পূর্ণসংখ্যার ভাগে `2`, তাই `int: 2`। `square(square(2))`-এ ভেতরের কল আগে চলে: `4`, তারপর `16`। আর `mystery(4)` আসলে recursion দিয়ে ১ থেকে ৪ পর্যন্ত যোগ করে: `10`; `n == 0` হলো base case।

---

## Exercise 5: Mini Bank with Methods

```java
import java.util.Scanner;

public class Exercise5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double balance = 1000.0;        // opening balance: lives in main
        int transactions = 0;           // successful deposits and withdrawals
        int choice;

        System.out.println("=== Mini Bank ===");
        do {
            showMenu();
            System.out.print("Choose: ");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.print("Amount to deposit: ");
                double amount = input.nextDouble();
                double newBalance = deposit(balance, amount);
                if (newBalance != balance) {      // an unchanged balance means it failed
                    transactions++;
                }
                balance = newBalance;             // pass-by-value: WE must store the result
            } else if (choice == 2) {
                System.out.print("Amount to withdraw: ");
                double amount = input.nextDouble();
                double newBalance = withdraw(balance, amount);
                if (newBalance != balance) {
                    transactions++;
                }
                balance = newBalance;
            } else if (choice == 3) {
                printBalance(balance);
            } else if (choice != 0) {
                System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        System.out.println();
        System.out.println("Successful transactions: " + transactions);
        printBalance(balance);
        System.out.println("Goodbye!");

        input.close();
    }

    public static void showMenu() {
        System.out.println();
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check balance");
        System.out.println("0. Exit");
    }

    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }

    // Returns the NEW balance (or the same balance if the deposit fails)
    public static double deposit(double balance, double amount) {
        if (!isValidAmount(amount)) {
            System.out.println("Deposit failed: the amount must be positive.");
            return balance;
        }
        System.out.println("Deposited " + amount);
        return balance + amount;
    }

    // Returns the NEW balance (or the same balance if the withdrawal fails)
    public static double withdraw(double balance, double amount) {
        if (!isValidAmount(amount)) {
            System.out.println("Withdrawal failed: the amount must be positive.");
            return balance;
        }
        if (amount > balance) {
            System.out.println("Withdrawal failed: insufficient balance.");
            return balance;
        }
        System.out.println("Withdrew " + amount);
        return balance - amount;
    }

    public static void printBalance(double balance) {
        System.out.println("Current balance: " + balance);
    }
}
```

**Output** (a real run; the numbers after the prompts were typed by the user):

```
=== Mini Bank ===

1. Deposit
2. Withdraw
3. Check balance
0. Exit
Choose: 1
Amount to deposit: 500
Deposited 500.0

1. Deposit
2. Withdraw
3. Check balance
0. Exit
Choose: 2
Amount to withdraw: 2000
Withdrawal failed: insufficient balance.

1. Deposit
2. Withdraw
3. Check balance
0. Exit
Choose: 2
Amount to withdraw: 300
Withdrew 300.0

1. Deposit
2. Withdraw
3. Check balance
0. Exit
Choose: 1
Amount to deposit: -50
Deposit failed: the amount must be positive.

1. Deposit
2. Withdraw
3. Check balance
0. Exit
Choose: 3
Current balance: 1200.0

1. Deposit
2. Withdraw
3. Check balance
0. Exit
Choose: 7
Invalid choice. Try again.

1. Deposit
2. Withdraw
3. Check balance
0. Exit
Choose: 0

Successful transactions: 2
Current balance: 1200.0
Goodbye!
```

**Key idea:** answering the "think about it" question: `deposit` receives a **copy** of `balance` (pass-by-value). If it only did `balance = balance + amount;` inside itself, `main`'s balance would never change. So each money method **returns** the new balance, and `main` stores it with `balance = newBalance;`. Returning the **same** balance on failure keeps the rule simple: "whatever comes back is the correct balance".

Each method has **one job**: `showMenu` only prints, `isValidAmount` only checks, `deposit` and `withdraw` only calculate (plus a message), and `main` only coordinates. `withdraw` uses two early `return`s, a common clean pattern: deal with the bad cases first, and the normal case is whatever is left at the bottom.

**Another way:** instead of comparing `newBalance != balance`, you could check `isValidAmount(amount)` (and `amount <= balance`) in `main` to count transactions. But then the rules live in two places. In OOP you'll solve this more elegantly: a `BankAccount` object will keep its **own** balance, and `account.deposit(500)` (an instance method) will update it directly, with no need to return it.

> **বাংলায়:** "ভেবে দেখো" প্রশ্নের উত্তর: `deposit` পায় `balance`-এর একটি **কপি** (pass-by-value)। মেথডের ভেতরে শুধু `balance = balance + amount;` লিখলে `main`-এর ব্যালেন্স কখনো বদলাত না। তাই টাকার প্রতিটি মেথড নতুন ব্যালেন্স **return** করে, আর `main` সেটা `balance = newBalance;` দিয়ে রেখে দেয়। ব্যর্থ হলে **আগের** ব্যালেন্সই ফেরত দেওয়ায় নিয়মটা সহজ থাকে: "যা ফেরত আসে, সেটাই সঠিক ব্যালেন্স"।
>
> প্রতিটি মেথডের **একটিই কাজ**: `showMenu` শুধু প্রিন্ট করে, `isValidAmount` শুধু যাচাই করে, `deposit` আর `withdraw` শুধু হিসাব করে (সাথে একটি মেসেজ), আর `main` শুধু সমন্বয় করে। `withdraw`-এ দুটি আগাম `return` আছে, এটা একটি পরিষ্কার ও প্রচলিত প্যাটার্ন: আগে খারাপ কেসগুলো সামলাও, যা বাকি থাকে সেটাই স্বাভাবিক কেস। বিকল্প হিসেবে `main`-এ `isValidAmount` দিয়ে যাচাই করে লেনদেন গোনা যেত, কিন্তু তখন নিয়ম দুই জায়গায় লেখা থাকত। OOP-তে এর আরও সুন্দর সমাধান শিখবে: একটি `BankAccount` অবজেক্ট **নিজের** ব্যালেন্স নিজেই রাখবে, আর `account.deposit(500)` (একটি instance মেথড) সরাসরি সেটা আপডেট করবে, কিছু ফেরত দেওয়ার দরকারই হবে না।
