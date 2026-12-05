// =============================================================
// Topic 02: Inheritance (03 · Four Pillars)
// File: Student.java  (used by Practice.java, Examples 1, 4, 5)
//
// Student IS-A Person (level 2 of the chain).
// =============================================================

public class Student extends Person {

    private String studentId;
    private String department;

    public Student(String name, int age, String studentId, String department) {
        super(name, age);                    // Person builds name and age
        this.studentId = studentId;
        this.department = department;
        System.out.println("  2) Student constructor: " + studentId);
    }

    public String getStudentId() {
        return studentId;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public void introduce() {
        super.introduce();                   // Person's line first
        System.out.println("I study " + department + " (ID " + studentId + ").");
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
 *  That is NOT a bug. Student is a blueprint (the MIDDLE of the chain
 *  Person -> Student -> GraduateStudent) with no main() method.
 *  Practice.java uses it (Examples 1, 4, 5), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Student একটা ব্লুপ্রিন্ট (চেইনের মাঝের
 *  ক্লাস), এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Practice.java  runs)
 * =====================================================================
 *
 *  Example 1, new GraduateStudent(...) runs this constructor in the
 *  middle (after Person's line, before GraduateStudent's line):
 *       2) Student constructor: M-2401
 *
 *  Example 5, new Student("Mim", 19, "261010300", "EEE")  prints:
 *       1) Person constructor: Mim          (PARENT, via super)
 *       2) Student constructor: 261010300   (THIS class)
 *
 *  grad.introduce() reaches this introduce() through super.introduce()
 *  in GraduateStudent, and it prints:
 *     Hi, I'm Tanvir Ahmed, 25 years old.   (PARENT Person, via super.introduce())
 *     I study CSE (ID M-2401).              (THIS class)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Student is BOTH a child (of Person) and a parent (of
 *     GraduateStudent). Its constructor line is always "2)", because
 *     super(name, age) makes Person's line come first.
 *     বাংলায়: Student একই সাথে child (Person-এর) আর parent
 *     (GraduateStudent-এর)। super(...) আগে Person-এর লাইন ছাপায়, তাই
 *     এর লাইন সবসময় "2)"।
 *
 *  2. introduce() calls super.introduce() FIRST and then prints its own
 *     line. That is why "Hi, I'm ..." comes before "I study ...". If the
 *     super call were written after the println, the order would flip.
 *     বাংলায়: introduce() আগে super.introduce() ডাকে, তারপর নিজের
 *     লাইন ছাপে; তাই "Hi, I'm ..." আগে আসে। ক্রম উল্টালে আউটপুটও উল্টাবে।
 *
 *  3. Practice never calls fresher.introduce(), so for Mim you only see
 *     her two constructor lines and her ID card line.
 *     বাংলায়: Practice কখনো fresher.introduce() ডাকে না, তাই Mim-এর
 *     শুধু constructor-এর দুই লাইন আর ID card লাইন দেখা যায়।
 *
 *  4. @Override protects you from typos. Misspell the method as
 *     introduse() and the compiler says:
 *         error: method does not override or implement a method from a supertype
 *     বাংলায়: @Override থাকলে বানান ভুল ধরা পড়ে; introduse() লিখলে
 *     ওপরের error আসে।
 */
