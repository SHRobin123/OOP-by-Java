// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// Example: a company payroll
//          Employee (abstract) -> FullTimeEmployee, PartTimeEmployee
//
// Files used: Main.java (this file) + Employee.java,
//             FullTimeEmployee.java, PartTimeEmployee.java
//
// How to run (from this folder):
//   java Main.java
// Java 22+ compiles the other .java files automatically.
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: You CANNOT create an object of an abstract class
        // Employee e = new Employee("Rahim", "E-000");   // error: Employee is abstract; cannot be instantiated

        // STEP 2: Create CONCRETE employees
        // Watch: the abstract class's constructor still runs (through super).
        System.out.println("=== Hiring ===");
        FullTimeEmployee robin = new FullTimeEmployee("Sabbir Hossain Robin", "E-101", 40000);
        PartTimeEmployee arif = new PartTimeEmployee("Arif Hossain", "E-102", 80, 350);

        // STEP 3: An abstract class is still a TYPE
        // You can't create an Employee, but an Employee variable or array
        // can hold any concrete child (upcasting, as in Polymorphism).
        Employee[] staff = {
            robin,
            arif,
            new FullTimeEmployee("Karim Uddin", "E-103", 55000)
        };

        // STEP 4: The payroll loop only knows "Employee"
        // It doesn't know (or care) how each salary is calculated:
        // those details are hidden inside the child classes.
        System.out.println();
        System.out.println("=== Monthly Payroll ===");
        double totalPayroll = 0;
        for (int i = 0; i < staff.length; i++) {
            staff[i].printPaySlip();                       // concrete method from Employee
            totalPayroll = totalPayroll + staff[i].calculateSalary();   // abstract method: child's version runs
        }

        // STEP 5: Summary
        System.out.println();
        System.out.println("=== Summary ===");
        System.out.println("Employees     : " + staff.length);
        System.out.println("Total payroll : " + totalPayroll + " Tk");
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === Hiring ===
 *       [Employee constructor] E-101 Sabbir Hossain Robin
 *       [Employee constructor] E-102 Arif Hossain
 *       [Employee constructor] E-103 Karim Uddin
 *
 *     === Monthly Payroll ===
 *     Pay slip for Sabbir Hossain Robin (E-101)
 *       Type   : Full-time
 *       Salary : 61500.0 Tk
 *     Pay slip for Arif Hossain (E-102)
 *       Type   : Part-time (80 h x 350.0 Tk)
 *       Salary : 28000.0 Tk
 *     Pay slip for Karim Uddin (E-103)
 *       Type   : Full-time
 *       Salary : 84000.0 Tk
 *
 *     === Summary ===
 *     Employees     : 3
 *     Total payroll : 173500.0 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Only Main.java has main(). Employee (abstract), FullTimeEmployee
 *     and PartTimeEmployee are blueprints; "java Main.java" compiles
 *     them for you.
 *     বাংলায়: শুধু Main.java-তে main() আছে; Employee (abstract) আর বাকি
 *     দুটো ক্লাস ব্লুপ্রিন্ট, "java Main.java" সেগুলোও কম্পাইল করে।
 *
 *  2. The [Employee constructor] lines come from the ABSTRACT class.
 *     You can never write new Employee(...), but its constructor still
 *     runs for every child object, through super(...). The children's
 *     own constructors print nothing.
 *     বাংলায়: [Employee constructor] লাইনগুলো abstract ক্লাস থেকে আসে।
 *     new Employee(...) লেখা যায় না, তবু প্রতিটি child অবজেক্ট বানানোর
 *     সময় super(...) দিয়ে এর constructor চলে।
 *
 *  3. There are THREE constructor lines under "=== Hiring ===", although
 *     only two employees are created there. The third one (Karim, E-103)
 *     is created inside the staff array, which is built before the
 *     payroll heading is printed.
 *     বাংলায়: "Hiring"-এর নিচে ৩টা লাইন, যদিও সেখানে মাত্র ২ জন তৈরি
 *     হয়। তৃতীয়জন (Karim) তৈরি হয় staff array বানানোর সময়, payroll
 *     শিরোনাম ছাপার আগেই।
 *
 *  4. printPaySlip() is written ONCE, in Employee. Its first line uses
 *     Employee's own fields. "Type" and "Salary" call the abstract
 *     methods, so each CHILD's version runs: "Full-time" vs
 *     "Part-time (...)", and a different salary formula.
 *     বাংলায়: printPaySlip() Employee-তে একবারই লেখা। Type আর Salary
 *     abstract মেথড ডাকে, তাই প্রতিটি child-এর নিজের version চলে।
 *
 *  5. The maths. Full-time = basic + 50% house rent + 1500:
 *     40000 + 20000 + 1500 = 61500.0 and 55000 + 27500 + 1500 = 84000.0.
 *     Part-time = 80 x 350.0 = 28000.0. Total = 173500.0. In
 *     "80 h x 350.0 Tk", 80 is an int and 350.0 is a double.
 *     বাংলায়: Full-time = basic + 50% বাড়িভাড়া + 1500; Part-time = ঘণ্টা x
 *     রেট। মোট 173500.0। hoursWorked int (80), hourlyRate double (350.0)।
 *
 *  6. Un-comment STEP 1 and the program does not compile:
 *         error: Employee is abstract; cannot be instantiated
 *     বাংলায়: STEP 1-এর লাইনটা চালু করলে ওপরের error আসে: abstract
 *     ক্লাসের অবজেক্ট বানানো যায় না।
 */
