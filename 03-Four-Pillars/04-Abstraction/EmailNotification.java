// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: EmailNotification.java  (used by Practice.java, Example 1)
// =============================================================

public class EmailNotification extends Notification {

    private String subject;

    public EmailNotification(String emailAddress, String subject, String message) {
        super(emailAddress, message);
        this.subject = subject;
    }

    @Override
    public void send() {
        System.out.println("[Email] To: " + getRecipient() + " | Subject: " + subject);
        System.out.println("        " + getMessage());
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java EmailNotification.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: EmailNotification
 *
 *  That is NOT a bug. EmailNotification is a blueprint (a CHILD of
 *  Notification) with no main() method. Practice.java uses it
 *  (Example 1), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। EmailNotification একটা ব্লুপ্রিন্ট
 *  (Notification-এর child), এতে main() নেই। Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  outbox[0].sendWithLog() calls THIS send(), which prints 2 lines:
 *     [Email] To: nusrat@example.com | Subject: Order shipped
 *             Your order #5521 is on the way.
 *  Then the PARENT (Notification) adds:
 *        (log) delivered to nusrat@example.com
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Email is the only channel that prints TWO lines in send(). The
 *     second line starts with 8 spaces inside the String, so the message
 *     sits under the "To:" part.
 *     বাংলায়: শুধু Email-এর send() দুই লাইন ছাপে; দ্বিতীয় লাইনের শুরুতে
 *     ৮টা স্পেস, তাই মেসেজটা ভেতরে সরে বসে।
 *
 *  2. The constructor takes (email, subject, message) but passes only
 *     (email, message) to super(...). The subject is special to email,
 *     so it stays in this class.
 *     বাংলায়: constructor তিনটা মান নেয়, কিন্তু super-এ পাঠায় শুধু
 *     email আর message; subject শুধু email-এর, তাই এই ক্লাসেই থাকে।
 *
 *  3. send() is the abstract method from Notification. This class MUST
 *     write it, and it is THIS version that runs for outbox[0].
 *     বাংলায়: send() হলো Notification-এর abstract মেথড; এই ক্লাসকে এটা
 *     লিখতেই হবে, আর outbox[0]-এর জন্য এই version-ই চলে।
 */
