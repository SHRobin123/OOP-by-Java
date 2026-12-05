# 02 · Object: Solutions

⚠️ **Spoiler warning.** Try each exercise on your own first. Struggling with a problem is where most of the learning happens; reading a solution before you've tried only feels like learning. Open a solution when you've finished an exercise (to compare) or when you've been stuck for a good while (and then try again without looking).

> **বাংলায়:** **সাবধান, এখানে সমাধান আছে।** প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো। কোনো সমস্যার সাথে লড়াই করার সময়ই সবচেয়ে বেশি শেখা হয়; চেষ্টা না করে সমাধান পড়লে শুধু মনে হয় শিখছ। সমাধান খুলবে অনুশীলনী শেষ করার পর (মিলিয়ে দেখতে), অথবা অনেকক্ষণ আটকে থাকার পর (তারপর না দেখে আবার নিজে চেষ্টা করবে)।

Exercises 1 and 5 use the `BankAccount.java` that is already in this folder, so there's no need to repeat it here.

> **বাংলায়:** অনুশীলনী ১ আর ৫ এই ফোল্ডারে আগে থেকেই থাকা `BankAccount.java` ব্যবহার করে, তাই এখানে সেটা আবার দেখানো হয়নি।

---

## Exercise 1: Family Bank Accounts

**`Exercise1.java`**

```java
// Main class: uses the BankAccount class from this folder.
public class Exercise1 {

    public static void main(String[] args) {
        // 1. Three accounts: three objects, three "new"s
        BankAccount myAccount = new BankAccount("Tanvir Ahmed", 2001);
        BankAccount fatherAccount = new BankAccount("Abdul Karim", 2002);
        BankAccount sisterAccount = new BankAccount("Mitu Akter", 2003);

        // 2. Deposits
        myAccount.deposit(3000);
        fatherAccount.deposit(25000);
        sisterAccount.deposit(1500);

        // 3. One normal withdrawal, one that is too big
        fatherAccount.withdraw(4000);
        sisterAccount.withdraw(2000);       // she only has 1500.0: refused

        // 4. Show every account
        System.out.println();
        myAccount.showDetails();
        fatherAccount.showDetails();
        sisterAccount.showDetails();

        // 5. Total money: read each balance field with the dot operator
        double total = myAccount.balance + fatherAccount.balance + sisterAccount.balance;
        System.out.println("Total in all three accounts: " + total + " Tk");
    }
}
```

**Output** (`java Exercise1.java`):

```
Tanvir Ahmed deposited 3000.0 Tk. Balance: 3000.0 Tk
Abdul Karim deposited 25000.0 Tk. Balance: 25000.0 Tk
Mitu Akter deposited 1500.0 Tk. Balance: 1500.0 Tk
Abdul Karim withdrew 4000.0 Tk. Balance: 21000.0 Tk
Mitu Akter tried to withdraw 2000.0 Tk: insufficient balance!

Account 2001 | Tanvir Ahmed | Balance: 3000.0 Tk
Account 2002 | Abdul Karim | Balance: 21000.0 Tk
Account 2003 | Mitu Akter | Balance: 1500.0 Tk
Total in all three accounts: 25500.0 Tk
```

**Key idea:** three `new`s give three independent objects. The dot operator is used two ways: to **call a method** on one object (`fatherAccount.withdraw(4000)`) and to **read a field** (`myAccount.balance`). Notice that `Exercise1.java` never mentions `BankAccount.java`: because both files are in the same folder, Java finds the class by itself. That's the power of a model class: write it once, use it from any Main class.

> **বাংলায়:** তিনবার `new` মানে তিনটি স্বাধীন অবজেক্ট। ডট অপারেটর এখানে দুইভাবে ব্যবহার হয়েছে: একটি অবজেক্টের ওপর **মেথড call** করতে (`fatherAccount.withdraw(4000)`) আর **field পড়তে** (`myAccount.balance`)। খেয়াল করো, `Exercise1.java`-তে কোথাও `BankAccount.java`-র নাম নেই; দুটো ফাইল একই ফোল্ডারে আছে বলে জাভা নিজেই ক্লাসটি খুঁজে নেয়। Model class-এর শক্তি এটাই: একবার লেখো, যেকোনো Main class থেকে ব্যবহার করো।

---

## Exercise 2: Predict the Output

**Output** (`java Exercise2.java`):

```
Arrow 70
Blaze 75
Arrow 70
true
false
Arrow Storm Storm
null 0
```

**Explanation:**

- There are only **two** `Hero` objects before `d`: one made for `a`, one for `b`. `Hero c = a;` makes no object; `c` is a second name for Arrow.
- `c.health = c.health - 30;` changes **Arrow** (through `c`) from 100 to 70. So `a.health` is 70 too.
- `b.health = a.health + 5;` → 70 + 5 = 75.
- Lines 1 and 3 print the same object twice: `Arrow 70`.
- `a == c` → `true` (same object). `a == b` → `false` (different objects).
- `c = b;` moves `c` to point at Blaze. `c.name = "Storm";` therefore renames **Blaze**. `a` (Arrow) is untouched. So: `Arrow Storm Storm`.
- `d` is a brand-new `Hero` whose fields were never set, so it shows the default values: `null` and `0`.

Memory just before `d` is created:

```
   STACK          HEAP
  +-----+        +--------------+
  |  a -+------> | name  Arrow  |
  +-----+        | health 70    |
  |  b -+--+     +--------------+
  +-----+  |     +--------------+
  |  c -+--+---> | name  Storm  |
  +-----+        | health 75    |
                 +--------------+
```

**Key idea:** count the `new`s to count the objects. Assigning one reference to another (`c = a;`, `c = b;`) only moves an arrow; it never copies an object.

> **বাংলায়:** `d`-এর আগে `Hero` অবজেক্ট মাত্র **দুটি**: একটি `a`-এর জন্য, একটি `b`-এর জন্য। `Hero c = a;` কোনো অবজেক্ট বানায় না; `c` হলো Arrow-এর দ্বিতীয় নাম। তাই `c` দিয়ে health ৩০ কমালে **Arrow**-এরই health কমে ৭০ হয়, আর `b.health` হয় ৭০ + ৫ = ৭৫। `a == c` হলো `true` (একই অবজেক্ট), `a == b` হলো `false`। এরপর `c = b;` লিখলে `c`-এর তীর ঘুরে Blaze-এর দিকে যায়, তাই `c.name = "Storm";` আসলে **Blaze**-এর নাম বদলায়; Arrow যেমন ছিল তেমনই থাকে। আর `d` একদম নতুন অবজেক্ট, যার field কেউ সেট করেনি, তাই default value দেখায়: `null` আর `0`। মূল কথা: অবজেক্ট গুনতে `new` গোনো। এক reference-কে আরেকটিতে assign করলে শুধু তীরচিহ্ন সরে, অবজেক্ট কখনো কপি হয় না।

---

## Exercise 3: A Model Class and Its Main Class: Library

**`LibraryBook.java`**

```java
// Model class: one book in a library. No main method.
public class LibraryBook {

    String title;
    String author;
    boolean isBorrowed;     // default false: a new book is on the shelf
    int borrowCount;        // default 0

    LibraryBook(String bookTitle, String bookAuthor) {
        title = bookTitle;
        author = bookAuthor;
    }

    void borrow() {
        if (isBorrowed) {
            System.out.println("Sorry, " + title + " is already borrowed.");
        } else {
            isBorrowed = true;
            borrowCount = borrowCount + 1;
            System.out.println("You borrowed " + title + ".");
        }
    }

    void giveBack() {
        if (!isBorrowed) {
            System.out.println(title + " was not borrowed.");
        } else {
            isBorrowed = false;
            System.out.println("You returned " + title + ".");
        }
    }

    void showStatus() {
        System.out.println(title + " by " + author + " | borrowed: " + isBorrowed
                + " | times borrowed: " + borrowCount);
    }
}
```

**`Exercise3.java`**

```java
// Main class: creates LibraryBook objects and uses them.
//
// Running "java LibraryBook.java" gives:
//   error: can't find main(String[]) or main() method in class: LibraryBook
// because LibraryBook is a model class: it describes a book but has no
// main method, so Java doesn't know where to start. Exercise3 is the
// Main class, so that's the one we run.
public class Exercise3 {

    public static void main(String[] args) {
        LibraryBook book1 = new LibraryBook("Lalsalu", "Syed Waliullah");
        LibraryBook book2 = new LibraryBook("Head First Java", "Kathy Sierra");

        book1.borrow();
        book1.borrow();
        book2.giveBack();
        book1.giveBack();
        book1.borrow();
        book1.showStatus();
        book2.showStatus();
    }
}
```

**Output:**

```
You borrowed Lalsalu.
Sorry, Lalsalu is already borrowed.
Head First Java was not borrowed.
You returned Lalsalu.
You borrowed Lalsalu.
Lalsalu by Syed Waliullah | borrowed: true | times borrowed: 2
Head First Java by Kathy Sierra | borrowed: false | times borrowed: 0
```

**Key idea:** the split between the two classes. `LibraryBook` knows *how a book behaves* (the rules for borrowing and returning) but never decides *what happens in this program*. `Exercise3` is the Main class: it creates the books and decides the order of events. `isBorrowed` and `borrowCount` don't need to be set in the constructor, because a new book should start with exactly their default values, `false` and `0`. `!isBorrowed` means "not borrowed".

> **বাংলায়:** মূল বিষয় হলো দুই ক্লাসের দায়িত্ব ভাগ। `LibraryBook` জানে *একটি বই কেমন আচরণ করে* (ধার দেওয়া আর ফেরত নেওয়ার নিয়ম), কিন্তু *এই প্রোগ্রামে কী ঘটবে* তা ঠিক করে না। `Exercise3` হলো Main class: সে বইগুলো বানায় আর ঘটনার ক্রম ঠিক করে। `isBorrowed` আর `borrowCount` constructor-এ সেট করার দরকার নেই, কারণ নতুন বই ঠিক এদের default value (`false` আর `0`) দিয়েই শুরু হওয়া উচিত। `!isBorrowed` মানে "ধার দেওয়া হয়নি"। আর `java LibraryBook.java` চালালে error আসে, কারণ model class-এ `main` নেই, তাই জাভা জানে না কোথা থেকে শুরু করবে।

---

## Exercise 4: Find and Fix the Bugs

**`Exercise4.java`** (fixed)

```java
public class Exercise4 {
    public static void main(String[] args) {
        Wallet tania = new Wallet("Tania", 500.0);   // FIX 1: "new" was missing; without it Java looks for a METHOD named Wallet
        tania.show();

        Wallet rafi = new Wallet("Rafi", 0);         // FIX 2: rafi had no object at all ("might not have been initialized")
        rafi.addMoney(200);
        rafi.show();

        tania.addMoney(100);                         // FIX 3: was Wallet.addMoney(100); call it on an OBJECT, not on the class
        tania.show();

        Wallet guest = new Wallet("Guest", 0);       // FIX 4: the only constructor needs (String, double)
        guest.show();

        Wallet lost = null;
        if (lost != null) {                          // FIX 5: never use a null reference; check first
            lost.show();
        } else {
            System.out.println("lost points to no wallet.");
        }
    }
}

class Wallet {
    String owner;
    double money;

    Wallet(String walletOwner, double startingMoney) {
        owner = walletOwner;
        money = startingMoney;
    }

    void addMoney(double amount) {
        money = money + amount;
    }

    void show() {
        System.out.println(owner + " has " + money + " Tk");
    }
}
```

**Output:**

```
Tania has 500.0 Tk
Rafi has 200.0 Tk
Tania has 600.0 Tk
Guest has 0.0 Tk
lost points to no wallet.
```

**What Java showed, round by round:**

1. First compile: `cannot find symbol … symbol: method Wallet(String,double)`, `non-static method addMoney(double) cannot be referenced from a static context`, and `constructor Wallet in class Wallet cannot be applied to given types;`.
2. Second compile: `variable rafi might not have been initialized`.
3. Then it compiled, ran four lines, and crashed: `java.lang.NullPointerException: Cannot invoke "Wallet.show()" because "<local4>" is null`, at line 17.

**Key idea:** each bug is one rule about objects. You need `new` to create an object; a reference must point to an object before you use it; methods like `addMoney` belong to *objects*, not to the class; `new` must match a constructor; and a `null` reference must be checked before use. Why `Wallet("Rafi", 0)` with an `int` 0? Java converts `0` to `0.0` automatically for the `double` parameter; `0.0` works just as well. (`<local4>` is `lost`: Java numbers the local variables of `main`, starting with `args` as `<local0>`.)

> **বাংলায়:** প্রতিটি বাগ অবজেক্টের একটি করে নিয়ম শেখায়: অবজেক্ট বানাতে `new` লাগে; ব্যবহারের আগে reference-কে কোনো অবজেক্টের দিকে নির্দেশ করাতে হয়; `addMoney`-এর মতো মেথড *অবজেক্টের*, ক্লাসের নয়; `new`-এর সাথে কোনো একটি constructor মিলতে হবে; আর `null` reference ব্যবহারের আগে পরীক্ষা করে নিতে হয়। কম্পাইলার প্রথম দফায় তিনটি, দ্বিতীয় দফায় একটি ভুল দেখিয়েছে, আর শেষেরটা ধরা পড়েছে রান করার সময় NullPointerException হিসেবে। `Wallet("Rafi", 0)`-তে `int` 0 দেওয়া যায়, কারণ `double` parameter-এর জন্য জাভা নিজেই `0`-কে `0.0` বানিয়ে নেয়। (`<local4>` হলো `lost`: জাভা `main`-এর local variable-গুলোকে নম্বর দেয়, `args` থেকে `<local0>` শুরু করে।)

---

## Exercise 5: The Richest Customer

**`Exercise5.java`**

```java
// Main class: an array of BankAccount objects and a reference to the richest one.
public class Exercise5 {

    public static void main(String[] args) {
        // 1. An array of 4 references, each pointing to a new BankAccount object
        BankAccount[] accounts = {
            new BankAccount("Rahim Uddin", 1001),
            new BankAccount("Karim Hossain", 1002),
            new BankAccount("Sabbir Hossain Robin", 1003),
            new BankAccount("Tania Akter", 1004)
        };

        // 2. Deposit a different amount into each account
        double[] deposits = {5000, 12000, 8000, 3000};
        for (int i = 0; i < accounts.length; i++) {
            accounts[i].deposit(deposits[i]);
        }

        // 3. Find the richest account. No "new": richest just points
        //    to one of the objects that already exist.
        BankAccount richest = accounts[0];
        for (int i = 1; i < accounts.length; i++) {
            if (accounts[i].balance > richest.balance) {
                richest = accounts[i];
            }
        }

        // 4. Print the richest customer
        System.out.println("Richest: " + richest.ownerName + " with " + richest.balance + " Tk");

        // 5. 10% loyalty bonus, given ONLY through the richest reference
        richest.deposit(richest.balance * 10 / 100);

        // 6. Print through the array: accounts[1] shows the bonus too,
        //    because accounts[1] and richest point to the SAME object.
        for (int i = 0; i < accounts.length; i++) {
            accounts[i].showDetails();
        }

        // 7. Answers
        // (a) The program creates exactly 4 BankAccount objects: one per "new".
        //     "BankAccount richest = accounts[0];" creates no object.
        // (b) At the end, accounts[1] and richest both refer to Karim's account.
        // (c) Memory at the end:
        //
        //   STACK (main)        HEAP
        //   +------------+     +------+------+------+------+
        //   | accounts  -+---->| [0]  | [1]  | [2]  | [3]  |   an array of 4 references
        //   +------------+     +--|---+--|---+--|---+--|---+
        //   | richest   -+--+     |      |      |      |
        //   +------------+  |     v      v      v      v
        //                   |   Rahim  Karim Robin   Tania   4 BankAccount objects
        //                   |            ^
        //                   +------------+
    }
}
```

**Output:**

```
Rahim Uddin deposited 5000.0 Tk. Balance: 5000.0 Tk
Karim Hossain deposited 12000.0 Tk. Balance: 12000.0 Tk
Sabbir Hossain Robin deposited 8000.0 Tk. Balance: 8000.0 Tk
Tania Akter deposited 3000.0 Tk. Balance: 3000.0 Tk
Richest: Karim Hossain with 12000.0 Tk
Karim Hossain deposited 1200.0 Tk. Balance: 13200.0 Tk
Account 1001 | Rahim Uddin | Balance: 5000.0 Tk
Account 1002 | Karim Hossain | Balance: 13200.0 Tk
Account 1003 | Sabbir Hossain Robin | Balance: 8000.0 Tk
Account 1004 | Tania Akter | Balance: 3000.0 Tk
```

**Bonus answer:** with `BankAccount[] accounts = new BankAccount[4];` and only three slots filled, the loop deposits into the first three accounts and then crashes:

```
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "BankAccount.deposit(double)" because "<local1>[<local3>]" is null
```

`new BankAccount[4]` creates an array of 4 **references**, not 4 accounts. Every slot starts as `null` (the default for a class type), and a slot stays `null` until you put `new BankAccount(...)` in it. `<local1>[<local3>]` means `accounts[i]`.

**Key idea:** an array of objects is really an array of **references**. `richest = accounts[i];` copies a reference, so `richest` and `accounts[1]` are two names for Karim's one account; the bonus given through one is visible through the other. This "find it, keep a reference, then change it" pattern is everywhere in real software: find the user who's logged in, find the product in the cart, then update it.

**Alternative:** you could remember the **index** of the richest account (`int richestIndex = 1;`) and write `accounts[richestIndex].deposit(...)`. That works too, but keeping a reference is more direct, and it's the idea this exercise is practising.

> **বাংলায়:** অবজেক্টের array আসলে **reference-এর** array। `richest = accounts[i];` শুধু একটি reference কপি করে, তাই `richest` আর `accounts[1]` হলো Karim-এর একটিমাত্র অ্যাকাউন্টের দুটি নাম; একটি দিয়ে বোনাস দিলে অন্যটি দিয়েও দেখা যায়। প্রোগ্রাম মোট ৪টি অবজেক্ট বানায়, প্রতিটি `new`-এর জন্য একটি। "খুঁজে বের করো, reference রেখে দাও, তারপর বদলাও": আসল সফটওয়্যারে এই প্যাটার্ন সব জায়গায় (লগইন করা ইউজার খোঁজা, কার্টের পণ্য খোঁজা, তারপর আপডেট করা)। চাইলে richest অ্যাকাউন্টের **index** মনে রেখেও (`int richestIndex`) কাজটা করা যায়, তবে reference রাখাটাই বেশি সরাসরি।
>
> বোনাস প্রশ্নের উত্তর: `new BankAccount[4]` আসলে ৪টি অ্যাকাউন্ট নয়, ৪টি **reference**-এর ঘর বানায়। প্রতিটি ঘর শুরুতে `null` (ক্লাস টাইপের default), আর `new BankAccount(...)` না রাখা পর্যন্ত `null`-ই থাকে। তাই চতুর্থ ঘরে পৌঁছে `deposit` call করতেই NullPointerException হয়। মেসেজের `<local1>[<local3>]` মানে `accounts[i]`।
