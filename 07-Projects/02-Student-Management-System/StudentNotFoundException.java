// =============================================================
// Project 02 · Student Management System
// StudentNotFoundException.java: thrown when no student has the given ID
// =============================================================

// extends Exception (not RuntimeException) = a CHECKED exception:
// the compiler forces every caller to catch it or declare "throws".
public class StudentNotFoundException extends Exception {

    // Exceptions are Serializable; this version number only keeps the
    // compiler's -Xlint check quiet. You can ignore it for now.
    private static final long serialVersionUID = 1L;

    private final String studentId;   // the ID that was searched for

    public StudentNotFoundException(String studentId) {
        super("No student found with ID " + studentId + ".");   // the message for getMessage()
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java StudentNotFoundException.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: StudentNotFoundException
 *
 *  That is NOT a bug. This is an exception class with no main().
 *  StudentManager.findById() throws it; Main.java and Practice.java
 *  catch it. Run one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। এটা একটা exception ক্লাস, এতে main() নেই।
 *  Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces
 * =====================================================================
 *
 *  It prints NOTHING itself. The constructor builds the message, and the
 *  catch block prints e.getMessage() after "[ERROR] ".
 *
 *  java Main.java, section 10, findById("261099999"):
 *     [ERROR] No student found with ID 261099999.
 *  java Practice.java, option 4 with an unknown ID (you type 4 and
 *  261099999):
 *     Choose an option: 4
 *     Student ID: 261099999
 *     [ERROR] No student found with ID 261099999.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The message comes from  super("No student found with ID " +
 *     studentId + ".")  in the constructor; getMessage() returns it.
 *     বাংলায়: message তৈরি হয় constructor-এর super(...) দিয়ে, আর
 *     getMessage() সেটাই ফেরত দেয়।
 *
 *  2. It extends Exception, so it is CHECKED. Calling findById()
 *     without try/catch gives:
 *         error: unreported exception StudentNotFoundException; must be caught or declared to be thrown
 *     বাংলায়: এটা checked exception, তাই try/catch ছাড়া findById() কল
 *     করলে কম্পাইল হয় না।
 */
