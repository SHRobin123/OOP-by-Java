// =============================================================
// Notification: the PRODUCT interface.
// Every kind of notification can be sent. HOW it is sent is up to
// each class. The rest of the program only ever talks to this
// interface, never to EmailNotification, SmsNotification, ...
// =============================================================

public interface Notification {

    void send(String recipient, String message);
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
 *  That is NOT a bug. (Java says "class" even for an interface.)
 *  Notification has no main() method. Main.java uses it, so run that
 *  instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Notification একটা interface, এতে main()
 *  নেই (error-এ "class" লেখা থাকলেও)। Main.java এটা ব্যবহার করে, তাই
 *  java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  An interface prints NOTHING: send() has no body here. It is a
 *  contract: "every notification can be sent". Every variable in Main
 *  (welcome, notification, push) has the type Notification, and each
 *  send(...) call runs the send() of the real object:
 *     EmailNotification prints the lines starting with  [EMAIL]
 *     SmsNotification   prints the line  starting with  [SMS]
 *     PushNotification  prints the lines starting with  [PUSH]
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. You cannot create an interface:  new Notification()  gives
 *         error: Notification is abstract; cannot be instantiated
 *     বাংলায়: interface-এর অবজেক্ট বানানো যায় না; new Notification()
 *     লিখলে ওপরের error আসে।
 *
 *  2. Every class that implements Notification MUST have
 *     send(String, String). If PushNotification renamed it to
 *     sendPush, it would not compile:
 *         error: PushNotification is not abstract and does not override abstract method send(String,String) in Notification
 *     বাংলায়: যে ক্লাস Notification implement করে, তাকে অবশ্যই
 *     send(String, String) লিখতে হবে। নাম বদলালে ওপরের error আসে।
 */
