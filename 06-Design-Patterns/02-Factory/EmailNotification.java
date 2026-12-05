// =============================================================
// EmailNotification: a CONCRETE PRODUCT.
// Knows how to send a notification as an email.
// =============================================================

public class EmailNotification implements Notification {

    @Override
    public void send(String recipient, String message) {
        // A real app would talk to an email server here
        System.out.println("[EMAIL] To " + recipient + " | Subject: Order update | " + message);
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
 *  That is NOT a bug. EmailNotification has no main() method. Main.java
 *  gets it from NotificationFactory, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। EmailNotification-এ main() নেই। Main.java
 *  NotificationFactory থেকে এটা পায়, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  welcome.send(...)  (STEP 1)  prints:
 *     [EMAIL] To nusrat@example.com | Subject: Order update | Welcome! Your account is ready.
 *  send(...) for Nusrat  (STEP 2 loop)  prints:
 *     [EMAIL] To nusrat@example.com | Subject: Order update | Hi Nusrat, order #1042 has been shipped.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "Subject: Order update" is fixed text in this class, so even the
 *     welcome email says "Order update".
 *     বাংলায়: "Subject: Order update" ক্লাসে সরাসরি লেখা, তাই welcome
 *     ইমেইলেও "Order update" দেখায়।
 *
 *  2. Main never writes new EmailNotification(). NotificationFactory
 *     creates it, which is why Main prints "The factory returned:
 *     EmailNotification".
 *     বাংলায়: Main কোথাও new EmailNotification() লেখে না;
 *     NotificationFactory এটা বানায়।
 */
