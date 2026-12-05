// =============================================================
// PhotoPost.java (used by Practice.java, Example 1)
// A photo can be liked AND shared: it implements both interfaces.
// =============================================================

public class PhotoPost implements Likeable, Shareable {

    private final String author;
    private final String caption;
    private int likes;
    private int shares;

    public PhotoPost(String author, String caption) {
        this.author = author;
        this.caption = caption;
    }

    @Override
    public void like() {
        likes++;
    }

    @Override
    public int getLikes() {
        return likes;
    }

    @Override
    public void share(String platform) {
        shares++;
        System.out.println(author + "'s photo shared to " + platform);
    }

    @Override
    public int getShares() {
        return shares;
    }

    public void printSummary() {
        System.out.println("Photo by " + author + " \"" + caption + "\": "
                + likes + " likes, " + shares + " shares");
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
 *  That is NOT a bug. PhotoPost is a blueprint with no main() method.
 *  Practice.java uses it (Example 1), so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PhotoPost একটা ব্লুপ্রিন্ট, এতে main() নেই।
 *  Practice.java (Example 1) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  shareable.share("Messenger")  prints:
 *     Nusrat's photo shared to Messenger
 *  shareable.share("WhatsApp")   prints:
 *     Nusrat's photo shared to WhatsApp
 *  photo.printSummary()          (after 3 likes, 2 shares) prints:
 *     Photo by Nusrat "Sunset at Cox's Bazar": 3 likes, 2 shares
 *
 *  like(), getLikes() and getShares() print nothing.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. PhotoPost implements TWO interfaces (Likeable, Shareable), so it
 *     must write all four of their methods: like(), getLikes(),
 *     share(), getShares().
 *     বাংলায়: PhotoPost দুটো ইন্টারফেস implement করে, তাই দুটোরই চারটা
 *     মেথড লিখতে হয়েছে।
 *
 *  2. The constructor never sets likes or shares. An int field starts
 *     at 0 automatically, so the counts start from 0: 3 likes (2 in the
 *     loop + 1 extra) and 2 shares.
 *     বাংলায়: কনস্ট্রাক্টরে likes বা shares-এ কোনো মান দেওয়া হয়নি। int
 *     ফিল্ড নিজে থেকেই 0 দিয়ে শুরু হয়, তাই গোনা 0 থেকে শুরু।
 *
 *  3. Inside the String,  \"  prints a double quote around the caption.
 *     The apostrophe in "Nusrat's" and "Cox's" needs no escape inside a
 *     String.
 *     বাংলায়: String-এর ভেতরে \" লিখলে ডাবল কোট ছাপা হয়। কিন্তু
 *     "Nusrat's"-এর মতো এক কোট (') String-এর ভেতরে এমনিই লেখা যায়।
 */
