// =============================================================
// Shareable.java (used by Practice.java, Example 1)
// Contract: "people can share me on another platform".
// =============================================================

public interface Shareable {

    void share(String platform);

    int getShares();
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Shareable.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Shareable
 *
 *  That is NOT a bug. Shareable is an interface (a contract) with no
 *  main() method. Practice.java uses it (Example 1), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Shareable একটা ইন্টারফেস, এতে main() নেই।
 *  Practice.java (Example 1) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  Shareable prints NOTHING: its methods have no body. The calls
 *  shareable.share("Messenger") and shareable.share("WhatsApp") run
 *  PhotoPost's share(), which prints:
 *     Nusrat's photo shared to Messenger
 *     Nusrat's photo shared to WhatsApp
 *  (getShares() is not called in Practice; the "2 shares" in the photo
 *  summary is read straight from PhotoPost's field.)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Shareable shareable = photo;  works because PhotoPost implements
 *     Shareable. A comment does not, so  Shareable wrong = comment;
 *     gives:
 *         error: incompatible types: PostComment cannot be converted to Shareable
 *     বাংলায়: PhotoPost Shareable implement করে, তাই photo-কে Shareable
 *     ভেরিয়েবলে রাখা যায়। PostComment করে না, তাই ওপরের error আসে।
 *
 *  2. Through a Shareable variable you can call ONLY share() and
 *     getShares(). shareable.like();  gives:
 *         error: cannot find symbol
 *     even though the object (the photo) can be liked.
 *     বাংলায়: Shareable ভেরিয়েবল দিয়ে শুধু Shareable-এর মেথডই ডাকা যায়।
 *     অবজেক্টটার like() থাকলেও shareable.like() লিখলে error আসে।
 */
