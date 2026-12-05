# 03 · File I/O

**Roadmap:** 01-Collections → 02-Generics → **03-File-IO** → 04-Lambdas-and-Streams → …

**Files in this folder**

| File | What to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Main.java` | The main example: save a student list to `students.txt` and load it back |
| `Student.java` | The `Student` class, which can turn itself into a CSV line and back (used by `Main.java`) |
| `Practice.java` | Five more examples: bank log, shop receipt, saved posts, bad data, app settings |
| `Exercises.md` | Your 5 exercises: try them yourself |
| `Solutions.md` | Complete solutions: open only after you've tried each exercise |

**Note:** running `Main.java` creates a file called **`students.txt`** in the folder you run it from. Open it to see what was saved, and delete it whenever you like. `Practice.java` creates five small files and deletes them again at the end (see section 9).

---

## 1. Why do we need files?

Everything you've built so far lives in **memory (RAM)**: variables, objects, `ArrayList`s, `HashMap`s. RAM is fast, but it is **temporary**. When the program ends, crashes, or the power goes off, all of it disappears.

Imagine a banking app that forgets every balance when it restarts, or a student management system where you have to type all 500 students again every morning. Real software must **remember data between runs**.

A **file** lives on the disk (SSD/hard drive), so it **survives after the program ends**. Your program can write data into a file before it closes and read it back the next time it starts.

(Big systems use **databases** for this, which you'll meet later in the course with JDBC. Files are the simplest form of storage, and the idea is the same.)

> **বাংলায়:** এ পর্যন্ত তুমি যা বানিয়েছ, ভেরিয়েবল, object, `ArrayList`, `HashMap`, সবই থাকে **মেমরিতে (RAM)**। RAM দ্রুত, কিন্তু **অস্থায়ী**: প্রোগ্রাম বন্ধ হলে, ক্র্যাশ করলে বা কারেন্ট চলে গেলে সব মুছে যায়। ভাবো তো, একটা ব্যাংকিং অ্যাপ যদি প্রতিবার চালু হওয়ার পর সব ব্যালেন্স ভুলে যায়, বা স্টুডেন্ট ম্যানেজমেন্ট সিস্টেমে প্রতিদিন সকালে ৫০০ জন স্টুডেন্টের তথ্য আবার টাইপ করতে হয়! বাস্তব সফটওয়্যারকে এক রান থেকে পরের রান পর্যন্ত ডেটা **মনে রাখতে** হয়।
>
> **ফাইল** থাকে ডিস্কে (SSD/হার্ড ড্রাইভ), তাই প্রোগ্রাম শেষ হওয়ার **পরেও টিকে থাকে**। প্রোগ্রাম বন্ধ হওয়ার আগে ডেটা ফাইলে লিখে রাখতে পারে, আর পরেরবার চালু হয়ে আবার পড়ে নিতে পারে। (বড় সিস্টেমে এর জন্য **ডাটাবেস** ব্যবহার হয়, যেটা কোর্সের পরের দিকে JDBC-তে দেখবে। ফাইল হলো সবচেয়ে সহজ সংরক্ষণ ব্যবস্থা, মূল ধারণা একই।)

---

## 2. A real-world example: the shop's account book

Think of a shopkeeper in your area with a **হিসাবের খাতা** (account book).

| What the shopkeeper does | File I/O in Java |
|---|---|
| Opens a brand-new khata and writes today's sales | **Write** a new file (overwrite mode) |
| Next day, opens the same khata and adds new sales **below** yesterday's | **Append** to the file |
| At the end of the month, reads every line to add up the total | **Read** the file line by line |
| Tears out all the pages and starts again | Writing in overwrite mode by mistake: old data **lost** |
| Closes the khata and puts it on the shelf | **Close** the file so everything is safely saved |
| Looks for the khata, but someone took it | `FileNotFoundException`: handle it calmly instead of crashing |

Each line in the khata is one record, like `Rahim, rice 5kg, 450`. Our programs will do exactly the same with lines like `261010101,Sabbir Hossain Robin,3.85`.

> **বাংলায়:** তোমার এলাকার কোনো দোকানদারের **হিসাবের খাতার** কথা ভাবো। নতুন খাতা খুলে আজকের বিক্রি লেখা মানে নতুন ফাইলে **write** করা। পরদিন একই খাতায় গতকালের লেখার **নিচে** নতুন বিক্রি যোগ করা মানে **append** করা। মাস শেষে প্রতিটি লাইন পড়ে মোট হিসাব করা মানে ফাইল লাইন ধরে ধরে **read** করা। ভুল করে সব পাতা ছিঁড়ে নতুন করে শুরু করা মানে overwrite mode-এ লিখে পুরোনো ডেটা হারানো। কাজ শেষে খাতা বন্ধ করে তাকে রাখা মানে ফাইল **close** করা, যাতে সব নিরাপদে সেভ হয়। আর খাতা খুঁজে না পাওয়া মানে `FileNotFoundException`, যেটা ক্র্যাশ না করে শান্তভাবে সামলাতে হয়। খাতার প্রতিটি লাইন একটা রেকর্ড; আমাদের প্রোগ্রামও ঠিক এভাবে `261010101,Sabbir Hossain Robin,3.85`-এর মতো লাইন লিখবে আর পড়বে।

---

## 3. What is file I/O?

**I/O** means **Input/Output**:

- **Output (writing):** data goes *out of* your program *into* a file.
- **Input (reading):** data comes *from* a file *into* your program.

In this topic we work with **text files**: files you could open in VS Code or Notepad and read yourself. Java's tools for this are in two packages:

| Package | Main classes | Style |
|---|---|---|
| `java.io` (classic) | `FileWriter`, `BufferedWriter`, `PrintWriter`, `FileReader`, `BufferedReader`, `File` (+ `Scanner` from `java.util`) | Open a writer/reader, use it, close it |
| `java.nio.file` (modern) | `Path`, `Files` | Many jobs in a single method call |

Almost every file operation can fail (the file is missing, the disk is full, no permission), so these methods throw **`IOException`**, a **checked** exception. The compiler forces you to handle it, using what you learned in Exception Handling.

> **বাংলায়:** **I/O** মানে **Input/Output**। **Output (লেখা)** মানে ডেটা তোমার প্রোগ্রাম *থেকে বের হয়ে* ফাইলে যায়; **Input (পড়া)** মানে ডেটা ফাইল *থেকে* প্রোগ্রামে আসে। এই টপিকে আমরা **টেক্সট ফাইল** নিয়ে কাজ করব, যেগুলো VS Code বা Notepad-এ খুলে নিজেই পড়া যায়। জাভার টুলগুলো দুটি প্যাকেজে: পুরোনো ও ক্লাসিক `java.io` (writer/reader খোলো, ব্যবহার করো, বন্ধ করো), আর আধুনিক `java.nio.file` (অনেক কাজ এক মেথডেই)। ফাইলের প্রায় সব কাজই ব্যর্থ হতে পারে (ফাইল নেই, ডিস্ক ভর্তি, অনুমতি নেই), তাই এই মেথডগুলো **`IOException`** ছোড়ে, যেটা একটা **checked** exception। কম্পাইলার তোমাকে এটা সামলাতে বাধ্য করবে, Exception Handling-এ যা শিখেছ তা দিয়েই।

---

## 4. How file I/O works

### 4.1 File names and the working directory

```java
new FileWriter("students.txt");                   // relative path
new FileWriter("/home/saimon/data/students.txt");  // absolute path
```

A **relative** path like `"students.txt"` is relative to the **working directory**: the folder you were in when you ran `java`. If you `cd` into this topic folder and run `java Main.java`, the file appears right here. An **absolute** path starts from the root (`/` on Linux) and always means the same place.

> **বাংলায়:** `"students.txt"`-এর মতো **relative path** মানে **working directory**-র সাপেক্ষে, অর্থাৎ যে ফোল্ডারে দাঁড়িয়ে তুমি `java` কমান্ড চালিয়েছ। এই টপিকের ফোল্ডারে `cd` করে `java Main.java` চালালে ফাইলটা এখানেই তৈরি হবে। আর **absolute path** শুরু হয় root (`/`) থেকে, তাই সবসময় একই জায়গা বোঝায়।

### 4.2 Writing: `FileWriter`

`FileWriter` writes characters to a file. If the file doesn't exist, it is **created**; if it does, its old contents are **erased** (overwrite mode).

```java
FileWriter writer = new FileWriter("notes.txt");
writer.write("First line\n");      // \n = new line
writer.write("Second line\n");
writer.close();                    // VERY important: see 4.4
```

> **বাংলায়:** `FileWriter` ফাইলে অক্ষর লেখে। ফাইল না থাকলে নতুন **তৈরি** করে; থাকলে পুরোনো সব লেখা **মুছে** নতুন করে লেখে (overwrite mode)। লাইন শেষ করতে `\n` লিখতে হয়, আর কাজ শেষে `close()` করা খুবই জরুরি।

### 4.3 Wrapping writers: `BufferedWriter` and `PrintWriter`

You can **wrap** one writer inside another to get extra features, like putting a letter in an envelope and then in a courier bag:

```java
// BufferedWriter: collects text in memory and writes it in big chunks (faster),
// and has newLine()
BufferedWriter bw = new BufferedWriter(new FileWriter("log.txt"));
bw.write("DEPOSIT,5000.0");
bw.newLine();

// PrintWriter: gives you println() and printf(), just like System.out
PrintWriter pw = new PrintWriter(new FileWriter("students.txt"));
pw.println("261010101,Sabbir Hossain Robin,3.85");
pw.printf("%-15s %8.2f%n", "Keyboard", 1500.0);
```

`FileWriter` does the actual writing to disk; the outer layer adds convenience. You only need to close the **outermost** one: it closes the inner ones too.

> **বাংলায়:** একটা writer-কে আরেকটার ভেতরে **মুড়ে (wrap)** বাড়তি সুবিধা পাওয়া যায়, যেমন চিঠি খামে ভরে তারপর কুরিয়ারের ব্যাগে রাখা। `BufferedWriter` লেখাগুলো মেমরিতে জমিয়ে বড় বড় অংশে ডিস্কে লেখে (তাই দ্রুত), আর এতে `newLine()` আছে। `PrintWriter` দেয় `println()` আর `printf()`, ঠিক `System.out`-এর মতো। আসল ডিস্কে লেখার কাজটা করে ভেতরের `FileWriter`; বাইরের স্তর শুধু সুবিধা যোগ করে। শুধু **সবচেয়ে বাইরেরটা** close করলেই ভেতরেরগুলোও বন্ধ হয়ে যায়।

### 4.4 Closing, and try-with-resources

Writers keep text in a **buffer** (memory) and only push it to the disk when the buffer is full or when you **close** (or `flush()`) them. Forget to close, and your file may stay **empty**: there's no error message, the data is simply gone.

Closing correctly is harder than it looks, because an exception might jump past your `close()` call. Java's answer is **try-with-resources**: create the writer in brackets after `try`, and Java closes it automatically when the block ends, whether normally or because of an exception.

```java
try (PrintWriter writer = new PrintWriter(new FileWriter("students.txt"))) {
    writer.println("261010101,Sabbir Hossain Robin,3.85");
    // writer.close() happens automatically when this block ends
} catch (IOException e) {
    System.out.println("Could not save: " + e.getMessage());
}
```

Use try-with-resources **every time** you open a file. It works with anything that implements the `AutoCloseable` interface: all readers, writers and `Scanner`.

> **বাংলায়:** Writer লেখাগুলো আগে **buffer**-এ (মেমরিতে) জমায়, আর buffer ভরে গেলে বা তুমি **close** (বা `flush()`) করলে তবেই ডিস্কে পাঠায়। Close করতে ভুলে গেলে ফাইল **খালি** থেকে যেতে পারে, আর কোনো error message-ও আসবে না; ডেটা চুপচাপ হারিয়ে যাবে। সঠিকভাবে close করা যতটা সহজ মনে হয় ততটা নয়, কারণ মাঝখানে exception হলে `close()` লাইনটাই বাদ পড়ে যেতে পারে। এর সমাধান **try-with-resources**: `try`-এর পরের bracket-এ writer তৈরি করো, ব্লক শেষ হলে জাভা নিজেই সেটা বন্ধ করবে, স্বাভাবিকভাবে শেষ হোক বা exception-এর কারণে। ফাইল খুললে **প্রতিবার** এটা ব্যবহার করো। `AutoCloseable` interface implement করে এমন সবকিছুর সাথেই এটা চলে: সব reader, writer আর `Scanner`।

### 4.5 Appending instead of overwriting

Pass `true` as the second argument to `FileWriter` to **append** (add to the end) instead of erasing:

```java
new FileWriter("bank-log.txt")          // overwrite: old contents erased
new FileWriter("bank-log.txt", true)    // append: old contents kept, new text added at the end
```

> **বাংলায়:** `FileWriter`-এর দ্বিতীয় argument হিসেবে `true` দিলে পুরোনো লেখা না মুছে শেষে **যোগ (append)** হয়। `true` না দিলে আগের সব লেখা মুছে যায়। লগ ফাইল বা লেনদেনের ইতিহাসে সবসময় append ব্যবহার করো।

### 4.6 Reading: `BufferedReader`

`BufferedReader` reads a file **line by line**. `readLine()` returns the next line as a `String`, or **`null`** when there are no more lines:

```java
try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
    String line;
    while ((line = reader.readLine()) != null) {
        System.out.println(line);
    }
}
```

Read the `while` condition from the inside out: *read a line, store it in `line`, then check that it isn't `null`.* The extra brackets around `line = reader.readLine()` are required.

> **বাংলায়:** `BufferedReader` ফাইল **লাইন ধরে ধরে** পড়ে। `readLine()` পরের লাইনটা `String` হিসেবে দেয়, আর লাইন শেষ হয়ে গেলে দেয় **`null`**। `while`-এর শর্তটা ভেতর থেকে বাইরে পড়ো: "একটা লাইন পড়ো, `line`-এ রাখো, তারপর দেখো সেটা `null` কিনা।" `line = reader.readLine()`-এর চারপাশের বাড়তি bracket বাধ্যতামূলক।

### 4.7 Reading: `Scanner(File)`

You already know `Scanner` from keyboard input. Give it a `File` instead of `System.in` and it reads the file:

```java
try (Scanner scanner = new Scanner(new File("students.txt"))) {
    while (scanner.hasNextLine()) {
        String line = scanner.nextLine();
        System.out.println(line);
    }
}
```

`Scanner` can also read word by word or number by number (`next()`, `nextInt()`, `nextDouble()`), which is handy for simple files of numbers. For large files, `BufferedReader` is faster.

> **বাংলায়:** কিবোর্ড থেকে ইনপুট নেওয়ার `Scanner` তুমি আগেই চেনো। `System.in`-এর বদলে একটা `File` দিলে সেটা ফাইল পড়ে। `hasNextLine()` জিজ্ঞেস করে আর লাইন আছে কিনা, `nextLine()` সেই লাইনটা দেয়। `Scanner` শব্দ বা সংখ্যা ধরে ধরেও পড়তে পারে (`next()`, `nextInt()`), যেটা সংখ্যার ছোট ফাইলের জন্য সুবিধাজনক। বড় ফাইলের জন্য `BufferedReader` দ্রুততর।

### 4.8 Handling `IOException`

File methods throw **checked** exceptions, so you must either **catch** them or **declare** them with `throws`:

```java
// Option 1: catch it right here
try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
    ...
} catch (FileNotFoundException e) {
    System.out.println("No saved data yet.");          // specific problem first
} catch (IOException e) {
    System.out.println("Could not read: " + e.getMessage());   // any other I/O problem
}

// Option 2: declare it, and let the caller decide
public static ArrayList<Student> loadAll() throws IOException { ... }
```

`FileNotFoundException` is a **subclass** of `IOException`, so it must be caught **before** `IOException` (otherwise the compiler complains that it "has already been caught").

> **বাংলায়:** ফাইলের মেথডগুলো **checked** exception ছোড়ে, তাই হয় সেখানেই **catch** করতে হবে, নয়তো `throws` দিয়ে **declare** করে দিতে হবে, যাতে যে মেথড ডাকছে সে সিদ্ধান্ত নেয়। `FileNotFoundException` হলো `IOException`-এর **subclass**, তাই একে `IOException`-এর **আগে** catch করতে হয়; না হলে কম্পাইলার বলবে এটা "has already been caught"।

### 4.9 Saving objects as CSV lines

A file stores **text**, not objects. To save a `Student`, turn it into one line of text; to load it, split the line and rebuild the object. **CSV** (comma-separated values) is the simplest format, and Excel can open it:

```java
// Saving: object -> line
String line = id + "," + name + "," + cgpa;          // "261010101,Sabbir Hossain Robin,3.85"

// Loading: line -> object
String[] parts = line.split(",");                    // ["261010101", "Sabbir Hossain Robin", "3.85"]
double cgpa = Double.parseDouble(parts[2]);          // text -> number
Student s = new Student(parts[0], parts[1], cgpa);
```

Everything you read from a text file is a `String`. Numbers must be converted with `Integer.parseInt` or `Double.parseDouble`, which throw `NumberFormatException` if the text isn't a valid number.

> **বাংলায়:** ফাইলে থাকে **লেখা (text)**, object নয়। তাই একটা `Student` সেভ করতে তাকে এক লাইনের লেখায় রূপান্তর করতে হয়, আর লোড করার সময় লাইনটা ভেঙে আবার object বানাতে হয়। সবচেয়ে সহজ ফরম্যাট **CSV** (কমা দিয়ে আলাদা করা মান), যেটা Excel-এও খোলা যায়। মনে রাখো, টেক্সট ফাইল থেকে যা পড়বে সবই `String`; সংখ্যা চাইলে `Integer.parseInt` বা `Double.parseDouble` দিয়ে রূপান্তর করতে হবে, আর লেখাটা বৈধ সংখ্যা না হলে এরা `NumberFormatException` ছোড়ে।

### 4.10 A brief look at `java.nio.file.Files`

The modern `Files` class does whole jobs in one line. A file location is a `Path`:

```java
Path file = Path.of("posts.txt");

Files.writeString(file, "First post\n");                               // create or overwrite
Files.writeString(file, "Second post\n", StandardOpenOption.APPEND);   // add to the end
List<String> lines = Files.readAllLines(file);                         // every line, in a List
boolean exists = Files.exists(file);                                   // is it there?
Files.deleteIfExists(file);                                            // delete it
```

`readAllLines` loads the **whole file** into memory, which is perfect for small and medium files. For huge files (millions of lines), read line by line with `BufferedReader` instead. Note: `APPEND` alone fails if the file doesn't exist yet; add `StandardOpenOption.CREATE` to create it when needed.

> **বাংলায়:** আধুনিক `Files` ক্লাস পুরো কাজটা এক লাইনেই করে ফেলে। ফাইলের অবস্থান বোঝাতে `Path` ব্যবহার হয়: `Path.of("posts.txt")`। `writeString` ফাইল তৈরি বা overwrite করে, `APPEND` দিলে শেষে যোগ করে; `readAllLines` সব লাইন একটা `List<String>`-এ দেয়; `exists` দেখে ফাইল আছে কিনা; `deleteIfExists` মুছে ফেলে। `readAllLines` **পুরো ফাইল** একবারে মেমরিতে আনে, তাই ছোট-মাঝারি ফাইলের জন্য চমৎকার, কিন্তু লাখ লাখ লাইনের ফাইলের জন্য `BufferedReader` দিয়ে লাইন ধরে পড়াই ভালো। আর মনে রেখো, শুধু `APPEND` দিলে ফাইল না থাকলে error হয়; দরকারে তৈরি করতে চাইলে সাথে `StandardOpenOption.CREATE`-ও দাও।

---

## 5. The code: `Main.java` and `Student.java`, line by line

Open `Main.java` and `Student.java` next to this file. Here is what each important line does.

---

```java
public String toCsvLine() {
    return id + "," + name + "," + cgpa;
}
```

(`Student.java`.) Turns one object into one line of text, ready to be saved. Each field is separated by a comma.

> **বাংলায়:** (`Student.java`।) একটা object-কে এক লাইনের লেখায় রূপান্তর করে, যাতে সেভ করা যায়। প্রতিটি field কমা দিয়ে আলাদা।

---

```java
public static Student fromCsvLine(String line) {
    String[] parts = line.split(",");
    double cgpa = Double.parseDouble(parts[2]);
    return new Student(id, name, cgpa);
}
```

The exact reverse. It is `static` because we don't have a `Student` object yet: this method *creates* one from a line. `split(",")` cuts the line at every comma, and `Double.parseDouble` turns the text `"3.85"` into the number `3.85`.

> **বাংলায়:** ঠিক উল্টো কাজ। মেথডটা `static`, কারণ তখনো আমাদের কাছে কোনো `Student` object নেই; এই মেথডই লাইন থেকে একটা object *তৈরি* করে। `split(",")` প্রতিটি কমায় লাইনটা কাটে, আর `Double.parseDouble` লেখা `"3.85"`-কে সংখ্যা `3.85`-এ রূপান্তর করে।

---

```java
static final String FILE_NAME = "students.txt";
```

(`Main.java`.) The file name lives in one constant, so every method uses the same file and you can change it in one place.

> **বাংলায়:** (`Main.java`।) ফাইলের নাম একটা constant-এ রাখা হয়েছে, যাতে সব মেথড একই ফাইল ব্যবহার করে আর দরকার হলে এক জায়গায় বদলালেই হয়।

---

```java
try {
    saveAll(students);
    ...
} catch (IOException e) {
    System.out.println("File problem: " + e.getMessage());
}
```

The helper methods only **declare** `throws IOException`; `main` is where the problem is finally **handled**. One `try` covers all four disk operations.

> **বাংলায়:** Helper মেথডগুলো শুধু `throws IOException` **declare** করে; সমস্যাটা শেষ পর্যন্ত **সামলানো** হয় `main`-এ। একটা `try` দিয়েই চারটি ডিস্কের কাজ ঢাকা হয়েছে।

---

```java
try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
    for (Student s : list) {
        writer.println(s.toCsvLine());
    }
}
```

**The most important pattern in this lesson.** `new FileWriter(FILE_NAME)` opens the file in **overwrite** mode (created if missing). `PrintWriter` around it gives us `println`. The try-with-resources brackets guarantee the writer is closed, and the text flushed to disk, at the closing brace. There's no `catch` here because the method passes the exception up with `throws IOException`.

> **বাংলায়:** **এই লেসনের সবচেয়ে গুরুত্বপূর্ণ প্যাটার্ন।** `new FileWriter(FILE_NAME)` ফাইলটা **overwrite** mode-এ খোলে (না থাকলে তৈরি করে)। তার চারপাশের `PrintWriter` আমাদের `println` দেয়। Try-with-resources-এর bracket নিশ্চিত করে যে শেষ `}`-এ writer বন্ধ হবে আর লেখাগুলো ডিস্কে পৌঁছাবে। এখানে `catch` নেই, কারণ মেথডটা `throws IOException` দিয়ে exception ওপরে পাঠিয়ে দেয়।

---

```java
String line;
while ((line = reader.readLine()) != null) {
    list.add(Student.fromCsvLine(line));
}
```

(`loadAll`.) Reads until `readLine()` returns `null` (end of file). Each line becomes a **new** `Student` object. These are not the same objects we saved: they are rebuilt from text, which is exactly what happens when a real app restarts.

> **বাংলায়:** (`loadAll`।) `readLine()` যতক্ষণ না `null` দেয় (ফাইলের শেষ), ততক্ষণ পড়তে থাকে। প্রতিটি লাইন থেকে একটা **নতুন** `Student` object তৈরি হয়। এগুলো সেভ করা সেই একই object নয়, লেখা থেকে নতুন করে বানানো; বাস্তব অ্যাপ আবার চালু হলে ঠিক এটাই ঘটে।

---

```java
try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
    writer.write(s.toCsvLine());
    writer.newLine();
}
```

(`appendOne`.) The `true` means **append**: Rakib is added after the three existing students. `BufferedWriter` has no `println`, so we `write` the text and then call `newLine()`.

> **বাংলায়:** (`appendOne`।) `true` মানে **append**: আগের তিনজন স্টুডেন্টের পরে Rakib যোগ হয়। `BufferedWriter`-এ `println` নেই, তাই আগে `write` করে লেখা দিই, তারপর `newLine()` ডেকে লাইন শেষ করি।

---

```java
try (Scanner scanner = new Scanner(new File(FILE_NAME))) {
    while (scanner.hasNextLine()) {
        lineNumber++;
        System.out.println(lineNumber + ": " + scanner.nextLine());
    }
}
```

(`printWithLineNumbers`.) The same file read a second way. This method declares `throws FileNotFoundException`, because that is the only checked exception `new Scanner(File)` can throw.

> **বাংলায়:** (`printWithLineNumbers`।) একই ফাইল দ্বিতীয় উপায়ে পড়া। এই মেথড `throws FileNotFoundException` declare করে, কারণ `new Scanner(File)` শুধু এই checked exception-টাই ছুড়তে পারে।

---

```java
try (Scanner scanner = new Scanner(new File("old-students.txt"))) {
    ...
} catch (FileNotFoundException e) {
    System.out.println("Could not open the file: " + e.getMessage());
}
System.out.println("The program is still running. Bye!");
```

(STEP 6.) The file doesn't exist, so `new Scanner(...)` throws `FileNotFoundException`. Because we catch it, the program prints a friendly message and **keeps running**, instead of crashing with a stack trace.

> **বাংলায়:** (STEP 6।) ফাইলটা নেই, তাই `new Scanner(...)` `FileNotFoundException` ছোড়ে। আমরা catch করেছি বলে প্রোগ্রাম stack trace দিয়ে ক্র্যাশ না করে একটা বন্ধুসুলভ বার্তা দেখায় এবং **চলতে থাকে**।

---

## 6. Expected output

Output of `java Main.java`:

```
=== STEP 1: Students in memory ===
  Sabbir Hossain Robin (261010101), CGPA 3.85
  Tanvir Hasan (261010102), CGPA 3.1
  Farhana Akter (261010103), CGPA 3.62

=== STEP 2: Saved 3 students to students.txt ===

=== STEP 3: Loaded 3 students from students.txt ===
  Sabbir Hossain Robin (261010101), CGPA 3.85
  Tanvir Hasan (261010102), CGPA 3.1
  Farhana Akter (261010103), CGPA 3.62

=== STEP 4: Appended Rakib Hossain ===

=== STEP 5: The file now contains ===
1: 261010101,Sabbir Hossain Robin,3.85
2: 261010102,Tanvir Hasan,3.1
3: 261010103,Farhana Akter,3.62
4: 261010104,Rakib Hossain,2.95

=== STEP 6: Reading a missing file ===
Could not open the file: old-students.txt (No such file or directory)
The program is still running. Bye!
```

And this is what `students.txt` contains afterwards (open it in VS Code):

```
261010101,Sabbir Hossain Robin,3.85
261010102,Tanvir Hasan,3.1
261010103,Farhana Akter,3.62
261010104,Rakib Hossain,2.95
```

**Why does running it twice still give 4 lines, not 5?** `saveAll` uses overwrite mode, so every run starts the file from scratch, and only then appends Rakib.

**Why `3.1` and not `3.10`?** `3.10` and `3.1` are the same `double`, and Java prints it without the trailing zero, both on screen and in the file.

**The message in STEP 6** comes from the operating system. On Windows it reads `(The system cannot find the file specified)` instead.

> **বাংলায়:** দুইবার রান করলেও ফাইলে ৫টি নয়, ৪টি লাইনই থাকে, কারণ `saveAll` overwrite mode ব্যবহার করে, তাই প্রতিবার ফাইল শূন্য থেকে শুরু হয়, তারপর Rakib যোগ হয়। `3.10` আর `3.1` একই `double`, আর জাভা শেষের শূন্য বাদ দিয়ে প্রিন্ট করে, স্ক্রিনে এবং ফাইলেও। STEP 6-এর বার্তাটা আসে অপারেটিং সিস্টেম থেকে; Windows-এ এটা `(The system cannot find the file specified)` দেখাবে।

Output of `java Practice.java`:

```
=== Example 1: Bank Transaction Log ===
  DEPOSIT 5000.0
  WITHDRAW 1200.0
  DEPOSIT 750.5
  WITHDRAW 300.0
Transactions: 4, balance: 4250.5

=== Example 2: Shop Receipt ===
  ORDER #1001
  Wireless Mouse  x1   850.00
  USB Cable       x3   750.00
  Keyboard        x1  1500.00
  TOTAL               3100.00
(receipt.txt has 5 lines)

=== Example 3: Saved Posts (java.nio.file.Files) ===
posts.txt exists? true
Posts saved      : 3
Posts with #java : 2
Latest post      : Finished my #java project: a student manager

=== Example 4: Bad Lines and Missing Files ===
Skipped bad line: "Karim,abc"
Valid marks: 2, total: 169
NoSuchFileException: missing-file.txt

=== Example 5: App Settings ===
  theme -> dark
  language -> bn
  notifications -> on
Language setting: bn

Cleaned up 5 practice files.
```

**Why does Example 4 continue after the bad line?** The `try`/`catch` is *inside* the loop, so one bad line is skipped and the loop moves on to the next. If the `try` were around the whole loop, the first bad line would stop everything.

> **বাংলায়:** Example 4-এ খারাপ লাইনের পরেও প্রোগ্রাম চলতে থাকে, কারণ `try`/`catch` লুপের *ভেতরে*; তাই একটা খারাপ লাইন বাদ দিয়ে লুপ পরের লাইনে চলে যায়। `try` যদি পুরো লুপের বাইরে থাকত, তাহলে প্রথম খারাপ লাইনেই সব থেমে যেত।

---

## 7. Common mistakes and how to fix them

These are the **real** messages Java prints (the runtime ones are shown without the long stack trace).

| # | Mistake | Java says | Fix |
|---|---|---|---|
| 1 | Not handling the checked exception: `new FileWriter("notes.txt");` | `unreported exception IOException; must be caught or declared to be thrown` | Use try/catch, or add `throws IOException` to the method |
| 2 | Same with `new Scanner(new File(...))` | `unreported exception FileNotFoundException; must be caught or declared to be thrown` | Same fix |
| 3 | Forgetting to close a writer | No error at all. The file stays **empty**: a test printed `Size before close: 0`, then `Size after close: 11` | Always use try-with-resources |
| 4 | `new FileWriter(name)` when you meant to add a line | No error, but every old line is **erased** | Append mode: `new FileWriter(name, true)` |
| 5 | Reading a file that doesn't exist (method declared `throws IOException`, no catch) | Runtime: `java.io.FileNotFoundException: students.txt (No such file or directory)` | Catch `FileNotFoundException`, or check `Files.exists(...)` first |
| 6 | Missing brackets in the read loop: `while (line = reader.readLine() != null)` | `incompatible types: boolean cannot be converted to String` (and `String cannot be converted to boolean`) | `while ((line = reader.readLine()) != null)` |
| 7 | Catching `IOException` before `FileNotFoundException` | `exception FileNotFoundException has already been caught` | Catch the **specific** subclass first |
| 8 | A space after the comma in CSV: `"Rahim, 78"` then `Integer.parseInt(parts[1])` | Runtime: `NumberFormatException: For input string: " 78"` | `Integer.parseInt(parts[1].trim())` (`Double.parseDouble` happens to ignore spaces, `parseInt` doesn't) |
| 9 | An empty line in the file, then `parts[1]` | Runtime: `ArrayIndexOutOfBoundsException: Index 1 out of bounds for length 1` | Skip blank lines: `if (line.isBlank()) continue;` |
| 10 | Using the writer after the try-with-resources block | `cannot find symbol … symbol: variable writer` | Do all the writing *inside* the block; the writer is closed after it |
| 11 | `Files.writeString(path, text, StandardOpenOption.APPEND)` on a file that doesn't exist | Runtime: `java.nio.file.NoSuchFileException: new-posts.txt` | Add `StandardOpenOption.CREATE` as well |
| 12 | "I can't find my file!" after clicking **Run** in VS Code | No error | A relative path is relative to the **working directory**. VS Code usually runs programs from the folder you opened in VS Code, so look there, or run from the terminal after `cd` |

**Tip:** mistakes 3 and 4 are the most dangerous, because nothing tells you they happened. Open the file in VS Code after running your program and **look** at what was really saved.

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: checked exception সামলাতে ভুলে যাওয়া (কম্পাইলারই ধরবে); writer close না করা (কোনো error নেই, কিন্তু ফাইল **খালি** থেকে যায়); append করতে চেয়ে overwrite mode-এ খোলা (পুরোনো সব মুছে যায়); নেই এমন ফাইল পড়তে চাওয়া; read লুপে bracket ভুল করা; `IOException`-কে `FileNotFoundException`-এর আগে catch করা; CSV-তে কমার পরে স্পেস থাকায় `parseInt` ব্যর্থ হওয়া (`trim()` দাও); ফাইলে খালি লাইন থাকায় `parts[1]` না পাওয়া; try ব্লকের বাইরে writer ব্যবহার করা; ফাইল না থাকা অবস্থায় শুধু `APPEND` দিয়ে `writeString` করা; আর VS Code-এ Run করার পর ফাইল খুঁজে না পাওয়া (relative path working directory-র সাপেক্ষে, আর VS Code সাধারণত যে ফোল্ডার খুলেছ সেখান থেকে চালায়)।
>
> ৩ আর ৪ নম্বর ভুল সবচেয়ে বিপজ্জনক, কারণ কোনো বার্তাই তোমাকে জানায় না যে এগুলো ঘটেছে। প্রোগ্রাম চালানোর পর ফাইলটা VS Code-এ খুলে নিজের চোখে **দেখো** আসলে কী সেভ হয়েছে।

---

## 8. Comparing similar ideas

### `FileWriter` vs `BufferedWriter` vs `PrintWriter`

| | `FileWriter` | `BufferedWriter` | `PrintWriter` |
|---|---|---|---|
| Job | Actually writes characters to the file | Adds a memory buffer (fewer, bigger disk writes) | Adds `println`, `print`, `printf` |
| New line | `write("\n")` | `newLine()` | `println()` |
| Used alone? | Yes, but basic | Wraps a `FileWriter` | Wraps a `FileWriter` (or a `BufferedWriter`) |
| Throws `IOException` from `write`? | Yes | Yes | **No**: errors are hidden (check with `checkError()`) |
| Best for | Tiny jobs | Logs, many small writes | Formatted text, reports, CSV |

> **বাংলায়:** `FileWriter` আসলে ফাইলে অক্ষর লেখে। `BufferedWriter` মেমরিতে buffer যোগ করে (কম কিন্তু বড় বড় ডিস্ক-লেখা, তাই দ্রুত) আর `newLine()` দেয়। `PrintWriter` দেয় `println`, `printf`; তবে খেয়াল রেখো, এর মেথডগুলো `IOException` ছোড়ে না, error লুকিয়ে রাখে (`checkError()` দিয়ে দেখা যায়)। রিপোর্ট বা CSV-র জন্য `PrintWriter`, লগের জন্য `BufferedWriter`।

### `BufferedReader` vs `Scanner(File)` vs `Files.readAllLines`

| | `BufferedReader` | `Scanner(File)` | `Files.readAllLines` |
|---|---|---|---|
| Reads | Line by line (`readLine()`) | Lines, words or numbers | The whole file at once |
| End of file | `readLine()` returns `null` | `hasNextLine()` returns `false` | Not needed: you get a `List<String>` |
| Speed on big files | Fast | Slower | Uses a lot of memory |
| Best for | Large files, CSV | Small files of numbers/words | Small/medium files, shortest code |

> **বাংলায়:** `BufferedReader` লাইন ধরে পড়ে, ফাইল শেষ হলে `null` দেয়, বড় ফাইলেও দ্রুত। `Scanner(File)` লাইন, শব্দ বা সংখ্যা ধরে পড়তে পারে, কিন্তু তুলনামূলক ধীর। `Files.readAllLines` পুরো ফাইল একবারে একটা `List`-এ দেয়, কোড সবচেয়ে ছোট, কিন্তু বড় ফাইলে অনেক মেমরি লাগে।

### Overwrite vs append

| | Overwrite | Append |
|---|---|---|
| `java.io` | `new FileWriter(name)` | `new FileWriter(name, true)` |
| `java.nio.file` | `Files.writeString(path, text)` | `Files.writeString(path, text, StandardOpenOption.APPEND)` (+ `CREATE` if it may not exist) |
| Old contents | Erased | Kept |
| Use for | Saving the full, current state (the whole student list) | Logs and histories (transactions, chat messages) |

> **বাংলায়:** Overwrite পুরোনো লেখা মুছে নতুন করে লেখে; পুরো বর্তমান অবস্থা (যেমন সম্পূর্ণ স্টুডেন্ট তালিকা) সেভ করতে এটা ঠিক। Append পুরোনো লেখা রেখে শেষে যোগ করে; লগ আর ইতিহাসের (লেনদেন, চ্যাট মেসেজ) জন্য এটা ঠিক।

### `try`-`finally` vs try-with-resources

| | Old way: `try` / `finally` | try-with-resources |
|---|---|---|
| Code | `writer = …; try { … } finally { if (writer != null) writer.close(); }` | `try (PrintWriter writer = …) { … }` |
| Closing | You write it, and can forget it | Automatic, always |
| Readability | Long and nested | Short and clear |

> **বাংলায়:** পুরোনো পদ্ধতিতে `finally` ব্লকে নিজে হাতে `close()` লিখতে হতো, যেটা লম্বা আর ভুলে যাওয়ার সম্ভাবনা থাকে। Try-with-resources-এ বন্ধ করা হয় স্বয়ংক্রিয়ভাবে, সবসময়। নতুন কোডে সবসময় try-with-resources ব্যবহার করো।

### `FileNotFoundException` vs `NoSuchFileException` vs `IOException`

| Exception | Thrown by | Relationship |
|---|---|---|
| `IOException` | Almost every file operation | The parent of both below |
| `FileNotFoundException` | `java.io` classes (`FileReader`, `Scanner(File)`, …) | Subclass of `IOException` |
| `NoSuchFileException` | `java.nio.file.Files` methods | Subclass of `IOException` |

> **বাংলায়:** প্রায় সব ফাইলের কাজই `IOException` ছুড়তে পারে, আর বাকি দুটো তার subclass। ফাইল না পেলে `java.io`-র ক্লাসগুলো ছোড়ে `FileNotFoundException`, আর `java.nio.file.Files`-এর মেথডগুলো ছোড়ে `NoSuchFileException`। শুধু `IOException` catch করলে দুটোই ধরা পড়ে।

---

## 9. How to run

The folder name has spaces, so keep the quotes:

```bash
cd "/home/saimon/Java Programming/OOP by Java/05-Advanced/03-File-IO"

java Main.java       # creates students.txt in this folder
cat students.txt     # look at what was saved (or open it in VS Code)
java Practice.java   # the five extra examples
```

- `Main.java` creates **`students.txt`** in the folder you run it from and leaves it there, so you can open it. Delete it whenever you like; the next run creates it again.
- `Practice.java` creates `bank-log.txt`, `receipt.txt`, `posts.txt`, `marks.txt` and `settings.txt`, then **deletes them at the end**. To keep them and look inside, change `KEEP_FILES` to `true` at the top of `Practice.java`.
- `java Main.java` compiles `Student.java` automatically (Java 22+).

**In VS Code:** click the small **Run** link above `public static void main`. Remember (mistake 12): the files are then created in VS Code's working directory, which is usually the folder you opened in VS Code, not necessarily this topic folder.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd` করার সময় পুরো পথ কোটেশনের ভেতরে লেখো। `Main.java` যে ফোল্ডার থেকে চালাবে সেখানে **`students.txt`** তৈরি করে রেখে দেয়, যাতে তুমি খুলে দেখতে পারো; যখন খুশি মুছে ফেলতে পারো, পরের রানে আবার তৈরি হবে। `Practice.java` পাঁচটি ছোট ফাইল তৈরি করে আর শেষে **মুছে ফেলে**; ফাইলগুলো রেখে ভেতরে দেখতে চাইলে `Practice.java`-র ওপরে `KEEP_FILES`-কে `true` করে দাও। VS Code-এ Run চাপলে ফাইলগুলো তৈরি হবে VS Code-এর working directory-তে, যেটা সাধারণত VS Code-এ তুমি যে ফোল্ডার খুলেছ সেটা, এই টপিকের ফোল্ডার নাও হতে পারে।

---

## 10. Looking ahead

- **04-Lambdas-and-Streams:** `Files.readAllLines(path)` gives you a `List<String>`, and streams turn it into objects, filter them and add them up in a few lines. There's even `Files.lines(path)`, which reads a file directly as a `Stream<String>`.
- **Later in the course (JDBC):** when many users need the same data at once, or the data gets large, files are replaced by a **database**. The idea of "save, load, handle failures" stays the same.
- **06-Design-Patterns:** an app usually has exactly one logger or one settings object that reads/writes a file, a perfect use for the **Singleton** pattern.
- **07-Projects:** your banking and student management apps will save their data with exactly the `saveAll` / `loadAll` pattern from `Main.java`.

> **বাংলায়:** **Lambdas-and-Streams**-এ দেখবে `Files.readAllLines`-এর দেওয়া `List<String>`-কে stream দিয়ে কয়েক লাইনেই object-এ রূপান্তর, filter আর যোগ করা যায়; এমনকি `Files.lines(path)` সরাসরি ফাইলকে `Stream<String>` হিসেবে পড়ে। কোর্সের পরের দিকে **JDBC**-তে দেখবে, অনেক ইউজার একসাথে একই ডেটা চাইলে বা ডেটা অনেক বড় হলে ফাইলের জায়গায় **ডাটাবেস** আসে, কিন্তু "সেভ, লোড, ব্যর্থতা সামলানো" ধারণাটা একই থাকে। **Design Patterns**-এ দেখবে একটা অ্যাপে সাধারণত ফাইলে লেখার জন্য একটাই logger বা settings object থাকে, যেটা **Singleton**-এর আদর্শ উদাহরণ। আর **Projects**-এ তোমার ব্যাংকিং আর স্টুডেন্ট ম্যানেজমেন্ট অ্যাপ `Main.java`-র `saveAll`/`loadAll` প্যাটার্নেই ডেটা সেভ করবে।

---

## 11. Quick revision notes

- Memory (RAM) is temporary; files on disk **survive after the program ends**.
- Write: `FileWriter` (basic), wrapped in `BufferedWriter` (`newLine()`, faster) or `PrintWriter` (`println`, `printf`).
- `new FileWriter(name)` **overwrites**; `new FileWriter(name, true)` **appends**.
- Read: `BufferedReader.readLine()` (returns `null` at the end) or `Scanner(File)` with `hasNextLine()` / `nextLine()`.
- Always use **try-with-resources**: files are closed (and flushed) automatically. An unclosed writer can leave an empty file.
- File operations throw **checked** `IOException`; catch it or declare `throws IOException`. Catch `FileNotFoundException` **before** `IOException`.
- A relative path like `"students.txt"` is relative to the **working directory**.
- CSV: save with `id + "," + name + "," + cgpa`; load with `split(",")` and `Integer.parseInt` / `Double.parseDouble` (watch out for spaces and blank lines).
- `java.nio.file.Files`: `writeString`, `readAllLines`, `exists`, `deleteIfExists`, with `Path.of("…")`.
- **Exam tip:** be ready to write, from memory, a method that writes a list to a file with try-with-resources and another that reads it back with the `while ((line = reader.readLine()) != null)` loop.

> **বাংলায়:** পরীক্ষার আগের রাতে এগুলো আবার পড়ো: RAM অস্থায়ী, ফাইল প্রোগ্রাম শেষ হওয়ার পরেও থাকে। লিখতে `FileWriter`, তার ওপরে `BufferedWriter` বা `PrintWriter`। `new FileWriter(name)` overwrite করে, `new FileWriter(name, true)` append করে। পড়তে `BufferedReader` (শেষে `null`) বা `Scanner(File)`। সবসময় try-with-resources, নইলে ফাইল খালি থেকে যেতে পারে। ফাইলের কাজ checked `IOException` ছোড়ে; catch করো বা `throws` লেখো, আর `FileNotFoundException`-কে আগে catch করো। Relative path working directory-র সাপেক্ষে। CSV লোড করতে `split` আর `parse`, তবে স্পেস আর খালি লাইনের দিকে খেয়াল রাখো। **পরীক্ষার টিপ:** try-with-resources দিয়ে list ফাইলে লেখার মেথড, আর `while ((line = reader.readLine()) != null)` লুপ দিয়ে আবার পড়ার মেথড মুখস্থ থেকে লিখতে পারা প্র্যাকটিস করো।

---

## Next step

1. Run `Main.java` and `Practice.java`, open `students.txt`, and compare everything with what you expected.
2. Open **`Exercises.md`** and solve the 5 exercises on your own.
3. Check your work against **`Solutions.md`** only after you've really tried, then tell me when you're done and I'll review your code.

> **বাংলায়:** `Main.java` আর `Practice.java` রান করো, `students.txt` খুলে দেখো, আর সবকিছু তোমার প্রত্যাশার সাথে মিলিয়ে নাও। তারপর **`Exercises.md`** খুলে ৫টি অনুশীলনী নিজে নিজে সমাধান করো। সত্যিই চেষ্টা করার পরেই কেবল **`Solutions.md`** দেখে মিলিয়ে নাও। শেষ হলে আমাকে জানাও, আমি তোমার কোড রিভিউ করব।
