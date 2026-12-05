// =============================================================
// Topic 04: Conditions
// Example: a student result processor
//          (using the UGC uniform grading scale used by universities in Bangladesh)
//
// How to run (from this folder):
//   javac Main.java    -> compiles Main.java into Main.class
//   java Main          -> runs the program
// Or in one step:
//   java Main.java
// =============================================================

public class Main {

    public static void main(String[] args) {

        // Student data (in a real app this would come from a database or the keyboard)
        String studentName = "Sabbir Hossain Robin";
        String department = "CSE";
        int marks = 76;
        int attendance = 85;            // percentage

        System.out.println("=== Result: " + studentName + " ===");
        System.out.println("Marks       : " + marks);
        System.out.println("Attendance  : " + attendance + "%");

        // STEP 1: if: run a block ONLY when the condition is true
        if (attendance >= 75) {
            System.out.println("Exam        : allowed to sit for the final exam");
        }
        // If attendance were below 75, the block would be skipped and nothing printed.

        // STEP 2: if-else: choose ONE of TWO paths
        if (marks >= 40) {
            System.out.println("Status      : PASSED");
        } else {
            System.out.println("Status      : FAILED");
        }

        // STEP 3: else-if ladder: choose ONE of MANY paths.
        // Java checks from the top and stops at the FIRST true condition,
        // so the highest grade must be checked first.
        String letterGrade;
        double gradePoint;

        if (marks >= 80) {
            letterGrade = "A+";
            gradePoint = 4.00;
        } else if (marks >= 75) {
            letterGrade = "A";
            gradePoint = 3.75;
        } else if (marks >= 70) {
            letterGrade = "A-";
            gradePoint = 3.50;
        } else if (marks >= 65) {
            letterGrade = "B+";
            gradePoint = 3.25;
        } else if (marks >= 60) {
            letterGrade = "B";
            gradePoint = 3.00;
        } else if (marks >= 55) {
            letterGrade = "B-";
            gradePoint = 2.75;
        } else if (marks >= 50) {
            letterGrade = "C+";
            gradePoint = 2.50;
        } else if (marks >= 45) {
            letterGrade = "C";
            gradePoint = 2.25;
        } else if (marks >= 40) {
            letterGrade = "D";
            gradePoint = 2.00;
        } else {
            letterGrade = "F";              // the final else catches everything else
            gradePoint = 0.00;
        }
        System.out.println("Grade       : " + letterGrade + " (" + gradePoint + ")");

        // STEP 4: nested if: a decision INSIDE another decision
        if (marks >= 40) {
            if (gradePoint >= 3.75) {
                System.out.println("Scholarship : eligible for a merit scholarship");
            } else {
                System.out.println("Scholarship : not this semester");
            }
        } else {
            System.out.println("Scholarship : not possible after failing");
        }

        // STEP 5: combining conditions with && || !
        boolean deansList = gradePoint >= 3.75 && attendance >= 80;    // BOTH must be true
        boolean needsAdvising = gradePoint < 2.50 || attendance < 60;  // ONE is enough

        if (deansList) {
            System.out.println("Dean's list : yes");
        } else {
            System.out.println("Dean's list : no");
        }

        if (!needsAdvising) {                                          // ! flips the value
            System.out.println("Advising    : not needed");
        } else {
            System.out.println("Advising    : please meet your advisor");
        }

        // STEP 6: classic switch with break.
        // Cases with no code and no break "fall through" to the next case,
        // which lets several grades share one remark.
        String remark;
        switch (letterGrade) {
            case "A+":
            case "A":
            case "A-":
                remark = "Excellent";
                break;                      // stop here, jump out of the switch
            case "B+":
            case "B":
            case "B-":
                remark = "Good";
                break;
            case "C+":
            case "C":
            case "D":
                remark = "Satisfactory";
                break;
            default:                        // any other value (here: "F")
                remark = "Needs improvement";
        }
        System.out.println("Remark      : " + remark);

        // STEP 7: enhanced switch with ->  (no break needed, and it can produce a value)
        String departmentName = switch (department) {
            case "CSE" -> "Computer Science and Engineering";
            case "EEE" -> "Electrical and Electronic Engineering";
            case "BBA" -> "Business Administration";
            default -> "Unknown department";
        };
        System.out.println("Department  : " + departmentName);

        // STEP 8: comparing Strings: use .equals(), NOT ==
        if (department.equals("CSE")) {
            System.out.println("Lab         : programming lab this semester");
        }
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === Result: Sabbir Hossain Robin ===
 *     Marks       : 76
 *     Attendance  : 85%
 *     Exam        : allowed to sit for the final exam
 *     Status      : PASSED
 *     Grade       : A (3.75)
 *     Scholarship : eligible for a merit scholarship
 *     Dean's list : yes
 *     Advising    : not needed
 *     Remark      : Excellent
 *     Department  : Computer Science and Engineering
 *     Lab         : programming lab this semester
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Marks 76 gives "A (3.75)". The else-if ladder checks from the TOP
 *     and stops at the FIRST true test: 76 >= 80 is false, 76 >= 75 is
 *     true, so it stops there. 76 >= 70 is also true, but it is never
 *     checked. If the ladder started with >= 40, a 76 would get D.
 *     বাংলায়: else-if ladder ওপর থেকে দেখে আর প্রথম যে শর্ত true হয়
 *     সেখানেই থামে। 76 >= 80 false, 76 >= 75 true, তাই A। 76 >= 70-ও true,
 *     কিন্তু সেটা আর দেখাই হয় না। উল্টো ক্রমে (>= 40 আগে) লিখলে 76 পেত D।
 *
 *  2. The grade point prints as 3.75. For 85 marks the line would be
 *     "Grade       : A+ (4.0)", not 4.00, and 3.50 would print as 3.5,
 *     because a double does not keep zeros at the end.
 *     বাংলায়: double শেষের শূন্য রাখে না, তাই 85 নম্বর হলে আসত A+ (4.0),
 *     4.00 নয়।
 *
 *  3. Each line comes from one branch. The "Exam" line is there because
 *     85 >= 75. A plain if has no else, so with attendance below 75 that
 *     line would simply be missing. Scholarship: the outer if (76 >= 40)
 *     is true, then the inner if (3.75 >= 3.75) is true. >= means exactly
 *     3.75 also counts.
 *     বাংলায়: প্রতিটা লাইন একটা শাখা থেকে আসে। শুধু if-এর কোনো else নেই,
 *     তাই উপস্থিতি 75-এর কম হলে "Exam" লাইনটা আসতই না। >= মানে
 *     "সমান বা বেশি", তাই ঠিক 3.75-ও স্কলারশিপ পায়।
 *
 *  4. "Dean's list : yes": 3.75 >= 3.75 AND 85 >= 80, both true,
 *     so && gives true. "Advising    : not needed": needsAdvising is
 *     3.75 < 2.50 OR 85 < 60, both false, so it is false. ! flips it to
 *     true, so the first branch runs.
 *     বাংলায়: && এ দুটো শর্তই true, তাই Dean's list yes। needsAdvising-এর
 *     দুটো অংশই false, তাই false; ! উল্টে true করে, ফলে "not needed" ছাপা
 *     হয়।
 *
 *  5. "Remark      : Excellent": letterGrade is "A". case "A": has no
 *     code, so it falls through to the code under case "A-", and break
 *     stops it there. The "Department" line comes from the enhanced switch
 *     with ->, which needs no break. A switch that produces a value must
 *     cover every possible value; delete the default line and javac says:
 *         error: the switch expression does not cover all possible input values
 *     বাংলায়: case "A"-তে কোনো কোড নেই, তাই নিচের case "A-"-এর কোডে চলে
 *     যায় (fall-through), আর break সেখানে থামায়। -> দেওয়া enhanced
 *     switch-এ break লাগে না। কিন্তু মান ফেরত দেওয়া switch-কে সব সম্ভাব্য
 *     মান ধরতে হয়; default মুছে দিলে ওপরের error আসে।
 *
 *  6. Why the final else matters: letterGrade and gradePoint get a value
 *     in EVERY branch only because of the final else. Remove it, and javac
 *     stops at the "Grade" println with:
 *         error: variable letterGrade might not have been initialized
 *     বাংলায়: শেষের else থাকার কারণেই সব পথে letterGrade আর gradePoint
 *     মান পায়। এটা মুছে দিলে ওপরের error আসে, কারণ তখন কোনো পথে
 *     ভেরিয়েবলের মান না-ও থাকতে পারে।
 */
