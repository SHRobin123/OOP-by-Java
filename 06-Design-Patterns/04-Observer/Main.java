// =============================================================
// Topic 06-04: Observer Pattern
// Example: followers get notified when a social media creator posts
//
// Files used by this program (all in this folder):
//   Subject.java        -> the subject interface (subscribe / unsubscribe / notify)
//   Observer.java       -> the observer interface (update)
//   ContentCreator.java -> concrete subject: the creator being followed
//   Follower.java       -> concrete observer: a user
//   PostAnalytics.java  -> concrete observer: an analytics tool
//
// How to run (from this folder):
//   java Main.java
// Java 22+ finds and compiles the other .java files automatically.
// =============================================================

public class Main {

    public static void main(String[] args) {

        // STEP 1: Create the subject and the observers
        System.out.println("=== STEP 1: Create the creator and the observers ===");
        ContentCreator rafi = new ContentCreator("Rafi Codes");
        Follower nusrat = new Follower("Nusrat");
        Follower tanvir = new Follower("Tanvir");
        Follower mitu = new Follower("Mitu");
        PostAnalytics analytics = new PostAnalytics();
        System.out.println("Subscribers: " + rafi.getSubscriberCount());   // nobody follows yet
        System.out.println();

        // STEP 2: Observers subscribe (follow)
        System.out.println("=== STEP 2: Followers subscribe ===");
        rafi.subscribe(nusrat);
        rafi.subscribe(tanvir);
        rafi.subscribe(mitu);
        rafi.subscribe(analytics);     // not a person, but it is an Observer too
        System.out.println("Nusrat presses Follow again...");
        rafi.subscribe(nusrat);        // must NOT cause double notifications
        System.out.println("Subscribers: " + rafi.getSubscriberCount());
        System.out.println();

        // STEP 3: The creator posts. ONE method call notifies EVERYONE.
        System.out.println("=== STEP 3: Rafi posts ===");
        rafi.publishPost("Java Singleton explained in 5 minutes");
        System.out.println();

        // STEP 4: An observer unsubscribes (unfollow)
        System.out.println("=== STEP 4: Tanvir unfollows ===");
        rafi.unsubscribe(tanvir);
        System.out.println("Subscribers: " + rafi.getSubscriberCount());
        System.out.println();

        // STEP 5: The next post reaches only the current subscribers
        System.out.println("=== STEP 5: Rafi posts again ===");
        rafi.publishPost("Factory pattern with real examples");
        System.out.println();

        // STEP 6: The analytics observer kept its own count
        System.out.println("=== STEP 6: Analytics report ===");
        System.out.println("Posts recorded by analytics: " + analytics.getPostsRecorded());
    }
}

/*
 * =====================================================================
 *  OUTPUT   (run from this folder:  java Main.java)
 * =====================================================================
 *
 *     === STEP 1: Create the creator and the observers ===
 *     Subscribers: 0
 *
 *     === STEP 2: Followers subscribe ===
 *     Nusrat presses Follow again...
 *       (already subscribed: ignored)
 *     Subscribers: 4
 *
 *     === STEP 3: Rafi posts ===
 *     Rafi Codes published post #1: "Java Singleton explained in 5 minutes"
 *       [Notification to Nusrat] Rafi Codes posted: Java Singleton explained in 5 minutes
 *       [Notification to Tanvir] Rafi Codes posted: Java Singleton explained in 5 minutes
 *       [Notification to Mitu] Rafi Codes posted: Java Singleton explained in 5 minutes
 *       [Analytics] recorded post #1 by Rafi Codes
 *
 *     === STEP 4: Tanvir unfollows ===
 *     Subscribers: 3
 *
 *     === STEP 5: Rafi posts again ===
 *     Rafi Codes published post #2: "Factory pattern with real examples"
 *       [Notification to Nusrat] Rafi Codes posted: Factory pattern with real examples
 *       [Notification to Mitu] Rafi Codes posted: Factory pattern with real examples
 *       [Analytics] recorded post #2 by Rafi Codes
 *
 *     === STEP 6: Analytics report ===
 *     Posts recorded by analytics: 2
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Observers are notified IN THE ORDER THEY SUBSCRIBED: Nusrat,
 *     Tanvir, Mitu, then analytics. ContentCreator keeps them in an
 *     ArrayList and its for-each loop walks it from the start. Had
 *     analytics subscribed first, its line would come first.
 *     বাংলায়: Observer-রা যে ক্রমে subscribe করেছে সেই ক্রমেই খবর পায়:
 *     Nusrat, Tanvir, Mitu, তারপর analytics। ContentCreator তাদের একটা
 *     ArrayList-এ রাখে আর for-each loop শুরু থেকে চলে। analytics আগে
 *     subscribe করলে তার লাইন আগে আসত।
 *
 *  2. In each post, the "published post #..." line comes FIRST, and the
 *     indented lines come after it. publishPost() prints its own line,
 *     then calls notifyObservers(). The lines starting with two spaces
 *     are printed by the observers (Follower, PostAnalytics), not by
 *     Main.
 *     বাংলায়: প্রতিটা পোস্টে আগে "published post #..." লাইন, তারপর
 *     ভেতরে সরানো লাইনগুলো। publishPost() আগে নিজের লাইন ছাপে, তারপর
 *     notifyObservers() কল করে। দুই স্পেস দিয়ে শুরু লাইনগুলো observer-রা
 *     ছাপে, Main নয়।
 *
 *  3. Nusrat follows twice, but subscribe() checks contains() first: it
 *     prints "(already subscribed: ignored)", the count stays 4, and
 *     Nusrat gets each post only once. Without that check you would see
 *     "Subscribers: 5" and a second Nusrat line at the END of STEP 3.
 *     বাংলায়: Nusrat দুবার Follow চাপে, কিন্তু subscribe() আগে contains()
 *     দেখে নেয়; তাই "(already subscribed: ignored)" আসে, সংখ্যা 4-ই থাকে।
 *     এই যাচাই না থাকলে "Subscribers: 5" আসত, আর STEP 3-এর শেষে Nusrat
 *     আরেকবার নোটিফিকেশন পেত।
 *
 *  4. After unsubscribe(tanvir) the count is 3, and STEP 5 has no Tanvir
 *     line; the others keep their order. "post #2" is the creator's own
 *     count, "recorded post #2" is the analytics object's own count, so
 *     STEP 6 prints 2.
 *     বাংলায়: unsubscribe(tanvir)-এর পর সংখ্যা 3, আর STEP 5-এ Tanvir-এর
 *     লাইন নেই; বাকিরা আগের ক্রমেই আছে। "post #2" creator-এর নিজের গোনা,
 *     "recorded post #2" analytics-এর নিজের গোনা, তাই STEP 6-এ 2 আসে।
 *
 *  5. Common mistake: VS Code may add  import java.util.Observer;  to
 *     Follower.java. Then "Observer" means Java's old, deprecated
 *     interface, not this folder's one, and you get:
 *         error: Follower is not abstract and does not override abstract method update(Observable,Object) in Observer
 *     Delete that import.
 *     বাংলায়: সাধারণ ভুল: VS Code নিজে থেকে import java.util.Observer;
 *     যোগ করতে পারে। তখন Observer মানে Java-র পুরোনো (deprecated)
 *     interface, এই ফোল্ডারেরটা নয়, আর ওপরের error আসে। import-টা মুছে
 *     দাও।
 */
