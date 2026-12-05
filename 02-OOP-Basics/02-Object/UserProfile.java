// =============================================================
// Topic 02: Object
// File: UserProfile.java  (model class used by Practice.java)
//
// A profile on a social media app.
// Run Practice.java, not this file:
//   java Practice.java
// =============================================================

public class UserProfile {

    String username;
    int followers;      // starts at 0 (default value)
    int posts;          // starts at 0 (default value)

    UserProfile(String name) {
        username = name;
    }

    void gainFollower() {
        followers = followers + 1;
    }

    void publishPost() {
        posts = posts + 1;
    }

    void show() {
        System.out.println("@" + username + " | posts: " + posts + " | followers: " + followers);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java UserProfile.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: UserProfile
 *
 *  That is NOT a bug. UserProfile is a blueprint with no main()
 *  method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। UserProfile একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Examples 1 and 5 of  java Practice.java)
 * =====================================================================
 *
 *  Example 1:
 *  nusrat.show()  prints:
 *     @nusrat_codes | posts: 1 | followers: 2
 *  rafi.show()    prints:
 *     @rafi_dev | posts: 2 | followers: 0
 *  tasnim.show()  prints:
 *     @tasnim.bd | posts: 0 | followers: 0
 *
 *  Example 5:
 *  first.show()   prints:
 *     @guest_user | posts: 0 | followers: 1
 *  second.show()  prints:
 *     @guest_user | posts: 0 | followers: 0
 *
 *  gainFollower() and publishPost() print NOTHING. They only add 1 to
 *  a field.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The constructor sets only username, so followers and posts start
 *     at 0. That is why tasnim, who did nothing, shows 0 and 0.
 *     বাংলায়: কনস্ট্রাক্টর শুধু username সেট করে, তাই followers আর
 *     posts 0 দিয়ে শুরু হয়। tasnim কিছু করেনি, তাই তার দুটোই 0।
 *
 *  2. The two "@guest_user" lines look alike but come from two
 *     different objects. third.gainFollower() changed the object that
 *     first also points to, so first shows 1 follower; second is a
 *     separate object and still shows 0.
 *     বাংলায়: দুটো "@guest_user" লাইন দেখতে এক, কিন্তু অবজেক্ট আলাদা।
 *     third আর first একই অবজেক্ট, তাই third দিয়ে follower বাড়ালে first-এ
 *     দেখা যায় 1; second আলাদা অবজেক্ট, তার এখনো 0।
 *
 *  3. show() prints posts BEFORE followers, so read each line in that
 *     order: "posts: 1 | followers: 2" means 1 post and 2 followers.
 *     বাংলায়: show() আগে posts, পরে followers ছাপে; তাই
 *     "posts: 1 | followers: 2" মানে ১টা পোস্ট আর ২ জন follower।
 */
