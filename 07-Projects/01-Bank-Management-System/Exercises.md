# 01 · Bank Management System: Exercises

**How to work on these**

- These are **feature extensions**: you add new behaviour to a system that already works.
- Pick one way of working:
  - **Option A:** copy the whole project folder to a new folder (e.g. `01-Bank-Management-System-Ex1`) and change the classes there freely.
  - **Option B:** stay in this folder and add **new classes with new names** (e.g. `StudentAccount.java`) plus a runner `Exercise1.java` with a `main` method. Don't break the existing classes: `Main.java` and `Practice.java` must keep working.
- Every exercise below can be solved with Option B, using only the public (and, for subclasses, protected) methods of the existing classes. The class names suggested in each exercise are the ones used in `Solutions.md`.
- One class per file; the file name must match the class name. Run with `java Exercise1.java`.
- Each runner creates its own `Bank` and accounts (copy a few lines from `Main.java`). Account numbers start at `ACC-1001` in every run.
- Try on your own first. If you're stuck, re-read section 5 of the README.
- When you've finished, tell me **"I finished the Bank Management System exercises"** and I'll review your code.

> **বাংলায়:** এগুলো **নতুন ফিচার যোগ করার** অনুশীলনী: একটি চালু সিস্টেমে তুমি নতুন আচরণ যোগ করবে। দুইভাবে কাজ করতে পারো। **Option A:** পুরো প্রজেক্ট ফোল্ডারটা একটি নতুন ফোল্ডারে কপি করো (যেমন `01-Bank-Management-System-Ex1`), তারপর সেখানে ইচ্ছামতো ক্লাস বদলাও। **Option B:** এই ফোল্ডারেই থাকো, কিন্তু **নতুন নামে নতুন ক্লাস** যোগ করো (যেমন `StudentAccount.java`), সাথে `main` মেথডসহ একটি `Exercise1.java`। পুরোনো ক্লাসগুলো ভাঙবে না: `Main.java` আর `Practice.java` যেন আগের মতোই চলে।
>
> নিচের প্রতিটি অনুশীলনী Option B দিয়ে, শুধু বিদ্যমান ক্লাসের public (আর subclass-এর জন্য protected) মেথড ব্যবহার করেই করা যায়; প্রতিটিতে যে ক্লাসের নাম বলা আছে, `Solutions.md`-তেও সেই নামই ব্যবহার করা হয়েছে। প্রতিটি ক্লাস আলাদা ফাইলে রাখো, ফাইলের নাম আর ক্লাসের নাম একই হবে। প্রতিটি runner নিজের `Bank` আর অ্যাকাউন্ট নিজেই বানাবে (`Main.java` থেকে কয়েক লাইন কপি করে নিতে পারো); প্রতিবার রান করলে অ্যাকাউন্ট নম্বর `ACC-1001` থেকে শুরু হয়। আগে নিজে চেষ্টা করো; আটকে গেলে README-র ৫ নম্বর অংশ আবার পড়ো। শেষ হলে আমাকে বলো **"I finished the Bank Management System exercises"**, আমি কোড রিভিউ করব।

---

## Exercise 1: Student Account ⭐ (Easy)

Many banks in Bangladesh offer a special account for students: it opens with a tiny deposit, but limits how much can be taken out at once. Add it as a **new account type**.

1. Create `StudentAccount` that **extends** `Account`.
2. Add two constants: `MINIMUM_OPENING_DEPOSIT = 100.0` and `MAX_PER_WITHDRAWAL = 5000.0`.
3. Constructor: `StudentAccount(String holderName, double openingDeposit)`. Pass the minimum to `super(...)`; don't write any validation yourself, `Account` already does it.
4. `getAvailableToWithdraw()`: the balance, but never more than `MAX_PER_WITHDRAWAL` in one go. No overdraft, no minimum balance. (Hint: `Math.min`.)
5. `getAccountType()`: return `"Student"`.
6. In `Exercise1.java`:
   - open a savings account for Rahim (Tk 5,000) and a current account for Karim Traders (Tk 15,000) through the bank;
   - create a `StudentAccount` for Tanvir Ahmed with Tk 500 and add it with `bank.addAccount(...)`;
   - deposit Tk 8,000 with the note `"Tuition money from home"`;
   - try to withdraw Tk 6,000 (must fail), then Tk 4,500 (must work);
   - show that `new StudentAccount("Mitu Akter", 50)` is refused;
   - loop over `bank.getAllAccounts()` and print what each account can withdraw, then print `bank.countByType("Student")`;
   - call `bank.addMonthlyInterestToAll()` and show that Tanvir earned nothing.

**Rule:** do not change `Account.java` or `Bank.java`. If your new type works without touching them, you've understood inheritance and polymorphism.

Expected output:

```
[OK] Opened ACC-1003 (Student) for Tanvir Ahmed. Balance: Tk 500.00
[OK] Deposited Tk 8,000.00. Balance: Tk 8,500.00
[ERROR] Cannot withdraw Tk 6,000.00 from ACC-1003. Available to withdraw: Tk 5,000.00
[OK] Withdrew Tk 4,500.00. Balance: Tk 4,000.00
[ERROR] Opening deposit must be at least Tk 100.00.

ACC-1001  Savings  can withdraw up to Tk 4,000.00
ACC-1002  Current  can withdraw up to Tk 25,000.00
ACC-1003  Student  can withdraw up to Tk 4,000.00
Student accounts: 1
Interest paid: Tk 25.00 (only Rahim's savings account earned it)
Tanvir's balance is still Tk 4,000.00
```

**Think about it:** you wrote no `deposit()` or `withdraw()` code at all, yet both work and both are recorded in the statement. Where does that code come from? Write the answer as a comment in `Exercise1.java`.

> **বাংলায়:** বাংলাদেশের অনেক ব্যাংক শিক্ষার্থীদের জন্য বিশেষ অ্যাকাউন্ট দেয়: অল্প টাকায় খোলা যায়, কিন্তু একবারে কত তোলা যাবে তার সীমা আছে। এটাকে **নতুন ধরনের অ্যাকাউন্ট** হিসেবে যোগ করো। `Account` extend করে `StudentAccount` বানাও, দুটি constant রাখো (খুলতে কমপক্ষে Tk 100, একবারে সর্বোচ্চ Tk 5,000 তোলা যাবে)। কনস্ট্রাক্টরে নিজে কোনো যাচাই লিখবে না, শুধু ন্যূনতম অঙ্কটা `super(...)`-কে পাঠাবে; `Account` নিজেই যাচাই করবে। `getAvailableToWithdraw()` ব্যালেন্স ফেরত দেবে, কিন্তু Tk 5,000-এর বেশি নয় (`Math.min` কাজে লাগবে)।
>
> `Exercise1.java`-তে তানভীরের জন্য Tk 500 দিয়ে অ্যাকাউন্ট খুলে `bank.addAccount(...)` দিয়ে যোগ করো, Tk 8,000 জমা দাও, তারপর Tk 6,000 তুলতে চেষ্টা করো (ব্যর্থ হবে) আর Tk 4,500 তোলো (সফল হবে)। দেখাও Tk 50 দিয়ে অ্যাকাউন্ট খোলা যায় না, সব অ্যাকাউন্টের ওপর loop চালিয়ে কে কত তুলতে পারে প্রিন্ট করো, আর সুদ দেওয়ার পর দেখাও তানভীর কিছুই পায়নি। শর্ত: `Account.java` বা `Bank.java`-তে হাত দেওয়া যাবে না। শেষে ভেবে দেখো: তুমি `deposit()` বা `withdraw()`-এর কোনো কোডই লেখোনি, তবুও দুটোই কাজ করছে; এই কোড কোথা থেকে এলো? উত্তরটা কমেন্টে লেখো।

---

## Exercise 2: Mini Statement and Transaction Filters ⭐ (Easy)

A customer rarely wants the whole history. They ask: "Show me only my withdrawals", "How much salary came in?", "What were my last three transactions?". Build these tools.

1. Create a **utility class** `StatementTools` with a `private` constructor (nobody may create an object of it) and only `static` methods:
   - `List<Transaction> filterByType(Account account, TransactionType type)`
   - `List<Transaction> lastN(Account account, int n)`: the newest `n` transactions, in their normal order. If `n` is bigger than the history, return all of it. If `n` is 0 or negative → `IllegalArgumentException("n must be at least 1.")`.
   - `double total(Account account, TransactionType type)`: the sum of the amounts of that type.
   - `List<Transaction> search(Account account, String keyword)`: transactions whose note contains the keyword, **ignoring case**. A blank keyword → `IllegalArgumentException`.
   - `void printMiniStatement(Account account, int n)`: a header, the last `n` lines, then "Money in" (deposits + interest), "Money out" (withdrawals) and the balance.
2. In `Exercise2.java`, open a savings account for Sabbir Hossain Robin (Tk 20,000) and run these transactions in order:
   - deposit 30,000 `"Salary for November"`; withdraw 2,500 `"ATM withdrawal"`; withdraw 1,200 `"Electricity bill"`;
   - one month of interest with `bank.addMonthlyInterestToAll()`;
   - deposit 30,000 `"Salary for December"`; withdraw 5,000 `"ATM withdrawal"`; withdraw 850 `"Internet bill"`.
3. Then print: all withdrawals, the three totals, the result of searching `"SALARY"`, how many transactions match `"bill"`, a mini statement of the last 3, the size of `lastN(robin, 20)`, and the error from `lastN(robin, 0)`.

Expected output:

```
All withdrawals:
  T0003  WITHDRAWAL  Tk   2,500.00  balance Tk  47,500.00  ATM withdrawal
  T0004  WITHDRAWAL  Tk   1,200.00  balance Tk  46,300.00  Electricity bill
  T0007  WITHDRAWAL  Tk   5,000.00  balance Tk  71,531.50  ATM withdrawal
  T0008  WITHDRAWAL  Tk     850.00  balance Tk  70,681.50  Internet bill
Total deposits    : Tk 80,000.00
Total withdrawals : Tk 9,550.00
Total interest    : Tk 231.50
Search "SALARY":
  T0002  DEPOSIT     Tk  30,000.00  balance Tk  50,000.00  Salary for November
  T0006  DEPOSIT     Tk  30,000.00  balance Tk  76,531.50  Salary for December
Search "bill": 2 transactions

--- Mini statement: ACC-1001, Sabbir Hossain Robin (last 3) ---
T0006  DEPOSIT     Tk  30,000.00  balance Tk  76,531.50  Salary for December
T0007  WITHDRAWAL  Tk   5,000.00  balance Tk  71,531.50  ATM withdrawal
T0008  WITHDRAWAL  Tk     850.00  balance Tk  70,681.50  Internet bill
Money in: Tk 80,231.50 | Money out: Tk 9,550.00 | Balance: Tk 70,681.50

Last 20 (only 8 exist): 8 transactions
[ERROR] n must be at least 1.
```

**Hints:** `account.getTransactions().stream().filter(t -> t.getType() == type).toList()`. Comparing enums with `==` is safe. For `lastN`, `list.subList(from, list.size())` with `from = Math.max(0, list.size() - n)`. For `search`, turn both the note and the keyword to lower case before `contains`.

> **বাংলায়:** কাস্টমার সাধারণত পুরো ইতিহাস দেখতে চায় না; জানতে চায় "শুধু আমার উত্তোলনগুলো দেখাও", "কত বেতন এসেছে?", "শেষ তিনটি লেনদেন কী ছিল?"। এই টুলগুলো বানাও। `StatementTools` হবে একটি **utility ক্লাস**: কনস্ট্রাক্টর `private` (কেউ এর অবজেক্ট বানাতে পারবে না), আর সব মেথড `static`। ধরন অনুযায়ী ফিল্টার, শেষ `n`টি লেনদেন, ধরন অনুযায়ী মোট অঙ্ক, নোটে কোনো শব্দ খোঁজা (বড়-ছোট হাতের অক্ষর উপেক্ষা করে), আর একটি মিনি স্টেটমেন্ট প্রিন্ট করার মেথড লেখো। `n` শূন্য বা ঋণাত্মক হলে, বা খোঁজার শব্দ খালি হলে `IllegalArgumentException` ছোড়ো।
>
> `Exercise2.java`-তে রবিনের অ্যাকাউন্টে ওপরের লেনদেনগুলো ক্রমানুসারে চালাও (মাঝে একবার মাসিক সুদ), তারপর সব ফলাফল প্রিন্ট করে আউটপুটের সাথে মিলিয়ে নাও। ইঙ্গিত: enum তুলনায় `==` নিরাপদ; `lastN`-এর জন্য `subList` আর `Math.max` কাজে লাগবে; আর `search`-এ নোট আর শব্দ দুটোকেই ছোট হাতের অক্ষরে রূপান্তর করে তারপর `contains` ব্যবহার করো।

---

## Exercise 3: Fund Transfer ⭐⭐ (Medium)

Customers want to send money from one account to another in the same bank. The golden rule of a transfer: **either both sides happen, or neither does.** Money must never disappear, and must never be created.

1. Create `TransferService` with a constructor `TransferService(Bank bank)` (refuse `null`) and a counter of completed transfers.
2. Write `void transfer(String fromNumber, String toNumber, double amount) throws InsufficientBalanceException`. Think carefully about the **order** of the steps:
   1. An amount that is zero, negative, `NaN` or `Infinity` → `IllegalArgumentException("Transfer amount must be greater than zero.")`.
   2. Find **both** accounts with `bank.findAccount(...)` **before** any money moves.
   3. If both numbers lead to the same account (e.g. `"ACC-1002"` and `" acc-1002 "`) → `IllegalArgumentException("Cannot transfer to the same account.")`.
   4. Withdraw from the sender with the note `"Transfer to ACC-…"`.
   5. Deposit into the receiver with the note `"Transfer from ACC-…"`, and count the transfer.
3. `int getCompletedTransfers()`.
4. In `Exercise3.java`, open Rahim (savings, Tk 5,000), Robin (savings, Tk 20,000) and Karim Traders (current, Tk 15,000). Print the balances and remember `bank.getTotalBalance()`. Then try these transfers, printing `[OK]` or the error for each:
   - ACC-1001 → ACC-1002, Tk 3,000
   - ACC-1001 → ACC-1002, Tk 1,500 (Rahim must keep Tk 1,000)
   - `acc-1003` → ACC-1001, Tk 20,000 (Karim uses his overdraft)
   - ACC-1002 → ACC-9999, Tk 1,000 (unknown receiver)
   - ACC-1002 → `" acc-1002 "`, Tk 500 (same account)
   - ACC-1002 → ACC-1001, Tk −100
5. Print the balances again, the total before and after, the number of completed transfers, and Rahim's statement.

Expected output:

```
ACC-1001  Savings  Rahim Uddin            Tk    5,000.00
ACC-1002  Savings  Sabbir Hossain Robin   Tk   20,000.00
ACC-1003  Current  Karim Traders          Tk   15,000.00
Transfer Tk 3,000.00 from ACC-1001 to ACC-1002: [OK]
Transfer Tk 1,500.00 from ACC-1001 to ACC-1002: [ERROR] Cannot withdraw Tk 1,500.00 from ACC-1001. Available to withdraw: Tk 1,000.00
Transfer Tk 20,000.00 from acc-1003 to ACC-1001: [OK]
Transfer Tk 1,000.00 from ACC-1002 to ACC-9999: [ERROR] No account found with number ACC-9999.
Transfer Tk 500.00 from ACC-1002 to acc-1002: [ERROR] Cannot transfer to the same account.
Transfer Tk -100.00 from ACC-1002 to ACC-1001: [ERROR] Transfer amount must be greater than zero.

ACC-1001  Savings  Rahim Uddin            Tk   22,000.00
ACC-1002  Savings  Sabbir Hossain Robin   Tk   23,000.00
ACC-1003  Current  Karim Traders          Tk   -5,000.00
Total before: Tk 40,000.00 | Total after: Tk 40,000.00
Completed transfers: 2

Statement of ACC-1001:
  T0001  DEPOSIT     Tk   5,000.00  balance Tk   5,000.00  Opening deposit
  T0004  WITHDRAWAL  Tk   3,000.00  balance Tk   2,000.00  Transfer to ACC-1002
  T0007  DEPOSIT     Tk  20,000.00  balance Tk  22,000.00  Transfer from ACC-1003
```

**Think about it:** what would go wrong if you deposited into the receiver **first** and withdrew from the sender second? And what if you found the receiver only **after** the withdrawal? Answer both in a comment.

> **বাংলায়:** কাস্টমাররা একই ব্যাংকের এক অ্যাকাউন্ট থেকে আরেক অ্যাকাউন্টে টাকা পাঠাতে চায়। ট্রান্সফারের সোনালি নিয়ম: **হয় দুই দিকই ঘটবে, নয়তো কোনোটাই না।** টাকা কখনো হারিয়ে যাবে না, আবার শূন্য থেকে তৈরিও হবে না। `TransferService` ক্লাসে `transfer()` মেথড লেখো, আর ধাপের **ক্রম** নিয়ে ভালো করে ভাবো: আগে অঙ্ক যাচাই, তারপর টাকা সরানোর **আগেই** দুটি অ্যাকাউন্ট খুঁজে বের করা, তারপর একই অ্যাকাউন্ট কিনা দেখা, তারপর প্রেরকের কাছ থেকে উত্তোলন, আর সবশেষে প্রাপকের অ্যাকাউন্টে জমা।
>
> `Exercise3.java`-তে তিনটি অ্যাকাউন্ট খুলে ওপরের ছয়টি ট্রান্সফার চেষ্টা করো। খেয়াল করো, ব্যর্থ ট্রান্সফারের পরে কোনো ব্যালেন্স বদলায়নি, আর ব্যাংকের মোট টাকা আগে-পরে একই (Tk 40,000)। শেষে ভেবে দেখো: আগে প্রাপকের অ্যাকাউন্টে জমা দিয়ে পরে প্রেরকের কাছ থেকে তুললে কী সমস্যা হতো? আর উত্তোলনের **পরে** প্রাপককে খুঁজলে কী হতো? দুটোর উত্তরই কমেন্টে লেখো।

---

## Exercise 4: ATM with a Daily Limit ⭐⭐ (Medium)

An ATM has its own rules on top of the account's rules: it only gives out Tk 500 and Tk 1,000 notes, and each account may take at most Tk 20,000 a day from it (made-up numbers). Build an ATM, with a **custom checked exception** for the daily limit.

1. Create `DailyLimitExceededException extends Exception` with the account number, the requested amount and `getRemainingToday()`. Message:
   `Daily ATM limit for ACC-1001: asked for Tk 15,000.00, only Tk 12,500.00 left today.`
2. Create `AtmMachine` with:
   - constants `DAILY_LIMIT = 20000.0` and `NOTE_SIZE = 500`;
   - a constructor `AtmMachine(String location, Bank bank)` (refuse a blank location and a `null` bank);
   - a `HashMap<String, Double>` that remembers how much each account has taken **today**;
   - `void withdraw(String accountNumber, double amount) throws InsufficientBalanceException, DailyLimitExceededException`, in this order:
     1. the amount must be positive and a multiple of 500, otherwise `IllegalArgumentException` (hint: `amount % NOTE_SIZE != 0`);
     2. find the account; use **its** number (`account.getAccountNumber()`) as the map key, so `acc-1001` and `ACC-1001` share one limit;
     3. if the amount is more than what is left today → `DailyLimitExceededException`;
     4. call `account.withdraw(amount, "ATM withdrawal (" + location + ")")`;
     5. only **after** that succeeds, add the amount to today's total.
   - `double getRemainingToday(String accountNumber)`, `void startNewDay()` (clears the map and counts the day), `int getDay()`, `String getLocation()`.
3. In `Exercise4.java`, open savings accounts for Robin (Tk 50,000) and Rahim (Tk 5,000), create an ATM in `"Dhanmondi"`, and write a helper `tryWithdraw(atm, number, amount)` with **one `catch` block per kind of problem**, printing `[LIMIT]`, `[BALANCE]` or `[ERROR]`. Then:
   - Day 1: Robin 7,500; Robin 1,250; `acc-1001` 15,000; Robin 12,500; Rahim 4,500; `ACC-7777` 1,000; then print how much Rahim can still take today.
   - Day 2: Robin 5,000.
   - Print Robin's statement.

Expected output:

```
=== Day 1 at the Dhanmondi ATM ===
ACC-1001 wants Tk 7,500.00: [OK] Left today: Tk 12,500.00
ACC-1001 wants Tk 1,250.00: [ERROR] This ATM gives Tk 500 and Tk 1,000 notes only. Enter a multiple of 500.
acc-1001 wants Tk 15,000.00: [LIMIT] Daily ATM limit for ACC-1001: asked for Tk 15,000.00, only Tk 12,500.00 left today.
ACC-1001 wants Tk 12,500.00: [OK] Left today: Tk 0.00
ACC-1002 wants Tk 4,500.00: [BALANCE] Cannot withdraw Tk 4,500.00 from ACC-1002. Available to withdraw: Tk 4,000.00
ACC-7777 wants Tk 1,000.00: [ERROR] No account found with number ACC-7777.
Rahim can still take Tk 20,000.00 today (the failed try did not count).

=== Day 2 ===
ACC-1001 wants Tk 5,000.00: [OK] Left today: Tk 15,000.00

Statement of ACC-1001:
  T0001  DEPOSIT     Tk  50,000.00  balance Tk  50,000.00  Opening deposit
  T0003  WITHDRAWAL  Tk   7,500.00  balance Tk  42,500.00  ATM withdrawal (Dhanmondi)
  T0004  WITHDRAWAL  Tk  12,500.00  balance Tk  30,000.00  ATM withdrawal (Dhanmondi)
  T0005  WITHDRAWAL  Tk   5,000.00  balance Tk  25,000.00  ATM withdrawal (Dhanmondi)
```

**Hints:** `map.getOrDefault(key, 0.0)` returns `0.0` for an account that hasn't used the ATM yet. Put the two checked exceptions' `catch` blocks **before** `catch (IllegalArgumentException e)`.

> **বাংলায়:** ATM-এর নিজের কিছু নিয়ম আছে, অ্যাকাউন্টের নিয়মের ওপরে: এটা শুধু Tk 500 আর Tk 1,000-এর নোট দেয়, আর প্রতিটি অ্যাকাউন্ট দিনে সর্বোচ্চ Tk 20,000 তুলতে পারে (সংখ্যাগুলো বানানো)। দৈনিক সীমার জন্য একটি **নিজের checked exception** `DailyLimitExceededException` বানাও, আর `AtmMachine` ক্লাসে একটি `HashMap` রাখো, যেখানে প্রতিটি অ্যাকাউন্ট **আজ** কত তুলেছে তা থাকবে। `withdraw()`-এর ধাপগুলো এই ক্রমে: অঙ্ক 500-এর গুণিতক কিনা যাচাই, অ্যাকাউন্ট খোঁজা (map-এর key হবে অ্যাকাউন্টের নিজের নম্বর, যাতে `acc-1001` আর `ACC-1001` একই সীমা শেয়ার করে), দৈনিক সীমা যাচাই, অ্যাকাউন্ট থেকে উত্তোলন, আর উত্তোলন **সফল হওয়ার পরেই** আজকের হিসাবে যোগ করা।
>
> `Exercise4.java`-তে প্রতিটি সমস্যার জন্য **আলাদা `catch` ব্লক** দিয়ে একটি helper মেথড লেখো, তারপর ওপরের দুই দিনের ঘটনাগুলো চালাও। খেয়াল করো, রহিমের ব্যর্থ উত্তোলন তার দৈনিক সীমা থেকে কিছুই কাটেনি, আর নতুন দিনে রবিন আবার পুরো সীমা ফিরে পেয়েছে। ইঙ্গিত: `getOrDefault(key, 0.0)` নতুন অ্যাকাউন্টের জন্য `0.0` দেয়; আর দুটি checked exception-এর `catch` ব্লক `IllegalArgumentException`-এর **আগে** রাখো।

---

## Exercise 5: Fixed Deposit Account ⭐⭐⭐ (Challenging)

A **fixed deposit (FD)** locks your money for a fixed term in return for a higher interest rate. If you need the money before the term ends, you may "break" the FD, but you lose the interest. Build it so that the **existing** `Bank.addMonthlyInterestToAll()` and `Account.withdraw()` handle it without a single change.

1. Create `FixedDepositAccount` that **extends** `Account` **and implements** `InterestBearing`.
2. Constants: `MINIMUM_DEPOSIT = 10000.0`, `ANNUAL_INTEREST_RATE = 0.09` (9%, made up).
3. Fields: `termMonths` (final), `monthsHeld`, `interestEarned`, `brokenEarly`.
4. Constructor: `FixedDepositAccount(String holderName, double deposit, int termMonths)`. The term must be 3, 6 or 12, otherwise `IllegalArgumentException("Term must be 3, 6 or 12 months.")`. **Extra challenge:** a refused FD must not use up an account number, so the term must be checked **before** `Account`'s constructor runs. (Hint: `super(...)` must be the first statement, but the expressions **inside** its parentheses run before it. A `private static` method can check the term and return the minimum deposit.)
5. `getAccountType()` returns `"Fixed"`. `getAvailableToWithdraw()` returns 0 while the FD is locked, and the whole balance once it has matured or been broken.
6. `addMonthlyInterest()`: if the FD has matured or been broken, return 0. Otherwise count one more month, add balance × 9% ÷ 12 (rounded to paisa) with the inherited `addInterest()`, add it to `interestEarned` and return it.
7. `isMatured()` (months held ≥ term), `getMonthsLeft()`, `getTermMonths()`, `getInterestEarned()`.
8. `double breakEarly()`: closes the FD before maturity and returns what the customer receives. Throw `IllegalStateException` if it has already matured (then there's no penalty, just withdraw) or was already broken. Otherwise unlock it, withdraw the interest earned with the note `"Penalty: interest lost"`, then withdraw the rest with `"FD broken early"`. `withdraw()` declares a checked exception that **can't** happen here: handle it inside the method so that callers of `breakEarly()` don't need a `try`/`catch`.
9. In `Exercise5.java`:
   1. Open Rahim's savings account (Tk 20,000) through the bank, then add an FD for Sabbir Hossain Robin (Tk 100,000, 3 months) and one for Karim Traders (Tk 50,000, 6 months) with `addAccount`.
   2. Show that an FD of Tk 5,000, and an FD with a 5-month term, are refused, and that `Account.getTotalAccountsOpened()` is still 3.
   3. Try `bank.withdraw("ACC-1002", 1000)`: it must fail, because the money is locked.
   4. Run `bank.addMonthlyInterestToAll()` four times; after each run, print what the bank paid and how many months Robin's FD has left.
   5. Robin's FD has matured: withdraw the whole balance with the **normal** `withdraw()`.
   6. Karim breaks his FD early.
   7. Try to break Robin's (matured) FD: must be refused.
   8. Print Karim's statement and the list of all accounts.

Expected output:

```
[ERROR] Opening deposit must be at least Tk 10,000.00.
[ERROR] Term must be 3, 6 or 12 months.
Accounts opened: 3 (the refused FDs did not use up a number)
[ERROR] Cannot withdraw Tk 1,000.00 from ACC-1002. Available to withdraw: Tk 0.00

Month 1: bank paid Tk 1,225.00 | Robin's FD: 2 month(s) left, matured: false
Month 2: bank paid Tk 1,233.94 | Robin's FD: 1 month(s) left, matured: false
Month 3: bank paid Tk 1,242.94 | Robin's FD: 0 month(s) left, matured: true
Month 4: bank paid Tk 485.01 | Robin's FD: 0 month(s) left, matured: true

[OK] Robin collected Tk 102,266.92 (interest earned: Tk 2,266.92)
Karim breaks his FD early. Interest he loses: Tk 1,516.96
[OK] Karim received Tk 50,000.00
[ERROR] ACC-1002 has already matured. Withdraw normally: there is no penalty.

Statement of ACC-1003 (Karim's FD):
  T0003  DEPOSIT     Tk  50,000.00  balance Tk  50,000.00  Opening deposit
  T0006  INTEREST    Tk     375.00  balance Tk  50,375.00  Monthly interest
  T0009  INTEREST    Tk     377.81  balance Tk  50,752.81  Monthly interest
  T0012  INTEREST    Tk     380.65  balance Tk  51,133.46  Monthly interest
  T0014  INTEREST    Tk     383.50  balance Tk  51,516.96  Monthly interest
  T0016  WITHDRAWAL  Tk   1,516.96  balance Tk  50,000.00  Penalty: interest lost
  T0017  WITHDRAWAL  Tk  50,000.00  balance Tk       0.00  FD broken early

ACC-1001  Savings  Rahim Uddin            Tk   20,403.01
ACC-1002  Fixed    Sabbir Hossain Robin   Tk        0.00
ACC-1003  Fixed    Karim Traders          Tk        0.00
```

**Check the numbers:** in month 1 the bank pays Rahim 20,000 × 6% ÷ 12 = 100, Robin 100,000 × 9% ÷ 12 = 750, and Karim 50,000 × 9% ÷ 12 = 375, total 1,225. In month 4 Robin's FD has matured and earns nothing, so the total drops.

**Think about it:** `Account.deposit()` is `final`, so your FD can't stop someone from depositing more money into it after it opens. If you were allowed to change `Account` (Option A), how would you let a subclass refuse deposits, without letting it skip the checks in `deposit()`? Answer in a comment.

> **বাংলায়:** **ফিক্সড ডিপোজিট (FD)**-তে বেশি সুদের বিনিময়ে টাকা একটি নির্দিষ্ট মেয়াদের জন্য আটকে রাখা হয়। মেয়াদ শেষের আগে টাকা লাগলে FD "ভাঙা" যায়, কিন্তু তখন পুরো সুদ হারাতে হয়। এমনভাবে বানাও যাতে **বিদ্যমান** `Bank.addMonthlyInterestToAll()` আর `Account.withdraw()` একটুও না বদলে এটা সামলাতে পারে। `FixedDepositAccount` একই সাথে `Account` extend করবে আর `InterestBearing` implement করবে। মেয়াদ হবে ৩, ৬ বা ১২ মাস; বাড়তি চ্যালেঞ্জ: বাতিল হওয়া FD যেন কোনো অ্যাকাউন্ট নম্বর খরচ না করে, তাই মেয়াদ যাচাই করতে হবে `Account`-এর কনস্ট্রাক্টর চলার **আগেই** (ইঙ্গিত: `super(...)`-এর বন্ধনীর **ভেতরের** expression আগে চলে, সেখানে একটি `private static` মেথড ডাকতে পারো)।
>
> মেয়াদ শেষ না হওয়া পর্যন্ত `getAvailableToWithdraw()` 0 ফেরত দেবে, মেয়াদ শেষ হলে বা ভাঙা হলে পুরো ব্যালেন্স। প্রতি মাসে সুদ যোগ হবে, কিন্তু মেয়াদ শেষ হলে বা ভাঙা হলে আর নয়। `breakEarly()` অর্জিত সুদটা জরিমানা হিসেবে কেটে বাকি টাকা ফেরত দেবে; `withdraw()` এমন একটি checked exception ঘোষণা করে যা এখানে ঘটতেই পারে না, সেটা মেথডের ভেতরেই সামলাও, যাতে caller-কে `try`/`catch` লিখতে না হয়। `Exercise5.java`-তে ওপরের আটটি ধাপ চালিয়ে আউটপুট মিলিয়ে নাও। শেষে ভেবে দেখো: `Account.deposit()` `final` বলে FD খোলার পরেও কেউ তাতে টাকা জমা দিতে পারে; `Account` বদলানোর অনুমতি থাকলে (Option A) কীভাবে subclass-কে জমা আটকানোর সুযোগ দিতে, অথচ `deposit()`-এর যাচাই বাদ দেওয়ার সুযোগ না দিয়ে? উত্তর কমেন্টে লেখো।
