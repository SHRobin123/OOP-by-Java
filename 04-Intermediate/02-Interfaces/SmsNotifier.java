// =============================================================
// SmsNotifier.java (used by Practice.java, Example 2)
// =============================================================

public class SmsNotifier implements Notifier {

    @Override
    public void send(String to, String message) {
        System.out.println("  [SMS] " + to + ": " + message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java SmsNotifier.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: SmsNotifier
 *
 *  That is NOT a bug. SmsNotifier is a blueprint with no main() method.
 *  Practice.java uses it (Example 2), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। SmsNotifier একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java (Example 2) এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  sendToAll() (from Notifier) calls send() three times, and send()
 *  prints:
 *       [SMS] 01711-000001: CSE 2nd semester results are published.
 *       [SMS] 01811-000002: CSE 2nd semester results are published.
 *       [SMS] 01911-000003: CSE 2nd semester results are published.
 *
 *  getChannel() prints nothing; it returns "SMS", which appears in the
 *  heading "Sending via SMS to 3 students:" printed by Notifier.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The message is the same as in EmailNotifier, but the FORMAT is
 *     different ("[SMS] number: message"), because each class writes
 *     its own send().
 *     বাংলায়: বার্তা EmailNotifier-এর মতোই, কিন্তু ছাপার ধরন আলাদা, কারণ
 *     প্রতিটি ক্লাস নিজের send() লিখেছে।
 *
 *  2. Three lines appear because the phones array has three numbers;
 *     the loop in sendToAll() runs once per recipient.
 *     বাংলায়: phones array-তে তিনটা নম্বর, আর sendToAll()-এর লুপ
 *     প্রত্যেকের জন্য একবার চলে, তাই তিনটা লাইন।
 */
