// =============================================================
// NagadPayment: concrete product (Practice.java, Example 1).
// =============================================================

public class NagadPayment implements PaymentMethod {

    private static final double FEE_RATE = 0.01;    // 1%

    @Override
    public void pay(double amount) {
        double fee = amount * FEE_RATE;
        System.out.println("Nagad : paid " + String.format("%.2f", amount)
                + " Tk + fee " + String.format("%.2f", fee) + " Tk (PIN confirmed)");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java NagadPayment.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: NagadPayment
 *
 *  That is NOT a bug. NagadPayment has no main() method. Practice.java
 *  gets it from PaymentFactory (Example 1), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। NagadPayment-এ main() নেই। Practice.java
 *  (Example 1) PaymentFactory থেকে এটা পায়, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  pay(780.0)  (customer chose "Nagad")  prints:
 *     Nagad : paid 780.00 Tk + fee 7.80 Tk (PIN confirmed)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. fee = 780.0 x 0.01 = 7.8 (1%). As a plain double it would print
 *     as "7.8"; %.2f adds the second decimal: "7.80".
 *     বাংলায়: ফি = 780 x 0.01 = 7.8। সাধারণভাবে ছাপলে 7.8 আসত; %.2f
 *     দুই ঘর দেখায়, তাই 7.80।
 *
 *  2. Practice never writes new NagadPayment(). PaymentFactory creates
 *     it, and the loop uses it only as a PaymentMethod.
 *     বাংলায়: Practice কোথাও new NagadPayment() লেখে না; PaymentFactory
 *     এটা বানায়, আর লুপ এটাকে শুধু PaymentMethod হিসেবে চেনে।
 */
