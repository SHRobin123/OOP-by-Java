# 03 · File I/O: Solutions

⚠️ **Spoiler warning.** These are complete solutions. Attempt each exercise on your own **first**, even if you get stuck. Struggling with a problem is where most of the learning happens. Use this file to check your work or to get unstuck on one step, not as a starting point.

> **বাংলায়:** ⚠️ **সতর্কতা:** এখানে সম্পূর্ণ সমাধান দেওয়া আছে। প্রতিটি অনুশীলনী আগে **নিজে** চেষ্টা করো, আটকে গেলেও। নিজে চেষ্টা করার সময়ই সবচেয়ে বেশি শেখা হয়। এই ফাইলটা নিজের কাজ মিলিয়ে দেখতে বা কোনো এক ধাপে আটকে গেলে সাহায্য নিতে ব্যবহার করো, শুরু করার জায়গা হিসেবে নয়।

Your solution doesn't have to match these line for line. If your output is the same and your code is clear, it's correct. Exercise 5 uses the `Student` class that is already in this folder.

> **বাংলায়:** তোমার সমাধান হুবহু এমন হতে হবে না। আউটপুট একই হলে আর কোড পরিষ্কার হলে সেটাও সঠিক। ৫ নম্বর অনুশীলনী এই ফোল্ডারে আগে থেকে থাকা `Student` ক্লাস ব্যবহার করে।

---

## Exercise 1: Save and Read a Shopping List ⭐

**`Exercise1.java`**

```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Exercise1 {

    public static void main(String[] args) {

        String[] items = {"Rice 5kg", "Lentils 1kg", "Eggs (12)", "Milk 1L", "Tea leaves"};

        // 1. WRITE: one item per line (overwrite mode)
        try (PrintWriter writer = new PrintWriter(new FileWriter("shopping-list.txt"))) {
            for (String item : items) {
                writer.println(item);
            }
            System.out.println("Saved " + items.length + " items to shopping-list.txt");
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }

        // 2. READ: line by line, numbering each line
        System.out.println();
        System.out.println("=== Shopping List ===");
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader("shopping-list.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                count++;
                System.out.println(count + ". " + line);
            }
        } catch (IOException e) {
            System.out.println("Could not read: " + e.getMessage());
        }
        System.out.println("Lines read: " + count);
    }
}
```

**Output**

```
Saved 5 items to shopping-list.txt

=== Shopping List ===
1. Rice 5kg
2. Lentils 1kg
3. Eggs (12)
4. Milk 1L
5. Tea leaves
Lines read: 5
```

**Key idea.** Writing and reading are two separate try-with-resources blocks. That matters: the writer is **closed** (and its text flushed to the disk) at the end of the first block, so when the reader opens the file, all five lines are really there.

**Another way:** `Files.write(Path.of("shopping-list.txt"), List.of(items))` writes all lines in one call, and `Files.readAllLines(...)` reads them back.

> **বাংলায়:** লেখা আর পড়া দুটো আলাদা try-with-resources ব্লকে। এটা গুরুত্বপূর্ণ: প্রথম ব্লক শেষ হতেই writer **বন্ধ** হয় (আর লেখাগুলো ডিস্কে পৌঁছায়), তাই reader যখন ফাইল খোলে, পাঁচটি লাইনই সত্যিই সেখানে থাকে। চাইলে `Files.write(...)` আর `Files.readAllLines(...)` দিয়ে এক লাইনেই লেখা ও পড়া যেত।

---

## Exercise 2: Find and Fix the Bugs ⭐

**`Exercise2.java`** (fixed)

```java
import java.io.BufferedReader;
import java.io.FileNotFoundException;     // FIX 4: FileNotFoundException must be imported
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Exercise2 {
    public static void main(String[] args) {
        // FIX 1: new FileWriter(...) throws a checked IOException, so it must be handled
        // FIX 2: try-with-resources closes the writer, which flushes the text to the disk
        //        (before, the writer was never closed and diary.txt stayed EMPTY)
        try (PrintWriter writer = new PrintWriter(new FileWriter("diary.txt"))) {
            writer.println("Day 1: Started learning file I/O");
            writer.println("Day 2: Learned try-with-resources");
        } catch (IOException e) {
            System.out.println("Could not write the diary");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader("diary.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {     // FIX 3: brackets around the assignment
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {                  // FIX 5: the specific exception goes FIRST
            System.out.println("Diary not found");
        } catch (IOException e) {
            System.out.println("Could not read the diary");
        }
    }
}
```

**Output**

```
Day 1: Started learning file I/O
Day 2: Learned try-with-resources
```

**The five fixes, and what Java really said:**

| # | Bug | What happened | Fix |
|---|---|---|---|
| 1 | `new FileWriter("diary.txt")` not handled | Round 2: `unreported exception IOException; must be caught or declared to be thrown` | Put it in a try/catch (or declare `throws IOException`) |
| 2 | The writer is never closed | No error. The program printed **nothing**, and `diary.txt` was **0 bytes** | try-with-resources around the writer |
| 3 | `while (line = reader.readLine() != null)` | Round 1: `incompatible types: boolean cannot be converted to String` (and `String cannot be converted to boolean`) | `while ((line = reader.readLine()) != null)` |
| 4 | `FileNotFoundException` not imported | Round 1: `cannot find symbol … symbol: class FileNotFoundException` | `import java.io.FileNotFoundException;` |
| 5 | `IOException` caught before `FileNotFoundException` | Round 2: `exception FileNotFoundException has already been caught` | Catch the subclass first |

Bug 2 is the important lesson. A `PrintWriter` keeps text in a buffer, and only an explicit `close()` (or `flush()`) pushes it to the disk. If you fix bug 1 by just adding `throws IOException` to `main`, everything compiles, runs without errors, and the file is empty. Try-with-resources makes this mistake impossible.

> **বাংলায়:** পাঁচটি সংশোধন: `FileWriter`-এর checked `IOException` সামলানো; writer বন্ধ করা (try-with-resources দিয়ে); read লুপে assignment-এর চারপাশে bracket দেওয়া; `FileNotFoundException` import করা; আর subclass (`FileNotFoundException`) আগে catch করা। কম্পাইলার প্রথম ধাপে ৩ আর ৪ দেখায়, সেগুলো ঠিক করলে দ্বিতীয় ধাপে ১ আর ৫ দেখায়।
>
> ২ নম্বর ভুলটাই আসল শিক্ষা। `PrintWriter` লেখাগুলো buffer-এ রাখে, আর শুধু `close()` (বা `flush()`) করলেই সেগুলো ডিস্কে যায়। ১ নম্বর ভুলটা শুধু `main`-এ `throws IOException` লিখে ঠিক করলে সব কম্পাইল হয়, কোনো error ছাড়াই চলে, কিন্তু ফাইল থাকে খালি, আর কিছুই প্রিন্ট হয় না। Try-with-resources ব্যবহার করলে এই ভুল হওয়াই সম্ভব নয়।

---

## Exercise 3: Bank Statement with Append ⭐⭐

**`Exercise3.java`**

```java
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Exercise3 {

    static final String FILE_NAME = "statement.txt";

    public static void main(String[] args) {

        try {
            // 1. Open the account: OVERWRITE mode, so each run starts fresh.
            //    That's why running twice still gives 5 lines, not 9:
            //    this line erases the old statement before the appends happen.
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
                writer.write("OPEN,1000.0");
                writer.newLine();
            }

            // 2. Every later transaction is APPENDED
            record("DEPOSIT", 5000.0);
            record("WITHDRAW", 1500.0);
            record("WITHDRAW", 800.0);
            record("DEPOSIT", 250.5);

            // 3. Read the file back and print a statement
            printStatement();

        } catch (IOException e) {
            System.out.println("File problem: " + e.getMessage());
        }
    }

    // Adds one line to the end of the statement file
    public static void record(String type, double amount) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(type + "," + amount);
            writer.newLine();
        }
    }

    public static void printStatement() throws FileNotFoundException {
        double balance = 0;
        int withdrawals = 0;

        System.out.println("=== Account Statement ===");
        try (Scanner scanner = new Scanner(new File(FILE_NAME))) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                String type = parts[0];
                double amount = Double.parseDouble(parts[1]);

                if (type.equals("WITHDRAW")) {
                    balance = balance - amount;
                    withdrawals++;
                } else {                       // OPEN and DEPOSIT both add money
                    balance = balance + amount;
                }
                System.out.println(type + " " + amount + " -> balance " + balance);
            }
        }
        System.out.println("Final balance: " + balance);
        System.out.println("Withdrawals  : " + withdrawals);
    }
}
```

**Output**

```
=== Account Statement ===
OPEN 1000.0 -> balance 1000.0
DEPOSIT 5000.0 -> balance 6000.0
WITHDRAW 1500.0 -> balance 4500.0
WITHDRAW 800.0 -> balance 3700.0
DEPOSIT 250.5 -> balance 3950.5
Final balance: 3950.5
Withdrawals  : 2
```

**Key ideas.**

- Overwrite once (to start the statement), append for everything after. That's the pattern of every log file.
- `record` opens and closes the file for each transaction. In a real bank, transactions arrive one at a time, possibly hours apart, so this is realistic, and each line is safely on disk as soon as `record` returns.
- The file stores the *history*; the balance is **computed** from it when reading. Banks keep histories like this, because you can always rebuild the balance from them, but not the other way round.

> **বাংলায়:** একবার overwrite (স্টেটমেন্ট শুরু করতে), তারপর বাকি সব append: প্রতিটি লগ ফাইলের প্যাটার্ন এটাই। এজন্যই দুইবার রান করলেও ৫টি লাইন থাকে, ৯টি নয়: প্রথম লাইনটা প্রতিবার পুরোনো স্টেটমেন্ট মুছে দেয়। `record` প্রতিটি লেনদেনের জন্য ফাইল খোলে আর বন্ধ করে; বাস্তবে লেনদেন একটা একটা করে আসে, তাই এটা বাস্তবসম্মত, আর `record` শেষ হতেই লাইনটা নিরাপদে ডিস্কে থাকে। ফাইলে থাকে লেনদেনের *ইতিহাস*, আর ব্যালেন্স পড়ার সময় **হিসাব করে** বের করা হয়। ব্যাংক এভাবেই ইতিহাস রাখে, কারণ ইতিহাস থেকে সবসময় ব্যালেন্স বের করা যায়, কিন্তু উল্টোটা যায় না।

---

## Exercise 4: Product Report from a Messy CSV ⭐⭐

**`Exercise4.java`**

```java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Exercise4 {

    public static void main(String[] args) {
        Path file = Path.of("products.csv");

        try {
            // 1. Create the file exactly as a careless human might have typed it
            Files.writeString(file,
                    "Wireless Mouse,850,10\n"
                  + "Keyboard, 1500 ,5\n"
                  + "USB Cable,abc,40\n"
                  + "\n"
                  + "Monitor,18000,2\n"
                  + "Headphones,2500\n");

            // 2. Read every line
            List<String> lines = Files.readAllLines(file);

            int valid = 0;
            int skipped = 0;
            double totalValue = 0;
            String mostExpensive = "";
            double highestPrice = 0;

            System.out.println("=== Products ===");
            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i);
                int lineNumber = i + 1;

                if (line.isBlank()) {
                    continue;                                   // ignore empty lines quietly
                }

                String[] parts = line.split(",");
                if (parts.length != 3) {                        // check BEFORE using parts[2]
                    System.out.println("Line " + lineNumber + " skipped: expected 3 fields, found " + parts.length);
                    skipped++;
                    continue;
                }

                try {
                    String name = parts[0].trim();
                    double price = Double.parseDouble(parts[1].trim());
                    int quantity = Integer.parseInt(parts[2].trim());

                    double value = price * quantity;
                    totalValue = totalValue + value;
                    valid++;
                    System.out.println(name + ": " + quantity + " x " + price + " = " + value);

                    if (price > highestPrice) {
                        highestPrice = price;
                        mostExpensive = name;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Line " + lineNumber + " skipped: " + e.getMessage());
                    skipped++;
                }
            }

            System.out.println();
            System.out.println("Valid products : " + valid);
            System.out.println("Skipped lines  : " + skipped);
            System.out.println("Total value    : " + totalValue);
            System.out.println("Most expensive : " + mostExpensive + " (" + highestPrice + ")");

        } catch (IOException e) {
            System.out.println("File problem: " + e.getMessage());
        }
    }
}
```

**Output**

```
=== Products ===
Wireless Mouse: 10 x 850.0 = 8500.0
Keyboard: 5 x 1500.0 = 7500.0
Line 3 skipped: For input string: "abc"
Monitor: 2 x 18000.0 = 36000.0
Line 6 skipped: expected 3 fields, found 2

Valid products : 3
Skipped lines  : 2
Total value    : 52000.0
Most expensive : Monitor (18000.0)
```

**Key ideas.**

- **Check, don't crash.** A missing field is detected with `parts.length != 3` *before* touching `parts[2]`. That's better than catching `ArrayIndexOutOfBoundsException`, because you can give a precise reason.
- **`trim()` keeps the Keyboard line safe.** `Double.parseDouble` happens to ignore the spaces in `" 1500 "`, but `Integer.parseInt` would fail on them (README mistake 8). Trimming every field means you never have to remember which method is forgiving.
- **`try`/`catch` inside the loop** means one bad line costs one line, not the whole report.
- We loop with an index (`for (int i …)`) rather than for-each, because we want the line number in the messages.

> **বাংলায়:** **ক্র্যাশ নয়, যাচাই।** `parts[2]` ছোঁয়ার *আগেই* `parts.length != 3` দিয়ে field কম আছে কিনা দেখা হয়েছে; এতে `ArrayIndexOutOfBoundsException` catch করার চেয়ে স্পষ্ট কারণ জানানো যায়। `trim()` Keyboard-এর লাইনটা নিরাপদ রাখে: `" 1500 "`-এর স্পেস `Double.parseDouble` কাকতালীয়ভাবে উপেক্ষা করে, কিন্তু `Integer.parseInt` ব্যর্থ হতো; প্রতিটি field trim করলে কোন মেথড স্পেস সহ্য করে তা মনে রাখার দরকারই পড়ে না। লুপের **ভেতরে** `try`/`catch` থাকায় একটা খারাপ লাইনের জন্য শুধু সেই লাইনটাই বাদ যায়, পুরো রিপোর্ট নয়। আর মেসেজে লাইন নম্বর দেখাতে চাই বলে for-each নয়, index লুপ ব্যবহার করেছি।

---

## Exercise 5: A Student Manager That Remembers ⭐⭐⭐

**`StudentStore.java`**

```java
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

// Saves and loads a list of Students (the Student class from this folder)
public class StudentStore {

    private String fileName;

    public StudentStore(String fileName) {
        this.fileName = fileName;
    }

    // Returns the saved students, or an EMPTY list if nothing was saved yet
    public ArrayList<Student> load() throws IOException {
        ArrayList<Student> list = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    list.add(Student.fromCsvLine(line));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("(No saved data yet: starting with an empty list)");
        }
        return list;
    }

    // Saves the WHOLE list, replacing whatever was in the file
    public void save(ArrayList<Student> list) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (Student s : list) {
                writer.println(s.toCsvLine());
            }
        }
    }
}
```

**`Exercise5.java`**

```java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Exercise5 {

    static final String FILE_NAME = "class-roster.txt";

    public static void main(String[] args) {
        try {
            // Start from a clean state, so this demo prints the same thing every time
            Files.deleteIfExists(Path.of(FILE_NAME));

            // ---------- "Run 1": nothing saved yet ----------
            System.out.println("=== Run 1 ===");
            StudentStore store1 = new StudentStore(FILE_NAME);
            ArrayList<Student> students = store1.load();
            System.out.println("Loaded: " + students.size());
            students.add(new Student("S101", "Sabbir Hossain Robin", 3.85));
            students.add(new Student("S102", "Tanvir Hasan", 2.90));
            students.add(new Student("S103", "Farhana Akter", 3.40));
            store1.save(students);
            System.out.println("Saved : " + students.size());

            // ---------- "Run 2": a NEW store object, as if the app restarted ----------
            System.out.println();
            System.out.println("=== Run 2 ===");
            StudentStore store2 = new StudentStore(FILE_NAME);
            ArrayList<Student> roster = store2.load();
            System.out.println("Loaded: " + roster.size());

            // Update Tanvir's CGPA. Student has no setter, so replace the object.
            for (int i = 0; i < roster.size(); i++) {
                Student s = roster.get(i);
                if (s.getId().equals("S102")) {
                    roster.set(i, new Student(s.getId(), s.getName(), 3.15));
                    System.out.println("Updated: " + s.getName() + " -> 3.15");
                }
            }
            roster.remove(2);                                        // Farhana transferred
            System.out.println("Removed: Farhana Akter");
            roster.add(new Student("S104", "Rakib Hossain", 3.50));
            System.out.println("Added  : Rakib Hossain");
            store2.save(roster);

            // ---------- "Run 3": load once more and report ----------
            System.out.println();
            System.out.println("=== Run 3 ===");
            ArrayList<Student> finalList = new StudentStore(FILE_NAME).load();
            double sum = 0;
            Student topper = finalList.get(0);
            for (Student s : finalList) {
                System.out.println("  " + s);
                sum = sum + s.getCgpa();
                if (s.getCgpa() > topper.getCgpa()) {
                    topper = s;
                }
            }
            System.out.println("Average CGPA: " + (sum / finalList.size()));
            System.out.println("Topper      : " + topper.getName());

            // What is really on the disk?
            System.out.println();
            System.out.println("=== " + FILE_NAME + " ===");
            for (String line : Files.readAllLines(Path.of(FILE_NAME))) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("File problem: " + e.getMessage());
        }
    }
}
```

**Output**

```
=== Run 1 ===
(No saved data yet: starting with an empty list)
Loaded: 0
Saved : 3

=== Run 2 ===
Loaded: 3
Updated: Tanvir Hasan -> 3.15
Removed: Farhana Akter
Added  : Rakib Hossain

=== Run 3 ===
  Sabbir Hossain Robin (S101), CGPA 3.85
  Tanvir Hasan (S102), CGPA 3.15
  Rakib Hossain (S104), CGPA 3.5
Average CGPA: 3.5
Topper      : Sabbir Hossain Robin

=== class-roster.txt ===
S101,Sabbir Hossain Robin,3.85
S102,Tanvir Hasan,3.15
S104,Rakib Hossain,3.5
```

**Key ideas.**

- **The "load, change in memory, save" cycle** is how most simple apps work: read the whole file into a list when the app starts, work with the list, then write the whole list back.
- **A missing file is not an error on the first run.** `load()` catches `FileNotFoundException` itself and returns an empty list, so the rest of the program doesn't need to care. Other `IOException`s (a real disk problem) are still passed up with `throws`.
- **Separation of concerns:** `Student` knows how to turn itself into text, `StudentStore` knows how to talk to the file, and `Exercise5` contains the app logic. Each class has one job, which makes each one easy to test and change.
- **Immutable objects:** `Student` has no setter, so "changing" a CGPA means creating a new `Student` and putting it in the same position with `set`.

> **বাংলায়:** **"লোড, মেমরিতে বদলানো, সেভ"** চক্রেই বেশিরভাগ সাধারণ অ্যাপ চলে: চালু হওয়ার সময় পুরো ফাইল একটা list-এ পড়ো, list নিয়ে কাজ করো, তারপর পুরো list আবার লিখে দাও। প্রথমবার রান করার সময় ফাইল না থাকা কোনো ভুল নয়: `load()` নিজেই `FileNotFoundException` catch করে খালি list ফেরত দেয়, ফলে বাকি প্রোগ্রামকে এ নিয়ে ভাবতে হয় না; তবে আসল ডিস্কের সমস্যা (অন্য `IOException`) এখনো `throws` দিয়ে ওপরে যায়। প্রতিটি ক্লাসের একটাই কাজ: `Student` জানে নিজেকে লেখায় রূপান্তর করতে, `StudentStore` জানে ফাইলের সাথে কথা বলতে, আর `Exercise5`-এ অ্যাপের মূল যুক্তি। আর `Student`-এ setter নেই বলে CGPA "বদলানো" মানে নতুন `Student` বানিয়ে `set` দিয়ে একই জায়গায় বসানো।
