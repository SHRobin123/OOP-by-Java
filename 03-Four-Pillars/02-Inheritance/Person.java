// =============================================================
// Topic 02: Inheritance (03 · Four Pillars)
// File: Person.java  (used by Practice.java, Examples 1, 4, 5)
//
// The top of a MULTILEVEL chain:
//   Person -> Student -> GraduateStudent
// =============================================================

public class Person {

    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("  1) Person constructor: " + name);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void introduce() {
        System.out.println("Hi, I'm " + name + ", " + age + " years old.");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Person.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Person
 *
 *  That is NOT a bug. Person is a blueprint (the TOP of the chain
 *  Person -> Student -> GraduateStudent) with no main() method.
 *  Practice.java uses it (Examples 1, 4, 5), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Person একটা ব্লুপ্রিন্ট (চেইনের সবচেয়ে ওপরের
 *  ক্লাস), এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Practice.java  runs)
 * =====================================================================
 *
 *  The constructor prints the "1)" line for EVERY Person, Student and
 *  GraduateStudent that is created:
 *       1) Person constructor: Tanvir Ahmed   (Example 1, new GraduateStudent)
 *       1) Person constructor: Mr. Kamal      (Example 5, new Person)
 *       1) Person constructor: Mim            (Example 5, new Student)
 *
 *  introduce() prints the FIRST line of grad.introduce() (reached
 *  through super.introduce() in Student):
 *     Hi, I'm Tanvir Ahmed, 25 years old.
 *
 *  getName() and getAge() print nothing. printIdCard() in Practice uses
 *  them to print:
 *     [ID CARD] Mr. Kamal, age 45
 *     [ID CARD] Mim, age 19
 *     [ID CARD] Tanvir Ahmed, age 25
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The "1)" line appears for a Student and a GraduateStudent too,
 *     and it is always the FIRST constructor line. Whatever object you
 *     create in the chain, the top class's constructor finishes first.
 *     বাংলায়: Student বা GraduateStudent বানালেও "1)" লাইন আসে, আর
 *     সেটা সবসময় প্রথমে। চেইনের যে অবজেক্টই বানাও, সবার ওপরের ক্লাসের
 *     constructor আগে শেষ হয়।
 *
 *  2. Practice never calls introduce() on a plain Person, yet its line
 *     "Hi, I'm ..." is printed: the children reach it with
 *     super.introduce().
 *     বাংলায়: Practice কখনো সাধারণ Person-এ introduce() ডাকে না, তবু
 *     "Hi, I'm ..." ছাপা হয়, কারণ child ক্লাসগুলো super.introduce() ডাকে।
 *
 *  3. name is private, so even GraduateStudent must use getName().
 *     Writing  name  there instead gives:
 *         error: name has private access in Person
 *     বাংলায়: name private, তাই নাতি-ক্লাস GraduateStudent-কেও getName()
 *     ব্যবহার করতে হয়; সরাসরি name লিখলে ওপরের error আসে।
 *
 *  4. printIdCard(Person p) accepts a Student and a GraduateStudent too,
 *     because each of them IS-A Person. It only uses Person's methods,
 *     so the ID card lines look the same for all three.
 *     বাংলায়: Student আর GraduateStudent দুজনেই Person (IS-A), তাই
 *     printIdCard() তিনজনকেই নেয়, আর তিনটা লাইন একই রকম দেখায়।
 */
