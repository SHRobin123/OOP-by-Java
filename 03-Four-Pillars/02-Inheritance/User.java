// =============================================================
// Topic 02: Inheritance (03 · Four Pillars)
// File: User.java  (used by Practice.java, Example 3)
//
// A social media user. followers is PROTECTED, so the child
// class VerifiedUser can use it directly.
// =============================================================

public class User {

    private String username;
    protected int followers;

    public User(String username, int followers) {
        this.username = username;
        this.followers = followers;
    }

    public String getUsername() {
        return username;
    }

    public void post(String text) {
        System.out.println("@" + username + ": " + text);
    }

    public void showProfile() {
        System.out.println("@" + username + " | followers: " + followers);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java User.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: User
 *
 *  That is NOT a bug. User is a blueprint (the PARENT of VerifiedUser)
 *  with no main() method. Practice.java uses it (Example 3), so run
 *  that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। User একটা ব্লুপ্রিন্ট (VerifiedUser-এর
 *  parent), এতে main() নেই। Practice.java এটা ব্যবহার করে (Example 3),
 *  তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  normal.post("Exam week, wish me luck!")  prints:
 *     @rafi_bd: Exam week, wish me luck!
 *  creator.post(...)  goes to VerifiedUser's post(), which calls
 *  super.post("[verified] " + text), so THIS class prints:
 *     @techwithsadia: [verified] New video: Java OOP in 10 minutes
 *
 *  normal.showProfile()  prints:
 *     @rafi_bd | followers: 320
 *  creator.showProfile()  (through super.showProfile()) prints the
 *  first line of the creator's profile, before and after the giveaway:
 *     @techwithsadia | followers: 12000
 *     @techwithsadia | followers: 13200
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. In Example 3, EVERY line that starts with "@" is printed by this
 *     class, even the creator's lines. VerifiedUser changes the text or
 *     adds a line, but it calls super.post() and super.showProfile() to
 *     do the actual printing.
 *     বাংলায়: Example 3-এ "@" দিয়ে শুরু হওয়া সব লাইন এই ক্লাস ছাপে,
 *     creator-এর লাইনও। VerifiedUser শুধু লেখা বদলায় বা লাইন যোগ করে,
 *     আসল ছাপার কাজ super দিয়ে এই ক্লাসই করে।
 *
 *  2. followers is protected, so VerifiedUser can change it directly in
 *     runGiveaway(). Make it private and VerifiedUser stops compiling:
 *         error: followers has private access in User
 *     বাংলায়: followers protected বলে child সরাসরি বদলাতে পারে। private
 *     করলে VerifiedUser-এ ওপরের error আসে।
 *
 *  3. username is private, so the child must use getUsername(). That is
 *     why "Giveaway done! @techwithsadia ..." needs the getter.
 *     বাংলায়: username private, তাই child-কে getUsername() ব্যবহার
 *     করতে হয়।
 */
