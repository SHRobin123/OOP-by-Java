// =============================================================
// Post.java (used by Practice.java, Example 4)
// A social media post: shared total, per-post likes.
// =============================================================

public class Post {

    private static int totalPosts = 0;   // shared: posts on the whole platform

    private final String author;         // final: a post never changes its author
    private final String text;
    private int likes;                   // each post has its own like count

    public Post(String author, String text) {
        this.author = author;
        this.text = text;
        this.likes = 0;
        totalPosts++;
    }

    public void like() {
        likes++;
    }

    public void printPost() {
        System.out.println(author + ": \"" + text + "\" (" + likes + " likes)");
    }

    public static int getTotalPosts() {
        return totalPosts;
    }

    public String getAuthor() {
        return author;
    }

    public String getText() {
        return text;
    }

    public int getLikes() {
        return likes;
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
 *  Practice.java uses it (Example 4), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Post একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java (Example 4) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  pinnedPost.printPost()  (after 3 likes) prints:
 *     Admin: "Welcome to CampusConnect!" (3 likes)
 *  post2.printPost()       (after 2 likes) prints:
 *     Rafi: "Finished my Java lab!" (2 likes)
 *
 *  like() prints nothing; it only adds 1 to likes. getTotalPosts()
 *  returns 2, and Practice prints "Total posts on the platform: 2".
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. totalPosts is static: ONE counter for the whole platform. Each
 *     constructor call adds 1, so after two posts it is 2. likes is an
 *     instance field, so each post counts its own likes (3 and 2).
 *     বাংলায়: totalPosts static, পুরো প্ল্যাটফর্মে একটাই কাউন্টার; দুটো
 *     পোস্ট হওয়ায় এটা 2। likes প্রতিটি পোস্টের নিজের, তাই 3 আর 2।
 *
 *  2. author and text are final. Writing  author = "x";  inside like()
 *     gives:
 *         error: cannot assign a value to final variable author
 *     বাংলায়: author আর text final, পরে বদলাতে গেলে ওপরের error আসে।
 *
 *  3. In Practice, pinnedPost is a FINAL variable, yet its likes went
 *     from 0 to 3. final locks the VARIABLE (it must always point to
 *     the same Post), not the object's fields. pinnedPost = post2;
 *     would give:
 *         error: cannot assign a value to final variable pinnedPost
 *     বাংলায়: Practice-এ pinnedPost final, তবুও লাইক 0 থেকে 3 হয়েছে।
 *     final ভেরিয়েবলটাকে আটকায় (সে সবসময় একই পোস্টকে দেখাবে), অবজেক্টের
 *     ভেতরের মান নয়। অন্য পোস্ট বসাতে গেলে ওপরের error আসে।
 */
