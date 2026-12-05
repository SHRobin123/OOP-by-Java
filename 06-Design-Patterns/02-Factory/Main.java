// =============================================================
// Topic 06-02: Factory Pattern
// Example: an online shop sends Email / SMS / Push notifications
//          WITHOUT writing "new" and if/else all over the program
//
// Files used by this program (all in this folder):
//   Notification.java        -> the product interface
//   EmailNotification.java   -> concrete product
//   SmsNotification.java     -> concrete product
//   PushNotification.java    -> concrete product
//   NotificationFactory.java -> the factory: the ONLY place with "new ...Notification()"
//
// How to run (from this folder):
//   java Main.java
// Java 22+ finds and compiles the other .java files automatically.
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Ask the factory for one notification.
        // We say WHAT we want ("EMAIL"), not HOW to build it.
        System.out.println("=== STEP 1: Ask the factory for an EMAIL notification ===");
        Notification welcome = NotificationFactory.create("EMAIL");
        System.out.println("The factory returned: " + welcome.getClass().getSimpleName());
        welcome.send("nusrat@example.com", "Welcome! Your account is ready.");
        System.out.println();

        // STEP 2: Each customer chose a channel in their settings.
        // ONE loop handles every channel: no if/else and no "new" here.
        System.out.println("=== STEP 2: Order shipped, notify every customer ===");
        String[] names    = {"Rahim", "Nusrat", "Tanvir"};
        String[] channels = {"SMS", "EMAIL", "PUSH"};
        String[] contacts = {"01711-000111", "nusrat@example.com", "device-7731"};

        for (int i = 0; i < names.length; i++) {
            Notification notification = NotificationFactory.create(channels[i]);
            notification.send(contacts[i], "Hi " + names[i] + ", order #1042 has been shipped.");
            // Polymorphism: the SAME line calls a DIFFERENT send() each time
        }
        System.out.println();

        // STEP 3: Text typed by users is messy. The factory cleans it up
        // in ONE place, so every caller benefits.
        System.out.println("=== STEP 3: Lowercase and extra spaces still work ===");
        Notification push = NotificationFactory.create("  push ");
        push.send("device-9020", "Flash sale starts in 10 minutes!");
        System.out.println();

        // STEP 4: An unknown type gives a clear error immediately,
        // instead of a null that crashes somewhere else later.
        System.out.println("=== STEP 4: An unknown type ===");
        try {
            NotificationFactory.create("FAX");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === STEP 1: Ask the factory for an EMAIL notification ===
 *     The factory returned: EmailNotification
 *     [EMAIL] To nusrat@example.com | Subject: Order update | Welcome! Your account is ready.
 *
 *     === STEP 2: Order shipped, notify every customer ===
 *     [SMS]   To 01711-000111 | Hi Rahim, order #1042 has been shipped. (39/160 chars)
 *     [EMAIL] To nusrat@example.com | Subject: Order update | Hi Nusrat, order #1042 has been shipped.
 *     [PUSH]  To device-7731 | Hi Tanvir, order #1042 has been shipped.
 *
 *     === STEP 3: Lowercase and extra spaces still work ===
 *     [PUSH]  To device-9020 | Flash sale starts in 10 minutes!
 *
 *     === STEP 4: An unknown type ===
 *     Error: Unknown notification type: FAX (use EMAIL, SMS or PUSH)
 *
 *  The output is exactly the same every time you run it.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. "The factory returned: EmailNotification". The variable welcome
 *     has the INTERFACE type Notification, but the object inside it is
 *     an EmailNotification. getClass().getSimpleName() shows the REAL
 *     class of the object, not the type of the variable.
 *     বাংলায়: welcome ভেরিয়েবলের টাইপ Notification (interface), কিন্তু
 *     ভেতরের অবজেক্টটা EmailNotification। getClass().getSimpleName()
 *     অবজেক্টের আসল ক্লাসের নাম দেখায়, ভেরিয়েবলের টাইপ নয়।
 *
 *  2. In STEP 2 the SAME line  notification.send(...)  prints three
 *     different formats: [SMS] with a character count, [EMAIL] with a
 *     subject, [PUSH] plain. The order (SMS, EMAIL, PUSH) follows the
 *     channels array. Java runs the send() of the real object each time:
 *     that is polymorphism.
 *     বাংলায়: STEP 2-তে একই লাইন notification.send(...) তিন রকম
 *     ফরম্যাটে ছাপে। ক্রমটা (SMS, EMAIL, PUSH) channels array অনুযায়ী।
 *     প্রতিবার আসল অবজেক্টের send() চলে; এটাই polymorphism।
 *
 *  3. "(39/160 chars)": length() counts EVERY character, including the
 *     spaces, the comma, the # and the full stop. "Hi Rahim, order #1042
 *     has been shipped." has 39. The extra spaces after [SMS] and
 *     [PUSH] are written in those classes, so "To" lines up under
 *     [EMAIL].
 *     বাংলায়: length() স্পেস, কমা, # আর দাঁড়ি সহ সব অক্ষর গোনে, তাই
 *     39। [SMS] আর [PUSH]-এর পরের বাড়তি স্পেস ক্লাসগুলোতেই লেখা, যাতে
 *     "To" শব্দটা [EMAIL]-এর লাইনের সাথে মিলে যায়।
 *
 *  4. STEP 3: "  push " still works. The factory does trim() (removes
 *     the spaces at both ends) and toUpperCase(), so it becomes "PUSH".
 *     This cleaning is written ONCE, in the factory.
 *     বাংলায়: "  push " লিখলেও কাজ করে, কারণ factory trim() দিয়ে দুই
 *     পাশের স্পেস সরায় আর toUpperCase() দিয়ে বড় হাতের করে "PUSH" বানায়।
 *
 *  5. STEP 4: the factory THROWS an IllegalArgumentException. Main
 *     catches it and prints "Error: " + e.getMessage(); getMessage()
 *     gives only the message text. Without the try/catch the program
 *     would crash with:
 *         Exception in thread "main" java.lang.IllegalArgumentException: Unknown notification type: FAX (use EMAIL, SMS or PUSH)
 *     followed by "at NotificationFactory.create(...)" lines.
 *     বাংলায়: অচেনা টাইপ পেলে factory exception ছোড়ে। Main সেটা catch
 *     করে শুধু মেসেজটা "Error: " দিয়ে ছাপে। try/catch না থাকলে প্রোগ্রাম
 *     ওপরের মেসেজ দিয়ে থেমে যেত।
 */
