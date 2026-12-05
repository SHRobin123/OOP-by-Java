// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: SmsNotification.java  (used by Practice.java, Example 1)
// =============================================================

public class SmsNotification extends Notification {

    public SmsNotification(String phoneNumber, String message) {
        super(phoneNumber, message);
    }

    @Override
    public void send() {
        System.out.println("[SMS]   To: " + getRecipient() + " | " + getMessage()
                + " (" + getMessage().length() + " chars)");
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
 *  That is NOT a bug. SmsNotification is a blueprint (a CHILD of
 *  Notification) with no main() method. Practice.java uses it
 *  (Example 1), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। SmsNotification একটা ব্লুপ্রিন্ট
 *  (Notification-এর child), এতে main() নেই। Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  outbox[1].sendWithLog() calls THIS send(), which prints:
 *     [SMS]   To: 01700-000002 | Your OTP is 4821. Do not share it. (34 chars)
 *  Then the PARENT (Notification) adds:
 *        (log) delivered to 01700-000002
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. length() counts EVERY character, spaces and dots included:
 *     "Your OTP is 4821." is 17 and " Do not share it." is 17, so 34.
 *     বাংলায়: length() স্পেস আর দাঁড়ি-কমাসহ সব অক্ষর গোনে: 17 + 17 = 34।
 *
 *  2. "[SMS]" is followed by 3 spaces so that "To:" lines up with the
 *     other channels' lines.
 *     বাংলায়: "[SMS]"-এর পরে ৩টা স্পেস, যাতে অন্য লাইনগুলোর সাথে সোজা থাকে।
 *
 *  3. This class has no extra field; it only writes send(). Forget
 *     send() and you get:
 *         error: SmsNotification is not abstract and does not override abstract method send() in Notification
 *     বাংলায়: এই ক্লাসে বাড়তি field নেই, শুধু send() লেখা। send() না
 *     লিখলে ওপরের error আসে।
 */
