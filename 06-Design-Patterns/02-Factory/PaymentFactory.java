// =============================================================
// PaymentFactory: a simple factory (Practice.java, Example 1).
// The checkout page asks for "BKASH", "NAGAD" or "CARD" and gets a
// PaymentMethod back. It never sees the concrete classes.
// =============================================================

public class PaymentFactory {

    private PaymentFactory() {
    }

    public static PaymentMethod create(String method) {
        return switch (method.trim().toUpperCase()) {
            case "BKASH" -> new BkashPayment();
            case "NAGAD" -> new NagadPayment();
            case "CARD"  -> new CardPayment();
            default      -> throw new IllegalArgumentException("Unsupported payment method: " + method);
        };
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PaymentFactory.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PaymentFactory
 *
 *  That is NOT a bug. PaymentFactory has no main() method. Practice.java
 *  uses it (Example 1), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PaymentFactory-তে main() নেই।
 *  Practice.java (Example 1) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints NOTHING. create(...) only RETURNS an object, and
 *  Practice then calls pay() on it, which prints the line:
 *     create("bkash")  returns a BkashPayment; its pay(1250.0) prints:
 *        bKash : paid 1250.00 Tk + fee 18.75 Tk (OTP sent to your phone)
 *     create("CARD")   returns a CardPayment; its pay(4999.0) prints:
 *        Card  : paid 4999.00 Tk + fee 99.98 Tk (3-D Secure check passed)
 *     create("Nagad")  returns a NagadPayment; its pay(780.0) prints:
 *        Nagad : paid 780.00 Tk + fee 7.80 Tk (PIN confirmed)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "bkash", "CARD" and "Nagad" all match, because the switch checks
 *     method.trim().toUpperCase(): "bkash" becomes "BKASH".
 *     বাংলায়: switch আগে trim().toUpperCase() করে নেয়, তাই ছোট-বড়
 *     হাতের অক্ষর যেভাবেই লেখা হোক, মিলে যায়।
 *
 *  2. An unknown name is not used in Practice, but it would throw. For
 *     example  PaymentFactory.create("ROCKET")  crashes with:
 *         Exception in thread "main" java.lang.IllegalArgumentException: Unsupported payment method: ROCKET
 *     বাংলায়: Practice-এ অচেনা নাম দেওয়া হয়নি, তবে দিলে factory
 *     exception ছোড়ে, যেমন "ROCKET" দিলে ওপরের মেসেজ আসে।
 */
