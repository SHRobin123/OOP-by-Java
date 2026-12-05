// =============================================================
// Project 02 · Student Management System
// StudentFileStore.java: saves students to a text file and loads them back
//
// File format (one record per line, fields separated by '|'):
//   STUDENT|261010159|Sabbir Hossain Robin|robin@example.com|CSE
//   ENROLL|CSE101|Structured Programming|3.0|85
//   ENROLL|MAT101|Differential Calculus|3.0|78
// Every ENROLL line belongs to the STUDENT line above it.
// =============================================================

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class StudentFileStore {

    private static final String SEPARATOR = "|";

    private final Path filePath;

    public StudentFileStore(String fileName) {
        if (fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException("File name cannot be empty.");
        }
        this.filePath = Path.of(fileName.trim());
    }

    public String getFileName() {
        return filePath.toString();
    }

    public boolean exists() {
        return Files.exists(filePath);
    }

    // Writes every student (and their enrolments) to the file, replacing old content.
    // try-with-resources closes the writer automatically, even if an error happens.
    public void save(List<Student> students) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            for (Student s : students) {
                writer.write(String.join(SEPARATOR, "STUDENT",
                        s.getStudentId(), clean(s.getName()), clean(s.getEmail()), clean(s.getDepartment())));
                writer.newLine();
                for (Enrollment e : s.getEnrollments()) {
                    Course c = e.getCourse();
                    writer.write(String.join(SEPARATOR, "ENROLL",
                            clean(c.getCode()), clean(c.getTitle()),
                            String.valueOf(c.getCredits()),      // always "3.0", never "3,0"
                            String.valueOf(e.getMarks())));
                    writer.newLine();
                }
            }
        }
    }

    // Reads the file and rebuilds the Student objects.
    // A damaged line stops the loading with an IOException that names the line.
    public List<Student> load() throws IOException {
        List<Student> result = new ArrayList<>();
        Student current = null;            // the student the next ENROLL lines belong to
        int lineNumber = 0;

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = reader.readLine()) != null) {     // null = end of file
                lineNumber++;
                if (line.isBlank()) {
                    continue;                                // skip empty lines
                }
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
            }
        }
        return result;
    }

    // Deletes the file if it exists; returns true if something was deleted
    public boolean delete() throws IOException {
        return Files.deleteIfExists(filePath);
    }

    // '|' is our separator, so it must not appear inside a field
    private static String clean(String text) {
        return text.replace(SEPARATOR, "/");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java StudentFileStore.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: StudentFileStore
 *
 *  That is NOT a bug. StudentFileStore has no main(). Main.java
 *  (section 11) and Practice.java (options 7 and 8) use it, so run one
 *  of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। এই ক্লাসে main() নেই। Main.java বা
 *  Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  StudentFileStore prints NOTHING on the screen. It WRITES and READS a
 *  text file, and Main prints what happened (section 11).
 *
 *  save() writes students-demo.txt; Main reads back the first 4 lines:
 *        STUDENT|261010159|Sabbir Hossain Robin|robin@example.com|CSE
 *        ENROLL|CSE101|Structured Programming|3.0|85
 *        ENROLL|CSE102|Structured Programming Lab|1.5|92
 *        ENROLL|MAT101|Differential Calculus|3.0|78
 *  load() rebuilds the 5 students in a new StudentManager:
 *     [OK] Loaded 5 students into a new StudentManager:
 *  delete() returns true, so Main prints:
 *     [OK] Demo file students-demo.txt deleted.
 *
 * =====================================================================
 *  FILE that  java Practice.java  option 7 creates: students.txt
 * =====================================================================
 *
 *  After the sample run at the bottom of Practice.java, students.txt
 *  contains (this is the FILE, not screen output):
 *     STUDENT|261010159|Sabbir Hossain Robin|robin@example.com|CSE
 *     ENROLL|CSE101|Structured Programming|3.0|85
 *     ENROLL|MAT101|Differential Calculus|3.0|78
 *     STUDENT|261010160|Rahim Uddin|rahim@example.com|CSE
 *     ENROLL|CSE101|Structured Programming|3.0|68
 *     ENROLL|PHY101|Physics I|3.0|38
 *     STUDENT|261020011|Tanvir Ahmed|tanvir@example.com|EEE
 *     ENROLL|EEE101|Basic Electrical Engineering|3.0|81
 *     STUDENT|261010200|Mehedi Hasan|mehedi@example.com|CSE
 *     ENROLL|CSE102|Structured Programming Lab|1.5|92
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Which file is created? Main makes students-demo.txt and deletes it
 *     again in its finally block, so the folder is unchanged afterwards.
 *     Practice option 7 makes students.txt and it STAYS. Both files go
 *     into the folder you run the program FROM (the current folder).
 *     বাংলায়: Main students-demo.txt বানিয়ে আবার মুছে ফেলে। Practice-এর
 *     অপশন ৭ students.txt বানায়, আর সেটা থেকে যায়। দুটো ফাইলই তৈরি হয়
 *     যে ফোল্ডার থেকে প্রোগ্রাম রান করছ সেখানে।
 *
 *  2. One line per record: a STUDENT line, then its ENROLL lines. Main's
 *     file has 24 lines (5 students + 19 enrolments). Credits are saved
 *     with String.valueOf(), so they are always "3.0", never "3,0".
 *     বাংলায়: প্রতিটি STUDENT লাইনের নিচে তার ENROLL লাইনগুলো থাকে; মোট
 *     5 + 19 = 24 লাইন।
 *
 *  3. save() and load() declare  throws IOException  (a checked
 *     exception). Calling save() without try/catch gives:
 *         error: unreported exception IOException; must be caught or declared to be thrown
 *     বাংলায়: ফাইলের কাজে IOException হতে পারে, তাই try/catch ছাড়া
 *     save() কল করলে কম্পাইল হয় না।
 *
 *  4. "Same object? false" in Main: load() creates NEW Student objects
 *     with the same data. == compares objects, not their contents.
 *     বাংলায়: লোড করলে একই ডেটা দিয়ে নতুন অবজেক্ট তৈরি হয়; == অবজেক্ট
 *     তুলনা করে, ভেতরের ডেটা নয়।
 */
