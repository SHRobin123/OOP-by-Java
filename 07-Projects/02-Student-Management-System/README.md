# 02 · Student Management System

**Roadmap:** (06-Design-Patterns) 04-Observer → 01-Bank-Management-System → **02-Student-Management-System** → 03-E-Commerce-Cart

**Files in this folder**

| File | What it is / what to do with it |
|---|---|
| `README.md` | Read this first (you are here) |
| `Person.java` | Abstract parent class: name and e-mail of any person |
| `Student.java` | A `Person` with an ID, a department, enrolments, CGPA and a transcript |
| `Course.java` | One course: code, title and credits |
| `Enrollment.java` | One student in one course, with marks, letter grade and grade point |
| `GradeScale.java` | Utility class: marks → letter grade → grade point (UGC scale) |
| `StudentManager.java` | Service class: add, find, search, filter, sort, statistics |
| `StudentFileStore.java` | Saves students to a text file and loads them back |
| `StudentNotFoundException.java` | Custom checked exception for an unknown student ID |
| `Main.java` | Scripted demo of every feature (no input needed) |
| `Practice.java` | Interactive menu: try the system yourself |
| `Exercises.md` | 5 feature extensions for you to build |
| `Solutions.md` | Complete solutions (try the exercises first!) |

---

## 1. Why build this project?

Every university keeps the same records: who the students are, which courses they take, what marks they get, and what their CGPA is. Many departments still do this in spreadsheets. That works until someone types `B+` instead of `A-`, calculates a CGPA by hand and gets it wrong, or needs the merit list for a scholarship in five minutes.

The result portal you use at your own university is a program like this one. In this project you build a small version of it, and on the way you use almost everything from the roadmap at once: classes and objects, constructors, the four pillars, `static` and `final`, Strings, exceptions, collections, generics, lambdas and streams, and file I/O. A single topic teaches one tool; a project teaches you **how the tools work together**.

> **বাংলায়:** প্রতিটি বিশ্ববিদ্যালয়কে একই তথ্য রাখতে হয়: কারা শিক্ষার্থী, কে কোন কোর্স নিয়েছে, কত নম্বর পেয়েছে, আর তার CGPA কত। অনেক ডিপার্টমেন্ট এখনো এগুলো স্প্রেডশিটে রাখে। সমস্যা শুরু হয় যখন কেউ ভুল করে `A-`-এর জায়গায় `B+` লিখে ফেলে, হাতে CGPA হিসাব করতে গিয়ে ভুল করে, বা স্কলারশিপের জন্য পাঁচ মিনিটের মধ্যে মেধাতালিকা দরকার হয়।
>
> তোমার বিশ্ববিদ্যালয়ের রেজাল্ট পোর্টালটাও আসলে এমনই একটি প্রোগ্রাম। এই প্রজেক্টে তুমি তার একটি ছোট সংস্করণ বানাবে, আর সেটা করতে গিয়ে রোডম্যাপের প্রায় সবকিছু একসাথে ব্যবহার করবে: ক্লাস-অবজেক্ট, কনস্ট্রাক্টর, OOP-এর চার স্তম্ভ, `static` ও `final`, String, exception, collection, generics, lambda-stream আর file I/O। একটি টপিক তোমাকে একটি টুল শেখায়; একটি প্রজেক্ট শেখায় **টুলগুলো একসাথে কীভাবে কাজ করে**।

---

## 2. What it does: features

- **Courses** with a code, a title and credits (3.0 for a theory course, 1.5 for a lab). `"cse 102"` is cleaned to `CSE102`.
- **Admit students** with a validated 9-digit ID, name, e-mail and department.
- **Enrol** a student in a course with marks (0–100). Enrolling twice in the same course is rejected.
- **Automatic grades:** every mark becomes a letter grade and a grade point on the 4.00 scale below.
- **CGPA** for every student, always up to date, rounded to 2 decimals.
- **Marks correction** after an exam script is re-checked (the CGPA changes by itself).
- **Transcript** of one student, with credits, grades and CGPA.
- **Find by ID** (a missing ID throws a checked `StudentNotFoundException`), **search by name** (partial, case-insensitive) and **filter by department**.
- **Merit list** (CGPA high → low, ties by name), alphabetical list, top N students, average CGPA, students with an F.
- **Save and load** all students and their marks to a text file.
- An **interactive menu** (`Practice.java`) that handles wrong input without crashing.

> **বাংলায়:** এই সিস্টেমে কোর্স থাকে কোড, নাম আর ক্রেডিটসহ (থিওরি ৩.০, ল্যাব ১.৫)। শিক্ষার্থী ভর্তি করা যায় যাচাই করা ৯ অঙ্কের আইডি, নাম, ই-মেইল আর ডিপার্টমেন্ট দিয়ে। প্রতিটি কোর্সে নম্বর (০–১০০) দিলে সিস্টেম নিজেই লেটার গ্রেড, গ্রেড পয়েন্ট আর CGPA বের করে। খাতা পুনর্মূল্যায়নের পর নম্বর বদলানো যায়, আর CGPA নিজে থেকেই আপডেট হয়। আইডি দিয়ে খোঁজা, নামের অংশ দিয়ে সার্চ, ডিপার্টমেন্ট অনুযায়ী ফিল্টার, CGPA অনুযায়ী মেধাতালিকা, গড় CGPA, ফাইলে সেভ আর ফাইল থেকে লোড, সবই আছে। `Practice.java`-তে একটি মেনু আছে, যেটা ভুল ইনপুট পেলেও ক্র্যাশ করে না।

### 2.1 The grading scale used (UGC Bangladesh uniform grading system)

Most public and private universities in Bangladesh use this scale from the University Grants Commission (UGC):

| Marks | Letter grade | Grade point |
|---|---|---|
| 80–100 | A+ | 4.00 |
| 75–79 | A | 3.75 |
| 70–74 | A- | 3.50 |
| 65–69 | B+ | 3.25 |
| 60–64 | B | 3.00 |
| 55–59 | B- | 2.75 |
| 50–54 | C+ | 2.50 |
| 45–49 | C | 2.25 |
| 40–44 | D | 2.00 |
| below 40 | F | 0.00 |

**CGPA formula used in this project:**

```
CGPA = sum of (grade point × credits) / sum of credits      (over ALL enrolled courses)
```

Worked example (Robin in `Main.java`): CSE101 A+ (4.00 × 3.0 = 12.00), CSE102 A+ (4.00 × 1.5 = 6.00), MAT101 A (3.75 × 3.0 = 11.25), PHY101 A- (3.50 × 3.0 = 10.50). Total points 39.75, total credits 10.5, so CGPA = 39.75 / 10.5 = 3.7857… → **3.79**.

Rules in this project: an **F counts as 0.00 and its credits stay in the total** (so an F pulls the CGPA down), and the result is **rounded** to 2 decimals. Universities differ in the details: some replace an F with the retake grade, some leave F credits out of the CGPA, and some truncate instead of rounding. Check your own university's rules.

> **বাংলায়:** বাংলাদেশের বেশিরভাগ সরকারি ও বেসরকারি বিশ্ববিদ্যালয় UGC-র এই অভিন্ন গ্রেডিং পদ্ধতি ব্যবহার করে: ৮০ বা তার বেশি পেলে A+ (৪.০০), ৭৫–৭৯ পেলে A (৩.৭৫), এভাবে ধাপে ধাপে নেমে ৪০–৪৪ পেলে D (২.০০), আর ৪০-এর নিচে F (০.০০)।
>
> CGPA বের করতে প্রতিটি কোর্সের গ্রেড পয়েন্টকে তার ক্রেডিট দিয়ে গুণ করে সব যোগ করা হয়, তারপর মোট ক্রেডিট দিয়ে ভাগ করা হয়। যেমন Robin-এর মোট পয়েন্ট ৩৯.৭৫, মোট ক্রেডিট ১০.৫, তাই CGPA = ৩৯.৭৫ / ১০.৫ = ৩.৭৮৫৭… → **৩.৭৯**। এই প্রজেক্টে F-এর পয়েন্ট ০.০০ ধরা হয় এবং তার ক্রেডিটও মোট ক্রেডিটে থাকে, তাই F পেলে CGPA কমে যায়। ফলাফল দুই দশমিক ঘর পর্যন্ত রাউন্ড করা হয়। তবে খুঁটিনাটি নিয়ম বিশ্ববিদ্যালয়ভেদে আলাদা: কোথাও রিটেক করলে F-এর জায়গায় নতুন গ্রেড বসে, কোথাও F-এর ক্রেডিট CGPA-তে ধরা হয় না। তোমার নিজের বিশ্ববিদ্যালয়ের নিয়ম মিলিয়ে নিও।

---

## 3. OOP concepts → where they are used

| OOP concept | Where it's used (class / method) | Why here |
|---|---|---|
| Class and object | `Course`, `Student`, `Enrollment` … objects created in `Main` | Each real thing (a course, a student, a result) becomes one object |
| Constructor + validation | `Student(...)`, `Course(...)`, `Enrollment(...)` | An object can never be created in a broken state |
| Encapsulation | `private` fields everywhere; `Enrollment.setMarks()` validates; `Student.getEnrollments()` returns a read-only list | Nobody can store 105 marks or delete a student's courses from outside |
| Inheritance | `Student extends Person`, `super(name, email)` | A student *is a* person; name/e-mail code is written once |
| Abstraction | `abstract class Person`, `abstract String getRole()` | "A person" alone is too vague to create; each kind must say its role |
| Polymorphism | `Person person = rahim; person.getRole()`; `toString()` overrides; `println(student)` | The object decides which method runs, not the variable type |
| Method overriding | `getRole()`, `toString()` in `Student`, `Course`, `Enrollment` | Each class describes itself in its own way |
| Method overloading | `StudentManager.addStudent(Student)` and `addStudent(String, String, String, String)` | Same job, two convenient ways to call it |
| Interface | `Comparator<Student>` (implemented by lambdas), `List`, `Map` | We program to the interface type: `Map<String, Student> students = new LinkedHashMap<>()` |
| `static` | `GradeScale.letterFor()`, `Student.ID_LENGTH`, private static validators, Practice's helpers | Things that belong to the class, not to one object |
| `final` | `final class GradeScale`, `final` fields in `Course`, constants like `PASS_MARK` | Values that must never change |
| String methods | `trim`, `toUpperCase`, `toLowerCase`, `contains`, `indexOf`, `isBlank`, `charAt`, `split`, `String.join`, `String.format`, `StringBuilder` | Cleaning and checking input, building the transcript, reading the file |
| Custom exception | `StudentNotFoundException extends Exception` (checked) | The caller **must** handle "no such student" |
| Built-in exceptions | `IllegalArgumentException`, `IOException`, `NumberFormatException`, `UnsupportedOperationException` | Bad values, file problems, bad numbers, read-only lists |
| Collections | `LinkedHashMap<String, Student>`, `ArrayList<Enrollment>`, `List.of(...)` | Fast lookup by ID, ordered lists of results |
| Generics | `List<Student>`, `Map<String, Student>`, `List<Enrollment>` | The compiler guarantees only students go into a student list |
| Lambdas / method references | `s -> s.getName()...`, `Student::calculateCgpa`, `(a, b) -> a.getName().compareToIgnoreCase(...)` | Short, readable rules for filtering and sorting |
| Streams | `filter`, `mapToDouble`, `sum`, `average`, `anyMatch`, `limit`, `toList` in `StudentManager` and `Student` | Search, statistics and top-N in one readable chain |
| Comparator | `comparingDouble(Student::calculateCgpa).reversed().thenComparing(Student::getName)` | The merit list: CGPA high → low, ties by name |
| File I/O | `StudentFileStore.save()` / `load()`: `BufferedWriter`, `BufferedReader`, try-with-resources, `Files.deleteIfExists` | Data survives after the program ends |
| Design idea | Separation of concerns: model classes, a service (`StudentManager`), a storage class (`StudentFileStore`) | Each class has one job; storage can change without touching the rest |
| Enum | Not used: the 10 grades live in three arrays in `GradeScale` | A `Grade` enum would be a nice upgrade (see section 10) |

> **বাংলায়:** এই টেবিলটা হলো পুরো রোডম্যাপের একটা মানচিত্র: কোন ধারণা কোন ক্লাসে বা মেথডে কাজে লেগেছে, আর কেন। যেমন encapsulation-এর জন্য সব field `private`, আর `setMarks()` আগে যাচাই করে তারপর নম্বর রাখে, তাই কেউ ১০৫ নম্বর বসাতে পারে না। Inheritance: `Student` আসলে একজন `Person`, তাই নাম-ইমেইলের কোড একবারই লেখা হয়েছে। Abstraction: শুধু "একজন মানুষ" দিয়ে অবজেক্ট বানানোর মানে হয় না, তাই `Person` abstract। Polymorphism: `Person` টাইপের ভেরিয়েবলে `Student` অবজেক্ট রাখলেও `getRole()` ডাকলে `Student`-এর মেথডই চলে। Overloading: `addStudent` মেথডটি দুইভাবে ডাকা যায়, একটি `Student` অবজেক্ট দিয়ে বা চারটি সাধারণ মান দিয়ে। Interface হিসেবে এখানে নিজেরা নতুন interface লিখিনি, জাভার `Comparator`, `List`, `Map` ব্যবহার করেছি। মেধাতালিকা বানাতে Comparator আর lambda, পরিসংখ্যানে stream, আর ডেটা স্থায়ীভাবে রাখতে file I/O। পড়ার সময় প্রতিটি সারির পাশে কোডটা খুলে মিলিয়ে দেখো।

---

## 4. Class diagram

```
                          +-------------------------+
                          | <<abstract>> Person     |
                          |-------------------------|
                          | - name, email           |
                          | + getRole()  {abstract} |
                          +-------------------------+
                                       ^
                                       | extends
                                       |
+--------------------+ 1  * +-------------------------+ 1  * +--------------------+
| StudentManager     |<>--->| Student                 |<>--->| Enrollment         |
|--------------------|      |-------------------------|      |--------------------|
| - students :       |      | - studentId, department |      | - course, marks    |
|   LinkedHashMap    |      | - enrollments : List    |      | + getGradeLetter() |
| + addStudent()     |      | + enroll()              |      | + getGradePoint()  |
| + findById()       |      | + updateMarks()         |      | + setMarks()       |
| + searchByName()   |      | + calculateCgpa()       |      +--------------------+
| + sortedByCgpa()   |      | + getTranscript()       |         |            :
+--------------------+      +-------------------------+         | 1          : uses
     :                                ^                          v            v
     : throws                         : saves / loads   +--------------+ +--------------------+
     v                                :                 | Course       | | <<final>>          |
+--------------------------+ +------------------------+ |--------------| | GradeScale         |
| StudentNotFoundException | | StudentFileStore       | | - code       | |--------------------|
| extends Exception        | | + save(List<Student>)  | | - title      | | + letterFor(marks) |
+--------------------------+ | + load()               | | - credits    | | + pointFor(marks)  |
                             +------------------------+ +--------------+ +--------------------+
```

**Legend**

| Symbol | Meaning |
|---|---|
| `^` with `extends` | Inheritance: the arrow points to the parent class |
| `<>--->` with `1  *` | "Has / contains": one manager holds many students; one student holds many enrolments |
| `--->` / `v` with `1` | Has a reference: each enrolment points to exactly one course |
| `:` dotted line | "Uses / depends on": calls methods or throws, but does not own it |
| `-` / `+` | `private` / `public` member |

`Main` and `Practice` are not drawn: they sit "on top" and use `StudentManager`, `StudentFileStore` and the model classes.

> **বাংলায়:** ডায়াগ্রামের ওপরে আছে abstract `Person`, তার নিচে `Student`, যে `Person`-কে extend করে (তীর সবসময় parent-এর দিকে)। `StudentManager`-এর ভেতরে অনেক `Student` থাকে, আর প্রতিটি `Student`-এর ভেতরে অনেক `Enrollment` (`<>--->` মানে "ভেতরে ধরে রাখে", `1  *` মানে একটির ভেতরে অনেকগুলো)। প্রতিটি `Enrollment` ঠিক একটি `Course`-কে নির্দেশ করে, আর গ্রেড বের করতে `GradeScale` ব্যবহার করে। ডটেড লাইন মানে শুধু ব্যবহার করে, নিজের ভেতরে রাখে না: যেমন `StudentManager` দরকার হলে `StudentNotFoundException` throw করে, আর `StudentFileStore` শিক্ষার্থীদের সেভ ও লোড করে। `Main` আর `Practice` সবার ওপরে বসে এই ক্লাসগুলো ব্যবহার করে, তাই ডায়াগ্রামে আঁকা হয়নি।

---

## 5. File-by-file walkthrough

Read the files in this order: small building blocks first, then the classes that use them.

> **বাংলায়:** ফাইলগুলো এই ক্রমে পড়ো: আগে ছোট ছোট ভিত্তি-ক্লাস, তারপর যেসব ক্লাস সেগুলো ব্যবহার করে।

### 5.1 `GradeScale.java`: marks → grade

A **utility class**: it has no fields that belong to objects, only `static` constants and `static` methods. Every other class asks it "what grade is 77 marks?".

```java
public final class GradeScale {
    ...
    private GradeScale() {
        // no objects: everything here is static
    }
```

`final` means no class can extend it, and the `private` constructor means nobody can write `new GradeScale()`. You call its methods on the class itself: `GradeScale.letterFor(77)`. Java's own `Math` class is built the same way (`Math.max`, `Math.round`).

> **বাংলায়:** এটা একটি **utility class**: এর কোনো অবজেক্ট-নির্দিষ্ট field নেই, আছে শুধু `static` constant আর `static` মেথড। `final` থাকায় কেউ একে extend করতে পারবে না, আর constructor `private` হওয়ায় কেউ `new GradeScale()` লিখতে পারবে না। মেথডগুলো সরাসরি ক্লাসের নাম দিয়ে ডাকতে হয়: `GradeScale.letterFor(77)`। জাভার নিজস্ব `Math` ক্লাসও ঠিক এভাবে বানানো।

```java
private static final int[] MIN_MARKS = {80, 75, 70, 65, 60, 55, 50, 45, 40, 0};
private static final String[] LETTERS = {"A+", "A", "A-", "B+", "B", "B-", "C+", "C", "D", "F"};
private static final double[] POINTS = {4.00, 3.75, 3.50, 3.25, 3.00, 2.75, 2.50, 2.25, 2.00, 0.00};
```

The whole grading table from section 2.1 in three arrays that are read **by the same index**: index 2 means "70 or more → `A-` → 3.50". `indexFor(marks)` walks from the top row down and stops at the first minimum the marks reach. Changing the scale means changing only these three lines.

> **বাংলায়:** সেকশন ২.১-এর পুরো গ্রেডিং টেবিল এই তিনটি array-তে আছে, আর তিনটিকে **একই index** দিয়ে একসাথে পড়া হয়: index 2 মানে "৭০ বা তার বেশি → `A-` → ৩.৫০"। `indexFor(marks)` মেথড ওপরের সারি থেকে নিচে নামতে থাকে, আর যে সারির ন্যূনতম নম্বর পূরণ হয় সেখানেই থামে। স্কেল বদলাতে চাইলে শুধু এই তিন লাইন বদলালেই হবে।

```java
public static void checkMarks(int marks) {
    if (marks < 0 || marks > MAX_MARKS) {
        throw new IllegalArgumentException("Marks must be between 0 and " + MAX_MARKS + ", got " + marks + ".");
    }
}
```

One place checks marks for the whole project. `Enrollment` calls it in its constructor and in `setMarks()`, so wrong marks can never be stored anywhere.

> **বাংলায়:** পুরো প্রজেক্টে নম্বর যাচাই হয় এই এক জায়গায়। `Enrollment` তার constructor-এ আর `setMarks()`-এ এটাকে ডাকে, তাই কোথাও ভুল নম্বর জমা হওয়ার সুযোগ নেই।

### 5.2 `Course.java`: an immutable course

```java
private final String code;
private final String title;
private final double credits;
```

All fields are `final` and there are no setters, so a `Course` object can never change after it is built (it is **immutable**). That is safe because many students share the same `Course` object: if one student's course could change, everyone's would.

> **বাংলায়:** তিনটি field-ই `final`, আর কোনো setter নেই, তাই একবার তৈরি হওয়ার পর `Course` অবজেক্ট আর বদলানো যায় না (একে বলে **immutable**)। এটা নিরাপদ, কারণ অনেক শিক্ষার্থী একই `Course` অবজেক্ট শেয়ার করে। একজনের কোর্স বদলানো গেলে সবার কোর্সই বদলে যেত।

```java
this.code = code.trim().toUpperCase().replace(" ", "");
```

String methods chained together: remove spaces at the ends, make it upper case, remove spaces inside. So `"cse 102"` becomes `"CSE102"`. Remember that Strings are immutable too: each method returns a **new** String, which is why we store the result.

> **বাংলায়:** এখানে কয়েকটি String মেথড পরপর চেইন করা হয়েছে: দুই পাশের স্পেস বাদ, বড় হাতের অক্ষর, তারপর ভেতরের স্পেস বাদ। ফলে `"cse 102"` হয়ে যায় `"CSE102"`। মনে রাখো, String-ও immutable: প্রতিটি মেথড একটি **নতুন** String ফেরত দেয়, তাই ফলাফলটা field-এ রাখতে হয়।

### 5.3 `Enrollment.java`: one result

An `Enrollment` connects one `Course` with the marks one student got in it.

```java
private final Course course;   // which course (never changes)
private int marks;             // can change after a re-check, so not final
```

`course` is `final` (a result never moves to another course), but `marks` is not, because a re-checked script can change the marks.

> **বাংলায়:** `Enrollment` একটি `Course`-এর সাথে একজন শিক্ষার্থীর পাওয়া নম্বর যুক্ত করে। `course` field `final`, কারণ একটি ফলাফল কখনো অন্য কোর্সে সরে যায় না। কিন্তু `marks` final নয়, কারণ খাতা পুনর্মূল্যায়নের পর নম্বর বদলাতে পারে।

```java
public String getGradeLetter() {
    return GradeScale.letterFor(marks);
}
```

The grade is **not stored** in a field. It is calculated from the marks every time it is asked for. If we stored it, we would have to remember to update it in `setMarks()`, and one day someone would forget. A value you can calculate should usually be calculated, not stored.

> **বাংলায়:** গ্রেড কোনো field-এ **জমা রাখা হয় না**; যতবার চাওয়া হয়, ততবার নম্বর থেকে হিসাব করা হয়। জমা রাখলে `setMarks()`-এ সেটাও আপডেট করার কথা মনে রাখতে হতো, আর কোনো একদিন কেউ ভুলে যেত। যে মান হিসাব করে বের করা যায়, সেটা সাধারণত জমা না রেখে হিসাব করাই ভালো।

```java
return String.format("%-6s  %-28s  %4.1f  %5d  %-2s  %4.2f", ...);
```

`toString()` builds one transcript row. `%-6s` = text, left-aligned in 6 characters; `%4.1f` = a decimal in 4 characters with 1 digit after the point; `%5d` = a whole number in 5 characters. This keeps the columns straight.

> **বাংলায়:** `toString()` ট্রান্সক্রিপ্টের একটি সারি বানায়। `%-6s` মানে লেখা, ৬ ঘরের মধ্যে বাম দিকে সাজানো; `%4.1f` মানে দশমিক সংখ্যা, ৪ ঘরে, দশমিকের পর ১ অঙ্ক; `%5d` মানে পূর্ণসংখ্যা, ৫ ঘরে। এতে কলামগুলো সোজা থাকে।

### 5.4 `Person.java`: the abstract parent

```java
public abstract class Person {
    private String name;
    private String email;

    protected Person(String name, String email) {
        this.name = validateName(name);
        this.email = validateEmail(email);
    }

    public abstract String getRole();
```

`abstract class` = you cannot write `new Person(...)`; you can only create subclasses. `abstract String getRole()` has no body: every subclass **must** write one, or it will not compile. The constructor is `protected` because only subclasses call it (through `super(...)`). Today the only subclass is `Student`; a `Teacher` could be added later without changing `Person`.

> **বাংলায়:** `abstract class` মানে `new Person(...)` লেখা যাবে না; শুধু এর subclass-এর অবজেক্ট বানানো যাবে। `abstract String getRole()`-এর কোনো body নেই: প্রতিটি subclass-কে এটা **অবশ্যই** লিখতে হবে, নইলে কোড কম্পাইল হবে না। Constructor `protected`, কারণ শুধু subclass-গুলো `super(...)` দিয়ে এটাকে ডাকে। এখন একমাত্র subclass `Student`; পরে `Person` না বদলেই একটি `Teacher` ক্লাস যোগ করা যাবে।

```java
private static String validateEmail(String email) {
    ...
    String cleaned = email.trim().toLowerCase();
    int atPosition = cleaned.indexOf('@');                  // -1 if there is no '@'
    int dotAfterAt = cleaned.indexOf('.', atPosition + 1);  // first '.' after the '@'
```

A simple e-mail check with `indexOf`: there must be text before the `@`, a `.` somewhere after it, and no spaces. The constructor and `setEmail()` both use this one method, so the rule lives in one place. It is `private static` because it needs no object and nobody outside should call it.

> **বাংলায়:** `indexOf` দিয়ে একটি সহজ ই-মেইল যাচাই: `@`-এর আগে কিছু লেখা থাকতে হবে, পরে কোথাও একটি `.` থাকতে হবে, আর কোনো স্পেস থাকা যাবে না। Constructor আর `setEmail()` দুজনেই এই একটি মেথড ব্যবহার করে, তাই নিয়মটা এক জায়গাতেই থাকে। মেথডটি `private static`, কারণ এর কোনো অবজেক্ট লাগে না আর বাইরের কারও এটা ডাকার দরকার নেই।

### 5.5 `Student.java`: the heart of the project

```java
public class Student extends Person {
    ...
    public Student(String studentId, String name, String email, String department) {
        super(name, email);                          // Person checks the name and e-mail
        this.studentId = validateId(studentId);
        this.department = validateDepartment(department);
    }

    @Override
    public String getRole() {
        return "Student";
    }
```

`extends Person` gives `Student` the name, the e-mail and their getters/setters for free. `super(name, email)` runs the parent's constructor first, then `Student` checks its own fields. `@Override` asks the compiler to confirm that we really are overriding a parent method (a typo like `getrole()` would then be an error, not a silent new method).

> **বাংলায়:** `extends Person` লেখায় `Student` বিনা খরচে নাম, ই-মেইল আর সেগুলোর getter-setter পেয়ে যায়। `super(name, email)` আগে parent-এর constructor চালায়, তারপর `Student` নিজের field-গুলো যাচাই করে। `@Override` কম্পাইলারকে বলে নিশ্চিত করতে যে আমরা সত্যিই parent-এর একটি মেথড override করছি। ভুল বানানে `getrole()` লিখলে তখন error আসবে, চুপচাপ নতুন একটা মেথড তৈরি হবে না।

```java
public List<Enrollment> getEnrollments() {
    return Collections.unmodifiableList(enrollments);
}
```

**Encapsulation for collections.** If we returned `enrollments` itself, any class could call `getEnrollments().clear()` and wipe a student's results. The read-only view lets others read the list; trying to change it throws `UnsupportedOperationException` (you will see this in section 10 of `Main`'s output).

> **বাংলায়:** **Collection-এর ক্ষেত্রে encapsulation।** আসল `enrollments` লিস্টটা ফেরত দিলে যেকোনো ক্লাস `getEnrollments().clear()` লিখে একজন শিক্ষার্থীর সব ফলাফল মুছে দিতে পারত। Read-only view দিলে অন্যরা লিস্টটা পড়তে পারে, কিন্তু বদলাতে গেলে `UnsupportedOperationException` হয় (`Main`-এর আউটপুটের সেকশন ১০-এ এটা দেখবে)।

```java
public Enrollment enroll(Course course, int marks) {
    Enrollment enrollment = new Enrollment(course, marks);
    addEnrollment(enrollment);
    return enrollment;
}
```

`enroll()` is the easy way: give a course and marks. `addEnrollment()` accepts a ready-made `Enrollment`, **including any subclass of it** (Exercise 5 uses this). `addEnrollment()` also refuses a second enrolment in the same course code.

> **বাংলায়:** `enroll()` সহজ উপায়: কোর্স আর নম্বর দিলেই হলো। `addEnrollment()` একটি তৈরি `Enrollment` নেয়, **তার যেকোনো subclass-সহ** (Exercise 5-এ এটা কাজে লাগবে)। একই কোর্স কোডে দ্বিতীয়বার এনরোল করতে চাইলে `addEnrollment()` সেটা প্রত্যাখ্যান করে।

```java
public double calculateCgpa() {
    double totalCredits = getTotalCredits();
    if (totalCredits == 0) {
        return 0.0;                      // no courses yet: avoid dividing by zero
    }
    double totalPoints = 0;
    for (Enrollment e : enrollments) {
        totalPoints += e.getGradePoint() * e.getCourse().getCredits();
    }
    double cgpa = totalPoints / totalCredits;
    return Math.round(cgpa * 100) / 100.0;   // 3.7857... -> 3.79
}
```

The formula from section 2.1. The `if` protects a new student with no courses from a division by zero. `Math.round(cgpa * 100) / 100.0` rounds to 2 decimals: 3.7857 × 100 = 378.57 → 379 → 3.79. Note `100.0`, not `100`: dividing a `long` by an `int` would throw the decimals away.

> **বাংলায়:** এটা সেকশন ২.১-এর সূত্র। নতুন শিক্ষার্থীর কোনো কোর্স না থাকলে শূন্য দিয়ে ভাগ হয়ে যেত, `if` সেটা আটকায়। `Math.round(cgpa * 100) / 100.0` দুই দশমিক ঘরে রাউন্ড করে: ৩.৭৮৫৭ × ১০০ = ৩৭৮.৫৭ → ৩৭৯ → ৩.৭৯। খেয়াল করো, `100` না লিখে `100.0` লেখা হয়েছে: `long`-কে `int` দিয়ে ভাগ করলে দশমিকের অংশ হারিয়ে যেত।

```java
public String getTranscript() {
    StringBuilder sb = new StringBuilder();
    ...
    for (Enrollment e : enrollments) {
        sb.append(e).append("\n");          // uses Enrollment.toString()
    }
```

`StringBuilder` builds a long text piece by piece without creating a new String at every `+`. The method **returns** the text instead of printing it, so `Main` can print it, `Practice` can print it, and Exercise 3 can write it to a file.

> **বাংলায়:** `StringBuilder` দিয়ে লম্বা লেখা টুকরো টুকরো করে জোড়া লাগানো হয়, প্রতিটি `+`-এ নতুন String তৈরি না করেই। মেথডটি লেখাটা প্রিন্ট না করে **ফেরত দেয়**, তাই `Main` সেটা প্রিন্ট করতে পারে, `Practice`-ও পারে, আর Exercise 3-এ সেটা ফাইলে লেখা যায়।

### 5.6 `StudentNotFoundException.java`: a custom checked exception

```java
public class StudentNotFoundException extends Exception {
    private static final long serialVersionUID = 1L;
    private final String studentId;

    public StudentNotFoundException(String studentId) {
        super("No student found with ID " + studentId + ".");
        this.studentId = studentId;
    }
```

Because it `extends Exception` (and not `RuntimeException`), it is **checked**: the compiler refuses to compile any call to `findById()` that neither catches it nor declares `throws`. `super(message)` stores the message that `getMessage()` returns later. The `serialVersionUID` line only keeps the compiler's strict `-Xlint` check quiet; you can ignore it.

> **বাংলায়:** এটা `Exception`-কে extend করে (`RuntimeException`-কে নয়), তাই এটি **checked** exception: `findById()` ডাকার পর যদি catch না করো বা `throws` না লেখো, কম্পাইলার কোড কম্পাইলই করবে না। `super(message)` মেসেজটা জমা রাখে, যেটা পরে `getMessage()` ফেরত দেয়। `serialVersionUID` লাইনটা শুধু কম্পাইলারের কড়া `-Xlint` চেককে শান্ত রাখার জন্য; আপাতত এটা উপেক্ষা করতে পারো।

### 5.7 `StudentManager.java`: the service class

```java
private final Map<String, Student> students = new LinkedHashMap<>();
```

Key = student ID, value = the `Student`. A map finds a student by ID instantly, without looping through everyone. `LinkedHashMap` (not `HashMap`) also remembers the order students were added, so lists print in a predictable order. The variable type is the interface `Map`, so we could switch to a `TreeMap` by changing one word.

> **বাংলায়:** Key হলো স্টুডেন্ট আইডি, value হলো `Student` অবজেক্ট। Map ব্যবহার করলে আইডি দিয়ে সাথে সাথে শিক্ষার্থী পাওয়া যায়, সবার ওপর লুপ চালাতে হয় না। `HashMap`-এর বদলে `LinkedHashMap` নিয়েছি, কারণ এটা শিক্ষার্থী যোগ করার ক্রমও মনে রাখে, ফলে লিস্ট সবসময় একই ক্রমে প্রিন্ট হয়। ভেরিয়েবলের টাইপ interface `Map`, তাই চাইলে এক শব্দ বদলেই `TreeMap`-এ যাওয়া যায়।

```java
public Student findById(String studentId) throws StudentNotFoundException {
    String key = (studentId == null) ? "" : studentId.trim();
    Student student = students.get(key);
    if (student == null) {
        throw new StudentNotFoundException(key);
    }
    return student;
}
```

`Map.get()` returns `null` when the key is missing. Instead of passing that `null` on (and risking a `NullPointerException` somewhere else), we turn it into a clear, checked exception at the exact place the problem is discovered.

> **বাংলায়:** Key না থাকলে `Map.get()` `null` ফেরত দেয়। সেই `null` সামনে পাঠিয়ে দিলে অন্য কোথাও গিয়ে `NullPointerException` হতে পারত। তার বদলে সমস্যাটা যেখানে ধরা পড়ল, ঠিক সেখানেই একটি স্পষ্ট checked exception throw করা হয়েছে।

```java
public List<Student> searchByName(String keyword) {
    String needle = (keyword == null) ? "" : keyword.trim().toLowerCase();
    return students.values().stream()
            .filter(s -> s.getName().toLowerCase().contains(needle))
            .toList();
}
```

A stream reads like a sentence: "take all students, keep those whose lower-case name contains the lower-case keyword, collect them into a list". Making **both** sides lower case is what makes the search case-insensitive.

> **বাংলায়:** Stream পড়া যায় একটা বাক্যের মতো: "সব শিক্ষার্থী নাও, যাদের ছোট-হাতের নামের মধ্যে ছোট-হাতের keyword আছে তাদের রাখো, তারপর একটা লিস্টে জমা করো।" **দুই পাশকেই** ছোট হাতের অক্ষরে নেওয়ায় সার্চটা case-insensitive হয়েছে।

```java
public List<Student> sortedByCgpa() {
    List<Student> list = new ArrayList<>(students.values());   // copy: our map stays untouched
    list.sort(Comparator.comparingDouble(Student::calculateCgpa)
            .reversed()
            .thenComparing(Student::getName));
    return list;
}
```

The merit list in one statement. `comparingDouble(Student::calculateCgpa)` sorts by CGPA low → high, `.reversed()` flips it to high → low, and `.thenComparing(Student::getName)` decides ties alphabetically. `Student::calculateCgpa` is a **method reference**, a short way of writing the lambda `s -> s.calculateCgpa()`. `sortedByName()` shows the long form: `(a, b) -> a.getName().compareToIgnoreCase(b.getName())`.

> **বাংলায়:** এক স্টেটমেন্টেই মেধাতালিকা। `comparingDouble(Student::calculateCgpa)` CGPA অনুযায়ী ছোট থেকে বড় সাজায়, `.reversed()` সেটা উল্টে বড় থেকে ছোট করে, আর `.thenComparing(Student::getName)` সমান CGPA হলে নামের বর্ণানুক্রমে সাজায়। `Student::calculateCgpa` হলো **method reference**, যা lambda `s -> s.calculateCgpa()`-এর সংক্ষিপ্ত রূপ। `sortedByName()`-এ পুরো lambda রূপটা দেখতে পাবে।

```java
public Student addStudent(String studentId, String name, String email, String department) {
    Student student = new Student(studentId, name, email, department);
    addStudent(student);
    return student;
}
```

**Overloading:** two methods named `addStudent` with different parameter lists. Java picks the right one from the arguments you pass. The second one reuses the first, so the duplicate-ID rule is still written only once. `Practice.java` uses this version.

> **বাংলায়:** **Overloading:** একই নামে (`addStudent`) দুটি মেথড, কিন্তু প্যারামিটার আলাদা। তুমি কী argument দিচ্ছ, তা দেখে জাভা ঠিক মেথডটি বেছে নেয়। দ্বিতীয়টি প্রথমটিকেই ডাকে, তাই ডুপ্লিকেট আইডির নিয়ম এখনো এক জায়গাতেই লেখা। `Practice.java` এই সংস্করণটি ব্যবহার করে।

### 5.8 `StudentFileStore.java`: saving and loading

The file format is plain text, one record per line, fields separated by `|`:

```
STUDENT|261010159|Sabbir Hossain Robin|robin@example.com|CSE
ENROLL|CSE101|Structured Programming|3.0|85
ENROLL|MAT101|Differential Calculus|3.0|78
STUDENT|261010160|Rahim Uddin|rahim@example.com|CSE
ENROLL|CSE101|Structured Programming|3.0|68
```

The first word says what the line is. Every `ENROLL` line belongs to the `STUDENT` line above it. You can open the file in any text editor and read it.

> **বাংলায়:** ফাইলটা সাধারণ টেক্সট ফাইল: প্রতি লাইনে একটি রেকর্ড, field-গুলো `|` দিয়ে আলাদা। প্রথম শব্দ বলে দেয় লাইনটা কিসের। প্রতিটি `ENROLL` লাইন তার ওপরের `STUDENT` লাইনের শিক্ষার্থীর। ফাইলটা যেকোনো টেক্সট এডিটরে খুলে পড়া যায়।

```java
public void save(List<Student> students) throws IOException {
    try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
        for (Student s : students) {
            writer.write(String.join(SEPARATOR, "STUDENT",
                    s.getStudentId(), clean(s.getName()), clean(s.getEmail()), clean(s.getDepartment())));
            writer.newLine();
```

**try-with-resources:** the writer declared inside `try ( ... )` is closed automatically when the block ends, even if an exception happens. Closing matters: a `BufferedWriter` keeps text in memory and only writes it to the disk when it is flushed or closed. `String.join("|", ...)` glues the fields together with `|` between them. `clean()` replaces any `|` inside a name with `/`, so a field can never break the format. Numbers are written with `String.valueOf(...)`, which always gives `3.0` (never `3,0` as some locales would).

> **বাংলায়:** **try-with-resources:** `try ( ... )`-এর ভেতরে তৈরি করা writer ব্লক শেষ হলেই নিজে থেকে বন্ধ হয়ে যায়, exception হলেও। বন্ধ করাটা জরুরি: `BufferedWriter` লেখা আগে মেমরিতে জমিয়ে রাখে, flush বা close হলে তবেই ডিস্কে লেখে। `String.join("|", ...)` field-গুলোর মাঝে `|` বসিয়ে জোড়া লাগায়। নামের ভেতরে `|` থাকলে `clean()` সেটাকে `/` বানিয়ে দেয়, যাতে ফরম্যাট না ভাঙে। সংখ্যা লেখা হয় `String.valueOf(...)` দিয়ে, যা সবসময় `3.0` দেয় (কিছু locale-এর মতো `3,0` নয়)।

```java
String[] parts = line.split("\\|");          // '|' must be escaped: split() takes a regex
try {
    if (parts[0].equals("STUDENT") && parts.length == 5) {
        current = new Student(parts[1], parts[2], parts[3], parts[4]);
        result.add(current);
    } else if (parts[0].equals("ENROLL") && parts.length == 5 && current != null) {
        Course course = new Course(parts[1], parts[2], Double.parseDouble(parts[3]));
        current.enroll(course, Integer.parseInt(parts[4]));
    } else {
        throw new IllegalArgumentException("unexpected format");
    }
} catch (IllegalArgumentException e) {   // NumberFormatException is a subclass too
    throw new IOException("Bad data on line " + lineNumber + " (" + e.getMessage() + "): " + line);
}
```

Loading rebuilds real objects through the **same constructors** as normal code, so a damaged file cannot sneak in a 9-letter ID or 150 marks: the constructor throws. We catch that and throw an `IOException` that names the broken line. `split()` takes a regular expression, where `|` means "or", so it must be written `"\\|"` (see common mistake 6).

> **বাংলায়:** লোড করার সময় সাধারণ কোডের মতোই **একই constructor** দিয়ে আসল অবজেক্ট তৈরি হয়, তাই নষ্ট ফাইল থেকে অক্ষরওয়ালা আইডি বা ১৫০ নম্বর ঢুকতে পারে না: constructor-ই exception দেয়। আমরা সেটা catch করে একটি `IOException` throw করি, যেখানে কোন লাইনটা নষ্ট তা লেখা থাকে। `split()` একটি regular expression নেয়, যেখানে `|` মানে "অথবা", তাই লিখতে হয় `"\\|"` (common mistake 6 দেখো)।

### 5.9 `Main.java`: the scripted demo

`Main` tells a story in 11 numbered sections: grading scale, courses, admission, enrolment, a transcript, a marks re-check, lists, search, sorting and statistics, handled errors, and finally save → load → delete. It reads no input, so the output is the same on every run.

```java
Person person = rahim;
System.out.println("Person variable, Student object -> " + person);
System.out.println("person.getRole() -> " + person.getRole());
```

**Polymorphism in two lines.** The variable's type is `Person`, but the object is a `Student`, so Java runs `Student`'s `toString()` and `getRole()`. (This line runs before Rahim has any courses, which is why it shows `0.0 cr  CGPA 0.00`.)

> **বাংলায়:** `Main` ১১টি ধাপে একটি গল্প বলে: গ্রেডিং স্কেল, কোর্স, ভর্তি, এনরোলমেন্ট, ট্রান্সক্রিপ্ট, নম্বর পুনর্মূল্যায়ন, লিস্ট, সার্চ, সর্টিং ও পরিসংখ্যান, error সামলানো, আর শেষে সেভ → লোড → ডিলিট। এটা কোনো ইনপুট নেয় না, তাই প্রতিবার একই আউটপুট আসে। ওপরের দুই লাইনে **polymorphism**: ভেরিয়েবলের টাইপ `Person`, কিন্তু অবজেক্টটা `Student`, তাই জাভা `Student`-এর `toString()` আর `getRole()` চালায়। এই লাইন চলার সময় Rahim-এর কোনো কোর্স ছিল না, তাই `0.0 cr  CGPA 0.00` দেখাচ্ছে।

```java
try {
    manager.findById("261099999");
} catch (StudentNotFoundException e) {
    System.out.println("[ERROR] " + e.getMessage());
}
```

Section 10 provokes every kind of error on purpose and handles each one: a checked `StudentNotFoundException`, several `IllegalArgumentException`s from validation (marks 105, duplicate ID, double enrolment, letter `O` instead of zero in an ID, bad e-mail) and the `UnsupportedOperationException` from the read-only list. The last line proves the data was not damaged.

> **বাংলায়:** সেকশন ১০-এ ইচ্ছা করে সব ধরনের error ঘটানো হয়েছে এবং প্রতিটি সামলানো হয়েছে: checked `StudentNotFoundException`, যাচাইয়ের সময় আসা কয়েকটি `IllegalArgumentException` (১০৫ নম্বর, একই আইডি দুইবার, একই কোর্সে দুইবার এনরোল, আইডিতে শূন্যের বদলে ইংরেজি অক্ষর `O`, ভুল ই-মেইল), আর read-only লিস্ট থেকে আসা `UnsupportedOperationException`। শেষ লাইনটা প্রমাণ করে যে ডেটার কোনো ক্ষতি হয়নি।

```java
} finally {
    // Clean up so the project folder stays tidy
    try {
        if (store.delete()) {
            System.out.println("[OK] Demo file " + store.getFileName() + " deleted.");
        }
```

Section 11 saves to `students-demo.txt`, loads it into a **new** `StudentManager` (the CGPAs match, but `copy == rahim` is `false`: new objects, same data), and the `finally` block deletes the file whether or not something went wrong.

> **বাংলায়:** সেকশন ১১ `students-demo.txt`-এ সেভ করে, তারপর একটি **নতুন** `StudentManager`-এ লোড করে। CGPA মিলে যায়, কিন্তু `copy == rahim` হয় `false`: অবজেক্টগুলো নতুন, ডেটা একই। শেষে `finally` ব্লক ফাইলটা মুছে দেয়, কোনো সমস্যা হোক বা না হোক।

### 5.10 `Practice.java`: the interactive menu

```java
String choice = readLine("Choose an option: ");
// Arrow-style switch (Java 14+): no "break" needed, only one branch runs
switch (choice) {
    case "1" -> listStudents();
    ...
    case "0" -> running = false;
    default -> System.out.println("[ERROR] Unknown option \"" + choice + "\". Please choose 0-8.");
}
```

The menu choice is read as a **String**, so typing `x` or `abc` is just an unknown option, not a crash. The arrow form of `switch` runs exactly one branch, so there is no `break` to forget.

> **বাংলায়:** মেনুর পছন্দ **String** হিসেবে পড়া হয়, তাই কেউ `x` বা `abc` টাইপ করলে সেটা শুধু একটি অজানা অপশন, প্রোগ্রাম ক্র্যাশ করে না। Arrow ধরনের `switch` ঠিক একটি branch চালায়, তাই `break` ভুলে যাওয়ার ঝামেলা নেই।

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

private static int readInt(String prompt) {
    while (true) {
        String text = readLine(prompt);
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] \"" + text + "\" is not a whole number. Try again.");
        }
    }
}
```

Every input goes through `readLine()`, which always uses `nextLine()` (never `nextInt()`, see common mistake 8). If the input ends (for example when it is piped from a file), the program says goodbye instead of crashing. `readInt()` keeps asking until `Integer.parseInt` succeeds.

> **বাংলায়:** সব ইনপুট `readLine()` দিয়ে পড়া হয়, যেটা সবসময় `nextLine()` ব্যবহার করে (কখনো `nextInt()` নয়, common mistake 8 দেখো)। ইনপুট ফুরিয়ে গেলে (যেমন ফাইল থেকে pipe করে দিলে) প্রোগ্রাম ক্র্যাশ না করে বিদায় জানিয়ে বন্ধ হয়। `readInt()` ততক্ষণ জিজ্ঞেস করতে থাকে, যতক্ষণ না `Integer.parseInt` সফল হয়।

```java
StudentManager fresh = new StudentManager();
for (Student s : store.load()) {
    fresh.addStudent(s);
}
manager = fresh;     // only replace the old data if loading worked
```

Loading builds a new manager first and swaps it in only at the end. If the file is damaged, `load()` throws before the swap, and the data already in memory is kept.

> **বাংলায়:** লোড করার সময় আগে একটি নতুন manager বানানো হয়, আর একদম শেষে পুরোনোটার জায়গায় বসানো হয়। ফাইল নষ্ট হলে বসানোর আগেই `load()` exception দেয়, ফলে মেমরিতে থাকা আগের ডেটা অক্ষত থাকে।

---

## 6. How to run

```bash
cd "/home/saimon/Java Programming/OOP by Java/07-Projects/02-Student-Management-System"

java Main.java        # the scripted demo
java Practice.java    # the interactive menu
```

You only name **one** file, but Java 22+ finds and compiles the other classes in the folder (`Student.java`, `Course.java` …) by itself. If you prefer the classic two steps, compile everything into a separate folder so no `.class` files end up next to your code:

```bash
javac -d out *.java   # compile all files into ./out
java -cp out Main     # run from ./out
rm -r out             # tidy up afterwards
```

**In VS Code:** open `Main.java` or `Practice.java` and click the **Run** link above `public static void main`.

`Main.java` creates `students-demo.txt` and deletes it again. `Practice.java` writes `students.txt` in this folder when you choose option 7; delete it whenever you like.

> **বাংলায়:** ফোল্ডারের নামে স্পেস আছে, তাই `cd`-র সময় পুরো পথ কোটেশনের ভেতরে লিখবে। তুমি শুধু একটি ফাইলের নাম দাও, কিন্তু জাভা ২২ বা তার পরের ভার্সন একই ফোল্ডারের বাকি ক্লাসগুলো (`Student.java`, `Course.java` …) নিজেই খুঁজে কম্পাইল করে নেয়। পুরোনো দুই ধাপের নিয়মে চালাতে চাইলে `javac -d out *.java` দিয়ে সব ফাইল আলাদা `out` ফোল্ডারে কম্পাইল করো, যাতে কোডের পাশে `.class` ফাইল না জমে। VS Code-এ `main`-এর ওপরে **Run** ক্লিক করলেও চলবে। `Main.java` `students-demo.txt` বানিয়ে আবার মুছে দেয়; `Practice.java`-তে ৭ নম্বর অপশন বেছে নিলে এই ফোল্ডারে `students.txt` তৈরি হয়, যেটা চাইলে পরে মুছে ফেলতে পারো।

---

## 7. Sample output of `Main.java`

This is the exact output of `java Main.java`:

```
=== Student Management System: Demo ===

=== 1. Grading scale (UGC Bangladesh, 4.00) ===
Marks  95 -> A+ (4.00)
Marks  77 -> A  (3.75)
Marks  72 -> A- (3.50)
Marks  67 -> B+ (3.25)
Marks  62 -> B  (3.00)
Marks  57 -> B- (2.75)
Marks  52 -> C+ (2.50)
Marks  47 -> C  (2.25)
Marks  42 -> D  (2.00)
Marks  39 -> F  (0.00)

=== 2. Courses offered ===
CSE101  Structured Programming (3.0 cr)
CSE102  Structured Programming Lab (1.5 cr)
MAT101  Differential Calculus (3.0 cr)
PHY101  Physics I (3.0 cr)
EEE101  Basic Electrical Engineering (3.0 cr)

=== 3. Admitting students ===
[OK] Added 5 students.
Person variable, Student object -> 261010160  Rahim Uddin             CSE    0.0 cr  CGPA 0.00
person.getRole() -> Student

=== 4. Enrolment and marks ===
[OK] 19 enrolments recorded.

=== 5. Transcript ===
Transcript of Sabbir Hossain Robin (ID 261010159, CSE)
Code    Course                         Cr.  Marks  Gr    GP
CSE101  Structured Programming         3.0     85  A+  4.00
CSE102  Structured Programming Lab     1.5     92  A+  4.00
MAT101  Differential Calculus          3.0     78  A   3.75
PHY101  Physics I                      3.0     74  A-  3.50
Credits: 10.5   CGPA: 3.79

=== 6. Marks re-check (PHY101) ===
Before: Rahim Uddin has CGPA 2.29, failed a course: true
After : Rahim Uddin has CGPA 2.86, failed a course: false

=== 7. All students ===
   261010159  Sabbir Hossain Robin    CSE   10.5 cr  CGPA 3.79
   261010160  Rahim Uddin             CSE   10.5 cr  CGPA 2.86
   261020011  Tanvir Ahmed            EEE   12.0 cr  CGPA 3.81
   261010171  Farhana Akter           CSE   10.5 cr  CGPA 3.93
   261020025  Sadia Islam             EEE    9.0 cr  CGPA 1.75

=== 8. Search and filter ===
Name contains "AH" (case-insensitive):
   261010160  Rahim Uddin             CSE   10.5 cr  CGPA 2.86
   261020011  Tanvir Ahmed            EEE   12.0 cr  CGPA 3.81
Department "eee":
   261020011  Tanvir Ahmed            EEE   12.0 cr  CGPA 3.81
   261020025  Sadia Islam             EEE    9.0 cr  CGPA 1.75

=== 9. Sorting and statistics ===
Merit list (CGPA high -> low):
1. 261010171  Farhana Akter           CSE   10.5 cr  CGPA 3.93
2. 261020011  Tanvir Ahmed            EEE   12.0 cr  CGPA 3.81
3. 261010159  Sabbir Hossain Robin    CSE   10.5 cr  CGPA 3.79
4. 261010160  Rahim Uddin             CSE   10.5 cr  CGPA 2.86
5. 261020025  Sadia Islam             EEE    9.0 cr  CGPA 1.75
Alphabetical:
   Farhana Akter
   Rahim Uddin
   Sabbir Hossain Robin
   Sadia Islam
   Tanvir Ahmed
Top 3:
   Farhana Akter          3.93
   Tanvir Ahmed           3.81
   Sabbir Hossain Robin   3.79
Average CGPA: 3.23
Students with an F:
   261020025  Sadia Islam             EEE    9.0 cr  CGPA 1.75

=== 10. Handled errors ===
[ERROR] No student found with ID 261099999.
[ERROR] Marks must be between 0 and 100, got 105.
[ERROR] A student with ID 261010159 already exists.
[ERROR] Sabbir Hossain Robin is already enrolled in CSE101.
[ERROR] Student ID can only contain digits: 26101O200
[ERROR] Invalid e-mail address: robin.example.com
[ERROR] getEnrollments() is read-only: UnsupportedOperationException
Farhana's CGPA is still 3.93 and Robin still has 4 courses.

=== 11. Save and load (file I/O) ===
[OK] Saved 5 students to students-demo.txt
The file has 24 lines. The first 4:
   STUDENT|261010159|Sabbir Hossain Robin|robin@example.com|CSE
   ENROLL|CSE101|Structured Programming|3.0|85
   ENROLL|CSE102|Structured Programming Lab|1.5|92
   ENROLL|MAT101|Differential Calculus|3.0|78
[OK] Loaded 5 students into a new StudentManager:
   261010171  Farhana Akter           CSE   10.5 cr  CGPA 3.93
   261020011  Tanvir Ahmed            EEE   12.0 cr  CGPA 3.81
   261010159  Sabbir Hossain Robin    CSE   10.5 cr  CGPA 3.79
   261010160  Rahim Uddin             CSE   10.5 cr  CGPA 2.86
   261020025  Sadia Islam             EEE    9.0 cr  CGPA 1.75
Same CGPA after loading? true
Same object? false
[OK] Demo file students-demo.txt deleted.
```

Things to notice:

- **Section 3:** `Rahim@Example.com` was stored as `rahim@example.com`, and `cse` became `CSE`: the constructors clean the input.
- **Section 6:** one re-checked script (38 → 41, F → D) moves Rahim's CGPA from 2.29 to 2.86. Nothing else had to be updated, because grades and CGPA are always calculated from the marks.
- **Section 8:** `"AH"` finds R**ah**im Uddin and Tanvir **Ah**med: the search ignores case and matches any part of the name. "Sabbir Hossain Robin" is not in the list, because it has no "ah".
- **Section 10:** after seven handled errors, Farhana's CGPA and Robin's courses are unchanged. Validation happens **before** anything is stored.
- **Section 11:** the 5 students take 24 lines in the file (5 `STUDENT` + 19 `ENROLL`). `Same object? false` shows that loading creates new objects with the same data.

> **বাংলায়:** কয়েকটি জিনিস খেয়াল করো। সেকশন ৩-এ `Rahim@Example.com` জমা হয়েছে `rahim@example.com` হিসেবে, আর `cse` হয়েছে `CSE`: constructor-ই ইনপুট পরিষ্কার করে নেয়। সেকশন ৬-এ একটি খাতা পুনর্মূল্যায়নে (৩৮ → ৪১, F → D) Rahim-এর CGPA ২.২৯ থেকে ২.৮৬ হয়ে গেছে, অন্য কিছু আপডেট করতে হয়নি, কারণ গ্রেড আর CGPA সবসময় নম্বর থেকে হিসাব হয়। সেকশন ৮-এ `"AH"` দিয়ে সার্চ করলে Rahim আর Ahmed দুজন আসে, কারণ সার্চ বড়-ছোট হাতের পার্থক্য দেখে না আর নামের যেকোনো অংশ মেলায়; রবিনের নামে "ah" নেই, তাই সে আসে না। সেকশন ১০-এ সাতটি error-এর পরেও কারও ডেটা বদলায়নি, কারণ জমা করার **আগেই** যাচাই হয়। সেকশন ১১-এ ৫ জন শিক্ষার্থী ফাইলে ২৪ লাইন নিয়েছে (৫টি `STUDENT` + ১৯টি `ENROLL`), আর `Same object? false` দেখায় যে লোড করলে একই ডেটা দিয়ে নতুন অবজেক্ট তৈরি হয়।

---

## 8. Sample session of `Practice.java`

When you run `java Practice.java` and type yourself, each answer appears right after its prompt. For this README the answers were **piped** in, so they are not echoed: you only see the prompts and the program's replies. This was the command (each `\n` is one press of Enter):

```bash
printf '1\n2\n26101O200\nMehedi Hasan\nmehedi@example.com\ncse\n2\n261010200\nMehedi Hasan\nmehedi@example.com\ncse\n3\n261010200\ncse102\nninety\n92\n4\n261010200\n5\nan\n6\n7\n8\nx\n0\n' | java Practice.java
```

In words: list the students; try to add a student whose ID contains the letter `O` (rejected); add Mehedi properly; enrol him in `cse102`, first typing `ninety` (rejected) and then `92`; show his transcript; search for `an`; show the merit list; save; load; type an unknown option `x`; exit. The output:

```
=== Student Management System ===
Sample data loaded: 3 students, 5 courses.

----------------- Menu -----------------
1. List students      5. Search by name
2. Add a student      6. Merit list (CGPA)
3. Enrol + marks      7. Save to students.txt
4. Transcript         8. Load from students.txt
0. Exit
Choose an option:    261010159  Sabbir Hossain Robin    CSE    6.0 cr  CGPA 3.88
   261010160  Rahim Uddin             CSE    6.0 cr  CGPA 1.63
   261020011  Tanvir Ahmed            EEE    3.0 cr  CGPA 4.00

----------------- Menu -----------------
1. List students      5. Search by name
2. Add a student      6. Merit list (CGPA)
3. Enrol + marks      7. Save to students.txt
4. Transcript         8. Load from students.txt
0. Exit
Choose an option: Student ID (9 digits): Full name: E-mail: Department (e.g. CSE): [ERROR] Student ID can only contain digits: 26101O200

----------------- Menu -----------------
1. List students      5. Search by name
2. Add a student      6. Merit list (CGPA)
3. Enrol + marks      7. Save to students.txt
4. Transcript         8. Load from students.txt
0. Exit
Choose an option: Student ID (9 digits): Full name: E-mail: Department (e.g. CSE): [OK] Added Mehedi Hasan (261010200).

----------------- Menu -----------------
1. List students      5. Search by name
2. Add a student      6. Merit list (CGPA)
3. Enrol + marks      7. Save to students.txt
4. Transcript         8. Load from students.txt
0. Exit
Choose an option: Student ID: Courses:
   CSE101  Structured Programming (3.0 cr)
   CSE102  Structured Programming Lab (1.5 cr)
   MAT101  Differential Calculus (3.0 cr)
   PHY101  Physics I (3.0 cr)
   EEE101  Basic Electrical Engineering (3.0 cr)
Course code: Marks (0-100): [ERROR] "ninety" is not a whole number. Try again.
Marks (0-100): [OK] Mehedi Hasan enrolled in CSE102: 92 marks = A+ (4.00). New CGPA: 4.00

----------------- Menu -----------------
1. List students      5. Search by name
2. Add a student      6. Merit list (CGPA)
3. Enrol + marks      7. Save to students.txt
4. Transcript         8. Load from students.txt
0. Exit
Choose an option: Student ID: Transcript of Mehedi Hasan (ID 261010200, CSE)
Code    Course                         Cr.  Marks  Gr    GP
CSE102  Structured Programming Lab     1.5     92  A+  4.00
Credits: 1.5   CGPA: 4.00

----------------- Menu -----------------
1. List students      5. Search by name
2. Add a student      6. Merit list (CGPA)
3. Enrol + marks      7. Save to students.txt
4. Transcript         8. Load from students.txt
0. Exit
Choose an option: Part of the name: 2 match(es):
   261020011  Tanvir Ahmed            EEE    3.0 cr  CGPA 4.00
   261010200  Mehedi Hasan            CSE    1.5 cr  CGPA 4.00

----------------- Menu -----------------
1. List students      5. Search by name
2. Add a student      6. Merit list (CGPA)
3. Enrol + marks      7. Save to students.txt
4. Transcript         8. Load from students.txt
0. Exit
Choose an option: 1. 261010200  Mehedi Hasan            CSE    1.5 cr  CGPA 4.00
2. 261020011  Tanvir Ahmed            EEE    3.0 cr  CGPA 4.00
3. 261010159  Sabbir Hossain Robin    CSE    6.0 cr  CGPA 3.88
4. 261010160  Rahim Uddin             CSE    6.0 cr  CGPA 1.63
Average CGPA: 3.38

----------------- Menu -----------------
1. List students      5. Search by name
2. Add a student      6. Merit list (CGPA)
3. Enrol + marks      7. Save to students.txt
4. Transcript         8. Load from students.txt
0. Exit
Choose an option: [OK] Saved 4 students to students.txt.

----------------- Menu -----------------
1. List students      5. Search by name
2. Add a student      6. Merit list (CGPA)
3. Enrol + marks      7. Save to students.txt
4. Transcript         8. Load from students.txt
0. Exit
Choose an option: [OK] Loaded 4 students from students.txt.

----------------- Menu -----------------
1. List students      5. Search by name
2. Add a student      6. Merit list (CGPA)
3. Enrol + marks      7. Save to students.txt
4. Transcript         8. Load from students.txt
0. Exit
Choose an option: [ERROR] Unknown option "x". Please choose 0-8.

----------------- Menu -----------------
1. List students      5. Search by name
2. Add a student      6. Merit list (CGPA)
3. Enrol + marks      7. Save to students.txt
4. Transcript         8. Load from students.txt
0. Exit
Choose an option: Goodbye!
```

> **বাংলায়:** তুমি নিজে টাইপ করলে প্রতিটি উত্তর তার প্রশ্নের ঠিক পরেই দেখা যায়। এই README-র জন্য উত্তরগুলো **pipe** করে দেওয়া হয়েছে, তাই সেগুলো স্ক্রিনে আসেনি; শুধু প্রশ্ন আর প্রোগ্রামের জবাব দেখা যাচ্ছে। ধাপগুলো ছিল: শিক্ষার্থীদের তালিকা দেখা; এমন একটি আইডি দিয়ে শিক্ষার্থী যোগ করার চেষ্টা, যার মধ্যে শূন্যের বদলে ইংরেজি `O` আছে (প্রত্যাখ্যাত); তারপর Mehedi-কে ঠিকভাবে যোগ করা; তাকে `cse102`-তে এনরোল করা, প্রথমে `ninety` লিখে (প্রত্যাখ্যাত) পরে `92`; তার ট্রান্সক্রিপ্ট দেখা; `an` দিয়ে সার্চ; মেধাতালিকা; সেভ; লোড; অজানা অপশন `x`; আর বের হওয়া। খেয়াল করো, কোনো ভুল ইনপুটেই প্রোগ্রাম ক্র্যাশ করেনি। মেধাতালিকায় Mehedi আর Tanvir দুজনেরই CGPA ৪.০০, তাই নামের বর্ণানুক্রমে Mehedi আগে এসেছে।

---

## 9. Common mistakes and design decisions

### 9.1 Common mistakes

The compiler messages below are the **real** ones from `javac`.

| # | Mistake | What happens | Fix |
|---|---|---|---|
| 1 | Creating the abstract parent: `new Person("Rahim", "rahim@example.com")` | `Person is abstract; cannot be instantiated` | Create a concrete subclass: `new Student(...)` |
| 2 | A subclass forgets the abstract method: `class Teacher extends Person { ... }` without `getRole()` | `Teacher is not abstract and does not override abstract method getRole() in Person` | Add `@Override public String getRole() { return "Teacher"; }` |
| 3 | Touching a parent's private field in a subclass: `this.name = name;` inside `Student` | `name has private access in Person` | Use `super(name, email)` in the constructor, or `setName(...)` |
| 4 | Calling `findById()` without handling the checked exception | `unreported exception StudentNotFoundException; must be caught or declared to be thrown` | Wrap it in `try { ... } catch (StudentNotFoundException e) { ... }` or add `throws StudentNotFoundException` |
| 5 | Comparator lambda that subtracts doubles: `list.sort((x, y) -> y.calculateCgpa() - x.calculateCgpa());` | `incompatible types: bad return type in lambda expression` … `possible lossy conversion from double to int` | Use `Comparator.comparingDouble(Student::calculateCgpa).reversed()` or `Double.compare(y.calculateCgpa(), x.calculateCgpa())` |
| 6 | Splitting on a pipe without escaping it: `line.split("\|")` | No error, but the line is cut into single characters (`[E, N, R, O, L, L, \|, C, ...]`: 43 parts instead of 5), so loading fails | Escape it: `line.split("\\\|")`, because `\|` means "or" in a regular expression |
| 7 | Comparing Strings with `==`: `if (typed == "CSE")` where `typed` came from the keyboard or a file | Compiles, but is `false` even when the text is `CSE` (it compares objects, not text) | `typed.equals("CSE")` or `equalsIgnoreCase` |
| 8 | Mixing `nextInt()` and `nextLine()`: `int marks = sc.nextInt();` then `String name = sc.nextLine();` | The name is read as an **empty** String (`[85] []`): `nextInt()` leaves the Enter behind | Read every line with `nextLine()` and convert with `Integer.parseInt` (as `Practice` does) |
| 9 | Integer division in a GPA: `int totalPoints = 39; int totalCredits = 10; double cgpa = totalPoints / totalCredits;` | `cgpa` is `3.0`, not `3.9`: the division happens with ints before the result becomes a double | Use `double` variables, or divide by `10.0` |
| 10 | Changing a list you got from a getter: `student.getEnrollments().add(...)` | Runtime: `Exception in thread "main" java.lang.UnsupportedOperationException` | Use the class's own methods: `student.enroll(course, marks)` |
| 11 | Forgetting to close a `BufferedWriter` (no try-with-resources) | No error, but the file can be **empty** or cut off: the buffered text was never flushed | Always `try (BufferedWriter writer = ...) { ... }` |

> **বাংলায়:** সবচেয়ে বেশি যে ভুলগুলো হয়: abstract ক্লাসের অবজেক্ট বানাতে যাওয়া; subclass-এ abstract মেথড লিখতে ভুলে যাওয়া; subclass থেকে parent-এর `private` field সরাসরি ধরতে যাওয়া; checked exception catch বা `throws` না করা। Comparator lambda-তে দুটি double বিয়োগ করলে কম্পাইলার error দেয়, কারণ `compare` মেথডকে `int` ফেরত দিতে হয়; এর বদলে `Comparator.comparingDouble` ব্যবহার করো।
>
> কিছু ভুলে কম্পাইলার কিছুই বলে না, কিন্তু প্রোগ্রাম ভুল কাজ করে, এগুলোই বেশি বিপজ্জনক: `split("|")` লাইনটাকে একেকটা অক্ষরে কেটে ফেলে (সঠিক হলো `split("\\|")`); String-কে `==` দিয়ে তুলনা করলে লেখা এক হলেও `false` আসতে পারে (`equals` ব্যবহার করো); `nextInt()`-এর পরে `nextLine()` ডাকলে খালি String আসে; দুটি `int` ভাগ করলে দশমিক হারিয়ে যায়; getter থেকে পাওয়া read-only লিস্ট বদলাতে গেলে runtime-এ `UnsupportedOperationException` হয়; আর writer বন্ধ না করলে ফাইল খালি থেকে যেতে পারে।

### 9.2 Design decisions explained

**Why is `Person` abstract when it has only one subclass?** Because "a person" alone means nothing in this system: every person in a university has a role. Making it abstract says so in code, and it leaves a clean place for a future `Teacher` or `Staff` class.

> **বাংলায়:** **মাত্র একটি subclass থাকলেও `Person` কেন abstract?** কারণ এই সিস্টেমে শুধু "একজন মানুষ"-এর কোনো মানে নেই: বিশ্ববিদ্যালয়ে প্রত্যেকেরই একটা ভূমিকা আছে। Abstract করে কোডেই সেটা বলে দেওয়া হলো, আর ভবিষ্যতে `Teacher` বা `Staff` ক্লাস যোগ করার পরিষ্কার জায়গাও থাকল।

**Why a checked exception for "student not found", but `IllegalArgumentException` for bad marks?** A wrong ID typed by a user is a normal, expected situation, and every caller should decide what to do about it, so the compiler forces them to handle it. Marks of 105 or an ID with letters are **invalid values**: the caller should have checked them, so an unchecked exception is enough, and the object refuses to be created.

> **বাংলায়:** **"শিক্ষার্থী পাওয়া যায়নি"-র জন্য checked exception, কিন্তু ভুল নম্বরের জন্য `IllegalArgumentException` কেন?** ইউজার ভুল আইডি টাইপ করবে, এটা স্বাভাবিক ও প্রত্যাশিত ঘটনা, আর প্রতিটি caller-এর ঠিক করা উচিত তখন কী করবে, তাই কম্পাইলার এটা সামলাতে বাধ্য করে। অন্যদিকে ১০৫ নম্বর বা অক্ষরওয়ালা আইডি হলো **অবৈধ মান**: caller-এর আগেই যাচাই করা উচিত ছিল, তাই unchecked exception যথেষ্ট, আর অবজেক্টটি তৈরিই হয় না।

**Why is the CGPA calculated every time instead of stored in a field?** A stored CGPA must be updated after every enrolment and every marks change. Forget one place and it is wrong forever. Calculating it costs a tiny loop and is always correct. It is rounded to 2 decimals inside `calculateCgpa()` so that sorting uses exactly the number people see.

> **বাংলায়:** **CGPA কেন field-এ জমা না রেখে প্রতিবার হিসাব করা হয়?** জমা রাখলে প্রতিটি এনরোলমেন্ট আর নম্বর বদলের পর সেটা আপডেট করতে হতো; এক জায়গায় ভুলে গেলেই চিরকালের জন্য ভুল। হিসাব করতে সামান্য একটা লুপ লাগে, আর ফলাফল সবসময় সঠিক। `calculateCgpa()`-এর ভেতরেই দুই দশমিকে রাউন্ড করা হয়, যাতে সর্টিং ঠিক সেই সংখ্যা দিয়েই হয় যেটা মানুষ দেখে।

**Why `LinkedHashMap` and not `HashMap` or `ArrayList`?** An `ArrayList` would need a loop to find a student by ID. A `HashMap` finds them instantly but prints them in an unpredictable order. `LinkedHashMap` gives both: instant lookup and the order of admission. (Inside `Student`, an `ArrayList` is fine: a student has only a few courses, and their order matters for the transcript.)

> **বাংলায়:** **`HashMap` বা `ArrayList` না নিয়ে `LinkedHashMap` কেন?** `ArrayList`-এ আইডি দিয়ে খুঁজতে লুপ চালাতে হতো। `HashMap` সাথে সাথে খুঁজে দেয়, কিন্তু প্রিন্ট করার ক্রম অনিশ্চিত। `LinkedHashMap` দুটোই দেয়: দ্রুত খোঁজা আর ভর্তির ক্রম বজায় রাখা। (`Student`-এর ভেতরে `ArrayList`-ই ঠিক আছে: একজনের কোর্স অল্প কয়েকটি, আর ট্রান্সক্রিপ্টে তাদের ক্রম গুরুত্বপূর্ণ।)

**Why is saving in its own class (`StudentFileStore`) and not inside `StudentManager`?** Each class should have one job. `StudentManager` knows about students; `StudentFileStore` knows about files. If you later move to a database (JDBC), you replace the storage class and `StudentManager` does not change at all.

> **বাংলায়:** **সেভ করার কাজ `StudentManager`-এর ভেতরে না রেখে আলাদা ক্লাসে (`StudentFileStore`) কেন?** প্রতিটি ক্লাসের একটাই দায়িত্ব থাকা উচিত। `StudentManager` শিক্ষার্থীদের সামলায়, `StudentFileStore` ফাইল সামলায়। পরে ডেটাবেসে (JDBC) গেলে শুধু storage ক্লাসটা বদলালেই চলবে, `StudentManager`-এ হাতই দিতে হবে না।

**Why a simple `|`-separated text file?** You can open it and read it, and it needs only the Java standard library. Real systems use a database, or CSV/JSON with a library that handles special characters. Here `clean()` simply replaces a `|` inside a name with `/`.

> **বাংলায়:** **সাধারণ `|`-দিয়ে-আলাদা টেক্সট ফাইল কেন?** ফাইলটা খুলে পড়া যায়, আর এর জন্য জাভার স্ট্যান্ডার্ড লাইব্রেরি ছাড়া কিছু লাগে না। বাস্তবের সিস্টেমে ডেটাবেস ব্যবহার হয়, অথবা CSV/JSON আর এমন লাইব্রেরি যা বিশেষ অক্ষর সামলাতে পারে। এখানে নামের ভেতরে `|` থাকলে `clean()` সেটাকে শুধু `/` বানিয়ে দেয়।

**Why `double` for credits and grade points, and no dates?** Credits like 1.5 and points like 3.75 need decimals, and `double` is precise enough for a 2-decimal CGPA. (For **money**, real systems use `BigDecimal` or whole paisa instead of `double`.) There are no dates or random numbers, so `Main` prints exactly the same output on every run and you can compare it with section 7.

> **বাংলায়:** **ক্রেডিট আর গ্রেড পয়েন্টের জন্য `double` কেন, আর তারিখ নেই কেন?** ১.৫ ক্রেডিট বা ৩.৭৫ পয়েন্টের জন্য দশমিক লাগে, আর দুই দশমিকের CGPA-র জন্য `double` যথেষ্ট নির্ভুল। (তবে **টাকার** হিসাবে বাস্তবের সিস্টেম `double` না নিয়ে `BigDecimal` বা পয়সার পূর্ণসংখ্যা ব্যবহার করে।) কোনো তারিখ বা random সংখ্যা নেই, তাই `Main` প্রতিবার হুবহু একই আউটপুট দেয়, আর তুমি সেটা সেকশন ৭-এর সাথে মিলিয়ে দেখতে পারো।

---

## 10. Ideas for extending it

- A `Teacher extends Person` class with a list of courses they teach.
- A `Grade` **enum** (`A_PLUS("A+", 80, 4.00)`, …) instead of the three arrays in `GradeScale`.
- Different grading scales for different universities as a **Strategy** (`interface GradingPolicy`).
- Notify a guardian when a result is published, using the **Observer** pattern.
- A retake policy: the better of two attempts counts towards the CGPA.
- Remove a student, or change their department.
- Store everything in a database with JDBC instead of a text file.

The 5 exercises in `Exercises.md` build some of these step by step: a department report, a tuition-waiver checker, a transcript exporter, course statistics, and semester-wise results.

> **বাংলায়:** প্রজেক্টটা আরও বড় করতে চাইলে: `Person` থেকে একটি `Teacher` ক্লাস; `GradeScale`-এর তিনটি array-র বদলে একটি `Grade` **enum**; বিভিন্ন বিশ্ববিদ্যালয়ের আলাদা গ্রেডিং নিয়মের জন্য **Strategy** প্যাটার্ন; রেজাল্ট প্রকাশ হলে অভিভাবককে জানাতে **Observer** প্যাটার্ন; রিটেকের নিয়ম; শিক্ষার্থী মুছে ফেলা; আর টেক্সট ফাইলের বদলে JDBC দিয়ে ডেটাবেসে রাখা। `Exercises.md`-এর ৫টি অনুশীলনী এর কয়েকটি ধাপে ধাপে বানাবে।

---

## 11. Quick revision notes

- **Model classes** (`Person`, `Student`, `Course`, `Enrollment`) hold data and rules; the **service** (`StudentManager`) works with many objects; the **store** (`StudentFileStore`) talks to the file.
- Validate in **constructors and setters**; then an object can never be in a broken state.
- `abstract` class = cannot be created; `abstract` method = every subclass must write it.
- `super(...)` calls the parent constructor; `@Override` lets the compiler check your override.
- Return **read-only views** (`Collections.unmodifiableList`) instead of your private lists.
- Don't store what you can calculate (grade, CGPA).
- `extends Exception` = checked (must catch or declare); `IllegalArgumentException` = unchecked, for bad values.
- `Map` for lookup by key; `LinkedHashMap` keeps insertion order; `TreeMap` keeps keys sorted.
- `Comparator.comparingDouble(...).reversed().thenComparing(...)` = sort by one thing, high → low, ties by another.
- Streams: `filter` (keep some), `mapToDouble` (turn into numbers), `average` / `sum`, `anyMatch`, `limit`, `toList`.
- try-with-resources closes files for you; `split("\\|")` needs the escape.
- With `Scanner`, read lines with `nextLine()` and convert with `Integer.parseInt`.

> **বাংলায়:** মনে রাখার মতো মূল কথা: model ক্লাস ডেটা আর নিয়ম রাখে, service অনেক অবজেক্ট নিয়ে কাজ করে, store ফাইলের সাথে কথা বলে। Constructor আর setter-এ যাচাই করো, তাহলে কোনো অবজেক্ট কখনো ভুল অবস্থায় থাকবে না। Abstract ক্লাসের অবজেক্ট হয় না, আর abstract মেথড প্রতিটি subclass-কে লিখতেই হয়। নিজের private লিস্ট সরাসরি না দিয়ে read-only view দাও। যা হিসাব করে বের করা যায় (গ্রেড, CGPA), তা জমা রেখো না। `extends Exception` মানে checked, আর ভুল মানের জন্য `IllegalArgumentException`। আইডি দিয়ে খোঁজার জন্য `Map`, ক্রম বজায় রাখতে `LinkedHashMap`। মেধাতালিকার জন্য `comparingDouble(...).reversed().thenComparing(...)`। ফাইল বন্ধ করার কাজ try-with-resources-কে দাও, `split`-এ `|` লিখতে হয় `"\\|"`। আর Scanner দিয়ে সবসময় `nextLine()` পড়ে `Integer.parseInt` দিয়ে সংখ্যায় রূপান্তর করো।

---

## Next step

1. Run `Main.java` and compare its output with section 7. Then run `Practice.java` and try to break it with wrong input.
2. Open **`Exercises.md`** and build the 5 feature extensions on your own.
3. Tell me **"I finished the Student Management System exercises"**, and I'll review your code.

> **বাংলায়:** `Main.java` রান করে আউটপুট সেকশন ৭-এর সাথে মিলিয়ে দেখো। তারপর `Practice.java` চালিয়ে ভুল ইনপুট দিয়ে প্রোগ্রামটা ভাঙার চেষ্টা করো। এরপর **`Exercises.md`** খুলে ৫টি নতুন ফিচার নিজে নিজে বানাও। শেষ হলে আমাকে বলো **"I finished the Student Management System exercises"**, আমি তোমার কোড রিভিউ করব।
