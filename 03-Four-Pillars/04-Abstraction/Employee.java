// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: Employee.java  (an ABSTRACT parent class, used by Main.java)
//
// Every employee gets paid, but HOW the salary is calculated
// depends on the kind of employee. So:
//   - calculateSalary() and getEmploymentType() are ABSTRACT
//     (declared here, no body: each child MUST write them)
//   - printPaySlip() is CONCRETE (written once, used by everyone)
// You can never write "new Employee(...)": it's too general.
// =============================================================

public abstract class Employee {

    // ---------- Fields: an abstract class can have them ----------
    private String name;
    private String employeeId;

    // ---------- Constructor: an abstract class can have one too ----------
    // It runs when a CHILD object is created (through super(...)).
    public Employee(String name, String employeeId) {
        this.name = name;
        this.employeeId = employeeId;
        System.out.println("  [Employee constructor] " + employeeId + " " + name);
    }

    // ---------- Getters ----------
    public String getName() {
        return name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    // ---------- Abstract methods: WHAT must be done, not HOW ----------
    public abstract double calculateSalary();

    public abstract String getEmploymentType();

    // ---------- Concrete method: the same for every employee ----------
    // It calls the abstract methods; at runtime the CHILD's versions run.
    public void printPaySlip() {
        System.out.println("Pay slip for " + name + " (" + employeeId + ")");
        System.out.println("  Type   : " + getEmploymentType());
        System.out.println("  Salary : " + calculateSalary() + " Tk");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Employee.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Employee
 *
 *  That is NOT a bug. Employee is an ABSTRACT class with no main()
 *  method (the message is the same as for a normal class). Main.java
 *  and Practice.java use it, so run one of those (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Employee একটা abstract ক্লাস, এতে main()
 *  নেই (error মেসেজ সাধারণ ক্লাসের মতোই)। Main.java আর Practice.java
 *  এটা ব্যবহার করে, তাই সেগুলো রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (java Main.java / java Practice.java)
 * =====================================================================
 *
 *  The constructor prints a line for EVERY employee (each child calls
 *  super(...)). In Main:
 *       [Employee constructor] E-101 Sabbir Hossain Robin
 *       [Employee constructor] E-102 Arif Hossain
 *       [Employee constructor] E-103 Karim Uddin
 *  and in Practice, Example 3:
 *       [Employee constructor] E-201 Tanvir Ahmed
 *       [Employee constructor] E-202 Mim Chowdhury
 *       [Employee constructor] E-203 Sajid Khan
 *
 *  printPaySlip() (Main only) prints 3 lines per employee, for example:
 *     Pay slip for Sabbir Hossain Robin (E-101)
 *       Type   : Full-time
 *       Salary : 61500.0 Tk
 *  The first line uses this class's fields. "Full-time" and 61500.0
 *  come from the CHILD's getEmploymentType() and calculateSalary().
 *
 *  getName() prints nothing; Practice's runPayroll() uses it for lines
 *  like "Tanvir Ahmed | Full-time | 54000.0 Tk".
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. An abstract class CAN have fields, a constructor and normal
 *     methods. You just cannot create an object of it directly:
 *         error: Employee is abstract; cannot be instantiated
 *     বাংলায়: abstract ক্লাসেও field, constructor আর সাধারণ মেথড থাকতে
 *     পারে; শুধু সরাসরি অবজেক্ট বানানো যায় না (ওপরের error)।
 *
 *  2. printPaySlip() calls calculateSalary(), which has NO body here.
 *     At runtime the object is always a child, so the child's version
 *     runs. That is why one printPaySlip() prints "Full-time" for one
 *     employee and "Part-time (...)" for another.
 *     বাংলায়: printPaySlip() এমন মেথড ডাকে যার এখানে কোনো body নেই;
 *     runtime-এ অবজেক্টটা সবসময় child, তাই child-এর version চলে।
 *
 *  3. An abstract method ends with ";" and has no { }. Give it a body
 *     and you get:
 *         error: abstract methods cannot have a body
 *     বাংলায়: abstract মেথড ";" দিয়ে শেষ হয়, এর { } থাকে না; body দিলে
 *     ওপরের error আসে।
 */
