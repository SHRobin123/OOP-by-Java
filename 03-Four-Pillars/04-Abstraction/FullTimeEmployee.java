// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: FullTimeEmployee.java  (a CONCRETE child, used by Main.java)
//
// Salary = basic + house rent (50% of basic) + medical allowance
// =============================================================

public class FullTimeEmployee extends Employee {

    private double basicSalary;
    private double medicalAllowance = 1500;

    public FullTimeEmployee(String name, String employeeId, double basicSalary) {
        super(name, employeeId);          // the abstract parent's constructor runs first
        this.basicSalary = basicSalary;
    }

    // MUST be implemented: otherwise this class would have to be abstract too
    @Override
    public double calculateSalary() {
        double houseRent = basicSalary * 50 / 100;
        return basicSalary + houseRent + medicalAllowance;
    }

    @Override
    public String getEmploymentType() {
        return "Full-time";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java FullTimeEmployee.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: FullTimeEmployee
 *
 *  That is NOT a bug. FullTimeEmployee is a blueprint (a CONCRETE child
 *  of Employee) with no main() method. Main.java and Practice.java use
 *  it, so run one of those (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। FullTimeEmployee একটা ব্লুপ্রিন্ট (Employee-র
 *  concrete child), এতে main() নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (java Main.java / java Practice.java)
 * =====================================================================
 *
 *  This class has no println. Its constructor prints nothing itself;
 *  super(...) makes the PARENT print, for example:
 *       [Employee constructor] E-101 Sabbir Hossain Robin
 *
 *  Its two methods give the values inside Employee's printPaySlip():
 *     Pay slip for Sabbir Hossain Robin (E-101)   (PARENT, its own fields)
 *       Type   : Full-time                        (value from getEmploymentType())
 *       Salary : 61500.0 Tk                       (value from calculateSalary())
 *  and for Karim Uddin (basic 55000):
 *       Salary : 84000.0 Tk
 *
 *  In Practice, Example 3, runPayroll() prints:
 *     Tanvir Ahmed | Full-time | 54000.0 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Salary = basic + 50% house rent + 1500 medical:
 *     40000 + 20000 + 1500 = 61500.0, 55000 + 27500 + 1500 = 84000.0,
 *     35000 + 17500 + 1500 = 54000.0. The results are doubles, so they
 *     end in ".0".
 *     বাংলায়: বেতন = basic + 50% বাড়িভাড়া + 1500 চিকিৎসা ভাতা। ফলাফল
 *     double, তাই শেষে ".0"।
 *
 *  2. Only ONE constructor line appears per full-time employee, and it
 *     says "[Employee constructor]": this child's constructor has no
 *     println, it only passes name and id up with super(...).
 *     বাংলায়: প্রতি full-time কর্মীর জন্য একটাই লাইন আসে, সেটা parent-এর;
 *     এই child-এর constructor কিছু ছাপে না, শুধু super(...) ডাকে।
 *
 *  3. A concrete child MUST write every abstract method. Delete
 *     getEmploymentType() here and you get:
 *         error: FullTimeEmployee is not abstract and does not override abstract method getEmploymentType() in Employee
 *     বাংলায়: concrete child-কে সব abstract মেথড লিখতেই হবে; একটা বাদ
 *     দিলে ওপরের error আসে।
 */
