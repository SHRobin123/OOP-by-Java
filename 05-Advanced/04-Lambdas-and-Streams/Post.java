// =============================================================
// Post: a social media post (used by Practice.java, Example 3)
// =============================================================

public class Post {

    private String author;
    private String text;
    private int likes;
    private int shares;

    public Post(String author, String text, int likes, int shares) {
        this.author = author;
        this.text = text;
        this.likes = likes;
        this.shares = shares;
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

    public int getShares() {
        return shares;
    }

    @Override
    public String toString() {
        return author + ": \"" + text + "\" (" + likes + " likes, " + shares + " shares)";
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
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  Post prints NOTHING itself. Only ONE line uses its toString():
 *     Most liked       : nusrat.codes: "Finished my first Java project!" (240 likes, 18 shares)
 *
 *  The other lines use the getters through method references:
 *  getLikes() (Post::getLikes) for the sum, the average and the filter:
 *     Total likes      : 610
 *     Average likes    : 122.0
 *  getText() (Post::getText) for the viral list and the winner:
 *     Viral (100+)     : [Finished my first Java project!, Lambdas explained in 1 minute]
 *     Best engagement  : Lambdas explained in 1 minute
 *  getAuthor() (Post::getAuthor) for the author list:
 *     Authors          : [nusrat.codes, rahim_dev, tanvir99]
 *  getShares() is used only inside the engagement score, so no shares
 *  number is printed on its own.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Inside a String,  \"  prints a double quote. That is how the post
 *     text appears inside quotes in the "Most liked" line.
 *     বাংলায়: String-এর ভেতরে \" লিখলে একটা ডাবল কোট (") ছাপা হয়।
 *
 *  2. Post::getLikes is a method reference. It means the same as the
 *     lambda  p -> p.getLikes(). Because the fields are private,
 *     streams can only reach the data through these getters.
 *     বাংলায়: Post::getLikes মানে p -> p.getLikes()। ফিল্ড private,
 *     তাই stream getter দিয়েই ডেটা পায়।
 *
 *  3. toString() is called only when a whole Post is printed. Lines that
 *     print one field (text, author) do not use toString() at all.
 *     বাংলায়: পুরো Post ছাপলে তবেই toString() চলে; শুধু একটা ফিল্ড
 *     ছাপলে toString() লাগে না।
 */
