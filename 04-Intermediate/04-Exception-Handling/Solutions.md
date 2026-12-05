# 04 · Exception Handling: Solutions

⚠️ **Spoiler warning.** Attempt each exercise on your own **before** reading its solution. Struggling with a problem first is where most of the learning happens. If you're stuck, re-read the README section that matches the exercise, try again, and only then come here. There is often more than one correct answer: if yours works and follows the rules, it's fine.

> **বাংলায়:** ⚠️ **সাবধান, এখানে সমাধান আছে।** প্রতিটি অনুশীলনী আগে নিজে চেষ্টা করো, তারপর সমাধান দেখো। নিজে চেষ্টা করার সময়ই সবচেয়ে বেশি শেখা হয়। আটকে গেলে README-এর সংশ্লিষ্ট অংশ আবার পড়ো, আবার চেষ্টা করো, তারপরই কেবল এখানে এসো। একটি সমস্যার প্রায়ই একাধিক সঠিক সমাধান থাকে: তোমারটা যদি ঠিকমতো চলে আর নিয়ম মানে, তাহলে সেটাও সঠিক।

---

## Exercise 1: Safe Form Input ⭐

### Solution: `Exercise1.java`

```java
public class Exercise1 {

    public static void main(String[] args) {
        // Part A: convert text from a web form into numbers
        String[] inputs = {"25", "abc", "7", ""};
        int sum = 0;

        for (int i = 0; i < inputs.length; i++) {
            try {
                int number = Integer.parseInt(inputs[i]);   // may throw NumberFormatException
                System.out.println("\"" + inputs[i] + "\" -> " + number);
                sum = sum + number;                         // skipped when parsing fails
            } catch (NumberFormatException e) {
                System.out.println("\"" + inputs[i] + "\" -> not a number (" + e.getMessage() + ")");
            }
        }
        System.out.println("Sum of valid numbers: " + sum);

        // Part B: split a restaurant bill
        int totalBill = 1200;
        int people = 0;
        System.out.println("Splitting " + totalBill + " taka between " + people + " people...");
        try {
            int perPerson = totalBill / people;              // throws ArithmeticException
            System.out.println("Each person pays " + perPerson);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide: " + e.getMessage());
        }

        System.out.println("Program finished normally.");
    }
}
```

### Output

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

### Key idea

The `try` block is **inside** the loop, so one bad input only skips *that* input: the loop goes on with the next one. When `parseInt` throws, the lines after it in the `try` block (printing and adding to `sum`) are skipped, so bad inputs never change the sum. Note that an empty string `""` is not a number either. In Part B, `1200 / 0` with `int`s throws `ArithmeticException` with the message `/ by zero`.

**Alternative:** you could put the whole loop inside one `try`. But then the first bad input (`"abc"`) would end the loop, and `"7"` would never be read. Where you place `try` decides how much work is skipped.

> **বাংলায়:** `try` block আছে loop-এর **ভেতরে**, তাই একটি ভুল ইনপুট শুধু *সেই* ইনপুটটাকেই বাদ দেয়, loop পরেরটা নিয়ে চলতে থাকে। `parseInt` exception throw করলে try-এর পরের লাইনগুলো (প্রিন্ট আর `sum`-এ যোগ) বাদ পড়ে, তাই ভুল ইনপুট কখনো যোগফল বদলায় না। খেয়াল করো, ফাঁকা string `""`-ও সংখ্যা নয়। Part B-তে `int` দিয়ে `1200 / 0` করলে `/ by zero` message-সহ `ArithmeticException` আসে।
>
> **বিকল্প উপায়:** পুরো loop একটি `try`-এর ভেতরেও রাখা যেত। কিন্তু তখন প্রথম ভুল ইনপুটেই (`"abc"`) loop থেমে যেত, `"7"` আর পড়াই হতো না। `try` কোথায় বসাচ্ছ, তার ওপর নির্ভর করে কতটুকু কাজ বাদ পড়বে।

---

## Exercise 2: Find and Fix the Bugs ⭐

### The 5 mistakes

| # | Line | What the compiler says | Fix |
|---|---|---|---|
| 1 | `throw new Exception(…)` in `checkAge` | `unreported exception Exception; must be caught or declared to be thrown` | Throw the unchecked `IllegalArgumentException` instead (what the task asks for) |
| 2 | `catch (Exception e)` before `catch (IllegalArgumentException e)` | `exception IllegalArgumentException has already been caught` | Put the specific `IllegalArgumentException` first |
| 3 | `try { … scores[2] … }` with nothing after it | `'try' without 'catch', 'finally' or resource declarations` | Add `catch (ArrayIndexOutOfBoundsException e)` |
| 4 | `catch (java.io.IOException e)` around `parseInt` | `exception IOException is never thrown in body of corresponding try statement` | Catch `NumberFormatException`, which `parseInt` really throws |
| 5 | The empty `catch (NumberFormatException e) { }` | *(nothing: it compiles)* | Print a message instead of swallowing the exception |

The compiler reports them in rounds: first **only** mistake 3 (it's a "grammar" error, found while reading the code); after you fix it, mistakes 1, 2 and 4 appear together. Mistake 5 is never reported: you have to spot it yourself.

### Solution: `Exercise2.java`

```java
public class Exercise2 {

    public static void checkAge(int age) {
        if (age < 18) {
            // FIX 1: "throw new Exception" is CHECKED and was never declared.
            // A bad argument is better reported with the UNCHECKED IllegalArgumentException.
            throw new IllegalArgumentException("Too young to open an account: " + age);
        }
        System.out.println("Age " + age + " accepted.");
    }

    public static void main(String[] args) {
        try {
            checkAge(25);
            checkAge(15);
        } catch (IllegalArgumentException e) {      // FIX 2: the specific catch must come BEFORE the general one
            System.out.println("Invalid age: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("General problem: " + e.getMessage());
        }

        int[] scores = {90, 85};
        try {
            System.out.println("Third score: " + scores[2]);
        } catch (ArrayIndexOutOfBoundsException e) { // FIX 3: a try block needs a catch (or finally)
            System.out.println("There is no third score.");
        }

        try {
            int bonus = Integer.parseInt("50");
            System.out.println("Bonus: " + bonus);
        } catch (NumberFormatException e) {          // FIX 4: IOException can't happen here; parseInt throws NumberFormatException
            System.out.println("Could not read the bonus.");
        }

        try {
            int pages = Integer.parseInt("ten");
            System.out.println("Pages: " + pages);
        } catch (NumberFormatException e) {
            // FIX 5: never leave a catch block empty: say what went wrong
            System.out.println("Pages must be a number: " + e.getMessage());
        }
        System.out.println("Program finished.");
    }
}
```

### Output

```
Age 25 accepted.
Invalid age: Too young to open an account: 15
There is no third score.
Bonus: 50
Pages must be a number: For input string: "ten"
Program finished.
```

### Key idea

Each bug breaks one rule from the README: **catch or declare** checked exceptions (1), **specific before general** (2), a `try` **needs** a `catch` or `finally` (3), you can't catch a **checked** exception that the `try` body can never throw (4), and **never swallow** an exception (5). For mistake 1 there was a second legal fix: keep `throw new Exception(…)` and add `throws Exception` to `checkAge`. That compiles, but then the `IllegalArgumentException` catch block could never run, and the output would say `General problem: …`, so it doesn't meet the task.

> **বাংলায়:** প্রতিটি bug README-এর একটি করে নিয়ম ভাঙে: checked exception হয় **catch নয়তো declare** করতে হবে (১); **নির্দিষ্টটা আগে, সাধারণটা পরে** (২); `try`-এর সাথে `catch` বা `finally` **লাগবেই** (৩); যে **checked** exception try-এর ভেতরের কোড কখনো throw করতে পারে না, তা catch করা যায় না (৪); আর exception কখনো **গিলে ফেলা যাবে না** (৫)। ১ নম্বরের আরেকটা বৈধ সমাধান ছিল: `throw new Exception(…)` রেখে `checkAge`-এ `throws Exception` যোগ করা। সেটা কম্পাইল হয়, কিন্তু তখন `IllegalArgumentException`-এর catch block কখনো চলত না, আউটপুটে আসত `General problem: …`, তাই সেটা কাজের শর্ত পূরণ করে না।

---

## Exercise 3: Course Registration ⭐⭐

### Solution: `Exercise3.java`

```java
public class Exercise3 {

    public static void main(String[] args) {
        Course course = new Course("CSE-2101", 3);
        String[] applicants = {"Nusrat", "", "Arif", "Mitu", "Rafi"};

        for (int i = 0; i < applicants.length; i++) {
            System.out.println("Enrolling \"" + applicants[i] + "\"...");
            try {
                course.enroll(applicants[i]);
                System.out.println("  " + applicants[i] + " enrolled in " + course.getCode() + ".");
            } catch (IllegalArgumentException e) {
                System.out.println("  Invalid name: " + e.getMessage());
            } catch (CourseFullException e) {
                System.out.println("  Registration failed: " + e.getMessage());
            } finally {
                System.out.println("  Seats left: " + course.getSeatsLeft());   // runs every time
            }
        }

        System.out.println("Enrolled students: " + course.getStudentList());
    }
}

// Custom CHECKED exception: a full course is a normal situation the caller must handle.
class CourseFullException extends Exception {

    private static final long serialVersionUID = 1L;

    public CourseFullException(String message) {
        super(message);
    }
}

class Course {

    private final String code;
    private final String[] students;
    private int count;

    public Course(String code, int capacity) {
        this.code = code;
        this.students = new String[capacity];
        this.count = 0;
    }

    public void enroll(String studentName) throws CourseFullException {
        // Check the argument first (unchecked: it's an input mistake)
        if (studentName == null || studentName.isBlank()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        // Then the business rule (checked)
        if (count == students.length) {
            throw new CourseFullException(code + " is full (capacity " + students.length + ").");
        }
        students[count] = studentName;
        count++;
    }

    public int getSeatsLeft() {
        return students.length - count;
    }

    public String getCode() {
        return code;
    }

    public String getStudentList() {
        String list = "";
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                list = list + ", ";
            }
            list = list + students[i];
        }
        return list;
    }
}
```

### Output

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

### Key idea

Two different problems get two different exception types: an empty name is an **input mistake** (unchecked `IllegalArgumentException`), while a full course is a **normal business situation** the caller must plan for (checked `CourseFullException`, so `enroll` declares it with `throws`). `enroll` checks **before** changing anything, so a rejected student never takes a seat. The `finally` block prints the seats left after every attempt, successful or not. Inside `enroll`, `null` is checked before `isBlank()`, because calling a method on `null` would itself throw a `NullPointerException`.

**Alternative:** `getStudentList()` could also use `String.join(", ", …)` from 03-Strings, but you'd have to copy only the filled part of the array first; otherwise the empty seats would show up as `null`.

> **বাংলায়:** দুটি আলাদা সমস্যার জন্য দুটি আলাদা exception: খালি নাম হলো **ইনপুটের ভুল** (unchecked `IllegalArgumentException`), আর কোর্স ভরে যাওয়া হলো স্বাভাবিক একটা পরিস্থিতি, যার জন্য caller-কে প্রস্তুত থাকতে হবে (checked `CourseFullException`, তাই `enroll`-এ `throws` লেখা)। `enroll` কিছু বদলানোর **আগেই** যাচাই করে, তাই প্রত্যাখ্যাত কেউ কখনো আসন দখল করে না। `finally` প্রতিটি চেষ্টার পরে বাকি আসন দেখায়, সফল হোক বা না হোক। `enroll`-এ `isBlank()`-এর আগে `null` যাচাই করা হয়েছে, কারণ `null`-এর ওপর method ডাকলে নিজেই `NullPointerException` হতো।
>
> **বিকল্প উপায়:** `getStudentList()`-এ 03-Strings-এর `String.join(", ", …)` ব্যবহার করা যেত, তবে তার আগে array-এর শুধু ভরা অংশটুকু কপি করতে হতো; নইলে খালি আসনগুলো `null` হিসেবে দেখা যেত।

---

## Exercise 4: Predict the Output ⭐⭐

### Actual output

```
A: start 20
B: parsed 20
C: result 5
F: finally
5
A: start abc
D: not a number
F: finally
-1
A: start 0
B: parsed 0
E: / by zero
F: finally
-2
H: caught ArrayIndexOutOfBoundsException
I: end
```

### Explanation, step by step

| Call | What happens | Printed |
|---|---|---|
| `process("20")` | Parses 20, `100 / 20 = 5`, reaches `return 5`, but **`finally` runs first** | `A`, `B`, `C`, `F`, then `main` prints `5` |
| `process("abc")` | `parseInt` throws, so `B` and `C` are skipped; the first catch runs `return -1`; `finally` runs first | `A`, `D`, `F`, then `-1` |
| `process("0")` | Parses 0 (`B` printed), `100 / 0` throws, so `C` is skipped; the second catch runs `return -2`; `finally` runs first | `A`, `B`, `E: / by zero`, `F`, then `-2` |
| The `try` in `main` | `data[2]` doesn't exist in an array of length 2, so `G` is skipped; `ArrayIndexOutOfBoundsException` **is a** `RuntimeException`, so this catch matches | `H: caught ArrayIndexOutOfBoundsException` |
| After the try | The exception was handled, so the program continues | `I: end` |

### Key idea

- **Trap 1:** `finally` runs even when the `try` or a `catch` block executes `return`. It runs **after** the return value is decided but **before** the method actually returns. That's why `F: finally` is printed **before** `main` prints the returned number.
- **Trap 2:** for `"0"`, line `B` *is* printed, because parsing `"0"` works; only the division fails.
- `catch (RuntimeException e)` catches an `ArrayIndexOutOfBoundsException` because of inheritance: a child-class object fits a parent-class catch.

> **বাংলায়:** **প্রথম ফাঁদ:** try বা catch block-এ `return` থাকলেও `finally` চলে। কী ফেরত যাবে তা ঠিক হওয়ার **পরে**, কিন্তু method সত্যিই ফেরত যাওয়ার **আগে** এটা চলে। তাই `main` ফেরত আসা সংখ্যাটি প্রিন্ট করার **আগেই** `F: finally` প্রিন্ট হয়। **দ্বিতীয় ফাঁদ:** `"0"`-এর বেলায় `B` লাইন *প্রিন্ট হয়*, কারণ `"0"` পার্স করা যায়; ব্যর্থ হয় শুধু ভাগটা। আর inheritance-এর কারণে `catch (RuntimeException e)` একটি `ArrayIndexOutOfBoundsException`-ও ধরে ফেলে: child class-এর object parent class-এর catch-এ মিলে যায়।

---

## Exercise 5: Mobile Wallet Transfers ⭐⭐⭐

### Solution: `Exercise5.java`

```java
public class Exercise5 {

    public static void main(String[] args) {
        WalletService service = new WalletService();
        service.printBalances();

        // Transfer requests arriving from the app: from, to, amount
        String[] fromPhones = {"01711000001", "01711000002", "01711000001", "01711000003", "01711000002", "01711000001", "01711000003"};
        String[] toPhones   = {"01711000002", "01711000003", "01711000008", "01711000001", "01711000003", "01711000002", "01711000001"};
        double[] amounts    = {1500.0, 5000.0, 300.0, -50.0, 4000.0, 30000.0, 2000.0};

        int successful = 0;
        int failed = 0;

        System.out.println();
        System.out.println("=== Processing transfers ===");
        for (int i = 0; i < amounts.length; i++) {
            System.out.println("Request " + (i + 1) + ": " + fromPhones[i] + " -> " + toPhones[i]
                    + ", amount " + amounts[i]);
            try {
                service.transfer(fromPhones[i], toPhones[i], amounts[i]);
                System.out.println("  OK");
                successful++;
            } catch (AccountNotFoundException e) {
                System.out.println("  FAILED (account): " + e.getMessage());
                failed++;
            } catch (InsufficientFundsException e) {
                System.out.println("  FAILED (money): " + e.getMessage()
                        + " Missing: " + e.getMissingAmount());
                failed++;
            } catch (IllegalArgumentException e) {
                System.out.println("  FAILED (amount): " + e.getMessage());
                failed++;
            } finally {
                System.out.println("  Total money in the system: " + service.getTotalMoney());
            }
        }

        System.out.println();
        System.out.println("=== Report ===");
        System.out.println("Successful: " + successful + ", Failed: " + failed);
        service.printBalances();
    }
}

// ---------- Custom exceptions (both CHECKED) ----------

class AccountNotFoundException extends Exception {

    private static final long serialVersionUID = 1L;

    public AccountNotFoundException(String message) {
        super(message);
    }
}

class InsufficientFundsException extends Exception {

    private static final long serialVersionUID = 1L;

    private final double missingAmount;

    public InsufficientFundsException(String message, double missingAmount) {
        super(message);
        this.missingAmount = missingAmount;
    }

    public double getMissingAmount() {
        return missingAmount;
    }
}

// ---------- One wallet ----------

class Wallet {

    private final String phone;
    private final String owner;
    private double balance;

    public Wallet(String phone, String owner, double balance) {
        this.phone = phone;
        this.owner = owner;
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(owner + " has only " + balance + ".", amount - balance);
        }
        balance = balance - amount;
    }

    public void deposit(double amount) {
        balance = balance + amount;
    }

    public String getPhone() {
        return phone;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }
}

// ---------- The service that moves money between wallets ----------

class WalletService {

    public static final double TRANSFER_LIMIT = 25000.0;

    private final Wallet[] wallets = {
        new Wallet("01711000001", "Rahim", 8000.0),
        new Wallet("01711000002", "Nusrat", 3000.0),
        new Wallet("01711000003", "Tanvir", 500.0)
    };

    public Wallet findWallet(String phone) throws AccountNotFoundException {
        for (int i = 0; i < wallets.length; i++) {
            if (wallets[i].getPhone().equals(phone)) {
                return wallets[i];
            }
        }
        throw new AccountNotFoundException("No wallet with number " + phone + ".");
    }

    public void transfer(String fromPhone, String toPhone, double amount)
            throws AccountNotFoundException, InsufficientFundsException {
        // 1. Check the amount first (unchecked: invalid input)
        if (amount <= 0 || amount > TRANSFER_LIMIT) {
            throw new IllegalArgumentException("Amount must be between 0 and " + TRANSFER_LIMIT
                    + ", but was " + amount + ".");
        }
        // 2. Find BOTH wallets before touching any money
        Wallet from = findWallet(fromPhone);
        Wallet to = findWallet(toPhone);
        // 3. Only now move the money: withdraw first, deposit only if it worked
        from.withdraw(amount);
        to.deposit(amount);
    }

    public double getTotalMoney() {
        double total = 0;
        for (int i = 0; i < wallets.length; i++) {
            total = total + wallets[i].getBalance();
        }
        return total;
    }

    public void printBalances() {
        for (int i = 0; i < wallets.length; i++) {
            System.out.println(wallets[i].getOwner() + " (" + wallets[i].getPhone() + "): "
                    + wallets[i].getBalance());
        }
    }
}
```

### Output

```
Rahim (01711000001): 8000.0
Nusrat (01711000002): 3000.0
Tanvir (01711000003): 500.0

=== Processing transfers ===
Request 1: 01711000001 -> 01711000002, amount 1500.0
  OK
  Total money in the system: 11500.0
Request 2: 01711000002 -> 01711000003, amount 5000.0
  FAILED (money): Nusrat has only 4500.0. Missing: 500.0
  Total money in the system: 11500.0
Request 3: 01711000001 -> 01711000008, amount 300.0
  FAILED (account): No wallet with number 01711000008.
  Total money in the system: 11500.0
Request 4: 01711000003 -> 01711000001, amount -50.0
  FAILED (amount): Amount must be between 0 and 25000.0, but was -50.0.
  Total money in the system: 11500.0
Request 5: 01711000002 -> 01711000003, amount 4000.0
  OK
  Total money in the system: 11500.0
Request 6: 01711000001 -> 01711000002, amount 30000.0
  FAILED (amount): Amount must be between 0 and 25000.0, but was 30000.0.
  Total money in the system: 11500.0
Request 7: 01711000003 -> 01711000001, amount 2000.0
  OK
  Total money in the system: 11500.0

=== Report ===
Successful: 3, Failed: 4
Rahim (01711000001): 8500.0
Nusrat (01711000002): 500.0
Tanvir (01711000003): 2500.0
```

### Key idea

The challenge is the **order** of the steps in `transfer`, because an exception stops the method at the line where it's thrown:

1. Validate the amount (nothing has changed yet).
2. Find **both** wallets (still nothing has changed).
3. `withdraw` from the sender (if this throws, nothing has changed).
4. `deposit` to the receiver (this can't fail).

If you withdrew first and looked up the receiver afterwards, request 3 would take 300 taka from Rahim and then throw `AccountNotFoundException`: the money would simply vanish. The `finally` block proves the design is right: the total stays `11500.0` after **every** request. The three `catch` blocks give each kind of failure its own message, and `InsufficientFundsException` carries extra data (`getMissingAmount()`) that a plain `false` never could.

**Alternative:** you could make `transfer` return `boolean` and print the errors inside it, but then `main` couldn't tell *why* a transfer failed, and a mobile app couldn't show its own messages. Throwing exceptions keeps `WalletService` free of `println` decisions.

> **বাংলায়:** এই অনুশীলনীর মূল চ্যালেঞ্জ হলো `transfer`-এর ভেতরের ধাপগুলোর **ক্রম**, কারণ exception যে লাইনে throw হয়, method সেখানেই থেমে যায়। তাই আগে amount যাচাই, তারপর **দুটি** ওয়ালেটই খুঁজে বের করা (এখনো কিছু বদলায়নি), তারপর প্রেরকের কাছ থেকে `withdraw` (এটা ব্যর্থ হলেও কিছু বদলায়নি), সবশেষে প্রাপকের কাছে `deposit` (এটা ব্যর্থ হয় না)। আগে টাকা কেটে পরে প্রাপক খুঁজলে, ৩ নম্বর অনুরোধে রহিমের ৩০০ টাকা কেটে যেত, তারপর `AccountNotFoundException` আসত, আর টাকাটা স্রেফ হাওয়া হয়ে যেত! `finally` block প্রমাণ করে নকশাটা সঠিক: **প্রতিটি** অনুরোধের পরে মোট টাকা `11500.0`-ই থাকে। তিনটি `catch` প্রতিটি ব্যর্থতার জন্য আলাদা বার্তা দেয়, আর `InsufficientFundsException` বাড়তি তথ্য (`getMissingAmount()`) বহন করে, যা একটা সাধারণ `false` কখনো পারত না।
>
> **বিকল্প উপায়:** `transfer` থেকে `boolean` ফেরত দিয়ে ভেতরেই error প্রিন্ট করা যেত, কিন্তু তখন `main` জানতে পারত না ট্রান্সফার *কেন* ব্যর্থ হলো, আর মোবাইল অ্যাপও নিজের মতো বার্তা দেখাতে পারত না। exception ব্যবহার করলে `WalletService`-কে কোনো `println`-এর সিদ্ধান্ত নিতে হয় না।
