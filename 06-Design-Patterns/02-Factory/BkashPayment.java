// =============================================================
// BkashPayment: concrete product (Practice.java, Example 1).
// The fee percentages in this example are made up.
// =============================================================

public class BkashPayment implements PaymentMethod {

    private static final double FEE_RATE = 0.015;   // 1.5%

    @Override
    public void pay(double amount) {
        double fee = amount * FEE_RATE;
        System.out.println("bKash : paid " + String.format("%.2f", amount)
                + " Tk + fee " + String.format("%.2f", fee) + " Tk (OTP sent to your phone)");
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
 *  That is NOT a bug. BkashPayment has no main() method. Practice.java
 *  gets it from PaymentFactory (Example 1), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। BkashPayment-এ main() নেই। Practice.java
 *  (Example 1) PaymentFactory থেকে এটা পায়, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  pay(1250.0)  (customer chose "bkash")  prints:
 *     bKash : paid 1250.00 Tk + fee 18.75 Tk (OTP sent to your phone)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. fee = 1250.0 x 0.015 = 18.75 (1.5%). %.2f prints both numbers
 *     with exactly two decimals, so 1250.0 shows as "1250.00".
 *     বাংলায়: ফি = 1250 x 0.015 = 18.75। %.2f-এর কারণে দুটো সংখ্যাই
 *     দুই ঘর দশমিকসহ ছাপা হয়।
 *
 *  2. "bKash : " has one space before the colon, so the colons line up
 *     with "Card  : " and "Nagad : " in the output.
 *     বাংলায়: "bKash"-এর পরে একটা স্পেস রাখা, যাতে আউটপুটে তিনটা
 *     লাইনের কোলন (:) এক সারিতে থাকে।
 */
