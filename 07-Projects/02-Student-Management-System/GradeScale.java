// =============================================================
// Project 02 · Student Management System
// GradeScale.java: turns marks into a letter grade and a grade point
//                  (UGC Bangladesh uniform grading system, 4.00 scale)
// =============================================================

// final class + private constructor = a "utility class":
// nobody can extend it or create objects of it; we only call its static methods.
public final class GradeScale {

    public static final int MAX_MARKS = 100;
    public static final int PASS_MARK = 40;

    // The three arrays are read together: index 0 = 80+ marks -> "A+" -> 4.00, and so on.
    // They are private so nobody outside can change the scale.
    private static final int[] MIN_MARKS = {80, 75, 70, 65, 60, 55, 50, 45, 40, 0};
    private static final String[] LETTERS = {"A+", "A", "A-", "B+", "B", "B-", "C+", "C", "D", "F"};
    private static final double[] POINTS = {4.00, 3.75, 3.50, 3.25, 3.00, 2.75, 2.50, 2.25, 2.00, 0.00};

    private GradeScale() {
        // no objects: everything here is static
    }

    // Throws an exception if the marks are outside 0..100
    public static void checkMarks(int marks) {
        if (marks < 0 || marks > MAX_MARKS) {
            throw new IllegalArgumentException("Marks must be between 0 and " + MAX_MARKS + ", got " + marks + ".");
        }
    }

    // 85 -> "A+", 72 -> "A-", 39 -> "F"
    public static String letterFor(int marks) {
        return LETTERS[indexFor(marks)];
    }

    // 85 -> 4.00, 72 -> 3.50, 39 -> 0.00
    public static double pointFor(int marks) {
        return POINTS[indexFor(marks)];
    }

    public static boolean isPass(int marks) {
        checkMarks(marks);
        return marks >= PASS_MARK;
    }

    // Finds the first row whose minimum the marks reach (rows go from highest to lowest)
    private static int indexFor(int marks) {
        checkMarks(marks);
        for (int i = 0; i < MIN_MARKS.length; i++) {
            if (marks >= MIN_MARKS[i]) {
                return i;
            }
        }
        return MIN_MARKS.length - 1;   // never reached: the last minimum is 0
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java GradeScale.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: GradeScale
 *
 *  That is NOT a bug. GradeScale is a utility class with no main().
 *  Main.java uses it directly (section 1); Practice.java uses it
 *  through Enrollment (every grade letter). Run one of them:
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। GradeScale একটা utility ক্লাস, এতে main()
 *  নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  GradeScale prints NOTHING itself. letterFor() and pointFor() return
 *  values, and Main prints them with printf (section 1):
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
 *  checkMarks(105) throws (through Enrollment.setMarks), section 10:
 *     [ERROR] Marks must be between 0 and 100, got 105.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. indexFor() walks MIN_MARKS from the top {80, 75, 70, ..., 0} and
 *     stops at the FIRST minimum the marks reach. 77 is not >= 80 but is
 *     >= 75, so index 1: "A", 3.75. 39 is below 40, so it ends at "F".
 *     বাংলায়: indexFor() ওপর থেকে নিচে খোঁজে আর প্রথম যে সীমা ছুঁতে পারে
 *     সেখানে থামে: 77 >= 75, তাই "A"; 39 < 40, তাই "F"।
 *
 *  2. pointFor() returns a double such as 4.0. It shows as "4.00" only
 *     because Main uses "%.2f"; println would show "4.0".
 *     বাংলায়: pointFor() 4.0 ফেরত দেয়; "%.2f" ব্যবহার করায় "4.00" দেখায়।
 *
 *  3. It is a utility class: the constructor is private, so
 *     new GradeScale()  gives:
 *         error: GradeScale() has private access in GradeScale
 *     Call the methods on the class instead: GradeScale.letterFor(85).
 *     বাংলায়: constructor private, তাই অবজেক্ট বানানো যায় না; ক্লাসের নাম
 *     দিয়েই static মেথড কল করো।
 */
