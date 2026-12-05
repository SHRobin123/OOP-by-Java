// =============================================================
// Topic 03 (Advanced): File I/O
// Example: save a student list to a file and load it back (CSV lines)
//   - PrintWriter + FileWriter        -> write (overwrite) the file
//   - BufferedReader + FileReader     -> read it line by line
//   - BufferedWriter + FileWriter(…, true) -> append one more line
//   - Scanner(File)                   -> read it again
//   - try-with-resources + IOException handling
//
// Files used: Main.java, Student.java
// Creates:    students.txt  (in the folder you run the program from)
//
// How to run (from this folder):
//   java Main.java
// =============================================================

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // One place for the file name: easy to change later
    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {

        // STEP 1: Data in memory. Without a file, it is lost when the program ends.
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("261010101", "Sabbir Hossain Robin", 3.85));
        students.add(new Student("261010102", "Tanvir Hasan", 3.10));
        students.add(new Student("261010103", "Farhana Akter", 3.62));

        System.out.println("=== STEP 1: Students in memory ===");
        for (Student s : students) {
            System.out.println("  " + s);
        }

        // Steps 2-5 all touch the disk, so any of them can throw an IOException.
        // The helper methods below say "throws IOException"; main catches it here.
        try {
            // STEP 2: SAVE the list (overwrites the file if it already exists)
            saveAll(students);
            System.out.println();
            System.out.println("=== STEP 2: Saved " + students.size() + " students to " + FILE_NAME + " ===");

            // STEP 3: LOAD the list back into brand-new Student objects
            ArrayList<Student> loaded = loadAll();
            System.out.println();
            System.out.println("=== STEP 3: Loaded " + loaded.size() + " students from " + FILE_NAME + " ===");
            for (Student s : loaded) {
                System.out.println("  " + s);
            }

            // STEP 4: APPEND one new student without erasing the others
            appendOne(new Student("261010104", "Rakib Hossain", 2.95));
            System.out.println();
            System.out.println("=== STEP 4: Appended Rakib Hossain ===");

            // STEP 5: Read the raw file again, this time with Scanner
            System.out.println();
            System.out.println("=== STEP 5: The file now contains ===");
            printWithLineNumbers();

        } catch (IOException e) {
            System.out.println("File problem: " + e.getMessage());
        }

        // STEP 6: Trying to read a file that does not exist
        System.out.println();
        System.out.println("=== STEP 6: Reading a missing file ===");
        try (Scanner scanner = new Scanner(new File("old-students.txt"))) {
            System.out.println(scanner.nextLine());
        } catch (FileNotFoundException e) {
            System.out.println("Could not open the file: " + e.getMessage());
        }
        System.out.println("The program is still running. Bye!");
    }

    // Writes every student as one line. new FileWriter(name) = OVERWRITE mode.
    public static void saveAll(ArrayList<Student> list) throws IOException {
        // try-with-resources: the writer is closed automatically (and the data
        // flushed to the disk) when the block ends, even if an exception happens.
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : list) {
                writer.println(s.toCsvLine());
            }
        }
    }

    // Reads the file line by line and rebuilds the Student objects.
    public static ArrayList<Student> loadAll() throws IOException {
        ArrayList<Student> list = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {   // readLine() gives null at the end
                list.add(Student.fromCsvLine(line));
            }
        }
        return list;
    }

    // new FileWriter(name, true) = APPEND mode: new text goes at the end.
    public static void appendOne(Student s) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(s.toCsvLine());
            writer.newLine();                              // BufferedWriter's way to end a line
        }
    }

    // Prints the file exactly as it is stored, with line numbers.
    public static void printWithLineNumbers() throws FileNotFoundException {
        try (Scanner scanner = new Scanner(new File(FILE_NAME))) {
            int lineNumber = 0;
            while (scanner.hasNextLine()) {
                lineNumber++;
                System.out.println(lineNumber + ": " + scanner.nextLine());
            }
        }
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === STEP 1: Students in memory ===
 *       Sabbir Hossain Robin (261010101), CGPA 3.85
 *       Tanvir Hasan (261010102), CGPA 3.1
 *       Farhana Akter (261010103), CGPA 3.62
 *
 *     === STEP 2: Saved 3 students to students.txt ===
 *
 *     === STEP 3: Loaded 3 students from students.txt ===
 *       Sabbir Hossain Robin (261010101), CGPA 3.85
 *       Tanvir Hasan (261010102), CGPA 3.1
 *       Farhana Akter (261010103), CGPA 3.62
 *
 *     === STEP 4: Appended Rakib Hossain ===
 *
 *     === STEP 5: The file now contains ===
 *     1: 261010101,Sabbir Hossain Robin,3.85
 *     2: 261010102,Tanvir Hasan,3.1
 *     3: 261010103,Farhana Akter,3.62
 *     4: 261010104,Rakib Hossain,2.95
 *
 *     === STEP 6: Reading a missing file ===
 *     Could not open the file: old-students.txt (No such file or directory)
 *     The program is still running. Bye!
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. FILES: the program creates students.txt in the folder you run it
 *     FROM (run it from another folder and the file appears there). The
 *     program does NOT delete it, so you can open it afterwards. It
 *     contains exactly the 4 lines shown in STEP 5, without the
 *     "1: ", "2: " numbers (Main adds those while printing).
 *     old-students.txt is never created; the program only tries to read
 *     it.
 *     বাংলায়: প্রোগ্রামটি যে ফোল্ডার থেকে চালাও সেখানে students.txt তৈরি
 *     করে, আর শেষে মোছে না। ফাইলে STEP 5-এর ৪টা লাইনই থাকে, তবে "1: "
 *     নম্বরগুলো ছাড়া (ওগুলো Main ছাপার সময় যোগ করে)।
 *
 *  2. SECOND RUN: the output is exactly the same, and students.txt still
 *     has 4 lines. saveAll() uses new FileWriter(FILE_NAME) without
 *     true, which is OVERWRITE mode: the old content is wiped first.
 *     If it used new FileWriter(FILE_NAME, true) (append mode), the file
 *     would grow on every run: on the 2nd run STEP 3 would say
 *     "Loaded 7 students" and STEP 5 would list 8 lines.
 *     বাংলায়: দ্বিতীয়বার চালালেও একই আউটপুট আসে, কারণ saveAll() আগের
 *     লেখা মুছে নতুন করে লেখে (overwrite)। append mode (true) হলে প্রতিবার
 *     লাইন বাড়তে থাকত: দ্বিতীয়বারে ৭ জন লোড হতো, ফাইলে হতো ৮ লাইন।
 *
 *  3. STEP 3 looks the same as STEP 1, but these are NEW Student objects,
 *     rebuilt from the text lines by Student.fromCsvLine(). That proves
 *     the save and the load worked. Tanvir's 3.10 is 3.1 everywhere,
 *     even inside the file, because toCsvLine() turns the double into
 *     text and a double does not keep zeros at the end.
 *     বাংলায়: STEP 3-এর অবজেক্টগুলো ফাইলের লেখা থেকে নতুন করে বানানো।
 *     double শেষের শূন্য রাখে না, তাই ফাইলেও 3.10 নয়, 3.1 লেখা হয়।
 *
 *  4. STEP 4 prints no file content, only a message. The new line is
 *     added at the END of the file (append mode: true), which is why
 *     Rakib is line 4 in STEP 5 and the first 3 lines are still there.
 *     বাংলায়: STEP 4-এ append mode (true), তাই নতুন লাইন ফাইলের শেষে
 *     যোগ হয়; আগের ৩টা লাইন মুছে যায় না।
 *
 *  5. STEP 6: the missing file throws FileNotFoundException, which is
 *     caught, so the program goes on ("The program is still running.
 *     Bye!"). The text "(No such file or directory)" comes from the
 *     operating system (this is Linux). On Windows the same line ends
 *     with "(The system cannot find the file specified)".
 *     বাংলায়: ফাইল না থাকলে FileNotFoundException হয়, কিন্তু catch করা
 *     আছে বলে প্রোগ্রাম চলতে থাকে। বন্ধনীর লেখাটা অপারেটিং সিস্টেম দেয়,
 *     তাই Windows-এ একটু অন্যরকম দেখাবে।
 *
 *  6. Writing to a file can fail, so FileWriter throws IOException, a
 *     CHECKED exception: you must catch it or declare "throws". Delete
 *     "throws IOException" from saveAll() and javac says:
 *         error: unreported exception IOException; must be caught or declared to be thrown
 *     বাংলায়: IOException একটা checked exception; হয় catch করতে হবে,
 *     নয়তো মেথডে throws লিখতে হবে। নাহলে ওপরের compile error আসে।
 */
