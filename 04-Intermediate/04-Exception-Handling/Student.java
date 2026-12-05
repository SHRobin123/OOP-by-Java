// =============================================================
// Student.java (used by Practice.java, Example 2)
// setMarks() refuses impossible marks by throwing an exception,
// so a wrong value can never be stored by accident.
// =============================================================

public class Student {

    private final String name;
    private int marks;

    public Student(String name) {
        this.name = name;
    }

    public void setMarks(int marks) {
        // Check first ("fail fast"), store only if the value is valid
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks for " + name
                    + " must be between 0 and 100, but got " + marks);
        }
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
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
 *  Practice.java uses it (Example 2), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Student একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java (Example 2) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  Student prints NOTHING. setMarks() either stores the marks or
 *  THROWS; Practice prints the result:
 *    setMarks(88)   stores 88, then Practice prints:
 *     Nusrat: 88 saved
 *    setMarks(105)  throws InvalidMarksException, Practice prints:
 *     Rejected -> Marks for Arif must be between 0 and 100, but got 105
 *    setMarks(-5)   throws InvalidMarksException, Practice prints:
 *     Rejected -> Marks for Mitu must be between 0 and 100, but got -5
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "Fail fast": setMarks() checks FIRST and stores only a valid
 *     value. For Arif and Mitu the throw stops the method before
 *     this.marks = marks, so a wrong value is never saved.
 *     বাংলায়: setMarks() আগে যাচাই করে, তারপর মান রাখে। ভুল মান হলে throw
 *     আগেই মেথড থামিয়ে দেয়, তাই ভুল মার্ক কখনো সংরক্ষণ হয় না।
 *
 *  2. InvalidMarksException is UNCHECKED, so setMarks() needs no
 *     "throws" and the compiler does not force a try/catch. But if
 *     nobody catches it, the program crashes. Without the try/catch in
 *     Practice, the output stops after "Nusrat: 88 saved" and stderr
 *     shows:
 *         Exception in thread "main" InvalidMarksException: Marks for Arif must be between 0 and 100, but got 105
 *             at Student.setMarks(Student.java:19)
 *             at Practice.main(Practice.java:60)
 *     বাংলায়: InvalidMarksException unchecked, তাই throws বা try/catch
 *     বাধ্যতামূলক নয়। কিন্তু কেউ না ধরলে প্রোগ্রাম থেমে যায়, আর stderr-এ
 *     ওপরের stack trace দেখা যায়।
 *
 *  3. The test is  marks < 0 || marks > 100, so 0 and 100 themselves
 *     are allowed.
 *     বাংলায়: শর্ত marks < 0 || marks > 100, তাই 0 আর 100 দুটোই বৈধ।
 */
