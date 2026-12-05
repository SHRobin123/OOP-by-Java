// =============================================================
// Topic 03: Attributes
// File: AppUser.java  (model class used by Practice.java)
//
// A user of a social media app: some attributes start with
// DEFAULT values, some with a STARTING value given right here.
// Run Practice.java, not this file:
//   java Practice.java
// =============================================================

public class AppUser {

    String username;

    // No value given: Java uses the default value
    String bio;                     // null
    int notificationCount;          // 0
    boolean darkMode;               // false

    // A starting value given at the declaration
    String language = "English";
    int maxFriends = 5000;

    AppUser(String name) {
        username = name;
    }

    void showSettings() {
        System.out.println("@" + username + " | bio: " + bio + " | notifications: " + notificationCount);
        System.out.println("   darkMode: " + darkMode + " | language: " + language + " | maxFriends: " + maxFriends);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java AppUser.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: AppUser
 *
 *  That is NOT a bug. AppUser is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। AppUser একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  user.showSettings()  (a brand-new user) prints:
 *     @sadia_reads | bio: null | notifications: 0
 *        darkMode: false | language: English | maxFriends: 5000
 *
 *  user.showSettings()  (after the user edits the profile) prints:
 *     @sadia_reads | bio: Bookworm from Sylhet | notifications: 3
 *        darkMode: true | language: Bangla | maxFriends: 5000
 *
 *  showSettings() always prints TWO lines. The second line starts with
 *  3 spaces, so it sits a little to the right.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. DEFAULT value vs STARTING value: bio, notificationCount and
 *     darkMode get Java's defaults (null, 0, false). language and
 *     maxFriends get the values written at their declaration
 *     ("English", 5000).
 *     বাংলায়: bio, notificationCount, darkMode পায় Java-র default মান
 *     (null, 0, false); language আর maxFriends পায় ঘোষণার সময় লিখে
 *     দেওয়া শুরুর মান ("English", 5000)।
 *
 *  2. A starting value is only the FIRST value. Practice changes this
 *     user's language to "Bangla"; a new AppUser would still start
 *     with "English".
 *     বাংলায়: শুরুর মান শুধু প্রথম মান; পরে বদলানো যায়। এই user-এর
 *     language "Bangla" হয়েছে, কিন্তু নতুন AppUser আবার "English"
 *     দিয়েই শুরু করবে।
 *
 *  3. A null String prints as the word "null" when you join it with
 *     +. It means "no String yet", not an empty text.
 *     বাংলায়: null String-কে + দিয়ে জুড়ে ছাপালে "null" লেখা আসে; এর
 *     মানে এখনো কোনো String নেই, খালি লেখা নয়।
 */
