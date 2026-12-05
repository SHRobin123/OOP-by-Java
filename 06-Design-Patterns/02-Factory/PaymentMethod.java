// =============================================================
// PaymentMethod: product interface for Practice.java (Example 1).
// =============================================================

public interface PaymentMethod {

    void pay(double amount);
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PaymentMethod.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PaymentMethod
 *
 *  That is NOT a bug. (Java says "class" even for an interface.)
 *  PaymentMethod has no main() method. Practice.java uses it
 *  (Example 1), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PaymentMethod একটা interface, এতে main()
 *  নেই (error-এ "class" লেখা থাকলেও)। Practice.java (Example 1) এটা
 *  ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  An interface prints NOTHING: pay() has no body here. It is a
 *  contract: "every payment method must have pay(double amount)".
 *  The line  method.pay(amounts[i])  in Practice's loop runs the pay()
 *  of the real object, and those classes print:
 *     bKash : paid 1250.00 Tk + fee 18.75 Tk (OTP sent to your phone)
 *     Card  : paid 4999.00 Tk + fee 99.98 Tk (3-D Secure check passed)
 *     Nagad : paid 780.00 Tk + fee 7.80 Tk (PIN confirmed)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. You cannot create an interface:  new PaymentMethod()  gives
 *         error: PaymentMethod is abstract; cannot be instantiated
 *     বাংলায়: interface-এর অবজেক্ট বানানো যায় না; new PaymentMethod()
 *     লিখলে ওপরের error আসে।
 *
 *  2. Because the factory returns the type PaymentMethod, the checkout
 *     loop never depends on BkashPayment, CardPayment or NagadPayment.
 *     A new method (say, Rocket) needs a new class and one new case in
 *     PaymentFactory, but no change in the loop.
 *     বাংলায়: factory PaymentMethod টাইপ ফেরত দেয়, তাই লুপ আসল ক্লাস
 *     চেনে না। নতুন পেমেন্ট মেথড যোগ করতে নতুন ক্লাস আর factory-তে একটা
 *     case লাগবে, লুপ বদলাতে হবে না।
 */
