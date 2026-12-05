// =============================================================
// Topic 01: Class
// File: Post.java  (model class used by Practice.java)
//
// A post on a social media app.
// Run Practice.java, not this file:
//   java Practice.java
// =============================================================

public class Post {

    // Fields: what every post HAS
    String author;
    String text;
    int likes;

    // Constructor: a new post always starts with 0 likes
    Post(String postAuthor, String postText) {
        author = postAuthor;
        text = postText;
        likes = 0;
    }

    // Methods: what every post can DO
    void like() {
        likes = likes + 1;
    }

    void show() {
        System.out.println(author + ": \"" + text + "\"");
        System.out.println("   Likes: " + likes);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Post.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Post
 *
 *  That is NOT a bug. Post is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Post একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  post1.show()  (after 3 likes) prints:
 *     rafi_dev: "Finished my first Java class!"
 *        Likes: 3
 *
 *  post2.show()  (after 1 like) prints:
 *     tasnim.codes: "OOP finally makes sense."
 *        Likes: 1
 *
 *  like() prints nothing. It only adds 1 to the likes field.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Every post starts with likes = 0 (set in the constructor). Each
 *     post keeps its OWN count: post1 was liked 3 times and post2 once,
 *     so they show 3 and 1.
 *     বাংলায়: প্রতিটি পোস্ট likes = 0 দিয়ে শুরু হয় (কনস্ট্রাক্টরে)।
 *     প্রত্যেকের লাইক আলাদা গোনা হয়: post1 তিনবার, post2 একবার।
 *
 *  2. Inside a String,  \"  prints a double quote. That is how the
 *     post text appears inside quotes in the output.
 *     বাংলায়: String-এর ভেতরে \" লিখলে একটা ডাবল কোট (") ছাপা হয়;
 *     তাই আউটপুটে পোস্টের লেখা কোটের ভেতরে দেখা যায়।
 *
 *  3. "   Likes: " starts with 3 spaces, which is why the likes line is
 *     pushed to the right under the post text.
 *     বাংলায়: "   Likes: "-এর শুরুতে ৩টা স্পেস আছে, তাই লাইকের লাইনটা
 *     একটু ডানে সরে থাকে।
 */
