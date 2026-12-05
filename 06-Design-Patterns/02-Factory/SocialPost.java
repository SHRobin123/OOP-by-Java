// =============================================================
// SocialPost: STATIC FACTORY METHODS (Practice.java, Example 4).
//
// Instead of one confusing constructor such as
//     new SocialPost("PHOTO", "Mitu", "Sunset", "sunset.jpg", 0)
// the class offers named methods:
//     SocialPost.photoPost("Mitu", "Sunset", "sunset.jpg")
// The constructor is private, so the named methods are the only way in.
// =============================================================

public class SocialPost {

    private static final int MAX_VIDEO_SECONDS = 600;   // 10 minutes

    private String type;
    private String author;
    private String text;
    private String mediaFile;        // null for text posts
    private int durationSeconds;     // only used by videos

    private SocialPost(String type, String author, String text, String mediaFile, int durationSeconds) {
        this.type = type;
        this.author = author;
        this.text = text;
        this.mediaFile = mediaFile;
        this.durationSeconds = durationSeconds;
    }

    // ----- the static factory methods: clear names, only the needed parameters -----

    public static SocialPost textPost(String author, String text) {
        return new SocialPost("TEXT", author, text, null, 0);
    }

    public static SocialPost photoPost(String author, String caption, String imageFile) {
        return new SocialPost("PHOTO", author, caption, imageFile, 0);
    }

    public static SocialPost videoPost(String author, String caption, String videoFile, int durationSeconds) {
        if (durationSeconds > MAX_VIDEO_SECONDS) {
            throw new IllegalArgumentException("Videos can be at most " + MAX_VIDEO_SECONDS + " seconds");
        }
        return new SocialPost("VIDEO", author, caption, videoFile, durationSeconds);
    }

    public String display() {
        String result = "[" + type + "] " + author + ": " + text;
        if (mediaFile != null) {
            result = result + " (" + mediaFile + ")";
        }
        if (type.equals("VIDEO")) {
            result = result + " " + durationSeconds + "s";
        }
        return result;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java SocialPost.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: SocialPost
 *
 *  That is NOT a bug. SocialPost has no main() method. Practice.java
 *  uses it (Example 4), so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। SocialPost-এ main() নেই। Practice.java
 *  (Example 4) এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  This class prints NOTHING. display() RETURNS a String, and Practice
 *  prints it:
 *     post1.display()  (textPost)   returns:
 *        [TEXT] Rafi: Finished my Java OOP lab!
 *     post2.display()  (photoPost)  returns:
 *        [PHOTO] Mitu: Sunset at Cox's Bazar (sunset.jpg)
 *     post3.display()  (videoPost)  returns:
 *        [VIDEO] Tanvir: My first coding vlog (vlog1.mp4) 245s
 *
 *  videoPost(..., 900) throws, and Practice prints:
 *        Rejected: Videos can be at most 600 seconds
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The text post has no "(...)" part because its mediaFile is null,
 *     and only the VIDEO post gets the seconds ("245s"). Notice
 *     type.equals("VIDEO"): Strings are compared with equals(), not ==.
 *     বাংলায়: টেক্সট পোস্টে mediaFile null, তাই "(...)" অংশ নেই; শুধু
 *     ভিডিওতে "245s" যোগ হয়। String তুলনা করতে equals() ব্যবহার হয়েছে,
 *     == নয়।
 *
 *  2. videoPost() checks the length BEFORE "new": 900 > 600, so it
 *     throws and no post is created.
 *     বাংলায়: videoPost() new-এর আগেই সময় যাচাই করে; 900 > 600, তাই
 *     exception আসে আর কোনো পোস্ট তৈরি হয় না।
 *
 *  3. The constructor is private, so the named methods are the ONLY way
 *     to create a post.
 *         new SocialPost("PHOTO", "Mitu", "Sunset", "sunset.jpg", 0)
 *     gives
 *         error: SocialPost(String,String,String,String,int) has private access in SocialPost
 *     বাংলায়: কনস্ট্রাক্টর private, তাই textPost(), photoPost(),
 *     videoPost() ছাড়া পোস্ট বানানোর আর কোনো উপায় নেই; new লিখলে
 *     ওপরের error আসে।
 */
