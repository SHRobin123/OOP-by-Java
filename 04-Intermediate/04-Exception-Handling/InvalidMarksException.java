// =============================================================
// InvalidMarksException.java (used by Practice.java, Example 2)
// Our own UNCHECKED exception: it extends RuntimeException, so the
// compiler does not force callers to catch it.
// =============================================================

public class InvalidMarksException extends RuntimeException {

    // Every exception class is Serializable; this version number stops
    // javac/VS Code from warning about it. You can ignore it for now.
    private static final long serialVersionUID = 1L;

    public InvalidMarksException(String message) {
        super(message);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java InvalidMarksException.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: InvalidMarksException
 *
 *  That is NOT a bug. This is an exception class with no main() method.
 *  Practice.java uses it (Example 2), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। এটা একটা exception class, এতে main() নেই।
 *  Practice.java (Example 2) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints NOTHING. It carries the message built in
 *  Student.setMarks(), and Practice's catch block prints it after
 *  "Rejected -> ":
 *     Rejected -> Marks for Arif must be between 0 and 100, but got 105
 *     Rejected -> Marks for Mitu must be between 0 and 100, but got -5
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. It extends RuntimeException, so it is UNCHECKED: the compiler
 *     does not force anyone to catch it. Compare it with
 *     InsufficientBalanceException (extends Exception, CHECKED).
 *     বাংলায়: এটা RuntimeException-কে extend করে, তাই unchecked;
 *     কম্পাইলার catch করতে বাধ্য করে না। Exception-কে extend করলে সেটা
 *     checked হতো।
 *
 *  2. If it is not caught, the stack trace starts with
 *         Exception in thread "main" InvalidMarksException: Marks for Arif ...
 *     There is no "java.lang." in front, because this class is ours
 *     (in the default package), not one of Java's own.
 *     বাংলায়: ধরা না হলে stack trace-এ এর নামের আগে "java.lang." থাকে না,
 *     কারণ এটা আমাদের নিজের ক্লাস, Java-র নিজস্ব নয়।
 *
 *  3. super(message) passes the text to RuntimeException, so
 *     e.getMessage() in Practice returns it.
 *     বাংলায়: super(message) মেসেজটা RuntimeException-এর কাছে পাঠায়, তাই
 *     Practice-এ e.getMessage() সেটাই ফেরত দেয়।
 */
