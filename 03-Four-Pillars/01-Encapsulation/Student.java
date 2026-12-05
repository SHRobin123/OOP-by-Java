// =============================================================
// Topic 01: Encapsulation (03 · Four Pillars)
// File: Student.java  (used by Practice.java, Example 1)
//
// This is YOUR encapsulation lab class, improved:
//   - class name in PascalCase: Student (not student)
//   - ALL fields private (not only cgpa)
//   - getCgpa()/setCgpa() in camelCase, parameter named cgpa + this
//   - setCgpa() VALIDATES: a CGPA must be between 0.0 and 4.0
//   - id is read-only: it gets a getter but no setter
// =============================================================

public class Student {

    // ---------- Fields (all private) ----------
    private String name;
    private String id;       // read-only: set once in the constructor
    private double cgpa;

    // ---------- Constructor ----------
    public Student(String name, String id, double cgpa) {
        this.name = name;
        this.id = id;
        setCgpa(cgpa);       // reuse the setter, so a new object can't start with a bad CGPA
    }

    // ---------- Getters ----------
    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public double getCgpa() {
        return cgpa;
    }

    // ---------- Setters (with validation) ----------
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Invalid name. Name not changed.");
            return;
        }
        this.name = name;
    }

    public void setCgpa(double cgpa) {
        if (cgpa < 0.0 || cgpa > 4.0) {
            System.out.println("Invalid CGPA " + cgpa + " for " + name + ". It must be between 0.0 and 4.0.");
            return;          // reject: keep the old value
        }
        this.cgpa = cgpa;    // this.cgpa = the field, cgpa = the parameter
    }

    // ---------- Other behaviour ----------
    public void info() {
        System.out.println("Name: " + name + " | ID: " + id + " | CGPA: " + cgpa);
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
 *  Practice.java এটা ব্যবহার করে (Example 1), তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  new Student("Sifat", "261010159", 3.65)   prints nothing (valid CGPA)
 *  s1.info()                 prints:
 *     Name: Sifat | ID: 261010159 | CGPA: 3.65
 *  s1.setCgpa(3.80)          prints nothing (accepted)
 *  s1.setCgpa(5.20)          prints:
 *     Invalid CGPA 5.2 for Sifat. It must be between 0.0 and 4.0.
 *  s1.setName("Sifat Hasan") prints nothing (accepted)
 *  s1.info()                 prints:
 *     Name: Sifat Hasan | ID: 261010159 | CGPA: 3.8
 *  new Student("Nusrat", "261010160", -1.0)   prints:
 *     Invalid CGPA -1.0 for Nusrat. It must be between 0.0 and 4.0.
 *  s2.info()                 prints:
 *     Name: Nusrat | ID: 261010160 | CGPA: 0.0
 *
 *  s2.getId() prints nothing. It returns "261010160", and Practice
 *  prints "Read-only ID: 261010160".
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The constructor sets name BEFORE it calls setCgpa(cgpa). That is
 *     why the message says "for Nusrat". If setCgpa(cgpa) came first,
 *     name would still be null and the line would read
 *     "Invalid CGPA -1.0 for null. ..." (tested). Order matters.
 *     বাংলায়: constructor আগে name সেট করে, তারপর setCgpa() ডাকে; তাই
 *     মেসেজে "for Nusrat" আসে। ক্রম উল্টো হলে name তখনও null থাকত, আর
 *     ছাপা হতো "for null"।
 *
 *  2. A setter that prints nothing means SUCCESS. Only a rejected value
 *     prints a line, and the old value is kept (3.8 stays 3.8, and
 *     Nusrat keeps the default 0.0).
 *     বাংলায়: setter কিছু না ছাপলে বুঝবে মান গ্রহণ হয়েছে। বাতিল হলে
 *     শুধু মেসেজ ছাপে, আর আগের মানই থেকে যায়।
 *
 *  3. "this.cgpa = cgpa;" matters. If you write  cgpa = cgpa;  there is
 *     NO error, but the parameter is just copied onto itself. Then every
 *     info() line shows "CGPA: 0.0", even Sifat's 3.65 (tested).
 *     বাংলায়: this.cgpa = field, cgpa = parameter। this বাদ দিলে কোনো
 *     error আসে না, কিন্তু field কখনো বদলায় না, তাই সবার CGPA 0.0 দেখায়।
 *
 *  4. All fields are private. Writing  s1.cgpa = 5.20;  in Practice
 *     gives:
 *         error: cgpa has private access in Student
 *     id has a getter but no setter, so it is read-only.
 *     বাংলায়: সব field private, তাই s1.cgpa = 5.20 লিখলে ওপরের error
 *     আসে। id-এর getter আছে কিন্তু setter নেই, তাই এটা read-only।
 */
