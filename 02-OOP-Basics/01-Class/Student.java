// =============================================================
// Topic 01: Class
// File: Student.java  (the MODEL class: a blueprint for students)
//
// This file has NO main method, so you don't run it by itself.
// Main.java uses it. From this folder, run:
//   java Main.java
// Java finds and compiles Student.java automatically.
// =============================================================

public class Student {

    // ---------- PART 1: Fields (attributes) ----------
    // What every student HAS. Each Student object gets its own copy.
    // (Details in 03-Attributes)
    String name;
    String id;
    String department;
    double cgpa;

    // ---------- PART 2: Constructor ----------
    // Runs once, each time a new Student is created with "new".
    // Same name as the class, and NO return type (not even void).
    // (Details in 05-Constructors)
    Student(String studentName, String studentId, String studentDepartment, double studentCgpa) {
        name = studentName;
        id = studentId;
        department = studentDepartment;
        cgpa = studentCgpa;
    }

    // ---------- PART 3: Methods ----------
    // What every student can DO. A method works with the fields of
    // the student it was called on. (Details in 04-Methods)
    void showInfo() {
        System.out.println("Name       : " + name);
        System.out.println("ID         : " + id);
        System.out.println("Department : " + department);
        System.out.println("CGPA       : " + cgpa);
    }

    void study() {
        System.out.println(name + " is studying Java OOP.");
    }

    void checkScholarship() {
        if (cgpa >= 3.75) {
            System.out.println(name + " gets a merit scholarship.");
        } else {
            System.out.println(name + " needs a CGPA of 3.75 for a scholarship.");
        }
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
 *  That is NOT a bug. Student is a blueprint: it has no main() method,
 *  and Java can only START a program from a main() method. Run one of
 *  the files that USE Student instead (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Student একটা ব্লুপ্রিন্ট (নকশা); এতে
 *  main() মেথড নেই, আর Java প্রোগ্রাম শুরু করতে পারে শুধু main() থেকে।
 *  তাই যে ফাইলগুলো Student ব্যবহার করে সেগুলো রান করো:
 *  java Main.java অথবা java Practice.java।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  robin.showInfo() prints:
 *     Name       : Sabbir Hossain Robin
 *     ID         : 261010159
 *     Department : CSE
 *     CGPA       : 3.85
 *
 *  robin.study() prints:
 *     Sabbir Hossain Robin is studying Java OOP.
 *
 *  checkScholarship() prints ONE of two lines, depending on the CGPA:
 *     Sabbir Hossain Robin gets a merit scholarship.       (cgpa 3.85)
 *     Rafi Ahmed needs a CGPA of 3.75 for a scholarship.   (cgpa 3.4)
 *
 *  The full output is at the bottom of Main.java.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. A class creates nothing by itself. It only describes what every
 *     student HAS (fields) and can DO (methods). Real students are made
 *     in Main with  new Student(...).
 *     বাংলায়: ক্লাস নিজে কিছু তৈরি করে না; শুধু বলে দেয় প্রতিটি
 *     স্টুডেন্টের কী থাকবে (ফিল্ড) আর সে কী করতে পারবে (মেথড)। আসল
 *     স্টুডেন্ট তৈরি হয় Main-এ new Student(...) দিয়ে।
 *
 *  2. The constructor has the same name as the class and NO return type.
 *     If you write "void Student(...)", it becomes an ordinary method,
 *     and  new Student("Sabbir Hossain Robin", "261010159", "CSE", 3.85)
 *     stops compiling:
 *         error: constructor Student in class Student cannot be applied to given types;
 *     বাংলায়: কনস্ট্রাক্টরের নাম ক্লাসের নামের মতোই, আর এর কোনো return
 *     type নেই (void-ও না)। সামনে void লিখলে এটা সাধারণ মেথড হয়ে যায়,
 *     তখন new Student(...) ওপরের error দেয়।
 *
 *  3. The scholarship test is  cgpa >= 3.75, so a CGPA of exactly 3.75
 *     also gets the scholarship.
 *     বাংলায়: শর্তটা >= 3.75, তাই ঠিক 3.75 পেলেও স্কলারশিপ পাবে।
 */
