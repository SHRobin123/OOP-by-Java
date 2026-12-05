// =============================================================
// PostComment.java (used by Practice.java, Example 1)
// A comment can be liked, but NOT shared: only one interface.
// =============================================================

public class PostComment implements Likeable {

    private final String author;
    private final String text;
    private int likes;

    public PostComment(String author, String text) {
        this.author = author;
        this.text = text;
    }

    @Override
    public void like() {
        likes++;
    }

    @Override
    public int getLikes() {
        return likes;
    }

    public void printSummary() {
        System.out.println("Comment by " + author + " \"" + text + "\": " + likes + " likes");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PostComment.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PostComment
 *
 *  That is NOT a bug. PostComment is a blueprint with no main() method.
 *  Practice.java uses it (Example 1), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PostComment একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java (Example 1) এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  comment.printSummary()  (after 2 likes) prints:
 *     Comment by Arif "Beautiful!": 2 likes
 *
 *  like() and getLikes() print nothing.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. PostComment implements ONLY Likeable, so it has no share().
 *     comment.share("X");  gives:
 *         error: cannot find symbol
 *     and  Shareable wrong = comment;  gives:
 *         error: incompatible types: PostComment cannot be converted to Shareable
 *     বাংলায়: PostComment শুধু Likeable implement করে, এর share() নেই।
 *     তাই comment.share() বা Shareable ভেরিয়েবলে রাখতে গেলে error আসে।
 *
 *  2. likes starts at 0 (default value of an int field), and the loop
 *     in Practice likes the comment twice, so it shows 2 likes.
 *     বাংলায়: likes শুরুতে 0 (int ফিল্ডের default মান), আর লুপে দুবার
 *     লাইক পেয়েছে, তাই 2।
 */
