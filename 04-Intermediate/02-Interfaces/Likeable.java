// =============================================================
// Likeable.java (used by Practice.java, Example 1)
// Contract: "people can like me".
// =============================================================

public interface Likeable {

    void like();

    int getLikes();
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Likeable.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Likeable
 *
 *  That is NOT a bug. Likeable is an interface (a contract) with no
 *  main() method. Practice.java uses it (Example 1), so run that
 *  instead (from this folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Likeable একটা ইন্টারফেস, এতে main() নেই।
 *  Practice.java (Example 1) এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (Example 1 of  java Practice.java)
 * =====================================================================
 *
 *  Likeable prints NOTHING: its methods have no body. In Practice,
 *  likeables[i].like() runs PhotoPost's like() or PostComment's like(),
 *  which only add 1 and print nothing. You see the result later, in
 *  the summary lines printed by those classes:
 *     Photo by Nusrat "Sunset at Cox's Bazar": 3 likes, 2 shares
 *     Comment by Arif "Beautiful!": 2 likes
 *  (getLikes() is not called in Practice.)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Likeable[] likeables = { photo, comment };  works because BOTH
 *     classes implement Likeable. An interface type lets one array hold
 *     objects of different classes.
 *     বাংলায়: PhotoPost আর PostComment দুটোই Likeable implement করে, তাই
 *     একই Likeable[] array-তে দুটো আলাদা ক্লাসের অবজেক্ট রাখা গেছে।
 *
 *  2. Add a new abstract method (for example  void unlike(); ) and EVERY
 *     class that implements Likeable stops compiling:
 *         error: PhotoPost is not abstract and does not override abstract method unlike() in Likeable
 *     (and the same error for PostComment).
 *     বাংলায়: ইন্টারফেসে নতুন abstract মেথড যোগ করলে যত ক্লাস এটা
 *     implement করেছে, সবগুলোতেই ওপরের মতো error আসে।
 *
 *  3. The photo shows 3 likes: 2 from the loop and 1 from the extra
 *     photo.like(). The comment was liked only in the loop: 2.
 *     বাংলায়: ছবির লাইক 3 (লুপে 2 + আলাদা 1), কমেন্টের শুধু লুপের 2।
 */
