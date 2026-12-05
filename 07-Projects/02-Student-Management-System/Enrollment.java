// =============================================================
// Project 02 · Student Management System
// Enrollment.java: one student taking one course, with the marks they got
// =============================================================

public class Enrollment {

    private final Course course;   // which course (never changes)
    private int marks;             // can change after a re-check, so not final

    public Enrollment(Course course, int marks) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null.");
        }
        GradeScale.checkMarks(marks);   // 0..100, otherwise an exception
        this.course = course;
        this.marks = marks;
    }

    public Course getCourse() {
        return course;
    }

    public int getMarks() {
        return marks;
    }

    // Validation in the setter: wrong marks never get stored
    public void setMarks(int marks) {
        GradeScale.checkMarks(marks);
        this.marks = marks;
    }

    // The grade is NOT stored: it is worked out from the marks every time,
    // so it can never be out of date after setMarks().
    public String getGradeLetter() {
        return GradeScale.letterFor(marks);
    }

    public double getGradePoint() {
        return GradeScale.pointFor(marks);
    }

    public boolean isPassed() {
        return GradeScale.isPass(marks);
    }

    @Override
    public String toString() {
        // one transcript row, e.g.  CSE101  Structured Programming   3.0     85  A+  4.00
        return String.format("%-6s  %-28s  %4.1f  %5d  %-2s  %4.2f",
                course.getCode(), course.getTitle(), course.getCredits(),
                marks, getGradeLetter(), getGradePoint());
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Enrollment.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Enrollment
 *
 *  That is NOT a bug. Enrollment is a blueprint with no main().
 *  Practice.java uses it directly (option 3), and Main.java uses it
 *  through Student.enroll() and the transcript. Run one of them:
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Enrollment একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Enrollment prints NOTHING itself. Its toString() gives one
 *  transcript row; Student.getTranscript() collects them, and Main
 *  prints Nusrat's rows (section 5):
 *     CSE101  Structured Programming         3.0     85  A+  4.00
 *     CSE102  Structured Programming Lab     1.5     92  A+  4.00
 *     MAT101  Differential Calculus          3.0     78  A   3.75
 *     PHY101  Physics I                      3.0     74  A-  3.50
 *  java Practice.java, option 3: getGradeLetter() gives "A+" and
 *  getGradePoint() gives 4.0 in this line:
 *     [OK] Mehedi Hasan enrolled in CSE102: 92 marks = A+ (4.00). New CGPA: 4.00
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Row format: "%4.1f" prints the credits with ONE decimal (3.0) and
 *     "%4.2f" prints the grade point with TWO (4.00). "%-2s" pads "A" to
 *     "A " so the last column lines up.
 *     বাংলায়: "%4.1f" এক দশমিক (3.0), "%4.2f" দুই দশমিক (4.00) দেখায়;
 *     "%-2s" এক অক্ষরের গ্রেডের পরে স্পেস দিয়ে কলাম সোজা রাখে।
 *
 *  2. The grade is NOT stored. It is worked out from the marks every
 *     time, so after setMarks() (Rahim's PHY101: 38 -> 41) the grade
 *     changes from F to D by itself.
 *     বাংলায়: গ্রেড জমা রাখা হয় না, প্রতিবার নম্বর থেকে বের করা হয়; তাই
 *     নম্বর বদলালে গ্রেডও নিজে থেকে বদলায়।
 *
 *  3. marks is an int.  new Enrollment(c, 85.5)  gives:
 *         error: incompatible types: possible lossy conversion from double to int
 *     বাংলায়: marks একটা int, তাই 85.5-এর মতো দশমিক সংখ্যা দেওয়া যায় না।
 */
