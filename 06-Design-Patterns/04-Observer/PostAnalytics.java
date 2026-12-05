// =============================================================
// PostAnalytics: another CONCRETE OBSERVER.
// Not a person at all: a tool that counts posts for reports.
// The subject treats it exactly like a Follower, because both
// implement Observer.
// =============================================================

public class PostAnalytics implements Observer {

    private int postsRecorded;

    @Override
    public void update(String creatorName, String postTitle) {
        postsRecorded++;
        System.out.println("  [Analytics] recorded post #" + postsRecorded + " by " + creatorName);
    }

    public int getPostsRecorded() {
        return postsRecorded;
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java PostAnalytics.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: PostAnalytics
 *
 *  That is NOT a bug. PostAnalytics is a blueprint (an observer) with no
 *  main() method. Main.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। PostAnalytics একটা ব্লুপ্রিন্ট (observer), এতে
 *  main() নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  update(...) for post #1 (STEP 3) prints:
 *       [Analytics] recorded post #1 by Rafi Codes
 *  update(...) for post #2 (STEP 5) prints:
 *       [Analytics] recorded post #2 by Rafi Codes
 *
 *  getPostsRecorded() prints nothing; it returns 2, and Main prints:
 *     Posts recorded by analytics: 2
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Its line is always the LAST one under each post, because it
 *     subscribed last (after Nusrat, Tanvir and Mitu).
 *     বাংলায়: প্রতিটা পোস্টের নিচে এর লাইন সবসময় শেষে আসে, কারণ এটা
 *     সবার শেষে subscribe করেছে।
 *
 *  2. It keeps its own counter (postsRecorded). Each update() adds 1, so
 *     after two posts it holds 2.
 *     বাংলায়: এর নিজের একটা কাউন্টার আছে; প্রতিটা update() 1 যোগ করে, তাই
 *     দুটো পোস্টের পর মান 2।
 */
