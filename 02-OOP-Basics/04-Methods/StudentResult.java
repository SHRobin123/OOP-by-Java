// =============================================================
// Topic 04: Methods
// Model class: StudentResult (used by Practice.java, Example 2)
//
// Shows methods that RETURN different types (int, double,
// String, boolean) and methods that call each other in a chain.
// =============================================================

public class StudentResult {

    // ---------- Attributes ----------
    String name;
    String studentId;
    int programmingMarks;   // out of 100
    int mathMarks;          // out of 100
    int englishMarks;       // out of 100

    // ---------- Methods ----------

    // Returns an int
    int getTotal() {
        return programmingMarks + mathMarks + englishMarks;
    }

    // Returns a double. Calls getTotal() instead of adding the marks again.
    // We divide by 3.0 (not 3) so Java keeps the decimal part.
    double getAverage() {
        return getTotal() / 3.0;
    }

    // Returns a String. Calls getAverage(). (A simplified grading scale.)
    String getGrade() {
        double average = getAverage();
        if (average >= 80) {
            return "A+";
        } else if (average >= 70) {
            return "A";
        } else if (average >= 60) {
            return "B";
        } else if (average >= 50) {
            return "C";
        } else if (average >= 40) {
            return "D";
        } else {
            return "F";
        }
    }

    // Returns a boolean: a yes/no answer.
    boolean hasPassed() {
        return getAverage() >= 40;
    }

    // A void method that uses ALL the returning methods above.
    void printReport() {
        System.out.println("Student : " + name + " (" + studentId + ")");
        System.out.println("Total   : " + getTotal() + " / 300");
        System.out.println("Average : " + getAverage());
        System.out.println("Grade   : " + getGrade());
        if (hasPassed()) {
            System.out.println("Result  : PASSED");
        } else {
            System.out.println("Result  : FAILED");
        }
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java StudentResult.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: StudentResult
 *
 *  That is NOT a bug. StudentResult is a blueprint with no main()
 *  method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। StudentResult একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  nafisa.printReport()  prints:
 *     Student : Nafisa Akter (261010171)
 *     Total   : 255 / 300
 *     Average : 85.0
 *     Grade   : A+
 *     Result  : PASSED
 *  tanvir.printReport()  prints:
 *     Student : Tanvir Hasan (261010172)
 *     Total   : 117 / 300
 *     Average : 39.0
 *     Grade   : F
 *     Result  : FAILED
 *
 *  getTotal(), getAverage(), getGrade() and hasPassed() print NOTHING:
 *  they return an int, a double, a String and a boolean. The "---"
 *  line and "Nafisa Akter has the higher average." are printed by
 *  Practice.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. A chain of calls: printReport() calls getGrade(), which calls
 *     getAverage(), which calls getTotal(). Each method does one job
 *     and reuses the others.
 *     বাংলায়: একটা মেথড আরেকটাকে কল করে: printReport() থেকে getGrade(),
 *     সেখান থেকে getAverage(), সেখান থেকে getTotal()।
 *
 *  2. Total is an int, so it prints "255". Average is a double, so it
 *     prints "85.0", with ".0".
 *     বাংলায়: Total int, তাই "255"; Average double, তাই "85.0"।
 *
 *  3. getAverage() divides by 3.0, not 3. Here both totals divide
 *     exactly, so you can't see the difference. With a total of 256,
 *     256 / 3 gives 85 (int division drops the decimals), but
 *     256 / 3.0 gives 85.33333333333333.
 *     বাংলায়: এখানে দুজনের মোটই 3 দিয়ে পুরো ভাগ যায়, তাই পার্থক্য
 *     দেখা যায় না। কিন্তু মোট 256 হলে 256 / 3 দেয় 85 (দশমিক বাদ),
 *     আর 256 / 3.0 দেয় 85.33333333333333।
 *
 *  4. Tanvir's average 39.0 is below 40, so getGrade() reaches the
 *     last else ("F") and hasPassed() returns false. An average of
 *     exactly 40.0 would give "D" and PASSED, because both tests use
 *     >= 40.
 *     বাংলায়: Tanvir-এর গড় 39.0, 40-এর নিচে, তাই F আর FAILED। ঠিক
 *     40.0 হলে D আর PASSED হতো, কারণ শর্ত >= 40।
 */
