// =============================================================
// Topic 05: Constructors
// Model class: Player (used by Practice.java, Example 1)
//
// This class has NO constructor written in it. Java therefore adds
// an invisible DEFAULT constructor that looks like this:
//     Player() { }
// It sets nothing, so every field keeps its default value.
// =============================================================

public class Player {

    // ---------- Attributes ----------
    String username;     // default: null
    int health;          // default: 0
    int level;           // default: 0
    boolean isOnline;    // default: false

    // ---------- Methods ----------
    void showProfile() {
        System.out.println("Username : " + username);
        System.out.println("Health   : " + health);
        System.out.println("Level    : " + level);
        System.out.println("Online   : " + isOnline);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Player.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Player
 *
 *  That is NOT a bug. Player is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Player একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  guest.showProfile()  (right after  new Player()) prints:
 *     Username : null
 *     Health   : 0
 *     Level    : 0
 *     Online   : false
 *
 *  guest.showProfile()  (after Practice sets the fields by hand) prints:
 *     Username : shadow_hunter
 *     Health   : 100
 *     Level    : 1
 *     Online   : true
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Player has NO constructor, so Java adds an invisible DEFAULT
 *     constructor:  Player() { }. That is why  new Player()  works.
 *     বাংলায়: Player-এ কোনো কনস্ট্রাক্টর নেই, তাই Java নিজেই একটা
 *     অদৃশ্য default কনস্ট্রাক্টর দেয়; এজন্য new Player() কাজ করে।
 *
 *  2. The default constructor sets nothing, so every field keeps its
 *     default value: null, 0, 0, false. The object exists, but it is
 *     not a real player yet (even its health is 0).
 *     বাংলায়: default কনস্ট্রাক্টর কিছুই সেট করে না, তাই সব ফিল্ড
 *     default মানে থাকে। অবজেক্ট আছে, কিন্তু এখনো আসল প্লেয়ার নয়।
 *
 *  3. EXAM POINT: if you add ANY constructor, for example
 *     Player(String username), the default one disappears and
 *     new Player()  stops compiling:
 *         Practice.java:19: error: constructor Player in class Player cannot be applied to given types;
 *           required: String
 *           found:    no arguments
 *     বাংলায়: পরীক্ষার জন্য জরুরি: নিজে একটা কনস্ট্রাক্টরও লিখলে Java আর
 *     default কনস্ট্রাক্টর দেয় না, তখন new Player() লিখলে ওপরের error
 *     আসে।
 */
