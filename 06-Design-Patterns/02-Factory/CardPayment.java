// =============================================================
// CardPayment: concrete product (Practice.java, Example 1).
// =============================================================

public class CardPayment implements PaymentMethod {

    private static final double FEE_RATE = 0.02;    // 2%

    @Override
    public void pay(double amount) {
        double fee = amount * FEE_RATE;
        System.out.println("Card  : paid " + String.format("%.2f", amount)
                + " Tk + fee " + String.format("%.2f", fee) + " Tk (3-D Secure check passed)");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java CardPayment.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: CardPayment
 *
 *  That is NOT a bug. CardPayment has no main() method. Practice.java
 *  gets it from PaymentFactory (Example 1), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। CardPayment-এ main() নেই। Practice.java
 *  (Example 1) PaymentFactory থেকে এটা পায়, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  pay(4999.0)  (customer chose "CARD")  prints:
 *     Card  : paid 4999.00 Tk + fee 99.98 Tk (3-D Secure check passed)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. fee = 4999.0 x 0.02 = 99.98 (2%). %.2f shows two decimals, so
 *     4999.0 prints as "4999.00".
 *     বাংলায়: ফি = 4999 x 0.02 = 99.98। %.2f দুই ঘর দশমিক দেখায়।
 *
 *  2. "Card  : " has TWO spaces before the colon, because "Card" is one
 *     letter shorter than "bKash" and "Nagad". The colons line up.
 *     বাংলায়: "Card" শব্দটা ছোট, তাই এর পরে দুটো স্পেস, যাতে কোলনগুলো
 *     এক সারিতে থাকে।
 */
