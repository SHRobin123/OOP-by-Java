// =============================================================
// Project 02 · Student Management System
// Course.java: one course offered by the university (e.g. CSE101)
// =============================================================

public class Course {

    // A typical theory course is 3.0 credits, a lab is 1.5. Nothing is above 4.0.
    public static final double MAX_CREDITS = 4.0;

    // final: a course's code, title and credits never change after it is created
    private final String code;
    private final String title;
    private final double credits;

    public Course(String code, String title, double credits) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Course code cannot be empty.");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Course title cannot be empty.");
        }
        if (credits <= 0 || credits > MAX_CREDITS) {
            throw new IllegalArgumentException("Credits must be more than 0 and at most " + MAX_CREDITS + ".");
        }
        // "cse 101" and "CSE101" should mean the same course
        this.code = code.trim().toUpperCase().replace(" ", "");
        this.title = title.trim();
        this.credits = credits;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getCredits() {
        return credits;
    }

    @Override
    public String toString() {
        return code + "  " + title + " (" + credits + " cr)";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Course.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Course
 *
 *  That is NOT a bug. Course is a blueprint with no main() method.
 *  Main.java (section 2) and Practice.java (option 3) use it, so run
 *  one of them instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Course একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Course prints NOTHING itself. Its toString() gives one line, and
 *  Main prints all five courses (section 2):
 *     CSE101  Structured Programming (3.0 cr)
 *     CSE102  Structured Programming Lab (1.5 cr)
 *     MAT101  Differential Calculus (3.0 cr)
 *     PHY101  Physics I (3.0 cr)
 *     EEE101  Basic Electrical Engineering (3.0 cr)
 *  Practice prints the same lines with 3 spaces in front (option 3):
 *        CSE102  Structured Programming Lab (1.5 cr)
 *  getCode(), getTitle() and getCredits() also fill the transcript rows.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Main creates the lab course as "cse 102", but it prints as CSE102:
 *     the constructor trims, upper-cases and removes the spaces.
 *     বাংলায়: "cse 102" লিখলেও CSE102 ছাপা হয়, কারণ constructor স্পেস
 *     সরিয়ে বড় হাতের অক্ষরে বদলে নেয়।
 *
 *  2. toString() joins the credits with +, not printf, so the double
 *     prints in its normal form: 3.0 and 1.5.
 *     বাংলায়: এখানে printf নয়, + দিয়ে জোড়া, তাই double স্বাভাবিকভাবে
 *     3.0 আর 1.5 দেখায়।
 *
 *  3. The fields are private final. Writing  c.credits = 4.0;  from
 *     another class gives:
 *         error: credits has private access in Course
 *     বাংলায়: ফিল্ডগুলো private final; বাইরে থেকে বদলানো যায় না।
 */
