// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: VideoPost.java  (used by Practice.java, Example 3)
// =============================================================

public class VideoPost extends Post {

    private String title;
    private int durationSeconds;

    public VideoPost(String author, int likes, String title, int durationSeconds) {
        super(author, likes);
        this.title = title;
        this.durationSeconds = durationSeconds;
    }

    // Only videos have a duration
    public int getDurationSeconds() {
        return durationSeconds;
    }

    @Override
    public void render() {
        System.out.println("@" + getAuthor() + " uploaded a video: \"" + title + "\" ["
                + durationSeconds + "s] (" + getLikes() + " likes)");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java VideoPost.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: VideoPost
 *
 *  That is NOT a bug. VideoPost is a blueprint (a CHILD of Post) with no
 *  main() method. Practice.java uses it (Example 3), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। VideoPost একটা ব্লুপ্রিন্ট (Post-এর child),
 *  এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  feed[2].render()  prints:
 *     @techwithsadia uploaded a video: "Java OOP in 10 minutes" [600s] (1200 likes)
 *  feed[3].render()  prints:
 *     @cook_with_amma uploaded a video: "Perfect khichuri" [300s] (860 likes)
 *
 *  getDurationSeconds() returns 600 and 300. Practice adds them up and
 *  prints:
 *     Videos in feed: 15 minutes of watch time
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. 600 + 300 = 900 seconds, and 900 / 60 = 15. Both are ints, so this
 *     is int division: with 930 seconds the answer would still be 15
 *     (the remainder is dropped).
 *     বাংলায়: 600 + 300 = 900 সেকেন্ড, 900 / 60 = 15। দুটোই int, তাই
 *     ভাগশেষ বাদ যায়; 930 সেকেন্ড হলেও উত্তর 15-ই হতো।
 *
 *  2. getDurationSeconds() exists only here. Practice reaches it with
 *     feed[i] instanceof VideoPost video , which checks the type and
 *     gives a VideoPost variable in one step.
 *     বাংলায়: getDurationSeconds() শুধু এই ক্লাসে আছে; তাই Practice
 *     instanceof দিয়ে যাচাই করে video variable পায়, তারপর মেথডটা ডাকে।
 *
 *  3. The "s" in "[600s]" is just text in the String (seconds).
 *     বাংলায়: "[600s]"-এর s শুধু লেখা (seconds বোঝাতে)।
 */
