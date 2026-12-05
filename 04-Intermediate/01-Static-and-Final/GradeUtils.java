// =============================================================
// GradeUtils.java (used by Practice.java, Example 2)
// A UTILITY class: only static methods and constants.
// It is final (nobody can extend it) and its constructor is
// private (nobody can create an object of it), just like
// Java's own Math class.
// =============================================================

public final class GradeUtils {

    public static final double PASS_MARK = 40.0;

    // private constructor: "new GradeUtils()" is not allowed anywhere else
    private GradeUtils() {
    }

    // Each method needs only its parameter, so it can be static.
    public static String toLetterGrade(double marks) {
        if (marks >= 80) {
            return "A+";
        } else if (marks >= 70) {
            return "A";
        } else if (marks >= 60) {
            return "A-";
        } else if (marks >= 50) {
            return "B";
        } else if (marks >= PASS_MARK) {
            return "C";
        } else {
            return "F";
        }
    }

    public static double toGradePoint(double marks) {
        if (marks >= 80) {
            return 4.0;
        } else if (marks >= 70) {
            return 3.75;
        } else if (marks >= 60) {
            return 3.5;
        } else if (marks >= 50) {
            return 3.0;
        } else if (marks >= PASS_MARK) {
            return 2.0;
        } else {
            return 0.0;
        }
    }

    public static boolean isPass(double marks) {
        return marks >= PASS_MARK;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java GradeUtils.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: GradeUtils
 *
 *  That is NOT a bug. GradeUtils is a utility class with no main()
 *  method. Practice.java uses it (Example 2), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। GradeUtils একটা utility class, এতে main()
 *  নেই। Practice.java (Example 2) এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  GradeUtils prints NOTHING. Every method RETURNS a value, and
 *  Practice joins those values into these lines:
 *     Marks 85.0 -> Grade A+, GPA 4.0, Passed: true
 *     Marks 72.5 -> Grade A, GPA 3.75, Passed: true
 *     Marks 38.0 -> Grade F, GPA 0.0, Passed: false
 *     Pass mark is 40.0
 *
 *  For 85.0: toLetterGrade() returns "A+", toGradePoint() returns 4.0,
 *  isPass() returns true. "Pass mark is 40.0" uses the constant
 *  GradeUtils.PASS_MARK.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. A utility class is used ONLY through its class name:
 *     GradeUtils.toLetterGrade(85.0). The private constructor stops
 *     anyone from making an object. new GradeUtils() gives:
 *         error: GradeUtils() has private access in GradeUtils
 *     And because the class is final,  class X extends GradeUtils  gives:
 *         error: cannot inherit from final GradeUtils
 *     বাংলায়: utility class শুধু ক্লাসের নাম দিয়ে ব্যবহার হয়। private
 *     কনস্ট্রাক্টরের কারণে new GradeUtils() লিখলে error আসে, আর ক্লাসটা
 *     final হওয়ায় একে extend করাও যায় না।
 *
 *  2. The if / else if chain is checked from top to bottom and STOPS at
 *     the first true test. 72.5 fails ">= 80" but passes ">= 70", so it
 *     gets "A" and 3.75. If ">= PASS_MARK" were written first, every
 *     passing student would get "C".
 *     বাংলায়: if / else if ওপর থেকে নিচে পরীক্ষা হয়, প্রথম যে শর্ত সত্য
 *     সেখানেই থামে। 72.5 ">= 80" পার হয় না, কিন্তু ">= 70" পার হয়, তাই
 *     "A" পায়। শর্তের ক্রম উল্টালে ভুল গ্রেড আসবে।
 *
 *  3. 38.0 is below PASS_MARK (40.0), so it gets "F", 0.0 and false.
 *     The test is >=, so exactly 40.0 would pass with "C".
 *     4.0 prints as "4.0" (not "4") because the return type is double.
 *     বাংলায়: 38.0 পাস মার্ক 40.0-এর কম, তাই F। শর্ত >=, তাই ঠিক 40.0
 *     পেলে পাস (C)। return type double, তাই 4 না দেখিয়ে 4.0 দেখায়।
 */
