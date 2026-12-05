// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: CashPayment.java  (used by Main.java)
//
// Cash on delivery: CashPayment IS-A Payment and overrides pay().
// =============================================================

public class CashPayment extends Payment {

    public CashPayment(String customerName) {
        super(customerName);
    }

    @Override
    public void pay(double amount) {
        System.out.println("[Cash]  " + getCustomerName() + ": please keep " + amount
                + " Tk ready for the delivery person");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CashPayment.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CashPayment
 *
 *  That is NOT a bug. CashPayment is a blueprint (a CHILD of Payment)
 *  with no main() method. Main.java uses it, so run that instead (from
 *  this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CashPayment একটা ব্লুপ্রিন্ট (Payment-এর
 *  child), এতে main() নেই। Main.java এটা ব্যবহার করে, তাই
 *  java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Part 3, processPayment(payments[2], 640.0)  prints:
 *     [Cash]  Mitu: please keep 640.0 Tk ready for the delivery person
 *
 *  In Part 4, Mitu is not a BkashPayment, so Main (not this class)
 *  prints "Mitu does not need an OTP".
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The smallest child: only a constructor and pay(). A new payment
 *     type only has to override pay(); processPayment() in Main works
 *     with it without any change.
 *     বাংলায়: সবচেয়ে ছোট child: শুধু constructor আর pay()। নতুন payment
 *     type বানাতে শুধু pay() override করলেই হয়; Main-এর কোড বদলাতে হয় না।
 *
 *  2. The println is written over two source lines (with +), but it
 *     prints ONE output line. Splitting code does not split output.
 *     বাংলায়: কোডে println দুই লাইনে লেখা (+ দিয়ে জোড়া), কিন্তু আউটপুট
 *     একটাই লাইন।
 *
 *  3. An override cannot be LESS visible than the parent's method.
 *     Remove "public" from pay() here and you get:
 *         error: pay(double) in CashPayment cannot override pay(double) in Payment
 *           attempting to assign weaker access privileges; was public
 *     বাংলায়: override করা মেথডের access parent-এর চেয়ে কম হতে পারে না;
 *     public বাদ দিলে ওপরের error আসে।
 */
