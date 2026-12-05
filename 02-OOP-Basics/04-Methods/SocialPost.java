// =============================================================
// Topic 04: Methods
// Model class: SocialPost (used by Practice.java, Example 4)
//
// Small methods that each do ONE job, plus validation
// (likes can never go below zero).
// =============================================================

public class SocialPost {

    // ---------- Attributes ----------
    String author;
    String text;
    int likes;
    int shares;

    // ---------- Methods ----------

    void like() {
        likes++;
    }

    // Validation: you can't remove a like that doesn't exist
    void unlike() {
        if (likes > 0) {
            likes--;
        } else {
            System.out.println("(" + author + "'s post has no likes to remove)");
        }
    }

    void share() {
        shares++;
    }

    // A share spreads a post further than a like, so it counts double
    int getEngagement() {
        return likes + shares * 2;
    }

    // Calls getEngagement() to answer a yes/no question
    boolean isViral() {
        return getEngagement() >= 10;
    }

    void display() {
        System.out.println(author + " posted: " + text);
        System.out.print("   " + likes + " likes, " + shares + " shares, engagement " + getEngagement());
        if (isViral()) {
            System.out.println(" -> VIRAL!");
        } else {
            System.out.println();            // just end the line
        }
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
 *  That is NOT a bug. SocialPost is a blueprint with no main() method.
 *  Practice.java uses it, so run that instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। SocialPost একটা ব্লুপ্রিন্ট, এতে main()
 *  নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 4 of  java Practice.java)
 * =====================================================================
 *
 *  post2.unlike()  (the second time, when likes is already 0) prints:
 *     (Imran's post has no likes to remove)
 *  post1.display()  prints:
 *     Sadia posted: Passed my first OOP class test!
 *        4 likes, 3 shares, engagement 10 -> VIRAL!
 *  post2.display()  prints:
 *     Imran posted: Monday again...
 *        0 likes, 0 shares, engagement 0
 *
 *  like(), share() and the first unlike() print NOTHING. They only
 *  change likes or shares.
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The "(Imran's post ...)" line comes BEFORE the two posts, because
 *     Practice calls unlike() before display(). Output appears in the
 *     order the calls run.
 *     বাংলায়: Imran-এর লাইনটা আগে আসে, কারণ display()-এর আগেই unlike()
 *     কল হয়েছে। মেথড যে ক্রমে চলে, আউটপুটও সেই ক্রমে আসে।
 *
 *  2. getEngagement() is  likes + shares * 2. Multiplication comes
 *     first: 4 + 3 * 2 = 4 + 6 = 10. isViral() is  >= 10, so exactly
 *     10 counts as VIRAL.
 *     বাংলায়: গুণ আগে হয়: 4 + 3 * 2 = 10। শর্ত >= 10, তাই ঠিক 10
 *     হলেও VIRAL।
 *
 *  3. display() uses print() for the numbers. If the post is not
 *     viral, an empty println() just ends the line, so nothing comes
 *     after "engagement 0".
 *     বাংলায়: ভাইরাল না হলে খালি println() শুধু লাইনটা শেষ করে, তাই
 *     "engagement 0"-এর পরে আর কিছু নেই।
 *
 *  4. Validation: Imran's post was liked once and unliked once (0
 *     likes). The second unlike() is refused, so likes never becomes
 *     -1.
 *     বাংলায়: একবার like, একবার unlike করায় likes 0। দ্বিতীয় unlike()
 *     বাতিল হয়, তাই likes কখনো -1 হয় না।
 */
