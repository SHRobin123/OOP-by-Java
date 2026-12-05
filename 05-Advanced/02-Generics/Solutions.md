# 02 · Generics: Solutions

⚠️ **Spoiler warning.** These are complete solutions. Attempt each exercise on your own **first**, even if you get stuck. Struggling with a problem is where most of the learning happens. Use this file to check your work or to get unstuck on one step, not as a starting point.

> **বাংলায়:** ⚠️ **সতর্কতা:** এখানে সম্পূর্ণ সমাধান দেওয়া আছে। প্রতিটি অনুশীলনী আগে **নিজে** চেষ্টা করো, আটকে গেলেও। নিজে চেষ্টা করার সময়ই সবচেয়ে বেশি শেখা হয়। এই ফাইলটা নিজের কাজ মিলিয়ে দেখতে বা কোনো এক ধাপে আটকে গেলে সাহায্য নিতে ব্যবহার করো, শুরু করার জায়গা হিসেবে নয়।

Your solution doesn't have to match these line for line. If your output is the same and your code is clear, it's correct. Exercises 2, 3 and 5 use the `Pair<K, V>` class that is already in this folder.

> **বাংলায়:** তোমার সমাধান হুবহু এমন হতে হবে না। আউটপুট একই হলে আর কোড পরিষ্কার হলে সেটাও সঠিক। ২, ৩ আর ৫ নম্বর অনুশীলনী এই ফোল্ডারে আগে থেকে থাকা `Pair<K, V>` ক্লাস ব্যবহার করে।

---

## Exercise 1: A Generic Locker ⭐

**`Locker.java`**

```java
// A university locker that can hold ONE item of type T
public class Locker<T> {

    private String owner;
    private T item;                 // null means the locker is empty

    public Locker(String owner) {
        this.owner = owner;
    }

    public void store(T item) {
        this.item = item;
    }

    // Gives the item back AND empties the locker
    public T take() {
        T taken = item;
        item = null;
        return taken;
    }

    public boolean isEmpty() {
        return item == null;
    }

    public String getOwner() {
        return owner;
    }
}
```

**`Exercise1.java`**

```java
public class Exercise1 {

    public static void main(String[] args) {

        // A locker for a book (String) and a locker for cash (Double)
        Locker<String> bookLocker = new Locker<>("Nusrat");
        Locker<Double> cashLocker = new Locker<>("Rahim");

        bookLocker.store("Java: The Complete Reference");
        cashLocker.store(2500.0);

        System.out.println(bookLocker.getOwner() + "'s locker empty? " + bookLocker.isEmpty());
        System.out.println(cashLocker.getOwner() + "'s locker empty?  " + cashLocker.isEmpty());

        String book = bookLocker.take();          // no cast: take() returns a String
        System.out.println(bookLocker.getOwner() + " took: " + book);
        System.out.println(bookLocker.getOwner() + "'s locker empty? " + bookLocker.isEmpty());

        double cash = cashLocker.take();          // returns a Double, unboxed to double
        System.out.println(cashLocker.getOwner() + " took: " + cash
                + " (after adding 500: " + (cash + 500) + ")");
        System.out.println(cashLocker.getOwner() + "'s locker empty?  " + cashLocker.isEmpty());

        // bookLocker.store(100);
        // error: incompatible types: int cannot be converted to String
    }
}
```

**Output**

```
Nusrat's locker empty? false
Rahim's locker empty?  false
Nusrat took: Java: The Complete Reference
Nusrat's locker empty? true
Rahim took: 2500.0 (after adding 500: 3000.0)
Rahim's locker empty?  true
```

**Key idea.** `T` is used for the field, the parameter of `store` and the return type of `take`, so the compiler knows that a `Locker<String>` takes and returns Strings. `take()` saves the item in a local variable *before* setting the field to `null`; if you set it to `null` first, you'd return `null`.

> **বাংলায়:** `T` ব্যবহার হয়েছে field-এ, `store`-এর প্যারামিটারে আর `take`-এর return type-এ, তাই কম্পাইলার জানে `Locker<String>` শুধু String নেয় আর String-ই ফেরত দেয়। `take()`-এ field-কে `null` করার **আগে** জিনিসটা একটা local ভেরিয়েবলে রেখে নিয়েছি; আগে `null` করে ফেললে ফেরত যেত `null`।

---

## Exercise 2: Find and Fix the Bugs ⭐

**`Exercise2.java`** (fixed)

```java
import java.util.ArrayList;

public class Exercise2 {

    // FIX 1: a generic method must declare <T> before the return type
    public static <T> T firstItem(ArrayList<T> list) {
        return list.get(0);
    }

    public static void main(String[] args) {
        ArrayList<Double> prices = new ArrayList<>();     // FIX 2: double -> Double (no primitives)
        prices.add(450.0);
        prices.add(1200.5);

        ArrayList<String> names = new ArrayList<>();
        names.add("Rahim");
        names.add("Karim");                               // FIX 3: a list of String only accepts Strings

        double firstPrice = firstItem(prices);            // FIX 4: firstItem(prices) returns a Double, not a String
        Pair<String, Double> student = new Pair<>("Nusrat", 3.85);   // FIX 5: Pair needs TWO type arguments

        System.out.println("First price: " + firstPrice);
        System.out.println("First name : " + firstItem(names));
        System.out.println("Names      : " + names);
        System.out.println("Student    : " + student);
    }
}
```

**Output**

```
First price: 450.0
First name : Rahim
Names      : [Rahim, Karim]
Student    : Nusrat = 3.85
```

**The five fixes, and what Java really said:**

| # | Bug | Message from the original code | Fix |
|---|---|---|---|
| 1 | `public static T firstItem(…)` | `cannot find symbol` / `symbol: class T` | `public static <T> T firstItem(…)` |
| 2 | `ArrayList<double>` | `unexpected type` / `required: reference` / `found: double` | `ArrayList<Double>` |
| 3 | `names.add(25)` | `incompatible types: int cannot be converted to String` | `names.add("Karim")` |
| 4 | `String firstPrice = firstItem(prices);` | `incompatible types: inference variable T has incompatible bounds` / `equality constraints: Double` / `upper bounds: String,Object` | `double firstPrice` (or `Double firstPrice`) |
| 5 | `Pair<String>` | `wrong number of type arguments; required 2` | `Pair<String, Double>` |

Bugs 1, 2, 3 and 5 appear in the first compile. Bug 4 only appears once the method is correctly generic: Java then works out that `T` is `Double`, and a `Double` can't go into a `String` variable. Notice how *every* bug is caught before the program runs. That's the whole point of generics.

> **বাংলায়:** পাঁচটি সংশোধন: generic method-এ return type-এর আগে `<T>` লেখা; `double`-এর বদলে `Double`; String-এর list-এ সংখ্যা না রেখে `"Karim"` রাখা; `firstItem(prices)` একটা `Double` দেয়, তাই সেটা `String` ভেরিয়েবলে না রেখে `double`-এ রাখা; আর `Pair`-এ দুটি type argument দেওয়া। প্রথম কম্পাইলে ১, ২, ৩ আর ৫ দেখা যায়; মেথডটা ঠিকমতো generic হওয়ার পরেই ৪ নম্বরটা ধরা পড়ে, কারণ তখন জাভা বুঝতে পারে `T` হলো `Double`। খেয়াল করো, *সবগুলো* bug প্রোগ্রাম রান করার আগেই ধরা পড়েছে, আর generics-এর উদ্দেশ্যই এটা।

---

## Exercise 3: Generic Methods for a Social Media Post ⭐⭐

**`Exercise3.java`**

```java
public class Exercise3 {

    public static void main(String[] args) {

        String[] reactions = {"like", "love", "like", "wow", "like", "love"};

        // Integer[], not int[]: a type argument must be a reference type,
        // so T can be Integer but never int, and an int[] is not a T[].
        Integer[] ratings = {5, 4, 5, 3, 5, 4};

        printAll("Reactions", reactions);
        System.out.println("'like' count  : " + countOf(reactions, "like"));
        System.out.println("Last reaction : " + lastItem(reactions));
        System.out.println("Most frequent : " + mostFrequent(reactions));

        System.out.println();
        printAll("Ratings", ratings);
        System.out.println("Count of 5    : " + countOf(ratings, 5));
        System.out.println("Last rating   : " + lastItem(ratings));
        System.out.println("Most frequent : " + mostFrequent(ratings));
    }

    // Print a title, then every item numbered from 1
    public static <T> void printAll(String title, T[] items) {
        System.out.println("=== " + title + " ===");
        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + ". " + items[i]);
        }
    }

    // How many items are equal to target? (equals, not ==)
    public static <T> int countOf(T[] items, T target) {
        int count = 0;
        for (T item : items) {
            if (item.equals(target)) {
                count++;
            }
        }
        return count;
    }

    public static <T> T lastItem(T[] items) {
        return items[items.length - 1];
    }

    // Returns the most frequent item AND how many times it appears.
    // If two items tie, the one that appears first in the array wins.
    public static <T> Pair<T, Integer> mostFrequent(T[] items) {
        T best = items[0];
        int bestCount = 0;
        for (T item : items) {
            int c = countOf(items, item);     // reuse our own generic method
            if (c > bestCount) {
                best = item;
                bestCount = c;
            }
        }
        return new Pair<>(best, bestCount);
    }
}
```

**Output**

```
=== Reactions ===
1. like
2. love
3. like
4. wow
5. like
6. love
'like' count  : 3
Last reaction : love
Most frequent : like = 3

=== Ratings ===
1. 5
2. 4
3. 5
4. 3
5. 5
6. 4
Count of 5    : 3
Last rating   : 4
Most frequent : 5 = 3
```

**Key ideas.**

- Each method is written **once** and works for `String[]` and `Integer[]`. Java infers `T` from the arguments at every call.
- `countOf(ratings, 5)`: the `5` is autoboxed to an `Integer`, so `T` is `Integer` for both arguments.
- `mostFrequent` returns a `Pair<T, Integer>`: a generic method can return a generic type built from its own `T`. Printing it uses `Pair.toString()`, which gives `like = 3`.
- We compare with `equals`, never `==`, because these are objects (remember the `Integer` cache trap from the Collections topic).

**Another way:** `mostFrequent` calls `countOf` for every item, which repeats work. With a `HashMap<T, Integer>` you could count everything in one pass, which matters for millions of reactions but not for six.

> **বাংলায়:** প্রতিটি মেথড **একবার** লেখা, কিন্তু `String[]` আর `Integer[]` দুটোর জন্যই কাজ করে; প্রতিবার ডাকার সময় জাভা argument দেখে `T` ঠিক করে। `countOf(ratings, 5)`-এ `5` autobox হয়ে `Integer` হয়। `mostFrequent` একটা `Pair<T, Integer>` ফেরত দেয়: generic method নিজের `T` দিয়ে তৈরি generic টাইপও ফেরত দিতে পারে। আমরা `==` নয়, `equals` দিয়ে তুলনা করেছি, কারণ এগুলো object। আর `ratings` কে `int[]` রাখা যায় না, কারণ type argument সবসময় reference type হতে হয়। চাইলে `HashMap<T, Integer>` দিয়ে এক লুপেই সব গোনা যেত; ছয়টা আইটেমের জন্য দরকার নেই, তবে লাখ লাখ reaction হলে সেটাই ভালো।

---

## Exercise 4: A Bounded Ledger ⭐⭐

**`Ledger.java`**

```java
import java.util.ArrayList;

// A list of amounts of any NUMBER type (bounded generic class)
public class Ledger<T extends Number> {

    private ArrayList<T> amounts = new ArrayList<>();

    public void add(T amount) {
        amounts.add(amount);
    }

    public double total() {
        double sum = 0;
        for (T a : amounts) {
            sum = sum + a.doubleValue();
        }
        return sum;
    }

    public double average() {
        if (amounts.isEmpty()) {
            return 0;
        }
        return total() / amounts.size();
    }

    // Returns the original T, so an Integer ledger gives back an Integer
    public T largest() {
        T best = amounts.get(0);
        for (T a : amounts) {
            if (a.doubleValue() > best.doubleValue()) {
                best = a;
            }
        }
        return best;
    }

    public int countAbove(double limit) {
        int count = 0;
        for (T a : amounts) {
            if (a.doubleValue() > limit) {
                count++;
            }
        }
        return count;
    }
}
```

**`Exercise4.java`**

```java
public class Exercise4 {

    public static void main(String[] args) {

        // Bank deposits: Ledger<Double>
        Ledger<Double> deposits = new Ledger<>();
        deposits.add(1500.0);
        deposits.add(250.75);
        deposits.add(8000.0);
        deposits.add(999.25);

        // Likes on four posts: Ledger<Integer>
        Ledger<Integer> likes = new Ledger<>();
        likes.add(120);
        likes.add(45);
        likes.add(300);
        likes.add(87);

        printSummary("Bank deposits", deposits, 1000);
        System.out.println();
        printSummary("Post likes", likes, 100);

        int mostLikes = likes.largest();     // an Integer comes back, no cast
        System.out.println();
        System.out.println("Best post got " + mostLikes + " likes");

        // Ledger<String> names = new Ledger<>();
        // error: type argument String is not within bounds of type-variable T
    }

    // A bounded generic METHOD that accepts a ledger of any Number type
    public static <T extends Number> void printSummary(String title, Ledger<T> ledger, int limit) {
        System.out.println("=== " + title + " ===");
        System.out.println("Total     : " + ledger.total());
        System.out.println("Average   : " + ledger.average());
        System.out.println("Largest   : " + ledger.largest());
        System.out.println("Above " + limit + " : " + ledger.countAbove(limit));
    }
}
```

**Output**

```
=== Bank deposits ===
Total     : 10750.0
Average   : 2687.5
Largest   : 8000.0
Above 1000 : 2

=== Post likes ===
Total     : 552.0
Average   : 138.0
Largest   : 300
Above 100 : 2

Best post got 300 likes
```

**Key ideas.**

- `T extends Number` is what allows `a.doubleValue()`. Remove the bound and that line no longer compiles.
- `largest()` compares with `doubleValue()` but returns the **original `T`**, so the likes ledger prints `300` (an `Integer`) while the deposits ledger prints `8000.0` (a `Double`).
- `printSummary` has its own bound: `<T extends Number>`. It could also be written with a wildcard: `printSummary(String title, Ledger<? extends Number> ledger, int limit)`. Both are correct here because the method never needs to *name* `T`.

> **বাংলায়:** `T extends Number` থাকার কারণেই `a.doubleValue()` ডাকা যায়; bound সরিয়ে দিলে ঐ লাইন আর কম্পাইল হবে না। `largest()` তুলনা করে `doubleValue()` দিয়ে, কিন্তু ফেরত দেয় **আসল `T`**, তাই লাইকের ledger দেখায় `300` (Integer) আর ডিপোজিটের ledger দেখায় `8000.0` (Double)। `printSummary`-তেও নিজের bound আছে; চাইলে wildcard দিয়েও লেখা যেত: `Ledger<? extends Number> ledger`। এখানে দুটোই ঠিক, কারণ মেথডের ভেতরে `T`-এর নাম ধরে কোথাও ডাকতে হয় না।

---

## Exercise 5: Undo with a Generic Stack ⭐⭐⭐

**`HistoryStack.java`**

```java
import java.util.ArrayList;

// A generic stack: the LAST item pushed is the FIRST one popped (LIFO)
public class HistoryStack<T> {

    private ArrayList<T> items = new ArrayList<>();   // the end of the list is the top

    public void push(T item) {
        items.add(item);
    }

    // Removes and returns the top item
    public T pop() {
        if (items.isEmpty()) {
            throw new IllegalStateException("Nothing to undo: the stack is empty");
        }
        return items.remove(items.size() - 1);
    }

    // Returns the top item without removing it
    public T peek() {
        if (items.isEmpty()) {
            throw new IllegalStateException("The stack is empty");
        }
        return items.get(items.size() - 1);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }

    @Override
    public String toString() {
        return items + " <- top";
    }
}
```

**`Exercise5.java`**

```java
public class Exercise5 {

    public static void main(String[] args) {

        // ---------- Part A: browser history (HistoryStack<String>) ----------
        HistoryStack<String> history = new HistoryStack<>();
        history.push("google.com");
        history.push("github.com");
        history.push("stackoverflow.com");
        history.push("docs.oracle.com");

        System.out.println("=== Part A: Browser ===");
        printStack("History", history);
        System.out.println("Back from: " + history.pop());
        System.out.println("Back from: " + history.pop());
        System.out.println("Now on   : " + history.peek());
        printStack("History", history);

        // ---------- Part B: undo bank transactions (HistoryStack<Pair<String, Double>>) ----------
        HistoryStack<Pair<String, Double>> transactions = new HistoryStack<>();
        double balance = 0;

        balance = apply(transactions, balance, "Deposit", 5000.0);
        balance = apply(transactions, balance, "Withdraw", 1200.0);
        balance = apply(transactions, balance, "Deposit", 300.0);

        System.out.println();
        System.out.println("=== Part B: Bank ===");
        printStack("Transactions", transactions);
        System.out.println("Balance: " + balance);

        // Undo four times: the last attempt finds an empty stack
        for (int i = 1; i <= 4; i++) {
            try {
                Pair<String, Double> last = transactions.pop();
                if (last.getKey().equals("Deposit")) {
                    balance = balance - last.getValue();   // undo a deposit
                } else {
                    balance = balance + last.getValue();   // undo a withdrawal
                }
                System.out.println("Undo " + last + " -> balance " + balance);
            } catch (IllegalStateException e) {
                System.out.println("Undo failed: " + e.getMessage());
            }
        }
    }

    // Record a transaction on the stack and return the new balance
    public static double apply(HistoryStack<Pair<String, Double>> stack, double balance,
                               String type, double amount) {
        stack.push(new Pair<>(type, amount));
        if (type.equals("Deposit")) {
            return balance + amount;
        }
        return balance - amount;
    }

    // A generic method that prints a stack of ANY type
    public static <T> void printStack(String label, HistoryStack<T> stack) {
        System.out.println(label + " (" + stack.size() + "): " + stack);
    }
}
```

**Output**

```
=== Part A: Browser ===
History (4): [google.com, github.com, stackoverflow.com, docs.oracle.com] <- top
Back from: docs.oracle.com
Back from: stackoverflow.com
Now on   : github.com
History (2): [google.com, github.com] <- top

=== Part B: Bank ===
Transactions (3): [Deposit = 5000.0, Withdraw = 1200.0, Deposit = 300.0] <- top
Balance: 4100.0
Undo Deposit = 300.0 -> balance 3800.0
Undo Withdraw = 1200.0 -> balance 5000.0
Undo Deposit = 5000.0 -> balance 0.0
Undo failed: Nothing to undo: the stack is empty
```

**Key ideas.**

- **One stack class, two very different uses.** `HistoryStack<String>` and `HistoryStack<Pair<String, Double>>` share every line of code. The second one shows that a type argument can itself be a generic type.
- **LIFO:** the end of the `ArrayList` is the top, so `push` adds at the end and `pop` removes `size() - 1`. Undo therefore reverses transactions in the opposite order they happened, which is exactly what a real Undo button does.
- **Exceptions in generic code:** `pop()` can't return a sensible `T` when the stack is empty, so it throws an `IllegalStateException` (an unchecked exception, from the Exception Handling topic). The caller decides how to react.
- `items.remove(items.size() - 1)` calls `remove(int index)`, which returns the removed element, a `T`.

**Another way:** Java already has a ready-made stack: `ArrayDeque<T>` with `push`, `pop` and `peek`. Writing your own once is the best way to understand how it works.

> **বাংলায়:** **একটা stack ক্লাস, দুটো একদম আলাদা ব্যবহার:** `HistoryStack<String>` আর `HistoryStack<Pair<String, Double>>` একই কোড ব্যবহার করে; দ্বিতীয়টা দেখায় যে type argument নিজেও একটা generic টাইপ হতে পারে। `ArrayList`-এর শেষটাকে top ধরা হয়েছে, তাই `push` শেষে যোগ করে আর `pop` শেষেরটা মোছে; ফলে undo হয় লেনদেনের উল্টো ক্রমে, ঠিক বাস্তবের Undo বাটনের মতো। Stack খালি থাকলে `pop()` কোনো যুক্তিসঙ্গত `T` ফেরত দিতে পারে না, তাই `IllegalStateException` ছোড়ে, আর কী করবে সেটা caller ঠিক করে। জাভাতে আগে থেকেই তৈরি stack আছে (`ArrayDeque<T>`), কিন্তু একবার নিজে লিখলে এটা কীভাবে কাজ করে সেটা সবচেয়ে ভালো বোঝা যায়।
