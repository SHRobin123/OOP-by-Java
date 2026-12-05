# 04 · Lambdas and Streams: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- If an exercise needs extra classes or interfaces, give them names that aren't already used by a file in this folder (or put them in their own file). This folder already has `Main`, `Practice`, `Product`, `Student`, `Post`, `Account` and `DiscountRule`, but names like `FeeRule` and `Transaction` are free. You can write them (without `public`) below your `ExerciseN` class in the same file.
- Exercises 2 to 5 **reuse** classes from this folder (`Post`, `Student`, `Product`, `DiscountRule`, `Account`). Don't copy them; just use them. `java Exercise3.java` finds them automatically.
- Try on your own first. If you're stuck, re-read the README (sections 4.1 to 4.12 cover everything you need) before asking.
- When you've finished, tell me **"I finished the Lambdas and Streams exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস বা interface লাগলে এমন নাম দাও যেটা এই ফোল্ডারের কোনো ফাইলে আগে থেকে নেই (এখানে আগেই `Main`, `Practice`, `Product`, `Student`, `Post`, `Account` আর `DiscountRule` আছে; তবে `FeeRule` বা `Transaction` নাম খালি), অথবা ক্লাসটা তার নিজের নামের আলাদা ফাইলে রাখো। Exercise 2 থেকে 5-এ এই ফোল্ডারের ক্লাসগুলো (`Post`, `Student`, `Product`, `DiscountRule`, `Account`) **সরাসরি ব্যবহার** করবে, কপি করবে না; `java Exercise3.java` নিজেই সেগুলো খুঁজে নেবে। আগে নিজে চেষ্টা করো; আটকে গেলে README-র ৪.১ থেকে ৪.১২ অংশ আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Lambdas for a Mobile Banking App ⭐ (Easy)

A mobile banking app charges a fee for some transactions and sends an SMS for large transfers. (The fees here are made up.)

1. Write your own functional interface `FeeRule` with one method: `double fee(double amount)`. Mark it `@FunctionalInterface`.
2. A teammate wrote the cash-out fee (1.5%) as an anonymous class:

   ```java
   FeeRule cashOut = new FeeRule() {
       @Override
       public double fee(double amount) {
           return amount * 0.015;
       }
   };
   ```

   Rewrite it as a **one-line lambda**. Then write two more lambdas: `sameBank` (always 0) and `otherBank` (a flat 25 Tk).
3. Write a method `static void showFee(String label, double amount, FeeRule rule)` and call it three times for 5000 Tk, once with each rule.
4. Write these four built-in functional interfaces as lambdas (import each one from `java.util.function`):
   - `Predicate<Double> needsOtp`: true when the amount is 10000 or more.
   - `Function<Double, String> toTaka`: turns `25000.0` into `"25000.00 Tk"` (hint: `String.format("%.2f Tk", amount)`).
   - `Consumer<String> sms`: prints `  [SMS] ` followed by the message.
   - `Supplier<String> otp`: always returns `"OTP-4821"` (a real app would generate a random one).
5. Loop over the amounts `2500` and `25000`. For each, print `Sending ...` using `toTaka`, then use `needsOtp` to decide whether to send `"Your OTP is " + otp.get()` or `"No OTP needed"` with `sms`.

Expected output:

```
=== Fees ===
Cash out: 5000.0 Tk -> fee 75.0 Tk
Same bank: 5000.0 Tk -> fee 0.0 Tk
Other bank: 5000.0 Tk -> fee 25.0 Tk

=== Transfers ===
Sending 2500.00 Tk
  [SMS] No OTP needed
Sending 25000.00 Tk
  [SMS] Your OTP is OTP-4821
```

> **বাংলায়:** একটা মোবাইল ব্যাংকিং অ্যাপ কিছু লেনদেনে ফি নেয় আর বড় অঙ্কের ট্রান্সফারে SMS পাঠায় (ফিগুলো বানানো)। প্রথমে `double fee(double amount)` মেথডসহ নিজের functional interface `FeeRule` লেখো, ওপরে `@FunctionalInterface` দাও। তারপর সহকর্মীর লেখা anonymous class-টাকে (১.৫% cash-out ফি) **এক লাইনের lambda**-তে রূপান্তর করো, আর আরও দুটো lambda লেখো: `sameBank` (সবসময় ০) আর `otherBank` (নির্দিষ্ট ২৫ টাকা)। `showFee(label, amount, rule)` মেথড লিখে ৫০০০ টাকার জন্য তিনটি নিয়মই দেখাও। এরপর চারটি built-in functional interface lambda দিয়ে লেখো: `Predicate` (১০০০০ বা বেশি হলে OTP লাগবে), `Function` (সংখ্যাকে `"25000.00 Tk"` লেখায় রূপান্তর), `Consumer` (SMS প্রিন্ট) আর `Supplier` (সবসময় `"OTP-4821"`)। শেষে ২৫০০ আর ২৫০০০ টাকার জন্য এগুলো একসাথে ব্যবহার করো।

---

## Exercise 2: Find and Fix the Bugs ⭐ (Easy)

This program analyses some social media posts using the `Post` class from this folder. It has **5 mistakes**. Four of them stop it from compiling. The fifth is the sneaky kind: once the program compiles, it runs without any error but prints the **wrong** "most liked" post. Copy it into `Exercise2.java`, then find and fix every mistake. Next to each fix, add a comment saying what was wrong.

```java
import java.util.Comparator;
import java.util.List;

public class Exercise2 {
    public static void main(String[] args) {
        List<Post> posts = List.of(
                new Post("rahim_dev", "Streams make loops so short", 95, 30),
                new Post("robin.codes", "Finished my first Java project!", 240, 18),
                new Post("tanvir99", "Lambdas explained in 1 minute", 180, 50),
                new Post("rahim_dev", "Coffee + code", 35, 1));

        // 1. Total likes
        int totalLikes = 0;
        posts.forEach(p -> totalLikes = totalLikes + p.getLikes());
        System.out.println("Total likes   : " + totalLikes);

        // 2. Average shares
        double averageShares = posts.stream().mapToInt(Post::getShares).average();
        System.out.println("Average shares: " + averageShares);

        // 3. Texts of popular posts (100+ likes)
        List<String> popular = posts.stream()
                .filter(p -> p.getLikes() >= 100)
                .map(Post::getText())
                .collect(Collectors.toList());
        System.out.println("Popular       : " + popular);

        // 4. The most liked post
        posts.stream().sorted(Comparator.comparingInt(Post::getLikes).reversed());
        System.out.println("Most liked    : " + posts.get(0).getText());
    }
}
```

When it's fixed, it should print:

```
Total likes   : 550
Average shares: 24.75
Popular       : [Finished my first Java project!, Lambdas explained in 1 minute]
Most liked    : Finished my first Java project!
```

**Tip:** the compiler reports the errors in **three rounds**: it stops at a syntax error first, then shows type errors, and only after those are fixed does it check how lambdas use local variables. Fix what it shows, compile again, repeat. The README's "Common mistakes" table (section 7) has every one of these messages.

> **বাংলায়:** এই প্রোগ্রামটা এই ফোল্ডারের `Post` ক্লাস দিয়ে কয়েকটা সোশ্যাল মিডিয়া পোস্ট বিশ্লেষণ করে। এতে **৫টি ভুল** আছে। চারটির কারণে কম্পাইল হবে না। পঞ্চমটা চালাক ধরনের: কম্পাইল হওয়ার পর কোনো error ছাড়াই চলে, কিন্তু **ভুল** পোস্টকে "most liked" দেখায়। কোডটি `Exercise2.java`-তে কপি করে প্রতিটি ভুল খুঁজে ঠিক করো, আর প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। কম্পাইলার **তিন ধাপে** error দেখাবে: প্রথমে syntax error-এ থামে, তারপর টাইপের error দেখায়, আর সেগুলো ঠিক হলে তবেই দেখে lambda local ভেরিয়েবল কীভাবে ব্যবহার করছে। যা দেখায় ঠিক করো, আবার কম্পাইল করো। README-র ৭ নম্বর অংশের টেবিলে এই সব বার্তা আছে।

---

## Exercise 3: Student Result Dashboard ⭐⭐ (Medium)

Use the `Student` class from this folder (name, department, CGPA). Start with this list:

```java
List<Student> students = List.of(
        new Student("Sabbir Hossain Robin", "CSE", 3.92),
        new Student("Tanvir Hasan", "EEE", 3.45),
        new Student("Farhana Akter", "CSE", 3.78),
        new Student("Rakib Hossain", "BBA", 3.60),
        new Student("Sadia Islam", "CSE", 2.35),
        new Student("Mehedi Hasan", "EEE", 3.88),
        new Student("Arif Rahman", "BBA", 2.95),
        new Student("Jannatul Ferdous", "CSE", 3.45));
```

Build a dashboard with **streams**:

1. **Ranking:** print every student, highest CGPA first. When two CGPAs are equal, order them by name (A to Z).
2. **Dean's list (3.75+):** print how many students made it, and their names in alphabetical order joined with `", "`.
3. **CSE students, best first, two ways:** write `static List<String> cseNamesWithLoop(List<Student> students)` using a `for` loop (copy the list into an `ArrayList` first, because `List.of` lists can't be sorted), and `cseNamesWithStream(...)` using one stream pipeline. Print both results: they must be the same.
4. **Department averages:** write `static double averageCgpa(List<Student> students, String department)` and call it for `"CSE"`, `"EEE"`, `"BBA"` and `"Pharmacy"` using `List.of(...).forEach(...)`. Print each average with two decimals. (Nobody studies Pharmacy: your method must return `0.0`, not crash.)
5. **Probation check:** is anyone below 2.50 (`anyMatch`)? Is everyone at 2.00 or above (`allMatch`)? Print the names of students below 2.50 as a list.
6. **Optional:** print the EEE topper with `max(...)` and `ifPresent(...)`. Then look for the first Pharmacy student with `findFirst()` and print `No Pharmacy students` with `orElse(...)`.

Expected output:

```
=== 1. Ranking ===
  Sabbir Hossain Robin (CSE, 3.92)
  Mehedi Hasan (EEE, 3.88)
  Farhana Akter (CSE, 3.78)
  Rakib Hossain (BBA, 3.6)
  Jannatul Ferdous (CSE, 3.45)
  Tanvir Hasan (EEE, 3.45)
  Arif Rahman (BBA, 2.95)
  Sadia Islam (CSE, 2.35)

=== 2. Dean's list (3.75+) ===
3 students: Farhana Akter, Mehedi Hasan, Sabbir Hossain Robin

=== 3. CSE students, best first ===
Loop   : [Sabbir Hossain Robin, Farhana Akter, Jannatul Ferdous, Sadia Islam]
Stream : [Sabbir Hossain Robin, Farhana Akter, Jannatul Ferdous, Sadia Islam]

=== 4. Department averages ===
  CSE: 3.38
  EEE: 3.67
  BBA: 3.28
  Pharmacy: 0.00

=== 5. Probation check ===
Anyone below 2.50? true
Everyone 2.00+?    true
On probation       : [Sadia Islam]

=== 6. Optional ===
EEE topper           : Mehedi Hasan
First Pharmacy student: No Pharmacy students
```

Look at the ranking: Tanvir comes before Jannatul in the original list, but after her in the output. Which part of your comparator made that happen?

> **বাংলায়:** এই ফোল্ডারের `Student` ক্লাস (নাম, ডিপার্টমেন্ট, CGPA) আর ওপরের list দিয়ে **stream**-ভিত্তিক একটা ড্যাশবোর্ড বানাও: (১) সবাইকে সবচেয়ে বেশি CGPA আগে রেখে সাজাও, CGPA সমান হলে নামের বর্ণানুক্রমে; (২) ডিনস লিস্টে (৩.৭৫+) কতজন আছে আর তাদের নাম বর্ণানুক্রমে কমা দিয়ে জুড়ে দেখাও; (৩) CSE-র স্টুডেন্টদের নাম সেরা থেকে শুরু করে **দুইভাবে** বের করো, একবার `for` লুপ দিয়ে (আগে `ArrayList`-এ কপি করে, কারণ `List.of` দিয়ে বানানো list সাজানো যায় না) আর একবার এক stream pipeline দিয়ে; দুটোর ফলাফল একই হতে হবে; (৪) `averageCgpa(students, department)` মেথড লিখে চারটি ডিপার্টমেন্টের গড় দেখাও; Pharmacy-তে কেউ নেই, তাই ক্র্যাশ না করে `0.0` দিতে হবে; (৫) `anyMatch` আর `allMatch` দিয়ে প্রবেশন যাচাই করো; (৬) `max` আর `ifPresent` দিয়ে EEE-র টপার, আর `findFirst` ও `orElse` দিয়ে প্রথম Pharmacy স্টুডেন্ট খোঁজো। খেয়াল করো: মূল list-এ Tanvir আগে, কিন্তু আউটপুটে Jannatul আগে; তোমার comparator-এর কোন অংশ এটা করল?

---

## Exercise 4: Online Shop Inventory Report ⭐⭐ (Medium)

Use the `Product` class and the `DiscountRule` interface from this folder. Start with **the same catalogue as `Main.java`** (copy its eight `products.add(...)` lines into an `ArrayList<Product>`).

1. **Lambdas as values:** store two rules in variables: `Predicate<Product> inStock` (stock above 0) and `Predicate<Product> highlyRated` (rating 4.5 or more). Use them as `.filter(inStock).filter(highlyRated)` to print the names of recommended products.
2. **Restock alert:** print the products with fewer than 10 units left, lowest stock first. When two have the same stock, order them by name. (Hint: `comparingInt(...)` then `.thenComparing(...)`.)
3. **Category report:** for each of `"Electronics"`, `"Books"`, `"Fashion"` and `"Toys"`, print in one line: how many products it has, its total stock value (price × stock), and the name of its cheapest product. There are no toys, so print `-` as the cheapest name. (Hint: `min(...)` gives an `Optional<Product>`; `.map(Product::getName)` turns it into an `Optional<String>`, and `.orElse("-")` unwraps it.)
4. **Sale price lists:** write `static void printPriceList(String title, List<Product> list, DiscountRule rule)` that prints each product's name, old price and new price using a stream with `map` and `forEach(System.out::println)`. Then make two `DiscountRule` lambdas and use them:
   - `eidSale`: 25% off, applied to all Fashion products;
   - `flat500`: 500 Tk off but never below 0 (hint: `Math.max`), applied to every product under 1000 Tk.
5. **Clearance with `removeIf`:** make a **copy** of the catalogue, then use `removeIf` twice to remove out-of-stock products and products rated below 4.0. Print the size of the copy and of the original catalogue.

Expected output:

```
=== 1. Recommended (in stock AND rated 4.5+) ===
  Wireless Mouse
  Mechanical Keyboard
  Headphones
  Java Programming Book

=== 2. Restock alert (stock < 10) ===
  Backpack: 0 left
  Data Structures Book: 0 left
  Headphones: 5 left
  Smart Watch: 8 left

=== 3. Category report ===
  Electronics: 4 products, stock value 218400.0, cheapest: Wireless Mouse
  Books: 2 products, stock value 23750.0, cheapest: Data Structures Book
  Fashion: 2 products, stock value 26400.0, cheapest: Backpack
  Toys: 0 products, stock value 0.0, cheapest: -

=== 4a. Eid sale: 25% off fashion ===
  Cotton Panjabi: 2200.0 -> 1650.0
  Backpack: 1600.0 -> 1200.0

=== 4b. 500 Tk off everything under 1000 Tk ===
  Wireless Mouse: 850.0 -> 350.0
  Java Programming Book: 950.0 -> 450.0
  Data Structures Book: 780.0 -> 280.0

=== 5. After removeIf ===
Clearance list: 5 products
Catalogue     : 8 products (unchanged)
```

Check: the three stock values add up to 268550.0, the same "Total stock value" that `Main.java` prints.

> **বাংলায়:** এই ফোল্ডারের `Product` ক্লাস আর `DiscountRule` interface ব্যবহার করো, আর `Main.java`-র আটটি পণ্য দিয়েই শুরু করো। (১) দুটো নিয়ম ভেরিয়েবলে রাখো (`inStock` আর `highlyRated`, দুটোই `Predicate<Product>`), তারপর `.filter(inStock).filter(highlyRated)` দিয়ে প্রস্তাবিত পণ্যের নাম দেখাও; (২) ১০টির কম স্টক থাকা পণ্যগুলো সবচেয়ে কম স্টক আগে রেখে দেখাও, সমান হলে নাম দিয়ে; (৩) প্রতিটি ক্যাটাগরির জন্য এক লাইনে পণ্যের সংখ্যা, মোট স্টক মূল্য আর সবচেয়ে সস্তা পণ্যের নাম দেখাও; Toys-এ কিছু নেই, তাই নামের জায়গায় `-` (`min` দেয় `Optional<Product>`, `.map(Product::getName)` সেটাকে `Optional<String>` বানায়, আর `.orElse("-")` খুলে দেয়); (৪) `printPriceList(title, list, rule)` মেথড লিখে দুটো `DiscountRule` lambda প্রয়োগ করো: Fashion-এ ২৫% ছাড়, আর ১০০০ টাকার কম দামের সবকিছুতে ৫০০ টাকা ছাড় (তবে ০-এর নিচে নয়); (৫) ক্যাটালগের একটা **কপি** বানিয়ে `removeIf` দিয়ে স্টকহীন আর ৪.০-এর কম রেটিংয়ের পণ্য সরাও, তারপর কপি আর আসল ক্যাটালগের আকার দেখাও। শেষে মিলিয়ে নাও: তিনটি স্টক মূল্যের যোগফল `Main.java`-র মোট স্টক মূল্যের (268550.0) সমান।

---

## Exercise 5: Bank Transaction Analyzer ⭐⭐⭐ (Challenging)

Build a small analysis tool for a bank, using the `Account` class from this folder and a new `Transaction` class that you write.

1. **The data.** Write a class `Transaction` with private fields `accountId`, `type` (`"DEPOSIT"` or `"WITHDRAW"`), `amount` and `note`, a constructor, getters, and a `toString()` that returns e.g. `DEPOSIT 35000.0 (Salary)`. Then create:

   ```java
   List<Account> accounts = List.of(
           new Account("AC-101", "Rahim", 50000),
           new Account("AC-102", "Karim", 8000),
           new Account("AC-103", "Sumi", 12000),
           new Account("AC-104", "Jabbar", 0));

   List<Transaction> all = List.of(
           new Transaction("AC-101", "DEPOSIT", 35000, "Salary"),
           new Transaction("AC-102", "WITHDRAW", 5000, "ATM"),
           new Transaction("AC-101", "WITHDRAW", 22000, "Laptop"),
           new Transaction("AC-103", "DEPOSIT", 15000, "Freelance"),
           new Transaction("AC-102", "DEPOSIT", 2500, "Mobile wallet"),
           new Transaction("AC-103", "WITHDRAW", 25000, "Tuition fee"),
           new Transaction("AC-101", "WITHDRAW", 1200, "Groceries"),
           new Transaction("AC-102", "WITHDRAW", 6000, "Shopping"),
           new Transaction("AC-103", "DEPOSIT", 4000, "Refund"),
           new Transaction("AC-101", "WITHDRAW", 50000, "Car down payment"));
   ```

2. **Three reusable helper methods** (static, in `Exercise5`):
   - `List<Transaction> where(List<Transaction> list, Predicate<Transaction> rule)`: returns only the transactions that pass the rule. **This method receives a lambda as a parameter.**
   - `double sum(List<Transaction> list)`: adds up the amounts.
   - `double finalBalance(Account account, List<Transaction> all)`: starting balance + deposits − withdrawals, built from `where` and `sum`.
3. **Account summary:** for every account, print its starting balance, final balance and number of transactions.
4. **Suspicious withdrawals:** withdrawals of 20000 Tk or more, largest first, with the account ID in front.
5. **Biggest deposits:** the biggest deposit overall (`max` + `ifPresent`), and Jabbar's (AC-104) biggest deposit, which doesn't exist, so print `none` (`max` + `map` + `orElse`).
6. **Overdrawn check:** use `anyMatch` to ask whether any account's final balance is below 0, and print the owners of overdrawn accounts joined with `", "`.
7. **Ranking:** sort the accounts by final balance, highest first, into a new list. Then print them numbered `1.` to `4.`. (A lambda can't increase a counter variable, so use a normal `for` loop for the numbering. Loops are still fine!)
8. **Mini statement:** build one `String` with all of AC-102's transactions, one per line, using `map` and `Collectors.joining("\n")`, and print it.

The six reports (steps 3 to 8) are numbered 1 to 6 in the output.

**Hint for step 7:** `Comparator.comparingDouble(a -> finalBalance(a, all)).reversed()` gives a strange error: `incompatible types: Object cannot be converted to Account`. Once `.reversed()` is added, Java can no longer work out that `a` is an `Account`. Tell it by writing the type in the lambda: `(Account a) -> finalBalance(a, all)`.

Expected output:

```
=== 1. Account summary ===
  AC-101 Rahim: 50000.0 -> 11800.0 (4 transactions)
  AC-102 Karim: 8000.0 -> -500.0 (3 transactions)
  AC-103 Sumi: 12000.0 -> 6000.0 (3 transactions)
  AC-104 Jabbar: 0.0 -> 0.0 (0 transactions)

=== 2. Suspicious withdrawals (20000+) ===
  AC-101 WITHDRAW 50000.0 (Car down payment)
  AC-103 WITHDRAW 25000.0 (Tuition fee)
  AC-101 WITHDRAW 22000.0 (Laptop)

=== 3. Biggest deposits ===
Overall      : AC-101 DEPOSIT 35000.0 (Salary)
Jabbar AC-104: none

=== 4. Overdrawn check ===
Any overdrawn? true
Overdrawn     : Karim

=== 5. Ranking ===
  1. Rahim: 11800.0
  2. Sumi: 6000.0
  3. Jabbar: 0.0
  4. Karim: -500.0

=== 6. Mini statement: AC-102 ===
  WITHDRAW 5000.0 ATM
  DEPOSIT 2500.0 Mobile wallet
  WITHDRAW 6000.0 Shopping
```

> **বাংলায়:** এই ফোল্ডারের `Account` ক্লাস আর তোমার নিজের লেখা `Transaction` ক্লাস দিয়ে একটা ব্যাংকের জন্য ছোট বিশ্লেষণ টুল বানাও। প্রথমে `Transaction` ক্লাস লেখো (accountId, type, amount, note, getter আর `toString()`), তারপর ওপরের ৪টি অ্যাকাউন্ট আর ১০টি লেনদেন তৈরি করো। তিনটি সহায়ক মেথড লেখো: `where(list, rule)` যেটা একটা **lambda প্যারামিটার হিসেবে নেয়** আর নিয়ম মানা লেনদেনগুলো ফেরত দেয়; `sum(list)` যেটা টাকার অঙ্ক যোগ করে; আর `finalBalance(account, all)` যেটা শুরুর ব্যালেন্স + জমা − উত্তোলন হিসাব করে। এরপর: প্রতিটি অ্যাকাউন্টের সারাংশ; ২০০০০ বা বেশি টাকার সন্দেহজনক উত্তোলন (বড়টা আগে); সবচেয়ে বড় জমা, আর Jabbar-এর সবচেয়ে বড় জমা (যেটা নেই, তাই `none`); `anyMatch` দিয়ে কারও ব্যালেন্স ঋণাত্মক কিনা; চূড়ান্ত ব্যালেন্স অনুযায়ী র‍্যাঙ্কিং (lambda কাউন্টার বাড়াতে পারে না, তাই নম্বর দেওয়ার জন্য সাধারণ `for` লুপ ব্যবহার করো); আর `Collectors.joining("\n")` দিয়ে AC-102-এর ছোট স্টেটমেন্ট। ৭ নম্বর ধাপে `.reversed()` যোগ করলে `Object cannot be converted to Account` error আসে, কারণ তখন জাভা আর বুঝতে পারে না `a` একটা `Account`; lambda-তে টাইপ লিখে দাও: `(Account a) -> finalBalance(a, all)`।
