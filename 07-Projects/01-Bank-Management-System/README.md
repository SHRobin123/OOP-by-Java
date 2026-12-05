# 01 · Bank Management System

**Roadmap:** (06-Design-Patterns) 04-Observer → **01-Bank-Management-System** → 02-Student-Management-System → 03-E-Commerce-Cart

**Files in this folder**

| File | What it is / what to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `TransactionType.java` | Enum: the three kinds of transaction (deposit, withdrawal, interest) |
| `Transaction.java` | One entry in an account's history; immutable (it can never change) |
| `InsufficientBalanceException.java` | Custom checked exception: a withdrawal asks for too much |
| `InterestBearing.java` | Interface: the contract for accounts that earn interest |
| `Account.java` | Abstract parent of every account: number, holder, balance, history |
| `SavingsAccount.java` | Earns 6% interest a year, must keep Tk 1,000 minimum balance |
| `CurrentAccount.java` | Business account with an overdraft limit, no interest |
| `Bank.java` | The service class: opens, finds and manages all accounts; reports |
| `Main.java` | Scripted demo of every feature (no input needed) |
| `Practice.java` | Interactive menu: run your own bank in the console |
| `Exercises.md` | 5 feature extensions for you to build |
| `Solutions.md` | Complete solutions (try the exercises first!) |

---

## 1. Why build this project?

Think about what happens when you use a bank account. You open it with a first deposit and get an account number. Your salary comes in, you take cash from an ATM, and every month a savings account earns a little interest. The bank must **never** lose a taka, **never** let you take out money you aren't allowed to take, and must be able to show you a statement of every transaction, months later.

A bank is the classic first OOP project because the real world already thinks in objects: an **account** has data (number, holder, balance) and behaviour (deposit, withdraw). There are **different kinds** of accounts with different rules (savings vs current), which is exactly what inheritance and polymorphism are for. And there are **rules that must not be broken** (minimum balance, overdraft limit), which is what encapsulation and exceptions are for. In this one project you use classes and constructors, the four pillars, `static` and `final`, interfaces, an enum, custom exceptions, collections, and a little lambda and stream code.

> **বাংলায়:** একটু ভাবো, ব্যাংক অ্যাকাউন্ট ব্যবহার করলে কী কী ঘটে। প্রথম জমা দিয়ে অ্যাকাউন্ট খোলো, একটি অ্যাকাউন্ট নম্বর পাও। বেতন জমা হয়, ATM থেকে টাকা তোলো, আর সেভিংস অ্যাকাউন্টে প্রতি মাসে অল্প কিছু সুদ যোগ হয়। ব্যাংককে **কখনো** এক টাকাও হারালে চলবে না, যতটুকু তোলার অনুমতি নেই তার বেশি **কখনো** তুলতে দেওয়া যাবে না, আর কয়েক মাস পরেও প্রতিটি লেনদেনের একটি স্টেটমেন্ট দেখাতে পারতে হবে।
>
> প্রথম OOP প্রজেক্ট হিসেবে ব্যাংক সবচেয়ে জনপ্রিয়, কারণ বাস্তব জগৎ নিজেই এখানে অবজেক্ট দিয়ে ভাবে: একটি **অ্যাকাউন্টের** ডেটা আছে (নম্বর, মালিক, ব্যালেন্স) আর আচরণ আছে (জমা, উত্তোলন)। অ্যাকাউন্টের **বিভিন্ন ধরন** আছে, প্রত্যেকের নিয়ম আলাদা (সেভিংস বনাম কারেন্ট); inheritance আর polymorphism ঠিক এই কাজের জন্যই। আর আছে **কিছু নিয়ম যা ভাঙা যাবে না** (ন্যূনতম ব্যালেন্স, ওভারড্রাফটের সীমা); encapsulation আর exception এই কাজের জন্য। এই একটি প্রজেক্টেই তুমি ক্লাস, কনস্ট্রাক্টর, চারটি pillar, `static` আর `final`, interface, enum, নিজের বানানো exception, collection, আর কিছু lambda ও stream ব্যবহার করবে।

---

## 2. What it does: features

- **Two account types:** a **savings** account (needs Tk 1,000 to open, must always keep Tk 1,000, earns 6% interest a year) and a **current** account (no minimum, earns no interest, but has an **overdraft**: the balance may go below zero, down to a limit).
- **Automatic account numbers:** `ACC-1001`, `ACC-1002`, … from a `static` counter. A rejected account (bad name, too small a deposit) does **not** use up a number.
- **Deposits and withdrawals:** with or without a note ("Salary for November", "ATM withdrawal"). Zero, negative, `NaN` and `Infinity` amounts are refused.
- **Withdrawal rules:** a savings account refuses to drop below its minimum balance; a current account refuses to go past its overdraft limit. A refused withdrawal throws `InsufficientBalanceException`, which says how much **could** be withdrawn and how much was missing, and the balance stays exactly as it was.
- **Overdraft limit:** default Tk 10,000; the bank can change it (Tk 0 to Tk 100,000) through a validating setter.
- **Monthly interest:** one call pays a month of interest to **every** account that earns it, and returns the total the bank paid.
- **Statement:** every deposit, withdrawal and interest payment is recorded as a `Transaction` (`T0001`, `T0002`, …) with the balance after it. The history is read-only.
- **Reports:** all accounts, sorted by balance or by holder name, number of accounts per type, total money held by the bank.
- **Two programs:** `Main.java` runs a fixed demo; `Practice.java` is a menu where you type the commands.

> **বাংলায়:** এখানে দুই ধরনের অ্যাকাউন্ট আছে। **সেভিংস** অ্যাকাউন্ট খুলতে কমপক্ষে Tk 1,000 লাগে, সবসময় Tk 1,000 রেখে দিতে হয়, আর বছরে 6% সুদ পাওয়া যায়। **কারেন্ট** অ্যাকাউন্টে কোনো ন্যূনতম ব্যালেন্স নেই, সুদও নেই, কিন্তু **ওভারড্রাফট** আছে: ব্যালেন্স শূন্যের নিচে, একটি নির্দিষ্ট সীমা পর্যন্ত, নামতে পারে। অ্যাকাউন্ট নম্বর নিজে থেকে তৈরি হয় (`ACC-1001`, `ACC-1002` …) একটি `static` কাউন্টার দিয়ে; আর কোনো অ্যাকাউন্ট বাতিল হলে (খালি নাম বা কম জমা) সেটা কোনো নম্বর "খরচ" করে না।
>
> জমা আর উত্তোলন নোটসহ বা নোট ছাড়া করা যায়; শূন্য, ঋণাত্মক, `NaN` বা `Infinity` অঙ্ক বাতিল হয়। সেভিংস অ্যাকাউন্ট ন্যূনতম ব্যালেন্সের নিচে নামতে দেয় না, কারেন্ট অ্যাকাউন্ট ওভারড্রাফটের সীমা পার হতে দেয় না। উত্তোলন বাতিল হলে `InsufficientBalanceException` ছোড়া হয়, যেটা বলে দেয় সর্বোচ্চ কত তোলা যেত আর কত কম পড়েছে; ব্যালেন্স একটুও বদলায় না। এক কলেই সুদ পাওয়ার যোগ্য **সব** অ্যাকাউন্টে এক মাসের সুদ যোগ হয়। প্রতিটি জমা, উত্তোলন আর সুদ একটি `Transaction` হিসেবে রেকর্ড হয়, সাথে লেনদেনের পরের ব্যালেন্সও; এই ইতিহাস শুধু পড়া যায়, বদলানো যায় না। এছাড়া ব্যালেন্স বা নাম অনুযায়ী সাজানো তালিকা, ধরন অনুযায়ী অ্যাকাউন্টের সংখ্যা আর ব্যাংকে মোট কত টাকা আছে, সেই রিপোর্টও আছে।

---

## 3. OOP concepts → where they are used

| OOP concept | Where it's used (class / method) | Why here |
|---|---|---|
| Class and object | `Bank`, `Account`, `Transaction` … ; `bank.openSavingsAccount("Rahim Uddin", 5000)` | Each real thing in a bank becomes a class; each real account is an object |
| Constructor + validation | `Account(...)`, `CurrentAccount(...)`, `Bank(String)` | An account is checked once, at birth, so a broken account can never exist |
| Encapsulation | `private double balance` with **no** `setBalance()`; only `deposit()` and `withdraw()` change it | Every change of money goes through a method that checks it and records a transaction |
| Inheritance | `SavingsAccount` and `CurrentAccount` **extend** `Account`; `super(holderName, openingDeposit, MINIMUM_BALANCE)` | The number, the balance, the history and deposit/withdraw are written **once**, in the parent |
| Abstraction | `abstract class Account` with `abstract getAvailableToWithdraw()` and `getAccountType()` | "An account" is an idea; only real kinds (savings, current) can be created |
| Polymorphism | `getAvailableToWithdraw()` inside `Account.withdraw()`; the loop in section 6 of `Main` | One `withdraw()` method obeys a different rule for each account type |
| Interface | `InterestBearing`, implemented only by `SavingsAccount` | "Earns interest" is a **capability**, not a kind of account: current accounts don't have it |
| Template method idea | `withdraw()` is `final` and fixes the steps; children only fill in the limit | Subclasses can't skip the checks or forget to record the transaction |
| `static` | `Account.nextAccountNumber`, `Transaction.nextId`, `Account.getTotalAccountsOpened()` | One counter shared by all objects, so no two accounts or transactions get the same number |
| `final` | `accountNumber`, `holderName`, every field of `Transaction`; `final` methods `deposit`, `withdraw`, `addInterest`; constants such as `MINIMUM_BALANCE` | Things that must never change can't be changed, not even by a subclass |
| `protected` | `Account(...)` constructor, `addInterest()` | Meant for subclasses only (see the note in section 9.2) |
| Method overloading | `deposit(double)` / `deposit(double, String)`; `withdraw(double)` / `withdraw(double, String)` | The same action, with or without a note |
| Method overriding | `@Override getAvailableToWithdraw()`, `getAccountType()`, `toString()` | Each class gives its own answer to the same question |
| Enum | `TransactionType` (`DEPOSIT`, `WITHDRAWAL`, `INTEREST`) | A fixed list of kinds: a typo becomes a compile error |
| Immutable object | `Transaction`: all fields `final`, no setters | History must never be rewritten |
| String formatting | `String.format("T%04d", …)`, `"%-9s %-8s %-22s Tk %,11.2f"`, `trim().toUpperCase()` | Neat tables, ids like `T0007`, and user input like `" acc-1001 "` cleaned up |
| Custom checked exception | `InsufficientBalanceException` with `getShortfall()` | A refused withdrawal is a normal business event the caller **must** handle |
| Unchecked exceptions | `IllegalArgumentException` (bad values), `UnsupportedOperationException` (read-only history) | Programming or typing mistakes, caught where it makes sense |
| Collections | `ArrayList<Transaction>` in `Account`, `LinkedHashMap<String, Account>` in `Bank` | A growing history; fast lookup by account number in a predictable order |
| Generics | `List<Transaction>`, `Map<String, Account>`, `List<Account>` | The compiler knows what is inside each collection: no casts |
| Lambdas and streams | `Bank.getTotalBalance()`, `countByType()`, `getAccountsSortedByName()` | Add up, count and sort in one readable chain |
| Comparator + method reference | `Comparator.comparingDouble(Account::getBalance).reversed()` | Sort by any field, in any direction, without changing `Account` |
| Pattern matching `instanceof` | `account instanceof InterestBearing saver` in `Bank`; `account instanceof CurrentAccount current` in `Practice` | Test the type and get a typed variable in one step |
| Composition (has-a) | `Bank` has `Account`s; `Account` has `Transaction`s; `Transaction` has a `TransactionType` | Objects are built from other objects |

> **বাংলায়:** এই টেবিলটা পুরো প্রজেক্টের "মানচিত্র": রোডম্যাপের কোন ধারণা কোথায় আর কেন ব্যবহার হয়েছে, এক নজরে দেখে নাও। কয়েকটি মূল কথা: **Encapsulation**-এর কারণে `balance` বদলানোর একমাত্র পথ `deposit()` আর `withdraw()`; কোনো `setBalance()` নেই, তাই প্রতিটি টাকার পরিবর্তন যাচাই হয় আর লেনদেন হিসেবে রেকর্ড হয়। **Inheritance**-এর ফলে নম্বর, ব্যালেন্স, ইতিহাস আর জমা-উত্তোলনের কোড parent `Account`-এ **একবারই** লেখা। **Abstraction** মানে "অ্যাকাউন্ট" একটি ধারণা মাত্র; শুধু আসল ধরনগুলোর (সেভিংস, কারেন্ট) অবজেক্ট বানানো যায়। **Polymorphism**-এর কারণে একটিমাত্র `withdraw()` মেথড প্রতিটি ধরনের জন্য আলাদা নিয়ম মানে।
>
> **Interface** `InterestBearing` একটি "ক্ষমতা" বোঝায়, অ্যাকাউন্টের ধরন নয়: সেভিংস অ্যাকাউন্টের এই ক্ষমতা আছে, কারেন্টের নেই। `static` কাউন্টার সব অবজেক্টের মধ্যে একটাই, তাই দুটি অ্যাকাউন্ট বা দুটি লেনদেন কখনো একই নম্বর পায় না। যা কখনো বদলানো উচিত নয়, তা `final`। আর `Transaction` একটি **immutable** অবজেক্ট: সব field `final`, কোনো setter নেই, কারণ ইতিহাস কখনো নতুন করে লেখা যায় না।

---

## 4. Class diagram

```
Legend:  A ◆──> B   A has B (B is a part of A)
         P ◁── C    C extends P (solid line)
         I ◁┄┄ C    C implements interface I (dotted line)

 ┌─────────────────────────────────────┐
 │ Bank                                │
 ├─────────────────────────────────────┤
 │ - bankName: String                  │
 │ - accounts: Map<String, Account>    │
 ├─────────────────────────────────────┤
 │ + addAccount(Account)               │
 │ + openSavingsAccount(name, deposit) │
 │ + openCurrentAccount(name, deposit) │
 │ + findAccount(String): Account      │
 │ + deposit(String, double)           │
 │ + withdraw(String, double)          │
 │ + addMonthlyInterestToAll(): double │
 │ + getAccountsSortedByBalance/Name() │
 │ + getTotalBalance(), countByType()  │
 └──────────────────┬──────────────────┘
                    ◆ accounts
                    v
 ┌─────────────────────────────────────┐              ┌─────────────────────────────────┐
 │ «abstract» Account                  │ transactions │ Transaction        (immutable)  │
 ├─────────────────────────────────────┤◆───────────> ├─────────────────────────────────┤
 │ - nextAccountNumber: int   static   │              │ - nextId: int          static   │
 │ - accountNumber, holderName  final  │              │ - transactionId, type, amount,  │
 │ - balance: double                   │              │   balanceAfter, note    final   │
 │ - transactions: List<Transaction>   │              │ + getters only, toString()      │
 ├─────────────────────────────────────┤              └────────────────┬────────────────┘
 │ # Account(name, deposit, minimum)   │                               ◆ type
 │ + deposit(amount [, note])   final  │                               v
 │ + withdraw(amount [, note])  final  │              ┌─────────────────────────────────┐
 │ # addInterest(amount)        final  │              │ «enum» TransactionType          │
 │ + getAvailableToWithdraw() abstract │              │ DEPOSIT, WITHDRAWAL, INTEREST   │
 │ + getAccountType()         abstract │              └─────────────────────────────────┘
 │ + getTransactions(): read-only List │
 │ + getTotalAccountsOpened()   static │
 └─────────────────────────────────────┘
              ▲                        ▲
              │                        │
 ┌────────────┴─────────────────┐  ┌───┴──────────────────────────┐
 │ SavingsAccount               │  │ CurrentAccount               │
 ├──────────────────────────────┤  ├──────────────────────────────┤
 │ MINIMUM_BALANCE = 1000       │  │ - overdraftLimit: double     │
 │ ANNUAL_INTEREST_RATE = 0.06  │  │ + get/setOverdraftLimit()    │
 │ + addMonthlyInterest()       │  │ + isOverdrawn(): boolean     │
 └────────────┬─────────────────┘  └──────────────────────────────┘
              ┆
              ┆ implements
              ▼
 ┌────────────────────────────────────┐
 │ «interface» InterestBearing        │
 │ + getAnnualInterestRate(): double  │
 │ + addMonthlyInterest(): double     │
 └────────────────────────────────────┘

 Exception (extends java.lang.Exception, so it is CHECKED):
   InsufficientBalanceException   thrown by Account.withdraw() (and so by Bank.withdraw())
```

Read it from the top: the `Bank` owns all the accounts in a map (account number → account). Every account is an `Account`, but you can only create its two children. Each account owns its list of `Transaction`s, and each transaction has a `TransactionType`. `SavingsAccount` also signs the `InterestBearing` contract; `CurrentAccount` does not, so the bank's interest loop simply skips it.

> **বাংলায়:** ডায়াগ্রামটা ওপর থেকে পড়ো: `Bank`-এর কাছে সব অ্যাকাউন্ট একটি map-এ থাকে (অ্যাকাউন্ট নম্বর → অ্যাকাউন্ট)। প্রতিটি অ্যাকাউন্টই একটি `Account`, কিন্তু অবজেক্ট বানানো যায় শুধু তার দুটি child-এর। প্রতিটি অ্যাকাউন্টের নিজের `Transaction`-এর তালিকা আছে, আর প্রতিটি লেনদেনের একটি `TransactionType` আছে। `SavingsAccount` এর পাশাপাশি `InterestBearing` চুক্তিতেও সই করেছে (ডটেড লাইন); `CurrentAccount` করেনি, তাই ব্যাংকের সুদ দেওয়ার loop তাকে এড়িয়ে যায়। নিচে দেখো, একমাত্র নিজস্ব exception `InsufficientBalanceException` সরাসরি `Exception` থেকে আসে, তাই এটা checked।

---

## 5. File-by-file walkthrough

Open each file next to this section. Only the most important lines are shown here; the files themselves are fully commented. The order below goes from the smallest building blocks up to `Bank`, `Main` and `Practice`.

> **বাংলায়:** এই অংশ পড়ার সময় পাশে ফাইলগুলো খুলে রাখো। এখানে শুধু সবচেয়ে গুরুত্বপূর্ণ লাইনগুলো দেখানো হয়েছে; ফাইলগুলোর ভেতরে প্রতিটি অংশে কমেন্ট আছে। ক্রমটা সবচেয়ে ছোট অংশ থেকে শুরু করে ধাপে ধাপে `Bank`, `Main` আর `Practice` পর্যন্ত গেছে।

### 5.1 `TransactionType.java`

```java
public enum TransactionType {
    DEPOSIT,      // money comes in (cash, salary, opening deposit)
    WITHDRAWAL,   // money goes out
    INTEREST      // money the bank adds to a savings account
}
```

An **enum** is a type with a fixed set of values. A transaction can only be one of these three. If the type were a `String`, nothing would stop someone from writing `"Withdrawl"` or `"deposit "`, and the statement code would quietly break. With an enum, `TransactionType.DEPOSITT` simply does not compile. Enum values also print nicely: `System.out.println(TransactionType.DEPOSIT)` prints `DEPOSIT`, which is what you see in the statements.

> **বাংলায়:** **Enum** হলো এমন একটি টাইপ, যার মানগুলো আগে থেকেই নির্দিষ্ট। একটি লেনদেন শুধু এই তিনটির একটি হতে পারে। টাইপটা যদি `String` হতো, কেউ ভুল করে `"Withdrawl"` বা `"deposit "` লিখে ফেললেও কেউ আটকাত না, আর স্টেটমেন্টের কোড চুপচাপ ভুল কাজ করত। Enum হলে `TransactionType.DEPOSITT` লিখলে কোড কম্পাইলই হয় না। Enum-এর মান প্রিন্টও সুন্দরভাবে হয়: `TransactionType.DEPOSIT` প্রিন্ট করলে `DEPOSIT` আসে, স্টেটমেন্টে ঠিক এটাই দেখা যায়।

### 5.2 `Transaction.java`

A transaction is a **record of something that already happened**, so it must never change.

```java
private static int nextId = 1;

private final String transactionId;
private final TransactionType type;
private final double amount;
private final double balanceAfter;   // the balance right after this transaction
private final String note;           // e.g. "Opening deposit", "ATM withdrawal"

public Transaction(TransactionType type, double amount, double balanceAfter, String note) {
    this.transactionId = String.format("T%04d", nextId);   // 1 -> "T0001"
    nextId++;
    ...
}
```

Every field is `final` and there are only getters, no setters. An object that cannot change after it is built is called **immutable**. That is exactly what you want for history: nobody can secretly turn a Tk 3,000 withdrawal into a Tk 300 one.

`nextId` is `static`: there is **one** counter for the whole class, shared by every transaction of every account. `String.format("T%04d", 7)` means "an integer, at least 4 digits wide, padded with zeros", so 7 becomes `T0007`. Because the counter is shared, one account's statement can show `T0001, T0004, T0006`: the missing numbers belong to other accounts, just like reference numbers in a real bank.

`toString()` builds one statement line with `%-10s` (text, left-aligned in 10 characters) and `%,10.2f` (a number with thousands separators and 2 decimals, 10 characters wide), so the columns line up.

> **বাংলায়:** একটি লেনদেন হলো **ইতিমধ্যে ঘটে যাওয়া কোনো ঘটনার রেকর্ড**, তাই এটা কখনো বদলানো উচিত নয়। প্রতিটি field `final`, আর শুধু getter আছে, কোনো setter নেই। তৈরি হওয়ার পর যে অবজেক্ট আর বদলায় না, তাকে বলে **immutable**। ইতিহাসের জন্য ঠিক এটাই দরকার: কেউ গোপনে Tk 3,000-এর উত্তোলনকে Tk 300 বানিয়ে ফেলতে পারবে না।
>
> `nextId` হলো `static`: পুরো ক্লাসের জন্য কাউন্টার **একটাই**, সব অ্যাকাউন্টের সব লেনদেন এটা শেয়ার করে। `String.format("T%04d", 7)` মানে "কমপক্ষে ৪ অঙ্কের একটি পূর্ণসংখ্যা, বাকি জায়গা শূন্য দিয়ে ভরাট", তাই 7 হয়ে যায় `T0007`। কাউন্টার শেয়ার করা বলে একটি অ্যাকাউন্টের স্টেটমেন্টে `T0001, T0004, T0006` দেখা যেতে পারে; মাঝের নম্বরগুলো অন্য অ্যাকাউন্টের, ঠিক আসল ব্যাংকের রেফারেন্স নম্বরের মতো। `toString()`-এ `%-10s` আর `%,10.2f` দিয়ে কলামগুলো সোজা লাইনে সাজানো হয়।

### 5.3 `InsufficientBalanceException.java`

```java
public class InsufficientBalanceException extends Exception {

    private final String accountNumber;
    private final double requestedAmount;
    private final double availableAmount;   // the most that could be withdrawn

    public InsufficientBalanceException(String accountNumber, double requestedAmount,
                                        double availableAmount) {
        super(String.format("Cannot withdraw Tk %,.2f from %s. Available to withdraw: Tk %,.2f",
                requestedAmount, accountNumber, availableAmount));
        ...
    }

    public double getShortfall() {
        return requestedAmount - availableAmount;
    }
}
```

`extends Exception` makes this a **checked** exception: the compiler forces every caller of `withdraw()` to either catch it or declare `throws InsufficientBalanceException`. A bank must have a plan for "not enough money"; it can't just forget about it. `super(message)` hands the message to the parent class, and `getMessage()` returns it later. The exception also carries **data**: `Main` uses `getShortfall()` to print "Short by Tk 500.00". (The `serialVersionUID` line only silences a compiler warning; you can ignore it.)

> **বাংলায়:** `extends Exception` লেখায় এটা একটি **checked** exception: যে কোড `withdraw()` ডাকে, কম্পাইলার তাকে বাধ্য করে হয় এটা catch করতে, নয়তো `throws InsufficientBalanceException` ঘোষণা করতে। "যথেষ্ট টাকা নেই" পরিস্থিতির জন্য ব্যাংকের একটা পরিকল্পনা থাকতেই হবে, এটা ভুলে যাওয়ার সুযোগ নেই। `super(message)` বার্তাটা parent ক্লাসকে দিয়ে দেয়, আর পরে `getMessage()` সেটা ফেরত দেয়। এই exception কিছু **তথ্যও** বহন করে: `Main` `getShortfall()` দিয়ে প্রিন্ট করে "Short by Tk 500.00"। `serialVersionUID` লাইনটা শুধু একটা compiler warning বন্ধ রাখে, এটা নিয়ে ভাবার দরকার নেই।

### 5.4 `InterestBearing.java`

```java
public interface InterestBearing {
    double getAnnualInterestRate();   // 0.06 means 6% per year
    double addMonthlyInterest();      // adds one month of interest, returns the amount
}
```

An **interface** is a contract: it says **what** a class must be able to do, not **how**. Any class that writes `implements InterestBearing` promises to have these two methods. Why not just put them in `Account`? Because a current account earns no interest, and it would be wrong to force it to have a method like `addMonthlyInterest()` that makes no sense for it. "Earns interest" is a **capability** that some accounts have, so it is an interface. Tomorrow a completely different class, say a `FixedDepositAccount` (Exercise 5), can sign the same contract, and the bank's interest loop will pay it automatically.

> **বাংলায়:** **Interface** হলো একটি চুক্তি: একটি ক্লাসকে **কী** করতে পারতে হবে সেটা বলে, **কীভাবে** করবে সেটা নয়। যে ক্লাস `implements InterestBearing` লেখে, সে কথা দেয় যে এই দুটি মেথড তার থাকবে। এগুলো সরাসরি `Account`-এ রাখা হলো না কেন? কারণ কারেন্ট অ্যাকাউন্টে কোনো সুদ নেই, আর তাকে `addMonthlyInterest()`-এর মতো অর্থহীন একটি মেথড রাখতে বাধ্য করা ভুল হতো। "সুদ পায়" হলো কিছু অ্যাকাউন্টের একটি **ক্ষমতা**, তাই এটা interface। কাল সম্পূর্ণ নতুন কোনো ক্লাস, যেমন `FixedDepositAccount` (Exercise 5), একই চুক্তিতে সই করলে ব্যাংকের সুদের loop তাকেও নিজে থেকেই সুদ দেবে।

### 5.5 `Account.java`: the heart of the project

`Account` is **abstract**: you can never write `new Account(...)`. It holds everything all accounts have in common and leaves exactly two decisions to its children.

**The static account-number generator**

```java
private static final int FIRST_ACCOUNT_NUMBER = 1001;
private static int nextAccountNumber = FIRST_ACCOUNT_NUMBER;

private static String generateAccountNumber() {
    String number = "ACC-" + nextAccountNumber;
    nextAccountNumber++;
    return number;
}

public static int getTotalAccountsOpened() {
    return nextAccountNumber - FIRST_ACCOUNT_NUMBER;
}
```

The counter belongs to the **class**, not to any one account, so every new account gets the next number and no two accounts can ever share one. `getTotalAccountsOpened()` is a `static` method, so you call it on the class: `Account.getTotalAccountsOpened()`.

**The fields**

```java
private final String accountNumber;   // final: never changes once given
private final String holderName;
private double balance;               // private: changes ONLY through the methods below
private final List<Transaction> transactions = new ArrayList<>();
```

There is a getter for `balance`, but **no setter**. The only ways to change the balance are `deposit()`, `withdraw()` and (for subclasses) `addInterest()`, and each of them checks the amount and records a `Transaction`. If there were a `setBalance()`, money could appear or disappear without any trace in the statement.

`transactions` is `final`, but the list can still grow. `final` only means the variable will always point to the **same** list object; it does not freeze the list's contents.

**The constructor: validate first, then take a number**

```java
protected Account(String holderName, double openingDeposit, double minimumOpeningDeposit) {
    // 1) Validate everything FIRST ...
    if (holderName == null || holderName.isBlank()) {
        throw new IllegalArgumentException("Holder name cannot be empty.");
    }
    if (!Double.isFinite(openingDeposit) || openingDeposit < minimumOpeningDeposit) {
        throw new IllegalArgumentException(String.format(
                "Opening deposit must be at least Tk %,.2f.", minimumOpeningDeposit));
    }
    // 2) ... and only then take a number
    this.holderName = holderName.trim();
    this.accountNumber = generateAccountNumber();

    // 3) The opening deposit is recorded like any other deposit.
    if (openingDeposit > 0) {
        deposit(openingDeposit, "Opening deposit");
    }
}
```

Three things to notice:

1. The constructor is `protected`: it is meant to be called only by subclasses, through `super(...)`. Each subclass passes **its own** minimum deposit (savings: 1,000; current: 0).
2. The **order** matters. If `generateAccountNumber()` ran first, a rejected account would still use up `ACC-1004`, and the next real account would get `ACC-1005`: a gap in the numbers. `Main` section 5 proves there is no gap.
3. The opening deposit goes through `deposit()`, so the very first line of every statement is "Opening deposit". Calling a method from a constructor is risky if a subclass could override it (the subclass's version would run before the subclass's own fields are set). Here `deposit()` is `final`, so that can't happen.

**Overloaded deposit and withdraw**

```java
public final void deposit(double amount) {
    deposit(amount, "Cash deposit");
}

public final void deposit(double amount, String note) {
    checkPositive(amount, "Deposit");
    balance += amount;
    transactions.add(new Transaction(TransactionType.DEPOSIT, amount, balance, note));
}
```

Two methods with the same name but different parameter lists: that's **overloading**. The short version simply calls the long one with a default note, so the real work is written only once. `withdraw` has the same two versions.

**`withdraw()`: one fixed recipe, one rule left open**

```java
public final void withdraw(double amount, String note) throws InsufficientBalanceException {
    checkPositive(amount, "Withdrawal");
    double available = getAvailableToWithdraw();   // polymorphism: each type answers differently
    if (amount > available) {
        throw new InsufficientBalanceException(accountNumber, amount, available);
    }
    balance -= amount;
    transactions.add(new Transaction(TransactionType.WITHDRAWAL, amount, balance, note));
}

public abstract double getAvailableToWithdraw();
public abstract String getAccountType();
```

This is the most important idea in the project. The **steps** of a withdrawal are the same for every account: check the amount, ask "how much may be taken?", refuse or subtract, record. So `withdraw()` is written once and made `final`: no subclass can skip the check or forget to record the transaction. The **only** thing that differs is the answer to "how much may be taken?", so that one question is an `abstract` method that each child must answer. This pattern (the parent fixes the recipe, the children fill in one step) is called the **template method** idea.

Look at the order inside `withdraw()`: the exception is thrown **before** `balance -= amount`. When Java throws, it leaves the method at once, so a refused withdrawal changes nothing.

**`addInterest()`: for subclasses only**

```java
protected final void addInterest(double amount) {
    if (amount < 0) {
        throw new IllegalArgumentException("Interest cannot be negative.");
    }
    if (amount == 0) {
        return;   // nothing to add, so no transaction is recorded
    }
    balance += amount;
    transactions.add(new Transaction(TransactionType.INTEREST, amount, balance, "Monthly interest"));
}
```

`balance` is private, so even `SavingsAccount` can't touch it directly. This `protected` method gives subclasses a controlled way to add interest, recorded as an `INTEREST` transaction.

**A read-only history**

```java
public List<Transaction> getTransactions() {
    return Collections.unmodifiableList(transactions);
}
```

If this method returned `transactions` itself, any code could call `getTransactions().clear()` and wipe the history. `Collections.unmodifiableList(...)` returns a **read-only view**: you can loop over it and read it, but `add()`, `remove()` or `clear()` throw `UnsupportedOperationException`. `Main` section 8 tries it.

`checkPositive()` is a `private static` helper: it is used only inside `Account` and needs no object. `!Double.isFinite(amount)` catches `NaN` and `Infinity`, which `Double.parseDouble("NaN")` will happily produce from user input.

> **বাংলায়:** `Account` হলো **abstract**: কখনো `new Account(...)` লেখা যায় না। সব অ্যাকাউন্টের যা কিছু একই, তা এখানে থাকে, আর মাত্র দুটি সিদ্ধান্ত child-দের হাতে ছেড়ে দেওয়া হয়েছে।
>
> **Static নম্বর তৈরি:** কাউন্টারটা কোনো একটি অ্যাকাউন্টের নয়, পুরো **ক্লাসের**; তাই প্রতিটি নতুন অ্যাকাউন্ট পরের নম্বরটা পায়, আর দুটি অ্যাকাউন্ট কখনো একই নম্বর পায় না। `getTotalAccountsOpened()` একটি `static` মেথড, তাই এটা ক্লাসের নাম দিয়ে ডাকা হয়।
>
> **Field:** `balance`-এর getter আছে, কিন্তু **কোনো setter নেই**। ব্যালেন্স বদলানোর একমাত্র পথ `deposit()`, `withdraw()` আর (subclass-এর জন্য) `addInterest()`, আর প্রত্যেকটি অঙ্ক যাচাই করে একটি `Transaction` রেকর্ড করে। `setBalance()` থাকলে স্টেটমেন্টে কোনো চিহ্ন ছাড়াই টাকা আসত বা হারিয়ে যেত। `transactions` লিস্ট `final` হলেও তাতে নতুন উপাদান যোগ করা যায়; `final` শুধু বোঝায় ভেরিয়েবলটা সবসময় **একই** লিস্ট অবজেক্টকে নির্দেশ করবে।
>
> **কনস্ট্রাক্টর:** এটা `protected`, অর্থাৎ শুধু subclass-গুলো `super(...)` দিয়ে এটা ডাকবে, আর প্রত্যেকে নিজের ন্যূনতম জমার অঙ্ক পাঠাবে। এখানে **ক্রমটা** গুরুত্বপূর্ণ: আগে সব যাচাই, তারপর নম্বর নেওয়া। উল্টো হলে বাতিল হওয়া অ্যাকাউন্টও একটি নম্বর খরচ করত, আর নম্বরের মাঝে ফাঁক তৈরি হতো। প্রথম জমাটাও `deposit()` দিয়ে যায়, তাই প্রতিটি স্টেটমেন্টের প্রথম লাইন "Opening deposit"। কনস্ট্রাক্টর থেকে এমন মেথড ডাকা ঝুঁকিপূর্ণ, যেটা subclass override করতে পারে; কিন্তু `deposit()` হলো `final`, তাই এখানে সেই ঝুঁকি নেই।
>
> **Overloading:** একই নামে দুটি `deposit` (আর দুটি `withdraw`), parameter-এর তালিকা আলাদা। ছোটটা শুধু একটি default নোট দিয়ে বড়টাকে ডাকে, তাই আসল কাজটা একবারই লেখা হয়।
>
> **`withdraw()`:** এটাই প্রজেক্টের সবচেয়ে গুরুত্বপূর্ণ ধারণা। উত্তোলনের **ধাপগুলো** সব অ্যাকাউন্টে একই: অঙ্ক যাচাই, "কত তোলা যাবে?" জিজ্ঞেস করা, বাতিল বা বিয়োগ করা, রেকর্ড করা। তাই `withdraw()` একবার লেখা হয়েছে এবং `final` করা হয়েছে: কোনো subclass যাচাই বাদ দিতে বা রেকর্ড করতে ভুলে যেতে পারবে না। আলাদা শুধু "কত তোলা যাবে?" প্রশ্নের উত্তর, তাই সেটা একটি `abstract` মেথড, যার উত্তর প্রতিটি child-কে দিতেই হবে। Parent রেসিপি ঠিক করে দেয়, child শুধু একটি ধাপ পূরণ করে; একে বলে **template method** ধারণা। খেয়াল করো, exception ছোড়া হয় `balance -= amount`-এর **আগে**, তাই বাতিল হওয়া উত্তোলন কিছুই বদলায় না।
>
> **`addInterest()`** একটি `protected` মেথড, যা subclass-কে নিয়ন্ত্রিতভাবে সুদ যোগ করার সুযোগ দেয়, কারণ `balance` private হওয়ায় `SavingsAccount`-ও সরাসরি সেটা ছুঁতে পারে না। **`getTransactions()`** আসল লিস্ট না দিয়ে একটি **read-only view** দেয়: পড়া যায়, কিন্তু `clear()` বা `add()` ডাকলে `UnsupportedOperationException` আসে। আর `checkPositive()`-এর `!Double.isFinite(amount)` অংশ `NaN` আর `Infinity` আটকায়, যা ইউজারের ইনপুট থেকে `Double.parseDouble("NaN")` দিয়ে সহজেই তৈরি হতে পারে।

### 5.6 `SavingsAccount.java`

```java
public class SavingsAccount extends Account implements InterestBearing {

    public static final double MINIMUM_BALANCE = 1000.0;
    public static final double ANNUAL_INTEREST_RATE = 0.06;   // 6% per year

    public SavingsAccount(String holderName, double openingDeposit) {
        super(holderName, openingDeposit, MINIMUM_BALANCE);
    }

    @Override
    public double getAvailableToWithdraw() {
        return Math.max(0, getBalance() - MINIMUM_BALANCE);
    }

    @Override
    public double addMonthlyInterest() {
        double interest = getBalance() * ANNUAL_INTEREST_RATE / 12;
        interest = Math.round(interest * 100) / 100.0;   // keep 2 decimal places
        addInterest(interest);
        return interest;
    }
```

The whole class is about 40 lines because the parent already does almost everything. `extends Account` gives it the number, the balance, the history, deposit and withdraw. `implements InterestBearing` adds the interest contract. `super(...)` must be the first line of the constructor: it runs `Account`'s constructor with the savings rule "at least Tk 1,000 to open".

The savings rule for withdrawals is "keep Tk 1,000": with a balance of Tk 4,500 you may take Tk 3,500. `Math.max(0, …)` keeps the answer from going negative if the balance is ever below the minimum.

Monthly interest is balance × yearly rate ÷ 12. On Tk 4,500: 4,500 × 0.06 ÷ 12 = 22.50. `Math.round(interest * 100) / 100.0` rounds to whole paisa: multiply by 100, round to a whole number, divide by `100.0` (not `100`, which would be integer division and lose the decimals).

> **বাংলায়:** পুরো ক্লাসটা প্রায় ৪০ লাইনের, কারণ parent আগেই প্রায় সব কাজ করে রেখেছে। `extends Account` থেকে সে পায় নম্বর, ব্যালেন্স, ইতিহাস, জমা আর উত্তোলন; `implements InterestBearing` যোগ করে সুদের চুক্তি। কনস্ট্রাক্টরের প্রথম লাইনেই `super(...)` থাকতে হবে: এটা সেভিংসের নিয়ম ("খুলতে কমপক্ষে Tk 1,000") দিয়ে `Account`-এর কনস্ট্রাক্টর চালায়।
>
> উত্তোলনের নিয়ম হলো "Tk 1,000 রেখে দাও": ব্যালেন্স Tk 4,500 হলে সর্বোচ্চ Tk 3,500 তোলা যাবে। `Math.max(0, …)` উত্তরটাকে কখনো ঋণাত্মক হতে দেয় না। মাসিক সুদ = ব্যালেন্স × বার্ষিক হার ÷ 12; Tk 4,500-এ 4,500 × 0.06 ÷ 12 = 22.50। `Math.round(interest * 100) / 100.0` দিয়ে পয়সা পর্যন্ত রাউন্ড করা হয়; শেষে `100` না লিখে `100.0` লেখা জরুরি, নইলে integer ভাগ হয়ে দশমিক হারিয়ে যেত।

### 5.7 `CurrentAccount.java`

```java
public class CurrentAccount extends Account {

    public static final double DEFAULT_OVERDRAFT_LIMIT = 10000.0;
    public static final double MAX_OVERDRAFT_LIMIT = 100000.0;

    private double overdraftLimit;

    public CurrentAccount(String holderName, double openingDeposit) {
        super(holderName, openingDeposit, 0);   // no minimum deposit to open
        this.overdraftLimit = DEFAULT_OVERDRAFT_LIMIT;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        if (!Double.isFinite(overdraftLimit) || overdraftLimit < 0
                || overdraftLimit > MAX_OVERDRAFT_LIMIT) {
            throw new IllegalArgumentException(...);
        }
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public double getAvailableToWithdraw() {
        return Math.max(0, getBalance() + overdraftLimit);
    }
```

Shops and companies use current accounts for daily payments, so the bank lets them go **below zero**, down to an agreed limit. With a balance of Tk 15,000 and a limit of Tk 10,000, they may take Tk 25,000, leaving the balance at −10,000. That one line, `getBalance() + overdraftLimit`, is the **only** difference in withdrawal behaviour, and `Account.withdraw()` uses it automatically.

`overdraftLimit` is not `final` because the bank may change it, but the only way in is the setter, and the setter refuses anything outside Tk 0 to Tk 100,000. This is encapsulation with a purpose: the field can change, but never to a silly value. `Math.max(0, …)` matters here too: if the limit is lowered while the account is already deep in overdraft, "available" stays 0 instead of becoming negative. `CurrentAccount` does **not** implement `InterestBearing`, and it adds one method of its own, `isOverdrawn()`.

> **বাংলায়:** দোকান আর কোম্পানিগুলো প্রতিদিনের লেনদেনের জন্য কারেন্ট অ্যাকাউন্ট ব্যবহার করে, তাই ব্যাংক তাদের একটি নির্ধারিত সীমা পর্যন্ত **শূন্যের নিচে** যেতে দেয়। ব্যালেন্স Tk 15,000 আর সীমা Tk 10,000 হলে Tk 25,000 তোলা যাবে, তখন ব্যালেন্স হবে −10,000। উত্তোলনের আচরণে **একমাত্র** পার্থক্য এই একটি লাইন, `getBalance() + overdraftLimit`, আর `Account.withdraw()` নিজে থেকেই সেটা ব্যবহার করে।
>
> `overdraftLimit` `final` নয়, কারণ ব্যাংক এটা বদলাতে পারে; কিন্তু বদলানোর একমাত্র পথ setter, আর setter Tk 0 থেকে Tk 100,000-এর বাইরের কোনো মান নেয় না। এটাই উদ্দেশ্যপূর্ণ encapsulation: field বদলাতে পারে, কিন্তু কখনো অযৌক্তিক মানে নয়। অ্যাকাউন্ট আগে থেকেই ওভারড্রাফটে থাকা অবস্থায় সীমা কমানো হলে `Math.max(0, …)` "available"-কে ঋণাত্মক না করে 0-তে রাখে। `CurrentAccount` `InterestBearing` implement করে না, আর নিজের একটি বাড়তি মেথড `isOverdrawn()` যোগ করে।

### 5.8 `Bank.java`: the service class

The `Bank` owns every account and is the one place where the rest of the program opens, finds and uses them.

```java
private final Map<String, Account> accounts = new LinkedHashMap<>();

public void addAccount(Account account) { ... accounts.put(account.getAccountNumber(), account); }

public SavingsAccount openSavingsAccount(String holderName, double openingDeposit) {
    SavingsAccount account = new SavingsAccount(holderName, openingDeposit);
    addAccount(account);
    return account;
}
```

A `Map` finds an account by its number in one step, instead of looping through a list. `LinkedHashMap` (instead of `HashMap`) also remembers the order in which accounts were opened, so every listing comes out in the same order. `addAccount(Account account)` takes the **parent** type, so it accepts a savings account, a current account, or a type that doesn't exist yet (Exercises 1 and 5 add two). The `open...` methods are shortcuts that create and add in one call.

```java
public Account findAccount(String accountNumber) {
    if (accountNumber == null || accountNumber.isBlank()) {
        throw new IllegalArgumentException("Account number cannot be empty.");
    }
    String key = accountNumber.trim().toUpperCase();
    Account account = accounts.get(key);
    if (account == null) {
        throw new IllegalArgumentException("No account found with number " + key + ".");
    }
    return account;
}
```

`findAccount()` **never returns `null`**. An unknown number throws an exception with a clear message, so no caller can forget to check for `null` and crash later with a confusing `NullPointerException`. `trim().toUpperCase()` lets a user type `" acc-1002 "` and still find `ACC-1002`.

```java
public void withdraw(String accountNumber, double amount) throws InsufficientBalanceException {
    findAccount(accountNumber).withdraw(amount);
}
```

The bank does **not** catch `InsufficientBalanceException`: it doesn't know whether to print a message, show a pop-up or send an SMS. So it passes the exception on with `throws`, and the caller (`Main` or `Practice`) decides.

```java
public double addMonthlyInterestToAll() {
    double totalPaid = 0;
    for (Account account : accounts.values()) {
        if (account instanceof InterestBearing saver) {
            totalPaid += saver.addMonthlyInterest();
        }
    }
    return totalPaid;
}
```

**Pattern matching `instanceof`**: "if this account is `InterestBearing`, give me a variable `saver` of that type". Savings accounts get interest; current accounts are skipped. Notice that the bank asks about the **interface**, not about `SavingsAccount`: any future class that implements `InterestBearing` is paid without changing this method.

```java
public List<Account> getAccountsSortedByBalance() {
    return accounts.values().stream()
            .sorted(Comparator.comparingDouble(Account::getBalance).reversed())
            .toList();
}

public double getTotalBalance() {
    return accounts.values().stream()
            .mapToDouble(Account::getBalance)
            .sum();
}
```

The report methods are short streams. `Comparator.comparingDouble(Account::getBalance)` builds a comparator from a getter (`Account::getBalance` is a method reference, short for `a -> a.getBalance()`), and `.reversed()` puts the highest balance first. `getAccountsSortedByName()` writes its comparator as a lambda instead, `(a, b) -> a.getHolderName().compareToIgnoreCase(b.getHolderName())`, so you can compare both styles. `getAllAccounts()` returns a **new** `ArrayList` (a copy), so callers can't add or remove accounts behind the bank's back.

> **বাংলায়:** `Bank`-এর কাছে সব অ্যাকাউন্ট থাকে, আর প্রোগ্রামের বাকি অংশ এখান দিয়েই অ্যাকাউন্ট খোলে, খোঁজে আর ব্যবহার করে। `Map` থাকায় লিস্টে loop না চালিয়ে এক ধাপেই নম্বর দিয়ে অ্যাকাউন্ট পাওয়া যায়; `LinkedHashMap` খোলার ক্রমও মনে রাখে, তাই প্রতিটি তালিকা একই ক্রমে প্রিন্ট হয়। `addAccount(Account account)` **parent** টাইপ নেয়, তাই সেভিংস, কারেন্ট, এমনকি এখনো লেখা হয়নি এমন নতুন ধরনের অ্যাকাউন্টও নিতে পারে (Exercise 1 আর 5-এ দুটি নতুন ধরন যোগ হবে)।
>
> `findAccount()` **কখনো `null` ফেরত দেয় না**; অজানা নম্বর হলে পরিষ্কার বার্তাসহ exception ছোড়ে, ফলে কেউ `null` চেক করতে ভুলে গিয়ে পরে বিভ্রান্তিকর `NullPointerException`-এ পড়ে না। `trim().toUpperCase()` থাকায় ইউজার `" acc-1002 "` লিখলেও `ACC-1002` খুঁজে পাওয়া যায়। ব্যাংক `InsufficientBalanceException` ধরে না, কারণ সে জানে না বার্তা প্রিন্ট করবে, পপ-আপ দেখাবে নাকি SMS পাঠাবে; তাই `throws` দিয়ে caller-এর হাতে ছেড়ে দেয়।
>
> `addMonthlyInterestToAll()`-এ **pattern matching `instanceof`**: "এই অ্যাকাউন্ট যদি `InterestBearing` হয়, ওই টাইপের `saver` নামে একটি ভেরিয়েবল দাও"। খেয়াল করো, ব্যাংক `SavingsAccount`-এর কথা জিজ্ঞেস করে না, জিজ্ঞেস করে **interface**-এর কথা; তাই ভবিষ্যতের যেকোনো `InterestBearing` ক্লাসও এই মেথড না বদলেই সুদ পাবে। রিপোর্টের মেথডগুলো ছোট ছোট stream: `Comparator.comparingDouble(Account::getBalance).reversed()` সবচেয়ে বেশি ব্যালেন্স আগে আনে, আর নাম অনুযায়ী সাজানোর comparator lambda দিয়ে লেখা, যাতে দুটো ধরন পাশাপাশি তুলনা করতে পারো। `getAllAccounts()` একটি **নতুন** `ArrayList` (কপি) দেয়, ফলে বাইরের কেউ ব্যাংকের অজান্তে অ্যাকাউন্ট যোগ বা মুছতে পারে না।

### 5.9 `Main.java`: the scripted demo

A tour of the whole system in 10 numbered sections, with fixed data and no input, so the output is the same on every run (compare it with section 7). It is also a catalogue of **how to call** each class correctly. Two patterns are worth copying:

```java
try {
    rahim.withdraw(3000, "ATM withdrawal");
    System.out.println("[OK] Withdrew Tk 3,000.00 ...");

    rahim.withdraw(4000);                       // breaks the minimum-balance rule
    System.out.println("This line is never reached.");
} catch (InsufficientBalanceException e) {
    System.out.println("[ERROR] " + e.getMessage());
    System.out.println("        Short by " + money(e.getShortfall()) + ...);
}
```

```java
for (Account account : bank.getAllAccounts()) {
    System.out.println(account.getAccountNumber() + "  " + account.getAccountType()
            + "  can withdraw up to " + money(account.getAvailableToWithdraw()));
}
```

The first shows that once an exception is thrown, the rest of the `try` block is skipped ("This line is never reached." is never printed), and that the exception's extra data is useful. The second is polymorphism in a loop: the variable type is `Account`, but each call runs the version that belongs to the **real** object (savings: balance − 1,000; current: balance + overdraft). Section 7 also shows that an **interface type** can hold an object: `InterestBearing saver = robin;`.

The `money()` helper formats every amount the same way (`Tk 12,500.00`), and `printAccounts()` prints a table whose rows come from `Account.toString()`.

> **বাংলায়:** পুরো সিস্টেমের একটি স্ক্রিপ্ট করা ভ্রমণ, ১০টি নম্বর দেওয়া অংশে। ডেটা নির্দিষ্ট আর কোনো ইনপুট লাগে না, তাই প্রতিবার আউটপুট একই আসে (সেকশন ৭-এর সাথে মিলিয়ে দেখো)। প্রতিটি ক্লাস কীভাবে সঠিকভাবে ডাকতে হয়, `Main` তারও একটি নমুনা। প্রথম অংশে দেখো, exception ছোড়া হলে `try` ব্লকের বাকি অংশ আর চলে না ("This line is never reached." কখনো প্রিন্ট হয় না), আর exception-এর বাড়তি তথ্য (`getShortfall()`) কাজে লাগে। দ্বিতীয় অংশে loop-এর ভেতরে polymorphism: ভেরিয়েবলের টাইপ `Account`, কিন্তু প্রতিটি কলে **আসল** অবজেক্টের মেথডটাই চলে (সেভিংস: ব্যালেন্স − 1,000; কারেন্ট: ব্যালেন্স + ওভারড্রাফট)। সেকশন ৭-এ দেখবে একটি **interface টাইপের** ভেরিয়েবলেও অবজেক্ট রাখা যায়: `InterestBearing saver = robin;`। `money()` helper প্রতিটি অঙ্ক একইভাবে সাজায়, আর `printAccounts()`-এর টেবিলের প্রতিটি সারি আসে `Account.toString()` থেকে।

### 5.10 `Practice.java`: the interactive menu

An interactive bank with two sample accounts (`ACC-1001` savings, `ACC-1002` current). The menu uses an **arrow-style `switch`** (Java 14+): no `break` needed and no accidental fall-through.

```java
switch (choice) {
    case "1" -> openAccount(true);
    case "2" -> openAccount(false);
    ...
    case "0" -> running = false;
    default -> System.out.println("[ERROR] \"" + choice + "\" is not on the menu. Choose 0-8.");
}
```

The input helpers make sure that **no input can crash the program**:

```java
private static String readLine(String prompt) {
    System.out.print(prompt);
    if (!scanner.hasNextLine()) {
        System.out.println();
        System.out.println("No more input. Goodbye!");
        System.exit(0);
    }
    return scanner.nextLine().trim();
}

private static double readAmount(String prompt) {
    while (true) {
        String text = readLine(prompt);
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] \"" + text + "\" is not a number. Type digits only, e.g. 2500");
        }
    }
}
```

Every input is read as a whole line with `nextLine()` and converted afterwards, so typing `abc` for an amount shows a friendly message and asks again, and the classic `nextInt()`/`nextLine()` mix-up never happens. If the input runs out (for example when it is piped in from a file), the program says goodbye instead of crashing with `NoSuchElementException`.

`withdraw()` has **two** `catch` blocks, one for `InsufficientBalanceException` (not enough money) and one for `IllegalArgumentException` (unknown account, bad amount). `changeOverdraftLimit()` uses pattern matching: `if (account instanceof CurrentAccount current)`, because only a current account has `setOverdraftLimit()`. A savings account gets a polite error instead.

> **বাংলায়:** দুটি নমুনা অ্যাকাউন্টসহ (`ACC-1001` সেভিংস, `ACC-1002` কারেন্ট) একটি ইন্টারঅ্যাক্টিভ ব্যাংক। মেনুতে **arrow-style `switch`** (Java 14+) ব্যবহার হয়েছে: `break` লাগে না, আর ভুল করে এক case থেকে পরের case-এ চলে যাওয়ার (fall-through) ঝামেলাও নেই।
>
> ইনপুট helper-গুলো নিশ্চিত করে যে **কোনো ইনপুটেই প্রোগ্রাম ক্র্যাশ করবে না**। প্রতিটি ইনপুট `nextLine()` দিয়ে পুরো লাইন হিসেবে পড়া হয়, তারপর সংখ্যায় রূপান্তর করা হয়; তাই অঙ্কের জায়গায় `abc` লিখলে প্রোগ্রাম ভদ্রভাবে আবার জিজ্ঞেস করে, আর `nextInt()`/`nextLine()` মিশিয়ে ফেলার পরিচিত সমস্যাও হয় না। ইনপুট শেষ হয়ে গেলে (যেমন ফাইল থেকে pipe করলে) `NoSuchElementException` না ছুড়ে প্রোগ্রাম বিদায় জানিয়ে বন্ধ হয়। `withdraw()`-এ **দুটি** `catch` ব্লক আছে: একটি টাকা কম থাকার জন্য, আরেকটি অজানা অ্যাকাউন্ট বা ভুল অঙ্কের জন্য। আর `changeOverdraftLimit()`-এ pattern matching দিয়ে দেখা হয় অ্যাকাউন্টটা `CurrentAccount` কিনা, কারণ শুধু কারেন্ট অ্যাকাউন্টেরই `setOverdraftLimit()` আছে; সেভিংস অ্যাকাউন্ট হলে একটি ভদ্র error দেখানো হয়।

---

## 6. How to run

All the classes are in this one folder, so you only run the file that has `main`. Java 22+ finds and compiles the other `.java` files (`Account.java`, `Bank.java`, …) automatically.

```bash
cd "/home/saimon/Java Programming/OOP by Java/07-Projects/01-Bank-Management-System"

java Main.java        # the scripted demo
java Practice.java    # the interactive bank
```

If you prefer the classic two steps, compile everything into a separate `out` folder so no `.class` files clutter the project:

```bash
javac -d out *.java   # compile all files into ./out
java -cp out Main     # run the compiled Main class
rm -r out             # tidy up afterwards
```

**In VS Code:** open `Main.java` or `Practice.java` and click the small **Run** link above `public static void main`.

> **বাংলায়:** সব ক্লাস একই ফোল্ডারে আছে, তাই শুধু যে ফাইলে `main` আছে সেটা রান করলেই হবে; Java 22+ বাকি `.java` ফাইলগুলো (`Account.java`, `Bank.java` …) নিজেই খুঁজে কম্পাইল করে নেয়। ফোল্ডারের নামে স্পেস আছে, তাই `cd`-এর পথটা কোটেশনের ভেতরে লেখো। পুরোনো নিয়মে দুই ধাপে চালাতে চাইলে সব ফাইল আলাদা একটি `out` ফোল্ডারে কম্পাইল করো, যাতে প্রজেক্ট ফোল্ডারে `.class` ফাইল জমে না যায়, আর কাজ শেষে `out` মুছে ফেলো। VS Code-এ `main` মেথডের ওপরে **Run** লেখায় ক্লিক করলেও চলবে।

---

## 7. Sample output of `Main.java`

This is the exact output of `java Main.java`:

```
##### Java Bank Ltd.: Bank Management System demo #####

=== 1. Opening accounts ===
[OK] Opened ACC-1001 (Savings) for Rahim Uddin
[OK] Opened ACC-1002 (Savings) for Sabbir Hossain Robin
[OK] Opened ACC-1003 (Current) for Karim Traders

Account   Type     Holder                 Balance
--------- -------- ------------------ --------------
ACC-1001  Savings  Rahim Uddin            Tk    5,000.00
ACC-1002  Savings  Sabbir Hossain Robin   Tk   20,000.00
ACC-1003  Current  Karim Traders          Tk   15,000.00

=== 2. Deposits ===
[OK] Deposited Tk 2,500.00 into ACC-1001. Balance: Tk 7,500.00
[OK] Salary of Tk 30,000.00 credited to ACC-1002. Balance: Tk 50,000.00

=== 3. Withdrawals from a savings account ===
[OK] Withdrew Tk 3,000.00 from ACC-1001. Balance: Tk 4,500.00
Trying to withdraw Tk 4,000.00 from ACC-1001 (minimum balance Tk 1,000.00)...
[ERROR] Cannot withdraw Tk 4,000.00 from ACC-1001. Available to withdraw: Tk 3,500.00
        Short by Tk 500.00. Balance is still Tk 4,500.00

=== 4. Overdraft on a current account ===
Karim Traders: balance Tk 15,000.00, overdraft limit Tk 10,000.00
[OK] Paid a supplier Tk 20,000.00. Balance: Tk -5,000.00 (overdrawn: true)
Trying to withdraw Tk 8,000.00 more...
[ERROR] Cannot withdraw Tk 8,000.00 from ACC-1003. Available to withdraw: Tk 5,000.00
The bank raises the overdraft limit to Tk 20,000.00.
[OK] Withdrew Tk 8,000.00. Balance: Tk -13,000.00
[OK] Deposited Tk 25,000.00 of daily sales. Balance: Tk 12,000.00 (overdrawn: false)

=== 5. Invalid input is rejected ===
[ERROR] Deposit amount must be greater than zero.
[ERROR] Opening deposit must be at least Tk 1,000.00.
[ERROR] Holder name cannot be empty.
[ERROR] No account found with number ACC-9999.
[ERROR] Overdraft limit must be between Tk 0.00 and Tk 100,000.00.
[OK] Opened ACC-1004 for Sadia Islam: the failed attempts did not use up any account number.

=== 6. Polymorphism: one loop, different rules ===
ACC-1001  Savings  can withdraw up to Tk 3,500.00
ACC-1002  Savings  can withdraw up to Tk 49,000.00
ACC-1003  Current  can withdraw up to Tk 32,000.00
ACC-1004  Savings  can withdraw up to Tk 2,000.00

=== 7. Monthly interest ===
Savings interest rate: 6.0% per year
[OK] Interest paid this month: Tk 287.50 (current accounts earn none)
Account   Type     Holder                 Balance
--------- -------- ------------------ --------------
ACC-1001  Savings  Rahim Uddin            Tk    4,522.50
ACC-1002  Savings  Sabbir Hossain Robin   Tk   50,250.00
ACC-1003  Current  Karim Traders          Tk   12,000.00
ACC-1004  Savings  Sadia Islam            Tk    3,015.00

=== 8. Statement of ACC-1001 (Rahim Uddin) ===
T0001  DEPOSIT     Tk   5,000.00  balance Tk   5,000.00  Opening deposit
T0004  DEPOSIT     Tk   2,500.00  balance Tk   7,500.00  Cash deposit
T0006  WITHDRAWAL  Tk   3,000.00  balance Tk   4,500.00  ATM withdrawal
T0011  INTEREST    Tk      22.50  balance Tk   4,522.50  Monthly interest
[ERROR] The history is read-only: clear() threw UnsupportedOperationException.

=== 9. Reports ===
Sorted by balance (highest first):
Account   Type     Holder                 Balance
--------- -------- ------------------ --------------
ACC-1002  Savings  Sabbir Hossain Robin   Tk   50,250.00
ACC-1003  Current  Karim Traders          Tk   12,000.00
ACC-1001  Savings  Rahim Uddin            Tk    4,522.50
ACC-1004  Savings  Sadia Islam            Tk    3,015.00

Sorted by holder name (A-Z):
Account   Type     Holder                 Balance
--------- -------- ------------------ --------------
ACC-1003  Current  Karim Traders          Tk   12,000.00
ACC-1001  Savings  Rahim Uddin            Tk    4,522.50
ACC-1002  Savings  Sabbir Hossain Robin   Tk   50,250.00
ACC-1004  Savings  Sadia Islam            Tk    3,015.00

Savings accounts : 3
Current accounts : 1
Total money held : Tk 69,787.50

=== 10. Static counter ===
Accounts opened so far: 4
```

How to read the important numbers:

- **Section 3:** Rahim has Tk 4,500 and must keep Tk 1,000, so at most Tk 3,500 can come out. Asking for Tk 4,000 is Tk 500 short, and the balance stays Tk 4,500.
- **Section 4:** Karim can use his Tk 15,000 **plus** a Tk 10,000 overdraft. After paying Tk 20,000 he is at −5,000, so only Tk 5,000 more is possible (−5,000 + 10,000). After the limit is raised to Tk 20,000, Tk 8,000 is fine (−13,000), and the day's sales bring him back above zero.
- **Section 5:** five bad requests are refused, and Sadia's account still gets `ACC-1004`, the very next number.
- **Section 6:** savings = balance − 1,000 (4,500 → 3,500; 50,000 → 49,000; 3,000 → 2,000); current = balance + limit (12,000 + 20,000 = 32,000). One loop, two rules.
- **Section 7:** interest is balance × 6% ÷ 12: Rahim 22.50 + Robin 250.00 + Sadia 15.00 = **287.50**. Karim's current account earns nothing.
- **Section 8:** Rahim's transactions are `T0001`, `T0004`, `T0006`, `T0011` because all accounts share one transaction counter. The refused Tk 4,000 withdrawal is **not** in the statement: it never happened.
- **Section 9:** 50,250 + 12,000 + 4,522.50 + 3,015 = **69,787.50**.

> **বাংলায়:** গুরুত্বপূর্ণ সংখ্যাগুলো এভাবে পড়ো। **৩ নম্বরে** রহিমের Tk 4,500 আছে আর Tk 1,000 রেখে দিতে হবে, তাই সর্বোচ্চ Tk 3,500 তোলা যায়; Tk 4,000 চাইলে Tk 500 কম পড়ে, আর ব্যালেন্স Tk 4,500-ই থাকে। **৪ নম্বরে** করিম তার Tk 15,000-এর **সাথে** Tk 10,000 ওভারড্রাফটও ব্যবহার করতে পারে; Tk 20,000 দেওয়ার পর ব্যালেন্স −5,000, তাই আর মাত্র Tk 5,000 তোলা সম্ভব। সীমা Tk 20,000 করার পর Tk 8,000 তোলা যায় (−13,000), আর দিনের বিক্রির টাকা জমা দিয়ে সে আবার শূন্যের ওপরে ওঠে।
>
> **৫ নম্বরে** পাঁচটি ভুল অনুরোধ বাতিল হয়, তবুও সাদিয়ার অ্যাকাউন্ট ঠিক পরের নম্বর `ACC-1004` পায়। **৬ নম্বরে** একই loop দুটি নিয়ম মানে: সেভিংসে ব্যালেন্স − 1,000, কারেন্টে ব্যালেন্স + সীমা। **৭ নম্বরে** সুদ = ব্যালেন্স × 6% ÷ 12: রহিম 22.50 + রবিন 250.00 + সাদিয়া 15.00 = **287.50**; করিমের কারেন্ট অ্যাকাউন্ট কিছুই পায় না। **৮ নম্বরে** রহিমের লেনদেনের নম্বর `T0001`, `T0004`, `T0006`, `T0011`, কারণ সব অ্যাকাউন্ট একটিই কাউন্টার শেয়ার করে; আর বাতিল হওয়া Tk 4,000-এর উত্তোলন স্টেটমেন্টে **নেই**, কারণ সেটা কখনো ঘটেইনি। **৯ নম্বরে** 50,250 + 12,000 + 4,522.50 + 3,015 = **69,787.50**।

---

## 8. Sample session of `Practice.java`

When you run `java Practice.java` yourself and type the answers, each answer appears right after its prompt. For this README the answers were **piped** in with `printf` (each `\n` is one press of Enter), so the typed text itself does **not** appear in the output below, only the program's replies:

```bash
printf '1\nSadia Islam\nabc\n3000\n4\nACC-1001\n4500\n4\nacc-1002\n20000\n3\nACC-9999\n3\nACC-1001\n2000\n8\nACC-1001\n8\nACC-1002\n25000\n7\n5\nACC-1001\n6\n9\n0\n' | java Practice.java
```

What was typed, in order: `1` (open savings) `Sadia Islam`, `abc` (not a number) then `3000` → `4` (withdraw) `ACC-1001` × `4500` (too much) → `4` (withdraw) `acc-1002` (lower case!) × `20000` → `3` (deposit) `ACC-9999` (unknown) → `3` (deposit) `ACC-1001` × `2000` → `8` (overdraft) `ACC-1001` (a savings account) → `8` (overdraft) `ACC-1002` to `25000` → `7` (interest) → `5` (statement) `ACC-1001` → `6` (list) → `9` (not an option) → `0` (exit).

```
##### Welcome to Java Bank Ltd. #####
Sample accounts ready: ACC-1001 (Savings) and ACC-1002 (Current).

-------------------- MENU --------------------
1. Open savings account   2. Open current account
3. Deposit                4. Withdraw
5. Account statement      6. List accounts
7. Add monthly interest   8. Change overdraft limit
0. Exit
Choose an option: Holder name: Opening deposit (Tk): [ERROR] "abc" is not a number. Type digits only, e.g. 2500
Opening deposit (Tk): [OK] Opened ACC-1003 (Savings) for Sadia Islam. Balance: Tk 3,000.00

-------------------- MENU --------------------
1. Open savings account   2. Open current account
3. Deposit                4. Withdraw
5. Account statement      6. List accounts
7. Add monthly interest   8. Change overdraft limit
0. Exit
Choose an option: Account number: You can withdraw up to Tk 4,000.00.
Amount to withdraw (Tk): [ERROR] Cannot withdraw Tk 4,500.00 from ACC-1001. Available to withdraw: Tk 4,000.00

-------------------- MENU --------------------
1. Open savings account   2. Open current account
3. Deposit                4. Withdraw
5. Account statement      6. List accounts
7. Add monthly interest   8. Change overdraft limit
0. Exit
Choose an option: Account number: You can withdraw up to Tk 25,000.00.
Amount to withdraw (Tk): [OK] New balance of ACC-1002: Tk -5,000.00

-------------------- MENU --------------------
1. Open savings account   2. Open current account
3. Deposit                4. Withdraw
5. Account statement      6. List accounts
7. Add monthly interest   8. Change overdraft limit
0. Exit
Choose an option: Account number: [ERROR] No account found with number ACC-9999.

-------------------- MENU --------------------
1. Open savings account   2. Open current account
3. Deposit                4. Withdraw
5. Account statement      6. List accounts
7. Add monthly interest   8. Change overdraft limit
0. Exit
Choose an option: Account number: Amount to deposit (Tk): [OK] New balance of ACC-1001: Tk 7,000.00

-------------------- MENU --------------------
1. Open savings account   2. Open current account
3. Deposit                4. Withdraw
5. Account statement      6. List accounts
7. Add monthly interest   8. Change overdraft limit
0. Exit
Choose an option: Account number: [ERROR] ACC-1001 is a Savings account. Only current accounts have an overdraft.

-------------------- MENU --------------------
1. Open savings account   2. Open current account
3. Deposit                4. Withdraw
5. Account statement      6. List accounts
7. Add monthly interest   8. Change overdraft limit
0. Exit
Choose an option: Account number: Current limit: Tk 10,000.00
New overdraft limit (Tk): [OK] Overdraft limit is now Tk 25,000.00

-------------------- MENU --------------------
1. Open savings account   2. Open current account
3. Deposit                4. Withdraw
5. Account statement      6. List accounts
7. Add monthly interest   8. Change overdraft limit
0. Exit
Choose an option: [OK] Monthly interest added. Total paid: Tk 50.00

-------------------- MENU --------------------
1. Open savings account   2. Open current account
3. Deposit                4. Withdraw
5. Account statement      6. List accounts
7. Add monthly interest   8. Change overdraft limit
0. Exit
Choose an option: Account number: --- Statement: ACC-1001 (Savings), Rahim Uddin ---
T0001  DEPOSIT     Tk   5,000.00  balance Tk   5,000.00  Opening deposit
T0005  DEPOSIT     Tk   2,000.00  balance Tk   7,000.00  Cash deposit
T0006  INTEREST    Tk      35.00  balance Tk   7,035.00  Monthly interest
Current balance: Tk 7,035.00

-------------------- MENU --------------------
1. Open savings account   2. Open current account
3. Deposit                4. Withdraw
5. Account statement      6. List accounts
7. Add monthly interest   8. Change overdraft limit
0. Exit
Choose an option: Account   Type     Holder                 Balance
--------- -------- ------------------ --------------
ACC-1001  Savings  Rahim Uddin            Tk    7,035.00
ACC-1003  Savings  Sadia Islam            Tk    3,015.00
ACC-1002  Current  Karim Traders          Tk   -5,000.00
Total money held: Tk 5,050.00

-------------------- MENU --------------------
1. Open savings account   2. Open current account
3. Deposit                4. Withdraw
5. Account statement      6. List accounts
7. Add monthly interest   8. Change overdraft limit
0. Exit
Choose an option: [ERROR] "9" is not on the menu. Choose 0-8.

-------------------- MENU --------------------
1. Open savings account   2. Open current account
3. Deposit                4. Withdraw
5. Account statement      6. List accounts
7. Add monthly interest   8. Change overdraft limit
0. Exit
Choose an option: Thank you for banking with us. Goodbye!
```

Every invalid input was handled without a crash: `abc` was not a number, Tk 4,500 was more than Rahim's Tk 4,000 limit, `ACC-9999` did not exist (the program didn't even ask for an amount, because `findAccount()` runs first), a savings account has no overdraft, and `9` was not on the menu. Typing `acc-1002` in lower case still found Karim's account. The interest was Tk 35 for Rahim (7,000 × 0.5%) + Tk 15 for Sadia = Tk 50; Karim's overdrawn current account earned nothing.

> **বাংলায়:** তুমি নিজে `java Practice.java` চালিয়ে উত্তর টাইপ করলে প্রতিটি উত্তর তার প্রশ্নের ঠিক পরেই দেখতে পাবে। এই README-র জন্য উত্তরগুলো `printf` দিয়ে **pipe** করে দেওয়া হয়েছে (প্রতিটি `\n` মানে একবার Enter চাপা), তাই টাইপ করা লেখাগুলো আউটপুটে দেখা যায় না, শুধু প্রোগ্রামের জবাব দেখা যায়। কী কী টাইপ করা হয়েছিল, তা কমান্ডের নিচে ক্রমানুসারে লেখা আছে।
>
> প্রতিটি ভুল ইনপুট ক্র্যাশ ছাড়াই সামলানো হয়েছে: `abc` সংখ্যা নয়; Tk 4,500 রহিমের Tk 4,000 সীমার বেশি; `ACC-9999` নামে কোনো অ্যাকাউন্ট নেই (প্রোগ্রাম অঙ্কটাও জিজ্ঞেস করেনি, কারণ `findAccount()` আগে চলে); সেভিংস অ্যাকাউন্টের কোনো ওভারড্রাফট নেই; আর `9` মেনুতে নেই। ছোট হাতে `acc-1002` লিখলেও করিমের অ্যাকাউন্ট পাওয়া গেছে। সুদ হয়েছে রহিমের Tk 35 (7,000 × 0.5%) + সাদিয়ার Tk 15 = Tk 50; করিমের ঋণাত্মক ব্যালেন্সের কারেন্ট অ্যাকাউন্ট কিছুই পায়নি।

---

## 9. Common mistakes and design decisions

### 9.1 Common mistakes

These are the **real** messages printed by the Java compiler (or at runtime, where marked).

| # | Mistake | What happens | Fix |
|---|---|---|---|
| 1 | Creating the abstract parent: `new Account("Rahim", 5000, 0)` | `Account is abstract; cannot be instantiated` | Create a child (`new SavingsAccount(...)`); use `Account` only as the variable type |
| 2 | Calling `withdraw(...)` with no `try`/`catch` | `unreported exception InsufficientBalanceException; must be caught or declared to be thrown` | Wrap it in `try`/`catch`, or add `throws InsufficientBalanceException` to your method |
| 3 | A new account class that forgets one abstract method | `StudentAccount is not abstract and does not override abstract method getAccountType() in Account` | Implement **every** abstract method of the parent |
| 4 | Trying to override `withdraw()` in a child to change the rule | `withdraw(double,String) in StudentAccount cannot override withdraw(double,String) in Account` / `overridden method is final` | Override `getAvailableToWithdraw()` instead: that is the one step meant for children |
| 5 | Changing the balance directly: `account.balance = 1000000;` | `balance has private access in Account` | Use `deposit()` / `withdraw()`, which check the amount and record a transaction |
| 6 | A child constructor that doesn't call `super(...)` | `constructor Account in class Account cannot be applied to given types;` | `Account` has no empty constructor, so write `super(holderName, openingDeposit, minimum);` as the **first** line |
| 7 | Calling a child-only method through a parent variable: `Account a = karim; a.setOverdraftLimit(5000);` | `cannot find symbol` / `symbol: method setOverdraftLimit(int)` / `location: variable a of type Account` | Check the type first: `if (a instanceof CurrentAccount current) current.setOverdraftLimit(5000);` |
| 8 | The same with interest: `Account a = robin; a.addMonthlyInterest();` | `cannot find symbol` / `symbol: method addMonthlyInterest()` / `location: variable a of type Account` | `if (a instanceof InterestBearing saver) saver.addMonthlyInterest();` |
| 9 | A typo in an enum value: `TransactionType.DEPOSITT` | `cannot find symbol` / `symbol: variable DEPOSITT` / `location: class TransactionType` | Use one of the declared values: `DEPOSIT`, `WITHDRAWAL`, `INTEREST` |
| 10 | Changing a constant: `SavingsAccount.MINIMUM_BALANCE = 0;` | `cannot assign a value to static final variable MINIMUM_BALANCE` | Constants never change. If the rule must be configurable, make it a normal field with a validating setter |
| 11 | Calling an instance method on the class: `Account.getBalance()` | `non-static method getBalance() cannot be referenced from a static context` | Call it on an object: `rahim.getBalance()`. Only `static` methods are called on the class |
| 12 | Giving a `final` field a new value in a method, e.g. `amount = 10;` inside `Transaction` | `cannot assign a value to final variable amount` | A transaction is immutable: create a new `Transaction` instead |
| 13 | `catch (Exception e)` **before** `catch (InsufficientBalanceException e)` | `exception InsufficientBalanceException has already been caught` | Put the most specific `catch` first |
| 14 | Changing the history: `account.getTransactions().clear();` | Runtime: `java.lang.UnsupportedOperationException` | The history is read-only on purpose: nobody may erase a bank record |
| 15 | Subtracting the money **before** checking the limit in a withdraw method | No error, but a refused withdrawal still changes the balance | Check first, throw if needed, and change the balance only after the check (see `Account.withdraw()`) |
| 16 | Taking the account number **before** validating in the constructor | No error, but every rejected account leaves a gap in the numbers | Validate everything first, then call `generateAccountNumber()` |
| 17 | Comparing account numbers with `==`: `if (number == "ACC-1001")` | No error, but often `false` even when the text is the same | Use `number.equals("ACC-1001")`, or look the number up in the map |

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: abstract ক্লাসের অবজেক্ট বানাতে যাওয়া; checked exception ধরতে বা ঘোষণা করতে ভুলে যাওয়া; নতুন child ক্লাসে কোনো abstract মেথড লিখতে ভুলে যাওয়া; `final` মেথড `withdraw()` override করার চেষ্টা (এর বদলে `getAvailableToWithdraw()` override করো, child-দের জন্য ওই ধাপটাই রাখা হয়েছে); private `balance` সরাসরি বদলাতে যাওয়া; child-এর কনস্ট্রাক্টরে `super(...)` ডাকতে ভুলে যাওয়া। Parent টাইপের ভেরিয়েবল দিয়ে child-এর নিজস্ব মেথড ডাকলে কম্পাইলার সেটা খুঁজে পায় না; তখন `instanceof` দিয়ে আগে টাইপ যাচাই করো। Constant বদলানো যায় না, `final` field-এ নতুন মান বসানো যায় না, আর instance মেথড ক্লাসের নাম দিয়ে ডাকা যায় না। সাধারণ `catch (Exception e)` আগে লিখলে পরের নির্দিষ্ট `catch` কখনো পৌঁছানোই যায় না।
>
> শেষ তিনটি ভুলে কোনো error message আসে না, তাই এগুলোই সবচেয়ে বিপজ্জনক: সীমা যাচাইয়ের **আগে** ব্যালেন্স থেকে টাকা কেটে ফেলা, যাচাইয়ের আগে অ্যাকাউন্ট নম্বর নিয়ে ফেলা, আর String-কে `==` দিয়ে তুলনা করা। এগুলো কম্পাইল হয়, চলেও, কিন্তু ভুল ফল দেয়। এজন্যই `Main`-এ এমন পরিস্থিতিগুলো ইচ্ছা করে পরীক্ষা করা হয়েছে।

### 9.2 Design decisions explained

**Why is `Account` an abstract class and not an interface?** Savings and current accounts share real **state** (number, holder, balance, history) and real **code** (deposit, withdraw, the counter). An interface can't hold instance fields, so every class would have to repeat all of that. An abstract class holds the shared part once and still forces each child to answer the two questions that differ. `InterestBearing`, on the other hand, shares no code at all: it's only a promise, so an interface fits.

> **বাংলায়:** **`Account` interface না হয়ে abstract ক্লাস কেন?** সেভিংস আর কারেন্ট অ্যাকাউন্ট আসল **অবস্থা** (নম্বর, মালিক, ব্যালেন্স, ইতিহাস) আর আসল **কোড** (জমা, উত্তোলন, কাউন্টার) শেয়ার করে। Interface-এ instance field রাখা যায় না, তাই প্রতিটি ক্লাসকে এগুলো আবার লিখতে হতো। Abstract ক্লাস শেয়ার করা অংশটা একবার রাখে, আবার প্রতিটি child-কে আলাদা দুটি প্রশ্নের উত্তর দিতে বাধ্য করে। অন্যদিকে `InterestBearing` কোনো কোডই শেয়ার করে না, এটা শুধু একটি প্রতিশ্রুতি; তাই সেখানে interface মানানসই।

**Why is `withdraw()` final, with an abstract `getAvailableToWithdraw()`?** If each child wrote its own `withdraw()`, one of them would sooner or later forget to check the amount, or forget to add the `Transaction`, and money would move without a record. By fixing the steps in the parent and leaving only "how much may be taken?" to the children, the dangerous part is written once and can't be broken. Exercises 1, 4 and 5 show how far this goes: new account types and an ATM, all without touching `withdraw()`.

> **বাংলায়:** **`withdraw()` কেন `final`, আর `getAvailableToWithdraw()` কেন abstract?** প্রতিটি child যদি নিজের `withdraw()` লিখত, কোনো একদিন কেউ অঙ্ক যাচাই করতে বা `Transaction` যোগ করতে ভুলে যেত, আর কোনো রেকর্ড ছাড়াই টাকা সরে যেত। Parent-এ ধাপগুলো স্থির করে দিয়ে আর child-দের হাতে শুধু "কত তোলা যাবে?" প্রশ্নটা রেখে বিপজ্জনক অংশটা একবারই লেখা হয়েছে, আর সেটা ভাঙা যায় না। Exercise 1, 4 আর 5-এ দেখবে এতে কতদূর যাওয়া যায়: `withdraw()`-এ হাত না দিয়েই নতুন অ্যাকাউন্টের ধরন আর একটি ATM।

**Why a checked exception for "not enough money", but unchecked for bad values?** A refused withdrawal happens every day in a real bank; it isn't a bug, and the code **must** have a plan for it (show a message, offer a smaller amount). So the compiler forces a `catch`. A negative amount, a blank name or an unknown account number means the calling code (or the user) made a mistake. Those are `IllegalArgumentException`s: `Practice` catches them to show a message, but not every caller is forced to write `try`/`catch`.

> **বাংলায়:** **"টাকা নেই"-এর জন্য checked exception, কিন্তু ভুল মানের জন্য unchecked কেন?** আসল ব্যাংকে উত্তোলন বাতিল হওয়া প্রতিদিনের ঘটনা; এটা কোনো bug নয়, আর কোডে এর জন্য **অবশ্যই** একটা পরিকল্পনা থাকতে হবে (বার্তা দেখানো, কম অঙ্ক প্রস্তাব করা)। তাই কম্পাইলার `catch` লিখতে বাধ্য করে। অন্যদিকে ঋণাত্মক অঙ্ক, খালি নাম বা অজানা অ্যাকাউন্ট নম্বর মানে caller কোড (বা ইউজার) ভুল করেছে; এগুলো `IllegalArgumentException`। `Practice` এগুলো ধরে বার্তা দেখায়, কিন্তু প্রতিটি caller-কে `try`/`catch` লিখতে বাধ্য করা হয় না।

**Why is the history returned as a read-only view, but the account list as a copy?** Both protect the original list, in two different ways. `Collections.unmodifiableList(transactions)` is a **view**: no copying, and if a new transaction is added later, the view shows it too. `new ArrayList<>(accounts.values())` in `Bank.getAllAccounts()` is a **copy**: a snapshot that the caller may even change freely, without affecting the bank. A view is cheaper; a copy is a frozen picture of one moment. Both are correct ways to avoid handing out your private collection.

> **বাংলায়:** **ইতিহাস কেন read-only view হিসেবে, আর অ্যাকাউন্টের তালিকা কেন কপি হিসেবে দেওয়া হয়?** দুটোই মূল লিস্টকে রক্ষা করে, দুই ভিন্ন উপায়ে। `Collections.unmodifiableList(transactions)` হলো একটি **view**: কিছু কপি হয় না, আর পরে নতুন লেনদেন যোগ হলে view-তেও সেটা দেখা যায়। `Bank.getAllAccounts()`-এর `new ArrayList<>(accounts.values())` হলো একটি **কপি**: একটি মুহূর্তের ছবি, caller চাইলে এটা বদলাতেও পারে, তাতে ব্যাংকের কিছু যায় আসে না। View সস্তা; কপি হলো একটি নির্দিষ্ট মুহূর্তের স্থির ছবি। নিজের private collection সরাসরি বাইরে না দেওয়ার দুটোই সঠিক উপায়।

**Why does `findAccount()` throw instead of returning `null`?** A `null` is easy to forget. If `findAccount("ACC-9999")` returned `null`, the next line, `.deposit(500)`, would crash with a `NullPointerException` far from the real problem. Throwing right away, with the message "No account found with number ACC-9999.", puts the error exactly where it happened.

> **বাংলায়:** **`findAccount()` কেন `null` না দিয়ে exception ছোড়ে?** `null` চেক করতে ভুলে যাওয়া খুব সহজ। `findAccount("ACC-9999")` যদি `null` দিত, পরের লাইনের `.deposit(500)` একটি `NullPointerException` দিয়ে ক্র্যাশ করত, আসল সমস্যা থেকে অনেক দূরে। সাথে সাথে "No account found with number ACC-9999." বার্তাসহ exception ছুড়লে error-টা ঠিক যেখানে ঘটেছে সেখানেই ধরা পড়ে।

**Why `LinkedHashMap` and not `HashMap`?** Both find an account by its number instantly. A plain `HashMap` doesn't promise any order, so listings could come out in a strange order. `LinkedHashMap` remembers insertion order, which keeps the output predictable (important for `Main`, whose output must be the same on every run).

> **বাংলায়:** **`HashMap` না নিয়ে `LinkedHashMap` কেন?** দুটোই নম্বর দিয়ে সাথে সাথে অ্যাকাউন্ট খুঁজে দেয়। কিন্তু সাধারণ `HashMap` কোনো ক্রমের নিশ্চয়তা দেয় না, ফলে তালিকা অদ্ভুত ক্রমে প্রিন্ট হতে পারে। `LinkedHashMap` যোগ করার ক্রম মনে রাখে, তাই আউটপুট সবসময় অনুমানযোগ্য থাকে; `Main`-এর জন্য এটা জরুরি, কারণ প্রতিবার এর আউটপুট একই হতে হবে।

**Why `double` for money?** It keeps the code simple for learning, and interest is rounded to whole paisa with `Math.round(...)`. But `double` can't store most decimal fractions exactly (`0.1 + 0.2` prints `0.30000000000000004`), and after thousands of transactions tiny errors add up. Real banking software uses `BigDecimal`, or stores whole **paisa** in a `long` (Tk 25.50 = 2550 paisa).

> **বাংলায়:** **টাকার জন্য `double` কেন?** শেখার সময় কোড সহজ রাখতে, আর সুদ `Math.round(...)` দিয়ে পয়সা পর্যন্ত রাউন্ড করা হয়। কিন্তু `double` বেশিরভাগ দশমিক ভগ্নাংশ হুবহু রাখতে পারে না (`0.1 + 0.2` প্রিন্ট করে `0.30000000000000004`), আর হাজার হাজার লেনদেনের পর ছোট ছোট ভুল জমে বড় হয়। আসল ব্যাংকিং সফটওয়্যার `BigDecimal` ব্যবহার করে, অথবা পুরো টাকাকে **পয়সায়** রূপান্তর করে `long`-এ রাখে (Tk 25.50 = 2550 পয়সা)।

**An honest note about `protected` in this project.** In Java, `protected` means "subclasses **and** every class in the same package". All the files here are in the **default package** (no `package` line), so `Main` is in the same package as `Account`, and `rahim.addInterest(999999)` in `Main` would actually compile and run. The `protected` keyword still documents the intention ("only for subclasses"), and in a real project, where `Main` lives in a different package from the account classes, the compiler would enforce it. You'll meet packages properly when your projects grow beyond one folder.

> **বাংলায়:** **এই প্রজেক্টে `protected` নিয়ে একটি সৎ কথা।** জাভায় `protected` মানে "subclass-গুলো **এবং** একই package-এর সব ক্লাস"। এখানকার সব ফাইল **default package**-এ আছে (কোনো `package` লাইন নেই), তাই `Main` আর `Account` একই package-এ, আর `Main`-এ `rahim.addInterest(999999)` লিখলে সেটা আসলেই কম্পাইল হয়ে চলবে। তবুও `protected` শব্দটা উদ্দেশ্যটা পরিষ্কার করে দেয় ("শুধু subclass-এর জন্য"), আর আসল প্রজেক্টে, যেখানে `Main` অ্যাকাউন্ট ক্লাসগুলো থেকে আলাদা package-এ থাকে, কম্পাইলার নিয়মটা মানতে বাধ্য করে। প্রজেক্ট এক ফোল্ডারের চেয়ে বড় হলে package নিয়ে ভালোভাবে শিখবে।

**Why no dates, times or account PINs?** A real transaction stores `LocalDateTime.now()`, and a real bank asks for a PIN or password. Dates would make `Main` print something different on every run, so you couldn't compare your output with this README, and a PIN would make the demo longer without teaching new OOP ideas. Both are good extensions once the core is clear.

> **বাংলায়:** **তারিখ, সময় বা PIN নেই কেন?** আসল লেনদেনে `LocalDateTime.now()` রাখা হয়, আর আসল ব্যাংক PIN বা পাসওয়ার্ড চায়। তারিখ থাকলে `Main` প্রতিবার আলাদা কিছু প্রিন্ট করত, আর তুমি তোমার আউটপুট এই README-র সাথে মেলাতে পারতে না; আর PIN যোগ করলে ডেমো লম্বা হতো, কিন্তু নতুন কোনো OOP ধারণা শেখা হতো না। মূল অংশটা পরিষ্কার হয়ে গেলে দুটোই ভালো এক্সটেনশন।

---

## 10. Ideas for extending it

- A new account type for students: tiny opening deposit, a limit per withdrawal. → **Exercise 1**
- Filters and totals for the statement: only withdrawals, search by note, a mini statement. → **Exercise 2**
- Transfers between two accounts, where a failed transfer moves no money at all. → **Exercise 3**
- An ATM with a daily limit, a "notes only" rule and its own checked exception. → **Exercise 4**
- A fixed deposit account: money locked for 3, 6 or 12 months, higher interest, a penalty for breaking it early. → **Exercise 5**
- More ideas: a loan account with monthly instalments (EMI); a PIN check before every withdrawal; a monthly service charge for current accounts; joint accounts with two holders; saving the accounts to a text file (see `05-Advanced/03-File-IO`); low-balance SMS alerts with the Observer pattern (see `06-Design-Patterns/04-Observer`); `BigDecimal` instead of `double`.

> **বাংলায়:** প্রথম পাঁচটি আইডিয়াই `Exercises.md`-এর পাঁচটি অনুশীলনী: শিক্ষার্থীদের জন্য নতুন অ্যাকাউন্ট (অল্প টাকায় খোলা যায়, প্রতিবার তোলার সীমা আছে); স্টেটমেন্টের জন্য ফিল্টার আর যোগফল (শুধু উত্তোলন, নোট দিয়ে খোঁজা, মিনি স্টেটমেন্ট); দুটি অ্যাকাউন্টের মধ্যে টাকা পাঠানো, যেখানে ব্যর্থ হলে এক টাকাও সরে না; দৈনিক সীমা আর "শুধু নোট" নিয়মসহ একটি ATM, নিজের checked exception সহ; আর ফিক্সড ডিপোজিট, যেখানে টাকা ৩, ৬ বা ১২ মাসের জন্য আটকে থাকে, সুদ বেশি, আর আগে ভাঙলে জরিমানা। এর বাইরেও চেষ্টা করতে পারো: মাসিক কিস্তিসহ লোন অ্যাকাউন্ট, প্রতিবার তোলার আগে PIN যাচাই, কারেন্ট অ্যাকাউন্টে মাসিক সার্ভিস চার্জ, দুজন মালিকের যৌথ অ্যাকাউন্ট, অ্যাকাউন্টগুলো টেক্সট ফাইলে সেভ করা, Observer pattern দিয়ে কম ব্যালেন্সের SMS, বা `double`-এর বদলে `BigDecimal`।

---

## 11. Quick revision notes

- **Abstract class** (`Account`): can't be instantiated; holds shared fields and code; forces children to implement the `abstract` methods.
- **Inheritance:** `extends Account` + `super(...)` as the first line of the child's constructor.
- **Interface** (`InterestBearing`): a contract for a capability; `implements` signs it; test with `instanceof`.
- **Polymorphism:** `getAvailableToWithdraw()` is called through an `Account` reference, but the real object's version runs.
- **Template method idea:** `final withdraw()` fixes the steps; the children fill in one step.
- **Encapsulation:** `private balance`, no setter; collections returned read-only (`Collections.unmodifiableList`) or as copies.
- **Immutable object** (`Transaction`): all fields `final`, no setters.
- **static** counters for ids (`ACC-1001`, `T0001`); **static final** for rules (`MINIMUM_BALANCE`).
- **Overloading:** `deposit(amount)` and `deposit(amount, note)`.
- **Checked** exception (`extends Exception`) for business events; **unchecked** (`IllegalArgumentException`) for bad values.
- **Order of steps matters:** validate → then change state. A refused withdrawal changes nothing; a rejected account uses no number.
- **Enum** (`TransactionType`) = a fixed set of constants; typos become compile errors.
- **LinkedHashMap** = fast lookup by key + insertion order.
- **Streams:** `sorted(Comparator...)`, `mapToDouble(...).sum()`, `filter(...).count()`, `toList()`.

> **বাংলায়:** এক নজরে মনে রাখো: **abstract ক্লাসের** অবজেক্ট বানানো যায় না; এটা শেয়ার করা field আর কোড রাখে, আর child-দের abstract মেথড লিখতে বাধ্য করে। **Inheritance**-এ child-এর কনস্ট্রাক্টরের প্রথম লাইনে `super(...)`। **Interface** একটি ক্ষমতার চুক্তি, `instanceof` দিয়ে যাচাই করা যায়। **Polymorphism**-এ `Account` রেফারেন্স দিয়ে ডাকলেও আসল অবজেক্টের মেথডটাই চলে। `final withdraw()` ধাপগুলো ঠিক করে দেয়, child শুধু একটি ধাপ পূরণ করে।
>
> `balance` private, কোনো setter নেই; collection ফেরত দেওয়া হয় read-only বা কপি হিসেবে। `Transaction` immutable। id-র জন্য **static** কাউন্টার, নিয়মের জন্য **static final**। ব্যবসায়িক ঘটনার জন্য **checked** exception, ভুল মানের জন্য **unchecked**। **ধাপের ক্রম** গুরুত্বপূর্ণ: আগে যাচাই, তারপর অবস্থা বদলানো; তাই বাতিল হওয়া উত্তোলন কিছুই বদলায় না, আর বাতিল হওয়া অ্যাকাউন্ট কোনো নম্বর খরচ করে না।

---

## Next step

1. Run `Main.java` and read its output section by section next to section 7 of this README.
2. Run `Practice.java` and try to break it: wrong account numbers, letters instead of numbers, withdrawals that are too big, an overdraft limit of 500000.
3. Open **`Exercises.md`** and build the 5 feature extensions on your own.
4. Tell me **"I finished the Bank Management System exercises"** when you're done, and I'll review your code.
5. Then move on to the next project: [02 · Student Management System](../02-Student-Management-System/README.md).

> **বাংলায়:** প্রথমে `Main.java` রান করো, আর এই README-র ৭ নম্বর অংশ পাশে রেখে আউটপুট অংশ ধরে ধরে পড়ো। তারপর `Practice.java` চালিয়ে প্রোগ্রামটা ভাঙার চেষ্টা করো: ভুল অ্যাকাউন্ট নম্বর, সংখ্যার জায়গায় অক্ষর, খুব বড় অঙ্কের উত্তোলন, বা 500000 টাকার ওভারড্রাফট সীমা দিয়ে দেখো। এরপর **`Exercises.md`** খুলে ৫টি নতুন ফিচার নিজে নিজে তৈরি করো। শেষ হলে আমাকে বলো **"I finished the Bank Management System exercises"**, আমি তোমার কোড রিভিউ করব। তারপর পরের প্রজেক্ট [02 · Student Management System](../02-Student-Management-System/README.md)-এ যাও।
