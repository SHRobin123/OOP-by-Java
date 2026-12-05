# 02 · Student Management System: Solutions

⚠️ **Spoiler warning:** these are complete, working solutions. Try every exercise yourself first, even if your version is not finished. Struggling with a problem is where most of the learning happens; reading a solution afterwards teaches you much more than reading it first. When you compare, don't worry if your code looks different: there are many correct designs.

> **বাংলায়:** ⚠️ **সতর্কতা:** এখানে পূর্ণাঙ্গ, চালু সমাধান দেওয়া আছে। আগে প্রতিটি অনুশীলনী নিজে চেষ্টা করো, শেষ করতে না পারলেও। সমস্যা নিয়ে নিজে লড়াই করার সময়ই সবচেয়ে বেশি শেখা হয়; নিজে চেষ্টা করার পর সমাধান পড়লে আগে পড়ার চেয়ে অনেক বেশি শিখবে। মেলানোর সময় তোমার কোড অন্যরকম দেখালে চিন্তা কোরো না: সঠিক ডিজাইন অনেক রকম হতে পারে।

**How these solutions are organised**

- All solutions use **Option B**: new classes with new names plus a runner `ExerciseN.java`, placed in the project folder. The original classes are **not changed**, so `Main.java` and `Practice.java` keep working.
- Each solution is independent: Exercise 4 does not need the files of Exercise 1, and so on. Each runner creates its own small data set.
- All new class names are unique (`DepartmentReport`, `ScholarshipChecker`, `TranscriptExporter`, `CourseStatistics`, `SemesterEnrollment`, `SemesterReport`), so all of them can live in the folder together.
- Every output below is the exact output of `java ExerciseN.java`.

> **বাংলায়:** সব সমাধানে **Option B** ব্যবহার করা হয়েছে: প্রজেক্ট ফোল্ডারে নতুন নামের নতুন ক্লাস আর একটি runner `ExerciseN.java`। মূল ক্লাসগুলোর **কিছুই বদলানো হয়নি**, তাই `Main.java` আর `Practice.java` আগের মতোই চলে। প্রতিটি সমাধান স্বাধীন, আর প্রতিটি runner নিজের ছোট ডেটা নিজেই বানায়। নতুন সব ক্লাসের নাম আলাদা, তাই সবগুলো একসাথে একই ফোল্ডারে রাখা যায়। নিচের প্রতিটি আউটপুট `java ExerciseN.java` চালিয়ে পাওয়া হুবহু আউটপুট।

---

## Exercise 1: Department Report

### New classes

**`DepartmentReport.java`**

```java
// =============================================================
// Project 02 · Student Management System (Exercise 1 solution)
// DepartmentReport.java: number of students, average CGPA and the
//                        top student of every department
// =============================================================

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class DepartmentReport {

    private DepartmentReport() {
        // only static methods: no objects needed
    }

    // Groups the students by department. TreeMap keeps the keys in A-Z order.
    public static Map<String, List<Student>> groupByDepartment(StudentManager manager) {
        Map<String, List<Student>> groups = new TreeMap<>();
        for (Student s : manager.getAllStudents()) {
            // computeIfAbsent: if this department is new, first put an empty list for it
            groups.computeIfAbsent(s.getDepartment(), key -> new ArrayList<>()).add(s);
        }
        return groups;
    }

    // Prints one summary line per department
    public static void print(StudentManager manager) {
        System.out.println("=== Department Report ===");
        Map<String, List<Student>> groups = groupByDepartment(manager);
        if (groups.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        for (Map.Entry<String, List<Student>> entry : groups.entrySet()) {
            List<Student> list = entry.getValue();
            double totalCgpa = 0;
            Student top = list.get(0);
            for (Student s : list) {
                totalCgpa += s.calculateCgpa();
                if (s.calculateCgpa() > top.calculateCgpa()) {
                    top = s;
                }
            }
            double average = totalCgpa / list.size();
            System.out.printf("%-4s: %d student(s), average CGPA %.2f, top: %s (%.2f)%n",
                    entry.getKey(), list.size(), average, top.getName(), top.calculateCgpa());
        }
    }
}
```

**`Exercise1.java`**

```java
// =============================================================
// Project 02 · Student Management System
// Exercise1.java: runner for the department report
//
// How to run (from this folder):
//   java Exercise1.java
// =============================================================

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Exercise1 {

    public static void main(String[] args) {
        Course cse101 = new Course("CSE101", "Structured Programming", 3.0);
        Course mat101 = new Course("MAT101", "Differential Calculus", 3.0);
        Course eee101 = new Course("EEE101", "Basic Electrical Engineering", 3.0);
        Course bus101 = new Course("BUS101", "Principles of Management", 3.0);

        Student robin = new Student("261010159", "Sabbir Hossain Robin", "robin@example.com", "CSE");
        robin.enroll(cse101, 85);
        robin.enroll(mat101, 78);
        Student tanvir = new Student("261020011", "Tanvir Ahmed", "tanvir@example.com", "EEE");
        tanvir.enroll(eee101, 81);
        tanvir.enroll(mat101, 88);
        Student rahim = new Student("261010160", "Rahim Uddin", "rahim@example.com", "CSE");
        rahim.enroll(cse101, 68);
        rahim.enroll(mat101, 55);
        Student ayesha = new Student("261030007", "Ayesha Siddiqua", "ayesha@example.com", "BBA");
        ayesha.enroll(bus101, 74);
        ayesha.enroll(mat101, 66);
        Student sadia = new Student("261020025", "Sadia Islam", "sadia@example.com", "EEE");
        sadia.enroll(eee101, 62);
        sadia.enroll(mat101, 47);

        StudentManager manager = new StudentManager();
        manager.addStudent(robin);
        manager.addStudent(tanvir);
        manager.addStudent(rahim);
        manager.addStudent(ayesha);
        manager.addStudent(sadia);

        DepartmentReport.print(manager);

        System.out.println();
        System.out.println("Students per department (from the grouped map):");
        Map<String, List<Student>> groups = DepartmentReport.groupByDepartment(manager);
        for (Map.Entry<String, List<Student>> entry : groups.entrySet()) {
            List<String> names = new ArrayList<>();
            for (Student s : entry.getValue()) {
                names.add(s.getName());
            }
            System.out.println(entry.getKey() + ": " + String.join(", ", names));
        }

        System.out.println();
        DepartmentReport.print(new StudentManager());   // an empty manager must not crash
    }
}
```

### Output

```
=== Department Report ===
BBA : 1 student(s), average CGPA 3.38, top: Ayesha Siddiqua (3.38)
CSE : 2 student(s), average CGPA 3.44, top: Sabbir Hossain Robin (3.88)
EEE : 2 student(s), average CGPA 3.32, top: Tanvir Ahmed (4.00)

Students per department (from the grouped map):
BBA: Ayesha Siddiqua
CSE: Sabbir Hossain Robin, Rahim Uddin
EEE: Tanvir Ahmed, Sadia Islam

=== Department Report ===
No students yet.
```

### Explanation

`groupByDepartment()` builds a `TreeMap<String, List<Student>>`. The key line is `groups.computeIfAbsent(s.getDepartment(), key -> new ArrayList<>()).add(s);`: if the department is not in the map yet, the lambda creates an empty list and stores it; either way the method returns the list, and we add the student to it. Because it is a `TreeMap`, the departments print as BBA, CSE, EEE even though the students were added in the order CSE, EEE, CSE, BBA, EEE.

`print()` then walks over `entrySet()`. For each department it adds up the CGPAs (to divide by the list size for the average) and remembers the best student seen so far: the classic "find the maximum" loop. Returning the map from its own method lets the runner reuse it for the name lists, and the empty manager case is handled by checking `groups.isEmpty()` first.

> **বাংলায়:** `groupByDepartment()` একটি `TreeMap<String, List<Student>>` বানায়। মূল লাইন হলো `computeIfAbsent(...)`: ডিপার্টমেন্টটা map-এ আগে না থাকলে lambda একটি খালি লিস্ট বানিয়ে রেখে দেয়; যেকোনো ক্ষেত্রেই মেথডটা সেই লিস্টটা ফেরত দেয়, আর আমরা তাতে শিক্ষার্থীকে যোগ করি। `TreeMap` হওয়ায় শিক্ষার্থীরা CSE, EEE, CSE, BBA, EEE ক্রমে যোগ হলেও ডিপার্টমেন্টগুলো BBA, CSE, EEE ক্রমে প্রিন্ট হয়।
>
> `print()` এরপর `entrySet()`-এর ওপর লুপ চালায়। প্রতিটি ডিপার্টমেন্টের জন্য CGPA-গুলো যোগ করে লিস্টের সাইজ দিয়ে ভাগ করে গড় বের করে, আর এখন পর্যন্ত সবচেয়ে ভালো শিক্ষার্থীকে মনে রাখে: এটা সেই পরিচিত "সর্বোচ্চ খোঁজা" লুপ। Map-টা আলাদা মেথড থেকে ফেরত দেওয়ায় runner সেটাকে নামের তালিকার জন্য আবার ব্যবহার করতে পেরেছে। আর শুরুতেই `groups.isEmpty()` দেখে নেওয়ায় খালি manager দিলেও প্রোগ্রাম ক্র্যাশ করে না।

---

## Exercise 2: Tuition Waiver Checker

### New classes

**`ScholarshipChecker.java`**

```java
// =============================================================
// Project 02 · Student Management System (Exercise 2 solution)
// ScholarshipChecker.java: decides each student's tuition waiver
// =============================================================

public class ScholarshipChecker {

    // The rules live in constants, so changing a rule means changing one line
    public static final double MIN_CREDITS = 9.0;
    public static final double FULL_WAIVER_CGPA = 3.90;      // 100%
    public static final double HALF_WAIVER_CGPA = 3.75;      // 50%
    public static final double QUARTER_WAIVER_CGPA = 3.50;   // 25%

    private ScholarshipChecker() {
        // only static methods
    }

    // Returns 100, 50, 25 or 0 (percent of tuition fee waived)
    public static int getWaiverPercent(Student student) {
        if (student.hasFailedCourse() || student.getTotalCredits() < MIN_CREDITS) {
            return 0;
        }
        double cgpa = student.calculateCgpa();
        if (cgpa >= FULL_WAIVER_CGPA) {
            return 100;
        } else if (cgpa >= HALF_WAIVER_CGPA) {
            return 50;
        } else if (cgpa >= QUARTER_WAIVER_CGPA) {
            return 25;
        }
        return 0;
    }

    // Explains WHY a student gets no waiver (checked in the same order as above)
    public static String getReason(Student student) {
        if (student.hasFailedCourse()) {
            return "has an F grade";
        }
        if (student.getTotalCredits() < MIN_CREDITS) {
            return String.format("only %.1f credits, needs %.1f", student.getTotalCredits(), MIN_CREDITS);
        }
        if (student.calculateCgpa() < QUARTER_WAIVER_CGPA) {
            return String.format("CGPA below %.2f", QUARTER_WAIVER_CGPA);
        }
        return "eligible";
    }

    // Prints the whole list, best CGPA first
    public static void printWaiverList(StudentManager manager) {
        System.out.println("=== Tuition Waiver List ===");
        int winners = 0;
        for (Student s : manager.sortedByCgpa()) {
            int percent = getWaiverPercent(s);
            String result;
            if (percent > 0) {
                winners++;
                result = percent + "% waiver";
            } else {
                result = "no waiver (" + getReason(s) + ")";
            }
            System.out.printf("%-9s  %-22s  CGPA %.2f  -> %s%n",
                    s.getStudentId(), s.getName(), s.calculateCgpa(), result);
        }
        System.out.println(winners + " of " + manager.getStudentCount() + " students get a waiver.");
    }
}
```

**`Exercise2.java`**

```java
// =============================================================
// Project 02 · Student Management System
// Exercise2.java: runner for the tuition waiver checker
//
// How to run (from this folder):
//   java Exercise2.java
// =============================================================

public class Exercise2 {

    public static void main(String[] args) {
        Course cse101 = new Course("CSE101", "Structured Programming", 3.0);
        Course cse102 = new Course("CSE102", "Structured Programming Lab", 1.5);
        Course mat101 = new Course("MAT101", "Differential Calculus", 3.0);
        Course phy101 = new Course("PHY101", "Physics I", 3.0);
        Course eee101 = new Course("EEE101", "Basic Electrical Engineering", 3.0);

        Student farhana = new Student("261010171", "Farhana Akter", "farhana@example.com", "CSE");
        farhana.enroll(cse101, 90);
        farhana.enroll(cse102, 85);
        farhana.enroll(mat101, 82);
        farhana.enroll(phy101, 77);

        Student tanvir = new Student("261020011", "Tanvir Ahmed", "tanvir@example.com", "EEE");
        tanvir.enroll(eee101, 81);
        tanvir.enroll(mat101, 88);
        tanvir.enroll(phy101, 79);
        tanvir.enroll(cse101, 72);

        Student robin = new Student("261010159", "Sabbir Hossain Robin", "robin@example.com", "CSE");
        robin.enroll(cse101, 85);
        robin.enroll(cse102, 92);
        robin.enroll(mat101, 78);
        robin.enroll(phy101, 74);

        Student mehedi = new Student("261010200", "Mehedi Hasan", "mehedi@example.com", "CSE");
        mehedi.enroll(cse101, 88);      // excellent marks, but only 4.5 credits
        mehedi.enroll(cse102, 92);

        Student rahim = new Student("261010160", "Rahim Uddin", "rahim@example.com", "CSE");
        rahim.enroll(cse101, 68);
        rahim.enroll(cse102, 80);
        rahim.enroll(mat101, 55);
        rahim.enroll(phy101, 41);

        Student sadia = new Student("261020025", "Sadia Islam", "sadia@example.com", "EEE");
        sadia.enroll(eee101, 62);
        sadia.enroll(mat101, 47);
        sadia.enroll(phy101, 35);       // an F

        StudentManager manager = new StudentManager();
        manager.addStudent(farhana);
        manager.addStudent(tanvir);
        manager.addStudent(robin);
        manager.addStudent(mehedi);
        manager.addStudent(rahim);
        manager.addStudent(sadia);

        ScholarshipChecker.printWaiverList(manager);

        // The same rules can be used one student at a time
        System.out.println();
        System.out.println("Robin's waiver: " + ScholarshipChecker.getWaiverPercent(robin) + "%");
        robin.updateMarks("PHY101", 80);      // after a re-check: A- -> A+
        System.out.printf("After the PHY101 re-check the CGPA is %.2f -> %d%% waiver%n",
                robin.calculateCgpa(), ScholarshipChecker.getWaiverPercent(robin));
    }
}
```

### Output

```
=== Tuition Waiver List ===
261010200  Mehedi Hasan            CGPA 4.00  -> no waiver (only 4.5 credits, needs 9.0)
261010171  Farhana Akter           CGPA 3.93  -> 100% waiver
261020011  Tanvir Ahmed            CGPA 3.81  -> 50% waiver
261010159  Sabbir Hossain Robin    CGPA 3.79  -> 50% waiver
261010160  Rahim Uddin             CGPA 2.86  -> no waiver (CGPA below 3.50)
261020025  Sadia Islam             CGPA 1.75  -> no waiver (has an F grade)
3 of 6 students get a waiver.

Robin's waiver: 50%
After the PHY101 re-check the CGPA is 3.93 -> 100% waiver
```

### Explanation

All the rule numbers are `public static final` constants, so the policy can be read at the top of the class and changed in one place. `getWaiverPercent()` checks the two "never" conditions first (an F, or fewer than 9 credits), then the CGPA thresholds **from the highest down** with `if / else if`. The order matters: if we tested `cgpa >= 3.50` first, a 3.93 student would only get 25%.

`getReason()` repeats the checks in the same order, so the reason always matches the decision. Mehedi shows why the credit rule exists: a perfect 4.00 from 4.5 credits is not yet a fair comparison with a full semester. `printWaiverList()` reuses `sortedByCgpa()` instead of sorting again. The last lines show that the checker always uses the **current** data: after `updateMarks()`, Robin's CGPA rises to 3.93 and the waiver to 100%, because nothing was stored.

> **বাংলায়:** নিয়মের সব সংখ্যা `public static final` constant, তাই পুরো নীতিটা ক্লাসের শুরুতেই পড়া যায় আর এক জায়গাতেই বদলানো যায়। `getWaiverPercent()` আগে দুটি "কখনোই না" শর্ত দেখে (F আছে, বা ৯-এর কম ক্রেডিট), তারপর `if / else if` দিয়ে **সবচেয়ে বড় সীমা থেকে নিচে** CGPA দেখে। ক্রমটা জরুরি: আগে `cgpa >= 3.50` দেখলে ৩.৯৩ পাওয়া শিক্ষার্থীও মাত্র ২৫% পেত।
>
> `getReason()` একই ক্রমে শর্তগুলো দেখে, তাই কারণ আর সিদ্ধান্ত সবসময় মিলে যায়। Mehedi দেখায় ক্রেডিটের নিয়মটা কেন দরকার: মাত্র ৪.৫ ক্রেডিটে ৪.০০ পাওয়াকে পুরো সেমিস্টারের সাথে তুলনা করা ন্যায্য নয়। `printWaiverList()` নতুন করে সর্ট না করে `sortedByCgpa()` ব্যবহার করে। শেষের লাইনগুলো দেখায় যে checker সবসময় **বর্তমান** ডেটা দেখে: `updateMarks()`-এর পর Robin-এর CGPA ৩.৯৩ আর waiver ১০০% হয়ে গেছে, কারণ কিছুই জমা রাখা হয়নি।

---

## Exercise 3: Transcript Export

### New classes

**`TranscriptExporter.java`**

```java
// =============================================================
// Project 02 · Student Management System (Exercise 3 solution)
// TranscriptExporter.java: writes one student's transcript to a text file
// =============================================================

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TranscriptExporter {

    public static final String UNIVERSITY_NAME = "Java University of Science and Technology";
    private static final int LINE_WIDTH = 62;

    private TranscriptExporter() {
        // only static methods
    }

    // e.g. "transcript-261010160.txt"
    public static String fileNameFor(Student student) {
        return "transcript-" + student.getStudentId() + ".txt";
    }

    // Writes the file and returns its path. try-with-resources closes (and flushes) the writer.
    public static Path export(Student student) throws IOException {
        Path path = Path.of(fileNameFor(student));
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            writeLine(writer, UNIVERSITY_NAME.toUpperCase());
            writeLine(writer, "Unofficial transcript for " + student.getName() + " <" + student.getEmail() + ">");
            writeLine(writer, "=".repeat(LINE_WIDTH));
            writeLine(writer, student.getTranscript());      // reuse the existing method
            writeLine(writer, "=".repeat(LINE_WIDTH));
            writeLine(writer, "Result: " + resultLine(student));
        }
        return path;
    }

    // One line of text plus a line break
    private static void writeLine(BufferedWriter writer, String text) throws IOException {
        writer.write(text);
        writer.newLine();
    }

    // "PASSED all 4 courses" or "Must retake: PHY101"
    private static String resultLine(Student student) {
        if (student.getCourseCount() == 0) {
            return "No courses taken yet";
        }
        List<String> failedCodes = new ArrayList<>();
        for (Enrollment e : student.getEnrollments()) {
            if (!e.isPassed()) {
                failedCodes.add(e.getCourse().getCode());
            }
        }
        if (failedCodes.isEmpty()) {
            return "PASSED all " + student.getCourseCount() + " courses";
        }
        return "Must retake: " + String.join(", ", failedCodes);
    }
}
```

**`Exercise3.java`**

```java
// =============================================================
// Project 02 · Student Management System
// Exercise3.java: runner for the transcript exporter
//
// How to run (from this folder):
//   java Exercise3.java
// =============================================================

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Exercise3 {

    public static void main(String[] args) {
        Course cse101 = new Course("CSE101", "Structured Programming", 3.0);
        Course cse102 = new Course("CSE102", "Structured Programming Lab", 1.5);
        Course mat101 = new Course("MAT101", "Differential Calculus", 3.0);
        Course phy101 = new Course("PHY101", "Physics I", 3.0);

        Student robin = new Student("261010159", "Sabbir Hossain Robin", "robin@example.com", "CSE");
        robin.enroll(cse101, 85);
        robin.enroll(cse102, 92);
        robin.enroll(mat101, 78);
        Student rahim = new Student("261010160", "Rahim Uddin", "rahim@example.com", "CSE");
        rahim.enroll(cse101, 68);
        rahim.enroll(mat101, 55);
        rahim.enroll(phy101, 38);

        StudentManager manager = new StudentManager();
        manager.addStudent(robin);
        manager.addStudent(rahim);

        List<Path> created = new ArrayList<>();       // remember the files so we can clean up
        String[] idsToExport = {"261010160", "261010159", "261099999"};

        for (String id : idsToExport) {
            try {
                Student student = manager.findById(id);
                Path file = TranscriptExporter.export(student);
                created.add(file);
                System.out.println("[OK] Exported " + file);
            } catch (StudentNotFoundException e) {
                System.out.println("[ERROR] " + e.getMessage());
            } catch (IOException e) {
                System.out.println("[ERROR] Could not write the file: " + e.getMessage());
            }
        }

        // Read the first file back to prove what was written
        try {
            System.out.println();
            System.out.println("--- Contents of " + created.get(0) + " ---");
            for (String line : Files.readAllLines(created.get(0))) {
                System.out.println(line);
            }
            System.out.println("--- end of file ---");
        } catch (IOException e) {
            System.out.println("[ERROR] Could not read the file: " + e.getMessage());
        }

        // Clean up so the project folder stays tidy (remove these lines to keep the files)
        System.out.println();
        for (Path file : created) {
            try {
                Files.deleteIfExists(file);
                System.out.println("[OK] Deleted " + file);
            } catch (IOException e) {
                System.out.println("[ERROR] Could not delete " + file);
            }
        }
    }
}
```

### Output

```
[OK] Exported transcript-261010160.txt
[OK] Exported transcript-261010159.txt
[ERROR] No student found with ID 261099999.

--- Contents of transcript-261010160.txt ---
JAVA UNIVERSITY OF SCIENCE AND TECHNOLOGY
Unofficial transcript for Rahim Uddin <rahim@example.com>
==============================================================
Transcript of Rahim Uddin (ID 261010160, CSE)
Code    Course                         Cr.  Marks  Gr    GP
CSE101  Structured Programming         3.0     68  B+  3.25
MAT101  Differential Calculus          3.0     55  B-  2.75
PHY101  Physics I                      3.0     38  F   0.00
Credits: 9.0   CGPA: 2.00   (has an F: must retake)
==============================================================
Result: Must retake: PHY101
--- end of file ---

[OK] Deleted transcript-261010160.txt
[OK] Deleted transcript-261010159.txt
```

### Explanation

`export()` opens a `BufferedWriter` inside `try ( ... )`, so the writer is closed (and its buffer written to the disk) when the block ends, even if an exception is thrown halfway. It declares `throws IOException` instead of catching it: the exporter does not know whether the caller wants to show a message, retry or give up, so the **caller** decides. The runner catches two different exceptions in two `catch` blocks with different messages.

The transcript body is **reused** from `Student.getTranscript()`: because that method returns a String instead of printing it, it works for the screen and for a file. `resultLine()` collects the codes of failed courses into a list and joins them with `String.join(", ", ...)`. The runner remembers every created `Path` in a list so it can delete exactly those files at the end; `Files.readAllLines()` proves what was really written.

> **বাংলায়:** `export()` একটি `BufferedWriter` খোলে `try ( ... )`-এর ভেতরে, তাই ব্লক শেষ হলে writer বন্ধ হয় (আর তার বাফারের লেখা ডিস্কে যায়), মাঝপথে exception হলেও। এটা `IOException` catch না করে `throws` লেখে: caller মেসেজ দেখাতে চায়, আবার চেষ্টা করতে চায়, নাকি থেমে যেতে চায়, exporter তা জানে না, তাই সিদ্ধান্ত **caller**-এর। Runner দুটি আলাদা `catch` ব্লকে দুই ধরনের exception আলাদা মেসেজ দিয়ে সামলায়।
>
> ট্রান্সক্রিপ্টের মূল অংশ `Student.getTranscript()` থেকে **আবার ব্যবহার** করা হয়েছে: মেথডটা প্রিন্ট না করে String ফেরত দেয় বলেই সেটা স্ক্রিন আর ফাইল দুই জায়গাতেই কাজে লাগে। `resultLine()` F পাওয়া কোর্সের কোডগুলো একটি লিস্টে জমা করে `String.join(", ", ...)` দিয়ে জোড়া লাগায়। Runner তৈরি করা প্রতিটি `Path` একটি লিস্টে মনে রাখে, যাতে শেষে ঠিক সেই ফাইলগুলোই মুছতে পারে; আর `Files.readAllLines()` দেখায় ফাইলে আসলে কী লেখা হয়েছে।

---

## Exercise 4: Course Statistics

### New classes

**`CourseStatistics.java`**

```java
// =============================================================
// Project 02 · Student Management System (Exercise 4 solution)
// CourseStatistics.java: result statistics for ONE course across all students
// =============================================================

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class CourseStatistics {

    private final String courseCode;
    private final String courseTitle;
    // Which student got which result in this course (insertion order kept)
    private final Map<Student, Enrollment> results = new LinkedHashMap<>();

    // Collects every enrolment in the course. Throws if nobody took it.
    public CourseStatistics(StudentManager manager, String courseCode) {
        this.courseCode = courseCode.trim().toUpperCase();
        String title = "";
        for (Student s : manager.getAllStudents()) {
            for (Enrollment e : s.getEnrollments()) {
                if (e.getCourse().getCode().equals(this.courseCode)) {
                    results.put(s, e);
                    title = e.getCourse().getTitle();
                }
            }
        }
        if (results.isEmpty()) {
            throw new IllegalArgumentException("Nobody is enrolled in " + this.courseCode + ".");
        }
        this.courseTitle = title;
    }

    public int getStudentCount() {
        return results.size();
    }

    public double getAverageMarks() {
        return results.values().stream()
                .mapToInt(Enrollment::getMarks)
                .average()
                .orElse(0.0);
    }

    // The entry (student + result) with the highest marks
    public Map.Entry<Student, Enrollment> getHighest() {
        return results.entrySet().stream()
                .max(Comparator.comparingInt(entry -> entry.getValue().getMarks()))
                .orElseThrow();
    }

    public Map.Entry<Student, Enrollment> getLowest() {
        return results.entrySet().stream()
                .min(Comparator.comparingInt(entry -> entry.getValue().getMarks()))
                .orElseThrow();
    }

    // Percentage of students with marks >= 40
    public double getPassRate() {
        long passed = results.values().stream().filter(Enrollment::isPassed).count();
        return passed * 100.0 / results.size();     // 100.0, not 100: avoid integer division
    }

    // Letter grade -> how many students got it, best grade first.
    // Trick: sort by marks (high -> low) first; LinkedHashMap keeps that order.
    public Map<String, Long> getGradeDistribution() {
        return results.values().stream()
                .sorted(Comparator.comparingInt(Enrollment::getMarks).reversed())
                .collect(Collectors.groupingBy(Enrollment::getGradeLetter,
                        LinkedHashMap::new, Collectors.counting()));
    }

    public void printReport() {
        Map.Entry<Student, Enrollment> highest = getHighest();
        Map.Entry<Student, Enrollment> lowest = getLowest();
        System.out.println("=== Course statistics: " + courseCode + " " + courseTitle + " ===");
        System.out.println("Students     : " + getStudentCount());
        System.out.printf("Average marks: %.2f%n", getAverageMarks());
        System.out.println("Highest      : " + highest.getValue().getMarks() + " (" + highest.getKey().getName() + ")");
        System.out.println("Lowest       : " + lowest.getValue().getMarks() + " (" + lowest.getKey().getName() + ")");
        System.out.printf("Pass rate    : %.1f%%%n", getPassRate());     // %% prints one '%'
        System.out.println("Grade distribution:");
        for (Map.Entry<String, Long> entry : getGradeDistribution().entrySet()) {
            int count = entry.getValue().intValue();
            System.out.printf("   %-2s | %s %d%n", entry.getKey(), "*".repeat(count), count);
        }
    }
}
```

**`Exercise4.java`**

```java
// =============================================================
// Project 02 · Student Management System
// Exercise4.java: runner for the course statistics report
//
// How to run (from this folder):
//   java Exercise4.java
// =============================================================

public class Exercise4 {

    public static void main(String[] args) {
        Course cse101 = new Course("CSE101", "Structured Programming", 3.0);
        Course mat101 = new Course("MAT101", "Differential Calculus", 3.0);

        StudentManager manager = new StudentManager();
        addStudent(manager, "261010159", "Sabbir Hossain Robin", "CSE", cse101, 85);
        addStudent(manager, "261010160", "Rahim Uddin", "CSE", cse101, 68);
        addStudent(manager, "261020011", "Tanvir Ahmed", "EEE", cse101, 72);
        addStudent(manager, "261010171", "Farhana Akter", "CSE", cse101, 90);
        addStudent(manager, "261020025", "Sadia Islam", "EEE", cse101, 38);
        addStudent(manager, "261010200", "Mehedi Hasan", "CSE", cse101, 80);
        addStudent(manager, "261010215", "Arif Hossain", "CSE", cse101, 55);

        // Two students also took MAT101
        try {
            manager.findById("261010159").enroll(mat101, 78);
            manager.findById("261020011").enroll(mat101, 88);
        } catch (StudentNotFoundException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        new CourseStatistics(manager, "CSE101").printReport();
        System.out.println();
        new CourseStatistics(manager, "mat101").printReport();   // lower case works too
        System.out.println();

        try {
            new CourseStatistics(manager, "EEE101");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    // Small helper so main() stays short: one student with one course
    private static void addStudent(StudentManager manager, String id, String name,
                                   String department, Course course, int marks) {
        String email = name.split(" ")[0].toLowerCase() + "@example.com";   // "Sabbir Hossain Robin" -> robin@...
        Student student = new Student(id, name, email, department);
        student.enroll(course, marks);
        manager.addStudent(student);
    }
}
```

### Output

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
   B+ | * 1
   B- | * 1
   F  | * 1

=== Course statistics: MAT101 Differential Calculus ===
Students     : 2
Average marks: 83.00
Highest      : 88 (Tanvir Ahmed)
Lowest       : 78 (Sabbir Hossain Robin)
Pass rate    : 100.0%
Grade distribution:
   A+ | * 1
   A  | * 1

[ERROR] Nobody is enrolled in EEE101.
```

### Explanation

This time the class has **objects**: the constructor collects the results once, and every method answers a question about that saved data. The map `LinkedHashMap<Student, Enrollment>` keeps "who got which result" together, so `getHighest()` can return a `Map.Entry` with both the student (`getKey()`) and the result (`getValue()`). `Student` has no `equals()`/`hashCode()`, so the map compares students by identity, which is exactly right here: each object is one real student. If nobody took the course, the constructor throws, so an object with no data can never exist and `orElseThrow()` in `getHighest()` can never fail.

The streams read like questions: "average of the marks", "max by marks", "count of the passed ones". In `getPassRate()`, `passed * 100.0 / results.size()` uses `100.0` so the division is done with decimals (6 × 100 / 7 with ints would give 85, not 85.7). The grade distribution uses a small trick: sort by marks high → low first, then `groupingBy(..., LinkedHashMap::new, counting())`. A `LinkedHashMap` keeps keys in the order they first appear, so the grades come out best-first without any extra sorting code.

> **বাংলায়:** এবার ক্লাসটির **অবজেক্ট** তৈরি হয়: constructor একবার ফলাফলগুলো জমা করে, আর প্রতিটি মেথড সেই জমা ডেটা নিয়ে একটি প্রশ্নের উত্তর দেয়। `LinkedHashMap<Student, Enrollment>` "কে কোন ফলাফল পেয়েছে" একসাথে রাখে, তাই `getHighest()` একটি `Map.Entry` ফেরত দিতে পারে, যেখানে শিক্ষার্থী (`getKey()`) আর ফলাফল (`getValue()`) দুটোই আছে। `Student`-এ `equals()`/`hashCode()` নেই, তাই map শিক্ষার্থীদের identity দিয়ে তুলনা করে, আর এখানে সেটাই ঠিক: প্রতিটি অবজেক্ট একজন আসল শিক্ষার্থী। কেউ কোর্সটি না নিলে constructor-ই exception দেয়, তাই ডেটা ছাড়া কোনো অবজেক্ট তৈরিই হতে পারে না, আর `getHighest()`-এর `orElseThrow()` কখনো ব্যর্থ হয় না।
>
> Stream-গুলো প্রশ্নের মতো পড়া যায়: "নম্বরগুলোর গড়", "নম্বর অনুযায়ী সর্বোচ্চ", "পাস করাদের সংখ্যা"। `getPassRate()`-এ `100.0` লেখা হয়েছে যাতে ভাগটা দশমিকসহ হয় (int দিয়ে ৬ × ১০০ / ৭ করলে ৮৫.৭ না এসে ৮৫ আসত)। Grade distribution-এ একটা ছোট কৌশল আছে: আগে নম্বর অনুযায়ী বড় থেকে ছোট সাজানো, তারপর `groupingBy(..., LinkedHashMap::new, counting())`। `LinkedHashMap` key-গুলোকে প্রথম দেখা পাওয়ার ক্রমে রাখে, তাই বাড়তি কোনো সর্টিং ছাড়াই গ্রেডগুলো ভালো থেকে খারাপ ক্রমে আসে।

---

## Exercise 5: Semester-wise Results

### New classes

**`SemesterEnrollment.java`**

```java
// =============================================================
// Project 02 · Student Management System (Exercise 5 solution)
// SemesterEnrollment.java: an Enrollment that also knows its semester
// =============================================================

public class SemesterEnrollment extends Enrollment {

    public static final int MAX_SEMESTER = 12;   // a 4-year degree with 3 semesters a year

    private final int semester;

    public SemesterEnrollment(Course course, int marks, int semester) {
        super(course, marks);                    // Enrollment checks the course and marks
        if (semester < 1 || semester > MAX_SEMESTER) {
            throw new IllegalArgumentException("Semester must be between 1 and " + MAX_SEMESTER
                    + ", got " + semester + ".");
        }
        this.semester = semester;
    }

    public int getSemester() {
        return semester;
    }

    // Overriding: the old transcript code now shows the semester without being changed
    @Override
    public String toString() {
        return super.toString() + "  [Sem " + semester + "]";
    }
}
```

**`SemesterReport.java`**

```java
// =============================================================
// Project 02 · Student Management System (Exercise 5 solution)
// SemesterReport.java: GPA of every semester, the running CGPA after
//                      each semester and the Dean's List
// =============================================================

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class SemesterReport {

    public static final double DEANS_LIST_GPA = 3.75;
    public static final int NO_SEMESTER = 0;      // used for plain Enrollment objects

    private SemesterReport() {
        // only static methods
    }

    // instanceof with a pattern variable: if e really is a SemesterEnrollment,
    // "se" is that same object with the SemesterEnrollment type.
    public static int semesterOf(Enrollment e) {
        if (e instanceof SemesterEnrollment se) {
            return se.getSemester();
        }
        return NO_SEMESTER;
    }

    // Semester number -> its enrolments. TreeMap sorts the keys: 0, 1, 2, 3 ...
    public static Map<Integer, List<Enrollment>> groupBySemester(Student student) {
        Map<Integer, List<Enrollment>> groups = new TreeMap<>();
        for (Enrollment e : student.getEnrollments()) {
            groups.computeIfAbsent(semesterOf(e), key -> new ArrayList<>()).add(e);
        }
        return groups;
    }

    public static double creditsOf(List<Enrollment> list) {
        double credits = 0;
        for (Enrollment e : list) {
            credits += e.getCourse().getCredits();
        }
        return credits;
    }

    // Credit-weighted GPA of any group of enrolments, rounded like Student.calculateCgpa()
    public static double gpaOf(List<Enrollment> list) {
        double credits = creditsOf(list);
        if (credits == 0) {
            return 0.0;
        }
        double points = 0;
        for (Enrollment e : list) {
            points += e.getGradePoint() * e.getCourse().getCredits();
        }
        return Math.round(points / credits * 100) / 100.0;
    }

    public static void print(Student student) {
        System.out.println("=== Semester-wise result: " + student.getName()
                + " (" + student.getStudentId() + ") ===");
        List<Enrollment> soFar = new ArrayList<>();     // everything up to the current semester

        for (Map.Entry<Integer, List<Enrollment>> entry : groupBySemester(student).entrySet()) {
            int semester = entry.getKey();
            List<Enrollment> list = entry.getValue();
            soFar.addAll(list);

            System.out.println(semester == NO_SEMESTER ? "Credit transfer (no semester)" : "Semester " + semester);
            for (Enrollment e : list) {
                System.out.printf("   %-6s  %-28s  %4.1f  %3d  %s%n", e.getCourse().getCode(),
                        e.getCourse().getTitle(), e.getCourse().getCredits(), e.getMarks(), e.getGradeLetter());
            }

            double gpa = gpaOf(list);
            boolean noF = list.stream().allMatch(Enrollment::isPassed);
            boolean deansList = semester != NO_SEMESTER && gpa >= DEANS_LIST_GPA && noF;
            System.out.printf("   GPA %.2f | credits %.1f | CGPA so far %.2f%s%n",
                    gpa, creditsOf(list), gpaOf(soFar), deansList ? " | Dean's List" : "");
        }
        System.out.printf("Check: Student.calculateCgpa() = %.2f, credits = %.1f%n",
                student.calculateCgpa(), student.getTotalCredits());
    }
}
```

**`Exercise5.java`**

```java
// =============================================================
// Project 02 · Student Management System
// Exercise5.java: runner for semester-wise results
//
// How to run (from this folder):
//   java Exercise5.java
// =============================================================

public class Exercise5 {

    public static void main(String[] args) {
        Course ged101 = new Course("GED101", "Bangladesh Studies", 3.0);
        Course cse101 = new Course("CSE101", "Structured Programming", 3.0);
        Course mat101 = new Course("MAT101", "Differential Calculus", 3.0);
        Course phy101 = new Course("PHY101", "Physics I", 3.0);
        Course cse102 = new Course("CSE102", "Structured Programming Lab", 1.5);
        Course cse103 = new Course("CSE103", "Discrete Mathematics", 3.0);
        Course eee101 = new Course("EEE101", "Basic Electrical Engineering", 3.0);
        Course cse201 = new Course("CSE201", "Object Oriented Programming", 3.0);
        Course cse202 = new Course("CSE202", "Object Oriented Prog. Lab", 1.5);
        Course mat201 = new Course("MAT201", "Linear Algebra", 3.0);

        Student robin = new Student("261010159", "Sabbir Hossain Robin", "robin@example.com", "CSE");

        // A plain Enrollment: credits transferred from a previous university
        robin.enroll(ged101, 76);

        // addEnrollment() accepts the subclass, because a SemesterEnrollment IS an Enrollment
        robin.addEnrollment(new SemesterEnrollment(cse101, 85, 1));
        robin.addEnrollment(new SemesterEnrollment(mat101, 78, 1));
        robin.addEnrollment(new SemesterEnrollment(phy101, 74, 1));
        robin.addEnrollment(new SemesterEnrollment(cse102, 92, 2));
        robin.addEnrollment(new SemesterEnrollment(cse103, 38, 2));     // an F
        robin.addEnrollment(new SemesterEnrollment(eee101, 70, 2));
        robin.addEnrollment(new SemesterEnrollment(cse201, 88, 3));
        robin.addEnrollment(new SemesterEnrollment(cse202, 90, 3));
        robin.addEnrollment(new SemesterEnrollment(mat201, 81, 3));

        // 1. The OLD transcript code, unchanged, now prints the semester (polymorphism)
        System.out.println(robin.getTranscript());
        System.out.println();

        // 2. The new semester-wise report
        SemesterReport.print(robin);
        System.out.println();

        // 3. Validation and the existing rules still work
        try {
            new SemesterEnrollment(cse201, 75, 13);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        try {
            robin.addEnrollment(new SemesterEnrollment(cse103, 72, 4));    // a retake
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage() + " (retakes are not supported yet)");
        }
    }
}
```

### Output

```
Transcript of Sabbir Hossain Robin (ID 261010159, CSE)
Code    Course                         Cr.  Marks  Gr    GP
GED101  Bangladesh Studies             3.0     76  A   3.75
CSE101  Structured Programming         3.0     85  A+  4.00  [Sem 1]
MAT101  Differential Calculus          3.0     78  A   3.75  [Sem 1]
PHY101  Physics I                      3.0     74  A-  3.50  [Sem 1]
CSE102  Structured Programming Lab     1.5     92  A+  4.00  [Sem 2]
CSE103  Discrete Mathematics           3.0     38  F   0.00  [Sem 2]
EEE101  Basic Electrical Engineering   3.0     70  A-  3.50  [Sem 2]
CSE201  Object Oriented Programming    3.0     88  A+  4.00  [Sem 3]
CSE202  Object Oriented Prog. Lab      1.5     90  A+  4.00  [Sem 3]
MAT201  Linear Algebra                 3.0     81  A+  4.00  [Sem 3]
Credits: 27.0   CGPA: 3.39   (has an F: must retake)

=== Semester-wise result: Sabbir Hossain Robin (261010159) ===
Credit transfer (no semester)
   GED101  Bangladesh Studies             3.0   76  A
   GPA 3.75 | credits 3.0 | CGPA so far 3.75
Semester 1
   CSE101  Structured Programming         3.0   85  A+
   MAT101  Differential Calculus          3.0   78  A
   PHY101  Physics I                      3.0   74  A-
   GPA 3.75 | credits 9.0 | CGPA so far 3.75 | Dean's List
Semester 2
   CSE102  Structured Programming Lab     1.5   92  A+
   CSE103  Discrete Mathematics           3.0   38  F
   EEE101  Basic Electrical Engineering   3.0   70  A-
   GPA 2.20 | credits 7.5 | CGPA so far 3.15
Semester 3
   CSE201  Object Oriented Programming    3.0   88  A+
   CSE202  Object Oriented Prog. Lab      1.5   90  A+
   MAT201  Linear Algebra                 3.0   81  A+
   GPA 4.00 | credits 7.5 | CGPA so far 3.39 | Dean's List
Check: Student.calculateCgpa() = 3.39, credits = 27.0

[ERROR] Semester must be between 1 and 12, got 13.
[ERROR] Sabbir Hossain Robin is already enrolled in CSE103. (retakes are not supported yet)
```

### Explanation

**Inheritance without touching old code.** `SemesterEnrollment extends Enrollment` adds one field and reuses everything else: `super(course, marks)` lets the parent validate the course and the marks, then the child validates the semester. Because a `SemesterEnrollment` **is an** `Enrollment`, `Student.addEnrollment(Enrollment)` accepts it, and `Student.calculateCgpa()` handles it without a single change: it only calls `getGradePoint()` and `getCourse()`, which the child inherits. The last line of the report (`3.39`) matches the final "CGPA so far", which proves the semester maths and the original CGPA code agree.

**Polymorphism you can see.** The first block of output comes from the **unchanged** `Student.getTranscript()`. It calls `sb.append(e)`, which calls `e.toString()`. For `SemesterEnrollment` objects Java runs the overriding `toString()`, so `[Sem 1]` appears, while the plain `GED101` enrolment uses the parent's version and has no tag. The method that runs depends on the object, not on the variable type `Enrollment`.

**`instanceof` with a pattern.** `if (e instanceof SemesterEnrollment se)` checks the real type and, if it matches, gives you a variable `se` of the subclass type, so you can call `se.getSemester()`. Plain enrolments get semester `0`, and the `TreeMap` puts that group first. The report keeps a growing `soFar` list for the running CGPA, and the Dean's List needs both a GPA of at least 3.75 **and** no F in that semester, which is why Semester 2 (with an F) does not get it but Semester 1 (exactly 3.75) does. The retake fails because `Student` still refuses two enrolments in the same course: supporting retakes would be the next extension.

> **বাংলায়:** **পুরোনো কোড না ছুঁয়ে inheritance।** `SemesterEnrollment extends Enrollment` একটি field যোগ করে আর বাকি সব আবার ব্যবহার করে: `super(course, marks)` দিয়ে parent কোর্স আর নম্বর যাচাই করে, তারপর child সেমিস্টার যাচাই করে। `SemesterEnrollment` যেহেতু একটি `Enrollment`-ই, তাই `Student.addEnrollment(Enrollment)` এটাকে নিয়ে নেয়, আর `Student.calculateCgpa()` এক লাইনও না বদলে এটাকে সামলায়: সে শুধু `getGradePoint()` আর `getCourse()` ডাকে, যেগুলো child উত্তরাধিকারসূত্রে পেয়েছে। রিপোর্টের শেষ লাইন (`3.39`) শেষ "CGPA so far"-এর সাথে মিলে যায়, অর্থাৎ সেমিস্টারের হিসাব আর মূল CGPA কোড একমত।
>
> **চোখে দেখা যায় এমন polymorphism।** আউটপুটের প্রথম অংশটা আসে **অপরিবর্তিত** `Student.getTranscript()` থেকে। সেটা `sb.append(e)` ডাকে, যা আসলে `e.toString()` ডাকে। `SemesterEnrollment` অবজেক্টের জন্য জাভা override করা `toString()` চালায়, তাই `[Sem 1]` দেখা যায়; আর সাধারণ `GED101` এনরোলমেন্ট parent-এর সংস্করণ ব্যবহার করে, তাই তাতে কোনো ট্যাগ নেই। কোন মেথড চলবে, তা ঠিক হয় অবজেক্ট দেখে, ভেরিয়েবলের টাইপ `Enrollment` দেখে নয়।
>
> **Pattern-সহ `instanceof`।** `if (e instanceof SemesterEnrollment se)` আসল টাইপ যাচাই করে, আর মিলে গেলে subclass টাইপের একটি ভেরিয়েবল `se` দেয়, যা দিয়ে `se.getSemester()` ডাকা যায়। সাধারণ এনরোলমেন্ট পায় সেমিস্টার `0`, আর `TreeMap` সেই গ্রুপটাকে সবার আগে রাখে। চলমান CGPA-র জন্য রিপোর্ট একটি বাড়তে থাকা `soFar` লিস্ট রাখে। Dean's List পেতে দুটোই লাগে: GPA অন্তত ৩.৭৫ **এবং** সেই সেমিস্টারে কোনো F নেই; তাই সেমিস্টার ২ (F আছে) এটা পায়নি, কিন্তু সেমিস্টার ১ (ঠিক ৩.৭৫) পেয়েছে। রিটেক ব্যর্থ হয়েছে, কারণ `Student` এখনো একই কোর্সে দুটি এনরোলমেন্ট নেয় না: রিটেক সাপোর্ট করাটাই হতে পারে পরের এক্সটেনশন।

---

## Next step

Compare each solution with yours. If your design is different but the output is correct, that's fine: tell me about your choices when you ask for a review.

> **বাংলায়:** প্রতিটি সমাধান তোমার নিজের কোডের সাথে মিলিয়ে দেখো। তোমার ডিজাইন আলাদা কিন্তু আউটপুট সঠিক হলে কোনো সমস্যা নেই: রিভিউ চাওয়ার সময় তোমার সিদ্ধান্তগুলোর কথা আমাকে বলো।
