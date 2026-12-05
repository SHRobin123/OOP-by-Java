# 02 · Object: Exercises

**How to work on these**

- Create one file per exercise **in this folder**: `Exercise1.java`, `Exercise2.java`, … `Exercise5.java`.
- The class name must match the file name: `Exercise1.java` contains `public class Exercise1`.
- If an exercise needs extra classes, give them names that aren't already used by a file in this folder (or put them in their own file). For example, `BankAccount`, `Customer` and `Driver` are already taken here.
- Run each one with `java Exercise1.java` (or the **Run** link in VS Code).
- Try on your own first. If you're stuck, re-read the README before asking.
- When you've finished, tell me **"I finished the Object exercises"** and I'll review your code.

> **বাংলায়:** প্রতিটি অনুশীলনীর জন্য এই ফোল্ডারে আলাদা ফাইল বানাও: `Exercise1.java`, `Exercise2.java` … `Exercise5.java`। ক্লাসের নাম আর ফাইলের নাম একই হতে হবে। কোনো অনুশীলনীতে বাড়তি ক্লাস লাগলে এমন নাম দাও যা এই ফোল্ডারের কোনো ফাইলে আগে থেকে ব্যবহার হয়নি (যেমন `BankAccount`, `Customer`, `Driver` এখানে আগেই আছে), অথবা ক্লাসটি নিজের আলাদা ফাইলে রাখো। আগে নিজে চেষ্টা করো; আটকে গেলে README আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Family Bank Accounts ⭐ (Easy)

Use the `BankAccount` class that is **already in this folder**. Don't copy it and don't change it: your `Exercise1.java` can use it directly, just like `Main.java` does.

Write `Exercise1.java` (a Main class) that:

1. creates **3** accounts: one for you and one each for two family members (account numbers `2001`, `2002`, `2003`),
2. deposits a different amount into each,
3. withdraws from one account, and tries to withdraw **too much** from another,
4. prints all three with `showDetails()`,
5. prints the **total** money in the three accounts, by reading each `balance` field with the dot operator.

Example output (your names and amounts will differ):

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

> **বাংলায়:** এই ফোল্ডারে **আগে থেকেই থাকা** `BankAccount` ক্লাসটি ব্যবহার করো; কপি করবে না, বদলাবেও না। `Main.java`-এর মতোই তোমার `Exercise1.java` সরাসরি এটা ব্যবহার করতে পারবে। তোমার নিজের আর পরিবারের দুজনের জন্য মোট **৩টি** অ্যাকাউন্ট বানাও (নম্বর `2001`, `2002`, `2003`), প্রত্যেকটিতে আলাদা অঙ্কের টাকা জমা দাও, একটি থেকে টাকা তোলো আর আরেকটি থেকে **বেশি** টাকা তোলার চেষ্টা করো, `showDetails()` দিয়ে তিনটিই প্রিন্ট করো, আর ডট অপারেটর দিয়ে প্রতিটির `balance` পড়ে তিন অ্যাকাউন্টের **মোট** টাকা প্রিন্ট করো।

---

## Exercise 2: Predict the Output ⭐ (Easy)

**Do not run this first.** Read it and write down exactly what it prints, line by line. Drawing small stack/heap boxes on paper helps a lot.

```java
public class Exercise2 {
    public static void main(String[] args) {
        Hero a = new Hero();
        a.name = "Arrow";
        a.health = 100;

        Hero b = new Hero();
        b.name = "Blaze";

        Hero c = a;
        c.health = c.health - 30;
        b.health = a.health + 5;

        System.out.println(a.name + " " + a.health);
        System.out.println(b.name + " " + b.health);
        System.out.println(c.name + " " + c.health);
        System.out.println(a == c);
        System.out.println(a == b);

        c = b;
        c.name = "Storm";
        System.out.println(a.name + " " + b.name + " " + c.name);

        Hero d = new Hero();
        System.out.println(d.name + " " + d.health);
    }
}

class Hero {
    String name;
    int health;
}
```

1. Put your prediction as a comment at the top of `Exercise2.java`.
2. Paste the code below it and run it.
3. For every line you got wrong, write one sentence explaining why the real output is different.

(Careful: how many `Hero` objects are there before `d`? Count the `new`s, not the variables. 🙂)

> **বাংলায়:** **আগে রান করো না।** কোডটি পড়ে লাইন ধরে ধরে লেখো ঠিক কী প্রিন্ট হবে। কাগজে ছোট ছোট stack/heap বাক্স এঁকে নিলে অনেক সুবিধা হবে। তোমার অনুমান `Exercise2.java`-এর শুরুতে কমেন্টে লেখো, তারপর কোড পেস্ট করে রান করো। যেখানে ভুল হয়েছে, সেখানে এক বাক্যে লেখো কেন আসল আউটপুট আলাদা। সাবধান: `d`-এর আগে কয়টি `Hero` অবজেক্ট আছে? ভেরিয়েবল নয়, `new` গোনো!

---

## Exercise 3: A Model Class and Its Main Class: Library ⭐⭐ (Medium)

Write a library system with **two files**:

**`LibraryBook.java`** (the model class, **no** `main`):

- fields: `title`, `author`, `isBorrowed` (a new book is on the shelf), `borrowCount` (starts at 0)
- a constructor that takes the title and the author
- `borrow()`: if the book is already borrowed, print `Sorry, <title> is already borrowed.`; otherwise mark it borrowed, add 1 to `borrowCount` and print `You borrowed <title>.`
- `giveBack()`: if the book isn't borrowed, print `<title> was not borrowed.`; otherwise mark it as returned and print `You returned <title>.`
- `showStatus()`: prints one line, as in the output below

**`Exercise3.java`** (the Main class): create two books, *Lalsalu* by Syed Waliullah and *Head First Java* by Kathy Sierra, and run exactly these calls:

```java
book1.borrow();
book1.borrow();
book2.giveBack();
book1.giveBack();
book1.borrow();
book1.showStatus();
book2.showStatus();
```

Expected output:

```
You borrowed Lalsalu.
Sorry, Lalsalu is already borrowed.
Head First Java was not borrowed.
You returned Lalsalu.
You borrowed Lalsalu.
Lalsalu by Syed Waliullah | borrowed: true | times borrowed: 2
Head First Java by Kathy Sierra | borrowed: false | times borrowed: 0
```

Finally, run `java LibraryBook.java`. Copy the error into a comment at the top of `Exercise3.java` and explain in one sentence why it happens.

> **বাংলায়:** **দুটি ফাইল** দিয়ে একটি লাইব্রেরি সিস্টেম লেখো। `LibraryBook.java` হবে model class (এতে `main` থাকবে **না**): field থাকবে `title`, `author`, `isBorrowed` (নতুন বই তাকেই থাকে) আর `borrowCount` (শুরুতে 0); একটি constructor, যা শিরোনাম আর লেখকের নাম নেবে; `borrow()` বই আগেই ধার দেওয়া থাকলে দুঃখিত বলবে, নাহলে ধার দিয়ে `borrowCount` এক বাড়াবে; `giveBack()` বই ধার দেওয়া না থাকলে সেটা জানাবে, নাহলে ফেরত নেবে; আর `showStatus()` ওপরের আউটপুটের মতো এক লাইন প্রিন্ট করবে। `Exercise3.java` হবে Main class: দুটি বই বানিয়ে হুবহু ওপরের call-গুলো চালাও। শেষে `java LibraryBook.java` রান করে যে error আসে সেটা `Exercise3.java`-এর শুরুতে কমেন্টে লেখো, আর এক বাক্যে ব্যাখ্যা করো কেন এমন হয়।

---

## Exercise 4: Find and Fix the Bugs ⭐⭐ (Medium)

This program has **5 mistakes**. Four stop it from compiling; one only shows up when it **runs**. Copy it into `Exercise4.java` and fix every mistake. **Change only the `main` method**, not the `Wallet` class. Next to each fix, add a comment saying what was wrong.

```java
public class Exercise4 {
    public static void main(String[] args) {
        Wallet tania = Wallet("Tania", 500.0);
        tania.show();

        Wallet rafi;
        rafi.addMoney(200);
        rafi.show();

        Wallet.addMoney(100);
        tania.show();

        Wallet guest = new Wallet();
        guest.show();

        Wallet lost = null;
        lost.show();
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

When everything is fixed, it must print **exactly**:

```
Tania has 500.0 Tk
Rafi has 200.0 Tk
Tania has 600.0 Tk
Guest has 0.0 Tk
lost points to no wallet.
```

**Tip:** the compiler reports the mistakes in two rounds, and the last one only appears after the program compiles. For the last line of output, don't delete `lost`: keep `Wallet lost = null;` and make the program handle it safely.

> **বাংলায়:** এই প্রোগ্রামে **৫টি ভুল** আছে। চারটির কারণে কম্পাইল হয় না; একটি ধরা পড়ে শুধু **রান** করার সময়। কোডটি `Exercise4.java`-তে কপি করে সব ভুল ঠিক করো। **শুধু `main` মেথড বদলাবে**, `Wallet` ক্লাস নয়। প্রতিটি সংশোধনের পাশে কমেন্টে লেখো কী ভুল ছিল। সব ঠিক হলে হুবহু ওপরের আউটপুট আসতে হবে। কম্পাইলার ভুলগুলো দুই দফায় দেখাবে, আর শেষেরটা আসবে প্রোগ্রাম কম্পাইল হওয়ার পর, রান করার সময়। শেষ লাইনের জন্য `lost` মুছে ফেলবে না: `Wallet lost = null;` রেখেই এমনভাবে লেখো যেন প্রোগ্রাম নিরাপদে সামলায়।

---

## Exercise 5: The Richest Customer ⭐⭐⭐ (Challenging)

Use the `BankAccount` class from this folder again.

1. Create an **array** `BankAccount[] accounts` holding 4 new accounts: Rahim Uddin (1001), Karim Hossain (1002), Sabbir Hossain Robin (1003), Tania Akter (1004).
2. Make a second array `double[] deposits = {5000, 12000, 8000, 3000};` and use **one loop** to deposit `deposits[i]` into `accounts[i]`.
3. Use another loop to find the account with the highest balance. Keep it in a variable `BankAccount richest`. **You may not use `new` in this step.**
4. Print `Richest: <name> with <balance> Tk`.
5. Give a 10% loyalty bonus by calling `deposit` **through `richest` only**.
6. Print every account with a loop over the **array** (`accounts[i].showDetails()`). The bonus must show up, even though you never wrote `accounts[1]` in step 5.
7. Answer in comments:
   - (a) How many `BankAccount` objects does your program create?
   - (b) At the end, which variables refer to Karim's account?
   - (c) Draw the stack and heap at the end of the program (ASCII art is fine).

Expected output:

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

**Bonus:** create the array with `new BankAccount[4]` instead, fill only the first three slots, and run your loop from step 2. What happens, and why?

> **বাংলায়:** আবারও এই ফোল্ডারের `BankAccount` ক্লাস ব্যবহার করো। ৪টি নতুন অ্যাকাউন্ট নিয়ে একটি **array** `BankAccount[] accounts` বানাও। `double[] deposits = {5000, 12000, 8000, 3000};` নামে দ্বিতীয় একটি array বানিয়ে **একটি লুপ** দিয়ে `accounts[i]`-তে `deposits[i]` জমা দাও। আরেকটি লুপ দিয়ে সবচেয়ে বেশি ব্যালেন্সের অ্যাকাউন্ট খুঁজে `BankAccount richest` ভেরিয়েবলে রাখো; **এই ধাপে `new` ব্যবহার করা যাবে না।** সবচেয়ে ধনী গ্রাহকের নাম প্রিন্ট করো, তারপর **শুধু `richest` দিয়ে** `deposit` call করে ১০% বোনাস দাও। এরপর **array**-এর ওপর লুপ চালিয়ে সব অ্যাকাউন্ট প্রিন্ট করো; ৫ নম্বর ধাপে `accounts[1]` কোথাও না লিখলেও বোনাস দেখা যেতে হবে। শেষে কমেন্টে উত্তর দাও: (ক) প্রোগ্রাম মোট কয়টি `BankAccount` অবজেক্ট বানায়? (খ) শেষে কোন কোন ভেরিয়েবল Karim-এর অ্যাকাউন্টকে নির্দেশ করে? (গ) প্রোগ্রামের শেষে stack আর heap-এর ছবি আঁকো (ASCII-তে হলেই চলবে)। **বোনাস:** array-টি `new BankAccount[4]` দিয়ে বানিয়ে শুধু প্রথম তিনটি ঘর পূরণ করো, তারপর ২ নম্বর ধাপের লুপ চালাও। কী ঘটে, আর কেন?
