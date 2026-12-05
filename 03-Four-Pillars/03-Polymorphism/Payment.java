// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: Payment.java  (the PARENT class, used by Main.java)
//
// Every payment can pay(). HOW it pays depends on the child:
// CardPayment, BkashPayment and CashPayment each override pay().
// =============================================================

public class Payment {

    private String customerName;

    public Payment(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }

    // The general version. Each child class replaces (overrides) it.
    public void pay(double amount) {
        System.out.println(customerName + " paid " + amount + " Tk.");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Payment.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Payment
 *
 *  That is NOT a bug. Payment is a blueprint (the PARENT of CardPayment,
 *  BkashPayment and CashPayment) with no main() method. Main.java uses
 *  it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Payment একটা ব্লুপ্রিন্ট (তিনটা payment
 *  ক্লাসের parent), এতে main() নেই। Main.java এটা ব্যবহার করে, তাই
 *  java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  pay() here prints NOTHING in this program. Every object in Main is a
 *  CardPayment, BkashPayment or CashPayment, and each of them replaces
 *  (overrides) pay(). So no line looks like "<name> paid <amount> Tk."
 *
 *  getCustomerName() prints nothing; it returns the name. The children
 *  use it inside their pay() lines, and Main uses it in Parts 4 and 5:
 *     Nusrat does not need an OTP
 *     Karim uses bKash:
 *     Mitu does not need an OTP
 *     Card on file for Nusrat: ****1234
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Payment's own pay() never runs here, because Java picks the
 *     method from the OBJECT, not from the variable type. Only a plain
 *     Payment object would use it: new Payment("Rahim").pay(2000)
 *     prints "Rahim paid 2000.0 Tk." (tested).
 *     বাংলায়: এখানে Payment-এর নিজের pay() কখনো চলে না, কারণ মেথড বাছাই
 *     হয় অবজেক্ট দেখে, variable-এর type দেখে নয়। শুধু সাধারণ Payment
 *     অবজেক্ট বানালে এটা চলত।
 *
 *  2. Payment is the TYPE of the array (Payment[] payments) and of the
 *     parameter in processPayment(Payment p, ...). That is what lets ONE
 *     method handle all three kinds of payment.
 *     বাংলায়: array আর processPayment()-এর parameter-এর type হলো
 *     Payment, তাই একটা মেথডই তিন রকম payment সামলাতে পারে।
 *
 *  3. customerName is private, so the children call getCustomerName()
 *     to print the name.
 *     বাংলায়: customerName private, তাই child ক্লাসগুলো নাম ছাপতে
 *     getCustomerName() ব্যবহার করে।
 *
 *  4. A Payment variable only knows Payment's methods. Calling
 *     payment.getLastFourDigits()  gives:
 *         error: cannot find symbol
 *           symbol:   method getLastFourDigits()
 *           location: variable payment of type Payment
 *     বাংলায়: Payment variable শুধু Payment-এর মেথডগুলো চেনে; child-এর
 *     মেথড ডাকলে ওপরের error আসে।
 */
