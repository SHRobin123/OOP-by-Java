// =============================================================
// Topic 01: Encapsulation (03 · Four Pillars)
// File: Course.java  (used by Practice.java, Example 4)
//
// A university course section with a fixed number of seats.
// enrolledCount is private, so nobody can enroll more students
// than there are seats.
// =============================================================

public class Course {

    // ---------- Fields (all private) ----------
    private String courseCode;
    private int maxSeats;
    private int enrolledCount;

    // ---------- Constructor ----------
    public Course(String courseCode, int maxSeats) {
        this.courseCode = courseCode;
        if (maxSeats > 0) {
            this.maxSeats = maxSeats;
        } else {
            this.maxSeats = 1;   // a course needs at least one seat
        }
        this.enrolledCount = 0;
    }

    // ---------- Getters ----------
    public String getCourseCode() {
        return courseCode;
    }

    public int getEnrolledCount() {
        return enrolledCount;
    }

    // Computed getter: calculated from other fields, not stored.
    public int getAvailableSeats() {
        return maxSeats - enrolledCount;
    }

    // ---------- Controlled changes ----------
    public void enroll(String studentName) {
        if (enrolledCount >= maxSeats) {
            System.out.println(studentName + " could not enroll: " + courseCode + " is full.");
            return;
        }
        enrolledCount = enrolledCount + 1;
        System.out.println(studentName + " enrolled in " + courseCode + ".");
    }

    public void drop(String studentName) {
        if (enrolledCount == 0) {
            System.out.println("Nobody to drop from " + courseCode + ".");
            return;
        }
        enrolledCount = enrolledCount - 1;
        System.out.println(studentName + " dropped " + courseCode + ".");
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
 *  Practice.java uses it (Example 4), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Course একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে (Example 4), তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  oop.enroll("Arif")   prints:
 *     Arif enrolled in CSE-1201.
 *  oop.enroll("Mitu")   prints:
 *     Mitu enrolled in CSE-1201.
 *  oop.enroll("Jamal")  prints:
 *     Jamal could not enroll: CSE-1201 is full.
 *  oop.drop("Arif")     prints:
 *     Arif dropped CSE-1201.
 *  oop.enroll("Jamal")  prints:
 *     Jamal enrolled in CSE-1201.
 *
 *  getCourseCode(), getEnrolledCount() and getAvailableSeats() print
 *  nothing. They return "CSE-1201", 2 and 0, and Practice prints:
 *     CSE-1201: 2 enrolled, 0 seat(s) free
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Follow enrolledCount: 0 -> 1 -> 2 -> (full, Jamal refused) -> 1
 *     -> 2. The test  enrolledCount >= maxSeats  runs BEFORE adding, so
 *     the count can never go above 2 seats.
 *     বাংলায়: enrolledCount: 0 -> 1 -> 2 -> (পূর্ণ, Jamal বাতিল) -> 1
 *     -> 2। যোগ করার আগেই >= maxSeats যাচাই হয়, তাই সিটের বেশি কখনো হয় না।
 *
 *  2. getAvailableSeats() has no field behind it. It calculates
 *     maxSeats - enrolledCount = 2 - 2 = 0 every time it is called.
 *     বাংলায়: getAvailableSeats()-এর জন্য কোনো field নেই; প্রতিবার
 *     হিসাব করে: 2 - 2 = 0।
 *
 *  3. Course only COUNTS students; it does not remember names. So
 *     oop.drop("Ghost") would also print "Ghost dropped CSE-1201."
 *     even though Ghost never enrolled (tested). Encapsulation protects
 *     the count, but a class only checks what it was written to check.
 *     বাংলায়: Course শুধু গোনে, নাম মনে রাখে না। তাই কখনো ভর্তি হয়নি
 *     এমন নামেও drop() কাজ করে। ক্লাস শুধু ততটুকুই যাচাই করে, যতটুকু
 *     তাকে লিখে দেওয়া হয়েছে।
 *
 *  4. enrolledCount is private. Writing  oop.enrolledCount = 0;  in
 *     Practice gives:
 *         error: enrolledCount has private access in Course
 *     বাংলায়: enrolledCount private, তাই Practice থেকে সরাসরি বদলাতে
 *     গেলে ওপরের error আসে।
 */
