// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: Notification.java  (used by Practice.java, Example 1)
//
// Every app sends notifications. WHAT a notification is (a
// recipient and a message) is the same for all; HOW it travels
// (email, SMS, push) is different, so send() is abstract.
// =============================================================

public abstract class Notification {

    private String recipient;
    private String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // HOW to send: each channel decides
    public abstract void send();

    // The same for every channel: send, then write a log line
    public void sendWithLog() {
        send();
        System.out.println("   (log) delivered to " + recipient);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Notification.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Notification
 *
 *  That is NOT a bug. Notification is an ABSTRACT class with no main()
 *  method (the message is the same as for a normal class).
 *  Practice.java uses it (Example 1), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Notification একটা abstract ক্লাস, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে (Example 1), তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  sendWithLog() is called on each notification. It first calls send()
 *  (the CHILD's lines), then prints its OWN log line:
 *        (log) delivered to nusrat@example.com
 *        (log) delivered to 01700-000002
 *        (log) delivered to rafi_bd
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Order: inside sendWithLog(), send() comes first and the log line
 *     second. So every "(log)" line appears right AFTER the lines of its
 *     notification.
 *     বাংলায়: sendWithLog()-এ আগে send(), পরে log লাইন; তাই প্রতিটি
 *     "(log)" লাইন তার নোটিফিকেশনের ঠিক পরে আসে।
 *
 *  2. recipient holds an email address, a phone number or a username,
 *     depending on the child. This class does not care: it just prints
 *     whatever was stored.
 *     বাংলায়: recipient-এ child অনুযায়ী email, ফোন নম্বর বা username
 *     থাকে; এই ক্লাস শুধু যা আছে তা-ই ছাপে।
 *
 *  3. A method without a body must be marked abstract. Write
 *     public void send();  (no "abstract") and you get:
 *         error: missing method body, or declare abstract
 *     And  new Notification("x", "y")  gives:
 *         error: Notification is abstract; cannot be instantiated
 *     বাংলায়: body ছাড়া মেথডে abstract লিখতেই হবে, নাহলে ওপরের প্রথম
 *     error। আর abstract ক্লাসের অবজেক্ট বানালে দ্বিতীয় error আসে।
 */
