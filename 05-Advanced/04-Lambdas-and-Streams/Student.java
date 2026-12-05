// =============================================================
// Student: used by Practice.java (Example 2: top students)
// =============================================================

public class Student {

    private String name;
    private String department;
    private double cgpa;

    public Student(String name, String department, double cgpa) {
        this.name = name;
        this.department = department;
        this.cgpa = cgpa;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getCgpa() {
        return cgpa;
    }

    @Override
    public String toString() {
        return name + " (" + department + ", " + cgpa + ")";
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
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Student একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  Student prints NOTHING itself. toString() returns
 *  "name (department, cgpa)", used for the top 3:
 *       Rakib Hossain (BBA, 3.92)
 *       Sabbir Hossain Robin (CSE, 3.92)
 *       Mehedi Hasan (EEE, 3.88)
 *
 *  The getters feed the streams:
 *  getName() for the name lists:
 *     CSE students (A-Z) : [Farhana Akter, Sabbir Hossain Robin, Sadia Islam]
 *     EEE students       : Tanvir Hasan, Mehedi Hasan
 *  getCgpa() for sorting, the average and the checks:
 *     CSE average CGPA   : 3.62
 *     Dean's list (3.75+): 4
 *     Anyone with 4.00?  : false
 *     Everyone above 3.0?: true
 *  getDepartment() for the CSE and EEE filters.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "Sabbir Hossain Robin (CSE, 3.92)" is toString() at work: println calls
 *     it automatically when Practice prints  "  " + s.
 *     বাংলায়: Practice যখন "  " + s ছাপে, তখন println নিজেই toString()
 *     কল করে।
 *
 *  2. Comparator.comparingDouble(Student::getCgpa) compares students by
 *     the number getCgpa() returns. The getter is what makes sorting by
 *     CGPA possible, because the field itself is private.
 *     বাংলায়: getCgpa() যে সংখ্যা দেয়, Comparator সেটা দিয়েই তুলনা করে।
 *     ফিল্ড private, তাই getter ছাড়া উপায় নেই।
 *
 *  3. This Student is a different class from the Student in other
 *     folders (it has a department and no id). Each topic folder has its
 *     own version, so do not mix files between folders.
 *     বাংলায়: এই Student অন্য ফোল্ডারের Student থেকে আলাদা (এতে
 *     department আছে, id নেই)। এক ফোল্ডারের ফাইল আরেক ফোল্ডারে মিশিয়ো না।
 */
