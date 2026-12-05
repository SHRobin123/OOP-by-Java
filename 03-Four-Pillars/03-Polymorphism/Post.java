// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: Post.java  (used by Practice.java, Example 3)
//
// A social media post. PhotoPost and VideoPost override render().
// =============================================================

public class Post {

    private String author;
    private int likes;

    public Post(String author, int likes) {
        this.author = author;
        this.likes = likes;
    }

    public String getAuthor() {
        return author;
    }

    public int getLikes() {
        return likes;
    }

    // How the post appears in the feed
    public void render() {
        System.out.println("@" + author + " shared a post (" + likes + " likes)");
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
 *  That is NOT a bug. Post is a blueprint (the PARENT of PhotoPost and
 *  VideoPost) with no main() method. Practice.java uses it (Example 3),
 *  so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Post একটা ব্লুপ্রিন্ট (PhotoPost আর
 *  VideoPost-এর parent), এতে main() নেই। Practice.java এটা ব্যবহার
 *  করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  feed[0] is a plain Post, so THIS render() runs and prints:
 *     @rafi_bd shared a post (12 likes)
 *
 *  The other three feed lines come from the children's render(). They
 *  use getAuthor() and getLikes() from this class to build their text.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Only the FIRST feed line comes from this render(). The same call
 *     feed[i].render() gave four lines in three styles, because a
 *     PhotoPost or a VideoPost uses its own overriding render().
 *     বাংলায়: feed-এর শুধু প্রথম লাইনটা এই render() থেকে। একই কল
 *     feed[i].render() তিন রকম লাইন দিয়েছে, কারণ PhotoPost আর VideoPost
 *     নিজের render() চালায়।
 *
 *  2. author and likes are private, so the children read them with
 *     getAuthor() and getLikes().
 *     বাংলায়: author আর likes private, তাই child ক্লাস getter দিয়ে পড়ে।
 *
 *  3. This Post is NOT the Post class from 02-OOP-Basics. Each topic
 *     folder has its own classes; a run only sees the files in its own
 *     folder.
 *     বাংলায়: এটা 02-OOP-Basics-এর Post ক্লাস নয়; প্রতিটি ফোল্ডারের
 *     ক্লাস আলাদা, আর রান করলে শুধু নিজের ফোল্ডারের ফাইলই দেখা হয়।
 */
