// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: PartTimeEmployee.java  (a CONCRETE child, used by Main.java)
//
// Salary = hours worked x hourly rate
// =============================================================

public class PartTimeEmployee extends Employee {

    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, String employeeId, int hoursWorked, double hourlyRate) {
        super(name, employeeId);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    @Override
    public String getEmploymentType() {
        return "Part-time (" + hoursWorked + " h x " + hourlyRate + " Tk)";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PartTimeEmployee.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PartTimeEmployee
 *
 *  That is NOT a bug. PartTimeEmployee is a blueprint (a CONCRETE child
 *  of Employee) with no main() method. Main.java and Practice.java use
 *  it, so run one of those (from this folder):
 *
 *      java Main.java
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PartTimeEmployee একটা ব্লুপ্রিন্ট (Employee-র
 *  concrete child), এতে main() নেই। Main.java বা Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (java Main.java / java Practice.java)
 * =====================================================================
 *
 *  This class has no println. Through super(...) the PARENT prints:
 *       [Employee constructor] E-102 Arif Hossain
 *
 *  Inside Employee's printPaySlip() (Main), its methods give:
 *       Type   : Part-time (80 h x 350.0 Tk)   (getEmploymentType())
 *       Salary : 28000.0 Tk                    (calculateSalary())
 *
 *  In Practice, Example 3, runPayroll() prints:
 *     Sajid Khan | Part-time (40 h x 400.0 Tk) | 16000.0 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Salary = hoursWorked x hourlyRate: 80 x 350.0 = 28000.0 and
 *     40 x 400.0 = 16000.0. An int times a double gives a double.
 *     বাংলায়: বেতন = ঘণ্টা x রেট। int আর double গুণ করলে ফল double।
 *
 *  2. In "80 h x 350.0 Tk", 80 has no ".0" because hoursWorked is an
 *     int; 350 became 350.0 because hourlyRate is a double.
 *     বাংলায়: hoursWorked int, তাই 80; hourlyRate double, তাই 350.0।
 *
 *  3. getEmploymentType() does not just return a fixed word: it builds
 *     a String from the fields, so every part-timer gets their own
 *     hours and rate in the "Type" text.
 *     বাংলায়: getEmploymentType() field দিয়ে লেখা তৈরি করে, তাই প্রত্যেক
 *     part-time কর্মীর ঘণ্টা আর রেট "Type"-এ দেখা যায়।
 */
