// =============================================================
// Observer: the OBSERVER interface.
// Anything that wants to hear about new posts implements this.
// The subject only ever talks to this interface, so it doesn't
// care whether the observer is a person, an analytics tool, ...
// =============================================================

public interface Observer {

    // Called by the subject every time something new happens
    void update(String creatorName, String postTitle);
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Observer.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Observer
 *
 *  That is NOT a bug. Observer is an interface (a contract) with no
 *  main() method. Main.java uses it (through ContentCreator, Follower
 *  and PostAnalytics), so run that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Observer একটা interface, এতে main() নেই।
 *  Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (STEP 3 of  java Main.java)
 * =====================================================================
 *
 *  Nothing! It only promises  update(String creatorName, String
 *  postTitle).  ContentCreator calls update() on each observer, and two
 *  different classes answer in their own way:
 *       [Notification to Nusrat] Rafi Codes posted: Java Singleton explained in 5 minutes
 *       [Analytics] recorded post #1 by Rafi Codes
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. Same call, different output: the subject calls update() the same
 *     way for everyone, and each class decides what to do. That is why
 *     ContentCreator does not care whether an observer is a person or a
 *     tool.
 *     বাংলায়: একই কল, আলাদা আউটপুট: subject সবার জন্য একইভাবে update()
 *     কল করে, আর প্রতিটা ক্লাস নিজে ঠিক করে কী করবে। তাই observer মানুষ
 *     নাকি টুল, ContentCreator তা নিয়ে মাথা ঘামায় না।
 *
 *  2. Java also has an old java.util.Observer (deprecated). Importing it
 *     by mistake hides this file's Observer and gives:
 *         error: Follower is not abstract and does not override abstract method update(Observable,Object) in Observer
 *     বাংলায়: Java-তে পুরোনো একটা java.util.Observer-ও আছে (deprecated)।
 *     ভুল করে সেটা import করলে এই ফাইলের Observer ঢাকা পড়ে, আর ওপরের
 *     error আসে।
 */
