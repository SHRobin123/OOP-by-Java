// =============================================================
// Topic 05: Constructors
// Model class: Student (used by Main.java)
//
// Three overloaded constructors, chained together with this(...).
// The println lines inside the constructors are only there so you
// can SEE which constructor runs, and in what order.
//
// This file has no main method, so you don't run it directly.
// Run Main.java instead: Java compiles this file automatically.
// =============================================================

public class Student {

    // ---------- Attributes ----------
    String name;
    String studentId;
    String department;
    double cgpa;

    // ---------- Constructors ----------
    // Same name as the class, and NO return type (not even void).

    // CONSTRUCTOR 1: parameterized, 4 parameters. It sets every field.
    // The other two constructors end up here.
    Student(String name, String studentId, String department, double cgpa) {
        this.name = name;                 // this.name = the FIELD, name = the PARAMETER
        this.studentId = studentId;
        this.department = department;
        this.cgpa = cgpa;
        System.out.println("  [4-parameter constructor] all fields set for " + name);
    }

    // CONSTRUCTOR 2: a new admission. Most of our students are in CSE,
    // and nobody has a CGPA before their first semester ends.
    Student(String name, String studentId) {
        this(name, studentId, "CSE", 0.0);           // chaining: call CONSTRUCTOR 1 (first line!)
        System.out.println("  [2-parameter constructor] department and CGPA got starting values");
    }

    // CONSTRUCTOR 3: no-arg. An empty placeholder record.
    Student() {
        this("Unknown", "000000000");                // chaining: call CONSTRUCTOR 2
        System.out.println("  [no-arg constructor] placeholder record created");
    }

    // ---------- Methods ----------

    // Validation: a CGPA must be between 0.0 and 4.0
    void updateCgpa(double newCgpa) {
        if (newCgpa >= 0.0 && newCgpa <= 4.0) {
            cgpa = newCgpa;               // no name clash here, so "this." is not needed
            System.out.println(name + "'s CGPA is now " + cgpa);
        } else {
            System.out.println("Refused: " + newCgpa + " is not a valid CGPA (0.0 to 4.0).");
        }
    }

    void showInfo() {
        System.out.println("Name       : " + name);
        System.out.println("ID         : " + studentId);
        System.out.println("Department : " + department);
        System.out.println("CGPA       : " + cgpa);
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
 *  That is NOT a bug. Student is the model class (a blueprint): it has
 *  no main() method, and Java can only START a program from main().
 *  Main.java is the Main class that uses it, so run that instead (from
 *  this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Student একটা model class (নকশা); এতে main()
 *  নেই, আর Java প্রোগ্রাম শুরু করতে পারে শুধু main() থেকে। তাই
 *  java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  new Student("Sabbir Hossain Robin", "261010159", "EEE", 3.85)  prints:
 *       [4-parameter constructor] all fields set for Sabbir Hossain Robin
 *
 *  new Student("Rahim Uddin", "261010160")  prints:
 *       [4-parameter constructor] all fields set for Rahim Uddin
 *       [2-parameter constructor] department and CGPA got starting values
 *
 *  new Student()  prints:
 *       [4-parameter constructor] all fields set for Unknown
 *       [2-parameter constructor] department and CGPA got starting values
 *       [no-arg constructor] placeholder record created
 *
 *  rahim.showInfo()  (right after creation) prints:
 *     Name       : Rahim Uddin
 *     ID         : 261010160
 *     Department : CSE
 *     CGPA       : 0.0
 *
 *  rahim.updateCgpa(3.40)  prints:
 *     Rahim Uddin's CGPA is now 3.4
 *  rahim.updateCgpa(4.50)  prints:
 *     Refused: 4.5 is not a valid CGPA (0.0 to 4.0).
 *
 *  The full output is at the bottom of Main.java.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. CONSTRUCTOR RULES: same name as the class, NO return type (not
 *     even void), and it runs automatically, once, at every "new".
 *     Three constructors with different parameter lists = constructor
 *     overloading.
 *     বাংলায়: কনস্ট্রাক্টরের নাম ক্লাসের নামের মতোই, কোনো return type
 *     নেই (void-ও না), আর প্রতিটি new-এ একবার নিজে থেকে চলে। আলাদা
 *     parameter list-এর তিনটা কনস্ট্রাক্টর = constructor overloading।
 *
 *  2. this(...) calls ANOTHER constructor of the same class. The called
 *     constructor finishes FIRST, then the rest of the caller runs.
 *     That is why new Student() prints the 4-parameter line first and
 *     its own "[no-arg constructor]" line last.
 *     বাংলায়: this(...) একই ক্লাসের আরেকটা কনস্ট্রাক্টর ডাকে। ডাকা
 *     কনস্ট্রাক্টর আগে শেষ হয়, তারপর বাকি অংশ চলে। তাই new Student()-এ
 *     আগে 4-parameter-এর লাইন, আর সবশেষে "[no-arg constructor]" আসে।
 *
 *  3. Write this(...) as the FIRST statement: that is the rule your
 *     textbook and exams use, and it was strict up to Java 24. Java 25
 *     allows simple statements before it: with JDK 25, moving the
 *     2-parameter println() ABOVE this(...) compiles and prints the
 *     2-parameter line before the 4-parameter one. Compiled for Java 21
 *     (javac --release 21), the same code fails with:
 *         Student.java:38: error: flexible constructors is not supported in -source 21
 *     বাংলায়: this(...) প্রথম লাইনে লেখো; বই আর পরীক্ষায় এটাই নিয়ম।
 *     Java 25-এ এর আগে কিছু সাধারণ লাইন লেখা যায়, কিন্তু পুরোনো Java-তে
 *     সেটা error দেয়। তাই পরীক্ষায় সবসময় this(...) আগে লিখবে।
 *
 *  4. In the 4-parameter constructor, the println uses name (the
 *     PARAMETER), which has the same value as this.name. In
 *     updateCgpa() there is no name clash, so plain cgpa means the
 *     field and "this." is not needed.
 *     বাংলায়: 4-parameter কনস্ট্রাক্টরের println-এ name মানে parameter,
 *     যার মান this.name-এর সমান। updateCgpa()-তে নামের সংঘর্ষ নেই, তাই
 *     শুধু cgpa লিখলেই ফিল্ড বোঝায়।
 */
