// =============================================================
// NotificationFactory: the FACTORY (a "simple factory").
// This is the ONLY place in the program that knows the concrete
// classes and writes "new EmailNotification()" and friends.
// =============================================================

public class NotificationFactory {

    // Private constructor: nobody needs an object of the factory itself.
    // We only use its static method.
    private NotificationFactory() {
    }

    // The factory method.
    // Input : a type name such as "EMAIL", "sms" or " Push ".
    // Output: a ready-to-use object, returned as the INTERFACE type.
    public static Notification create(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Notification type must not be null");
        }

        String cleanType = type.trim().toUpperCase();   // "  push " -> "PUSH"

        // A switch expression (Java 14+): each case gives back one value
        return switch (cleanType) {
            case "EMAIL" -> new EmailNotification();
            case "SMS"   -> new SmsNotification();
            case "PUSH"  -> new PushNotification();
            default      -> throw new IllegalArgumentException(
                    "Unknown notification type: " + type + " (use EMAIL, SMS or PUSH)");
        };
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java NotificationFactory.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: NotificationFactory
 *
 *  That is NOT a bug. NotificationFactory has no main() method.
 *  Main.java uses it, so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। NotificationFactory-তে main() নেই।
 *  Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  This class prints NOTHING. create(...) RETURNS an object or THROWS
 *  an exception:
 *     create("EMAIL")    returns an EmailNotification  (STEP 1)
 *     create("SMS")      returns an SmsNotification    (STEP 2, Rahim)
 *     create("EMAIL")    returns an EmailNotification  (STEP 2, Nusrat)
 *     create("PUSH")     returns a PushNotification    (STEP 2, Tanvir)
 *     create("  push ")  returns a PushNotification    (STEP 3)
 *     create("FAX")      throws; Main catches it and prints:
 *        Error: Unknown notification type: FAX (use EMAIL, SMS or PUSH)
 *
 *  The [EMAIL], [SMS] and [PUSH] lines are printed later by the send()
 *  of the object that was returned.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The switch checks cleanType ("  push " becomes "PUSH"), but the
 *     error message uses type, the text exactly as it was passed in.
 *     So  create(" fax ")  gives a message with the spaces kept:
 *         Unknown notification type:  fax  (use EMAIL, SMS or PUSH)
 *     বাংলায়: switch মেলায় cleanType দিয়ে, কিন্তু error মেসেজে থাকে
 *     আসল type, যেভাবে পাঠানো হয়েছিল। তাই " fax " দিলে মেসেজে
 *     স্পেসগুলোও থেকে যায়।
 *
 *  2. This is a switch EXPRESSION (case ... ->): it gives back one value
 *     and needs no break. It must cover every input, so the default
 *     case throws an exception instead of returning null.
 *     বাংলায়: এটা switch expression (->): একটা মান ফেরত দেয়, break
 *     লাগে না। সব ইনপুট কভার করতে হয়, তাই default অংশে null না দিয়ে
 *     exception ছোড়া হয়েছে।
 *
 *  3. The constructor is private, so  new NotificationFactory()  gives:
 *         error: NotificationFactory() has private access in NotificationFactory
 *     Just call NotificationFactory.create(...) on the class.
 *     বাংলায়: কনস্ট্রাক্টর private, তাই new NotificationFactory() লিখলে
 *     ওপরের error আসে; সরাসরি NotificationFactory.create(...) কল করো।
 */
