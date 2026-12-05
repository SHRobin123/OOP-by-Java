// =============================================================
// Follower: a CONCRETE OBSERVER.
// A user of the app who follows creators.
// =============================================================

public class Follower implements Observer {

    private String name;

    public Follower(String name) {
        this.name = name;
    }

    @Override
    public void update(String creatorName, String postTitle) {
        // In a real app this would show a phone notification
        System.out.println("  [Notification to " + name + "] " + creatorName + " posted: " + postTitle);
    }
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Follower.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Follower
 *
 *  That is NOT a bug. Follower is a blueprint (an observer) with no
 *  main() method. Main.java uses it, so run that instead (from this
 *  folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Follower একটা ব্লুপ্রিন্ট (observer), এতে
 *  main() নেই। Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS class produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  update(...) for post #1 (STEP 3) prints, in subscribe order:
 *       [Notification to Nusrat] Rafi Codes posted: Java Singleton explained in 5 minutes
 *       [Notification to Tanvir] Rafi Codes posted: Java Singleton explained in 5 minutes
 *       [Notification to Mitu] Rafi Codes posted: Java Singleton explained in 5 minutes
 *  update(...) for post #2 (STEP 5, after Tanvir unfollowed) prints:
 *       [Notification to Nusrat] Rafi Codes posted: Factory pattern with real examples
 *       [Notification to Mitu] Rafi Codes posted: Factory pattern with real examples
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Main never calls update() itself; ContentCreator does. The same
 *     update() code prints a different name for each Follower object,
 *     because each one has its own name field.
 *     বাংলায়: Main নিজে কখনো update() কল করে না; ContentCreator করে। একই
 *     update() কোড প্রত্যেক Follower-এর জন্য আলাদা নাম ছাপে, কারণ
 *     প্রত্যেকের নিজের name ফিল্ড আছে।
 *
 *  2. If VS Code adds  import java.util.Observer;  here, javac says:
 *         error: Follower is not abstract and does not override abstract method update(Observable,Object) in Observer
 *     (plus a deprecation warning). That is Java's old Observer, not the
 *     one in this folder. Delete the import.
 *     বাংলায়: VS Code এখানে import java.util.Observer; যোগ করলে ওপরের
 *     error আসে। ওটা Java-র পুরোনো Observer, এই ফোল্ডারেরটা নয়।
 *     import-টা মুছে দাও।
 */
