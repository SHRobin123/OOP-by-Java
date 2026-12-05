// =============================================================
// Notifier.java (used by Practice.java, Example 2)
// Contract for anything that can send a message to a student.
// The DEFAULT method sendToAll() is built on top of the abstract
// method send(), so every notifier gets it for free.
// =============================================================

public interface Notifier {

    void send(String to, String message);   // each class decides HOW

    String getChannel();

    default void sendToAll(String[] recipients, String message) {
        System.out.println("Sending via " + getChannel() + " to "
                + recipients.length + " students:");
        for (int i = 0; i < recipients.length; i++) {
            send(recipients[i], message);      // calls the class's own send()
        }
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Notifier.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Notifier
 *
 *  That is NOT a bug. Notifier is an interface (a contract) with no
 *  main() method. Practice.java uses it (Example 2), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Notifier একটা ইন্টারফেস, এতে main() নেই।
 *  Practice.java (Example 2) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  The DEFAULT method sendToAll() prints one heading line per call:
 *     Sending via Email to 2 students:
 *     Sending via SMS to 3 students:
 *
 *  After each heading it calls send() once per recipient. Those lines
 *  ("  [Email] To: ..." and "  [SMS] ...") are printed by
 *  EmailNotifier.send() and SmsNotifier.send(), not by this file.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. sendToAll() does not know HOW to send; it just calls send(). Java
 *     runs the send() of the real object, so the same default method
 *     prints Email lines the first time and SMS lines the second time.
 *     বাংলায়: sendToAll() জানে না কীভাবে পাঠাতে হয়, সে শুধু send()
 *     ডাকে। Java আসল অবজেক্টের send() চালায়, তাই একই মেথড একবার Email
 *     আর একবার SMS লাইন ছাপে।
 *
 *  2. "Email" / "SMS" come from getChannel(), and "2" / "3" come from
 *     recipients.length (2 emails, 3 phone numbers).
 *     বাংলায়: "Email" / "SMS" আসে getChannel() থেকে, আর "2" / "3" আসে
 *     recipients.length থেকে।
 *
 *  3. Practice.publishResult(Notifier notifier, ...) accepts ANY
 *     Notifier. A new class (say, an app notifier) can be added later
 *     without changing publishResult(). This is "programming to an
 *     interface".
 *     বাংলায়: publishResult() যেকোনো Notifier নেয়। পরে নতুন কোনো
 *     notifier ক্লাস বানালেও এই মেথড বদলাতে হবে না।
 */
