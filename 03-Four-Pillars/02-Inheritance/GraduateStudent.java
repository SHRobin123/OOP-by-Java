// =============================================================
// Topic 02: Inheritance (03 · Four Pillars)
// File: GraduateStudent.java  (used by Practice.java, Examples 1, 4, 5)
//
// GraduateStudent IS-A Student, and therefore IS-A Person too
// (level 3 of the chain). It inherits from BOTH levels above.
// =============================================================

public class GraduateStudent extends Student {

    private String thesisTopic;
    private String supervisor;

    public GraduateStudent(String name, int age, String studentId, String department,
                           String thesisTopic, String supervisor) {
        super(name, age, studentId, department);   // Student (which calls Person) first
        this.thesisTopic = thesisTopic;
        this.supervisor = supervisor;
        System.out.println("  3) GraduateStudent constructor: " + thesisTopic);
    }

    @Override
    public void introduce() {
        super.introduce();                   // Student's version (which calls Person's)
        System.out.println("My thesis is on " + thesisTopic + ", supervised by " + supervisor + ".");
        // name is private in Person, so even here we must use getName():
        System.out.println("(" + getName() + " is a graduate student.)");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java GraduateStudent.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: GraduateStudent
 *
 *  That is NOT a bug. GraduateStudent is a blueprint (the BOTTOM of the
 *  chain Person -> Student -> GraduateStudent) with no main() method.
 *  Practice.java uses it (Examples 1, 4, 5), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। GraduateStudent একটা ব্লুপ্রিন্ট (চেইনের
 *  সবচেয়ে নিচের ক্লাস), এতে main() নেই। Practice.java এটা ব্যবহার করে,
 *  তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Practice.java  runs)
 * =====================================================================
 *
 *  Example 1, new GraduateStudent(...)  prints THREE lines:
 *       1) Person constructor: Tanvir Ahmed                         (Person)
 *       2) Student constructor: M-2401                              (Student)
 *       3) GraduateStudent constructor: Bangla speech recognition   (THIS class)
 *
 *  grad.introduce()  prints FOUR lines:
 *     Hi, I'm Tanvir Ahmed, 25 years old.   (Person)
 *     I study CSE (ID M-2401).              (Student)
 *  and then the two lines written in THIS class:
 *     My thesis is on Bangla speech recognition, supervised by Dr. Farzana Rahman.
 *     (Tanvir Ahmed is a graduate student.)
 *
 *  In Example 4 Practice asks grad for its class and parents
 *  (getClass().getSuperclass()), and prints:
 *     GraduateStudent
 *       extends Student
 *         extends Person
 *           extends Object
 *
 *  In Example 5, printIdCard(grad) prints:
 *     [ID CARD] Tanvir Ahmed, age 25
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. You call only ONE constructor (GraduateStudent's), but THREE run,
 *     top to bottom. Each super(...) goes one level up before the rest
 *     of its own constructor runs, so the lines come out 1), 2), 3).
 *     বাংলায়: তুমি একটাই constructor ডাকো, কিন্তু চলে তিনটা, ওপর থেকে
 *     নিচে। প্রতিটি super(...) আগে এক ধাপ ওপরে যায়, তাই ক্রম 1), 2), 3)।
 *
 *  2. introduce() works the same way: each level calls super.introduce()
 *     first, so the oldest parent's line (Person) comes out first and
 *     this class's lines come last.
 *     বাংলায়: introduce()-ও একইভাবে চলে: প্রত্যেক ধাপ আগে
 *     super.introduce() ডাকে, তাই Person-এর লাইন সবার আগে, আর এই
 *     ক্লাসের লাইন সবার শেষে।
 *
 *  3. name lives in Person and is private, so even this grandchild
 *     must use getName(). Writing  name  in the last println gives:
 *         error: name has private access in Person
 *     বাংলায়: name Person-এ private, তাই নাতি-ক্লাসকেও getName()
 *     ব্যবহার করতে হয়; সরাসরি name লিখলে ওপরের error আসে।
 *
 *  4. Example 5 prints NO constructor lines for grad. The object was
 *     made once, in Example 1; Example 5 only uses it again.
 *     বাংলায়: Example 5-এ grad-এর জন্য কোনো constructor লাইন আসে না,
 *     কারণ অবজেক্টটা Example 1-এই একবার তৈরি হয়েছিল।
 */
