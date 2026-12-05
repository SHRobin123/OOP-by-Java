// =============================================================
// Student: a simple class whose objects we store in an ArrayList
// (used by Practice.java, Example 1)
// =============================================================

public class Student {

    // private fields: encapsulation
    private String id;
    private String name;
    private double cgpa;

    public Student(String id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCgpa() {
        return cgpa;
    }

    // toString() decides what println shows for a Student object.
    // A list prints each element using its toString().
    @Override
    public String toString() {
        return id + " | " + name + " | CGPA " + cgpa;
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
 *  Practice.java uses it (Main.java does not), so run that instead
 *  (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Student একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  Student has no println at all, so it prints NOTHING by itself.
 *  It gives back values that Practice prints:
 *
 *  toString() gives the text for  System.out.println("  " + s):
 *       261010101 | Sabbir Hossain Robin | CGPA 3.85
 *       261010102 | Tanvir Hasan | CGPA 2.75
 *       261010103 | Rakib Hossain | CGPA 1.95
 *       261010104 | Farhana Akter | CGPA 3.4
 *
 *  getName() gives the names in:
 *     Topper      : Sabbir Hossain Robin
 *     On probation, removed: Rakib Hossain
 *
 *  getCgpa() gives the numbers used to find the topper, the average
 *  (2.9875) and the students on probation (below 2.0).
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. toString() RETURNS text; it does not print. println calls it
 *     automatically when you print a Student, or a list of Students.
 *     Delete toString() and the same println shows something like
 *         Student@6cd24612
 *     (class name + @ + a hex number that means nothing to you).
 *     বাংলায়: toString() শুধু লেখাটা ফেরত দেয়, নিজে ছাপে না।
 *     println নিজেই এটা কল করে। toString() না থাকলে Student@6cd24612
 *     জাতীয় অর্থহীন লেখা ছাপা হয়।
 *
 *  2. The fields are private, so Practice cannot read  s.cgpa  directly;
 *     it must call s.getCgpa(). Writing s.cgpa in Practice gives:
 *         error: cgpa has private access in Student
 *     বাংলায়: ফিল্ডগুলো private, তাই বাইরের ক্লাস s.cgpa লিখতে পারে
 *     না; getter (s.getCgpa()) দিয়ে পড়তে হয়। নাহলে ওপরের error আসে।
 *
 *  3. Farhana's CGPA is created as 3.40 but prints as "3.4": a double
 *     does not keep zeros at the end.
 *     বাংলায়: double শেষের শূন্য রাখে না, তাই 3.40 ছাপা হয় 3.4।
 */
