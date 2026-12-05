// =============================================================
// Topic 04: Abstraction (03 · Four Pillars)
// File: PushNotification.java  (used by Practice.java, Example 1)
// =============================================================

public class PushNotification extends Notification {

    private String appName;

    public PushNotification(String username, String appName, String message) {
        super(username, message);
        this.appName = appName;
    }

    @Override
    public void send() {
        System.out.println("[Push]  " + appName + " -> @" + getRecipient() + ": " + getMessage());
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PushNotification.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PushNotification
 *
 *  That is NOT a bug. PushNotification is a blueprint (a CHILD of
 *  Notification) with no main() method. Practice.java uses it
 *  (Example 1), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PushNotification একটা ব্লুপ্রিন্ট
 *  (Notification-এর child), এতে main() নেই। Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  outbox[2].sendWithLog() calls THIS send(), which prints:
 *     [Push]  FriendBook -> @rafi_bd: Mim liked your photo.
 *  Then the PARENT (Notification) adds:
 *        (log) delivered to rafi_bd
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The "@" in "@rafi_bd" is added by send(); it is not stored. That
 *     is why the parent's log line says "rafi_bd" without the "@".
 *     বাংলায়: "@" চিহ্নটা send() যোগ করে, জমা থাকে না; তাই parent-এর
 *     log লাইনে "@" ছাড়া rafi_bd আসে।
 *
 *  2. The constructor order is (username, appName, message), but only
 *     username and message go to super(...); appName stays here.
 *     বাংলায়: constructor তিনটা মান নেয়; username আর message যায়
 *     parent-এ, appName থাকে এই ক্লাসে।
 *
 *  3. Three channels, one loop: Practice calls sendWithLog() the same
 *     way for all three, and each object's own send() decides the look.
 *     বাংলায়: তিন রকম নোটিফিকেশন, একই লুপ; প্রতিটি অবজেক্টের নিজের
 *     send() ঠিক করে লাইনটা কেমন দেখাবে।
 */
