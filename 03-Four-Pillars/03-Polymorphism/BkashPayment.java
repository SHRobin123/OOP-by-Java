// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: BkashPayment.java  (used by Main.java)
//
// BkashPayment IS-A Payment. It overrides pay() and adds
// a method of its own: sendOtp().
// =============================================================

public class BkashPayment extends Payment {

    private String phoneNumber;

    public BkashPayment(String customerName, String phoneNumber) {
        super(customerName);
        this.phoneNumber = phoneNumber;
    }

    // Only BkashPayment has this method
    public void sendOtp() {
        System.out.println("        OTP sent to " + phoneNumber);
    }

    @Override
    public void pay(double amount) {
        System.out.println("[bKash] " + getCustomerName() + ": " + amount + " Tk sent from " + phoneNumber);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java BkashPayment.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: BkashPayment
 *
 *  That is NOT a bug. BkashPayment is a blueprint (a CHILD of Payment)
 *  with no main() method. Main.java uses it, so run that instead (from
 *  this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। BkashPayment একটা ব্লুপ্রিন্ট (Payment-এর
 *  child), এতে main() নেই। Main.java এটা ব্যবহার করে, তাই
 *  java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Part 3, processPayment(payments[1], 850.0)  prints:
 *     [bKash] Karim: 850.0 Tk sent from 01700-000001
 *
 *  Part 4, after the downcast, bkash.sendOtp()  prints:
 *             OTP sent to 01700-000001
 *  (the line above it, "Karim uses bKash:", is printed by Main.)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. sendOtp() exists only in this class. A Payment variable cannot
 *     call it, so Main first checks  p instanceof BkashPayment  and then
 *     casts DOWN:  BkashPayment bkash = (BkashPayment) p;
 *     বাংলায়: sendOtp() শুধু এই ক্লাসে আছে। তাই Main আগে instanceof
 *     দিয়ে যাচাই করে, তারপর downcast করে মেথডটা ডাকে।
 *
 *  2. The OTP line starts with 8 spaces inside the String, so it sits
 *     under "Karim uses bKash:" like a sub-point.
 *     বাংলায়: OTP লাইনের শুরুতে String-এর ভেতরেই ৮টা স্পেস আছে, তাই
 *     এটা ওপরের লাইনের নিচে ভেতরে সরে বসে।
 *
 *  3. Casting this object to the WRONG child compiles, but crashes when
 *     it runs:  (CardPayment) payments[1]  throws
 *         java.lang.ClassCastException: class BkashPayment cannot be cast to class CardPayment
 *     That is why the instanceof check comes first.
 *     বাংলায়: একে ভুল child-এ cast করলে কম্পাইল হয়, কিন্তু রান করার সময়
 *     ClassCastException আসে। তাই আগে instanceof দিয়ে যাচাই করা হয়।
 */
