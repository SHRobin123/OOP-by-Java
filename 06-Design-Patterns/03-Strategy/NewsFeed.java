// =============================================================
// NewsFeed: the context (Practice.java, Example 2).
// Its strategy is a java.util.Comparator: the JDK's own built-in
// "sorting strategy" interface.
// =============================================================

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class NewsFeed {

    private List<FeedPost> posts = new ArrayList<>();

    // Default strategy: latest first (fewest minutes ago first)
    private Comparator<FeedPost> sortStrategy = Comparator.comparingInt(FeedPost::getMinutesAgo);

    public void addPost(FeedPost post) {
        posts.add(post);
    }

    public void setSortStrategy(Comparator<FeedPost> sortStrategy) {
        this.sortStrategy = sortStrategy;
    }

    public void show(String title) {
        List<FeedPost> sorted = new ArrayList<>(posts);   // copy: keep the original list unchanged
        sorted.sort(sortStrategy);                         // the strategy decides the order
        System.out.println(title);
        for (FeedPost post : sorted) {
            System.out.println("  " + post);
        }
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java NewsFeed.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: NewsFeed
 *
 *  That is NOT a bug. NewsFeed is a blueprint (the context) with no
 *  main() method. Practice.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Practice.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। NewsFeed একটা ব্লুপ্রিন্ট (context), এতে
 *  main() নেই। Practice.java এটা ব্যবহার করে, তাই java Practice.java
 *  রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (Example 2 of  java Practice.java)
 * =====================================================================
 *
 *  feed.show("Latest first (default):")       prints:
 *     Latest first (default):
 *       Rafi: Finished my Java lab! (12 likes, 5 min ago)
 *       Tanvir: New coding vlog is live (95 likes, 30 min ago)
 *       Mitu: Sunset at Cox's Bazar (340 likes, 180 min ago)
 *       Nusrat: Exam tips for CSE-1101 (510 likes, 600 min ago)
 *  feed.show("Most liked first:")             prints:
 *     Most liked first:
 *       Nusrat: Exam tips for CSE-1101 (510 likes, 600 min ago)
 *       Mitu: Sunset at Cox's Bazar (340 likes, 180 min ago)
 *       Tanvir: New coding vlog is live (95 likes, 30 min ago)
 *       Rafi: Finished my Java lab! (12 likes, 5 min ago)
 *  feed.show("Trending (likes per minute):")  prints:
 *     Trending (likes per minute):
 *       Tanvir: New coding vlog is live (95 likes, 30 min ago)
 *       Rafi: Finished my Java lab! (12 likes, 5 min ago)
 *       Mitu: Sunset at Cox's Bazar (340 likes, 180 min ago)
 *       Nusrat: Exam tips for CSE-1101 (510 likes, 600 min ago)
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The default strategy sorts by minutesAgo, smallest first, so the
 *     newest post (5 min ago) is on top. .reversed() turns "fewest
 *     likes first" into "most likes first".
 *     বাংলায়: default strategy minutesAgo ছোট থেকে বড় সাজায়, তাই সবচেয়ে
 *     নতুন পোস্ট (5 min ago) ওপরে। .reversed() ক্রম উল্টে দেয়, ফলে
 *     সবচেয়ে বেশি লাইক আগে আসে।
 *
 *  2. show() sorts a COPY of the list. The original list keeps the
 *     order the posts were added, so every show() starts fresh.
 *     বাংলায়: show() লিস্টের একটা কপি সাজায়; আসল লিস্ট যোগ করার ক্রমেই
 *     থাকে, তাই প্রতিটা show() নতুন করে শুরু হয়।
 *
 *  3. The strategy here is java.util.Comparator, the JDK's own built-in
 *     strategy interface. NewsFeed never knows HOW posts are compared.
 *     বাংলায়: এখানে strategy হলো java.util.Comparator, JDK-র নিজের
 *     strategy interface। পোস্টগুলো কীভাবে তুলনা হচ্ছে NewsFeed তা
 *     জানেই না।
 */
