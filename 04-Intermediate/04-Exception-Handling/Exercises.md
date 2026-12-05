# 04 · Exception Handling: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). An extra class written in the same file must **not** be `public`, and it goes **below** the `Exercise` class that has `main`.
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Exception Handling exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি class লাগলে (যেমন নিজের exception class) এমন নাম দাও, যে নামে এই ফোল্ডারে আগে থেকে কোনো ফাইল নেই (অথবা class-টি তার নিজের ফাইলে রাখো)। একই ফাইলে বাড়তি class লিখলে সেটা `public` হবে না, আর `main`-ওয়ালা `Exercise` class-এর **নিচে** বসবে। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Safe Form Input ⭐ (Easy)

A web form sends everything as **text**, and users make typos.

**Part A.** Store these four "numbers" typed into a form in an array:

```java
String[] inputs = {"25", "abc", "7", ""};
```

Loop over them. Convert each one with `Integer.parseInt()` inside a `try` block. If it works, print it and add it to a running sum. If it fails, catch the `NumberFormatException` and print the exception's message. After the loop, print the sum of the valid numbers.

**Part B.** A group wants to split a restaurant bill of `1200` taka, but by mistake `people` is `0`. Compute `totalBill / people` (both `int`) inside a `try` block and catch the `ArithmeticException`.

Finally, print `Program finished normally.` The output must be:

```
"25" -> 25
"abc" -> not a number (For input string: "abc")
"7" -> 7
"" -> not a number (For input string: "")
Sum of valid numbers: 32
Splitting 1200 taka between 0 people...
Cannot divide: / by zero
Program finished normally.
```

> **বাংলায়:** ওয়েব ফর্ম সবকিছু **লেখা (text)** হিসেবে পাঠায়, আর ইউজাররা টাইপে ভুল করে। **Part A:** ওপরের চারটি ইনপুট একটি array-তে রাখো। loop চালিয়ে প্রতিটিকে `try` block-এর ভেতরে `Integer.parseInt()` দিয়ে সংখ্যায় রূপান্তর করো। সফল হলে সংখ্যাটি প্রিন্ট করে যোগফলে যোগ করো; ব্যর্থ হলে `NumberFormatException` catch করে exception-এর message প্রিন্ট করো। loop শেষে বৈধ সংখ্যাগুলোর যোগফল দেখাও। **Part B:** ১২০০ টাকার রেস্টুরেন্ট বিল ভাগ করতে হবে, কিন্তু ভুল করে `people` হয়ে আছে `0`। `try`-এর ভেতরে `totalBill / people` হিসাব করে `ArithmeticException` catch করো। শেষে `Program finished normally.` প্রিন্ট করো। আউটপুট হুবহু ওপরের মতো হতে হবে।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program has **5 mistakes**: **4** stop it from compiling, and **1** is a bad practice that the compiler happily accepts. Copy it into `Exercise2.java`, then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
public class Exercise2 {

    public static void checkAge(int age) {
        if (age < 18) {
            throw new Exception("Too young to open an account: " + age);
        }
        System.out.println("Age " + age + " accepted.");
    }

    public static void main(String[] args) {
        try {
            checkAge(25);
            checkAge(15);
        } catch (Exception e) {
            System.out.println("General problem: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid age: " + e.getMessage());
        }

        int[] scores = {90, 85};
        try {
            System.out.println("Third score: " + scores[2]);
        }

        try {
            int bonus = Integer.parseInt("50");
            System.out.println("Bonus: " + bonus);
        } catch (java.io.IOException e) {
            System.out.println("Could not read the bonus.");
        }

        try {
            int pages = Integer.parseInt("ten");
            System.out.println("Pages: " + pages);
        } catch (NumberFormatException e) {
        }
        System.out.println("Program finished.");
    }
}
```

`checkAge` should report a too-young age with an `IllegalArgumentException`, and every problem should be explained to the user. When everything is fixed, it should print:

```
Age 25 accepted.
Invalid age: Too young to open an account: 15
There is no third score.
Bonus: 50
Pages must be a number: For input string: "ten"
Program finished.
```

**Tip:** the compiler won't show all the errors at once. It first complains about one problem only; fix it, compile again, and more appear.

> **বাংলায়:** এই প্রোগ্রামে **৫টি ভুল** আছে: **৪টি**র কারণে এটা কম্পাইল হয় না, আর **১টি** এমন খারাপ অভ্যাস যা কম্পাইলার দিব্যি মেনে নেয়। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। `checkAge` কম বয়স হলে `IllegalArgumentException` দিয়ে জানাবে, আর প্রতিটি সমস্যা ইউজারকে বুঝিয়ে বলতে হবে। কম্পাইলার সব error একসাথে দেখাবে না: প্রথমে শুধু একটি দেখাবে, সেটা ঠিক করে আবার কম্পাইল করলে বাকিগুলো আসবে।

---

## Exercise 3: Course Registration ⭐⭐ (Medium)

Your university's registration system must stop a course from taking more students than it has seats.

1. Write a **checked** custom exception `CourseFullException` (constructor takes a message and calls `super(message)`).
2. Write a class `Course` with a final `code`, a `String[]` of students (its length is the capacity) and a counter. Its method `enroll(String studentName) throws CourseFullException` must:
   - throw an `IllegalArgumentException("Student name cannot be empty.")` if the name is `null` or blank
   - throw a `CourseFullException` if the course is full, with a message like `CSE-2101 is full (capacity 3).`
   - otherwise store the name
3. Add `getSeatsLeft()`, `getCode()` and `getStudentList()` (returns the names separated by `, `).
4. In `main`, create the course `CSE-2101` with **3** seats and try to enroll `"Nusrat"`, `""`, `"Arif"`, `"Mitu"`, `"Rafi"`. Use **two `catch` blocks** and a **`finally`** block that always prints the seats left:

```
Enrolling "Nusrat"...
  Nusrat enrolled in CSE-2101.
  Seats left: 2
Enrolling ""...
  Invalid name: Student name cannot be empty.
  Seats left: 2
Enrolling "Arif"...
  Arif enrolled in CSE-2101.
  Seats left: 1
Enrolling "Mitu"...
  Mitu enrolled in CSE-2101.
  Seats left: 0
Enrolling "Rafi"...
  Registration failed: CSE-2101 is full (capacity 3).
  Seats left: 0
Enrolled students: Nusrat, Arif, Mitu
```

> **বাংলায়:** বিশ্ববিদ্যালয়ের রেজিস্ট্রেশন সিস্টেমকে নিশ্চিত করতে হবে, কোনো কোর্সে আসনের চেয়ে বেশি ছাত্রছাত্রী ভর্তি না হয়। একটি **checked** custom exception `CourseFullException` লেখো (constructor message নিয়ে `super(message)` ডাকবে)। তারপর `Course` class লেখো, যার `enroll()` method নাম খালি হলে `IllegalArgumentException`, কোর্স ভরে গেলে `CourseFullException` throw করবে, নইলে নামটি রাখবে। `getSeatsLeft()`, `getCode()` আর `getStudentList()` যোগ করো। `main`-এ ৩ আসনের `CSE-2101` কোর্সে পাঁচজনকে ভর্তির চেষ্টা করো; **দুটি `catch`** আর একটি **`finally`** ব্যবহার করো, যেটা প্রতিবার বাকি আসনের সংখ্যা দেখাবে।

---

## Exercise 4: Predict the Output ⭐⭐ (Medium)

**Do not run this first.** Read it and write down exactly what it prints, line by line.

```java
public class Exercise4 {

    static int process(String input) {
        System.out.println("A: start " + input);
        try {
            int value = Integer.parseInt(input);
            System.out.println("B: parsed " + value);
            int result = 100 / value;
            System.out.println("C: result " + result);
            return result;
        } catch (NumberFormatException e) {
            System.out.println("D: not a number");
            return -1;
        } catch (ArithmeticException e) {
            System.out.println("E: " + e.getMessage());
            return -2;
        } finally {
            System.out.println("F: finally");
        }
    }

    public static void main(String[] args) {
        System.out.println(process("20"));
        System.out.println(process("abc"));
        System.out.println(process("0"));
        try {
            int[] data = new int[2];
            data[2] = 5;
            System.out.println("G: stored");
        } catch (RuntimeException e) {
            System.out.println("H: caught " + e.getClass().getSimpleName());
        }
        System.out.println("I: end");
    }
}
```

1. Put your prediction as a comment at the top of `Exercise4.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Careful: every call to `process` has a `return` in it. Does `finally` still run? And *when*? 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। তোমার অনুমান `Exercise4.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। সাবধান: `process`-এর প্রতিটি পথেই `return` আছে। তবু কি `finally` চলবে? চললে ঠিক *কখন*?

---

## Exercise 5: Mobile Wallet Transfers ⭐⭐⭐ (Challenging)

You're writing the transfer engine of a mobile wallet app (like the ones people use to send money by phone number).

1. Two **checked** custom exceptions:
   - `AccountNotFoundException`: no wallet has that phone number
   - `InsufficientFundsException`: carries the **missing amount** as an extra field with a getter
2. A class `Wallet` (phone, owner, balance) with `deposit(double)` and `withdraw(double) throws InsufficientFundsException`.
3. A class `WalletService` that holds three wallets:

   | Phone | Owner | Balance |
   |---|---|---|
   | `01711000001` | Rahim | 8000.0 |
   | `01711000002` | Nusrat | 3000.0 |
   | `01711000003` | Tanvir | 500.0 |

   and has a constant `TRANSFER_LIMIT = 25000.0` and these methods:
   - `findWallet(String phone) throws AccountNotFoundException`
   - `transfer(String fromPhone, String toPhone, double amount) throws AccountNotFoundException, InsufficientFundsException`. It throws an `IllegalArgumentException` if the amount is `<= 0` or above the limit.
   - `getTotalMoney()` and `printBalances()`
4. **The important rule:** a transfer is **all or nothing**. If anything is wrong (unknown receiver, too little money, bad amount), *no* wallet may change. In particular, the sender must never lose money because the receiver doesn't exist. (Hint: think about the **order** of the steps inside `transfer`.)
5. In `main`, process these seven requests. Use **three `catch` blocks** and a **`finally`** block that prints the total money in the system (it must stay the same after every request!). Count successful and failed transfers and print a report.

   | # | From | To | Amount |
   |---|---|---|---|
   | 1 | 01711000001 | 01711000002 | 1500.0 |
   | 2 | 01711000002 | 01711000003 | 5000.0 |
   | 3 | 01711000001 | 01711000008 | 300.0 |
   | 4 | 01711000003 | 01711000001 | -50.0 |
   | 5 | 01711000002 | 01711000003 | 4000.0 |
   | 6 | 01711000001 | 01711000002 | 30000.0 |
   | 7 | 01711000003 | 01711000001 | 2000.0 |

The report at the end should show **3** successful and **4** failed transfers, with final balances Rahim `8500.0`, Nusrat `500.0`, Tanvir `2500.0`.

> **বাংলায়:** তুমি একটি মোবাইল ওয়ালেট অ্যাপের ট্রান্সফার ইঞ্জিন লিখছ (যেমন অ্যাপে মানুষ ফোন নম্বর দিয়ে টাকা পাঠায়)। দুটি **checked** custom exception বানাও: `AccountNotFoundException` (ওই নম্বরে কোনো ওয়ালেট নেই) আর `InsufficientFundsException` (কত টাকা কম পড়েছে তা বাড়তি field-এ রাখবে)। `Wallet` আর `WalletService` class লেখো; `transfer()` ভুল amount-এ `IllegalArgumentException` দেবে। **সবচেয়ে গুরুত্বপূর্ণ নিয়ম:** ট্রান্সফার হবে **হয় পুরোটা, নয়তো কিছুই না**। কোনো সমস্যা থাকলে (প্রাপক নেই, টাকা কম, ভুল amount) *কোনো* ওয়ালেটই বদলাবে না; বিশেষ করে প্রাপক না থাকার কারণে প্রেরকের টাকা যেন কখনো না কাটে। (ইঙ্গিত: `transfer`-এর ভেতরের ধাপগুলোর **ক্রম** নিয়ে ভাবো।) `main`-এ সাতটি অনুরোধ প্রসেস করো; **তিনটি `catch`** আর একটি **`finally`** ব্যবহার করো, যেটা সিস্টেমের মোট টাকা দেখাবে (প্রতিবার একই থাকতে হবে!)। শেষে সফল ও ব্যর্থ ট্রান্সফারের হিসাব আর সবার ব্যালেন্স দেখাও।
