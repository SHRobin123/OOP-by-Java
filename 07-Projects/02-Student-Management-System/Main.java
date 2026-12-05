// =============================================================
// Project 02 · Student Management System
// Main.java: a scripted demo of every feature (no input needed)
//
// How to run (from this folder):
//   java Main.java
// (Java 22+ compiles the other .java files in this folder automatically.)
// =============================================================

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Student Management System: Demo ===");
        System.out.println();

        // ---------- 1. The grading scale (static methods, no object needed) ----------
        System.out.println("=== 1. Grading scale (UGC Bangladesh, 4.00) ===");
        int[] sampleMarks = {95, 77, 72, 67, 62, 57, 52, 47, 42, 39};
        for (int marks : sampleMarks) {
            System.out.printf("Marks %3d -> %-2s (%.2f)%n",
                    marks, GradeScale.letterFor(marks), GradeScale.pointFor(marks));
        }
        System.out.println();

        // ---------- 2. Courses ----------
        System.out.println("=== 2. Courses offered ===");
        Course cse101 = new Course("CSE101", "Structured Programming", 3.0);
        Course cse102 = new Course("cse 102", "Structured Programming Lab", 1.5);  // code gets cleaned
        Course mat101 = new Course("MAT101", "Differential Calculus", 3.0);
        Course phy101 = new Course("PHY101", "Physics I", 3.0);
        Course eee101 = new Course("EEE101", "Basic Electrical Engineering", 3.0);
        List<Course> courses = List.of(cse101, cse102, mat101, phy101, eee101);
        for (Course c : courses) {
            System.out.println(c);
        }
        System.out.println();

        // ---------- 3. Students (inheritance: Student extends Person) ----------
        System.out.println("=== 3. Admitting students ===");
        StudentManager manager = new StudentManager();
        Student robin = new Student("261010159", "Sabbir Hossain Robin", "robin@example.com", "CSE");
        Student rahim = new Student("261010160", "Rahim Uddin", "Rahim@Example.com", "cse");
        Student tanvir = new Student("261020011", "Tanvir Ahmed", "tanvir@example.com", "EEE");
        Student farhana = new Student("261010171", "Farhana Akter", "farhana@example.com", "CSE");
        Student sadia = new Student("261020025", "Sadia Islam", "sadia@example.com", "EEE");
        manager.addStudent(robin);
        manager.addStudent(rahim);
        manager.addStudent(tanvir);
        manager.addStudent(farhana);
        manager.addStudent(sadia);
        System.out.println("[OK] Added " + manager.getStudentCount() + " students.");

        // A Person variable can hold a Student object (polymorphism)
        Person person = rahim;
        System.out.println("Person variable, Student object -> " + person);
        System.out.println("person.getRole() -> " + person.getRole());
        System.out.println();

        // ---------- 4. Enrolment and marks ----------
        System.out.println("=== 4. Enrolment and marks ===");
        robin.enroll(cse101, 85);
        robin.enroll(cse102, 92);
        robin.enroll(mat101, 78);
        robin.enroll(phy101, 74);

        rahim.enroll(cse101, 68);
        rahim.enroll(cse102, 80);
        rahim.enroll(mat101, 55);
        rahim.enroll(phy101, 38);       // an F for now

        tanvir.enroll(eee101, 81);
        tanvir.enroll(mat101, 88);
        tanvir.enroll(phy101, 79);
        tanvir.enroll(cse101, 72);

        farhana.enroll(cse101, 90);
        farhana.enroll(cse102, 85);
        farhana.enroll(mat101, 82);
        farhana.enroll(phy101, 77);

        sadia.enroll(eee101, 62);
        sadia.enroll(mat101, 47);
        sadia.enroll(phy101, 35);       // an F

        int totalEnrolments = 0;
        for (Student s : manager.getAllStudents()) {
            totalEnrolments += s.getCourseCount();
        }
        System.out.println("[OK] " + totalEnrolments + " enrolments recorded.");
        System.out.println();

        // ---------- 5. One transcript ----------
        System.out.println("=== 5. Transcript ===");
        System.out.println(robin.getTranscript());
        System.out.println();

        // ---------- 6. Marks re-check: setter with validation ----------
        System.out.println("=== 6. Marks re-check (PHY101) ===");
        System.out.printf("Before: %s has CGPA %.2f, failed a course: %b%n",
                rahim.getName(), rahim.calculateCgpa(), rahim.hasFailedCourse());
        rahim.updateMarks("PHY101", 41);   // re-checked script: 38 -> 41 (F -> D)
        System.out.printf("After : %s has CGPA %.2f, failed a course: %b%n",
                rahim.getName(), rahim.calculateCgpa(), rahim.hasFailedCourse());
        System.out.println();

        // ---------- 7. Everyone (in the order they were added) ----------
        System.out.println("=== 7. All students ===");
        printList(manager.getAllStudents());
        System.out.println();

        // ---------- 8. Search and filter ----------
        System.out.println("=== 8. Search and filter ===");
        System.out.println("Name contains \"AH\" (case-insensitive):");
        printList(manager.searchByName("AH"));
        System.out.println("Department \"eee\":");
        printList(manager.filterByDepartment("eee"));
        System.out.println();

        // ---------- 9. Sorting with Comparator, lambdas and streams ----------
        System.out.println("=== 9. Sorting and statistics ===");
        System.out.println("Merit list (CGPA high -> low):");
        List<Student> merit = manager.sortedByCgpa();
        for (int i = 0; i < merit.size(); i++) {
            System.out.println((i + 1) + ". " + merit.get(i));
        }
        System.out.println("Alphabetical:");
        for (Student s : manager.sortedByName()) {
            System.out.println("   " + s.getName());
        }
        System.out.println("Top 3:");
        for (Student s : manager.topStudents(3)) {
            System.out.printf("   %-22s %.2f%n", s.getName(), s.calculateCgpa());
        }
        System.out.printf("Average CGPA: %.2f%n", manager.averageCgpa());
        System.out.println("Students with an F:");
        printList(manager.studentsWithFailedCourses());
        System.out.println();

        // ---------- 10. Handled errors ----------
        System.out.println("=== 10. Handled errors ===");

        // (a) checked exception: the compiler made us write this try/catch
        try {
            manager.findById("261099999");
        } catch (StudentNotFoundException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // (b) unchecked IllegalArgumentException from validation
        try {
            farhana.updateMarks("CSE101", 105);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        try {
            manager.addStudent(new Student("261010159", "Another Robin", "another@example.com", "CSE"));
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        try {
            robin.enroll(cse101, 70);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        try {
            new Student("26101O200", "Mehedi Hasan", "mehedi@example.com", "CSE");   // letter O, not zero
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        try {
            robin.setEmail("robin.example.com");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        // (c) read-only list: we cannot change the enrolments from outside
        try {
            robin.getEnrollments().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("[ERROR] getEnrollments() is read-only: " + e.getClass().getSimpleName());
        }
        System.out.println("Farhana's CGPA is still " + farhana.calculateCgpa()
                + " and Robin still has " + robin.getCourseCount() + " courses.");
        System.out.println();

        // ---------- 11. Save to a file and load it back ----------
        System.out.println("=== 11. Save and load (file I/O) ===");
        StudentFileStore store = new StudentFileStore("students-demo.txt");
        try {
            store.save(manager.getAllStudents());
            System.out.println("[OK] Saved " + manager.getStudentCount() + " students to " + store.getFileName());

            // Peek at the first lines to see the file format
            List<String> lines = Files.readAllLines(Path.of(store.getFileName()));
            System.out.println("The file has " + lines.size() + " lines. The first 4:");
            for (int i = 0; i < 4; i++) {
                System.out.println("   " + lines.get(i));
            }

            // Load into a brand-new manager: new objects, same data
            StudentManager loaded = new StudentManager();
            for (Student s : store.load()) {
                loaded.addStudent(s);
            }
            System.out.println("[OK] Loaded " + loaded.getStudentCount() + " students into a new StudentManager:");
            printList(loaded.sortedByCgpa());

            Student copy = loaded.findById("261010160");
            System.out.println("Same CGPA after loading? " + (copy.calculateCgpa() == rahim.calculateCgpa()));
            System.out.println("Same object? " + (copy == rahim));
        } catch (IOException | StudentNotFoundException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } finally {
            // Clean up so the project folder stays tidy
            try {
                if (store.delete()) {
                    System.out.println("[OK] Demo file " + store.getFileName() + " deleted.");
                }
            } catch (IOException e) {
                System.out.println("[ERROR] Could not delete the demo file: " + e.getMessage());
            }
        }
    }

    // Prints one student per line (Student.toString), or a note if the list is empty
    private static void printList(List<Student> list) {
        if (list.isEmpty()) {
            System.out.println("   (none)");
        }
        for (Student s : list) {
            System.out.println("   " + s);
        }
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === Student Management System: Demo ===
 *
 *     === 1. Grading scale (UGC Bangladesh, 4.00) ===
 *     Marks  95 -> A+ (4.00)
 *     Marks  77 -> A  (3.75)
 *     Marks  72 -> A- (3.50)
 *     Marks  67 -> B+ (3.25)
 *     Marks  62 -> B  (3.00)
 *     Marks  57 -> B- (2.75)
 *     Marks  52 -> C+ (2.50)
 *     Marks  47 -> C  (2.25)
 *     Marks  42 -> D  (2.00)
 *     Marks  39 -> F  (0.00)
 *
 *     === 2. Courses offered ===
 *     CSE101  Structured Programming (3.0 cr)
 *     CSE102  Structured Programming Lab (1.5 cr)
 *     MAT101  Differential Calculus (3.0 cr)
 *     PHY101  Physics I (3.0 cr)
 *     EEE101  Basic Electrical Engineering (3.0 cr)
 *
 *     === 3. Admitting students ===
 *     [OK] Added 5 students.
 *     Person variable, Student object -> 261010160  Rahim Uddin             CSE    0.0 cr  CGPA 0.00
 *     person.getRole() -> Student
 *
 *     === 4. Enrolment and marks ===
 *     [OK] 19 enrolments recorded.
 *
 *     === 5. Transcript ===
 *     Transcript of Sabbir Hossain Robin (ID 261010159, CSE)
 *     Code    Course                         Cr.  Marks  Gr    GP
 *     CSE101  Structured Programming         3.0     85  A+  4.00
 *     CSE102  Structured Programming Lab     1.5     92  A+  4.00
 *     MAT101  Differential Calculus          3.0     78  A   3.75
 *     PHY101  Physics I                      3.0     74  A-  3.50
 *     Credits: 10.5   CGPA: 3.79
 *
 *     === 6. Marks re-check (PHY101) ===
 *     Before: Rahim Uddin has CGPA 2.29, failed a course: true
 *     After : Rahim Uddin has CGPA 2.86, failed a course: false
 *
 *     === 7. All students ===
 *        261010159  Sabbir Hossain Robin    CSE   10.5 cr  CGPA 3.79
 *        261010160  Rahim Uddin             CSE   10.5 cr  CGPA 2.86
 *        261020011  Tanvir Ahmed            EEE   12.0 cr  CGPA 3.81
 *        261010171  Farhana Akter           CSE   10.5 cr  CGPA 3.93
 *        261020025  Sadia Islam             EEE    9.0 cr  CGPA 1.75
 *
 *     === 8. Search and filter ===
 *     Name contains "AH" (case-insensitive):
 *        261010160  Rahim Uddin             CSE   10.5 cr  CGPA 2.86
 *        261020011  Tanvir Ahmed            EEE   12.0 cr  CGPA 3.81
 *     Department "eee":
 *        261020011  Tanvir Ahmed            EEE   12.0 cr  CGPA 3.81
 *        261020025  Sadia Islam             EEE    9.0 cr  CGPA 1.75
 *
 *     === 9. Sorting and statistics ===
 *     Merit list (CGPA high -> low):
 *     1. 261010171  Farhana Akter           CSE   10.5 cr  CGPA 3.93
 *     2. 261020011  Tanvir Ahmed            EEE   12.0 cr  CGPA 3.81
 *     3. 261010159  Sabbir Hossain Robin    CSE   10.5 cr  CGPA 3.79
 *     4. 261010160  Rahim Uddin             CSE   10.5 cr  CGPA 2.86
 *     5. 261020025  Sadia Islam             EEE    9.0 cr  CGPA 1.75
 *     Alphabetical:
 *        Farhana Akter
 *        Rahim Uddin
 *        Sabbir Hossain Robin
 *        Sadia Islam
 *        Tanvir Ahmed
 *     Top 3:
 *        Farhana Akter          3.93
 *        Tanvir Ahmed           3.81
 *        Sabbir Hossain Robin   3.79
 *     Average CGPA: 3.23
 *     Students with an F:
 *        261020025  Sadia Islam             EEE    9.0 cr  CGPA 1.75
 *
 *     === 10. Handled errors ===
 *     [ERROR] No student found with ID 261099999.
 *     [ERROR] Marks must be between 0 and 100, got 105.
 *     [ERROR] A student with ID 261010159 already exists.
 *     [ERROR] Sabbir Hossain Robin is already enrolled in CSE101.
 *     [ERROR] Student ID can only contain digits: 26101O200
 *     [ERROR] Invalid e-mail address: robin.example.com
 *     [ERROR] getEnrollments() is read-only: UnsupportedOperationException
 *     Farhana's CGPA is still 3.93 and Robin still has 4 courses.
 *
 *     === 11. Save and load (file I/O) ===
 *     [OK] Saved 5 students to students-demo.txt
 *     The file has 24 lines. The first 4:
 *        STUDENT|261010159|Sabbir Hossain Robin|robin@example.com|CSE
 *        ENROLL|CSE101|Structured Programming|3.0|85
 *        ENROLL|CSE102|Structured Programming Lab|1.5|92
 *        ENROLL|MAT101|Differential Calculus|3.0|78
 *     [OK] Loaded 5 students into a new StudentManager:
 *        261010171  Farhana Akter           CSE   10.5 cr  CGPA 3.93
 *        261020011  Tanvir Ahmed            EEE   12.0 cr  CGPA 3.81
 *        261010159  Sabbir Hossain Robin    CSE   10.5 cr  CGPA 3.79
 *        261010160  Rahim Uddin             CSE   10.5 cr  CGPA 2.86
 *        261020025  Sadia Islam             EEE    9.0 cr  CGPA 1.75
 *     Same CGPA after loading? true
 *     Same object? false
 *     [OK] Demo file students-demo.txt deleted.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Section 1 uses printf. "%3d" makes every mark 3 characters wide
 *     ("Marks  95"), "%-2s" pads a one-letter grade ("A ") so the
 *     brackets line up, and "%.2f" prints 4.0 as "4.00".
 *     বাংলায়: "%3d" প্রতিটি নম্বরকে ৩ ঘর জায়গা দেয়, "%-2s" এক অক্ষরের
 *     গ্রেডের পরে একটা স্পেস বসায়, আর "%.2f" দিয়ে 4.0 দেখায় "4.00"।
 *
 *  2. Section 3: Rahim's line shows "0.0 cr  CGPA 0.00" because it is
 *     printed BEFORE any enrolment. The variable type is Person, but
 *     Java runs the Student versions of toString() and getRole()
 *     (polymorphism), so you see "Student" and the student table row.
 *     বাংলায়: সেকশন ৩-এ রহিমের কোনো কোর্স নেই, তাই 0.0 cr আর CGPA 0.00।
 *     ভেরিয়েবলের টাইপ Person হলেও আসল অবজেক্ট Student, তাই Student-এর
 *     মেথডই চলে (polymorphism)।
 *
 *  3. CGPA = sum of (grade point x credits) / total credits. Robin:
 *     (4.00x3 + 4.00x1.5 + 3.75x3 + 3.50x3) / 10.5 = 39.75 / 10.5 =
 *     3.7857..., rounded to 3.79. Section 6: Rahim's PHY101 goes from 38
 *     (F, 0.00) to 41 (D, 2.00), so 24 / 10.5 = 2.29 becomes
 *     30 / 10.5 = 2.86. Nothing else had to be updated.
 *     বাংলায়: CGPA = (গ্রেড পয়েন্ট x ক্রেডিট)-এর যোগফল / মোট ক্রেডিট।
 *     নম্বর বদলালে CGPA নিজে থেকেই নতুন হিসাব হয়, কারণ এটা জমা রাখা হয়
 *     না, প্রতিবার নম্বর থেকে গোনা হয়।
 *
 *  4. Section 8: "AH" finds RAHim Uddin and Tanvir AHmed. The search
 *     ignores upper/lower case and matches any part of the name.
 *     "Sabbir Hossain Robin" has no "ah", so it is not in the list.
 *     বাংলায়: সার্চ বড়-ছোট হাতের পার্থক্য দেখে না আর নামের যেকোনো অংশ
 *     মেলায়, তাই "AH" দিয়ে দুজন আসে। রবিনের নামে "ah" নেই, তাই সে আসে না।
 *
 *  5. Section 10: seven errors are handled, and still nothing changed:
 *     validation happens BEFORE anything is stored. "26101O200" contains
 *     the LETTER O, not a zero. "3.93" here is printed with + (not
 *     printf); it shows 2 decimals only because calculateCgpa() already
 *     rounded the value.
 *     বাংলায়: সাতটা error-এর পরেও ডেটা বদলায়নি, কারণ জমা করার আগেই যাচাই
 *     হয়। "26101O200"-এ শূন্যের বদলে ইংরেজি O আছে।
 *
 *  6. Section 11 writes the file students-demo.txt in the folder you run
 *     from, reads it back, and deletes it in the finally block, so the
 *     folder looks the same afterwards. 24 lines = 5 STUDENT + 19 ENROLL.
 *     "Same object? false": loading builds NEW objects with the same data.
 *     বাংলায়: সেকশন ১১ students-demo.txt ফাইল বানায়, আবার পড়ে, তারপর
 *     finally ব্লকে মুছে ফেলে। লোড করলে একই ডেটা দিয়ে নতুন অবজেক্ট তৈরি
 *     হয়, তাই == দিয়ে তুলনা করলে false।
 */
