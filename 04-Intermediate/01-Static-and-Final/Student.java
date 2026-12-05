// =============================================================
// Student.java (used by Practice.java, Example 1)
// A static counter generates a unique, final ID for every student.
// =============================================================

public class Student {

    // Constant: the same for every student, can never change
    public static final String UNIVERSITY_NAME = "Dhaka Science University";

    // Shared by ALL students: how many have registered so far
    private static int totalStudents = 0;

    // Each student's own data
    private final String studentId;   // final: an ID never changes after registration
    private String name;              // can change (e.g., a spelling correction)
    private String department;

    public Student(String name, String department) {
        totalStudents++;                          // 1 for the first student, 2 for the next…
        this.studentId = "STU-" + totalStudents;  // build the ID from the shared counter
        this.name = name;
        this.department = department;
    }

    public void printInfo() {
        System.out.println(studentId + " | " + name + " | " + department);
    }

    // Static method: answers a question about the whole CLASS
    public static int getTotalStudents() {
        return totalStudents;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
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
 *  Practice.java uses it (Example 1), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Student একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java (Example 1) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  s1.printInfo(), s2.printInfo(), s3.printInfo() print:
 *     STU-1 | Sabbir Hossain Robin | CSE
 *     STU-2 | Arif Hossain | EEE
 *     STU-3 | Mitu Akter | CSE
 *
 *  The other methods print nothing. getTotalStudents() returns 3;
 *  after setName(...), getStudentId() returns "STU-2" and getName()
 *  returns "Arif Hossain Khan". Practice prints those in the lines
 *  "Total students: 3" and "After correction: STU-2 is Arif Hossain
 *  Khan". "University: Dhaka Science University" also comes from
 *  Practice, using the constant Student.UNIVERSITY_NAME.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The IDs STU-1, STU-2, STU-3 come from the STATIC counter
 *     totalStudents. The constructor first adds 1, THEN builds the ID,
 *     so the first student gets 1. If the counter were NOT static, each
 *     student would have its own counter, and all three would be STU-1.
 *     বাংলায়: STU-1, STU-2, STU-3 এসেছে static কাউন্টার থেকে।
 *     কনস্ট্রাক্টর আগে 1 বাড়ায়, তারপর ID বানায়। কাউন্টার static না হলে
 *     প্রত্যেকের আলাদা কাউন্টার থাকত, আর তিনজনই হতো STU-1।
 *
 *  2. studentId is final, so there is no setter for it. Writing
 *     this.studentId = "X";  inside setName() gives:
 *         error: cannot assign a value to final variable studentId
 *     name is NOT final, so setName() can correct it. That is why the
 *     name changed but the ID stayed STU-2.
 *     বাংলায়: studentId final, তাই এর setter নেই; বদলাতে গেলে ওপরের
 *     error আসে। name final নয়, তাই setName() দিয়ে নাম ঠিক করা গেছে,
 *     কিন্তু ID সেই STU-2-ই আছে।
 *
 *  3. "STU-" + totalStudents joins a String and an int, and the result
 *     is a String ("STU-1").
 *     বাংলায়: String-এর সাথে int যোগ (+) করলে ফলাফল String হয়, যেমন
 *     "STU-1"।
 */
