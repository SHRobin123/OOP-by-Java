# Java OOP Mastery

My path from Java basics to professional object-oriented programming.

> **বাংলায়:** জাভার বেসিক থেকে পেশাদার পর্যায়ের অবজেক্ট-ওরিয়েন্টেড প্রোগ্রামিং পর্যন্ত আমার শেখার পথ।

---

## Progress tracker

A topic is marked **✅ Completed** only after I understand it **and** have solved its exercises.

| Status | Meaning |
|---|---|
| ⬜ | Not started |
| 🟡 | In progress |
| ✅ | Completed |

### 01 · Java Fundamentals

| # | Topic | Status |
|---|---|---|
| 01 | [Variables](01-Java-Fundamentals/01-Variables/README.md) | 🟡 In progress |
| 02 | [Data Types](01-Java-Fundamentals/02-Data-Types/README.md) | ⬜ |
| 03 | [Operators](01-Java-Fundamentals/03-Operators/README.md) | ⬜ |
| 04 | [Conditions](01-Java-Fundamentals/04-Conditions/README.md) | ⬜ |
| 05 | [Loops](01-Java-Fundamentals/05-Loops/README.md) | ⬜ |
| 06 | [Arrays](01-Java-Fundamentals/06-Arrays/README.md) | ⬜ |
| 07 | [Methods](01-Java-Fundamentals/07-Methods/README.md) | ⬜ |

### 02 · OOP Basics

| # | Topic | Status |
|---|---|---|
| 01 | [Class](02-OOP-Basics/01-Class/README.md) | ⬜ |
| 02 | [Object](02-OOP-Basics/02-Object/README.md) (includes the **Main class** that creates objects) | ⬜ |
| 03 | [Attributes](02-OOP-Basics/03-Attributes/README.md) | ⬜ |
| 04 | [Methods](02-OOP-Basics/04-Methods/README.md) | ⬜ |
| 05 | [Constructors](02-OOP-Basics/05-Constructors/README.md) *(added: on the CT-1 list)* | ⬜ |

### 03 · Four Pillars

| # | Topic | Status |
|---|---|---|
| 01 | [Encapsulation](03-Four-Pillars/01-Encapsulation/README.md) | ⬜ |
| 02 | [Inheritance](03-Four-Pillars/02-Inheritance/README.md) | ⬜ |
| 03 | [Polymorphism](03-Four-Pillars/03-Polymorphism/README.md) (method overloading and overriding) | ⬜ |
| 04 | [Abstraction](03-Four-Pillars/04-Abstraction/README.md) | ⬜ |

### 04 · Intermediate

| # | Topic | Status |
|---|---|---|
| 01 | [Static and Final](04-Intermediate/01-Static-and-Final/README.md) | ⬜ |
| 02 | [Interfaces](04-Intermediate/02-Interfaces/README.md) | ⬜ |
| 03 | [Strings](04-Intermediate/03-Strings/README.md) | ⬜ |
| 04 | [Exception Handling](04-Intermediate/04-Exception-Handling/README.md) | ⬜ |

### 05 · Advanced

| # | Topic | Status |
|---|---|---|
| 01 | [Collections](05-Advanced/01-Collections/README.md) (List, Set, Map) | ⬜ |
| 02 | [Generics](05-Advanced/02-Generics/README.md) | ⬜ |
| 03 | [File I/O](05-Advanced/03-File-IO/README.md) | ⬜ |
| 04 | [Lambdas and Streams](05-Advanced/04-Lambdas-and-Streams/README.md) | ⬜ |

> JDBC (databases) is not in this roadmap yet, because it needs a database server and a driver installed first. We'll add it when the course reaches it.
>
> **বাংলায়:** JDBC (ডাটাবেস) এখনো এই রোডম্যাপে নেই, কারণ এর জন্য আগে একটা ডাটাবেস সার্ভার আর ড্রাইভার ইনস্টল করতে হয়। কোর্সে যখন আসবে, তখন যোগ করব।

### 06 · Design Patterns

| # | Topic | Status |
|---|---|---|
| 01 | [Singleton](06-Design-Patterns/01-Singleton/README.md) | ⬜ |
| 02 | [Factory](06-Design-Patterns/02-Factory/README.md) | ⬜ |
| 03 | [Strategy](06-Design-Patterns/03-Strategy/README.md) | ⬜ |
| 04 | [Observer](06-Design-Patterns/04-Observer/README.md) | ⬜ |

### 07 · Projects

Each project combines everything above into one complete program.

| # | Project | Status |
|---|---|---|
| 01 | [Bank Management System](07-Projects/01-Bank-Management-System/README.md) | ⬜ |
| 02 | [Student Management System](07-Projects/02-Student-Management-System/README.md) | ⬜ |
| 03 | [E-Commerce Cart](07-Projects/03-E-Commerce-Cart/README.md) | ⬜ |

---

## Class Test 1 topics → where to find them

| CT-1 topic | Roadmap topic |
|---|---|
| Basic Java | 01 · Java Fundamentals |
| Class | 02-OOP-Basics / 01-Class |
| Object | 02-OOP-Basics / 02-Object |
| Attributes and methods | 02-OOP-Basics / 03-Attributes, 04-Methods |
| Constructor | 02-OOP-Basics / 05-Constructors |
| Main class | 02-OOP-Basics / 02-Object |

---

## What's inside every topic folder

| File | Purpose |
|---|---|
| `README.md` | Concept explanation in English, with Bangla underneath |
| `Main.java` | The main runnable example |
| `Practice.java` | More practical examples |
| `Exercises.md` | 5 exercises, easy → challenging |
| `Solutions.md` | Full solutions. **I open it only after I've tried the exercises myself** |
| `Exercise1.java` … | **My own** solutions (I create these) |

From 02-OOP-Basics onwards, a folder also holds the **class files** its example uses (for example `Car.java`, `BankAccount.java`), one class per file. The project folders in 07 are made mostly of these class files.

> **বাংলায়:** 02-OOP-Basics থেকে প্রতিটি ফোল্ডারে উদাহরণে ব্যবহৃত **ক্লাস ফাইলগুলোও** থাকে (যেমন `Car.java`, `BankAccount.java`), প্রতি ফাইলে একটা করে ক্লাস। 07-এর প্রজেক্ট ফোল্ডারগুলো মূলত এই ধরনের ক্লাস ফাইল দিয়েই তৈরি।

---

## How to compile and run a Java program

```bash
# go into a topic folder (keep the quotes: the path has spaces)
cd "/home/saimon/Java Programming/OOP by Java/01-Java-Fundamentals/01-Variables"

javac Main.java     # 1. compile: Main.java -> Main.class (bytecode)
java Main           # 2. run: the JVM executes Main.class

java Main.java      # shortcut: compile + run in one step
```

In VS Code, open the file and click **Run** above `public static void main`.

> **বাংলায়:** প্রথমে `javac` দিয়ে কম্পাইল করলে `.class` ফাইল তৈরি হয়, তারপর `java` দিয়ে রান করতে হয়। শর্টকাট হিসেবে `java Main.java` দুটো কাজ একসাথে করে। VS Code-এ `main`-এর ওপরে **Run** ক্লিক করলেও চলবে।

**Folders with several class files** (02-OOP-Basics onwards): still run `java Main.java` from inside the folder. Since Java 22, the launcher finds the other `.java` files in the same folder by itself (`Car.java`, `BankAccount.java`, …). Blueprint files such as `Student.java` have no `main()`, so `java Student.java` gives `can't find main(String[]) or main() method`. That is expected: run `Main.java` or `Practice.java` instead.

> **বাংলায়:** **যেসব ফোল্ডারে কয়েকটা ক্লাস ফাইল আছে** (02-OOP-Basics থেকে), সেখানেও ফোল্ডারের ভেতরে গিয়ে `java Main.java` চালাও। Java 22 থেকে launcher নিজেই একই ফোল্ডারের অন্য `.java` ফাইলগুলো (`Car.java`, `BankAccount.java` …) খুঁজে নেয়। `Student.java`-এর মতো ব্লুপ্রিন্ট ফাইলে `main()` নেই, তাই সেগুলো সরাসরি রান করলে `can't find main` error আসে; এটা স্বাভাবিক, `Main.java` বা `Practice.java` রান করো।

### Red underlines in VS Code

Many folders have a class with the same name (there are 10 different `Student` classes). So that VS Code doesn't mix them up, **each topic folder is its own small Java project**: it holds three hidden helper files (`.project`, `.classpath`, `.settings/`), and VS Code builds into a hidden `.bin/` folder. They are hidden from the Explorer by `.vscode/settings.json`. Don't delete them. When you create a new topic folder, copy those three helper files into it and change the `<name>` in `.project` to something unique.

If red underlines ever say a constructor or method "is undefined", or "The type Main is already defined", while `java Main.java` runs fine, VS Code is using an old cache. Reset it: press `Ctrl+Shift+P`, run **Java: Clean Java Language Server Workspace**, then choose **Reload and delete**.

> **বাংলায়:** অনেক ফোল্ডারে একই নামের ক্লাস আছে (১০টা আলাদা `Student` ক্লাস)। VS Code যেন এগুলো গুলিয়ে না ফেলে, তাই **প্রতিটি টপিক ফোল্ডার আলাদা একটা ছোট Java প্রজেক্ট**: এতে তিনটা লুকানো সহায়ক ফাইল আছে (`.project`, `.classpath`, `.settings/`), আর VS Code লুকানো `.bin/` ফোল্ডারে বিল্ড করে। এগুলো মুছবে না। `java Main.java` ঠিকমতো চললেও যদি লাল দাগে "is undefined" বা "The type Main is already defined" দেখায়, তাহলে VS Code পুরোনো cache ব্যবহার করছে: `Ctrl+Shift+P` চেপে **Java: Clean Java Language Server Workspace** চালাও, তারপর **Reload and delete** বেছে নাও।

---

## Environment

- OpenJDK 25 (`javac 25.0.5.1`)
- VS Code with the Java Extension Pack
