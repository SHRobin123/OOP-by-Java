// =============================================================
// Topic 01: Encapsulation (03 · Four Pillars)
// File: UserAccount.java  (used by Practice.java, Example 3)
//
// A social media account:
//   username  -> read-only  (chosen once at sign-up)
//   password  -> write-only (can be changed, never shown)
//   followers -> read-only  (changes only through follow/unfollow)
// =============================================================

public class UserAccount {

    // ---------- Fields (all private) ----------
    private String username;
    private String password;
    private int followers;

    // ---------- Constructor ----------
    public UserAccount(String username, String password) {
        this.username = username;
        this.password = password;
        this.followers = 0;      // a new account has no followers yet
    }

    // ---------- Getters (only for the fields we want to show) ----------
    public String getUsername() {
        return username;
    }

    public int getFollowers() {
        return followers;
    }

    // ---------- Followers: controlled changes only ----------
    public void gainFollower() {
        followers = followers + 1;
    }

    public void loseFollower() {
        if (followers > 0) {     // the count can never go below 0
            followers = followers - 1;
        }
    }

    // ---------- Password: write-only ----------
    // We can CHECK a password, but we never RETURN it.
    public boolean login(String enteredPassword) {
        return password.equals(enteredPassword);
    }

    public void changePassword(String oldPassword, String newPassword) {
        if (!password.equals(oldPassword)) {
            System.out.println("Password change rejected: old password is wrong.");
            return;
        }
        if (newPassword == null || newPassword.length() < 8) {
            System.out.println("Password change rejected: use at least 8 characters.");
            return;
        }
        password = newPassword;
        System.out.println("Password changed for @" + username + ".");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java UserAccount.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: UserAccount
 *
 *  That is NOT a bug. UserAccount is a blueprint with no main() method.
 *  Practice.java uses it (Example 3), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। UserAccount একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে (Example 3), তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  gainFollower() (3 times) and loseFollower() (once) print nothing.
 *  getUsername() and getFollowers() return "tasnim_codes" and 2, and
 *  Practice prints:
 *     @tasnim_codes has 2 followers
 *
 *  login(...) prints nothing; it returns true or false, and Practice
 *  prints that value:
 *     Login with 'hello123'  : false
 *     Login with 'dhaka2025' : true
 *
 *  changePassword("dhaka2025", "abc")           prints:
 *     Password change rejected: use at least 8 characters.
 *  changePassword("dhaka2025", "javaIsFun#25")  prints:
 *     Password changed for @tasnim_codes.
 *
 *  login("dhaka2025") now returns false, so Practice prints:
 *     Old password works now? false
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The password is NEVER printed. There is no getter for it; login()
 *     only answers yes or no. It compares Strings with equals(), which
 *     is the right way to compare the TEXT of two Strings.
 *     বাংলায়: password কখনো ছাপা হয় না; এর কোনো getter নেই। login()
 *     শুধু true/false বলে। String-এর লেখা তুলনা করতে equals() ব্যবহার
 *     করতে হয়, এখানে সেটাই করা হয়েছে।
 *
 *  2. "abc" has only 3 characters (less than 8), so it is rejected.
 *     "javaIsFun#25" has 12, so it is accepted. After that, the old
 *     password "dhaka2025" gives false.
 *     বাংলায়: "abc"-তে মাত্র ৩টা অক্ষর, তাই বাতিল। "javaIsFun#25"-এ ১২টা,
 *     তাই গৃহীত। এরপর পুরোনো password দিলে false আসে।
 *
 *  3. 3 gains - 1 loss = 2 followers. loseFollower() checks
 *     followers > 0 first, so the count can never go below 0.
 *     বাংলায়: ৩ বার বাড়ল, ১ বার কমল = ২। loseFollower() আগে দেখে
 *     followers > 0 কিনা, তাই সংখ্যা কখনো 0-এর নিচে যায় না।
 *
 *  4. Printing  user.password  in Practice gives:
 *         error: password has private access in UserAccount
 *     বাংলায়: Practice থেকে user.password ছাপতে গেলে ওপরের error আসে।
 */
