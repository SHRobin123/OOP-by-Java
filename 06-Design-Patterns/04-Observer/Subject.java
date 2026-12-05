// =============================================================
// Subject: the SUBJECT interface.
// Something that others can follow: it keeps a list of observers
// and tells all of them when its state changes.
// =============================================================

public interface Subject {

    void subscribe(Observer observer);      // start following

    void unsubscribe(Observer observer);    // stop following

    void notifyObservers(String postTitle); // tell everyone on the list
}

/*
 * =====================================================================
 *  HOW TO RUN: not this file!
 * =====================================================================
 *
 *  If you type  java Subject.java  you get:
 *
 *      error: can't find main(String[]) or main() method in class: Subject
 *
 *  That is NOT a bug. Subject is an interface (a contract) with no
 *  main() method. Main.java uses it (through ContentCreator), so run
 *  that instead (from this folder):
 *
 *      java Main.java
 *
 *  বাংলায়: এটা কোনো ভুল নয়। Subject একটা interface, এতে main() নেই।
 *  Main.java এটা ব্যবহার করে, তাই java Main.java রান করো।
 *
 * =====================================================================
 *  OUTPUT that THIS interface produces (when  java Main.java  runs)
 * =====================================================================
 *
 *  Nothing! It only promises subscribe(), unsubscribe() and
 *  notifyObservers(). ContentCreator implements them, and its
 *  notifyObservers() is what makes the observers' lines appear, e.g.:
 *       [Notification to Nusrat] Rafi Codes posted: Factory pattern with real examples
 *
 * =====================================================================
 *  IMPORTANT NOTES
 * =====================================================================
 *
 *  1. The parameter type is Observer (the interface), so a Follower and
 *     a PostAnalytics can both subscribe to the same creator.
 *     বাংলায়: প্যারামিটারের টাইপ Observer (interface), তাই Follower আর
 *     PostAnalytics দুটোই একই creator-কে subscribe করতে পারে।
 *
 *  2. Subject has THREE abstract methods, so it is not a functional
 *     interface and cannot be written as a lambda (Observer and
 *     NoticeListener can, because they have one).
 *     বাংলায়: Subject-এ তিনটা abstract মেথড, তাই এটা functional interface
 *     নয়, lambda দিয়ে লেখা যায় না।
 */
