// =============================================================
// Topic 03: Polymorphism (03 · Four Pillars)
// File: PhotoPost.java  (used by Practice.java, Example 3)
// =============================================================

public class PhotoPost extends Post {

    private String caption;
    private int photoCount;

    public PhotoPost(String author, int likes, String caption, int photoCount) {
        super(author, likes);
        this.caption = caption;
        this.photoCount = photoCount;
    }

    @Override
    public void render() {
        System.out.println("@" + getAuthor() + " posted " + photoCount + " photo(s): \"" + caption
                + "\" (" + getLikes() + " likes)");
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PhotoPost.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PhotoPost
 *
 *  That is NOT a bug. PhotoPost is a blueprint (a CHILD of Post) with no
 *  main() method. Practice.java uses it (Example 3), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PhotoPost একটা ব্লুপ্রিন্ট (Post-এর child),
 *  এতে main() নেই। Practice.java এটা ব্যবহার করে, তাই
 *  java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 3 of  java Practice.java)
 * =====================================================================
 *
 *  feed[1].render() runs THIS render() and prints:
 *     @travel_with_mim posted 3 photo(s): "Sunset at Cox's Bazar" (340 likes)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The double quotes around the caption come from  \"  inside the
 *     String. The apostrophe in "Cox's" needs no backslash inside a
 *     String.
 *     বাংলায়: caption-এর চারপাশের ডাবল কোট আসে String-এর ভেতরের \"
 *     থেকে। "Cox's"-এর ' চিহ্নের জন্য String-এ কোনো backslash লাগে না।
 *
 *  2. The author and likes come from Post through getAuthor() and
 *     getLikes(); caption and photoCount belong to this class.
 *     বাংলায়: author আর likes আসে Post থেকে (getter দিয়ে); caption আর
 *     photoCount এই ক্লাসের নিজের।
 *
 *  3. A PhotoPost is not a VideoPost, so it is skipped when Practice
 *     adds up the video watch time.
 *     বাংলায়: PhotoPost ভিডিও নয়, তাই মোট watch time হিসাবে এটা বাদ পড়ে।
 */
