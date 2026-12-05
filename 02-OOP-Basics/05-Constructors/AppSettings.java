// =============================================================
// Topic 05: Constructors
// Model class: AppSettings (used by Practice.java, Example 2)
//
// A NO-ARG constructor that WE wrote. Unlike the compiler's default
// constructor, it gives every field a sensible starting value.
// =============================================================

public class AppSettings {

    // ---------- Attributes ----------
    int volume;
    String theme;
    String language;
    boolean notificationsOn;

    // ---------- Constructor ----------
    // No parameters, so there is no name clash: "this." is optional here.
    AppSettings() {
        volume = 50;
        theme = "Light";
        language = "English";
        notificationsOn = true;
    }

    // ---------- Methods ----------
    void show() {
        System.out.println("Volume        : " + volume);
        System.out.println("Theme         : " + theme);
        System.out.println("Language      : " + language);
        System.out.println("Notifications : " + notificationsOn);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java AppSettings.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: AppSettings
 *
 *  That is NOT a bug. AppSettings is a blueprint with no main()
 *  method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। AppSettings একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  new AppSettings()  prints NOTHING; the constructor only sets the
 *  four fields.
 *
 *  settings.show()  (right after "new") prints:
 *     Volume        : 50
 *     Theme         : Light
 *     Language      : English
 *     Notifications : true
 *
 *  settings.show()  (after Practice changes theme and language) prints:
 *     Volume        : 50
 *     Theme         : Dark
 *     Language      : Bangla
 *     Notifications : true
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. This is a NO-ARG constructor that WE wrote. Compare it with
 *     Player in Example 1: Java's default constructor sets nothing
 *     (null, 0, false), but this one gives every field a sensible
 *     starting value.
 *     বাংলায়: এটা আমাদের নিজের লেখা no-arg কনস্ট্রাক্টর। Player-এর
 *     default কনস্ট্রাক্টর কিছুই সেট করে না, কিন্তু এটা প্রতিটি ফিল্ডে
 *     ঠিকঠাক শুরুর মান বসায়।
 *
 *  2. "this." is optional here: there are no parameters, so a name like
 *     volume can only mean the field.
 *     বাংলায়: এখানে কোনো parameter নেই, তাই volume মানে ফিল্ডই;
 *     this. না লিখলেও চলে।
 *
 *  3. Only theme and language change later; volume and notifications
 *     still show the constructor's values (50, true).
 *     বাংলায়: পরে শুধু theme আর language বদলেছে; volume আর
 *     notifications কনস্ট্রাক্টরের দেওয়া মানেই আছে।
 */
