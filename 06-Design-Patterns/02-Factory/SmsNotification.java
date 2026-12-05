// =============================================================
// SmsNotification: a CONCRETE PRODUCT.
// Knows how to send a notification as an SMS.
// =============================================================

public class SmsNotification implements Notification {

    private static final int SMS_LIMIT = 160;   // one SMS holds at most 160 characters

    @Override
    public void send(String recipient, String message) {
        // SMS has its own rule: show how much of the limit we used
        System.out.println("[SMS]   To " + recipient + " | " + message
                + " (" + message.length() + "/" + SMS_LIMIT + " chars)");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java SmsNotification.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: SmsNotification
 *
 *  That is NOT a bug. SmsNotification has no main() method. Main.java
 *  gets it from NotificationFactory, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। SmsNotification-এ main() নেই। Main.java
 *  NotificationFactory থেকে এটা পায়, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  send(...) for Rahim  (STEP 2 loop)  prints:
 *     [SMS]   To 01711-000111 | Hi Rahim, order #1042 has been shipped. (39/160 chars)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. message.length() counts every character, spaces and punctuation
 *     included: "Hi Rahim, order #1042 has been shipped." is 39.
 *     বাংলায়: length() স্পেস আর যতিচিহ্নসহ সব অক্ষর গোনে, তাই 39।
 *
 *  2. SMS_LIMIT (160) is only PRINTED, not checked. A longer message
 *     would still be sent and would show something like "(200/160
 *     chars)". "[SMS]   " has 3 spaces so that "To" lines up with the
 *     [EMAIL] lines.
 *     বাংলায়: 160 শুধু ছাপা হয়, যাচাই করা হয় না; লম্বা মেসেজও পাঠানো
 *     হবে। "[SMS]"-এর পরে ৩টা স্পেস, যাতে "To" অন্য লাইনের সাথে মিলে।
 */
