# 02 · Student Management System: Exercises

**How to work on these**

- These are **feature extensions**: you add new behaviour to a system that already works.
- Pick one way of working:
  - **Option A:** copy the whole project folder to a new folder (e.g. `02-Student-Management-System-Ex1`) and change the classes there freely.
  - **Option B:** stay in this folder and add **new classes with new names** (e.g. `DepartmentReport.java`) plus a runner `Exercise1.java` with a `main` method. Don't break the existing classes: `Main.java` and `Practice.java` must keep working.
- Every exercise below can be solved with Option B, using only the public methods of the existing classes (`getAllStudents()`, `getEnrollments()`, `calculateCgpa()` …). The class names suggested in each exercise are the ones used in `Solutions.md`.
- One class per file; the file name must match the class name. Run with `java Exercise1.java`.
- Each runner creates its own small set of courses and students (copy a few lines from `Main.java`).
- Try on your own first. If you're stuck, re-read section 5 of the README.
- When you've finished, tell me **"I finished the Student Management System exercises"** and I'll review your code.

> **বাংলায়:** এগুলো **নতুন ফিচার যোগ করার** অনুশীলনী: যে সিস্টেম আগে থেকেই কাজ করছে, তাতে তুমি নতুন কাজ যোগ করবে। দুইভাবে কাজ করতে পারো। **Option A:** পুরো প্রজেক্ট ফোল্ডারটা নতুন একটি ফোল্ডারে কপি করে (যেমন `02-Student-Management-System-Ex1`) সেখানে ইচ্ছামতো ক্লাস বদলাও। **Option B:** এই ফোল্ডারেই থাকো, কিন্তু **নতুন নামের নতুন ক্লাস** যোগ করো (যেমন `DepartmentReport.java`), সাথে `main` মেথডসহ একটি `Exercise1.java`। পুরোনো ক্লাসগুলো ভাঙবে না: `Main.java` আর `Practice.java` যেন আগের মতোই চলে। নিচের প্রতিটি অনুশীলনী Option B দিয়ে, শুধু বিদ্যমান ক্লাসের public মেথড ব্যবহার করেই করা যায়। প্রতিটি ক্লাস আলাদা ফাইলে রাখবে, আর ফাইলের নাম ক্লাসের নামের সাথে মিলতে হবে। প্রতিটি runner নিজের জন্য কয়েকটি কোর্স আর শিক্ষার্থী বানাবে (`Main.java` থেকে কয়েক লাইন কপি করে নিতে পারো)। আগে নিজে চেষ্টা করো; আটকে গেলে README-র সেকশন ৫ আবার পড়ো। শেষ হলে আমাকে জানাও, আমি কোড রিভিউ করব।

---

## Exercise 1: Department Report ⭐ (Easy)

The Registrar's office wants a one-screen summary: how many students each department has, their average CGPA, and who is on top.

Create **`DepartmentReport.java`** with two `static` methods:

1. `Map<String, List<Student>> groupByDepartment(StudentManager manager)`: puts every student into a list under their department. Use a **`TreeMap`**, so the departments come out in A–Z order (not in the order students were added).
2. `void print(StudentManager manager)`: prints one line per department with the number of students, the average CGPA (2 decimals) and the student with the highest CGPA. If there are no students, print `No students yet.`
3. In `Exercise1.java`, create at least 5 students in 3 departments (for example CSE, EEE and BBA, added in a mixed order), call `DepartmentReport.print(...)`, then print the student names of each department from the grouped map. Finally call `print` with an empty `StudentManager` to prove it doesn't crash.

Expected output (your numbers depend on your marks):

```
=== Department Report ===
BBA : 1 student(s), average CGPA 3.38, top: Ayesha Siddiqua (3.38)
CSE : 2 student(s), average CGPA 3.44, top: Sabbir Hossain Robin (3.88)
EEE : 2 student(s), average CGPA 3.32, top: Tanvir Ahmed (4.00)
```

**Hints:** `map.computeIfAbsent(key, k -> new ArrayList<>()).add(student)` creates the list the first time a department appears. A `for (Map.Entry<String, List<Student>> entry : map.entrySet())` loop gives you each key with its list.

> **বাংলায়:** রেজিস্ট্রার অফিস এক স্ক্রিনে একটি সারসংক্ষেপ চায়: প্রতিটি ডিপার্টমেন্টে কতজন শিক্ষার্থী, তাদের গড় CGPA কত, আর সবার ওপরে কে। `DepartmentReport.java`-তে দুটি `static` মেথড বানাও: `groupByDepartment()` প্রতিটি শিক্ষার্থীকে তার ডিপার্টমেন্টের লিস্টে রাখবে (`TreeMap` ব্যবহার করো, যাতে ডিপার্টমেন্টগুলো A–Z ক্রমে আসে), আর `print()` প্রতিটি ডিপার্টমেন্টের জন্য এক লাইনে শিক্ষার্থীর সংখ্যা, গড় CGPA আর সর্বোচ্চ CGPA-র শিক্ষার্থীকে দেখাবে। কোনো শিক্ষার্থী না থাকলে `No students yet.` প্রিন্ট করবে। `Exercise1.java`-তে তিনটি ডিপার্টমেন্টে অন্তত ৫ জন শিক্ষার্থী এলোমেলো ক্রমে যোগ করে রিপোর্টটা দেখাও, আর শেষে একটি খালি `StudentManager` দিয়েও `print` ডেকে দেখাও যে প্রোগ্রাম ক্র্যাশ করে না। Hint: `computeIfAbsent` কোনো ডিপার্টমেন্ট প্রথমবার এলে তার জন্য নতুন লিস্ট বানিয়ে দেয়।

---

## Exercise 2: Tuition Waiver Checker ⭐ (Easy)

Many private universities in Bangladesh give a tuition-fee waiver for good results. Build the checker.

Create **`ScholarshipChecker.java`** with these rules, stored as `public static final` constants:

| Rule | Waiver |
|---|---|
| Any F grade, or fewer than 9.0 credits | 0% |
| CGPA ≥ 3.90 | 100% |
| CGPA ≥ 3.75 | 50% |
| CGPA ≥ 3.50 | 25% |
| Otherwise | 0% |

1. `static int getWaiverPercent(Student student)`: returns 100, 50, 25 or 0.
2. `static String getReason(Student student)`: explains why someone gets nothing: `"has an F grade"`, `"only 4.5 credits, needs 9.0"` or `"CGPA below 3.50"`.
3. `static void printWaiverList(StudentManager manager)`: prints every student, **best CGPA first** (reuse `sortedByCgpa()`), with their waiver or the reason, and finally `3 of 6 students get a waiver.`
4. In `Exercise2.java`, include at least: one student with a CGPA of 3.90 or more, one with an F, and one with excellent marks but too few credits. Then change one student's marks with `updateMarks(...)` and show that their waiver changes.

Expected output (sketch):

```
=== Tuition Waiver List ===
261010200  Mehedi Hasan    CGPA 4.00  -> no waiver (only 4.5 credits, needs 9.0)
261010171  Farhana Akter   CGPA 3.93  -> 100% waiver
...
261020025  Sadia Islam     CGPA 1.75  -> no waiver (has an F grade)
3 of 6 students get a waiver.
```

**Hint:** check the "no waiver at all" conditions first, then the CGPA from the highest threshold down, using `if / else if`.

> **বাংলায়:** বাংলাদেশের অনেক বেসরকারি বিশ্ববিদ্যালয় ভালো রেজাল্টের জন্য টিউশন ফি মওকুফ (waiver) দেয়। ওপরের টেবিলের নিয়মগুলো `public static final` constant হিসেবে রেখে `ScholarshipChecker.java` বানাও। `getWaiverPercent()` ১০০, ৫০, ২৫ বা ০ ফেরত দেবে; `getReason()` বলবে কেউ কেন কিছুই পেল না (F আছে, ক্রেডিট কম, বা CGPA ৩.৫০-এর নিচে); আর `printWaiverList()` সবচেয়ে বেশি CGPA থেকে শুরু করে সবাইকে দেখাবে, শেষে মোট কতজন waiver পেল তা লিখবে। `Exercise2.java`-তে এমন শিক্ষার্থী রাখো যার CGPA ৩.৯০ বা বেশি, একজন যার F আছে, আর একজন যার নম্বর দারুণ কিন্তু ক্রেডিট কম। তারপর `updateMarks()` দিয়ে কারও নম্বর বদলে দেখাও যে তার waiver-ও বদলে যায়। Hint: আগে "একেবারেই waiver নেই" শর্তগুলো দেখো, তারপর সবচেয়ে বড় CGPA সীমা থেকে নিচের দিকে `if / else if` দিয়ে।

---

## Exercise 3: Transcript Export ⭐⭐ (Medium)

Students often need a transcript file to attach to a job or scholarship application. Export one.

Create **`TranscriptExporter.java`**:

1. `static String fileNameFor(Student student)`: returns `"transcript-" + ID + ".txt"`, e.g. `transcript-261010160.txt`.
2. `static Path export(Student student) throws IOException`: writes the file with a `BufferedWriter` inside **try-with-resources** and returns its `Path`. The file contains:
   - the university name in capitals (choose one, e.g. `JAVA UNIVERSITY OF SCIENCE AND TECHNOLOGY`),
   - `Unofficial transcript for <name> <<email>>`,
   - a line of `=` characters (`"=".repeat(62)`),
   - the student's existing `getTranscript()` text,
   - another `=` line,
   - a result line: `Result: PASSED all 3 courses` or `Result: Must retake: PHY101` (list every failed course code, joined with `", "`).
3. In `Exercise3.java`: export the transcripts of two students found with `findById(...)`, and also try an ID that doesn't exist (catch `StudentNotFoundException` and print `[ERROR] ...`). Read the first file back with `Files.readAllLines(...)` and print it. At the end, delete the files you created (`Files.deleteIfExists`) so the folder stays clean.

Expected output (sketch):

```
[OK] Exported transcript-261010160.txt
[OK] Exported transcript-261010159.txt
[ERROR] No student found with ID 261099999.

--- Contents of transcript-261010160.txt ---
JAVA UNIVERSITY OF SCIENCE AND TECHNOLOGY
...
Result: Must retake: PHY101
--- end of file ---
```

**Hints:** a small private helper `writeLine(writer, text)` that calls `write()` and `newLine()` keeps `export()` short. Remember to `import java.io.*` classes and `java.nio.file.*` classes you use.

> **বাংলায়:** চাকরি বা স্কলারশিপের আবেদনে প্রায়ই ট্রান্সক্রিপ্টের ফাইল লাগে। `TranscriptExporter.java` বানাও: `fileNameFor()` ফাইলের নাম দেবে (`transcript-<ID>.txt`), আর `export()` try-with-resources-এর ভেতরে `BufferedWriter` দিয়ে ফাইলটা লিখবে: বিশ্ববিদ্যালয়ের নাম, শিক্ষার্থীর নাম-ইমেইল, `=` দিয়ে একটি লাইন, আগে থেকে থাকা `getTranscript()`-এর লেখা, আবার একটি `=` লাইন, আর শেষে ফলাফলের লাইন: সব পাস করলে `PASSED all 3 courses`, নইলে যেসব কোর্সে F সেগুলোর কোড। `Exercise3.java`-তে দুজনের ট্রান্সক্রিপ্ট export করো, এমন একটি আইডিও চেষ্টা করো যা নেই (`StudentNotFoundException` catch করে `[ERROR]` দেখাও), প্রথম ফাইলটা `Files.readAllLines()` দিয়ে পড়ে প্রিন্ট করো, আর শেষে তৈরি করা ফাইলগুলো মুছে দাও, যাতে ফোল্ডার পরিষ্কার থাকে।

---

## Exercise 4: Course Statistics ⭐⭐ (Medium)

After an exam, the course teacher wants to see how the whole class did in one course.

Create **`CourseStatistics.java`**, a normal class (with objects this time):

1. Constructor `CourseStatistics(StudentManager manager, String courseCode)`: collects every student's result in that course (accept `"mat101"` as well as `"MAT101"`). Keep them in a `LinkedHashMap<Student, Enrollment>`. If nobody took the course, throw `IllegalArgumentException("Nobody is enrolled in EEE101.")`.
2. Methods: `getStudentCount()`, `getAverageMarks()`, `getHighest()` and `getLowest()` (return the `Map.Entry<Student, Enrollment>` so you know **who** got it), `getPassRate()` (percentage with marks ≥ 40) and `getGradeDistribution()` (a `Map<String, Long>` from letter grade to count, **best grade first**).
3. `printReport()`: prints everything, with a small bar chart made of `*`.
4. In `Exercise4.java`: at least 7 students in `CSE101` with a spread of marks (including an F), a second course with fewer students, and a course nobody took (catch the exception).

Expected output (sketch):

```
=== Course statistics: CSE101 Structured Programming ===
Students     : 7
Average marks: 69.71
Highest      : 90 (Farhana Akter)
Lowest       : 38 (Sadia Islam)
Pass rate    : 85.7%
Grade distribution:
   A+ | *** 3
   A- | * 1
   ...
   F  | * 1
```

**Hints:** use streams: `mapToInt(Enrollment::getMarks).average()`, `max(Comparator.comparingInt(...))`, `filter(Enrollment::isPassed).count()`. For the distribution, first **sort the results by marks, high → low**, then `Collectors.groupingBy(Enrollment::getGradeLetter, LinkedHashMap::new, Collectors.counting())`: the `LinkedHashMap` keeps the grades in the order they first appear, which is best-first. In `printf`, `%%` prints a single `%`.

> **বাংলায়:** পরীক্ষার পর কোর্স টিচার দেখতে চান পুরো ক্লাস একটি কোর্সে কেমন করেছে। এবার একটি সাধারণ ক্লাস বানাও, যার অবজেক্ট তৈরি হবে: `CourseStatistics`। Constructor ওই কোর্সে সব শিক্ষার্থীর ফলাফল একটি `LinkedHashMap<Student, Enrollment>`-এ জমা করবে; কেউ কোর্সটি না নিয়ে থাকলে `IllegalArgumentException` দেবে। তারপর মেথডগুলো: শিক্ষার্থীর সংখ্যা, গড় নম্বর, সর্বোচ্চ ও সর্বনিম্ন নম্বর (কে পেয়েছে সেটাসহ), পাসের হার, আর কোন গ্রেড কতজন পেয়েছে (সবচেয়ে ভালো গ্রেড আগে)। `printReport()` সব দেখাবে, সাথে `*` দিয়ে ছোট একটি বার চার্ট। Hint: grade distribution-এর জন্য আগে নম্বর অনুযায়ী বড় থেকে ছোট সাজাও, তারপর `groupingBy(..., LinkedHashMap::new, counting())`; `LinkedHashMap` গ্রেডগুলোকে প্রথম দেখা পাওয়ার ক্রমে রাখে, আর সেটাই ভালো থেকে খারাপের ক্রম। `printf`-এ একটি `%` প্রিন্ট করতে লিখতে হয় `%%`।

---

## Exercise 5: Semester-wise Results ⭐⭐⭐ (Challenging)

A real result sheet shows each semester separately: the GPA of that semester, the CGPA so far, and whether the student made the **Dean's List**. Add semesters **without changing** `Enrollment` or `Student`.

1. Create **`SemesterEnrollment extends Enrollment`** with an extra `final int semester` (1–12; otherwise throw `IllegalArgumentException`). Add `getSemester()`, and **override `toString()`** so it adds `  [Sem 1]` to the end of the normal row (call `super.toString()`).
2. Add results to a student with `student.addEnrollment(new SemesterEnrollment(course, marks, semester))`. Also add one **plain** `Enrollment` with `student.enroll(...)`: treat it as a credit transfer with no semester.
3. Create **`SemesterReport.java`** with static methods:
   - `int semesterOf(Enrollment e)`: the semester if `e` is a `SemesterEnrollment` (use `instanceof`), otherwise `0`.
   - `Map<Integer, List<Enrollment>> groupBySemester(Student student)`: a `TreeMap`, so semesters come out as 0, 1, 2, 3 …
   - `double gpaOf(List<Enrollment> list)`: credit-weighted GPA, rounded to 2 decimals exactly like `calculateCgpa()`.
   - `void print(Student student)`: for each group print the courses, then `GPA x.xx | credits x.x | CGPA so far x.xx`, and add `| Dean's List` when the semester GPA is at least 3.75 **and** the semester has no F (never for the credit-transfer group). At the end print `student.calculateCgpa()` to show it equals the last "CGPA so far".
4. In `Exercise5.java`: one student, one credit-transfer course and three semesters (put an F in one of them). First print `student.getTranscript()`: **without changing `Student`**, the rows now show `[Sem n]`. Explain in a comment why. Then print the semester report. Finally show two handled errors: semester 13, and a retake of a course the student already has.

Expected output (sketch):

```
=== Semester-wise result: Sabbir Hossain Robin (261010159) ===
Credit transfer (no semester)
   GED101  Bangladesh Studies             3.0   76  A
   GPA 3.75 | credits 3.0 | CGPA so far 3.75
Semester 1
   ...
   GPA 3.75 | credits 9.0 | CGPA so far 3.75 | Dean's List
Semester 2
   ...
   GPA 2.20 | credits 7.5 | CGPA so far 3.15
...
Check: Student.calculateCgpa() = 3.39, credits = 27.0
```

**Hints:** keep a `List<Enrollment> soFar` and `addAll` each semester's list to it before calculating the running CGPA. `list.stream().allMatch(Enrollment::isPassed)` tells you whether a semester has no F.

> **বাংলায়:** আসল রেজাল্ট শিটে প্রতিটি সেমিস্টার আলাদা দেখানো হয়: সেই সেমিস্টারের GPA, এখন পর্যন্ত CGPA, আর শিক্ষার্থী **Dean's List**-এ উঠল কিনা। শর্ত হলো `Enrollment` বা `Student` ক্লাস **একটুও না বদলে** সেমিস্টার যোগ করতে হবে। এজন্য `Enrollment`-কে extend করে `SemesterEnrollment` বানাও, যার একটি বাড়তি `semester` field থাকবে (১–১২), আর `toString()` override করে সারির শেষে `[Sem 1]` যোগ করো। `student.addEnrollment(...)` দিয়ে এগুলো যোগ করো; একটি সাধারণ `Enrollment`-ও রাখো, যেটাকে ক্রেডিট ট্রান্সফার ধরা হবে। এরপর `SemesterReport`-এ `instanceof` দিয়ে সেমিস্টার বের করো, `TreeMap` দিয়ে সেমিস্টার অনুযায়ী ভাগ করো, প্রতিটি সেমিস্টারের GPA আর চলমান CGPA দেখাও, আর GPA ৩.৭৫ বা বেশি এবং কোনো F না থাকলে `Dean's List` লেখো। `Exercise5.java`-তে আগে `getTranscript()` প্রিন্ট করো: `Student` না বদলেও সারিগুলোতে এখন `[Sem n]` দেখাবে; কেন, তা কমেন্টে ব্যাখ্যা করো (ইঙ্গিত: polymorphism)। শেষে দুটি error সামলাও: সেমিস্টার ১৩, আর আগে নেওয়া কোর্সে রিটেক।
