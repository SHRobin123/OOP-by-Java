// =============================================================
// Topic 02: Inheritance (03 · Four Pillars)
// File: VerifiedUser.java  (used by Practice.java, Example 3)
//
// VerifiedUser IS-A User with a badge and a few extra powers.
// =============================================================

public class VerifiedUser extends User {

    private String category;      // e.g. "Tech Creator"

    public VerifiedUser(String username, int followers, String category) {
        super(username, followers);
        this.category = category;
    }

    // Overridden: same action, slightly different result
    @Override
    public void post(String text) {
        super.post("[verified] " + text);
    }

    @Override
    public void showProfile() {
        super.showProfile();
        System.out.println("  Verified " + category);
    }

    // New method that uses the PROTECTED field directly
    public void runGiveaway() {
        int newFollowers = followers * 10 / 100;    // +10% followers
        followers = followers + newFollowers;
        System.out.println("Giveaway done! @" + getUsername() + " gained " + newFollowers + " followers.");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java VerifiedUser.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: VerifiedUser
 *
 *  That is NOT a bug. VerifiedUser is a blueprint (a CHILD of User) with
 *  no main() method. Practice.java uses it (Example 3), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। VerifiedUser একটা ব্লুপ্রিন্ট (User-এর child),
 *  এতে main() নেই। Practice.java এটা ব্যবহার করে (Example 3), তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  creator.post("New video: Java OOP in 10 minutes") adds "[verified] "
 *  and calls super.post(...), so User prints:
 *     @techwithsadia: [verified] New video: Java OOP in 10 minutes
 *
 *  creator.showProfile()  prints:
 *     @techwithsadia | followers: 12000   (PARENT User, via super.showProfile())
 *       Verified Tech Creator              (THIS class)
 *
 *  creator.runGiveaway()  prints:
 *     Giveaway done! @techwithsadia gained 1200 followers.
 *
 *  creator.showProfile()  again prints:
 *     @techwithsadia | followers: 13200   (PARENT User)
 *       Verified Tech Creator              (THIS class)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Same call, different result: normal.post(...) runs User's post(),
 *     creator.post(...) runs this override. Only the creator's line has
 *     "[verified]", and only the creator's profile has a second line.
 *     বাংলায়: একই মেথড কল, আলাদা ফল: normal-এর জন্য User-এর post(),
 *     creator-এর জন্য এই override চলে। তাই শুধু creator-এর লাইনে
 *     "[verified]" আর প্রোফাইলে বাড়তি একটা লাইন থাকে।
 *
 *  2. Giveaway maths uses int: 12000 x 10 / 100 = 1200, so followers
 *     become 13200. int division drops decimals: with 125 followers the
 *     gain would be 12, not 12.5.
 *     বাংলায়: হিসাব int-এ: 12000 x 10 / 100 = 1200, মোট 13200। int ভাগে
 *     দশমিক বাদ যায়: 125 জন থাকলে বাড়ত 12, 12.5 নয়।
 *
 *  3. "  Verified Tech Creator" starts with 2 spaces inside the String,
 *     so it sits under the profile line.
 *     বাংলায়: "  Verified ..." String-এর শুরুতে ২টা স্পেস আছে, তাই লাইনটা
 *     প্রোফাইল লাইনের নিচে একটু ভেতরে বসে।
 *
 *  4. runGiveaway() uses followers directly (protected in User) but
 *     needs getUsername() for the name (private in User).
 *     বাংলায়: followers protected বলে সরাসরি, কিন্তু username private
 *     বলে getUsername() দিয়ে ব্যবহার করতে হয়।
 */
