// =============================================================
// PushNotification: a CONCRETE PRODUCT.
// Knows how to send a notification to the mobile app.
// =============================================================

public class PushNotification implements Notification {

    @Override
    public void send(String recipient, String message) {
        // A real app would call a push service with the device ID
        System.out.println("[PUSH]  To " + recipient + " | " + message);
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
 *  That is NOT a bug. PushNotification has no main() method. Main.java
 *  gets it from NotificationFactory, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PushNotification-এ main() নেই। Main.java
 *  NotificationFactory থেকে এটা পায়, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  send(...) for Tanvir  (STEP 2 loop)  prints:
 *     [PUSH]  To device-7731 | Hi Tanvir, order #1042 has been shipped.
 *  push.send(...)  (STEP 3, made from "  push ")  prints:
 *     [PUSH]  To device-9020 | Flash sale starts in 10 minutes!
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Each product formats its own way: PUSH has no subject (like
 *     EMAIL) and no character count (like SMS). Main's code does not
 *     change; only the object does.
 *     বাংলায়: প্রতিটি product নিজের মতো করে ছাপে: PUSH-এ subject বা
 *     অক্ষর গোনা নেই। Main-এর কোড একই থাকে, শুধু অবজেক্ট বদলায়।
 *
 *  2. "[PUSH]  " has 2 spaces so that "To" lines up with the [EMAIL]
 *     and [SMS] lines.
 *     বাংলায়: "[PUSH]"-এর পরে ২টা স্পেস, যাতে "To" অন্য লাইনের সাথে
 *     এক সারিতে থাকে।
 */
