// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: Intern.java  (used by Practice.java, Example 3)
//
// A NEW kind of employee, added later. Because Employee is
// abstract, the compiler forces Intern to provide both
// calculateSalary() and getEmploymentType().
// =============================================================

public class Intern extends Employee {

    private double monthlyStipend;

    public Intern(String name, String employeeId, double monthlyStipend) {
        super(name, employeeId);
        this.monthlyStipend = monthlyStipend;
    }

    @Override
    public double calculateSalary() {
        return monthlyStipend;
    }

    @Override
    public String getEmploymentType() {
        return "Intern";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Intern.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Intern
 *
 *  That is NOT a bug. Intern is a blueprint (a CONCRETE child of
 *  Employee) with no main() method. Practice.java uses it (Example 3),
 *  so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Intern একটা ব্লুপ্রিন্ট (Employee-র child),
 *  এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  new Intern("Mim Chowdhury", "E-202", 12000): through super(...) the
 *  PARENT prints:
 *       [Employee constructor] E-202 Mim Chowdhury
 *
 *  runPayroll() uses this class's two methods and prints:
 *     Mim Chowdhury | Intern | 12000.0 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Intern is a NEW kind of employee, yet runPayroll() did not change
 *     at all. It only knows "Employee", and Intern fills in the two
 *     abstract methods.
 *     বাংলায়: Intern নতুন ধরনের কর্মী, তবু runPayroll()-এ কিছু বদলাতে
 *     হয়নি; সে শুধু Employee চেনে, আর Intern দুটো abstract মেথড লিখেছে।
 *
 *  2. 12000 was passed as an int, but monthlyStipend is a double, so it
 *     prints as "12000.0".
 *     বাংলায়: 12000 int হিসেবে পাঠানো হলেও field double, তাই 12000.0।
 *
 *  3. Forget calculateSalary() and the compiler refuses:
 *         error: Intern is not abstract and does not override abstract method calculateSalary() in Employee
 *     বাংলায়: calculateSalary() না লিখলে ওপরের error আসে; abstract মেথড
 *     লিখতে বাধ্য।
 */
