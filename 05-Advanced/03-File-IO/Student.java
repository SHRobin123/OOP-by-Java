// =============================================================
// Student: a class that knows how to turn itself into ONE line
// of text (CSV) and how to be rebuilt from that line.
// (used by Main.java)
// =============================================================

public class Student {

    private String id;
    private String name;
    private double cgpa;

    public Student(String id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCgpa() {
        return cgpa;
    }

    // Object -> text, for SAVING.  Example: 261010101,Sabbir Hossain Robin,3.85
    public String toCsvLine() {
        return id + "," + name + "," + cgpa;
    }

    // Text -> object, for LOADING. The exact reverse of toCsvLine().
    // static: we don't have a Student yet; this method creates one.
    public static Student fromCsvLine(String line) {
        String[] parts = line.split(",");          // ["261010101", "Sabbir Hossain Robin", "3.85"]
        String id = parts[0];
        String name = parts[1];
        double cgpa = Double.parseDouble(parts[2]); // text "3.85" -> number 3.85
        return new Student(id, name, cgpa);
    }

    @Override
    public String toString() {
        return name + " (" + id + "), CGPA " + cgpa;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Student.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Student
 *
 *  That is NOT a bug. Student is a blueprint with no main() method.
 *  Main.java uses it (Practice.java does not), so run that instead
 *  (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Student একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Student prints NOTHING itself. Its methods return text or objects:
 *
 *  toString() gives the screen text in STEP 1 and STEP 3:
 *       Sabbir Hossain Robin (261010101), CGPA 3.85
 *       Tanvir Hasan (261010102), CGPA 3.1
 *       Farhana Akter (261010103), CGPA 3.62
 *
 *  toCsvLine() gives the line saved in students.txt. In STEP 5 you see
 *  those lines, after the "1: " number that Main adds:
 *     1: 261010101,Sabbir Hossain Robin,3.85
 *     2: 261010102,Tanvir Hasan,3.1
 *     3: 261010103,Farhana Akter,3.62
 *     4: 261010104,Rakib Hossain,2.95
 *
 *  fromCsvLine(line) prints nothing; it turns each line back into a
 *  Student object (the students listed in STEP 3).
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. toCsvLine() and fromCsvLine() are exact opposites:
 *     object -> text for SAVING, text -> object for LOADING.
 *     split(",") cuts "261010101,Sabbir Hossain Robin,3.85" into 3 parts, and
 *     Double.parseDouble("3.85") turns the text back into a number.
 *     বাংলায়: toCsvLine() অবজেক্টকে লেখায় বদলায় (সেভ করতে), আর
 *     fromCsvLine() লেখা থেকে আবার অবজেক্ট বানায় (লোড করতে)।
 *
 *  2. fromCsvLine() is static because no Student exists yet: the method
 *     CREATES one. You call it on the class: Student.fromCsvLine(line).
 *     বাংলায়: fromCsvLine() static, কারণ তখনো কোনো Student নেই; মেথডটাই
 *     নতুন Student বানায়। তাই ক্লাসের নাম দিয়ে কল করা হয়।
 *
 *  3. A broken line crashes fromCsvLine():
 *         "261010101,Sabbir Hossain Robin"       (no CGPA)
 *         java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
 *         "261010101,Sabbir Hossain Robin,abc"   (CGPA is not a number)
 *         java.lang.NumberFormatException: For input string: "abc"
 *     বাংলায়: লাইনে CGPA না থাকলে parts[2] পাওয়া যায় না, আর CGPA-র
 *     জায়গায় লেখা থাকলে সংখ্যায় রূপান্তর করা যায় না; দুই ক্ষেত্রেই
 *     exception হয়।
 *
 *  4. Tanvir's CGPA 3.10 becomes "3.1" in the FILE too, because
 *     toCsvLine() joins the double into the text, and a double does not
 *     keep zeros at the end.
 *     বাংলায়: double শেষের শূন্য রাখে না, তাই ফাইলেও 3.1 লেখা হয়।
 */
