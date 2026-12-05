// =============================================================
// SmsAlertService: an observer (Practice.java, Example 1).
// Sends the customer an SMS for EVERY transaction.
// =============================================================

public class SmsAlertService implements BalanceListener {

    private String phone;

    public SmsAlertService(String phone) {
        this.phone = phone;
    }

    @Override
    public void onTransaction(String accountNo, String type, double amount, double newBalance) {
        System.out.println("  [SMS to " + phone + "] A/C " + accountNo + ": " + type + " of "
                + String.format("%.2f", amount) + " Tk. Balance: " + String.format("%.2f", newBalance) + " Tk");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java SmsAlertService.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: SmsAlertService
 *
 *  That is NOT a bug. SmsAlertService is a blueprint (an observer) with
 *  no main() method. Practice.java uses it, so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। SmsAlertService একটা ব্লুপ্রিন্ট (observer),
 *  এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  onTransaction(...) runs for EVERY transaction and prints:
 *       [SMS to 01711-000111] A/C 1001-2345: DEPOSIT of 25000.00 Tk. Balance: 75000.00 Tk
 *       [SMS to 01711-000111] A/C 1001-2345: WITHDRAW of 3000.00 Tk. Balance: 72000.00 Tk
 *       [SMS to 01711-000111] A/C 1001-2345: WITHDRAW of 60000.00 Tk. Balance: 12000.00 Tk
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. It was added first, so each SMS line comes right under the
 *     account's own "DEPOSIT/WITHDRAW ..." line, before any fraud check.
 *     বাংলায়: এটা প্রথমে যোগ হয়েছে, তাই প্রতিটা SMS লাইন অ্যাকাউন্টের
 *     নিজের লাইনের ঠিক নিচে, fraud check-এর আগে আসে।
 *
 *  2. String.format("%.2f", ...) is why the amounts print as 25000.00
 *     and not 25000.0.
 *     বাংলায়: String.format("%.2f", ...)-এর কারণেই 25000.0 না এসে
 *     25000.00 ছাপা হয়।
 */
