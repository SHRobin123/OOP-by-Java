// =============================================================
// FeedPost: one post in a social media feed (Practice.java, Example 2).
// =============================================================

public class FeedPost {

    private String author;
    private String text;
    private int likes;
    private int minutesAgo;

    public FeedPost(String author, String text, int likes, int minutesAgo) {
        this.author = author;
        this.text = text;
        this.likes = likes;
        this.minutesAgo = minutesAgo;
    }

    public int getLikes() {
        return likes;
    }

    public int getMinutesAgo() {
        return minutesAgo;
    }

    @Override
    public String toString() {
        return author + ": " + text + " (" + likes + " likes, " + minutesAgo + " min ago)";
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java FeedPost.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: FeedPost
 *
 *  That is NOT a bug. FeedPost is a blueprint with no main() method.
 *  Practice.java uses it (with NewsFeed), so run that instead (from
 *  this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। FeedPost একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  FeedPost prints nothing itself. Its toString() RETURNS one line of
 *  text per post, and NewsFeed prints it after two spaces:
 *       Rafi: Finished my Java lab! (12 likes, 5 min ago)
 *       Tanvir: New coding vlog is live (95 likes, 30 min ago)
 *       Mitu: Sunset at Cox's Bazar (340 likes, 180 min ago)
 *       Nusrat: Exam tips for CSE-1101 (510 likes, 600 min ago)
 *  (each post is shown 3 times in Example 2, once per sort order)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. toString() is called AUTOMATICALLY when a post is joined to a
 *     String ("  " + post). Delete toString() and the same lines print
 *     like  FeedPost@41d426b5  (class name + @ + a number that changes
 *     from run to run).
 *     বাংলায়: পোস্টকে String-এর সাথে যোগ করলে ("  " + post) toString()
 *     নিজে থেকেই কল হয়। toString() মুছে দিলে FeedPost@41d426b5-এর মতো
 *     লেখা আসে (সংখ্যাটা প্রতিবার রানে বদলায়)।
 *
 *  2. The fields are private. The sorting strategies read them only
 *     through getLikes() and getMinutesAgo().
 *     বাংলায়: ফিল্ডগুলো private; sorting strategy-গুলো শুধু getLikes()
 *     আর getMinutesAgo() দিয়ে মান পড়ে।
 */
