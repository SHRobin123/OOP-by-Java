// =============================================================
// Topic 04: Abstraction (more practice examples)
//
// Files used: Practice.java (this file) + Notification.java,
//             EmailNotification.java, SmsNotification.java,
//             PushNotification.java, Loan.java, HomeLoan.java,
//             PersonalLoan.java, Intern.java (+ Employee.java,
//             FullTimeEmployee.java, PartTimeEmployee.java),
//             Shareable.java, BlogPost.java, Product.java
//
// How to run (from this folder):
//   java Practice.java
// =============================================================

public class Practice {

    public static void main(String[] args) {

        // ---------- Example 1: Notifications (social media / apps) ----------
        // Notification is abstract: we only ever create the concrete channels.
        System.out.println("=== Example 1: Notifications ===");
        Notification[] outbox = {
            new EmailNotification("nusrat@example.com", "Order shipped", "Your order #5521 is on the way."),
            new SmsNotification("01700-000002", "Your OTP is 4821. Do not share it."),
            new PushNotification("rafi_bd", "FriendBook", "Mim liked your photo.")
        };
        for (int i = 0; i < outbox.length; i++) {
            outbox[i].sendWithLog();     // concrete method -> calls the child's send()
        }
        // Notification n = new Notification("x", "y");   // error: Notification is abstract; cannot be instantiated
        System.out.println();

        // ---------- Example 2: Bank loans ----------
        // Loan's constructor and maths are shared; only the rate differs.
        System.out.println("=== Example 2: Bank Loans ===");
        Loan home = new HomeLoan("Kamal Hossain", 2000000, 10);
        Loan personal = new PersonalLoan("Sumaiya Akter", 200000, 2);
        home.printSummary();
        personal.printSummary();
        System.out.println();

        // ---------- Example 3: Adding a new employee type ----------
        // Intern is brand new, but runPayroll() works with it unchanged.
        System.out.println("=== Example 3: A New Kind of Employee ===");
        Employee[] team = {
            new FullTimeEmployee("Tanvir Ahmed", "E-201", 35000),
            new Intern("Mim Chowdhury", "E-202", 12000),
            new PartTimeEmployee("Sajid Khan", "E-203", 40, 400)
        };
        System.out.println();
        runPayroll(team);
        System.out.println();

        // ---------- Example 4: A first look at an interface ----------
        // BlogPost and Product share NO parent class, but both can be shared.
        System.out.println("=== Example 4: Interface Shareable ===");
        Shareable[] things = {
            new BlogPost("10 Java tips for beginners", "Sadia"),
            new Product("Wireless Earbuds", 2200)
        };
        for (int i = 0; i < things.length; i++) {
            things[i].share("Facebook");
        }
        Shareable s = new Product("Smart Watch", 4500);   // an interface type can hold any implementing object
        s.share("WhatsApp");
        // Shareable x = new Shareable();   // error: Shareable is abstract; cannot be instantiated
        System.out.println();

        // ---------- Example 5: You already use abstraction every day ----------
        // You call these methods without knowing (or needing to know)
        // the code inside them. That's abstraction too.
        System.out.println("=== Example 5: Abstraction You Already Use ===");
        System.out.println("Math.sqrt(144)               = " + Math.sqrt(144));
        System.out.println("\"bangladesh\".toUpperCase()   = " + "bangladesh".toUpperCase());
        System.out.println("\"Dhaka\".length()             = " + "Dhaka".length());
        System.out.println("String.format(\"%.2f\", 2.0/3) = " + String.format("%.2f", 2.0 / 3));
    }

    // Written once for "Employee". Works for FullTimeEmployee,
    // PartTimeEmployee, Intern, and any employee type added in future.
    public static void runPayroll(Employee[] staff) {
        double total = 0;
        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i].getName() + " | " + staff[i].getEmploymentType()
                    + " | " + staff[i].calculateSalary() + " Tk");
            total = total + staff[i].calculateSalary();
        }
        System.out.println("Total: " + total + " Tk");
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Practice.java)
 * =====================================================================
 *
 *     === Example 1: Notifications ===
 *     [Email] To: nusrat@example.com | Subject: Order shipped
 *             Your order #5521 is on the way.
 *        (log) delivered to nusrat@example.com
 *     [SMS]   To: 01700-000002 | Your OTP is 4821. Do not share it. (34 chars)
 *        (log) delivered to 01700-000002
 *     [Push]  FriendBook -> @rafi_bd: Mim liked your photo.
 *        (log) delivered to rafi_bd
 *
 *     === Example 2: Bank Loans ===
 *     Home loan for Kamal Hossain
 *       Amount     : 2000000.00 Tk for 10 years at 9.0%
 *       Interest   : 1800000.00 Tk
 *       Per month  : 31666.67 Tk
 *     Personal loan for Sumaiya Akter
 *       Amount     : 200000.00 Tk for 2 years at 12.0%
 *       Interest   : 48000.00 Tk
 *       Per month  : 10333.33 Tk
 *
 *     === Example 3: A New Kind of Employee ===
 *       [Employee constructor] E-201 Tanvir Ahmed
 *       [Employee constructor] E-202 Mim Chowdhury
 *       [Employee constructor] E-203 Sajid Khan
 *
 *     Tanvir Ahmed | Full-time | 54000.0 Tk
 *     Mim Chowdhury | Intern | 12000.0 Tk
 *     Sajid Khan | Part-time (40 h x 400.0 Tk) | 16000.0 Tk
 *     Total: 82000.0 Tk
 *
 *     === Example 4: Interface Shareable ===
 *     Shared blog post "10 Java tips for beginners" by Sadia on Facebook
 *     Shared product "Wireless Earbuds" (2200.0 Tk) on Facebook
 *     Shared product "Smart Watch" (4500.0 Tk) on WhatsApp
 *
 *     === Example 5: Abstraction You Already Use ===
 *     Math.sqrt(144)               = 12.0
 *     "bangladesh".toUpperCase()   = BANGLADESH
 *     "Dhaka".length()             = 5
 *     String.format("%.2f", 2.0/3) = 0.67
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Practice.java uses almost every class in this folder
 *     (notifications, loans, employees, Shareable, BlogPost, Product).
 *     None of them has main(), so you run Practice.java (or Main.java).
 *     বাংলায়: Practice.java এই ফোল্ডারের প্রায় সব ক্লাস ব্যবহার করে;
 *     কোনোটাতে main() নেই, তাই রান করতে হবে Practice.java (বা Main.java)।
 *
 *  2. Example 1: each notification first prints its own line(s) from
 *     the CHILD's send(), then the shared "   (log) ..." line from
 *     Notification's sendWithLog(). Only the email prints two lines.
 *     The SMS has 34 characters, counting spaces and dots.
 *     বাংলায়: প্রতিটি নোটিফিকেশনে আগে child-এর send() নিজের লাইন ছাপে,
 *     তারপর parent-এর sendWithLog() "(log)" লাইন ছাপে।
 *
 *  3. Example 2: all 8 loan lines come from Loan's printSummary(); the
 *     children only give the loan name and rate. "%.2f" rounds:
 *     31666.666... -> 31666.67 and 10333.333... -> 10333.33. The rate is
 *     not formatted, so it prints as "9.0%".
 *     বাংলায়: লোনের ৮টা লাইনই Loan-এর printSummary() ছাপে; child শুধু
 *     নাম আর হার দেয়। "%.2f" দুই দশমিকে round করে।
 *
 *  4. Example 3: all three [Employee constructor] lines come FIRST,
 *     because the whole array is built before runPayroll() runs. Then
 *     the blank line, then the payroll. Total = 54000.0 + 12000.0 +
 *     16000.0 = 82000.0. Intern is new, but runPayroll() did not change.
 *     বাংলায়: পুরো array আগে তৈরি হয়, তাই ৩টা constructor লাইন আগে
 *     আসে, তারপর payroll। মোট 82000.0। নতুন Intern-এর জন্যও
 *     runPayroll() বদলাতে হয়নি।
 *
 *  5. Example 4: BlogPost and Product share no parent class, but both
 *     implement Shareable, so one Shareable[] loop calls share() on
 *     both. Prices print as 2200.0 and 4500.0 (double fields).
 *     বাংলায়: BlogPost আর Product-এর কোনো common parent নেই, তবু দুজনেই
 *     Shareable, তাই একই লুপে share() ডাকা যায়।
 *
 *  6. Example 5: Math.sqrt() returns a double, so you see 12.0, not 12.
 *     length() returns an int: 5. "%.2f" rounds 2.0 / 3 = 0.666... to
 *     0.67. The quote marks around "bangladesh" come from  \"  inside
 *     the String.
 *     বাংলায়: Math.sqrt() double ফেরত দেয়, তাই 12.0; length() int, তাই
 *     5; "%.2f" 0.666...-কে 0.67 বানায়। কোট চিহ্ন আসে \" থেকে।
 */
