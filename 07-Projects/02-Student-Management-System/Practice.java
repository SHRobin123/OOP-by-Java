// =============================================================
// Project 02 · Student Management System
// Practice.java: an interactive menu that uses the same classes as Main
//
// How to run (from this folder):
//   java Practice.java
// Option 7 saves to students.txt in this folder; option 8 loads it back.
// =============================================================

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Practice {

    private static final String DATA_FILE = "students.txt";

    // static fields: shared by all the static methods of this class
    private static final Scanner scanner = new Scanner(System.in);
    private static final Map<String, Course> catalog = new LinkedHashMap<>();
    private static final StudentFileStore store = new StudentFileStore(DATA_FILE);
    private static StudentManager manager = new StudentManager();   // replaced by "Load"

    public static void main(String[] args) {
        loadSampleData();
        System.out.println("=== Student Management System ===");
        System.out.println("Sample data loaded: " + manager.getStudentCount() + " students, "
                + catalog.size() + " courses.");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = readLine("Choose an option: ");
            // Arrow-style switch (Java 14+): no "break" needed, only one branch runs
            switch (choice) {
                case "1" -> listStudents();
                case "2" -> addStudent();
                case "3" -> enrollStudent();
                case "4" -> showTranscript();
                case "5" -> searchByName();
                case "6" -> showMeritList();
                case "7" -> saveToFile();
                case "8" -> loadFromFile();
                case "0" -> running = false;
                default -> System.out.println("[ERROR] Unknown option \"" + choice + "\". Please choose 0-8.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("----------------- Menu -----------------");
        System.out.println("1. List students      5. Search by name");
        System.out.println("2. Add a student      6. Merit list (CGPA)");
        System.out.println("3. Enrol + marks      7. Save to " + DATA_FILE);
        System.out.println("4. Transcript         8. Load from " + DATA_FILE);
        System.out.println("0. Exit");
    }

    // ---------------- menu actions ----------------

    private static void listStudents() {
        List<Student> all = manager.getAllStudents();
        if (all.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        for (Student s : all) {
            System.out.println("   " + s);
        }
    }

    private static void addStudent() {
        String id = readLine("Student ID (9 digits): ");
        String name = readLine("Full name: ");
        String email = readLine("E-mail: ");
        String department = readLine("Department (e.g. CSE): ");
        try {
            // the overloaded addStudent(...) builds the Student (validation) and adds it (duplicate check)
            Student student = manager.addStudent(id, name, email, department);
            System.out.println("[OK] Added " + student.getName() + " (" + student.getStudentId() + ").");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void enrollStudent() {
        try {
            Student student = manager.findById(readLine("Student ID: "));
            System.out.println("Courses:");
            for (Course c : catalog.values()) {
                System.out.println("   " + c);
            }
            String code = readLine("Course code: ").trim().toUpperCase().replace(" ", "");
            Course course = catalog.get(code);
            if (course == null) {
                System.out.println("[ERROR] No course with code \"" + code + "\".");
                return;
            }
            int marks = readInt("Marks (0-100): ");
            Enrollment enrollment = student.enroll(course, marks);
            System.out.printf("[OK] %s enrolled in %s: %d marks = %s (%.2f). New CGPA: %.2f%n",
                    student.getName(), course.getCode(), marks,
                    enrollment.getGradeLetter(), enrollment.getGradePoint(), student.calculateCgpa());
        } catch (StudentNotFoundException | IllegalArgumentException e) {
            // one catch block for two exception types (multi-catch)
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void showTranscript() {
        try {
            Student student = manager.findById(readLine("Student ID: "));
            System.out.println(student.getTranscript());
        } catch (StudentNotFoundException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void searchByName() {
        String keyword = readLine("Part of the name: ");
        List<Student> found = manager.searchByName(keyword);
        if (found.isEmpty()) {
            System.out.println("No student matches \"" + keyword + "\".");
            return;
        }
        System.out.println(found.size() + " match(es):");
        for (Student s : found) {
            System.out.println("   " + s);
        }
    }

    private static void showMeritList() {
        List<Student> merit = manager.sortedByCgpa();
        if (merit.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        for (int i = 0; i < merit.size(); i++) {
            System.out.println((i + 1) + ". " + merit.get(i));
        }
        System.out.printf("Average CGPA: %.2f%n", manager.averageCgpa());
    }

    private static void saveToFile() {
        try {
            store.save(manager.getAllStudents());
            System.out.println("[OK] Saved " + manager.getStudentCount() + " students to " + DATA_FILE + ".");
        } catch (IOException e) {
            System.out.println("[ERROR] Could not save: " + e.getMessage());
        }
    }

    private static void loadFromFile() {
        if (!store.exists()) {
            System.out.println("[ERROR] " + DATA_FILE + " does not exist yet. Save first (option 7).");
            return;
        }
        try {
            StudentManager fresh = new StudentManager();
            for (Student s : store.load()) {
                fresh.addStudent(s);
            }
            manager = fresh;     // only replace the old data if loading worked
            System.out.println("[OK] Loaded " + manager.getStudentCount() + " students from " + DATA_FILE + ".");
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("[ERROR] Could not load: " + e.getMessage());
        }
    }

    // ---------------- input helpers ----------------

    // Reads one whole line. If the input has ended (e.g. piped input ran out), exit cleanly.
    private static String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("No more input. Goodbye!");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    // Keeps asking until the user types a whole number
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

    // ---------------- sample data ----------------

    private static void loadSampleData() {
        addCourse(new Course("CSE101", "Structured Programming", 3.0));
        addCourse(new Course("CSE102", "Structured Programming Lab", 1.5));
        addCourse(new Course("MAT101", "Differential Calculus", 3.0));
        addCourse(new Course("PHY101", "Physics I", 3.0));
        addCourse(new Course("EEE101", "Basic Electrical Engineering", 3.0));

        Student nusrat = new Student("261010159", "Nusrat Jahan", "nusrat@example.com", "CSE");
        nusrat.enroll(catalog.get("CSE101"), 85);
        nusrat.enroll(catalog.get("MAT101"), 78);

        Student rahim = new Student("261010160", "Rahim Uddin", "rahim@example.com", "CSE");
        rahim.enroll(catalog.get("CSE101"), 68);
        rahim.enroll(catalog.get("PHY101"), 38);

        Student tanvir = new Student("261020011", "Tanvir Ahmed", "tanvir@example.com", "EEE");
        tanvir.enroll(catalog.get("EEE101"), 81);

        manager.addStudent(nusrat);
        manager.addStudent(rahim);
        manager.addStudent(tanvir);
    }

    private static void addCourse(Course course) {
        catalog.put(course.getCode(), course);
    }
}

/*
 * =====================================================================
 *  SAMPLE RUN 1   (run from this folder:  java Practice.java)
 *  (you type the values after the prompts)
 * =====================================================================
 *
 *     === Student Management System ===
 *     Sample data loaded: 3 students, 5 courses.
 *
 *     ----------------- Menu -----------------
 *     1. List students      5. Search by name
 *     2. Add a student      6. Merit list (CGPA)
 *     3. Enrol + marks      7. Save to students.txt
 *     4. Transcript         8. Load from students.txt
 *     0. Exit
 *     Choose an option: 1
 *        261010159  Nusrat Jahan      CSE    6.0 cr  CGPA 3.88
 *        261010160  Rahim Uddin       CSE    6.0 cr  CGPA 1.63
 *        261020011  Tanvir Ahmed      EEE    3.0 cr  CGPA 4.00
 *
 *     ----------------- Menu -----------------
 *     1. List students      5. Search by name
 *     2. Add a student      6. Merit list (CGPA)
 *     3. Enrol + marks      7. Save to students.txt
 *     4. Transcript         8. Load from students.txt
 *     0. Exit
 *     Choose an option: 2
 *     Student ID (9 digits): 26101O200
 *     Full name: Mehedi Hasan
 *     E-mail: mehedi@example.com
 *     Department (e.g. CSE): cse
 *     [ERROR] Student ID can only contain digits: 26101O200
 *
 *     ----------------- Menu -----------------
 *     1. List students      5. Search by name
 *     2. Add a student      6. Merit list (CGPA)
 *     3. Enrol + marks      7. Save to students.txt
 *     4. Transcript         8. Load from students.txt
 *     0. Exit
 *     Choose an option: 2
 *     Student ID (9 digits): 261010200
 *     Full name: Mehedi Hasan
 *     E-mail: mehedi@example.com
 *     Department (e.g. CSE): cse
 *     [OK] Added Mehedi Hasan (261010200).
 *
 *     ----------------- Menu -----------------
 *     1. List students      5. Search by name
 *     2. Add a student      6. Merit list (CGPA)
 *     3. Enrol + marks      7. Save to students.txt
 *     4. Transcript         8. Load from students.txt
 *     0. Exit
 *     Choose an option: 3
 *     Student ID: 261010200
 *     Courses:
 *        CSE101  Structured Programming (3.0 cr)
 *        CSE102  Structured Programming Lab (1.5 cr)
 *        MAT101  Differential Calculus (3.0 cr)
 *        PHY101  Physics I (3.0 cr)
 *        EEE101  Basic Electrical Engineering (3.0 cr)
 *     Course code: cse102
 *     Marks (0-100): ninety
 *     [ERROR] "ninety" is not a whole number. Try again.
 *     Marks (0-100): 92
 *     [OK] Mehedi Hasan enrolled in CSE102: 92 marks = A+ (4.00). New CGPA: 4.00
 *
 *     ----------------- Menu -----------------
 *     1. List students      5. Search by name
 *     2. Add a student      6. Merit list (CGPA)
 *     3. Enrol + marks      7. Save to students.txt
 *     4. Transcript         8. Load from students.txt
 *     0. Exit
 *     Choose an option: 4
 *     Student ID: 261010200
 *     Transcript of Mehedi Hasan (ID 261010200, CSE)
 *     Code    Course                         Cr.  Marks  Gr    GP
 *     CSE102  Structured Programming Lab     1.5     92  A+  4.00
 *     Credits: 1.5   CGPA: 4.00
 *
 *     ----------------- Menu -----------------
 *     1. List students      5. Search by name
 *     2. Add a student      6. Merit list (CGPA)
 *     3. Enrol + marks      7. Save to students.txt
 *     4. Transcript         8. Load from students.txt
 *     0. Exit
 *     Choose an option: 5
 *     Part of the name: an
 *     3 match(es):
 *        261010159  Nusrat Jahan      CSE    6.0 cr  CGPA 3.88
 *        261020011  Tanvir Ahmed      EEE    3.0 cr  CGPA 4.00
 *        261010200  Mehedi Hasan      CSE    1.5 cr  CGPA 4.00
 *
 *     ----------------- Menu -----------------
 *     1. List students      5. Search by name
 *     2. Add a student      6. Merit list (CGPA)
 *     3. Enrol + marks      7. Save to students.txt
 *     4. Transcript         8. Load from students.txt
 *     0. Exit
 *     Choose an option: 6
 *     1. 261010200  Mehedi Hasan      CSE    1.5 cr  CGPA 4.00
 *     2. 261020011  Tanvir Ahmed      EEE    3.0 cr  CGPA 4.00
 *     3. 261010159  Nusrat Jahan      CSE    6.0 cr  CGPA 3.88
 *     4. 261010160  Rahim Uddin       CSE    6.0 cr  CGPA 1.63
 *     Average CGPA: 3.38
 *
 *     ----------------- Menu -----------------
 *     1. List students      5. Search by name
 *     2. Add a student      6. Merit list (CGPA)
 *     3. Enrol + marks      7. Save to students.txt
 *     4. Transcript         8. Load from students.txt
 *     0. Exit
 *     Choose an option: 7
 *     [OK] Saved 4 students to students.txt.
 *
 *     ----------------- Menu -----------------
 *     1. List students      5. Search by name
 *     2. Add a student      6. Merit list (CGPA)
 *     3. Enrol + marks      7. Save to students.txt
 *     4. Transcript         8. Load from students.txt
 *     0. Exit
 *     Choose an option: 8
 *     [OK] Loaded 4 students from students.txt.
 *
 *     ----------------- Menu -----------------
 *     1. List students      5. Search by name
 *     2. Add a student      6. Merit list (CGPA)
 *     3. Enrol + marks      7. Save to students.txt
 *     4. Transcript         8. Load from students.txt
 *     0. Exit
 *     Choose an option: x
 *     [ERROR] Unknown option "x". Please choose 0-8.
 *
 *     ----------------- Menu -----------------
 *     1. List students      5. Search by name
 *     2. Add a student      6. Merit list (CGPA)
 *     3. Enrol + marks      7. Save to students.txt
 *     4. Transcript         8. Load from students.txt
 *     0. Exit
 *     Choose an option: 0
 *     Goodbye!
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Before the menu, loadSampleData() adds 5 courses and 3 students.
 *     Nusrat: (4.00 x 3 + 3.75 x 3) / 6 = 3.875, rounded to 3.88.
 *     Rahim: (3.25 x 3 + 0.00 x 3) / 6 = 1.625, rounded to 1.63.
 *     বাংলায়: মেনুর আগেই ৫টা কোর্স আর ৩ জন শিক্ষার্থী যোগ হয়। 3.875 আর
 *     1.625 দুই দশমিকে রাউন্ড হয়ে 3.88 আর 1.63 হয়।
 *
 *  2. Option 2 asks all four questions first and checks them only after
 *     that. So the bad ID "26101O200" (letter O, not zero) is reported
 *     after you have typed the e-mail and the department too.
 *     বাংলায়: অপশন ২ আগে চারটা প্রশ্নই করে, তারপর যাচাই করে। তাই ভুল
 *     আইডির error আসে সব তথ্য টাইপ করার পরে।
 *
 *  3. "cse102" works because Practice upper-cases the code and removes
 *     spaces. "ninety" is not a whole number, so readInt() asks again.
 *     বাংলায়: Practice কোর্স কোড বড় হাতের করে আর স্পেস সরিয়ে নেয়, তাই
 *     "cse102" চলে। "ninety" সংখ্যা নয়, তাই আবার জিজ্ঞেস করে।
 *
 *  4. Merit list: Mehedi and Tanvir both have 4.00, so the tie is broken
 *     by name, and M comes before T. Average = (4.00 + 4.00 + 3.88 +
 *     1.63) / 4 = 3.3775, printed with "%.2f" as 3.38.
 *     বাংলায়: মেহেদী আর তানভীর দুজনেরই 4.00, তাই নামের বর্ণানুক্রমে
 *     মেহেদী আগে। গড় 3.3775, "%.2f" দিয়ে দেখায় 3.38।
 *
 *  5. Option 7 CREATES the file students.txt in the folder you run from
 *     (10 lines: 4 STUDENT + 6 ENROLL), and it stays there after the
 *     program ends. Option 8 replaces the students in memory with the
 *     ones in the file. The next run starts with the sample data again
 *     until you choose 8.
 *     বাংলায়: অপশন ৭ যে ফোল্ডার থেকে রান করছ সেখানে students.txt ফাইল
 *     তৈরি করে, আর প্রোগ্রাম শেষ হলেও ফাইলটা থেকে যায়। অপশন ৮ ফাইল
 *     থেকে ডেটা লোড করে।
 *
 *  6. If you PIPE the input (printf '...' | java Practice.java), the
 *     typed text is not shown on screen, and when the input runs out the
 *     program prints "No more input. Goodbye!" and stops.
 *     বাংলায়: ইনপুট pipe করে দিলে টাইপ করা লেখা স্ক্রিনে দেখা যায় না,
 *     আর ইনপুট শেষ হলে প্রোগ্রাম "No more input. Goodbye!" ছেপে থামে।
 */
